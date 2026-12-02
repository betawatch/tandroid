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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ku1 extends ob9 {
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
    public final /* synthetic */ bw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ku1(bw1 bw1Var, Context context) {
        this.R = bw1Var;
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
        TLRPC.User user = bw1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void F(boolean z) {
        bw1 bw1Var = this.R;
        if (mhc.w(bw1Var.f)) {
            if (z) {
                bw1Var.md = true;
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

    public final void H(t87 t87Var) {
        bw1 bw1Var = this.R;
        int childCount = bw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bw1Var.A0.getChildAt(i);
            if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                if (ld2Var.getMessageObject() == t87Var) {
                    ld2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        bw1 bw1Var = this.R;
        return mhc.x(bw1Var.f) && bw1Var.c() == 0 && !bw1Var.md && bw1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        bw1 bw1Var = this.R;
        ArrayList arrayList = bw1Var.M6;
        if (d21.a) {
            ve4.b("notify data set changed fragmentOpened=" + bw1Var.g6);
        }
        if (z && bw1Var.g6) {
            xc9 itemAnimator = bw1Var.A0.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            bw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            t87 t87Var = (t87) arrayList.get(size);
            if (t87Var.l0) {
                size--;
            } else {
                TLRPC.Message message = t87Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = bw1Var.U6;
        if ((zArr[0] && (bw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) bw1Var).fragmentBeginToShow;
            bw1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        t87 messageObject;
        if (d21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            dn9.s(z ? " with thanos effect" : "", sb);
        }
        bw1 bw1Var = this.R;
        z2 = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (z2) {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        if (z && bw1Var.B0 != null) {
            xc9 itemAnimator2 = bw1Var.A0.getItemAnimator();
            yr1 yr1Var2 = bw1Var.B0;
            if (itemAnimator2 == yr1Var2) {
                pd9 L = bw1Var.A0.L(i);
                if (L == null) {
                    yr1Var2.getClass();
                } else {
                    yr1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof ld2) && (messageObject = ((ld2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        bw1 bw1Var = this.R;
        ArrayList arrayList = bw1Var.M6;
        if (bw1Var.C0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!bw1Var.R4 && bw1Var.c8 != null) {
            int childCount = bw1Var.A0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = bw1Var.A0.getChildAt(i4);
                if (childAt instanceof ld2) {
                    t87 messageObject = ((ld2) childAt).getMessageObject();
                    t87 t87Var = bw1Var.c8;
                    if (messageObject == t87Var) {
                        if (arrayList.indexOf(t87Var) >= 0) {
                            i2 = arrayList.indexOf(bw1Var.c8) + this.K;
                            i3 = bw1Var.h7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            bw1Var.C0.g1(i2, i3);
        }
    }

    public final ld2 M(t87 t87Var, boolean z, boolean z2) {
        bw1 bw1Var = this.R;
        if (z) {
            int childCount = bw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = bw1Var.A0.getChildAt(i);
                if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    if (ld2Var.getMessageObject() == t87Var && TextUtils.equals(ld2Var.C5, ld2Var.T5.k.post_author)) {
                        ld2Var.z3(t87Var, ld2Var.getCurrentMessagesGroup(), ld2Var.K2(), ld2Var.L2(), ld2Var.C2(), ld2Var.G2());
                        return ld2Var;
                    }
                }
                i++;
                t87Var = t87Var;
            }
        }
        t87 t87Var2 = t87Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : bw1Var.M6).indexOf(t87Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = bw1.Gd;
        bw1.Gd = i2 + 1;
        t87Var2.m1 = i2;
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
        bw1 bw1Var = this.R;
        boolean[] zArr = bw1Var.U6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : bw1Var.M6;
        if (bw1Var.g4 == 3 && bw1Var.ob) {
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
            TLRPC.User user4 = bw1Var.f;
            if (user4 != null && !mhc.v(user4) && !mhc.B(bw1Var.f)) {
                TLRPC.PeerSettings B13 = bw1Var.getMessagesController().B1(bw1Var.f.id);
                int i4 = ghc.Q;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !zg7.J2(bw1Var.f) && bw1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (mhc.B(bw1Var.f) || ((user = bw1Var.f) != null && user.bot && !zg7.J2(user) && bw1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = bw1Var.W6;
            if (((!zArr2[0] || (bw1Var.d7 != 0 && !zArr2[1])) && !bw1Var.X6) || bw1Var.wb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = bw1Var.f;
                if (user2 != null && !mhc.v(user2) && !mhc.B(bw1Var.f)) {
                    B1 = bw1Var.getMessagesController().B1(bw1Var.f.id);
                    int i9 = ghc.Q;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !zg7.J2(bw1Var.f) && bw1Var.g4 == 0 && zArr[0])) {
                        B12 = bw1Var.getMessagesController().B1(bw1Var.f.id);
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
                                i = bw1Var.g4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !l69.g(bw1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (bw1Var.d7 == 0 || zArr[1])) && (ol.P1() || bw1Var.v4 || bw1Var.f != null) : !this.P) {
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
                        i = bw1Var.g4;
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
                if ((!mhc.B(bw1Var.f) || ((user3 = bw1Var.f) != null && user3.bot && !zg7.J2(user3) && bw1Var.g4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = bw1Var.g4;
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
        user2 = bw1Var.f;
        if (user2 != null) {
            B1 = bw1Var.getMessagesController().B1(bw1Var.f.id);
            int i92 = ghc.Q;
            if (B1 != null) {
                B12 = bw1Var.getMessagesController().B1(bw1Var.f.id);
                i2 = B12.name_change_date;
                if (i2 != 0) {
                }
                if (B12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = bw1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!mhc.B(bw1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = bw1Var.g4;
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

    @Override // sc9
    public final int b() {
        this.y = -5;
        bw1 bw1Var = this.R;
        am6 am6Var = bw1Var.w8;
        if (bw1Var.e6.get(bw1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = bw1Var.f;
        if (user == null || !user.bot || bw1Var.g4 != 0 || ((am6Var.m() <= 0 || (((TL_bots.BotInfo) am6Var.f(bw1Var.f.id)).description == null && ((TL_bots.BotInfo) am6Var.f(bw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) am6Var.f(bw1Var.f.id)).description_document == null)) && !mhc.B(bw1Var.f) && !mhc.w(bw1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // sc9
    public final long c(int i) {
        bw1 bw1Var = this.R;
        if (bw1Var.e6.get(bw1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : bw1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((t87) arrayList.get(i - r1)).m1;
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

    @Override // sc9
    public final int d(int i) {
        bw1 bw1Var = this.R;
        if (bw1Var.e6.get(bw1Var.s4, 0) != 0 && i == this.y) {
            return 3;
        }
        if (i == this.s || i == this.w) {
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ((t87) (this.M ? this.N : this.O ? this.Q : bw1Var.M6).get(i - i2)).U;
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

    @Override // ob9, sc9
    public final void f() {
        J(false);
    }

    @Override // ob9, sc9
    public final void g(int i) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item changed " + i);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        if (!z || bw1Var.c1) {
            bw1Var.A0.setItemAnimator(null);
        } else {
            xc9 itemAnimator = bw1Var.A0.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ob9, sc9
    public final void i(int i) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item inserted " + i);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (z) {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // sc9
    public final void j(int i, int i2) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item moved" + i + ":" + i2);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (z) {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ob9, sc9
    public final void m(int i, int i2) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item range changed " + i + ":" + i2);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (z) {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ob9, sc9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        bw1 bw1Var = this.R;
        ArrayList arrayList = bw1Var.M6;
        if (d21.a) {
            ve4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (z) {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            t87 t87Var = (t87) arrayList.get(i3 - i4);
            t87 t87Var2 = (t87) arrayList.get((i3 - this.K) - 1);
            if ((bw1Var.e != null && t87Var.Z0() == t87Var2.Z0()) || (bw1Var.f != null && t87Var.O3() == t87Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ob9, sc9
    public final void q(int i, int i2) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item range removed" + i + ":" + i2);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (z) {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ob9, sc9
    public final void s(int i) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item removed " + i);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (z) {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((t87) r8.get(0)).e1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (t87.B1(r5.k.peer_id) == t87.B1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.R1() == r5.R1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (t87.B1(r8) == t87.B1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (t87.B1(r5.k.peer_id) == t87.B1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.R1() == r5.R1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (t87.B1(r11) == t87.B1(r5.k.fwd_from.from_id)) goto L257;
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        br0 br0Var;
        int i2;
        int i3;
        int i4;
        t87 t87Var;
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
        o87 o87Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        yr1 yr1Var;
        p87 p87Var;
        ns1 ns1Var;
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
        View view = pd9Var.a;
        bw1 bw1Var = this.R;
        am6 am6Var = bw1Var.w8;
        ArrayList arrayList3 = bw1Var.K4;
        HashMap hashMap = bw1Var.L4;
        if (i == this.x || i == this.y) {
            br0 br0Var2 = (br0) view;
            if (mhc.B(bw1Var.f)) {
                br0Var = br0Var2;
                br0Var.b(false, 0L, pf6.M0(2131745981, null), null, null, null);
            } else {
                TLRPC.User user = bw1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = am6Var.m() != 0 ? (TL_bots.BotInfo) am6Var.f(bw1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && mhc.v(bw1Var.f) && (userFull = bw1Var.t8) != null && userFull.bot_manager_id != 0 && bw1Var.f.bot_can_edit;
                    TLRPC.User user2 = bw1Var.f;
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
                        i2 = ((e) bw1Var).currentAccount;
                        str = uh3.k(i2, bw1Var.t8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    br0Var = br0Var2;
                    br0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    br0Var = br0Var2;
                    br0Var.b(false, 0L, pf6.M0(2131743258, null), null, null, null);
                }
            }
            bw1Var.Nc(br0Var);
            return;
        }
        if (i == this.J) {
            ((lp0) view).setDialogId(bw1Var.a());
            return;
        }
        if (i == this.E) {
            ghc ghcVar = (ghc) view;
            TLRPC.EncryptedChat encryptedChat = bw1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : bw1Var.a();
            ghcVar.b(a, bw1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((qc2) view).setProgressVisible(bw1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (bw1Var.getMessagesController().B1(bw1Var.a()) != null) {
                ((em1) view).setCustomText(pf6.a0(null, null, 2131751751, pf6.N(bw1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (bw1Var.getMessagesController().B1(bw1Var.a()) != null) {
                ((em1) view).setCustomText(pf6.a0(null, null, 2131751750, pf6.N(bw1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            em1 em1Var = (em1) view;
            bw1Var.W5();
            em1Var.setMessageObject(bw1Var.X3);
            int i15 = bw1Var.g4;
            if (i15 == 3) {
                em1Var.setCustomText(pf6.M0(2131745609, null));
            } else if (i15 == 5) {
                em1Var.setCustomText(pf6.M0(2131752644, null));
            } else if (i15 == 9) {
                em1Var.setCustomText(pf6.M0(2131742437, null));
            }
            em1Var.setAlpha(1.0f);
            em1Var.setSpoilersSuppressed(bw1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            em1 em1Var2 = (em1) view;
            bw1Var.X5();
            em1Var2.setMessageObject(bw1Var.Y3);
            em1Var2.setCustomText(pf6.M0(2131742438, null));
            em1Var2.setAlpha(1.0f);
            em1Var2.setSpoilersSuppressed(bw1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : bw1Var.M6;
        t87 t87Var2 = (t87) arrayList4.get(i - i16);
        if (!(view instanceof ld2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof em1)) {
                if (view instanceof rg2) {
                    rg2 rg2Var = (rg2) view;
                    rg2Var.setText(pf6.M0(2131743479, null));
                    rg2Var.getTextView().setTranslationX(bw1Var.n7() / 2.0f);
                    if (bw1Var.W7 != 0) {
                        bw1Var.W7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((t87Var2 == null || !t87Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                t87 t87Var3 = (t87) arrayList5.get(i3 - this.K);
                if (t87Var3 == null || !t87Var3.l0) {
                    t87Var = t87Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    t87Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (t87) arrayList5.get(i17 - this.K);
                }
                z = t87Var == null || !(t87Var2 == null || t87Var.Y1() == t87Var2.Y1());
            } else {
                z = false;
            }
            em1 em1Var3 = (em1) view;
            em1Var3.f0 = bw1Var.R7();
            em1Var3.j0 = bw1Var.e8();
            bw1Var.d8();
            bw1Var.m7();
            em1Var3.k0 = bw1Var.n7();
            em1Var3.g0 = ne2.c0(bw1Var.e);
            em1Var3.h0 = ne2.p0(bw1Var.e);
            em1Var3.i0 = mhc.w(bw1Var.f);
            boolean z17 = em1Var3.l0 != z;
            em1Var3.l0 = z;
            em1Var3.j0(t87Var2, z17);
            em1Var3.setAlpha(1.0f);
            em1Var3.setShowTopic(true);
            em1Var3.setSpoilersSuppressed(bw1Var.A0.getScrollState() != 0);
            return;
        }
        ld2 ld2Var = (ld2) view;
        o87 u7 = bw1Var.u7(t87Var2);
        ld2Var.i6 = bw1Var.e != null || mhc.D(bw1Var.f) || mhc.B(bw1Var.f) || bw1Var.g4 == 7;
        ld2Var.E.a(false, false);
        ld2Var.j6 = mhc.w(bw1Var.f);
        ld2Var.v6 = bw1Var.b8();
        int i19 = bw1Var.g4;
        ld2Var.k6 = i19 == 3;
        ld2Var.l6 = i19 == 3 && bw1Var.ob;
        TLRPC.User user3 = bw1Var.f;
        ld2Var.m6 = user3 != null && user3.bot;
        ld2Var.n6 = ne2.T(bw1Var.e) && bw1Var.e.megagroup;
        ld2Var.o6 = ne2.c0(bw1Var.e);
        ld2Var.p6 = ne2.p0(bw1Var.e);
        ld2Var.q6 = ne2.c0(bw1Var.e) && bw1Var.x4 && bw1Var.c() == 1;
        ld2Var.r6 = (bw1Var.s4 != 0 || (ld2Var.o6 && bw1Var.x4)) && !ld2Var.p6;
        int i20 = bw1Var.g4;
        if (i20 != 1 && i20 != 9 && ne2.T(bw1Var.e)) {
            TLRPC.Chat chat = bw1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                ld2Var.s6 = z2;
                if (bw1Var.g4 == 0) {
                    if (!bw1Var.X4.containsKey(Integer.valueOf(t87Var2.e1()))) {
                        if (u7 != null) {
                            ArrayList arrayList6 = u7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    ld2Var.t6 = z3;
                    i5 = bw1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = bw1Var.s8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    ld2Var.w6 = j;
                    if (i5 == 7 || bw1Var.d4 != 1) {
                        ld2Var.x6 = mhc.B(bw1Var.f);
                    } else {
                        ld2Var.x6 = mhc.A(t87.B0(t87Var2.k));
                    }
                    ld2Var.y6 = bw1Var.g4 == 2;
                    ld2Var.Z6 = bw1Var.R7();
                    ld2Var.a7 = bw1Var.e8();
                    ld2Var.b7 = bw1Var.d8();
                    ld2Var.c7 = bw1Var.m7();
                    ld2Var.d7 = bw1Var.n7();
                    if (t87Var2.q4()) {
                        ol.L(ld2Var, new rc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (u7 != null) {
                        ArrayList arrayList7 = u7.e;
                        l87 d2 = u7.d(t87Var2);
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
                    if ((t87Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == pd9Var.f) {
                        arrayList2 = arrayList;
                        t87 t87Var4 = (t87) arrayList2.get(i6 - this.K);
                        if (t87Var4.O3() != t87Var2.O3() || (Math.abs(t87Var4.k.date - t87Var2.k.date) > 300 && bw1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = t87Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!t87Var2.y3() && !t87Var4.y3()) {
                                    if (bw1Var.e != null) {
                                        long Z0 = t87Var4.Z0();
                                        z18 = Z0 == t87Var2.Z0();
                                        if (!z4 && z18 && Z0 < 0 && bw1Var.e.megagroup && bw1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (mhc.D(bw1Var.f) || mhc.B(bw1Var.f)) {
                                            if (!t87Var2.X3()) {
                                                if (!t87Var4.X3()) {
                                                }
                                            }
                                        } else if (bw1Var.g4 == 7) {
                                        }
                                        if (uh3.n(t87Var4.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (uh3.n(t87Var4.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                    }
                                } else if (t87Var2.y3() && t87Var4.y3() && Math.abs(t87Var4.k.fwd_from.date - t87Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = t87Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = t87Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (t87Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (uh3.n(t87Var4.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (uh3.n(t87Var4.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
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
                        t87 t87Var5 = (t87) arrayList2.get(i8 - this.K);
                        if (t87Var5 != null && t87Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            t87Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (t87) arrayList2.get(i24 - this.K);
                        }
                        z8 = t87Var5 == null || t87Var5.Y1() != t87Var2.Y1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == pd9Var.f) {
                        t87 t87Var6 = (t87) arrayList2.get(i8 - i26);
                        z7 = !(t87Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && t87Var6.O3() == t87Var2.O3() && (Math.abs(t87Var6.k.date - t87Var2.k.date) <= 300 || bw1Var.g4 == 9);
                        if (z7) {
                            if (t87Var2.y3() || t87Var6.y3()) {
                                o87Var = u7;
                                if (t87Var2.y3() && t87Var6.y3() && Math.abs(t87Var2.k.fwd_from.date - t87Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = t87Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = t87Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && t87Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (uh3.n(t87Var6.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (uh3.n(t87Var6.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (bw1Var.e != null) {
                                    long Z02 = t87Var6.Z0();
                                    equals = (Z02 != t87Var2.Z0() || t87Var2.y3() || t87Var6.y3()) ? false : true;
                                    if (!z6 && equals && Z02 < 0 && bw1Var.e.megagroup && bw1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && bw1Var.U7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = t87Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) bw1Var).currentAccount;
                                            z14 = false;
                                            j2 = t87.b2(i12, t87Var2.k, true, false);
                                            o87Var = u7;
                                        } else {
                                            z14 = false;
                                            o87Var = u7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = t87Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) bw1Var).currentAccount;
                                            j3 = t87.b2(i11, t87Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        o87Var = u7;
                                    }
                                    z7 = equals;
                                    if (uh3.n(t87Var6.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    o87Var = u7;
                                    if (mhc.D(bw1Var.f) || mhc.B(bw1Var.f)) {
                                        if (!t87Var2.X3() && !t87Var6.X3()) {
                                        }
                                        z7 = false;
                                        if (uh3.n(t87Var6.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (bw1Var.g4 == 7) {
                                        }
                                        if (uh3.n(t87Var6.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (uh3.n(t87Var6.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (uh3.n(t87Var6.k.guestchat_via_from) != uh3.n(t87Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (ne2.T(bw1Var.e) && bw1Var.e.megagroup && t87Var2.Z0() <= 0 && (messageFwdHeader = t87Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = t87Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            t87Var2.g6(false);
                            o87 o87Var2 = o87Var;
                            if (o87Var != null) {
                                ArrayList arrayList8 = o87Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((t87) arrayList8.get(i27)).g6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (bw1Var.pb) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (o87Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    ld2Var.setShowTopic(z11);
                                    ld2Var.z3(t87Var2, o87Var2, z9, z10, z8, z19);
                                    ld2Var.setSpoilersSuppressed(bw1Var.A0.getScrollState() != 0);
                                    ld2Var.setHighlighted(bw1Var.e8 == Integer.MAX_VALUE && t87Var2.e1() == bw1Var.e8);
                                    if (ld2Var.A6) {
                                        if (bw1Var.i8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            ld2Var.w3(true, bw1Var.l8, bw1Var.i8, bw1Var.g8 || currentTimeMillis - bw1Var.h8 < 200);
                                            if (bw1Var.g8) {
                                                bw1Var.h8 = currentTimeMillis;
                                            }
                                            bw1Var.g8 = false;
                                        } else {
                                            Integer num = bw1Var.j8;
                                            if (num != null) {
                                                ld2Var.u3(num.intValue());
                                            } else {
                                                byte[] bArr = bw1Var.k8;
                                                if (bArr != null) {
                                                    ld2Var.s3(bArr);
                                                }
                                            }
                                        }
                                        if (bw1Var.e8 != Integer.MAX_VALUE) {
                                            bw1Var.Ec();
                                        }
                                        indexOf = arrayList3.indexOf(t87Var2);
                                        if (indexOf != -1) {
                                            if (t87Var2.D == 5 && (rVar = bw1Var.q3) != null && rVar.getTextureView() != null) {
                                                in1 in1Var = bw1Var.I7;
                                                if (in1Var != null) {
                                                    ol.r(in1Var);
                                                    bw1Var.I7 = null;
                                                }
                                                ld2Var.getViewTreeObserver().addOnPreDrawListener(new iu1(this, ld2Var, (byte) 0));
                                            } else if ((t87Var2.M2() && !t87Var2.I2()) || ((p87Var = t87Var2.N1) != null && p87Var.h)) {
                                                if (!t87Var2.N1.h || (ns1Var = bw1Var.a0) == null || ns1Var.M0 == null) {
                                                    ld2Var.getViewTreeObserver().addOnPreDrawListener(new iu1(this, ld2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) bw1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) bw1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) bw1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        zs1 zs1Var = bw1Var.D1;
                                                        int currentHeight = measuredHeight + (zs1Var != null ? zs1Var.getCurrentHeight() : 0);
                                                        ks1 ks1Var = bw1Var.E1;
                                                        int currentHeight2 = currentHeight + (ks1Var != null ? ks1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) bw1Var).inPreviewMode;
                                                        i10 = (z12 ? ol.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + bw1Var.S9;
                                                    float height = bw1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    ta7 ta7Var = bw1Var.a0.M0;
                                                    Rect rect = ta7Var.y0;
                                                    if (!ta7Var.u0) {
                                                        ta7Var.r = true;
                                                        ta7Var.u0 = true;
                                                        ka7 ka7Var = ta7Var.X;
                                                        if (ka7Var != null) {
                                                            ka7Var.invalidate();
                                                        }
                                                        c02 c02Var = ta7Var.W;
                                                        if (c02Var != null) {
                                                            c02Var.invalidate();
                                                        }
                                                        if (ta7Var.Q != null) {
                                                            ta7Var.v0 = ld2Var;
                                                            ld2Var.setVisibility(4);
                                                            ta7Var.w0 = f;
                                                            ta7Var.x0 = height;
                                                            ld2 ld2Var2 = ta7Var.Q;
                                                            ld2 ld2Var3 = ta7Var.v0;
                                                            ld2Var2.i6 = ld2Var3.i6;
                                                            ld2Var2.r6 = ld2Var3.r6;
                                                            ld2Var2.k6 = ld2Var3.k6;
                                                            ld2Var2.m6 = ld2Var3.m6;
                                                            ld2Var2.o6 = ld2Var3.o6;
                                                            ld2Var2.q6 = ld2Var3.q6;
                                                            ld2Var2.z3(ld2Var.getMessageObject(), null, ld2Var.K2(), ld2Var.L2(), ld2Var.C2(), false);
                                                            sd2 transitionParams = ta7Var.Q.getTransitionParams();
                                                            transitionParams.h = ta7Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (ta7Var.Q.getTransitionParams().E0.left == ta7Var.Q.getBackgroundDrawableLeft() && rect2.top == ta7Var.Q.getBackgroundDrawableTop() && rect2.bottom == ta7Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(ta7Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(ta7Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (ld2Var.getMessageObject().O3()) {
                                                                    rect.left = -(ta7Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = ta7Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = ta7Var.Q.Gc;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        ta7Var.c(new ea7(ta7Var, b), false);
                                                        ta7Var.F.invalidate();
                                                        es7.f(ta7Var.c).n(ta7Var, es7.v3);
                                                    }
                                                    bw1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            ns1 ns1Var2 = bw1Var.a0;
                                            Runnable runnable = ns1Var2.g0;
                                            if (runnable != null) {
                                                ol.r(runnable);
                                                z13 = true;
                                                ns1Var2.h0 = true;
                                                ns1Var2.g0.run();
                                                ns1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            bw1Var.a0.R0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(t87Var2.F0())) {
                                            hashMap.remove(t87Var2.F0());
                                            yr1Var = bw1Var.B0;
                                            if (yr1Var != null) {
                                                nb2 nb2Var = bw1Var.h1;
                                                yr1Var.O = pd9Var;
                                                yr1Var.P = nb2Var;
                                                r15 = 0;
                                                yr1Var.N = false;
                                                if (ld2Var.Eb) {
                                                    ld2Var.Eb = r15;
                                                    ld2Var.setVisibility(r15);
                                                }
                                                bw1Var.Vb(ld2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (ld2Var.Eb) {
                                        }
                                        bw1Var.Vb(ld2Var);
                                    }
                                    if (bw1Var.g4 == 7 && bw1Var.J3 != null && (str2 = bw1Var.I3) != null) {
                                        ld2Var.v3(str2);
                                    }
                                    if (bw1Var.e8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(t87Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(t87Var2.F0());
                                        yr1Var = bw1Var.B0;
                                        if (yr1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (ld2Var.Eb) {
                                    }
                                    bw1Var.Vb(ld2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            ld2Var.setShowTopic(z11);
                            ld2Var.z3(t87Var2, o87Var2, z9, z10, z8, z19);
                            ld2Var.setSpoilersSuppressed(bw1Var.A0.getScrollState() != 0);
                            ld2Var.setHighlighted(bw1Var.e8 == Integer.MAX_VALUE && t87Var2.e1() == bw1Var.e8);
                            if (ld2Var.A6) {
                            }
                            if (bw1Var.g4 == 7) {
                                ld2Var.v3(str2);
                            }
                            if (bw1Var.e8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(t87Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (ld2Var.Eb) {
                            }
                            bw1Var.Vb(ld2Var);
                        }
                    }
                    o87Var = u7;
                    if (ne2.T(bw1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    t87Var2.g6(false);
                    o87 o87Var22 = o87Var;
                    if (o87Var != null) {
                    }
                    if (bw1Var.pb) {
                    }
                    z11 = true;
                    ld2Var.setShowTopic(z11);
                    ld2Var.z3(t87Var2, o87Var22, z9, z10, z8, z19);
                    ld2Var.setSpoilersSuppressed(bw1Var.A0.getScrollState() != 0);
                    ld2Var.setHighlighted(bw1Var.e8 == Integer.MAX_VALUE && t87Var2.e1() == bw1Var.e8);
                    if (ld2Var.A6) {
                    }
                    if (bw1Var.g4 == 7) {
                    }
                    if (bw1Var.e8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(t87Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (ld2Var.Eb) {
                    }
                    bw1Var.Vb(ld2Var);
                }
                z3 = false;
                ld2Var.t6 = z3;
                i5 = bw1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                ld2Var.w6 = j;
                if (i5 == 7) {
                }
                ld2Var.x6 = mhc.B(bw1Var.f);
                ld2Var.y6 = bw1Var.g4 == 2;
                ld2Var.Z6 = bw1Var.R7();
                ld2Var.a7 = bw1Var.e8();
                ld2Var.b7 = bw1Var.d8();
                ld2Var.c7 = bw1Var.m7();
                ld2Var.d7 = bw1Var.n7();
                if (t87Var2.q4()) {
                }
                int i212 = i + 2;
                if (u7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (t87Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == pd9Var.f) {
                }
                o87Var = u7;
                if (ne2.T(bw1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                t87Var2.g6(false);
                o87 o87Var222 = o87Var;
                if (o87Var != null) {
                }
                if (bw1Var.pb) {
                }
                z11 = true;
                ld2Var.setShowTopic(z11);
                ld2Var.z3(t87Var2, o87Var222, z9, z10, z8, z19);
                ld2Var.setSpoilersSuppressed(bw1Var.A0.getScrollState() != 0);
                ld2Var.setHighlighted(bw1Var.e8 == Integer.MAX_VALUE && t87Var2.e1() == bw1Var.e8);
                if (ld2Var.A6) {
                }
                if (bw1Var.g4 == 7) {
                }
                if (bw1Var.e8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(t87Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (ld2Var.Eb) {
                }
                bw1Var.Vb(ld2Var);
            }
        }
        z2 = false;
        ld2Var.s6 = z2;
        if (bw1Var.g4 == 0) {
        }
        z3 = false;
        ld2Var.t6 = z3;
        i5 = bw1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        ld2Var.w6 = j;
        if (i5 == 7) {
        }
        ld2Var.x6 = mhc.B(bw1Var.f);
        ld2Var.y6 = bw1Var.g4 == 2;
        ld2Var.Z6 = bw1Var.R7();
        ld2Var.a7 = bw1Var.e8();
        ld2Var.b7 = bw1Var.d8();
        ld2Var.c7 = bw1Var.m7();
        ld2Var.d7 = bw1Var.n7();
        if (t87Var2.q4()) {
        }
        int i2122 = i + 2;
        if (u7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (t87Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == pd9Var.f) {
        }
        o87Var = u7;
        if (ne2.T(bw1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        t87Var2.g6(false);
        o87 o87Var2222 = o87Var;
        if (o87Var != null) {
        }
        if (bw1Var.pb) {
        }
        z11 = true;
        ld2Var.setShowTopic(z11);
        ld2Var.z3(t87Var2, o87Var2222, z9, z10, z8, z19);
        ld2Var.setSpoilersSuppressed(bw1Var.A0.getScrollState() != 0);
        ld2Var.setHighlighted(bw1Var.e8 == Integer.MAX_VALUE && t87Var2.e1() == bw1Var.e8);
        if (ld2Var.A6) {
        }
        if (bw1Var.g4 == 7) {
        }
        if (bw1Var.e8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(t87Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (ld2Var.Eb) {
        }
        bw1Var.Vb(ld2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [br0, gu1] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        hu1 hu1Var;
        int i4;
        View view2;
        int i5;
        bw1 bw1Var = this.R;
        if (i == 0) {
            i5 = ((e) bw1Var).currentAccount;
            ld2 ld2Var = new ld2(this.h, i5, true, bw1Var.bb, bw1Var.Da);
            ld2Var.setResourcesProvider(bw1Var.Da);
            lv1 lv1Var = bw1Var.od;
            if (lv1Var == null) {
                lv1Var = new lv1(bw1Var);
                bw1Var.od = lv1Var;
            }
            ld2Var.setDelegate(lv1Var);
            ld2Var.nc = bw1Var.Ic;
            view = ld2Var;
            if (bw1Var.h == null) {
                ld2Var.setAllowAssistant(true);
                view = ld2Var;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                bu1 bu1Var = new bu1(bw1Var.Da, context, true);
                bu1Var.setInvalidateColors(true);
                bu1Var.setDelegate(new fu1(this));
                view = bu1Var;
            } else {
                if (i == 2) {
                    rg2 rg2Var = new rg2(context, bw1Var.Da);
                    view2 = rg2Var;
                    if (!bw1Var.T7()) {
                        vub.X(rg2Var.getTextView(), xtb.wf, bw1Var.Da);
                        vub.x(rg2Var.getBackgroundLayout(), rg2Var.getBackgroundLayout().getBackground(), xtb.xf, bw1Var.Da, PorterDuff.Mode.MULTIPLY);
                        view2 = rg2Var;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) bw1Var).currentAccount;
                        ?? gu1Var = new gu1(this, context, i4, bw1Var.Da);
                        gu1Var.setDelegate(new re1((Object) this, (byte) 11));
                        hu1Var = gu1Var;
                    } else if (i == 4) {
                        view2 = new qc2(context, bw1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) bw1Var).currentAccount;
                        view2 = new ghc(i3, bw1Var.Da, context);
                    } else if (i == 7) {
                        view2 = new em1(bw1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) bw1Var).currentAccount;
                        hu1Var = new hu1(this, context, i2, bw1Var.Da);
                    } else if (i == 10) {
                        td2 td2Var = new td2(context, bw1Var.Da);
                        lv1 lv1Var2 = bw1Var.od;
                        if (lv1Var2 == null) {
                            lv1Var2 = new lv1(bw1Var);
                            bw1Var.od = lv1Var2;
                        }
                        td2Var.setDelegate(lv1Var2);
                        view2 = td2Var;
                    } else {
                        view = null;
                    }
                    view = hu1Var;
                }
                view = view2;
            }
        }
        return ny6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(pd9 pd9Var) {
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
        kg7 kg7Var;
        bw1 bw1Var = this.R;
        View view = pd9Var.a;
        if ((view instanceof ld2) || (view instanceof em1)) {
            bw1Var.P7();
        }
        boolean z8 = view instanceof ld2;
        boolean z9 = true;
        if (z8) {
            ld2 ld2Var = (ld2) view;
            t87 messageObject = ld2Var.getMessageObject();
            ld2Var.Z6 = bw1Var.R7();
            ld2Var.a7 = bw1Var.e8();
            ld2Var.b7 = bw1Var.d8();
            ld2Var.c7 = bw1Var.m7();
            ld2Var.d7 = bw1Var.n7();
            ld2Var.K3(-1, true, false);
            t87 t87Var = bw1Var.V3;
            if (t87Var != null && t87Var.T(messageObject)) {
                ld2Var.K3(bw1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.G2() && (V1 = messageObject.V1()) != null && (kg7Var = (kg7) bw1Var.getMessagesController().C3.get(V1.replace("️", ""))) != null) {
                MediaController mediaController = bw1Var.getMediaController();
                k5 accountInstance = bw1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.c(new sg((Object) mediaController, (Object) kg7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.g6(false)) {
                ld2Var.z3(messageObject, ld2Var.getCurrentMessagesGroup(), ld2Var.K2(), ld2Var.L2(), ld2Var.C2(), ld2Var.G2());
            } else {
                o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((t87) arrayList.get(i)).g6(false);
                    }
                }
            }
            aVar = ((e) bw1Var).actionBar;
            if (aVar.B() || bw1Var.b8()) {
                bw1Var.g8 = false;
                bw1Var.h8 = 0L;
                bw1Var.i8 = null;
                ArrayList arrayList2 = bw1Var.p4;
                ld2Var.m3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = t87.B0(messageObject.k) == bw1Var.l6 ? 0 : 1;
                if (bw1Var.o6[i2].indexOfKey(messageObject.e1()) >= 0) {
                    bw1Var.Gb(messageObject, ld2Var, i2, false);
                    z3 = true;
                } else {
                    ld2Var.setDrawSelectionBackground(false);
                    ld2Var.o3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                ld2Var.setDrawSelectionBackground(false);
                ld2Var.o3(false, false, false);
                ld2Var.m3(false, false);
                z5 = false;
                z4 = false;
            }
            ld2Var.n3(!z4, z4 && z5);
            if (bw1Var.g4 != 7 || bw1Var.J3 == null || (str = bw1Var.I3) == null) {
                qs1 qs1Var = bw1Var.g3;
                if (qs1Var != null && qs1Var.getVisibility() == 0) {
                    if (bw1Var.getMediaDataController().c1[t87.B0(messageObject.k) == bw1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.e1()) >= 0 && bw1Var.getMediaDataController().e1 != null) {
                        ld2Var.v3(bw1Var.getMediaDataController().e1);
                    }
                }
                ld2Var.v3(null);
            } else {
                ld2Var.v3(str);
            }
            z6 = ((e) bw1Var).inPreviewMode;
            if (!z6 || !ld2Var.A6) {
                if (bw1Var.e8 != Integer.MAX_VALUE) {
                    if (ld2Var.getMessageObject() == null || ld2Var.getMessageObject().e1() != bw1Var.e8) {
                        if (ld2Var.getCurrentMessagesGroup() != null) {
                            o87 currentMessagesGroup2 = ld2Var.getCurrentMessagesGroup();
                            int i3 = bw1Var.e8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                t87 t87Var2 = (t87) arrayList3.get(i4);
                                if (t87Var2 == null || t87Var2.e1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    ld2Var.setHighlighted(z7);
                    if (ld2Var.A6) {
                        if (bw1Var.i8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!ld2Var.w3(true, bw1Var.l8, bw1Var.i8, bw1Var.g8 || currentTimeMillis - bw1Var.h8 < 200) && bw1Var.f8) {
                                b41.b0(bw1Var).Q(R.raw.error, 36, pf6.M0(2131746149, null)).k(true);
                            }
                            bw1Var.f8 = false;
                            if (bw1Var.g8) {
                                bw1Var.h8 = currentTimeMillis;
                            }
                            bw1Var.g8 = false;
                        } else {
                            Integer num = bw1Var.j8;
                            if (num != null) {
                                ld2Var.u3(num.intValue());
                            } else {
                                byte[] bArr = bw1Var.k8;
                                if (bArr != null) {
                                    ld2Var.s3(bArr);
                                }
                            }
                        }
                    }
                    if (bw1Var.e8 != Integer.MAX_VALUE) {
                        bw1Var.Ec();
                    }
                }
                z7 = false;
                ld2Var.setHighlighted(z7);
                if (ld2Var.A6) {
                }
                if (bw1Var.e8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof em1) {
            em1 em1Var = (em1) view;
            em1Var.f0 = bw1Var.R7();
            em1Var.j0 = bw1Var.e8();
            bw1Var.d8();
            bw1Var.m7();
            em1Var.k0 = bw1Var.n7();
        } else if (view instanceof rg2) {
            ((rg2) view).getTextView().setTranslationX(bw1Var.n7() / 2.0f);
        }
        int b = pd9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        t87 t87Var3 = (t87) (this.M ? this.N : this.O ? this.Q : bw1Var.M6).get(b - i5);
        if (t87Var3 == null || (message = t87Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) bw1Var).inPreviewMode;
        if (!z && bw1Var.g4 == 0 && !t87.Q4(t87Var3.k) && !t87Var3.g4()) {
            int i6 = bw1Var.D6 - 1;
            bw1Var.D6 = i6;
            if (i6 <= 0) {
                bw1Var.D6 = 0;
                bw1Var.E6 = true;
                bw1Var.mc(false);
            } else {
                bw1Var.y1.c(2, i6, true);
            }
            bw1Var.getMessagesController().u3(ne2.T(bw1Var.e) ? bw1Var.e.id : 0L, t87Var3.e1(), bw1Var.l6);
            t87Var3.k.media_unread = false;
        }
        if (z8) {
            ld2 ld2Var2 = (ld2) view;
            z2 = ((e) bw1Var).inPreviewMode;
            if (z2) {
                ld2Var2.setHighlighted(true);
            } else {
                ld2Var2.r3();
            }
        }
    }
}
