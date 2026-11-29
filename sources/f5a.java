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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f5a extends la {
    public final wqb d;
    public final Context e;
    public u99 f;
    public ArrayList n;
    public boolean s;
    public h75 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public f5a(wqb wqbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = wqbVar;
        kk9 kk9Var = new kk9(this, (byte) 4);
        nh7 a0 = nh7.a0(aec.t0);
        a0.a.c(new x30(a0, kk9Var, (byte) 9));
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull O0 = ye7.t1(aec.t0).O0(chat.id);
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

    @Override // aa9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // aa9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((e5a) arrayList.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        e5a e5aVar = (e5a) arrayList.get(i);
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            w5a w5aVar = (w5a) view;
            e5aVar.getClass();
            TLRPC.User user = e5aVar.c;
            if (user != null) {
                w5aVar.setUser(user);
                String str = e5aVar.g;
                if (str != null) {
                    w5aVar.setSubtitle(str);
                    asb.W(w5aVar.e, brb.r5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = e5aVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        w5aVar.setUser(aec.h(aec.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        w5aVar.setUser(ye7.t1(aec.t0).Y1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(inputPeer.chat_id));
                        w5aVar.h(F(N0), N0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat N02 = ye7.t1(aec.t0).N0(Long.valueOf(inputPeer.channel_id));
                        w5aVar.h(F(N02), N02);
                    }
                }
            }
            w5aVar.c(e5aVar.j, false);
            w5aVar.i(false, 1.0f);
            int i5 = i + 1;
            w5aVar.setDivider(i5 >= this.n.size() || ((e5a) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((e5a) this.n.get(i5)).a == 7) {
                w5aVar.setDivider(false);
            }
            w5aVar.setOptions(e5aVar.m);
            qec qecVar = e5aVar.n;
            qec qecVar2 = e5aVar.o;
            ImageView imageView = w5aVar.G;
            ImageView imageView2 = w5aVar.E;
            boolean z2 = qecVar != null;
            w5aVar.y = z2;
            imageView2.setVisibility((z2 && w5aVar.H) ? 0 : 8);
            imageView2.setOnClickListener(qecVar);
            z = qecVar2 != null;
            w5aVar.F = z;
            if (z && w5aVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(qecVar2);
            w5aVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            n5a n5aVar = (n5a) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((e5a) this.n.get(i2)).a != 7;
            n5aVar.w = e5aVar.e;
            n5aVar.f();
            n5aVar.setDivider(z);
            n5aVar.c(e5aVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = e5aVar.k;
            if (i6 < 0) {
                i6 = (int) (hm.q.y * 0.3f);
            }
            view.setLayoutParams(new ja9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((p5a) view).setLetter(e5aVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((v5b) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                tnb tnbVar = (tnb) view;
                tnbVar.g(brb.v6, brb.u6);
                tnbVar.o(e5aVar.i, e5aVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == e5aVar.p) {
                        return;
                    }
                    hm.B2(e5aVar.p);
                    frameLayout.addView(e5aVar.p, dve.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        h75 h75Var = (h75) view;
        if (TextUtils.equals(h75Var.getText(), e5aVar.f)) {
            String str2 = e5aVar.g;
            if (str2 == null) {
                str2 = "";
            }
            h75Var.a(str2, e5aVar.l);
        } else {
            h75Var.setText(uw3.p(e5aVar.f, h75Var.getTextView(), null));
            if (!TextUtils.isEmpty(e5aVar.g)) {
                String str3 = e5aVar.g;
                jmb jmbVar = e5aVar.l;
                sj sjVar = h75Var.b;
                sjVar.c(str3, false, true);
                sjVar.setOnClickListener(jmbVar);
                sjVar.setVisibility(0);
            }
        }
        this.w = h75Var;
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View h75Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new w5a(this.e, this.x, this.y, this.d, this.s);
        } else {
            wqb wqbVar = this.d;
            if (i == 5) {
                v5b v5bVar = new v5b(context, null, 1, wqbVar);
                v5bVar.d.setText(nd6.M0(2131747866, null));
                v5bVar.e.setText(nd6.M0(2131745503, null));
                v5bVar.a.setTranslationY(hm.L(24.0f));
                view = v5bVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    h75Var = new p5a(context, wqbVar);
                    h75Var.setTag(-33024);
                    if (z) {
                        h75Var.setBackground(null);
                    }
                } else if (i == 6) {
                    h75Var = new n5a(context, wqbVar);
                    h75Var.setTag(-33024);
                    if (z) {
                        h75Var.setBackground(null);
                    }
                } else if (i == 8) {
                    h75Var = new h75(context, wqbVar);
                    h75Var.setTag(-33024);
                    if (z) {
                        h75Var.setBackground(null);
                    }
                } else if (i == 9) {
                    tnb tnbVar = new tnb(context, wqbVar);
                    tnbVar.n = (byte) 16;
                    tnbVar.x = 19;
                    view = tnbVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = h75Var;
            }
        }
        return new e99(view);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof w5a) {
            ((w5a) view).g(this.E, false);
        }
    }
}
