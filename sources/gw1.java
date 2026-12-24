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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gw1 extends xn9 {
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
    public final /* synthetic */ yx1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public gw1(yx1 yx1Var, Context context) {
        this.U = yx1Var;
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
        TLRPC.User user = yx1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final void F(boolean z) {
        yx1 yx1Var = this.U;
        if (uwc.w(yx1Var.f)) {
            if (z) {
                yx1Var.Cd = true;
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

    public final void H(fi7 fi7Var) {
        yx1 yx1Var = this.U;
        int childCount = yx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yx1Var.E0.getChildAt(i);
            if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                if (eg2Var.getMessageObject() == fi7Var) {
                    eg2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        yx1 yx1Var = this.U;
        return uwc.x(yx1Var.f) && yx1Var.c() == 0 && !yx1Var.Cd && yx1Var.k4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        yx1 yx1Var = this.U;
        ArrayList arrayList = yx1Var.Q6;
        if (g41.a) {
            tk4.b("notify data set changed fragmentOpened=" + yx1Var.k6);
        }
        if (z && yx1Var.k6) {
            ep9 itemAnimator = yx1Var.E0.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            yx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            fi7 fi7Var = (fi7) arrayList.get(size);
            if (fi7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = fi7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = yx1Var.Y6;
        if ((zArr[0] && (yx1Var.h7 == 0 || zArr[1])) || z2) {
            z3 = ((e) yx1Var).fragmentBeginToShow;
            yx1Var.d5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        fi7 messageObject;
        if (g41.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            dg9.s(z ? " with thanos effect" : "", sb);
        }
        yx1 yx1Var = this.U;
        z2 = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (z2) {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            vt1Var.setItemAnimator(null);
        }
        if (z && yx1Var.F0 != null) {
            ep9 itemAnimator2 = yx1Var.E0.getItemAnimator();
            xt1 xt1Var2 = yx1Var.F0;
            if (itemAnimator2 == xt1Var2) {
                vp9 N = yx1Var.E0.N(i);
                if (N == null) {
                    xt1Var2.getClass();
                } else {
                    xt1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof eg2) && (messageObject = ((eg2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        yx1 yx1Var = this.U;
        ArrayList arrayList = yx1Var.Q6;
        if (yx1Var.G0 == null || this.P || this.R) {
            return;
        }
        int i3 = 0;
        if (!yx1Var.V4 && yx1Var.h8 != null) {
            int childCount = yx1Var.E0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = yx1Var.E0.getChildAt(i4);
                if (childAt instanceof eg2) {
                    fi7 messageObject = ((eg2) childAt).getMessageObject();
                    fi7 fi7Var = yx1Var.h8;
                    if (messageObject == fi7Var) {
                        if (arrayList.indexOf(fi7Var) >= 0) {
                            i2 = arrayList.indexOf(yx1Var.h8) + this.N;
                            i3 = yx1Var.o7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            yx1Var.G0.g1(i2, i3);
        }
    }

    public final eg2 M(fi7 fi7Var, boolean z, boolean z2) {
        yx1 yx1Var = this.U;
        if (z) {
            int childCount = yx1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = yx1Var.E0.getChildAt(i);
                if (childAt instanceof eg2) {
                    eg2 eg2Var = (eg2) childAt;
                    if (eg2Var.getMessageObject() == fi7Var && TextUtils.equals(eg2Var.F5, eg2Var.W5.k.post_author)) {
                        eg2Var.M3(fi7Var, eg2Var.getCurrentMessagesGroup(), eg2Var.U2(), eg2Var.V2(), eg2Var.L2(), eg2Var.P2());
                        return eg2Var;
                    }
                }
                i++;
                fi7Var = fi7Var;
            }
        }
        fi7 fi7Var2 = fi7Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : yx1Var.Q6).indexOf(fi7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = yx1.Zd;
        yx1.Zd = i2 + 1;
        fi7Var2.m1 = i2;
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
        TLRPC.PeerSettings E1;
        TLRPC.PeerSettings E12;
        int i2;
        yx1 yx1Var = this.U;
        boolean[] zArr = yx1Var.Y6;
        this.r = 0;
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : yx1Var.Q6;
        if (yx1Var.k4 == 3 && yx1Var.xb) {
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
            TLRPC.User user4 = yx1Var.f;
            if (user4 != null && !uwc.v(user4) && !uwc.B(yx1Var.f)) {
                TLRPC.PeerSettings E13 = yx1Var.getMessagesController().E1(yx1Var.f.id);
                int i4 = pwc.U;
                if (E13 != null && ((E13.phone_country != null || E13.registration_month != null) && !pq7.N2(yx1Var.f) && yx1Var.k4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (uwc.B(yx1Var.f) || ((user = yx1Var.f) != null && user.bot && !pq7.N2(user) && yx1Var.k4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.R) {
            boolean[] zArr2 = yx1Var.a7;
            if (((!zArr2[0] || (yx1Var.h7 != 0 && !zArr2[1])) && !yx1Var.b7) || yx1Var.Kb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.J = i7;
                int i8 = this.r;
                this.N = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.O = size;
                user2 = yx1Var.f;
                if (user2 != null && !uwc.v(user2) && !uwc.B(yx1Var.f)) {
                    E1 = yx1Var.getMessagesController().E1(yx1Var.f.id);
                    int i9 = pwc.U;
                    if (E1 != null && ((E1.phone_country != null || E1.registration_month != null) && !pq7.N2(yx1Var.f) && yx1Var.k4 == 0 && zArr[0])) {
                        E12 = yx1Var.getMessagesController().E1(yx1Var.f.id);
                        i2 = E12.name_change_date;
                        if (i2 != 0) {
                            int i10 = E12.photo_change_date;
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
                                i = yx1Var.k4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !vi9.g(yx1Var.j4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.R ? !(zArr[0] && (yx1Var.h7 == 0 || zArr[1])) && (cn.S1() || yx1Var.z4 || yx1Var.f != null) : !this.S) {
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
                        if (E12.photo_change_date != 0) {
                            int i17 = this.r;
                            this.r = i17 + 1;
                            this.K = i17;
                        }
                        int i132 = this.r;
                        this.r = i132 + 1;
                        this.H = i132;
                        i = yx1Var.k4;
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
                if ((!uwc.B(yx1Var.f) || ((user3 = yx1Var.f) != null && user3.bot && !pq7.N2(user3) && yx1Var.k4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = yx1Var.k4;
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
        user2 = yx1Var.f;
        if (user2 != null) {
            E1 = yx1Var.getMessagesController().E1(yx1Var.f.id);
            int i92 = pwc.U;
            if (E1 != null) {
                E12 = yx1Var.getMessagesController().E1(yx1Var.f.id);
                i2 = E12.name_change_date;
                if (i2 != 0) {
                }
                if (E12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.H = i1322;
                i = yx1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        if (!uwc.B(yx1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = yx1Var.k4;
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

    @Override // zo9
    public final int b() {
        this.y = -5;
        yx1 yx1Var = this.U;
        mv6 mv6Var = yx1Var.B8;
        if (yx1Var.i6.get(yx1Var.w4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = yx1Var.f;
        if (user == null || !user.bot || yx1Var.k4 != 0 || ((mv6Var.m() <= 0 || (((TL_bots.BotInfo) mv6Var.f(yx1Var.f.id)).description == null && ((TL_bots.BotInfo) mv6Var.f(yx1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) mv6Var.f(yx1Var.f.id)).description_document == null)) && !uwc.B(yx1Var.f) && !uwc.w(yx1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // zo9
    public final long c(int i) {
        yx1 yx1Var = this.U;
        if (yx1Var.i6.get(yx1Var.w4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : yx1Var.Q6;
        if (i >= this.N && i < this.O) {
            return ((fi7) arrayList.get(i - r1)).m1;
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

    @Override // zo9
    public final int d(int i) {
        yx1 yx1Var = this.U;
        if (yx1Var.i6.get(yx1Var.w4, 0) != 0 && i == this.y) {
            fe2 fe2Var = fe2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            fe2 fe2Var2 = fe2.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return fe2.c((fi7) (this.P ? this.Q : this.R ? this.T : yx1Var.Q6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            fe2 fe2Var3 = fe2.a;
            return 3;
        }
        if (i == this.H) {
            fe2 fe2Var4 = fe2.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            fe2 fe2Var5 = fe2.a;
            return 7;
        }
        if (i == this.M) {
            fe2 fe2Var6 = fe2.a;
            return 8;
        }
        fe2 fe2Var7 = fe2.a;
        return 4;
    }

    @Override // xn9, zo9
    public final void f() {
        J(false);
    }

    @Override // xn9, zo9
    public final void g(int i) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item changed " + i);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        if (!z || yx1Var.g1) {
            yx1Var.E0.setItemAnimator(null);
        } else {
            ep9 itemAnimator = yx1Var.E0.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // xn9, zo9
    public final void i(int i) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item inserted " + i);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (z) {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            vt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // zo9
    public final void j(int i, int i2) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item moved" + i + ":" + i2);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (z) {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            vt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // xn9, zo9
    public final void m(int i, int i2) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item range changed " + i + ":" + i2);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (z) {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            vt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // xn9, zo9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        yx1 yx1Var = this.U;
        ArrayList arrayList = yx1Var.Q6;
        if (g41.a) {
            tk4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (z) {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            vt1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            fi7 fi7Var = (fi7) arrayList.get(i3 - i4);
            fi7 fi7Var2 = (fi7) arrayList.get((i3 - this.N) - 1);
            if ((yx1Var.e != null && fi7Var.d1() == fi7Var2.d1()) || (yx1Var.f != null && fi7Var.a4() == fi7Var2.a4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // xn9, zo9
    public final void q(int i, int i2) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item range removed" + i + ":" + i2);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (z) {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            vt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // xn9, zo9
    public final void s(int i) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item removed " + i);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (z) {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            vt1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.b5.containsKey(java.lang.Integer.valueOf(((fi7) r8.get(0)).i1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03a0, code lost:
    
        if (r4.k4 != 9) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0552, code lost:
    
        if (r4.k4 != 9) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x05e9, code lost:
    
        if (r9 != r18) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x061a, code lost:
    
        if (fi7.F1(r5.k.peer_id) == fi7.F1(r8.k.peer_id)) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x068d, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0634, code lost:
    
        if (r8.Y1() == r5.Y1()) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x068b, code lost:
    
        if (fi7.F1(r2) == fi7.F1(r5.k.fwd_from.from_id)) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x094f, code lost:
    
        if (r4.F0 == null) goto L562;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x03fc, code lost:
    
        if (r4.k4 != 9) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0427, code lost:
    
        if (fi7.F1(r5.k.peer_id) == fi7.F1(r8.k.peer_id)) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x049b, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x0499, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x0441, code lost:
    
        if (r8.Y1() == r5.Y1()) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x0497, code lost:
    
        if (fi7.F1(r9) == fi7.F1(r5.k.fwd_from.from_id)) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x079a  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0289  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v13 */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        dt0 dt0Var;
        int i2;
        int i3;
        int i4;
        fi7 fi7Var;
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
        xt1 xt1Var;
        bi7 bi7Var;
        lu1 lu1Var;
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
        View view = vp9Var.a;
        yx1 yx1Var = this.U;
        mv6 mv6Var = yx1Var.B8;
        ArrayList arrayList3 = yx1Var.O4;
        HashMap hashMap = yx1Var.P4;
        if (i == this.x || i == this.y) {
            dt0 dt0Var2 = (dt0) view;
            if (uwc.B(yx1Var.f)) {
                dt0Var = dt0Var2;
                dt0Var.b(false, 0L, xo6.M0(2131745826, null), null, null, null);
            } else {
                TLRPC.User user = yx1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = mv6Var.m() != 0 ? (TL_bots.BotInfo) mv6Var.f(yx1Var.f.id) : null;
                    boolean z21 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && uwc.v(yx1Var.f) && (userFull = yx1Var.y8) != null && userFull.bot_manager_id != 0 && yx1Var.f.bot_can_edit;
                    TLRPC.User user2 = yx1Var.f;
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
                        i2 = ((e) yx1Var).currentAccount;
                        str = km3.k(i2, yx1Var.y8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    dt0Var = dt0Var2;
                    dt0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    dt0Var = dt0Var2;
                    dt0Var.b(false, 0L, xo6.M0(2131743063, null), null, null, null);
                }
            }
            yx1Var.Zc(dt0Var);
            return;
        }
        if (i == this.M) {
            ((nr0) view).setDialogId(yx1Var.a());
            return;
        }
        if (i == this.H) {
            pwc pwcVar = (pwc) view;
            TLRPC.EncryptedChat encryptedChat = yx1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : yx1Var.a();
            pwcVar.b(a, yx1Var.getMessagesController().E1(a));
            return;
        }
        if (i == this.J || i == this.I) {
            ((hf2) view).setProgressVisible(yx1Var.f7 > 1);
            return;
        }
        if (i == this.L) {
            if (yx1Var.getMessagesController().E1(yx1Var.a()) != null) {
                ((fo1) view).setCustomText(xo6.a0(null, null, 2131751717, xo6.N(yx1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.K) {
            if (yx1Var.getMessagesController().E1(yx1Var.a()) != null) {
                ((fo1) view).setCustomText(xo6.a0(null, null, 2131751716, xo6.N(yx1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            fo1 fo1Var = (fo1) view;
            yx1Var.c6();
            fo1Var.setMessageObject(yx1Var.b4);
            int i15 = yx1Var.k4;
            if (i15 == 3) {
                fo1Var.setCustomText(xo6.M0(2131745453, null));
            } else if (i15 == 5) {
                fo1Var.setCustomText(xo6.M0(2131752614, null));
            } else if (i15 == 9) {
                fo1Var.setCustomText(xo6.M0(2131742236, null));
            }
            fo1Var.setAlpha(1.0f);
            fo1Var.setSpoilersSuppressed(yx1Var.E0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            fo1 fo1Var2 = (fo1) view;
            yx1Var.d6();
            fo1Var2.setMessageObject(yx1Var.c4);
            fo1Var2.setCustomText(xo6.M0(2131742237, null));
            fo1Var2.setAlpha(1.0f);
            fo1Var2.setSpoilersSuppressed(yx1Var.E0.getScrollState() != 0);
            return;
        }
        int i16 = this.N;
        if (i < i16 || i >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : yx1Var.Q6;
        fi7 fi7Var2 = (fi7) arrayList4.get(i - i16);
        if (!(view instanceof eg2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof fo1)) {
                if (view instanceof qj2) {
                    qj2 qj2Var = (qj2) view;
                    qj2Var.setText(xo6.M0(2131743284, null));
                    qj2Var.getTextView().setTranslationX(yx1Var.u7() / 2.0f);
                    if (yx1Var.b8 != 0) {
                        yx1Var.b8 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((fi7Var2 == null || !fi7Var2.l0) && (i4 = (i3 = i + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                fi7 fi7Var3 = (fi7) arrayList5.get(i3 - this.N);
                if (fi7Var3 == null || !fi7Var3.l0) {
                    fi7Var = fi7Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.N;
                    fi7Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (fi7) arrayList5.get(i17 - this.N);
                }
                z = fi7Var == null || !(fi7Var2 == null || fi7Var.f2() == fi7Var2.f2());
            } else {
                z = false;
            }
            fo1 fo1Var3 = (fo1) view;
            fo1Var3.H = yx1Var.X7();
            fo1Var3.L = yx1Var.l8();
            fo1Var3.M = yx1Var.u7();
            fo1Var3.I = hh2.c0(yx1Var.e);
            fo1Var3.J = hh2.p0(yx1Var.e);
            fo1Var3.K = uwc.w(yx1Var.f);
            boolean z22 = fo1Var3.N != z;
            fo1Var3.N = z;
            fo1Var3.c0(fi7Var2, z22);
            fo1Var3.setAlpha(1.0f);
            fo1Var3.setShowTopic(true);
            fo1Var3.setSpoilersSuppressed(yx1Var.E0.getScrollState() != 0);
            return;
        }
        eg2 eg2Var = (eg2) view;
        ai7 A7 = yx1Var.A7(fi7Var2);
        eg2Var.l6 = yx1Var.e != null || uwc.D(yx1Var.f) || uwc.B(yx1Var.f) || yx1Var.k4 == 7;
        eg2Var.y.a(false, false);
        eg2Var.m6 = uwc.w(yx1Var.f);
        eg2Var.y6 = yx1Var.i8();
        int i19 = yx1Var.k4;
        eg2Var.n6 = i19 == 3;
        eg2Var.o6 = i19 == 3 && yx1Var.xb;
        TLRPC.User user3 = yx1Var.f;
        eg2Var.p6 = user3 != null && user3.bot;
        eg2Var.q6 = hh2.T(yx1Var.e) && yx1Var.e.megagroup;
        eg2Var.r6 = hh2.c0(yx1Var.e);
        eg2Var.s6 = hh2.p0(yx1Var.e);
        eg2Var.t6 = hh2.c0(yx1Var.e) && yx1Var.B4 && yx1Var.c() == 1;
        eg2Var.u6 = (yx1Var.w4 != 0 || (eg2Var.r6 && yx1Var.B4)) && !eg2Var.s6;
        int i20 = yx1Var.k4;
        if (i20 != 1 && i20 != 9 && hh2.T(yx1Var.e)) {
            TLRPC.Chat chat = yx1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                eg2Var.v6 = z2;
                if (yx1Var.k4 == 0) {
                    if (!yx1Var.b5.containsKey(Integer.valueOf(fi7Var2.i1()))) {
                        if (A7 != null) {
                            ArrayList arrayList6 = A7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    eg2Var.w6 = z3;
                    i5 = yx1Var.k4;
                    if (i5 != 1 || i5 == 9 || (chatFull = yx1Var.x8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    eg2Var.z6 = j;
                    if (i5 == 7 || yx1Var.h4 != 1) {
                        eg2Var.A6 = uwc.B(yx1Var.f);
                    } else {
                        eg2Var.A6 = uwc.A(fi7.E0(fi7Var2.k));
                    }
                    eg2Var.B6 = yx1Var.k4 == 2;
                    eg2Var.e7 = yx1Var.X7();
                    eg2Var.f7 = yx1Var.l8();
                    eg2Var.g7 = yx1Var.k8();
                    eg2Var.h7 = yx1Var.t7();
                    eg2Var.i7 = yx1Var.u7();
                    if (fi7Var2.C4()) {
                        cn.L(eg2Var, new wd((byte) 10));
                    }
                    int i21 = i + 2;
                    if (A7 != null) {
                        ArrayList arrayList7 = A7.e;
                        xh7 e = A7.e(fi7Var2);
                        int i22 = -100;
                        if (e == null) {
                            z4 = false;
                            z5 = false;
                            z20 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (A7.i) {
                            i22 = arrayList7.indexOf(e) + i + 1;
                            i6 = arrayList7.indexOf(e) + (i - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z20 = false;
                            z6 = false;
                        } else {
                            if ((e.l & 4) != 0) {
                                i14 = A7.n ? arrayList7.indexOf(e) + (i - arrayList7.size()) : arrayList7.indexOf(e) + i + 1;
                                z20 = false;
                                z6 = false;
                            } else {
                                z20 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((e.l & 8) != 0) {
                                i22 = A7.n ? arrayList7.indexOf(e) + i + 1 : arrayList7.indexOf(e) + (i - arrayList7.size());
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            z5 = z4;
                            i6 = i22;
                            i22 = i14;
                        }
                        int i23 = i22;
                        z7 = z20;
                        i7 = i23;
                    } else {
                        i6 = i - 1;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                        i7 = i + 1;
                        z7 = false;
                    }
                    int d2 = d(i6);
                    d = d(i7);
                    d(i21);
                    if ((fi7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d2 == vp9Var.f) {
                        arrayList2 = arrayList;
                        fi7 fi7Var4 = (fi7) arrayList2.get(i6 - this.N);
                        z8 = z4;
                        if (fi7Var4.a4() == fi7Var2.a4()) {
                            if (yxa.B0) {
                                i13 = i7;
                                z19 = true;
                                z5 = (z19 || (!yx1Var.yb ? yx1Var.f8(fi7Var2, fi7Var4) : yx1Var.f8(fi7Var4, fi7Var2))) ? z19 : false;
                                if (z5) {
                                    TLRPC.Message message2 = fi7Var4.k;
                                    i8 = i13;
                                    if (message2 == null || message2.paid_message_stars <= 0) {
                                        if (fi7Var2.K3() || fi7Var4.K3()) {
                                            if (fi7Var2.K3() && fi7Var4.K3() && Math.abs(fi7Var4.k.fwd_from.date - fi7Var2.k.fwd_from.date) <= 300) {
                                                TLRPC.MessageFwdHeader messageFwdHeader2 = fi7Var4.k.fwd_from;
                                                String str6 = messageFwdHeader2.from_name;
                                                if (str6 == null || (str4 = fi7Var2.k.fwd_from.from_name) == null) {
                                                    TLRPC.Peer peer = messageFwdHeader2.from_id;
                                                    if (peer != null && fi7Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (km3.n(fi7Var4.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (yx1Var.e != null) {
                                            long d1 = fi7Var4.d1();
                                            z5 = d1 == fi7Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (yx1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (km3.n(fi7Var4.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!uwc.D(yx1Var.f) && !uwc.B(yx1Var.f)) {
                                                if (yx1Var.k4 == 7) {
                                                }
                                                if (km3.n(fi7Var4.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!fi7Var2.j4() && !fi7Var4.j4()) {
                                            }
                                            z5 = equals2;
                                            if (km3.n(fi7Var4.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (km3.n(fi7Var4.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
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
                        fi7 fi7Var5 = (fi7) arrayList2.get(i8 - this.N);
                        if (fi7Var5 != null && fi7Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.N;
                            fi7Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (fi7) arrayList2.get(i24 - this.N);
                        }
                        z9 = fi7Var5 == null || fi7Var5.f2() != fi7Var2.f2();
                    }
                    int i26 = this.N;
                    boolean z23 = i == i26;
                    if (d == vp9Var.f) {
                        fi7 fi7Var6 = (fi7) arrayList2.get(i8 - i26);
                        if (!(fi7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && fi7Var6.a4() == fi7Var2.a4()) {
                            if (yxa.B0) {
                                z15 = true;
                                z7 = (z15 || (!yx1Var.yb ? yx1Var.f8(fi7Var6, fi7Var2) : yx1Var.f8(fi7Var2, fi7Var6))) ? z15 : false;
                                if (z7) {
                                    if (fi7Var2.K3() || fi7Var6.K3()) {
                                        if (fi7Var2.K3() && fi7Var6.K3() && Math.abs(fi7Var2.k.fwd_from.date - fi7Var6.k.fwd_from.date) <= 300) {
                                            TLRPC.MessageFwdHeader messageFwdHeader3 = fi7Var6.k.fwd_from;
                                            String str7 = messageFwdHeader3.from_name;
                                            if (str7 == null || (str3 = fi7Var2.k.fwd_from.from_name) == null) {
                                                TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                                if (peer2 != null && fi7Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (km3.n(fi7Var6.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (km3.n(fi7Var6.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (yx1Var.e != null) {
                                            long d12 = fi7Var6.d1();
                                            boolean z24 = (d12 != fi7Var2.d1() || fi7Var2.K3() || fi7Var6.K3()) ? false : true;
                                            if (!z6 && z24 && d12 < 0 && yx1Var.e.megagroup && yx1Var.k4 != 9) {
                                                z24 = false;
                                            }
                                            if (z24 && yx1Var.Z7()) {
                                                TLRPC.TL_forumTopic tL_forumTopic = fi7Var2.j1;
                                                if (tL_forumTopic == null) {
                                                    i12 = ((e) yx1Var).currentAccount;
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = fi7.i2(i12, fi7Var2.k, true, false);
                                                } else {
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = tL_forumTopic.id;
                                                }
                                                TLRPC.TL_forumTopic tL_forumTopic2 = fi7Var6.j1;
                                                if (tL_forumTopic2 == null) {
                                                    i11 = ((e) yx1Var).currentAccount;
                                                    z16 = z24;
                                                    j3 = fi7.i2(i11, fi7Var6.k, z17, z18);
                                                } else {
                                                    z16 = z24;
                                                    j3 = tL_forumTopic2.id;
                                                }
                                            } else {
                                                z16 = z24;
                                            }
                                            equals = z16;
                                            z7 = equals;
                                            if (km3.n(fi7Var6.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (uwc.D(yx1Var.f) || uwc.B(yx1Var.f)) {
                                                if (!fi7Var2.j4() && !fi7Var6.j4()) {
                                                }
                                                z7 = false;
                                                if (km3.n(fi7Var6.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (yx1Var.k4 == 7) {
                                                }
                                                if (km3.n(fi7Var6.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (km3.n(fi7Var6.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (km3.n(fi7Var6.k.guestchat_via_from) != km3.n(fi7Var2.k.guestchat_via_from)) {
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
                    if (hh2.T(yx1Var.e) && yx1Var.e.megagroup && fi7Var2.d1() <= 0 && (messageFwdHeader = fi7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (message = fi7Var2.k) != null && message.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z25 = false;
                    fi7Var2.u6(false);
                    if (A7 != null) {
                        ArrayList arrayList8 = A7.d;
                        int i27 = 0;
                        while (i27 < arrayList8.size()) {
                            ((fi7) arrayList8.get(i27)).u6(z25);
                            i27++;
                            z25 = false;
                        }
                    }
                    if (!yx1Var.yb) {
                        z10 = z5;
                        z11 = z7;
                    } else {
                        if (A7 != null) {
                            z12 = true;
                            z10 = false;
                            z11 = false;
                            eg2Var.setShowTopic(z12);
                            eg2Var.M3(fi7Var2, A7, z10, z11, z9, z23);
                            eg2Var.setSpoilersSuppressed(yx1Var.E0.getScrollState() == 0);
                            eg2Var.setHighlighted(yx1Var.j8 == Integer.MAX_VALUE && fi7Var2.i1() == yx1Var.j8);
                            if (eg2Var.D6) {
                                if (yx1Var.n8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    eg2Var.I3(true, yx1Var.q8, yx1Var.n8, yx1Var.l8 || currentTimeMillis - yx1Var.m8 < 200);
                                    if (yx1Var.l8) {
                                        yx1Var.m8 = currentTimeMillis;
                                    }
                                    yx1Var.l8 = false;
                                } else {
                                    Integer num = yx1Var.o8;
                                    if (num != null) {
                                        eg2Var.G3(num.intValue());
                                    } else {
                                        byte[] bArr = yx1Var.p8;
                                        if (bArr != null) {
                                            eg2Var.E3(bArr);
                                        }
                                    }
                                }
                                if (yx1Var.j8 != Integer.MAX_VALUE) {
                                    yx1Var.Qc();
                                }
                                indexOf = arrayList3.indexOf(fi7Var2);
                                if (indexOf != -1) {
                                    if (fi7Var2.D == 5 && (sVar = yx1Var.u3) != null && sVar.getTextureView() != null) {
                                        xo1 xo1Var = yx1Var.M7;
                                        if (xo1Var != null) {
                                            cn.r(xo1Var);
                                            yx1Var.M7 = null;
                                        }
                                        eg2Var.getViewTreeObserver().addOnPreDrawListener(new ew1(this, eg2Var, (byte) 0));
                                    } else if ((fi7Var2.W2() && !fi7Var2.S2()) || ((bi7Var = fi7Var2.N1) != null && bi7Var.h)) {
                                        if (!fi7Var2.N1.h || (lu1Var = yx1Var.e0) == null || lu1Var.P0 == null) {
                                            eg2Var.getViewTreeObserver().addOnPreDrawListener(new ew1(this, eg2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) yx1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) yx1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) yx1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                wu1 wu1Var = yx1Var.H1;
                                                int currentHeight = measuredHeight + (wu1Var != null ? wu1Var.getCurrentHeight() : 0);
                                                ju1 ju1Var = yx1Var.I1;
                                                int currentHeight2 = currentHeight + (ju1Var != null ? ju1Var.getCurrentHeight() : 0);
                                                z13 = ((e) yx1Var).inPreviewMode;
                                                i10 = (z13 ? cn.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + yx1Var.Y9;
                                            float height = yx1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            fk7 fk7Var = yx1Var.e0.P0;
                                            Rect rect = fk7Var.B0;
                                            if (!fk7Var.x0) {
                                                fk7Var.r = true;
                                                fk7Var.x0 = true;
                                                wj7 wj7Var = fk7Var.a0;
                                                if (wj7Var != null) {
                                                    wj7Var.invalidate();
                                                }
                                                g22 g22Var = fk7Var.Z;
                                                if (g22Var != null) {
                                                    g22Var.invalidate();
                                                }
                                                if (fk7Var.T != null) {
                                                    fk7Var.y0 = eg2Var;
                                                    eg2Var.setVisibility(4);
                                                    fk7Var.z0 = f;
                                                    fk7Var.A0 = height;
                                                    eg2 eg2Var2 = fk7Var.T;
                                                    eg2 eg2Var3 = fk7Var.y0;
                                                    eg2Var2.l6 = eg2Var3.l6;
                                                    eg2Var2.u6 = eg2Var3.u6;
                                                    eg2Var2.n6 = eg2Var3.n6;
                                                    eg2Var2.p6 = eg2Var3.p6;
                                                    eg2Var2.r6 = eg2Var3.r6;
                                                    eg2Var2.t6 = eg2Var3.t6;
                                                    eg2Var2.L3(eg2Var.getMessageObject(), null, eg2Var.U2(), eg2Var.V2(), eg2Var.L2());
                                                    lg2 transitionParams = fk7Var.T.getTransitionParams();
                                                    transitionParams.h = fk7Var.T.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.N1 = 0.0f;
                                                    if (fk7Var.T.getTransitionParams().E0.left == fk7Var.T.getBackgroundDrawableLeft() && rect2.top == fk7Var.T.getBackgroundDrawableTop() && rect2.bottom == fk7Var.T.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(fk7Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(fk7Var.T.getBackgroundDrawableTop() - rect2.top);
                                                        if (eg2Var.getMessageObject().a4()) {
                                                            rect.left = -(fk7Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = fk7Var.T.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i28 = fk7Var.T.ad;
                                                } else {
                                                    b = 1;
                                                }
                                                fk7Var.c(new pj7(fk7Var, b), false);
                                                fk7Var.I.invalidate();
                                                j38.f(fk7Var.c).n(fk7Var, j38.A3);
                                            }
                                            yx1Var.e0.P0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    lu1 lu1Var2 = yx1Var.e0;
                                    Runnable runnable = lu1Var2.j0;
                                    if (runnable != null) {
                                        cn.r(runnable);
                                        z14 = true;
                                        lu1Var2.k0 = true;
                                        lu1Var2.j0.run();
                                        lu1Var2.j0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    yx1Var.e0.U0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(fi7Var2.I0())) {
                                    hashMap.remove(fi7Var2.I0());
                                    xt1Var = yx1Var.F0;
                                    if (xt1Var != null) {
                                        de2 de2Var = yx1Var.l1;
                                        xt1Var.O = vp9Var;
                                        xt1Var.P = de2Var;
                                        r13 = 0;
                                        xt1Var.N = false;
                                        if (eg2Var.Nb) {
                                            eg2Var.Nb = r13;
                                            eg2Var.setVisibility(r13);
                                        }
                                        yx1Var.gc(eg2Var);
                                    }
                                }
                                r13 = 0;
                                if (eg2Var.Nb) {
                                }
                                yx1Var.gc(eg2Var);
                            }
                            if (yx1Var.k4 == 7 && yx1Var.N3 != null && (str2 = yx1Var.M3) != null) {
                                eg2Var.H3(str2);
                            }
                            if (yx1Var.j8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(fi7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(fi7Var2.I0());
                                xt1Var = yx1Var.F0;
                                if (xt1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (eg2Var.Nb) {
                            }
                            yx1Var.gc(eg2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    eg2Var.setShowTopic(z12);
                    eg2Var.M3(fi7Var2, A7, z10, z11, z9, z23);
                    eg2Var.setSpoilersSuppressed(yx1Var.E0.getScrollState() == 0);
                    eg2Var.setHighlighted(yx1Var.j8 == Integer.MAX_VALUE && fi7Var2.i1() == yx1Var.j8);
                    if (eg2Var.D6) {
                    }
                    if (yx1Var.k4 == 7) {
                        eg2Var.H3(str2);
                    }
                    if (yx1Var.j8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(fi7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (eg2Var.Nb) {
                    }
                    yx1Var.gc(eg2Var);
                }
                z3 = false;
                eg2Var.w6 = z3;
                i5 = yx1Var.k4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                eg2Var.z6 = j;
                if (i5 == 7) {
                }
                eg2Var.A6 = uwc.B(yx1Var.f);
                eg2Var.B6 = yx1Var.k4 == 2;
                eg2Var.e7 = yx1Var.X7();
                eg2Var.f7 = yx1Var.l8();
                eg2Var.g7 = yx1Var.k8();
                eg2Var.h7 = yx1Var.t7();
                eg2Var.i7 = yx1Var.u7();
                if (fi7Var2.C4()) {
                }
                int i212 = i + 2;
                if (A7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i212);
                if (fi7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                i8 = i7;
                arrayList2 = arrayList;
                z8 = z4;
                i9 = i8 - this.N;
                if (i9 >= 0) {
                }
                z9 = true;
                int i262 = this.N;
                if (i == i262) {
                }
                if (d == vp9Var.f) {
                }
                if (hh2.T(yx1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z252 = false;
                fi7Var2.u6(false);
                if (A7 != null) {
                }
                if (!yx1Var.yb) {
                }
                z12 = true;
                eg2Var.setShowTopic(z12);
                eg2Var.M3(fi7Var2, A7, z10, z11, z9, z23);
                eg2Var.setSpoilersSuppressed(yx1Var.E0.getScrollState() == 0);
                eg2Var.setHighlighted(yx1Var.j8 == Integer.MAX_VALUE && fi7Var2.i1() == yx1Var.j8);
                if (eg2Var.D6) {
                }
                if (yx1Var.k4 == 7) {
                }
                if (yx1Var.j8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(fi7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (eg2Var.Nb) {
                }
                yx1Var.gc(eg2Var);
            }
        }
        z2 = false;
        eg2Var.v6 = z2;
        if (yx1Var.k4 == 0) {
        }
        z3 = false;
        eg2Var.w6 = z3;
        i5 = yx1Var.k4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        eg2Var.z6 = j;
        if (i5 == 7) {
        }
        eg2Var.A6 = uwc.B(yx1Var.f);
        eg2Var.B6 = yx1Var.k4 == 2;
        eg2Var.e7 = yx1Var.X7();
        eg2Var.f7 = yx1Var.l8();
        eg2Var.g7 = yx1Var.k8();
        eg2Var.h7 = yx1Var.t7();
        eg2Var.i7 = yx1Var.u7();
        if (fi7Var2.C4()) {
        }
        int i2122 = i + 2;
        if (A7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2122);
        if (fi7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
        }
        i8 = i7;
        arrayList2 = arrayList;
        z8 = z4;
        i9 = i8 - this.N;
        if (i9 >= 0) {
        }
        z9 = true;
        int i2622 = this.N;
        if (i == i2622) {
        }
        if (d == vp9Var.f) {
        }
        if (hh2.T(yx1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2522 = false;
        fi7Var2.u6(false);
        if (A7 != null) {
        }
        if (!yx1Var.yb) {
        }
        z12 = true;
        eg2Var.setShowTopic(z12);
        eg2Var.M3(fi7Var2, A7, z10, z11, z9, z23);
        eg2Var.setSpoilersSuppressed(yx1Var.E0.getScrollState() == 0);
        eg2Var.setHighlighted(yx1Var.j8 == Integer.MAX_VALUE && fi7Var2.i1() == yx1Var.j8);
        if (eg2Var.D6) {
        }
        if (yx1Var.k4 == 7) {
        }
        if (yx1Var.j8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(fi7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (eg2Var.Nb) {
        }
        yx1Var.gc(eg2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [bw1, dt0] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        cw1 cw1Var;
        int i4;
        View view2;
        int i5;
        fe2 fe2Var = fe2.P[i];
        fe2 fe2Var2 = fe2.a;
        yx1 yx1Var = this.U;
        if (fe2Var == fe2Var2) {
            i5 = ((e) yx1Var).currentAccount;
            eg2 eg2Var = new eg2(this.h, i5, true, yx1Var.kb, yx1Var.Ma);
            eg2Var.setResourcesProvider(yx1Var.Ma);
            ix1 ix1Var = yx1Var.Ed;
            if (ix1Var == null) {
                ix1Var = new ix1(yx1Var);
                yx1Var.Ed = ix1Var;
            }
            eg2Var.setDelegate(ix1Var);
            eg2Var.vc = yx1Var.Yc;
            view = eg2Var;
            if (yx1Var.h == null) {
                eg2Var.setAllowAssistant(true);
                view = eg2Var;
            }
        } else {
            boolean b = fe2Var.b();
            Context context = this.h;
            if (b) {
                fo1 z = fo1.z(context, fe2Var, true, yx1Var.Ma);
                z.setAlwaysVisibleToUser(true);
                z.setInvalidateColors(true);
                z.setDelegate(new aw1(this));
                view = z;
            } else {
                if (fe2Var == fe2.c) {
                    qj2 qj2Var = new qj2(context, yx1Var.Ma);
                    view2 = qj2Var;
                    if (!yxa.B0) {
                        n9c.X(qj2Var.getTextView(), l8c.qf, yx1Var.Ma);
                        n9c.x(qj2Var.getBackgroundLayout(), qj2Var.getBackgroundLayout().getBackground(), l8c.rf, yx1Var.Ma, PorterDuff.Mode.MULTIPLY);
                        view2 = qj2Var;
                    }
                } else {
                    if (fe2Var == fe2.d) {
                        i4 = ((e) yx1Var).currentAccount;
                        ?? bw1Var = new bw1(this, context, i4, yx1Var.Ma);
                        bw1Var.setDelegate(new af1((Object) this, (byte) 12));
                        cw1Var = bw1Var;
                    } else if (fe2Var == fe2.e) {
                        view2 = new hf2(context, yx1Var.Ma);
                    } else if (fe2Var == fe2.h) {
                        i3 = ((e) yx1Var).currentAccount;
                        view2 = new pwc(i3, yx1Var.Ma, context);
                    } else if (fe2Var == fe2.n) {
                        view2 = new fo1(yx1Var.Ma, context, false);
                    } else if (fe2Var == fe2.r) {
                        i2 = ((e) yx1Var).currentAccount;
                        cw1Var = new cw1(this, context, i2, yx1Var.Ma);
                    } else if (fe2Var == fe2.s) {
                        ng2 ng2Var = new ng2(context, yx1Var.Ma);
                        ix1 ix1Var2 = yx1Var.Ed;
                        if (ix1Var2 == null) {
                            ix1Var2 = new ix1(yx1Var);
                            yx1Var.Ed = ix1Var2;
                        }
                        ng2Var.setDelegate(ix1Var2);
                        view2 = ng2Var;
                    } else {
                        view = null;
                    }
                    view = cw1Var;
                }
                view = view2;
            }
        }
        return yz6.g(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(vp9 vp9Var) {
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
        aq7 aq7Var;
        yx1 yx1Var = this.U;
        View view = vp9Var.a;
        if (rke.c(view)) {
            yx1Var.V7();
        }
        boolean z8 = view instanceof eg2;
        boolean z9 = true;
        if (z8) {
            eg2 eg2Var = (eg2) view;
            fi7 messageObject = eg2Var.getMessageObject();
            eg2Var.e7 = yx1Var.X7();
            eg2Var.f7 = yx1Var.l8();
            eg2Var.g7 = yx1Var.k8();
            eg2Var.h7 = yx1Var.t7();
            eg2Var.i7 = yx1Var.u7();
            eg2Var.Z3(-1, true, false);
            fi7 fi7Var = yx1Var.Z3;
            if (fi7Var != null && fi7Var.U(messageObject)) {
                eg2Var.Z3(yx1Var.a4 ? 1 : 0, false, false);
            }
            if (messageObject.Q2() && (c2 = messageObject.c2()) != null && (aq7Var = (aq7) yx1Var.getMessagesController().H3.get(c2.replace("️", ""))) != null) {
                MediaController mediaController = yx1Var.getMediaController();
                k5 accountInstance = yx1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new gi((Object) mediaController, (Object) aq7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.u6(false)) {
                eg2Var.M3(messageObject, eg2Var.getCurrentMessagesGroup(), eg2Var.U2(), eg2Var.V2(), eg2Var.L2(), eg2Var.P2());
            } else {
                ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((fi7) arrayList.get(i)).u6(false);
                    }
                }
            }
            aVar = ((e) yx1Var).actionBar;
            if (aVar.D() || yx1Var.i8()) {
                yx1Var.l8 = false;
                yx1Var.m8 = 0L;
                yx1Var.n8 = null;
                ArrayList arrayList2 = yx1Var.t4;
                eg2Var.y3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = fi7.E0(messageObject.k) == yx1Var.p6 ? 0 : 1;
                if (yx1Var.s6[i2].indexOfKey(messageObject.i1()) >= 0) {
                    yx1Var.Nb(messageObject, eg2Var, i2, false);
                    z3 = true;
                } else {
                    eg2Var.setDrawSelectionBackground(false);
                    eg2Var.A3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                eg2Var.setDrawSelectionBackground(false);
                eg2Var.A3(false, false, false);
                eg2Var.y3(false, false);
                z5 = false;
                z4 = false;
            }
            eg2Var.z3(!z4, z4 && z5);
            if (yx1Var.k4 != 7 || yx1Var.N3 == null || (str = yx1Var.M3) == null) {
                ou1 ou1Var = yx1Var.k3;
                if (ou1Var != null && ou1Var.getVisibility() == 0) {
                    if (yx1Var.getMediaDataController().f1[fi7.E0(messageObject.k) == yx1Var.h7 ? (char) 1 : (char) 0].indexOfKey(messageObject.i1()) >= 0 && yx1Var.getMediaDataController().h1 != null) {
                        eg2Var.H3(yx1Var.getMediaDataController().h1);
                    }
                }
                eg2Var.H3(null);
            } else {
                eg2Var.H3(str);
            }
            z6 = ((e) yx1Var).inPreviewMode;
            if (!z6 || !eg2Var.D6) {
                if (yx1Var.j8 != Integer.MAX_VALUE) {
                    if (eg2Var.getMessageObject() == null || eg2Var.getMessageObject().i1() != yx1Var.j8) {
                        if (eg2Var.getCurrentMessagesGroup() != null) {
                            ai7 currentMessagesGroup2 = eg2Var.getCurrentMessagesGroup();
                            int i3 = yx1Var.j8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                fi7 fi7Var2 = (fi7) arrayList3.get(i4);
                                if (fi7Var2 == null || fi7Var2.i1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    eg2Var.setHighlighted(z7);
                    if (eg2Var.D6) {
                        if (yx1Var.n8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!eg2Var.I3(true, yx1Var.q8, yx1Var.n8, yx1Var.l8 || currentTimeMillis - yx1Var.m8 < 200) && yx1Var.k8) {
                                d61.b0(yx1Var).Q(R.raw.error, 36, xo6.M0(2131745996, null)).k(true);
                            }
                            yx1Var.k8 = false;
                            if (yx1Var.l8) {
                                yx1Var.m8 = currentTimeMillis;
                            }
                            yx1Var.l8 = false;
                        } else {
                            Integer num = yx1Var.o8;
                            if (num != null) {
                                eg2Var.G3(num.intValue());
                            } else {
                                byte[] bArr = yx1Var.p8;
                                if (bArr != null) {
                                    eg2Var.E3(bArr);
                                }
                            }
                        }
                    }
                    if (yx1Var.j8 != Integer.MAX_VALUE) {
                        yx1Var.Qc();
                    }
                }
                z7 = false;
                eg2Var.setHighlighted(z7);
                if (eg2Var.D6) {
                }
                if (yx1Var.j8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof fo1) {
            fo1 fo1Var = (fo1) view;
            fo1Var.H = yx1Var.X7();
            fo1Var.L = yx1Var.l8();
            fo1Var.M = yx1Var.u7();
        } else if (view instanceof qj2) {
            ((qj2) view).getTextView().setTranslationX(yx1Var.u7() / 2.0f);
        }
        int b = vp9Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        fi7 fi7Var3 = (fi7) (this.P ? this.Q : this.R ? this.T : yx1Var.Q6).get(b - i5);
        if (fi7Var3 == null || (message = fi7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) yx1Var).inPreviewMode;
        if (!z && yx1Var.k4 == 0 && !fi7.d5(fi7Var3.k) && !fi7Var3.s4()) {
            int i6 = yx1Var.H6 - 1;
            yx1Var.H6 = i6;
            if (i6 <= 0) {
                yx1Var.H6 = 0;
                yx1Var.I6 = true;
                yx1Var.xc(false);
            } else {
                yx1Var.C1.c(2, i6, true);
            }
            yx1Var.getMessagesController().z3(hh2.T(yx1Var.e) ? yx1Var.e.id : 0L, fi7Var3.i1(), yx1Var.p6);
            fi7Var3.k.media_unread = false;
        }
        if (z8) {
            eg2 eg2Var2 = (eg2) view;
            z2 = ((e) yx1Var).inPreviewMode;
            if (z2) {
                eg2Var2.setHighlighted(true);
            } else {
                eg2Var2.D3();
            }
        }
    }
}
