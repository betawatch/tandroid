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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pu1 extends ed9 {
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
    public final /* synthetic */ gw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public pu1(gw1 gw1Var, Context context) {
        this.R = gw1Var;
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
        TLRPC.User user = gw1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    public final void F(boolean z) {
        gw1 gw1Var = this.R;
        if (ijc.w(gw1Var.f)) {
            if (z) {
                gw1Var.rd = true;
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

    public final void H(k97 k97Var) {
        gw1 gw1Var = this.R;
        int childCount = gw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gw1Var.A0.getChildAt(i);
            if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                if (qd2Var.getMessageObject() == k97Var) {
                    qd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        gw1 gw1Var = this.R;
        return ijc.x(gw1Var.f) && gw1Var.c() == 0 && !gw1Var.rd && gw1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (j21.a) {
            if4.b("notify data set changed fragmentOpened=" + gw1Var.g6);
        }
        if (z && gw1Var.g6) {
            ne9 itemAnimator = gw1Var.A0.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            gw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            if4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            k97 k97Var = (k97) arrayList.get(size);
            if (k97Var.l0) {
                size--;
            } else {
                TLRPC.Message message = k97Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = gw1Var.U6;
        if ((zArr[0] && (gw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) gw1Var).fragmentBeginToShow;
            gw1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        k97 messageObject;
        if (j21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            to9.s(z ? " with thanos effect" : "", sb);
        }
        gw1 gw1Var = this.R;
        z2 = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (z2) {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        if (z && gw1Var.B0 != null) {
            ne9 itemAnimator2 = gw1Var.A0.getItemAnimator();
            es1 es1Var2 = gw1Var.B0;
            if (itemAnimator2 == es1Var2) {
                ef9 L = gw1Var.A0.L(i);
                if (L == null) {
                    es1Var2.getClass();
                } else {
                    es1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof qd2) && (messageObject = ((qd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.r(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (gw1Var.C0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!gw1Var.R4 && gw1Var.c8 != null) {
            int childCount = gw1Var.A0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = gw1Var.A0.getChildAt(i4);
                if (childAt instanceof qd2) {
                    k97 messageObject = ((qd2) childAt).getMessageObject();
                    k97 k97Var = gw1Var.c8;
                    if (messageObject == k97Var) {
                        if (arrayList.indexOf(k97Var) >= 0) {
                            i2 = arrayList.indexOf(gw1Var.c8) + this.K;
                            i3 = gw1Var.h7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            gw1Var.C0.g1(i2, i3);
        }
    }

    public final qd2 M(k97 k97Var, boolean z, boolean z2) {
        gw1 gw1Var = this.R;
        if (z) {
            int childCount = gw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = gw1Var.A0.getChildAt(i);
                if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    if (qd2Var.getMessageObject() == k97Var && TextUtils.equals(qd2Var.B5, qd2Var.S5.k.post_author)) {
                        qd2Var.w3(k97Var, qd2Var.getCurrentMessagesGroup(), qd2Var.I2(), qd2Var.J2(), qd2Var.A2(), qd2Var.E2());
                        return qd2Var;
                    }
                }
                i++;
                k97Var = k97Var;
            }
        }
        k97 k97Var2 = k97Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : gw1Var.M6).indexOf(k97Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = gw1.Od;
        gw1.Od = i2 + 1;
        k97Var2.m1 = i2;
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
        gw1 gw1Var = this.R;
        boolean[] zArr = gw1Var.U6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : gw1Var.M6;
        if (gw1Var.g4 == 3 && gw1Var.ob) {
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
            TLRPC.User user4 = gw1Var.f;
            if (user4 != null && !ijc.v(user4) && !ijc.B(gw1Var.f)) {
                TLRPC.PeerSettings B13 = gw1Var.getMessagesController().B1(gw1Var.f.id);
                int i4 = cjc.Q;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !qh7.K2(gw1Var.f) && gw1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (ijc.B(gw1Var.f) || ((user = gw1Var.f) != null && user.bot && !qh7.K2(user) && gw1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = gw1Var.W6;
            if (((!zArr2[0] || (gw1Var.d7 != 0 && !zArr2[1])) && !gw1Var.X6) || gw1Var.Bb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = gw1Var.f;
                if (user2 != null && !ijc.v(user2) && !ijc.B(gw1Var.f)) {
                    B1 = gw1Var.getMessagesController().B1(gw1Var.f.id);
                    int i9 = cjc.Q;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !qh7.K2(gw1Var.f) && gw1Var.g4 == 0 && zArr[0])) {
                        B12 = gw1Var.getMessagesController().B1(gw1Var.f.id);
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
                                i = gw1Var.g4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !d89.g(gw1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (gw1Var.d7 == 0 || zArr[1])) && (ul.Q1() || gw1Var.v4 || gw1Var.f != null) : !this.P) {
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
                        i = gw1Var.g4;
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
                if ((!ijc.B(gw1Var.f) || ((user3 = gw1Var.f) != null && user3.bot && !qh7.K2(user3) && gw1Var.g4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = gw1Var.g4;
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
        user2 = gw1Var.f;
        if (user2 != null) {
            B1 = gw1Var.getMessagesController().B1(gw1Var.f.id);
            int i92 = cjc.Q;
            if (B1 != null) {
                B12 = gw1Var.getMessagesController().B1(gw1Var.f.id);
                i2 = B12.name_change_date;
                if (i2 != 0) {
                }
                if (B12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = gw1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!ijc.B(gw1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = gw1Var.g4;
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

    @Override // ie9
    public final int b() {
        this.y = -5;
        gw1 gw1Var = this.R;
        qm6 qm6Var = gw1Var.w8;
        if (gw1Var.e6.get(gw1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = gw1Var.f;
        if (user == null || !user.bot || gw1Var.g4 != 0 || ((qm6Var.m() <= 0 || (((TL_bots.BotInfo) qm6Var.f(gw1Var.f.id)).description == null && ((TL_bots.BotInfo) qm6Var.f(gw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) qm6Var.f(gw1Var.f.id)).description_document == null)) && !ijc.B(gw1Var.f) && !ijc.w(gw1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // ie9
    public final long c(int i) {
        gw1 gw1Var = this.R;
        if (gw1Var.e6.get(gw1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : gw1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((k97) arrayList.get(i - r1)).m1;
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

    @Override // ie9
    public final int d(int i) {
        gw1 gw1Var = this.R;
        if (gw1Var.e6.get(gw1Var.s4, 0) != 0 && i == this.y) {
            return 3;
        }
        if (i == this.s || i == this.w) {
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ((k97) (this.M ? this.N : this.O ? this.Q : gw1Var.M6).get(i - i2)).U;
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

    @Override // ed9, ie9
    public final void f() {
        J(false);
    }

    @Override // ed9, ie9
    public final void g(int i) {
        boolean z;
        if (j21.a) {
            if4.b("notify item changed " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        if (!z || gw1Var.c1) {
            gw1Var.A0.setItemAnimator(null);
        } else {
            ne9 itemAnimator = gw1Var.A0.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ed9, ie9
    public final void i(int i) {
        boolean z;
        if (j21.a) {
            if4.b("notify item inserted " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (z) {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ie9
    public final void j(int i, int i2) {
        boolean z;
        if (j21.a) {
            if4.b("notify item moved" + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (z) {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ed9, ie9
    public final void m(int i, int i2) {
        boolean z;
        if (j21.a) {
            if4.b("notify item range changed " + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (z) {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ed9, ie9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (j21.a) {
            if4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (z) {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            k97 k97Var = (k97) arrayList.get(i3 - i4);
            k97 k97Var2 = (k97) arrayList.get((i3 - this.K) - 1);
            if ((gw1Var.e != null && k97Var.a1() == k97Var2.a1()) || (gw1Var.f != null && k97Var.P3() == k97Var2.P3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ed9, ie9
    public final void q(int i, int i2) {
        boolean z;
        if (j21.a) {
            if4.b("notify item range removed" + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (z) {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // ed9, ie9
    public final void r(int i) {
        boolean z;
        if (j21.a) {
            if4.b("notify item removed " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (z) {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            cs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.r(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((k97) r8.get(0)).f1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (k97.C1(r5.k.peer_id) == k97.C1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.S1() == r5.S1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (k97.C1(r8) == k97.C1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (k97.C1(r5.k.peer_id) == k97.C1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.S1() == r5.S1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (k97.C1(r11) == k97.C1(r5.k.fwd_from.from_id)) goto L257;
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        hr0 hr0Var;
        int i2;
        int i3;
        int i4;
        k97 k97Var;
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
        f97 f97Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        es1 es1Var;
        g97 g97Var;
        ts1 ts1Var;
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
        View view = ef9Var.a;
        gw1 gw1Var = this.R;
        qm6 qm6Var = gw1Var.w8;
        ArrayList arrayList3 = gw1Var.K4;
        HashMap hashMap = gw1Var.L4;
        if (i == this.x || i == this.y) {
            hr0 hr0Var2 = (hr0) view;
            if (ijc.B(gw1Var.f)) {
                hr0Var = hr0Var2;
                hr0Var.b(false, 0L, fg6.M0(2131745940, null), null, null, null);
            } else {
                TLRPC.User user = gw1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = qm6Var.m() != 0 ? (TL_bots.BotInfo) qm6Var.f(gw1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && ijc.v(gw1Var.f) && (userFull = gw1Var.t8) != null && userFull.bot_manager_id != 0 && gw1Var.f.bot_can_edit;
                    TLRPC.User user2 = gw1Var.f;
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
                        i2 = ((e) gw1Var).currentAccount;
                        str = ai3.k(i2, gw1Var.t8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    hr0Var = hr0Var2;
                    hr0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    hr0Var = hr0Var2;
                    hr0Var.b(false, 0L, fg6.M0(2131743214, null), null, null, null);
                }
            }
            gw1Var.Oc(hr0Var);
            return;
        }
        if (i == this.J) {
            ((rp0) view).setDialogId(gw1Var.a());
            return;
        }
        if (i == this.E) {
            cjc cjcVar = (cjc) view;
            TLRPC.EncryptedChat encryptedChat = gw1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : gw1Var.a();
            cjcVar.b(a, gw1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((vc2) view).setProgressVisible(gw1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (gw1Var.getMessagesController().B1(gw1Var.a()) != null) {
                ((km1) view).setCustomText(fg6.a0(null, null, 2131751752, fg6.N(gw1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (gw1Var.getMessagesController().B1(gw1Var.a()) != null) {
                ((km1) view).setCustomText(fg6.a0(null, null, 2131751751, fg6.N(gw1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            km1 km1Var = (km1) view;
            gw1Var.W5();
            km1Var.setMessageObject(gw1Var.X3);
            int i15 = gw1Var.g4;
            if (i15 == 3) {
                km1Var.setCustomText(fg6.M0(2131745567, null));
            } else if (i15 == 5) {
                km1Var.setCustomText(fg6.M0(2131752645, null));
            } else if (i15 == 9) {
                km1Var.setCustomText(fg6.M0(2131742393, null));
            }
            km1Var.setAlpha(1.0f);
            km1Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            km1 km1Var2 = (km1) view;
            gw1Var.X5();
            km1Var2.setMessageObject(gw1Var.Y3);
            km1Var2.setCustomText(fg6.M0(2131742394, null));
            km1Var2.setAlpha(1.0f);
            km1Var2.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : gw1Var.M6;
        k97 k97Var2 = (k97) arrayList4.get(i - i16);
        if (!(view instanceof qd2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof km1)) {
                if (view instanceof wg2) {
                    wg2 wg2Var = (wg2) view;
                    wg2Var.setText(fg6.M0(2131743435, null));
                    wg2Var.getTextView().setTranslationX(gw1Var.n7() / 2.0f);
                    if (gw1Var.W7 != 0) {
                        gw1Var.W7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((k97Var2 == null || !k97Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                k97 k97Var3 = (k97) arrayList5.get(i3 - this.K);
                if (k97Var3 == null || !k97Var3.l0) {
                    k97Var = k97Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    k97Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (k97) arrayList5.get(i17 - this.K);
                }
                z = k97Var == null || !(k97Var2 == null || k97Var.Z1() == k97Var2.Z1());
            } else {
                z = false;
            }
            km1 km1Var3 = (km1) view;
            km1Var3.e0 = gw1Var.R7();
            km1Var3.i0 = gw1Var.e8();
            gw1Var.d8();
            gw1Var.m7();
            km1Var3.j0 = gw1Var.n7();
            km1Var3.f0 = se2.c0(gw1Var.e);
            km1Var3.g0 = se2.p0(gw1Var.e);
            km1Var3.h0 = ijc.w(gw1Var.f);
            boolean z17 = km1Var3.k0 != z;
            km1Var3.k0 = z;
            km1Var3.i0(k97Var2, z17);
            km1Var3.setAlpha(1.0f);
            km1Var3.setShowTopic(true);
            km1Var3.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
            return;
        }
        qd2 qd2Var = (qd2) view;
        f97 u7 = gw1Var.u7(k97Var2);
        qd2Var.h6 = gw1Var.e != null || ijc.D(gw1Var.f) || ijc.B(gw1Var.f) || gw1Var.g4 == 7;
        qd2Var.y.a(false, false);
        qd2Var.i6 = ijc.w(gw1Var.f);
        qd2Var.u6 = gw1Var.b8();
        int i19 = gw1Var.g4;
        qd2Var.j6 = i19 == 3;
        qd2Var.k6 = i19 == 3 && gw1Var.ob;
        TLRPC.User user3 = gw1Var.f;
        qd2Var.l6 = user3 != null && user3.bot;
        qd2Var.m6 = se2.T(gw1Var.e) && gw1Var.e.megagroup;
        qd2Var.n6 = se2.c0(gw1Var.e);
        qd2Var.o6 = se2.p0(gw1Var.e);
        qd2Var.p6 = se2.c0(gw1Var.e) && gw1Var.x4 && gw1Var.c() == 1;
        qd2Var.q6 = (gw1Var.s4 != 0 || (qd2Var.n6 && gw1Var.x4)) && !qd2Var.o6;
        int i20 = gw1Var.g4;
        if (i20 != 1 && i20 != 9 && se2.T(gw1Var.e)) {
            TLRPC.Chat chat = gw1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                qd2Var.r6 = z2;
                if (gw1Var.g4 == 0) {
                    if (!gw1Var.X4.containsKey(Integer.valueOf(k97Var2.f1()))) {
                        if (u7 != null) {
                            ArrayList arrayList6 = u7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    qd2Var.s6 = z3;
                    i5 = gw1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = gw1Var.s8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    qd2Var.v6 = j;
                    if (i5 == 7 || gw1Var.d4 != 1) {
                        qd2Var.w6 = ijc.B(gw1Var.f);
                    } else {
                        qd2Var.w6 = ijc.A(k97.B0(k97Var2.k));
                    }
                    qd2Var.x6 = gw1Var.g4 == 2;
                    qd2Var.Y6 = gw1Var.R7();
                    qd2Var.Z6 = gw1Var.e8();
                    qd2Var.a7 = gw1Var.d8();
                    qd2Var.b7 = gw1Var.m7();
                    qd2Var.c7 = gw1Var.n7();
                    if (k97Var2.r4()) {
                        ul.L(qd2Var, new uc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (u7 != null) {
                        ArrayList arrayList7 = u7.e;
                        c97 d2 = u7.d(k97Var2);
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
                    if ((k97Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == ef9Var.f) {
                        arrayList2 = arrayList;
                        k97 k97Var4 = (k97) arrayList2.get(i6 - this.K);
                        if (k97Var4.P3() != k97Var2.P3() || (Math.abs(k97Var4.k.date - k97Var2.k.date) > 300 && gw1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = k97Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!k97Var2.z3() && !k97Var4.z3()) {
                                    if (gw1Var.e != null) {
                                        long a1 = k97Var4.a1();
                                        z18 = a1 == k97Var2.a1();
                                        if (!z4 && z18 && a1 < 0 && gw1Var.e.megagroup && gw1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (ijc.D(gw1Var.f) || ijc.B(gw1Var.f)) {
                                            if (!k97Var2.Y3()) {
                                                if (!k97Var4.Y3()) {
                                                }
                                            }
                                        } else if (gw1Var.g4 == 7) {
                                        }
                                        if (ai3.n(k97Var4.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (ai3.n(k97Var4.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                    }
                                } else if (k97Var2.z3() && k97Var4.z3() && Math.abs(k97Var4.k.fwd_from.date - k97Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = k97Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = k97Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (k97Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (ai3.n(k97Var4.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (ai3.n(k97Var4.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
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
                        k97 k97Var5 = (k97) arrayList2.get(i8 - this.K);
                        if (k97Var5 != null && k97Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            k97Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (k97) arrayList2.get(i24 - this.K);
                        }
                        z8 = k97Var5 == null || k97Var5.Z1() != k97Var2.Z1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == ef9Var.f) {
                        k97 k97Var6 = (k97) arrayList2.get(i8 - i26);
                        z7 = !(k97Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && k97Var6.P3() == k97Var2.P3() && (Math.abs(k97Var6.k.date - k97Var2.k.date) <= 300 || gw1Var.g4 == 9);
                        if (z7) {
                            if (k97Var2.z3() || k97Var6.z3()) {
                                f97Var = u7;
                                if (k97Var2.z3() && k97Var6.z3() && Math.abs(k97Var2.k.fwd_from.date - k97Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = k97Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = k97Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && k97Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (ai3.n(k97Var6.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (ai3.n(k97Var6.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (gw1Var.e != null) {
                                    long a12 = k97Var6.a1();
                                    equals = (a12 != k97Var2.a1() || k97Var2.z3() || k97Var6.z3()) ? false : true;
                                    if (!z6 && equals && a12 < 0 && gw1Var.e.megagroup && gw1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && gw1Var.U7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = k97Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) gw1Var).currentAccount;
                                            z14 = false;
                                            j2 = k97.c2(i12, k97Var2.k, true, false);
                                            f97Var = u7;
                                        } else {
                                            z14 = false;
                                            f97Var = u7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = k97Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) gw1Var).currentAccount;
                                            j3 = k97.c2(i11, k97Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        f97Var = u7;
                                    }
                                    z7 = equals;
                                    if (ai3.n(k97Var6.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    f97Var = u7;
                                    if (ijc.D(gw1Var.f) || ijc.B(gw1Var.f)) {
                                        if (!k97Var2.Y3() && !k97Var6.Y3()) {
                                        }
                                        z7 = false;
                                        if (ai3.n(k97Var6.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (gw1Var.g4 == 7) {
                                        }
                                        if (ai3.n(k97Var6.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (ai3.n(k97Var6.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (ai3.n(k97Var6.k.guestchat_via_from) != ai3.n(k97Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (se2.T(gw1Var.e) && gw1Var.e.megagroup && k97Var2.a1() <= 0 && (messageFwdHeader = k97Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = k97Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            k97Var2.h6(false);
                            f97 f97Var2 = f97Var;
                            if (f97Var != null) {
                                ArrayList arrayList8 = f97Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((k97) arrayList8.get(i27)).h6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (gw1Var.pb) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (f97Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    qd2Var.setShowTopic(z11);
                                    qd2Var.w3(k97Var2, f97Var2, z9, z10, z8, z19);
                                    qd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
                                    qd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && k97Var2.f1() == gw1Var.e8);
                                    if (qd2Var.z6) {
                                        if (gw1Var.i8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            qd2Var.t3(true, gw1Var.l8, gw1Var.i8, gw1Var.g8 || currentTimeMillis - gw1Var.h8 < 200);
                                            if (gw1Var.g8) {
                                                gw1Var.h8 = currentTimeMillis;
                                            }
                                            gw1Var.g8 = false;
                                        } else {
                                            Integer num = gw1Var.j8;
                                            if (num != null) {
                                                qd2Var.r3(num.intValue());
                                            } else {
                                                byte[] bArr = gw1Var.k8;
                                                if (bArr != null) {
                                                    qd2Var.p3(bArr);
                                                }
                                            }
                                        }
                                        if (gw1Var.e8 != Integer.MAX_VALUE) {
                                            gw1Var.Fc();
                                        }
                                        indexOf = arrayList3.indexOf(k97Var2);
                                        if (indexOf != -1) {
                                            if (k97Var2.D == 5 && (rVar = gw1Var.q3) != null && rVar.getTextureView() != null) {
                                                nn1 nn1Var = gw1Var.I7;
                                                if (nn1Var != null) {
                                                    ul.r(nn1Var);
                                                    gw1Var.I7 = null;
                                                }
                                                qd2Var.getViewTreeObserver().addOnPreDrawListener(new nu1(this, qd2Var, (byte) 0));
                                            } else if ((k97Var2.N2() && !k97Var2.J2()) || ((g97Var = k97Var2.N1) != null && g97Var.h)) {
                                                if (!k97Var2.N1.h || (ts1Var = gw1Var.a0) == null || ts1Var.M0 == null) {
                                                    qd2Var.getViewTreeObserver().addOnPreDrawListener(new nu1(this, qd2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) gw1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) gw1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) gw1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        ft1 ft1Var = gw1Var.D1;
                                                        int currentHeight = measuredHeight + (ft1Var != null ? ft1Var.getCurrentHeight() : 0);
                                                        qs1 qs1Var = gw1Var.E1;
                                                        int currentHeight2 = currentHeight + (qs1Var != null ? qs1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) gw1Var).inPreviewMode;
                                                        i10 = (z12 ? ul.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + gw1Var.S9;
                                                    float height = gw1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    kb7 kb7Var = gw1Var.a0.M0;
                                                    Rect rect = kb7Var.y0;
                                                    if (!kb7Var.u0) {
                                                        kb7Var.r = true;
                                                        kb7Var.u0 = true;
                                                        bb7 bb7Var = kb7Var.X;
                                                        if (bb7Var != null) {
                                                            bb7Var.invalidate();
                                                        }
                                                        h02 h02Var = kb7Var.W;
                                                        if (h02Var != null) {
                                                            h02Var.invalidate();
                                                        }
                                                        if (kb7Var.Q != null) {
                                                            kb7Var.v0 = qd2Var;
                                                            qd2Var.setVisibility(4);
                                                            kb7Var.w0 = f;
                                                            kb7Var.x0 = height;
                                                            qd2 qd2Var2 = kb7Var.Q;
                                                            qd2 qd2Var3 = kb7Var.v0;
                                                            qd2Var2.h6 = qd2Var3.h6;
                                                            qd2Var2.q6 = qd2Var3.q6;
                                                            qd2Var2.j6 = qd2Var3.j6;
                                                            qd2Var2.l6 = qd2Var3.l6;
                                                            qd2Var2.n6 = qd2Var3.n6;
                                                            qd2Var2.p6 = qd2Var3.p6;
                                                            qd2Var2.w3(qd2Var.getMessageObject(), null, qd2Var.I2(), qd2Var.J2(), qd2Var.A2(), false);
                                                            xd2 transitionParams = kb7Var.Q.getTransitionParams();
                                                            transitionParams.h = kb7Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (kb7Var.Q.getTransitionParams().E0.left == kb7Var.Q.getBackgroundDrawableLeft() && rect2.top == kb7Var.Q.getBackgroundDrawableTop() && rect2.bottom == kb7Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(kb7Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(kb7Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (qd2Var.getMessageObject().P3()) {
                                                                    rect.left = -(kb7Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = kb7Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = kb7Var.Q.Ec;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        kb7Var.c(new va7(kb7Var, b), false);
                                                        kb7Var.F.invalidate();
                                                        yt7.f(kb7Var.c).n(kb7Var, yt7.x3);
                                                    }
                                                    gw1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            ts1 ts1Var2 = gw1Var.a0;
                                            Runnable runnable = ts1Var2.g0;
                                            if (runnable != null) {
                                                ul.r(runnable);
                                                z13 = true;
                                                ts1Var2.h0 = true;
                                                ts1Var2.g0.run();
                                                ts1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            gw1Var.a0.Q0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(k97Var2.F0())) {
                                            hashMap.remove(k97Var2.F0());
                                            es1Var = gw1Var.B0;
                                            if (es1Var != null) {
                                                sb2 sb2Var = gw1Var.h1;
                                                es1Var.O = ef9Var;
                                                es1Var.P = sb2Var;
                                                r15 = 0;
                                                es1Var.N = false;
                                                if (qd2Var.Db) {
                                                    qd2Var.Db = r15;
                                                    qd2Var.setVisibility(r15);
                                                }
                                                gw1Var.Wb(qd2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (qd2Var.Db) {
                                        }
                                        gw1Var.Wb(qd2Var);
                                    }
                                    if (gw1Var.g4 == 7 && gw1Var.J3 != null && (str2 = gw1Var.I3) != null) {
                                        qd2Var.s3(str2);
                                    }
                                    if (gw1Var.e8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(k97Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(k97Var2.F0());
                                        es1Var = gw1Var.B0;
                                        if (es1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (qd2Var.Db) {
                                    }
                                    gw1Var.Wb(qd2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            qd2Var.setShowTopic(z11);
                            qd2Var.w3(k97Var2, f97Var2, z9, z10, z8, z19);
                            qd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
                            qd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && k97Var2.f1() == gw1Var.e8);
                            if (qd2Var.z6) {
                            }
                            if (gw1Var.g4 == 7) {
                                qd2Var.s3(str2);
                            }
                            if (gw1Var.e8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(k97Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (qd2Var.Db) {
                            }
                            gw1Var.Wb(qd2Var);
                        }
                    }
                    f97Var = u7;
                    if (se2.T(gw1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    k97Var2.h6(false);
                    f97 f97Var22 = f97Var;
                    if (f97Var != null) {
                    }
                    if (gw1Var.pb) {
                    }
                    z11 = true;
                    qd2Var.setShowTopic(z11);
                    qd2Var.w3(k97Var2, f97Var22, z9, z10, z8, z19);
                    qd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
                    qd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && k97Var2.f1() == gw1Var.e8);
                    if (qd2Var.z6) {
                    }
                    if (gw1Var.g4 == 7) {
                    }
                    if (gw1Var.e8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(k97Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (qd2Var.Db) {
                    }
                    gw1Var.Wb(qd2Var);
                }
                z3 = false;
                qd2Var.s6 = z3;
                i5 = gw1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                qd2Var.v6 = j;
                if (i5 == 7) {
                }
                qd2Var.w6 = ijc.B(gw1Var.f);
                qd2Var.x6 = gw1Var.g4 == 2;
                qd2Var.Y6 = gw1Var.R7();
                qd2Var.Z6 = gw1Var.e8();
                qd2Var.a7 = gw1Var.d8();
                qd2Var.b7 = gw1Var.m7();
                qd2Var.c7 = gw1Var.n7();
                if (k97Var2.r4()) {
                }
                int i212 = i + 2;
                if (u7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (k97Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == ef9Var.f) {
                }
                f97Var = u7;
                if (se2.T(gw1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                k97Var2.h6(false);
                f97 f97Var222 = f97Var;
                if (f97Var != null) {
                }
                if (gw1Var.pb) {
                }
                z11 = true;
                qd2Var.setShowTopic(z11);
                qd2Var.w3(k97Var2, f97Var222, z9, z10, z8, z19);
                qd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
                qd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && k97Var2.f1() == gw1Var.e8);
                if (qd2Var.z6) {
                }
                if (gw1Var.g4 == 7) {
                }
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(k97Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (qd2Var.Db) {
                }
                gw1Var.Wb(qd2Var);
            }
        }
        z2 = false;
        qd2Var.r6 = z2;
        if (gw1Var.g4 == 0) {
        }
        z3 = false;
        qd2Var.s6 = z3;
        i5 = gw1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        qd2Var.v6 = j;
        if (i5 == 7) {
        }
        qd2Var.w6 = ijc.B(gw1Var.f);
        qd2Var.x6 = gw1Var.g4 == 2;
        qd2Var.Y6 = gw1Var.R7();
        qd2Var.Z6 = gw1Var.e8();
        qd2Var.a7 = gw1Var.d8();
        qd2Var.b7 = gw1Var.m7();
        qd2Var.c7 = gw1Var.n7();
        if (k97Var2.r4()) {
        }
        int i2122 = i + 2;
        if (u7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (k97Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == ef9Var.f) {
        }
        f97Var = u7;
        if (se2.T(gw1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        k97Var2.h6(false);
        f97 f97Var2222 = f97Var;
        if (f97Var != null) {
        }
        if (gw1Var.pb) {
        }
        z11 = true;
        qd2Var.setShowTopic(z11);
        qd2Var.w3(k97Var2, f97Var2222, z9, z10, z8, z19);
        qd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
        qd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && k97Var2.f1() == gw1Var.e8);
        if (qd2Var.z6) {
        }
        if (gw1Var.g4 == 7) {
        }
        if (gw1Var.e8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(k97Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (qd2Var.Db) {
        }
        gw1Var.Wb(qd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [hr0, lu1] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        mu1 mu1Var;
        int i4;
        View view2;
        int i5;
        gw1 gw1Var = this.R;
        if (i == 0) {
            i5 = ((e) gw1Var).currentAccount;
            qd2 qd2Var = new qd2(this.h, i5, true, gw1Var.bb, gw1Var.Da);
            qd2Var.setResourcesProvider(gw1Var.Da);
            qv1 qv1Var = gw1Var.td;
            if (qv1Var == null) {
                qv1Var = new qv1(gw1Var);
                gw1Var.td = qv1Var;
            }
            qd2Var.setDelegate(qv1Var);
            qd2Var.lc = gw1Var.Nc;
            view = qd2Var;
            if (gw1Var.h == null) {
                qd2Var.setAllowAssistant(true);
                view = qd2Var;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                gu1 gu1Var = new gu1(gw1Var.Da, context, true);
                gu1Var.setInvalidateColors(true);
                gu1Var.setDelegate(new ku1(this));
                view = gu1Var;
            } else {
                if (i == 2) {
                    wg2 wg2Var = new wg2(context, gw1Var.Da);
                    view2 = wg2Var;
                    if (!gw1Var.T7()) {
                        qwb.X(wg2Var.getTextView(), svb.wf, gw1Var.Da);
                        qwb.x(wg2Var.getBackgroundLayout(), wg2Var.getBackgroundLayout().getBackground(), svb.xf, gw1Var.Da, PorterDuff.Mode.MULTIPLY);
                        view2 = wg2Var;
                    }
                } else {
                    byte b = 10;
                    if (i == 3) {
                        i4 = ((e) gw1Var).currentAccount;
                        ?? lu1Var = new lu1(this, context, i4, gw1Var.Da);
                        lu1Var.setDelegate(new gf1(this, b));
                        mu1Var = lu1Var;
                    } else if (i == 4) {
                        view2 = new vc2(context, gw1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) gw1Var).currentAccount;
                        view2 = new cjc(i3, gw1Var.Da, context);
                    } else if (i == 7) {
                        view2 = new km1(gw1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) gw1Var).currentAccount;
                        mu1Var = new mu1(this, context, i2, gw1Var.Da);
                    } else if (i == 10) {
                        yd2 yd2Var = new yd2(context, gw1Var.Da);
                        qv1 qv1Var2 = gw1Var.td;
                        if (qv1Var2 == null) {
                            qv1Var2 = new qv1(gw1Var);
                            gw1Var.td = qv1Var2;
                        }
                        yd2Var.setDelegate(qv1Var2);
                        view2 = yd2Var;
                    } else {
                        view = null;
                    }
                    view = mu1Var;
                }
                view = view2;
            }
        }
        return ez6.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ef9 ef9Var) {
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
        bh7 bh7Var;
        gw1 gw1Var = this.R;
        View view = ef9Var.a;
        if ((view instanceof qd2) || (view instanceof km1)) {
            gw1Var.P7();
        }
        boolean z8 = view instanceof qd2;
        boolean z9 = true;
        if (z8) {
            qd2 qd2Var = (qd2) view;
            k97 messageObject = qd2Var.getMessageObject();
            qd2Var.Y6 = gw1Var.R7();
            qd2Var.Z6 = gw1Var.e8();
            qd2Var.a7 = gw1Var.d8();
            qd2Var.b7 = gw1Var.m7();
            qd2Var.c7 = gw1Var.n7();
            qd2Var.H3(-1, true, false);
            k97 k97Var = gw1Var.V3;
            if (k97Var != null && k97Var.T(messageObject)) {
                qd2Var.H3(gw1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.H2() && (W1 = messageObject.W1()) != null && (bh7Var = (bh7) gw1Var.getMessagesController().E3.get(W1.replace("️", ""))) != null) {
                MediaController mediaController = gw1Var.getMediaController();
                k5 accountInstance = gw1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new zg((Object) mediaController, (Object) bh7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.h6(false)) {
                qd2Var.w3(messageObject, qd2Var.getCurrentMessagesGroup(), qd2Var.I2(), qd2Var.J2(), qd2Var.A2(), qd2Var.E2());
            } else {
                f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((k97) arrayList.get(i)).h6(false);
                    }
                }
            }
            aVar = ((e) gw1Var).actionBar;
            if (aVar.C() || gw1Var.b8()) {
                gw1Var.g8 = false;
                gw1Var.h8 = 0L;
                gw1Var.i8 = null;
                ArrayList arrayList2 = gw1Var.p4;
                qd2Var.j3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = k97.B0(messageObject.k) == gw1Var.l6 ? 0 : 1;
                if (gw1Var.o6[i2].indexOfKey(messageObject.f1()) >= 0) {
                    gw1Var.Gb(messageObject, qd2Var, i2, false);
                    z3 = true;
                } else {
                    qd2Var.setDrawSelectionBackground(false);
                    qd2Var.l3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                qd2Var.setDrawSelectionBackground(false);
                qd2Var.l3(false, false, false);
                qd2Var.j3(false, false);
                z5 = false;
                z4 = false;
            }
            qd2Var.k3(!z4, z4 && z5);
            if (gw1Var.g4 != 7 || gw1Var.J3 == null || (str = gw1Var.I3) == null) {
                ws1 ws1Var = gw1Var.g3;
                if (ws1Var != null && ws1Var.getVisibility() == 0) {
                    if (gw1Var.getMediaDataController().c1[k97.B0(messageObject.k) == gw1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.f1()) >= 0 && gw1Var.getMediaDataController().e1 != null) {
                        qd2Var.s3(gw1Var.getMediaDataController().e1);
                    }
                }
                qd2Var.s3(null);
            } else {
                qd2Var.s3(str);
            }
            z6 = ((e) gw1Var).inPreviewMode;
            if (!z6 || !qd2Var.z6) {
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                    if (qd2Var.getMessageObject() == null || qd2Var.getMessageObject().f1() != gw1Var.e8) {
                        if (qd2Var.getCurrentMessagesGroup() != null) {
                            f97 currentMessagesGroup2 = qd2Var.getCurrentMessagesGroup();
                            int i3 = gw1Var.e8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                k97 k97Var2 = (k97) arrayList3.get(i4);
                                if (k97Var2 == null || k97Var2.f1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    qd2Var.setHighlighted(z7);
                    if (qd2Var.z6) {
                        if (gw1Var.i8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!qd2Var.t3(true, gw1Var.l8, gw1Var.i8, gw1Var.g8 || currentTimeMillis - gw1Var.h8 < 200) && gw1Var.f8) {
                                h41.b0(gw1Var).Q(R.raw.error, 36, fg6.M0(2131746110, null)).k(true);
                            }
                            gw1Var.f8 = false;
                            if (gw1Var.g8) {
                                gw1Var.h8 = currentTimeMillis;
                            }
                            gw1Var.g8 = false;
                        } else {
                            Integer num = gw1Var.j8;
                            if (num != null) {
                                qd2Var.r3(num.intValue());
                            } else {
                                byte[] bArr = gw1Var.k8;
                                if (bArr != null) {
                                    qd2Var.p3(bArr);
                                }
                            }
                        }
                    }
                    if (gw1Var.e8 != Integer.MAX_VALUE) {
                        gw1Var.Fc();
                    }
                }
                z7 = false;
                qd2Var.setHighlighted(z7);
                if (qd2Var.z6) {
                }
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof km1) {
            km1 km1Var = (km1) view;
            km1Var.e0 = gw1Var.R7();
            km1Var.i0 = gw1Var.e8();
            gw1Var.d8();
            gw1Var.m7();
            km1Var.j0 = gw1Var.n7();
        } else if (view instanceof wg2) {
            ((wg2) view).getTextView().setTranslationX(gw1Var.n7() / 2.0f);
        }
        int b = ef9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        k97 k97Var3 = (k97) (this.M ? this.N : this.O ? this.Q : gw1Var.M6).get(b - i5);
        if (k97Var3 == null || (message = k97Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) gw1Var).inPreviewMode;
        if (!z && gw1Var.g4 == 0 && !k97.R4(k97Var3.k) && !k97Var3.h4()) {
            int i6 = gw1Var.D6 - 1;
            gw1Var.D6 = i6;
            if (i6 <= 0) {
                gw1Var.D6 = 0;
                gw1Var.E6 = true;
                gw1Var.nc(false);
            } else {
                gw1Var.y1.c(2, i6, true);
            }
            gw1Var.getMessagesController().v3(se2.T(gw1Var.e) ? gw1Var.e.id : 0L, k97Var3.f1(), gw1Var.l6);
            k97Var3.k.media_unread = false;
        }
        if (z8) {
            qd2 qd2Var2 = (qd2) view;
            z2 = ((e) gw1Var).inPreviewMode;
            if (z2) {
                qd2Var2.setHighlighted(true);
            } else {
                qd2Var2.o3();
            }
        }
    }
}
