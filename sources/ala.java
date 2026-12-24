// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ala extends oa {
    public final h8c d;
    public final Context e;
    public uo9 f;
    public ArrayList n;
    public boolean s;
    public vh5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean H = true;
    public final boolean h = true;

    public ala(h8c h8cVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = h8cVar;
        fz9 fz9Var = new fz9(this, (byte) 4);
        et7 a0 = et7.a0(hwc.w0);
        a0.a.b(new a30(a0, fz9Var, (byte) 11));
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull O0 = pq7.v1(hwc.w0).O0(chat.id);
        if (O0 != null && (i = O0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.r;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        ArrayList arrayList = this.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        g(this.n.size() - 1);
    }

    @Override // zo9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // zo9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((zka) arrayList.get(i)).a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        zka zkaVar = (zka) arrayList.get(i);
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            rla rlaVar = (rla) view;
            zkaVar.getClass();
            TLRPC.User user = zkaVar.c;
            if (user != null) {
                rlaVar.setUser(user);
                String str = zkaVar.g;
                if (str != null) {
                    rlaVar.setSubtitle(str);
                    n9c.W(rlaVar.e, l8c.l5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = zkaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        rlaVar.setUser(hwc.h(hwc.w0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        rlaVar.setUser(pq7.v1(hwc.w0).a2(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(inputPeer.chat_id));
                        rlaVar.h(F(N0), N0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat N02 = pq7.v1(hwc.w0).N0(Long.valueOf(inputPeer.channel_id));
                        rlaVar.h(F(N02), N02);
                    }
                }
            }
            rlaVar.c(zkaVar.j, false);
            rlaVar.i(false, 1.0f);
            int i5 = i + 1;
            rlaVar.setDivider(i5 >= this.n.size() || ((zka) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((zka) this.n.get(i5)).a == 7) {
                rlaVar.setDivider(false);
            }
            rlaVar.setOptions(zkaVar.m);
            xwc xwcVar = zkaVar.n;
            xwc xwcVar2 = zkaVar.o;
            ImageView imageView = rlaVar.J;
            ImageView imageView2 = rlaVar.H;
            boolean z2 = xwcVar != null;
            rlaVar.y = z2;
            imageView2.setVisibility((z2 && rlaVar.K) ? 0 : 8);
            imageView2.setOnClickListener(xwcVar);
            z = xwcVar2 != null;
            rlaVar.I = z;
            if (z && rlaVar.K) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(xwcVar2);
            rlaVar.g(this.H, false);
            return;
        }
        if (i3 == 6) {
            ila ilaVar = (ila) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((zka) this.n.get(i2)).a != 7;
            ilaVar.w = zkaVar.e;
            ilaVar.f();
            ilaVar.setDivider(z);
            ilaVar.c(zkaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = zkaVar.k;
            if (i6 < 0) {
                i6 = (int) (cn.q.y * 0.3f);
            }
            view.setLayoutParams(new hp9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((kla) view).setLetter(zkaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((omb) view).b.getImageReceiver().v0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                c5c c5cVar = (c5c) view;
                c5cVar.g(l8c.p6, l8c.o6);
                c5cVar.o(zkaVar.i, zkaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == zkaVar.p) {
                        return;
                    }
                    cn.F2(zkaVar.p);
                    frameLayout.addView(zkaVar.p, mgf.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        vh5 vh5Var = (vh5) view;
        if (TextUtils.equals(vh5Var.getText(), zkaVar.f)) {
            String str2 = zkaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            vh5Var.a(str2, zkaVar.l);
        } else {
            vh5Var.setText(u24.q(zkaVar.f, vh5Var.getTextView(), null));
            if (!TextUtils.isEmpty(zkaVar.g)) {
                String str3 = zkaVar.g;
                o2c o2cVar = zkaVar.l;
                nk nkVar = vh5Var.b;
                nkVar.c(str3, false, true);
                nkVar.setOnClickListener(o2cVar);
                nkVar.setVisibility(0);
            }
        }
        this.w = vh5Var;
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View vh5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new rla(this.e, this.x, this.y, this.d, this.s);
        } else {
            h8c h8cVar = this.d;
            if (i == 5) {
                omb ombVar = new omb(context, null, 1, h8cVar);
                ombVar.d.setText(xo6.M0(2131747733, null));
                ombVar.e.setText(xo6.M0(2131745366, null));
                ombVar.a.setTranslationY(cn.M(24.0f));
                view = ombVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    vh5Var = new kla(context, h8cVar);
                    vh5Var.setTag(-33024);
                    if (z) {
                        vh5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    vh5Var = new ila(context, h8cVar);
                    vh5Var.setTag(-33024);
                    if (z) {
                        vh5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    vh5Var = new vh5(context, h8cVar);
                    vh5Var.setTag(-33024);
                    if (z) {
                        vh5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    c5c c5cVar = new c5c(context, h8cVar);
                    c5cVar.n = (byte) 16;
                    c5cVar.y = 19;
                    view = c5cVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = vh5Var;
            }
        }
        return new eo9(view);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof rla) {
            ((rla) view).g(this.H, false);
        }
    }
}
