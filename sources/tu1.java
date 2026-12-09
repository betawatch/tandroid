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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tu1 extends je9 {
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
    public final /* synthetic */ kw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public tu1(kw1 kw1Var, Context context) {
        this.R = kw1Var;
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
        TLRPC.User user = kw1Var.f;
        this.n = user != null && user.bot;
        C(true);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    public final void F(boolean z) {
        kw1 kw1Var = this.R;
        if (bkc.w(kw1Var.f)) {
            if (z) {
                kw1Var.rd = true;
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

    public final void H(pa7 pa7Var) {
        kw1 kw1Var = this.R;
        int childCount = kw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kw1Var.A0.getChildAt(i);
            if (childAt instanceof vd2) {
                vd2 vd2Var = (vd2) childAt;
                if (vd2Var.getMessageObject() == pa7Var) {
                    vd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        kw1 kw1Var = this.R;
        return bkc.x(kw1Var.f) && kw1Var.c() == 0 && !kw1Var.rd && kw1Var.g4 == 0;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        kw1 kw1Var = this.R;
        ArrayList arrayList = kw1Var.M6;
        if (o21.a) {
            mf4.b("notify data set changed fragmentOpened=" + kw1Var.g6);
        }
        if (z && kw1Var.g6) {
            rf9 itemAnimator = kw1Var.A0.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            kw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            pa7 pa7Var = (pa7) arrayList.get(size);
            if (pa7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = pa7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = kw1Var.U6;
        if ((zArr[0] && (kw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) kw1Var).fragmentBeginToShow;
            kw1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        pa7 messageObject;
        if (o21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            op9.s(z ? " with thanos effect" : "", sb);
        }
        kw1 kw1Var = this.R;
        z2 = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (z2) {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            hs1Var.setItemAnimator(null);
        }
        if (z && kw1Var.B0 != null) {
            rf9 itemAnimator2 = kw1Var.A0.getItemAnimator();
            js1 js1Var2 = kw1Var.B0;
            if (itemAnimator2 == js1Var2) {
                ig9 L = kw1Var.A0.L(i);
                if (L == null) {
                    js1Var2.getClass();
                } else {
                    js1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof vd2) && (messageObject = ((vd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        kw1 kw1Var = this.R;
        ArrayList arrayList = kw1Var.M6;
        if (kw1Var.C0 == null || this.M || this.O) {
            return;
        }
        int i3 = 0;
        if (!kw1Var.R4 && kw1Var.c8 != null) {
            int childCount = kw1Var.A0.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                View childAt = kw1Var.A0.getChildAt(i4);
                if (childAt instanceof vd2) {
                    pa7 messageObject = ((vd2) childAt).getMessageObject();
                    pa7 pa7Var = kw1Var.c8;
                    if (messageObject == pa7Var) {
                        if (arrayList.indexOf(pa7Var) >= 0) {
                            i2 = arrayList.indexOf(kw1Var.c8) + this.K;
                            i3 = kw1Var.h7(childAt);
                        }
                    }
                }
                i4++;
            }
        }
        i2 = -1;
        g(i);
        if (i2 != -1) {
            kw1Var.C0.g1(i2, i3);
        }
    }

    public final vd2 M(pa7 pa7Var, boolean z, boolean z2) {
        kw1 kw1Var = this.R;
        if (z) {
            int childCount = kw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = kw1Var.A0.getChildAt(i);
                if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    if (vd2Var.getMessageObject() == pa7Var && TextUtils.equals(vd2Var.B5, vd2Var.S5.k.post_author)) {
                        vd2Var.w3(pa7Var, vd2Var.getCurrentMessagesGroup(), vd2Var.I2(), vd2Var.J2(), vd2Var.A2(), vd2Var.E2());
                        return vd2Var;
                    }
                }
                i++;
                pa7Var = pa7Var;
            }
        }
        pa7 pa7Var2 = pa7Var;
        int indexOf = (this.M ? this.N : this.O ? this.Q : kw1Var.M6).indexOf(pa7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (!z2) {
            L(this.K + indexOf);
            return null;
        }
        int i2 = kw1.Od;
        kw1.Od = i2 + 1;
        pa7Var2.m1 = i2;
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
        kw1 kw1Var = this.R;
        boolean[] zArr = kw1Var.U6;
        this.r = 0;
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : kw1Var.M6;
        if (kw1Var.g4 == 3 && kw1Var.ob) {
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
            TLRPC.User user4 = kw1Var.f;
            if (user4 != null && !bkc.v(user4) && !bkc.B(kw1Var.f)) {
                TLRPC.PeerSettings B13 = kw1Var.getMessagesController().B1(kw1Var.f.id);
                int i4 = wjc.Q;
                if (B13 != null && ((B13.phone_country != null || B13.registration_month != null) && !xi7.K2(kw1Var.f) && kw1Var.g4 == 0)) {
                    int i5 = this.r;
                    this.r = i5 + 1;
                    this.E = i5;
                    return;
                }
            }
            if (bkc.B(kw1Var.f) || ((user = kw1Var.f) != null && user.bot && !xi7.K2(user) && kw1Var.g4 == 0)) {
                int i6 = this.r;
                this.r = i6 + 1;
                this.x = i6;
                return;
            }
            return;
        }
        if (!this.O) {
            boolean[] zArr2 = kw1Var.W6;
            if (((!zArr2[0] || (kw1Var.d7 != 0 && !zArr2[1])) && !kw1Var.X6) || kw1Var.Bb) {
                int i7 = this.r;
                this.r = i7 + 1;
                this.G = i7;
                int i8 = this.r;
                this.K = i8;
                int size = arrayList.size() + i8;
                this.r = size;
                this.L = size;
                user2 = kw1Var.f;
                if (user2 != null && !bkc.v(user2) && !bkc.B(kw1Var.f)) {
                    B1 = kw1Var.getMessagesController().B1(kw1Var.f.id);
                    int i9 = wjc.Q;
                    if (B1 != null && ((B1.phone_country != null || B1.registration_month != null) && !xi7.K2(kw1Var.f) && kw1Var.g4 == 0 && zArr[0])) {
                        B12 = kw1Var.getMessagesController().B1(kw1Var.f.id);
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
                                i = kw1Var.g4;
                                if (i == 9) {
                                    int i14 = this.r;
                                    this.s = i14;
                                    this.r = i14 + 2;
                                    this.w = i14 + 1;
                                }
                                if (i == 5 && !i99.g(kw1Var.f4)) {
                                    int i15 = this.r;
                                    this.r = i15 + 1;
                                    this.s = i15;
                                }
                                if (!this.O ? !(zArr[0] && (kw1Var.d7 == 0 || zArr[1])) && (bm.R1() || kw1Var.v4 || kw1Var.f != null) : !this.P) {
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
                        i = kw1Var.g4;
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
                if ((!bkc.B(kw1Var.f) || ((user3 = kw1Var.f) != null && user3.bot && !xi7.K2(user3) && kw1Var.g4 == 0)) && zArr[0]) {
                    int i18 = this.r;
                    this.r = i18 + 1;
                    this.x = i18;
                }
                i = kw1Var.g4;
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
        user2 = kw1Var.f;
        if (user2 != null) {
            B1 = kw1Var.getMessagesController().B1(kw1Var.f.id);
            int i92 = wjc.Q;
            if (B1 != null) {
                B12 = kw1Var.getMessagesController().B1(kw1Var.f.id);
                i2 = B12.name_change_date;
                if (i2 != 0) {
                }
                if (B12.photo_change_date != 0) {
                }
                int i1322 = this.r;
                this.r = i1322 + 1;
                this.E = i1322;
                i = kw1Var.g4;
                if (i == 9) {
                }
                if (i == 5) {
                }
                if (this.O) {
                }
            }
        }
        if (!bkc.B(kw1Var.f)) {
        }
        int i182 = this.r;
        this.r = i182 + 1;
        this.x = i182;
        i = kw1Var.g4;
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

    @Override // mf9
    public final int b() {
        this.y = -5;
        kw1 kw1Var = this.R;
        wn6 wn6Var = kw1Var.w8;
        if (kw1Var.e6.get(kw1Var.s4, 0) == 0) {
            return this.r;
        }
        TLRPC.User user = kw1Var.f;
        if (user == null || !user.bot || kw1Var.g4 != 0 || ((wn6Var.m() <= 0 || (((TL_bots.BotInfo) wn6Var.f(kw1Var.f.id)).description == null && ((TL_bots.BotInfo) wn6Var.f(kw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) wn6Var.f(kw1Var.f.id)).description_document == null)) && !bkc.B(kw1Var.f) && !bkc.w(kw1Var.f))) {
            return 0;
        }
        this.y = 0;
        return 1;
    }

    @Override // mf9
    public final long c(int i) {
        kw1 kw1Var = this.R;
        if (kw1Var.e6.get(kw1Var.s4, 0) != 0 && i == this.y) {
            return 1L;
        }
        ArrayList arrayList = this.M ? this.N : this.O ? this.Q : kw1Var.M6;
        if (i >= this.K && i < this.L) {
            return ((pa7) arrayList.get(i - r1)).m1;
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

    @Override // mf9
    public final int d(int i) {
        kw1 kw1Var = this.R;
        if (kw1Var.e6.get(kw1Var.s4, 0) != 0 && i == this.y) {
            return 3;
        }
        if (i == this.s || i == this.w) {
            return 1;
        }
        int i2 = this.K;
        if (i >= i2 && i < this.L) {
            return ((pa7) (this.M ? this.N : this.O ? this.Q : kw1Var.M6).get(i - i2)).U;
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

    @Override // je9, mf9
    public final void f() {
        J(false);
    }

    @Override // je9, mf9
    public final void g(int i) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item changed " + i);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        if (!z || kw1Var.c1) {
            kw1Var.A0.setItemAnimator(null);
        } else {
            rf9 itemAnimator = kw1Var.A0.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // je9, mf9
    public final void i(int i) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item inserted " + i);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (z) {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            hs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mf9
    public final void j(int i, int i2) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item moved" + i + ":" + i2);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (z) {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            hs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // je9, mf9
    public final void m(int i, int i2) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item range changed " + i + ":" + i2);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (z) {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            hs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // je9, mf9
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        kw1 kw1Var = this.R;
        ArrayList arrayList = kw1Var.M6;
        if (o21.a) {
            mf4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (z) {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            hs1Var.setItemAnimator(null);
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            pa7 pa7Var = (pa7) arrayList.get(i3 - i4);
            pa7 pa7Var2 = (pa7) arrayList.get((i3 - this.K) - 1);
            if ((kw1Var.e != null && pa7Var.a1() == pa7Var2.a1()) || (kw1Var.f != null && pa7Var.P3() == pa7Var2.P3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // je9, mf9
    public final void q(int i, int i2) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item range removed" + i + ":" + i2);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (z) {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            hs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // je9, mf9
    public final void s(int i) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item removed " + i);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (z) {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            hs1Var.setItemAnimator(null);
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x024a, code lost:
    
        if (r4.X4.containsKey(java.lang.Integer.valueOf(((pa7) r8.get(0)).f1())) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05a4, code lost:
    
        if (r18 != r25) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0913, code lost:
    
        if (r4.B0 == null) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x05d5, code lost:
    
        if (pa7.C1(r5.k.peer_id) == pa7.C1(r2.k.peer_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x064a, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x05ef, code lost:
    
        if (r2.S1() == r5.S1()) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0648, code lost:
    
        if (pa7.C1(r8) == pa7.C1(r5.k.fwd_from.from_id)) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0405, code lost:
    
        if (pa7.C1(r5.k.peer_id) == pa7.C1(r10.k.peer_id)) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x047a, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0423, code lost:
    
        if (r10.S1() == r5.S1()) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0478, code lost:
    
        if (pa7.C1(r11) == pa7.C1(r5.k.fwd_from.from_id)) goto L257;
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        TLRPC.UserFull userFull;
        TLObject tLObject;
        String str;
        mr0 mr0Var;
        int i2;
        int i3;
        int i4;
        pa7 pa7Var;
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
        ka7 ka7Var;
        boolean z9;
        boolean z10;
        boolean z11;
        String str2;
        int indexOf;
        ?? r15;
        js1 js1Var;
        la7 la7Var;
        ys1 ys1Var;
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
        View view = ig9Var.a;
        kw1 kw1Var = this.R;
        wn6 wn6Var = kw1Var.w8;
        ArrayList arrayList3 = kw1Var.K4;
        HashMap hashMap = kw1Var.L4;
        if (i == this.x || i == this.y) {
            mr0 mr0Var2 = (mr0) view;
            if (bkc.B(kw1Var.f)) {
                mr0Var = mr0Var2;
                mr0Var.b(false, 0L, kh6.M0(2131745931, null), null, null, null);
            } else {
                TLRPC.User user = kw1Var.f;
                if (user == null || user.id != 489000) {
                    TL_bots.BotInfo botInfo = wn6Var.m() != 0 ? (TL_bots.BotInfo) wn6Var.f(kw1Var.f.id) : null;
                    boolean z16 = (botInfo == null || (TextUtils.isEmpty(botInfo.description) && botInfo.description_photo == null && botInfo.description_document == null)) && bkc.v(kw1Var.f) && (userFull = kw1Var.t8) != null && userFull.bot_manager_id != 0 && kw1Var.f.bot_can_edit;
                    TLRPC.User user2 = kw1Var.f;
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
                        i2 = ((e) kw1Var).currentAccount;
                        str = gi3.k(i2, kw1Var.t8.bot_manager_id);
                    } else {
                        str = null;
                    }
                    mr0Var = mr0Var2;
                    mr0Var.b(true, j4, str5, tLObject, botInfo, str);
                } else {
                    mr0Var = mr0Var2;
                    mr0Var.b(false, 0L, kh6.M0(2131743205, null), null, null, null);
                }
            }
            kw1Var.Oc(mr0Var);
            return;
        }
        if (i == this.J) {
            ((wp0) view).setDialogId(kw1Var.a());
            return;
        }
        if (i == this.E) {
            wjc wjcVar = (wjc) view;
            TLRPC.EncryptedChat encryptedChat = kw1Var.h;
            long a = encryptedChat != null ? encryptedChat.user_id : kw1Var.a();
            wjcVar.b(a, kw1Var.getMessagesController().B1(a));
            return;
        }
        if (i == this.G || i == this.F) {
            ((ad2) view).setProgressVisible(kw1Var.b7 > 1);
            return;
        }
        if (i == this.I) {
            if (kw1Var.getMessagesController().B1(kw1Var.a()) != null) {
                ((pm1) view).setCustomText(kh6.a0(null, null, 2131751752, kh6.N(kw1Var.getConnectionsManager().getCurrentTime() - r0.name_change_date)));
                return;
            }
            return;
        }
        if (i == this.H) {
            if (kw1Var.getMessagesController().B1(kw1Var.a()) != null) {
                ((pm1) view).setCustomText(kh6.a0(null, null, 2131751751, kh6.N(kw1Var.getConnectionsManager().getCurrentTime() - r0.photo_change_date)));
                return;
            }
            return;
        }
        if (i == this.s) {
            pm1 pm1Var = (pm1) view;
            kw1Var.W5();
            pm1Var.setMessageObject(kw1Var.X3);
            int i15 = kw1Var.g4;
            if (i15 == 3) {
                pm1Var.setCustomText(kh6.M0(2131745558, null));
            } else if (i15 == 5) {
                pm1Var.setCustomText(kh6.M0(2131752645, null));
            } else if (i15 == 9) {
                pm1Var.setCustomText(kh6.M0(2131742384, null));
            }
            pm1Var.setAlpha(1.0f);
            pm1Var.setSpoilersSuppressed(kw1Var.A0.getScrollState() != 0);
            return;
        }
        if (i == this.w) {
            pm1 pm1Var2 = (pm1) view;
            kw1Var.X5();
            pm1Var2.setMessageObject(kw1Var.Y3);
            pm1Var2.setCustomText(kh6.M0(2131742385, null));
            pm1Var2.setAlpha(1.0f);
            pm1Var2.setSpoilersSuppressed(kw1Var.A0.getScrollState() != 0);
            return;
        }
        int i16 = this.K;
        if (i < i16 || i >= this.L) {
            return;
        }
        ArrayList arrayList4 = this.M ? this.N : this.O ? this.Q : kw1Var.M6;
        pa7 pa7Var2 = (pa7) arrayList4.get(i - i16);
        if (!(view instanceof vd2)) {
            ArrayList arrayList5 = arrayList4;
            if (!(view instanceof pm1)) {
                if (view instanceof ah2) {
                    ah2 ah2Var = (ah2) view;
                    ah2Var.setText(kh6.M0(2131743426, null));
                    ah2Var.getTextView().setTranslationX(kw1Var.n7() / 2.0f);
                    if (kw1Var.W7 != 0) {
                        kw1Var.W7 = 0;
                        return;
                    }
                    return;
                }
                return;
            }
            if ((pa7Var2 == null || !pa7Var2.l0) && (i4 = (i3 = i + 1) - this.K) >= 0 && i4 < arrayList5.size()) {
                pa7 pa7Var3 = (pa7) arrayList5.get(i3 - this.K);
                if (pa7Var3 == null || !pa7Var3.l0) {
                    pa7Var = pa7Var3;
                } else {
                    int i17 = i + 2;
                    int i18 = i17 - this.K;
                    pa7Var = (i18 < 0 || i18 >= arrayList5.size()) ? null : (pa7) arrayList5.get(i17 - this.K);
                }
                z = pa7Var == null || !(pa7Var2 == null || pa7Var.Z1() == pa7Var2.Z1());
            } else {
                z = false;
            }
            pm1 pm1Var3 = (pm1) view;
            pm1Var3.e0 = kw1Var.R7();
            pm1Var3.i0 = kw1Var.e8();
            kw1Var.d8();
            kw1Var.m7();
            pm1Var3.j0 = kw1Var.n7();
            pm1Var3.f0 = we2.c0(kw1Var.e);
            pm1Var3.g0 = we2.p0(kw1Var.e);
            pm1Var3.h0 = bkc.w(kw1Var.f);
            boolean z17 = pm1Var3.k0 != z;
            pm1Var3.k0 = z;
            pm1Var3.h0(pa7Var2, z17);
            pm1Var3.setAlpha(1.0f);
            pm1Var3.setShowTopic(true);
            pm1Var3.setSpoilersSuppressed(kw1Var.A0.getScrollState() != 0);
            return;
        }
        vd2 vd2Var = (vd2) view;
        ka7 u7 = kw1Var.u7(pa7Var2);
        vd2Var.h6 = kw1Var.e != null || bkc.D(kw1Var.f) || bkc.B(kw1Var.f) || kw1Var.g4 == 7;
        vd2Var.y.a(false, false);
        vd2Var.i6 = bkc.w(kw1Var.f);
        vd2Var.u6 = kw1Var.b8();
        int i19 = kw1Var.g4;
        vd2Var.j6 = i19 == 3;
        vd2Var.k6 = i19 == 3 && kw1Var.ob;
        TLRPC.User user3 = kw1Var.f;
        vd2Var.l6 = user3 != null && user3.bot;
        vd2Var.m6 = we2.T(kw1Var.e) && kw1Var.e.megagroup;
        vd2Var.n6 = we2.c0(kw1Var.e);
        vd2Var.o6 = we2.p0(kw1Var.e);
        vd2Var.p6 = we2.c0(kw1Var.e) && kw1Var.x4 && kw1Var.c() == 1;
        vd2Var.q6 = (kw1Var.s4 != 0 || (vd2Var.n6 && kw1Var.x4)) && !vd2Var.o6;
        int i20 = kw1Var.g4;
        if (i20 != 1 && i20 != 9 && we2.T(kw1Var.e)) {
            TLRPC.Chat chat = kw1Var.e;
            if (chat.has_link && !chat.megagroup) {
                z2 = true;
                vd2Var.r6 = z2;
                if (kw1Var.g4 == 0) {
                    if (!kw1Var.X4.containsKey(Integer.valueOf(pa7Var2.f1()))) {
                        if (u7 != null) {
                            ArrayList arrayList6 = u7.d;
                            if (!arrayList6.isEmpty()) {
                            }
                        }
                    }
                    z3 = true;
                    vd2Var.s6 = z3;
                    i5 = kw1Var.g4;
                    if (i5 != 1 || i5 == 9 || (chatFull = kw1Var.s8) == null) {
                        arrayList = arrayList4;
                        j = 0;
                    } else {
                        arrayList = arrayList4;
                        j = chatFull.linked_chat_id;
                    }
                    vd2Var.v6 = j;
                    if (i5 == 7 || kw1Var.d4 != 1) {
                        vd2Var.w6 = bkc.B(kw1Var.f);
                    } else {
                        vd2Var.w6 = bkc.A(pa7.B0(pa7Var2.k));
                    }
                    vd2Var.x6 = kw1Var.g4 == 2;
                    vd2Var.Y6 = kw1Var.R7();
                    vd2Var.Z6 = kw1Var.e8();
                    vd2Var.a7 = kw1Var.d8();
                    vd2Var.b7 = kw1Var.m7();
                    vd2Var.c7 = kw1Var.n7();
                    if (pa7Var2.r4()) {
                        bm.L(vd2Var, new vc((byte) 10));
                    }
                    int i21 = i + 2;
                    if (u7 != null) {
                        ArrayList arrayList7 = u7.e;
                        ha7 d2 = u7.d(pa7Var2);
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
                    if ((pa7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d3 == ig9Var.f) {
                        arrayList2 = arrayList;
                        pa7 pa7Var4 = (pa7) arrayList2.get(i6 - this.K);
                        if (pa7Var4.P3() != pa7Var2.P3() || (Math.abs(pa7Var4.k.date - pa7Var2.k.date) > 300 && kw1Var.g4 != 9)) {
                            i13 = i7;
                            z5 = false;
                        } else {
                            i13 = i7;
                            z5 = true;
                        }
                        if (z5) {
                            TLRPC.Message message2 = pa7Var4.k;
                            boolean z18 = z5;
                            i8 = i13;
                            if (message2 == null || message2.paid_message_stars <= 0) {
                                if (!pa7Var2.z3() && !pa7Var4.z3()) {
                                    if (kw1Var.e != null) {
                                        long a1 = pa7Var4.a1();
                                        z18 = a1 == pa7Var2.a1();
                                        if (!z4 && z18 && a1 < 0 && kw1Var.e.megagroup && kw1Var.g4 != 9) {
                                            z18 = false;
                                        }
                                    } else {
                                        if (bkc.D(kw1Var.f) || bkc.B(kw1Var.f)) {
                                            if (!pa7Var2.Y3()) {
                                                if (!pa7Var4.Y3()) {
                                                }
                                            }
                                        } else if (kw1Var.g4 == 7) {
                                        }
                                        if (gi3.n(pa7Var4.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z5 = z18;
                                    if (gi3.n(pa7Var4.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                    }
                                } else if (pa7Var2.z3() && pa7Var4.z3() && Math.abs(pa7Var4.k.fwd_from.date - pa7Var2.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader2 = pa7Var4.k.fwd_from;
                                    String str6 = messageFwdHeader2.from_name;
                                    if (str6 == null || (str4 = pa7Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer = messageFwdHeader2.from_id;
                                        if (peer != null) {
                                            if (pa7Var2.k.fwd_from.from_id != null) {
                                            }
                                        }
                                    } else {
                                        z5 = str6.equals(str4);
                                        if (gi3.n(pa7Var4.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                            z5 = false;
                            if (gi3.n(pa7Var4.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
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
                        pa7 pa7Var5 = (pa7) arrayList2.get(i8 - this.K);
                        if (pa7Var5 != null && pa7Var5.l0) {
                            int i24 = i8 + 1;
                            int i25 = i24 - this.K;
                            pa7Var5 = (i25 < 0 || i25 >= arrayList2.size()) ? null : (pa7) arrayList2.get(i24 - this.K);
                        }
                        z8 = pa7Var5 == null || pa7Var5.Z1() != pa7Var2.Z1();
                    }
                    int i26 = this.K;
                    boolean z19 = i == i26;
                    if (d == ig9Var.f) {
                        pa7 pa7Var6 = (pa7) arrayList2.get(i8 - i26);
                        z7 = !(pa7Var6.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && pa7Var6.P3() == pa7Var2.P3() && (Math.abs(pa7Var6.k.date - pa7Var2.k.date) <= 300 || kw1Var.g4 == 9);
                        if (z7) {
                            if (pa7Var2.z3() || pa7Var6.z3()) {
                                ka7Var = u7;
                                if (pa7Var2.z3() && pa7Var6.z3() && Math.abs(pa7Var2.k.fwd_from.date - pa7Var6.k.fwd_from.date) <= 300) {
                                    TLRPC.MessageFwdHeader messageFwdHeader3 = pa7Var6.k.fwd_from;
                                    String str7 = messageFwdHeader3.from_name;
                                    if (str7 == null || (str3 = pa7Var2.k.fwd_from.from_name) == null) {
                                        TLRPC.Peer peer2 = messageFwdHeader3.from_id;
                                        if (peer2 != null && pa7Var2.k.fwd_from.from_id != null) {
                                        }
                                    } else {
                                        equals = str7.equals(str3);
                                        z7 = equals;
                                        if (gi3.n(pa7Var6.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                            z7 = false;
                                        }
                                    }
                                }
                                z7 = false;
                                if (gi3.n(pa7Var6.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                }
                            } else {
                                if (kw1Var.e != null) {
                                    long a12 = pa7Var6.a1();
                                    equals = (a12 != pa7Var2.a1() || pa7Var2.z3() || pa7Var6.z3()) ? false : true;
                                    if (!z6 && equals && a12 < 0 && kw1Var.e.megagroup && kw1Var.g4 != 9) {
                                        equals = false;
                                    }
                                    if (equals && kw1Var.U7()) {
                                        TLRPC.TL_forumTopic tL_forumTopic = pa7Var2.j1;
                                        if (tL_forumTopic == null) {
                                            i12 = ((e) kw1Var).currentAccount;
                                            z14 = false;
                                            j2 = pa7.c2(i12, pa7Var2.k, true, false);
                                            ka7Var = u7;
                                        } else {
                                            z14 = false;
                                            ka7Var = u7;
                                            j2 = tL_forumTopic.id;
                                        }
                                        TLRPC.TL_forumTopic tL_forumTopic2 = pa7Var6.j1;
                                        if (tL_forumTopic2 == null) {
                                            i11 = ((e) kw1Var).currentAccount;
                                            j3 = pa7.c2(i11, pa7Var6.k, true, z14);
                                        } else {
                                            j3 = tL_forumTopic2.id;
                                        }
                                    } else {
                                        ka7Var = u7;
                                    }
                                    z7 = equals;
                                    if (gi3.n(pa7Var6.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                    }
                                } else {
                                    ka7Var = u7;
                                    if (bkc.D(kw1Var.f) || bkc.B(kw1Var.f)) {
                                        if (!pa7Var2.Y3() && !pa7Var6.Y3()) {
                                        }
                                        z7 = false;
                                        if (gi3.n(pa7Var6.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                        }
                                    } else {
                                        if (kw1Var.g4 == 7) {
                                        }
                                        if (gi3.n(pa7Var6.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                        }
                                    }
                                    z7 = equals;
                                    if (gi3.n(pa7Var6.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                    }
                                }
                                equals = false;
                                z7 = equals;
                                if (gi3.n(pa7Var6.k.guestchat_via_from) != gi3.n(pa7Var2.k.guestchat_via_from)) {
                                }
                            }
                            if (we2.T(kw1Var.e) && kw1Var.e.megagroup && pa7Var2.a1() <= 0 && (messageFwdHeader = pa7Var2.k.fwd_from) != null && (messageFwdHeader.saved_from_peer instanceof TLRPC.TL_peerChannel)) {
                                if (!z6) {
                                    z7 = false;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                            if (!z6 && (message = pa7Var2.k) != null && message.paid_message_stars > 0) {
                                z7 = false;
                            }
                            boolean z20 = false;
                            pa7Var2.h6(false);
                            ka7 ka7Var2 = ka7Var;
                            if (ka7Var != null) {
                                ArrayList arrayList8 = ka7Var2.d;
                                int i27 = 0;
                                while (i27 < arrayList8.size()) {
                                    ((pa7) arrayList8.get(i27)).h6(z20);
                                    i27++;
                                    z20 = false;
                                }
                            }
                            if (kw1Var.pb) {
                                z9 = z5;
                                z10 = z7;
                            } else {
                                if (ka7Var2 != null) {
                                    z11 = true;
                                    z9 = false;
                                    z10 = false;
                                    vd2Var.setShowTopic(z11);
                                    vd2Var.w3(pa7Var2, ka7Var2, z9, z10, z8, z19);
                                    vd2Var.setSpoilersSuppressed(kw1Var.A0.getScrollState() != 0);
                                    vd2Var.setHighlighted(kw1Var.e8 == Integer.MAX_VALUE && pa7Var2.f1() == kw1Var.e8);
                                    if (vd2Var.z6) {
                                        if (kw1Var.i8 != null) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            vd2Var.t3(true, kw1Var.l8, kw1Var.i8, kw1Var.g8 || currentTimeMillis - kw1Var.h8 < 200);
                                            if (kw1Var.g8) {
                                                kw1Var.h8 = currentTimeMillis;
                                            }
                                            kw1Var.g8 = false;
                                        } else {
                                            Integer num = kw1Var.j8;
                                            if (num != null) {
                                                vd2Var.r3(num.intValue());
                                            } else {
                                                byte[] bArr = kw1Var.k8;
                                                if (bArr != null) {
                                                    vd2Var.p3(bArr);
                                                }
                                            }
                                        }
                                        if (kw1Var.e8 != Integer.MAX_VALUE) {
                                            kw1Var.Fc();
                                        }
                                        indexOf = arrayList3.indexOf(pa7Var2);
                                        if (indexOf != -1) {
                                            if (pa7Var2.D == 5 && (rVar = kw1Var.q3) != null && rVar.getTextureView() != null) {
                                                sn1 sn1Var = kw1Var.I7;
                                                if (sn1Var != null) {
                                                    bm.r(sn1Var);
                                                    kw1Var.I7 = null;
                                                }
                                                vd2Var.getViewTreeObserver().addOnPreDrawListener(new ru1(this, vd2Var, (byte) 0));
                                            } else if ((pa7Var2.N2() && !pa7Var2.J2()) || ((la7Var = pa7Var2.N1) != null && la7Var.h)) {
                                                if (!pa7Var2.N1.h || (ys1Var = kw1Var.a0) == null || ys1Var.M0 == null) {
                                                    vd2Var.getViewTreeObserver().addOnPreDrawListener(new ru1(this, vd2Var, (byte) 1));
                                                } else {
                                                    aVar = ((e) kw1Var).actionBar;
                                                    if (aVar.getVisibility() == 0) {
                                                        aVar2 = ((e) kw1Var).actionBar;
                                                        int translationY = (int) aVar2.getTranslationY();
                                                        aVar3 = ((e) kw1Var).actionBar;
                                                        int measuredHeight = aVar3.getMeasuredHeight() + translationY;
                                                        kt1 kt1Var = kw1Var.D1;
                                                        int currentHeight = measuredHeight + (kt1Var != null ? kt1Var.getCurrentHeight() : 0);
                                                        vs1 vs1Var = kw1Var.E1;
                                                        int currentHeight2 = currentHeight + (vs1Var != null ? vs1Var.getCurrentHeight() : 0);
                                                        z12 = ((e) kw1Var).inPreviewMode;
                                                        i10 = (z12 ? bm.m : 0) + currentHeight2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    float f = i10 + kw1Var.S9;
                                                    float height = kw1Var.fragmentView == null ? 0.0f : r8.getHeight();
                                                    pc7 pc7Var = kw1Var.a0.M0;
                                                    Rect rect = pc7Var.y0;
                                                    if (!pc7Var.u0) {
                                                        pc7Var.r = true;
                                                        pc7Var.u0 = true;
                                                        gc7 gc7Var = pc7Var.X;
                                                        if (gc7Var != null) {
                                                            gc7Var.invalidate();
                                                        }
                                                        l02 l02Var = pc7Var.W;
                                                        if (l02Var != null) {
                                                            l02Var.invalidate();
                                                        }
                                                        if (pc7Var.Q != null) {
                                                            pc7Var.v0 = vd2Var;
                                                            vd2Var.setVisibility(4);
                                                            pc7Var.w0 = f;
                                                            pc7Var.x0 = height;
                                                            vd2 vd2Var2 = pc7Var.Q;
                                                            vd2 vd2Var3 = pc7Var.v0;
                                                            vd2Var2.h6 = vd2Var3.h6;
                                                            vd2Var2.q6 = vd2Var3.q6;
                                                            vd2Var2.j6 = vd2Var3.j6;
                                                            vd2Var2.l6 = vd2Var3.l6;
                                                            vd2Var2.n6 = vd2Var3.n6;
                                                            vd2Var2.p6 = vd2Var3.p6;
                                                            vd2Var2.w3(vd2Var.getMessageObject(), null, vd2Var.I2(), vd2Var.J2(), vd2Var.A2(), false);
                                                            ce2 transitionParams = pc7Var.Q.getTransitionParams();
                                                            transitionParams.h = pc7Var.Q.getTransitionParams().a();
                                                            Rect rect2 = transitionParams.E0;
                                                            transitionParams.L1 = 0.0f;
                                                            if (pc7Var.Q.getTransitionParams().E0.left == pc7Var.Q.getBackgroundDrawableLeft() && rect2.top == pc7Var.Q.getBackgroundDrawableTop() && rect2.bottom == pc7Var.Q.getBackgroundDrawableBottom()) {
                                                                b = 1;
                                                            } else {
                                                                rect.bottom = -(pc7Var.Q.getBackgroundDrawableBottom() - rect2.bottom);
                                                                rect.top = -(pc7Var.Q.getBackgroundDrawableTop() - rect2.top);
                                                                if (vd2Var.getMessageObject().P3()) {
                                                                    rect.left = -(pc7Var.Q.getBackgroundDrawableLeft() - rect2.left);
                                                                    rect.right = 0;
                                                                } else {
                                                                    rect.left = 0;
                                                                    rect.right = pc7Var.Q.getBackgroundDrawableRight() - rect2.right;
                                                                }
                                                                b = 1;
                                                                transitionParams.x0 = true;
                                                            }
                                                            int i28 = pc7Var.Q.Ec;
                                                        } else {
                                                            b = 1;
                                                        }
                                                        pc7Var.c(new ac7(pc7Var, b), false);
                                                        pc7Var.F.invalidate();
                                                        dv7.f(pc7Var.c).n(pc7Var, dv7.x3);
                                                    }
                                                    kw1Var.a0.M0 = null;
                                                }
                                            }
                                            arrayList3.remove(indexOf);
                                            ys1 ys1Var2 = kw1Var.a0;
                                            Runnable runnable = ys1Var2.g0;
                                            if (runnable != null) {
                                                bm.r(runnable);
                                                z13 = true;
                                                ys1Var2.h0 = true;
                                                ys1Var2.g0.run();
                                                ys1Var2.g0 = null;
                                            } else {
                                                z13 = true;
                                            }
                                            kw1Var.a0.Q0(z13);
                                        }
                                        if (!hashMap.isEmpty() && hashMap.containsKey(pa7Var2.F0())) {
                                            hashMap.remove(pa7Var2.F0());
                                            js1Var = kw1Var.B0;
                                            if (js1Var != null) {
                                                xb2 xb2Var = kw1Var.h1;
                                                js1Var.O = ig9Var;
                                                js1Var.P = xb2Var;
                                                r15 = 0;
                                                js1Var.N = false;
                                                if (vd2Var.Db) {
                                                    vd2Var.Db = r15;
                                                    vd2Var.setVisibility(r15);
                                                }
                                                kw1Var.Wb(vd2Var);
                                            }
                                        }
                                        r15 = 0;
                                        if (vd2Var.Db) {
                                        }
                                        kw1Var.Wb(vd2Var);
                                    }
                                    if (kw1Var.g4 == 7 && kw1Var.J3 != null && (str2 = kw1Var.I3) != null) {
                                        vd2Var.s3(str2);
                                    }
                                    if (kw1Var.e8 != Integer.MAX_VALUE) {
                                    }
                                    indexOf = arrayList3.indexOf(pa7Var2);
                                    if (indexOf != -1) {
                                    }
                                    if (!hashMap.isEmpty()) {
                                        hashMap.remove(pa7Var2.F0());
                                        js1Var = kw1Var.B0;
                                        if (js1Var != null) {
                                        }
                                    }
                                    r15 = 0;
                                    if (vd2Var.Db) {
                                    }
                                    kw1Var.Wb(vd2Var);
                                }
                                z10 = z5;
                                z9 = z7;
                            }
                            z11 = true;
                            vd2Var.setShowTopic(z11);
                            vd2Var.w3(pa7Var2, ka7Var2, z9, z10, z8, z19);
                            vd2Var.setSpoilersSuppressed(kw1Var.A0.getScrollState() != 0);
                            vd2Var.setHighlighted(kw1Var.e8 == Integer.MAX_VALUE && pa7Var2.f1() == kw1Var.e8);
                            if (vd2Var.z6) {
                            }
                            if (kw1Var.g4 == 7) {
                                vd2Var.s3(str2);
                            }
                            if (kw1Var.e8 != Integer.MAX_VALUE) {
                            }
                            indexOf = arrayList3.indexOf(pa7Var2);
                            if (indexOf != -1) {
                            }
                            if (!hashMap.isEmpty()) {
                            }
                            r15 = 0;
                            if (vd2Var.Db) {
                            }
                            kw1Var.Wb(vd2Var);
                        }
                    }
                    ka7Var = u7;
                    if (we2.T(kw1Var.e)) {
                        if (!z6) {
                        }
                        if (!z4) {
                        }
                    }
                    if (!z6) {
                        z7 = false;
                    }
                    boolean z202 = false;
                    pa7Var2.h6(false);
                    ka7 ka7Var22 = ka7Var;
                    if (ka7Var != null) {
                    }
                    if (kw1Var.pb) {
                    }
                    z11 = true;
                    vd2Var.setShowTopic(z11);
                    vd2Var.w3(pa7Var2, ka7Var22, z9, z10, z8, z19);
                    vd2Var.setSpoilersSuppressed(kw1Var.A0.getScrollState() != 0);
                    vd2Var.setHighlighted(kw1Var.e8 == Integer.MAX_VALUE && pa7Var2.f1() == kw1Var.e8);
                    if (vd2Var.z6) {
                    }
                    if (kw1Var.g4 == 7) {
                    }
                    if (kw1Var.e8 != Integer.MAX_VALUE) {
                    }
                    indexOf = arrayList3.indexOf(pa7Var2);
                    if (indexOf != -1) {
                    }
                    if (!hashMap.isEmpty()) {
                    }
                    r15 = 0;
                    if (vd2Var.Db) {
                    }
                    kw1Var.Wb(vd2Var);
                }
                z3 = false;
                vd2Var.s6 = z3;
                i5 = kw1Var.g4;
                if (i5 != 1) {
                }
                arrayList = arrayList4;
                j = 0;
                vd2Var.v6 = j;
                if (i5 == 7) {
                }
                vd2Var.w6 = bkc.B(kw1Var.f);
                vd2Var.x6 = kw1Var.g4 == 2;
                vd2Var.Y6 = kw1Var.R7();
                vd2Var.Z6 = kw1Var.e8();
                vd2Var.a7 = kw1Var.d8();
                vd2Var.b7 = kw1Var.m7();
                vd2Var.c7 = kw1Var.n7();
                if (pa7Var2.r4()) {
                }
                int i212 = i + 2;
                if (u7 != null) {
                }
                int d32 = d(i6);
                d = d(i7);
                d(i212);
                if (pa7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
                if (d == ig9Var.f) {
                }
                ka7Var = u7;
                if (we2.T(kw1Var.e)) {
                }
                if (!z6) {
                }
                boolean z2022 = false;
                pa7Var2.h6(false);
                ka7 ka7Var222 = ka7Var;
                if (ka7Var != null) {
                }
                if (kw1Var.pb) {
                }
                z11 = true;
                vd2Var.setShowTopic(z11);
                vd2Var.w3(pa7Var2, ka7Var222, z9, z10, z8, z19);
                vd2Var.setSpoilersSuppressed(kw1Var.A0.getScrollState() != 0);
                vd2Var.setHighlighted(kw1Var.e8 == Integer.MAX_VALUE && pa7Var2.f1() == kw1Var.e8);
                if (vd2Var.z6) {
                }
                if (kw1Var.g4 == 7) {
                }
                if (kw1Var.e8 != Integer.MAX_VALUE) {
                }
                indexOf = arrayList3.indexOf(pa7Var2);
                if (indexOf != -1) {
                }
                if (!hashMap.isEmpty()) {
                }
                r15 = 0;
                if (vd2Var.Db) {
                }
                kw1Var.Wb(vd2Var);
            }
        }
        z2 = false;
        vd2Var.r6 = z2;
        if (kw1Var.g4 == 0) {
        }
        z3 = false;
        vd2Var.s6 = z3;
        i5 = kw1Var.g4;
        if (i5 != 1) {
        }
        arrayList = arrayList4;
        j = 0;
        vd2Var.v6 = j;
        if (i5 == 7) {
        }
        vd2Var.w6 = bkc.B(kw1Var.f);
        vd2Var.x6 = kw1Var.g4 == 2;
        vd2Var.Y6 = kw1Var.R7();
        vd2Var.Z6 = kw1Var.e8();
        vd2Var.a7 = kw1Var.d8();
        vd2Var.b7 = kw1Var.m7();
        vd2Var.c7 = kw1Var.n7();
        if (pa7Var2.r4()) {
        }
        int i2122 = i + 2;
        if (u7 != null) {
        }
        int d322 = d(i6);
        d = d(i7);
        d(i2122);
        if (pa7Var2.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) {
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
        if (d == ig9Var.f) {
        }
        ka7Var = u7;
        if (we2.T(kw1Var.e)) {
        }
        if (!z6) {
        }
        boolean z20222 = false;
        pa7Var2.h6(false);
        ka7 ka7Var2222 = ka7Var;
        if (ka7Var != null) {
        }
        if (kw1Var.pb) {
        }
        z11 = true;
        vd2Var.setShowTopic(z11);
        vd2Var.w3(pa7Var2, ka7Var2222, z9, z10, z8, z19);
        vd2Var.setSpoilersSuppressed(kw1Var.A0.getScrollState() != 0);
        vd2Var.setHighlighted(kw1Var.e8 == Integer.MAX_VALUE && pa7Var2.f1() == kw1Var.e8);
        if (vd2Var.z6) {
        }
        if (kw1Var.g4 == 7) {
        }
        if (kw1Var.e8 != Integer.MAX_VALUE) {
        }
        indexOf = arrayList3.indexOf(pa7Var2);
        if (indexOf != -1) {
        }
        if (!hashMap.isEmpty()) {
        }
        r15 = 0;
        if (vd2Var.Db) {
        }
        kw1Var.Wb(vd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [mr0, pu1] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        int i3;
        qu1 qu1Var;
        int i4;
        View view2;
        int i5;
        kw1 kw1Var = this.R;
        if (i == 0) {
            i5 = ((e) kw1Var).currentAccount;
            vd2 vd2Var = new vd2(this.h, i5, true, kw1Var.bb, kw1Var.Da);
            vd2Var.setResourcesProvider(kw1Var.Da);
            uv1 uv1Var = kw1Var.td;
            if (uv1Var == null) {
                uv1Var = new uv1(kw1Var);
                kw1Var.td = uv1Var;
            }
            vd2Var.setDelegate(uv1Var);
            vd2Var.lc = kw1Var.Nc;
            view = vd2Var;
            if (kw1Var.h == null) {
                vd2Var.setAllowAssistant(true);
                view = vd2Var;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                ku1 ku1Var = new ku1(kw1Var.Da, context, true);
                ku1Var.setInvalidateColors(true);
                ku1Var.setDelegate(new ou1(this));
                view = ku1Var;
            } else {
                if (i == 2) {
                    ah2 ah2Var = new ah2(context, kw1Var.Da);
                    view2 = ah2Var;
                    if (!kw1Var.T7()) {
                        lxb.X(ah2Var.getTextView(), nwb.wf, kw1Var.Da);
                        lxb.x(ah2Var.getBackgroundLayout(), ah2Var.getBackgroundLayout().getBackground(), nwb.xf, kw1Var.Da, PorterDuff.Mode.MULTIPLY);
                        view2 = ah2Var;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) kw1Var).currentAccount;
                        ?? pu1Var = new pu1(this, context, i4, kw1Var.Da);
                        pu1Var.setDelegate(new cf1((Object) this, (byte) 11));
                        qu1Var = pu1Var;
                    } else if (i == 4) {
                        view2 = new ad2(context, kw1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) kw1Var).currentAccount;
                        view2 = new wjc(i3, kw1Var.Da, context);
                    } else if (i == 7) {
                        view2 = new pm1(kw1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) kw1Var).currentAccount;
                        qu1Var = new qu1(this, context, i2, kw1Var.Da);
                    } else if (i == 10) {
                        de2 de2Var = new de2(context, kw1Var.Da);
                        uv1 uv1Var2 = kw1Var.td;
                        if (uv1Var2 == null) {
                            uv1Var2 = new uv1(kw1Var);
                            kw1Var.td = uv1Var2;
                        }
                        de2Var.setDelegate(uv1Var2);
                        view2 = de2Var;
                    } else {
                        view = null;
                    }
                    view = qu1Var;
                }
                view = view2;
            }
        }
        return j07.h(view, view, -1, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ig9 ig9Var) {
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
        ii7 ii7Var;
        kw1 kw1Var = this.R;
        View view = ig9Var.a;
        if ((view instanceof vd2) || (view instanceof pm1)) {
            kw1Var.P7();
        }
        boolean z8 = view instanceof vd2;
        boolean z9 = true;
        if (z8) {
            vd2 vd2Var = (vd2) view;
            pa7 messageObject = vd2Var.getMessageObject();
            vd2Var.Y6 = kw1Var.R7();
            vd2Var.Z6 = kw1Var.e8();
            vd2Var.a7 = kw1Var.d8();
            vd2Var.b7 = kw1Var.m7();
            vd2Var.c7 = kw1Var.n7();
            vd2Var.H3(-1, true, false);
            pa7 pa7Var = kw1Var.V3;
            if (pa7Var != null && pa7Var.T(messageObject)) {
                vd2Var.H3(kw1Var.W3 ? 1 : 0, false, false);
            }
            if (messageObject.H2() && (W1 = messageObject.W1()) != null && (ii7Var = (ii7) kw1Var.getMessagesController().E3.get(W1.replace("️", ""))) != null) {
                MediaController mediaController = kw1Var.getMediaController();
                k5 accountInstance = kw1Var.getAccountInstance();
                mediaController.getClass();
                Utilities.d.b(new fh((Object) mediaController, (Object) ii7Var, (Object) accountInstance, z9, (byte) 23));
            }
            if (messageObject.h6(false)) {
                vd2Var.w3(messageObject, vd2Var.getCurrentMessagesGroup(), vd2Var.I2(), vd2Var.J2(), vd2Var.A2(), vd2Var.E2());
            } else {
                ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
                if (currentMessagesGroup != null) {
                    ArrayList arrayList = currentMessagesGroup.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((pa7) arrayList.get(i)).h6(false);
                    }
                }
            }
            aVar = ((e) kw1Var).actionBar;
            if (aVar.C() || kw1Var.b8()) {
                kw1Var.g8 = false;
                kw1Var.h8 = 0L;
                kw1Var.i8 = null;
                ArrayList arrayList2 = kw1Var.p4;
                vd2Var.j3(arrayList2 == null || !arrayList2.contains(messageObject), false);
                int i2 = pa7.B0(messageObject.k) == kw1Var.l6 ? 0 : 1;
                if (kw1Var.o6[i2].indexOfKey(messageObject.f1()) >= 0) {
                    kw1Var.Gb(messageObject, vd2Var, i2, false);
                    z3 = true;
                } else {
                    vd2Var.setDrawSelectionBackground(false);
                    vd2Var.l3(false, false, false);
                    z3 = false;
                }
                z4 = true;
                z5 = z3;
            } else {
                vd2Var.setDrawSelectionBackground(false);
                vd2Var.l3(false, false, false);
                vd2Var.j3(false, false);
                z5 = false;
                z4 = false;
            }
            vd2Var.k3(!z4, z4 && z5);
            if (kw1Var.g4 != 7 || kw1Var.J3 == null || (str = kw1Var.I3) == null) {
                bt1 bt1Var = kw1Var.g3;
                if (bt1Var != null && bt1Var.getVisibility() == 0) {
                    if (kw1Var.getMediaDataController().c1[pa7.B0(messageObject.k) == kw1Var.d7 ? (char) 1 : (char) 0].indexOfKey(messageObject.f1()) >= 0 && kw1Var.getMediaDataController().e1 != null) {
                        vd2Var.s3(kw1Var.getMediaDataController().e1);
                    }
                }
                vd2Var.s3(null);
            } else {
                vd2Var.s3(str);
            }
            z6 = ((e) kw1Var).inPreviewMode;
            if (!z6 || !vd2Var.z6) {
                if (kw1Var.e8 != Integer.MAX_VALUE) {
                    if (vd2Var.getMessageObject() == null || vd2Var.getMessageObject().f1() != kw1Var.e8) {
                        if (vd2Var.getCurrentMessagesGroup() != null) {
                            ka7 currentMessagesGroup2 = vd2Var.getCurrentMessagesGroup();
                            int i3 = kw1Var.e8;
                            ArrayList arrayList3 = currentMessagesGroup2.d;
                            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                                pa7 pa7Var2 = (pa7) arrayList3.get(i4);
                                if (pa7Var2 == null || pa7Var2.f1() != i3) {
                                }
                            }
                        }
                    }
                    z7 = true;
                    vd2Var.setHighlighted(z7);
                    if (vd2Var.z6) {
                        if (kw1Var.i8 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!vd2Var.t3(true, kw1Var.l8, kw1Var.i8, kw1Var.g8 || currentTimeMillis - kw1Var.h8 < 200) && kw1Var.f8) {
                                m41.b0(kw1Var).Q(R.raw.error, 36, kh6.M0(2131746101, null)).k(true);
                            }
                            kw1Var.f8 = false;
                            if (kw1Var.g8) {
                                kw1Var.h8 = currentTimeMillis;
                            }
                            kw1Var.g8 = false;
                        } else {
                            Integer num = kw1Var.j8;
                            if (num != null) {
                                vd2Var.r3(num.intValue());
                            } else {
                                byte[] bArr = kw1Var.k8;
                                if (bArr != null) {
                                    vd2Var.p3(bArr);
                                }
                            }
                        }
                    }
                    if (kw1Var.e8 != Integer.MAX_VALUE) {
                        kw1Var.Fc();
                    }
                }
                z7 = false;
                vd2Var.setHighlighted(z7);
                if (vd2Var.z6) {
                }
                if (kw1Var.e8 != Integer.MAX_VALUE) {
                }
            }
        } else if (view instanceof pm1) {
            pm1 pm1Var = (pm1) view;
            pm1Var.e0 = kw1Var.R7();
            pm1Var.i0 = kw1Var.e8();
            kw1Var.d8();
            kw1Var.m7();
            pm1Var.j0 = kw1Var.n7();
        } else if (view instanceof ah2) {
            ((ah2) view).getTextView().setTranslationX(kw1Var.n7() / 2.0f);
        }
        int b = ig9Var.b();
        int i5 = this.K;
        if (b < i5 || b >= this.L) {
            return;
        }
        pa7 pa7Var3 = (pa7) (this.M ? this.N : this.O ? this.Q : kw1Var.M6).get(b - i5);
        if (pa7Var3 == null || (message = pa7Var3.k) == null || !message.media_unread || !message.mentioned) {
            return;
        }
        z = ((e) kw1Var).inPreviewMode;
        if (!z && kw1Var.g4 == 0 && !pa7.R4(pa7Var3.k) && !pa7Var3.h4()) {
            int i6 = kw1Var.D6 - 1;
            kw1Var.D6 = i6;
            if (i6 <= 0) {
                kw1Var.D6 = 0;
                kw1Var.E6 = true;
                kw1Var.nc(false);
            } else {
                kw1Var.y1.c(2, i6, true);
            }
            kw1Var.getMessagesController().v3(we2.T(kw1Var.e) ? kw1Var.e.id : 0L, pa7Var3.f1(), kw1Var.l6);
            pa7Var3.k.media_unread = false;
        }
        if (z8) {
            vd2 vd2Var2 = (vd2) view;
            z2 = ((e) kw1Var).inPreviewMode;
            if (z2) {
                vd2Var2.setHighlighted(true);
            } else {
                vd2Var2.o3();
            }
        }
    }
}
