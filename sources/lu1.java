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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lu1 extends ob9 {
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
    public final /* synthetic */ cw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public lu1(cw1 cw1Var, Context context) {
        this.R = cw1Var;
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
        TLRPC.User user = cw1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void F(boolean z) {
        cw1 cw1Var = this.R;
        if (mhc.w(cw1Var.f)) {
            if (z) {
                cw1Var.md = true;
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

    public final void H(u87 u87Var) {
        cw1 cw1Var = this.R;
        int childCount = cw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = cw1Var.A0.getChildAt(i);
            if (childAt instanceof md2) {
                md2 md2Var = (md2) childAt;
                if (md2Var.getMessageObject() == u87Var) {
                    md2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        cw1 cw1Var = this.R;
        return mhc.x(cw1Var.f) && cw1Var.c() == 0 && !cw1Var.md && cw1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        cw1 cw1Var = this.R;
        ArrayList arrayList = cw1Var.M6;
        if (e21.a) {
            ve4.b("notify data set changed fragmentOpened=" + cw1Var.g6);
        }
        if (z && cw1Var.g6) {
            xc9 itemAnimator = cw1Var.A0.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            cw1Var.A0.setItemAnimator(null);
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
            u87 u87Var = (u87) arrayList.get(size);
            if (u87Var.l0) {
                size--;
            } else {
                TLRPC.Message message = u87Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = cw1Var.U6;
        if ((zArr[0] && (cw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) cw1Var).fragmentBeginToShow;
            cw1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        u87 messageObject;
        if (e21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            ep9.r(z ? " with thanos effect" : "", sb);
        }
        cw1 cw1Var = this.R;
        z2 = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (z2) {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            xr1Var.setItemAnimator(null);
        }
        if (z && cw1Var.B0 != null) {
            xc9 itemAnimator2 = cw1Var.A0.getItemAnimator();
            zr1 zr1Var2 = cw1Var.B0;
            if (itemAnimator2 == zr1Var2) {
                pd9 L = cw1Var.A0.L(i);
                if (L == null) {
                    zr1Var2.getClass();
                } else {
                    zr1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof md2) && (messageObject = ((md2) view).getMessageObject()) != null) {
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
        cw1 cw1Var = this.R;
        ArrayList arrayList = cw1Var.M6;
        if (cw1Var.C0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!cw1Var.R4 && cw1Var.c8 != null) {
            int childCount = cw1Var.A0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = cw1Var.A0.getChildAt(i4);
                if (childAt instanceof md2) {
                    u87 messageObject = ((md2) childAt).getMessageObject();
                    u87 u87Var = cw1Var.c8;
                    if (messageObject == u87Var) {
                        if (arrayList.indexOf(u87Var) >= 0) {
                            i2 = arrayList.indexOf(cw1Var.c8) + this.K;
                            i3 = cw1Var.h7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            cw1Var.C0.g1(i2, i3);
        }
    }

    public final md2 M(u87 u87Var, boolean z, boolean z2) {
        cw1 cw1Var = this.R;
        if (z) {
            int childCount = cw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = cw1Var.A0.getChildAt(i);
                if (childAt instanceof md2) {
                    md2 md2Var = (md2) childAt;
                    if (md2Var.getMessageObject() == u87Var && TextUtils.equals(md2Var.C5, md2Var.T5.k.post_author)) {
                        md2Var.z3(u87Var, md2Var.getCurrentMessagesGroup(), md2Var.K2(), md2Var.L2(), md2Var.C2(), md2Var.G2());
                        return md2Var;
                    }
                }
                i++;
                u87Var = u87Var;
            }
        }
        u87 u87Var2 = u87Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : cw1Var.M6).indexOf(u87Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = cw1.Jd;
        cw1.Jd = i2 + 1;
        u87Var2.m1 = i2;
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
        cw1 cw1Var = this.R;
        boolean[] zArr = cw1Var.U6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : cw1Var.M6;
        if (cw1Var.g4 == 3 && cw1Var.ob) {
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
            TLRPC.User user4 = cw1Var.f;
            if (user4 != null && !mhc.v(user4) && !mhc.B(cw1Var.f)) {
                TLRPC.PeerSettings B13 = cw1Var.getMessagesController().B1(cw1Var.f.id);
                int i4 = ghc.Q;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !ah7.K2(cw1Var.f) && cw1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (mhc.B(cw1Var.f) || ((user = cw1Var.f) != null && user.bot && !ah7.K2(user) && cw1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = cw1Var.W6;
            if (((!zArr2[0] || (cw1Var.d7 != 0 && !zArr2[1])) && !cw1Var.X6) || cw1Var.wb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = cw1Var.f;
                if (user2 != null && !mhc.v(user2) && !mhc.B(cw1Var.f)) {
                    B1 = cw1Var.getMessagesController().B1(cw1Var.f.id);
                    int i9 = ghc.Q;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !ah7.K2(cw1Var.f) && cw1Var.g4 == 0 && zArr[0])) {
                        B12 = cw1Var.getMessagesController().B1(cw1Var.f.id);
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
                                i = cw1Var.g4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !l69.g(cw1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (cw1Var.d7 == 0 || zArr[1])) && (pl.Q1() || cw1Var.v4 || cw1Var.f != null) : !this.P) {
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
                        i = cw1Var.g4;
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
                if ((!mhc.B(cw1Var.f) || ((user3 = cw1Var.f) != null && user3.bot && !ah7.K2(user3) && cw1Var.g4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = cw1Var.g4;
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
        user2 = cw1Var.f;
        if (user2 != null) {
            B1 = cw1Var.getMessagesController().B1(cw1Var.f.id);
            int i92 = ghc.Q;
            if (B1 != null) {
                B12 = cw1Var.getMessagesController().B1(cw1Var.f.id);
                i2 = B12.name_change_date;
                if (i2 != 0) {
                }
                if (B12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = cw1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!mhc.B(cw1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = cw1Var.g4;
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
        cw1 cw1Var = this.R;
        bm6 bm6Var = cw1Var.w8;
        if (cw1Var.e6.get(cw1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = cw1Var.f;
        if (user == null || !user.bot || cw1Var.g4 != 0 || ((bm6Var.m() <= 0 || (((TL_bots.BotInfo) bm6Var.f(cw1Var.f.id)).description == null && ((TL_bots.BotInfo) bm6Var.f(cw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) bm6Var.f(cw1Var.f.id)).description_document == null)) && !mhc.B(cw1Var.f) && !mhc.w(cw1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // sc9
    public final long c(int i) {
        cw1 cw1Var = this.R;
        if (cw1Var.e6.get(cw1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : cw1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((u87) arrayList.get(i - r1)).m1;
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
        cw1 cw1Var = this.R;
        if (cw1Var.e6.get(cw1Var.s4, 0) != 0 && i == this.y) {
            return 3;
        }
        if (i == this.s || i == this.w) {
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ((u87) (this.M ? this.N : this.O ? this.Q : cw1Var.M6).get(i - i2)).U;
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
        if (e21.a) {
            ve4.b("notify item changed " + i);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        if (!z || cw1Var.c1) {
            cw1Var.A0.setItemAnimator(null);
        } else {
            xc9 itemAnimator = cw1Var.A0.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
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
        if (e21.a) {
            ve4.b("notify item inserted " + i);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (z) {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            xr1Var.setItemAnimator(null);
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
        if (e21.a) {
            ve4.b("notify item moved" + i + ":" + i2);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (z) {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            xr1Var.setItemAnimator(null);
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
        if (e21.a) {
            ve4.b("notify item range changed " + i + ":" + i2);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (z) {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            xr1Var.setItemAnimator(null);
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
        cw1 cw1Var = this.R;
        ArrayList arrayList = cw1Var.M6;
        if (e21.a) {
            ve4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (z) {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            xr1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            u87 u87Var = (u87) arrayList.get(i3 - i4);
            u87 u87Var2 = (u87) arrayList.get((i3 - this.K) - 1);
            if ((cw1Var.e != null && u87Var.a1() == u87Var2.a1()) || (cw1Var.f != null && u87Var.P3() == u87Var2.P3())) {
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
        if (e21.a) {
            ve4.b("notify item range removed" + i + ":" + i2);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (z) {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            xr1Var.setItemAnimator(null);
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
        if (e21.a) {
            ve4.b("notify item removed " + i);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (z) {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            xr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((u87) r8.get(0)).f1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (u87.C1(r5.k.peer_id) == u87.C1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.S1() == r5.S1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (u87.C1(r8) == u87.C1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (u87.C1(r5.k.peer_id) == u87.C1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.S1() == r5.S1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (u87.C1(r11) == u87.C1(r5.k.fwd_from.from_id)) goto L257;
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
        cr0 cr0Var;
        int i2;
        int i3;
        int i4;
        u87 u87Var;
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
        p87 p87Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        zr1 zr1Var;
        q87 q87Var;
        os1 os1Var;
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
        cw1 cw1Var = this.R;
        bm6 bm6Var = cw1Var.w8;
        ArrayList arrayList3 = cw1Var.K4;
        HashMap hashMap = cw1Var.L4;
        if (i == this.x || i == this.y) {
            cr0 cr0Var2 = (cr0) view;
            if (mhc.B(cw1Var.f)) {
                cr0Var = cr0Var2;
                cr0Var.b(false, 0L, qf6.M0(2131745979, null), null, null, null);
            } else {
                TLRPC.User user = cw1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = bm6Var.m() != 0 ? (TL_bots.BotInfo) bm6Var.f(cw1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && mhc.v(cw1Var.f) && (userFull = cw1Var.t8) != null && userFull.bot_manager_id != 0 && cw1Var.f.bot_can_edit;
                    TLRPC.User user2 = cw1Var.f;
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
                        i2 = ((e) cw1Var).currentAccount;
                        str = vh3.k(i2, cw1Var.t8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    cr0Var = cr0Var2;
                    cr0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    cr0Var = cr0Var2;
                    cr0Var.b(false, 0L, qf6.M0(2131743255, null), null, null, null);
                }
            }
            cw1Var.Mc(cr0Var);
            return;
        }
        if (i == this.J) {
            ((mp0) view).setDialogId(cw1Var.a());
            return;
        }
        if (i == this.E) {
            ghc ghcVar = (ghc) view;
            TLRPC.EncryptedChat encryptedChat = cw1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : cw1Var.a();
            ghcVar.b(a, cw1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((rc2) view).setProgressVisible(cw1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (cw1Var.getMessagesController().B1(cw1Var.a()) != null) {
                ((fm1) view).setCustomText(qf6.a0(null, null, 2131751751, qf6.N(cw1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (cw1Var.getMessagesController().B1(cw1Var.a()) != null) {
                ((fm1) view).setCustomText(qf6.a0(null, null, 2131751750, qf6.N(cw1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            fm1 fm1Var = (fm1) view;
            cw1Var.W5();
            fm1Var.setMessageObject(cw1Var.X3);
            int i15 = cw1Var.g4;
            if (i15 == 3) {
                fm1Var.setCustomText(qf6.M0(2131745606, null));
            } else if (i15 == 5) {
                fm1Var.setCustomText(qf6.M0(2131752644, null));
            } else if (i15 == 9) {
                fm1Var.setCustomText(qf6.M0(2131742434, null));
            }
            fm1Var.setAlpha(1.0f);
            fm1Var.setSpoilersSuppressed(cw1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            fm1 fm1Var2 = (fm1) view;
            cw1Var.X5();
            fm1Var2.setMessageObject(cw1Var.Y3);
            fm1Var2.setCustomText(qf6.M0(2131742435, null));
            fm1Var2.setAlpha(1.0f);
            fm1Var2.setSpoilersSuppressed(cw1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : cw1Var.M6;
        u87 u87Var2 = (u87) arrayList4.get(i - i16);
        if (!(view instanceof md2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof fm1)) {
                if (view instanceof sg2) {
                    sg2 sg2Var = (sg2) view;
                    sg2Var.setText(qf6.M0(2131743476, null));
                    sg2Var.getTextView().setTranslationX(cw1Var.n7() / 2.0f);
                    if (cw1Var.W7 != 0) {
                        cw1Var.W7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((u87Var2 == null || !u87Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                u87 u87Var3 = (u87) arrayList5.get(i3 - this.K);
                if (u87Var3 == null || !u87Var3.l0) {
                    u87Var = u87Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    u87Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (u87) arrayList5.get(i17 - this.K);
                }
                z = u87Var == null || !(u87Var2 == null || u87Var.Z1() == u87Var2.Z1());
            } else {
                z = false;
            }
            fm1 fm1Var3 = (fm1) view;
            fm1Var3.f0 = cw1Var.R7();
            fm1Var3.j0 = cw1Var.e8();
            cw1Var.d8();
            cw1Var.m7();
            fm1Var3.k0 = cw1Var.n7();
            fm1Var3.g0 = oe2.c0(cw1Var.e);
            fm1Var3.h0 = oe2.p0(cw1Var.e);
            fm1Var3.i0 = mhc.w(cw1Var.f);
            boolean z17 = fm1Var3.l0 != z;
            fm1Var3.l0 = z;
            fm1Var3.j0(u87Var2, z17);
            fm1Var3.setAlpha(1.0f);
            fm1Var3.setShowTopic(true);
            fm1Var3.setSpoilersSuppressed(cw1Var.A0.getScrollState() != 0);
            return;
        }
        md2 md2Var = (md2) view;
        p87 u7 = cw1Var.u7(u87Var2);
        md2Var.i6 = cw1Var.e != null || mhc.D(cw1Var.f) || mhc.B(cw1Var.f) || cw1Var.g4 == 7;
        md2Var.E.a(false, false);
        md2Var.j6 = mhc.w(cw1Var.f);
        md2Var.v6 = cw1Var.b8();
        int i19 = cw1Var.g4;
        md2Var.k6 = i19 == 3;
        md2Var.l6 = i19 == 3 && cw1Var.ob;
        TLRPC.User user3 = cw1Var.f;
        md2Var.m6 = user3 != null && user3.bot;
        md2Var.n6 = oe2.T(cw1Var.e) && cw1Var.e.megagroup;
        md2Var.o6 = oe2.c0(cw1Var.e);
        md2Var.p6 = oe2.p0(cw1Var.e);
        md2Var.q6 = oe2.c0(cw1Var.e) && cw1Var.x4 && cw1Var.c() == 1;
        md2Var.r6 = (cw1Var.s4 != 0 || (md2Var.o6 && cw1Var.x4)) && !md2Var.p6;
        int i20 = cw1Var.g4;
        if (i20 != 1 && i20 != 9 && oe2.T(cw1Var.e)) {
            TLRPC.Chat chat = cw1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                md2Var.s6 = z2;
                if (cw1Var.g4 == 0) {
                    if (!cw1Var.X4.containsKey(Integer.valueOf(u87Var2.f1()))) {
                        if (u7 != null) {
                            ArrayList arrayList6 = u7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    md2Var.t6 = z3;
                    i5 = cw1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = cw1Var.s8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    md2Var.w6 = j;
                    if (i5 == 7 || cw1Var.d4 != 1) {
                        md2Var.x6 = mhc.B(cw1Var.f);
                    } else {
                        md2Var.x6 = mhc.A(u87.B0(u87Var2.k));
                    }
                    md2Var.y6 = cw1Var.g4 == 2;
                    md2Var.Z6 = cw1Var.R7();
                    md2Var.a7 = cw1Var.e8();
                    md2Var.b7 = cw1Var.d8();
                    md2Var.c7 = cw1Var.m7();
                    md2Var.d7 = cw1Var.n7();
                    if (u87Var2.r4()) {
                        pl.L(md2Var, new sc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (u7 != null) {
                        ArrayList arrayList7 = u7.e;
                        m87 d2 = u7.d(u87Var2);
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
                    if ((u87Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == pd9Var.f) {
                        arrayList2 = arrayList;
                        u87 u87Var4 = (u87) arrayList2.get(i6 - this.K);
                        if (u87Var4.P3() != u87Var2.P3() || (Math.abs(u87Var4.k.date - u87Var2.k.date) > 300 && cw1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = u87Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!u87Var2.z3() && !u87Var4.z3()) {
                                    if (cw1Var.e != null) {
                                        long a1 = u87Var4.a1();
                                        z18 = a1 == u87Var2.a1();
                                        if (!z4 && z18 && a1 < 0 && cw1Var.e.megagroup && cw1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (mhc.D(cw1Var.f) || mhc.B(cw1Var.f)) {
                                            if (!u87Var2.Y3()) {
                                                if (!u87Var4.Y3()) {
                                                }
                                            }
                                        } else if (cw1Var.g4 == 7) {
                                        }
                                        if (vh3.n(u87Var4.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (vh3.n(u87Var4.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                    }
                                } else if (u87Var2.z3() && u87Var4.z3() && Math.abs(u87Var4.k.fwd_from.date - u87Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = u87Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = u87Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (u87Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (vh3.n(u87Var4.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (vh3.n(u87Var4.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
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
                        u87 u87Var5 = (u87) arrayList2.get(i8 - this.K);
                        if (u87Var5 != null && u87Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            u87Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (u87) arrayList2.get(i24 - this.K);
                        }
                        z8 = u87Var5 == null || u87Var5.Z1() != u87Var2.Z1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == pd9Var.f) {
                        u87 u87Var6 = (u87) arrayList2.get(i8 - i26);
                        z7 = !(u87Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && u87Var6.P3() == u87Var2.P3() && (Math.abs(u87Var6.k.date - u87Var2.k.date) <= 300 || cw1Var.g4 == 9);
                        if (z7) {
                            if (u87Var2.z3() || u87Var6.z3()) {
                                p87Var = u7;
                                if (u87Var2.z3() && u87Var6.z3() && Math.abs(u87Var2.k.fwd_from.date - u87Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = u87Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = u87Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && u87Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (vh3.n(u87Var6.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (vh3.n(u87Var6.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (cw1Var.e != null) {
                                    long a12 = u87Var6.a1();
                                    equals = (a12 != u87Var2.a1() || u87Var2.z3() || u87Var6.z3()) ? false : true;
                                    if (!z6 && equals && a12 < 0 && cw1Var.e.megagroup && cw1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && cw1Var.U7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = u87Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) cw1Var).currentAccount;
                                            z14 = false;
                                            j2 = u87.c2(i12, u87Var2.k, true, false);
                                            p87Var = u7;
                                        } else {
                                            z14 = false;
                                            p87Var = u7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = u87Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) cw1Var).currentAccount;
                                            j3 = u87.c2(i11, u87Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        p87Var = u7;
                                    }
                                    z7 = equals;
                                    if (vh3.n(u87Var6.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    p87Var = u7;
                                    if (mhc.D(cw1Var.f) || mhc.B(cw1Var.f)) {
                                        if (!u87Var2.Y3() && !u87Var6.Y3()) {
                                        }
                                        z7 = false;
                                        if (vh3.n(u87Var6.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (cw1Var.g4 == 7) {
                                        }
                                        if (vh3.n(u87Var6.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (vh3.n(u87Var6.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (vh3.n(u87Var6.k.guestchat_via_from) != vh3.n(u87Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (oe2.T(cw1Var.e) && cw1Var.e.megagroup && u87Var2.a1() <= 0 && (messageFwdHeader = u87Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = u87Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            u87Var2.h6(false);
                            p87 p87Var2 = p87Var;
                            if (p87Var != null) {
                                ArrayList arrayList8 = p87Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((u87) arrayList8.get(i27)).h6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (cw1Var.pb) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (p87Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    md2Var.setShowTopic(z11);
                                    md2Var.z3(u87Var2, p87Var2, z9, z10, z8, z19);
                                    md2Var.setSpoilersSuppressed(cw1Var.A0.getScrollState() != 0);
                                    md2Var.setHighlighted(cw1Var.e8 == Integer.MAX_VALUE && u87Var2.f1() == cw1Var.e8);
                                    if (md2Var.A6) {
                                        if (cw1Var.i8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            md2Var.w3(true, cw1Var.l8, cw1Var.i8, cw1Var.g8 || currentTimeMillis - cw1Var.h8 < 200);
                                            if (cw1Var.g8) {
                                                cw1Var.h8 = currentTimeMillis;
                                            }
                                            cw1Var.g8 = false;
                                        } else {
                                            Integer num = cw1Var.j8;
                                            if (num != null) {
                                                md2Var.u3(num.intValue());
                                            } else {
                                                byte[] bArr = cw1Var.k8;
                                                if (bArr != null) {
                                                    md2Var.s3(bArr);
                                                }
                                            }
                                        }
                                        if (cw1Var.e8 != Integer.MAX_VALUE) {
                                            cw1Var.Dc();
                                        }
                                        indexOf = arrayList3.indexOf(u87Var2);
                                        if (indexOf != -1) {
                                            if (u87Var2.D == 5 && (rVar = cw1Var.q3) != null && rVar.getTextureView() != null) {
                                                jn1 jn1Var = cw1Var.I7;
                                                if (jn1Var != null) {
                                                    pl.r(jn1Var);
                                                    cw1Var.I7 = null;
                                                }
                                                md2Var.getViewTreeObserver().addOnPreDrawListener(new ju1(this, md2Var, (byte) 0));
                                            } else if ((u87Var2.N2() && !u87Var2.J2()) || ((q87Var = u87Var2.N1) != null && q87Var.h)) {
                                                if (!u87Var2.N1.h || (os1Var = cw1Var.a0) == null || os1Var.M0 == null) {
                                                    md2Var.getViewTreeObserver().addOnPreDrawListener(new ju1(this, md2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) cw1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) cw1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) cw1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        at1 at1Var = cw1Var.D1;
                                                        int currentHeight = measuredHeight + (at1Var != null ? at1Var.getCurrentHeight() : 0);
                                                        ls1 ls1Var = cw1Var.E1;
                                                        int currentHeight2 = currentHeight + (ls1Var != null ? ls1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) cw1Var).inPreviewMode;
                                                        i10 = (z12 ? pl.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + cw1Var.S9;
                                                    float height = cw1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    ua7 ua7Var = cw1Var.a0.M0;
                                                    Rect rect = ua7Var.y0;
                                                    if (!ua7Var.u0) {
                                                        ua7Var.r = true;
                                                        ua7Var.u0 = true;
                                                        la7 la7Var = ua7Var.X;
                                                        if (la7Var != null) {
                                                            la7Var.invalidate();
                                                        }
                                                        d02 d02Var = ua7Var.W;
                                                        if (d02Var != null) {
                                                            d02Var.invalidate();
                                                        }
                                                        if (ua7Var.Q != null) {
                                                            ua7Var.v0 = md2Var;
                                                            md2Var.setVisibility(4);
                                                            ua7Var.w0 = f;
                                                            ua7Var.x0 = height;
                                                            md2 md2Var2 = ua7Var.Q;
                                                            md2 md2Var3 = ua7Var.v0;
                                                            md2Var2.i6 = md2Var3.i6;
                                                            md2Var2.r6 = md2Var3.r6;
                                                            md2Var2.k6 = md2Var3.k6;
                                                            md2Var2.m6 = md2Var3.m6;
                                                            md2Var2.o6 = md2Var3.o6;
                                                            md2Var2.q6 = md2Var3.q6;
                                                            md2Var2.z3(md2Var.getMessageObject(), null, md2Var.K2(), md2Var.L2(), md2Var.C2(), false);
                                                            td2 transitionParams = ua7Var.Q.getTransitionParams();
                                                            transitionParams.h = ua7Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (ua7Var.Q.getTransitionParams().E0.left == ua7Var.Q.getBackgroundDrawableLeft() && rect2.top == ua7Var.Q.getBackgroundDrawableTop() && rect2.bottom == ua7Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(ua7Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(ua7Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (md2Var.getMessageObject().P3()) {
                                                                    rect.left = -(ua7Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = ua7Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = ua7Var.Q.Gc;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        ua7Var.c(new fa7(ua7Var, b), false);
                                                        ua7Var.F.invalidate();
                                                        es7.f(ua7Var.c).n(ua7Var, es7.v3);
                                                    }
                                                    cw1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            os1 os1Var2 = cw1Var.a0;
                                            Runnable runnable = os1Var2.g0;
                                            if (runnable != null) {
                                                pl.r(runnable);
                                                z13 = true;
                                                os1Var2.h0 = true;
                                                os1Var2.g0.run();
                                                os1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            cw1Var.a0.Q0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(u87Var2.F0())) {
                                            hashMap.remove(u87Var2.F0());
                                            zr1Var = cw1Var.B0;
                                            if (zr1Var != null) {
                                                ob2 ob2Var = cw1Var.h1;
                                                zr1Var.O = pd9Var;
                                                zr1Var.P = ob2Var;
                                                r15 = 0;
                                                zr1Var.N = false;
                                                if (md2Var.Eb) {
                                                    md2Var.Eb = r15;
                                                    md2Var.setVisibility(r15);
                                                }
                                                cw1Var.Vb(md2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (md2Var.Eb) {
                                        }
                                        cw1Var.Vb(md2Var);
                                    }
                                    if (cw1Var.g4 == 7 && cw1Var.J3 != null && (str2 = cw1Var.I3) != null) {
                                        md2Var.v3(str2);
                                    }
                                    if (cw1Var.e8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(u87Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(u87Var2.F0());
                                        zr1Var = cw1Var.B0;
                                        if (zr1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (md2Var.Eb) {
                                    }
                                    cw1Var.Vb(md2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            md2Var.setShowTopic(z11);
                            md2Var.z3(u87Var2, p87Var2, z9, z10, z8, z19);
                            md2Var.setSpoilersSuppressed(cw1Var.A0.getScrollState() != 0);
                            md2Var.setHighlighted(cw1Var.e8 == Integer.MAX_VALUE && u87Var2.f1() == cw1Var.e8);
                            if (md2Var.A6) {
                            }
                            if (cw1Var.g4 == 7) {
                                md2Var.v3(str2);
                            }
                            if (cw1Var.e8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(u87Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (md2Var.Eb) {
                            }
                            cw1Var.Vb(md2Var);
                        }
                    }
                    p87Var = u7;
                    if (oe2.T(cw1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    u87Var2.h6(false);
                    p87 p87Var22 = p87Var;
                    if (p87Var != null) {
                    }
                    if (cw1Var.pb) {
                    }
                    z11 = true;
                    md2Var.setShowTopic(z11);
                    md2Var.z3(u87Var2, p87Var22, z9, z10, z8, z19);
                    md2Var.setSpoilersSuppressed(cw1Var.A0.getScrollState() != 0);
                    md2Var.setHighlighted(cw1Var.e8 == Integer.MAX_VALUE && u87Var2.f1() == cw1Var.e8);
                    if (md2Var.A6) {
                    }
                    if (cw1Var.g4 == 7) {
                    }
                    if (cw1Var.e8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(u87Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (md2Var.Eb) {
                    }
                    cw1Var.Vb(md2Var);
                }
                z3 = false;
                md2Var.t6 = z3;
                i5 = cw1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                md2Var.w6 = j;
                if (i5 == 7) {
                }
                md2Var.x6 = mhc.B(cw1Var.f);
                md2Var.y6 = cw1Var.g4 == 2;
                md2Var.Z6 = cw1Var.R7();
                md2Var.a7 = cw1Var.e8();
                md2Var.b7 = cw1Var.d8();
                md2Var.c7 = cw1Var.m7();
                md2Var.d7 = cw1Var.n7();
                if (u87Var2.r4()) {
                }
                int i212 = i + 2;
                if (u7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (u87Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                p87Var = u7;
                if (oe2.T(cw1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                u87Var2.h6(false);
                p87 p87Var222 = p87Var;
                if (p87Var != null) {
                }
                if (cw1Var.pb) {
                }
                z11 = true;
                md2Var.setShowTopic(z11);
                md2Var.z3(u87Var2, p87Var222, z9, z10, z8, z19);
                md2Var.setSpoilersSuppressed(cw1Var.A0.getScrollState() != 0);
                md2Var.setHighlighted(cw1Var.e8 == Integer.MAX_VALUE && u87Var2.f1() == cw1Var.e8);
                if (md2Var.A6) {
                }
                if (cw1Var.g4 == 7) {
                }
                if (cw1Var.e8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(u87Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (md2Var.Eb) {
                }
                cw1Var.Vb(md2Var);
            }
        }
        z2 = false;
        md2Var.s6 = z2;
        if (cw1Var.g4 == 0) {
        }
        z3 = false;
        md2Var.t6 = z3;
        i5 = cw1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        md2Var.w6 = j;
        if (i5 == 7) {
        }
        md2Var.x6 = mhc.B(cw1Var.f);
        md2Var.y6 = cw1Var.g4 == 2;
        md2Var.Z6 = cw1Var.R7();
        md2Var.a7 = cw1Var.e8();
        md2Var.b7 = cw1Var.d8();
        md2Var.c7 = cw1Var.m7();
        md2Var.d7 = cw1Var.n7();
        if (u87Var2.r4()) {
        }
        int i2122 = i + 2;
        if (u7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (u87Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        p87Var = u7;
        if (oe2.T(cw1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        u87Var2.h6(false);
        p87 p87Var2222 = p87Var;
        if (p87Var != null) {
        }
        if (cw1Var.pb) {
        }
        z11 = true;
        md2Var.setShowTopic(z11);
        md2Var.z3(u87Var2, p87Var2222, z9, z10, z8, z19);
        md2Var.setSpoilersSuppressed(cw1Var.A0.getScrollState() != 0);
        md2Var.setHighlighted(cw1Var.e8 == Integer.MAX_VALUE && u87Var2.f1() == cw1Var.e8);
        if (md2Var.A6) {
        }
        if (cw1Var.g4 == 7) {
        }
        if (cw1Var.e8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(u87Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (md2Var.Eb) {
        }
        cw1Var.Vb(md2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [cr0, hu1] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        iu1 iu1Var;
        int i4;
        View view2;
        int i5;
        cw1 cw1Var = this.R;
        if (i == 0) {
            i5 = ((e) cw1Var).currentAccount;
            md2 md2Var = new md2(this.h, i5, true, cw1Var.bb, cw1Var.Da);
            md2Var.setResourcesProvider(cw1Var.Da);
            mv1 mv1Var = cw1Var.od;
            if (mv1Var == null) {
                mv1Var = new mv1(cw1Var);
                cw1Var.od = mv1Var;
            }
            md2Var.setDelegate(mv1Var);
            md2Var.nc = cw1Var.Ic;
            view = md2Var;
            if (cw1Var.h == null) {
                md2Var.setAllowAssistant(true);
                view = md2Var;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                cu1 cu1Var = new cu1(cw1Var.Da, context, true);
                cu1Var.setInvalidateColors(true);
                cu1Var.setDelegate(new gu1(this));
                view = cu1Var;
            } else {
                if (i == 2) {
                    sg2 sg2Var = new sg2(context, cw1Var.Da);
                    view2 = sg2Var;
                    if (!cw1Var.T7()) {
                        uub.X(sg2Var.getTextView(), wtb.wf, cw1Var.Da);
                        uub.x(sg2Var.getBackgroundLayout(), sg2Var.getBackgroundLayout().getBackground(), wtb.xf, cw1Var.Da, PorterDuff.Mode.MULTIPLY);
                        view2 = sg2Var;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) cw1Var).currentAccount;
                        ?? hu1Var = new hu1(this, context, i4, cw1Var.Da);
                        hu1Var.setDelegate(new se1((Object) this, (byte) 11));
                        iu1Var = hu1Var;
                    } else if (i == 4) {
                        view2 = new rc2(context, cw1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) cw1Var).currentAccount;
                        view2 = new ghc(i3, cw1Var.Da, context);
                    } else if (i == 7) {
                        view2 = new fm1(cw1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) cw1Var).currentAccount;
                        iu1Var = new iu1(this, context, i2, cw1Var.Da);
                    } else if (i == 10) {
                        ud2 ud2Var = new ud2(context, cw1Var.Da);
                        mv1 mv1Var2 = cw1Var.od;
                        if (mv1Var2 == null) {
                            mv1Var2 = new mv1(cw1Var);
                            cw1Var.od = mv1Var2;
                        }
                        ud2Var.setDelegate(mv1Var2);
                        view2 = ud2Var;
                    } else {
                        view = null;
                    }
                    view = iu1Var;
                }
                view = view2;
            }
        }
        return x07.h(view, view, -1, -2);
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
        String W1;
        lg7 lg7Var;
        cw1 cw1Var = this.R;
        View view = pd9Var.a;
        if ((view instanceof md2) || (view instanceof fm1)) {
            cw1Var.P7();
        }
        boolean z8 = view instanceof md2;
        boolean z9 = true;
        if (z8) {
            md2 md2Var = (md2) view;
            u87 messageObject = md2Var.getMessageObject();
            md2Var.Z6 = cw1Var.R7();
            md2Var.a7 = cw1Var.e8();
            md2Var.b7 = cw1Var.d8();
            md2Var.c7 = cw1Var.m7();
            md2Var.d7 = cw1Var.n7();
            md2Var.K3(-1, true, false);
            u87 u87Var = cw1Var.V3;
            if (u87Var != null && u87Var.T(messageObject)) {
                md2Var.K3(cw1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.H2() && (W1 = messageObject.W1()) != null && (lg7Var = (lg7) cw1Var.getMessagesController().E3.get(W1.replace("️", ""))) != null) {
                MediaController mediaController = cw1Var.getMediaController();
                k5 accountInstance = cw1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new tg((Object) mediaController, (Object) lg7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.h6(false)) {
                md2Var.z3(messageObject, md2Var.getCurrentMessagesGroup(), md2Var.K2(), md2Var.L2(), md2Var.C2(), md2Var.G2());
            } else {
                p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((u87) arrayList.get(i)).h6(false);
                    }
                }
            }
            aVar = ((e) cw1Var).actionBar;
            if (aVar.B() || cw1Var.b8()) {
                cw1Var.g8 = false;
                cw1Var.h8 = 0L;
                cw1Var.i8 = null;
                ArrayList arrayList2 = cw1Var.p4;
                md2Var.m3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = u87.B0(messageObject.k) == cw1Var.l6 ? 0 : 1;
                if (cw1Var.o6[i2].indexOfKey(messageObject.f1()) >= 0) {
                    cw1Var.Gb(messageObject, md2Var, i2, false);
                    z3 = true;
                } else {
                    md2Var.setDrawSelectionBackground(false);
                    md2Var.o3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                md2Var.setDrawSelectionBackground(false);
                md2Var.o3(false, false, false);
                md2Var.m3(false, false);
                z5 = false;
                z4 = false;
            }
            md2Var.n3(!z4, z4 && z5);
            if (cw1Var.g4 != 7 || cw1Var.J3 == null || (str = cw1Var.I3) == null) {
                rs1 rs1Var = cw1Var.g3;
                if (rs1Var != null && rs1Var.getVisibility() == 0) {
                    if (cw1Var.getMediaDataController().c1[u87.B0(messageObject.k) == cw1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.f1()) >= 0 && cw1Var.getMediaDataController().e1 != null) {
                        md2Var.v3(cw1Var.getMediaDataController().e1);
                    }
                }
                md2Var.v3(null);
            } else {
                md2Var.v3(str);
            }
            z6 = ((e) cw1Var).inPreviewMode;
            if (!z6 || !md2Var.A6) {
                if (cw1Var.e8 != Integer.MAX_VALUE) {
                    if (md2Var.getMessageObject() == null || md2Var.getMessageObject().f1() != cw1Var.e8) {
                        if (md2Var.getCurrentMessagesGroup() != null) {
                            p87 currentMessagesGroup2 = md2Var.getCurrentMessagesGroup();
                            int i3 = cw1Var.e8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                u87 u87Var2 = (u87) arrayList3.get(i4);
                                if (u87Var2 == null || u87Var2.f1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    md2Var.setHighlighted(z7);
                    if (md2Var.A6) {
                        if (cw1Var.i8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!md2Var.w3(true, cw1Var.l8, cw1Var.i8, cw1Var.g8 || currentTimeMillis - cw1Var.h8 < 200) && cw1Var.f8) {
                                c41.b0(cw1Var).Q(R.raw.error, 36, qf6.M0(2131746149, null)).k(true);
                            }
                            cw1Var.f8 = false;
                            if (cw1Var.g8) {
                                cw1Var.h8 = currentTimeMillis;
                            }
                            cw1Var.g8 = false;
                        } else {
                            Integer num = cw1Var.j8;
                            if (num != null) {
                                md2Var.u3(num.intValue());
                            } else {
                                byte[] bArr = cw1Var.k8;
                                if (bArr != null) {
                                    md2Var.s3(bArr);
                                }
                            }
                        }
                    }
                    if (cw1Var.e8 != Integer.MAX_VALUE) {
                        cw1Var.Dc();
                    }
                }
                z7 = false;
                md2Var.setHighlighted(z7);
                if (md2Var.A6) {
                }
                if (cw1Var.e8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof fm1) {
            fm1 fm1Var = (fm1) view;
            fm1Var.f0 = cw1Var.R7();
            fm1Var.j0 = cw1Var.e8();
            cw1Var.d8();
            cw1Var.m7();
            fm1Var.k0 = cw1Var.n7();
        } else if (view instanceof sg2) {
            ((sg2) view).getTextView().setTranslationX(cw1Var.n7() / 2.0f);
        }
        int b = pd9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        u87 u87Var3 = (u87) (this.M ? this.N : this.O ? this.Q : cw1Var.M6).get(b - i5);
        if (u87Var3 == null || (message = u87Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) cw1Var).inPreviewMode;
        if (!z && cw1Var.g4 == 0 && !u87.R4(u87Var3.k) && !u87Var3.h4()) {
            int i6 = cw1Var.D6 - 1;
            cw1Var.D6 = i6;
            if (i6 <= 0) {
                cw1Var.D6 = 0;
                cw1Var.E6 = true;
                cw1Var.lc(false);
            } else {
                cw1Var.y1.c(2, i6, true);
            }
            cw1Var.getMessagesController().v3(oe2.T(cw1Var.e) ? cw1Var.e.id : 0L, u87Var3.f1(), cw1Var.l6);
            u87Var3.k.media_unread = false;
        }
        if (z8) {
            md2 md2Var2 = (md2) view;
            z2 = ((e) cw1Var).inPreviewMode;
            if (z2) {
                md2Var2.setHighlighted(true);
            } else {
                md2Var2.r3();
            }
        }
    }
}
