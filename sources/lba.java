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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lba extends oa {
    public final yxb d;
    public final Context e;
    public dg9 f;
    public ArrayList n;
    public boolean s;
    public ub5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public lba(yxb yxbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = yxbVar;
        hp9 hp9Var = new hp9(this, (byte) 5);
        zl7 a0 = zl7.a0(dlc.t0);
        a0.a.b(new d40(a0, hp9Var, (byte) 9));
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = lj7.s1(dlc.t0).N0(chat.id);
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

    @Override // ig9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // ig9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((kba) arrayList.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        kba kbaVar = (kba) arrayList.get(i);
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            cca ccaVar = (cca) view;
            kbaVar.getClass();
            TLRPC.User user = kbaVar.c;
            if (user != null) {
                ccaVar.setUser(user);
                String str = kbaVar.g;
                if (str != null) {
                    ccaVar.setSubtitle(str);
                    ezb.W(ccaVar.e, cyb.l5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = kbaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        ccaVar.setUser(dlc.h(dlc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        ccaVar.setUser(lj7.s1(dlc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        ccaVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = lj7.s1(dlc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        ccaVar.h(F(M02), M02);
                    }
                }
            }
            ccaVar.c(kbaVar.j, false);
            ccaVar.i(false, 1.0f);
            int i5 = i + 1;
            ccaVar.setDivider(i5 >= this.n.size() || ((kba) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((kba) this.n.get(i5)).a == 7) {
                ccaVar.setDivider(false);
            }
            ccaVar.setOptions(kbaVar.m);
            ulc ulcVar = kbaVar.n;
            ulc ulcVar2 = kbaVar.o;
            ImageView imageView = ccaVar.G;
            ImageView imageView2 = ccaVar.E;
            boolean z2 = ulcVar != null;
            ccaVar.y = z2;
            imageView2.setVisibility((z2 && ccaVar.H) ? 0 : 8);
            imageView2.setOnClickListener(ulcVar);
            z = ulcVar2 != null;
            ccaVar.F = z;
            if (z && ccaVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(ulcVar2);
            ccaVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            tba tbaVar = (tba) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((kba) this.n.get(i2)).a != 7;
            tbaVar.w = kbaVar.e;
            tbaVar.f();
            tbaVar.setDivider(z);
            tbaVar.c(kbaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = kbaVar.k;
            if (i6 < 0) {
                i6 = (int) (bm.q.y * 0.3f);
            }
            view.setLayoutParams(new qg9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((vba) view).setLetter(kbaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((wcb) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                wub wubVar = (wub) view;
                wubVar.g(cyb.p6, cyb.o6);
                wubVar.o(kbaVar.i, kbaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == kbaVar.p) {
                        return;
                    }
                    bm.E2(kbaVar.p);
                    frameLayout.addView(kbaVar.p, h3f.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        ub5 ub5Var = (ub5) view;
        if (TextUtils.equals(ub5Var.getText(), kbaVar.f)) {
            String str2 = kbaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            ub5Var.a(str2, kbaVar.l);
        } else {
            ub5Var.setText(qy3.q(kbaVar.f, ub5Var.getTextView(), null));
            if (!TextUtils.isEmpty(kbaVar.g)) {
                String str3 = kbaVar.g;
                fsb fsbVar = kbaVar.l;
                mj mjVar = ub5Var.b;
                mjVar.c(str3, false, true);
                mjVar.setOnClickListener(fsbVar);
                mjVar.setVisibility(0);
            }
        }
        this.w = ub5Var;
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View ub5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new cca(this.e, this.x, this.y, this.d, this.s);
        } else {
            yxb yxbVar = this.d;
            if (i == 5) {
                wcb wcbVar = new wcb(context, null, 1, yxbVar);
                wcbVar.d.setText(hi6.M0(2131747813, null));
                wcbVar.e.setText(hi6.M0(2131745447, null));
                wcbVar.a.setTranslationY(bm.M(24.0f));
                view = wcbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    ub5Var = new vba(context, yxbVar);
                    ub5Var.setTag(-33024);
                    if (z) {
                        ub5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    ub5Var = new tba(context, yxbVar);
                    ub5Var.setTag(-33024);
                    if (z) {
                        ub5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    ub5Var = new ub5(context, yxbVar);
                    ub5Var.setTag(-33024);
                    if (z) {
                        ub5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    wub wubVar = new wub(context, yxbVar);
                    wubVar.n = (byte) 16;
                    wubVar.y = 19;
                    view = wubVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = ub5Var;
            }
        }
        return new nf9(view);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof cca) {
            ((cca) view).g(this.E, false);
        }
    }
}
