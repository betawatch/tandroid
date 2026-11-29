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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class iu1 extends v89 {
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
    public final /* synthetic */ zv1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public iu1(zv1 zv1Var, Context context) {
        this.R = zv1Var;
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
        TLRPC.User user = zv1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public final void F(boolean z) {
        zv1 zv1Var = this.R;
        if (nec.w(zv1Var.f)) {
            if (z) {
                zv1Var.ld = true;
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

    public final void H(s67 s67Var) {
        zv1 zv1Var = this.R;
        int childCount = zv1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zv1Var.A0.getChildAt(i);
            if (childAt instanceof bd2) {
                bd2 bd2Var = (bd2) childAt;
                if (bd2Var.getMessageObject() == s67Var) {
                    bd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        zv1 zv1Var = this.R;
        return nec.x(zv1Var.f) && zv1Var.c() == 0 && !zv1Var.ld && zv1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.M6;
        if (f21.a) {
            fd4.b("notify data set changed fragmentOpened=" + zv1Var.g6);
        }
        if (z && zv1Var.g6) {
            fa9 itemAnimator = zv1Var.A0.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            zv1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            s67 s67Var = (s67) arrayList.get(size);
            if (s67Var.l0) {
                size--;
            } else {
                TLRPC.Message message = s67Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = zv1Var.U6;
        if ((zArr[0] && (zv1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) zv1Var).fragmentBeginToShow;
            zv1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        s67 messageObject;
        if (f21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            mk9.s(z ? " with thanos effect" : "", sb);
        }
        zv1 zv1Var = this.R;
        z2 = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (z2) {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        if (z && zv1Var.B0 != null) {
            fa9 itemAnimator2 = zv1Var.A0.getItemAnimator();
            yr1 yr1Var2 = zv1Var.B0;
            if (itemAnimator2 == yr1Var2) {
                xa9 L = zv1Var.A0.L(i);
                if (L == null) {
                    yr1Var2.getClass();
                } else {
                    yr1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof bd2) && (messageObject = ((bd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.M6;
        if (zv1Var.C0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!zv1Var.R4 && zv1Var.b8 != null) {
            int childCount = zv1Var.A0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = zv1Var.A0.getChildAt(i4);
                if (childAt instanceof bd2) {
                    s67 messageObject = ((bd2) childAt).getMessageObject();
                    s67 s67Var = zv1Var.b8;
                    if (messageObject == s67Var) {
                        if (arrayList.indexOf(s67Var) >= 0) {
                            i2 = arrayList.indexOf(zv1Var.b8) + this.K;
                            i3 = zv1Var.i7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            zv1Var.C0.g1(i2, i3);
        }
    }

    public final bd2 M(s67 s67Var, boolean z, boolean z2) {
        zv1 zv1Var = this.R;
        if (z) {
            int childCount = zv1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = zv1Var.A0.getChildAt(i);
                if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    if (bd2Var.getMessageObject() == s67Var && TextUtils.equals(bd2Var.z5, bd2Var.Q5.k.post_author)) {
                        bd2Var.z3(s67Var, bd2Var.getCurrentMessagesGroup(), bd2Var.K2(), bd2Var.L2(), bd2Var.C2(), bd2Var.G2());
                        return bd2Var;
                    }
                }
                i++;
                s67Var = s67Var;
            }
        }
        s67 s67Var2 = s67Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : zv1Var.M6).indexOf(s67Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = zv1.Fd;
        zv1.Fd = i2 + 1;
        s67Var2.m1 = i2;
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
        TLRPC.PeerSettings C1;
        TLRPC.PeerSettings C12;
        int i2;
        zv1 zv1Var = this.R;
        boolean[] zArr = zv1Var.U6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : zv1Var.M6;
        if (zv1Var.g4 == 3 && zv1Var.nb) {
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
            TLRPC.User user4 = zv1Var.f;
            if (user4 != null && !nec.v(user4) && !nec.B(zv1Var.f)) {
                TLRPC.PeerSettings C13 = zv1Var.getMessagesController().C1(zv1Var.f.id);
                int i4 = iec.Q;
                if (C13 != null && ((C13.phone_country != null || C13.registration_month != null) && !ye7.L2(zv1Var.f) && zv1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (nec.B(zv1Var.f) || ((user = zv1Var.f) != null && user.bot && !ye7.L2(user) && zv1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = zv1Var.W6;
            if (((!zArr2[0] || (zv1Var.d7 != 0 && !zArr2[1])) && !zv1Var.X6) || zv1Var.vb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = zv1Var.f;
                if (user2 != null && !nec.v(user2) && !nec.B(zv1Var.f)) {
                    C1 = zv1Var.getMessagesController().C1(zv1Var.f.id);
                    int i9 = iec.Q;
                    if (C1 != null && ((C1.phone_country != null || C1.registration_month != null) && !ye7.L2(zv1Var.f) && zv1Var.g4 == 0 && zArr[0])) {
                        C12 = zv1Var.getMessagesController().C1(zv1Var.f.id);
                        i2 = C12.name_change_date;
                        if (i2 != 0) {
                            int i10 = C12.photo_change_date;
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
                                i = zv1Var.g4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !q39.g(zv1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (zv1Var.d7 == 0 || zArr[1])) && (hm.O1() || zv1Var.v4 || zv1Var.f != null) : !this.P) {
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
                        if (C12.photo_change_date != 0) {
                            int i17 = this.r;
                            this.r = i17 + 1;
                            this.H = i17;
                        }
                        int i132 = this.r;
                        this.r = i132 + 1;
                        this.E = i132;
                        i = zv1Var.g4;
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
                if ((!nec.B(zv1Var.f) || ((user3 = zv1Var.f) != null && user3.bot && !ye7.L2(user3) && zv1Var.g4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = zv1Var.g4;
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
        user2 = zv1Var.f;
        if (user2 != null) {
            C1 = zv1Var.getMessagesController().C1(zv1Var.f.id);
            int i92 = iec.Q;
            if (C1 != null) {
                C12 = zv1Var.getMessagesController().C1(zv1Var.f.id);
                i2 = C12.name_change_date;
                if (i2 != 0) {
                }
                if (C12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = zv1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!nec.B(zv1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = zv1Var.g4;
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

    @Override // aa9
    public final int b() {
        this.y = -5;
        zv1 zv1Var = this.R;
        zj6 zj6Var = zv1Var.v8;
        if (zv1Var.e6.get(zv1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = zv1Var.f;
        if (user == null || !user.bot || zv1Var.g4 != 0 || ((zj6Var.m() <= 0 || (((TL_bots.BotInfo) zj6Var.f(zv1Var.f.id)).description == null && ((TL_bots.BotInfo) zj6Var.f(zv1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) zj6Var.f(zv1Var.f.id)).description_document == null)) && !nec.B(zv1Var.f) && !nec.w(zv1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // aa9
    public final long c(int i) {
        zv1 zv1Var = this.R;
        if (zv1Var.e6.get(zv1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : zv1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((s67) arrayList.get(i - r1)).m1;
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

    @Override // aa9
    public final int d(int i) {
        zv1 zv1Var = this.R;
        if (zv1Var.e6.get(zv1Var.s4, 0) != 0 && i == this.y) {
            return 3;
        }
        if (i == this.s || i == this.w) {
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ((s67) (this.M ? this.N : this.O ? this.Q : zv1Var.M6).get(i - i2)).U;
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

    @Override // v89, aa9
    public final void f() {
        J(false);
    }

    @Override // v89, aa9
    public final void g(int i) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item changed " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        if (!z || zv1Var.c1) {
            zv1Var.A0.setItemAnimator(null);
        } else {
            fa9 itemAnimator = zv1Var.A0.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // v89, aa9
    public final void i(int i) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item inserted " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (z) {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // aa9
    public final void j(int i, int i2) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item moved" + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (z) {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // v89, aa9
    public final void l(int i, int i2) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item range changed " + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (z) {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.l(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // v89, aa9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.M6;
        if (f21.a) {
            fd4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (z) {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            s67 s67Var = (s67) arrayList.get(i3 - i4);
            s67 s67Var2 = (s67) arrayList.get((i3 - this.K) - 1);
            if ((zv1Var.e != null && s67Var.Z0() == s67Var2.Z0()) || (zv1Var.f != null && s67Var.O3() == s67Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // v89, aa9
    public final void q(int i, int i2) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item range removed" + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (z) {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // v89, aa9
    public final void s(int i) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item removed " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (z) {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            wr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((s67) r8.get(0)).e1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (s67.B1(r5.k.peer_id) == s67.B1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.R1() == r5.R1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (s67.B1(r8) == s67.B1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (s67.B1(r5.k.peer_id) == s67.B1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.R1() == r5.R1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (s67.B1(r11) == s67.B1(r5.k.fwd_from.from_id)) goto L257;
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        er0 er0Var;
        int i2;
        int i3;
        int i4;
        s67 s67Var;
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
        n67 n67Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        yr1 yr1Var;
        o67 o67Var;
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
        View view = xa9Var.a;
        zv1 zv1Var = this.R;
        zj6 zj6Var = zv1Var.v8;
        ArrayList arrayList3 = zv1Var.K4;
        HashMap hashMap = zv1Var.L4;
        if (i == this.x || i == this.y) {
            er0 er0Var2 = (er0) view;
            if (nec.B(zv1Var.f)) {
                er0Var = er0Var2;
                er0Var.b(false, 0L, nd6.M0(2131745962, null), null, null, null);
            } else {
                TLRPC.User user = zv1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = zj6Var.m() != 0 ? (TL_bots.BotInfo) zj6Var.f(zv1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && nec.v(zv1Var.f) && (userFull = zv1Var.s8) != null && userFull.bot_manager_id != 0 && zv1Var.f.bot_can_edit;
                    TLRPC.User user2 = zv1Var.f;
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
                        i2 = ((e) zv1Var).currentAccount;
                        str = fh3.k(i2, zv1Var.s8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    er0Var = er0Var2;
                    er0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    er0Var = er0Var2;
                    er0Var.b(false, 0L, nd6.M0(2131743240, null), null, null, null);
                }
            }
            zv1Var.Oc(er0Var);
            return;
        }
        if (i == this.J) {
            ((op0) view).setDialogId(zv1Var.a());
            return;
        }
        if (i == this.E) {
            iec iecVar = (iec) view;
            TLRPC.EncryptedChat encryptedChat = zv1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : zv1Var.a();
            iecVar.b(a, zv1Var.getMessagesController().C1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((gc2) view).setProgressVisible(zv1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (zv1Var.getMessagesController().C1(zv1Var.a()) != null) {
                ((dm1) view).setCustomText(nd6.a0(null, null, 2131751727, nd6.N(zv1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (zv1Var.getMessagesController().C1(zv1Var.a()) != null) {
                ((dm1) view).setCustomText(nd6.a0(null, null, 2131751726, nd6.N(zv1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            dm1 dm1Var = (dm1) view;
            zv1Var.W5();
            dm1Var.setMessageObject(zv1Var.X3);
            int i15 = zv1Var.g4;
            if (i15 == 3) {
                dm1Var.setCustomText(nd6.M0(2131745590, null));
            } else if (i15 == 5) {
                dm1Var.setCustomText(nd6.M0(2131752620, null));
            } else if (i15 == 9) {
                dm1Var.setCustomText(nd6.M0(2131742492, null));
            }
            dm1Var.setAlpha(1.0f);
            dm1Var.setSpoilersSuppressed(zv1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            dm1 dm1Var2 = (dm1) view;
            zv1Var.X5();
            dm1Var2.setMessageObject(zv1Var.Y3);
            dm1Var2.setCustomText(nd6.M0(2131742493, null));
            dm1Var2.setAlpha(1.0f);
            dm1Var2.setSpoilersSuppressed(zv1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : zv1Var.M6;
        s67 s67Var2 = (s67) arrayList4.get(i - i16);
        if (!(view instanceof bd2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof dm1)) {
                if (view instanceof hg2) {
                    hg2 hg2Var = (hg2) view;
                    hg2Var.setText(nd6.M0(2131743461, null));
                    hg2Var.getTextView().setTranslationX(zv1Var.o7() / 2.0f);
                    if (zv1Var.V7 != 0) {
                        zv1Var.V7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((s67Var2 == null || !s67Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                s67 s67Var3 = (s67) arrayList5.get(i3 - this.K);
                if (s67Var3 == null || !s67Var3.l0) {
                    s67Var = s67Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    s67Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (s67) arrayList5.get(i17 - this.K);
                }
                z = s67Var == null || !(s67Var2 == null || s67Var.Y1() == s67Var2.Y1());
            } else {
                z = false;
            }
            dm1 dm1Var3 = (dm1) view;
            dm1Var3.f0 = zv1Var.S7();
            dm1Var3.j0 = zv1Var.f8();
            zv1Var.e8();
            zv1Var.n7();
            dm1Var3.k0 = zv1Var.o7();
            dm1Var3.g0 = de2.c0(zv1Var.e);
            dm1Var3.h0 = de2.p0(zv1Var.e);
            dm1Var3.i0 = nec.w(zv1Var.f);
            boolean z17 = dm1Var3.l0 != z;
            dm1Var3.l0 = z;
            dm1Var3.j0(s67Var2, z17);
            dm1Var3.setAlpha(1.0f);
            dm1Var3.setShowTopic(true);
            dm1Var3.setSpoilersSuppressed(zv1Var.A0.getScrollState() != 0);
            return;
        }
        bd2 bd2Var = (bd2) view;
        n67 v7 = zv1Var.v7(s67Var2);
        bd2Var.f6 = zv1Var.e != null || nec.D(zv1Var.f) || nec.B(zv1Var.f) || zv1Var.g4 == 7;
        bd2Var.E.a(false, false);
        bd2Var.g6 = nec.w(zv1Var.f);
        bd2Var.s6 = zv1Var.c8();
        int i19 = zv1Var.g4;
        bd2Var.h6 = i19 == 3;
        bd2Var.i6 = i19 == 3 && zv1Var.nb;
        TLRPC.User user3 = zv1Var.f;
        bd2Var.j6 = user3 != null && user3.bot;
        bd2Var.k6 = de2.T(zv1Var.e) && zv1Var.e.megagroup;
        bd2Var.l6 = de2.c0(zv1Var.e);
        bd2Var.m6 = de2.p0(zv1Var.e);
        bd2Var.n6 = de2.c0(zv1Var.e) && zv1Var.x4 && zv1Var.c() == 1;
        bd2Var.o6 = (zv1Var.s4 != 0 || (bd2Var.l6 && zv1Var.x4)) && !bd2Var.m6;
        int i20 = zv1Var.g4;
        if (i20 != 1 && i20 != 9 && de2.T(zv1Var.e)) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                bd2Var.p6 = z2;
                if (zv1Var.g4 == 0) {
                    if (!zv1Var.X4.containsKey(Integer.valueOf(s67Var2.e1()))) {
                        if (v7 != null) {
                            ArrayList arrayList6 = v7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    bd2Var.q6 = z3;
                    i5 = zv1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = zv1Var.r8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    bd2Var.t6 = j;
                    if (i5 == 7 || zv1Var.d4 != 1) {
                        bd2Var.u6 = nec.B(zv1Var.f);
                    } else {
                        bd2Var.u6 = nec.A(s67.B0(s67Var2.k));
                    }
                    bd2Var.v6 = zv1Var.g4 == 2;
                    bd2Var.W6 = zv1Var.S7();
                    bd2Var.X6 = zv1Var.f8();
                    bd2Var.Y6 = zv1Var.e8();
                    bd2Var.Z6 = zv1Var.n7();
                    bd2Var.a7 = zv1Var.o7();
                    if (s67Var2.q4()) {
                        hm.K(bd2Var, new kd((byte) 10));
                    }
                    int i21 = i + 2;
                    if (v7 != null) {
                        ArrayList arrayList7 = v7.e;
                        k67 d2 = v7.d(s67Var2);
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
                    if ((s67Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == xa9Var.f) {
                        arrayList2 = arrayList;
                        s67 s67Var4 = (s67) arrayList2.get(i6 - this.K);
                        if (s67Var4.O3() != s67Var2.O3() || (Math.abs(s67Var4.k.date - s67Var2.k.date) > 300 && zv1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = s67Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!s67Var2.y3() && !s67Var4.y3()) {
                                    if (zv1Var.e != null) {
                                        long Z0 = s67Var4.Z0();
                                        z18 = Z0 == s67Var2.Z0();
                                        if (!z4 && z18 && Z0 < 0 && zv1Var.e.megagroup && zv1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (nec.D(zv1Var.f) || nec.B(zv1Var.f)) {
                                            if (!s67Var2.X3()) {
                                                if (!s67Var4.X3()) {
                                                }
                                            }
                                        } else if (zv1Var.g4 == 7) {
                                        }
                                        if (fh3.n(s67Var4.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (fh3.n(s67Var4.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                    }
                                } else if (s67Var2.y3() && s67Var4.y3() && Math.abs(s67Var4.k.fwd_from.date - s67Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = s67Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = s67Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (s67Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (fh3.n(s67Var4.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (fh3.n(s67Var4.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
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
                        s67 s67Var5 = (s67) arrayList2.get(i8 - this.K);
                        if (s67Var5 != null && s67Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            s67Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (s67) arrayList2.get(i24 - this.K);
                        }
                        z8 = s67Var5 == null || s67Var5.Y1() != s67Var2.Y1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == xa9Var.f) {
                        s67 s67Var6 = (s67) arrayList2.get(i8 - i26);
                        z7 = !(s67Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && s67Var6.O3() == s67Var2.O3() && (Math.abs(s67Var6.k.date - s67Var2.k.date) <= 300 || zv1Var.g4 == 9);
                        if (z7) {
                            if (s67Var2.y3() || s67Var6.y3()) {
                                n67Var = v7;
                                if (s67Var2.y3() && s67Var6.y3() && Math.abs(s67Var2.k.fwd_from.date - s67Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = s67Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = s67Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && s67Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (fh3.n(s67Var6.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (fh3.n(s67Var6.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (zv1Var.e != null) {
                                    long Z02 = s67Var6.Z0();
                                    equals = (Z02 != s67Var2.Z0() || s67Var2.y3() || s67Var6.y3()) ? false : true;
                                    if (!z6 && equals && Z02 < 0 && zv1Var.e.megagroup && zv1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && zv1Var.V7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = s67Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) zv1Var).currentAccount;
                                            z14 = false;
                                            j2 = s67.b2(i12, s67Var2.k, true, false);
                                            n67Var = v7;
                                        } else {
                                            z14 = false;
                                            n67Var = v7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = s67Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) zv1Var).currentAccount;
                                            j3 = s67.b2(i11, s67Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        n67Var = v7;
                                    }
                                    z7 = equals;
                                    if (fh3.n(s67Var6.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    n67Var = v7;
                                    if (nec.D(zv1Var.f) || nec.B(zv1Var.f)) {
                                        if (!s67Var2.X3() && !s67Var6.X3()) {
                                        }
                                        z7 = false;
                                        if (fh3.n(s67Var6.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (zv1Var.g4 == 7) {
                                        }
                                        if (fh3.n(s67Var6.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (fh3.n(s67Var6.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (fh3.n(s67Var6.k.guestchat_via_from) != fh3.n(s67Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (de2.T(zv1Var.e) && zv1Var.e.megagroup && s67Var2.Z0() <= 0 && (messageFwdHeader = s67Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = s67Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            s67Var2.f6(false);
                            n67 n67Var2 = n67Var;
                            if (n67Var != null) {
                                ArrayList arrayList8 = n67Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((s67) arrayList8.get(i27)).f6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (zv1Var.ob) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (n67Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    bd2Var.setShowTopic(z11);
                                    bd2Var.z3(s67Var2, n67Var2, z9, z10, z8, z19);
                                    bd2Var.setSpoilersSuppressed(zv1Var.A0.getScrollState() != 0);
                                    bd2Var.setHighlighted(zv1Var.d8 == Integer.MAX_VALUE && s67Var2.e1() == zv1Var.d8);
                                    if (bd2Var.x6) {
                                        if (zv1Var.h8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            bd2Var.w3(true, zv1Var.k8, zv1Var.h8, zv1Var.f8 || currentTimeMillis - zv1Var.g8 < 200);
                                            if (zv1Var.f8) {
                                                zv1Var.g8 = currentTimeMillis;
                                            }
                                            zv1Var.f8 = false;
                                        } else {
                                            Integer num = zv1Var.i8;
                                            if (num != null) {
                                                bd2Var.u3(num.intValue());
                                            } else {
                                                byte[] bArr = zv1Var.j8;
                                                if (bArr != null) {
                                                    bd2Var.s3(bArr);
                                                }
                                            }
                                        }
                                        if (zv1Var.d8 != Integer.MAX_VALUE) {
                                            zv1Var.Fc();
                                        }
                                        indexOf = arrayList3.indexOf(s67Var2);
                                        if (indexOf != -1) {
                                            if (s67Var2.D == 5 && (rVar = zv1Var.q3) != null && rVar.getTextureView() != null) {
                                                hn1 hn1Var = zv1Var.I7;
                                                if (hn1Var != null) {
                                                    hm.r(hn1Var);
                                                    zv1Var.I7 = null;
                                                }
                                                bd2Var.getViewTreeObserver().addOnPreDrawListener(new gu1(this, bd2Var, (byte) 0));
                                            } else if ((s67Var2.M2() && !s67Var2.I2()) || ((o67Var = s67Var2.N1) != null && o67Var.h)) {
                                                if (!s67Var2.N1.h || (ns1Var = zv1Var.a0) == null || ns1Var.M0 == null) {
                                                    bd2Var.getViewTreeObserver().addOnPreDrawListener(new gu1(this, bd2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) zv1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) zv1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) zv1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        zs1 zs1Var = zv1Var.D1;
                                                        int currentHeight = measuredHeight + (zs1Var != null ? zs1Var.getCurrentHeight() : 0);
                                                        ks1 ks1Var = zv1Var.E1;
                                                        int currentHeight2 = currentHeight + (ks1Var != null ? ks1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) zv1Var).inPreviewMode;
                                                        i10 = (z12 ? hm.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + zv1Var.R9;
                                                    float height = zv1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    r87 r87Var = zv1Var.a0.M0;
                                                    Rect rect = r87Var.y0;
                                                    if (!r87Var.u0) {
                                                        r87Var.r = true;
                                                        r87Var.u0 = true;
                                                        i87 i87Var = r87Var.X;
                                                        if (i87Var != null) {
                                                            i87Var.invalidate();
                                                        }
                                                        a02 a02Var = r87Var.W;
                                                        if (a02Var != null) {
                                                            a02Var.invalidate();
                                                        }
                                                        if (r87Var.Q != null) {
                                                            r87Var.v0 = bd2Var;
                                                            bd2Var.setVisibility(4);
                                                            r87Var.w0 = f;
                                                            r87Var.x0 = height;
                                                            bd2 bd2Var2 = r87Var.Q;
                                                            bd2 bd2Var3 = r87Var.v0;
                                                            bd2Var2.f6 = bd2Var3.f6;
                                                            bd2Var2.o6 = bd2Var3.o6;
                                                            bd2Var2.h6 = bd2Var3.h6;
                                                            bd2Var2.j6 = bd2Var3.j6;
                                                            bd2Var2.l6 = bd2Var3.l6;
                                                            bd2Var2.n6 = bd2Var3.n6;
                                                            bd2Var2.z3(bd2Var.getMessageObject(), null, bd2Var.K2(), bd2Var.L2(), bd2Var.C2(), false);
                                                            id2 transitionParams = r87Var.Q.getTransitionParams();
                                                            transitionParams.h = r87Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (r87Var.Q.getTransitionParams().E0.left == r87Var.Q.getBackgroundDrawableLeft() && rect2.top == r87Var.Q.getBackgroundDrawableTop() && rect2.bottom == r87Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(r87Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(r87Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (bd2Var.getMessageObject().O3()) {
                                                                    rect.left = -(r87Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = r87Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = r87Var.Q.Dc;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        r87Var.c(new c87(r87Var, b), false);
                                                        r87Var.F.invalidate();
                                                        op7.f(r87Var.c).n(r87Var, op7.v3);
                                                    }
                                                    zv1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            ns1 ns1Var2 = zv1Var.a0;
                                            Runnable runnable = ns1Var2.g0;
                                            if (runnable != null) {
                                                hm.r(runnable);
                                                z13 = true;
                                                ns1Var2.h0 = true;
                                                ns1Var2.g0.run();
                                                ns1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            zv1Var.a0.R0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(s67Var2.F0())) {
                                            hashMap.remove(s67Var2.F0());
                                            yr1Var = zv1Var.B0;
                                            if (yr1Var != null) {
                                                cb2 cb2Var = zv1Var.h1;
                                                yr1Var.O = xa9Var;
                                                yr1Var.P = cb2Var;
                                                r15 = 0;
                                                yr1Var.N = false;
                                                if (bd2Var.Bb) {
                                                    bd2Var.Bb = r15;
                                                    bd2Var.setVisibility(r15);
                                                }
                                                zv1Var.Wb(bd2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (bd2Var.Bb) {
                                        }
                                        zv1Var.Wb(bd2Var);
                                    }
                                    if (zv1Var.g4 == 7 && zv1Var.J3 != null && (str2 = zv1Var.I3) != null) {
                                        bd2Var.v3(str2);
                                    }
                                    if (zv1Var.d8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(s67Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(s67Var2.F0());
                                        yr1Var = zv1Var.B0;
                                        if (yr1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (bd2Var.Bb) {
                                    }
                                    zv1Var.Wb(bd2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            bd2Var.setShowTopic(z11);
                            bd2Var.z3(s67Var2, n67Var2, z9, z10, z8, z19);
                            bd2Var.setSpoilersSuppressed(zv1Var.A0.getScrollState() != 0);
                            bd2Var.setHighlighted(zv1Var.d8 == Integer.MAX_VALUE && s67Var2.e1() == zv1Var.d8);
                            if (bd2Var.x6) {
                            }
                            if (zv1Var.g4 == 7) {
                                bd2Var.v3(str2);
                            }
                            if (zv1Var.d8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(s67Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (bd2Var.Bb) {
                            }
                            zv1Var.Wb(bd2Var);
                        }
                    }
                    n67Var = v7;
                    if (de2.T(zv1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    s67Var2.f6(false);
                    n67 n67Var22 = n67Var;
                    if (n67Var != null) {
                    }
                    if (zv1Var.ob) {
                    }
                    z11 = true;
                    bd2Var.setShowTopic(z11);
                    bd2Var.z3(s67Var2, n67Var22, z9, z10, z8, z19);
                    bd2Var.setSpoilersSuppressed(zv1Var.A0.getScrollState() != 0);
                    bd2Var.setHighlighted(zv1Var.d8 == Integer.MAX_VALUE && s67Var2.e1() == zv1Var.d8);
                    if (bd2Var.x6) {
                    }
                    if (zv1Var.g4 == 7) {
                    }
                    if (zv1Var.d8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(s67Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (bd2Var.Bb) {
                    }
                    zv1Var.Wb(bd2Var);
                }
                z3 = false;
                bd2Var.q6 = z3;
                i5 = zv1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                bd2Var.t6 = j;
                if (i5 == 7) {
                }
                bd2Var.u6 = nec.B(zv1Var.f);
                bd2Var.v6 = zv1Var.g4 == 2;
                bd2Var.W6 = zv1Var.S7();
                bd2Var.X6 = zv1Var.f8();
                bd2Var.Y6 = zv1Var.e8();
                bd2Var.Z6 = zv1Var.n7();
                bd2Var.a7 = zv1Var.o7();
                if (s67Var2.q4()) {
                }
                int i212 = i + 2;
                if (v7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (s67Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == xa9Var.f) {
                }
                n67Var = v7;
                if (de2.T(zv1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                s67Var2.f6(false);
                n67 n67Var222 = n67Var;
                if (n67Var != null) {
                }
                if (zv1Var.ob) {
                }
                z11 = true;
                bd2Var.setShowTopic(z11);
                bd2Var.z3(s67Var2, n67Var222, z9, z10, z8, z19);
                bd2Var.setSpoilersSuppressed(zv1Var.A0.getScrollState() != 0);
                bd2Var.setHighlighted(zv1Var.d8 == Integer.MAX_VALUE && s67Var2.e1() == zv1Var.d8);
                if (bd2Var.x6) {
                }
                if (zv1Var.g4 == 7) {
                }
                if (zv1Var.d8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(s67Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (bd2Var.Bb) {
                }
                zv1Var.Wb(bd2Var);
            }
        }
        z2 = false;
        bd2Var.p6 = z2;
        if (zv1Var.g4 == 0) {
        }
        z3 = false;
        bd2Var.q6 = z3;
        i5 = zv1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        bd2Var.t6 = j;
        if (i5 == 7) {
        }
        bd2Var.u6 = nec.B(zv1Var.f);
        bd2Var.v6 = zv1Var.g4 == 2;
        bd2Var.W6 = zv1Var.S7();
        bd2Var.X6 = zv1Var.f8();
        bd2Var.Y6 = zv1Var.e8();
        bd2Var.Z6 = zv1Var.n7();
        bd2Var.a7 = zv1Var.o7();
        if (s67Var2.q4()) {
        }
        int i2122 = i + 2;
        if (v7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (s67Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == xa9Var.f) {
        }
        n67Var = v7;
        if (de2.T(zv1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        s67Var2.f6(false);
        n67 n67Var2222 = n67Var;
        if (n67Var != null) {
        }
        if (zv1Var.ob) {
        }
        z11 = true;
        bd2Var.setShowTopic(z11);
        bd2Var.z3(s67Var2, n67Var2222, z9, z10, z8, z19);
        bd2Var.setSpoilersSuppressed(zv1Var.A0.getScrollState() != 0);
        bd2Var.setHighlighted(zv1Var.d8 == Integer.MAX_VALUE && s67Var2.e1() == zv1Var.d8);
        if (bd2Var.x6) {
        }
        if (zv1Var.g4 == 7) {
        }
        if (zv1Var.d8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(s67Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (bd2Var.Bb) {
        }
        zv1Var.Wb(bd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [er0, eu1] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        fu1 fu1Var;
        int i4;
        View view2;
        int i5;
        zv1 zv1Var = this.R;
        if (i == 0) {
            i5 = ((e) zv1Var).currentAccount;
            bd2 bd2Var = new bd2(this.h, i5, true, zv1Var.ab, zv1Var.Ca);
            bd2Var.setResourcesProvider(zv1Var.Ca);
            jv1 jv1Var = zv1Var.nd;
            if (jv1Var == null) {
                jv1Var = new jv1(zv1Var);
                zv1Var.nd = jv1Var;
            }
            bd2Var.setDelegate(jv1Var);
            bd2Var.kc = zv1Var.Hc;
            view = bd2Var;
            if (zv1Var.h == null) {
                bd2Var.setAllowAssistant(true);
                view = bd2Var;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                au1 au1Var = new au1(zv1Var.Ca, context, true);
                au1Var.setInvalidateColors(true);
                au1Var.setDelegate(new du1(this));
                view = au1Var;
            } else {
                if (i == 2) {
                    hg2 hg2Var = new hg2(context, zv1Var.Ca);
                    view2 = hg2Var;
                    if (!zv1Var.U7()) {
                        asb.X(hg2Var.getTextView(), brb.wf, zv1Var.Ca);
                        asb.x(hg2Var.getBackgroundLayout(), hg2Var.getBackgroundLayout().getBackground(), brb.xf, zv1Var.Ca, PorterDuff.Mode.MULTIPLY);
                        view2 = hg2Var;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) zv1Var).currentAccount;
                        ?? eu1Var = new eu1(this, context, i4, zv1Var.Ca);
                        eu1Var.setDelegate(new yc1((Object) this, (byte) 13));
                        fu1Var = eu1Var;
                    } else if (i == 4) {
                        view2 = new gc2(context, zv1Var.Ca);
                    } else if (i == 6) {
                        i3 = ((e) zv1Var).currentAccount;
                        view2 = new iec(i3, zv1Var.Ca, context);
                    } else if (i == 7) {
                        view2 = new dm1(zv1Var.Ca, context, false);
                    } else if (i == 8) {
                        i2 = ((e) zv1Var).currentAccount;
                        fu1Var = new fu1(this, context, i2, zv1Var.Ca);
                    } else if (i == 10) {
                        jd2 jd2Var = new jd2(context, zv1Var.Ca);
                        jv1 jv1Var2 = zv1Var.nd;
                        if (jv1Var2 == null) {
                            jv1Var2 = new jv1(zv1Var);
                            zv1Var.nd = jv1Var2;
                        }
                        jd2Var.setDelegate(jv1Var2);
                        view2 = jd2Var;
                    } else {
                        view = null;
                    }
                    view = fu1Var;
                }
                view = view2;
            }
        }
        return ow6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(xa9 xa9Var) {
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
        je7 je7Var;
        zv1 zv1Var = this.R;
        View view = xa9Var.a;
        if ((view instanceof bd2) || (view instanceof dm1)) {
            zv1Var.Q7();
        }
        boolean z8 = view instanceof bd2;
        boolean z9 = true;
        if (z8) {
            bd2 bd2Var = (bd2) view;
            s67 messageObject = bd2Var.getMessageObject();
            bd2Var.W6 = zv1Var.S7();
            bd2Var.X6 = zv1Var.f8();
            bd2Var.Y6 = zv1Var.e8();
            bd2Var.Z6 = zv1Var.n7();
            bd2Var.a7 = zv1Var.o7();
            bd2Var.J3(-1, true, false);
            s67 s67Var = zv1Var.V3;
            if (s67Var != null && s67Var.T(messageObject)) {
                bd2Var.J3(zv1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.G2() && (V1 = messageObject.V1()) != null && (je7Var = (je7) zv1Var.getMessagesController().C3.get(V1.replace("️", ""))) != null) {
                MediaController mediaController = zv1Var.getMediaController();
                k5 accountInstance = zv1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.c(new lh((Object) mediaController, (Object) je7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.f6(false)) {
                bd2Var.z3(messageObject, bd2Var.getCurrentMessagesGroup(), bd2Var.K2(), bd2Var.L2(), bd2Var.C2(), bd2Var.G2());
            } else {
                n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((s67) arrayList.get(i)).f6(false);
                    }
                }
            }
            aVar = ((e) zv1Var).actionBar;
            if (aVar.z() || zv1Var.c8()) {
                zv1Var.f8 = false;
                zv1Var.g8 = 0L;
                zv1Var.h8 = null;
                ArrayList arrayList2 = zv1Var.p4;
                bd2Var.m3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = s67.B0(messageObject.k) == zv1Var.l6 ? 0 : 1;
                if (zv1Var.o6[i2].indexOfKey(messageObject.e1()) >= 0) {
                    zv1Var.Gb(messageObject, bd2Var, i2, false);
                    z3 = true;
                } else {
                    bd2Var.setDrawSelectionBackground(false);
                    bd2Var.o3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                bd2Var.setDrawSelectionBackground(false);
                bd2Var.o3(false, false, false);
                bd2Var.m3(false, false);
                z5 = false;
                z4 = false;
            }
            bd2Var.n3(!z4, z4 && z5);
            if (zv1Var.g4 != 7 || zv1Var.J3 == null || (str = zv1Var.I3) == null) {
                qs1 qs1Var = zv1Var.g3;
                if (qs1Var != null && qs1Var.getVisibility() == 0) {
                    if (zv1Var.getMediaDataController().c1[s67.B0(messageObject.k) == zv1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.e1()) >= 0 && zv1Var.getMediaDataController().e1 != null) {
                        bd2Var.v3(zv1Var.getMediaDataController().e1);
                    }
                }
                bd2Var.v3(null);
            } else {
                bd2Var.v3(str);
            }
            z6 = ((e) zv1Var).inPreviewMode;
            if (!z6 || !bd2Var.x6) {
                if (zv1Var.d8 != Integer.MAX_VALUE) {
                    if (bd2Var.getMessageObject() == null || bd2Var.getMessageObject().e1() != zv1Var.d8) {
                        if (bd2Var.getCurrentMessagesGroup() != null) {
                            n67 currentMessagesGroup2 = bd2Var.getCurrentMessagesGroup();
                            int i3 = zv1Var.d8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                s67 s67Var2 = (s67) arrayList3.get(i4);
                                if (s67Var2 == null || s67Var2.e1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    bd2Var.setHighlighted(z7);
                    if (bd2Var.x6) {
                        if (zv1Var.h8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!bd2Var.w3(true, zv1Var.k8, zv1Var.h8, zv1Var.f8 || currentTimeMillis - zv1Var.g8 < 200) && zv1Var.e8) {
                                d41.b0(zv1Var).Q(R.raw.error, 36, nd6.M0(2131746130, null)).k(true);
                            }
                            zv1Var.e8 = false;
                            if (zv1Var.f8) {
                                zv1Var.g8 = currentTimeMillis;
                            }
                            zv1Var.f8 = false;
                        } else {
                            Integer num = zv1Var.i8;
                            if (num != null) {
                                bd2Var.u3(num.intValue());
                            } else {
                                byte[] bArr = zv1Var.j8;
                                if (bArr != null) {
                                    bd2Var.s3(bArr);
                                }
                            }
                        }
                    }
                    if (zv1Var.d8 != Integer.MAX_VALUE) {
                        zv1Var.Fc();
                    }
                }
                z7 = false;
                bd2Var.setHighlighted(z7);
                if (bd2Var.x6) {
                }
                if (zv1Var.d8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof dm1) {
            dm1 dm1Var = (dm1) view;
            dm1Var.f0 = zv1Var.S7();
            dm1Var.j0 = zv1Var.f8();
            zv1Var.e8();
            zv1Var.n7();
            dm1Var.k0 = zv1Var.o7();
        } else if (view instanceof hg2) {
            ((hg2) view).getTextView().setTranslationX(zv1Var.o7() / 2.0f);
        }
        int b = xa9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        s67 s67Var3 = (s67) (this.M ? this.N : this.O ? this.Q : zv1Var.M6).get(b - i5);
        if (s67Var3 == null || (message = s67Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) zv1Var).inPreviewMode;
        if (!z && zv1Var.g4 == 0 && !s67.Q4(s67Var3.k) && !s67Var3.g4()) {
            int i6 = zv1Var.D6 - 1;
            zv1Var.D6 = i6;
            if (i6 <= 0) {
                zv1Var.D6 = 0;
                zv1Var.E6 = true;
                zv1Var.nc(false);
            } else {
                zv1Var.y1.c(2, i6, true);
            }
            zv1Var.getMessagesController().w3(de2.T(zv1Var.e) ? zv1Var.e.id : 0L, s67Var3.e1(), zv1Var.l6);
            s67Var3.k.media_unread = false;
        }
        if (z8) {
            bd2 bd2Var2 = (bd2) view;
            z2 = ((e) zv1Var).inPreviewMode;
            if (z2) {
                bd2Var2.setHighlighted(true);
            } else {
                bd2Var2.r3();
            }
        }
    }
}
