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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qu1 extends ae9 {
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
    public final /* synthetic */ hw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public qu1(hw1 hw1Var, Context context) {
        this.R = hw1Var;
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
        TLRPC.User user = hw1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    public final void F(boolean z) {
        hw1 hw1Var = this.R;
        if (rjc.w(hw1Var.f)) {
            if (z) {
                hw1Var.vd = true;
            }
            if (this.J < 0 || I()) {
                return;
            }
            super.r(this.J);
            N();
        }
    }

    public final ArrayList G() {
        return this.M ? this.N : this.O ? this.Q : this.R.M6;
    }

    public final void H(ca7 ca7Var) {
        hw1 hw1Var = this.R;
        int childCount = hw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = hw1Var.A0.getChildAt(i);
            if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                if (td2Var.getMessageObject() == ca7Var) {
                    td2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        hw1 hw1Var = this.R;
        return rjc.x(hw1Var.f) && hw1Var.c() == 0 && !hw1Var.vd && hw1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        hw1 hw1Var = this.R;
        ArrayList arrayList = hw1Var.M6;
        if (o21.a) {
            lf4.b("notify data set changed fragmentOpened=" + hw1Var.g6);
        }
        if (z && hw1Var.g6) {
            if9 itemAnimator = hw1Var.A0.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            hw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            ca7 ca7Var = (ca7) arrayList.get(size);
            if (ca7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = ca7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = hw1Var.U6;
        if ((zArr[0] && (hw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) hw1Var).fragmentBeginToShow;
            hw1Var.Y4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        ca7 messageObject;
        if (o21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            gp9.s(z ? " with thanos effect" : "", sb);
        }
        hw1 hw1Var = this.R;
        z2 = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (z2) {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            fs1Var.setItemAnimator(null);
        }
        if (z && hw1Var.B0 != null) {
            if9 itemAnimator2 = hw1Var.A0.getItemAnimator();
            hs1 hs1Var2 = hw1Var.B0;
            if (itemAnimator2 == hs1Var2) {
                zf9 L = hw1Var.A0.L(i);
                if (L == null) {
                    hs1Var2.getClass();
                } else {
                    hs1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof td2) && (messageObject = ((td2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.r(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        hw1 hw1Var = this.R;
        ArrayList arrayList = hw1Var.M6;
        if (hw1Var.C0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!hw1Var.R4 && hw1Var.c8 != null) {
            int childCount = hw1Var.A0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = hw1Var.A0.getChildAt(i4);
                if (childAt instanceof td2) {
                    ca7 messageObject = ((td2) childAt).getMessageObject();
                    ca7 ca7Var = hw1Var.c8;
                    if (messageObject == ca7Var) {
                        if (arrayList.indexOf(ca7Var) >= 0) {
                            i2 = arrayList.indexOf(hw1Var.c8) + this.K;
                            i3 = hw1Var.i7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            hw1Var.C0.g1(i2, i3);
        }
    }

    public final td2 M(ca7 ca7Var, boolean z, boolean z2) {
        hw1 hw1Var = this.R;
        if (z) {
            int childCount = hw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = hw1Var.A0.getChildAt(i);
                if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    if (td2Var.getMessageObject() == ca7Var && TextUtils.equals(td2Var.B5, td2Var.S5.k.post_author)) {
                        td2Var.A3(ca7Var, td2Var.getCurrentMessagesGroup(), td2Var.M2(), td2Var.N2(), td2Var.D2(), td2Var.H2());
                        return td2Var;
                    }
                }
                i++;
                ca7Var = ca7Var;
            }
        }
        ca7 ca7Var2 = ca7Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : hw1Var.M6).indexOf(ca7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = hw1.Sd;
        hw1.Sd = i2 + 1;
        ca7Var2.m1 = i2;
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
        hw1 hw1Var = this.R;
        boolean[] zArr = hw1Var.U6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : hw1Var.M6;
        if (hw1Var.g4 == 3 && hw1Var.sb) {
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
            TLRPC.User user4 = hw1Var.f;
            if (user4 != null && !rjc.v(user4) && !rjc.B(hw1Var.f)) {
                TLRPC.PeerSettings B13 = hw1Var.getMessagesController().B1(hw1Var.f.id);
                int i4 = mjc.Q;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !li7.K2(hw1Var.f) && hw1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (rjc.B(hw1Var.f) || ((user = hw1Var.f) != null && user.bot && !li7.K2(user) && hw1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = hw1Var.W6;
            if (((!zArr2[0] || (hw1Var.d7 != 0 && !zArr2[1])) && !hw1Var.X6) || hw1Var.Fb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = hw1Var.f;
                if (user2 != null && !rjc.v(user2) && !rjc.B(hw1Var.f)) {
                    B1 = hw1Var.getMessagesController().B1(hw1Var.f.id);
                    int i9 = mjc.Q;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !li7.K2(hw1Var.f) && hw1Var.g4 == 0 && zArr[0])) {
                        B12 = hw1Var.getMessagesController().B1(hw1Var.f.id);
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
                                i = hw1Var.g4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !z89.g(hw1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (hw1Var.d7 == 0 || zArr[1])) && (am.R1() || hw1Var.v4 || hw1Var.f != null) : !this.P) {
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
                        i = hw1Var.g4;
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
                if ((!rjc.B(hw1Var.f) || ((user3 = hw1Var.f) != null && user3.bot && !li7.K2(user3) && hw1Var.g4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = hw1Var.g4;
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
        user2 = hw1Var.f;
        if (user2 != null) {
            B1 = hw1Var.getMessagesController().B1(hw1Var.f.id);
            int i92 = mjc.Q;
            if (B1 != null) {
                B12 = hw1Var.getMessagesController().B1(hw1Var.f.id);
                i2 = B12.name_change_date;
                if (i2 != 0) {
                }
                if (B12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = hw1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!rjc.B(hw1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = hw1Var.g4;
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

    @Override // df9
    public final int b() {
        this.y = -5;
        hw1 hw1Var = this.R;
        vn6 vn6Var = hw1Var.w8;
        if (hw1Var.e6.get(hw1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = hw1Var.f;
        if (user == null || !user.bot || hw1Var.g4 != 0 || ((vn6Var.m() <= 0 || (((TL_bots.BotInfo) vn6Var.f(hw1Var.f.id)).description == null && ((TL_bots.BotInfo) vn6Var.f(hw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) vn6Var.f(hw1Var.f.id)).description_document == null)) && !rjc.B(hw1Var.f) && !rjc.w(hw1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // df9
    public final long c(int i) {
        hw1 hw1Var = this.R;
        if (hw1Var.e6.get(hw1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : hw1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((ca7) arrayList.get(i - r1)).m1;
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

    @Override // df9
    public final int d(int i) {
        hw1 hw1Var = this.R;
        if (hw1Var.e6.get(hw1Var.s4, 0) != 0 && i == this.y) {
            return 3;
        }
        if (i == this.s || i == this.w) {
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ((ca7) (this.M ? this.N : this.O ? this.Q : hw1Var.M6).get(i - i2)).U;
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

    @Override // ae9, df9
    public final void f() {
        J(false);
    }

    @Override // ae9, df9
    public final void g(int i) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item changed " + i);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        if (!z || hw1Var.c1) {
            hw1Var.A0.setItemAnimator(null);
        } else {
            if9 itemAnimator = hw1Var.A0.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // ae9, df9
    public final void i(int i) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item inserted " + i);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (z) {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            fs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // df9
    public final void j(int i, int i2) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item moved" + i + ":" + i2);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (z) {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            fs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // ae9, df9
    public final void m(int i, int i2) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item range changed " + i + ":" + i2);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (z) {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            fs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // ae9, df9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        hw1 hw1Var = this.R;
        ArrayList arrayList = hw1Var.M6;
        if (o21.a) {
            lf4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (z) {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            fs1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            ca7 ca7Var = (ca7) arrayList.get(i3 - i4);
            ca7 ca7Var2 = (ca7) arrayList.get((i3 - this.K) - 1);
            if ((hw1Var.e != null && ca7Var.a1() == ca7Var2.a1()) || (hw1Var.f != null && ca7Var.P3() == ca7Var2.P3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // ae9, df9
    public final void q(int i, int i2) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item range removed" + i + ":" + i2);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (z) {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            fs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // ae9, df9
    public final void r(int i) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item removed " + i);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (z) {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            fs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.r(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((ca7) r8.get(0)).f1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (ca7.C1(r5.k.peer_id) == ca7.C1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.S1() == r5.S1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (ca7.C1(r8) == ca7.C1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (ca7.C1(r5.k.peer_id) == ca7.C1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.S1() == r5.S1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (ca7.C1(r11) == ca7.C1(r5.k.fwd_from.from_id)) goto L257;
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        nr0 nr0Var;
        int i2;
        int i3;
        int i4;
        ca7 ca7Var;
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
        x97 x97Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        hs1 hs1Var;
        y97 y97Var;
        ws1 ws1Var;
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
        View view = zf9Var.a;
        hw1 hw1Var = this.R;
        vn6 vn6Var = hw1Var.w8;
        ArrayList arrayList3 = hw1Var.K4;
        HashMap hashMap = hw1Var.L4;
        if (i == this.x || i == this.y) {
            nr0 nr0Var2 = (nr0) view;
            if (rjc.B(hw1Var.f)) {
                nr0Var = nr0Var2;
                nr0Var.b(false, 0L, jh6.M0(2131745923, null), null, null, null);
            } else {
                TLRPC.User user = hw1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = vn6Var.m() != 0 ? (TL_bots.BotInfo) vn6Var.f(hw1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && rjc.v(hw1Var.f) && (userFull = hw1Var.t8) != null && userFull.bot_manager_id != 0 && hw1Var.f.bot_can_edit;
                    TLRPC.User user2 = hw1Var.f;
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
                        i2 = ((e) hw1Var).currentAccount;
                        str = fi3.k(i2, hw1Var.t8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    nr0Var = nr0Var2;
                    nr0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    nr0Var = nr0Var2;
                    nr0Var.b(false, 0L, jh6.M0(2131743191, null), null, null, null);
                }
            }
            hw1Var.Pc(nr0Var);
            return;
        }
        if (i == this.J) {
            ((xp0) view).setDialogId(hw1Var.a());
            return;
        }
        if (i == this.E) {
            mjc mjcVar = (mjc) view;
            TLRPC.EncryptedChat encryptedChat = hw1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : hw1Var.a();
            mjcVar.b(a, hw1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((yc2) view).setProgressVisible(hw1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (hw1Var.getMessagesController().B1(hw1Var.a()) != null) {
                ((mm1) view).setCustomText(jh6.a0(null, null, 2131751753, jh6.N(hw1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (hw1Var.getMessagesController().B1(hw1Var.a()) != null) {
                ((mm1) view).setCustomText(jh6.a0(null, null, 2131751752, jh6.N(hw1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            mm1 mm1Var = (mm1) view;
            hw1Var.X5();
            mm1Var.setMessageObject(hw1Var.X3);
            int i15 = hw1Var.g4;
            if (i15 == 3) {
                mm1Var.setCustomText(jh6.M0(2131745550, null));
            } else if (i15 == 5) {
                mm1Var.setCustomText(jh6.M0(2131752646, null));
            } else if (i15 == 9) {
                mm1Var.setCustomText(jh6.M0(2131742370, null));
            }
            mm1Var.setAlpha(1.0f);
            mm1Var.setSpoilersSuppressed(hw1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            mm1 mm1Var2 = (mm1) view;
            hw1Var.Y5();
            mm1Var2.setMessageObject(hw1Var.Y3);
            mm1Var2.setCustomText(jh6.M0(2131742371, null));
            mm1Var2.setAlpha(1.0f);
            mm1Var2.setSpoilersSuppressed(hw1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : hw1Var.M6;
        ca7 ca7Var2 = (ca7) arrayList4.get(i - i16);
        if (!(view instanceof td2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof mm1)) {
                if (view instanceof zg2) {
                    zg2 zg2Var = (zg2) view;
                    zg2Var.setText(jh6.M0(2131743412, null));
                    zg2Var.getTextView().setTranslationX(hw1Var.o7() / 2.0f);
                    if (hw1Var.W7 != 0) {
                        hw1Var.W7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((ca7Var2 == null || !ca7Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                ca7 ca7Var3 = (ca7) arrayList5.get(i3 - this.K);
                if (ca7Var3 == null || !ca7Var3.l0) {
                    ca7Var = ca7Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    ca7Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (ca7) arrayList5.get(i17 - this.K);
                }
                z = ca7Var == null || !(ca7Var2 == null || ca7Var.Z1() == ca7Var2.Z1());
            } else {
                z = false;
            }
            mm1 mm1Var3 = (mm1) view;
            mm1Var3.e0 = hw1Var.S7();
            mm1Var3.i0 = hw1Var.f8();
            hw1Var.e8();
            hw1Var.n7();
            mm1Var3.j0 = hw1Var.o7();
            mm1Var3.f0 = ve2.c0(hw1Var.e);
            mm1Var3.g0 = ve2.p0(hw1Var.e);
            mm1Var3.h0 = rjc.w(hw1Var.f);
            boolean z17 = mm1Var3.k0 != z;
            mm1Var3.k0 = z;
            mm1Var3.h0(ca7Var2, z17);
            mm1Var3.setAlpha(1.0f);
            mm1Var3.setShowTopic(true);
            mm1Var3.setSpoilersSuppressed(hw1Var.A0.getScrollState() != 0);
            return;
        }
        td2 td2Var = (td2) view;
        x97 v7 = hw1Var.v7(ca7Var2);
        td2Var.h6 = hw1Var.e != null || rjc.D(hw1Var.f) || rjc.B(hw1Var.f) || hw1Var.g4 == 7;
        td2Var.y.a(false, false);
        td2Var.i6 = rjc.w(hw1Var.f);
        td2Var.u6 = hw1Var.c8();
        int i19 = hw1Var.g4;
        td2Var.j6 = i19 == 3;
        td2Var.k6 = i19 == 3 && hw1Var.sb;
        TLRPC.User user3 = hw1Var.f;
        td2Var.l6 = user3 != null && user3.bot;
        td2Var.m6 = ve2.T(hw1Var.e) && hw1Var.e.megagroup;
        td2Var.n6 = ve2.c0(hw1Var.e);
        td2Var.o6 = ve2.p0(hw1Var.e);
        td2Var.p6 = ve2.c0(hw1Var.e) && hw1Var.x4 && hw1Var.c() == 1;
        td2Var.q6 = (hw1Var.s4 != 0 || (td2Var.n6 && hw1Var.x4)) && !td2Var.o6;
        int i20 = hw1Var.g4;
        if (i20 != 1 && i20 != 9 && ve2.T(hw1Var.e)) {
            TLRPC.Chat chat = hw1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                td2Var.r6 = z2;
                if (hw1Var.g4 == 0) {
                    if (!hw1Var.X4.containsKey(Integer.valueOf(ca7Var2.f1()))) {
                        if (v7 != null) {
                            ArrayList arrayList6 = v7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    td2Var.s6 = z3;
                    i5 = hw1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = hw1Var.s8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    td2Var.v6 = j;
                    if (i5 == 7 || hw1Var.d4 != 1) {
                        td2Var.w6 = rjc.B(hw1Var.f);
                    } else {
                        td2Var.w6 = rjc.A(ca7.B0(ca7Var2.k));
                    }
                    td2Var.x6 = hw1Var.g4 == 2;
                    td2Var.Y6 = hw1Var.S7();
                    td2Var.Z6 = hw1Var.f8();
                    td2Var.a7 = hw1Var.e8();
                    td2Var.b7 = hw1Var.n7();
                    td2Var.c7 = hw1Var.o7();
                    if (ca7Var2.r4()) {
                        am.L(td2Var, new uc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (v7 != null) {
                        ArrayList arrayList7 = v7.e;
                        u97 d2 = v7.d(ca7Var2);
                        int i22 = -100;
                        if (d2 == null) {
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (v7.i) {
                            i22 = arrayList7.indexOf(d2) + i + 1;
                            i6 = arrayList7.indexOf(d2) + (i - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                        } else {
                            if ((d2.l & 4) != 0) {
                                i14 = v7.n ? arrayList7.indexOf(d2) + (i - arrayList7.size()) : arrayList7.indexOf(d2) + i + 1;
                                z15 = false;
                                z6 = false;
                            } else {
                                z15 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((d2.l & 8) != 0) {
                                i22 = v7.n ? arrayList7.indexOf(d2) + i + 1 : arrayList7.indexOf(d2) + (i - arrayList7.size());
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
                    if ((ca7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == zf9Var.f) {
                        arrayList2 = arrayList;
                        ca7 ca7Var4 = (ca7) arrayList2.get(i6 - this.K);
                        if (ca7Var4.P3() != ca7Var2.P3() || (Math.abs(ca7Var4.k.date - ca7Var2.k.date) > 300 && hw1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = ca7Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!ca7Var2.z3() && !ca7Var4.z3()) {
                                    if (hw1Var.e != null) {
                                        long a1 = ca7Var4.a1();
                                        z18 = a1 == ca7Var2.a1();
                                        if (!z4 && z18 && a1 < 0 && hw1Var.e.megagroup && hw1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (rjc.D(hw1Var.f) || rjc.B(hw1Var.f)) {
                                            if (!ca7Var2.Y3()) {
                                                if (!ca7Var4.Y3()) {
                                                }
                                            }
                                        } else if (hw1Var.g4 == 7) {
                                        }
                                        if (fi3.n(ca7Var4.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (fi3.n(ca7Var4.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                    }
                                } else if (ca7Var2.z3() && ca7Var4.z3() && Math.abs(ca7Var4.k.fwd_from.date - ca7Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = ca7Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = ca7Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (ca7Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (fi3.n(ca7Var4.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (fi3.n(ca7Var4.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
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
                        ca7 ca7Var5 = (ca7) arrayList2.get(i8 - this.K);
                        if (ca7Var5 != null && ca7Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            ca7Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (ca7) arrayList2.get(i24 - this.K);
                        }
                        z8 = ca7Var5 == null || ca7Var5.Z1() != ca7Var2.Z1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == zf9Var.f) {
                        ca7 ca7Var6 = (ca7) arrayList2.get(i8 - i26);
                        z7 = !(ca7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && ca7Var6.P3() == ca7Var2.P3() && (Math.abs(ca7Var6.k.date - ca7Var2.k.date) <= 300 || hw1Var.g4 == 9);
                        if (z7) {
                            if (ca7Var2.z3() || ca7Var6.z3()) {
                                x97Var = v7;
                                if (ca7Var2.z3() && ca7Var6.z3() && Math.abs(ca7Var2.k.fwd_from.date - ca7Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = ca7Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = ca7Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && ca7Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (fi3.n(ca7Var6.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (fi3.n(ca7Var6.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (hw1Var.e != null) {
                                    long a12 = ca7Var6.a1();
                                    equals = (a12 != ca7Var2.a1() || ca7Var2.z3() || ca7Var6.z3()) ? false : true;
                                    if (!z6 && equals && a12 < 0 && hw1Var.e.megagroup && hw1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && hw1Var.V7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = ca7Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) hw1Var).currentAccount;
                                            z14 = false;
                                            j2 = ca7.c2(i12, ca7Var2.k, true, false);
                                            x97Var = v7;
                                        } else {
                                            z14 = false;
                                            x97Var = v7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = ca7Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) hw1Var).currentAccount;
                                            j3 = ca7.c2(i11, ca7Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        x97Var = v7;
                                    }
                                    z7 = equals;
                                    if (fi3.n(ca7Var6.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    x97Var = v7;
                                    if (rjc.D(hw1Var.f) || rjc.B(hw1Var.f)) {
                                        if (!ca7Var2.Y3() && !ca7Var6.Y3()) {
                                        }
                                        z7 = false;
                                        if (fi3.n(ca7Var6.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (hw1Var.g4 == 7) {
                                        }
                                        if (fi3.n(ca7Var6.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (fi3.n(ca7Var6.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (fi3.n(ca7Var6.k.guestchat_via_from) != fi3.n(ca7Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (ve2.T(hw1Var.e) && hw1Var.e.megagroup && ca7Var2.a1() <= 0 && (messageFwdHeader = ca7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = ca7Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            ca7Var2.i6(false);
                            x97 x97Var2 = x97Var;
                            if (x97Var != null) {
                                ArrayList arrayList8 = x97Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((ca7) arrayList8.get(i27)).i6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (hw1Var.tb) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (x97Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    td2Var.setShowTopic(z11);
                                    td2Var.A3(ca7Var2, x97Var2, z9, z10, z8, z19);
                                    td2Var.setSpoilersSuppressed(hw1Var.A0.getScrollState() != 0);
                                    td2Var.setHighlighted(hw1Var.e8 == Integer.MAX_VALUE && ca7Var2.f1() == hw1Var.e8);
                                    if (td2Var.z6) {
                                        if (hw1Var.i8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            td2Var.x3(true, hw1Var.l8, hw1Var.i8, hw1Var.g8 || currentTimeMillis - hw1Var.h8 < 200);
                                            if (hw1Var.g8) {
                                                hw1Var.h8 = currentTimeMillis;
                                            }
                                            hw1Var.g8 = false;
                                        } else {
                                            Integer num = hw1Var.j8;
                                            if (num != null) {
                                                td2Var.v3(num.intValue());
                                            } else {
                                                byte[] bArr = hw1Var.k8;
                                                if (bArr != null) {
                                                    td2Var.t3(bArr);
                                                }
                                            }
                                        }
                                        if (hw1Var.e8 != Integer.MAX_VALUE) {
                                            hw1Var.Gc();
                                        }
                                        indexOf = arrayList3.indexOf(ca7Var2);
                                        if (indexOf != -1) {
                                            if (ca7Var2.D == 5 && (rVar = hw1Var.q3) != null && rVar.getTextureView() != null) {
                                                pn1 pn1Var = hw1Var.I7;
                                                if (pn1Var != null) {
                                                    am.r(pn1Var);
                                                    hw1Var.I7 = null;
                                                }
                                                td2Var.getViewTreeObserver().addOnPreDrawListener(new ou1(this, td2Var, (byte) 0));
                                            } else if ((ca7Var2.N2() && !ca7Var2.J2()) || ((y97Var = ca7Var2.N1) != null && y97Var.h)) {
                                                if (!ca7Var2.N1.h || (ws1Var = hw1Var.a0) == null || ws1Var.M0 == null) {
                                                    td2Var.getViewTreeObserver().addOnPreDrawListener(new ou1(this, td2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) hw1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) hw1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) hw1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        ht1 ht1Var = hw1Var.D1;
                                                        int currentHeight = measuredHeight + (ht1Var != null ? ht1Var.getCurrentHeight() : 0);
                                                        ts1 ts1Var = hw1Var.E1;
                                                        int currentHeight2 = currentHeight + (ts1Var != null ? ts1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) hw1Var).inPreviewMode;
                                                        i10 = (z12 ? am.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + hw1Var.S9;
                                                    float height = hw1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    dc7 dc7Var = hw1Var.a0.M0;
                                                    Rect rect = dc7Var.y0;
                                                    if (!dc7Var.u0) {
                                                        dc7Var.r = true;
                                                        dc7Var.u0 = true;
                                                        ub7 ub7Var = dc7Var.X;
                                                        if (ub7Var != null) {
                                                            ub7Var.invalidate();
                                                        }
                                                        i02 i02Var = dc7Var.W;
                                                        if (i02Var != null) {
                                                            i02Var.invalidate();
                                                        }
                                                        if (dc7Var.Q != null) {
                                                            dc7Var.v0 = td2Var;
                                                            td2Var.setVisibility(4);
                                                            dc7Var.w0 = f;
                                                            dc7Var.x0 = height;
                                                            td2 td2Var2 = dc7Var.Q;
                                                            td2 td2Var3 = dc7Var.v0;
                                                            td2Var2.h6 = td2Var3.h6;
                                                            td2Var2.q6 = td2Var3.q6;
                                                            td2Var2.j6 = td2Var3.j6;
                                                            td2Var2.l6 = td2Var3.l6;
                                                            td2Var2.n6 = td2Var3.n6;
                                                            td2Var2.p6 = td2Var3.p6;
                                                            td2Var2.A3(td2Var.getMessageObject(), null, td2Var.M2(), td2Var.N2(), td2Var.D2(), false);
                                                            ae2 transitionParams = dc7Var.Q.getTransitionParams();
                                                            transitionParams.h = dc7Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (dc7Var.Q.getTransitionParams().E0.left == dc7Var.Q.getBackgroundDrawableLeft() && rect2.top == dc7Var.Q.getBackgroundDrawableTop() && rect2.bottom == dc7Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(dc7Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(dc7Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (td2Var.getMessageObject().P3()) {
                                                                    rect.left = -(dc7Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = dc7Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = dc7Var.Q.Hc;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        dc7Var.c(new ob7(dc7Var, b), false);
                                                        dc7Var.F.invalidate();
                                                        ru7.f(dc7Var.c).n(dc7Var, ru7.x3);
                                                    }
                                                    hw1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            ws1 ws1Var2 = hw1Var.a0;
                                            Runnable runnable = ws1Var2.g0;
                                            if (runnable != null) {
                                                am.r(runnable);
                                                z13 = true;
                                                ws1Var2.h0 = true;
                                                ws1Var2.g0.run();
                                                ws1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            hw1Var.a0.Q0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(ca7Var2.F0())) {
                                            hashMap.remove(ca7Var2.F0());
                                            hs1Var = hw1Var.B0;
                                            if (hs1Var != null) {
                                                vb2 vb2Var = hw1Var.h1;
                                                hs1Var.O = zf9Var;
                                                hs1Var.P = vb2Var;
                                                r15 = 0;
                                                hs1Var.N = false;
                                                if (td2Var.Db) {
                                                    td2Var.Db = r15;
                                                    td2Var.setVisibility(r15);
                                                }
                                                hw1Var.Xb(td2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (td2Var.Db) {
                                        }
                                        hw1Var.Xb(td2Var);
                                    }
                                    if (hw1Var.g4 == 7 && hw1Var.J3 != null && (str2 = hw1Var.I3) != null) {
                                        td2Var.w3(str2);
                                    }
                                    if (hw1Var.e8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(ca7Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(ca7Var2.F0());
                                        hs1Var = hw1Var.B0;
                                        if (hs1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (td2Var.Db) {
                                    }
                                    hw1Var.Xb(td2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            td2Var.setShowTopic(z11);
                            td2Var.A3(ca7Var2, x97Var2, z9, z10, z8, z19);
                            td2Var.setSpoilersSuppressed(hw1Var.A0.getScrollState() != 0);
                            td2Var.setHighlighted(hw1Var.e8 == Integer.MAX_VALUE && ca7Var2.f1() == hw1Var.e8);
                            if (td2Var.z6) {
                            }
                            if (hw1Var.g4 == 7) {
                                td2Var.w3(str2);
                            }
                            if (hw1Var.e8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(ca7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (td2Var.Db) {
                            }
                            hw1Var.Xb(td2Var);
                        }
                    }
                    x97Var = v7;
                    if (ve2.T(hw1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    ca7Var2.i6(false);
                    x97 x97Var22 = x97Var;
                    if (x97Var != null) {
                    }
                    if (hw1Var.tb) {
                    }
                    z11 = true;
                    td2Var.setShowTopic(z11);
                    td2Var.A3(ca7Var2, x97Var22, z9, z10, z8, z19);
                    td2Var.setSpoilersSuppressed(hw1Var.A0.getScrollState() != 0);
                    td2Var.setHighlighted(hw1Var.e8 == Integer.MAX_VALUE && ca7Var2.f1() == hw1Var.e8);
                    if (td2Var.z6) {
                    }
                    if (hw1Var.g4 == 7) {
                    }
                    if (hw1Var.e8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(ca7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (td2Var.Db) {
                    }
                    hw1Var.Xb(td2Var);
                }
                z3 = false;
                td2Var.s6 = z3;
                i5 = hw1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                td2Var.v6 = j;
                if (i5 == 7) {
                }
                td2Var.w6 = rjc.B(hw1Var.f);
                td2Var.x6 = hw1Var.g4 == 2;
                td2Var.Y6 = hw1Var.S7();
                td2Var.Z6 = hw1Var.f8();
                td2Var.a7 = hw1Var.e8();
                td2Var.b7 = hw1Var.n7();
                td2Var.c7 = hw1Var.o7();
                if (ca7Var2.r4()) {
                }
                int i212 = i + 2;
                if (v7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (ca7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == zf9Var.f) {
                }
                x97Var = v7;
                if (ve2.T(hw1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                ca7Var2.i6(false);
                x97 x97Var222 = x97Var;
                if (x97Var != null) {
                }
                if (hw1Var.tb) {
                }
                z11 = true;
                td2Var.setShowTopic(z11);
                td2Var.A3(ca7Var2, x97Var222, z9, z10, z8, z19);
                td2Var.setSpoilersSuppressed(hw1Var.A0.getScrollState() != 0);
                td2Var.setHighlighted(hw1Var.e8 == Integer.MAX_VALUE && ca7Var2.f1() == hw1Var.e8);
                if (td2Var.z6) {
                }
                if (hw1Var.g4 == 7) {
                }
                if (hw1Var.e8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(ca7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (td2Var.Db) {
                }
                hw1Var.Xb(td2Var);
            }
        }
        z2 = false;
        td2Var.r6 = z2;
        if (hw1Var.g4 == 0) {
        }
        z3 = false;
        td2Var.s6 = z3;
        i5 = hw1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        td2Var.v6 = j;
        if (i5 == 7) {
        }
        td2Var.w6 = rjc.B(hw1Var.f);
        td2Var.x6 = hw1Var.g4 == 2;
        td2Var.Y6 = hw1Var.S7();
        td2Var.Z6 = hw1Var.f8();
        td2Var.a7 = hw1Var.e8();
        td2Var.b7 = hw1Var.n7();
        td2Var.c7 = hw1Var.o7();
        if (ca7Var2.r4()) {
        }
        int i2122 = i + 2;
        if (v7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (ca7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == zf9Var.f) {
        }
        x97Var = v7;
        if (ve2.T(hw1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        ca7Var2.i6(false);
        x97 x97Var2222 = x97Var;
        if (x97Var != null) {
        }
        if (hw1Var.tb) {
        }
        z11 = true;
        td2Var.setShowTopic(z11);
        td2Var.A3(ca7Var2, x97Var2222, z9, z10, z8, z19);
        td2Var.setSpoilersSuppressed(hw1Var.A0.getScrollState() != 0);
        td2Var.setHighlighted(hw1Var.e8 == Integer.MAX_VALUE && ca7Var2.f1() == hw1Var.e8);
        if (td2Var.z6) {
        }
        if (hw1Var.g4 == 7) {
        }
        if (hw1Var.e8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(ca7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (td2Var.Db) {
        }
        hw1Var.Xb(td2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [mu1, nr0] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        nu1 nu1Var;
        int i4;
        View view2;
        int i5;
        hw1 hw1Var = this.R;
        if (i == 0) {
            i5 = ((e) hw1Var).currentAccount;
            td2 td2Var = new td2(this.h, i5, true, hw1Var.fb, hw1Var.Ha);
            td2Var.setResourcesProvider(hw1Var.Ha);
            rv1 rv1Var = hw1Var.xd;
            if (rv1Var == null) {
                rv1Var = new rv1(hw1Var);
                hw1Var.xd = rv1Var;
            }
            td2Var.setDelegate(rv1Var);
            td2Var.lc = hw1Var.Rc;
            view = td2Var;
            if (hw1Var.h == null) {
                td2Var.setAllowAssistant(true);
                view = td2Var;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                hu1 hu1Var = new hu1(hw1Var.Ha, context, true);
                hu1Var.setInvalidateColors(true);
                hu1Var.setDelegate(new lu1(this));
                view = hu1Var;
            } else {
                if (i == 2) {
                    zg2 zg2Var = new zg2(context, hw1Var.Ha);
                    view2 = zg2Var;
                    if (!hw1Var.U7()) {
                        hxb.X(zg2Var.getTextView(), jwb.wf, hw1Var.Ha);
                        hxb.x(zg2Var.getBackgroundLayout(), zg2Var.getBackgroundLayout().getBackground(), jwb.xf, hw1Var.Ha, PorterDuff.Mode.MULTIPLY);
                        view2 = zg2Var;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) hw1Var).currentAccount;
                        ?? mu1Var = new mu1(this, context, i4, hw1Var.Ha);
                        mu1Var.setDelegate(new bf1((Object) this, (byte) 11));
                        nu1Var = mu1Var;
                    } else if (i == 4) {
                        view2 = new yc2(context, hw1Var.Ha);
                    } else if (i == 6) {
                        i3 = ((e) hw1Var).currentAccount;
                        view2 = new mjc(i3, hw1Var.Ha, context);
                    } else if (i == 7) {
                        view2 = new mm1(hw1Var.Ha, context, false);
                    } else if (i == 8) {
                        i2 = ((e) hw1Var).currentAccount;
                        nu1Var = new nu1(this, context, i2, hw1Var.Ha);
                    } else if (i == 10) {
                        be2 be2Var = new be2(context, hw1Var.Ha);
                        rv1 rv1Var2 = hw1Var.xd;
                        if (rv1Var2 == null) {
                            rv1Var2 = new rv1(hw1Var);
                            hw1Var.xd = rv1Var2;
                        }
                        be2Var.setDelegate(rv1Var2);
                        view2 = be2Var;
                    } else {
                        view = null;
                    }
                    view = nu1Var;
                }
                view = view2;
            }
        }
        return xz6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(zf9 zf9Var) {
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
        String W1;
        vh7 vh7Var;
        hw1 hw1Var = this.R;
        View view = zf9Var.a;
        if ((view instanceof td2) || (view instanceof mm1)) {
            hw1Var.Q7();
        }
        boolean z8 = view instanceof td2;
        boolean z9 = true;
        if (z8) {
            td2 td2Var = (td2) view;
            ca7 messageObject = td2Var.getMessageObject();
            td2Var.Y6 = hw1Var.S7();
            td2Var.Z6 = hw1Var.f8();
            td2Var.a7 = hw1Var.e8();
            td2Var.b7 = hw1Var.n7();
            td2Var.c7 = hw1Var.o7();
            td2Var.L3(-1, true, false);
            ca7 ca7Var = hw1Var.V3;
            if (ca7Var != null && ca7Var.T(messageObject)) {
                td2Var.L3(hw1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.H2() && (W1 = messageObject.W1()) != null && (vh7Var = (vh7) hw1Var.getMessagesController().E3.get(W1.replace("️", ""))) != null) {
                MediaController mediaController = hw1Var.getMediaController();
                k5 accountInstance = hw1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new eh((Object) mediaController, (Object) vh7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.i6(false)) {
                td2Var.A3(messageObject, td2Var.getCurrentMessagesGroup(), td2Var.M2(), td2Var.N2(), td2Var.D2(), td2Var.H2());
            } else {
                x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((ca7) arrayList.get(i)).i6(false);
                    }
                }
            }
            aVar = ((e) hw1Var).actionBar;
            if (aVar.C() || hw1Var.c8()) {
                hw1Var.g8 = false;
                hw1Var.h8 = 0L;
                hw1Var.i8 = null;
                ArrayList arrayList2 = hw1Var.p4;
                td2Var.n3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = ca7.B0(messageObject.k) == hw1Var.l6 ? 0 : 1;
                if (hw1Var.o6[i2].indexOfKey(messageObject.f1()) >= 0) {
                    hw1Var.Hb(messageObject, td2Var, i2, false);
                    z3 = true;
                } else {
                    td2Var.setDrawSelectionBackground(false);
                    td2Var.p3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                td2Var.setDrawSelectionBackground(false);
                td2Var.p3(false, false, false);
                td2Var.n3(false, false);
                z5 = false;
                z4 = false;
            }
            td2Var.o3(!z4, z4 && z5);
            if (hw1Var.g4 != 7 || hw1Var.J3 == null || (str = hw1Var.I3) == null) {
                zs1 zs1Var = hw1Var.g3;
                if (zs1Var != null && zs1Var.getVisibility() == 0) {
                    if (hw1Var.getMediaDataController().c1[ca7.B0(messageObject.k) == hw1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.f1()) >= 0 && hw1Var.getMediaDataController().e1 != null) {
                        td2Var.w3(hw1Var.getMediaDataController().e1);
                    }
                }
                td2Var.w3(null);
            } else {
                td2Var.w3(str);
            }
            z6 = ((e) hw1Var).inPreviewMode;
            if (!z6 || !td2Var.z6) {
                if (hw1Var.e8 != Integer.MAX_VALUE) {
                    if (td2Var.getMessageObject() == null || td2Var.getMessageObject().f1() != hw1Var.e8) {
                        if (td2Var.getCurrentMessagesGroup() != null) {
                            x97 currentMessagesGroup2 = td2Var.getCurrentMessagesGroup();
                            int i3 = hw1Var.e8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                ca7 ca7Var2 = (ca7) arrayList3.get(i4);
                                if (ca7Var2 == null || ca7Var2.f1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    td2Var.setHighlighted(z7);
                    if (td2Var.z6) {
                        if (hw1Var.i8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!td2Var.x3(true, hw1Var.l8, hw1Var.i8, hw1Var.g8 || currentTimeMillis - hw1Var.h8 < 200) && hw1Var.f8) {
                                m41.b0(hw1Var).Q(R.raw.error, 36, jh6.M0(2131746093, null)).k(true);
                            }
                            hw1Var.f8 = false;
                            if (hw1Var.g8) {
                                hw1Var.h8 = currentTimeMillis;
                            }
                            hw1Var.g8 = false;
                        } else {
                            Integer num = hw1Var.j8;
                            if (num != null) {
                                td2Var.v3(num.intValue());
                            } else {
                                byte[] bArr = hw1Var.k8;
                                if (bArr != null) {
                                    td2Var.t3(bArr);
                                }
                            }
                        }
                    }
                    if (hw1Var.e8 != Integer.MAX_VALUE) {
                        hw1Var.Gc();
                    }
                }
                z7 = false;
                td2Var.setHighlighted(z7);
                if (td2Var.z6) {
                }
                if (hw1Var.e8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof mm1) {
            mm1 mm1Var = (mm1) view;
            mm1Var.e0 = hw1Var.S7();
            mm1Var.i0 = hw1Var.f8();
            hw1Var.e8();
            hw1Var.n7();
            mm1Var.j0 = hw1Var.o7();
        } else if (view instanceof zg2) {
            ((zg2) view).getTextView().setTranslationX(hw1Var.o7() / 2.0f);
        }
        int b = zf9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        ca7 ca7Var3 = (ca7) (this.M ? this.N : this.O ? this.Q : hw1Var.M6).get(b - i5);
        if (ca7Var3 == null || (message = ca7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) hw1Var).inPreviewMode;
        if (!z && hw1Var.g4 == 0 && !ca7.R4(ca7Var3.k) && !ca7Var3.h4()) {
            int i6 = hw1Var.D6 - 1;
            hw1Var.D6 = i6;
            if (i6 <= 0) {
                hw1Var.D6 = 0;
                hw1Var.E6 = true;
                hw1Var.oc(false);
            } else {
                hw1Var.y1.c(2, i6, true);
            }
            hw1Var.getMessagesController().v3(ve2.T(hw1Var.e) ? hw1Var.e.id : 0L, ca7Var3.f1(), hw1Var.l6);
            ca7Var3.k.media_unread = false;
        }
        if (z8) {
            td2 td2Var2 = (td2) view;
            z2 = ((e) hw1Var).inPreviewMode;
            if (z2) {
                td2Var2.setHighlighted(true);
            } else {
                td2Var2.s3();
            }
        }
    }
}
