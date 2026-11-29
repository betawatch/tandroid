package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class PrivacyControlActivity extends org.telegram.ui.ActionBar.e implements kp7, tp5 {
    public TLRPC.Photo A0;
    public SpannableString B0;
    public boolean C0;
    public boolean D0;
    public final int E;
    public boolean E0;
    public final boolean[] F;
    public boolean F0;
    public final boolean[] G;
    public boolean G0;
    public final boolean[] H;
    public boolean H0;
    public ArrayList I;
    public boolean I0;
    public ArrayList J;
    public boolean J0;
    public byte K;
    public boolean K0;
    public byte L;
    public boolean L0;
    public long M;
    public boolean M0;
    public long N;
    public boolean N0;
    public int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public int Q0;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public zp8 a;
    public int a0;
    public hoa b;
    public int b0;
    public u99 c;
    public int c0;
    private int currentPhotoForRestRow;
    public aq8 d;
    public int d0;
    public ei5 e;
    public int e0;
    private int everybodyRow;
    public final int[] f;
    public int f0;
    public int g0;
    private int giftTypesHeaderRow;
    public byte h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public byte n;
    public int n0;
    private int nobodyRow;
    public int o0;
    public int p0;
    private int photoForRestRow;
    private int priceRow;
    public int q0;
    public final ArrayList r;
    public int r0;
    private int readRow;
    public final ArrayList s;
    public int s0;
    private int setBirthdayRow;
    private int showGiftIconRow;
    public int t0;
    public final up5 u0;
    public q49 v0;
    public final boolean[] w;
    public tnb w0;
    public final boolean[] x;
    public df0 x0;
    public final boolean[] y;
    public fv2 y0;
    public TLRPC.PhotoSize z0;

    public PrivacyControlActivity(int i, boolean z) {
        super(null);
        TLRPC.PhotoSize w;
        this.f = new int[2];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new boolean[4];
        this.x = new boolean[4];
        this.y = new boolean[4];
        this.F = new boolean[4];
        this.G = new boolean[4];
        this.H = new boolean[4];
        this.N = 10L;
        this.Q0 = 4;
        this.E = i;
        if (z) {
            rw2.r(this.currentAccount).D(false);
        }
        if (i == 4) {
            up5 up5Var = new up5(0, true, true);
            this.u0 = up5Var;
            up5Var.a = this;
            up5Var.b = this;
            TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().n);
            if (!nec.s(Z1) || (w = ad4.w(Z1.fallback_photo.sizes, 1000, false, null, false)) == null) {
                return;
            }
            this.z0 = w;
            this.A0 = Z1.fallback_photo;
        }
    }

    public final void A0() {
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        byte b;
        byte b2;
        boolean[] zArr;
        ArrayList arrayList;
        boolean[] zArr2;
        boolean[] zArr3;
        Boolean bool;
        ArrayList arrayList2 = this.r;
        int i = this.E;
        if (i == 10) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = rw2.r(this.currentAccount).Y;
            byte b3 = (globalPrivacySettings == null || !globalPrivacySettings.new_noncontact_peers_require_premium) ? (byte) 0 : (byte) 2;
            this.K = b3;
            this.h = b3;
            this.J = new ArrayList();
            this.I = new ArrayList();
            if (globalPrivacySettings == null || (globalPrivacySettings.flags & 32) == 0) {
                this.N = 10L;
                this.M = 10L;
            } else {
                long k = Utilities.k(globalPrivacySettings.noncontact_peers_paid_stars, getMessagesController().m4.P1.f(), 1L);
                this.N = k;
                this.M = k;
                this.K = (byte) 3;
                this.h = (byte) 3;
            }
            ArrayList v = rw2.r(this.currentAccount).v(13);
            this.I = new ArrayList();
            if (v != null) {
                for (int i2 = 0; i2 < v.size(); i2++) {
                    TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) v.get(i2);
                    if (privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                        TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule;
                        int size = tL_privacyValueAllowChatParticipants.chats.size();
                        int i3 = 0;
                        while (i3 < size) {
                            i3 = m2f.c(i3, 1, -tL_privacyValueAllowChatParticipants.chats.get(i3).longValue(), this.I);
                        }
                    } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                        this.I.addAll(((TLRPC.TL_privacyValueAllowUsers) privacyRule).users);
                    }
                }
            }
            arrayList2.clear();
            arrayList2.addAll(this.I);
            return;
        }
        boolean z = i == 1;
        boolean[] zArr4 = this.w;
        zArr4[0] = z;
        boolean[] zArr5 = this.F;
        zArr5[0] = z;
        zArr4[1] = false;
        zArr5[1] = false;
        boolean[] zArr6 = this.x;
        zArr6[0] = false;
        boolean[] zArr7 = this.G;
        zArr7[0] = false;
        boolean z2 = i == 12;
        zArr6[1] = z2;
        zArr7[1] = z2;
        zArr6[2] = false;
        zArr7[2] = false;
        zArr6[3] = false;
        zArr7[3] = false;
        boolean[] zArr8 = this.y;
        zArr8[0] = false;
        boolean[] zArr9 = this.H;
        zArr9[0] = false;
        boolean z3 = i == 12;
        zArr8[1] = z3;
        zArr9[1] = z3;
        zArr8[2] = false;
        zArr9[2] = false;
        zArr8[3] = false;
        zArr9[3] = false;
        this.I = new ArrayList();
        this.J = new ArrayList();
        ArrayList v2 = rw2.r(this.currentAccount).v(i);
        if (v2 == null || v2.size() == 0) {
            this.K = (byte) 1;
        } else {
            Boolean bool2 = null;
            int i4 = 0;
            boolean z4 = false;
            boolean z5 = false;
            char c = 65535;
            while (i4 < v2.size()) {
                TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) v2.get(i4);
                if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                    TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants2 = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule2;
                    int size2 = tL_privacyValueAllowChatParticipants2.chats.size();
                    int i5 = 0;
                    while (true) {
                        zArr = zArr6;
                        if (i5 >= size2) {
                            break;
                        }
                        i5 = m2f.c(i5, 1, -tL_privacyValueAllowChatParticipants2.chats.get(i5).longValue(), this.I);
                        zArr6 = zArr;
                        v2 = v2;
                        tL_privacyValueAllowChatParticipants2 = tL_privacyValueAllowChatParticipants2;
                        zArr4 = zArr4;
                    }
                    arrayList = v2;
                    zArr2 = zArr4;
                } else {
                    zArr = zArr6;
                    arrayList = v2;
                    zArr2 = zArr4;
                    if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                        TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule2;
                        int i6 = 0;
                        for (int size3 = tL_privacyValueDisallowChatParticipants.chats.size(); i6 < size3; size3 = size3) {
                            i6 = m2f.c(i6, 1, -tL_privacyValueDisallowChatParticipants.chats.get(i6).longValue(), this.J);
                            zArr5 = zArr5;
                        }
                    } else {
                        zArr3 = zArr5;
                        if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowUsers) {
                            this.I.addAll(((TLRPC.TL_privacyValueAllowUsers) privacyRule2).users);
                        } else if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowUsers) {
                            this.J.addAll(((TLRPC.TL_privacyValueDisallowUsers) privacyRule2).users);
                        } else if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowPremium) {
                            z4 = true;
                        } else {
                            if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowBots) {
                                bool = Boolean.TRUE;
                            } else if (privacyRule2 instanceof TLRPC.TL_privacyValueDisallowBots) {
                                bool = Boolean.FALSE;
                            } else {
                                boolean z6 = privacyRule2 instanceof TLRPC.TL_privacyValueAllowAll;
                                if (!z6) {
                                    boolean z7 = privacyRule2 instanceof TLRPC.TL_privacyValueDisallowAll;
                                    if (!z7 || z5) {
                                        if (privacyRule2 instanceof TLRPC.TL_privacyValueAllowContacts) {
                                            c = 2;
                                            z5 = true;
                                        } else if (c == 65535) {
                                            if (!z6) {
                                                if (!z7 || z5) {
                                                    c = 2;
                                                }
                                            }
                                        }
                                    }
                                    c = 1;
                                }
                                c = 0;
                            }
                            bool2 = bool;
                        }
                        i4++;
                        zArr5 = zArr3;
                        zArr6 = zArr;
                        v2 = arrayList;
                        zArr4 = zArr2;
                    }
                }
                zArr3 = zArr5;
                i4++;
                zArr5 = zArr3;
                zArr6 = zArr;
                v2 = arrayList;
                zArr4 = zArr2;
            }
            boolean[] zArr10 = zArr6;
            boolean[] zArr11 = zArr4;
            boolean[] zArr12 = zArr5;
            if (c == 0 || (c == 65535 && (this.J.size() > 0 || !(bool2 == null || bool2.booleanValue())))) {
                b = 2;
                this.K = (byte) 0;
            } else {
                b = 2;
                if (c != 2) {
                    if (c != 65535 || this.J.size() <= 0 || this.I.size() <= 0) {
                        if (c != 1) {
                            b2 = (c == 65535 && (this.I.size() > 0 || (bool2 != null && bool2.booleanValue()))) ? (byte) 1 : (byte) 1;
                            b = 2;
                        }
                        this.K = b2;
                        b = 2;
                    } else {
                        b = 2;
                    }
                }
                this.K = b;
            }
            byte b4 = this.K;
            char c2 = b4 == b ? (char) 0 : (char) 1;
            zArr11[c2] = z4;
            zArr12[c2] = z4;
            boolean z8 = bool2 != null;
            zArr10[b4] = z8;
            zArr7[b4] = z8;
            zArr8[b4] = false;
            zArr9[b4] = false;
            hoa hoaVar = this.b;
            if (hoaVar != null) {
                hoaVar.a(false, false);
            }
        }
        arrayList2.clear();
        ArrayList arrayList3 = this.s;
        arrayList3.clear();
        this.h = this.K;
        arrayList2.addAll(this.I);
        arrayList3.addAll(this.J);
        if (i == 6) {
            ArrayList v3 = rw2.r(this.currentAccount).v(7);
            if (v3 == null || v3.size() == 0) {
                this.L = (byte) 0;
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= v3.size()) {
                        break;
                    }
                    TLRPC.PrivacyRule privacyRule3 = (TLRPC.PrivacyRule) v3.get(i7);
                    if (privacyRule3 instanceof TLRPC.TL_privacyValueAllowAll) {
                        this.L = (byte) 0;
                        break;
                    } else if (privacyRule3 instanceof TLRPC.TL_privacyValueDisallowAll) {
                        this.L = (byte) 2;
                        break;
                    } else {
                        if (privacyRule3 instanceof TLRPC.TL_privacyValueAllowContacts) {
                            this.L = (byte) 1;
                            break;
                        }
                        i7++;
                    }
                }
            }
            this.n = this.L;
        }
        if (i == 0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings2 = getContactsController().Y;
            boolean z9 = globalPrivacySettings2 != null && globalPrivacySettings2.hide_read_marks;
            this.C0 = z9;
            this.D0 = z9;
        }
        if (i == 12) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = getContactsController().Y;
            boolean z10 = globalPrivacySettings3 != null && globalPrivacySettings3.display_gifts_button;
            this.E0 = z10;
            this.F0 = z10;
            if (globalPrivacySettings3 == null || (disallowedGiftsSettings = globalPrivacySettings3.disallowed_stargifts) == null) {
                this.H0 = true;
                this.G0 = true;
                this.J0 = true;
                this.I0 = true;
                this.L0 = true;
                this.K0 = true;
                this.N0 = true;
                this.M0 = true;
                this.P0 = true;
                this.O0 = true;
            } else {
                boolean z11 = !disallowedGiftsSettings.disallow_unlimited_stargifts;
                this.H0 = z11;
                this.G0 = z11;
                boolean z12 = !disallowedGiftsSettings.disallow_limited_stargifts;
                this.J0 = z12;
                this.I0 = z12;
                boolean z13 = !disallowedGiftsSettings.disallow_unique_stargifts;
                this.L0 = z13;
                this.K0 = z13;
                boolean z14 = !disallowedGiftsSettings.disallow_stargifts_from_channels;
                this.N0 = z14;
                this.M0 = z14;
                boolean z15 = !disallowedGiftsSettings.disallow_premium_gifts;
                this.P0 = z15;
                this.O0 = z15;
            }
        }
        Q0(false);
        hm.V3(this.c);
    }

    public final void B0() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings;
        TLRPC.PrivacyRule privacyRule;
        this.b.b(false);
        byte b = 1;
        int i = this.E;
        if ((i == 10 || i == 1 || i == 2) && this.K != 0 && (globalPrivacySettings = rw2.r(this.currentAccount).Y) != null && (globalPrivacySettings.new_noncontact_peers_require_premium || globalPrivacySettings.noncontact_peers_paid_stars > 0)) {
            int[] iArr = {1, 2};
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = iArr[i2];
                ArrayList v = rw2.r(this.currentAccount).v(i3);
                if (i3 != i) {
                    if (v != null) {
                        int size = v.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = v.get(i4);
                            i4++;
                            TLRPC.PrivacyRule privacyRule2 = (TLRPC.PrivacyRule) obj;
                            if (TLRPC.TL_privacyValueAllowAll.class.isInstance(privacyRule2)) {
                                privacyRule = (TLRPC.PrivacyRule) TLRPC.TL_privacyValueAllowAll.class.cast(privacyRule2);
                                break;
                            }
                        }
                    }
                    privacyRule = null;
                    if (privacyRule != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = nd6.M0(i3 == 1 ? 2131752080 : 2131752082, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(i3 == 1 ? 2131752081 : 2131752083, null);
                        alertDialog$Builder.j(nd6.M0(2131752079, null), new wh((Object) this, i3, (byte) 18));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), new sp8(this, b));
                        alertDialog$Builder.o();
                        return;
                    }
                }
            }
        }
        finishFragment();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0068, code lost:
    
        if (r10.w[r3 == 2 ? 0 : 1] == r10.F[r3 == 2 ? 0 : 1]) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C0() {
        ArrayList arrayList;
        int i = this.E;
        if ((i != 0 || ((this.K == 0 && ((arrayList = this.J) == null || arrayList.isEmpty())) || this.C0 == this.D0)) && (i != 12 || (this.E0 == this.F0 && this.I0 == this.J0 && this.G0 == this.H0 && this.K0 == this.L0 && this.M0 == this.N0 && this.O0 == this.P0))) {
            byte b = this.h;
            byte b2 = this.K;
            if (b == b2 && (i != 6 || b2 != 1 || this.n == this.L)) {
                if (b2 != 0) {
                }
                if ((i != 10 || b2 != 3 || this.N == this.M) && this.x[b2] == this.G[b2]) {
                    ArrayList arrayList2 = this.s;
                    if (arrayList2.size() == this.J.size()) {
                        ArrayList arrayList3 = this.r;
                        if (arrayList3.size() == this.I.size()) {
                            if (i != 10 || this.K == 3) {
                                Collections.sort(arrayList3);
                                Collections.sort(this.I);
                                if (arrayList3.equals(this.I)) {
                                    Collections.sort(arrayList2);
                                    Collections.sort(this.J);
                                    if (!arrayList2.equals(this.J)) {
                                    }
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public final /* synthetic */ void D0(TLRPC.TL_error tL_error, TLObject tLObject, boolean[] zArr) {
        if (tL_error != null) {
            L0();
            return;
        }
        TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject;
        ye7.t1(this.currentAccount).k4(privacyrules.users, false);
        ye7.t1(this.currentAccount).d4(privacyrules.chats, false);
        rw2.r(this.currentAccount).M(13, privacyrules.rules);
        hm.c3(new h78(this, zArr, (byte) 25));
    }

    public final void E0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error != null) {
            d41.b0(this).g0(tL_error, false);
            return;
        }
        rw2.r(this.currentAccount).M(7, ((TL_account.privacyRules) tLObject).rules);
        if (atomicInteger.decrementAndGet() == 0) {
            B0();
        }
    }

    public final /* synthetic */ void F0(TLRPC.TL_error tL_error, TLObject tLObject, AtomicInteger atomicInteger) {
        if (tL_error != null) {
            L0();
            return;
        }
        TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject;
        ye7.t1(this.currentAccount).k4(privacyrules.users, false);
        ye7.t1(this.currentAccount).d4(privacyrules.chats, false);
        rw2.r(this.currentAccount).M(this.E, privacyrules.rules);
        if (atomicInteger.decrementAndGet() == 0) {
            B0();
        }
    }

    public final /* synthetic */ void G0() {
        TLRPC.Photo photo;
        this.z0 = null;
        this.A0 = null;
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().n);
        if (Z1 == null || (photo = Z1.fallback_photo) == null) {
            return;
        }
        Z1.flags &= -4194305;
        Z1.fallback_photo = null;
        getMessagesStorage().l2(Z1, true);
        N0();
        Q0(true);
        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
        tL_inputPhoto.id = photo.id;
        tL_inputPhoto.access_hash = photo.access_hash;
        byte[] bArr = photo.file_reference;
        tL_inputPhoto.file_reference = bArr;
        if (bArr == null) {
            tL_inputPhoto.file_reference = new byte[0];
        }
        ye7.t1(this.currentAccount).j0(tL_inputPhoto);
        op7.f(this.currentAccount).k(op7.c0, new Object[0]);
    }

    public final void H0(final int i, View view) {
        boolean z;
        byte b;
        xx0 xx0Var = xx0.E;
        byte b2 = 1;
        if (i == this.currentPhotoForRestRow) {
            ie ieVar = jk.L(getParentActivity(), nd6.M0(2131745984, null), nd6.M0(2131745985, null), nd6.M0(2131746016, null), new qp8(this, b2), null).a;
            ieVar.show();
            ieVar.h();
            return;
        }
        byte b3 = 10;
        byte b4 = 0;
        r8 = false;
        boolean z2 = false;
        if (i == this.photoForRestRow) {
            up5 up5Var = this.u0;
            if (up5Var != null) {
                up5Var.n(false, new kd(b3), new pn8(this, b2), 0);
                this.v0.H(0);
                this.v0.K(43);
                this.w0.e.d();
                return;
            }
            return;
        }
        byte b5 = 2;
        if (this.E == 10 && i == this.Q && !getMessagesController().m4.v2.f && !getUserConfig().p()) {
            d41.b0(this).L(R.raw.star_premium_2, nd6.M0(2131747466, null), hm.S2(nd6.M0(2131747467, null)), nd6.M0(2131747468, null), new qp8(this, b5)).j();
            xx0Var.a();
            int i2 = -this.Q0;
            this.Q0 = i2;
            hm.A3(i2, view, null);
            return;
        }
        byte b6 = 3;
        if (this.E == 8 && ((i == this.Q || i == this.nobodyRow) && !getUserConfig().p())) {
            d41.b0(this).L(R.raw.star_premium_2, nd6.M0(2131747466, null), hm.S2(nd6.M0(2131747467, null)), nd6.M0(2131747468, null), new qp8(this, b6)).j();
            xx0Var.a();
            int i3 = -this.Q0;
            this.Q0 = i3;
            hm.A3(i3, view, null);
            return;
        }
        if (i == this.nobodyRow || i == this.everybodyRow || i == this.Q || i == this.i0) {
            if (this.E == 12 && y0()) {
                int i4 = -this.Q0;
                this.Q0 = i4;
                hm.A3(i4, view, null);
                return;
            }
            if (i == this.nobodyRow) {
                b4 = 1;
            } else if (i != this.everybodyRow) {
                b4 = i == this.i0 ? (byte) 3 : (byte) 2;
            }
            if (b4 == this.K) {
                return;
            }
            this.K = b4;
            v31.e();
            O0();
            Q0(true);
            return;
        }
        if (i == this.Z || i == this.Y) {
            byte b7 = i != this.Y ? (byte) 1 : (byte) 0;
            if (b7 != this.L) {
                this.L = b7;
                O0();
                Q0(true);
                return;
            }
            return;
        }
        if (i == this.V || i == this.U) {
            if (this.E == 12 && y0()) {
                int i5 = -this.Q0;
                this.Q0 = i5;
                hm.A3(i5, view, null);
                return;
            }
            ArrayList arrayList = i == this.V ? this.J : this.I;
            Bundle bundle = new Bundle();
            bundle.putBoolean(i == this.V ? "isNeverShare" : "isAlwaysShare", true);
            bundle.putInt("chatAddType", this.E != 0 ? 1 : 0);
            if (i == this.U && this.E == 1) {
                bundle.putBoolean("allowPremium", true);
            }
            final boolean z3 = this.E == 12 && ((b = this.K) != 1 ? !(b != 2 ? !(b == 0 && i == this.V) : i != this.U) : i == this.U);
            bundle.putBoolean("allowMiniapps", z3);
            le5 le5Var = new le5(bundle);
            if (this.E == 10) {
                le5Var.M = nd6.M0(2131745986, null);
            }
            if (i == this.U) {
                if (this.F[this.K == 2 ? (char) 0 : (char) 1]) {
                    z = true;
                    if (z3 && this.G[this.K]) {
                        z2 = true;
                    }
                    le5Var.t0(arrayList, z, z2);
                    le5Var.x = new ge5() { // from class: np8
                        @Override // ge5
                        public final void a(ArrayList arrayList2, boolean z4, boolean z5) {
                            PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                            boolean[] zArr = privacyControlActivity.G;
                            int i6 = privacyControlActivity.V;
                            int i7 = i;
                            boolean z6 = z3;
                            int i8 = 0;
                            if (i7 == i6) {
                                privacyControlActivity.J = arrayList2;
                                zArr[privacyControlActivity.K] = z6 && z5;
                                while (i8 < privacyControlActivity.J.size()) {
                                    privacyControlActivity.I.remove(privacyControlActivity.J.get(i8));
                                    i8++;
                                }
                            } else {
                                boolean[] zArr2 = privacyControlActivity.F;
                                byte b8 = privacyControlActivity.K;
                                zArr2[b8 == 2 ? (char) 0 : (char) 1] = z4;
                                zArr[b8] = z6 && z5;
                                privacyControlActivity.I = arrayList2;
                                while (i8 < privacyControlActivity.I.size()) {
                                    privacyControlActivity.J.remove(privacyControlActivity.I.get(i8));
                                    i8++;
                                }
                            }
                            privacyControlActivity.O0();
                            privacyControlActivity.a.f();
                        }
                    };
                    le5Var.f0 = true;
                    presentFragment(le5Var);
                    return;
                }
            }
            z = false;
            if (z3) {
                z2 = true;
            }
            le5Var.t0(arrayList, z, z2);
            le5Var.x = new ge5() { // from class: np8
                @Override // ge5
                public final void a(ArrayList arrayList2, boolean z4, boolean z5) {
                    PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                    boolean[] zArr = privacyControlActivity.G;
                    int i6 = privacyControlActivity.V;
                    int i7 = i;
                    boolean z6 = z3;
                    int i8 = 0;
                    if (i7 == i6) {
                        privacyControlActivity.J = arrayList2;
                        zArr[privacyControlActivity.K] = z6 && z5;
                        while (i8 < privacyControlActivity.J.size()) {
                            privacyControlActivity.I.remove(privacyControlActivity.J.get(i8));
                            i8++;
                        }
                    } else {
                        boolean[] zArr2 = privacyControlActivity.F;
                        byte b8 = privacyControlActivity.K;
                        zArr2[b8 == 2 ? (char) 0 : (char) 1] = z4;
                        zArr[b8] = z6 && z5;
                        privacyControlActivity.I = arrayList2;
                        while (i8 < privacyControlActivity.I.size()) {
                            privacyControlActivity.J.remove(privacyControlActivity.I.get(i8));
                            i8++;
                        }
                    }
                    privacyControlActivity.O0();
                    privacyControlActivity.a.f();
                }
            };
            le5Var.f0 = true;
            presentFragment(le5Var);
            return;
        }
        if (i == this.d0) {
            presentFragment(new PrivacyControlActivity(3, false));
            return;
        }
        if (i == this.readRow) {
            this.D0 = !this.D0;
            O0();
            ((xnb) view).setChecked(this.D0);
            return;
        }
        if (i == this.g0) {
            presentFragment(new PremiumPreviewFragment(0, "lastseen"));
            return;
        }
        if (i == this.showGiftIconRow) {
            this.F0 = !this.F0;
            O0();
            ((xnb) view).setChecked(this.F0);
            return;
        }
        if (i == this.o0) {
            if (this.J0 && !getUserConfig().p()) {
                int i6 = -this.Q0;
                this.Q0 = i6;
                hm.A3(i6, view, null);
                M0();
                return;
            }
            boolean y0 = y0();
            this.J0 = !this.J0;
            O0();
            xnb xnbVar = (xnb) view;
            xnbVar.setChecked(this.J0);
            if (this.J0 && !getUserConfig().p()) {
                xnbVar.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (y0 != y0()) {
                Q0(true);
                hm.V3(this.c);
                return;
            }
            return;
        }
        if (i == this.n0) {
            if (this.H0 && !getUserConfig().p()) {
                int i7 = -this.Q0;
                this.Q0 = i7;
                hm.A3(i7, view, null);
                M0();
                return;
            }
            boolean y02 = y0();
            this.H0 = !this.H0;
            O0();
            xnb xnbVar2 = (xnb) view;
            xnbVar2.setChecked(this.H0);
            if (this.H0 && !getUserConfig().p()) {
                xnbVar2.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (y02 != y0()) {
                Q0(true);
                hm.V3(this.c);
                return;
            }
            return;
        }
        if (i == this.p0) {
            if (this.L0 && !getUserConfig().p()) {
                int i8 = -this.Q0;
                this.Q0 = i8;
                hm.A3(i8, view, null);
                M0();
                return;
            }
            boolean y03 = y0();
            this.L0 = !this.L0;
            O0();
            xnb xnbVar3 = (xnb) view;
            xnbVar3.setChecked(this.L0);
            if (this.L0 && !getUserConfig().p()) {
                xnbVar3.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (y03 != y0()) {
                Q0(true);
                hm.V3(this.c);
                return;
            }
            return;
        }
        if (i == this.q0) {
            if (this.N0 && !getUserConfig().p()) {
                int i9 = -this.Q0;
                this.Q0 = i9;
                hm.A3(i9, view, null);
                M0();
                return;
            }
            boolean y04 = y0();
            this.N0 = !this.N0;
            O0();
            xnb xnbVar4 = (xnb) view;
            xnbVar4.setChecked(this.N0);
            if (this.N0 && !getUserConfig().p()) {
                xnbVar4.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (y04 != y0()) {
                Q0(true);
                hm.V3(this.c);
                return;
            }
            return;
        }
        if (i == this.r0) {
            if (this.P0 && !getUserConfig().p()) {
                int i10 = -this.Q0;
                this.Q0 = i10;
                hm.A3(i10, view, null);
                M0();
                return;
            }
            boolean y05 = y0();
            this.P0 = !this.P0;
            O0();
            xnb xnbVar5 = (xnb) view;
            xnbVar5.setChecked(this.P0);
            if (this.P0 && !getUserConfig().p()) {
                xnbVar5.setCheckBoxIcon(R.drawable.permission_locked);
            }
            if (y05 != y0()) {
                Q0(true);
                hm.V3(this.c);
            }
        }
    }

    public final void I0(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().n);
            Z1.flags |= TLObject.FLAG_22;
            Z1.fallback_photo = tL_photos_photo.photo;
            getMessagesStorage().l2(Z1, true);
            op7.f(this.currentAccount).k(op7.c0, new Object[0]);
            TLRPC.PhotoSize w = ad4.w(tL_photos_photo.photo.sizes, 100, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(tL_photos_photo.photo.sizes, 1000, false, null, false);
            if (w != null && this.z0 != null) {
                ad4.G(this.currentAccount);
                File J = ad4.J(w, null, true, true);
                ad4.G(this.currentAccount);
                ad4.J(this.z0, null, true, true).renameTo(J);
                StringBuilder sb = new StringBuilder();
                sb.append(this.z0.location.volume_id);
                sb.append("_");
                String l = mk9.l(sb, this.z0.location.local_id, "@50_50");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(w.location.volume_id);
                sb2.append("_");
                dp5.z().O(l, mk9.l(sb2, w.location.local_id, "@50_50"), ep5.e(w.location));
            }
            if (w2 == null || this.z0 == null) {
                return;
            }
            ad4.G(this.currentAccount);
            File J2 = ad4.J(w2, null, true, true);
            ad4.G(this.currentAccount);
            ad4.J(this.z0.location, null, true, true).renameTo(J2);
        }
    }

    public final void J0() {
        if (getParentActivity() == null) {
            return;
        }
        byte b = 10;
        int i = this.E;
        if (i == 10 && this.K == 3 && !getUserConfig().p()) {
            showDialog(new jn8((org.telegram.ui.ActionBar.e) this, 27, true));
            return;
        }
        if (this.K != 0 && i == 0 && !getUserConfig().p()) {
            SharedPreferences f1 = ye7.f1();
            if (!f1.getBoolean("privacyAlertShowed", false)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ie ieVar = alertDialog$Builder.a;
                if (i == 1) {
                    ieVar.U = nd6.M0(2131742480, null);
                } else {
                    ieVar.U = nd6.M0(2131751618, null);
                }
                ieVar.S = nd6.M0(R.string.AppName, null);
                alertDialog$Builder.j(nd6.M0(2131747526, null), new va8(this, f1, b));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                showDialog(ieVar);
                return;
            }
        }
        x0();
    }

    public final void K0() {
        aq8 aq8Var;
        aq8 aq8Var2 = this.d;
        if (aq8Var2 != null) {
            aq8Var2.e.k.fwd_from.from_id = new TLRPC.TL_peerUser();
            byte b = this.K;
            if (b == 0) {
                String M0 = nd6.M0(2131746532, null);
                ei5 ei5Var = this.e;
                if (ei5Var != null) {
                    ei5Var.u(M0);
                }
                aq8Var = this.d;
                aq8Var.e.k.fwd_from.from_id.user_id = 1L;
            } else if (b == 1) {
                String M02 = nd6.M0(2131746528, null);
                ei5 ei5Var2 = this.e;
                if (ei5Var2 != null) {
                    ei5Var2.u(M02);
                }
                aq8Var = this.d;
                aq8Var.e.k.fwd_from.from_id.user_id = 0L;
            } else {
                String M03 = nd6.M0(2131746533, null);
                ei5 ei5Var3 = this.e;
                if (ei5Var3 != null) {
                    ei5Var3.u(M03);
                }
                aq8Var = this.d;
                aq8Var.e.k.fwd_from.from_id.user_id = 1L;
            }
            aq8Var.b.J1();
        }
    }

    public final void L0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(R.string.AppName, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131746535, null);
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        showDialog(ieVar);
    }

    public final void M0() {
        d41.b0(this).L(R.raw.star_premium_2, nd6.M0(2131747466, null), hm.S2(nd6.M0(2131747467, null)), nd6.M0(2131747468, null), new qp8(this, (byte) 0)).j();
    }

    public final void N0() {
        TLRPC.PhotoSize photoSize;
        tnb tnbVar = this.w0;
        if (tnbVar != null) {
            if (this.z0 == null) {
                tnbVar.getTextView().k(nd6.a0("SetPhotoForRest", null, 2131745213, new Object[0]));
                this.w0.setNeedDivider(false);
            } else {
                tnbVar.getTextView().k(nd6.a0("UpdatePhotoForRest", null, 2131743440, new Object[0]));
                this.w0.setNeedDivider(true);
            }
        }
        df0 df0Var = this.x0;
        if (df0Var == null || (photoSize = this.z0) == null) {
            return;
        }
        TLRPC.Photo photo = this.A0;
        if (photo != null) {
            df0Var.n(ep5.i(photoSize, photo), "50_50", null, aec.h(this.currentAccount).f());
        } else {
            df0Var.n(ep5.e(photoSize.location), "50_50", null, aec.h(this.currentAccount).f());
        }
    }

    public final void O0() {
        this.b.a(C0(), true);
    }

    public final void P0() {
        aq8 aq8Var;
        if (this.e == null || (aq8Var = this.d) == null || this.fragmentView == null) {
            return;
        }
        if (aq8Var.getParent() != this.c || !this.d.isAttachedToWindow()) {
            this.e.f(false);
            return;
        }
        aq8 aq8Var2 = this.d;
        int[] iArr = this.f;
        aq8Var2.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.fragmentView.getLocationInWindow(iArr);
        this.e.x(this.d.b.getForwardNameCenterX() + this.d.b.getLeft() + (i - iArr[0]), hm.L(44.0f) + this.d.getPaddingTop() + (i2 - iArr[1]), false);
    }

    public final void Q0(boolean z) {
        wp8 wp8Var;
        int i;
        ArrayList arrayList;
        byte b;
        TLRPC.UserFull Z1;
        if (z) {
            wp8Var = new wp8(this);
            wp8Var.e(wp8Var.b);
            wp8Var.a = this.t0;
        } else {
            wp8Var = null;
        }
        this.photoForRestRow = -1;
        this.currentPhotoForRestRow = -1;
        this.b0 = -1;
        this.O = -1;
        this.setBirthdayRow = -1;
        this.a0 = -1;
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.U = -1;
        this.V = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.R = -1;
        this.S = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.readRow = -1;
        this.nobodyRow = -1;
        this.T = -1;
        this.W = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.priceRow = -1;
        this.l0 = -1;
        this.k0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.showGiftIconRow = -1;
        this.m0 = -1;
        this.giftTypesHeaderRow = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.q0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.t0 = 0;
        int i2 = this.E;
        if (i2 == 12) {
            this.showGiftIconRow = 0;
            this.t0 = 2;
            this.m0 = 1;
        }
        if (i2 == 11 && (Z1 = getMessagesController().Z1(getUserConfig().e())) != null && Z1.birthday == null) {
            int i3 = this.t0;
            this.t0 = i3 + 1;
            this.setBirthdayRow = i3;
        }
        int i4 = this.E;
        if (i4 == 5) {
            int i5 = this.t0;
            this.t0 = i5 + 1;
            this.O = i5;
        }
        int i6 = this.t0;
        this.P = i6;
        this.everybodyRow = i6 + 1;
        int i7 = i6 + 3;
        this.t0 = i7;
        this.Q = i6 + 2;
        if (i4 == 4 || i4 == 9 || i4 == 14 || i4 == 0 || i4 == 2 || i4 == 3 || i4 == 5 || i4 == 6 || i4 == 8 || i4 == 1 || i4 == 11 || i4 == 12) {
            this.t0 = i6 + 4;
            this.nobodyRow = i7;
        }
        if (getMessagesController().m4.S1.f && this.E == 10) {
            int i8 = this.t0;
            this.t0 = i8 + 1;
            this.i0 = i8;
        }
        int i9 = this.E;
        if (i9 == 6 && this.K == 1) {
            int i10 = this.t0;
            this.a0 = i10;
            this.X = i10 + 1;
            this.Y = i10 + 2;
            this.t0 = i10 + 4;
            this.Z = i10 + 3;
        }
        if (i9 == 10 && this.K == 3) {
            int i11 = this.t0;
            i = i11 + 1;
            this.t0 = i;
            this.S = i11;
        } else {
            int i12 = this.t0;
            i = i12 + 1;
            this.t0 = i;
            this.R = i12;
        }
        if (i9 == 10) {
            if (this.K == 3) {
                this.j0 = i;
                this.t0 = i + 2;
                this.priceRow = i + 1;
                if (!getUserConfig().p()) {
                    int i13 = this.t0;
                    this.t0 = i13 + 1;
                    this.k0 = i13;
                }
                int i14 = this.t0;
                this.t0 = i14 + 1;
                this.l0 = i14;
                if (getUserConfig().p()) {
                    int i15 = this.t0;
                    this.T = i15;
                    this.U = i15 + 1;
                    this.t0 = i15 + 3;
                    this.W = i15 + 2;
                }
            }
        } else if (i9 != 8 || getUserConfig().p()) {
            int i16 = this.t0;
            int i17 = i16 + 1;
            this.t0 = i17;
            this.T = i16;
            byte b2 = this.K;
            if (b2 == 1 || b2 == 2) {
                int i18 = i16 + 2;
                this.t0 = i18;
                this.U = i17;
                i17 = i18;
            }
            if (b2 == 0 || b2 == 2) {
                int i19 = i17 + 1;
                this.t0 = i19;
                this.V = i17;
                i17 = i19;
            }
            int i20 = i17 + 1;
            this.t0 = i20;
            this.W = i17;
            int i21 = this.E;
            if (i21 == 2) {
                this.c0 = i20;
                this.d0 = i17 + 2;
                this.t0 = i17 + 4;
                this.e0 = i17 + 3;
            }
            if (i21 == 4 && (this.J.size() > 0 || (b = this.K) == 2 || b == 1)) {
                int i22 = this.t0;
                int i23 = i22 + 1;
                this.t0 = i23;
                this.photoForRestRow = i22;
                if (this.z0 != null) {
                    int i24 = i22 + 2;
                    this.t0 = i24;
                    this.currentPhotoForRestRow = i23;
                    i23 = i24;
                }
                this.t0 = i23 + 1;
                this.b0 = i23;
            }
            if (this.E == 0 && (this.K != 0 || ((arrayList = this.J) != null && !arrayList.isEmpty()))) {
                int i25 = this.t0;
                this.readRow = i25;
                this.t0 = i25 + 2;
                this.f0 = i25 + 1;
            }
            if (this.E == 0 && !getMessagesController().N3()) {
                int i26 = this.t0;
                this.g0 = i26;
                this.t0 = i26 + 2;
                this.h0 = i26 + 1;
            }
        }
        if (this.E == 12) {
            int i27 = this.t0;
            this.giftTypesHeaderRow = i27;
            this.o0 = i27 + 1;
            this.n0 = i27 + 2;
            this.p0 = i27 + 3;
            this.q0 = i27 + 4;
            this.r0 = i27 + 5;
            this.t0 = i27 + 7;
            this.s0 = i27 + 6;
        }
        K0();
        zp8 zp8Var = this.a;
        if (zp8Var != null) {
            if (!z) {
                zp8Var.f();
                return;
            }
            int childCount = this.c.getChildCount();
            for (int i28 = 0; i28 < childCount; i28++) {
                View childAt = this.c.getChildAt(i28);
                if (childAt instanceof x49) {
                    u99 u99Var = this.c;
                    View G = u99Var.G(childAt);
                    xa9 U = G == null ? null : u99Var.U(G);
                    if (U != null) {
                        int b3 = U.b();
                        x49 x49Var = (x49) childAt;
                        int i29 = this.everybodyRow;
                        if (b3 == i29 || b3 == this.Q || b3 == this.nobodyRow || b3 == this.i0) {
                            x49Var.a(this.K == (b3 == i29 ? (byte) 0 : b3 == this.Q ? (byte) 2 : b3 == this.nobodyRow ? (byte) 1 : (byte) 3), true);
                        } else {
                            x49Var.a(this.L == (b3 == this.Z ? (byte) 1 : (byte) 0), true);
                        }
                    }
                }
            }
            wp8Var.e(wp8Var.c);
            l08.a(wp8Var, true).c(this.a);
            hm.V3(this.c);
        }
    }

    @Override // tp5
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        hm.c3(new Runnable() { // from class: up8
            @Override // java.lang.Runnable
            public final void run() {
                PrivacyControlActivity privacyControlActivity = PrivacyControlActivity.this;
                TLRPC.PhotoSize photoSize3 = photoSize2;
                privacyControlActivity.z0 = photoSize3;
                privacyControlActivity.A0 = null;
                privacyControlActivity.N0();
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile3 != null || inputFile4 != null) {
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d;
                        tL_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    TLRPC.VideoSize videoSize2 = videoSize;
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tL_photos_uploadProfilePhoto.fallback = true;
                    tL_photos_uploadProfilePhoto.flags |= 8;
                    privacyControlActivity.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new o35(privacyControlActivity, (byte) 20));
                    TLRPC.TL_user tL_user = new TLRPC.TL_user();
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    tL_user.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_small = photoSize3.location;
                    tL_userProfilePhoto.photo_big = photoSize.location;
                    tL_user.first_name = privacyControlActivity.getUserConfig().f().first_name;
                    tL_user.last_name = privacyControlActivity.getUserConfig().f().last_name;
                    tL_user.access_hash = privacyControlActivity.getUserConfig().f().access_hash;
                    d41.b0(privacyControlActivity).V(Collections.singletonList(tL_user), nd6.M0(2131746960, null), null, null).j();
                }
                privacyControlActivity.Q0(false);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.tb));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.wb));
        hashSet.add(Integer.valueOf(brb.vb));
        hashSet.add(Integer.valueOf(brb.ub));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.ta));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.h7));
        hashSet.add(Integer.valueOf(brb.g7));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return z0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        int i = this.E;
        if (i == 5) {
            this.d = new aq8(this, context);
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 6;
        if (i == 6) {
            this.simpleActionBar.setTitle(nd6.M0(2131746487, null));
        } else if (i == 5) {
            this.simpleActionBar.setTitle(nd6.M0(2131746534, null));
        } else if (i == 4) {
            this.simpleActionBar.setTitle(nd6.M0(2131746474, null));
        } else if (i == 9) {
            this.simpleActionBar.setTitle(nd6.M0(2131746564, null));
        } else if (i == 14) {
            this.simpleActionBar.setTitle(nd6.M0(2131746501, null));
        } else if (i == 3) {
            this.simpleActionBar.setTitle(nd6.M0(2131746497, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(nd6.M0(2131752545, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(nd6.M0(2131746514, null));
        } else if (i == 8) {
            this.simpleActionBar.setTitle(nd6.M0(2131746455, null));
        } else if (i == 0) {
            this.simpleActionBar.setTitle(nd6.M0(2131746512, null));
        } else if (i == 10) {
            this.simpleActionBar.setTitle(nd6.M0(2131746507, null));
        } else if (i == 11) {
            this.simpleActionBar.setTitle(nd6.M0(2131746557, null));
        } else if (i == 12) {
            this.simpleActionBar.setTitle(nd6.M0(2131746526, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 29));
        this.simpleActionBar.v();
        hoa u = this.simpleActionBar.u(nd6.M0(2131745642, null));
        this.b = u;
        u.a(C0(), false);
        this.a = new zp8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.c = u99Var;
        u99Var.t1();
        this.c.setLayoutManager(new v66(1, false));
        this.c.setSectionsDrawBackground(true);
        this.c.setVerticalScrollBarEnabled(false);
        ((hd3) this.c.getItemAnimator()).C = false;
        frameLayout.addView(this.c, dve.c(-1.0f, -1));
        if (this.d != null) {
            ei5 ei5Var = new ei5(context, 1);
            ei5Var.q(true);
            ei5Var.h = hm.L(250.0f);
            ei5Var.d = -1L;
            ei5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
            ei5Var.U = false;
            this.e = ei5Var;
            ei5Var.setPadding(hm.L(19.0f), 0, hm.L(19.0f), 0);
            this.e.l(getBaseSimpleGlass().c);
            frameLayout.addView(this.e, dve.e(-1, op7.f2, 55));
            this.c.j(new ur7(this, b));
        }
        this.c.setAdapter(this.a);
        this.c.setOnItemClickListener(new mh4(this, (byte) 25));
        vp8 vp8Var = new vp8(this);
        vp8Var.n(350L);
        vp8Var.o(r53.h);
        vp8Var.C = false;
        this.c.setItemAnimator(vp8Var);
        K0();
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        aq8 aq8Var;
        if (i == op7.k0) {
            A0();
            return;
        }
        if (i == op7.l4) {
            this.c.j1();
        } else {
            if (i != op7.C4 || (aq8Var = this.d) == null) {
                return;
            }
            aq8Var.invalidate();
        }
    }

    @Override // tp5
    public final boolean f() {
        return true;
    }

    @Override // tp5
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override // tp5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vc));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wc));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ld));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rb));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Pd));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ub));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rd));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wb));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ee));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.jc));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.fe));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ec));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return z0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        A0();
        Q0(false);
        op7.f(this.currentAccount).b(this, op7.k0);
        op7.e().b(this, op7.C4);
        op7.e().b(this, op7.l4);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.k0);
        op7.e().n(this, op7.C4);
        op7.e().n(this, op7.l4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        up5 up5Var = this.u0;
        if (up5Var != null) {
            up5Var.i();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        Q0(false);
        up5 up5Var = this.u0;
        if (up5Var != null) {
            up5Var.k();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            aq8 aq8Var = this.d;
            if (aq8Var != null) {
                aq8Var.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // tp5
    public final boolean w() {
        return false;
    }

    public final void x0() {
        final byte b = 1;
        int i = this.E;
        byte b2 = 10;
        if (i == 10) {
            boolean[] zArr = {true, false};
            if (this.K == 3) {
                ArrayList arrayList = this.r;
                Collections.sort(arrayList);
                Collections.sort(this.I);
                if (!arrayList.equals(this.I)) {
                    zArr[0] = false;
                    TL_account.setPrivacy setprivacy = new TL_account.setPrivacy();
                    setprivacy.key = new TLRPC.TL_inputPrivacyKeyNoPaidMessages();
                    setprivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                    if (this.K != 0 && this.I.size() > 0) {
                        TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = new TLRPC.TL_inputPrivacyValueAllowUsers();
                        TLRPC.TL_inputPrivacyValueAllowChatParticipants tL_inputPrivacyValueAllowChatParticipants = new TLRPC.TL_inputPrivacyValueAllowChatParticipants();
                        for (int i2 = 0; i2 < this.I.size(); i2++) {
                            Long l = (Long) this.I.get(i2);
                            long longValue = l.longValue();
                            if (fh3.D(longValue)) {
                                TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(l);
                                if (Y1 != null) {
                                    tL_inputPrivacyValueAllowUsers.users.add(ye7.t1(this.currentAccount).r1(Y1));
                                }
                            } else {
                                tL_inputPrivacyValueAllowChatParticipants.chats.add(Long.valueOf(-longValue));
                            }
                        }
                        setprivacy.rules.add(tL_inputPrivacyValueAllowUsers);
                        setprivacy.rules.add(tL_inputPrivacyValueAllowChatParticipants);
                    }
                    getConnectionsManager().sendRequest(setprivacy, new un7(this, zArr, b2));
                }
            }
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = new TLRPC.TL_globalPrivacySettings();
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
            if (globalPrivacySettings != null) {
                TLRPC.GlobalPrivacySettings globalPrivacySettings2 = setglobalprivacysettings.settings;
                globalPrivacySettings2.flags = globalPrivacySettings.flags;
                globalPrivacySettings2.disallowed_stargifts = globalPrivacySettings.disallowed_stargifts;
                globalPrivacySettings2.archive_and_mute_new_noncontact_peers = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                globalPrivacySettings2.noncontact_peers_paid_stars = globalPrivacySettings.noncontact_peers_paid_stars;
                globalPrivacySettings2.keep_archived_folders = globalPrivacySettings.keep_archived_folders;
                globalPrivacySettings2.keep_archived_unmuted = globalPrivacySettings.keep_archived_unmuted;
                globalPrivacySettings2.hide_read_marks = globalPrivacySettings.hide_read_marks;
            }
            byte b3 = this.K;
            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = setglobalprivacysettings.settings;
            if (b3 == 3) {
                globalPrivacySettings3.flags |= 32;
                globalPrivacySettings3.noncontact_peers_paid_stars = this.N;
                globalPrivacySettings3.new_noncontact_peers_require_premium = false;
            } else {
                globalPrivacySettings3.flags |= 32;
                globalPrivacySettings3.noncontact_peers_paid_stars = 0L;
                globalPrivacySettings3.new_noncontact_peers_require_premium = b3 == 2;
            }
            getConnectionsManager().sendRequest(setglobalprivacysettings, new av0((Object) this, (Object) zArr, (Object) globalPrivacySettings, (Object) setglobalprivacysettings, (byte) 15));
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        TL_account.setPrivacy setprivacy2 = new TL_account.setPrivacy();
        if (i == 6) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneNumber();
            if (this.K == 1) {
                TL_account.setPrivacy setprivacy3 = new TL_account.setPrivacy();
                setprivacy3.key = new TLRPC.TL_inputPrivacyKeyAddedByPhone();
                byte b4 = this.L;
                ArrayList<TLRPC.InputPrivacyRule> arrayList2 = setprivacy3.rules;
                if (b4 == 0) {
                    arrayList2.add(new TLRPC.TL_inputPrivacyValueAllowAll());
                } else {
                    arrayList2.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
                }
                atomicInteger.incrementAndGet();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(setprivacy3, new RequestDelegate(this) { // from class: op8
                    public final /* synthetic */ PrivacyControlActivity b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                final byte b5 = 0;
                                final PrivacyControlActivity privacyControlActivity = this.b;
                                final AtomicInteger atomicInteger2 = atomicInteger;
                                hm.c3(new Runnable() { // from class: rp8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        AtomicInteger atomicInteger3 = atomicInteger2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                        switch (b6) {
                                            case 0:
                                                privacyControlActivity2.E0(tL_error2, tLObject2, atomicInteger3);
                                                break;
                                            default:
                                                privacyControlActivity2.F0(tL_error2, tLObject2, atomicInteger3);
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b6 = 1;
                                final PrivacyControlActivity privacyControlActivity2 = this.b;
                                final AtomicInteger atomicInteger3 = atomicInteger;
                                hm.c3(new Runnable() { // from class: rp8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        AtomicInteger atomicInteger32 = atomicInteger3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                        switch (b62) {
                                            case 0:
                                                privacyControlActivity22.E0(tL_error2, tLObject2, atomicInteger32);
                                                break;
                                            default:
                                                privacyControlActivity22.F0(tL_error2, tLObject2, atomicInteger32);
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                }, 2);
            }
        } else if (i == 5) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyForwards();
        } else if (i == 4) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyProfilePhoto();
        } else if (i == 9) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyAbout();
        } else if (i == 14) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeySavedMusic();
        } else if (i == 3) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneP2P();
        } else if (i == 2) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyPhoneCall();
        } else if (i == 1) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyChatInvite();
        } else if (i == 8) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyVoiceMessages();
        } else if (i == 11) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyBirthday();
        } else if (i == 12) {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyStarGiftsAutoSave();
        } else {
            setprivacy2.key = new TLRPC.TL_inputPrivacyKeyStatusTimestamp();
        }
        if (this.K != 0 && this.I.size() > 0) {
            TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers2 = new TLRPC.TL_inputPrivacyValueAllowUsers();
            TLRPC.TL_inputPrivacyValueAllowChatParticipants tL_inputPrivacyValueAllowChatParticipants2 = new TLRPC.TL_inputPrivacyValueAllowChatParticipants();
            for (int i3 = 0; i3 < this.I.size(); i3++) {
                Long l2 = (Long) this.I.get(i3);
                long longValue2 = l2.longValue();
                if (fh3.D(longValue2)) {
                    TLRPC.User Y12 = ye7.t1(this.currentAccount).Y1(l2);
                    if (Y12 != null) {
                        tL_inputPrivacyValueAllowUsers2.users.add(ye7.t1(this.currentAccount).r1(Y12));
                    }
                } else {
                    tL_inputPrivacyValueAllowChatParticipants2.chats.add(Long.valueOf(-longValue2));
                }
            }
            setprivacy2.rules.add(tL_inputPrivacyValueAllowUsers2);
            setprivacy2.rules.add(tL_inputPrivacyValueAllowChatParticipants2);
        }
        if (this.K != 1 && this.J.size() > 0) {
            TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = new TLRPC.TL_inputPrivacyValueDisallowUsers();
            TLRPC.TL_inputPrivacyValueDisallowChatParticipants tL_inputPrivacyValueDisallowChatParticipants = new TLRPC.TL_inputPrivacyValueDisallowChatParticipants();
            for (int i4 = 0; i4 < this.J.size(); i4++) {
                Long l3 = (Long) this.J.get(i4);
                long longValue3 = l3.longValue();
                if (fh3.D(longValue3)) {
                    TLRPC.User Y13 = getMessagesController().Y1(l3);
                    if (Y13 != null) {
                        tL_inputPrivacyValueDisallowUsers.users.add(getMessagesController().r1(Y13));
                    }
                } else {
                    tL_inputPrivacyValueDisallowChatParticipants.chats.add(Long.valueOf(-longValue3));
                }
            }
            setprivacy2.rules.add(tL_inputPrivacyValueDisallowUsers);
            setprivacy2.rules.add(tL_inputPrivacyValueDisallowChatParticipants);
        }
        byte b5 = this.K;
        if (b5 == 0) {
            setprivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
        } else if (b5 == 1) {
            setprivacy2.rules.add(new TLRPC.TL_inputPrivacyValueDisallowAll());
        } else if (b5 == 2) {
            setprivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowContacts());
        }
        byte b6 = this.K;
        if (b6 != 0) {
            if (this.F[b6 != 2 ? (byte) 1 : (byte) 0]) {
                setprivacy2.rules.add(new TLRPC.TL_inputPrivacyValueAllowPremium());
            }
        }
        byte b7 = this.K;
        if (this.G[b7]) {
            ArrayList<TLRPC.InputPrivacyRule> arrayList3 = setprivacy2.rules;
            if (b7 == 0) {
                arrayList3.add(new TLRPC.TL_inputPrivacyValueDisallowBots());
            } else {
                arrayList3.add(new TLRPC.TL_inputPrivacyValueAllowBots());
            }
        }
        atomicInteger.incrementAndGet();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(setprivacy2, new RequestDelegate(this) { // from class: op8
            public final /* synthetic */ PrivacyControlActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b) {
                    case 0:
                        final byte b52 = 0;
                        final PrivacyControlActivity privacyControlActivity = this.b;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        hm.c3(new Runnable() { // from class: rp8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b62 = b52;
                                AtomicInteger atomicInteger32 = atomicInteger2;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                switch (b62) {
                                    case 0:
                                        privacyControlActivity22.E0(tL_error2, tLObject2, atomicInteger32);
                                        break;
                                    default:
                                        privacyControlActivity22.F0(tL_error2, tLObject2, atomicInteger32);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b62 = 1;
                        final PrivacyControlActivity privacyControlActivity2 = this.b;
                        final AtomicInteger atomicInteger3 = atomicInteger;
                        hm.c3(new Runnable() { // from class: rp8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b622 = b62;
                                AtomicInteger atomicInteger32 = atomicInteger3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                switch (b622) {
                                    case 0:
                                        privacyControlActivity22.E0(tL_error2, tLObject2, atomicInteger32);
                                        break;
                                    default:
                                        privacyControlActivity22.F0(tL_error2, tLObject2, atomicInteger32);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        }, 2);
        if (i == 0 && this.D0 != this.C0) {
            atomicInteger.incrementAndGet();
            final TL_account.setGlobalPrivacySettings setglobalprivacysettings2 = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings2.settings = new TLRPC.TL_globalPrivacySettings();
            final TLRPC.GlobalPrivacySettings globalPrivacySettings4 = getContactsController().Y;
            TLRPC.GlobalPrivacySettings globalPrivacySettings5 = setglobalprivacysettings2.settings;
            globalPrivacySettings5.archive_and_mute_new_noncontact_peers = globalPrivacySettings4.archive_and_mute_new_noncontact_peers;
            globalPrivacySettings5.keep_archived_folders = globalPrivacySettings4.keep_archived_folders;
            globalPrivacySettings5.keep_archived_unmuted = globalPrivacySettings4.keep_archived_unmuted;
            globalPrivacySettings5.new_noncontact_peers_require_premium = globalPrivacySettings4.new_noncontact_peers_require_premium;
            globalPrivacySettings5.noncontact_peers_paid_stars = globalPrivacySettings4.noncontact_peers_paid_stars;
            globalPrivacySettings5.hide_read_marks = this.D0;
            globalPrivacySettings5.display_gifts_button = globalPrivacySettings4.display_gifts_button;
            final byte b8 = 0;
            getConnectionsManager().sendRequest(setglobalprivacysettings2, new RequestDelegate(this) { // from class: pp8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b8) {
                        case 0:
                            final byte b9 = 0;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings6 = globalPrivacySettings4;
                            final TL_account.setGlobalPrivacySettings setglobalprivacysettings3 = setglobalprivacysettings2;
                            final AtomicInteger atomicInteger2 = atomicInteger;
                            hm.c3(new Runnable() { // from class: tp8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TLRPC.UserFull Z1;
                                    byte b10 = b9;
                                    AtomicInteger atomicInteger3 = atomicInteger2;
                                    TL_account.setGlobalPrivacySettings setglobalprivacysettings4 = setglobalprivacysettings3;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings7 = globalPrivacySettings6;
                                    PrivacyControlActivity privacyControlActivity2 = privacyControlActivity;
                                    switch (b10) {
                                        case 0:
                                            boolean z = setglobalprivacysettings4.settings.hide_read_marks;
                                            privacyControlActivity2.C0 = z;
                                            globalPrivacySettings7.hide_read_marks = z;
                                            if (atomicInteger3.decrementAndGet() == 0) {
                                                privacyControlActivity2.B0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (globalPrivacySettings7.display_gifts_button != setglobalprivacysettings4.settings.display_gifts_button && (Z1 = privacyControlActivity2.getMessagesController().Z1(privacyControlActivity2.getUserConfig().e())) != null) {
                                                Z1.display_gifts_button = setglobalprivacysettings4.settings.display_gifts_button;
                                                privacyControlActivity2.getMessagesStorage().l2(Z1, false);
                                            }
                                            boolean z2 = setglobalprivacysettings4.settings.display_gifts_button;
                                            privacyControlActivity2.E0 = z2;
                                            globalPrivacySettings7.display_gifts_button = z2;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = globalPrivacySettings7.disallowed_stargifts;
                                            if (disallowedGiftsSettings == null) {
                                                disallowedGiftsSettings = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings7.disallowed_stargifts = disallowedGiftsSettings;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = setglobalprivacysettings4.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 != null) {
                                                globalPrivacySettings7.flags |= 64;
                                                boolean z3 = disallowedGiftsSettings2.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity2.G0 = !z3;
                                                boolean z4 = disallowedGiftsSettings2.disallow_limited_stargifts;
                                                disallowedGiftsSettings.disallow_limited_stargifts = z4;
                                                privacyControlActivity2.I0 = !z4;
                                                boolean z5 = disallowedGiftsSettings2.disallow_unique_stargifts;
                                                disallowedGiftsSettings.disallow_unique_stargifts = z5;
                                                privacyControlActivity2.K0 = !z5;
                                                boolean z6 = disallowedGiftsSettings2.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity2.M0 = !z6;
                                                boolean z7 = disallowedGiftsSettings2.disallow_premium_gifts;
                                                disallowedGiftsSettings.disallow_premium_gifts = z7;
                                                privacyControlActivity2.O0 = !z7;
                                            }
                                            if (atomicInteger3.decrementAndGet() == 0) {
                                                privacyControlActivity2.B0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b10 = 1;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings7 = globalPrivacySettings4;
                            final TL_account.setGlobalPrivacySettings setglobalprivacysettings4 = setglobalprivacysettings2;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            hm.c3(new Runnable() { // from class: tp8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TLRPC.UserFull Z1;
                                    byte b102 = b10;
                                    AtomicInteger atomicInteger32 = atomicInteger3;
                                    TL_account.setGlobalPrivacySettings setglobalprivacysettings42 = setglobalprivacysettings4;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings7;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b102) {
                                        case 0:
                                            boolean z = setglobalprivacysettings42.settings.hide_read_marks;
                                            privacyControlActivity22.C0 = z;
                                            globalPrivacySettings72.hide_read_marks = z;
                                            if (atomicInteger32.decrementAndGet() == 0) {
                                                privacyControlActivity22.B0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (globalPrivacySettings72.display_gifts_button != setglobalprivacysettings42.settings.display_gifts_button && (Z1 = privacyControlActivity22.getMessagesController().Z1(privacyControlActivity22.getUserConfig().e())) != null) {
                                                Z1.display_gifts_button = setglobalprivacysettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().l2(Z1, false);
                                            }
                                            boolean z2 = setglobalprivacysettings42.settings.display_gifts_button;
                                            privacyControlActivity22.E0 = z2;
                                            globalPrivacySettings72.display_gifts_button = z2;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = globalPrivacySettings72.disallowed_stargifts;
                                            if (disallowedGiftsSettings == null) {
                                                disallowedGiftsSettings = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings72.disallowed_stargifts = disallowedGiftsSettings;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = setglobalprivacysettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 != null) {
                                                globalPrivacySettings72.flags |= 64;
                                                boolean z3 = disallowedGiftsSettings2.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.G0 = !z3;
                                                boolean z4 = disallowedGiftsSettings2.disallow_limited_stargifts;
                                                disallowedGiftsSettings.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.I0 = !z4;
                                                boolean z5 = disallowedGiftsSettings2.disallow_unique_stargifts;
                                                disallowedGiftsSettings.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.K0 = !z5;
                                                boolean z6 = disallowedGiftsSettings2.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.M0 = !z6;
                                                boolean z7 = disallowedGiftsSettings2.disallow_premium_gifts;
                                                disallowedGiftsSettings.disallow_premium_gifts = z7;
                                                privacyControlActivity22.O0 = !z7;
                                            }
                                            if (atomicInteger32.decrementAndGet() == 0) {
                                                privacyControlActivity22.B0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
        if (i == 12 && (this.F0 != this.E0 || this.J0 != this.I0 || this.H0 != this.G0 || this.L0 != this.K0 || this.P0 != this.O0)) {
            atomicInteger.incrementAndGet();
            final TL_account.setGlobalPrivacySettings setglobalprivacysettings3 = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings3.settings = new TLRPC.TL_globalPrivacySettings();
            final TLRPC.GlobalPrivacySettings globalPrivacySettings6 = getContactsController().Y;
            TLRPC.GlobalPrivacySettings globalPrivacySettings7 = setglobalprivacysettings3.settings;
            globalPrivacySettings7.archive_and_mute_new_noncontact_peers = globalPrivacySettings6.archive_and_mute_new_noncontact_peers;
            globalPrivacySettings7.keep_archived_folders = globalPrivacySettings6.keep_archived_folders;
            globalPrivacySettings7.keep_archived_unmuted = globalPrivacySettings6.keep_archived_unmuted;
            globalPrivacySettings7.new_noncontact_peers_require_premium = globalPrivacySettings6.new_noncontact_peers_require_premium;
            globalPrivacySettings7.noncontact_peers_paid_stars = globalPrivacySettings6.noncontact_peers_paid_stars;
            globalPrivacySettings7.hide_read_marks = globalPrivacySettings6.hide_read_marks;
            globalPrivacySettings7.display_gifts_button = this.F0;
            if (getUserConfig().p()) {
                TLRPC.GlobalPrivacySettings globalPrivacySettings8 = setglobalprivacysettings3.settings;
                globalPrivacySettings8.flags |= 64;
                globalPrivacySettings8.disallowed_stargifts = new TLRPC.DisallowedGiftsSettings();
                TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = setglobalprivacysettings3.settings.disallowed_stargifts;
                disallowedGiftsSettings.disallow_unlimited_stargifts = !this.H0;
                disallowedGiftsSettings.disallow_limited_stargifts = !this.J0;
                disallowedGiftsSettings.disallow_unique_stargifts = !this.L0;
                disallowedGiftsSettings.disallow_premium_gifts = !this.P0;
            }
            final byte b9 = 1;
            getConnectionsManager().sendRequest(setglobalprivacysettings3, new RequestDelegate(this) { // from class: pp8
                public final /* synthetic */ PrivacyControlActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    switch (b9) {
                        case 0:
                            final byte b92 = 0;
                            final PrivacyControlActivity privacyControlActivity = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings62 = globalPrivacySettings6;
                            final TL_account.setGlobalPrivacySettings setglobalprivacysettings32 = setglobalprivacysettings3;
                            final AtomicInteger atomicInteger2 = atomicInteger;
                            hm.c3(new Runnable() { // from class: tp8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TLRPC.UserFull Z1;
                                    byte b102 = b92;
                                    AtomicInteger atomicInteger32 = atomicInteger2;
                                    TL_account.setGlobalPrivacySettings setglobalprivacysettings42 = setglobalprivacysettings32;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings62;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity;
                                    switch (b102) {
                                        case 0:
                                            boolean z = setglobalprivacysettings42.settings.hide_read_marks;
                                            privacyControlActivity22.C0 = z;
                                            globalPrivacySettings72.hide_read_marks = z;
                                            if (atomicInteger32.decrementAndGet() == 0) {
                                                privacyControlActivity22.B0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (globalPrivacySettings72.display_gifts_button != setglobalprivacysettings42.settings.display_gifts_button && (Z1 = privacyControlActivity22.getMessagesController().Z1(privacyControlActivity22.getUserConfig().e())) != null) {
                                                Z1.display_gifts_button = setglobalprivacysettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().l2(Z1, false);
                                            }
                                            boolean z2 = setglobalprivacysettings42.settings.display_gifts_button;
                                            privacyControlActivity22.E0 = z2;
                                            globalPrivacySettings72.display_gifts_button = z2;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = globalPrivacySettings72.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 == null) {
                                                disallowedGiftsSettings2 = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings72.disallowed_stargifts = disallowedGiftsSettings2;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings22 = setglobalprivacysettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings22 != null) {
                                                globalPrivacySettings72.flags |= 64;
                                                boolean z3 = disallowedGiftsSettings22.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.G0 = !z3;
                                                boolean z4 = disallowedGiftsSettings22.disallow_limited_stargifts;
                                                disallowedGiftsSettings2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.I0 = !z4;
                                                boolean z5 = disallowedGiftsSettings22.disallow_unique_stargifts;
                                                disallowedGiftsSettings2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.K0 = !z5;
                                                boolean z6 = disallowedGiftsSettings22.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.M0 = !z6;
                                                boolean z7 = disallowedGiftsSettings22.disallow_premium_gifts;
                                                disallowedGiftsSettings2.disallow_premium_gifts = z7;
                                                privacyControlActivity22.O0 = !z7;
                                            }
                                            if (atomicInteger32.decrementAndGet() == 0) {
                                                privacyControlActivity22.B0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b10 = 1;
                            final PrivacyControlActivity privacyControlActivity2 = this.b;
                            final TLRPC.GlobalPrivacySettings globalPrivacySettings72 = globalPrivacySettings6;
                            final TL_account.setGlobalPrivacySettings setglobalprivacysettings4 = setglobalprivacysettings3;
                            final AtomicInteger atomicInteger3 = atomicInteger;
                            hm.c3(new Runnable() { // from class: tp8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TLRPC.UserFull Z1;
                                    byte b102 = b10;
                                    AtomicInteger atomicInteger32 = atomicInteger3;
                                    TL_account.setGlobalPrivacySettings setglobalprivacysettings42 = setglobalprivacysettings4;
                                    TLRPC.GlobalPrivacySettings globalPrivacySettings722 = globalPrivacySettings72;
                                    PrivacyControlActivity privacyControlActivity22 = privacyControlActivity2;
                                    switch (b102) {
                                        case 0:
                                            boolean z = setglobalprivacysettings42.settings.hide_read_marks;
                                            privacyControlActivity22.C0 = z;
                                            globalPrivacySettings722.hide_read_marks = z;
                                            if (atomicInteger32.decrementAndGet() == 0) {
                                                privacyControlActivity22.B0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (globalPrivacySettings722.display_gifts_button != setglobalprivacysettings42.settings.display_gifts_button && (Z1 = privacyControlActivity22.getMessagesController().Z1(privacyControlActivity22.getUserConfig().e())) != null) {
                                                Z1.display_gifts_button = setglobalprivacysettings42.settings.display_gifts_button;
                                                privacyControlActivity22.getMessagesStorage().l2(Z1, false);
                                            }
                                            boolean z2 = setglobalprivacysettings42.settings.display_gifts_button;
                                            privacyControlActivity22.E0 = z2;
                                            globalPrivacySettings722.display_gifts_button = z2;
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2 = globalPrivacySettings722.disallowed_stargifts;
                                            if (disallowedGiftsSettings2 == null) {
                                                disallowedGiftsSettings2 = new TLRPC.DisallowedGiftsSettings();
                                                globalPrivacySettings722.disallowed_stargifts = disallowedGiftsSettings2;
                                            }
                                            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings22 = setglobalprivacysettings42.settings.disallowed_stargifts;
                                            if (disallowedGiftsSettings22 != null) {
                                                globalPrivacySettings722.flags |= 64;
                                                boolean z3 = disallowedGiftsSettings22.disallow_unlimited_stargifts;
                                                disallowedGiftsSettings2.disallow_unlimited_stargifts = z3;
                                                privacyControlActivity22.G0 = !z3;
                                                boolean z4 = disallowedGiftsSettings22.disallow_limited_stargifts;
                                                disallowedGiftsSettings2.disallow_limited_stargifts = z4;
                                                privacyControlActivity22.I0 = !z4;
                                                boolean z5 = disallowedGiftsSettings22.disallow_unique_stargifts;
                                                disallowedGiftsSettings2.disallow_unique_stargifts = z5;
                                                privacyControlActivity22.K0 = !z5;
                                                boolean z6 = disallowedGiftsSettings22.disallow_stargifts_from_channels;
                                                disallowedGiftsSettings2.disallow_stargifts_from_channels = z6;
                                                privacyControlActivity22.M0 = !z6;
                                                boolean z7 = disallowedGiftsSettings22.disallow_premium_gifts;
                                                disallowedGiftsSettings2.disallow_premium_gifts = z7;
                                                privacyControlActivity22.O0 = !z7;
                                            }
                                            if (atomicInteger32.decrementAndGet() == 0) {
                                                privacyControlActivity22.B0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
        if (atomicInteger.get() > 0) {
            this.b.b(true);
        }
    }

    public final boolean y0() {
        return (this.L0 || this.H0 || this.J0) ? false : true;
    }

    public final boolean z0(boolean z) {
        if (!this.b.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131743349, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131746467, null);
            alertDialog$Builder.j(nd6.M0(2131754177, null), new sp8(this, b));
            alertDialog$Builder.g(nd6.M0(2131747275, null), new sp8(this, (byte) 2));
            showDialog(ieVar);
        }
        return false;
    }

    @Override // tp5
    public final void T() {
    }

    @Override // tp5
    public final void H(float f) {
    }

    @Override // tp5
    public final void O(boolean z, boolean z2) {
    }

    public PrivacyControlActivity(int i) {
        this(i, false);
    }
}
