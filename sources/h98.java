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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class h98 extends e implements as7 {
    public final z25 E;
    public final jm0 F;
    public final z25 G;
    public final jm0 H;
    public e I;
    public js1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public ng4 N;
    public ura O;
    public FrameLayout P;
    public FrameLayout Q;
    public b61 R;
    public a98 S;
    public boolean T;
    public l79 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ii1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final t2b b;
    public boolean b0;
    public final t2b c;
    public gu5 c0;
    public b66 d;
    public final be9 d0;
    public j88 e;
    public final be9 e0;
    public final int f;
    public a98 h;
    public a98 n;
    public boolean r;
    public stb s;
    public final SparseIntArray w;
    public final t77 x;
    public final t77 y;

    public h98() {
        super(null);
        this.f = pl.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = wtb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = gu5.e;
        be9 be9Var = new be9(0, false);
        this.d0 = be9Var;
        be9 be9Var2 = new be9(0, false);
        this.e0 = be9Var2;
        z25 z25Var = new z25();
        this.E = z25Var;
        jm0 jm0Var = new jm0(z25Var, z25Var, z25Var);
        this.F = jm0Var;
        z25 z25Var2 = new z25();
        this.G = z25Var2;
        jm0 jm0Var2 = new jm0(z25Var2, z25Var2, z25Var2);
        this.H = jm0Var2;
        jm0Var.g = be9Var;
        jm0Var.f = be9Var2;
        jm0Var2.g = be9Var;
        jm0Var2.f = be9Var2;
        this.a = false;
        c3b.v(this.currentAccount, false).U();
        t2b t2bVar = new t2b(this.currentAccount, 0L, false);
        this.b = t2bVar;
        t2bVar.g(8, false);
        t2bVar.a();
        t2b t2bVar2 = new t2b(this.currentAccount, 0L, false);
        this.c = t2bVar2;
        t2bVar2.g(8, false);
        t2bVar2.f = true;
        t2bVar2.a();
        this.resourceProvider = new od(this, (byte) 3);
        this.x = new t77(0, false, false, this.resourceProvider);
        this.y = new t77(0, false, true, this.resourceProvider);
    }

    public static boolean E0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    public static int z0(int i) {
        return wtb.a(0.5f, (pl.B(i) > 0.2f ? 1 : (pl.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
    /* JADX WARN: Type inference failed for: r6v34, types: [ah7] */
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
            if (this.h.h == mhc.f(f) && this.h.n == mhc.g(f)) {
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
                a98 a98Var = this.h;
                int i2 = a98Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = a98Var.n;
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
            if (this.n.h == mhc.n(f) && this.n.n == mhc.m(f)) {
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
            a98 a98Var2 = this.n;
            if (a98Var2.h < 0) {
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
                a98 a98Var3 = this.n;
                int i5 = a98Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                a98Var2 = a98Var3;
            }
            if (a98Var2.n != 0) {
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
            if (!E0(f.emoji_status, this.n.r) && (this.n.r != null || vh3.A(f.emoji_status))) {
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
        es7 notificationCenter = getNotificationCenter();
        int i8 = ah7.u5;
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
            showDialog(new dq8((e) this, 23, true));
            return;
        }
        a98 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        a98 a98Var = this.h;
        if (tL_starGiftUnique == null) {
            if (F0 == a98Var) {
                a98Var = this.n;
            }
            if (a98Var.J != null) {
                a98Var.c();
            }
            A0();
            finishFragment();
            I0();
            return;
        }
        if (F0 == a98Var) {
            a98Var = this.n;
        }
        a98Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
        e88 e88Var = new e88(this, b);
        long e = ygc.h(this.currentAccount).e();
        xj xjVar = tL_starGiftUnique2.resale_ton_only ? xj.b : xj.a;
        c3b.u(this.currentAccount, xjVar).E(tL_starGiftUnique2, e, null, true, new g88(this, xjVar, tL_starGiftUnique2, e, e88Var));
    }

    public final void C0() {
        this.E.a(getThemedColor(wtb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((hm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((hm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int f = ((double) pl.B(getThemedColor(wtb.d6))) > 0.72d ? mo2.f(0.085f, getThemedColor(wtb.a7), this.e.getColor()) : getThemedColor(wtb.a7);
        this.d.setBackgroundColor(f);
        z25 z25Var = this.G;
        if (z25Var.b != f) {
            z25Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((hm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final a98 F0() {
        js1 js1Var = this.J;
        return (js1Var == null || js1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void G0(xj xjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, e88 e88Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        tza tzaVar = new tza(xjVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        vza vzaVar = new vza(getParentActivity(), this.resourceProvider, tL_starGiftUnique, tzaVar, this.currentAccount, j, x07.m(tL_starGiftUnique.num, ',', sb), false, new h88(this, zArr, tL_starGiftUnique, j, e88Var, (byte) 0));
        vzaVar.h.setOnDismissListener(new pf(zArr, e88Var, (byte) 13));
        vzaVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, e88 e88Var, tza tzaVar, k11 k11Var) {
        zArr[0] = true;
        k11Var.d();
        c3b.u(this.currentAccount, tzaVar.a).f(tzaVar.b, tL_starGiftUnique, j, null, true, new ne7(k11Var, e88Var, (byte) 7));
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
        b98 b98Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                a98 a98Var = this.h;
                if (a98Var.h >= 0) {
                    c41.b0(this.I).M(b98.a(this.currentAccount, this.h.h), qf6.M0(z2 ? 2131752402 : 2131743394, null)).j();
                } else {
                    if (a98Var.s == null) {
                        return;
                    }
                    c41 b0 = c41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = b98.j;
                    if (!wtb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        b98Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        b98Var = new b98(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(b98Var, qf6.M0(z2 ? 2131752402 : 2131743394, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                a98 a98Var2 = this.n;
                if (a98Var2.h < 0) {
                    long j = a98Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        c41 b02 = c41.b0(eVar);
                        TLRPC.Document e = em.e(this.currentAccount, this.n.n);
                        String M0 = qf6.M0(z2 ? 2131752287 : 2131743376, null);
                        b02.getClass();
                        b31 b31Var = new b31(b02.X(), b02.c);
                        boolean C4 = u87.C4(e);
                        o79 o79Var = b31Var.a;
                        if (C4) {
                            uub.s(o79Var, wtb.yj, null, PorterDuff.Mode.SRC_IN);
                        }
                        b31Var.i(e, new String[0]);
                        o79Var.i();
                        b31Var.b.setText(M0);
                        b31Var.b.setTextSize(1, 14.0f);
                        b31Var.b.setSingleLine(false);
                        b31Var.b.setMaxLines(3);
                        b02.b(b31Var, 2750).j();
                    } else {
                        zt2.v(null, z2 ? 2131752285 : 2131743374, c41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    c41.b0(this.I).M(b98.c(this.currentAccount, this.n.h), qf6.M0(z2 ? 2131752288 : 2131743377, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void J0() {
        ura uraVar = this.O;
        if (uraVar != null) {
            uraVar.setTextColor(getThemedColor(wtb.A8));
        }
        this.h.g();
        this.n.g();
        j88 j88Var = this.e;
        if (j88Var != null) {
            j88Var.a = wtb.v0(wtb.a7, j88Var.b);
            j88Var.a();
            j88Var.invalidate();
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
                js1 js1Var = this.J;
                float a = yze.a(((js1Var == null ? 0.0f : js1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                ng4 ng4Var = this.N;
                int f = mo2.f(a, tabsViewBackgroundColor, getThemedColor(wtb.d6));
                int f2 = mo2.f(a, -1, getThemedColor(wtb.a7));
                int f3 = mo2.f(a, -1, getThemedColor(wtb.z6));
                int f4 = mo2.f(a, tabsViewBackgroundColor, getThemedColor(wtb.G6));
                ng4Var.a.setColor(f);
                ng4Var.b.setColor(f2);
                ng4Var.d = f3;
                ng4Var.e = f4;
                ng4Var.invalidate();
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
        b66 b66Var = new b66((byte) 6, context, this);
        this.d = b66Var;
        this.fragmentView = b66Var;
        this.h = new a98(this, context, 1);
        this.n = new a98(this, context, 0);
        j88 j88Var = new j88(this, context, this.resourceProvider);
        this.e = j88Var;
        j88Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, sye.e(-1, -2, 55));
        js1 js1Var = new js1((byte) 5, context, this);
        this.J = js1Var;
        js1Var.setAdapter(new eo2(this, (byte) 4));
        b66Var.addView(this.J, sye.e(-1, -1, es7.D1));
        b61 b61Var = new b61(getResourceProvider(), context, true);
        this.R = b61Var;
        b61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: f88
            public final /* synthetic */ h98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                h98 h98Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        h98Var.B0();
                        break;
                    case 1:
                        if (h98Var.onBackPressed(true)) {
                            h98Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        h98 h98Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) h98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        h98Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        h98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        h98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ii1 ii1Var = new ii1(h98Var2, h98Var2.getParentActivity(), canvas, (h98Var2.L.getMeasuredWidth() / 2.0f) + f, (h98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        h98Var2.Y = ii1Var;
                        ii1Var.setOnTouchListener(new e12((byte) 17));
                        h98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        h98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ji1(h98Var2, b5));
                        h98Var2.a0.addListener(new be5(h98Var2, (byte) 28));
                        h98Var2.a0.setDuration(400L);
                        h98Var2.a0.setInterpolator(gv3.e);
                        h98Var2.a0.start();
                        frameLayout2.addView(h98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        pl.e3(new v58(h98Var2, (byte) 4));
                        break;
                }
            }
        });
        this.P.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        this.P.addView(this.R, sye.c(-1.0f, -1));
        View view = this.P;
        hm0 c = this.F.c(view, null, false);
        c.q(h0e.j(this.resourceProvider));
        c.s(pl.M(28.0f));
        c.r(pl.M(5.0f));
        view.setBackground(c);
        d5f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, sye.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        pm0 pm0Var = new pm0(this.H.c(this.Q, null, false));
        pm0Var.b(pl.M(40.0f), true);
        pm0Var.H = es7.w3;
        this.Q.setBackground(pm0Var);
        a98 F0 = F0();
        b61 b61Var2 = this.R;
        if (b61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            em4 em4Var = F0.e;
            b61Var2.i((CharSequence) em4Var.b, false, true);
            this.R.g((SpannableStringBuilder) em4Var.c, false);
        }
        b66Var.addView(this.Q, sye.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        b66Var.addView(frameLayout3, sye.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            ura uraVar = new ura(context);
            this.O = uraVar;
            uraVar.l(qf6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            uub.W(this.O, wtb.A8, getResourceProvider());
            this.O.setTypeface(pl.o());
            this.M.addView(this.O, sye.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            ng4 ng4Var = new ng4(context);
            this.N = ng4Var;
            ng4Var.setTabs(qf6.M0(z ? 2131752394 : 2131743384, null), qf6.M0(z ? 2131752395 : 2131743385, null));
            this.N.r = new e88(this, b2);
            K0();
            this.M.addView(this.N, sye.e(-1, 40, 17));
        }
        j88 j88Var2 = this.e;
        if (j88Var2 != null) {
            j88Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                pl.m3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = wtb.u8;
        uub.R(imageView2, wtb.f0(getThemedColor(i), 1, -1), null, uub.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: f88
            public final /* synthetic */ h98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                h98 h98Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        h98Var.B0();
                        break;
                    case 1:
                        if (h98Var.onBackPressed(true)) {
                            h98Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        h98 h98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) h98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        h98Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        h98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        h98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ii1 ii1Var = new ii1(h98Var2, h98Var2.getParentActivity(), canvas, (h98Var2.L.getMeasuredWidth() / 2.0f) + f, (h98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        h98Var2.Y = ii1Var;
                        ii1Var.setOnTouchListener(new e12((byte) 17));
                        h98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        h98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ji1(h98Var2, b5));
                        h98Var2.a0.addListener(new be5(h98Var2, (byte) 28));
                        h98Var2.a0.setDuration(400L);
                        h98Var2.a0.setInterpolator(gv3.e);
                        h98Var2.a0.start();
                        frameLayout22.addView(h98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        pl.e3(new v58(h98Var2, (byte) 4));
                        break;
                }
            }
        });
        d5f.a(this.K);
        this.M.addView(this.K, sye.e(54, 54, 19));
        l79 l79Var = new l79(R.raw.sun_outline, pl.M(28.0f), pl.M(28.0f), true, null);
        this.U = l79Var;
        l79Var.h = true;
        if (this.T) {
            l79Var.I(35);
            this.U.L(36);
        } else {
            l79Var.L(0);
            this.U.I(0);
        }
        this.U.a0 = true;
        int w0 = wtb.w0(null, wtb.J9, false);
        this.U.M(w0, "Sunny");
        this.U.M(w0, "Path 6");
        this.U.M(w0, "Path");
        this.U.M(w0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        uub.R(this.L, wtb.f0(getThemedColor(i), 1, -1), null, uub.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: f88
            public final /* synthetic */ h98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                h98 h98Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        h98Var.B0();
                        break;
                    case 1:
                        if (h98Var.onBackPressed(true)) {
                            h98Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        h98 h98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) h98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        h98Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        h98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        h98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pl.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ii1 ii1Var = new ii1(h98Var2, h98Var2.getParentActivity(), canvas, (h98Var2.L.getMeasuredWidth() / 2.0f) + f, (h98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        h98Var2.Y = ii1Var;
                        ii1Var.setOnTouchListener(new e12((byte) 17));
                        h98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        h98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ji1(h98Var2, b5));
                        h98Var2.a0.addListener(new be5(h98Var2, (byte) 28));
                        h98Var2.a0.setDuration(400L);
                        h98Var2.a0.setInterpolator(gv3.e);
                        h98Var2.a0.start();
                        frameLayout22.addView(h98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        pl.e3(new v58(h98Var2, (byte) 4));
                        break;
                }
            }
        });
        this.M.addView(this.L, sye.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        j88 j88Var3 = this.e;
        j88Var3.getClass();
        j88Var3.a = wtb.v0(wtb.a7, j88Var3.b);
        j88Var3.a();
        j88Var3.invalidate();
        C0();
        D0();
        View view2 = this.fragmentView;
        i88 i88Var = new i88(this, b2);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(view2, i88Var);
        return this.d;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == es7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == es7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == es7.G3) {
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
    public final mv3 getEdgeToEdgeSupportMode() {
        return mv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return u5f.a(new s10(this, (byte) 12), wtb.d6, wtb.G6, wtb.z6, wtb.i6, wtb.a7, wtb.B6, wtb.p7, wtb.f6, wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        j88 j88Var = this.e;
        return j88Var == null ? super.isLightStatusBar() : mo2.h(j88Var.getColor()) > 0.699999988079071d;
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
            String M0 = qf6.M0(z2 ? 2131752392 : 2131743383, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(z2 ? 2131752391 : 2131743382, null);
            alertDialog$Builder.g(qf6.M0(2131751326, null), new i88(this, (byte) 1));
            alertDialog$Builder.j(qf6.M0(2131754201, null), new i88(this, (byte) 2));
            showDialog(qdVar);
            uub.X((TextView) qdVar.c(-2), wtb.q7, getResourceProvider());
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
        getNotificationCenter().b(this, es7.i5);
        getNotificationCenter().b(this, es7.H3);
        getNotificationCenter().b(this, es7.G3);
        setBulletinDelegate(new oz((byte) 10));
        iw6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = dq1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = l.getString("replyicons", null);
        long j = l.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.O1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    ve4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new gt6(mediaDataController, l, (byte) 2));
                    if (ah7.s1(this.currentAccount).H3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new gt6(mediaDataController, l, (byte) 2));
        } else {
            boolean z = e21.a;
        }
        if (ah7.s1(this.currentAccount).H3 == null) {
            boolean z2 = e21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.i5);
        getNotificationCenter().n(this, es7.H3);
        getNotificationCenter().n(this, es7.G3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            J0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(stb stbVar) {
        this.s = stbVar;
    }
}
