// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p68 extends e implements kp7 {
    public final h15 E;
    public final lm0 F;
    public final h15 G;
    public final lm0 H;
    public e I;
    public is1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public xe4 N;
    public yoa O;
    public FrameLayout P;
    public FrameLayout Q;
    public c61 R;
    public i68 S;
    public boolean T;
    public q49 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public gi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final vza b;
    public boolean b0;
    public final vza c;
    public gs5 c0;
    public a46 d;
    public final jb9 d0;
    public r58 e;
    public final jb9 e0;
    public final int f;
    public i68 h;
    public i68 n;
    public boolean r;
    public wqb s;
    public final SparseIntArray w;
    public final s57 x;
    public final s57 y;

    public p68() {
        super(null);
        this.f = hm.L(6.0f);
        this.w = new SparseIntArray();
        boolean o = brb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = gs5.e;
        jb9 jb9Var = new jb9(0, false);
        this.d0 = jb9Var;
        jb9 jb9Var2 = new jb9(0, false);
        this.e0 = jb9Var2;
        h15 h15Var = new h15();
        this.E = h15Var;
        lm0 lm0Var = new lm0(h15Var, h15Var, h15Var);
        this.F = lm0Var;
        h15 h15Var2 = new h15();
        this.G = h15Var2;
        lm0 lm0Var2 = new lm0(h15Var2, h15Var2, h15Var2);
        this.H = lm0Var2;
        lm0Var.g = jb9Var;
        lm0Var.f = jb9Var2;
        lm0Var2.g = jb9Var;
        lm0Var2.f = jb9Var2;
        this.a = false;
        e0b.v(this.currentAccount, false).U();
        vza vzaVar = new vza(this.currentAccount, 0L, false);
        this.b = vzaVar;
        vzaVar.g(8, false);
        vzaVar.a();
        vza vzaVar2 = new vza(this.currentAccount, 0L, false);
        this.c = vzaVar2;
        vzaVar2.g(8, false);
        vzaVar2.f = true;
        vzaVar2.a();
        this.resourceProvider = new ge(this, (byte) 3);
        this.x = new s57(0, false, false, this.resourceProvider);
        this.y = new s57(0, false, true, this.resourceProvider);
    }

    public static boolean E0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    public static int z0(int i) {
        return brb.a(0.5f, (hm.B(i) > 0.2f ? 1 : (hm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r5 != (r10 instanceof org.telegram.tgnet.TLRPC.TL_peerColorCollectible ? r10.collectible_id : 0)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x010c, code lost:
    
        if (r5 != (r10 instanceof org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible ? ((org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible) r10).collectible_id : 0)) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [org.telegram.tgnet.TLRPC$TL_emojiStatusEmpty] */
    /* JADX WARN: Type inference failed for: r5v15, types: [org.telegram.tgnet.TLRPC$EmojiStatus] */
    /* JADX WARN: Type inference failed for: r5v16, types: [org.telegram.tgnet.TLRPC$TL_inputEmojiStatusCollectible] */
    /* JADX WARN: Type inference failed for: r6v34, types: [ye7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0() {
        TLRPC.PeerColor peerColor;
        if (this.X) {
            return;
        }
        if (this.a) {
            finishFragment();
        } else {
            if (!getUserConfig().p()) {
                return;
            }
            TLRPC.User f = getUserConfig().f();
            if (f.color == null) {
                TLRPC.TL_peerColor tL_peerColor = new TLRPC.TL_peerColor();
                f.color = tL_peerColor;
                tL_peerColor.flags |= 1;
                tL_peerColor.color = (int) (f.id % 7);
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
            if (this.h.h == nec.f(f) && this.h.n == nec.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.V = true;
            TL_account.updateColor updatecolor = new TL_account.updateColor();
            f.flags2 |= 256;
            f.color.flags |= 1;
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.h.s;
            int i = updatecolor.flags | 4;
            if (tL_peerColorCollectible2 != null) {
                updatecolor.flags = i;
                TLRPC.TL_inputPeerColorCollectible tL_inputPeerColorCollectible = new TLRPC.TL_inputPeerColorCollectible();
                updatecolor.color = tL_inputPeerColorCollectible;
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = this.h.s;
                tL_inputPeerColorCollectible.collectible_id = tL_peerColorCollectible3.collectible_id;
                f.color = tL_peerColorCollectible3;
            } else {
                updatecolor.flags = i;
                TLRPC.TL_peerColor tL_peerColor2 = new TLRPC.TL_peerColor();
                updatecolor.color = tL_peerColor2;
                tL_peerColor2.flags |= 1;
                i68 i68Var = this.h;
                int i2 = i68Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = i68Var.n;
                if (j2 != 0) {
                    updatecolor.flags |= 1;
                    peerColor3.flags = i3 | 3;
                    tL_peerColor2.flags |= 2;
                    peerColor3.background_emoji_id = j2;
                    tL_peerColor2.background_emoji_id = j2;
                } else {
                    peerColor3.flags = i4 & (-3);
                    peerColor3.background_emoji_id = 0L;
                }
            }
            getConnectionsManager().sendRequest(updatecolor, null);
            if (this.n.h == nec.n(f) && this.n.n == nec.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.W = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            TL_account.updateColor updatecolor2 = new TL_account.updateColor();
            updatecolor2.for_profile = true;
            f.flags2 |= 512;
            i68 i68Var2 = this.n;
            if (i68Var2.h < 0) {
                peerColor = f.profile_color;
                peerColor.flags &= -2;
            } else {
                TLRPC.PeerColor peerColor4 = updatecolor2.color;
                if (peerColor4 == null) {
                    updatecolor2.flags |= 4;
                    peerColor4 = new TLRPC.TL_peerColor();
                    updatecolor2.color = peerColor4;
                }
                peerColor4.flags |= 1;
                i68 i68Var3 = this.n;
                int i5 = i68Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                i68Var2 = i68Var3;
            }
            if (i68Var2.n != 0) {
                int i6 = updatecolor2.flags;
                updatecolor2.flags = i6 | 1;
                peerColor.flags |= 2;
                TLRPC.PeerColor peerColor6 = updatecolor2.color;
                if (peerColor6 == null) {
                    updatecolor2.flags = i6 | 5;
                    peerColor6 = new TLRPC.TL_peerColor();
                    updatecolor2.color = peerColor6;
                }
                peerColor6.flags |= 2;
                TLRPC.PeerColor peerColor7 = f.profile_color;
                long j4 = this.n.n;
                peerColor7.background_emoji_id = j4;
                peerColor6.background_emoji_id = j4;
            } else {
                peerColor.flags &= -3;
                peerColor.background_emoji_id = 0L;
            }
            getConnectionsManager().sendRequest(updatecolor2, null);
            if (!E0(f.emoji_status, this.n.r) && (this.n.r != null || fh3.A(f.emoji_status))) {
                ?? tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.n.r;
                if (tL_emojiStatusCollectible2 != null) {
                    long j5 = tL_emojiStatusCollectible2.collectible_id;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= this.n.m0.size()) {
                            break;
                        }
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.n.m0.get(i7);
                        if (tL_starGiftUnique2.id == j5) {
                            tL_starGiftUnique = tL_starGiftUnique2;
                            break;
                        }
                        i7++;
                    }
                }
                if (tL_starGiftUnique != null) {
                    tL_emojiStatusEmpty = new TLRPC.TL_inputEmojiStatusCollectible();
                    tL_emojiStatusEmpty.collectible_id = tL_starGiftUnique.id;
                }
                getMessagesController().v5(0L, tL_emojiStatusEmpty, tL_starGiftUnique);
            }
            getMessagesController().j4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            I0();
        }
        this.X = true;
        op7 notificationCenter = getNotificationCenter();
        int i8 = ye7.t5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }

    public final void B0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new jn8((e) this, 23, true));
            return;
        }
        i68 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        i68 i68Var = this.h;
        if (tL_starGiftUnique == null) {
            if (F0 == i68Var) {
                i68Var = this.n;
            }
            if (i68Var.J != null) {
                i68Var.c();
            }
            A0();
            finishFragment();
            I0();
            return;
        }
        if (F0 == i68Var) {
            i68Var = this.n;
        }
        i68Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
        m58 m58Var = new m58(this, b);
        long e = aec.h(this.currentAccount).e();
        pk pkVar = tL_starGiftUnique2.resale_ton_only ? pk.b : pk.a;
        e0b.u(this.currentAccount, pkVar).E(tL_starGiftUnique2, e, null, true, new o58(this, pkVar, tL_starGiftUnique2, e, m58Var));
    }

    public final void C0() {
        this.E.a(getThemedColor(brb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((jm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((jm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int f = ((double) hm.B(getThemedColor(brb.d6))) > 0.72d ? co2.f(0.085f, getThemedColor(brb.a7), this.e.getColor()) : getThemedColor(brb.a7);
        this.d.setBackgroundColor(f);
        h15 h15Var = this.G;
        if (h15Var.b != f) {
            h15Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((jm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final i68 F0() {
        is1 is1Var = this.J;
        return (is1Var == null || is1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void G0(pk pkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, m58 m58Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        vwa vwaVar = new vwa(pkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        xwa xwaVar = new xwa(getParentActivity(), this.resourceProvider, tL_starGiftUnique, vwaVar, this.currentAccount, j, ow6.m(tL_starGiftUnique.num, ',', sb), false, new p58(this, zArr, tL_starGiftUnique, j, m58Var, (byte) 0));
        xwaVar.h.setOnDismissListener(new hg(zArr, m58Var, (byte) 13));
        xwaVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, m58 m58Var, vwa vwaVar, l11 l11Var) {
        zArr[0] = true;
        l11Var.d();
        e0b.u(this.currentAccount, vwaVar.a).f(vwaVar.b, tL_starGiftUnique, j, null, true, new yb7(l11Var, m58Var, (byte) 8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((r18.J.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.h) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        if ((r18.J.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.n) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        ArrayList<Integer> arrayList;
        j68 j68Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                i68 i68Var = this.h;
                if (i68Var.h >= 0) {
                    d41.b0(this.I).M(j68.a(this.currentAccount, this.h.h), nd6.M0(z2 ? 2131752378 : 2131743379, null)).j();
                } else {
                    if (i68Var.s == null) {
                        return;
                    }
                    d41 b0 = d41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = j68.j;
                    if (!brb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        j68Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        j68Var = new j68(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(j68Var, nd6.M0(z2 ? 2131752378 : 2131743379, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                i68 i68Var2 = this.n;
                if (i68Var2.h < 0) {
                    long j = i68Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        d41 b02 = d41.b0(eVar);
                        TLRPC.Document e = wm.e(this.currentAccount, this.n.n);
                        String M0 = nd6.M0(z2 ? 2131752263 : 2131743361, null);
                        b02.getClass();
                        c31 c31Var = new c31(b02.X(), b02.c);
                        boolean B4 = s67.B4(e);
                        t49 t49Var = c31Var.a;
                        if (B4) {
                            asb.s(t49Var, brb.yj, null, PorterDuff.Mode.SRC_IN);
                        }
                        c31Var.i(e, new String[0]);
                        t49Var.i();
                        c31Var.b.setText(M0);
                        c31Var.b.setTextSize(1, 14.0f);
                        c31Var.b.setSingleLine(false);
                        c31Var.b.setMaxLines(3);
                        b02.b(c31Var, 2750).j();
                    } else {
                        ht2.v(null, z2 ? 2131752261 : 2131743359, d41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    d41.b0(this.I).M(j68.c(this.currentAccount, this.n.h), nd6.M0(z2 ? 2131752264 : 2131743362, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void J0() {
        yoa yoaVar = this.O;
        if (yoaVar != null) {
            yoaVar.setTextColor(getThemedColor(brb.A8));
        }
        this.h.g();
        this.n.g();
        r58 r58Var = this.e;
        if (r58Var != null) {
            r58Var.a = brb.v0(brb.a7, r58Var.b);
            r58Var.a();
            r58Var.invalidate();
        }
        K0();
        C0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void K0() {
        if (this.e != null) {
            D0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                is1 is1Var = this.J;
                float a = owe.a(((is1Var == null ? 0.0f : is1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                xe4 xe4Var = this.N;
                int f = co2.f(a, tabsViewBackgroundColor, getThemedColor(brb.d6));
                int f2 = co2.f(a, -1, getThemedColor(brb.a7));
                int f3 = co2.f(a, -1, getThemedColor(brb.z6));
                int f4 = co2.f(a, tabsViewBackgroundColor, getThemedColor(brb.G6));
                xe4Var.a.setColor(f);
                xe4Var.b.setColor(f2);
                xe4Var.d = f3;
                xe4Var.e = f4;
                xe4Var.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setVisibility(8);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        a46 a46Var = new a46((byte) 6, context, this);
        this.d = a46Var;
        this.fragmentView = a46Var;
        this.h = new i68(this, context, 1);
        this.n = new i68(this, context, 0);
        r58 r58Var = new r58(this, context, this.resourceProvider);
        this.e = r58Var;
        r58Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, dve.e(-1, -2, 55));
        is1 is1Var = new is1((byte) 5, context, this);
        this.J = is1Var;
        is1Var.setAdapter(new tn2(this, (byte) 4));
        a46Var.addView(this.J, dve.e(-1, -1, op7.D1));
        c61 c61Var = new c61(getResourceProvider(), context, true);
        this.R = c61Var;
        c61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: n58
            public final /* synthetic */ p68 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                p68 p68Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        p68Var.B0();
                        break;
                    case 1:
                        if (p68Var.onBackPressed(true)) {
                            p68Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        p68 p68Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) p68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        p68Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        p68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        p68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        gi1 gi1Var = new gi1(p68Var2, p68Var2.getParentActivity(), canvas, (p68Var2.L.getMeasuredWidth() / 2.0f) + f, (p68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        p68Var2.Y = gi1Var;
                        gi1Var.setOnTouchListener(new a12((byte) 17));
                        p68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        p68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new hi1(p68Var2, b5));
                        p68Var2.a0.addListener(new zb5(p68Var2, (byte) 28));
                        p68Var2.a0.setDuration(400L);
                        p68Var2.a0.setInterpolator(mu3.e);
                        p68Var2.a0.start();
                        frameLayout2.addView(p68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hm.c3(new z48(p68Var2, (byte) 2));
                        break;
                }
            }
        });
        this.P.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        this.P.addView(this.R, dve.c(-1.0f, -1));
        View view = this.P;
        jm0 c = this.F.c(view, null, false);
        c.q(swd.j(this.resourceProvider));
        c.s(hm.L(28.0f));
        c.r(hm.L(5.0f));
        view.setBackground(c);
        s1f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, dve.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rm0 rm0Var = new rm0(this.H.c(this.Q, null, false));
        rm0Var.b(hm.L(40.0f), true);
        rm0Var.H = op7.w3;
        this.Q.setBackground(rm0Var);
        i68 F0 = F0();
        c61 c61Var2 = this.R;
        if (c61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            pk4 pk4Var = F0.e;
            c61Var2.i((CharSequence) pk4Var.b, false, true);
            this.R.g((SpannableStringBuilder) pk4Var.c, false);
        }
        a46Var.addView(this.Q, dve.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        a46Var.addView(frameLayout3, dve.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            yoa yoaVar = new yoa(context);
            this.O = yoaVar;
            yoaVar.l(nd6.M0(2131752369, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            asb.W(this.O, brb.A8, getResourceProvider());
            this.O.setTypeface(hm.o());
            this.M.addView(this.O, dve.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            xe4 xe4Var = new xe4(context);
            this.N = xe4Var;
            xe4Var.setTabs(nd6.M0(z ? 2131752370 : 2131743369, null), nd6.M0(z ? 2131752371 : 2131743370, null));
            this.N.r = new m58(this, b2);
            K0();
            this.M.addView(this.N, dve.e(-1, 40, 17));
        }
        r58 r58Var2 = this.e;
        if (r58Var2 != null) {
            r58Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                hm.k3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = brb.u8;
        asb.R(imageView2, brb.f0(getThemedColor(i), 1, -1), null, asb.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: n58
            public final /* synthetic */ p68 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                p68 p68Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        p68Var.B0();
                        break;
                    case 1:
                        if (p68Var.onBackPressed(true)) {
                            p68Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        p68 p68Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) p68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        p68Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        p68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        p68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        gi1 gi1Var = new gi1(p68Var2, p68Var2.getParentActivity(), canvas, (p68Var2.L.getMeasuredWidth() / 2.0f) + f, (p68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        p68Var2.Y = gi1Var;
                        gi1Var.setOnTouchListener(new a12((byte) 17));
                        p68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        p68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new hi1(p68Var2, b5));
                        p68Var2.a0.addListener(new zb5(p68Var2, (byte) 28));
                        p68Var2.a0.setDuration(400L);
                        p68Var2.a0.setInterpolator(mu3.e);
                        p68Var2.a0.start();
                        frameLayout22.addView(p68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hm.c3(new z48(p68Var2, (byte) 2));
                        break;
                }
            }
        });
        s1f.a(this.K);
        this.M.addView(this.K, dve.e(54, 54, 19));
        q49 q49Var = new q49(R.raw.sun_outline, hm.L(28.0f), hm.L(28.0f), true, null);
        this.U = q49Var;
        q49Var.h = true;
        if (this.T) {
            q49Var.H(35);
            this.U.K(36);
        } else {
            q49Var.K(0);
            this.U.H(0);
        }
        this.U.a0 = true;
        int w0 = brb.w0(null, brb.J9, false);
        this.U.L(w0, "Sunny");
        this.U.L(w0, "Path 6");
        this.U.L(w0, "Path");
        this.U.L(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        asb.R(this.L, brb.f0(getThemedColor(i), 1, -1), null, asb.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: n58
            public final /* synthetic */ p68 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                p68 p68Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        p68Var.B0();
                        break;
                    case 1:
                        if (p68Var.onBackPressed(true)) {
                            p68Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        p68 p68Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) p68Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        p68Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        p68Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        p68Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + hm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        gi1 gi1Var = new gi1(p68Var2, p68Var2.getParentActivity(), canvas, (p68Var2.L.getMeasuredWidth() / 2.0f) + f, (p68Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        p68Var2.Y = gi1Var;
                        gi1Var.setOnTouchListener(new a12((byte) 17));
                        p68Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        p68Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new hi1(p68Var2, b5));
                        p68Var2.a0.addListener(new zb5(p68Var2, (byte) 28));
                        p68Var2.a0.setDuration(400L);
                        p68Var2.a0.setInterpolator(mu3.e);
                        p68Var2.a0.start();
                        frameLayout22.addView(p68Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        hm.c3(new z48(p68Var2, (byte) 2));
                        break;
                }
            }
        });
        this.M.addView(this.L, dve.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        r58 r58Var3 = this.e;
        r58Var3.getClass();
        r58Var3.a = brb.v0(brb.a7, r58Var3.b);
        r58Var3.a();
        r58Var3.invalidate();
        C0();
        D0();
        View view2 = this.fragmentView;
        q58 q58Var = new q58(this, b2);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(view2, q58Var);
        return this.d;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == op7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == op7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == op7.G3) {
                this.h.d();
                this.n.d();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final su3 getEdgeToEdgeSupportMode() {
        return su3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return j2f.a(new t10(this, (byte) 12), brb.d6, brb.G6, brb.z6, brb.i6, brb.a7, brb.B6, brb.p7, brb.f6, brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        r58 r58Var = this.e;
        return r58Var == null ? super.isLightStatusBar() : co2.h(r58Var.getColor()) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.a || !((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.a;
        if (z2 || !((this.h.a() || this.n.a()) && getUserConfig().p())) {
            return super.onBackPressed(z);
        }
        if (z && getVisibleDialog() == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = nd6.M0(z2 ? 2131752368 : 2131743368, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(z2 ? 2131752367 : 2131743367, null);
            alertDialog$Builder.g(nd6.M0(2131751302, null), new q58(this, (byte) 1));
            alertDialog$Builder.j(nd6.M0(2131754177, null), new q58(this, (byte) 2));
            showDialog(ieVar);
            asb.X((TextView) ieVar.c(-2), brb.q7, getResourceProvider());
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        setBulletinDelegate(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        TLRPC.TL_emojiList tL_emojiList;
        Throwable th;
        getNotificationCenter().b(this, op7.i5);
        getNotificationCenter().b(this, op7.H3);
        getNotificationCenter().b(this, op7.G3);
        setBulletinDelegate(new oz((byte) 9));
        iu6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences k = bq1.k(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = k.getString("replyicons", null);
        long j = k.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.O1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    fd4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new fr6(mediaDataController, k, (byte) 2));
                    if (ye7.t1(this.currentAccount).F3 == null) {
                    }
                    return super.onFragmentCreate();
                }
            } catch (Throwable th3) {
                tL_emojiList = null;
                th = th3;
            }
            tL_emojiList2 = tL_emojiList;
        }
        if (tL_emojiList2 != null || System.currentTimeMillis() - j > 86400000) {
            TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis2 = new TL_account.getDefaultBackgroundEmojis();
            if (tL_emojiList2 != null) {
                getdefaultbackgroundemojis2.hash = tL_emojiList2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new fr6(mediaDataController, k, (byte) 2));
        } else {
            boolean z = f21.a;
        }
        if (ye7.t1(this.currentAccount).F3 == null) {
            boolean z2 = f21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.i5);
        getNotificationCenter().n(this, op7.H3);
        getNotificationCenter().n(this, op7.G3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            J0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(wqb wqbVar) {
        this.s = wqbVar;
    }
}
