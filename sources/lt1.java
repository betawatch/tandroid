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
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lt1 extends o89 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final ArrayList N;
    public boolean O;
    public boolean P;
    public final ArrayList Q;
    public final /* synthetic */ cv1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public lt1(cv1 cv1Var, Context context) {
        this.R = cv1Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.s = -5;
        this.w = -5;
        this.x = -5;
        this.y = -5;
        this.E = -5;
        this.F = -5;
        this.G = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        this.N = new ArrayList();
        this.Q = new ArrayList();
        this.h = context;
        TLRPC.User user = cv1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    public final void F(boolean z) {
        cv1 cv1Var = this.R;
        if (cec.w(cv1Var.f)) {
            if (z) {
                cv1Var.jd = true;
            }
            if (this.J < 0 || I()) {
                return;
            }
            super.s(this.J);
            N();
        }
    }

    public final ArrayList G() {
        return this.M ? this.N : this.O ? this.Q : this.R.M6;
    }

    public final void H(y57 y57Var) {
        cv1 cv1Var = this.R;
        int childCount = cv1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = cv1Var.A0.getChildAt(i);
            if (childAt instanceof ec2) {
                ec2 ec2Var = (ec2) childAt;
                if (ec2Var.getMessageObject() == y57Var) {
                    ec2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        cv1 cv1Var = this.R;
        return cec.x(cv1Var.f) && cv1Var.c() == 0 && !cv1Var.jd && cv1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        cv1 cv1Var = this.R;
        ArrayList arrayList = cv1Var.M6;
        if (g11.a) {
            yc4.b("notify data set changed fragmentOpened=" + cv1Var.g6);
        }
        if (z && cv1Var.g6) {
            w99 itemAnimator = cv1Var.A0.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            cv1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            y57 y57Var = (y57) arrayList.get(size);
            if (y57Var.l0) {
                size--;
            } else {
                TLRPC.Message message = y57Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = cv1Var.U6;
        if ((zArr[0] && (cv1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) cv1Var).fragmentBeginToShow;
            cv1Var.W4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        y57 messageObject;
        if (g11.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            ck9.s(z ? " with thanos effect" : "", sb);
        }
        cv1 cv1Var = this.R;
        z2 = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (z2) {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            yq1Var.setItemAnimator(null);
        }
        if (z && cv1Var.B0 != null) {
            w99 itemAnimator2 = cv1Var.A0.getItemAnimator();
            ar1 ar1Var2 = cv1Var.B0;
            if (itemAnimator2 == ar1Var2) {
                na9 L = cv1Var.A0.L(i);
                if (L == null) {
                    ar1Var2.getClass();
                } else {
                    ar1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof ec2) && (messageObject = ((ec2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        cv1 cv1Var = this.R;
        ArrayList arrayList = cv1Var.M6;
        if (cv1Var.C0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!cv1Var.R4 && cv1Var.b8 != null) {
            int childCount = cv1Var.A0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = cv1Var.A0.getChildAt(i4);
                if (childAt instanceof ec2) {
                    y57 messageObject = ((ec2) childAt).getMessageObject();
                    y57 y57Var = cv1Var.b8;
                    if (messageObject == y57Var) {
                        if (arrayList.indexOf(y57Var) >= 0) {
                            i2 = arrayList.indexOf(cv1Var.b8) + this.K;
                            i3 = cv1Var.h7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            cv1Var.C0.g1(i2, i3);
        }
    }

    public final ec2 M(y57 y57Var, boolean z, boolean z2) {
        cv1 cv1Var = this.R;
        if (z) {
            int childCount = cv1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = cv1Var.A0.getChildAt(i);
                if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    if (ec2Var.getMessageObject() == y57Var && TextUtils.equals(ec2Var.z5, ec2Var.Q5.k.post_author)) {
                        ec2Var.z3(y57Var, ec2Var.getCurrentMessagesGroup(), ec2Var.K2(), ec2Var.L2(), ec2Var.C2(), ec2Var.G2());
                        return ec2Var;
                    }
                }
                i++;
                y57Var = y57Var;
            }
        }
        y57 y57Var2 = y57Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : cv1Var.M6).indexOf(y57Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = cv1.Dd;
        cv1.Dd = i2 + 1;
        y57Var2.m1 = i2;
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
        TLRPC.PeerSettings B1;
        TLRPC.PeerSettings B12;
        int i2;
        cv1 cv1Var = this.R;
        boolean[] zArr = cv1Var.U6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : cv1Var.M6;
        if (cv1Var.g4 == 3 && cv1Var.nb) {
            this.r = 1;
            this.s = 0;
        } else {
            this.s = -5;
        }
        this.w = -5;
        this.x = -5;
        this.E = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        if (I()) {
            int i3 = this.r;
            this.r = i3 + 1;
            this.J = i3;
        }
        if (arrayList.isEmpty()) {
            this.F = -5;
            this.G = -5;
            this.K = 0;
            this.L = 0;
            TLRPC.User user4 = cv1Var.f;
            if (user4 != null && !cec.v(user4) && !cec.B(cv1Var.f)) {
                TLRPC.PeerSettings B13 = cv1Var.getMessagesController().B1(cv1Var.f.id);
                int i4 = xdc.Q;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !ce7.K2(cv1Var.f) && cv1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (cec.B(cv1Var.f) || ((user = cv1Var.f) != null && user.bot && !ce7.K2(user) && cv1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = cv1Var.W6;
            if (((!zArr2[0] || (cv1Var.d7 != 0 && !zArr2[1])) && !cv1Var.X6) || cv1Var.vb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = cv1Var.f;
                if (user2 != null && !cec.v(user2) && !cec.B(cv1Var.f)) {
                    B1 = cv1Var.getMessagesController().B1(cv1Var.f.id);
                    int i9 = xdc.Q;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !ce7.K2(cv1Var.f) && cv1Var.g4 == 0 && zArr[0])) {
                        B12 = cv1Var.getMessagesController().B1(cv1Var.f.id);
                        i2 = B12.name_change_date;
                        if (i2 != 0) {
                            int i10 = B12.photo_change_date;
                            int i11 = this.r;
                            if (i10 != 0) {
                                int i12 = i11 + 1;
                                if (i2 < i10) {
                                    this.I = i11;
                                    this.r = i11 + 2;
                                    this.H = i12;
                                } else {
                                    this.H = i11;
                                    this.r = i11 + 2;
                                    this.I = i12;
                                }
                                int i13 = this.r;
                                this.r = i13 + 1;
                                this.E = i13;
                                i = cv1Var.g4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !j39.g(cv1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (cv1Var.d7 == 0 || zArr[1])) && (gl.P1() || cv1Var.v4 || cv1Var.f != null) : !this.P) {
                                    this.F = -5;
                                    return;
                                }
                                int i16 = this.r;
                                this.r = i16 + 1;
                                this.F = i16;
                                return;
                            }
                            this.r = i11 + 1;
                            this.I = i11;
                        }
                        if (B12.photo_change_date != 0) {
                            int i17 = this.r;
                            this.r = i17 + 1;
                            this.H = i17;
                        }
                        int i132 = this.r;
                        this.r = i132 + 1;
                        this.E = i132;
                        i = cv1Var.g4;
                        if (i == 9) {
                        }
                        if (i == 5) {
                            int i152 = this.r;
                            this.r = i152 + 1;
                            this.s = i152;
                        }
                        if (this.O) {
                            int i162 = this.r;
                            this.r = i162 + 1;
                            this.F = i162;
                            return;
                        } else {
                            int i1622 = this.r;
                            this.r = i1622 + 1;
                            this.F = i1622;
                            return;
                        }
                    }
                }
                if ((!cec.B(cv1Var.f) || ((user3 = cv1Var.f) != null && user3.bot && !ce7.K2(user3) && cv1Var.g4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = cv1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        this.G = -5;
        int i82 = this.r;
        this.K = i82;
        int size2 = arrayList.size() + i82;
        this.r = size2;
        this.L = size2;
        user2 = cv1Var.f;
        if (user2 != null) {
            B1 = cv1Var.getMessagesController().B1(cv1Var.f.id);
            int i92 = xdc.Q;
            if (B1 != null) {
                B12 = cv1Var.getMessagesController().B1(cv1Var.f.id);
                i2 = B12.name_change_date;
                if (i2 != 0) {
                }
                if (B12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = cv1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!cec.B(cv1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = cv1Var.g4;
        if (i == 9) {
        }
        if (i == 5) {
        }
        if (this.O) {
        }
    }

    public final void O() {
        int i = this.r;
        int i2 = this.x;
        int i3 = this.E;
        int i4 = this.s;
        int i5 = this.w;
        int i6 = this.F;
        int i7 = this.G;
        int i8 = this.K;
        int i9 = this.L;
        int i10 = this.H;
        int i11 = this.I;
        int i12 = this.J;
        N();
        if (i == this.r && i2 == this.x && i6 == this.F && i7 == this.G && i8 == this.K && i9 == this.L && i4 == this.s && i5 == this.w && i3 == this.E && i10 == this.H && i11 == this.I && i12 == this.J) {
            return;
        }
        J(false);
    }

    @Override // r99
    public final int b() {
        this.y = -5;
        cv1 cv1Var = this.R;
        ej6 ej6Var = cv1Var.v8;
        if (cv1Var.e6.get(cv1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = cv1Var.f;
        if (user == null || !user.bot || cv1Var.g4 != 0 || ((ej6Var.m() <= 0 || (((TL_bots.BotInfo) ej6Var.f(cv1Var.f.id)).description == null && ((TL_bots.BotInfo) ej6Var.f(cv1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) ej6Var.f(cv1Var.f.id)).description_document == null)) && !cec.B(cv1Var.f) && !cec.w(cv1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // r99
    public final long c(int i) {
        cv1 cv1Var = this.R;
        if (cv1Var.e6.get(cv1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : cv1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((y57) arrayList.get(i - r1)).m1;
        }
        if (i == this.x || i == this.y) {
            return 1L;
        }
        if (i == this.F) {
            return 2L;
        }
        if (i == this.G) {
            return 3L;
        }
        if (i == this.s) {
            return 4L;
        }
        if (i == this.E) {
            return 6L;
        }
        if (i == this.H) {
            return 7L;
        }
        if (i == this.I) {
            return 8L;
        }
        if (i == this.J) {
            return 9L;
        }
        return i == this.w ? 10L : 5L;
    }

    @Override // r99
    public final int d(int i) {
        cv1 cv1Var = this.R;
        if (cv1Var.e6.get(cv1Var.s4, 0) != 0 && i == this.y) {
            return 3;
        }
        if (i == this.s || i == this.w) {
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ((y57) (this.M ? this.N : this.O ? this.Q : cv1Var.M6).get(i - i2)).U;
        }
        if (i == this.x) {
            return 3;
        }
        if (i == this.E) {
            return 6;
        }
        if (i == this.I || i == this.H) {
            return 7;
        }
        return i == this.J ? 8 : 4;
    }

    @Override // o89, r99
    public final void f() {
        J(false);
    }

    @Override // o89, r99
    public final void g(int i) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item changed " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        if (!z || cv1Var.c1) {
            cv1Var.A0.setItemAnimator(null);
        } else {
            w99 itemAnimator = cv1Var.A0.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // o89, r99
    public final void i(int i) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item inserted " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (z) {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            yq1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // r99
    public final void j(int i, int i2) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item moved" + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (z) {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            yq1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // o89, r99
    public final void l(int i, int i2) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item range changed " + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (z) {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            yq1Var.setItemAnimator(null);
        }
        N();
        try {
            super.l(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // o89, r99
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        cv1 cv1Var = this.R;
        ArrayList arrayList = cv1Var.M6;
        if (g11.a) {
            yc4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (z) {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            yq1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            y57 y57Var = (y57) arrayList.get(i3 - i4);
            y57 y57Var2 = (y57) arrayList.get((i3 - this.K) - 1);
            if ((cv1Var.e != null && y57Var.Z0() == y57Var2.Z0()) || (cv1Var.f != null && y57Var.O3() == y57Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // o89, r99
    public final void q(int i, int i2) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item range removed" + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (z) {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            yq1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // o89, r99
    public final void s(int i) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item removed " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (z) {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            yq1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((y57) r8.get(0)).e1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (y57.B1(r5.k.peer_id) == y57.B1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.R1() == r5.R1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (y57.B1(r8) == y57.B1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (y57.B1(r5.k.peer_id) == y57.B1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.R1() == r5.R1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (y57.B1(r11) == y57.B1(r5.k.fwd_from.from_id)) goto L257;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0289  */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v18 */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        eq0 eq0Var;
        int i2;
        int i3;
        int i4;
        y57 y57Var;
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
        ArrayList arrayList2;
        int i8;
        int i9;
        boolean z8;
        t57 t57Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        ar1 ar1Var;
        u57 u57Var;
        pr1 pr1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z12;
        boolean z13;
        r rVar;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str3;
        boolean equals;
        boolean z14;
        long j2;
        long j3;
        int i11;
        int i12;
        int i13;
        String str4;
        boolean z15;
        int i14;
        TLRPC.ChatFull chatFull;
        View view = na9Var.a;
        cv1 cv1Var = this.R;
        ej6 ej6Var = cv1Var.v8;
        ArrayList arrayList3 = cv1Var.K4;
        HashMap hashMap = cv1Var.L4;
        if (i == this.x || i == this.y) {
            eq0 eq0Var2 = (eq0) view;
            if (cec.B(cv1Var.f)) {
                eq0Var = eq0Var2;
                eq0Var.b(false, 0L, sc6.M0(2131745986, null), null, null, null);
            } else {
                TLRPC.User user = cv1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = ej6Var.m() != 0 ? (TL_bots.BotInfo) ej6Var.f(cv1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && cec.v(cv1Var.f) && (userFull = cv1Var.s8) != null && userFull.bot_manager_id != 0 && cv1Var.f.bot_can_edit;
                    TLRPC.User user2 = cv1Var.f;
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
                    if (z16) {
                        i2 = ((e) cv1Var).currentAccount;
                        str = fg3.k(i2, cv1Var.s8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    eq0Var = eq0Var2;
                    eq0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    eq0Var = eq0Var2;
                    eq0Var.b(false, 0L, sc6.M0(2131743264, null), null, null, null);
                }
            }
            cv1Var.Mc(eq0Var);
            return;
        }
        if (i == this.J) {
            ((oo0) view).setDialogId(cv1Var.a());
            return;
        }
        if (i == this.E) {
            xdc xdcVar = (xdc) view;
            TLRPC.EncryptedChat encryptedChat = cv1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : cv1Var.a();
            xdcVar.b(a, cv1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((jb2) view).setProgressVisible(cv1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (cv1Var.getMessagesController().B1(cv1Var.a()) != null) {
                ((fl1) view).setCustomText(sc6.a0(null, null, 2131751751, sc6.N(cv1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (cv1Var.getMessagesController().B1(cv1Var.a()) != null) {
                ((fl1) view).setCustomText(sc6.a0(null, null, 2131751750, sc6.N(cv1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            fl1 fl1Var = (fl1) view;
            cv1Var.V5();
            fl1Var.setMessageObject(cv1Var.X3);
            int i15 = cv1Var.g4;
            if (i15 == 3) {
                fl1Var.setCustomText(sc6.M0(2131745614, null));
            } else if (i15 == 5) {
                fl1Var.setCustomText(sc6.M0(2131752644, null));
            } else if (i15 == 9) {
                fl1Var.setCustomText(sc6.M0(2131742516, null));
            }
            fl1Var.setAlpha(1.0f);
            fl1Var.setSpoilersSuppressed(cv1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            fl1 fl1Var2 = (fl1) view;
            cv1Var.W5();
            fl1Var2.setMessageObject(cv1Var.Y3);
            fl1Var2.setCustomText(sc6.M0(2131742517, null));
            fl1Var2.setAlpha(1.0f);
            fl1Var2.setSpoilersSuppressed(cv1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : cv1Var.M6;
        y57 y57Var2 = (y57) arrayList4.get(i - i16);
        if (!(view instanceof ec2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof fl1)) {
                if (view instanceof kf2) {
                    kf2 kf2Var = (kf2) view;
                    kf2Var.setText(sc6.M0(2131743485, null));
                    kf2Var.getTextView().setTranslationX(cv1Var.n7() / 2.0f);
                    if (cv1Var.V7 != 0) {
                        cv1Var.V7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((y57Var2 == null || !y57Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                y57 y57Var3 = (y57) arrayList5.get(i3 - this.K);
                if (y57Var3 == null || !y57Var3.l0) {
                    y57Var = y57Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    y57Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (y57) arrayList5.get(i17 - this.K);
                }
                z = y57Var == null || !(y57Var2 == null || y57Var.Y1() == y57Var2.Y1());
            } else {
                z = false;
            }
            fl1 fl1Var3 = (fl1) view;
            fl1Var3.f0 = cv1Var.R7();
            fl1Var3.j0 = cv1Var.e8();
            cv1Var.d8();
            cv1Var.m7();
            fl1Var3.k0 = cv1Var.n7();
            fl1Var3.g0 = fd2.c0(cv1Var.e);
            fl1Var3.h0 = fd2.p0(cv1Var.e);
            fl1Var3.i0 = cec.w(cv1Var.f);
            boolean z17 = fl1Var3.l0 != z;
            fl1Var3.l0 = z;
            fl1Var3.i0(y57Var2, z17);
            fl1Var3.setAlpha(1.0f);
            fl1Var3.setShowTopic(true);
            fl1Var3.setSpoilersSuppressed(cv1Var.A0.getScrollState() != 0);
            return;
        }
        ec2 ec2Var = (ec2) view;
        t57 u7 = cv1Var.u7(y57Var2);
        ec2Var.f6 = cv1Var.e != null || cec.D(cv1Var.f) || cec.B(cv1Var.f) || cv1Var.g4 == 7;
        ec2Var.E.a(false, false);
        ec2Var.g6 = cec.w(cv1Var.f);
        ec2Var.s6 = cv1Var.b8();
        int i19 = cv1Var.g4;
        ec2Var.h6 = i19 == 3;
        ec2Var.i6 = i19 == 3 && cv1Var.nb;
        TLRPC.User user3 = cv1Var.f;
        ec2Var.j6 = user3 != null && user3.bot;
        ec2Var.k6 = fd2.T(cv1Var.e) && cv1Var.e.megagroup;
        ec2Var.l6 = fd2.c0(cv1Var.e);
        ec2Var.m6 = fd2.p0(cv1Var.e);
        ec2Var.n6 = fd2.c0(cv1Var.e) && cv1Var.x4 && cv1Var.c() == 1;
        ec2Var.o6 = (cv1Var.s4 != 0 || (ec2Var.l6 && cv1Var.x4)) && !ec2Var.m6;
        int i20 = cv1Var.g4;
        if (i20 != 1 && i20 != 9 && fd2.T(cv1Var.e)) {
            TLRPC.Chat chat = cv1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                ec2Var.p6 = z2;
                if (cv1Var.g4 == 0) {
                    if (!cv1Var.X4.containsKey(Integer.valueOf(y57Var2.e1()))) {
                        if (u7 != null) {
                            ArrayList arrayList6 = u7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    ec2Var.q6 = z3;
                    i5 = cv1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = cv1Var.r8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    ec2Var.t6 = j;
                    if (i5 == 7 || cv1Var.d4 != 1) {
                        ec2Var.u6 = cec.B(cv1Var.f);
                    } else {
                        ec2Var.u6 = cec.A(y57.B0(y57Var2.k));
                    }
                    ec2Var.v6 = cv1Var.g4 == 2;
                    ec2Var.W6 = cv1Var.R7();
                    ec2Var.X6 = cv1Var.e8();
                    ec2Var.Y6 = cv1Var.d8();
                    ec2Var.Z6 = cv1Var.m7();
                    ec2Var.a7 = cv1Var.n7();
                    if (y57Var2.q4()) {
                        gl.L(ec2Var, new jc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (u7 != null) {
                        ArrayList arrayList7 = u7.e;
                        q57 d2 = u7.d(y57Var2);
                        int i22 = -100;
                        if (d2 == null) {
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (u7.i) {
                            i22 = arrayList7.indexOf(d2) + i + 1;
                            i6 = arrayList7.indexOf(d2) + (i - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                        } else {
                            if ((d2.l & 4) != 0) {
                                i14 = u7.n ? arrayList7.indexOf(d2) + (i - arrayList7.size()) : arrayList7.indexOf(d2) + i + 1;
                                z15 = false;
                                z6 = false;
                            } else {
                                z15 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((d2.l & 8) != 0) {
                                i22 = u7.n ? arrayList7.indexOf(d2) + i + 1 : arrayList7.indexOf(d2) + (i - arrayList7.size());
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            z5 = z4;
                            i6 = i22;
                            i22 = i14;
                        }
                        int i23 = i22;
                        z7 = z15;
                        i7 = i23;
                    } else {
                        i6 = i - 1;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                        i7 = i + 1;
                        z7 = false;
                    }
                    int d3 = d(i6);
                    d = d(i7);
                    d(i21);
                    if ((y57Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == na9Var.f) {
                        arrayList2 = arrayList;
                        y57 y57Var4 = (y57) arrayList2.get(i6 - this.K);
                        if (y57Var4.O3() != y57Var2.O3() || (Math.abs(y57Var4.k.date - y57Var2.k.date) > 300 && cv1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = y57Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!y57Var2.y3() && !y57Var4.y3()) {
                                    if (cv1Var.e != null) {
                                        long Z0 = y57Var4.Z0();
                                        z18 = Z0 == y57Var2.Z0();
                                        if (!z4 && z18 && Z0 < 0 && cv1Var.e.megagroup && cv1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (cec.D(cv1Var.f) || cec.B(cv1Var.f)) {
                                            if (!y57Var2.X3()) {
                                                if (!y57Var4.X3()) {
                                                }
                                            }
                                        } else if (cv1Var.g4 == 7) {
                                        }
                                        if (fg3.n(y57Var4.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (fg3.n(y57Var4.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                    }
                                } else if (y57Var2.y3() && y57Var4.y3() && Math.abs(y57Var4.k.fwd_from.date - y57Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = y57Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = y57Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (y57Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (fg3.n(y57Var4.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (fg3.n(y57Var4.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                            }
                        } else {
                            i8 = i13;
                        }
                    } else {
                        arrayList2 = arrayList;
                        i8 = i7;
                    }
                    i9 = i8 - this.K;
                    if (i9 >= 0 || i9 >= arrayList2.size()) {
                        z8 = true;
                    } else {
                        y57 y57Var5 = (y57) arrayList2.get(i8 - this.K);
                        if (y57Var5 != null && y57Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            y57Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (y57) arrayList2.get(i24 - this.K);
                        }
                        z8 = y57Var5 == null || y57Var5.Y1() != y57Var2.Y1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == na9Var.f) {
                        y57 y57Var6 = (y57) arrayList2.get(i8 - i26);
                        z7 = !(y57Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && y57Var6.O3() == y57Var2.O3() && (Math.abs(y57Var6.k.date - y57Var2.k.date) <= 300 || cv1Var.g4 == 9);
                        if (z7) {
                            if (y57Var2.y3() || y57Var6.y3()) {
                                t57Var = u7;
                                if (y57Var2.y3() && y57Var6.y3() && Math.abs(y57Var2.k.fwd_from.date - y57Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = y57Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = y57Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && y57Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (fg3.n(y57Var6.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (fg3.n(y57Var6.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (cv1Var.e != null) {
                                    long Z02 = y57Var6.Z0();
                                    equals = (Z02 != y57Var2.Z0() || y57Var2.y3() || y57Var6.y3()) ? false : true;
                                    if (!z6 && equals && Z02 < 0 && cv1Var.e.megagroup && cv1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && cv1Var.U7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = y57Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) cv1Var).currentAccount;
                                            z14 = false;
                                            j2 = y57.b2(i12, y57Var2.k, true, false);
                                            t57Var = u7;
                                        } else {
                                            z14 = false;
                                            t57Var = u7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = y57Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) cv1Var).currentAccount;
                                            j3 = y57.b2(i11, y57Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        t57Var = u7;
                                    }
                                    z7 = equals;
                                    if (fg3.n(y57Var6.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    t57Var = u7;
                                    if (cec.D(cv1Var.f) || cec.B(cv1Var.f)) {
                                        if (!y57Var2.X3() && !y57Var6.X3()) {
                                        }
                                        z7 = false;
                                        if (fg3.n(y57Var6.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (cv1Var.g4 == 7) {
                                        }
                                        if (fg3.n(y57Var6.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (fg3.n(y57Var6.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (fg3.n(y57Var6.k.guestchat_via_from) != fg3.n(y57Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (fd2.T(cv1Var.e) && cv1Var.e.megagroup && y57Var2.Z0() <= 0 && (messageFwdHeader = y57Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = y57Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            y57Var2.f6(false);
                            t57 t57Var2 = t57Var;
                            if (t57Var != null) {
                                ArrayList arrayList8 = t57Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((y57) arrayList8.get(i27)).f6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (cv1Var.ob) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (t57Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    ec2Var.setShowTopic(z11);
                                    ec2Var.z3(y57Var2, t57Var2, z9, z10, z8, z19);
                                    ec2Var.setSpoilersSuppressed(cv1Var.A0.getScrollState() != 0);
                                    ec2Var.setHighlighted(cv1Var.d8 == Integer.MAX_VALUE && y57Var2.e1() == cv1Var.d8);
                                    if (ec2Var.x6) {
                                        if (cv1Var.h8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            ec2Var.w3(true, cv1Var.k8, cv1Var.h8, cv1Var.f8 || currentTimeMillis - cv1Var.g8 < 200);
                                            if (cv1Var.f8) {
                                                cv1Var.g8 = currentTimeMillis;
                                            }
                                            cv1Var.f8 = false;
                                        } else {
                                            Integer num = cv1Var.i8;
                                            if (num != null) {
                                                ec2Var.u3(num.intValue());
                                            } else {
                                                byte[] bArr = cv1Var.j8;
                                                if (bArr != null) {
                                                    ec2Var.s3(bArr);
                                                }
                                            }
                                        }
                                        if (cv1Var.d8 != Integer.MAX_VALUE) {
                                            cv1Var.Dc();
                                        }
                                        indexOf = arrayList3.indexOf(y57Var2);
                                        if (indexOf != -1) {
                                            if (y57Var2.D == 5 && (rVar = cv1Var.q3) != null && rVar.getTextureView() != null) {
                                                jm1 jm1Var = cv1Var.I7;
                                                if (jm1Var != null) {
                                                    gl.r(jm1Var);
                                                    cv1Var.I7 = null;
                                                }
                                                ec2Var.getViewTreeObserver().addOnPreDrawListener(new jt1(this, ec2Var, (byte) 0));
                                            } else if ((y57Var2.M2() && !y57Var2.I2()) || ((u57Var = y57Var2.N1) != null && u57Var.h)) {
                                                if (!y57Var2.N1.h || (pr1Var = cv1Var.a0) == null || pr1Var.M0 == null) {
                                                    ec2Var.getViewTreeObserver().addOnPreDrawListener(new jt1(this, ec2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) cv1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) cv1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) cv1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        bs1 bs1Var = cv1Var.D1;
                                                        int currentHeight = measuredHeight + (bs1Var != null ? bs1Var.getCurrentHeight() : 0);
                                                        mr1 mr1Var = cv1Var.E1;
                                                        int currentHeight2 = currentHeight + (mr1Var != null ? mr1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) cv1Var).inPreviewMode;
                                                        i10 = (z12 ? gl.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + cv1Var.R9;
                                                    float height = cv1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    x77 x77Var = cv1Var.a0.M0;
                                                    Rect rect = x77Var.y0;
                                                    if (!x77Var.u0) {
                                                        x77Var.r = true;
                                                        x77Var.u0 = true;
                                                        o77 o77Var = x77Var.X;
                                                        if (o77Var != null) {
                                                            o77Var.invalidate();
                                                        }
                                                        ez1 ez1Var = x77Var.W;
                                                        if (ez1Var != null) {
                                                            ez1Var.invalidate();
                                                        }
                                                        if (x77Var.Q != null) {
                                                            x77Var.v0 = ec2Var;
                                                            ec2Var.setVisibility(4);
                                                            x77Var.w0 = f;
                                                            x77Var.x0 = height;
                                                            ec2 ec2Var2 = x77Var.Q;
                                                            ec2 ec2Var3 = x77Var.v0;
                                                            ec2Var2.f6 = ec2Var3.f6;
                                                            ec2Var2.o6 = ec2Var3.o6;
                                                            ec2Var2.h6 = ec2Var3.h6;
                                                            ec2Var2.j6 = ec2Var3.j6;
                                                            ec2Var2.l6 = ec2Var3.l6;
                                                            ec2Var2.n6 = ec2Var3.n6;
                                                            ec2Var2.z3(ec2Var.getMessageObject(), null, ec2Var.K2(), ec2Var.L2(), ec2Var.C2(), false);
                                                            lc2 transitionParams = x77Var.Q.getTransitionParams();
                                                            transitionParams.h = x77Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (x77Var.Q.getTransitionParams().E0.left == x77Var.Q.getBackgroundDrawableLeft() && rect2.top == x77Var.Q.getBackgroundDrawableTop() && rect2.bottom == x77Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(x77Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(x77Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (ec2Var.getMessageObject().O3()) {
                                                                    rect.left = -(x77Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = x77Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = x77Var.Q.Dc;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        x77Var.c(new i77(x77Var, b), false);
                                                        x77Var.F.invalidate();
                                                        ep7.f(x77Var.c).n(x77Var, ep7.w3);
                                                    }
                                                    cv1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            pr1 pr1Var2 = cv1Var.a0;
                                            Runnable runnable = pr1Var2.g0;
                                            if (runnable != null) {
                                                gl.r(runnable);
                                                z13 = true;
                                                pr1Var2.h0 = true;
                                                pr1Var2.g0.run();
                                                pr1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            cv1Var.a0.R0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(y57Var2.F0())) {
                                            hashMap.remove(y57Var2.F0());
                                            ar1Var = cv1Var.B0;
                                            if (ar1Var != null) {
                                                fa2 fa2Var = cv1Var.h1;
                                                ar1Var.O = na9Var;
                                                ar1Var.P = fa2Var;
                                                r15 = 0;
                                                ar1Var.N = false;
                                                if (ec2Var.Bb) {
                                                    ec2Var.Bb = r15;
                                                    ec2Var.setVisibility(r15);
                                                }
                                                cv1Var.Ub(ec2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (ec2Var.Bb) {
                                        }
                                        cv1Var.Ub(ec2Var);
                                    }
                                    if (cv1Var.g4 == 7 && cv1Var.J3 != null && (str2 = cv1Var.I3) != null) {
                                        ec2Var.v3(str2);
                                    }
                                    if (cv1Var.d8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(y57Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(y57Var2.F0());
                                        ar1Var = cv1Var.B0;
                                        if (ar1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (ec2Var.Bb) {
                                    }
                                    cv1Var.Ub(ec2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            ec2Var.setShowTopic(z11);
                            ec2Var.z3(y57Var2, t57Var2, z9, z10, z8, z19);
                            ec2Var.setSpoilersSuppressed(cv1Var.A0.getScrollState() != 0);
                            ec2Var.setHighlighted(cv1Var.d8 == Integer.MAX_VALUE && y57Var2.e1() == cv1Var.d8);
                            if (ec2Var.x6) {
                            }
                            if (cv1Var.g4 == 7) {
                                ec2Var.v3(str2);
                            }
                            if (cv1Var.d8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(y57Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (ec2Var.Bb) {
                            }
                            cv1Var.Ub(ec2Var);
                        }
                    }
                    t57Var = u7;
                    if (fd2.T(cv1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    y57Var2.f6(false);
                    t57 t57Var22 = t57Var;
                    if (t57Var != null) {
                    }
                    if (cv1Var.ob) {
                    }
                    z11 = true;
                    ec2Var.setShowTopic(z11);
                    ec2Var.z3(y57Var2, t57Var22, z9, z10, z8, z19);
                    ec2Var.setSpoilersSuppressed(cv1Var.A0.getScrollState() != 0);
                    ec2Var.setHighlighted(cv1Var.d8 == Integer.MAX_VALUE && y57Var2.e1() == cv1Var.d8);
                    if (ec2Var.x6) {
                    }
                    if (cv1Var.g4 == 7) {
                    }
                    if (cv1Var.d8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(y57Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (ec2Var.Bb) {
                    }
                    cv1Var.Ub(ec2Var);
                }
                z3 = false;
                ec2Var.q6 = z3;
                i5 = cv1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                ec2Var.t6 = j;
                if (i5 == 7) {
                }
                ec2Var.u6 = cec.B(cv1Var.f);
                ec2Var.v6 = cv1Var.g4 == 2;
                ec2Var.W6 = cv1Var.R7();
                ec2Var.X6 = cv1Var.e8();
                ec2Var.Y6 = cv1Var.d8();
                ec2Var.Z6 = cv1Var.m7();
                ec2Var.a7 = cv1Var.n7();
                if (y57Var2.q4()) {
                }
                int i212 = i + 2;
                if (u7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (y57Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                arrayList2 = arrayList;
                i8 = i7;
                i9 = i8 - this.K;
                if (i9 >= 0) {
                }
                z8 = true;
                int i262 = this.K;
                if (i == i262) {
                }
                if (d == na9Var.f) {
                }
                t57Var = u7;
                if (fd2.T(cv1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                y57Var2.f6(false);
                t57 t57Var222 = t57Var;
                if (t57Var != null) {
                }
                if (cv1Var.ob) {
                }
                z11 = true;
                ec2Var.setShowTopic(z11);
                ec2Var.z3(y57Var2, t57Var222, z9, z10, z8, z19);
                ec2Var.setSpoilersSuppressed(cv1Var.A0.getScrollState() != 0);
                ec2Var.setHighlighted(cv1Var.d8 == Integer.MAX_VALUE && y57Var2.e1() == cv1Var.d8);
                if (ec2Var.x6) {
                }
                if (cv1Var.g4 == 7) {
                }
                if (cv1Var.d8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(y57Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (ec2Var.Bb) {
                }
                cv1Var.Ub(ec2Var);
            }
        }
        z2 = false;
        ec2Var.p6 = z2;
        if (cv1Var.g4 == 0) {
        }
        z3 = false;
        ec2Var.q6 = z3;
        i5 = cv1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        ec2Var.t6 = j;
        if (i5 == 7) {
        }
        ec2Var.u6 = cec.B(cv1Var.f);
        ec2Var.v6 = cv1Var.g4 == 2;
        ec2Var.W6 = cv1Var.R7();
        ec2Var.X6 = cv1Var.e8();
        ec2Var.Y6 = cv1Var.d8();
        ec2Var.Z6 = cv1Var.m7();
        ec2Var.a7 = cv1Var.n7();
        if (y57Var2.q4()) {
        }
        int i2122 = i + 2;
        if (u7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (y57Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
        }
        arrayList2 = arrayList;
        i8 = i7;
        i9 = i8 - this.K;
        if (i9 >= 0) {
        }
        z8 = true;
        int i2622 = this.K;
        if (i == i2622) {
        }
        if (d == na9Var.f) {
        }
        t57Var = u7;
        if (fd2.T(cv1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        y57Var2.f6(false);
        t57 t57Var2222 = t57Var;
        if (t57Var != null) {
        }
        if (cv1Var.ob) {
        }
        z11 = true;
        ec2Var.setShowTopic(z11);
        ec2Var.z3(y57Var2, t57Var2222, z9, z10, z8, z19);
        ec2Var.setSpoilersSuppressed(cv1Var.A0.getScrollState() != 0);
        ec2Var.setHighlighted(cv1Var.d8 == Integer.MAX_VALUE && y57Var2.e1() == cv1Var.d8);
        if (ec2Var.x6) {
        }
        if (cv1Var.g4 == 7) {
        }
        if (cv1Var.d8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(y57Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (ec2Var.Bb) {
        }
        cv1Var.Ub(ec2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [eq0, ht1] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        it1 it1Var;
        int i4;
        View view2;
        int i5;
        cv1 cv1Var = this.R;
        if (i == 0) {
            i5 = ((e) cv1Var).currentAccount;
            ec2 ec2Var = new ec2(this.h, i5, true, cv1Var.ab, cv1Var.Ca);
            ec2Var.setResourcesProvider(cv1Var.Ca);
            mu1 mu1Var = cv1Var.ld;
            if (mu1Var == null) {
                mu1Var = new mu1(cv1Var);
                cv1Var.ld = mu1Var;
            }
            ec2Var.setDelegate(mu1Var);
            ec2Var.kc = cv1Var.Fc;
            view = ec2Var;
            if (cv1Var.h == null) {
                ec2Var.setAllowAssistant(true);
                view = ec2Var;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                ct1 ct1Var = new ct1(cv1Var.Ca, context, true);
                ct1Var.setInvalidateColors(true);
                ct1Var.setDelegate(new gt1(this));
                view = ct1Var;
            } else {
                if (i == 2) {
                    kf2 kf2Var = new kf2(context, cv1Var.Ca);
                    view2 = kf2Var;
                    if (!cv1Var.T7()) {
                        nrb.X(kf2Var.getTextView(), pqb.wf, cv1Var.Ca);
                        nrb.x(kf2Var.getBackgroundLayout(), kf2Var.getBackgroundLayout().getBackground(), pqb.xf, cv1Var.Ca, PorterDuff.Mode.MULTIPLY);
                        view2 = kf2Var;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) cv1Var).currentAccount;
                        ?? ht1Var = new ht1(this, context, i4, cv1Var.Ca);
                        ht1Var.setDelegate(new td1((Object) this, (byte) 11));
                        it1Var = ht1Var;
                    } else if (i == 4) {
                        view2 = new jb2(context, cv1Var.Ca);
                    } else if (i == 6) {
                        i3 = ((e) cv1Var).currentAccount;
                        view2 = new xdc(i3, cv1Var.Ca, context);
                    } else if (i == 7) {
                        view2 = new fl1(cv1Var.Ca, context, false);
                    } else if (i == 8) {
                        i2 = ((e) cv1Var).currentAccount;
                        it1Var = new it1(this, context, i2, cv1Var.Ca);
                    } else if (i == 10) {
                        mc2 mc2Var = new mc2(context, cv1Var.Ca);
                        mu1 mu1Var2 = cv1Var.ld;
                        if (mu1Var2 == null) {
                            mu1Var2 = new mu1(cv1Var);
                            cv1Var.ld = mu1Var2;
                        }
                        mc2Var.setDelegate(mu1Var2);
                        view2 = mc2Var;
                    } else {
                        view = null;
                    }
                    view = it1Var;
                }
                view = view2;
            }
        }
        return uv6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(na9 na9Var) {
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
        String V1;
        nd7 nd7Var;
        cv1 cv1Var = this.R;
        View view = na9Var.a;
        if ((view instanceof ec2) || (view instanceof fl1)) {
            cv1Var.P7();
        }
        boolean z8 = view instanceof ec2;
        boolean z9 = true;
        if (z8) {
            ec2 ec2Var = (ec2) view;
            y57 messageObject = ec2Var.getMessageObject();
            ec2Var.W6 = cv1Var.R7();
            ec2Var.X6 = cv1Var.e8();
            ec2Var.Y6 = cv1Var.d8();
            ec2Var.Z6 = cv1Var.m7();
            ec2Var.a7 = cv1Var.n7();
            ec2Var.J3(-1, true, false);
            y57 y57Var = cv1Var.V3;
            if (y57Var != null && y57Var.T(messageObject)) {
                ec2Var.J3(cv1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.G2() && (V1 = messageObject.V1()) != null && (nd7Var = (nd7) cv1Var.getMessagesController().C3.get(V1.replace("️", ""))) != null) {
                MediaController mediaController = cv1Var.getMediaController();
                k5 accountInstance = cv1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.c(new kg((Object) mediaController, (Object) nd7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.f6(false)) {
                ec2Var.z3(messageObject, ec2Var.getCurrentMessagesGroup(), ec2Var.K2(), ec2Var.L2(), ec2Var.C2(), ec2Var.G2());
            } else {
                t57 currentMessagesGroup = ec2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((y57) arrayList.get(i)).f6(false);
                    }
                }
            }
            aVar = ((e) cv1Var).actionBar;
            if (aVar.z() || cv1Var.b8()) {
                cv1Var.f8 = false;
                cv1Var.g8 = 0L;
                cv1Var.h8 = null;
                ArrayList arrayList2 = cv1Var.p4;
                ec2Var.m3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = y57.B0(messageObject.k) == cv1Var.l6 ? 0 : 1;
                if (cv1Var.o6[i2].indexOfKey(messageObject.e1()) >= 0) {
                    cv1Var.Fb(messageObject, ec2Var, i2, false);
                    z3 = true;
                } else {
                    ec2Var.setDrawSelectionBackground(false);
                    ec2Var.o3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                ec2Var.setDrawSelectionBackground(false);
                ec2Var.o3(false, false, false);
                ec2Var.m3(false, false);
                z5 = false;
                z4 = false;
            }
            ec2Var.n3(!z4, z4 && z5);
            if (cv1Var.g4 != 7 || cv1Var.J3 == null || (str = cv1Var.I3) == null) {
                sr1 sr1Var = cv1Var.g3;
                if (sr1Var != null && sr1Var.getVisibility() == 0) {
                    if (cv1Var.getMediaDataController().c1[y57.B0(messageObject.k) == cv1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.e1()) >= 0 && cv1Var.getMediaDataController().e1 != null) {
                        ec2Var.v3(cv1Var.getMediaDataController().e1);
                    }
                }
                ec2Var.v3(null);
            } else {
                ec2Var.v3(str);
            }
            z6 = ((e) cv1Var).inPreviewMode;
            if (!z6 || !ec2Var.x6) {
                if (cv1Var.d8 != Integer.MAX_VALUE) {
                    if (ec2Var.getMessageObject() == null || ec2Var.getMessageObject().e1() != cv1Var.d8) {
                        if (ec2Var.getCurrentMessagesGroup() != null) {
                            t57 currentMessagesGroup2 = ec2Var.getCurrentMessagesGroup();
                            int i3 = cv1Var.d8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                y57 y57Var2 = (y57) arrayList3.get(i4);
                                if (y57Var2 == null || y57Var2.e1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    ec2Var.setHighlighted(z7);
                    if (ec2Var.x6) {
                        if (cv1Var.h8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!ec2Var.w3(true, cv1Var.k8, cv1Var.h8, cv1Var.f8 || currentTimeMillis - cv1Var.g8 < 200) && cv1Var.e8) {
                                e31.b0(cv1Var).Q(R.raw.error, 36, sc6.M0(2131746154, null)).k(true);
                            }
                            cv1Var.e8 = false;
                            if (cv1Var.f8) {
                                cv1Var.g8 = currentTimeMillis;
                            }
                            cv1Var.f8 = false;
                        } else {
                            Integer num = cv1Var.i8;
                            if (num != null) {
                                ec2Var.u3(num.intValue());
                            } else {
                                byte[] bArr = cv1Var.j8;
                                if (bArr != null) {
                                    ec2Var.s3(bArr);
                                }
                            }
                        }
                    }
                    if (cv1Var.d8 != Integer.MAX_VALUE) {
                        cv1Var.Dc();
                    }
                }
                z7 = false;
                ec2Var.setHighlighted(z7);
                if (ec2Var.x6) {
                }
                if (cv1Var.d8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof fl1) {
            fl1 fl1Var = (fl1) view;
            fl1Var.f0 = cv1Var.R7();
            fl1Var.j0 = cv1Var.e8();
            cv1Var.d8();
            cv1Var.m7();
            fl1Var.k0 = cv1Var.n7();
        } else if (view instanceof kf2) {
            ((kf2) view).getTextView().setTranslationX(cv1Var.n7() / 2.0f);
        }
        int b = na9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        y57 y57Var3 = (y57) (this.M ? this.N : this.O ? this.Q : cv1Var.M6).get(b - i5);
        if (y57Var3 == null || (message = y57Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) cv1Var).inPreviewMode;
        if (!z && cv1Var.g4 == 0 && !y57.Q4(y57Var3.k) && !y57Var3.g4()) {
            int i6 = cv1Var.D6 - 1;
            cv1Var.D6 = i6;
            if (i6 <= 0) {
                cv1Var.D6 = 0;
                cv1Var.E6 = true;
                cv1Var.lc(false);
            } else {
                cv1Var.y1.c(2, i6, true);
            }
            cv1Var.getMessagesController().v3(fd2.T(cv1Var.e) ? cv1Var.e.id : 0L, y57Var3.e1(), cv1Var.l6);
            y57Var3.k.media_unread = false;
        }
        if (z8) {
            ec2 ec2Var2 = (ec2) view;
            z2 = ((e) cv1Var).inPreviewMode;
            if (z2) {
                ec2Var2.setHighlighted(true);
            } else {
                ec2Var2.r3();
            }
        }
    }
}
