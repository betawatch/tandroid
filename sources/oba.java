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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oba extends oa {
    public final cyb d;
    public final Context e;
    public gg9 f;
    public ArrayList n;
    public boolean s;
    public yb5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public oba(cyb cybVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = cybVar;
        kp9 kp9Var = new kp9(this, (byte) 5);
        cm7 a0 = cm7.a0(ilc.t0);
        a0.a.b(new d40(a0, kp9Var, (byte) 9));
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = oj7.s1(ilc.t0).N0(chat.id);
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

    @Override // lg9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // lg9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((nba) arrayList.get(i)).a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        nba nbaVar = (nba) arrayList.get(i);
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            fca fcaVar = (fca) view;
            nbaVar.getClass();
            TLRPC.User user = nbaVar.c;
            if (user != null) {
                fcaVar.setUser(user);
                String str = nbaVar.g;
                if (str != null) {
                    fcaVar.setSubtitle(str);
                    izb.W(fcaVar.e, gyb.l5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = nbaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        fcaVar.setUser(ilc.h(ilc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        fcaVar.setUser(oj7.s1(ilc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        fcaVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = oj7.s1(ilc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        fcaVar.h(F(M02), M02);
                    }
                }
            }
            fcaVar.c(nbaVar.j, false);
            fcaVar.i(false, 1.0f);
            int i5 = i + 1;
            fcaVar.setDivider(i5 >= this.n.size() || ((nba) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((nba) this.n.get(i5)).a == 7) {
                fcaVar.setDivider(false);
            }
            fcaVar.setOptions(nbaVar.m);
            zlc zlcVar = nbaVar.n;
            zlc zlcVar2 = nbaVar.o;
            ImageView imageView = fcaVar.G;
            ImageView imageView2 = fcaVar.E;
            boolean z2 = zlcVar != null;
            fcaVar.y = z2;
            imageView2.setVisibility((z2 && fcaVar.H) ? 0 : 8);
            imageView2.setOnClickListener(zlcVar);
            z = zlcVar2 != null;
            fcaVar.F = z;
            if (z && fcaVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(zlcVar2);
            fcaVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            wba wbaVar = (wba) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((nba) this.n.get(i2)).a != 7;
            wbaVar.w = nbaVar.e;
            wbaVar.f();
            wbaVar.setDivider(z);
            wbaVar.c(nbaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = nbaVar.k;
            if (i6 < 0) {
                i6 = (int) (bm.q.y * 0.3f);
            }
            view.setLayoutParams(new tg9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((yba) view).setLetter(nbaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((zcb) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                avb avbVar = (avb) view;
                avbVar.g(gyb.p6, gyb.o6);
                avbVar.o(nbaVar.i, nbaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == nbaVar.p) {
                        return;
                    }
                    bm.E2(nbaVar.p);
                    frameLayout.addView(nbaVar.p, l3f.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        yb5 yb5Var = (yb5) view;
        if (TextUtils.equals(yb5Var.getText(), nbaVar.f)) {
            String str2 = nbaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            yb5Var.a(str2, nbaVar.l);
        } else {
            yb5Var.setText(ry3.q(nbaVar.f, yb5Var.getTextView(), null));
            if (!TextUtils.isEmpty(nbaVar.g)) {
                String str3 = nbaVar.g;
                msb msbVar = nbaVar.l;
                mj mjVar = yb5Var.b;
                mjVar.c(str3, false, true);
                mjVar.setOnClickListener(msbVar);
                mjVar.setVisibility(0);
            }
        }
        this.w = yb5Var;
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View yb5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new fca(this.e, this.x, this.y, this.d, this.s);
        } else {
            cyb cybVar = this.d;
            if (i == 5) {
                zcb zcbVar = new zcb(context, null, 1, cybVar);
                zcbVar.d.setText(ki6.M0(2131747813, null));
                zcbVar.e.setText(ki6.M0(2131745447, null));
                zcbVar.a.setTranslationY(bm.M(24.0f));
                view = zcbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    yb5Var = new yba(context, cybVar);
                    yb5Var.setTag(-33024);
                    if (z) {
                        yb5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    yb5Var = new wba(context, cybVar);
                    yb5Var.setTag(-33024);
                    if (z) {
                        yb5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    yb5Var = new yb5(context, cybVar);
                    yb5Var.setTag(-33024);
                    if (z) {
                        yb5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    avb avbVar = new avb(context, cybVar);
                    avbVar.n = (byte) 16;
                    avbVar.y = 19;
                    view = avbVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = yb5Var;
            }
        }
        return new qf9(view);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof fca) {
            ((fca) view).g(this.E, false);
        }
    }
}
