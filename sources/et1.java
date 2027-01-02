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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class et1 extends d79 {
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
    public final /* synthetic */ ku1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public et1(ku1 ku1Var, Context context) {
        this.U = ku1Var;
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
        w8d w8dVar = ku1Var.f;
        this.n = w8dVar != null && w8dVar.bot;
        C(true);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    public final void F(boolean z) {
        ku1 ku1Var = this.U;
        if (hif.w(ku1Var.f)) {
            if (z) {
                ku1Var.Dd = true;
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

    public final void H(n57 n57Var) {
        ku1 ku1Var = this.U;
        int childCount = ku1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ku1Var.E0.getChildAt(i);
            if (childAt instanceof nb2) {
                nb2 nb2Var = (nb2) childAt;
                if (nb2Var.getMessageObject() == n57Var) {
                    nb2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        ku1 ku1Var = this.U;
        return hif.x(ku1Var.f) && ku1Var.b() == 0 && !ku1Var.Dd && ku1Var.k4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        ku1 ku1Var = this.U;
        ArrayList arrayList = ku1Var.R6;
        if (i21.a) {
            xc4.b("notify data set changed fragmentOpened=" + ku1Var.l6);
        }
        if (z && ku1Var.l6) {
            i89 itemAnimator = ku1Var.E0.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        } else {
            ku1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            n57 n57Var = (n57) arrayList.get(size);
            if (n57Var.l0) {
                size--;
            } else {
                a9c a9cVar = n57Var.k;
                if (a9cVar != null) {
                    b9c b9cVar = a9cVar.action;
                    if ((b9cVar instanceof qcc) || (b9cVar instanceof j9c)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = ku1Var.Z6;
        if ((zArr[0] && (ku1Var.i7 == 0 || zArr[1])) || z2) {
            z3 = ((e) ku1Var).fragmentBeginToShow;
            ku1Var.e5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        n57 messageObject;
        if (i21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            s98.q(z ? " with thanos effect" : "", sb);
        }
        ku1 ku1Var = this.U;
        z2 = ((e) ku1Var).fragmentBeginToShow;
        cr1 cr1Var = ku1Var.E0;
        if (z2) {
            i89 itemAnimator = cr1Var.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        } else {
            cr1Var.setItemAnimator(null);
        }
        if (z && ku1Var.F0 != null) {
            i89 itemAnimator2 = ku1Var.E0.getItemAnimator();
            er1 er1Var2 = ku1Var.F0;
            if (itemAnimator2 == er1Var2) {
                z89 N = ku1Var.E0.N(i);
                if (N == null) {
                    er1Var2.getClass();
                } else {
                    er1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof nb2) && (messageObject = ((nb2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        ku1 ku1Var = this.U;
        ArrayList arrayList = ku1Var.R6;
        if (ku1Var.G0 == null || this.P || this.R) {
            return;
        }
        int i3 = 0;
        if (!ku1Var.W4 && ku1Var.i8 != null) {
            int childCount = ku1Var.E0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = ku1Var.E0.getChildAt(i4);
                if (childAt instanceof nb2) {
                    n57 messageObject = ((nb2) childAt).getMessageObject();
                    n57 n57Var = ku1Var.i8;
                    if (messageObject == n57Var) {
                        if (arrayList.indexOf(n57Var) >= 0) {
                            i2 = arrayList.indexOf(ku1Var.i8) + this.N;
                            i3 = ku1Var.r7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            ku1Var.G0.g1(i2, i3);
        }
    }

    public final nb2 M(n57 n57Var, boolean z, boolean z2) {
        ku1 ku1Var = this.U;
        if (z) {
            int childCount = ku1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = ku1Var.E0.getChildAt(i);
                if (childAt instanceof nb2) {
                    nb2 nb2Var = (nb2) childAt;
                    if (nb2Var.getMessageObject() == n57Var && TextUtils.equals(nb2Var.F5, nb2Var.W5.k.post_author)) {
                        nb2Var.P3(n57Var, nb2Var.getCurrentMessagesGroup(), nb2Var.X2(), nb2Var.Y2(), nb2Var.O2(), nb2Var.S2());
                        return nb2Var;
                    }
                }
                i++;
                n57Var = n57Var;
            }
        }
        n57 n57Var2 = n57Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : ku1Var.R6).indexOf(n57Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = ku1.ae;
        ku1.ae = i2 + 1;
        n57Var2.m1 = i2;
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
        w8d w8dVar;
        w8d w8dVar2;
        w8d w8dVar3;
        int i;
        kmc F1;
        kmc F12;
        int i2;
        ku1 ku1Var = this.U;
        boolean[] zArr = ku1Var.Z6;
        this.r = 0;
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : ku1Var.R6;
        if (ku1Var.k4 == 3 && ku1Var.yb) {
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
            w8d w8dVar4 = ku1Var.f;
            if (w8dVar4 != null && !hif.v(w8dVar4) && !hif.B(ku1Var.f)) {
                kmc F13 = ku1Var.getMessagesController().F1(ku1Var.f.id);
                int i4 = fif.U;
                if (F13 != null && ((F13.phone_country != null || F13.registration_month != null) && !rd7.O2(ku1Var.f) && ku1Var.k4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (hif.B(ku1Var.f) || ((w8dVar = ku1Var.f) != null && w8dVar.bot && !rd7.O2(w8dVar) && ku1Var.k4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.R) {
            boolean[] zArr2 = ku1Var.b7;
            if (((!zArr2[0] || (ku1Var.i7 != 0 && !zArr2[1])) && !ku1Var.c7) || ku1Var.Lb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.J = i7;
                int i8 = this.r;
                this.N = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.O = size;
                w8dVar2 = ku1Var.f;
                if (w8dVar2 != null && !hif.v(w8dVar2) && !hif.B(ku1Var.f)) {
                    F1 = ku1Var.getMessagesController().F1(ku1Var.f.id);
                    int i9 = fif.U;
                    if (F1 != null && ((F1.phone_country != null || F1.registration_month != null) && !rd7.O2(ku1Var.f) && ku1Var.k4 == 0 && zArr[0])) {
                        F12 = ku1Var.getMessagesController().F1(ku1Var.f.id);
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
                                i = ku1Var.k4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !p29.g(ku1Var.j4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.R ? !(zArr[0] && (ku1Var.i7 == 0 || zArr[1])) && (pm.S1() || ku1Var.z4 || ku1Var.f != null) : !this.S) {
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
                        i = ku1Var.k4;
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
                if ((!hif.B(ku1Var.f) || ((w8dVar3 = ku1Var.f) != null && w8dVar3.bot && !rd7.O2(w8dVar3) && ku1Var.k4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = ku1Var.k4;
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
        w8dVar2 = ku1Var.f;
        if (w8dVar2 != null) {
            F1 = ku1Var.getMessagesController().F1(ku1Var.f.id);
            int i92 = fif.U;
            if (F1 != null) {
                F12 = ku1Var.getMessagesController().F1(ku1Var.f.id);
                i2 = F12.name_change_date;
                if (i2 != 0) {
                }
                if (F12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.H = i1322;
                i = ku1Var.k4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        if (!hif.B(ku1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = ku1Var.k4;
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

    @Override // d89
    public final int b() {
        this.y = -5;
        ku1 ku1Var = this.U;
        xj6 xj6Var = ku1Var.C8;
        if (ku1Var.j6.get(ku1Var.w4, 0) == 0) {
            return this.r;
        }
        w8d w8dVar = ku1Var.f;
        if (w8dVar == null || !w8dVar.bot || ku1Var.k4 != 0 || ((xj6Var.m() <= 0 || (((igb) xj6Var.f(ku1Var.f.id)).description == null && ((igb) xj6Var.f(ku1Var.f.id)).description_photo == null && ((igb) xj6Var.f(ku1Var.f.id)).description_document == null)) && !hif.B(ku1Var.f) && !hif.w(ku1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // d89
    public final long c(int i) {
        ku1 ku1Var = this.U;
        if (ku1Var.j6.get(ku1Var.w4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : ku1Var.R6;
        if (i >= this.N && i < this.O) {
            return ((n57) arrayList.get(i - r1)).m1;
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

    @Override // d89
    public final int d(int i) {
        ku1 ku1Var = this.U;
        if (ku1Var.j6.get(ku1Var.w4, 0) != 0 && i == this.y) {
            s92 s92Var = s92.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            s92 s92Var2 = s92.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return s92.c((n57) (this.P ? this.Q : this.R ? this.T : ku1Var.R6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            s92 s92Var3 = s92.a;
            return 3;
        }
        if (i == this.H) {
            s92 s92Var4 = s92.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            s92 s92Var5 = s92.a;
            return 7;
        }
        if (i == this.M) {
            s92 s92Var6 = s92.a;
            return 8;
        }
        s92 s92Var7 = s92.a;
        return 4;
    }

    @Override // d79, d89
    public final void f() {
        J(false);
    }

    @Override // d79, d89
    public final void g(int i) {
        boolean z;
        if (i21.a) {
            xc4.b("notify item changed " + i);
        }
        ku1 ku1Var = this.U;
        z = ((e) ku1Var).fragmentBeginToShow;
        if (!z || ku1Var.g1) {
            ku1Var.E0.setItemAnimator(null);
        } else {
            i89 itemAnimator = ku1Var.E0.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d79, d89
    public final void i(int i) {
        boolean z;
        if (i21.a) {
            xc4.b("notify item inserted " + i);
        }
        ku1 ku1Var = this.U;
        z = ((e) ku1Var).fragmentBeginToShow;
        cr1 cr1Var = ku1Var.E0;
        if (z) {
            i89 itemAnimator = cr1Var.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        } else {
            cr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d89
    public final void j(int i, int i2) {
        boolean z;
        if (i21.a) {
            xc4.b("notify item moved" + i + ":" + i2);
        }
        ku1 ku1Var = this.U;
        z = ((e) ku1Var).fragmentBeginToShow;
        cr1 cr1Var = ku1Var.E0;
        if (z) {
            i89 itemAnimator = cr1Var.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        } else {
            cr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d79, d89
    public final void m(int i, int i2) {
        boolean z;
        if (i21.a) {
            xc4.b("notify item range changed " + i + ":" + i2);
        }
        ku1 ku1Var = this.U;
        z = ((e) ku1Var).fragmentBeginToShow;
        cr1 cr1Var = ku1Var.E0;
        if (z) {
            i89 itemAnimator = cr1Var.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        } else {
            cr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d79, d89
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        ku1 ku1Var = this.U;
        ArrayList arrayList = ku1Var.R6;
        if (i21.a) {
            xc4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) ku1Var).fragmentBeginToShow;
        cr1 cr1Var = ku1Var.E0;
        if (z) {
            i89 itemAnimator = cr1Var.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        } else {
            cr1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            n57 n57Var = (n57) arrayList.get(i3 - i4);
            n57 n57Var2 = (n57) arrayList.get((i3 - this.N) - 1);
            if ((ku1Var.e != null && n57Var.d1() == n57Var2.d1()) || (ku1Var.f != null && n57Var.c4() == n57Var2.c4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d79, d89
    public final void q(int i, int i2) {
        boolean z;
        if (i21.a) {
            xc4.b("notify item range removed" + i + ":" + i2);
        }
        ku1 ku1Var = this.U;
        z = ((e) ku1Var).fragmentBeginToShow;
        cr1 cr1Var = ku1Var.E0;
        if (z) {
            i89 itemAnimator = cr1Var.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        } else {
            cr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // d79, d89
    public final void s(int i) {
        boolean z;
        if (i21.a) {
            xc4.b("notify item removed " + i);
        }
        ku1 ku1Var = this.U;
        z = ((e) ku1Var).fragmentBeginToShow;
        cr1 cr1Var = ku1Var.E0;
        if (z) {
            i89 itemAnimator = cr1Var.getItemAnimator();
            er1 er1Var = ku1Var.F0;
            if (itemAnimator != er1Var) {
                ku1Var.E0.setItemAnimator(er1Var);
            }
        } else {
            cr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.c5.containsKey(java.lang.Integer.valueOf(((n57) r8.get(0)).j1())) != false) goto L138;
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
    
        if (n57.G1(r5.k.peer_id) == n57.G1(r8.k.peer_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06a4, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x064b, code lost:
    
        if (r8.Z1() == r5.Z1()) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x06a2, code lost:
    
        if (n57.G1(r2) == n57.G1(r5.k.fwd_from.from_id)) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0966, code lost:
    
        if (r4.F0 == null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0401, code lost:
    
        if (r4.k4 != 9) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x042c, code lost:
    
        if (n57.G1(r5.k.peer_id) == n57.G1(r8.k.peer_id)) goto L273;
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
    
        if (n57.G1(r9) == n57.G1(r5.k.fwd_from.from_id)) goto L273;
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
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        x8d x8dVar;
        TLObject tLObject;
        String str;
        pr0 pr0Var;
        int i2;
        int i3;
        int i4;
        n57 n57Var;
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
        er1 er1Var;
        j57 j57Var;
        pr1 pr1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z13;
        boolean z14;
        s sVar;
        a9c a9cVar;
        cec cecVar;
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
        nlb nlbVar;
        int i15 = i;
        View view = z89Var.a;
        ku1 ku1Var = this.U;
        xj6 xj6Var = ku1Var.C8;
        ArrayList arrayList3 = ku1Var.P4;
        HashMap hashMap = ku1Var.Q4;
        if (i15 == this.x || i15 == this.y) {
            pr0 pr0Var2 = (pr0) view;
            if (hif.B(ku1Var.f)) {
                pr0Var = pr0Var2;
                pr0Var.b(false, 0L, md6.M0(2131745796, null), null, null, null);
            } else {
                w8d w8dVar = ku1Var.f;
                if (w8dVar == null || w8dVar.id != 489000) {
                    igb igbVar = xj6Var.m() != 0 ? (igb) xj6Var.f(ku1Var.f.id) : null;
                    boolean z21 = (igbVar == null || (TextUtils.isEmpty(igbVar.description) && igbVar.description_photo == null && igbVar.description_document == null)) && hif.v(ku1Var.f) && (x8dVar = ku1Var.z8) != null && x8dVar.bot_manager_id != 0 && ku1Var.f.bot_can_edit;
                    w8d w8dVar2 = ku1Var.f;
                    long j4 = w8dVar2 == null ? 0L : w8dVar2.id;
                    String str5 = igbVar != null ? igbVar.description : null;
                    if (igbVar != null) {
                        TLObject tLObject2 = igbVar.description_document;
                        if (tLObject2 == null) {
                            tLObject2 = igbVar.description_photo;
                        }
                        tLObject = tLObject2;
                    } else {
                        tLObject = null;
                    }
                    if (z21) {
                        i2 = ((e) ku1Var).currentAccount;
                        str = pth.k(i2, ku1Var.z8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    pr0Var = pr0Var2;
                    pr0Var.b(true, j4, str5, tLObject, igbVar, str);
                } else {
                    pr0Var = pr0Var2;
                    pr0Var.b(false, 0L, md6.M0(2131742968, null), null, null, null);
                }
            }
            ku1Var.fd(pr0Var);
            return;
        }
        if (i15 == this.M) {
            ((zp0) view).setDialogId(ku1Var.a());
            return;
        }
        if (i15 == this.H) {
            fif fifVar = (fif) view;
            eub eubVar = ku1Var.h;
            long a = eubVar != null ? eubVar.user_id : ku1Var.a();
            fifVar.b(a, ku1Var.getMessagesController().F1(a));
            return;
        }
        if (i15 == this.J || i15 == this.I) {
            ((qa2) view).setProgressVisible(ku1Var.g7 > 1);
            return;
        }
        if (i15 == this.L) {
            if (ku1Var.getMessagesController().F1(ku1Var.a()) != null) {
                ((pl1) view).setCustomText(md6.a0(null, null, 2131751717, md6.N(ku1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.K) {
            if (ku1Var.getMessagesController().F1(ku1Var.a()) != null) {
                ((pl1) view).setCustomText(md6.a0(null, null, 2131751716, md6.N(ku1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i15 == this.s) {
            pl1 pl1Var = (pl1) view;
            ku1Var.d6();
            pl1Var.setMessageObject(ku1Var.b4);
            int i16 = ku1Var.k4;
            if (i16 == 3) {
                pl1Var.setCustomText(md6.M0(2131745423, null));
            } else if (i16 == 5) {
                pl1Var.setCustomText(md6.M0(2131752614, null));
            } else if (i16 == 9) {
                pl1Var.setCustomText(md6.M0(2131742140, null));
            }
            pl1Var.setAlpha(1.0f);
            pl1Var.setSpoilersSuppressed(ku1Var.E0.getScrollState() != 0);
            return;
        }
        if (i15 == this.w) {
            pl1 pl1Var2 = (pl1) view;
            ku1Var.e6();
            pl1Var2.setMessageObject(ku1Var.c4);
            pl1Var2.setCustomText(md6.M0(2131742141, null));
            pl1Var2.setAlpha(1.0f);
            pl1Var2.setSpoilersSuppressed(ku1Var.E0.getScrollState() != 0);
            return;
        }
        int i17 = this.N;
        if (i15 < i17 || i15 >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : ku1Var.R6;
        n57 n57Var2 = (n57) arrayList4.get(i15 - i17);
        if (!(view instanceof nb2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof pl1)) {
                if (view instanceof ne2) {
                    ne2 ne2Var = (ne2) view;
                    ne2Var.setText(md6.M0(2131743189, null));
                    ne2Var.getTextView().setTranslationX(ku1Var.x7() / 2.0f);
                    if (ku1Var.c8 != 0) {
                        ku1Var.c8 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((n57Var2 == null || !n57Var2.l0) && (i4 = (i3 = i15 + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                n57 n57Var3 = (n57) arrayList5.get(i3 - this.N);
                if (n57Var3 == null || !n57Var3.l0) {
                    n57Var = n57Var3;
                } else {
                    int i18 = i15 + 2;
                    int i19 = i18 - this.N;
                    n57Var = (i19 < 0 || i19 >= arrayList5.size()) ? null : (n57) arrayList5.get(i18 - this.N);
                }
                z = n57Var == null || !(n57Var2 == null || n57Var.g2() == n57Var2.g2());
            } else {
                z = false;
            }
            pl1 pl1Var3 = (pl1) view;
            pl1Var3.H = ku1Var.a8();
            pl1Var3.L = ku1Var.p8();
            pl1Var3.M = ku1Var.x7();
            pl1Var3.I = lc2.c0(ku1Var.e);
            pl1Var3.J = lc2.p0(ku1Var.e);
            pl1Var3.K = hif.w(ku1Var.f);
            boolean z22 = pl1Var3.N != z;
            pl1Var3.N = z;
            pl1Var3.a0(n57Var2, z22);
            pl1Var3.setAlpha(1.0f);
            pl1Var3.setShowTopic(true);
            pl1Var3.setSpoilersSuppressed(ku1Var.E0.getScrollState() != 0);
            return;
        }
        nb2 nb2Var = (nb2) view;
        i57 D7 = ku1Var.D7(n57Var2);
        nb2Var.l6 = ku1Var.e != null || hif.D(ku1Var.f) || hif.B(ku1Var.f) || ku1Var.k4 == 7;
        nb2Var.y.a(false, false);
        nb2Var.m6 = hif.w(ku1Var.f);
        nb2Var.y6 = ku1Var.m8();
        int i20 = ku1Var.k4;
        nb2Var.n6 = i20 == 3;
        nb2Var.o6 = i20 == 3 && ku1Var.yb;
        w8d w8dVar3 = ku1Var.f;
        nb2Var.p6 = w8dVar3 != null && w8dVar3.bot;
        nb2Var.q6 = lc2.T(ku1Var.e) && ku1Var.e.megagroup;
        nb2Var.r6 = lc2.c0(ku1Var.e);
        nb2Var.s6 = lc2.p0(ku1Var.e);
        nb2Var.t6 = lc2.c0(ku1Var.e) && ku1Var.B4 && ku1Var.b() == 1;
        nb2Var.u6 = (ku1Var.w4 != 0 || (nb2Var.r6 && ku1Var.B4)) && !nb2Var.s6;
        int i21 = ku1Var.k4;
        if (i21 != 1 && i21 != 9 && lc2.T(ku1Var.e)) {
            jlb jlbVar = ku1Var.e;
            if (jlbVar.has_link && !jlbVar.megagroup) {
                z2 = true;
                nb2Var.v6 = z2;
                if (ku1Var.k4 == 0) {
                    if (!ku1Var.c5.containsKey(Integer.valueOf(n57Var2.j1()))) {
                        if (D7 != null) {
                            ArrayList arrayList6 = D7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    nb2Var.w6 = z3;
                    i5 = ku1Var.k4;
                    if (i5 != 1 || i5 == 9 || (nlbVar = ku1Var.y8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = nlbVar.linked_chat_id;
                    }
                    nb2Var.z6 = j;
                    if (i5 == 7 || ku1Var.h4 != 1) {
                        nb2Var.A6 = hif.B(ku1Var.f);
                    } else {
                        nb2Var.A6 = hif.A(n57.E0(n57Var2.k));
                    }
                    nb2Var.B6 = ku1Var.k4 == 2;
                    nb2Var.e7 = ku1Var.a8();
                    nb2Var.f7 = ku1Var.p8();
                    nb2Var.g7 = ku1Var.o8();
                    nb2Var.h7 = ku1Var.w7();
                    nb2Var.i7 = ku1Var.x7();
                    if (n57Var2.E4()) {
                        pm.L(nb2Var, new ud((byte) 10));
                    }
                    int i22 = i15 + 2;
                    if (D7 != null) {
                        ArrayList arrayList7 = D7.e;
                        f57 e = D7.e(n57Var2);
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
                    if ((n57Var2.k.reply_markup instanceof sqc) && d2 == z89Var.f) {
                        arrayList2 = arrayList;
                        n57 n57Var4 = (n57) arrayList2.get(i6 - this.N);
                        z8 = z4;
                        if (n57Var4.c4() == n57Var2.c4()) {
                            if (yda.B0) {
                                i13 = i7;
                                z19 = true;
                                z5 = (z19 || (!ku1Var.zb ? ku1Var.j8(n57Var2, n57Var4) : ku1Var.j8(n57Var4, n57Var2))) ? z19 : false;
                                if (z5) {
                                    a9c a9cVar2 = n57Var4.k;
                                    i8 = i13;
                                    if (a9cVar2 == null || a9cVar2.paid_message_stars <= 0) {
                                        if (n57Var2.M3() || n57Var4.M3()) {
                                            if (n57Var2.M3() && n57Var4.M3() && Math.abs(n57Var4.k.fwd_from.date - n57Var2.k.fwd_from.date) <= 300) {
                                                cec cecVar2 = n57Var4.k.fwd_from;
                                                String str6 = cecVar2.from_name;
                                                if (str6 == null || (str4 = n57Var2.k.fwd_from.from_name) == null) {
                                                    ylc ylcVar = cecVar2.from_id;
                                                    if (ylcVar != null && n57Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (pth.n(n57Var4.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (ku1Var.e != null) {
                                            long d1 = n57Var4.d1();
                                            z5 = d1 == n57Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (ku1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (pth.n(n57Var4.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!hif.D(ku1Var.f) && !hif.B(ku1Var.f)) {
                                                if (ku1Var.k4 == 7) {
                                                }
                                                if (pth.n(n57Var4.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!n57Var2.l4() && !n57Var4.l4()) {
                                            }
                                            z5 = equals2;
                                            if (pth.n(n57Var4.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (pth.n(n57Var4.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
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
                        n57 n57Var5 = (n57) arrayList2.get(i8 - this.N);
                        if (n57Var5 != null && n57Var5.l0) {
                            int i25 = i8 + 1;
                            int i26 = i25 - this.N;
                            n57Var5 = (i26 < 0 || i26 >= arrayList2.size()) ? null : (n57) arrayList2.get(i25 - this.N);
                        }
                        z9 = n57Var5 == null || n57Var5.g2() != n57Var2.g2();
                    }
                    int i27 = this.N;
                    boolean z23 = i15 == i27;
                    if (d == z89Var.f) {
                        n57 n57Var6 = (n57) arrayList2.get(i8 - i27);
                        if (D7 != null && !D7.i && !D7.n) {
                            i15 = i8 - 1;
                        }
                        if (!(n57Var6.k.reply_markup instanceof sqc) && n57Var6.c4() == n57Var2.c4()) {
                            if (yda.B0) {
                                z15 = true;
                                z7 = (z15 || (!ku1Var.zb ? ku1Var.j8(n57Var6, n57Var2) : ku1Var.j8(n57Var2, n57Var6))) ? z15 : false;
                                if (z7) {
                                    if (n57Var2.M3() || n57Var6.M3()) {
                                        if (n57Var2.M3() && n57Var6.M3() && Math.abs(n57Var2.k.fwd_from.date - n57Var6.k.fwd_from.date) <= 300) {
                                            cec cecVar3 = n57Var6.k.fwd_from;
                                            String str7 = cecVar3.from_name;
                                            if (str7 == null || (str3 = n57Var2.k.fwd_from.from_name) == null) {
                                                ylc ylcVar2 = cecVar3.from_id;
                                                if (ylcVar2 != null && n57Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (pth.n(n57Var6.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (pth.n(n57Var6.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (ku1Var.e != null) {
                                            long d12 = n57Var6.d1();
                                            boolean z24 = (d12 != n57Var2.d1() || n57Var2.M3() || n57Var6.M3()) ? false : true;
                                            if (!z6 && z24 && d12 < 0 && ku1Var.e.megagroup && ku1Var.k4 != 9) {
                                                z24 = false;
                                            }
                                            if (z24 && ku1Var.d8()) {
                                                xvb xvbVar = n57Var2.j1;
                                                if (xvbVar == null) {
                                                    i12 = ((e) ku1Var).currentAccount;
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = n57.j2(i12, n57Var2.k, true, false);
                                                } else {
                                                    z17 = true;
                                                    z18 = false;
                                                    j2 = xvbVar.id;
                                                }
                                                xvb xvbVar2 = n57Var6.j1;
                                                if (xvbVar2 == null) {
                                                    i11 = ((e) ku1Var).currentAccount;
                                                    z16 = z24;
                                                    j3 = n57.j2(i11, n57Var6.k, z17, z18);
                                                } else {
                                                    z16 = z24;
                                                    j3 = xvbVar2.id;
                                                }
                                            } else {
                                                z16 = z24;
                                            }
                                            equals = z16;
                                            z7 = equals;
                                            if (pth.n(n57Var6.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (hif.D(ku1Var.f) || hif.B(ku1Var.f)) {
                                                if (!n57Var2.l4() && !n57Var6.l4()) {
                                                }
                                                z7 = false;
                                                if (pth.n(n57Var6.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (ku1Var.k4 == 7) {
                                                }
                                                if (pth.n(n57Var6.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (pth.n(n57Var6.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (pth.n(n57Var6.k.guestchat_via_from) != pth.n(n57Var2.k.guestchat_via_from)) {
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
                    if (lc2.T(ku1Var.e) && ku1Var.e.megagroup && n57Var2.d1() <= 0 && (cecVar = n57Var2.k.fwd_from) != null && (cecVar.saved_from_peer instanceof qmc)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (a9cVar = n57Var2.k) != null && a9cVar.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z25 = false;
                    n57Var2.w6(false);
                    if (D7 != null) {
                        ArrayList arrayList8 = D7.d;
                        int i28 = 0;
                        while (i28 < arrayList8.size()) {
                            ((n57) arrayList8.get(i28)).w6(z25);
                            i28++;
                            z25 = false;
                        }
                    }
                    if (!ku1Var.zb) {
                        z10 = z5;
                        z11 = z7;
                    } else {
                        if (D7 != null) {
                            z12 = true;
                            z10 = false;
                            z11 = false;
                            nb2Var.setShowTopic(z12);
                            nb2Var.P3(n57Var2, D7, z10, z11, z9, z23);
                            nb2Var.setSpoilersSuppressed(ku1Var.E0.getScrollState() == 0);
                            nb2Var.setHighlighted(ku1Var.k8 == Integer.MAX_VALUE && n57Var2.j1() == ku1Var.k8);
                            if (nb2Var.D6) {
                                if (ku1Var.o8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    nb2Var.L3(true, ku1Var.r8, ku1Var.o8, ku1Var.m8 || currentTimeMillis - ku1Var.n8 < 200);
                                    if (ku1Var.m8) {
                                        ku1Var.n8 = currentTimeMillis;
                                    }
                                    ku1Var.m8 = false;
                                } else {
                                    Integer num = ku1Var.p8;
                                    if (num != null) {
                                        nb2Var.J3(num.intValue());
                                    } else {
                                        byte[] bArr = ku1Var.q8;
                                        if (bArr != null) {
                                            nb2Var.H3(bArr);
                                        }
                                    }
                                }
                                if (ku1Var.k8 != Integer.MAX_VALUE) {
                                    ku1Var.Wc();
                                }
                                indexOf = arrayList3.indexOf(n57Var2);
                                if (indexOf != -1) {
                                    if (n57Var2.D == 5 && (sVar = ku1Var.u3) != null && sVar.getTextureView() != null) {
                                        hm1 hm1Var = ku1Var.N7;
                                        if (hm1Var != null) {
                                            pm.r(hm1Var);
                                            ku1Var.N7 = null;
                                        }
                                        nb2Var.getViewTreeObserver().addOnPreDrawListener(new ct1(this, nb2Var, (byte) 0));
                                    } else if ((n57Var2.Y2() && !n57Var2.U2()) || ((j57Var = n57Var2.N1) != null && j57Var.h)) {
                                        if (!n57Var2.N1.h || (pr1Var = ku1Var.e0) == null || pr1Var.P0 == null) {
                                            nb2Var.getViewTreeObserver().addOnPreDrawListener(new ct1(this, nb2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) ku1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) ku1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) ku1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                yr1 yr1Var = ku1Var.H1;
                                                int currentHeight = measuredHeight + (yr1Var != null ? yr1Var.getCurrentHeight() : 0);
                                                nr1 nr1Var = ku1Var.I1;
                                                int currentHeight2 = currentHeight + (nr1Var != null ? nr1Var.getCurrentHeight() : 0);
                                                z13 = ((e) ku1Var).inPreviewMode;
                                                i10 = (z13 ? pm.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + ku1Var.Z9;
                                            float height = ku1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            h77 h77Var = ku1Var.e0.P0;
                                            Rect rect = h77Var.B0;
                                            if (!h77Var.x0) {
                                                h77Var.r = true;
                                                h77Var.x0 = true;
                                                z67 z67Var = h77Var.a0;
                                                if (z67Var != null) {
                                                    z67Var.invalidate();
                                                }
                                                oy1 oy1Var = h77Var.Z;
                                                if (oy1Var != null) {
                                                    oy1Var.invalidate();
                                                }
                                                if (h77Var.T != null) {
                                                    h77Var.y0 = nb2Var;
                                                    nb2Var.setVisibility(4);
                                                    h77Var.z0 = f;
                                                    h77Var.A0 = height;
                                                    nb2 nb2Var2 = h77Var.T;
                                                    nb2 nb2Var3 = h77Var.y0;
                                                    nb2Var2.l6 = nb2Var3.l6;
                                                    nb2Var2.u6 = nb2Var3.u6;
                                                    nb2Var2.n6 = nb2Var3.n6;
                                                    nb2Var2.p6 = nb2Var3.p6;
                                                    nb2Var2.r6 = nb2Var3.r6;
                                                    nb2Var2.t6 = nb2Var3.t6;
                                                    nb2Var2.O3(nb2Var.getMessageObject(), null, nb2Var.X2(), nb2Var.Y2(), nb2Var.O2());
                                                    tb2 transitionParams = h77Var.T.getTransitionParams();
                                                    transitionParams.h = h77Var.T.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.N1 = 0.0f;
                                                    if (h77Var.T.getTransitionParams().E0.left == h77Var.T.getBackgroundDrawableLeft() && rect2.top == h77Var.T.getBackgroundDrawableTop() && rect2.bottom == h77Var.T.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(h77Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(h77Var.T.getBackgroundDrawableTop() - rect2.top);
                                                        if (nb2Var.getMessageObject().c4()) {
                                                            rect.left = -(h77Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = h77Var.T.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i29 = h77Var.T.od;
                                                } else {
                                                    b = 1;
                                                }
                                                h77Var.c(new t67(h77Var, b), false);
                                                h77Var.I.invalidate();
                                                jq7.f(h77Var.c).n(h77Var, jq7.A3);
                                            }
                                            ku1Var.e0.P0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    pr1 pr1Var2 = ku1Var.e0;
                                    Runnable runnable = pr1Var2.j0;
                                    if (runnable != null) {
                                        pm.r(runnable);
                                        z14 = true;
                                        pr1Var2.k0 = true;
                                        pr1Var2.j0.run();
                                        pr1Var2.j0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    ku1Var.e0.V0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(n57Var2.I0())) {
                                    hashMap.remove(n57Var2.I0());
                                    er1Var = ku1Var.F0;
                                    if (er1Var != null) {
                                        q92 q92Var = ku1Var.l1;
                                        er1Var.O = z89Var;
                                        er1Var.P = q92Var;
                                        r13 = 0;
                                        er1Var.N = false;
                                        if (nb2Var.bc) {
                                            nb2Var.bc = r13;
                                            nb2Var.setVisibility(r13);
                                        }
                                        ku1Var.mc(nb2Var);
                                    }
                                }
                                r13 = 0;
                                if (nb2Var.bc) {
                                }
                                ku1Var.mc(nb2Var);
                            }
                            if (ku1Var.k4 == 7 && ku1Var.N3 != null && (str2 = ku1Var.M3) != null) {
                                nb2Var.K3(str2);
                            }
                            if (ku1Var.k8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(n57Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(n57Var2.I0());
                                er1Var = ku1Var.F0;
                                if (er1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (nb2Var.bc) {
                            }
                            ku1Var.mc(nb2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    nb2Var.setShowTopic(z12);
                    nb2Var.P3(n57Var2, D7, z10, z11, z9, z23);
                    nb2Var.setSpoilersSuppressed(ku1Var.E0.getScrollState() == 0);
                    nb2Var.setHighlighted(ku1Var.k8 == Integer.MAX_VALUE && n57Var2.j1() == ku1Var.k8);
                    if (nb2Var.D6) {
                    }
                    if (ku1Var.k4 == 7) {
                        nb2Var.K3(str2);
                    }
                    if (ku1Var.k8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(n57Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (nb2Var.bc) {
                    }
                    ku1Var.mc(nb2Var);
                }
                z3 = false;
                nb2Var.w6 = z3;
                i5 = ku1Var.k4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                nb2Var.z6 = j;
                if (i5 == 7) {
                }
                nb2Var.A6 = hif.B(ku1Var.f);
                nb2Var.B6 = ku1Var.k4 == 2;
                nb2Var.e7 = ku1Var.a8();
                nb2Var.f7 = ku1Var.p8();
                nb2Var.g7 = ku1Var.o8();
                nb2Var.h7 = ku1Var.w7();
                nb2Var.i7 = ku1Var.x7();
                if (n57Var2.E4()) {
                }
                int i222 = i15 + 2;
                if (D7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i222);
                if (n57Var2.k.reply_markup instanceof sqc) {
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
                if (d == z89Var.f) {
                }
                if (lc2.T(ku1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z252 = false;
                n57Var2.w6(false);
                if (D7 != null) {
                }
                if (!ku1Var.zb) {
                }
                z12 = true;
                nb2Var.setShowTopic(z12);
                nb2Var.P3(n57Var2, D7, z10, z11, z9, z23);
                nb2Var.setSpoilersSuppressed(ku1Var.E0.getScrollState() == 0);
                nb2Var.setHighlighted(ku1Var.k8 == Integer.MAX_VALUE && n57Var2.j1() == ku1Var.k8);
                if (nb2Var.D6) {
                }
                if (ku1Var.k4 == 7) {
                }
                if (ku1Var.k8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(n57Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (nb2Var.bc) {
                }
                ku1Var.mc(nb2Var);
            }
        }
        z2 = false;
        nb2Var.v6 = z2;
        if (ku1Var.k4 == 0) {
        }
        z3 = false;
        nb2Var.w6 = z3;
        i5 = ku1Var.k4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        nb2Var.z6 = j;
        if (i5 == 7) {
        }
        nb2Var.A6 = hif.B(ku1Var.f);
        nb2Var.B6 = ku1Var.k4 == 2;
        nb2Var.e7 = ku1Var.a8();
        nb2Var.f7 = ku1Var.p8();
        nb2Var.g7 = ku1Var.o8();
        nb2Var.h7 = ku1Var.w7();
        nb2Var.i7 = ku1Var.x7();
        if (n57Var2.E4()) {
        }
        int i2222 = i15 + 2;
        if (D7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2222);
        if (n57Var2.k.reply_markup instanceof sqc) {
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
        if (d == z89Var.f) {
        }
        if (lc2.T(ku1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2522 = false;
        n57Var2.w6(false);
        if (D7 != null) {
        }
        if (!ku1Var.zb) {
        }
        z12 = true;
        nb2Var.setShowTopic(z12);
        nb2Var.P3(n57Var2, D7, z10, z11, z9, z23);
        nb2Var.setSpoilersSuppressed(ku1Var.E0.getScrollState() == 0);
        nb2Var.setHighlighted(ku1Var.k8 == Integer.MAX_VALUE && n57Var2.j1() == ku1Var.k8);
        if (nb2Var.D6) {
        }
        if (ku1Var.k4 == 7) {
        }
        if (ku1Var.k8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(n57Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (nb2Var.bc) {
        }
        ku1Var.mc(nb2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [pr0, zs1] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        at1 at1Var;
        int i4;
        View view2;
        int i5;
        s92 s92Var = s92.P[i];
        s92 s92Var2 = s92.a;
        ku1 ku1Var = this.U;
        if (s92Var == s92Var2) {
            i5 = ((e) ku1Var).currentAccount;
            nb2 nb2Var = new nb2(this.h, i5, true, ku1Var.lb, ku1Var.Na);
            nb2Var.setResourcesProvider(ku1Var.Na);
            wt1 wt1Var = ku1Var.Fd;
            if (wt1Var == null) {
                wt1Var = new wt1(ku1Var);
                ku1Var.Fd = wt1Var;
            }
            nb2Var.setDelegate(wt1Var);
            nb2Var.Jc = ku1Var.Zc;
            view = nb2Var;
            if (ku1Var.h == null) {
                nb2Var.setAllowAssistant(true);
                view = nb2Var;
            }
        } else {
            boolean b = s92Var.b();
            Context context = this.h;
            if (b) {
                pl1 y = pl1.y(context, s92Var, true, ku1Var.Na);
                y.setAlwaysVisibleToUser(true);
                y.setInvalidateColors(true);
                y.setDelegate(new ys1(this));
                view = y;
            } else {
                if (s92Var == s92.c) {
                    ne2 ne2Var = new ne2(context, ku1Var.Na);
                    view2 = ne2Var;
                    if (!yda.B0) {
                        fwe.X(ne2Var.getTextView(), eve.qf, ku1Var.Na);
                        fwe.x(ne2Var.getBackgroundLayout(), ne2Var.getBackgroundLayout().getBackground(), eve.rf, ku1Var.Na, PorterDuff.Mode.MULTIPLY);
                        view2 = ne2Var;
                    }
                } else {
                    if (s92Var == s92.d) {
                        i4 = ((e) ku1Var).currentAccount;
                        ?? zs1Var = new zs1(this, context, i4, ku1Var.Na);
                        zs1Var.setDelegate(new rc1((Object) this, (byte) 12));
                        at1Var = zs1Var;
                    } else if (s92Var == s92.e) {
                        view2 = new qa2(context, ku1Var.Na);
                    } else if (s92Var == s92.h) {
                        i3 = ((e) ku1Var).currentAccount;
                        view2 = new fif(i3, ku1Var.Na, context);
                    } else if (s92Var == s92.n) {
                        view2 = new pl1(ku1Var.Na, context, false);
                    } else if (s92Var == s92.r) {
                        i2 = ((e) ku1Var).currentAccount;
                        at1Var = new at1(this, context, i2, ku1Var.Na);
                    } else if (s92Var == s92.s) {
                        ub2 ub2Var = new ub2(context, ku1Var.Na);
                        wt1 wt1Var2 = ku1Var.Fd;
                        if (wt1Var2 == null) {
                            wt1Var2 = new wt1(ku1Var);
                            ku1Var.Fd = wt1Var2;
                        }
                        ub2Var.setDelegate(wt1Var2);
                        view2 = ub2Var;
                    } else {
                        view = null;
                    }
                    view = at1Var;
                }
                view = view2;
            }
        }
        return tm6.k(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(z89 z89Var) {
        a9c a9cVar;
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
        cd7 cd7Var;
        ku1 ku1Var = this.U;
        View view = z89Var.a;
        if (kmh.c(view)) {
            ku1Var.Y7();
        }
        boolean z8 = view instanceof nb2;
        boolean z9 = true;
        if (z8) {
            nb2 nb2Var = (nb2) view;
            n57 messageObject = nb2Var.getMessageObject();
            nb2Var.e7 = ku1Var.a8();
            nb2Var.f7 = ku1Var.p8();
            nb2Var.g7 = ku1Var.o8();
            nb2Var.h7 = ku1Var.w7();
            nb2Var.i7 = ku1Var.x7();
            nb2Var.d4(-1, true, false);
            n57 n57Var = ku1Var.Z3;
            if (n57Var != null && n57Var.U(messageObject)) {
                nb2Var.d4(ku1Var.a4 ? 1 : 0, false, false);
            }
            if (messageObject.S2() && (d2 = messageObject.d2()) != null && (cd7Var = (cd7) ku1Var.getMessagesController().H3.get(d2.replace("️", ""))) != null) {
                MediaController mediaController = ku1Var.getMediaController();
                l5 accountInstance = ku1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new hi((Object) mediaController, (Object) cd7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.w6(false)) {
                nb2Var.P3(messageObject, nb2Var.getCurrentMessagesGroup(), nb2Var.X2(), nb2Var.Y2(), nb2Var.O2(), nb2Var.S2());
            } else {
                i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((n57) arrayList.get(i)).w6(false);
                    }
                }
            }
            aVar = ((e) ku1Var).actionBar;
            if (aVar.D() || ku1Var.m8()) {
                ku1Var.m8 = false;
                ku1Var.n8 = 0L;
                ku1Var.o8 = null;
                ArrayList arrayList2 = ku1Var.t4;
                nb2Var.B3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = n57.E0(messageObject.k) == ku1Var.q6 ? 0 : 1;
                if (ku1Var.t6[i2].indexOfKey(messageObject.j1()) >= 0) {
                    ku1Var.Rb(messageObject, nb2Var, i2, false);
                    z3 = true;
                } else {
                    nb2Var.setDrawSelectionBackground(false);
                    nb2Var.D3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                nb2Var.setDrawSelectionBackground(false);
                nb2Var.D3(false, false, false);
                nb2Var.B3(false, false);
                z5 = false;
                z4 = false;
            }
            nb2Var.C3(!z4, z4 && z5);
            if (ku1Var.k4 != 7 || ku1Var.N3 == null || (str = ku1Var.M3) == null) {
                qq1 qq1Var = ku1Var.k3;
                if (qq1Var != null && qq1Var.getVisibility() == 0) {
                    if (ku1Var.getMediaDataController().f1[n57.E0(messageObject.k) == ku1Var.i7 ? (char) 1 : (char) 0].indexOfKey(messageObject.j1()) >= 0 && ku1Var.getMediaDataController().h1 != null) {
                        nb2Var.K3(ku1Var.getMediaDataController().h1);
                    }
                }
                nb2Var.K3(null);
            } else {
                nb2Var.K3(str);
            }
            z6 = ((e) ku1Var).inPreviewMode;
            if (!z6 || !nb2Var.D6) {
                if (ku1Var.k8 != Integer.MAX_VALUE) {
                    if (nb2Var.getMessageObject() == null || nb2Var.getMessageObject().j1() != ku1Var.k8) {
                        if (nb2Var.getCurrentMessagesGroup() != null) {
                            i57 currentMessagesGroup2 = nb2Var.getCurrentMessagesGroup();
                            int i3 = ku1Var.k8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                n57 n57Var2 = (n57) arrayList3.get(i4);
                                if (n57Var2 == null || n57Var2.j1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    nb2Var.setHighlighted(z7);
                    if (nb2Var.D6) {
                        if (ku1Var.o8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!nb2Var.L3(true, ku1Var.r8, ku1Var.o8, ku1Var.m8 || currentTimeMillis - ku1Var.n8 < 200) && ku1Var.l8) {
                                d41.b0(ku1Var).Q(R.raw.error, 36, md6.M0(2131745966, null)).k(true);
                            }
                            ku1Var.l8 = false;
                            if (ku1Var.m8) {
                                ku1Var.n8 = currentTimeMillis;
                            }
                            ku1Var.m8 = false;
                        } else {
                            Integer num = ku1Var.p8;
                            if (num != null) {
                                nb2Var.J3(num.intValue());
                            } else {
                                byte[] bArr = ku1Var.q8;
                                if (bArr != null) {
                                    nb2Var.H3(bArr);
                                }
                            }
                        }
                    }
                    if (ku1Var.k8 != Integer.MAX_VALUE) {
                        ku1Var.Wc();
                    }
                }
                z7 = false;
                nb2Var.setHighlighted(z7);
                if (nb2Var.D6) {
                }
                if (ku1Var.k8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof pl1) {
            pl1 pl1Var = (pl1) view;
            pl1Var.H = ku1Var.a8();
            pl1Var.L = ku1Var.p8();
            pl1Var.M = ku1Var.x7();
        } else if (view instanceof ne2) {
            ((ne2) view).getTextView().setTranslationX(ku1Var.x7() / 2.0f);
        }
        int b = z89Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        n57 n57Var3 = (n57) (this.P ? this.Q : this.R ? this.T : ku1Var.R6).get(b - i5);
        if (n57Var3 == null || (a9cVar = n57Var3.k) == null || !a9cVar.media_unread || !a9cVar.mentioned) {
            return;
        }
        z = ((e) ku1Var).inPreviewMode;
        if (!z && ku1Var.k4 == 0 && !n57.f5(n57Var3.k) && !n57Var3.u4()) {
            int i6 = ku1Var.I6 - 1;
            ku1Var.I6 = i6;
            if (i6 <= 0) {
                ku1Var.I6 = 0;
                ku1Var.J6 = true;
                ku1Var.Dc(false);
            } else {
                ku1Var.C1.c(2, i6, true);
            }
            ku1Var.getMessagesController().y3(lc2.T(ku1Var.e) ? ku1Var.e.id : 0L, n57Var3.j1(), ku1Var.q6);
            n57Var3.k.media_unread = false;
        }
        if (z8) {
            nb2 nb2Var2 = (nb2) view;
            z2 = ((e) ku1Var).inPreviewMode;
            if (z2) {
                nb2Var2.setHighlighted(true);
            } else {
                nb2Var2.G3();
            }
        }
    }
}
