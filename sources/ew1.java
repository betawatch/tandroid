// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ew1 extends xm9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final ArrayList Q;
    public boolean R;
    public boolean S;
    public final ArrayList T;
    public final /* synthetic */ wx1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ew1(wx1 wx1Var, Context context) {
        this.U = wx1Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.s = -5;
        this.w = -5;
        this.x = -5;
        this.y = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        this.K = -5;
        this.L = -5;
        this.M = -5;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.h = context;
        TLRPC.User user = wx1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final void F(boolean z) {
        wx1 wx1Var = this.U;
        if (lvc.w(wx1Var.f)) {
            if (z) {
                wx1Var.Cd = true;
            }
            if (this.M < 0 || I()) {
                return;
            }
            super.s(this.M);
            N();
        }
    }

    public final ArrayList G() {
        return this.P ? this.Q : this.R ? this.T : this.U.Q6;
    }

    public final void H(qh7 qh7Var) {
        wx1 wx1Var = this.U;
        int childCount = wx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wx1Var.E0.getChildAt(i);
            if (childAt instanceof dg2) {
                dg2 dg2Var = (dg2) childAt;
                if (dg2Var.getMessageObject() == qh7Var) {
                    dg2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        wx1 wx1Var = this.U;
        return lvc.x(wx1Var.f) && wx1Var.c() == 0 && !wx1Var.Cd && wx1Var.k4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        wx1 wx1Var = this.U;
        ArrayList arrayList = wx1Var.Q6;
        if (e41.a) {
            rk4.b("notify data set changed fragmentOpened=" + wx1Var.k6);
        }
        if (z && wx1Var.k6) {
            eo9 itemAnimator = wx1Var.E0.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            wx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            qh7 qh7Var = (qh7) arrayList.get(size);
            if (qh7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = qh7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = wx1Var.Y6;
        if ((zArr[0] && (wx1Var.h7 == 0 || zArr[1])) || z2) {
            z3 = ((e) wx1Var).fragmentBeginToShow;
            wx1Var.d5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        qh7 messageObject;
        if (e41.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            hd9.r(z ? " with thanos effect" : "", sb);
        }
        wx1 wx1Var = this.U;
        z2 = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (z2) {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            tt1Var.setItemAnimator(null);
        }
        if (z && wx1Var.F0 != null) {
            eo9 itemAnimator2 = wx1Var.E0.getItemAnimator();
            vt1 vt1Var2 = wx1Var.F0;
            if (itemAnimator2 == vt1Var2) {
                vo9 N = wx1Var.E0.N(i);
                if (N == null) {
                    vt1Var2.getClass();
                } else {
                    vt1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof dg2) && (messageObject = ((dg2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        wx1 wx1Var = this.U;
        ArrayList arrayList = wx1Var.Q6;
        if (wx1Var.G0 == null || this.P || this.R) {
            return;
        }
        int i3 = 0;
        if (!wx1Var.V4 && wx1Var.h8 != null) {
            int childCount = wx1Var.E0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = wx1Var.E0.getChildAt(i4);
                if (childAt instanceof dg2) {
                    qh7 messageObject = ((dg2) childAt).getMessageObject();
                    qh7 qh7Var = wx1Var.h8;
                    if (messageObject == qh7Var) {
                        if (arrayList.indexOf(qh7Var) >= 0) {
                            i2 = arrayList.indexOf(wx1Var.h8) + this.N;
                            i3 = wx1Var.o7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            wx1Var.G0.g1(i2, i3);
        }
    }

    public final dg2 M(qh7 qh7Var, boolean z, boolean z2) {
        wx1 wx1Var = this.U;
        if (z) {
            int childCount = wx1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = wx1Var.E0.getChildAt(i);
                if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    if (dg2Var.getMessageObject() == qh7Var && TextUtils.equals(dg2Var.F5, dg2Var.W5.k.post_author)) {
                        dg2Var.M3(qh7Var, dg2Var.getCurrentMessagesGroup(), dg2Var.U2(), dg2Var.V2(), dg2Var.L2(), dg2Var.P2());
                        return dg2Var;
                    }
                }
                i++;
                qh7Var = qh7Var;
            }
        }
        qh7 qh7Var2 = qh7Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : wx1Var.Q6).indexOf(qh7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = wx1.Zd;
        wx1.Zd = i2 + 1;
        qh7Var2.m1 = i2;
        J(true);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N() {
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.User user3;
        int i;
        TLRPC.PeerSettings F1;
        TLRPC.PeerSettings F12;
        int i2;
        wx1 wx1Var = this.U;
        boolean[] zArr = wx1Var.Y6;
        this.r = 0;
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : wx1Var.Q6;
        if (wx1Var.k4 == 3 && wx1Var.xb) {
            this.r = 1;
            this.s = 0;
        } else {
            this.s = -5;
        }
        this.w = -5;
        this.x = -5;
        this.H = -5;
        this.K = -5;
        this.L = -5;
        this.M = -5;
        if (I()) {
            int i3 = this.r;
            this.r = i3 + 1;
            this.M = i3;
        }
        if (arrayList.isEmpty()) {
            this.I = -5;
            this.J = -5;
            this.N = 0;
            this.O = 0;
            TLRPC.User user4 = wx1Var.f;
            if (user4 != null && !lvc.v(user4) && !lvc.B(wx1Var.f)) {
                TLRPC.PeerSettings F13 = wx1Var.getMessagesController().F1(wx1Var.f.id);
                int i4 = gvc.U;
                if (F13 != null && ((F13.phone_country != null || F13.registration_month != null) && !cq7.O2(wx1Var.f) && wx1Var.k4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (lvc.B(wx1Var.f) || ((user = wx1Var.f) != null && user.bot && !cq7.O2(user) && wx1Var.k4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.R) {
            boolean[] zArr2 = wx1Var.a7;
            if (((!zArr2[0] || (wx1Var.h7 != 0 && !zArr2[1])) && !wx1Var.b7) || wx1Var.Kb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.J = i7;
                int i8 = this.r;
                this.N = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.O = size;
                user2 = wx1Var.f;
                if (user2 != null && !lvc.v(user2) && !lvc.B(wx1Var.f)) {
                    F1 = wx1Var.getMessagesController().F1(wx1Var.f.id);
                    int i9 = gvc.U;
                    if (F1 != null && ((F1.phone_country != null || F1.registration_month != null) && !cq7.O2(wx1Var.f) && wx1Var.k4 == 0 && zArr[0])) {
                        F12 = wx1Var.getMessagesController().F1(wx1Var.f.id);
                        i2 = F12.name_change_date;
                        if (i2 != 0) {
                            int i10 = F12.photo_change_date;
                            int i11 = this.r;
                            if (i10 != 0) {
                                int i12 = i11 + 1;
                                if (i2 < i10) {
                                    this.L = i11;
                                    this.r = i11 + 2;
                                    this.K = i12;
                                } else {
                                    this.K = i11;
                                    this.r = i11 + 2;
                                    this.L = i12;
                                }
                                int i13 = this.r;
                                this.r = i13 + 1;
                                this.H = i13;
                                i = wx1Var.k4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !vh9.g(wx1Var.j4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.R ? !(zArr[0] && (wx1Var.h7 == 0 || zArr[1])) && (cn.S1() || wx1Var.z4 || wx1Var.f != null) : !this.S) {
                                    this.I = -5;
                                    return;
                                }
                                int i16 = this.r;
                                this.r = i16 + 1;
                                this.I = i16;
                                return;
                            }
                            this.r = i11 + 1;
                            this.L = i11;
                        }
                        if (F12.photo_change_date != 0) {
                            int i17 = this.r;
                            this.r = i17 + 1;
                            this.K = i17;
                        }
                        int i132 = this.r;
                        this.r = i132 + 1;
                        this.H = i132;
                        i = wx1Var.k4;
                        if (i == 9) {
                        }
                        if (i == 5) {
                            int i152 = this.r;
                            this.r = i152 + 1;
                            this.s = i152;
                        }
                        if (this.R) {
                            int i162 = this.r;
                            this.r = i162 + 1;
                            this.I = i162;
                            return;
                        } else {
                            int i1622 = this.r;
                            this.r = i1622 + 1;
                            this.I = i1622;
                            return;
                        }
                    }
                }
                if ((!lvc.B(wx1Var.f) || ((user3 = wx1Var.f) != null && user3.bot && !cq7.O2(user3) && wx1Var.k4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = wx1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        this.J = -5;
        int i82 = this.r;
        this.N = i82;
        int size2 = arrayList.size() + i82;
        this.r = size2;
        this.O = size2;
        user2 = wx1Var.f;
        if (user2 != null) {
            F1 = wx1Var.getMessagesController().F1(wx1Var.f.id);
            int i92 = gvc.U;
            if (F1 != null) {
                F12 = wx1Var.getMessagesController().F1(wx1Var.f.id);
                i2 = F12.name_change_date;
                if (i2 != 0) {
                }
                if (F12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.H = i1322;
                i = wx1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        if (!lvc.B(wx1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = wx1Var.k4;
        if (i == 9) {
        }
        if (i == 5) {
        }
        if (this.R) {
        }
    }

    public final void O() {
        int i = this.r;
        int i2 = this.x;
        int i3 = this.H;
        int i4 = this.s;
        int i5 = this.w;
        int i6 = this.I;
        int i7 = this.J;
        int i8 = this.N;
        int i9 = this.O;
        int i10 = this.K;
        int i11 = this.L;
        int i12 = this.M;
        N();
        if (i == this.r && i2 == this.x && i6 == this.I && i7 == this.J && i8 == this.N && i9 == this.O && i4 == this.s && i5 == this.w && i3 == this.H && i10 == this.K && i11 == this.L && i12 == this.M) {
            return;
        }
        J(false);
    }

    @Override // zn9
    public final int b() {
        this.y = -5;
        wx1 wx1Var = this.U;
        jv6 jv6Var = wx1Var.B8;
        if (wx1Var.i6.get(wx1Var.w4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = wx1Var.f;
        if (user == null || !user.bot || wx1Var.k4 != 0 || ((jv6Var.m() <= 0 || (((TL_bots.BotInfo) jv6Var.f(wx1Var.f.id)).description == null && ((TL_bots.BotInfo) jv6Var.f(wx1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) jv6Var.f(wx1Var.f.id)).description_document == null)) && !lvc.B(wx1Var.f) && !lvc.w(wx1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // zn9
    public final long c(int i) {
        wx1 wx1Var = this.U;
        if (wx1Var.i6.get(wx1Var.w4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : wx1Var.Q6;
        if (i >= this.N && i < this.O) {
            return ((qh7) arrayList.get(i - r1)).m1;
        }
        if (i == this.x || i == this.y) {
            return 1L;
        }
        if (i == this.I) {
            return 2L;
        }
        if (i == this.J) {
            return 3L;
        }
        if (i == this.s) {
            return 4L;
        }
        if (i == this.H) {
            return 6L;
        }
        if (i == this.K) {
            return 7L;
        }
        if (i == this.L) {
            return 8L;
        }
        if (i == this.M) {
            return 9L;
        }
        return i == this.w ? 10L : 5L;
    }

    @Override // zn9
    public final int d(int i) {
        wx1 wx1Var = this.U;
        if (wx1Var.i6.get(wx1Var.w4, 0) != 0 && i == this.y) {
            ee2 ee2Var = ee2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            ee2 ee2Var2 = ee2.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return ee2.c((qh7) (this.P ? this.Q : this.R ? this.T : wx1Var.Q6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            ee2 ee2Var3 = ee2.a;
            return 3;
        }
        if (i == this.H) {
            ee2 ee2Var4 = ee2.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            ee2 ee2Var5 = ee2.a;
            return 7;
        }
        if (i == this.M) {
            ee2 ee2Var6 = ee2.a;
            return 8;
        }
        ee2 ee2Var7 = ee2.a;
        return 4;
    }

    @Override // xm9, zn9
    public final void f() {
        J(false);
    }

    @Override // xm9, zn9
    public final void g(int i) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item changed " + i);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        if (!z || wx1Var.g1) {
            wx1Var.E0.setItemAnimator(null);
        } else {
            eo9 itemAnimator = wx1Var.E0.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // xm9, zn9
    public final void i(int i) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item inserted " + i);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (z) {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            tt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // zn9
    public final void j(int i, int i2) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item moved" + i + ":" + i2);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (z) {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            tt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // xm9, zn9
    public final void m(int i, int i2) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item range changed " + i + ":" + i2);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (z) {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            tt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // xm9, zn9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        wx1 wx1Var = this.U;
        ArrayList arrayList = wx1Var.Q6;
        if (e41.a) {
            rk4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (z) {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            tt1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            qh7 qh7Var = (qh7) arrayList.get(i3 - i4);
            qh7 qh7Var2 = (qh7) arrayList.get((i3 - this.N) - 1);
            if ((wx1Var.e != null && qh7Var.d1() == qh7Var2.d1()) || (wx1Var.f != null && qh7Var.a4() == qh7Var2.a4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // xm9, zn9
    public final void q(int i, int i2) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item range removed" + i + ":" + i2);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (z) {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            tt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // xm9, zn9
    public final void s(int i) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item removed " + i);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (z) {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            tt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.b5.containsKey(java.lang.Integer.valueOf(((qh7) r8.get(0)).i1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x03a3, code lost:
    
        if (r4.k4 != 9) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0565, code lost:
    
        if (r4.k4 != 9) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0600, code lost:
    
        if (r9 != r18) goto L415;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0631, code lost:
    
        if (qh7.F1(r5.k.peer_id) == qh7.F1(r8.k.peer_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06a4, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x064b, code lost:
    
        if (r8.Y1() == r5.Y1()) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x06a2, code lost:
    
        if (qh7.F1(r2) == qh7.F1(r5.k.fwd_from.from_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0966, code lost:
    
        if (r4.F0 == null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0401, code lost:
    
        if (r4.k4 != 9) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x042c, code lost:
    
        if (qh7.F1(r5.k.peer_id) == qh7.F1(r8.k.peer_id)) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x04a1, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x049e, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0446, code lost:
    
        if (r8.Y1() == r5.Y1()) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x049c, code lost:
    
        if (qh7.F1(r9) == qh7.F1(r5.k.fwd_from.from_id)) goto L273;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x09b0  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0289  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v13 */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        ct0 ct0Var;
        int i2;
        int i3;
        int i4;
        qh7 qh7Var;
        boolean z;
        boolean z2;
        boolean z3;
        int i5;
        ArrayList arrayList;
        long j;
        int i6;
        boolean z4;
        boolean z5;
        boolean z6;
        int i7;
        boolean z7;
        int d;
        int i8;
        ArrayList arrayList2;
        boolean z8;
        int i9;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        String str2;
        int indexOf;
        ?? r13;
        vt1 vt1Var;
        mh7 mh7Var;
        ju1 ju1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z13;
        boolean z14;
        s sVar;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        boolean z15;
        String str3;
        boolean equals;
        boolean z16;
        boolean z17;
        boolean z18;
        long j2;
        long j3;
        int i11;
        int i12;
        int i13;
        boolean z19;
        String str4;
        boolean z20;
        int i14;
        TLRPC.ChatFull chatFull;
        int i15 = i;
        View view = vo9Var.a;
        wx1 wx1Var = this.U;
        jv6 jv6Var = wx1Var.B8;
        ArrayList arrayList3 = wx1Var.O4;
        HashMap hashMap = wx1Var.P4;
        if (i15 == this.x || i15 == this.y) {
            ct0 ct0Var2 = (ct0) view;
            if (lvc.B(wx1Var.f)) {
                ct0Var = ct0Var2;
                ct0Var.b(false, 0L, uo6.M0(2131745829, null), null, null, null);
            } else {
                TLRPC.User user = wx1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = jv6Var.m() != 0 ? (TL_bots.BotInfo) jv6Var.f(wx1Var.f.id) : null;
                    boolean z21 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && lvc.v(wx1Var.f) && (userFull = wx1Var.y8) != null && userFull.bot_manager_id != 0 && wx1Var.f.bot_can_edit;
                    TLRPC.User user2 = wx1Var.f;
                    long j4 = user2 == null ? 0L : user2.id;
                    String str5 = botInfo != null ? botInfo.description : null;
                    if (botInfo != null) {
                        TLObject tLObject2 = botInfo.description_document;
                        if (tLObject2 == null) {
                            tLObject2 = botInfo.description_photo;
                        }
                        tLObject = tLObject2;
                    } else {
                        tLObject = null;
                    }
                    if (z21) {
                        i2 = ((e) wx1Var).currentAccount;
                        str = im3.k(i2, wx1Var.y8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    ct0Var = ct0Var2;
                    ct0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    ct0Var = ct0Var2;
                    ct0Var.b(false, 0L, uo6.M0(2131743066, null), null, null, null);
                }
            }
            wx1Var.ad(ct0Var);
            return;
        }
        if (i15 == this.M) {
            ((mr0) view).setDialogId(wx1Var.a());
            return;
        }
        if (i15 == this.H) {
            gvc gvcVar = (gvc) view;
            TLRPC.EncryptedChat encryptedChat = wx1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : wx1Var.a();
            gvcVar.b(a, wx1Var.getMessagesController().F1(a));
            return;
        }
        if (i15 == this.J || i15 == this.I) {
            ((gf2) view).setProgressVisible(wx1Var.f7 > 1);
            return;
        }
        if (i15 == this.L) {
            if (wx1Var.getMessagesController().F1(wx1Var.a()) != null) {
                ((do1) view).setCustomText(uo6.a0(null, null, 2131751717, uo6.N(wx1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.K) {
            if (wx1Var.getMessagesController().F1(wx1Var.a()) != null) {
                ((do1) view).setCustomText(uo6.a0(null, null, 2131751716, uo6.N(wx1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.s) {
            do1 do1Var = (do1) view;
            wx1Var.c6();
            do1Var.setMessageObject(wx1Var.b4);
            int i16 = wx1Var.k4;
            if (i16 == 3) {
                do1Var.setCustomText(uo6.M0(2131745456, null));
            } else if (i16 == 5) {
                do1Var.setCustomText(uo6.M0(2131752614, null));
            } else if (i16 == 9) {
                do1Var.setCustomText(uo6.M0(2131742239, null));
            }
            do1Var.setAlpha(1.0f);
            do1Var.setSpoilersSuppressed(wx1Var.E0.getScrollState() != 0);
            return;
        }
        if (i15 == this.w) {
            do1 do1Var2 = (do1) view;
            wx1Var.d6();
            do1Var2.setMessageObject(wx1Var.c4);
            do1Var2.setCustomText(uo6.M0(2131742240, null));
            do1Var2.setAlpha(1.0f);
            do1Var2.setSpoilersSuppressed(wx1Var.E0.getScrollState() != 0);
            return;
        }
        int i17 = this.N;
        if (i15 < i17 || i15 >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : wx1Var.Q6;
        qh7 qh7Var2 = (qh7) arrayList4.get(i15 - i17);
        if (!(view instanceof dg2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof do1)) {
                if (view instanceof oj2) {
                    oj2 oj2Var = (oj2) view;
                    oj2Var.setText(uo6.M0(2131743287, null));
                    oj2Var.getTextView().setTranslationX(wx1Var.u7() / 2.0f);
                    if (wx1Var.b8 != 0) {
                        wx1Var.b8 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((qh7Var2 == null || !qh7Var2.l0) && (i4 = (i3 = i15 + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                qh7 qh7Var3 = (qh7) arrayList5.get(i3 - this.N);
                if (qh7Var3 == null || !qh7Var3.l0) {
                    qh7Var = qh7Var3;
                } else {
                    int i18 = i15 + 2;
                    int i19 = i18 - this.N;
                    qh7Var = (i19 < 0 || i19 >= arrayList5.size()) ? null : (qh7) arrayList5.get(i18 - this.N);
                }
                z = qh7Var == null || !(qh7Var2 == null || qh7Var.f2() == qh7Var2.f2());
            } else {
                z = false;
            }
            do1 do1Var3 = (do1) view;
            do1Var3.H = wx1Var.X7();
            do1Var3.L = wx1Var.m8();
            do1Var3.M = wx1Var.u7();
            do1Var3.I = fh2.c0(wx1Var.e);
            do1Var3.J = fh2.p0(wx1Var.e);
            do1Var3.K = lvc.w(wx1Var.f);
            boolean z22 = do1Var3.N != z;
            do1Var3.N = z;
            do1Var3.c0(qh7Var2, z22);
            do1Var3.setAlpha(1.0f);
            do1Var3.setShowTopic(true);
            do1Var3.setSpoilersSuppressed(wx1Var.E0.getScrollState() != 0);
            return;
        }
        dg2 dg2Var = (dg2) view;
        lh7 A7 = wx1Var.A7(qh7Var2);
        dg2Var.l6 = wx1Var.e != null || lvc.D(wx1Var.f) || lvc.B(wx1Var.f) || wx1Var.k4 == 7;
        dg2Var.y.a(false, false);
        dg2Var.m6 = lvc.w(wx1Var.f);
        dg2Var.y6 = wx1Var.j8();
        int i20 = wx1Var.k4;
        dg2Var.n6 = i20 == 3;
        dg2Var.o6 = i20 == 3 && wx1Var.xb;
        TLRPC.User user3 = wx1Var.f;
        dg2Var.p6 = user3 != null && user3.bot;
        dg2Var.q6 = fh2.T(wx1Var.e) && wx1Var.e.megagroup;
        dg2Var.r6 = fh2.c0(wx1Var.e);
        dg2Var.s6 = fh2.p0(wx1Var.e);
        dg2Var.t6 = fh2.c0(wx1Var.e) && wx1Var.B4 && wx1Var.c() == 1;
        dg2Var.u6 = (wx1Var.w4 != 0 || (dg2Var.r6 && wx1Var.B4)) && !dg2Var.s6;
        int i21 = wx1Var.k4;
        if (i21 != 1 && i21 != 9 && fh2.T(wx1Var.e)) {
            TLRPC.Chat chat = wx1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                dg2Var.v6 = z2;
                if (wx1Var.k4 == 0) {
                    if (!wx1Var.b5.containsKey(Integer.valueOf(qh7Var2.i1()))) {
                        if (A7 != null) {
                            ArrayList arrayList6 = A7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    dg2Var.w6 = z3;
                    i5 = wx1Var.k4;
                    if (i5 != 1 || i5 == 9 || (chatFull = wx1Var.x8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    dg2Var.z6 = j;
                    if (i5 == 7 || wx1Var.h4 != 1) {
                        dg2Var.A6 = lvc.B(wx1Var.f);
                    } else {
                        dg2Var.A6 = lvc.A(qh7.E0(qh7Var2.k));
                    }
                    dg2Var.B6 = wx1Var.k4 == 2;
                    dg2Var.e7 = wx1Var.X7();
                    dg2Var.f7 = wx1Var.m8();
                    dg2Var.g7 = wx1Var.l8();
                    dg2Var.h7 = wx1Var.t7();
                    dg2Var.i7 = wx1Var.u7();
                    if (qh7Var2.C4()) {
                        cn.L(dg2Var, new wd((byte) 10));
                    }
                    int i22 = i15 + 2;
                    if (A7 != null) {
                        ArrayList arrayList7 = A7.e;
                        ih7 e = A7.e(qh7Var2);
                        int i23 = -100;
                        if (e == null) {
                            z4 = false;
                            z5 = false;
                            z20 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (A7.i) {
                            i23 = arrayList7.indexOf(e) + i15 + 1;
                            i6 = arrayList7.indexOf(e) + (i15 - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z20 = false;
                            z6 = false;
                        } else {
                            if ((e.l & 4) != 0) {
                                i14 = A7.n ? arrayList7.indexOf(e) + (i15 - arrayList7.size()) : arrayList7.indexOf(e) + i15 + 1;
                                z20 = false;
                                z6 = false;
                            } else {
                                z20 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((e.l & 8) != 0) {
                                i23 = A7.n ? arrayList7.indexOf(e) + i15 + 1 : arrayList7.indexOf(e) + (i15 - arrayList7.size());
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            z5 = z4;
                            i6 = i23;
                            i23 = i14;
                        }
                        int i24 = i23;
                        z7 = z20;
                        i7 = i24;
                    } else {
                        i6 = i15 - 1;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                        i7 = i15 + 1;
                        z7 = false;
                    }
                    int d2 = d(i6);
                    d = d(i7);
                    d(i22);
                    if ((qh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d2 == vo9Var.f) {
                        arrayList2 = arrayList;
                        qh7 qh7Var4 = (qh7) arrayList2.get(i6 - this.N);
                        z8 = z4;
                        if (qh7Var4.a4() == qh7Var2.a4()) {
                            if (xwa.B0) {
                                i13 = i7;
                                z19 = true;
                                z5 = (z19 || (!wx1Var.yb ? wx1Var.g8(qh7Var2, qh7Var4) : wx1Var.g8(qh7Var4, qh7Var2))) ? z19 : false;
                                if (z5) {
                                    TLRPC.Message message2 = qh7Var4.k;
                                    i8 = i13;
                                    if (message2 == null || message2.paid_message_stars <= 0) {
                                        if (qh7Var2.K3() || qh7Var4.K3()) {
                                            if (qh7Var2.K3() && qh7Var4.K3() && Math.abs(qh7Var4.k.fwd_from.date - qh7Var2.k.fwd_from.date) <= 300) {
                                                TLRPC.MessageFwdHeader messageFwdHeader2 = qh7Var4.k.fwd_from;
                                                String str6 = messageFwdHeader2.from_name;
                                                if (str6 == null || (str4 = qh7Var2.k.fwd_from.from_name) == null) {
                                                    TLRPC.Peer peer = messageFwdHeader2.from_id;
                                                    if (peer != null && qh7Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (im3.n(qh7Var4.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (wx1Var.e != null) {
                                            long d1 = qh7Var4.d1();
                                            z5 = d1 == qh7Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (wx1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (im3.n(qh7Var4.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!lvc.D(wx1Var.f) && !lvc.B(wx1Var.f)) {
                                                if (wx1Var.k4 == 7) {
                                                }
                                                if (im3.n(qh7Var4.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!qh7Var2.j4() && !qh7Var4.j4()) {
                                            }
                                            z5 = equals2;
                                            if (im3.n(qh7Var4.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (im3.n(qh7Var4.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    i8 = i13;
                                }
                            } else {
                                i13 = i7;
                                z19 = true;
                                if (z19) {
                                }
                                if (z5) {
                                }
                            }
                        }
                        i13 = i7;
                        z19 = false;
                        if (z19) {
                        }
                        if (z5) {
                        }
                    } else {
                        i8 = i7;
                        arrayList2 = arrayList;
                        z8 = z4;
                    }
                    i9 = i8 - this.N;
                    if (i9 >= 0 || i9 >= arrayList2.size()) {
                        z9 = true;
                    } else {
                        qh7 qh7Var5 = (qh7) arrayList2.get(i8 - this.N);
                        if (qh7Var5 != null && qh7Var5.l0) {
                            int i25 = i8 + 1;
                            int i26 = i25 - this.N;
                            qh7Var5 = (i26 < 0 || i26 >= arrayList2.size()) ? null : (qh7) arrayList2.get(i25 - this.N);
                        }
                        z9 = qh7Var5 == null || qh7Var5.f2() != qh7Var2.f2();
                    }
                    int i27 = this.N;
                    boolean z23 = i15 == i27;
                    if (d == vo9Var.f) {
                        qh7 qh7Var6 = (qh7) arrayList2.get(i8 - i27);
                        if (A7 != null && !A7.i && !A7.n) {
                            i15 = i8 - 1;
                        }
                        if (!(qh7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && qh7Var6.a4() == qh7Var2.a4()) {
                            if (xwa.B0) {
                                z15 = true;
                                z7 = (z15 || (!wx1Var.yb ? wx1Var.g8(qh7Var6, qh7Var2) : wx1Var.g8(qh7Var2, qh7Var6))) ? z15 : false;
                                if (z7) {
                                    if (qh7Var2.K3() || qh7Var6.K3()) {
                                        if (qh7Var2.K3() && qh7Var6.K3() && Math.abs(qh7Var2.k.fwd_from.date - qh7Var6.k.fwd_from.date) <= 300) {
                                            TLRPC.MessageFwdHeader messageFwdHeader3 = qh7Var6.k.fwd_from;
                                            String str7 = messageFwdHeader3.from_name;
                                            if (str7 == null || (str3 = qh7Var2.k.fwd_from.from_name) == null) {
                                                TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                                if (peer2 != null && qh7Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (im3.n(qh7Var6.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (im3.n(qh7Var6.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (wx1Var.e != null) {
                                            long d12 = qh7Var6.d1();
                                            boolean z24 = (d12 != qh7Var2.d1() || qh7Var2.K3() || qh7Var6.K3()) ? false : true;
                                            if (!z6 && z24 && d12 < 0 && wx1Var.e.megagroup && wx1Var.k4 != 9) {
                                                z24 = false;
                                            }
                                            if (z24 && wx1Var.a8()) {
                                                TLRPC.TL_forumTopic tL_forumTopic = qh7Var2.j1;
                                                if (tL_forumTopic == null) {
                                                    i12 = ((e) wx1Var).currentAccount;
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = qh7.i2(i12, qh7Var2.k, true, false);
                                                } else {
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = tL_forumTopic.id;
                                                }
                                                TLRPC.TL_forumTopic tL_forumTopic2 = qh7Var6.j1;
                                                if (tL_forumTopic2 == null) {
                                                    i11 = ((e) wx1Var).currentAccount;
                                                    z16 = z24;
                                                    j3 = qh7.i2(i11, qh7Var6.k, z17, z18);
                                                } else {
                                                    z16 = z24;
                                                    j3 = tL_forumTopic2.id;
                                                }
                                            } else {
                                                z16 = z24;
                                            }
                                            equals = z16;
                                            z7 = equals;
                                            if (im3.n(qh7Var6.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (lvc.D(wx1Var.f) || lvc.B(wx1Var.f)) {
                                                if (!qh7Var2.j4() && !qh7Var6.j4()) {
                                                }
                                                z7 = false;
                                                if (im3.n(qh7Var6.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (wx1Var.k4 == 7) {
                                                }
                                                if (im3.n(qh7Var6.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (im3.n(qh7Var6.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (im3.n(qh7Var6.k.guestchat_via_from) != im3.n(qh7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                }
                            } else {
                                z15 = true;
                                if (z15) {
                                }
                                if (z7) {
                                }
                            }
                        }
                        z15 = false;
                        if (z15) {
                        }
                        if (z7) {
                        }
                    }
                    if (fh2.T(wx1Var.e) && wx1Var.e.megagroup && qh7Var2.d1() <= 0 && (messageFwdHeader = qh7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (message = qh7Var2.k) != null && message.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z25 = false;
                    qh7Var2.u6(false);
                    if (A7 != null) {
                        ArrayList arrayList8 = A7.d;
                        int i28 = 0;
                        while (i28 < arrayList8.size()) {
                            ((qh7) arrayList8.get(i28)).u6(z25);
                            i28++;
                            z25 = false;
                        }
                    }
                    if (!wx1Var.yb) {
                        z10 = z5;
                        z11 = z7;
                    } else {
                        if (A7 != null) {
                            z12 = true;
                            z10 = false;
                            z11 = false;
                            dg2Var.setShowTopic(z12);
                            dg2Var.M3(qh7Var2, A7, z10, z11, z9, z23);
                            dg2Var.setSpoilersSuppressed(wx1Var.E0.getScrollState() == 0);
                            dg2Var.setHighlighted(wx1Var.j8 == Integer.MAX_VALUE && qh7Var2.i1() == wx1Var.j8);
                            if (dg2Var.D6) {
                                if (wx1Var.n8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    dg2Var.I3(true, wx1Var.q8, wx1Var.n8, wx1Var.l8 || currentTimeMillis - wx1Var.m8 < 200);
                                    if (wx1Var.l8) {
                                        wx1Var.m8 = currentTimeMillis;
                                    }
                                    wx1Var.l8 = false;
                                } else {
                                    Integer num = wx1Var.o8;
                                    if (num != null) {
                                        dg2Var.G3(num.intValue());
                                    } else {
                                        byte[] bArr = wx1Var.p8;
                                        if (bArr != null) {
                                            dg2Var.E3(bArr);
                                        }
                                    }
                                }
                                if (wx1Var.j8 != Integer.MAX_VALUE) {
                                    wx1Var.Rc();
                                }
                                indexOf = arrayList3.indexOf(qh7Var2);
                                if (indexOf != -1) {
                                    if (qh7Var2.D == 5 && (sVar = wx1Var.u3) != null && sVar.getTextureView() != null) {
                                        vo1 vo1Var = wx1Var.M7;
                                        if (vo1Var != null) {
                                            cn.r(vo1Var);
                                            wx1Var.M7 = null;
                                        }
                                        dg2Var.getViewTreeObserver().addOnPreDrawListener(new cw1(this, dg2Var, (byte) 0));
                                    } else if ((qh7Var2.W2() && !qh7Var2.S2()) || ((mh7Var = qh7Var2.N1) != null && mh7Var.h)) {
                                        if (!qh7Var2.N1.h || (ju1Var = wx1Var.e0) == null || ju1Var.P0 == null) {
                                            dg2Var.getViewTreeObserver().addOnPreDrawListener(new cw1(this, dg2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) wx1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) wx1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) wx1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                uu1 uu1Var = wx1Var.H1;
                                                int currentHeight = measuredHeight + (uu1Var != null ? uu1Var.getCurrentHeight() : 0);
                                                hu1 hu1Var = wx1Var.I1;
                                                int currentHeight2 = currentHeight + (hu1Var != null ? hu1Var.getCurrentHeight() : 0);
                                                z13 = ((e) wx1Var).inPreviewMode;
                                                i10 = (z13 ? cn.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + wx1Var.Y9;
                                            float height = wx1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            qj7 qj7Var = wx1Var.e0.P0;
                                            Rect rect = qj7Var.B0;
                                            if (!qj7Var.x0) {
                                                qj7Var.r = true;
                                                qj7Var.x0 = true;
                                                hj7 hj7Var = qj7Var.a0;
                                                if (hj7Var != null) {
                                                    hj7Var.invalidate();
                                                }
                                                e22 e22Var = qj7Var.Z;
                                                if (e22Var != null) {
                                                    e22Var.invalidate();
                                                }
                                                if (qj7Var.T != null) {
                                                    qj7Var.y0 = dg2Var;
                                                    dg2Var.setVisibility(4);
                                                    qj7Var.z0 = f;
                                                    qj7Var.A0 = height;
                                                    dg2 dg2Var2 = qj7Var.T;
                                                    dg2 dg2Var3 = qj7Var.y0;
                                                    dg2Var2.l6 = dg2Var3.l6;
                                                    dg2Var2.u6 = dg2Var3.u6;
                                                    dg2Var2.n6 = dg2Var3.n6;
                                                    dg2Var2.p6 = dg2Var3.p6;
                                                    dg2Var2.r6 = dg2Var3.r6;
                                                    dg2Var2.t6 = dg2Var3.t6;
                                                    dg2Var2.L3(dg2Var.getMessageObject(), null, dg2Var.U2(), dg2Var.V2(), dg2Var.L2());
                                                    kg2 transitionParams = qj7Var.T.getTransitionParams();
                                                    transitionParams.h = qj7Var.T.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.N1 = 0.0f;
                                                    if (qj7Var.T.getTransitionParams().E0.left == qj7Var.T.getBackgroundDrawableLeft() && rect2.top == qj7Var.T.getBackgroundDrawableTop() && rect2.bottom == qj7Var.T.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(qj7Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(qj7Var.T.getBackgroundDrawableTop() - rect2.top);
                                                        if (dg2Var.getMessageObject().a4()) {
                                                            rect.left = -(qj7Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = qj7Var.T.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i29 = qj7Var.T.ad;
                                                } else {
                                                    b = 1;
                                                }
                                                qj7Var.c(new bj7(qj7Var, b), false);
                                                qj7Var.I.invalidate();
                                                v28.f(qj7Var.c).n(qj7Var, v28.A3);
                                            }
                                            wx1Var.e0.P0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    ju1 ju1Var2 = wx1Var.e0;
                                    Runnable runnable = ju1Var2.j0;
                                    if (runnable != null) {
                                        cn.r(runnable);
                                        z14 = true;
                                        ju1Var2.k0 = true;
                                        ju1Var2.j0.run();
                                        ju1Var2.j0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    wx1Var.e0.U0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(qh7Var2.I0())) {
                                    hashMap.remove(qh7Var2.I0());
                                    vt1Var = wx1Var.F0;
                                    if (vt1Var != null) {
                                        ce2 ce2Var = wx1Var.l1;
                                        vt1Var.O = vo9Var;
                                        vt1Var.P = ce2Var;
                                        r13 = 0;
                                        vt1Var.N = false;
                                        if (dg2Var.Nb) {
                                            dg2Var.Nb = r13;
                                            dg2Var.setVisibility(r13);
                                        }
                                        wx1Var.hc(dg2Var);
                                    }
                                }
                                r13 = 0;
                                if (dg2Var.Nb) {
                                }
                                wx1Var.hc(dg2Var);
                            }
                            if (wx1Var.k4 == 7 && wx1Var.N3 != null && (str2 = wx1Var.M3) != null) {
                                dg2Var.H3(str2);
                            }
                            if (wx1Var.j8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(qh7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(qh7Var2.I0());
                                vt1Var = wx1Var.F0;
                                if (vt1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (dg2Var.Nb) {
                            }
                            wx1Var.hc(dg2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    dg2Var.setShowTopic(z12);
                    dg2Var.M3(qh7Var2, A7, z10, z11, z9, z23);
                    dg2Var.setSpoilersSuppressed(wx1Var.E0.getScrollState() == 0);
                    dg2Var.setHighlighted(wx1Var.j8 == Integer.MAX_VALUE && qh7Var2.i1() == wx1Var.j8);
                    if (dg2Var.D6) {
                    }
                    if (wx1Var.k4 == 7) {
                        dg2Var.H3(str2);
                    }
                    if (wx1Var.j8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(qh7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (dg2Var.Nb) {
                    }
                    wx1Var.hc(dg2Var);
                }
                z3 = false;
                dg2Var.w6 = z3;
                i5 = wx1Var.k4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                dg2Var.z6 = j;
                if (i5 == 7) {
                }
                dg2Var.A6 = lvc.B(wx1Var.f);
                dg2Var.B6 = wx1Var.k4 == 2;
                dg2Var.e7 = wx1Var.X7();
                dg2Var.f7 = wx1Var.m8();
                dg2Var.g7 = wx1Var.l8();
                dg2Var.h7 = wx1Var.t7();
                dg2Var.i7 = wx1Var.u7();
                if (qh7Var2.C4()) {
                }
                int i222 = i15 + 2;
                if (A7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i222);
                if (qh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                i8 = i7;
                arrayList2 = arrayList;
                z8 = z4;
                i9 = i8 - this.N;
                if (i9 >= 0) {
                }
                z9 = true;
                int i272 = this.N;
                if (i15 == i272) {
                }
                if (d == vo9Var.f) {
                }
                if (fh2.T(wx1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z252 = false;
                qh7Var2.u6(false);
                if (A7 != null) {
                }
                if (!wx1Var.yb) {
                }
                z12 = true;
                dg2Var.setShowTopic(z12);
                dg2Var.M3(qh7Var2, A7, z10, z11, z9, z23);
                dg2Var.setSpoilersSuppressed(wx1Var.E0.getScrollState() == 0);
                dg2Var.setHighlighted(wx1Var.j8 == Integer.MAX_VALUE && qh7Var2.i1() == wx1Var.j8);
                if (dg2Var.D6) {
                }
                if (wx1Var.k4 == 7) {
                }
                if (wx1Var.j8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(qh7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (dg2Var.Nb) {
                }
                wx1Var.hc(dg2Var);
            }
        }
        z2 = false;
        dg2Var.v6 = z2;
        if (wx1Var.k4 == 0) {
        }
        z3 = false;
        dg2Var.w6 = z3;
        i5 = wx1Var.k4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        dg2Var.z6 = j;
        if (i5 == 7) {
        }
        dg2Var.A6 = lvc.B(wx1Var.f);
        dg2Var.B6 = wx1Var.k4 == 2;
        dg2Var.e7 = wx1Var.X7();
        dg2Var.f7 = wx1Var.m8();
        dg2Var.g7 = wx1Var.l8();
        dg2Var.h7 = wx1Var.t7();
        dg2Var.i7 = wx1Var.u7();
        if (qh7Var2.C4()) {
        }
        int i2222 = i15 + 2;
        if (A7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2222);
        if (qh7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
        }
        i8 = i7;
        arrayList2 = arrayList;
        z8 = z4;
        i9 = i8 - this.N;
        if (i9 >= 0) {
        }
        z9 = true;
        int i2722 = this.N;
        if (i15 == i2722) {
        }
        if (d == vo9Var.f) {
        }
        if (fh2.T(wx1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2522 = false;
        qh7Var2.u6(false);
        if (A7 != null) {
        }
        if (!wx1Var.yb) {
        }
        z12 = true;
        dg2Var.setShowTopic(z12);
        dg2Var.M3(qh7Var2, A7, z10, z11, z9, z23);
        dg2Var.setSpoilersSuppressed(wx1Var.E0.getScrollState() == 0);
        dg2Var.setHighlighted(wx1Var.j8 == Integer.MAX_VALUE && qh7Var2.i1() == wx1Var.j8);
        if (dg2Var.D6) {
        }
        if (wx1Var.k4 == 7) {
        }
        if (wx1Var.j8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(qh7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (dg2Var.Nb) {
        }
        wx1Var.hc(dg2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [ct0, zv1] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        aw1 aw1Var;
        int i4;
        View view2;
        int i5;
        ee2 ee2Var = ee2.P[i];
        ee2 ee2Var2 = ee2.a;
        wx1 wx1Var = this.U;
        if (ee2Var == ee2Var2) {
            i5 = ((e) wx1Var).currentAccount;
            dg2 dg2Var = new dg2(this.h, i5, true, wx1Var.kb, wx1Var.Ma);
            dg2Var.setResourcesProvider(wx1Var.Ma);
            gx1 gx1Var = wx1Var.Ed;
            if (gx1Var == null) {
                gx1Var = new gx1(wx1Var);
                wx1Var.Ed = gx1Var;
            }
            dg2Var.setDelegate(gx1Var);
            dg2Var.vc = wx1Var.Yc;
            view = dg2Var;
            if (wx1Var.h == null) {
                dg2Var.setAllowAssistant(true);
                view = dg2Var;
            }
        } else {
            boolean b = ee2Var.b();
            Context context = this.h;
            if (b) {
                do1 z = do1.z(context, ee2Var, true, wx1Var.Ma);
                z.setAlwaysVisibleToUser(true);
                z.setInvalidateColors(true);
                z.setDelegate(new yv1(this));
                view = z;
            } else {
                if (ee2Var == ee2.c) {
                    oj2 oj2Var = new oj2(context, wx1Var.Ma);
                    view2 = oj2Var;
                    if (!xwa.B0) {
                        f8c.X(oj2Var.getTextView(), d7c.qf, wx1Var.Ma);
                        f8c.x(oj2Var.getBackgroundLayout(), oj2Var.getBackgroundLayout().getBackground(), d7c.rf, wx1Var.Ma, PorterDuff.Mode.MULTIPLY);
                        view2 = oj2Var;
                    }
                } else {
                    if (ee2Var == ee2.d) {
                        i4 = ((e) wx1Var).currentAccount;
                        ?? zv1Var = new zv1(this, context, i4, wx1Var.Ma);
                        zv1Var.setDelegate(new ye1((Object) this, (byte) 12));
                        aw1Var = zv1Var;
                    } else if (ee2Var == ee2.e) {
                        view2 = new gf2(context, wx1Var.Ma);
                    } else if (ee2Var == ee2.h) {
                        i3 = ((e) wx1Var).currentAccount;
                        view2 = new gvc(i3, wx1Var.Ma, context);
                    } else if (ee2Var == ee2.n) {
                        view2 = new do1(wx1Var.Ma, context, false);
                    } else if (ee2Var == ee2.r) {
                        i2 = ((e) wx1Var).currentAccount;
                        aw1Var = new aw1(this, context, i2, wx1Var.Ma);
                    } else if (ee2Var == ee2.s) {
                        lg2 lg2Var = new lg2(context, wx1Var.Ma);
                        gx1 gx1Var2 = wx1Var.Ed;
                        if (gx1Var2 == null) {
                            gx1Var2 = new gx1(wx1Var);
                            wx1Var.Ed = gx1Var2;
                        }
                        lg2Var.setDelegate(gx1Var2);
                        view2 = lg2Var;
                    } else {
                        view = null;
                    }
                    view = aw1Var;
                }
                view = view2;
            }
        }
        return jz6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(vo9 vo9Var) {
        TLRPC.Message message;
        boolean z;
        boolean z2;
        a aVar;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        String c2;
        np7 np7Var;
        wx1 wx1Var = this.U;
        View view = vo9Var.a;
        if (lje.c(view)) {
            wx1Var.V7();
        }
        boolean z8 = view instanceof dg2;
        boolean z9 = true;
        if (z8) {
            dg2 dg2Var = (dg2) view;
            qh7 messageObject = dg2Var.getMessageObject();
            dg2Var.e7 = wx1Var.X7();
            dg2Var.f7 = wx1Var.m8();
            dg2Var.g7 = wx1Var.l8();
            dg2Var.h7 = wx1Var.t7();
            dg2Var.i7 = wx1Var.u7();
            dg2Var.Z3(-1, true, false);
            qh7 qh7Var = wx1Var.Z3;
            if (qh7Var != null && qh7Var.U(messageObject)) {
                dg2Var.Z3(wx1Var.a4 ? 1 : 0, false, false);
            }
            if (messageObject.Q2() && (c2 = messageObject.c2()) != null && (np7Var = (np7) wx1Var.getMessagesController().H3.get(c2.replace("️", ""))) != null) {
                MediaController mediaController = wx1Var.getMediaController();
                k5 accountInstance = wx1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new gi((Object) mediaController, (Object) np7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.u6(false)) {
                dg2Var.M3(messageObject, dg2Var.getCurrentMessagesGroup(), dg2Var.U2(), dg2Var.V2(), dg2Var.L2(), dg2Var.P2());
            } else {
                lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((qh7) arrayList.get(i)).u6(false);
                    }
                }
            }
            aVar = ((e) wx1Var).actionBar;
            if (aVar.E() || wx1Var.j8()) {
                wx1Var.l8 = false;
                wx1Var.m8 = 0L;
                wx1Var.n8 = null;
                ArrayList arrayList2 = wx1Var.t4;
                dg2Var.y3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = qh7.E0(messageObject.k) == wx1Var.p6 ? 0 : 1;
                if (wx1Var.s6[i2].indexOfKey(messageObject.i1()) >= 0) {
                    wx1Var.Ob(messageObject, dg2Var, i2, false);
                    z3 = true;
                } else {
                    dg2Var.setDrawSelectionBackground(false);
                    dg2Var.A3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                dg2Var.setDrawSelectionBackground(false);
                dg2Var.A3(false, false, false);
                dg2Var.y3(false, false);
                z5 = false;
                z4 = false;
            }
            dg2Var.z3(!z4, z4 && z5);
            if (wx1Var.k4 != 7 || wx1Var.N3 == null || (str = wx1Var.M3) == null) {
                mu1 mu1Var = wx1Var.k3;
                if (mu1Var != null && mu1Var.getVisibility() == 0) {
                    if (wx1Var.getMediaDataController().f1[qh7.E0(messageObject.k) == wx1Var.h7 ? (char) 1 : (char) 0].indexOfKey(messageObject.i1()) >= 0 && wx1Var.getMediaDataController().h1 != null) {
                        dg2Var.H3(wx1Var.getMediaDataController().h1);
                    }
                }
                dg2Var.H3(null);
            } else {
                dg2Var.H3(str);
            }
            z6 = ((e) wx1Var).inPreviewMode;
            if (!z6 || !dg2Var.D6) {
                if (wx1Var.j8 != Integer.MAX_VALUE) {
                    if (dg2Var.getMessageObject() == null || dg2Var.getMessageObject().i1() != wx1Var.j8) {
                        if (dg2Var.getCurrentMessagesGroup() != null) {
                            lh7 currentMessagesGroup2 = dg2Var.getCurrentMessagesGroup();
                            int i3 = wx1Var.j8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                qh7 qh7Var2 = (qh7) arrayList3.get(i4);
                                if (qh7Var2 == null || qh7Var2.i1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    dg2Var.setHighlighted(z7);
                    if (dg2Var.D6) {
                        if (wx1Var.n8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!dg2Var.I3(true, wx1Var.q8, wx1Var.n8, wx1Var.l8 || currentTimeMillis - wx1Var.m8 < 200) && wx1Var.k8) {
                                b61.b0(wx1Var).Q(R.raw.error, 36, uo6.M0(2131745999, null)).k(true);
                            }
                            wx1Var.k8 = false;
                            if (wx1Var.l8) {
                                wx1Var.m8 = currentTimeMillis;
                            }
                            wx1Var.l8 = false;
                        } else {
                            Integer num = wx1Var.o8;
                            if (num != null) {
                                dg2Var.G3(num.intValue());
                            } else {
                                byte[] bArr = wx1Var.p8;
                                if (bArr != null) {
                                    dg2Var.E3(bArr);
                                }
                            }
                        }
                    }
                    if (wx1Var.j8 != Integer.MAX_VALUE) {
                        wx1Var.Rc();
                    }
                }
                z7 = false;
                dg2Var.setHighlighted(z7);
                if (dg2Var.D6) {
                }
                if (wx1Var.j8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof do1) {
            do1 do1Var = (do1) view;
            do1Var.H = wx1Var.X7();
            do1Var.L = wx1Var.m8();
            do1Var.M = wx1Var.u7();
        } else if (view instanceof oj2) {
            ((oj2) view).getTextView().setTranslationX(wx1Var.u7() / 2.0f);
        }
        int b = vo9Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        qh7 qh7Var3 = (qh7) (this.P ? this.Q : this.R ? this.T : wx1Var.Q6).get(b - i5);
        if (qh7Var3 == null || (message = qh7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) wx1Var).inPreviewMode;
        if (!z && wx1Var.k4 == 0 && !qh7.d5(qh7Var3.k) && !qh7Var3.s4()) {
            int i6 = wx1Var.H6 - 1;
            wx1Var.H6 = i6;
            if (i6 <= 0) {
                wx1Var.H6 = 0;
                wx1Var.I6 = true;
                wx1Var.yc(false);
            } else {
                wx1Var.C1.c(2, i6, true);
            }
            wx1Var.getMessagesController().A3(fh2.T(wx1Var.e) ? wx1Var.e.id : 0L, qh7Var3.i1(), wx1Var.p6);
            qh7Var3.k.media_unread = false;
        }
        if (z8) {
            dg2 dg2Var2 = (dg2) view;
            z2 = ((e) wx1Var).inPreviewMode;
            if (z2) {
                dg2Var2.setHighlighted(true);
            } else {
                dg2Var2.D3();
            }
        }
    }
}
