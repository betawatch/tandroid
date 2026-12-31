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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nt1 extends ua9 {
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
    public final /* synthetic */ wu1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public nt1(wu1 wu1Var, Context context) {
        this.U = wu1Var;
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
        s8d s8dVar = wu1Var.f;
        this.n = s8dVar != null && s8dVar.bot;
        C(true);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final void F(boolean z) {
        wu1 wu1Var = this.U;
        if (iif.w(wu1Var.f)) {
            if (z) {
                wu1Var.Dd = true;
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

    public final void H(z77 z77Var) {
        wu1 wu1Var = this.U;
        int childCount = wu1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wu1Var.E0.getChildAt(i);
            if (childAt instanceof hc2) {
                hc2 hc2Var = (hc2) childAt;
                if (hc2Var.getMessageObject() == z77Var) {
                    hc2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        wu1 wu1Var = this.U;
        return iif.x(wu1Var.f) && wu1Var.b() == 0 && !wu1Var.Dd && wu1Var.k4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        wu1 wu1Var = this.U;
        ArrayList arrayList = wu1Var.R6;
        if (n21.a) {
            qe4.b("notify data set changed fragmentOpened=" + wu1Var.l6);
        }
        if (z && wu1Var.l6) {
            ac9 itemAnimator = wu1Var.E0.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            wu1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            z77 z77Var = (z77) arrayList.get(size);
            if (z77Var.l0) {
                size--;
            } else {
                fac facVar = z77Var.k;
                if (facVar != null) {
                    gac gacVar = facVar.action;
                    if ((gacVar instanceof zdc) || (gacVar instanceof oac)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = wu1Var.Z6;
        if ((zArr[0] && (wu1Var.i7 == 0 || zArr[1])) || z2) {
            z3 = ((e) wu1Var).fragmentBeginToShow;
            wu1Var.e5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        z77 messageObject;
        if (n21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            dd8.q(z ? " with thanos effect" : "", sb);
        }
        wu1 wu1Var = this.U;
        z2 = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (z2) {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        if (z && wu1Var.F0 != null) {
            ac9 itemAnimator2 = wu1Var.E0.getItemAnimator();
            lr1 lr1Var2 = wu1Var.F0;
            if (itemAnimator2 == lr1Var2) {
                rc9 N = wu1Var.E0.N(i);
                if (N == null) {
                    lr1Var2.getClass();
                } else {
                    lr1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof hc2) && (messageObject = ((hc2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        wu1 wu1Var = this.U;
        ArrayList arrayList = wu1Var.R6;
        if (wu1Var.G0 == null || this.P || this.R) {
            return;
        }
        int i3 = 0;
        if (!wu1Var.W4 && wu1Var.i8 != null) {
            int childCount = wu1Var.E0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = wu1Var.E0.getChildAt(i4);
                if (childAt instanceof hc2) {
                    z77 messageObject = ((hc2) childAt).getMessageObject();
                    z77 z77Var = wu1Var.i8;
                    if (messageObject == z77Var) {
                        if (arrayList.indexOf(z77Var) >= 0) {
                            i2 = arrayList.indexOf(wu1Var.i8) + this.N;
                            i3 = wu1Var.r7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            wu1Var.G0.g1(i2, i3);
        }
    }

    public final hc2 M(z77 z77Var, boolean z, boolean z2) {
        wu1 wu1Var = this.U;
        if (z) {
            int childCount = wu1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = wu1Var.E0.getChildAt(i);
                if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    if (hc2Var.getMessageObject() == z77Var && TextUtils.equals(hc2Var.F5, hc2Var.W5.k.post_author)) {
                        hc2Var.P3(z77Var, hc2Var.getCurrentMessagesGroup(), hc2Var.X2(), hc2Var.Y2(), hc2Var.O2(), hc2Var.S2());
                        return hc2Var;
                    }
                }
                i++;
                z77Var = z77Var;
            }
        }
        z77 z77Var2 = z77Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : wu1Var.R6).indexOf(z77Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = wu1.ae;
        wu1.ae = i2 + 1;
        z77Var2.m1 = i2;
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
        s8d s8dVar;
        s8d s8dVar2;
        s8d s8dVar3;
        int i;
        nnc F1;
        nnc F12;
        int i2;
        wu1 wu1Var = this.U;
        boolean[] zArr = wu1Var.Z6;
        this.r = 0;
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : wu1Var.R6;
        if (wu1Var.k4 == 3 && wu1Var.yb) {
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
            s8d s8dVar4 = wu1Var.f;
            if (s8dVar4 != null && !iif.v(s8dVar4) && !iif.B(wu1Var.f)) {
                nnc F13 = wu1Var.getMessagesController().F1(wu1Var.f.id);
                int i4 = gif.U;
                if (F13 != null && ((F13.phone_country != null || F13.registration_month != null) && !gg7.O2(wu1Var.f) && wu1Var.k4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (iif.B(wu1Var.f) || ((s8dVar = wu1Var.f) != null && s8dVar.bot && !gg7.O2(s8dVar) && wu1Var.k4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.R) {
            boolean[] zArr2 = wu1Var.b7;
            if (((!zArr2[0] || (wu1Var.i7 != 0 && !zArr2[1])) && !wu1Var.c7) || wu1Var.Lb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.J = i7;
                int i8 = this.r;
                this.N = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.O = size;
                s8dVar2 = wu1Var.f;
                if (s8dVar2 != null && !iif.v(s8dVar2) && !iif.B(wu1Var.f)) {
                    F1 = wu1Var.getMessagesController().F1(wu1Var.f.id);
                    int i9 = gif.U;
                    if (F1 != null && ((F1.phone_country != null || F1.registration_month != null) && !gg7.O2(wu1Var.f) && wu1Var.k4 == 0 && zArr[0])) {
                        F12 = wu1Var.getMessagesController().F1(wu1Var.f.id);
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
                                i = wu1Var.k4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !c69.g(wu1Var.j4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.R ? !(zArr[0] && (wu1Var.i7 == 0 || zArr[1])) && (pm.S1() || wu1Var.z4 || wu1Var.f != null) : !this.S) {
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
                        i = wu1Var.k4;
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
                if ((!iif.B(wu1Var.f) || ((s8dVar3 = wu1Var.f) != null && s8dVar3.bot && !gg7.O2(s8dVar3) && wu1Var.k4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = wu1Var.k4;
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
        s8dVar2 = wu1Var.f;
        if (s8dVar2 != null) {
            F1 = wu1Var.getMessagesController().F1(wu1Var.f.id);
            int i92 = gif.U;
            if (F1 != null) {
                F12 = wu1Var.getMessagesController().F1(wu1Var.f.id);
                i2 = F12.name_change_date;
                if (i2 != 0) {
                }
                if (F12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.H = i1322;
                i = wu1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        if (!iif.B(wu1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = wu1Var.k4;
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

    @Override // vb9
    public final int b() {
        this.y = -5;
        wu1 wu1Var = this.U;
        bm6 bm6Var = wu1Var.C8;
        if (wu1Var.j6.get(wu1Var.w4, 0) == 0) {
            return this.r;
        }
        s8d s8dVar = wu1Var.f;
        if (s8dVar == null || !s8dVar.bot || wu1Var.k4 != 0 || ((bm6Var.m() <= 0 || (((qlb) bm6Var.f(wu1Var.f.id)).description == null && ((qlb) bm6Var.f(wu1Var.f.id)).description_photo == null && ((qlb) bm6Var.f(wu1Var.f.id)).description_document == null)) && !iif.B(wu1Var.f) && !iif.w(wu1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // vb9
    public final long c(int i) {
        wu1 wu1Var = this.U;
        if (wu1Var.j6.get(wu1Var.w4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : wu1Var.R6;
        if (i >= this.N && i < this.O) {
            return ((z77) arrayList.get(i - r1)).m1;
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

    @Override // vb9
    public final int d(int i) {
        wu1 wu1Var = this.U;
        if (wu1Var.j6.get(wu1Var.w4, 0) != 0 && i == this.y) {
            na2 na2Var = na2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            na2 na2Var2 = na2.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return na2.c((z77) (this.P ? this.Q : this.R ? this.T : wu1Var.R6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            na2 na2Var3 = na2.a;
            return 3;
        }
        if (i == this.H) {
            na2 na2Var4 = na2.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            na2 na2Var5 = na2.a;
            return 7;
        }
        if (i == this.M) {
            na2 na2Var6 = na2.a;
            return 8;
        }
        na2 na2Var7 = na2.a;
        return 4;
    }

    @Override // ua9, vb9
    public final void f() {
        J(false);
    }

    @Override // ua9, vb9
    public final void g(int i) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item changed " + i);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        if (!z || wu1Var.g1) {
            wu1Var.E0.setItemAnimator(null);
        } else {
            ac9 itemAnimator = wu1Var.E0.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // ua9, vb9
    public final void i(int i) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item inserted " + i);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (z) {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // vb9
    public final void j(int i, int i2) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item moved" + i + ":" + i2);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (z) {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // ua9, vb9
    public final void m(int i, int i2) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item range changed " + i + ":" + i2);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (z) {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // ua9, vb9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        wu1 wu1Var = this.U;
        ArrayList arrayList = wu1Var.R6;
        if (n21.a) {
            qe4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (z) {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            z77 z77Var = (z77) arrayList.get(i3 - i4);
            z77 z77Var2 = (z77) arrayList.get((i3 - this.N) - 1);
            if ((wu1Var.e != null && z77Var.d1() == z77Var2.d1()) || (wu1Var.f != null && z77Var.c4() == z77Var2.c4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // ua9, vb9
    public final void q(int i, int i2) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item range removed" + i + ":" + i2);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (z) {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // ua9, vb9
    public final void s(int i) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item removed " + i);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (z) {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            jr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.c5.containsKey(java.lang.Integer.valueOf(((z77) r8.get(0)).j1())) != false) goto L138;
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
    
        if (z77.G1(r5.k.peer_id) == z77.G1(r8.k.peer_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06a4, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x064b, code lost:
    
        if (r8.Z1() == r5.Z1()) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x06a2, code lost:
    
        if (z77.G1(r2) == z77.G1(r5.k.fwd_from.from_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0966, code lost:
    
        if (r4.F0 == null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0401, code lost:
    
        if (r4.k4 != 9) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x042c, code lost:
    
        if (z77.G1(r5.k.peer_id) == z77.G1(r8.k.peer_id)) goto L273;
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
    
        if (z77.G1(r9) == z77.G1(r5.k.fwd_from.from_id)) goto L273;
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
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        t8d t8dVar;
        TLObject tLObject;
        String str;
        sr0 sr0Var;
        int i2;
        int i3;
        int i4;
        z77 z77Var;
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
        lr1 lr1Var;
        v77 v77Var;
        xr1 xr1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z13;
        boolean z14;
        s sVar;
        fac facVar;
        jfc jfcVar;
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
        lqb lqbVar;
        int i15 = i;
        View view = rc9Var.a;
        wu1 wu1Var = this.U;
        bm6 bm6Var = wu1Var.C8;
        ArrayList arrayList3 = wu1Var.P4;
        HashMap hashMap = wu1Var.Q4;
        if (i15 == this.x || i15 == this.y) {
            sr0 sr0Var2 = (sr0) view;
            if (iif.B(wu1Var.f)) {
                sr0Var = sr0Var2;
                sr0Var.b(false, 0L, rf6.M0(2131745796, null), null, null, null);
            } else {
                s8d s8dVar = wu1Var.f;
                if (s8dVar == null || s8dVar.id != 489000) {
                    qlb qlbVar = bm6Var.m() != 0 ? (qlb) bm6Var.f(wu1Var.f.id) : null;
                    boolean z21 = (qlbVar == null || (TextUtils.isEmpty(qlbVar.description) && qlbVar.description_photo == null && qlbVar.description_document == null)) && iif.v(wu1Var.f) && (t8dVar = wu1Var.z8) != null && t8dVar.bot_manager_id != 0 && wu1Var.f.bot_can_edit;
                    s8d s8dVar2 = wu1Var.f;
                    long j4 = s8dVar2 == null ? 0L : s8dVar2.id;
                    String str5 = qlbVar != null ? qlbVar.description : null;
                    if (qlbVar != null) {
                        TLObject tLObject2 = qlbVar.description_document;
                        if (tLObject2 == null) {
                            tLObject2 = qlbVar.description_photo;
                        }
                        tLObject = tLObject2;
                    } else {
                        tLObject = null;
                    }
                    if (z21) {
                        i2 = ((e) wu1Var).currentAccount;
                        str = nth.k(i2, wu1Var.z8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    sr0Var = sr0Var2;
                    sr0Var.b(true, j4, str5, tLObject, qlbVar, str);
                } else {
                    sr0Var = sr0Var2;
                    sr0Var.b(false, 0L, rf6.M0(2131743030, null), null, null, null);
                }
            }
            wu1Var.fd(sr0Var);
            return;
        }
        if (i15 == this.M) {
            ((cq0) view).setDialogId(wu1Var.a());
            return;
        }
        if (i15 == this.H) {
            gif gifVar = (gif) view;
            TLRPC.EncryptedChat encryptedChat = wu1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : wu1Var.a();
            gifVar.b(a, wu1Var.getMessagesController().F1(a));
            return;
        }
        if (i15 == this.J || i15 == this.I) {
            ((kb2) view).setProgressVisible(wu1Var.g7 > 1);
            return;
        }
        if (i15 == this.L) {
            if (wu1Var.getMessagesController().F1(wu1Var.a()) != null) {
                ((wl1) view).setCustomText(rf6.a0(null, null, 2131751717, rf6.N(wu1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.K) {
            if (wu1Var.getMessagesController().F1(wu1Var.a()) != null) {
                ((wl1) view).setCustomText(rf6.a0(null, null, 2131751716, rf6.N(wu1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.s) {
            wl1 wl1Var = (wl1) view;
            wu1Var.d6();
            wl1Var.setMessageObject(wu1Var.b4);
            int i16 = wu1Var.k4;
            if (i16 == 3) {
                wl1Var.setCustomText(rf6.M0(2131745423, null));
            } else if (i16 == 5) {
                wl1Var.setCustomText(rf6.M0(2131752614, null));
            } else if (i16 == 9) {
                wl1Var.setCustomText(rf6.M0(2131742202, null));
            }
            wl1Var.setAlpha(1.0f);
            wl1Var.setSpoilersSuppressed(wu1Var.E0.getScrollState() != 0);
            return;
        }
        if (i15 == this.w) {
            wl1 wl1Var2 = (wl1) view;
            wu1Var.e6();
            wl1Var2.setMessageObject(wu1Var.c4);
            wl1Var2.setCustomText(rf6.M0(2131742203, null));
            wl1Var2.setAlpha(1.0f);
            wl1Var2.setSpoilersSuppressed(wu1Var.E0.getScrollState() != 0);
            return;
        }
        int i17 = this.N;
        if (i15 < i17 || i15 >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : wu1Var.R6;
        z77 z77Var2 = (z77) arrayList4.get(i15 - i17);
        if (!(view instanceof hc2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof wl1)) {
                if (view instanceof if2) {
                    if2 if2Var = (if2) view;
                    if2Var.setText(rf6.M0(2131743251, null));
                    if2Var.getTextView().setTranslationX(wu1Var.x7() / 2.0f);
                    if (wu1Var.c8 != 0) {
                        wu1Var.c8 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((z77Var2 == null || !z77Var2.l0) && (i4 = (i3 = i15 + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                z77 z77Var3 = (z77) arrayList5.get(i3 - this.N);
                if (z77Var3 == null || !z77Var3.l0) {
                    z77Var = z77Var3;
                } else {
                    int i18 = i15 + 2;
                    int i19 = i18 - this.N;
                    z77Var = (i19 < 0 || i19 >= arrayList5.size()) ? null : (z77) arrayList5.get(i18 - this.N);
                }
                z = z77Var == null || !(z77Var2 == null || z77Var.g2() == z77Var2.g2());
            } else {
                z = false;
            }
            wl1 wl1Var3 = (wl1) view;
            wl1Var3.H = wu1Var.a8();
            wl1Var3.L = wu1Var.p8();
            wl1Var3.M = wu1Var.x7();
            wl1Var3.I = gd2.c0(wu1Var.e);
            wl1Var3.J = gd2.p0(wu1Var.e);
            wl1Var3.K = iif.w(wu1Var.f);
            boolean z22 = wl1Var3.N != z;
            wl1Var3.N = z;
            wl1Var3.c0(z77Var2, z22);
            wl1Var3.setAlpha(1.0f);
            wl1Var3.setShowTopic(true);
            wl1Var3.setSpoilersSuppressed(wu1Var.E0.getScrollState() != 0);
            return;
        }
        hc2 hc2Var = (hc2) view;
        u77 D7 = wu1Var.D7(z77Var2);
        hc2Var.l6 = wu1Var.e != null || iif.D(wu1Var.f) || iif.B(wu1Var.f) || wu1Var.k4 == 7;
        hc2Var.y.a(false, false);
        hc2Var.m6 = iif.w(wu1Var.f);
        hc2Var.y6 = wu1Var.m8();
        int i20 = wu1Var.k4;
        hc2Var.n6 = i20 == 3;
        hc2Var.o6 = i20 == 3 && wu1Var.yb;
        s8d s8dVar3 = wu1Var.f;
        hc2Var.p6 = s8dVar3 != null && s8dVar3.bot;
        hc2Var.q6 = gd2.T(wu1Var.e) && wu1Var.e.megagroup;
        hc2Var.r6 = gd2.c0(wu1Var.e);
        hc2Var.s6 = gd2.p0(wu1Var.e);
        hc2Var.t6 = gd2.c0(wu1Var.e) && wu1Var.B4 && wu1Var.b() == 1;
        hc2Var.u6 = (wu1Var.w4 != 0 || (hc2Var.r6 && wu1Var.B4)) && !hc2Var.s6;
        int i21 = wu1Var.k4;
        if (i21 != 1 && i21 != 9 && gd2.T(wu1Var.e)) {
            iqb iqbVar = wu1Var.e;
            if (iqbVar.has_link && !iqbVar.megagroup) {
                z2 = true;
                hc2Var.v6 = z2;
                if (wu1Var.k4 == 0) {
                    if (!wu1Var.c5.containsKey(Integer.valueOf(z77Var2.j1()))) {
                        if (D7 != null) {
                            ArrayList arrayList6 = D7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    hc2Var.w6 = z3;
                    i5 = wu1Var.k4;
                    if (i5 != 1 || i5 == 9 || (lqbVar = wu1Var.y8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = lqbVar.linked_chat_id;
                    }
                    hc2Var.z6 = j;
                    if (i5 == 7 || wu1Var.h4 != 1) {
                        hc2Var.A6 = iif.B(wu1Var.f);
                    } else {
                        hc2Var.A6 = iif.A(z77.E0(z77Var2.k));
                    }
                    hc2Var.B6 = wu1Var.k4 == 2;
                    hc2Var.e7 = wu1Var.a8();
                    hc2Var.f7 = wu1Var.p8();
                    hc2Var.g7 = wu1Var.o8();
                    hc2Var.h7 = wu1Var.w7();
                    hc2Var.i7 = wu1Var.x7();
                    if (z77Var2.E4()) {
                        pm.L(hc2Var, new ud((byte) 10));
                    }
                    int i22 = i15 + 2;
                    if (D7 != null) {
                        ArrayList arrayList7 = D7.e;
                        r77 e = D7.e(z77Var2);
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
                    if ((z77Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d2 == rc9Var.f) {
                        arrayList2 = arrayList;
                        z77 z77Var4 = (z77) arrayList2.get(i6 - this.N);
                        z8 = z4;
                        if (z77Var4.c4() == z77Var2.c4()) {
                            if (oia.B0) {
                                i13 = i7;
                                z19 = true;
                                z5 = (z19 || (!wu1Var.zb ? wu1Var.j8(z77Var2, z77Var4) : wu1Var.j8(z77Var4, z77Var2))) ? z19 : false;
                                if (z5) {
                                    fac facVar2 = z77Var4.k;
                                    i8 = i13;
                                    if (facVar2 == null || facVar2.paid_message_stars <= 0) {
                                        if (z77Var2.M3() || z77Var4.M3()) {
                                            if (z77Var2.M3() && z77Var4.M3() && Math.abs(z77Var4.k.fwd_from.date - z77Var2.k.fwd_from.date) <= 300) {
                                                jfc jfcVar2 = z77Var4.k.fwd_from;
                                                String str6 = jfcVar2.from_name;
                                                if (str6 == null || (str4 = z77Var2.k.fwd_from.from_name) == null) {
                                                    bnc bncVar = jfcVar2.from_id;
                                                    if (bncVar != null && z77Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (nth.n(z77Var4.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (wu1Var.e != null) {
                                            long d1 = z77Var4.d1();
                                            z5 = d1 == z77Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (wu1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (nth.n(z77Var4.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!iif.D(wu1Var.f) && !iif.B(wu1Var.f)) {
                                                if (wu1Var.k4 == 7) {
                                                }
                                                if (nth.n(z77Var4.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!z77Var2.l4() && !z77Var4.l4()) {
                                            }
                                            z5 = equals2;
                                            if (nth.n(z77Var4.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (nth.n(z77Var4.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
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
                        z77 z77Var5 = (z77) arrayList2.get(i8 - this.N);
                        if (z77Var5 != null && z77Var5.l0) {
                            int i25 = i8 + 1;
                            int i26 = i25 - this.N;
                            z77Var5 = (i26 < 0 || i26 >= arrayList2.size()) ? null : (z77) arrayList2.get(i25 - this.N);
                        }
                        z9 = z77Var5 == null || z77Var5.g2() != z77Var2.g2();
                    }
                    int i27 = this.N;
                    boolean z23 = i15 == i27;
                    if (d == rc9Var.f) {
                        z77 z77Var6 = (z77) arrayList2.get(i8 - i27);
                        if (D7 != null && !D7.i && !D7.n) {
                            i15 = i8 - 1;
                        }
                        if (!(z77Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && z77Var6.c4() == z77Var2.c4()) {
                            if (oia.B0) {
                                z15 = true;
                                z7 = (z15 || (!wu1Var.zb ? wu1Var.j8(z77Var6, z77Var2) : wu1Var.j8(z77Var2, z77Var6))) ? z15 : false;
                                if (z7) {
                                    if (z77Var2.M3() || z77Var6.M3()) {
                                        if (z77Var2.M3() && z77Var6.M3() && Math.abs(z77Var2.k.fwd_from.date - z77Var6.k.fwd_from.date) <= 300) {
                                            jfc jfcVar3 = z77Var6.k.fwd_from;
                                            String str7 = jfcVar3.from_name;
                                            if (str7 == null || (str3 = z77Var2.k.fwd_from.from_name) == null) {
                                                bnc bncVar2 = jfcVar3.from_id;
                                                if (bncVar2 != null && z77Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (nth.n(z77Var6.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (nth.n(z77Var6.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (wu1Var.e != null) {
                                            long d12 = z77Var6.d1();
                                            boolean z24 = (d12 != z77Var2.d1() || z77Var2.M3() || z77Var6.M3()) ? false : true;
                                            if (!z6 && z24 && d12 < 0 && wu1Var.e.megagroup && wu1Var.k4 != 9) {
                                                z24 = false;
                                            }
                                            if (z24 && wu1Var.d8()) {
                                                fyb fybVar = z77Var2.j1;
                                                if (fybVar == null) {
                                                    i12 = ((e) wu1Var).currentAccount;
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = z77.j2(i12, z77Var2.k, true, false);
                                                } else {
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = fybVar.id;
                                                }
                                                fyb fybVar2 = z77Var6.j1;
                                                if (fybVar2 == null) {
                                                    i11 = ((e) wu1Var).currentAccount;
                                                    z16 = z24;
                                                    j3 = z77.j2(i11, z77Var6.k, z17, z18);
                                                } else {
                                                    z16 = z24;
                                                    j3 = fybVar2.id;
                                                }
                                            } else {
                                                z16 = z24;
                                            }
                                            equals = z16;
                                            z7 = equals;
                                            if (nth.n(z77Var6.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (iif.D(wu1Var.f) || iif.B(wu1Var.f)) {
                                                if (!z77Var2.l4() && !z77Var6.l4()) {
                                                }
                                                z7 = false;
                                                if (nth.n(z77Var6.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (wu1Var.k4 == 7) {
                                                }
                                                if (nth.n(z77Var6.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (nth.n(z77Var6.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (nth.n(z77Var6.k.guestchat_via_from) != nth.n(z77Var2.k.guestchat_via_from)) {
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
                    if (gd2.T(wu1Var.e) && wu1Var.e.megagroup && z77Var2.d1() <= 0 && (jfcVar = z77Var2.k.fwd_from) != null && (jfcVar.saved_from_peer instanceof snc)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (facVar = z77Var2.k) != null && facVar.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z25 = false;
                    z77Var2.w6(false);
                    if (D7 != null) {
                        ArrayList arrayList8 = D7.d;
                        int i28 = 0;
                        while (i28 < arrayList8.size()) {
                            ((z77) arrayList8.get(i28)).w6(z25);
                            i28++;
                            z25 = false;
                        }
                    }
                    if (!wu1Var.zb) {
                        z10 = z5;
                        z11 = z7;
                    } else {
                        if (D7 != null) {
                            z12 = true;
                            z10 = false;
                            z11 = false;
                            hc2Var.setShowTopic(z12);
                            hc2Var.P3(z77Var2, D7, z10, z11, z9, z23);
                            hc2Var.setSpoilersSuppressed(wu1Var.E0.getScrollState() == 0);
                            hc2Var.setHighlighted(wu1Var.k8 == Integer.MAX_VALUE && z77Var2.j1() == wu1Var.k8);
                            if (hc2Var.D6) {
                                if (wu1Var.o8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    hc2Var.L3(true, wu1Var.r8, wu1Var.o8, wu1Var.m8 || currentTimeMillis - wu1Var.n8 < 200);
                                    if (wu1Var.m8) {
                                        wu1Var.n8 = currentTimeMillis;
                                    }
                                    wu1Var.m8 = false;
                                } else {
                                    Integer num = wu1Var.p8;
                                    if (num != null) {
                                        hc2Var.J3(num.intValue());
                                    } else {
                                        byte[] bArr = wu1Var.q8;
                                        if (bArr != null) {
                                            hc2Var.H3(bArr);
                                        }
                                    }
                                }
                                if (wu1Var.k8 != Integer.MAX_VALUE) {
                                    wu1Var.Wc();
                                }
                                indexOf = arrayList3.indexOf(z77Var2);
                                if (indexOf != -1) {
                                    if (z77Var2.D == 5 && (sVar = wu1Var.u3) != null && sVar.getTextureView() != null) {
                                        om1 om1Var = wu1Var.N7;
                                        if (om1Var != null) {
                                            pm.r(om1Var);
                                            wu1Var.N7 = null;
                                        }
                                        hc2Var.getViewTreeObserver().addOnPreDrawListener(new lt1(this, hc2Var, (byte) 0));
                                    } else if ((z77Var2.Y2() && !z77Var2.U2()) || ((v77Var = z77Var2.N1) != null && v77Var.h)) {
                                        if (!z77Var2.N1.h || (xr1Var = wu1Var.e0) == null || xr1Var.P0 == null) {
                                            hc2Var.getViewTreeObserver().addOnPreDrawListener(new lt1(this, hc2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) wu1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) wu1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) wu1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                gs1 gs1Var = wu1Var.H1;
                                                int currentHeight = measuredHeight + (gs1Var != null ? gs1Var.getCurrentHeight() : 0);
                                                vr1 vr1Var = wu1Var.I1;
                                                int currentHeight2 = currentHeight + (vr1Var != null ? vr1Var.getCurrentHeight() : 0);
                                                z13 = ((e) wu1Var).inPreviewMode;
                                                i10 = (z13 ? pm.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + wu1Var.Z9;
                                            float height = wu1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            w97 w97Var = wu1Var.e0.P0;
                                            Rect rect = w97Var.B0;
                                            if (!w97Var.x0) {
                                                w97Var.r = true;
                                                w97Var.x0 = true;
                                                n97 n97Var = w97Var.a0;
                                                if (n97Var != null) {
                                                    n97Var.invalidate();
                                                }
                                                bz1 bz1Var = w97Var.Z;
                                                if (bz1Var != null) {
                                                    bz1Var.invalidate();
                                                }
                                                if (w97Var.T != null) {
                                                    w97Var.y0 = hc2Var;
                                                    hc2Var.setVisibility(4);
                                                    w97Var.z0 = f;
                                                    w97Var.A0 = height;
                                                    hc2 hc2Var2 = w97Var.T;
                                                    hc2 hc2Var3 = w97Var.y0;
                                                    hc2Var2.l6 = hc2Var3.l6;
                                                    hc2Var2.u6 = hc2Var3.u6;
                                                    hc2Var2.n6 = hc2Var3.n6;
                                                    hc2Var2.p6 = hc2Var3.p6;
                                                    hc2Var2.r6 = hc2Var3.r6;
                                                    hc2Var2.t6 = hc2Var3.t6;
                                                    hc2Var2.O3(hc2Var.getMessageObject(), null, hc2Var.X2(), hc2Var.Y2(), hc2Var.O2());
                                                    nc2 transitionParams = w97Var.T.getTransitionParams();
                                                    transitionParams.h = w97Var.T.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.N1 = 0.0f;
                                                    if (w97Var.T.getTransitionParams().E0.left == w97Var.T.getBackgroundDrawableLeft() && rect2.top == w97Var.T.getBackgroundDrawableTop() && rect2.bottom == w97Var.T.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(w97Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(w97Var.T.getBackgroundDrawableTop() - rect2.top);
                                                        if (hc2Var.getMessageObject().c4()) {
                                                            rect.left = -(w97Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = w97Var.T.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i29 = w97Var.T.od;
                                                } else {
                                                    b = 1;
                                                }
                                                w97Var.c(new h97(w97Var, b), false);
                                                w97Var.I.invalidate();
                                                ws7.f(w97Var.c).n(w97Var, ws7.A3);
                                            }
                                            wu1Var.e0.P0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    xr1 xr1Var2 = wu1Var.e0;
                                    Runnable runnable = xr1Var2.j0;
                                    if (runnable != null) {
                                        pm.r(runnable);
                                        z14 = true;
                                        xr1Var2.k0 = true;
                                        xr1Var2.j0.run();
                                        xr1Var2.j0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    wu1Var.e0.V0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(z77Var2.I0())) {
                                    hashMap.remove(z77Var2.I0());
                                    lr1Var = wu1Var.F0;
                                    if (lr1Var != null) {
                                        la2 la2Var = wu1Var.l1;
                                        lr1Var.O = rc9Var;
                                        lr1Var.P = la2Var;
                                        r13 = 0;
                                        lr1Var.N = false;
                                        if (hc2Var.bc) {
                                            hc2Var.bc = r13;
                                            hc2Var.setVisibility(r13);
                                        }
                                        wu1Var.mc(hc2Var);
                                    }
                                }
                                r13 = 0;
                                if (hc2Var.bc) {
                                }
                                wu1Var.mc(hc2Var);
                            }
                            if (wu1Var.k4 == 7 && wu1Var.N3 != null && (str2 = wu1Var.M3) != null) {
                                hc2Var.K3(str2);
                            }
                            if (wu1Var.k8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(z77Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(z77Var2.I0());
                                lr1Var = wu1Var.F0;
                                if (lr1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (hc2Var.bc) {
                            }
                            wu1Var.mc(hc2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    hc2Var.setShowTopic(z12);
                    hc2Var.P3(z77Var2, D7, z10, z11, z9, z23);
                    hc2Var.setSpoilersSuppressed(wu1Var.E0.getScrollState() == 0);
                    hc2Var.setHighlighted(wu1Var.k8 == Integer.MAX_VALUE && z77Var2.j1() == wu1Var.k8);
                    if (hc2Var.D6) {
                    }
                    if (wu1Var.k4 == 7) {
                        hc2Var.K3(str2);
                    }
                    if (wu1Var.k8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(z77Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (hc2Var.bc) {
                    }
                    wu1Var.mc(hc2Var);
                }
                z3 = false;
                hc2Var.w6 = z3;
                i5 = wu1Var.k4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                hc2Var.z6 = j;
                if (i5 == 7) {
                }
                hc2Var.A6 = iif.B(wu1Var.f);
                hc2Var.B6 = wu1Var.k4 == 2;
                hc2Var.e7 = wu1Var.a8();
                hc2Var.f7 = wu1Var.p8();
                hc2Var.g7 = wu1Var.o8();
                hc2Var.h7 = wu1Var.w7();
                hc2Var.i7 = wu1Var.x7();
                if (z77Var2.E4()) {
                }
                int i222 = i15 + 2;
                if (D7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i222);
                if (z77Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == rc9Var.f) {
                }
                if (gd2.T(wu1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z252 = false;
                z77Var2.w6(false);
                if (D7 != null) {
                }
                if (!wu1Var.zb) {
                }
                z12 = true;
                hc2Var.setShowTopic(z12);
                hc2Var.P3(z77Var2, D7, z10, z11, z9, z23);
                hc2Var.setSpoilersSuppressed(wu1Var.E0.getScrollState() == 0);
                hc2Var.setHighlighted(wu1Var.k8 == Integer.MAX_VALUE && z77Var2.j1() == wu1Var.k8);
                if (hc2Var.D6) {
                }
                if (wu1Var.k4 == 7) {
                }
                if (wu1Var.k8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(z77Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (hc2Var.bc) {
                }
                wu1Var.mc(hc2Var);
            }
        }
        z2 = false;
        hc2Var.v6 = z2;
        if (wu1Var.k4 == 0) {
        }
        z3 = false;
        hc2Var.w6 = z3;
        i5 = wu1Var.k4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        hc2Var.z6 = j;
        if (i5 == 7) {
        }
        hc2Var.A6 = iif.B(wu1Var.f);
        hc2Var.B6 = wu1Var.k4 == 2;
        hc2Var.e7 = wu1Var.a8();
        hc2Var.f7 = wu1Var.p8();
        hc2Var.g7 = wu1Var.o8();
        hc2Var.h7 = wu1Var.w7();
        hc2Var.i7 = wu1Var.x7();
        if (z77Var2.E4()) {
        }
        int i2222 = i15 + 2;
        if (D7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2222);
        if (z77Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == rc9Var.f) {
        }
        if (gd2.T(wu1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2522 = false;
        z77Var2.w6(false);
        if (D7 != null) {
        }
        if (!wu1Var.zb) {
        }
        z12 = true;
        hc2Var.setShowTopic(z12);
        hc2Var.P3(z77Var2, D7, z10, z11, z9, z23);
        hc2Var.setSpoilersSuppressed(wu1Var.E0.getScrollState() == 0);
        hc2Var.setHighlighted(wu1Var.k8 == Integer.MAX_VALUE && z77Var2.j1() == wu1Var.k8);
        if (hc2Var.D6) {
        }
        if (wu1Var.k4 == 7) {
        }
        if (wu1Var.k8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(z77Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (hc2Var.bc) {
        }
        wu1Var.mc(hc2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [it1, sr0] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        jt1 jt1Var;
        int i4;
        View view2;
        int i5;
        na2 na2Var = na2.P[i];
        na2 na2Var2 = na2.a;
        wu1 wu1Var = this.U;
        if (na2Var == na2Var2) {
            i5 = ((e) wu1Var).currentAccount;
            hc2 hc2Var = new hc2(this.h, i5, true, wu1Var.lb, wu1Var.Na);
            hc2Var.setResourcesProvider(wu1Var.Na);
            iu1 iu1Var = wu1Var.Fd;
            if (iu1Var == null) {
                iu1Var = new iu1(wu1Var);
                wu1Var.Fd = iu1Var;
            }
            hc2Var.setDelegate(iu1Var);
            hc2Var.Jc = wu1Var.Zc;
            view = hc2Var;
            if (wu1Var.h == null) {
                hc2Var.setAllowAssistant(true);
                view = hc2Var;
            }
        } else {
            boolean b = na2Var.b();
            Context context = this.h;
            if (b) {
                wl1 y = wl1.y(context, na2Var, true, wu1Var.Na);
                y.setAlwaysVisibleToUser(true);
                y.setInvalidateColors(true);
                y.setDelegate(new ht1(this));
                view = y;
            } else {
                if (na2Var == na2.c) {
                    if2 if2Var = new if2(context, wu1Var.Na);
                    view2 = if2Var;
                    if (!oia.B0) {
                        bwe.X(if2Var.getTextView(), ave.qf, wu1Var.Na);
                        bwe.x(if2Var.getBackgroundLayout(), if2Var.getBackgroundLayout().getBackground(), ave.rf, wu1Var.Na, PorterDuff.Mode.MULTIPLY);
                        view2 = if2Var;
                    }
                } else {
                    if (na2Var == na2.d) {
                        i4 = ((e) wu1Var).currentAccount;
                        ?? it1Var = new it1(this, context, i4, wu1Var.Na);
                        it1Var.setDelegate(new xc1((Object) this, (byte) 12));
                        jt1Var = it1Var;
                    } else if (na2Var == na2.e) {
                        view2 = new kb2(context, wu1Var.Na);
                    } else if (na2Var == na2.h) {
                        i3 = ((e) wu1Var).currentAccount;
                        view2 = new gif(i3, wu1Var.Na, context);
                    } else if (na2Var == na2.n) {
                        view2 = new wl1(wu1Var.Na, context, false);
                    } else if (na2Var == na2.r) {
                        i2 = ((e) wu1Var).currentAccount;
                        jt1Var = new jt1(this, context, i2, wu1Var.Na);
                    } else if (na2Var == na2.s) {
                        oc2 oc2Var = new oc2(context, wu1Var.Na);
                        iu1 iu1Var2 = wu1Var.Fd;
                        if (iu1Var2 == null) {
                            iu1Var2 = new iu1(wu1Var);
                            wu1Var.Fd = iu1Var2;
                        }
                        oc2Var.setDelegate(iu1Var2);
                        view2 = oc2Var;
                    } else {
                        view = null;
                    }
                    view = jt1Var;
                }
                view = view2;
            }
        }
        return zo6.j(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(rc9 rc9Var) {
        fac facVar;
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
        rf7 rf7Var;
        wu1 wu1Var = this.U;
        View view = rc9Var.a;
        if (mmh.c(view)) {
            wu1Var.Y7();
        }
        boolean z8 = view instanceof hc2;
        boolean z9 = true;
        if (z8) {
            hc2 hc2Var = (hc2) view;
            z77 messageObject = hc2Var.getMessageObject();
            hc2Var.e7 = wu1Var.a8();
            hc2Var.f7 = wu1Var.p8();
            hc2Var.g7 = wu1Var.o8();
            hc2Var.h7 = wu1Var.w7();
            hc2Var.i7 = wu1Var.x7();
            hc2Var.d4(-1, true, false);
            z77 z77Var = wu1Var.Z3;
            if (z77Var != null && z77Var.U(messageObject)) {
                hc2Var.d4(wu1Var.a4 ? 1 : 0, false, false);
            }
            if (messageObject.S2() && (d2 = messageObject.d2()) != null && (rf7Var = (rf7) wu1Var.getMessagesController().H3.get(d2.replace("️", ""))) != null) {
                MediaController mediaController = wu1Var.getMediaController();
                l5 accountInstance = wu1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new gi((Object) mediaController, (Object) rf7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.w6(false)) {
                hc2Var.P3(messageObject, hc2Var.getCurrentMessagesGroup(), hc2Var.X2(), hc2Var.Y2(), hc2Var.O2(), hc2Var.S2());
            } else {
                u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((z77) arrayList.get(i)).w6(false);
                    }
                }
            }
            aVar = ((e) wu1Var).actionBar;
            if (aVar.D() || wu1Var.m8()) {
                wu1Var.m8 = false;
                wu1Var.n8 = 0L;
                wu1Var.o8 = null;
                ArrayList arrayList2 = wu1Var.t4;
                hc2Var.B3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = z77.E0(messageObject.k) == wu1Var.q6 ? 0 : 1;
                if (wu1Var.t6[i2].indexOfKey(messageObject.j1()) >= 0) {
                    wu1Var.Rb(messageObject, hc2Var, i2, false);
                    z3 = true;
                } else {
                    hc2Var.setDrawSelectionBackground(false);
                    hc2Var.D3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                hc2Var.setDrawSelectionBackground(false);
                hc2Var.D3(false, false, false);
                hc2Var.B3(false, false);
                z5 = false;
                z4 = false;
            }
            hc2Var.C3(!z4, z4 && z5);
            if (wu1Var.k4 != 7 || wu1Var.N3 == null || (str = wu1Var.M3) == null) {
                xq1 xq1Var = wu1Var.k3;
                if (xq1Var != null && xq1Var.getVisibility() == 0) {
                    if (wu1Var.getMediaDataController().f1[z77.E0(messageObject.k) == wu1Var.i7 ? (char) 1 : (char) 0].indexOfKey(messageObject.j1()) >= 0 && wu1Var.getMediaDataController().h1 != null) {
                        hc2Var.K3(wu1Var.getMediaDataController().h1);
                    }
                }
                hc2Var.K3(null);
            } else {
                hc2Var.K3(str);
            }
            z6 = ((e) wu1Var).inPreviewMode;
            if (!z6 || !hc2Var.D6) {
                if (wu1Var.k8 != Integer.MAX_VALUE) {
                    if (hc2Var.getMessageObject() == null || hc2Var.getMessageObject().j1() != wu1Var.k8) {
                        if (hc2Var.getCurrentMessagesGroup() != null) {
                            u77 currentMessagesGroup2 = hc2Var.getCurrentMessagesGroup();
                            int i3 = wu1Var.k8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                z77 z77Var2 = (z77) arrayList3.get(i4);
                                if (z77Var2 == null || z77Var2.j1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    hc2Var.setHighlighted(z7);
                    if (hc2Var.D6) {
                        if (wu1Var.o8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!hc2Var.L3(true, wu1Var.r8, wu1Var.o8, wu1Var.m8 || currentTimeMillis - wu1Var.n8 < 200) && wu1Var.l8) {
                                j41.b0(wu1Var).Q(R.raw.error, 36, rf6.M0(2131745966, null)).k(true);
                            }
                            wu1Var.l8 = false;
                            if (wu1Var.m8) {
                                wu1Var.n8 = currentTimeMillis;
                            }
                            wu1Var.m8 = false;
                        } else {
                            Integer num = wu1Var.p8;
                            if (num != null) {
                                hc2Var.J3(num.intValue());
                            } else {
                                byte[] bArr = wu1Var.q8;
                                if (bArr != null) {
                                    hc2Var.H3(bArr);
                                }
                            }
                        }
                    }
                    if (wu1Var.k8 != Integer.MAX_VALUE) {
                        wu1Var.Wc();
                    }
                }
                z7 = false;
                hc2Var.setHighlighted(z7);
                if (hc2Var.D6) {
                }
                if (wu1Var.k8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof wl1) {
            wl1 wl1Var = (wl1) view;
            wl1Var.H = wu1Var.a8();
            wl1Var.L = wu1Var.p8();
            wl1Var.M = wu1Var.x7();
        } else if (view instanceof if2) {
            ((if2) view).getTextView().setTranslationX(wu1Var.x7() / 2.0f);
        }
        int b = rc9Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        z77 z77Var3 = (z77) (this.P ? this.Q : this.R ? this.T : wu1Var.R6).get(b - i5);
        if (z77Var3 == null || (facVar = z77Var3.k) == null || !facVar.media_unread || !facVar.mentioned) {
            return;
        }
        z = ((e) wu1Var).inPreviewMode;
        if (!z && wu1Var.k4 == 0 && !z77.f5(z77Var3.k) && !z77Var3.u4()) {
            int i6 = wu1Var.I6 - 1;
            wu1Var.I6 = i6;
            if (i6 <= 0) {
                wu1Var.I6 = 0;
                wu1Var.J6 = true;
                wu1Var.Dc(false);
            } else {
                wu1Var.C1.c(2, i6, true);
            }
            wu1Var.getMessagesController().y3(gd2.T(wu1Var.e) ? wu1Var.e.id : 0L, z77Var3.j1(), wu1Var.q6);
            z77Var3.k.media_unread = false;
        }
        if (z8) {
            hc2 hc2Var2 = (hc2) view;
            z2 = ((e) wu1Var).inPreviewMode;
            if (z2) {
                hc2Var2.setHighlighted(true);
            } else {
                hc2Var2.G3();
            }
        }
    }
}
