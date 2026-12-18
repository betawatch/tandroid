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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iv1 extends dm9 {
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
    public final /* synthetic */ zw1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public iv1(zw1 zw1Var, Context context) {
        this.U = zw1Var;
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
        TLRPC.User user = zw1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final void F(boolean z) {
        zw1 zw1Var = this.U;
        if (muc.w(zw1Var.f)) {
            if (z) {
                zw1Var.yd = true;
            }
            if (this.M < 0 || I()) {
                return;
            }
            super.s(this.M);
            N();
        }
    }

    public final ArrayList G() {
        return this.P ? this.Q : this.R ? this.T : this.U.P6;
    }

    public final void H(ug7 ug7Var) {
        zw1 zw1Var = this.U;
        int childCount = zw1Var.D0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zw1Var.D0.getChildAt(i);
            if (childAt instanceof bf2) {
                bf2 bf2Var = (bf2) childAt;
                if (bf2Var.getMessageObject() == ug7Var) {
                    bf2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        zw1 zw1Var = this.U;
        return muc.x(zw1Var.f) && zw1Var.c() == 0 && !zw1Var.yd && zw1Var.j4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        zw1 zw1Var = this.U;
        ArrayList arrayList = zw1Var.P6;
        if (g31.a) {
            pj4.b("notify data set changed fragmentOpened=" + zw1Var.j6);
        }
        if (z && zw1Var.j6) {
            ln9 itemAnimator = zw1Var.D0.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            zw1Var.D0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            ug7 ug7Var = (ug7) arrayList.get(size);
            if (ug7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = ug7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = zw1Var.X6;
        if ((zArr[0] && (zw1Var.g7 == 0 || zArr[1])) || z2) {
            z3 = ((e) zw1Var).fragmentBeginToShow;
            zw1Var.d5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        ug7 messageObject;
        if (g31.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            le9.s(z ? " with thanos effect" : "", sb);
        }
        zw1 zw1Var = this.U;
        z2 = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (z2) {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            xs1Var.setItemAnimator(null);
        }
        if (z && zw1Var.E0 != null) {
            ln9 itemAnimator2 = zw1Var.D0.getItemAnimator();
            zs1 zs1Var2 = zw1Var.E0;
            if (itemAnimator2 == zs1Var2) {
                co9 N = zw1Var.D0.N(i);
                if (N == null) {
                    zs1Var2.getClass();
                } else {
                    zs1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof bf2) && (messageObject = ((bf2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        zw1 zw1Var = this.U;
        ArrayList arrayList = zw1Var.P6;
        if (zw1Var.F0 == null || this.P || this.R) {
            return;
        }
        int i3 = 0;
        if (!zw1Var.U4 && zw1Var.f8 != null) {
            int childCount = zw1Var.D0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = zw1Var.D0.getChildAt(i4);
                if (childAt instanceof bf2) {
                    ug7 messageObject = ((bf2) childAt).getMessageObject();
                    ug7 ug7Var = zw1Var.f8;
                    if (messageObject == ug7Var) {
                        if (arrayList.indexOf(ug7Var) >= 0) {
                            i2 = arrayList.indexOf(zw1Var.f8) + this.N;
                            i3 = zw1Var.n7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            zw1Var.F0.g1(i2, i3);
        }
    }

    public final bf2 M(ug7 ug7Var, boolean z, boolean z2) {
        zw1 zw1Var = this.U;
        if (z) {
            int childCount = zw1Var.D0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = zw1Var.D0.getChildAt(i);
                if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    if (bf2Var.getMessageObject() == ug7Var && TextUtils.equals(bf2Var.F5, bf2Var.W5.k.post_author)) {
                        bf2Var.D3(ug7Var, bf2Var.getCurrentMessagesGroup(), bf2Var.M2(), bf2Var.N2(), bf2Var.D2(), bf2Var.H2());
                        return bf2Var;
                    }
                }
                i++;
                ug7Var = ug7Var;
            }
        }
        ug7 ug7Var2 = ug7Var;
        int indexOf = (this.P ? this.Q : this.R ? this.T : zw1Var.P6).indexOf(ug7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.N + indexOf);
            return null;
        }
        int i2 = zw1.Vd;
        zw1.Vd = i2 + 1;
        ug7Var2.m1 = i2;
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
        zw1 zw1Var = this.U;
        boolean[] zArr = zw1Var.X6;
        this.r = 0;
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : zw1Var.P6;
        if (zw1Var.j4 == 3 && zw1Var.vb) {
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
            TLRPC.User user4 = zw1Var.f;
            if (user4 != null && !muc.v(user4) && !muc.B(zw1Var.f)) {
                TLRPC.PeerSettings B13 = zw1Var.getMessagesController().B1(zw1Var.f.id);
                int i4 = huc.U;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !ep7.K2(zw1Var.f) && zw1Var.j4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.H = i5;
                    return;
                }
            }
            if (muc.B(zw1Var.f) || ((user = zw1Var.f) != null && user.bot && !ep7.K2(user) && zw1Var.j4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.R) {
            boolean[] zArr2 = zw1Var.Z6;
            if (((!zArr2[0] || (zw1Var.g7 != 0 && !zArr2[1])) && !zw1Var.a7) || zw1Var.Ib) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.J = i7;
                int i8 = this.r;
                this.N = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.O = size;
                user2 = zw1Var.f;
                if (user2 != null && !muc.v(user2) && !muc.B(zw1Var.f)) {
                    B1 = zw1Var.getMessagesController().B1(zw1Var.f.id);
                    int i9 = huc.U;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !ep7.K2(zw1Var.f) && zw1Var.j4 == 0 && zArr[0])) {
                        B12 = zw1Var.getMessagesController().B1(zw1Var.f.id);
                        i2 = B12.name_change_date;
                        if (i2 != 0) {
                            int i10 = B12.photo_change_date;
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
                                i = zw1Var.j4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !bh9.g(zw1Var.i4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.R ? !(zArr[0] && (zw1Var.g7 == 0 || zArr[1])) && (cm.R1() || zw1Var.y4 || zw1Var.f != null) : !this.S) {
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
                        if (B12.photo_change_date != 0) {
                            int i17 = this.r;
                            this.r = i17 + 1;
                            this.K = i17;
                        }
                        int i132 = this.r;
                        this.r = i132 + 1;
                        this.H = i132;
                        i = zw1Var.j4;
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
                if ((!muc.B(zw1Var.f) || ((user3 = zw1Var.f) != null && user3.bot && !ep7.K2(user3) && zw1Var.j4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = zw1Var.j4;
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
        user2 = zw1Var.f;
        if (user2 != null) {
            B1 = zw1Var.getMessagesController().B1(zw1Var.f.id);
            int i92 = huc.U;
            if (B1 != null) {
                B12 = zw1Var.getMessagesController().B1(zw1Var.f.id);
                i2 = B12.name_change_date;
                if (i2 != 0) {
                }
                if (B12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.H = i1322;
                i = zw1Var.j4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.R) {
                }
            }
        }
        if (!muc.B(zw1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = zw1Var.j4;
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

    @Override // gn9
    public final int b() {
        this.y = -5;
        zw1 zw1Var = this.U;
        cu6 cu6Var = zw1Var.z8;
        if (zw1Var.h6.get(zw1Var.v4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = zw1Var.f;
        if (user == null || !user.bot || zw1Var.j4 != 0 || ((cu6Var.m() <= 0 || (((TL_bots.BotInfo) cu6Var.f(zw1Var.f.id)).description == null && ((TL_bots.BotInfo) cu6Var.f(zw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) cu6Var.f(zw1Var.f.id)).description_document == null)) && !muc.B(zw1Var.f) && !muc.w(zw1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // gn9
    public final long c(int i) {
        zw1 zw1Var = this.U;
        if (zw1Var.h6.get(zw1Var.v4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.P ? this.Q : this.R ? this.T : zw1Var.P6;
        if (i >= this.N && i < this.O) {
            return ((ug7) arrayList.get(i - r1)).m1;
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

    @Override // gn9
    public final int d(int i) {
        zw1 zw1Var = this.U;
        if (zw1Var.h6.get(zw1Var.v4, 0) != 0 && i == this.y) {
            ed2 ed2Var = ed2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            ed2 ed2Var2 = ed2.a;
            return 1;
        }
        int i2 = this.N;
        if (i >= i2 && i < this.O) {
            return ed2.c((ug7) (this.P ? this.Q : this.R ? this.T : zw1Var.P6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            ed2 ed2Var3 = ed2.a;
            return 3;
        }
        if (i == this.H) {
            ed2 ed2Var4 = ed2.a;
            return 6;
        }
        if (i == this.L || i == this.K) {
            ed2 ed2Var5 = ed2.a;
            return 7;
        }
        if (i == this.M) {
            ed2 ed2Var6 = ed2.a;
            return 8;
        }
        ed2 ed2Var7 = ed2.a;
        return 4;
    }

    @Override // dm9, gn9
    public final void f() {
        J(false);
    }

    @Override // dm9, gn9
    public final void g(int i) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item changed " + i);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        if (!z || zw1Var.f1) {
            zw1Var.D0.setItemAnimator(null);
        } else {
            ln9 itemAnimator = zw1Var.D0.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // dm9, gn9
    public final void i(int i) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item inserted " + i);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (z) {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            xs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // gn9
    public final void j(int i, int i2) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item moved" + i + ":" + i2);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (z) {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            xs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // dm9, gn9
    public final void m(int i, int i2) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item range changed " + i + ":" + i2);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (z) {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            xs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // dm9, gn9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        zw1 zw1Var = this.U;
        ArrayList arrayList = zw1Var.P6;
        if (g31.a) {
            pj4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (z) {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            xs1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            ug7 ug7Var = (ug7) arrayList.get(i3 - i4);
            ug7 ug7Var2 = (ug7) arrayList.get((i3 - this.N) - 1);
            if ((zw1Var.e != null && ug7Var.a1() == ug7Var2.a1()) || (zw1Var.f != null && ug7Var.T3() == ug7Var2.T3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // dm9, gn9
    public final void q(int i, int i2) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item range removed" + i + ":" + i2);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (z) {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            xs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // dm9, gn9
    public final void s(int i) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item removed " + i);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (z) {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            xs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.a5.containsKey(java.lang.Integer.valueOf(((ug7) r8.get(0)).f1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.E0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (ug7.C1(r5.k.peer_id) == ug7.C1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.U1() == r5.U1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (ug7.C1(r8) == ug7.C1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (ug7.C1(r5.k.peer_id) == ug7.C1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.U1() == r5.U1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (ug7.C1(r11) == ug7.C1(r5.k.fwd_from.from_id)) goto L257;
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        ds0 ds0Var;
        int i2;
        int i3;
        int i4;
        ug7 ug7Var;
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
        pg7 pg7Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        zs1 zs1Var;
        qg7 qg7Var;
        ot1 ot1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z12;
        boolean z13;
        s sVar;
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
        View view = co9Var.a;
        zw1 zw1Var = this.U;
        cu6 cu6Var = zw1Var.z8;
        ArrayList arrayList3 = zw1Var.N4;
        HashMap hashMap = zw1Var.O4;
        if (i == this.x || i == this.y) {
            ds0 ds0Var2 = (ds0) view;
            if (muc.B(zw1Var.f)) {
                ds0Var = ds0Var2;
                ds0Var.b(false, 0L, on6.M0(2131745871, null), null, null, null);
            } else {
                TLRPC.User user = zw1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = cu6Var.m() != 0 ? (TL_bots.BotInfo) cu6Var.f(zw1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && muc.v(zw1Var.f) && (userFull = zw1Var.w8) != null && userFull.bot_manager_id != 0 && zw1Var.f.bot_can_edit;
                    TLRPC.User user2 = zw1Var.f;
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
                        i2 = ((e) zw1Var).currentAccount;
                        str = gl3.k(i2, zw1Var.w8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    ds0Var = ds0Var2;
                    ds0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    ds0Var = ds0Var2;
                    ds0Var.b(false, 0L, on6.M0(2131743139, null), null, null, null);
                }
            }
            zw1Var.Tc(ds0Var);
            return;
        }
        if (i == this.M) {
            ((nq0) view).setDialogId(zw1Var.a());
            return;
        }
        if (i == this.H) {
            huc hucVar = (huc) view;
            TLRPC.EncryptedChat encryptedChat = zw1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : zw1Var.a();
            hucVar.b(a, zw1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.J || i == this.I) {
            ((ge2) view).setProgressVisible(zw1Var.e7 > 1);
            return;
        }
        if (i == this.L) {
            if (zw1Var.getMessagesController().B1(zw1Var.a()) != null) {
                ((hn1) view).setCustomText(on6.a0(null, null, 2131751753, on6.N(zw1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.K) {
            if (zw1Var.getMessagesController().B1(zw1Var.a()) != null) {
                ((hn1) view).setCustomText(on6.a0(null, null, 2131751752, on6.N(zw1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            hn1 hn1Var = (hn1) view;
            zw1Var.c6();
            hn1Var.setMessageObject(zw1Var.a4);
            int i15 = zw1Var.j4;
            if (i15 == 3) {
                hn1Var.setCustomText(on6.M0(2131745498, null));
            } else if (i15 == 5) {
                hn1Var.setCustomText(on6.M0(2131752646, null));
            } else if (i15 == 9) {
                hn1Var.setCustomText(on6.M0(2131742312, null));
            }
            hn1Var.setAlpha(1.0f);
            hn1Var.setSpoilersSuppressed(zw1Var.D0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            hn1 hn1Var2 = (hn1) view;
            zw1Var.d6();
            hn1Var2.setMessageObject(zw1Var.b4);
            hn1Var2.setCustomText(on6.M0(2131742313, null));
            hn1Var2.setAlpha(1.0f);
            hn1Var2.setSpoilersSuppressed(zw1Var.D0.getScrollState() != 0);
            return;
        }
        int i16 = this.N;
        if (i < i16 || i >= this.O) {
            return;
        }
        ArrayList arrayList4 = this.P ? this.Q : this.R ? this.T : zw1Var.P6;
        ug7 ug7Var2 = (ug7) arrayList4.get(i - i16);
        if (!(view instanceof bf2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof hn1)) {
                if (view instanceof mi2) {
                    mi2 mi2Var = (mi2) view;
                    mi2Var.setText(on6.M0(2131743360, null));
                    mi2Var.getTextView().setTranslationX(zw1Var.s7() / 2.0f);
                    if (zw1Var.Z7 != 0) {
                        zw1Var.Z7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((ug7Var2 == null || !ug7Var2.l0) && (i4 = (i3 = i + 1) - this.N) >= 0 && i4 < arrayList5.size()) {
                ug7 ug7Var3 = (ug7) arrayList5.get(i3 - this.N);
                if (ug7Var3 == null || !ug7Var3.l0) {
                    ug7Var = ug7Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.N;
                    ug7Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (ug7) arrayList5.get(i17 - this.N);
                }
                z = ug7Var == null || !(ug7Var2 == null || ug7Var.b2() == ug7Var2.b2());
            } else {
                z = false;
            }
            hn1 hn1Var3 = (hn1) view;
            hn1Var3.H = zw1Var.V7();
            hn1Var3.L = zw1Var.i8();
            hn1Var3.M = zw1Var.s7();
            hn1Var3.I = dg2.c0(zw1Var.e);
            hn1Var3.J = dg2.p0(zw1Var.e);
            hn1Var3.K = muc.w(zw1Var.f);
            boolean z17 = hn1Var3.N != z;
            hn1Var3.N = z;
            hn1Var3.d0(ug7Var2, z17);
            hn1Var3.setAlpha(1.0f);
            hn1Var3.setShowTopic(true);
            hn1Var3.setSpoilersSuppressed(zw1Var.D0.getScrollState() != 0);
            return;
        }
        bf2 bf2Var = (bf2) view;
        pg7 y7 = zw1Var.y7(ug7Var2);
        bf2Var.l6 = zw1Var.e != null || muc.D(zw1Var.f) || muc.B(zw1Var.f) || zw1Var.j4 == 7;
        bf2Var.y.a(false, false);
        bf2Var.m6 = muc.w(zw1Var.f);
        bf2Var.y6 = zw1Var.f8();
        int i19 = zw1Var.j4;
        bf2Var.n6 = i19 == 3;
        bf2Var.o6 = i19 == 3 && zw1Var.vb;
        TLRPC.User user3 = zw1Var.f;
        bf2Var.p6 = user3 != null && user3.bot;
        bf2Var.q6 = dg2.T(zw1Var.e) && zw1Var.e.megagroup;
        bf2Var.r6 = dg2.c0(zw1Var.e);
        bf2Var.s6 = dg2.p0(zw1Var.e);
        bf2Var.t6 = dg2.c0(zw1Var.e) && zw1Var.A4 && zw1Var.c() == 1;
        bf2Var.u6 = (zw1Var.v4 != 0 || (bf2Var.r6 && zw1Var.A4)) && !bf2Var.s6;
        int i20 = zw1Var.j4;
        if (i20 != 1 && i20 != 9 && dg2.T(zw1Var.e)) {
            TLRPC.Chat chat = zw1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                bf2Var.v6 = z2;
                if (zw1Var.j4 == 0) {
                    if (!zw1Var.a5.containsKey(Integer.valueOf(ug7Var2.f1()))) {
                        if (y7 != null) {
                            ArrayList arrayList6 = y7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    bf2Var.w6 = z3;
                    i5 = zw1Var.j4;
                    if (i5 != 1 || i5 == 9 || (chatFull = zw1Var.v8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    bf2Var.z6 = j;
                    if (i5 == 7 || zw1Var.g4 != 1) {
                        bf2Var.A6 = muc.B(zw1Var.f);
                    } else {
                        bf2Var.A6 = muc.A(ug7.B0(ug7Var2.k));
                    }
                    bf2Var.B6 = zw1Var.j4 == 2;
                    bf2Var.e7 = zw1Var.V7();
                    bf2Var.f7 = zw1Var.i8();
                    bf2Var.g7 = zw1Var.h8();
                    bf2Var.h7 = zw1Var.r7();
                    bf2Var.i7 = zw1Var.s7();
                    if (ug7Var2.v4()) {
                        cm.L(bf2Var, new vc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (y7 != null) {
                        ArrayList arrayList7 = y7.e;
                        mg7 d2 = y7.d(ug7Var2);
                        int i22 = -100;
                        if (d2 == null) {
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (y7.i) {
                            i22 = arrayList7.indexOf(d2) + i + 1;
                            i6 = arrayList7.indexOf(d2) + (i - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                        } else {
                            if ((d2.l & 4) != 0) {
                                i14 = y7.n ? arrayList7.indexOf(d2) + (i - arrayList7.size()) : arrayList7.indexOf(d2) + i + 1;
                                z15 = false;
                                z6 = false;
                            } else {
                                z15 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((d2.l & 8) != 0) {
                                i22 = y7.n ? arrayList7.indexOf(d2) + i + 1 : arrayList7.indexOf(d2) + (i - arrayList7.size());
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
                    if ((ug7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == co9Var.f) {
                        arrayList2 = arrayList;
                        ug7 ug7Var4 = (ug7) arrayList2.get(i6 - this.N);
                        if (ug7Var4.T3() != ug7Var2.T3() || (Math.abs(ug7Var4.k.date - ug7Var2.k.date) > 300 && zw1Var.j4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = ug7Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!ug7Var2.D3() && !ug7Var4.D3()) {
                                    if (zw1Var.e != null) {
                                        long a1 = ug7Var4.a1();
                                        z18 = a1 == ug7Var2.a1();
                                        if (!z4 && z18 && a1 < 0 && zw1Var.e.megagroup && zw1Var.j4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (muc.D(zw1Var.f) || muc.B(zw1Var.f)) {
                                            if (!ug7Var2.c4()) {
                                                if (!ug7Var4.c4()) {
                                                }
                                            }
                                        } else if (zw1Var.j4 == 7) {
                                        }
                                        if (gl3.n(ug7Var4.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (gl3.n(ug7Var4.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                    }
                                } else if (ug7Var2.D3() && ug7Var4.D3() && Math.abs(ug7Var4.k.fwd_from.date - ug7Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = ug7Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = ug7Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (ug7Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (gl3.n(ug7Var4.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (gl3.n(ug7Var4.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                            }
                        } else {
                            i8 = i13;
                        }
                    } else {
                        arrayList2 = arrayList;
                        i8 = i7;
                    }
                    i9 = i8 - this.N;
                    if (i9 >= 0 || i9 >= arrayList2.size()) {
                        z8 = true;
                    } else {
                        ug7 ug7Var5 = (ug7) arrayList2.get(i8 - this.N);
                        if (ug7Var5 != null && ug7Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.N;
                            ug7Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (ug7) arrayList2.get(i24 - this.N);
                        }
                        z8 = ug7Var5 == null || ug7Var5.b2() != ug7Var2.b2();
                    }
                    int i26 = this.N;
                    boolean z19 = i == i26;
                    if (d == co9Var.f) {
                        ug7 ug7Var6 = (ug7) arrayList2.get(i8 - i26);
                        z7 = !(ug7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && ug7Var6.T3() == ug7Var2.T3() && (Math.abs(ug7Var6.k.date - ug7Var2.k.date) <= 300 || zw1Var.j4 == 9);
                        if (z7) {
                            if (ug7Var2.D3() || ug7Var6.D3()) {
                                pg7Var = y7;
                                if (ug7Var2.D3() && ug7Var6.D3() && Math.abs(ug7Var2.k.fwd_from.date - ug7Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = ug7Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = ug7Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && ug7Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (gl3.n(ug7Var6.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (gl3.n(ug7Var6.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (zw1Var.e != null) {
                                    long a12 = ug7Var6.a1();
                                    equals = (a12 != ug7Var2.a1() || ug7Var2.D3() || ug7Var6.D3()) ? false : true;
                                    if (!z6 && equals && a12 < 0 && zw1Var.e.megagroup && zw1Var.j4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && zw1Var.Y7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = ug7Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) zw1Var).currentAccount;
                                            z14 = false;
                                            j2 = ug7.e2(i12, ug7Var2.k, true, false);
                                            pg7Var = y7;
                                        } else {
                                            z14 = false;
                                            pg7Var = y7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = ug7Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) zw1Var).currentAccount;
                                            j3 = ug7.e2(i11, ug7Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        pg7Var = y7;
                                    }
                                    z7 = equals;
                                    if (gl3.n(ug7Var6.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    pg7Var = y7;
                                    if (muc.D(zw1Var.f) || muc.B(zw1Var.f)) {
                                        if (!ug7Var2.c4() && !ug7Var6.c4()) {
                                        }
                                        z7 = false;
                                        if (gl3.n(ug7Var6.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (zw1Var.j4 == 7) {
                                        }
                                        if (gl3.n(ug7Var6.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (gl3.n(ug7Var6.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (gl3.n(ug7Var6.k.guestchat_via_from) != gl3.n(ug7Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (dg2.T(zw1Var.e) && zw1Var.e.megagroup && ug7Var2.a1() <= 0 && (messageFwdHeader = ug7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = ug7Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            ug7Var2.n6(false);
                            pg7 pg7Var2 = pg7Var;
                            if (pg7Var != null) {
                                ArrayList arrayList8 = pg7Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((ug7) arrayList8.get(i27)).n6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (zw1Var.wb) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (pg7Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    bf2Var.setShowTopic(z11);
                                    bf2Var.D3(ug7Var2, pg7Var2, z9, z10, z8, z19);
                                    bf2Var.setSpoilersSuppressed(zw1Var.D0.getScrollState() != 0);
                                    bf2Var.setHighlighted(zw1Var.h8 == Integer.MAX_VALUE && ug7Var2.f1() == zw1Var.h8);
                                    if (bf2Var.D6) {
                                        if (zw1Var.l8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            bf2Var.A3(true, zw1Var.o8, zw1Var.l8, zw1Var.j8 || currentTimeMillis - zw1Var.k8 < 200);
                                            if (zw1Var.j8) {
                                                zw1Var.k8 = currentTimeMillis;
                                            }
                                            zw1Var.j8 = false;
                                        } else {
                                            Integer num = zw1Var.m8;
                                            if (num != null) {
                                                bf2Var.y3(num.intValue());
                                            } else {
                                                byte[] bArr = zw1Var.n8;
                                                if (bArr != null) {
                                                    bf2Var.w3(bArr);
                                                }
                                            }
                                        }
                                        if (zw1Var.h8 != Integer.MAX_VALUE) {
                                            zw1Var.Kc();
                                        }
                                        indexOf = arrayList3.indexOf(ug7Var2);
                                        if (indexOf != -1) {
                                            if (ug7Var2.D == 5 && (sVar = zw1Var.t3) != null && sVar.getTextureView() != null) {
                                                ko1 ko1Var = zw1Var.L7;
                                                if (ko1Var != null) {
                                                    cm.r(ko1Var);
                                                    zw1Var.L7 = null;
                                                }
                                                bf2Var.getViewTreeObserver().addOnPreDrawListener(new gv1(this, bf2Var, (byte) 0));
                                            } else if ((ug7Var2.R2() && !ug7Var2.N2()) || ((qg7Var = ug7Var2.N1) != null && qg7Var.h)) {
                                                if (!ug7Var2.N1.h || (ot1Var = zw1Var.d0) == null || ot1Var.P0 == null) {
                                                    bf2Var.getViewTreeObserver().addOnPreDrawListener(new gv1(this, bf2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) zw1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) zw1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) zw1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        zt1 zt1Var = zw1Var.G1;
                                                        int currentHeight = measuredHeight + (zt1Var != null ? zt1Var.getCurrentHeight() : 0);
                                                        lt1 lt1Var = zw1Var.H1;
                                                        int currentHeight2 = currentHeight + (lt1Var != null ? lt1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) zw1Var).inPreviewMode;
                                                        i10 = (z12 ? cm.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + zw1Var.W9;
                                                    float height = zw1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    ui7 ui7Var = zw1Var.d0.P0;
                                                    Rect rect = ui7Var.B0;
                                                    if (!ui7Var.x0) {
                                                        ui7Var.r = true;
                                                        ui7Var.x0 = true;
                                                        li7 li7Var = ui7Var.a0;
                                                        if (li7Var != null) {
                                                            li7Var.invalidate();
                                                        }
                                                        j12 j12Var = ui7Var.Z;
                                                        if (j12Var != null) {
                                                            j12Var.invalidate();
                                                        }
                                                        if (ui7Var.T != null) {
                                                            ui7Var.y0 = bf2Var;
                                                            bf2Var.setVisibility(4);
                                                            ui7Var.z0 = f;
                                                            ui7Var.A0 = height;
                                                            bf2 bf2Var2 = ui7Var.T;
                                                            bf2 bf2Var3 = ui7Var.y0;
                                                            bf2Var2.l6 = bf2Var3.l6;
                                                            bf2Var2.u6 = bf2Var3.u6;
                                                            bf2Var2.n6 = bf2Var3.n6;
                                                            bf2Var2.p6 = bf2Var3.p6;
                                                            bf2Var2.r6 = bf2Var3.r6;
                                                            bf2Var2.t6 = bf2Var3.t6;
                                                            bf2Var2.D3(bf2Var.getMessageObject(), null, bf2Var.M2(), bf2Var.N2(), bf2Var.D2(), false);
                                                            if2 transitionParams = ui7Var.T.getTransitionParams();
                                                            transitionParams.h = ui7Var.T.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (ui7Var.T.getTransitionParams().E0.left == ui7Var.T.getBackgroundDrawableLeft() && rect2.top == ui7Var.T.getBackgroundDrawableTop() && rect2.bottom == ui7Var.T.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(ui7Var.T.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(ui7Var.T.getBackgroundDrawableTop() - rect2.top);
                                                                if (bf2Var.getMessageObject().T3()) {
                                                                    rect.left = -(ui7Var.T.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = ui7Var.T.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = ui7Var.T.Rc;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        ui7Var.c(new ei7(ui7Var, b), false);
                                                        ui7Var.I.invalidate();
                                                        v18.f(ui7Var.c).n(ui7Var, v18.x3);
                                                    }
                                                    zw1Var.d0.P0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            ot1 ot1Var2 = zw1Var.d0;
                                            Runnable runnable = ot1Var2.j0;
                                            if (runnable != null) {
                                                cm.r(runnable);
                                                z13 = true;
                                                ot1Var2.k0 = true;
                                                ot1Var2.j0.run();
                                                ot1Var2.j0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            zw1Var.d0.T0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(ug7Var2.F0())) {
                                            hashMap.remove(ug7Var2.F0());
                                            zs1Var = zw1Var.E0;
                                            if (zs1Var != null) {
                                                cd2 cd2Var = zw1Var.k1;
                                                zs1Var.O = co9Var;
                                                zs1Var.P = cd2Var;
                                                r15 = 0;
                                                zs1Var.N = false;
                                                if (bf2Var.Nb) {
                                                    bf2Var.Nb = r15;
                                                    bf2Var.setVisibility(r15);
                                                }
                                                zw1Var.cc(bf2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (bf2Var.Nb) {
                                        }
                                        zw1Var.cc(bf2Var);
                                    }
                                    if (zw1Var.j4 == 7 && zw1Var.M3 != null && (str2 = zw1Var.L3) != null) {
                                        bf2Var.z3(str2);
                                    }
                                    if (zw1Var.h8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(ug7Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(ug7Var2.F0());
                                        zs1Var = zw1Var.E0;
                                        if (zs1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (bf2Var.Nb) {
                                    }
                                    zw1Var.cc(bf2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            bf2Var.setShowTopic(z11);
                            bf2Var.D3(ug7Var2, pg7Var2, z9, z10, z8, z19);
                            bf2Var.setSpoilersSuppressed(zw1Var.D0.getScrollState() != 0);
                            bf2Var.setHighlighted(zw1Var.h8 == Integer.MAX_VALUE && ug7Var2.f1() == zw1Var.h8);
                            if (bf2Var.D6) {
                            }
                            if (zw1Var.j4 == 7) {
                                bf2Var.z3(str2);
                            }
                            if (zw1Var.h8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(ug7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (bf2Var.Nb) {
                            }
                            zw1Var.cc(bf2Var);
                        }
                    }
                    pg7Var = y7;
                    if (dg2.T(zw1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    ug7Var2.n6(false);
                    pg7 pg7Var22 = pg7Var;
                    if (pg7Var != null) {
                    }
                    if (zw1Var.wb) {
                    }
                    z11 = true;
                    bf2Var.setShowTopic(z11);
                    bf2Var.D3(ug7Var2, pg7Var22, z9, z10, z8, z19);
                    bf2Var.setSpoilersSuppressed(zw1Var.D0.getScrollState() != 0);
                    bf2Var.setHighlighted(zw1Var.h8 == Integer.MAX_VALUE && ug7Var2.f1() == zw1Var.h8);
                    if (bf2Var.D6) {
                    }
                    if (zw1Var.j4 == 7) {
                    }
                    if (zw1Var.h8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(ug7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (bf2Var.Nb) {
                    }
                    zw1Var.cc(bf2Var);
                }
                z3 = false;
                bf2Var.w6 = z3;
                i5 = zw1Var.j4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                bf2Var.z6 = j;
                if (i5 == 7) {
                }
                bf2Var.A6 = muc.B(zw1Var.f);
                bf2Var.B6 = zw1Var.j4 == 2;
                bf2Var.e7 = zw1Var.V7();
                bf2Var.f7 = zw1Var.i8();
                bf2Var.g7 = zw1Var.h8();
                bf2Var.h7 = zw1Var.r7();
                bf2Var.i7 = zw1Var.s7();
                if (ug7Var2.v4()) {
                }
                int i212 = i + 2;
                if (y7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (ug7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                arrayList2 = arrayList;
                i8 = i7;
                i9 = i8 - this.N;
                if (i9 >= 0) {
                }
                z8 = true;
                int i262 = this.N;
                if (i == i262) {
                }
                if (d == co9Var.f) {
                }
                pg7Var = y7;
                if (dg2.T(zw1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                ug7Var2.n6(false);
                pg7 pg7Var222 = pg7Var;
                if (pg7Var != null) {
                }
                if (zw1Var.wb) {
                }
                z11 = true;
                bf2Var.setShowTopic(z11);
                bf2Var.D3(ug7Var2, pg7Var222, z9, z10, z8, z19);
                bf2Var.setSpoilersSuppressed(zw1Var.D0.getScrollState() != 0);
                bf2Var.setHighlighted(zw1Var.h8 == Integer.MAX_VALUE && ug7Var2.f1() == zw1Var.h8);
                if (bf2Var.D6) {
                }
                if (zw1Var.j4 == 7) {
                }
                if (zw1Var.h8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(ug7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (bf2Var.Nb) {
                }
                zw1Var.cc(bf2Var);
            }
        }
        z2 = false;
        bf2Var.v6 = z2;
        if (zw1Var.j4 == 0) {
        }
        z3 = false;
        bf2Var.w6 = z3;
        i5 = zw1Var.j4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        bf2Var.z6 = j;
        if (i5 == 7) {
        }
        bf2Var.A6 = muc.B(zw1Var.f);
        bf2Var.B6 = zw1Var.j4 == 2;
        bf2Var.e7 = zw1Var.V7();
        bf2Var.f7 = zw1Var.i8();
        bf2Var.g7 = zw1Var.h8();
        bf2Var.h7 = zw1Var.r7();
        bf2Var.i7 = zw1Var.s7();
        if (ug7Var2.v4()) {
        }
        int i2122 = i + 2;
        if (y7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (ug7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
        }
        arrayList2 = arrayList;
        i8 = i7;
        i9 = i8 - this.N;
        if (i9 >= 0) {
        }
        z8 = true;
        int i2622 = this.N;
        if (i == i2622) {
        }
        if (d == co9Var.f) {
        }
        pg7Var = y7;
        if (dg2.T(zw1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        ug7Var2.n6(false);
        pg7 pg7Var2222 = pg7Var;
        if (pg7Var != null) {
        }
        if (zw1Var.wb) {
        }
        z11 = true;
        bf2Var.setShowTopic(z11);
        bf2Var.D3(ug7Var2, pg7Var2222, z9, z10, z8, z19);
        bf2Var.setSpoilersSuppressed(zw1Var.D0.getScrollState() != 0);
        bf2Var.setHighlighted(zw1Var.h8 == Integer.MAX_VALUE && ug7Var2.f1() == zw1Var.h8);
        if (bf2Var.D6) {
        }
        if (zw1Var.j4 == 7) {
        }
        if (zw1Var.h8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(ug7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (bf2Var.Nb) {
        }
        zw1Var.cc(bf2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [ds0, dv1] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        ev1 ev1Var;
        int i4;
        View view2;
        int i5;
        ed2 ed2Var = ed2.P[i];
        ed2 ed2Var2 = ed2.a;
        zw1 zw1Var = this.U;
        if (ed2Var == ed2Var2) {
            i5 = ((e) zw1Var).currentAccount;
            bf2 bf2Var = new bf2(this.h, i5, true, zw1Var.ib, zw1Var.Ka);
            bf2Var.setResourcesProvider(zw1Var.Ka);
            jw1 jw1Var = zw1Var.Ad;
            if (jw1Var == null) {
                jw1Var = new jw1(zw1Var);
                zw1Var.Ad = jw1Var;
            }
            bf2Var.setDelegate(jw1Var);
            bf2Var.vc = zw1Var.Uc;
            view = bf2Var;
            if (zw1Var.h == null) {
                bf2Var.setAllowAssistant(true);
                view = bf2Var;
            }
        } else {
            boolean b = ed2Var.b();
            Context context = this.h;
            if (b) {
                hn1 A = hn1.A(context, ed2Var, true, zw1Var.Ka);
                A.setAlwaysVisibleToUser(true);
                A.setInvalidateColors(true);
                A.setDelegate(new cv1(this));
                view = A;
            } else {
                if (ed2Var == ed2.c) {
                    mi2 mi2Var = new mi2(context, zw1Var.Ka);
                    view2 = mi2Var;
                    if (!zw1Var.X7()) {
                        m7c.X(mi2Var.getTextView(), j6c.qf, zw1Var.Ka);
                        m7c.x(mi2Var.getBackgroundLayout(), mi2Var.getBackgroundLayout().getBackground(), j6c.rf, zw1Var.Ka, PorterDuff.Mode.MULTIPLY);
                        view2 = mi2Var;
                    }
                } else {
                    if (ed2Var == ed2.d) {
                        i4 = ((e) zw1Var).currentAccount;
                        ?? dv1Var = new dv1(this, context, i4, zw1Var.Ka);
                        dv1Var.setDelegate(new wf1((Object) this, (byte) 10));
                        ev1Var = dv1Var;
                    } else if (ed2Var == ed2.e) {
                        view2 = new ge2(context, zw1Var.Ka);
                    } else if (ed2Var == ed2.h) {
                        i3 = ((e) zw1Var).currentAccount;
                        view2 = new huc(i3, zw1Var.Ka, context);
                    } else if (ed2Var == ed2.n) {
                        view2 = new hn1(zw1Var.Ka, context, false);
                    } else if (ed2Var == ed2.r) {
                        i2 = ((e) zw1Var).currentAccount;
                        ev1Var = new ev1(this, context, i2, zw1Var.Ka);
                    } else if (ed2Var == ed2.s) {
                        jf2 jf2Var = new jf2(context, zw1Var.Ka);
                        jw1 jw1Var2 = zw1Var.Ad;
                        if (jw1Var2 == null) {
                            jw1Var2 = new jw1(zw1Var);
                            zw1Var.Ad = jw1Var2;
                        }
                        jf2Var.setDelegate(jw1Var2);
                        view2 = jf2Var;
                    } else {
                        view = null;
                    }
                    view = ev1Var;
                }
                view = view2;
            }
        }
        return ny6.g(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(co9 co9Var) {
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
        String Y1;
        po7 po7Var;
        zw1 zw1Var = this.U;
        View view = co9Var.a;
        if (bie.c(view)) {
            zw1Var.T7();
        }
        boolean z8 = view instanceof bf2;
        boolean z9 = true;
        if (z8) {
            bf2 bf2Var = (bf2) view;
            ug7 messageObject = bf2Var.getMessageObject();
            bf2Var.e7 = zw1Var.V7();
            bf2Var.f7 = zw1Var.i8();
            bf2Var.g7 = zw1Var.h8();
            bf2Var.h7 = zw1Var.r7();
            bf2Var.i7 = zw1Var.s7();
            bf2Var.Q3(-1, true, false);
            ug7 ug7Var = zw1Var.Y3;
            if (ug7Var != null && ug7Var.T(messageObject)) {
                bf2Var.Q3(zw1Var.Z3 ? 1 : 0, false, false);
            }
            if (messageObject.L2() && (Y1 = messageObject.Y1()) != null && (po7Var = (po7) zw1Var.getMessagesController().H3.get(Y1.replace("️", ""))) != null) {
                MediaController mediaController = zw1Var.getMediaController();
                k5 accountInstance = zw1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new gh((Object) mediaController, (Object) po7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.n6(false)) {
                bf2Var.D3(messageObject, bf2Var.getCurrentMessagesGroup(), bf2Var.M2(), bf2Var.N2(), bf2Var.D2(), bf2Var.H2());
            } else {
                pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((ug7) arrayList.get(i)).n6(false);
                    }
                }
            }
            aVar = ((e) zw1Var).actionBar;
            if (aVar.B() || zw1Var.f8()) {
                zw1Var.j8 = false;
                zw1Var.k8 = 0L;
                zw1Var.l8 = null;
                ArrayList arrayList2 = zw1Var.s4;
                bf2Var.q3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = ug7.B0(messageObject.k) == zw1Var.o6 ? 0 : 1;
                if (zw1Var.r6[i2].indexOfKey(messageObject.f1()) >= 0) {
                    zw1Var.Kb(messageObject, bf2Var, i2, false);
                    z3 = true;
                } else {
                    bf2Var.setDrawSelectionBackground(false);
                    bf2Var.s3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                bf2Var.setDrawSelectionBackground(false);
                bf2Var.s3(false, false, false);
                bf2Var.q3(false, false);
                z5 = false;
                z4 = false;
            }
            bf2Var.r3(!z4, z4 && z5);
            if (zw1Var.j4 != 7 || zw1Var.M3 == null || (str = zw1Var.L3) == null) {
                rt1 rt1Var = zw1Var.j3;
                if (rt1Var != null && rt1Var.getVisibility() == 0) {
                    if (zw1Var.getMediaDataController().f1[ug7.B0(messageObject.k) == zw1Var.g7 ? (char) 1 : (char) 0].indexOfKey(messageObject.f1()) >= 0 && zw1Var.getMediaDataController().h1 != null) {
                        bf2Var.z3(zw1Var.getMediaDataController().h1);
                    }
                }
                bf2Var.z3(null);
            } else {
                bf2Var.z3(str);
            }
            z6 = ((e) zw1Var).inPreviewMode;
            if (!z6 || !bf2Var.D6) {
                if (zw1Var.h8 != Integer.MAX_VALUE) {
                    if (bf2Var.getMessageObject() == null || bf2Var.getMessageObject().f1() != zw1Var.h8) {
                        if (bf2Var.getCurrentMessagesGroup() != null) {
                            pg7 currentMessagesGroup2 = bf2Var.getCurrentMessagesGroup();
                            int i3 = zw1Var.h8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                ug7 ug7Var2 = (ug7) arrayList3.get(i4);
                                if (ug7Var2 == null || ug7Var2.f1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    bf2Var.setHighlighted(z7);
                    if (bf2Var.D6) {
                        if (zw1Var.l8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!bf2Var.A3(true, zw1Var.o8, zw1Var.l8, zw1Var.j8 || currentTimeMillis - zw1Var.k8 < 200) && zw1Var.i8) {
                                d51.b0(zw1Var).Q(R.raw.error, 36, on6.M0(2131746041, null)).k(true);
                            }
                            zw1Var.i8 = false;
                            if (zw1Var.j8) {
                                zw1Var.k8 = currentTimeMillis;
                            }
                            zw1Var.j8 = false;
                        } else {
                            Integer num = zw1Var.m8;
                            if (num != null) {
                                bf2Var.y3(num.intValue());
                            } else {
                                byte[] bArr = zw1Var.n8;
                                if (bArr != null) {
                                    bf2Var.w3(bArr);
                                }
                            }
                        }
                    }
                    if (zw1Var.h8 != Integer.MAX_VALUE) {
                        zw1Var.Kc();
                    }
                }
                z7 = false;
                bf2Var.setHighlighted(z7);
                if (bf2Var.D6) {
                }
                if (zw1Var.h8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof hn1) {
            hn1 hn1Var = (hn1) view;
            hn1Var.H = zw1Var.V7();
            hn1Var.L = zw1Var.i8();
            hn1Var.M = zw1Var.s7();
        } else if (view instanceof mi2) {
            ((mi2) view).getTextView().setTranslationX(zw1Var.s7() / 2.0f);
        }
        int b = co9Var.b();
        int i5 = this.N;
        if (b < i5 || b >= this.O) {
            return;
        }
        ug7 ug7Var3 = (ug7) (this.P ? this.Q : this.R ? this.T : zw1Var.P6).get(b - i5);
        if (ug7Var3 == null || (message = ug7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) zw1Var).inPreviewMode;
        if (!z && zw1Var.j4 == 0 && !ug7.W4(ug7Var3.k) && !ug7Var3.l4()) {
            int i6 = zw1Var.G6 - 1;
            zw1Var.G6 = i6;
            if (i6 <= 0) {
                zw1Var.G6 = 0;
                zw1Var.H6 = true;
                zw1Var.sc(false);
            } else {
                zw1Var.B1.c(2, i6, true);
            }
            zw1Var.getMessagesController().v3(dg2.T(zw1Var.e) ? zw1Var.e.id : 0L, ug7Var3.f1(), zw1Var.o6);
            ug7Var3.k.media_unread = false;
        }
        if (z8) {
            bf2 bf2Var2 = (bf2) view;
            z2 = ((e) zw1Var).inPreviewMode;
            if (z2) {
                bf2Var2.setHighlighted(true);
            } else {
                bf2Var2.v3();
            }
        }
    }
}
