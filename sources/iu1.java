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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class iu1 extends dh9 {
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

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public final void F(boolean z) {
        zv1 zv1Var = this.R;
        if (moc.w(zv1Var.f)) {
            if (z) {
                zv1Var.xd = true;
            }
            if (this.J < 0 || I()) {
                return;
            }
            super.s(this.J);
            N();
        }
    }

    public final ArrayList G() {
        return this.M ? this.N : this.O ? this.Q : this.R.N6;
    }

    public final void H(fc7 fc7Var) {
        zv1 zv1Var = this.R;
        int childCount = zv1Var.B0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zv1Var.B0.getChildAt(i);
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                if (yd2Var.getMessageObject() == fc7Var) {
                    yd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        zv1 zv1Var = this.R;
        return moc.x(zv1Var.f) && zv1Var.c() == 0 && !zv1Var.xd && zv1Var.h4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.N6;
        if (l21.a) {
            zf4.b("notify data set changed fragmentOpened=" + zv1Var.h6);
        }
        if (z && zv1Var.h6) {
            li9 itemAnimator = zv1Var.B0.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            zv1Var.B0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            fc7 fc7Var = (fc7) arrayList.get(size);
            if (fc7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = fc7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = zv1Var.V6;
        if ((zArr[0] && (zv1Var.e7 == 0 || zArr[1])) || z2) {
            z3 = ((e) zv1Var).fragmentBeginToShow;
            zv1Var.W4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        fc7 messageObject;
        if (l21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            nu9.s(z ? " with thanos effect" : "", sb);
        }
        zv1 zv1Var = this.R;
        z2 = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (z2) {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            yr1Var.setItemAnimator(null);
        }
        if (z && zv1Var.C0 != null) {
            li9 itemAnimator2 = zv1Var.B0.getItemAnimator();
            as1 as1Var2 = zv1Var.C0;
            if (itemAnimator2 == as1Var2) {
                cj9 N = zv1Var.B0.N(i);
                if (N == null) {
                    as1Var2.getClass();
                } else {
                    as1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof yd2) && (messageObject = ((yd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.N6;
        if (zv1Var.D0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!zv1Var.S4 && zv1Var.e8 != null) {
            int childCount = zv1Var.B0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = zv1Var.B0.getChildAt(i4);
                if (childAt instanceof yd2) {
                    fc7 messageObject = ((yd2) childAt).getMessageObject();
                    fc7 fc7Var = zv1Var.e8;
                    if (messageObject == fc7Var) {
                        if (arrayList.indexOf(fc7Var) >= 0) {
                            i2 = arrayList.indexOf(zv1Var.e8) + this.K;
                            i3 = zv1Var.g7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            zv1Var.D0.g1(i2, i3);
        }
    }

    public final yd2 M(fc7 fc7Var, boolean z, boolean z2) {
        zv1 zv1Var = this.R;
        if (z) {
            int childCount = zv1Var.B0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = zv1Var.B0.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject() == fc7Var && TextUtils.equals(yd2Var.C5, yd2Var.T5.k.post_author)) {
                        yd2Var.L3(fc7Var, yd2Var.getCurrentMessagesGroup(), yd2Var.U2(), yd2Var.V2(), yd2Var.L2(), yd2Var.P2());
                        return yd2Var;
                    }
                }
                i++;
                fc7Var = fc7Var;
            }
        }
        fc7 fc7Var2 = fc7Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : zv1Var.N6).indexOf(fc7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = zv1.Ud;
        zv1.Ud = i2 + 1;
        fc7Var2.m1 = i2;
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
        TLRPC.PeerSettings D1;
        TLRPC.PeerSettings D12;
        int i2;
        zv1 zv1Var = this.R;
        boolean[] zArr = zv1Var.V6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : zv1Var.N6;
        if (zv1Var.h4 == 3 && zv1Var.tb) {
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
            if (user4 != null && !moc.v(user4) && !moc.B(zv1Var.f)) {
                TLRPC.PeerSettings D13 = zv1Var.getMessagesController().D1(zv1Var.f.id);
                int i4 = hoc.R;
                if (D13 != null && ((D13.phone_country != null || D13.registration_month != null) && !pk7.L2(zv1Var.f) && zv1Var.h4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (moc.B(zv1Var.f) || ((user = zv1Var.f) != null && user.bot && !pk7.L2(user) && zv1Var.h4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = zv1Var.X6;
            if (((!zArr2[0] || (zv1Var.e7 != 0 && !zArr2[1])) && !zv1Var.Y6) || zv1Var.Gb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = zv1Var.f;
                if (user2 != null && !moc.v(user2) && !moc.B(zv1Var.f)) {
                    D1 = zv1Var.getMessagesController().D1(zv1Var.f.id);
                    int i9 = hoc.R;
                    if (D1 != null && ((D1.phone_country != null || D1.registration_month != null) && !pk7.L2(zv1Var.f) && zv1Var.h4 == 0 && zArr[0])) {
                        D12 = zv1Var.getMessagesController().D1(zv1Var.f.id);
                        i2 = D12.name_change_date;
                        if (i2 != 0) {
                            int i10 = D12.photo_change_date;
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
                                i = zv1Var.h4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !bc9.g(zv1Var.g4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (zv1Var.e7 == 0 || zArr[1])) && (bm.S1() || zv1Var.w4 || zv1Var.f != null) : !this.P) {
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
                        if (D12.photo_change_date != 0) {
                            int i17 = this.r;
                            this.r = i17 + 1;
                            this.H = i17;
                        }
                        int i132 = this.r;
                        this.r = i132 + 1;
                        this.E = i132;
                        i = zv1Var.h4;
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
                if ((!moc.B(zv1Var.f) || ((user3 = zv1Var.f) != null && user3.bot && !pk7.L2(user3) && zv1Var.h4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = zv1Var.h4;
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
            D1 = zv1Var.getMessagesController().D1(zv1Var.f.id);
            int i92 = hoc.R;
            if (D1 != null) {
                D12 = zv1Var.getMessagesController().D1(zv1Var.f.id);
                i2 = D12.name_change_date;
                if (i2 != 0) {
                }
                if (D12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = zv1Var.h4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!moc.B(zv1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = zv1Var.h4;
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

    @Override // gi9
    public final int b() {
        this.y = -5;
        zv1 zv1Var = this.R;
        kp6 kp6Var = zv1Var.y8;
        if (zv1Var.f6.get(zv1Var.t4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = zv1Var.f;
        if (user == null || !user.bot || zv1Var.h4 != 0 || ((kp6Var.m() <= 0 || (((TL_bots.BotInfo) kp6Var.f(zv1Var.f.id)).description == null && ((TL_bots.BotInfo) kp6Var.f(zv1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) kp6Var.f(zv1Var.f.id)).description_document == null)) && !moc.B(zv1Var.f) && !moc.w(zv1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // gi9
    public final long c(int i) {
        zv1 zv1Var = this.R;
        if (zv1Var.f6.get(zv1Var.t4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : zv1Var.N6;
        if (i >= this.K && i < this.L) {
            return ((fc7) arrayList.get(i - r1)).m1;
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

    @Override // gi9
    public final int d(int i) {
        zv1 zv1Var = this.R;
        if (zv1Var.f6.get(zv1Var.t4, 0) != 0 && i == this.y) {
            ac2 ac2Var = ac2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            ac2 ac2Var2 = ac2.a;
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ac2.c((fc7) (this.M ? this.N : this.O ? this.Q : zv1Var.N6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            ac2 ac2Var3 = ac2.a;
            return 3;
        }
        if (i == this.E) {
            ac2 ac2Var4 = ac2.a;
            return 6;
        }
        if (i == this.I || i == this.H) {
            ac2 ac2Var5 = ac2.a;
            return 7;
        }
        if (i == this.J) {
            ac2 ac2Var6 = ac2.a;
            return 8;
        }
        ac2 ac2Var7 = ac2.a;
        return 4;
    }

    @Override // dh9, gi9
    public final void f() {
        J(false);
    }

    @Override // dh9, gi9
    public final void g(int i) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item changed " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        if (!z || zv1Var.d1) {
            zv1Var.B0.setItemAnimator(null);
        } else {
            li9 itemAnimator = zv1Var.B0.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // dh9, gi9
    public final void i(int i) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item inserted " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (z) {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            yr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // gi9
    public final void j(int i, int i2) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item moved" + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (z) {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            yr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // dh9, gi9
    public final void m(int i, int i2) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item range changed " + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (z) {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            yr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // dh9, gi9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.N6;
        if (l21.a) {
            zf4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (z) {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            yr1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            fc7 fc7Var = (fc7) arrayList.get(i3 - i4);
            fc7 fc7Var2 = (fc7) arrayList.get((i3 - this.K) - 1);
            if ((zv1Var.e != null && fc7Var.d1() == fc7Var2.d1()) || (zv1Var.f != null && fc7Var.Y3() == fc7Var2.Y3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // dh9, gi9
    public final void q(int i, int i2) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item range removed" + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (z) {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            yr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // dh9, gi9
    public final void s(int i) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item removed " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (z) {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            yr1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.Y4.containsKey(java.lang.Integer.valueOf(((fc7) r8.get(0)).i1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03a2, code lost:
    
        if (r4.h4 != 9) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0540, code lost:
    
        if (r4.h4 != 9) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x05c1, code lost:
    
        if (r9 != r18) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x05f2, code lost:
    
        if (fc7.F1(r5.k.peer_id) == fc7.F1(r8.k.peer_id)) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0665, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x060c, code lost:
    
        if (r8.V1() == r5.V1()) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0663, code lost:
    
        if (fc7.F1(r2) == fc7.F1(r5.k.fwd_from.from_id)) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0927, code lost:
    
        if (r4.C0 == null) goto L542;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x03e8, code lost:
    
        if (r4.h4 != 9) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x0413, code lost:
    
        if (fc7.F1(r5.k.peer_id) == fc7.F1(r8.k.peer_id)) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0487, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0485, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x042d, code lost:
    
        if (r8.V1() == r5.V1()) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x0483, code lost:
    
        if (fc7.F1(r9) == fc7.F1(r5.k.fwd_from.from_id)) goto L262;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0255 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0962  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0971  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0289  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v13 */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        lr0 lr0Var;
        int i2;
        int i3;
        int i4;
        fc7 fc7Var;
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
        as1 as1Var;
        bc7 bc7Var;
        ps1 ps1Var;
        a aVar;
        int i10;
        byte b;
        a aVar2;
        a aVar3;
        boolean z13;
        boolean z14;
        r rVar;
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        String str3;
        boolean equals;
        boolean z15;
        boolean z16;
        boolean z17;
        long j2;
        long j3;
        int i11;
        int i12;
        int i13;
        String str4;
        boolean z18;
        int i14;
        TLRPC.ChatFull chatFull;
        View view = cj9Var.a;
        zv1 zv1Var = this.R;
        kp6 kp6Var = zv1Var.y8;
        ArrayList arrayList3 = zv1Var.L4;
        HashMap hashMap = zv1Var.M4;
        if (i == this.x || i == this.y) {
            lr0 lr0Var2 = (lr0) view;
            if (moc.B(zv1Var.f)) {
                lr0Var = lr0Var2;
                lr0Var.b(false, 0L, wi6.M0(2131745857, null), null, null, null);
            } else {
                TLRPC.User user = zv1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = kp6Var.m() != 0 ? (TL_bots.BotInfo) kp6Var.f(zv1Var.f.id) : null;
                    boolean z19 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && moc.v(zv1Var.f) && (userFull = zv1Var.v8) != null && userFull.bot_manager_id != 0 && zv1Var.f.bot_can_edit;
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
                    if (z19) {
                        i2 = ((e) zv1Var).currentAccount;
                        str = qi3.k(i2, zv1Var.v8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    lr0Var = lr0Var2;
                    lr0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    lr0Var = lr0Var2;
                    lr0Var.b(false, 0L, wi6.M0(2131743094, null), null, null, null);
                }
            }
            zv1Var.Qc(lr0Var);
            return;
        }
        if (i == this.J) {
            ((vp0) view).setDialogId(zv1Var.a());
            return;
        }
        if (i == this.E) {
            hoc hocVar = (hoc) view;
            TLRPC.EncryptedChat encryptedChat = zv1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : zv1Var.a();
            hocVar.b(a, zv1Var.getMessagesController().D1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((cd2) view).setProgressVisible(zv1Var.c7 > 1);
            return;
        }
        if (i == this.I) {
            if (zv1Var.getMessagesController().D1(zv1Var.a()) != null) {
                ((im1) view).setCustomText(wi6.a0(null, null, 2131751750, wi6.N(zv1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (zv1Var.getMessagesController().D1(zv1Var.a()) != null) {
                ((im1) view).setCustomText(wi6.a0(null, null, 2131751749, wi6.N(zv1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            im1 im1Var = (im1) view;
            zv1Var.V5();
            im1Var.setMessageObject(zv1Var.Y3);
            int i15 = zv1Var.h4;
            if (i15 == 3) {
                im1Var.setCustomText(wi6.M0(2131745484, null));
            } else if (i15 == 5) {
                im1Var.setCustomText(wi6.M0(2131752646, null));
            } else if (i15 == 9) {
                im1Var.setCustomText(wi6.M0(2131742267, null));
            }
            im1Var.setAlpha(1.0f);
            im1Var.setSpoilersSuppressed(zv1Var.B0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            im1 im1Var2 = (im1) view;
            zv1Var.W5();
            im1Var2.setMessageObject(zv1Var.Z3);
            im1Var2.setCustomText(wi6.M0(2131742268, null));
            im1Var2.setAlpha(1.0f);
            im1Var2.setSpoilersSuppressed(zv1Var.B0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : zv1Var.N6;
        fc7 fc7Var2 = (fc7) arrayList4.get(i - i16);
        if (!(view instanceof yd2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof im1)) {
                if (view instanceof jh2) {
                    jh2 jh2Var = (jh2) view;
                    jh2Var.setText(wi6.M0(2131743315, null));
                    jh2Var.getTextView().setTranslationX(zv1Var.m7() / 2.0f);
                    if (zv1Var.Y7 != 0) {
                        zv1Var.Y7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((fc7Var2 == null || !fc7Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                fc7 fc7Var3 = (fc7) arrayList5.get(i3 - this.K);
                if (fc7Var3 == null || !fc7Var3.l0) {
                    fc7Var = fc7Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    fc7Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (fc7) arrayList5.get(i17 - this.K);
                }
                z = fc7Var == null || !(fc7Var2 == null || fc7Var.c2() == fc7Var2.c2());
            } else {
                z = false;
            }
            im1 im1Var3 = (im1) view;
            im1Var3.E = zv1Var.P7();
            im1Var3.I = zv1Var.d8();
            im1Var3.J = zv1Var.m7();
            im1Var3.F = bf2.c0(zv1Var.e);
            im1Var3.G = bf2.p0(zv1Var.e);
            im1Var3.H = moc.w(zv1Var.f);
            boolean z20 = im1Var3.K != z;
            im1Var3.K = z;
            im1Var3.d0(fc7Var2, z20);
            im1Var3.setAlpha(1.0f);
            im1Var3.setShowTopic(true);
            im1Var3.setSpoilersSuppressed(zv1Var.B0.getScrollState() != 0);
            return;
        }
        yd2 yd2Var = (yd2) view;
        ac7 s7 = zv1Var.s7(fc7Var2);
        yd2Var.i6 = zv1Var.e != null || moc.D(zv1Var.f) || moc.B(zv1Var.f) || zv1Var.h4 == 7;
        yd2Var.y.a(false, false);
        yd2Var.j6 = moc.w(zv1Var.f);
        yd2Var.v6 = zv1Var.a8();
        int i19 = zv1Var.h4;
        yd2Var.k6 = i19 == 3;
        yd2Var.l6 = i19 == 3 && zv1Var.tb;
        TLRPC.User user3 = zv1Var.f;
        yd2Var.m6 = user3 != null && user3.bot;
        yd2Var.n6 = bf2.T(zv1Var.e) && zv1Var.e.megagroup;
        yd2Var.o6 = bf2.c0(zv1Var.e);
        yd2Var.p6 = bf2.p0(zv1Var.e);
        yd2Var.q6 = bf2.c0(zv1Var.e) && zv1Var.y4 && zv1Var.c() == 1;
        yd2Var.r6 = (zv1Var.t4 != 0 || (yd2Var.o6 && zv1Var.y4)) && !yd2Var.p6;
        int i20 = zv1Var.h4;
        if (i20 != 1 && i20 != 9 && bf2.T(zv1Var.e)) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                yd2Var.s6 = z2;
                if (zv1Var.h4 == 0) {
                    if (!zv1Var.Y4.containsKey(Integer.valueOf(fc7Var2.i1()))) {
                        if (s7 != null) {
                            ArrayList arrayList6 = s7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    yd2Var.t6 = z3;
                    i5 = zv1Var.h4;
                    if (i5 != 1 || i5 == 9 || (chatFull = zv1Var.u8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    yd2Var.w6 = j;
                    if (i5 == 7 || zv1Var.e4 != 1) {
                        yd2Var.x6 = moc.B(zv1Var.f);
                    } else {
                        yd2Var.x6 = moc.A(fc7.E0(fc7Var2.k));
                    }
                    yd2Var.y6 = zv1Var.h4 == 2;
                    yd2Var.b7 = zv1Var.P7();
                    yd2Var.c7 = zv1Var.d8();
                    yd2Var.d7 = zv1Var.c8();
                    yd2Var.e7 = zv1Var.l7();
                    yd2Var.f7 = zv1Var.m7();
                    if (fc7Var2.A4()) {
                        bm.L(yd2Var, new vc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (s7 != null) {
                        ArrayList arrayList7 = s7.e;
                        xb7 e = s7.e(fc7Var2);
                        int i22 = -100;
                        if (e == null) {
                            z4 = false;
                            z5 = false;
                            z18 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (s7.i) {
                            i22 = arrayList7.indexOf(e) + i + 1;
                            i6 = arrayList7.indexOf(e) + (i - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z18 = false;
                            z6 = false;
                        } else {
                            if ((e.l & 4) != 0) {
                                i14 = s7.n ? arrayList7.indexOf(e) + (i - arrayList7.size()) : arrayList7.indexOf(e) + i + 1;
                                z18 = false;
                                z6 = false;
                            } else {
                                z18 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((e.l & 8) != 0) {
                                i22 = s7.n ? arrayList7.indexOf(e) + i + 1 : arrayList7.indexOf(e) + (i - arrayList7.size());
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            z5 = z4;
                            i6 = i22;
                            i22 = i14;
                        }
                        int i23 = i22;
                        z7 = z18;
                        i7 = i23;
                    } else {
                        i6 = i - 1;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                        i7 = i + 1;
                        z7 = false;
                    }
                    int d2 = d(i6);
                    d = d(i7);
                    d(i21);
                    if ((fc7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d2 == cj9Var.f) {
                        arrayList2 = arrayList;
                        fc7 fc7Var4 = (fc7) arrayList2.get(i6 - this.K);
                        z8 = z4;
                        if (fc7Var4.Y3() == fc7Var2.Y3()) {
                            if (zv1Var.R7()) {
                                i13 = i7;
                                z5 = true;
                                if (z5) {
                                    TLRPC.Message message2 = fc7Var4.k;
                                    i8 = i13;
                                    if (message2 == null || message2.paid_message_stars <= 0) {
                                        if (fc7Var2.I3() || fc7Var4.I3()) {
                                            if (fc7Var2.I3() && fc7Var4.I3() && Math.abs(fc7Var4.k.fwd_from.date - fc7Var2.k.fwd_from.date) <= 300) {
                                                TLRPC.MessageFwdHeader messageFwdHeader2 = fc7Var4.k.fwd_from;
                                                String str6 = messageFwdHeader2.from_name;
                                                if (str6 == null || (str4 = fc7Var2.k.fwd_from.from_name) == null) {
                                                    TLRPC.Peer peer = messageFwdHeader2.from_id;
                                                    if (peer != null && fc7Var2.k.fwd_from.from_id != null) {
                                                    }
                                                } else {
                                                    boolean equals2 = str6.equals(str4);
                                                    z5 = equals2;
                                                    if (qi3.n(fc7Var4.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                                        z5 = false;
                                                    }
                                                }
                                            }
                                        } else if (zv1Var.e != null) {
                                            long d1 = fc7Var4.d1();
                                            z5 = d1 == fc7Var2.d1();
                                            if (!z8) {
                                                if (z5) {
                                                    if (d1 < 0) {
                                                        if (zv1Var.e.megagroup) {
                                                        }
                                                    }
                                                }
                                            }
                                            if (qi3.n(fc7Var4.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (!moc.D(zv1Var.f) && !moc.B(zv1Var.f)) {
                                                if (zv1Var.h4 == 7) {
                                                }
                                                if (qi3.n(fc7Var4.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                                }
                                            } else if (!fc7Var2.h4() && !fc7Var4.h4()) {
                                            }
                                            z5 = equals2;
                                            if (qi3.n(fc7Var4.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                    }
                                    z5 = false;
                                    if (qi3.n(fc7Var4.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    i8 = i13;
                                }
                            } else {
                                i13 = i7;
                                z5 = true;
                                if (z5) {
                                }
                            }
                        }
                        i13 = i7;
                        z5 = false;
                        if (z5) {
                        }
                    } else {
                        i8 = i7;
                        arrayList2 = arrayList;
                        z8 = z4;
                    }
                    i9 = i8 - this.K;
                    if (i9 >= 0 || i9 >= arrayList2.size()) {
                        z9 = true;
                    } else {
                        fc7 fc7Var5 = (fc7) arrayList2.get(i8 - this.K);
                        if (fc7Var5 != null && fc7Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            fc7Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (fc7) arrayList2.get(i24 - this.K);
                        }
                        z9 = fc7Var5 == null || fc7Var5.c2() != fc7Var2.c2();
                    }
                    int i26 = this.K;
                    boolean z21 = i == i26;
                    if (d == cj9Var.f) {
                        fc7 fc7Var6 = (fc7) arrayList2.get(i8 - i26);
                        if (!(fc7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && fc7Var6.Y3() == fc7Var2.Y3()) {
                            if (zv1Var.R7()) {
                                z7 = true;
                                if (z7) {
                                    if (fc7Var2.I3() || fc7Var6.I3()) {
                                        if (fc7Var2.I3() && fc7Var6.I3() && Math.abs(fc7Var2.k.fwd_from.date - fc7Var6.k.fwd_from.date) <= 300) {
                                            TLRPC.MessageFwdHeader messageFwdHeader3 = fc7Var6.k.fwd_from;
                                            String str7 = messageFwdHeader3.from_name;
                                            if (str7 == null || (str3 = fc7Var2.k.fwd_from.from_name) == null) {
                                                TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                                if (peer2 != null && fc7Var2.k.fwd_from.from_id != null) {
                                                }
                                            } else {
                                                equals = str7.equals(str3);
                                                z7 = equals;
                                                if (qi3.n(fc7Var6.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (qi3.n(fc7Var6.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (zv1Var.e != null) {
                                            long d12 = fc7Var6.d1();
                                            boolean z22 = (d12 != fc7Var2.d1() || fc7Var2.I3() || fc7Var6.I3()) ? false : true;
                                            if (!z6 && z22 && d12 < 0 && zv1Var.e.megagroup && zv1Var.h4 != 9) {
                                                z22 = false;
                                            }
                                            if (z22 && zv1Var.S7()) {
                                                TLRPC.TL_forumTopic tL_forumTopic = fc7Var2.j1;
                                                if (tL_forumTopic == null) {
                                                    i12 = ((e) zv1Var).currentAccount;
                                                    z16 = true;
                                                    z17 = false;
                                                    j2 = fc7.f2(i12, fc7Var2.k, true, false);
                                                } else {
                                                    z16 = true;
                                                    z17 = false;
                                                    j2 = tL_forumTopic.id;
                                                }
                                                TLRPC.TL_forumTopic tL_forumTopic2 = fc7Var6.j1;
                                                if (tL_forumTopic2 == null) {
                                                    i11 = ((e) zv1Var).currentAccount;
                                                    z15 = z22;
                                                    j3 = fc7.f2(i11, fc7Var6.k, z16, z17);
                                                } else {
                                                    z15 = z22;
                                                    j3 = tL_forumTopic2.id;
                                                }
                                            } else {
                                                z15 = z22;
                                            }
                                            equals = z15;
                                            z7 = equals;
                                            if (qi3.n(fc7Var6.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                            }
                                        } else {
                                            if (moc.D(zv1Var.f) || moc.B(zv1Var.f)) {
                                                if (!fc7Var2.h4() && !fc7Var6.h4()) {
                                                }
                                                z7 = false;
                                                if (qi3.n(fc7Var6.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                                }
                                            } else {
                                                if (zv1Var.h4 == 7) {
                                                }
                                                if (qi3.n(fc7Var6.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                                }
                                            }
                                            z7 = equals;
                                            if (qi3.n(fc7Var6.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                            }
                                        }
                                        equals = false;
                                        z7 = equals;
                                        if (qi3.n(fc7Var6.k.guestchat_via_from) != qi3.n(fc7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                }
                            } else {
                                z7 = true;
                                if (z7) {
                                }
                            }
                        }
                        z7 = false;
                        if (z7) {
                        }
                    }
                    if (bf2.T(zv1Var.e) && zv1Var.e.megagroup && fc7Var2.d1() <= 0 && (messageFwdHeader = fc7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                        if (!z6) {
                            z7 = false;
                        }
                        if (!z8) {
                            z5 = false;
                        }
                    }
                    if (!z6 && (message = fc7Var2.k) != null && message.paid_message_stars > 0) {
                        z7 = false;
                    }
                    boolean z23 = false;
                    fc7Var2.s6(false);
                    if (s7 != null) {
                        ArrayList arrayList8 = s7.d;
                        int i27 = 0;
                        while (i27 < arrayList8.size()) {
                            ((fc7) arrayList8.get(i27)).s6(z23);
                            i27++;
                            z23 = false;
                        }
                    }
                    if (!zv1Var.ub) {
                        z10 = z5;
                        z11 = z7;
                    } else {
                        if (s7 != null) {
                            z12 = true;
                            z10 = false;
                            z11 = false;
                            yd2Var.setShowTopic(z12);
                            yd2Var.L3(fc7Var2, s7, z10, z11, z9, z21);
                            yd2Var.setSpoilersSuppressed(zv1Var.B0.getScrollState() == 0);
                            yd2Var.setHighlighted(zv1Var.g8 == Integer.MAX_VALUE && fc7Var2.i1() == zv1Var.g8);
                            if (yd2Var.A6) {
                                if (zv1Var.k8 != null) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    yd2Var.H3(true, zv1Var.n8, zv1Var.k8, zv1Var.i8 || currentTimeMillis - zv1Var.j8 < 200);
                                    if (zv1Var.i8) {
                                        zv1Var.j8 = currentTimeMillis;
                                    }
                                    zv1Var.i8 = false;
                                } else {
                                    Integer num = zv1Var.l8;
                                    if (num != null) {
                                        yd2Var.F3(num.intValue());
                                    } else {
                                        byte[] bArr = zv1Var.m8;
                                        if (bArr != null) {
                                            yd2Var.D3(bArr);
                                        }
                                    }
                                }
                                if (zv1Var.g8 != Integer.MAX_VALUE) {
                                    zv1Var.Hc();
                                }
                                indexOf = arrayList3.indexOf(fc7Var2);
                                if (indexOf != -1) {
                                    if (fc7Var2.D == 5 && (rVar = zv1Var.r3) != null && rVar.getTextureView() != null) {
                                        an1 an1Var = zv1Var.J7;
                                        if (an1Var != null) {
                                            bm.r(an1Var);
                                            zv1Var.J7 = null;
                                        }
                                        yd2Var.getViewTreeObserver().addOnPreDrawListener(new gu1(this, yd2Var, (byte) 0));
                                    } else if ((fc7Var2.S2() && !fc7Var2.O2()) || ((bc7Var = fc7Var2.N1) != null && bc7Var.h)) {
                                        if (!fc7Var2.N1.h || (ps1Var = zv1Var.b0) == null || ps1Var.M0 == null) {
                                            yd2Var.getViewTreeObserver().addOnPreDrawListener(new gu1(this, yd2Var, (byte) 1));
                                        } else {
                                            aVar = ((e) zv1Var).actionBar;
                                            if (aVar.getVisibility() == 0) {
                                                aVar2 = ((e) zv1Var).actionBar;
                                                int translationY = (int) aVar2.getTranslationY();
                                                aVar3 = ((e) zv1Var).actionBar;
                                                int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                at1 at1Var = zv1Var.E1;
                                                int currentHeight = measuredHeight + (at1Var != null ? at1Var.getCurrentHeight() : 0);
                                                ns1 ns1Var = zv1Var.F1;
                                                int currentHeight2 = currentHeight + (ns1Var != null ? ns1Var.getCurrentHeight() : 0);
                                                z13 = ((e) zv1Var).inPreviewMode;
                                                i10 = (z13 ? bm.m : 0) + currentHeight2;
                                            } else {
                                                i10 = 0;
                                            }
                                            float f = i10 + zv1Var.U9;
                                            float height = zv1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                            fe7 fe7Var = zv1Var.b0.M0;
                                            Rect rect = fe7Var.y0;
                                            if (!fe7Var.u0) {
                                                fe7Var.r = true;
                                                fe7Var.u0 = true;
                                                wd7 wd7Var = fe7Var.X;
                                                if (wd7Var != null) {
                                                    wd7Var.invalidate();
                                                }
                                                b02 b02Var = fe7Var.W;
                                                if (b02Var != null) {
                                                    b02Var.invalidate();
                                                }
                                                if (fe7Var.Q != null) {
                                                    fe7Var.v0 = yd2Var;
                                                    yd2Var.setVisibility(4);
                                                    fe7Var.w0 = f;
                                                    fe7Var.x0 = height;
                                                    yd2 yd2Var2 = fe7Var.Q;
                                                    yd2 yd2Var3 = fe7Var.v0;
                                                    yd2Var2.i6 = yd2Var3.i6;
                                                    yd2Var2.r6 = yd2Var3.r6;
                                                    yd2Var2.k6 = yd2Var3.k6;
                                                    yd2Var2.m6 = yd2Var3.m6;
                                                    yd2Var2.o6 = yd2Var3.o6;
                                                    yd2Var2.q6 = yd2Var3.q6;
                                                    yd2Var2.K3(yd2Var.getMessageObject(), null, yd2Var.U2(), yd2Var.V2(), yd2Var.L2());
                                                    fe2 transitionParams = fe7Var.Q.getTransitionParams();
                                                    transitionParams.h = fe7Var.Q.getTransitionParams().a();
                                                    Rect rect2 = transitionParams.E0;
                                                    transitionParams.L1 = 0.0f;
                                                    if (fe7Var.Q.getTransitionParams().E0.left == fe7Var.Q.getBackgroundDrawableLeft() && rect2.top == fe7Var.Q.getBackgroundDrawableTop() && rect2.bottom == fe7Var.Q.getBackgroundDrawableBottom()) {
                                                        b = 1;
                                                    } else {
                                                        rect.bottom = -(fe7Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                        rect.top = -(fe7Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                        if (yd2Var.getMessageObject().Y3()) {
                                                            rect.left = -(fe7Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                            rect.right = 0;
                                                        } else {
                                                            rect.left = 0;
                                                            rect.right = fe7Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                        }
                                                        b = 1;
                                                        transitionParams.x0 = true;
                                                    }
                                                    int i28 = fe7Var.Q.Rc;
                                                } else {
                                                    b = 1;
                                                }
                                                fe7Var.c(new qd7(fe7Var, b), false);
                                                fe7Var.F.invalidate();
                                                xw7.f(fe7Var.c).n(fe7Var, xw7.A3);
                                            }
                                            zv1Var.b0.M0 = null;
                                        }
                                    }
                                    arrayList3.remove(indexOf);
                                    ps1 ps1Var2 = zv1Var.b0;
                                    Runnable runnable = ps1Var2.g0;
                                    if (runnable != null) {
                                        bm.r(runnable);
                                        z14 = true;
                                        ps1Var2.h0 = true;
                                        ps1Var2.g0.run();
                                        ps1Var2.g0 = null;
                                    } else {
                                        z14 = true;
                                    }
                                    zv1Var.b0.R0(z14);
                                }
                                if (!hashMap.isEmpty() && hashMap.containsKey(fc7Var2.I0())) {
                                    hashMap.remove(fc7Var2.I0());
                                    as1Var = zv1Var.C0;
                                    if (as1Var != null) {
                                        yb2 yb2Var = zv1Var.i1;
                                        as1Var.O = cj9Var;
                                        as1Var.P = yb2Var;
                                        r13 = 0;
                                        as1Var.N = false;
                                        if (yd2Var.Gb) {
                                            yd2Var.Gb = r13;
                                            yd2Var.setVisibility(r13);
                                        }
                                        zv1Var.Xb(yd2Var);
                                    }
                                }
                                r13 = 0;
                                if (yd2Var.Gb) {
                                }
                                zv1Var.Xb(yd2Var);
                            }
                            if (zv1Var.h4 == 7 && zv1Var.K3 != null && (str2 = zv1Var.J3) != null) {
                                yd2Var.G3(str2);
                            }
                            if (zv1Var.g8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(fc7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                                hashMap.remove(fc7Var2.I0());
                                as1Var = zv1Var.C0;
                                if (as1Var != null) {
                                }
                            }
                            r13 = 0;
                            if (yd2Var.Gb) {
                            }
                            zv1Var.Xb(yd2Var);
                        }
                        z11 = z5;
                        z10 = z7;
                    }
                    z12 = true;
                    yd2Var.setShowTopic(z12);
                    yd2Var.L3(fc7Var2, s7, z10, z11, z9, z21);
                    yd2Var.setSpoilersSuppressed(zv1Var.B0.getScrollState() == 0);
                    yd2Var.setHighlighted(zv1Var.g8 == Integer.MAX_VALUE && fc7Var2.i1() == zv1Var.g8);
                    if (yd2Var.A6) {
                    }
                    if (zv1Var.h4 == 7) {
                        yd2Var.G3(str2);
                    }
                    if (zv1Var.g8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(fc7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r13 = 0;
                    if (yd2Var.Gb) {
                    }
                    zv1Var.Xb(yd2Var);
                }
                z3 = false;
                yd2Var.t6 = z3;
                i5 = zv1Var.h4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                yd2Var.w6 = j;
                if (i5 == 7) {
                }
                yd2Var.x6 = moc.B(zv1Var.f);
                yd2Var.y6 = zv1Var.h4 == 2;
                yd2Var.b7 = zv1Var.P7();
                yd2Var.c7 = zv1Var.d8();
                yd2Var.d7 = zv1Var.c8();
                yd2Var.e7 = zv1Var.l7();
                yd2Var.f7 = zv1Var.m7();
                if (fc7Var2.A4()) {
                }
                int i212 = i + 2;
                if (s7 != null) {
                }
                int d22 = d(i6);
                d = d(i7);
                d(i212);
                if (fc7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
                }
                i8 = i7;
                arrayList2 = arrayList;
                z8 = z4;
                i9 = i8 - this.K;
                if (i9 >= 0) {
                }
                z9 = true;
                int i262 = this.K;
                if (i == i262) {
                }
                if (d == cj9Var.f) {
                }
                if (bf2.T(zv1Var.e)) {
                    if (!z6) {
                    }
                    if (!z8) {
                    }
                }
                if (!z6) {
                    z7 = false;
                }
                boolean z232 = false;
                fc7Var2.s6(false);
                if (s7 != null) {
                }
                if (!zv1Var.ub) {
                }
                z12 = true;
                yd2Var.setShowTopic(z12);
                yd2Var.L3(fc7Var2, s7, z10, z11, z9, z21);
                yd2Var.setSpoilersSuppressed(zv1Var.B0.getScrollState() == 0);
                yd2Var.setHighlighted(zv1Var.g8 == Integer.MAX_VALUE && fc7Var2.i1() == zv1Var.g8);
                if (yd2Var.A6) {
                }
                if (zv1Var.h4 == 7) {
                }
                if (zv1Var.g8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(fc7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r13 = 0;
                if (yd2Var.Gb) {
                }
                zv1Var.Xb(yd2Var);
            }
        }
        z2 = false;
        yd2Var.s6 = z2;
        if (zv1Var.h4 == 0) {
        }
        z3 = false;
        yd2Var.t6 = z3;
        i5 = zv1Var.h4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        yd2Var.w6 = j;
        if (i5 == 7) {
        }
        yd2Var.x6 = moc.B(zv1Var.f);
        yd2Var.y6 = zv1Var.h4 == 2;
        yd2Var.b7 = zv1Var.P7();
        yd2Var.c7 = zv1Var.d8();
        yd2Var.d7 = zv1Var.c8();
        yd2Var.e7 = zv1Var.l7();
        yd2Var.f7 = zv1Var.m7();
        if (fc7Var2.A4()) {
        }
        int i2122 = i + 2;
        if (s7 != null) {
        }
        int d222 = d(i6);
        d = d(i7);
        d(i2122);
        if (fc7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
        }
        i8 = i7;
        arrayList2 = arrayList;
        z8 = z4;
        i9 = i8 - this.K;
        if (i9 >= 0) {
        }
        z9 = true;
        int i2622 = this.K;
        if (i == i2622) {
        }
        if (d == cj9Var.f) {
        }
        if (bf2.T(zv1Var.e)) {
        }
        if (!z6) {
        }
        boolean z2322 = false;
        fc7Var2.s6(false);
        if (s7 != null) {
        }
        if (!zv1Var.ub) {
        }
        z12 = true;
        yd2Var.setShowTopic(z12);
        yd2Var.L3(fc7Var2, s7, z10, z11, z9, z21);
        yd2Var.setSpoilersSuppressed(zv1Var.B0.getScrollState() == 0);
        yd2Var.setHighlighted(zv1Var.g8 == Integer.MAX_VALUE && fc7Var2.i1() == zv1Var.g8);
        if (yd2Var.A6) {
        }
        if (zv1Var.h4 == 7) {
        }
        if (zv1Var.g8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(fc7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r13 = 0;
        if (yd2Var.Gb) {
        }
        zv1Var.Xb(yd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [eu1, lr0] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        fu1 fu1Var;
        int i4;
        View view2;
        int i5;
        ac2 ac2Var = ac2.M[i];
        ac2 ac2Var2 = ac2.a;
        zv1 zv1Var = this.R;
        if (ac2Var == ac2Var2) {
            i5 = ((e) zv1Var).currentAccount;
            yd2 yd2Var = new yd2(this.h, i5, true, zv1Var.gb, zv1Var.Ia);
            yd2Var.setResourcesProvider(zv1Var.Ia);
            jv1 jv1Var = zv1Var.zd;
            if (jv1Var == null) {
                jv1Var = new jv1(zv1Var);
                zv1Var.zd = jv1Var;
            }
            yd2Var.setDelegate(jv1Var);
            yd2Var.oc = zv1Var.Tc;
            view = yd2Var;
            if (zv1Var.h == null) {
                yd2Var.setAllowAssistant(true);
                view = yd2Var;
            }
        } else {
            boolean b = ac2Var.b();
            Context context = this.h;
            if (b) {
                im1 B = im1.B(context, ac2Var, true, zv1Var.Ia);
                B.setAlwaysVisibleToUser(true);
                B.setInvalidateColors(true);
                B.setDelegate(new du1(this));
                view = B;
            } else {
                if (ac2Var == ac2.c) {
                    jh2 jh2Var = new jh2(context, zv1Var.Ia);
                    view2 = jh2Var;
                    if (!zv1Var.R7()) {
                        r1c.X(jh2Var.getTextView(), p0c.qf, zv1Var.Ia);
                        r1c.x(jh2Var.getBackgroundLayout(), jh2Var.getBackgroundLayout().getBackground(), p0c.rf, zv1Var.Ia, PorterDuff.Mode.MULTIPLY);
                        view2 = jh2Var;
                    }
                } else {
                    if (ac2Var == ac2.d) {
                        i4 = ((e) zv1Var).currentAccount;
                        ?? eu1Var = new eu1(this, context, i4, zv1Var.Ia);
                        eu1Var.setDelegate(new bf1((Object) this, (byte) 10));
                        fu1Var = eu1Var;
                    } else if (ac2Var == ac2.e) {
                        view2 = new cd2(context, zv1Var.Ia);
                    } else if (ac2Var == ac2.h) {
                        i3 = ((e) zv1Var).currentAccount;
                        view2 = new hoc(i3, zv1Var.Ia, context);
                    } else if (ac2Var == ac2.n) {
                        view2 = new im1(zv1Var.Ia, context, false);
                    } else if (ac2Var == ac2.r) {
                        i2 = ((e) zv1Var).currentAccount;
                        fu1Var = new fu1(this, context, i2, zv1Var.Ia);
                    } else if (ac2Var == ac2.s) {
                        ge2 ge2Var = new ge2(context, zv1Var.Ia);
                        jv1 jv1Var2 = zv1Var.zd;
                        if (jv1Var2 == null) {
                            jv1Var2 = new jv1(zv1Var);
                            zv1Var.zd = jv1Var2;
                        }
                        ge2Var.setDelegate(jv1Var2);
                        view2 = ge2Var;
                    } else {
                        view = null;
                    }
                    view = fu1Var;
                }
                view = view2;
            }
        }
        return j47.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(cj9 cj9Var) {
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
        String Z1;
        ak7 ak7Var;
        zv1 zv1Var = this.R;
        View view = cj9Var.a;
        if (hae.c(view)) {
            zv1Var.N7();
        }
        boolean z8 = view instanceof yd2;
        boolean z9 = true;
        if (z8) {
            yd2 yd2Var = (yd2) view;
            fc7 messageObject = yd2Var.getMessageObject();
            yd2Var.b7 = zv1Var.P7();
            yd2Var.c7 = zv1Var.d8();
            yd2Var.d7 = zv1Var.c8();
            yd2Var.e7 = zv1Var.l7();
            yd2Var.f7 = zv1Var.m7();
            yd2Var.Y3(-1, true, false);
            fc7 fc7Var = zv1Var.W3;
            if (fc7Var != null && fc7Var.U(messageObject)) {
                yd2Var.Y3(zv1Var.X3 ? 1 : 0, false, false);
            }
            if (messageObject.M2() && (Z1 = messageObject.Z1()) != null && (ak7Var = (ak7) zv1Var.getMessagesController().E3.get(Z1.replace("️", ""))) != null) {
                MediaController mediaController = zv1Var.getMediaController();
                k5 accountInstance = zv1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new fh((Object) mediaController, (Object) ak7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.s6(false)) {
                yd2Var.L3(messageObject, yd2Var.getCurrentMessagesGroup(), yd2Var.U2(), yd2Var.V2(), yd2Var.L2(), yd2Var.P2());
            } else {
                ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((fc7) arrayList.get(i)).s6(false);
                    }
                }
            }
            aVar = ((e) zv1Var).actionBar;
            if (aVar.C() || zv1Var.a8()) {
                zv1Var.i8 = false;
                zv1Var.j8 = 0L;
                zv1Var.k8 = null;
                ArrayList arrayList2 = zv1Var.q4;
                yd2Var.x3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = fc7.E0(messageObject.k) == zv1Var.m6 ? 0 : 1;
                if (zv1Var.p6[i2].indexOfKey(messageObject.i1()) >= 0) {
                    zv1Var.Fb(messageObject, yd2Var, i2, false);
                    z3 = true;
                } else {
                    yd2Var.setDrawSelectionBackground(false);
                    yd2Var.z3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                yd2Var.setDrawSelectionBackground(false);
                yd2Var.z3(false, false, false);
                yd2Var.x3(false, false);
                z5 = false;
                z4 = false;
            }
            yd2Var.y3(!z4, z4 && z5);
            if (zv1Var.h4 != 7 || zv1Var.K3 == null || (str = zv1Var.J3) == null) {
                ss1 ss1Var = zv1Var.h3;
                if (ss1Var != null && ss1Var.getVisibility() == 0) {
                    if (zv1Var.getMediaDataController().c1[fc7.E0(messageObject.k) == zv1Var.e7 ? (char) 1 : (char) 0].indexOfKey(messageObject.i1()) >= 0 && zv1Var.getMediaDataController().e1 != null) {
                        yd2Var.G3(zv1Var.getMediaDataController().e1);
                    }
                }
                yd2Var.G3(null);
            } else {
                yd2Var.G3(str);
            }
            z6 = ((e) zv1Var).inPreviewMode;
            if (!z6 || !yd2Var.A6) {
                if (zv1Var.g8 != Integer.MAX_VALUE) {
                    if (yd2Var.getMessageObject() == null || yd2Var.getMessageObject().i1() != zv1Var.g8) {
                        if (yd2Var.getCurrentMessagesGroup() != null) {
                            ac7 currentMessagesGroup2 = yd2Var.getCurrentMessagesGroup();
                            int i3 = zv1Var.g8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                fc7 fc7Var2 = (fc7) arrayList3.get(i4);
                                if (fc7Var2 == null || fc7Var2.i1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    yd2Var.setHighlighted(z7);
                    if (yd2Var.A6) {
                        if (zv1Var.k8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!yd2Var.H3(true, zv1Var.n8, zv1Var.k8, zv1Var.i8 || currentTimeMillis - zv1Var.j8 < 200) && zv1Var.h8) {
                                j41.b0(zv1Var).Q(R.raw.error, 36, wi6.M0(2131746027, null)).k(true);
                            }
                            zv1Var.h8 = false;
                            if (zv1Var.i8) {
                                zv1Var.j8 = currentTimeMillis;
                            }
                            zv1Var.i8 = false;
                        } else {
                            Integer num = zv1Var.l8;
                            if (num != null) {
                                yd2Var.F3(num.intValue());
                            } else {
                                byte[] bArr = zv1Var.m8;
                                if (bArr != null) {
                                    yd2Var.D3(bArr);
                                }
                            }
                        }
                    }
                    if (zv1Var.g8 != Integer.MAX_VALUE) {
                        zv1Var.Hc();
                    }
                }
                z7 = false;
                yd2Var.setHighlighted(z7);
                if (yd2Var.A6) {
                }
                if (zv1Var.g8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof im1) {
            im1 im1Var = (im1) view;
            im1Var.E = zv1Var.P7();
            im1Var.I = zv1Var.d8();
            im1Var.J = zv1Var.m7();
        } else if (view instanceof jh2) {
            ((jh2) view).getTextView().setTranslationX(zv1Var.m7() / 2.0f);
        }
        int b = cj9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        fc7 fc7Var3 = (fc7) (this.M ? this.N : this.O ? this.Q : zv1Var.N6).get(b - i5);
        if (fc7Var3 == null || (message = fc7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) zv1Var).inPreviewMode;
        if (!z && zv1Var.h4 == 0 && !fc7.b5(fc7Var3.k) && !fc7Var3.q4()) {
            int i6 = zv1Var.E6 - 1;
            zv1Var.E6 = i6;
            if (i6 <= 0) {
                zv1Var.E6 = 0;
                zv1Var.F6 = true;
                zv1Var.oc(false);
            } else {
                zv1Var.z1.c(2, i6, true);
            }
            zv1Var.getMessagesController().x3(bf2.T(zv1Var.e) ? zv1Var.e.id : 0L, fc7Var3.i1(), zv1Var.m6);
            fc7Var3.k.media_unread = false;
        }
        if (z8) {
            yd2 yd2Var2 = (yd2) view;
            z2 = ((e) zv1Var).inPreviewMode;
            if (z2) {
                yd2Var2.setHighlighted(true);
            } else {
                yd2Var2.C3();
            }
        }
    }
}
