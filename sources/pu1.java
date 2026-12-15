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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pu1 extends if9 {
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

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public final void F(boolean z) {
        gw1 gw1Var = this.R;
        if (wlc.w(gw1Var.f)) {
            if (z) {
                gw1Var.ud = true;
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

    public final void H(db7 db7Var) {
        gw1 gw1Var = this.R;
        int childCount = gw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gw1Var.A0.getChildAt(i);
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                if (yd2Var.getMessageObject() == db7Var) {
                    yd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        gw1 gw1Var = this.R;
        return wlc.x(gw1Var.f) && gw1Var.c() == 0 && !gw1Var.ud && gw1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (o21.a) {
            cg4.b("notify data set changed fragmentOpened=" + gw1Var.g6);
        }
        if (z && gw1Var.g6) {
            qg9 itemAnimator = gw1Var.A0.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            gw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            db7 db7Var = (db7) arrayList.get(size);
            if (db7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = db7Var.k;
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
            gw1Var.W4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        db7 messageObject;
        if (o21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            ss9.r(z ? " with thanos effect" : "", sb);
        }
        gw1 gw1Var = this.R;
        z2 = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (z2) {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        if (z && gw1Var.B0 != null) {
            qg9 itemAnimator2 = gw1Var.A0.getItemAnimator();
            gs1 gs1Var2 = gw1Var.B0;
            if (itemAnimator2 == gs1Var2) {
                hh9 M = gw1Var.A0.M(i);
                if (M == null) {
                    gs1Var2.getClass();
                } else {
                    gs1Var2.S.add(M);
                    View view = M.a;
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
            cg4.g(e, true);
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
                if (childAt instanceof yd2) {
                    db7 messageObject = ((yd2) childAt).getMessageObject();
                    db7 db7Var = gw1Var.c8;
                    if (messageObject == db7Var) {
                        if (arrayList.indexOf(db7Var) >= 0) {
                            i2 = arrayList.indexOf(gw1Var.c8) + this.K;
                            i3 = gw1Var.g7(childAt);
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

    public final yd2 M(db7 db7Var, boolean z, boolean z2) {
        gw1 gw1Var = this.R;
        if (z) {
            int childCount = gw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = gw1Var.A0.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject() == db7Var && TextUtils.equals(yd2Var.C5, yd2Var.T5.k.post_author)) {
                        yd2Var.B3(db7Var, yd2Var.getCurrentMessagesGroup(), yd2Var.L2(), yd2Var.M2(), yd2Var.C2(), yd2Var.G2());
                        return yd2Var;
                    }
                }
                i++;
                db7Var = db7Var;
            }
        }
        db7 db7Var2 = db7Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : gw1Var.M6).indexOf(db7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = gw1.Rd;
        gw1.Rd = i2 + 1;
        db7Var2.m1 = i2;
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
        if (gw1Var.g4 == 3 && gw1Var.rb) {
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
            if (user4 != null && !wlc.v(user4) && !wlc.B(gw1Var.f)) {
                TLRPC.PeerSettings B13 = gw1Var.getMessagesController().B1(gw1Var.f.id);
                int i4 = qlc.R;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !oj7.K2(gw1Var.f) && gw1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (wlc.B(gw1Var.f) || ((user = gw1Var.f) != null && user.bot && !oj7.K2(user) && gw1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = gw1Var.W6;
            if (((!zArr2[0] || (gw1Var.d7 != 0 && !zArr2[1])) && !gw1Var.X6) || gw1Var.Eb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = gw1Var.f;
                if (user2 != null && !wlc.v(user2) && !wlc.B(gw1Var.f)) {
                    B1 = gw1Var.getMessagesController().B1(gw1Var.f.id);
                    int i9 = qlc.R;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !oj7.K2(gw1Var.f) && gw1Var.g4 == 0 && zArr[0])) {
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
                                if (i == 5 && !ga9.g(gw1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (gw1Var.d7 == 0 || zArr[1])) && (bm.R1() || gw1Var.v4 || gw1Var.f != null) : !this.P) {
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
                if ((!wlc.B(gw1Var.f) || ((user3 = gw1Var.f) != null && user3.bot && !oj7.K2(user3) && gw1Var.g4 == 0)) && zArr[0]) {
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
            int i92 = qlc.R;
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
        if (!wlc.B(gw1Var.f)) {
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

    @Override // lg9
    public final int b() {
        this.y = -5;
        gw1 gw1Var = this.R;
        wo6 wo6Var = gw1Var.w8;
        if (gw1Var.e6.get(gw1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = gw1Var.f;
        if (user == null || !user.bot || gw1Var.g4 != 0 || ((wo6Var.m() <= 0 || (((TL_bots.BotInfo) wo6Var.f(gw1Var.f.id)).description == null && ((TL_bots.BotInfo) wo6Var.f(gw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) wo6Var.f(gw1Var.f.id)).description_document == null)) && !wlc.B(gw1Var.f) && !wlc.w(gw1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // lg9
    public final long c(int i) {
        gw1 gw1Var = this.R;
        if (gw1Var.e6.get(gw1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : gw1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((db7) arrayList.get(i - r1)).m1;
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

    @Override // lg9
    public final int d(int i) {
        gw1 gw1Var = this.R;
        if (gw1Var.e6.get(gw1Var.s4, 0) != 0 && i == this.y) {
            bc2 bc2Var = bc2.a;
            return 3;
        }
        if (i == this.s || i == this.w) {
            bc2 bc2Var2 = bc2.a;
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return bc2.c((db7) (this.M ? this.N : this.O ? this.Q : gw1Var.M6).get(i - i2)).ordinal();
        }
        if (i == this.x) {
            bc2 bc2Var3 = bc2.a;
            return 3;
        }
        if (i == this.E) {
            bc2 bc2Var4 = bc2.a;
            return 6;
        }
        if (i == this.I || i == this.H) {
            bc2 bc2Var5 = bc2.a;
            return 7;
        }
        if (i == this.J) {
            bc2 bc2Var6 = bc2.a;
            return 8;
        }
        bc2 bc2Var7 = bc2.a;
        return 4;
    }

    @Override // if9, lg9
    public final void f() {
        J(false);
    }

    @Override // if9, lg9
    public final void g(int i) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item changed " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        if (!z || gw1Var.c1) {
            gw1Var.A0.setItemAnimator(null);
        } else {
            qg9 itemAnimator = gw1Var.A0.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // if9, lg9
    public final void i(int i) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item inserted " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (z) {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // lg9
    public final void j(int i, int i2) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item moved" + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (z) {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // if9, lg9
    public final void m(int i, int i2) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item range changed " + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (z) {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // if9, lg9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (o21.a) {
            cg4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (z) {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            db7 db7Var = (db7) arrayList.get(i3 - i4);
            db7 db7Var2 = (db7) arrayList.get((i3 - this.K) - 1);
            if ((gw1Var.e != null && db7Var.a1() == db7Var2.a1()) || (gw1Var.f != null && db7Var.Q3() == db7Var2.Q3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // if9, lg9
    public final void q(int i, int i2) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item range removed" + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (z) {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // if9, lg9
    public final void s(int i) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item removed " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (z) {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            es1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((db7) r8.get(0)).f1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (db7.C1(r5.k.peer_id) == db7.C1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.S1() == r5.S1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (db7.C1(r8) == db7.C1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (db7.C1(r5.k.peer_id) == db7.C1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.S1() == r5.S1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (db7.C1(r11) == db7.C1(r5.k.fwd_from.from_id)) goto L257;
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        nr0 nr0Var;
        int i2;
        int i3;
        int i4;
        db7 db7Var;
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
        ya7 ya7Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        gs1 gs1Var;
        za7 za7Var;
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
        View view = hh9Var.a;
        gw1 gw1Var = this.R;
        wo6 wo6Var = gw1Var.w8;
        ArrayList arrayList3 = gw1Var.K4;
        HashMap hashMap = gw1Var.L4;
        if (i == this.x || i == this.y) {
            nr0 nr0Var2 = (nr0) view;
            if (wlc.B(gw1Var.f)) {
                nr0Var = nr0Var2;
                nr0Var.b(false, 0L, ki6.M0(2131745907, null), null, null, null);
            } else {
                TLRPC.User user = gw1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = wo6Var.m() != 0 ? (TL_bots.BotInfo) wo6Var.f(gw1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && wlc.v(gw1Var.f) && (userFull = gw1Var.t8) != null && userFull.bot_manager_id != 0 && gw1Var.f.bot_can_edit;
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
                        str = si3.k(i2, gw1Var.t8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    nr0Var = nr0Var2;
                    nr0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    nr0Var = nr0Var2;
                    nr0Var.b(false, 0L, ki6.M0(2131743175, null), null, null, null);
                }
            }
            gw1Var.Mc(nr0Var);
            return;
        }
        if (i == this.J) {
            ((xp0) view).setDialogId(gw1Var.a());
            return;
        }
        if (i == this.E) {
            qlc qlcVar = (qlc) view;
            TLRPC.EncryptedChat encryptedChat = gw1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : gw1Var.a();
            qlcVar.b(a, gw1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((dd2) view).setProgressVisible(gw1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (gw1Var.getMessagesController().B1(gw1Var.a()) != null) {
                ((lm1) view).setCustomText(ki6.a0(null, null, 2131751753, ki6.N(gw1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (gw1Var.getMessagesController().B1(gw1Var.a()) != null) {
                ((lm1) view).setCustomText(ki6.a0(null, null, 2131751752, ki6.N(gw1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            lm1 lm1Var = (lm1) view;
            gw1Var.V5();
            lm1Var.setMessageObject(gw1Var.X3);
            int i15 = gw1Var.g4;
            if (i15 == 3) {
                lm1Var.setCustomText(ki6.M0(2131745534, null));
            } else if (i15 == 5) {
                lm1Var.setCustomText(ki6.M0(2131752646, null));
            } else if (i15 == 9) {
                lm1Var.setCustomText(ki6.M0(2131742350, null));
            }
            lm1Var.setAlpha(1.0f);
            lm1Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            lm1 lm1Var2 = (lm1) view;
            gw1Var.W5();
            lm1Var2.setMessageObject(gw1Var.Y3);
            lm1Var2.setCustomText(ki6.M0(2131742351, null));
            lm1Var2.setAlpha(1.0f);
            lm1Var2.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : gw1Var.M6;
        db7 db7Var2 = (db7) arrayList4.get(i - i16);
        if (!(view instanceof yd2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof lm1)) {
                if (view instanceof jh2) {
                    jh2 jh2Var = (jh2) view;
                    jh2Var.setText(ki6.M0(2131743396, null));
                    jh2Var.getTextView().setTranslationX(gw1Var.l7() / 2.0f);
                    if (gw1Var.W7 != 0) {
                        gw1Var.W7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((db7Var2 == null || !db7Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                db7 db7Var3 = (db7) arrayList5.get(i3 - this.K);
                if (db7Var3 == null || !db7Var3.l0) {
                    db7Var = db7Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    db7Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (db7) arrayList5.get(i17 - this.K);
                }
                z = db7Var == null || !(db7Var2 == null || db7Var.Z1() == db7Var2.Z1());
            } else {
                z = false;
            }
            lm1 lm1Var3 = (lm1) view;
            lm1Var3.E = gw1Var.O7();
            lm1Var3.I = gw1Var.b8();
            lm1Var3.J = gw1Var.l7();
            lm1Var3.F = bf2.c0(gw1Var.e);
            lm1Var3.G = bf2.p0(gw1Var.e);
            lm1Var3.H = wlc.w(gw1Var.f);
            boolean z17 = lm1Var3.K != z;
            lm1Var3.K = z;
            lm1Var3.e0(db7Var2, z17);
            lm1Var3.setAlpha(1.0f);
            lm1Var3.setShowTopic(true);
            lm1Var3.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
            return;
        }
        yd2 yd2Var = (yd2) view;
        ya7 r7 = gw1Var.r7(db7Var2);
        yd2Var.i6 = gw1Var.e != null || wlc.D(gw1Var.f) || wlc.B(gw1Var.f) || gw1Var.g4 == 7;
        yd2Var.y.a(false, false);
        yd2Var.j6 = wlc.w(gw1Var.f);
        yd2Var.v6 = gw1Var.Y7();
        int i19 = gw1Var.g4;
        yd2Var.k6 = i19 == 3;
        yd2Var.l6 = i19 == 3 && gw1Var.rb;
        TLRPC.User user3 = gw1Var.f;
        yd2Var.m6 = user3 != null && user3.bot;
        yd2Var.n6 = bf2.T(gw1Var.e) && gw1Var.e.megagroup;
        yd2Var.o6 = bf2.c0(gw1Var.e);
        yd2Var.p6 = bf2.p0(gw1Var.e);
        yd2Var.q6 = bf2.c0(gw1Var.e) && gw1Var.x4 && gw1Var.c() == 1;
        yd2Var.r6 = (gw1Var.s4 != 0 || (yd2Var.o6 && gw1Var.x4)) && !yd2Var.p6;
        int i20 = gw1Var.g4;
        if (i20 != 1 && i20 != 9 && bf2.T(gw1Var.e)) {
            TLRPC.Chat chat = gw1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                yd2Var.s6 = z2;
                if (gw1Var.g4 == 0) {
                    if (!gw1Var.X4.containsKey(Integer.valueOf(db7Var2.f1()))) {
                        if (r7 != null) {
                            ArrayList arrayList6 = r7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    yd2Var.t6 = z3;
                    i5 = gw1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = gw1Var.s8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    yd2Var.w6 = j;
                    if (i5 == 7 || gw1Var.d4 != 1) {
                        yd2Var.x6 = wlc.B(gw1Var.f);
                    } else {
                        yd2Var.x6 = wlc.A(db7.B0(db7Var2.k));
                    }
                    yd2Var.y6 = gw1Var.g4 == 2;
                    yd2Var.b7 = gw1Var.O7();
                    yd2Var.c7 = gw1Var.b8();
                    yd2Var.d7 = gw1Var.a8();
                    yd2Var.e7 = gw1Var.k7();
                    yd2Var.f7 = gw1Var.l7();
                    if (db7Var2.s4()) {
                        bm.L(yd2Var, new vc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (r7 != null) {
                        ArrayList arrayList7 = r7.e;
                        va7 d2 = r7.d(db7Var2);
                        int i22 = -100;
                        if (d2 == null) {
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                            i6 = -100;
                        } else if (r7.i) {
                            i22 = arrayList7.indexOf(d2) + i + 1;
                            i6 = arrayList7.indexOf(d2) + (i - arrayList7.size());
                            z4 = false;
                            z5 = false;
                            z15 = false;
                            z6 = false;
                        } else {
                            if ((d2.l & 4) != 0) {
                                i14 = r7.n ? arrayList7.indexOf(d2) + (i - arrayList7.size()) : arrayList7.indexOf(d2) + i + 1;
                                z15 = false;
                                z6 = false;
                            } else {
                                z15 = true;
                                z6 = true;
                                i14 = -100;
                            }
                            if ((d2.l & 8) != 0) {
                                i22 = r7.n ? arrayList7.indexOf(d2) + i + 1 : arrayList7.indexOf(d2) + (i - arrayList7.size());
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
                    if ((db7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == hh9Var.f) {
                        arrayList2 = arrayList;
                        db7 db7Var4 = (db7) arrayList2.get(i6 - this.K);
                        if (db7Var4.Q3() != db7Var2.Q3() || (Math.abs(db7Var4.k.date - db7Var2.k.date) > 300 && gw1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = db7Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!db7Var2.A3() && !db7Var4.A3()) {
                                    if (gw1Var.e != null) {
                                        long a1 = db7Var4.a1();
                                        z18 = a1 == db7Var2.a1();
                                        if (!z4 && z18 && a1 < 0 && gw1Var.e.megagroup && gw1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (wlc.D(gw1Var.f) || wlc.B(gw1Var.f)) {
                                            if (!db7Var2.Z3()) {
                                                if (!db7Var4.Z3()) {
                                                }
                                            }
                                        } else if (gw1Var.g4 == 7) {
                                        }
                                        if (si3.n(db7Var4.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (si3.n(db7Var4.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                    }
                                } else if (db7Var2.A3() && db7Var4.A3() && Math.abs(db7Var4.k.fwd_from.date - db7Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = db7Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = db7Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (db7Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (si3.n(db7Var4.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (si3.n(db7Var4.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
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
                        db7 db7Var5 = (db7) arrayList2.get(i8 - this.K);
                        if (db7Var5 != null && db7Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            db7Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (db7) arrayList2.get(i24 - this.K);
                        }
                        z8 = db7Var5 == null || db7Var5.Z1() != db7Var2.Z1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == hh9Var.f) {
                        db7 db7Var6 = (db7) arrayList2.get(i8 - i26);
                        z7 = !(db7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && db7Var6.Q3() == db7Var2.Q3() && (Math.abs(db7Var6.k.date - db7Var2.k.date) <= 300 || gw1Var.g4 == 9);
                        if (z7) {
                            if (db7Var2.A3() || db7Var6.A3()) {
                                ya7Var = r7;
                                if (db7Var2.A3() && db7Var6.A3() && Math.abs(db7Var2.k.fwd_from.date - db7Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = db7Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = db7Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && db7Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (si3.n(db7Var6.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (si3.n(db7Var6.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (gw1Var.e != null) {
                                    long a12 = db7Var6.a1();
                                    equals = (a12 != db7Var2.a1() || db7Var2.A3() || db7Var6.A3()) ? false : true;
                                    if (!z6 && equals && a12 < 0 && gw1Var.e.megagroup && gw1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && gw1Var.R7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = db7Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) gw1Var).currentAccount;
                                            z14 = false;
                                            j2 = db7.c2(i12, db7Var2.k, true, false);
                                            ya7Var = r7;
                                        } else {
                                            z14 = false;
                                            ya7Var = r7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = db7Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) gw1Var).currentAccount;
                                            j3 = db7.c2(i11, db7Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        ya7Var = r7;
                                    }
                                    z7 = equals;
                                    if (si3.n(db7Var6.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    ya7Var = r7;
                                    if (wlc.D(gw1Var.f) || wlc.B(gw1Var.f)) {
                                        if (!db7Var2.Z3() && !db7Var6.Z3()) {
                                        }
                                        z7 = false;
                                        if (si3.n(db7Var6.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (gw1Var.g4 == 7) {
                                        }
                                        if (si3.n(db7Var6.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (si3.n(db7Var6.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (si3.n(db7Var6.k.guestchat_via_from) != si3.n(db7Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (bf2.T(gw1Var.e) && gw1Var.e.megagroup && db7Var2.a1() <= 0 && (messageFwdHeader = db7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = db7Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            db7Var2.k6(false);
                            ya7 ya7Var2 = ya7Var;
                            if (ya7Var != null) {
                                ArrayList arrayList8 = ya7Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((db7) arrayList8.get(i27)).k6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (gw1Var.sb) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (ya7Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    yd2Var.setShowTopic(z11);
                                    yd2Var.B3(db7Var2, ya7Var2, z9, z10, z8, z19);
                                    yd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
                                    yd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && db7Var2.f1() == gw1Var.e8);
                                    if (yd2Var.A6) {
                                        if (gw1Var.i8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            yd2Var.y3(true, gw1Var.l8, gw1Var.i8, gw1Var.g8 || currentTimeMillis - gw1Var.h8 < 200);
                                            if (gw1Var.g8) {
                                                gw1Var.h8 = currentTimeMillis;
                                            }
                                            gw1Var.g8 = false;
                                        } else {
                                            Integer num = gw1Var.j8;
                                            if (num != null) {
                                                yd2Var.w3(num.intValue());
                                            } else {
                                                byte[] bArr = gw1Var.k8;
                                                if (bArr != null) {
                                                    yd2Var.u3(bArr);
                                                }
                                            }
                                        }
                                        if (gw1Var.e8 != Integer.MAX_VALUE) {
                                            gw1Var.Dc();
                                        }
                                        indexOf = arrayList3.indexOf(db7Var2);
                                        if (indexOf != -1) {
                                            if (db7Var2.D == 5 && (rVar = gw1Var.q3) != null && rVar.getTextureView() != null) {
                                                on1 on1Var = gw1Var.I7;
                                                if (on1Var != null) {
                                                    bm.r(on1Var);
                                                    gw1Var.I7 = null;
                                                }
                                                yd2Var.getViewTreeObserver().addOnPreDrawListener(new nu1(this, yd2Var, (byte) 0));
                                            } else if ((db7Var2.O2() && !db7Var2.K2()) || ((za7Var = db7Var2.N1) != null && za7Var.h)) {
                                                if (!db7Var2.N1.h || (ws1Var = gw1Var.a0) == null || ws1Var.M0 == null) {
                                                    yd2Var.getViewTreeObserver().addOnPreDrawListener(new nu1(this, yd2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) gw1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) gw1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) gw1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        ht1 ht1Var = gw1Var.D1;
                                                        int currentHeight = measuredHeight + (ht1Var != null ? ht1Var.getCurrentHeight() : 0);
                                                        ts1 ts1Var = gw1Var.E1;
                                                        int currentHeight2 = currentHeight + (ts1Var != null ? ts1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) gw1Var).inPreviewMode;
                                                        i10 = (z12 ? bm.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + gw1Var.S9;
                                                    float height = gw1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    ed7 ed7Var = gw1Var.a0.M0;
                                                    Rect rect = ed7Var.y0;
                                                    if (!ed7Var.u0) {
                                                        ed7Var.r = true;
                                                        ed7Var.u0 = true;
                                                        vc7 vc7Var = ed7Var.X;
                                                        if (vc7Var != null) {
                                                            vc7Var.invalidate();
                                                        }
                                                        i02 i02Var = ed7Var.W;
                                                        if (i02Var != null) {
                                                            i02Var.invalidate();
                                                        }
                                                        if (ed7Var.Q != null) {
                                                            ed7Var.v0 = yd2Var;
                                                            yd2Var.setVisibility(4);
                                                            ed7Var.w0 = f;
                                                            ed7Var.x0 = height;
                                                            yd2 yd2Var2 = ed7Var.Q;
                                                            yd2 yd2Var3 = ed7Var.v0;
                                                            yd2Var2.i6 = yd2Var3.i6;
                                                            yd2Var2.r6 = yd2Var3.r6;
                                                            yd2Var2.k6 = yd2Var3.k6;
                                                            yd2Var2.m6 = yd2Var3.m6;
                                                            yd2Var2.o6 = yd2Var3.o6;
                                                            yd2Var2.q6 = yd2Var3.q6;
                                                            yd2Var2.B3(yd2Var.getMessageObject(), null, yd2Var.L2(), yd2Var.M2(), yd2Var.C2(), false);
                                                            fe2 transitionParams = ed7Var.Q.getTransitionParams();
                                                            transitionParams.h = ed7Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (ed7Var.Q.getTransitionParams().E0.left == ed7Var.Q.getBackgroundDrawableLeft() && rect2.top == ed7Var.Q.getBackgroundDrawableTop() && rect2.bottom == ed7Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(ed7Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(ed7Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (yd2Var.getMessageObject().Q3()) {
                                                                    rect.left = -(ed7Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = ed7Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = ed7Var.Q.Kc;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        ed7Var.c(new pc7(ed7Var, b), false);
                                                        ed7Var.F.invalidate();
                                                        uv7.f(ed7Var.c).n(ed7Var, uv7.x3);
                                                    }
                                                    gw1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            ws1 ws1Var2 = gw1Var.a0;
                                            Runnable runnable = ws1Var2.g0;
                                            if (runnable != null) {
                                                bm.r(runnable);
                                                z13 = true;
                                                ws1Var2.h0 = true;
                                                ws1Var2.g0.run();
                                                ws1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            gw1Var.a0.Q0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(db7Var2.F0())) {
                                            hashMap.remove(db7Var2.F0());
                                            gs1Var = gw1Var.B0;
                                            if (gs1Var != null) {
                                                zb2 zb2Var = gw1Var.h1;
                                                gs1Var.O = hh9Var;
                                                gs1Var.P = zb2Var;
                                                r15 = 0;
                                                gs1Var.N = false;
                                                if (yd2Var.Gb) {
                                                    yd2Var.Gb = r15;
                                                    yd2Var.setVisibility(r15);
                                                }
                                                gw1Var.Ub(yd2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (yd2Var.Gb) {
                                        }
                                        gw1Var.Ub(yd2Var);
                                    }
                                    if (gw1Var.g4 == 7 && gw1Var.J3 != null && (str2 = gw1Var.I3) != null) {
                                        yd2Var.x3(str2);
                                    }
                                    if (gw1Var.e8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(db7Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(db7Var2.F0());
                                        gs1Var = gw1Var.B0;
                                        if (gs1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (yd2Var.Gb) {
                                    }
                                    gw1Var.Ub(yd2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            yd2Var.setShowTopic(z11);
                            yd2Var.B3(db7Var2, ya7Var2, z9, z10, z8, z19);
                            yd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
                            yd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && db7Var2.f1() == gw1Var.e8);
                            if (yd2Var.A6) {
                            }
                            if (gw1Var.g4 == 7) {
                                yd2Var.x3(str2);
                            }
                            if (gw1Var.e8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(db7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (yd2Var.Gb) {
                            }
                            gw1Var.Ub(yd2Var);
                        }
                    }
                    ya7Var = r7;
                    if (bf2.T(gw1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    db7Var2.k6(false);
                    ya7 ya7Var22 = ya7Var;
                    if (ya7Var != null) {
                    }
                    if (gw1Var.sb) {
                    }
                    z11 = true;
                    yd2Var.setShowTopic(z11);
                    yd2Var.B3(db7Var2, ya7Var22, z9, z10, z8, z19);
                    yd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
                    yd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && db7Var2.f1() == gw1Var.e8);
                    if (yd2Var.A6) {
                    }
                    if (gw1Var.g4 == 7) {
                    }
                    if (gw1Var.e8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(db7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (yd2Var.Gb) {
                    }
                    gw1Var.Ub(yd2Var);
                }
                z3 = false;
                yd2Var.t6 = z3;
                i5 = gw1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                yd2Var.w6 = j;
                if (i5 == 7) {
                }
                yd2Var.x6 = wlc.B(gw1Var.f);
                yd2Var.y6 = gw1Var.g4 == 2;
                yd2Var.b7 = gw1Var.O7();
                yd2Var.c7 = gw1Var.b8();
                yd2Var.d7 = gw1Var.a8();
                yd2Var.e7 = gw1Var.k7();
                yd2Var.f7 = gw1Var.l7();
                if (db7Var2.s4()) {
                }
                int i212 = i + 2;
                if (r7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (db7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == hh9Var.f) {
                }
                ya7Var = r7;
                if (bf2.T(gw1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                db7Var2.k6(false);
                ya7 ya7Var222 = ya7Var;
                if (ya7Var != null) {
                }
                if (gw1Var.sb) {
                }
                z11 = true;
                yd2Var.setShowTopic(z11);
                yd2Var.B3(db7Var2, ya7Var222, z9, z10, z8, z19);
                yd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
                yd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && db7Var2.f1() == gw1Var.e8);
                if (yd2Var.A6) {
                }
                if (gw1Var.g4 == 7) {
                }
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(db7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (yd2Var.Gb) {
                }
                gw1Var.Ub(yd2Var);
            }
        }
        z2 = false;
        yd2Var.s6 = z2;
        if (gw1Var.g4 == 0) {
        }
        z3 = false;
        yd2Var.t6 = z3;
        i5 = gw1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        yd2Var.w6 = j;
        if (i5 == 7) {
        }
        yd2Var.x6 = wlc.B(gw1Var.f);
        yd2Var.y6 = gw1Var.g4 == 2;
        yd2Var.b7 = gw1Var.O7();
        yd2Var.c7 = gw1Var.b8();
        yd2Var.d7 = gw1Var.a8();
        yd2Var.e7 = gw1Var.k7();
        yd2Var.f7 = gw1Var.l7();
        if (db7Var2.s4()) {
        }
        int i2122 = i + 2;
        if (r7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (db7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == hh9Var.f) {
        }
        ya7Var = r7;
        if (bf2.T(gw1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        db7Var2.k6(false);
        ya7 ya7Var2222 = ya7Var;
        if (ya7Var != null) {
        }
        if (gw1Var.sb) {
        }
        z11 = true;
        yd2Var.setShowTopic(z11);
        yd2Var.B3(db7Var2, ya7Var2222, z9, z10, z8, z19);
        yd2Var.setSpoilersSuppressed(gw1Var.A0.getScrollState() != 0);
        yd2Var.setHighlighted(gw1Var.e8 == Integer.MAX_VALUE && db7Var2.f1() == gw1Var.e8);
        if (yd2Var.A6) {
        }
        if (gw1Var.g4 == 7) {
        }
        if (gw1Var.e8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(db7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (yd2Var.Gb) {
        }
        gw1Var.Ub(yd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12, types: [lu1, nr0] */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        mu1 mu1Var;
        int i4;
        View view2;
        int i5;
        bc2 bc2Var = bc2.M[i];
        bc2 bc2Var2 = bc2.a;
        gw1 gw1Var = this.R;
        if (bc2Var == bc2Var2) {
            i5 = ((e) gw1Var).currentAccount;
            yd2 yd2Var = new yd2(this.h, i5, true, gw1Var.eb, gw1Var.Ga);
            yd2Var.setResourcesProvider(gw1Var.Ga);
            qv1 qv1Var = gw1Var.wd;
            if (qv1Var == null) {
                qv1Var = new qv1(gw1Var);
                gw1Var.wd = qv1Var;
            }
            yd2Var.setDelegate(qv1Var);
            yd2Var.oc = gw1Var.Qc;
            view = yd2Var;
            if (gw1Var.h == null) {
                yd2Var.setAllowAssistant(true);
                view = yd2Var;
            }
        } else {
            boolean b = bc2Var.b();
            Context context = this.h;
            if (b) {
                lm1 D = lm1.D(context, bc2Var, true, gw1Var.Ga);
                D.setAlwaysVisibleToUser(true);
                D.setInvalidateColors(true);
                D.setDelegate(new ku1(this));
                view = D;
            } else {
                if (bc2Var == bc2.c) {
                    jh2 jh2Var = new jh2(context, gw1Var.Ga);
                    view2 = jh2Var;
                    if (!gw1Var.Q7()) {
                        izb.X(jh2Var.getTextView(), gyb.qf, gw1Var.Ga);
                        izb.x(jh2Var.getBackgroundLayout(), jh2Var.getBackgroundLayout().getBackground(), gyb.rf, gw1Var.Ga, PorterDuff.Mode.MULTIPLY);
                        view2 = jh2Var;
                    }
                } else {
                    if (bc2Var == bc2.d) {
                        i4 = ((e) gw1Var).currentAccount;
                        ?? lu1Var = new lu1(this, context, i4, gw1Var.Ga);
                        lu1Var.setDelegate(new ff1((Object) this, (byte) 10));
                        mu1Var = lu1Var;
                    } else if (bc2Var == bc2.e) {
                        view2 = new dd2(context, gw1Var.Ga);
                    } else if (bc2Var == bc2.h) {
                        i3 = ((e) gw1Var).currentAccount;
                        view2 = new qlc(i3, gw1Var.Ga, context);
                    } else if (bc2Var == bc2.n) {
                        view2 = new lm1(gw1Var.Ga, context, false);
                    } else if (bc2Var == bc2.r) {
                        i2 = ((e) gw1Var).currentAccount;
                        mu1Var = new mu1(this, context, i2, gw1Var.Ga);
                    } else if (bc2Var == bc2.s) {
                        ge2 ge2Var = new ge2(context, gw1Var.Ga);
                        qv1 qv1Var2 = gw1Var.wd;
                        if (qv1Var2 == null) {
                            qv1Var2 = new qv1(gw1Var);
                            gw1Var.wd = qv1Var2;
                        }
                        ge2Var.setDelegate(qv1Var2);
                        view2 = ge2Var;
                    } else {
                        view = null;
                    }
                    view = mu1Var;
                }
                view = view2;
            }
        }
        return g37.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023d  */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(hh9 hh9Var) {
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
        yi7 yi7Var;
        gw1 gw1Var = this.R;
        View view = hh9Var.a;
        if (f7e.c(view)) {
            gw1Var.M7();
        }
        boolean z8 = view instanceof yd2;
        boolean z9 = true;
        if (z8) {
            yd2 yd2Var = (yd2) view;
            db7 messageObject = yd2Var.getMessageObject();
            yd2Var.b7 = gw1Var.O7();
            yd2Var.c7 = gw1Var.b8();
            yd2Var.d7 = gw1Var.a8();
            yd2Var.e7 = gw1Var.k7();
            yd2Var.f7 = gw1Var.l7();
            yd2Var.O3(-1, true, false);
            db7 db7Var = gw1Var.V3;
            if (db7Var != null && db7Var.T(messageObject)) {
                yd2Var.O3(gw1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.I2() && (W1 = messageObject.W1()) != null && (yi7Var = (yi7) gw1Var.getMessagesController().E3.get(W1.replace("️", ""))) != null) {
                MediaController mediaController = gw1Var.getMediaController();
                k5 accountInstance = gw1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new fh((Object) mediaController, (Object) yi7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.k6(false)) {
                yd2Var.B3(messageObject, yd2Var.getCurrentMessagesGroup(), yd2Var.L2(), yd2Var.M2(), yd2Var.C2(), yd2Var.G2());
            } else {
                ya7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((db7) arrayList.get(i)).k6(false);
                    }
                }
            }
            aVar = ((e) gw1Var).actionBar;
            if (aVar.C() || gw1Var.Y7()) {
                gw1Var.g8 = false;
                gw1Var.h8 = 0L;
                gw1Var.i8 = null;
                ArrayList arrayList2 = gw1Var.p4;
                yd2Var.o3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = db7.B0(messageObject.k) == gw1Var.l6 ? 0 : 1;
                if (gw1Var.o6[i2].indexOfKey(messageObject.f1()) >= 0) {
                    gw1Var.Db(messageObject, yd2Var, i2, false);
                    z3 = true;
                } else {
                    yd2Var.setDrawSelectionBackground(false);
                    yd2Var.q3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                yd2Var.setDrawSelectionBackground(false);
                yd2Var.q3(false, false, false);
                yd2Var.o3(false, false);
                z5 = false;
                z4 = false;
            }
            yd2Var.p3(!z4, z4 && z5);
            if (gw1Var.g4 != 7 || gw1Var.J3 == null || (str = gw1Var.I3) == null) {
                zs1 zs1Var = gw1Var.g3;
                if (zs1Var != null && zs1Var.getVisibility() == 0) {
                    if (gw1Var.getMediaDataController().c1[db7.B0(messageObject.k) == gw1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.f1()) >= 0 && gw1Var.getMediaDataController().e1 != null) {
                        yd2Var.x3(gw1Var.getMediaDataController().e1);
                    }
                }
                yd2Var.x3(null);
            } else {
                yd2Var.x3(str);
            }
            z6 = ((e) gw1Var).inPreviewMode;
            if (!z6 || !yd2Var.A6) {
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                    if (yd2Var.getMessageObject() == null || yd2Var.getMessageObject().f1() != gw1Var.e8) {
                        if (yd2Var.getCurrentMessagesGroup() != null) {
                            ya7 currentMessagesGroup2 = yd2Var.getCurrentMessagesGroup();
                            int i3 = gw1Var.e8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                db7 db7Var2 = (db7) arrayList3.get(i4);
                                if (db7Var2 == null || db7Var2.f1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    yd2Var.setHighlighted(z7);
                    if (yd2Var.A6) {
                        if (gw1Var.i8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!yd2Var.y3(true, gw1Var.l8, gw1Var.i8, gw1Var.g8 || currentTimeMillis - gw1Var.h8 < 200) && gw1Var.f8) {
                                m41.b0(gw1Var).Q(R.raw.error, 36, ki6.M0(2131746077, null)).k(true);
                            }
                            gw1Var.f8 = false;
                            if (gw1Var.g8) {
                                gw1Var.h8 = currentTimeMillis;
                            }
                            gw1Var.g8 = false;
                        } else {
                            Integer num = gw1Var.j8;
                            if (num != null) {
                                yd2Var.w3(num.intValue());
                            } else {
                                byte[] bArr = gw1Var.k8;
                                if (bArr != null) {
                                    yd2Var.u3(bArr);
                                }
                            }
                        }
                    }
                    if (gw1Var.e8 != Integer.MAX_VALUE) {
                        gw1Var.Dc();
                    }
                }
                z7 = false;
                yd2Var.setHighlighted(z7);
                if (yd2Var.A6) {
                }
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof lm1) {
            lm1 lm1Var = (lm1) view;
            lm1Var.E = gw1Var.O7();
            lm1Var.I = gw1Var.b8();
            lm1Var.J = gw1Var.l7();
        } else if (view instanceof jh2) {
            ((jh2) view).getTextView().setTranslationX(gw1Var.l7() / 2.0f);
        }
        int b = hh9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        db7 db7Var3 = (db7) (this.M ? this.N : this.O ? this.Q : gw1Var.M6).get(b - i5);
        if (db7Var3 == null || (message = db7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) gw1Var).inPreviewMode;
        if (!z && gw1Var.g4 == 0 && !db7.T4(db7Var3.k) && !db7Var3.i4()) {
            int i6 = gw1Var.D6 - 1;
            gw1Var.D6 = i6;
            if (i6 <= 0) {
                gw1Var.D6 = 0;
                gw1Var.E6 = true;
                gw1Var.lc(false);
            } else {
                gw1Var.y1.c(2, i6, true);
            }
            gw1Var.getMessagesController().v3(bf2.T(gw1Var.e) ? gw1Var.e.id : 0L, db7Var3.f1(), gw1Var.l6);
            db7Var3.k.media_unread = false;
        }
        if (z8) {
            yd2 yd2Var2 = (yd2) view;
            z2 = ((e) gw1Var).inPreviewMode;
            if (z2) {
                yd2Var2.setHighlighted(true);
            } else {
                yd2Var2.t3();
            }
        }
    }
}
