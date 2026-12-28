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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ku1 extends ne9 {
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
    public final /* synthetic */ yv1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ku1(yv1 yv1Var, Context context) {
        this.U = yv1Var;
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
        qzc qzcVar = yv1Var.f;
        this.n = qzcVar != null && qzcVar.bot;
        C(true);
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public final void F(boolean z) {
        yv1 yv1Var = this.U;
        if (n6f.w(yv1Var.f)) {
            if (z) {
                yv1Var.Dd = true;
            }
            if (this.M < 0 || I()) {
                return;
            }
            super.s(this.M);
            N();
        }
    }

    public final ArrayList G() {
        return this.P ? this.Q : this.R ? this.T : this.U.R6;
    }

    public final void H(xa7 xa7Var) {
        yv1 yv1Var = this.U;
        int childCount = yv1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yv1Var.E0.getChildAt(i);
            if (childAt instanceof od2) {
                od2 od2Var = (od2) childAt;
                if (od2Var.getMessageObject() == xa7Var) {
                    od2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        yv1 yv1Var = this.U;
        return n6f.x(yv1Var.f) && yv1Var.b() == 0 && !yv1Var.Dd && yv1Var.k4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (y21.a) {
            tg4.b("notify data set changed fragmentOpened=" + yv1Var.l6);
        }
        if (z && yv1Var.l6) {
            tf9 itemAnimator = yv1Var.E0.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            yv1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList.get(size);
            if (xa7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = xa7Var.k;
                if (message != null) {
                    ibc ibcVar = message.action;
                    if ((ibcVar instanceof yec) || (ibcVar instanceof obc)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = yv1Var.Z6;
        if ((zArr[0] && (yv1Var.i7 == 0 || zArr[1])) || z2) {
            z3 = ((e) yv1Var).fragmentBeginToShow;
            yv1Var.e5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        xa7 messageObject;
        if (y21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            g59.r(z ? " with thanos effect" : "", sb);
        }
        yv1 yv1Var = this.U;
        z2 = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (z2) {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        if (z && yv1Var.F0 != null) {
            tf9 itemAnimator2 = yv1Var.E0.getItemAnimator();
            es1 es1Var2 = yv1Var.F0;
            if (itemAnimator2 == es1Var2) {
                kg9 N = yv1Var.E0.N(i);
                if (N == null) {
                    es1Var2.getClass();
                } else {
                    es1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof od2) && (messageObject = ((od2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (yv1Var.G0 == null || this.P || this.R) {
            return;
        }
        int i3 = 0;
        if (!yv1Var.W4 && yv1Var.i8 != null) {
            int childCount = yv1Var.E0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = yv1Var.E0.getChildAt(i4);
                if (childAt instanceof od2) {
                    xa7 messageObject = ((od2) childAt).getMessageObject();
                    xa7 xa7Var = yv1Var.i8;
                    if (messageObject == xa7Var) {
                        if (arrayList.indexOf(xa7Var) >= 0) {
                            i2 = arrayList.indexOf(yv1Var.i8) + this.N;
                            i3 = yv1Var.r7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            yv1Var.G0.g1(i2, i3);
        }
    }

    public final od2 M(xa7 xa7Var, boolean z, boolean z2) {
        yv1 yv1Var = this.U;
        if (z) {
            int childCount = yv1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = yv1Var.E0.getChildAt(i);
                if (childAt instanceof od2) {
                    od2 od2Var = (od2) childAt;
                    if (od2Var.getMessageObject() == xa7Var && TextUtils.equals(od2Var.F5, od2Var.W5.k.post_author)) {
                        od2Var.N3(xa7Var, od2Var.getCurrentMessagesGroup(), od2Var.V2(), od2Var.W2(), od2Var.M2(), od2Var.Q2());
                        return od2Var;
                    }
                }
                i++;
                xa7Var = xa7Var;
            }
        }
        xa7 xa7Var2 = xa7Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : yv1Var.R6).indexOf(xa7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = yv1.ae;
        yv1.ae = i2 + 1;
        xa7Var2.m1 = i2;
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
        qzc qzcVar;
        qzc qzcVar2;
        qzc qzcVar3;
        int i;
        kic F1;
        kic F12;
        int i2;
        yv1 yv1Var = this.U;
        boolean[] zArr = yv1Var.Z6;
        this.r = 0;
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : yv1Var.R6;
        if (yv1Var.k4 == 3 && yv1Var.yb) {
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
            qzc qzcVar4 = yv1Var.f;
            if (qzcVar4 != null && !n6f.v(qzcVar4) && !n6f.B(yv1Var.f)) {
                kic F13 = yv1Var.getMessagesController().F1(yv1Var.f.id);
                int i4 = j6f.U;
                if (F13 != null && ((F13.phone_country != null || F13.registration_month != null) && !gj7.O2(yv1Var.f) && yv1Var.k4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (n6f.B(yv1Var.f) || ((qzcVar = yv1Var.f) != null && qzcVar.bot && !gj7.O2(qzcVar) && yv1Var.k4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.R) {
            boolean[] zArr2 = yv1Var.b7;
            if (((!zArr2[0] || (yv1Var.i7 != 0 && !zArr2[1])) && !yv1Var.c7) || yv1Var.Lb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.J = i7;
                int i8 = this.r;
                this.N = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.O = size;
                qzcVar2 = yv1Var.f;
                if (qzcVar2 != null && !n6f.v(qzcVar2) && !n6f.B(yv1Var.f)) {
                    F1 = yv1Var.getMessagesController().F1(yv1Var.f.id);
                    int i9 = j6f.U;
                    if (F1 != null && ((F1.phone_country != null || F1.registration_month != null) && !gj7.O2(yv1Var.f) && yv1Var.k4 == 0 && zArr[0])) {
                        F12 = yv1Var.getMessagesController().F1(yv1Var.f.id);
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
                                i = yv1Var.k4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !q99.g(yv1Var.j4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.R ? !(zArr[0] && (yv1Var.i7 == 0 || zArr[1])) && (nm.S1() || yv1Var.z4 || yv1Var.f != null) : !this.S) {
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
                        i = yv1Var.k4;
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
                if ((!n6f.B(yv1Var.f) || ((qzcVar3 = yv1Var.f) != null && qzcVar3.bot && !gj7.O2(qzcVar3) && yv1Var.k4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = yv1Var.k4;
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
        qzcVar2 = yv1Var.f;
        if (qzcVar2 != null) {
            F1 = yv1Var.getMessagesController().F1(yv1Var.f.id);
            int i92 = j6f.U;
            if (F1 != null) {
                F12 = yv1Var.getMessagesController().F1(yv1Var.f.id);
                i2 = F12.name_change_date;
                if (i2 != 0) {
                }
                if (F12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.H = i1322;
                i = yv1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        if (!n6f.B(yv1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = yv1Var.k4;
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

    @Override // of9
    public final int b() {
        this.y = -5;
        yv1 yv1Var = this.U;
        xo6 xo6Var = yv1Var.C8;
        if (yv1Var.j6.get(yv1Var.w4, 0) == 0) {
            return this.r;
        }
        qzc qzcVar = yv1Var.f;
        if (qzcVar == null || !qzcVar.bot || yv1Var.k4 != 0 || ((xo6Var.m() <= 0 || (((oqb) xo6Var.f(yv1Var.f.id)).description == null && ((oqb) xo6Var.f(yv1Var.f.id)).description_photo == null && ((oqb) xo6Var.f(yv1Var.f.id)).description_document == null)) && !n6f.B(yv1Var.f) && !n6f.w(yv1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // of9
    public final long c(int i) {
        yv1 yv1Var = this.U;
        if (yv1Var.j6.get(yv1Var.w4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : yv1Var.R6;
        if (i >= this.N && i < this.O) {
            return ((xa7) arrayList.get(i - r1)).m1;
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

    @Override // of9
    public final int d(int i) {
        yv1 yv1Var = this.U;
        if (yv1Var.j6.get(yv1Var.w4, 0) != 0 && i == this.y) {
            ub2 ub2Var = ub2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            ub2 ub2Var2 = ub2.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return ub2.c((xa7) (this.P ? this.Q : this.R ? this.T : yv1Var.R6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            ub2 ub2Var3 = ub2.a;
            return 3;
        }
        if (i == this.H) {
            ub2 ub2Var4 = ub2.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            ub2 ub2Var5 = ub2.a;
            return 7;
        }
        if (i == this.M) {
            ub2 ub2Var6 = ub2.a;
            return 8;
        }
        ub2 ub2Var7 = ub2.a;
        return 4;
    }

    @Override // ne9, of9
    public final void f() {
        J(false);
    }

    @Override // ne9, of9
    public final void g(int i) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item changed " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        if (!z || yv1Var.g1) {
            yv1Var.E0.setItemAnimator(null);
        } else {
            tf9 itemAnimator = yv1Var.E0.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // ne9, of9
    public final void i(int i) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item inserted " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (z) {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // of9
    public final void j(int i, int i2) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item moved" + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (z) {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // ne9, of9
    public final void m(int i, int i2) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item range changed " + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (z) {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // ne9, of9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (y21.a) {
            tg4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (z) {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            xa7 xa7Var = (xa7) arrayList.get(i3 - i4);
            xa7 xa7Var2 = (xa7) arrayList.get((i3 - this.N) - 1);
            if ((yv1Var.e != null && xa7Var.d1() == xa7Var2.d1()) || (yv1Var.f != null && xa7Var.b4() == xa7Var2.b4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // ne9, of9
    public final void q(int i, int i2) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item range removed" + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (z) {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // ne9, of9
    public final void s(int i) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item removed " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (z) {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.c5.containsKey(java.lang.Integer.valueOf(((xa7) r8.get(0)).j1())) != false) goto L138;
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
    
        if (xa7.G1(r5.k.peer_id) == xa7.G1(r8.k.peer_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06a4, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x064b, code lost:
    
        if (r8.Z1() == r5.Z1()) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x06a2, code lost:
    
        if (xa7.G1(r2) == xa7.G1(r5.k.fwd_from.from_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0966, code lost:
    
        if (r4.F0 == null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0401, code lost:
    
        if (r4.k4 != 9) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x042c, code lost:
    
        if (xa7.G1(r5.k.peer_id) == xa7.G1(r8.k.peer_id)) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x04a1, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x049e, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0446, code lost:
    
        if (r8.Z1() == r5.Z1()) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x049c, code lost:
    
        if (xa7.G1(r9) == xa7.G1(r5.k.fwd_from.from_id)) goto L273;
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        rzc rzcVar;
        TLObject tLObject;
        String str;
        as0 as0Var;
        int i2;
        int i3;
        int i4;
        xa7 xa7Var;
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
        es1 es1Var;
        sa7 sa7Var;
        rs1 rs1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z13;
        boolean z14;
        s sVar;
        TLRPC.Message message;
        hfc hfcVar;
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
        vub vubVar;
        int i15 = i;
        View view = kg9Var.a;
        yv1 yv1Var = this.U;
        xo6 xo6Var = yv1Var.C8;
        ArrayList arrayList3 = yv1Var.P4;
        HashMap hashMap = yv1Var.Q4;
        if (i15 == this.x || i15 == this.y) {
            as0 as0Var2 = (as0) view;
            if (n6f.B(yv1Var.f)) {
                as0Var = as0Var2;
                as0Var.b(false, 0L, ki6.M0(2131745829, null), null, null, null);
            } else {
                qzc qzcVar = yv1Var.f;
                if (qzcVar == null || qzcVar.id != 489000) {
                    oqb oqbVar = xo6Var.m() != 0 ? (oqb) xo6Var.f(yv1Var.f.id) : null;
                    boolean z21 = (oqbVar == null || (TextUtils.isEmpty(oqbVar.description) && oqbVar.description_photo == null && oqbVar.description_document == null)) && n6f.v(yv1Var.f) && (rzcVar = yv1Var.z8) != null && rzcVar.bot_manager_id != 0 && yv1Var.f.bot_can_edit;
                    qzc qzcVar2 = yv1Var.f;
                    long j4 = qzcVar2 == null ? 0L : qzcVar2.id;
                    String str5 = oqbVar != null ? oqbVar.description : null;
                    if (oqbVar != null) {
                        TLObject tLObject2 = oqbVar.description_document;
                        if (tLObject2 == null) {
                            tLObject2 = oqbVar.description_photo;
                        }
                        tLObject = tLObject2;
                    } else {
                        tLObject = null;
                    }
                    if (z21) {
                        i2 = ((e) yv1Var).currentAccount;
                        str = fj3.k(i2, yv1Var.z8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    as0Var = as0Var2;
                    as0Var.b(true, j4, str5, tLObject, oqbVar, str);
                } else {
                    as0Var = as0Var2;
                    as0Var.b(false, 0L, ki6.M0(2131743066, null), null, null, null);
                }
            }
            yv1Var.dd(as0Var);
            return;
        }
        if (i15 == this.M) {
            ((kq0) view).setDialogId(yv1Var.a());
            return;
        }
        if (i15 == this.H) {
            j6f j6fVar = (j6f) view;
            TLRPC.EncryptedChat encryptedChat = yv1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : yv1Var.a();
            j6fVar.b(a, yv1Var.getMessagesController().F1(a));
            return;
        }
        if (i15 == this.J || i15 == this.I) {
            ((rc2) view).setProgressVisible(yv1Var.g7 > 1);
            return;
        }
        if (i15 == this.L) {
            if (yv1Var.getMessagesController().F1(yv1Var.a()) != null) {
                ((om1) view).setCustomText(ki6.a0(null, null, 2131751717, ki6.N(yv1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.K) {
            if (yv1Var.getMessagesController().F1(yv1Var.a()) != null) {
                ((om1) view).setCustomText(ki6.a0(null, null, 2131751716, ki6.N(yv1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.s) {
            om1 om1Var = (om1) view;
            yv1Var.d6();
            om1Var.setMessageObject(yv1Var.b4);
            int i16 = yv1Var.k4;
            if (i16 == 3) {
                om1Var.setCustomText(ki6.M0(2131745456, null));
            } else if (i16 == 5) {
                om1Var.setCustomText(ki6.M0(2131752614, null));
            } else if (i16 == 9) {
                om1Var.setCustomText(ki6.M0(2131742239, null));
            }
            om1Var.setAlpha(1.0f);
            om1Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() != 0);
            return;
        }
        if (i15 == this.w) {
            om1 om1Var2 = (om1) view;
            yv1Var.e6();
            om1Var2.setMessageObject(yv1Var.c4);
            om1Var2.setCustomText(ki6.M0(2131742240, null));
            om1Var2.setAlpha(1.0f);
            om1Var2.setSpoilersSuppressed(yv1Var.E0.getScrollState() != 0);
            return;
        }
        int i17 = this.N;
        if (i15 < i17 || i15 >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : yv1Var.R6;
        xa7 xa7Var2 = (xa7) arrayList4.get(i15 - i17);
        if (!(view instanceof od2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof om1)) {
                if (view instanceof ug2) {
                    ug2 ug2Var = (ug2) view;
                    ug2Var.setText(ki6.M0(2131743287, null));
                    ug2Var.getTextView().setTranslationX(yv1Var.x7() / 2.0f);
                    if (yv1Var.c8 != 0) {
                        yv1Var.c8 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((xa7Var2 == null || !xa7Var2.l0) && (i4 = (i3 = i15 + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                xa7 xa7Var3 = (xa7) arrayList5.get(i3 - this.N);
                if (xa7Var3 == null || !xa7Var3.l0) {
                    xa7Var = xa7Var3;
                } else {
                    int i18 = i15 + 2;
                    int i19 = i18 - this.N;
                    xa7Var = (i19 < 0 || i19 >= arrayList5.size()) ? null : (xa7) arrayList5.get(i18 - this.N);
                }
                z = xa7Var == null || !(xa7Var2 == null || xa7Var.g2() == xa7Var2.g2());
            } else {
                z = false;
            }
            om1 om1Var3 = (om1) view;
            om1Var3.H = yv1Var.a8();
            om1Var3.L = yv1Var.p8();
            om1Var3.M = yv1Var.x7();
            om1Var3.I = pe2.c0(yv1Var.e);
            om1Var3.J = pe2.p0(yv1Var.e);
            om1Var3.K = n6f.w(yv1Var.f);
            boolean z22 = om1Var3.N != z;
            om1Var3.N = z;
            om1Var3.e0(xa7Var2, z22);
            om1Var3.setAlpha(1.0f);
            om1Var3.setShowTopic(true);
            om1Var3.setSpoilersSuppressed(yv1Var.E0.getScrollState() != 0);
            return;
        }
        od2 od2Var = (od2) view;
        ra7 D7 = yv1Var.D7(xa7Var2);
        od2Var.l6 = yv1Var.e != null || n6f.D(yv1Var.f) || n6f.B(yv1Var.f) || yv1Var.k4 == 7;
        od2Var.y.a(false, false);
        od2Var.m6 = n6f.w(yv1Var.f);
        od2Var.y6 = yv1Var.m8();
        int i20 = yv1Var.k4;
        od2Var.n6 = i20 == 3;
        od2Var.o6 = i20 == 3 && yv1Var.yb;
        qzc qzcVar3 = yv1Var.f;
        od2Var.p6 = qzcVar3 != null && qzcVar3.bot;
        od2Var.q6 = pe2.T(yv1Var.e) && yv1Var.e.megagroup;
        od2Var.r6 = pe2.c0(yv1Var.e);
        od2Var.s6 = pe2.p0(yv1Var.e);
        od2Var.t6 = pe2.c0(yv1Var.e) && yv1Var.B4 && yv1Var.b() == 1;
        od2Var.u6 = (yv1Var.w4 != 0 || (od2Var.r6 && yv1Var.B4)) && !od2Var.s6;
        int i21 = yv1Var.k4;
        if (i21 != 1 && i21 != 9 && pe2.T(yv1Var.e)) {
            tub tubVar = yv1Var.e;
            if (tubVar.has_link && !tubVar.megagroup) {
                z2 = true;
                od2Var.v6 = z2;
                if (yv1Var.k4 == 0) {
                    if (!yv1Var.c5.containsKey(Integer.valueOf(xa7Var2.j1()))) {
                        if (D7 != null) {
                            ArrayList arrayList6 = D7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    od2Var.w6 = z3;
                    i5 = yv1Var.k4;
                    if (i5 != 1 || i5 == 9 || (vubVar = yv1Var.y8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = vubVar.linked_chat_id;
                    }
                    od2Var.z6 = j;
                    if (i5 == 7 || yv1Var.h4 != 1) {
                        od2Var.A6 = n6f.B(yv1Var.f);
                    } else {
                        od2Var.A6 = n6f.A(xa7.E0(xa7Var2.k));
                    }
                    od2Var.B6 = yv1Var.k4 == 2;
                    od2Var.e7 = yv1Var.a8();
                    od2Var.f7 = yv1Var.p8();
                    od2Var.g7 = yv1Var.o8();
                    od2Var.h7 = yv1Var.w7();
                    od2Var.i7 = yv1Var.x7();
                    if (xa7Var2.D4()) {
                        nm.L(od2Var, new sd((byte) 10));
                    }
                    int i22 = i15 + 2;
                    if (D7 != null) {
                        ArrayList arrayList7 = D7.e;
                        oa7 e = D7.e(xa7Var2);
                        int i23 = -100;
                        if (e == null) {
                            z4 = false;
                            z5 = false;
                            z20 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (D7.i) {
                            i23 = arrayList7.indexOf(e) + i15 + 1;
                            i6 = arrayList7.indexOf(e) + (i15 - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z20 = false;
                            z6 = false;
                        } else {
                            if ((e.l & 4) != 0) {
                                i14 = D7.n ? arrayList7.indexOf(e) + (i15 - arrayList7.size()) : arrayList7.indexOf(e) + i15 + 1;
                                z20 = false;
                                z6 = false;
                            } else {
                                z20 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((e.l & 8) != 0) {
                                i23 = D7.n ? arrayList7.indexOf(e) + i15 + 1 : arrayList7.indexOf(e) + (i15 - arrayList7.size());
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
                    if ((xa7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d2 == kg9Var.f) {
                        arrayList2 = arrayList;
                        xa7 xa7Var4 = (xa7) arrayList2.get(i6 - this.N);
                        z8 = z4;
                        if (xa7Var4.b4() == xa7Var2.b4()) {
                            if (fna.B0) {
                                i13 = i7;
                                z19 = true;
                                z5 = (z19 || (!yv1Var.zb ? yv1Var.j8(xa7Var2, xa7Var4) : yv1Var.j8(xa7Var4, xa7Var2))) ? z19 : false;
                                if (z5) {
                                    TLRPC.Message message2 = xa7Var4.k;
                                    i8 = i13;
                                    if (message2 == null || message2.paid_message_stars <= 0) {
                                        if (xa7Var2.L3() || xa7Var4.L3()) {
                                            if (xa7Var2.L3() && xa7Var4.L3() && Math.abs(xa7Var4.k.fwd_from.date - xa7Var2.k.fwd_from.date) <= 300) {
                                                hfc hfcVar2 = xa7Var4.k.fwd_from;
                                                String str6 = hfcVar2.from_name;
                                                if (str6 == null || (str4 = xa7Var2.k.fwd_from.from_name) == null) {
                                                    cic cicVar = hfcVar2.from_id;
                                                    if (cicVar != null && xa7Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (fj3.n(xa7Var4.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (yv1Var.e != null) {
                                            long d1 = xa7Var4.d1();
                                            z5 = d1 == xa7Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (yv1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (fj3.n(xa7Var4.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!n6f.D(yv1Var.f) && !n6f.B(yv1Var.f)) {
                                                if (yv1Var.k4 == 7) {
                                                }
                                                if (fj3.n(xa7Var4.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!xa7Var2.k4() && !xa7Var4.k4()) {
                                            }
                                            z5 = equals2;
                                            if (fj3.n(xa7Var4.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (fj3.n(xa7Var4.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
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
                        xa7 xa7Var5 = (xa7) arrayList2.get(i8 - this.N);
                        if (xa7Var5 != null && xa7Var5.l0) {
                            int i25 = i8 + 1;
                            int i26 = i25 - this.N;
                            xa7Var5 = (i26 < 0 || i26 >= arrayList2.size()) ? null : (xa7) arrayList2.get(i25 - this.N);
                        }
                        z9 = xa7Var5 == null || xa7Var5.g2() != xa7Var2.g2();
                    }
                    int i27 = this.N;
                    boolean z23 = i15 == i27;
                    if (d == kg9Var.f) {
                        xa7 xa7Var6 = (xa7) arrayList2.get(i8 - i27);
                        if (D7 != null && !D7.i && !D7.n) {
                            i15 = i8 - 1;
                        }
                        if (!(xa7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && xa7Var6.b4() == xa7Var2.b4()) {
                            if (fna.B0) {
                                z15 = true;
                                z7 = (z15 || (!yv1Var.zb ? yv1Var.j8(xa7Var6, xa7Var2) : yv1Var.j8(xa7Var2, xa7Var6))) ? z15 : false;
                                if (z7) {
                                    if (xa7Var2.L3() || xa7Var6.L3()) {
                                        if (xa7Var2.L3() && xa7Var6.L3() && Math.abs(xa7Var2.k.fwd_from.date - xa7Var6.k.fwd_from.date) <= 300) {
                                            hfc hfcVar3 = xa7Var6.k.fwd_from;
                                            String str7 = hfcVar3.from_name;
                                            if (str7 == null || (str3 = xa7Var2.k.fwd_from.from_name) == null) {
                                                cic cicVar2 = hfcVar3.from_id;
                                                if (cicVar2 != null && xa7Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (fj3.n(xa7Var6.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (fj3.n(xa7Var6.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (yv1Var.e != null) {
                                            long d12 = xa7Var6.d1();
                                            boolean z24 = (d12 != xa7Var2.d1() || xa7Var2.L3() || xa7Var6.L3()) ? false : true;
                                            if (!z6 && z24 && d12 < 0 && yv1Var.e.megagroup && yv1Var.k4 != 9) {
                                                z24 = false;
                                            }
                                            if (z24 && yv1Var.d8()) {
                                                TLRPC.TL_forumTopic tL_forumTopic = xa7Var2.j1;
                                                if (tL_forumTopic == null) {
                                                    i12 = ((e) yv1Var).currentAccount;
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = xa7.j2(i12, xa7Var2.k, true, false);
                                                } else {
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = tL_forumTopic.id;
                                                }
                                                TLRPC.TL_forumTopic tL_forumTopic2 = xa7Var6.j1;
                                                if (tL_forumTopic2 == null) {
                                                    i11 = ((e) yv1Var).currentAccount;
                                                    z16 = z24;
                                                    j3 = xa7.j2(i11, xa7Var6.k, z17, z18);
                                                } else {
                                                    z16 = z24;
                                                    j3 = tL_forumTopic2.id;
                                                }
                                            } else {
                                                z16 = z24;
                                            }
                                            equals = z16;
                                            z7 = equals;
                                            if (fj3.n(xa7Var6.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (n6f.D(yv1Var.f) || n6f.B(yv1Var.f)) {
                                                if (!xa7Var2.k4() && !xa7Var6.k4()) {
                                                }
                                                z7 = false;
                                                if (fj3.n(xa7Var6.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (yv1Var.k4 == 7) {
                                                }
                                                if (fj3.n(xa7Var6.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (fj3.n(xa7Var6.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (fj3.n(xa7Var6.k.guestchat_via_from) != fj3.n(xa7Var2.k.guestchat_via_from)) {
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
                    if (pe2.T(yv1Var.e) && yv1Var.e.megagroup && xa7Var2.d1() <= 0 && (hfcVar = xa7Var2.k.fwd_from) != null && (hfcVar.saved_from_peer instanceof pic)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (message = xa7Var2.k) != null && message.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z25 = false;
                    xa7Var2.v6(false);
                    if (D7 != null) {
                        ArrayList arrayList8 = D7.d;
                        int i28 = 0;
                        while (i28 < arrayList8.size()) {
                            ((xa7) arrayList8.get(i28)).v6(z25);
                            i28++;
                            z25 = false;
                        }
                    }
                    if (!yv1Var.zb) {
                        z10 = z5;
                        z11 = z7;
                    } else {
                        if (D7 != null) {
                            z12 = true;
                            z10 = false;
                            z11 = false;
                            od2Var.setShowTopic(z12);
                            od2Var.N3(xa7Var2, D7, z10, z11, z9, z23);
                            od2Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() == 0);
                            od2Var.setHighlighted(yv1Var.k8 == Integer.MAX_VALUE && xa7Var2.j1() == yv1Var.k8);
                            if (od2Var.D6) {
                                if (yv1Var.o8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    od2Var.J3(true, yv1Var.r8, yv1Var.o8, yv1Var.m8 || currentTimeMillis - yv1Var.n8 < 200);
                                    if (yv1Var.m8) {
                                        yv1Var.n8 = currentTimeMillis;
                                    }
                                    yv1Var.m8 = false;
                                } else {
                                    Integer num = yv1Var.p8;
                                    if (num != null) {
                                        od2Var.H3(num.intValue());
                                    } else {
                                        byte[] bArr = yv1Var.q8;
                                        if (bArr != null) {
                                            od2Var.F3(bArr);
                                        }
                                    }
                                }
                                if (yv1Var.k8 != Integer.MAX_VALUE) {
                                    yv1Var.Uc();
                                }
                                indexOf = arrayList3.indexOf(xa7Var2);
                                if (indexOf != -1) {
                                    if (xa7Var2.D == 5 && (sVar = yv1Var.u3) != null && sVar.getTextureView() != null) {
                                        gn1 gn1Var = yv1Var.N7;
                                        if (gn1Var != null) {
                                            nm.r(gn1Var);
                                            yv1Var.N7 = null;
                                        }
                                        od2Var.getViewTreeObserver().addOnPreDrawListener(new iu1(this, od2Var, (byte) 0));
                                    } else if ((xa7Var2.X2() && !xa7Var2.T2()) || ((sa7Var = xa7Var2.N1) != null && sa7Var.h)) {
                                        if (!xa7Var2.N1.h || (rs1Var = yv1Var.e0) == null || rs1Var.P0 == null) {
                                            od2Var.getViewTreeObserver().addOnPreDrawListener(new iu1(this, od2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) yv1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) yv1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) yv1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                bt1 bt1Var = yv1Var.H1;
                                                int currentHeight = measuredHeight + (bt1Var != null ? bt1Var.getCurrentHeight() : 0);
                                                ps1 ps1Var = yv1Var.I1;
                                                int currentHeight2 = currentHeight + (ps1Var != null ? ps1Var.getCurrentHeight() : 0);
                                                z13 = ((e) yv1Var).inPreviewMode;
                                                i10 = (z13 ? nm.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + yv1Var.Z9;
                                            float height = yv1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            vc7 vc7Var = yv1Var.e0.P0;
                                            Rect rect = vc7Var.B0;
                                            if (!vc7Var.x0) {
                                                vc7Var.r = true;
                                                vc7Var.x0 = true;
                                                lc7 lc7Var = vc7Var.a0;
                                                if (lc7Var != null) {
                                                    lc7Var.invalidate();
                                                }
                                                e02 e02Var = vc7Var.Z;
                                                if (e02Var != null) {
                                                    e02Var.invalidate();
                                                }
                                                if (vc7Var.T != null) {
                                                    vc7Var.y0 = od2Var;
                                                    od2Var.setVisibility(4);
                                                    vc7Var.z0 = f;
                                                    vc7Var.A0 = height;
                                                    od2 od2Var2 = vc7Var.T;
                                                    od2 od2Var3 = vc7Var.y0;
                                                    od2Var2.l6 = od2Var3.l6;
                                                    od2Var2.u6 = od2Var3.u6;
                                                    od2Var2.n6 = od2Var3.n6;
                                                    od2Var2.p6 = od2Var3.p6;
                                                    od2Var2.r6 = od2Var3.r6;
                                                    od2Var2.t6 = od2Var3.t6;
                                                    od2Var2.M3(od2Var.getMessageObject(), null, od2Var.V2(), od2Var.W2(), od2Var.M2());
                                                    vd2 transitionParams = vc7Var.T.getTransitionParams();
                                                    transitionParams.h = vc7Var.T.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.N1 = 0.0f;
                                                    if (vc7Var.T.getTransitionParams().E0.left == vc7Var.T.getBackgroundDrawableLeft() && rect2.top == vc7Var.T.getBackgroundDrawableTop() && rect2.bottom == vc7Var.T.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(vc7Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(vc7Var.T.getBackgroundDrawableTop() - rect2.top);
                                                        if (od2Var.getMessageObject().b4()) {
                                                            rect.left = -(vc7Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = vc7Var.T.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i29 = vc7Var.T.ad;
                                                } else {
                                                    b = 1;
                                                }
                                                vc7Var.c(new fc7(vc7Var, b), false);
                                                vc7Var.I.invalidate();
                                                yv7.f(vc7Var.c).n(vc7Var, yv7.A3);
                                            }
                                            yv1Var.e0.P0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    rs1 rs1Var2 = yv1Var.e0;
                                    Runnable runnable = rs1Var2.j0;
                                    if (runnable != null) {
                                        nm.r(runnable);
                                        z14 = true;
                                        rs1Var2.k0 = true;
                                        rs1Var2.j0.run();
                                        rs1Var2.j0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    yv1Var.e0.U0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(xa7Var2.I0())) {
                                    hashMap.remove(xa7Var2.I0());
                                    es1Var = yv1Var.F0;
                                    if (es1Var != null) {
                                        sb2 sb2Var = yv1Var.l1;
                                        es1Var.O = kg9Var;
                                        es1Var.P = sb2Var;
                                        r13 = 0;
                                        es1Var.N = false;
                                        if (od2Var.Nb) {
                                            od2Var.Nb = r13;
                                            od2Var.setVisibility(r13);
                                        }
                                        yv1Var.kc(od2Var);
                                    }
                                }
                                r13 = 0;
                                if (od2Var.Nb) {
                                }
                                yv1Var.kc(od2Var);
                            }
                            if (yv1Var.k4 == 7 && yv1Var.N3 != null && (str2 = yv1Var.M3) != null) {
                                od2Var.I3(str2);
                            }
                            if (yv1Var.k8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(xa7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(xa7Var2.I0());
                                es1Var = yv1Var.F0;
                                if (es1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (od2Var.Nb) {
                            }
                            yv1Var.kc(od2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    od2Var.setShowTopic(z12);
                    od2Var.N3(xa7Var2, D7, z10, z11, z9, z23);
                    od2Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() == 0);
                    od2Var.setHighlighted(yv1Var.k8 == Integer.MAX_VALUE && xa7Var2.j1() == yv1Var.k8);
                    if (od2Var.D6) {
                    }
                    if (yv1Var.k4 == 7) {
                        od2Var.I3(str2);
                    }
                    if (yv1Var.k8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(xa7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (od2Var.Nb) {
                    }
                    yv1Var.kc(od2Var);
                }
                z3 = false;
                od2Var.w6 = z3;
                i5 = yv1Var.k4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                od2Var.z6 = j;
                if (i5 == 7) {
                }
                od2Var.A6 = n6f.B(yv1Var.f);
                od2Var.B6 = yv1Var.k4 == 2;
                od2Var.e7 = yv1Var.a8();
                od2Var.f7 = yv1Var.p8();
                od2Var.g7 = yv1Var.o8();
                od2Var.h7 = yv1Var.w7();
                od2Var.i7 = yv1Var.x7();
                if (xa7Var2.D4()) {
                }
                int i222 = i15 + 2;
                if (D7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i222);
                if (xa7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == kg9Var.f) {
                }
                if (pe2.T(yv1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z252 = false;
                xa7Var2.v6(false);
                if (D7 != null) {
                }
                if (!yv1Var.zb) {
                }
                z12 = true;
                od2Var.setShowTopic(z12);
                od2Var.N3(xa7Var2, D7, z10, z11, z9, z23);
                od2Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() == 0);
                od2Var.setHighlighted(yv1Var.k8 == Integer.MAX_VALUE && xa7Var2.j1() == yv1Var.k8);
                if (od2Var.D6) {
                }
                if (yv1Var.k4 == 7) {
                }
                if (yv1Var.k8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(xa7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (od2Var.Nb) {
                }
                yv1Var.kc(od2Var);
            }
        }
        z2 = false;
        od2Var.v6 = z2;
        if (yv1Var.k4 == 0) {
        }
        z3 = false;
        od2Var.w6 = z3;
        i5 = yv1Var.k4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        od2Var.z6 = j;
        if (i5 == 7) {
        }
        od2Var.A6 = n6f.B(yv1Var.f);
        od2Var.B6 = yv1Var.k4 == 2;
        od2Var.e7 = yv1Var.a8();
        od2Var.f7 = yv1Var.p8();
        od2Var.g7 = yv1Var.o8();
        od2Var.h7 = yv1Var.w7();
        od2Var.i7 = yv1Var.x7();
        if (xa7Var2.D4()) {
        }
        int i2222 = i15 + 2;
        if (D7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2222);
        if (xa7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == kg9Var.f) {
        }
        if (pe2.T(yv1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2522 = false;
        xa7Var2.v6(false);
        if (D7 != null) {
        }
        if (!yv1Var.zb) {
        }
        z12 = true;
        od2Var.setShowTopic(z12);
        od2Var.N3(xa7Var2, D7, z10, z11, z9, z23);
        od2Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() == 0);
        od2Var.setHighlighted(yv1Var.k8 == Integer.MAX_VALUE && xa7Var2.j1() == yv1Var.k8);
        if (od2Var.D6) {
        }
        if (yv1Var.k4 == 7) {
        }
        if (yv1Var.k8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(xa7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (od2Var.Nb) {
        }
        yv1Var.kc(od2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [as0, fu1] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        gu1 gu1Var;
        int i4;
        View view2;
        int i5;
        ub2 ub2Var = ub2.P[i];
        ub2 ub2Var2 = ub2.a;
        yv1 yv1Var = this.U;
        if (ub2Var == ub2Var2) {
            i5 = ((e) yv1Var).currentAccount;
            od2 od2Var = new od2(this.h, i5, true, yv1Var.lb, yv1Var.Na);
            od2Var.setResourcesProvider(yv1Var.Na);
            kv1 kv1Var = yv1Var.Fd;
            if (kv1Var == null) {
                kv1Var = new kv1(yv1Var);
                yv1Var.Fd = kv1Var;
            }
            od2Var.setDelegate(kv1Var);
            od2Var.vc = yv1Var.Zc;
            view = od2Var;
            if (yv1Var.h == null) {
                od2Var.setAllowAssistant(true);
                view = od2Var;
            }
        } else {
            boolean b = ub2Var.b();
            Context context = this.h;
            if (b) {
                om1 z = om1.z(context, ub2Var, true, yv1Var.Na);
                z.setAlwaysVisibleToUser(true);
                z.setInvalidateColors(true);
                z.setDelegate(new eu1(this));
                view = z;
            } else {
                if (ub2Var == ub2.c) {
                    ug2 ug2Var = new ug2(context, yv1Var.Na);
                    view2 = ug2Var;
                    if (!fna.B0) {
                        cke.X(ug2Var.getTextView(), aje.qf, yv1Var.Na);
                        cke.x(ug2Var.getBackgroundLayout(), ug2Var.getBackgroundLayout().getBackground(), aje.rf, yv1Var.Na, PorterDuff.Mode.MULTIPLY);
                        view2 = ug2Var;
                    }
                } else {
                    if (ub2Var == ub2.d) {
                        i4 = ((e) yv1Var).currentAccount;
                        ?? fu1Var = new fu1(this, context, i4, yv1Var.Na);
                        fu1Var.setDelegate(new ld1((Object) this, (byte) 12));
                        gu1Var = fu1Var;
                    } else if (ub2Var == ub2.e) {
                        view2 = new rc2(context, yv1Var.Na);
                    } else if (ub2Var == ub2.h) {
                        i3 = ((e) yv1Var).currentAccount;
                        view2 = new j6f(i3, yv1Var.Na, context);
                    } else if (ub2Var == ub2.n) {
                        view2 = new om1(yv1Var.Na, context, false);
                    } else if (ub2Var == ub2.r) {
                        i2 = ((e) yv1Var).currentAccount;
                        gu1Var = new gu1(this, context, i2, yv1Var.Na);
                    } else if (ub2Var == ub2.s) {
                        wd2 wd2Var = new wd2(context, yv1Var.Na);
                        kv1 kv1Var2 = yv1Var.Fd;
                        if (kv1Var2 == null) {
                            kv1Var2 = new kv1(yv1Var);
                            yv1Var.Fd = kv1Var2;
                        }
                        wd2Var.setDelegate(kv1Var2);
                        view2 = wd2Var;
                    } else {
                        view = null;
                    }
                    view = gu1Var;
                }
                view = view2;
            }
        }
        return ss6.i(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(kg9 kg9Var) {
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
        String d2;
        si7 si7Var;
        yv1 yv1Var = this.U;
        View view = kg9Var.a;
        if (hwg.c(view)) {
            yv1Var.Y7();
        }
        boolean z8 = view instanceof od2;
        boolean z9 = true;
        if (z8) {
            od2 od2Var = (od2) view;
            xa7 messageObject = od2Var.getMessageObject();
            od2Var.e7 = yv1Var.a8();
            od2Var.f7 = yv1Var.p8();
            od2Var.g7 = yv1Var.o8();
            od2Var.h7 = yv1Var.w7();
            od2Var.i7 = yv1Var.x7();
            od2Var.a4(-1, true, false);
            xa7 xa7Var = yv1Var.Z3;
            if (xa7Var != null && xa7Var.U(messageObject)) {
                od2Var.a4(yv1Var.a4 ? 1 : 0, false, false);
            }
            if (messageObject.R2() && (d2 = messageObject.d2()) != null && (si7Var = (si7) yv1Var.getMessagesController().H3.get(d2.replace("️", ""))) != null) {
                MediaController mediaController = yv1Var.getMediaController();
                j5 accountInstance = yv1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new di((Object) mediaController, (Object) si7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.v6(false)) {
                od2Var.N3(messageObject, od2Var.getCurrentMessagesGroup(), od2Var.V2(), od2Var.W2(), od2Var.M2(), od2Var.Q2());
            } else {
                ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((xa7) arrayList.get(i)).v6(false);
                    }
                }
            }
            aVar = ((e) yv1Var).actionBar;
            if (aVar.D() || yv1Var.m8()) {
                yv1Var.m8 = false;
                yv1Var.n8 = 0L;
                yv1Var.o8 = null;
                ArrayList arrayList2 = yv1Var.t4;
                od2Var.z3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = xa7.E0(messageObject.k) == yv1Var.q6 ? 0 : 1;
                if (yv1Var.t6[i2].indexOfKey(messageObject.j1()) >= 0) {
                    yv1Var.Rb(messageObject, od2Var, i2, false);
                    z3 = true;
                } else {
                    od2Var.setDrawSelectionBackground(false);
                    od2Var.B3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                od2Var.setDrawSelectionBackground(false);
                od2Var.B3(false, false, false);
                od2Var.z3(false, false);
                z5 = false;
                z4 = false;
            }
            od2Var.A3(!z4, z4 && z5);
            if (yv1Var.k4 != 7 || yv1Var.N3 == null || (str = yv1Var.M3) == null) {
                us1 us1Var = yv1Var.k3;
                if (us1Var != null && us1Var.getVisibility() == 0) {
                    if (yv1Var.getMediaDataController().f1[xa7.E0(messageObject.k) == yv1Var.i7 ? (char) 1 : (char) 0].indexOfKey(messageObject.j1()) >= 0 && yv1Var.getMediaDataController().h1 != null) {
                        od2Var.I3(yv1Var.getMediaDataController().h1);
                    }
                }
                od2Var.I3(null);
            } else {
                od2Var.I3(str);
            }
            z6 = ((e) yv1Var).inPreviewMode;
            if (!z6 || !od2Var.D6) {
                if (yv1Var.k8 != Integer.MAX_VALUE) {
                    if (od2Var.getMessageObject() == null || od2Var.getMessageObject().j1() != yv1Var.k8) {
                        if (od2Var.getCurrentMessagesGroup() != null) {
                            ra7 currentMessagesGroup2 = od2Var.getCurrentMessagesGroup();
                            int i3 = yv1Var.k8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                xa7 xa7Var2 = (xa7) arrayList3.get(i4);
                                if (xa7Var2 == null || xa7Var2.j1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    od2Var.setHighlighted(z7);
                    if (od2Var.D6) {
                        if (yv1Var.o8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!od2Var.J3(true, yv1Var.r8, yv1Var.o8, yv1Var.m8 || currentTimeMillis - yv1Var.n8 < 200) && yv1Var.l8) {
                                u41.b0(yv1Var).Q(R.raw.error, 36, ki6.M0(2131745999, null)).k(true);
                            }
                            yv1Var.l8 = false;
                            if (yv1Var.m8) {
                                yv1Var.n8 = currentTimeMillis;
                            }
                            yv1Var.m8 = false;
                        } else {
                            Integer num = yv1Var.p8;
                            if (num != null) {
                                od2Var.H3(num.intValue());
                            } else {
                                byte[] bArr = yv1Var.q8;
                                if (bArr != null) {
                                    od2Var.F3(bArr);
                                }
                            }
                        }
                    }
                    if (yv1Var.k8 != Integer.MAX_VALUE) {
                        yv1Var.Uc();
                    }
                }
                z7 = false;
                od2Var.setHighlighted(z7);
                if (od2Var.D6) {
                }
                if (yv1Var.k8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof om1) {
            om1 om1Var = (om1) view;
            om1Var.H = yv1Var.a8();
            om1Var.L = yv1Var.p8();
            om1Var.M = yv1Var.x7();
        } else if (view instanceof ug2) {
            ((ug2) view).getTextView().setTranslationX(yv1Var.x7() / 2.0f);
        }
        int b = kg9Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        xa7 xa7Var3 = (xa7) (this.P ? this.Q : this.R ? this.T : yv1Var.R6).get(b - i5);
        if (xa7Var3 == null || (message = xa7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) yv1Var).inPreviewMode;
        if (!z && yv1Var.k4 == 0 && !xa7.e5(xa7Var3.k) && !xa7Var3.t4()) {
            int i6 = yv1Var.I6 - 1;
            yv1Var.I6 = i6;
            if (i6 <= 0) {
                yv1Var.I6 = 0;
                yv1Var.J6 = true;
                yv1Var.Bc(false);
            } else {
                yv1Var.C1.c(2, i6, true);
            }
            yv1Var.getMessagesController().A3(pe2.T(yv1Var.e) ? yv1Var.e.id : 0L, xa7Var3.j1(), yv1Var.q6);
            xa7Var3.k.media_unread = false;
        }
        if (z8) {
            od2 od2Var2 = (od2) view;
            z2 = ((e) yv1Var).inPreviewMode;
            if (z2) {
                od2Var2.setHighlighted(true);
            } else {
                od2Var2.E3();
            }
        }
    }
}
