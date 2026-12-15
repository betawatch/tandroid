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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iba extends oa {
    public final rxb d;
    public final Context e;
    public ag9 f;
    public ArrayList n;
    public boolean s;
    public sb5 w;
    public final boolean x;
    public boolean y;
    public final HashMap r = new HashMap();
    public boolean E = true;
    public final boolean h = true;

    public iba(rxb rxbVar, Context context, boolean z) {
        this.e = context;
        this.x = z;
        this.d = rxbVar;
        kq9 kq9Var = new kq9(this, (byte) 4);
        wl7 a0 = wl7.a0(wkc.t0);
        a0.a.b(new d40(a0, kq9Var, (byte) 9));
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 3 || i == 6 || i == 9;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ij7.s1(wkc.t0).N0(chat.id);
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

    @Override // fg9
    public final int b() {
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // fg9
    public final int d(int i) {
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return -1;
        }
        return ((hba) arrayList.get(i)).a;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        int i2;
        ArrayList arrayList = this.n;
        if (arrayList == null || i < 0) {
            return;
        }
        hba hbaVar = (hba) arrayList.get(i);
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        int i4 = 8;
        if (i3 == 3) {
            zba zbaVar = (zba) view;
            hbaVar.getClass();
            TLRPC.User user = hbaVar.c;
            if (user != null) {
                zbaVar.setUser(user);
                String str = hbaVar.g;
                if (str != null) {
                    zbaVar.setSubtitle(str);
                    xyb.W(zbaVar.e, vxb.l5, this.d);
                }
            } else {
                TLRPC.InputPeer inputPeer = hbaVar.d;
                if (inputPeer != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerSelf) {
                        zbaVar.setUser(wkc.h(wkc.t0).f());
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        zbaVar.setUser(ij7.s1(wkc.t0).X1(Long.valueOf(inputPeer.user_id)));
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.Chat M0 = ij7.s1(wkc.t0).M0(Long.valueOf(inputPeer.chat_id));
                        zbaVar.h(F(M0), M0);
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.Chat M02 = ij7.s1(wkc.t0).M0(Long.valueOf(inputPeer.channel_id));
                        zbaVar.h(F(M02), M02);
                    }
                }
            }
            zbaVar.c(hbaVar.j, false);
            zbaVar.i(false, 1.0f);
            int i5 = i + 1;
            zbaVar.setDivider(i5 >= this.n.size() || ((hba) this.n.get(i5)).a == i3);
            if (i5 < this.n.size() && ((hba) this.n.get(i5)).a == 7) {
                zbaVar.setDivider(false);
            }
            zbaVar.setOptions(hbaVar.m);
            nlc nlcVar = hbaVar.n;
            nlc nlcVar2 = hbaVar.o;
            ImageView imageView = zbaVar.G;
            ImageView imageView2 = zbaVar.E;
            boolean z2 = nlcVar != null;
            zbaVar.y = z2;
            imageView2.setVisibility((z2 && zbaVar.H) ? 0 : 8);
            imageView2.setOnClickListener(nlcVar);
            z = nlcVar2 != null;
            zbaVar.F = z;
            if (z && zbaVar.H) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
            imageView.setOnClickListener(nlcVar2);
            zbaVar.g(this.E, false);
            return;
        }
        if (i3 == 6) {
            qba qbaVar = (qba) view;
            z = i < this.n.size() - 1 && (i2 = i + 1) < this.n.size() - 1 && ((hba) this.n.get(i2)).a != 7;
            qbaVar.w = hbaVar.e;
            qbaVar.f();
            qbaVar.setDivider(z);
            qbaVar.c(hbaVar.j, false);
            return;
        }
        if (i3 == -1) {
            int i6 = hbaVar.k;
            if (i6 < 0) {
                i6 = (int) (bm.q.y * 0.3f);
            }
            view.setLayoutParams(new ng9(-1, i6));
            return;
        }
        if (i3 == 7) {
            ((sba) view).setLetter(hbaVar.f);
            return;
        }
        if (i3 == 5) {
            try {
                ((tcb) view).b.getImageReceiver().w0(false);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i3 != 8) {
            if (i3 == 9) {
                pub pubVar = (pub) view;
                pubVar.g(vxb.p6, vxb.o6);
                pubVar.o(hbaVar.i, hbaVar.f, false);
                return;
            } else {
                if (i3 == 10) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout.getChildCount() == 1 && frameLayout.getChildAt(0) == hbaVar.p) {
                        return;
                    }
                    bm.E2(hbaVar.p);
                    frameLayout.addView(hbaVar.p, x2f.c(-2.0f, -1));
                    return;
                }
                return;
            }
        }
        sb5 sb5Var = (sb5) view;
        if (TextUtils.equals(sb5Var.getText(), hbaVar.f)) {
            String str2 = hbaVar.g;
            if (str2 == null) {
                str2 = "";
            }
            sb5Var.a(str2, hbaVar.l);
        } else {
            sb5Var.setText(oy3.q(hbaVar.f, sb5Var.getTextView(), null));
            if (!TextUtils.isEmpty(hbaVar.g)) {
                String str3 = hbaVar.g;
                yrb yrbVar = hbaVar.l;
                mj mjVar = sb5Var.b;
                mjVar.c(str3, false, true);
                mjVar.setOnClickListener(yrbVar);
                mjVar.setVisibility(0);
            }
        }
        this.w = sb5Var;
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View sb5Var;
        View view;
        Context context = this.e;
        if (i == -1) {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        } else if (i == 3) {
            view = new zba(this.e, this.x, this.y, this.d, this.s);
        } else {
            rxb rxbVar = this.d;
            if (i == 5) {
                tcb tcbVar = new tcb(context, null, 1, rxbVar);
                tcbVar.d.setText(fi6.M0(2131747813, null));
                tcbVar.e.setText(fi6.M0(2131745447, null));
                tcbVar.a.setTranslationY(bm.M(24.0f));
                view = tcbVar;
            } else {
                boolean z = this.h;
                if (i == 7) {
                    sb5Var = new sba(context, rxbVar);
                    sb5Var.setTag(-33024);
                    if (z) {
                        sb5Var.setBackground(null);
                    }
                } else if (i == 6) {
                    sb5Var = new qba(context, rxbVar);
                    sb5Var.setTag(-33024);
                    if (z) {
                        sb5Var.setBackground(null);
                    }
                } else if (i == 8) {
                    sb5Var = new sb5(context, rxbVar);
                    sb5Var.setTag(-33024);
                    if (z) {
                        sb5Var.setBackground(null);
                    }
                } else if (i == 9) {
                    pub pubVar = new pub(context, rxbVar);
                    pubVar.n = (byte) 16;
                    pubVar.y = 19;
                    view = pubVar;
                } else {
                    view = i == 10 ? new FrameLayout(context) : new View(context);
                }
                view = sb5Var;
            }
        }
        return new kf9(view);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof zba) {
            ((zba) view).g(this.E, false);
        }
    }
}
