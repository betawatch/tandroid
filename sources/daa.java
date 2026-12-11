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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class daa extends na {
    public final ewb d;
    public final Context e;
    public ye9 f;
    public ArrayList n;
    public boolean s;
    public ab5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public daa(ewb ewbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = ewbVar;
        ox9 ox9Var = new ox9(this, (byte) 3);
        zk7 a0 = zk7.a0(djc.t0);
        a0.a.b(new d40(a0, ox9Var, (byte) 9));
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = li7.s1(djc.t0).N0(chat.id);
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

    @Override // df9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // df9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((caa) arrayList.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        caa caaVar = (caa) arrayList.get(i);
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            vaa vaaVar = (vaa) view;
            caaVar.getClass();
            TLRPC.User user = caaVar.c;
            if (user != null) {
                vaaVar.setUser(user);
                String str = caaVar.g;
                if (str != null) {
                    vaaVar.setSubtitle(str);
                    hxb.W(vaaVar.e, jwb.r5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = caaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        vaaVar.setUser(djc.h(djc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        vaaVar.setUser(li7.s1(djc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        vaaVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = li7.s1(djc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        vaaVar.h(F(M02), M02);
                    }
                }
            }
            vaaVar.c(caaVar.j, false);
            vaaVar.i(false, 1.0f);
            int i5 = i + 1;
            vaaVar.setDivider(i5 >= this.n.size() || ((caa) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((caa) this.n.get(i5)).a == 7) {
                vaaVar.setDivider(false);
            }
            vaaVar.setOptions(caaVar.m);
            ujc ujcVar = caaVar.n;
            ujc ujcVar2 = caaVar.o;
            ImageView imageView = vaaVar.G;
            ImageView imageView2 = vaaVar.E;
            boolean z2 = ujcVar != null;
            vaaVar.y = z2;
            imageView2.setVisibility((z2 && vaaVar.H) ? 0 : 8);
            imageView2.setOnClickListener(ujcVar);
            z = ujcVar2 != null;
            vaaVar.F = z;
            if (z && vaaVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(ujcVar2);
            vaaVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            laa laaVar = (laa) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((caa) this.n.get(i2)).a != 7;
            laaVar.w = caaVar.e;
            laaVar.f();
            laaVar.setDivider(z);
            laaVar.c(caaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = caaVar.k;
            if (i6 < 0) {
                i6 = (int) (am.q.y * 0.3f);
            }
            view.setLayoutParams(new lf9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((naa) view).setLetter(caaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((gbb) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                btb btbVar = (btb) view;
                btbVar.g(jwb.v6, jwb.u6);
                btbVar.o(caaVar.i, caaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == caaVar.p) {
                        return;
                    }
                    am.E2(caaVar.p);
                    frameLayout.addView(caaVar.p, b1f.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        ab5 ab5Var = (ab5) view;
        if (TextUtils.equals(ab5Var.getText(), caaVar.f)) {
            String str2 = caaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            ab5Var.a(str2, caaVar.l);
        } else {
            ab5Var.setText(ay3.p(caaVar.f, ab5Var.getTextView(), null));
            if (!TextUtils.isEmpty(caaVar.g)) {
                String str3 = caaVar.g;
                tib tibVar = caaVar.l;
                lj ljVar = ab5Var.b;
                ljVar.c(str3, false, true);
                ljVar.setOnClickListener(tibVar);
                ljVar.setVisibility(0);
            }
        }
        this.w = ab5Var;
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View ab5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new vaa(this.e, this.x, this.y, this.d, this.s);
        } else {
            ewb ewbVar = this.d;
            if (i == 5) {
                gbb gbbVar = new gbb(context, null, 1, ewbVar);
                gbbVar.d.setText(jh6.M0(2131747829, null));
                gbbVar.e.setText(jh6.M0(2131745463, null));
                gbbVar.a.setTranslationY(am.M(24.0f));
                view = gbbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    ab5Var = new naa(context, ewbVar);
                    ab5Var.setTag(-33024);
                    if (z) {
                        ab5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    ab5Var = new laa(context, ewbVar);
                    ab5Var.setTag(-33024);
                    if (z) {
                        ab5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    ab5Var = new ab5(context, ewbVar);
                    ab5Var.setTag(-33024);
                    if (z) {
                        ab5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    btb btbVar = new btb(context, ewbVar);
                    btbVar.n = (byte) 16;
                    btbVar.y = 19;
                    view = btbVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = ab5Var;
            }
        }
        return new ie9(view);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof vaa) {
            ((vaa) view).g(this.E, false);
        }
    }
}
