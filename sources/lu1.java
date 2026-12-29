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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lu1 extends fg9 {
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

    public lu1(yv1 yv1Var, Context context) {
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
        k2d k2dVar = yv1Var.f;
        this.n = k2dVar != null && k2dVar.bot;
        C(true);
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final void F(boolean z) {
        yv1 yv1Var = this.U;
        if (faf.w(yv1Var.f)) {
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

    public final void H(dc7 dc7Var) {
        yv1 yv1Var = this.U;
        int childCount = yv1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yv1Var.E0.getChildAt(i);
            if (childAt instanceof pd2) {
                pd2 pd2Var = (pd2) childAt;
                if (pd2Var.getMessageObject() == dc7Var) {
                    pd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        yv1 yv1Var = this.U;
        return faf.x(yv1Var.f) && yv1Var.b() == 0 && !yv1Var.Dd && yv1Var.k4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (z21.a) {
            ug4.b("notify data set changed fragmentOpened=" + yv1Var.l6);
        }
        if (z && yv1Var.l6) {
            lh9 itemAnimator = yv1Var.E0.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            yv1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            dc7 dc7Var = (dc7) arrayList.get(size);
            if (dc7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = dc7Var.k;
                if (message != null) {
                    aec aecVar = message.action;
                    if ((aecVar instanceof qhc) || (aecVar instanceof gec)) {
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
        dc7 messageObject;
        if (z21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            y69.r(z ? " with thanos effect" : "", sb);
        }
        yv1 yv1Var = this.U;
        z2 = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (z2) {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        if (z && yv1Var.F0 != null) {
            lh9 itemAnimator2 = yv1Var.E0.getItemAnimator();
            gs1 gs1Var2 = yv1Var.F0;
            if (itemAnimator2 == gs1Var2) {
                ci9 N = yv1Var.E0.N(i);
                if (N == null) {
                    gs1Var2.getClass();
                } else {
                    gs1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof pd2) && (messageObject = ((pd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ug4.g(e, true);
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
                if (childAt instanceof pd2) {
                    dc7 messageObject = ((pd2) childAt).getMessageObject();
                    dc7 dc7Var = yv1Var.i8;
                    if (messageObject == dc7Var) {
                        if (arrayList.indexOf(dc7Var) >= 0) {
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

    public final pd2 M(dc7 dc7Var, boolean z, boolean z2) {
        yv1 yv1Var = this.U;
        if (z) {
            int childCount = yv1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = yv1Var.E0.getChildAt(i);
                if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    if (pd2Var.getMessageObject() == dc7Var && TextUtils.equals(pd2Var.F5, pd2Var.W5.k.post_author)) {
                        pd2Var.P3(dc7Var, pd2Var.getCurrentMessagesGroup(), pd2Var.X2(), pd2Var.Y2(), pd2Var.O2(), pd2Var.S2());
                        return pd2Var;
                    }
                }
                i++;
                dc7Var = dc7Var;
            }
        }
        dc7 dc7Var2 = dc7Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : yv1Var.R6).indexOf(dc7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = yv1.ae;
        yv1.ae = i2 + 1;
        dc7Var2.m1 = i2;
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
        k2d k2dVar;
        k2d k2dVar2;
        k2d k2dVar3;
        int i;
        clc F1;
        clc F12;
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
            k2d k2dVar4 = yv1Var.f;
            if (k2dVar4 != null && !faf.v(k2dVar4) && !faf.B(yv1Var.f)) {
                clc F13 = yv1Var.getMessagesController().F1(yv1Var.f.id);
                int i4 = baf.U;
                if (F13 != null && ((F13.phone_country != null || F13.registration_month != null) && !mk7.O2(yv1Var.f) && yv1Var.k4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (faf.B(yv1Var.f) || ((k2dVar = yv1Var.f) != null && k2dVar.bot && !mk7.O2(k2dVar) && yv1Var.k4 == 0)) {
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
                k2dVar2 = yv1Var.f;
                if (k2dVar2 != null && !faf.v(k2dVar2) && !faf.B(yv1Var.f)) {
                    F1 = yv1Var.getMessagesController().F1(yv1Var.f.id);
                    int i9 = baf.U;
                    if (F1 != null && ((F1.phone_country != null || F1.registration_month != null) && !mk7.O2(yv1Var.f) && yv1Var.k4 == 0 && zArr[0])) {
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
                                if (i == 5 && !jb9.g(yv1Var.j4)) {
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
                if ((!faf.B(yv1Var.f) || ((k2dVar3 = yv1Var.f) != null && k2dVar3.bot && !mk7.O2(k2dVar3) && yv1Var.k4 == 0)) && zArr[0]) {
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
        k2dVar2 = yv1Var.f;
        if (k2dVar2 != null) {
            F1 = yv1Var.getMessagesController().F1(yv1Var.f.id);
            int i92 = baf.U;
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
        if (!faf.B(yv1Var.f)) {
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

    @Override // gh9
    public final int b() {
        this.y = -5;
        yv1 yv1Var = this.U;
        sp6 sp6Var = yv1Var.C8;
        if (yv1Var.j6.get(yv1Var.w4, 0) == 0) {
            return this.r;
        }
        k2d k2dVar = yv1Var.f;
        if (k2dVar == null || !k2dVar.bot || yv1Var.k4 != 0 || ((sp6Var.m() <= 0 || (((wsb) sp6Var.f(yv1Var.f.id)).description == null && ((wsb) sp6Var.f(yv1Var.f.id)).description_photo == null && ((wsb) sp6Var.f(yv1Var.f.id)).description_document == null)) && !faf.B(yv1Var.f) && !faf.w(yv1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // gh9
    public final long c(int i) {
        yv1 yv1Var = this.U;
        if (yv1Var.j6.get(yv1Var.w4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : yv1Var.R6;
        if (i >= this.N && i < this.O) {
            return ((dc7) arrayList.get(i - r1)).m1;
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

    @Override // gh9
    public final int d(int i) {
        yv1 yv1Var = this.U;
        if (yv1Var.j6.get(yv1Var.w4, 0) != 0 && i == this.y) {
            vb2 vb2Var = vb2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            vb2 vb2Var2 = vb2.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return vb2.c((dc7) (this.P ? this.Q : this.R ? this.T : yv1Var.R6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            vb2 vb2Var3 = vb2.a;
            return 3;
        }
        if (i == this.H) {
            vb2 vb2Var4 = vb2.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            vb2 vb2Var5 = vb2.a;
            return 7;
        }
        if (i == this.M) {
            vb2 vb2Var6 = vb2.a;
            return 8;
        }
        vb2 vb2Var7 = vb2.a;
        return 4;
    }

    @Override // fg9, gh9
    public final void f() {
        J(false);
    }

    @Override // fg9, gh9
    public final void g(int i) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item changed " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        if (!z || yv1Var.g1) {
            yv1Var.E0.setItemAnimator(null);
        } else {
            lh9 itemAnimator = yv1Var.E0.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // fg9, gh9
    public final void i(int i) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item inserted " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (z) {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // gh9
    public final void j(int i, int i2) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item moved" + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (z) {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // fg9, gh9
    public final void m(int i, int i2) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item range changed " + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (z) {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // fg9, gh9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (z21.a) {
            ug4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (z) {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            dc7 dc7Var = (dc7) arrayList.get(i3 - i4);
            dc7 dc7Var2 = (dc7) arrayList.get((i3 - this.N) - 1);
            if ((yv1Var.e != null && dc7Var.d1() == dc7Var2.d1()) || (yv1Var.f != null && dc7Var.c4() == dc7Var2.c4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // fg9, gh9
    public final void q(int i, int i2) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item range removed" + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (z) {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // fg9, gh9
    public final void s(int i) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item removed " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (z) {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.c5.containsKey(java.lang.Integer.valueOf(((dc7) r8.get(0)).j1())) != false) goto L138;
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
    
        if (dc7.G1(r5.k.peer_id) == dc7.G1(r8.k.peer_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06a4, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x064b, code lost:
    
        if (r8.Z1() == r5.Z1()) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x06a2, code lost:
    
        if (dc7.G1(r2) == dc7.G1(r5.k.fwd_from.from_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0966, code lost:
    
        if (r4.F0 == null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0401, code lost:
    
        if (r4.k4 != 9) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x042c, code lost:
    
        if (dc7.G1(r5.k.peer_id) == dc7.G1(r8.k.peer_id)) goto L273;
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
    
        if (dc7.G1(r9) == dc7.G1(r5.k.fwd_from.from_id)) goto L273;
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        l2d l2dVar;
        TLObject tLObject;
        String str;
        as0 as0Var;
        int i2;
        int i3;
        int i4;
        dc7 dc7Var;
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
        gs1 gs1Var;
        yb7 yb7Var;
        ts1 ts1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z13;
        boolean z14;
        s sVar;
        TLRPC.Message message;
        zhc zhcVar;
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
        dxb dxbVar;
        int i15 = i;
        View view = ci9Var.a;
        yv1 yv1Var = this.U;
        sp6 sp6Var = yv1Var.C8;
        ArrayList arrayList3 = yv1Var.P4;
        HashMap hashMap = yv1Var.Q4;
        if (i15 == this.x || i15 == this.y) {
            as0 as0Var2 = (as0) view;
            if (faf.B(yv1Var.f)) {
                as0Var = as0Var2;
                as0Var.b(false, 0L, fj6.M0(2131745796, null), null, null, null);
            } else {
                k2d k2dVar = yv1Var.f;
                if (k2dVar == null || k2dVar.id != 489000) {
                    wsb wsbVar = sp6Var.m() != 0 ? (wsb) sp6Var.f(yv1Var.f.id) : null;
                    boolean z21 = (wsbVar == null || (TextUtils.isEmpty(wsbVar.description) && wsbVar.description_photo == null && wsbVar.description_document == null)) && faf.v(yv1Var.f) && (l2dVar = yv1Var.z8) != null && l2dVar.bot_manager_id != 0 && yv1Var.f.bot_can_edit;
                    k2d k2dVar2 = yv1Var.f;
                    long j4 = k2dVar2 == null ? 0L : k2dVar2.id;
                    String str5 = wsbVar != null ? wsbVar.description : null;
                    if (wsbVar != null) {
                        TLObject tLObject2 = wsbVar.description_document;
                        if (tLObject2 == null) {
                            tLObject2 = wsbVar.description_photo;
                        }
                        tLObject = tLObject2;
                    } else {
                        tLObject = null;
                    }
                    if (z21) {
                        i2 = ((e) yv1Var).currentAccount;
                        str = gj3.k(i2, yv1Var.z8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    as0Var = as0Var2;
                    as0Var.b(true, j4, str5, tLObject, wsbVar, str);
                } else {
                    as0Var = as0Var2;
                    as0Var.b(false, 0L, fj6.M0(2131743032, null), null, null, null);
                }
            }
            yv1Var.fd(as0Var);
            return;
        }
        if (i15 == this.M) {
            ((kq0) view).setDialogId(yv1Var.a());
            return;
        }
        if (i15 == this.H) {
            baf bafVar = (baf) view;
            TLRPC.EncryptedChat encryptedChat = yv1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : yv1Var.a();
            bafVar.b(a, yv1Var.getMessagesController().F1(a));
            return;
        }
        if (i15 == this.J || i15 == this.I) {
            ((sc2) view).setProgressVisible(yv1Var.g7 > 1);
            return;
        }
        if (i15 == this.L) {
            if (yv1Var.getMessagesController().F1(yv1Var.a()) != null) {
                ((pm1) view).setCustomText(fj6.a0(null, null, 2131751717, fj6.N(yv1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.K) {
            if (yv1Var.getMessagesController().F1(yv1Var.a()) != null) {
                ((pm1) view).setCustomText(fj6.a0(null, null, 2131751716, fj6.N(yv1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.s) {
            pm1 pm1Var = (pm1) view;
            yv1Var.d6();
            pm1Var.setMessageObject(yv1Var.b4);
            int i16 = yv1Var.k4;
            if (i16 == 3) {
                pm1Var.setCustomText(fj6.M0(2131745423, null));
            } else if (i16 == 5) {
                pm1Var.setCustomText(fj6.M0(2131752614, null));
            } else if (i16 == 9) {
                pm1Var.setCustomText(fj6.M0(2131742204, null));
            }
            pm1Var.setAlpha(1.0f);
            pm1Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() != 0);
            return;
        }
        if (i15 == this.w) {
            pm1 pm1Var2 = (pm1) view;
            yv1Var.e6();
            pm1Var2.setMessageObject(yv1Var.c4);
            pm1Var2.setCustomText(fj6.M0(2131742205, null));
            pm1Var2.setAlpha(1.0f);
            pm1Var2.setSpoilersSuppressed(yv1Var.E0.getScrollState() != 0);
            return;
        }
        int i17 = this.N;
        if (i15 < i17 || i15 >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : yv1Var.R6;
        dc7 dc7Var2 = (dc7) arrayList4.get(i15 - i17);
        if (!(view instanceof pd2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof pm1)) {
                if (view instanceof vg2) {
                    vg2 vg2Var = (vg2) view;
                    vg2Var.setText(fj6.M0(2131743253, null));
                    vg2Var.getTextView().setTranslationX(yv1Var.x7() / 2.0f);
                    if (yv1Var.c8 != 0) {
                        yv1Var.c8 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((dc7Var2 == null || !dc7Var2.l0) && (i4 = (i3 = i15 + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                dc7 dc7Var3 = (dc7) arrayList5.get(i3 - this.N);
                if (dc7Var3 == null || !dc7Var3.l0) {
                    dc7Var = dc7Var3;
                } else {
                    int i18 = i15 + 2;
                    int i19 = i18 - this.N;
                    dc7Var = (i19 < 0 || i19 >= arrayList5.size()) ? null : (dc7) arrayList5.get(i18 - this.N);
                }
                z = dc7Var == null || !(dc7Var2 == null || dc7Var.g2() == dc7Var2.g2());
            } else {
                z = false;
            }
            pm1 pm1Var3 = (pm1) view;
            pm1Var3.H = yv1Var.a8();
            pm1Var3.L = yv1Var.p8();
            pm1Var3.M = yv1Var.x7();
            pm1Var3.I = qe2.c0(yv1Var.e);
            pm1Var3.J = qe2.p0(yv1Var.e);
            pm1Var3.K = faf.w(yv1Var.f);
            boolean z22 = pm1Var3.N != z;
            pm1Var3.N = z;
            pm1Var3.e0(dc7Var2, z22);
            pm1Var3.setAlpha(1.0f);
            pm1Var3.setShowTopic(true);
            pm1Var3.setSpoilersSuppressed(yv1Var.E0.getScrollState() != 0);
            return;
        }
        pd2 pd2Var = (pd2) view;
        xb7 D7 = yv1Var.D7(dc7Var2);
        pd2Var.l6 = yv1Var.e != null || faf.D(yv1Var.f) || faf.B(yv1Var.f) || yv1Var.k4 == 7;
        pd2Var.y.a(false, false);
        pd2Var.m6 = faf.w(yv1Var.f);
        pd2Var.y6 = yv1Var.m8();
        int i20 = yv1Var.k4;
        pd2Var.n6 = i20 == 3;
        pd2Var.o6 = i20 == 3 && yv1Var.yb;
        k2d k2dVar3 = yv1Var.f;
        pd2Var.p6 = k2dVar3 != null && k2dVar3.bot;
        pd2Var.q6 = qe2.T(yv1Var.e) && yv1Var.e.megagroup;
        pd2Var.r6 = qe2.c0(yv1Var.e);
        pd2Var.s6 = qe2.p0(yv1Var.e);
        pd2Var.t6 = qe2.c0(yv1Var.e) && yv1Var.B4 && yv1Var.b() == 1;
        pd2Var.u6 = (yv1Var.w4 != 0 || (pd2Var.r6 && yv1Var.B4)) && !pd2Var.s6;
        int i21 = yv1Var.k4;
        if (i21 != 1 && i21 != 9 && qe2.T(yv1Var.e)) {
            bxb bxbVar = yv1Var.e;
            if (bxbVar.has_link && !bxbVar.megagroup) {
                z2 = true;
                pd2Var.v6 = z2;
                if (yv1Var.k4 == 0) {
                    if (!yv1Var.c5.containsKey(Integer.valueOf(dc7Var2.j1()))) {
                        if (D7 != null) {
                            ArrayList arrayList6 = D7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    pd2Var.w6 = z3;
                    i5 = yv1Var.k4;
                    if (i5 != 1 || i5 == 9 || (dxbVar = yv1Var.y8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = dxbVar.linked_chat_id;
                    }
                    pd2Var.z6 = j;
                    if (i5 == 7 || yv1Var.h4 != 1) {
                        pd2Var.A6 = faf.B(yv1Var.f);
                    } else {
                        pd2Var.A6 = faf.A(dc7.E0(dc7Var2.k));
                    }
                    pd2Var.B6 = yv1Var.k4 == 2;
                    pd2Var.e7 = yv1Var.a8();
                    pd2Var.f7 = yv1Var.p8();
                    pd2Var.g7 = yv1Var.o8();
                    pd2Var.h7 = yv1Var.w7();
                    pd2Var.i7 = yv1Var.x7();
                    if (dc7Var2.E4()) {
                        nm.L(pd2Var, new sd((byte) 10));
                    }
                    int i22 = i15 + 2;
                    if (D7 != null) {
                        ArrayList arrayList7 = D7.e;
                        ub7 e = D7.e(dc7Var2);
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
                    if ((dc7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d2 == ci9Var.f) {
                        arrayList2 = arrayList;
                        dc7 dc7Var4 = (dc7) arrayList2.get(i6 - this.N);
                        z8 = z4;
                        if (dc7Var4.c4() == dc7Var2.c4()) {
                            if (apa.B0) {
                                i13 = i7;
                                z19 = true;
                                z5 = (z19 || (!yv1Var.zb ? yv1Var.j8(dc7Var2, dc7Var4) : yv1Var.j8(dc7Var4, dc7Var2))) ? z19 : false;
                                if (z5) {
                                    TLRPC.Message message2 = dc7Var4.k;
                                    i8 = i13;
                                    if (message2 == null || message2.paid_message_stars <= 0) {
                                        if (dc7Var2.M3() || dc7Var4.M3()) {
                                            if (dc7Var2.M3() && dc7Var4.M3() && Math.abs(dc7Var4.k.fwd_from.date - dc7Var2.k.fwd_from.date) <= 300) {
                                                zhc zhcVar2 = dc7Var4.k.fwd_from;
                                                String str6 = zhcVar2.from_name;
                                                if (str6 == null || (str4 = dc7Var2.k.fwd_from.from_name) == null) {
                                                    ukc ukcVar = zhcVar2.from_id;
                                                    if (ukcVar != null && dc7Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (gj3.n(dc7Var4.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (yv1Var.e != null) {
                                            long d1 = dc7Var4.d1();
                                            z5 = d1 == dc7Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (yv1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (gj3.n(dc7Var4.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!faf.D(yv1Var.f) && !faf.B(yv1Var.f)) {
                                                if (yv1Var.k4 == 7) {
                                                }
                                                if (gj3.n(dc7Var4.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!dc7Var2.l4() && !dc7Var4.l4()) {
                                            }
                                            z5 = equals2;
                                            if (gj3.n(dc7Var4.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (gj3.n(dc7Var4.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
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
                        dc7 dc7Var5 = (dc7) arrayList2.get(i8 - this.N);
                        if (dc7Var5 != null && dc7Var5.l0) {
                            int i25 = i8 + 1;
                            int i26 = i25 - this.N;
                            dc7Var5 = (i26 < 0 || i26 >= arrayList2.size()) ? null : (dc7) arrayList2.get(i25 - this.N);
                        }
                        z9 = dc7Var5 == null || dc7Var5.g2() != dc7Var2.g2();
                    }
                    int i27 = this.N;
                    boolean z23 = i15 == i27;
                    if (d == ci9Var.f) {
                        dc7 dc7Var6 = (dc7) arrayList2.get(i8 - i27);
                        if (D7 != null && !D7.i && !D7.n) {
                            i15 = i8 - 1;
                        }
                        if (!(dc7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && dc7Var6.c4() == dc7Var2.c4()) {
                            if (apa.B0) {
                                z15 = true;
                                z7 = (z15 || (!yv1Var.zb ? yv1Var.j8(dc7Var6, dc7Var2) : yv1Var.j8(dc7Var2, dc7Var6))) ? z15 : false;
                                if (z7) {
                                    if (dc7Var2.M3() || dc7Var6.M3()) {
                                        if (dc7Var2.M3() && dc7Var6.M3() && Math.abs(dc7Var2.k.fwd_from.date - dc7Var6.k.fwd_from.date) <= 300) {
                                            zhc zhcVar3 = dc7Var6.k.fwd_from;
                                            String str7 = zhcVar3.from_name;
                                            if (str7 == null || (str3 = dc7Var2.k.fwd_from.from_name) == null) {
                                                ukc ukcVar2 = zhcVar3.from_id;
                                                if (ukcVar2 != null && dc7Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (gj3.n(dc7Var6.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (gj3.n(dc7Var6.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (yv1Var.e != null) {
                                            long d12 = dc7Var6.d1();
                                            boolean z24 = (d12 != dc7Var2.d1() || dc7Var2.M3() || dc7Var6.M3()) ? false : true;
                                            if (!z6 && z24 && d12 < 0 && yv1Var.e.megagroup && yv1Var.k4 != 9) {
                                                z24 = false;
                                            }
                                            if (z24 && yv1Var.d8()) {
                                                TLRPC.TL_forumTopic tL_forumTopic = dc7Var2.j1;
                                                if (tL_forumTopic == null) {
                                                    i12 = ((e) yv1Var).currentAccount;
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = dc7.j2(i12, dc7Var2.k, true, false);
                                                } else {
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = tL_forumTopic.id;
                                                }
                                                TLRPC.TL_forumTopic tL_forumTopic2 = dc7Var6.j1;
                                                if (tL_forumTopic2 == null) {
                                                    i11 = ((e) yv1Var).currentAccount;
                                                    z16 = z24;
                                                    j3 = dc7.j2(i11, dc7Var6.k, z17, z18);
                                                } else {
                                                    z16 = z24;
                                                    j3 = tL_forumTopic2.id;
                                                }
                                            } else {
                                                z16 = z24;
                                            }
                                            equals = z16;
                                            z7 = equals;
                                            if (gj3.n(dc7Var6.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (faf.D(yv1Var.f) || faf.B(yv1Var.f)) {
                                                if (!dc7Var2.l4() && !dc7Var6.l4()) {
                                                }
                                                z7 = false;
                                                if (gj3.n(dc7Var6.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (yv1Var.k4 == 7) {
                                                }
                                                if (gj3.n(dc7Var6.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (gj3.n(dc7Var6.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (gj3.n(dc7Var6.k.guestchat_via_from) != gj3.n(dc7Var2.k.guestchat_via_from)) {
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
                    if (qe2.T(yv1Var.e) && yv1Var.e.megagroup && dc7Var2.d1() <= 0 && (zhcVar = dc7Var2.k.fwd_from) != null && (zhcVar.saved_from_peer instanceof hlc)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (message = dc7Var2.k) != null && message.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z25 = false;
                    dc7Var2.w6(false);
                    if (D7 != null) {
                        ArrayList arrayList8 = D7.d;
                        int i28 = 0;
                        while (i28 < arrayList8.size()) {
                            ((dc7) arrayList8.get(i28)).w6(z25);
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
                            pd2Var.setShowTopic(z12);
                            pd2Var.P3(dc7Var2, D7, z10, z11, z9, z23);
                            pd2Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() == 0);
                            pd2Var.setHighlighted(yv1Var.k8 == Integer.MAX_VALUE && dc7Var2.j1() == yv1Var.k8);
                            if (pd2Var.D6) {
                                if (yv1Var.o8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    pd2Var.L3(true, yv1Var.r8, yv1Var.o8, yv1Var.m8 || currentTimeMillis - yv1Var.n8 < 200);
                                    if (yv1Var.m8) {
                                        yv1Var.n8 = currentTimeMillis;
                                    }
                                    yv1Var.m8 = false;
                                } else {
                                    Integer num = yv1Var.p8;
                                    if (num != null) {
                                        pd2Var.J3(num.intValue());
                                    } else {
                                        byte[] bArr = yv1Var.q8;
                                        if (bArr != null) {
                                            pd2Var.H3(bArr);
                                        }
                                    }
                                }
                                if (yv1Var.k8 != Integer.MAX_VALUE) {
                                    yv1Var.Wc();
                                }
                                indexOf = arrayList3.indexOf(dc7Var2);
                                if (indexOf != -1) {
                                    if (dc7Var2.D == 5 && (sVar = yv1Var.u3) != null && sVar.getTextureView() != null) {
                                        hn1 hn1Var = yv1Var.N7;
                                        if (hn1Var != null) {
                                            nm.r(hn1Var);
                                            yv1Var.N7 = null;
                                        }
                                        pd2Var.getViewTreeObserver().addOnPreDrawListener(new ju1(this, pd2Var, (byte) 0));
                                    } else if ((dc7Var2.Y2() && !dc7Var2.U2()) || ((yb7Var = dc7Var2.N1) != null && yb7Var.h)) {
                                        if (!dc7Var2.N1.h || (ts1Var = yv1Var.e0) == null || ts1Var.P0 == null) {
                                            pd2Var.getViewTreeObserver().addOnPreDrawListener(new ju1(this, pd2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) yv1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) yv1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) yv1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                dt1 dt1Var = yv1Var.H1;
                                                int currentHeight = measuredHeight + (dt1Var != null ? dt1Var.getCurrentHeight() : 0);
                                                rs1 rs1Var = yv1Var.I1;
                                                int currentHeight2 = currentHeight + (rs1Var != null ? rs1Var.getCurrentHeight() : 0);
                                                z13 = ((e) yv1Var).inPreviewMode;
                                                i10 = (z13 ? nm.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + yv1Var.Z9;
                                            float height = yv1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            be7 be7Var = yv1Var.e0.P0;
                                            Rect rect = be7Var.B0;
                                            if (!be7Var.x0) {
                                                be7Var.r = true;
                                                be7Var.x0 = true;
                                                rd7 rd7Var = be7Var.a0;
                                                if (rd7Var != null) {
                                                    rd7Var.invalidate();
                                                }
                                                f02 f02Var = be7Var.Z;
                                                if (f02Var != null) {
                                                    f02Var.invalidate();
                                                }
                                                if (be7Var.T != null) {
                                                    be7Var.y0 = pd2Var;
                                                    pd2Var.setVisibility(4);
                                                    be7Var.z0 = f;
                                                    be7Var.A0 = height;
                                                    pd2 pd2Var2 = be7Var.T;
                                                    pd2 pd2Var3 = be7Var.y0;
                                                    pd2Var2.l6 = pd2Var3.l6;
                                                    pd2Var2.u6 = pd2Var3.u6;
                                                    pd2Var2.n6 = pd2Var3.n6;
                                                    pd2Var2.p6 = pd2Var3.p6;
                                                    pd2Var2.r6 = pd2Var3.r6;
                                                    pd2Var2.t6 = pd2Var3.t6;
                                                    pd2Var2.O3(pd2Var.getMessageObject(), null, pd2Var.X2(), pd2Var.Y2(), pd2Var.O2());
                                                    wd2 transitionParams = be7Var.T.getTransitionParams();
                                                    transitionParams.h = be7Var.T.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.N1 = 0.0f;
                                                    if (be7Var.T.getTransitionParams().E0.left == be7Var.T.getBackgroundDrawableLeft() && rect2.top == be7Var.T.getBackgroundDrawableTop() && rect2.bottom == be7Var.T.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(be7Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(be7Var.T.getBackgroundDrawableTop() - rect2.top);
                                                        if (pd2Var.getMessageObject().c4()) {
                                                            rect.left = -(be7Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = be7Var.T.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i29 = be7Var.T.od;
                                                } else {
                                                    b = 1;
                                                }
                                                be7Var.c(new ld7(be7Var, b), false);
                                                be7Var.I.invalidate();
                                                ex7.f(be7Var.c).n(be7Var, ex7.A3);
                                            }
                                            yv1Var.e0.P0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    ts1 ts1Var2 = yv1Var.e0;
                                    Runnable runnable = ts1Var2.j0;
                                    if (runnable != null) {
                                        nm.r(runnable);
                                        z14 = true;
                                        ts1Var2.k0 = true;
                                        ts1Var2.j0.run();
                                        ts1Var2.j0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    yv1Var.e0.U0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(dc7Var2.I0())) {
                                    hashMap.remove(dc7Var2.I0());
                                    gs1Var = yv1Var.F0;
                                    if (gs1Var != null) {
                                        tb2 tb2Var = yv1Var.l1;
                                        gs1Var.O = ci9Var;
                                        gs1Var.P = tb2Var;
                                        r13 = 0;
                                        gs1Var.N = false;
                                        if (pd2Var.bc) {
                                            pd2Var.bc = r13;
                                            pd2Var.setVisibility(r13);
                                        }
                                        yv1Var.mc(pd2Var);
                                    }
                                }
                                r13 = 0;
                                if (pd2Var.bc) {
                                }
                                yv1Var.mc(pd2Var);
                            }
                            if (yv1Var.k4 == 7 && yv1Var.N3 != null && (str2 = yv1Var.M3) != null) {
                                pd2Var.K3(str2);
                            }
                            if (yv1Var.k8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(dc7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(dc7Var2.I0());
                                gs1Var = yv1Var.F0;
                                if (gs1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (pd2Var.bc) {
                            }
                            yv1Var.mc(pd2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    pd2Var.setShowTopic(z12);
                    pd2Var.P3(dc7Var2, D7, z10, z11, z9, z23);
                    pd2Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() == 0);
                    pd2Var.setHighlighted(yv1Var.k8 == Integer.MAX_VALUE && dc7Var2.j1() == yv1Var.k8);
                    if (pd2Var.D6) {
                    }
                    if (yv1Var.k4 == 7) {
                        pd2Var.K3(str2);
                    }
                    if (yv1Var.k8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(dc7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (pd2Var.bc) {
                    }
                    yv1Var.mc(pd2Var);
                }
                z3 = false;
                pd2Var.w6 = z3;
                i5 = yv1Var.k4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                pd2Var.z6 = j;
                if (i5 == 7) {
                }
                pd2Var.A6 = faf.B(yv1Var.f);
                pd2Var.B6 = yv1Var.k4 == 2;
                pd2Var.e7 = yv1Var.a8();
                pd2Var.f7 = yv1Var.p8();
                pd2Var.g7 = yv1Var.o8();
                pd2Var.h7 = yv1Var.w7();
                pd2Var.i7 = yv1Var.x7();
                if (dc7Var2.E4()) {
                }
                int i222 = i15 + 2;
                if (D7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i222);
                if (dc7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == ci9Var.f) {
                }
                if (qe2.T(yv1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z252 = false;
                dc7Var2.w6(false);
                if (D7 != null) {
                }
                if (!yv1Var.zb) {
                }
                z12 = true;
                pd2Var.setShowTopic(z12);
                pd2Var.P3(dc7Var2, D7, z10, z11, z9, z23);
                pd2Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() == 0);
                pd2Var.setHighlighted(yv1Var.k8 == Integer.MAX_VALUE && dc7Var2.j1() == yv1Var.k8);
                if (pd2Var.D6) {
                }
                if (yv1Var.k4 == 7) {
                }
                if (yv1Var.k8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(dc7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (pd2Var.bc) {
                }
                yv1Var.mc(pd2Var);
            }
        }
        z2 = false;
        pd2Var.v6 = z2;
        if (yv1Var.k4 == 0) {
        }
        z3 = false;
        pd2Var.w6 = z3;
        i5 = yv1Var.k4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        pd2Var.z6 = j;
        if (i5 == 7) {
        }
        pd2Var.A6 = faf.B(yv1Var.f);
        pd2Var.B6 = yv1Var.k4 == 2;
        pd2Var.e7 = yv1Var.a8();
        pd2Var.f7 = yv1Var.p8();
        pd2Var.g7 = yv1Var.o8();
        pd2Var.h7 = yv1Var.w7();
        pd2Var.i7 = yv1Var.x7();
        if (dc7Var2.E4()) {
        }
        int i2222 = i15 + 2;
        if (D7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2222);
        if (dc7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == ci9Var.f) {
        }
        if (qe2.T(yv1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2522 = false;
        dc7Var2.w6(false);
        if (D7 != null) {
        }
        if (!yv1Var.zb) {
        }
        z12 = true;
        pd2Var.setShowTopic(z12);
        pd2Var.P3(dc7Var2, D7, z10, z11, z9, z23);
        pd2Var.setSpoilersSuppressed(yv1Var.E0.getScrollState() == 0);
        pd2Var.setHighlighted(yv1Var.k8 == Integer.MAX_VALUE && dc7Var2.j1() == yv1Var.k8);
        if (pd2Var.D6) {
        }
        if (yv1Var.k4 == 7) {
        }
        if (yv1Var.k8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(dc7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (pd2Var.bc) {
        }
        yv1Var.mc(pd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [as0, gu1] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        hu1 hu1Var;
        int i4;
        View view2;
        int i5;
        vb2 vb2Var = vb2.P[i];
        vb2 vb2Var2 = vb2.a;
        yv1 yv1Var = this.U;
        if (vb2Var == vb2Var2) {
            i5 = ((e) yv1Var).currentAccount;
            pd2 pd2Var = new pd2(this.h, i5, true, yv1Var.lb, yv1Var.Na);
            pd2Var.setResourcesProvider(yv1Var.Na);
            kv1 kv1Var = yv1Var.Fd;
            if (kv1Var == null) {
                kv1Var = new kv1(yv1Var);
                yv1Var.Fd = kv1Var;
            }
            pd2Var.setDelegate(kv1Var);
            pd2Var.Jc = yv1Var.Zc;
            view = pd2Var;
            if (yv1Var.h == null) {
                pd2Var.setAllowAssistant(true);
                view = pd2Var;
            }
        } else {
            boolean b = vb2Var.b();
            Context context = this.h;
            if (b) {
                pm1 z = pm1.z(context, vb2Var, true, yv1Var.Na);
                z.setAlwaysVisibleToUser(true);
                z.setInvalidateColors(true);
                z.setDelegate(new fu1(this));
                view = z;
            } else {
                if (vb2Var == vb2.c) {
                    vg2 vg2Var = new vg2(context, yv1Var.Na);
                    view2 = vg2Var;
                    if (!apa.B0) {
                        ane.X(vg2Var.getTextView(), yle.qf, yv1Var.Na);
                        ane.x(vg2Var.getBackgroundLayout(), vg2Var.getBackgroundLayout().getBackground(), yle.rf, yv1Var.Na, PorterDuff.Mode.MULTIPLY);
                        view2 = vg2Var;
                    }
                } else {
                    if (vb2Var == vb2.d) {
                        i4 = ((e) yv1Var).currentAccount;
                        ?? gu1Var = new gu1(this, context, i4, yv1Var.Na);
                        gu1Var.setDelegate(new md1((Object) this, (byte) 12));
                        hu1Var = gu1Var;
                    } else if (vb2Var == vb2.e) {
                        view2 = new sc2(context, yv1Var.Na);
                    } else if (vb2Var == vb2.h) {
                        i3 = ((e) yv1Var).currentAccount;
                        view2 = new baf(i3, yv1Var.Na, context);
                    } else if (vb2Var == vb2.n) {
                        view2 = new pm1(yv1Var.Na, context, false);
                    } else if (vb2Var == vb2.r) {
                        i2 = ((e) yv1Var).currentAccount;
                        hu1Var = new hu1(this, context, i2, yv1Var.Na);
                    } else if (vb2Var == vb2.s) {
                        xd2 xd2Var = new xd2(context, yv1Var.Na);
                        kv1 kv1Var2 = yv1Var.Fd;
                        if (kv1Var2 == null) {
                            kv1Var2 = new kv1(yv1Var);
                            yv1Var.Fd = kv1Var2;
                        }
                        xd2Var.setDelegate(kv1Var2);
                        view2 = xd2Var;
                    } else {
                        view = null;
                    }
                    view = hu1Var;
                }
                view = view2;
            }
        }
        return zt6.i(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ci9 ci9Var) {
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
        xj7 xj7Var;
        yv1 yv1Var = this.U;
        View view = ci9Var.a;
        if (vzg.c(view)) {
            yv1Var.Y7();
        }
        boolean z8 = view instanceof pd2;
        boolean z9 = true;
        if (z8) {
            pd2 pd2Var = (pd2) view;
            dc7 messageObject = pd2Var.getMessageObject();
            pd2Var.e7 = yv1Var.a8();
            pd2Var.f7 = yv1Var.p8();
            pd2Var.g7 = yv1Var.o8();
            pd2Var.h7 = yv1Var.w7();
            pd2Var.i7 = yv1Var.x7();
            pd2Var.d4(-1, true, false);
            dc7 dc7Var = yv1Var.Z3;
            if (dc7Var != null && dc7Var.U(messageObject)) {
                pd2Var.d4(yv1Var.a4 ? 1 : 0, false, false);
            }
            if (messageObject.S2() && (d2 = messageObject.d2()) != null && (xj7Var = (xj7) yv1Var.getMessagesController().H3.get(d2.replace("️", ""))) != null) {
                MediaController mediaController = yv1Var.getMediaController();
                j5 accountInstance = yv1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new di((Object) mediaController, (Object) xj7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.w6(false)) {
                pd2Var.P3(messageObject, pd2Var.getCurrentMessagesGroup(), pd2Var.X2(), pd2Var.Y2(), pd2Var.O2(), pd2Var.S2());
            } else {
                xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((dc7) arrayList.get(i)).w6(false);
                    }
                }
            }
            aVar = ((e) yv1Var).actionBar;
            if (aVar.D() || yv1Var.m8()) {
                yv1Var.m8 = false;
                yv1Var.n8 = 0L;
                yv1Var.o8 = null;
                ArrayList arrayList2 = yv1Var.t4;
                pd2Var.B3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = dc7.E0(messageObject.k) == yv1Var.q6 ? 0 : 1;
                if (yv1Var.t6[i2].indexOfKey(messageObject.j1()) >= 0) {
                    yv1Var.Rb(messageObject, pd2Var, i2, false);
                    z3 = true;
                } else {
                    pd2Var.setDrawSelectionBackground(false);
                    pd2Var.D3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                pd2Var.setDrawSelectionBackground(false);
                pd2Var.D3(false, false, false);
                pd2Var.B3(false, false);
                z5 = false;
                z4 = false;
            }
            pd2Var.C3(!z4, z4 && z5);
            if (yv1Var.k4 != 7 || yv1Var.N3 == null || (str = yv1Var.M3) == null) {
                ws1 ws1Var = yv1Var.k3;
                if (ws1Var != null && ws1Var.getVisibility() == 0) {
                    if (yv1Var.getMediaDataController().f1[dc7.E0(messageObject.k) == yv1Var.i7 ? (char) 1 : (char) 0].indexOfKey(messageObject.j1()) >= 0 && yv1Var.getMediaDataController().h1 != null) {
                        pd2Var.K3(yv1Var.getMediaDataController().h1);
                    }
                }
                pd2Var.K3(null);
            } else {
                pd2Var.K3(str);
            }
            z6 = ((e) yv1Var).inPreviewMode;
            if (!z6 || !pd2Var.D6) {
                if (yv1Var.k8 != Integer.MAX_VALUE) {
                    if (pd2Var.getMessageObject() == null || pd2Var.getMessageObject().j1() != yv1Var.k8) {
                        if (pd2Var.getCurrentMessagesGroup() != null) {
                            xb7 currentMessagesGroup2 = pd2Var.getCurrentMessagesGroup();
                            int i3 = yv1Var.k8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                dc7 dc7Var2 = (dc7) arrayList3.get(i4);
                                if (dc7Var2 == null || dc7Var2.j1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    pd2Var.setHighlighted(z7);
                    if (pd2Var.D6) {
                        if (yv1Var.o8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!pd2Var.L3(true, yv1Var.r8, yv1Var.o8, yv1Var.m8 || currentTimeMillis - yv1Var.n8 < 200) && yv1Var.l8) {
                                v41.b0(yv1Var).Q(R.raw.error, 36, fj6.M0(2131745966, null)).k(true);
                            }
                            yv1Var.l8 = false;
                            if (yv1Var.m8) {
                                yv1Var.n8 = currentTimeMillis;
                            }
                            yv1Var.m8 = false;
                        } else {
                            Integer num = yv1Var.p8;
                            if (num != null) {
                                pd2Var.J3(num.intValue());
                            } else {
                                byte[] bArr = yv1Var.q8;
                                if (bArr != null) {
                                    pd2Var.H3(bArr);
                                }
                            }
                        }
                    }
                    if (yv1Var.k8 != Integer.MAX_VALUE) {
                        yv1Var.Wc();
                    }
                }
                z7 = false;
                pd2Var.setHighlighted(z7);
                if (pd2Var.D6) {
                }
                if (yv1Var.k8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof pm1) {
            pm1 pm1Var = (pm1) view;
            pm1Var.H = yv1Var.a8();
            pm1Var.L = yv1Var.p8();
            pm1Var.M = yv1Var.x7();
        } else if (view instanceof vg2) {
            ((vg2) view).getTextView().setTranslationX(yv1Var.x7() / 2.0f);
        }
        int b = ci9Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        dc7 dc7Var3 = (dc7) (this.P ? this.Q : this.R ? this.T : yv1Var.R6).get(b - i5);
        if (dc7Var3 == null || (message = dc7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) yv1Var).inPreviewMode;
        if (!z && yv1Var.k4 == 0 && !dc7.f5(dc7Var3.k) && !dc7Var3.u4()) {
            int i6 = yv1Var.I6 - 1;
            yv1Var.I6 = i6;
            if (i6 <= 0) {
                yv1Var.I6 = 0;
                yv1Var.J6 = true;
                yv1Var.Dc(false);
            } else {
                yv1Var.C1.c(2, i6, true);
            }
            yv1Var.getMessagesController().y3(qe2.T(yv1Var.e) ? yv1Var.e.id : 0L, dc7Var3.j1(), yv1Var.q6);
            dc7Var3.k.media_unread = false;
        }
        if (z8) {
            pd2 pd2Var2 = (pd2) view;
            z2 = ((e) yv1Var).inPreviewMode;
            if (z2) {
                pd2Var2.setHighlighted(true);
            } else {
                pd2Var2.G3();
            }
        }
    }
}
