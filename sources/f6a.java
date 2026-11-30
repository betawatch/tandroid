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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f6a extends la {
    public final trb d;
    public final Context e;
    public ra9 f;
    public ArrayList n;
    public boolean s;
    public p75 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public f6a(trb trbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = trbVar;
        hl9 hl9Var = new hl9(this, (byte) 4);
        uh7 a0 = uh7.a0(wec.t0);
        a0.a.c(new z20(a0, hl9Var, (byte) 8));
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ef7.s1(wec.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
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

    @Override // xa9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // xa9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((e6a) arrayList.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        e6a e6aVar = (e6a) arrayList.get(i);
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            w6a w6aVar = (w6a) view;
            e6aVar.getClass();
            TLRPC.User user = e6aVar.c;
            if (user != null) {
                w6aVar.setUser(user);
                String str = e6aVar.g;
                if (str != null) {
                    w6aVar.setSubtitle(str);
                    vsb.W(w6aVar.e, xrb.r5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = e6aVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        w6aVar.setUser(wec.h(wec.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        w6aVar.setUser(ef7.s1(wec.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(inputPeer.chat_id));
                        w6aVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = ef7.s1(wec.t0).M0(Long.valueOf(inputPeer.channel_id));
                        w6aVar.h(F(M02), M02);
                    }
                }
            }
            w6aVar.c(e6aVar.j, false);
            w6aVar.i(false, 1.0f);
            int i5 = i + 1;
            w6aVar.setDivider(i5 >= this.n.size() || ((e6a) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((e6a) this.n.get(i5)).a == 7) {
                w6aVar.setDivider(false);
            }
            w6aVar.setOptions(e6aVar.m);
            mfc mfcVar = e6aVar.n;
            mfc mfcVar2 = e6aVar.o;
            ImageView imageView = w6aVar.G;
            ImageView imageView2 = w6aVar.E;
            boolean z2 = mfcVar != null;
            w6aVar.y = z2;
            imageView2.setVisibility((z2 && w6aVar.H) ? 0 : 8);
            imageView2.setOnClickListener(mfcVar);
            z = mfcVar2 != null;
            w6aVar.F = z;
            if (z && w6aVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(mfcVar2);
            w6aVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            n6a n6aVar = (n6a) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((e6a) this.n.get(i2)).a != 7;
            n6aVar.w = e6aVar.e;
            n6aVar.f();
            n6aVar.setDivider(z);
            n6aVar.c(e6aVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = e6aVar.k;
            if (i6 < 0) {
                i6 = (int) (hl.q.y * 0.3f);
            }
            view.setLayoutParams(new gb9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((p6a) view).setLetter(e6aVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((u6b) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                pob pobVar = (pob) view;
                pobVar.g(xrb.v6, xrb.u6);
                pobVar.o(e6aVar.i, e6aVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == e6aVar.p) {
                        return;
                    }
                    hl.C2(e6aVar.p);
                    frameLayout.addView(e6aVar.p, rwe.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        p75 p75Var = (p75) view;
        if (TextUtils.equals(p75Var.getText(), e6aVar.f)) {
            String str2 = e6aVar.g;
            if (str2 == null) {
                str2 = "";
            }
            p75Var.a(str2, e6aVar.l);
        } else {
            p75Var.setText(bw3.p(e6aVar.f, p75Var.getTextView(), null));
            if (!TextUtils.isEmpty(e6aVar.g)) {
                String str3 = e6aVar.g;
                anb anbVar = e6aVar.l;
                si siVar = p75Var.b;
                siVar.c(str3, false, true);
                siVar.setOnClickListener(anbVar);
                siVar.setVisibility(0);
            }
        }
        this.w = p75Var;
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View p75Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new w6a(this.e, this.x, this.y, this.d, this.s);
        } else {
            trb trbVar = this.d;
            if (i == 5) {
                u6b u6bVar = new u6b(context, null, 1, trbVar);
                u6bVar.d.setText(xd6.M0(2131747890, null));
                u6bVar.e.setText(xd6.M0(2131745527, null));
                u6bVar.a.setTranslationY(hl.M(24.0f));
                view = u6bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    p75Var = new p6a(context, trbVar);
                    p75Var.setTag(-33024);
                    if (z) {
                        p75Var.setBackground(null);
                    }
                } else if (i == 6) {
                    p75Var = new n6a(context, trbVar);
                    p75Var.setTag(-33024);
                    if (z) {
                        p75Var.setBackground(null);
                    }
                } else if (i == 8) {
                    p75Var = new p75(context, trbVar);
                    p75Var.setTag(-33024);
                    if (z) {
                        p75Var.setBackground(null);
                    }
                } else if (i == 9) {
                    pob pobVar = new pob(context, trbVar);
                    pobVar.n = (byte) 16;
                    pobVar.x = 19;
                    view = pobVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = p75Var;
            }
        }
        return new ba9(view);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof w6a) {
            ((w6a) view).g(this.E, false);
        }
    }
}
