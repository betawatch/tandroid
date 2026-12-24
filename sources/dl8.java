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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getDefaultBackgroundEmojis;
import org.telegram.tlgen.TLMethod_account_updateColor;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dl8 extends e implements f38 {
    public final hb5 H;
    public final ko0 I;
    public final hb5 J;
    public final ko0 K;
    public e L;
    public gu1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public nm4 Q;
    public p5b R;
    public FrameLayout S;
    public FrameLayout T;
    public f81 U;
    public wk8 V;
    public boolean W;
    public vj9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final pgb b;
    public kk1 b0;
    public final pgb c;
    public float c0;
    public if6 d;
    public ValueAnimator d0;
    public gk8 e;
    public boolean e0;
    public final int f;
    public b36 f0;
    public final hq9 g0;
    public wk8 h;
    public final hq9 h0;
    public wk8 n;
    public boolean r;
    public h8c s;
    public final SparseIntArray w;
    public final fh7 x;
    public final fh7 y;

    public dl8() {
        super(null);
        this.f = cn.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = l8c.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = b36.e;
        hq9 hq9Var = new hq9(0, false);
        this.g0 = hq9Var;
        hq9 hq9Var2 = new hq9(0, false);
        this.h0 = hq9Var2;
        hb5 hb5Var = new hb5();
        this.H = hb5Var;
        ko0 ko0Var = new ko0(hb5Var, hb5Var, hb5Var);
        this.I = ko0Var;
        hb5 hb5Var2 = new hb5();
        this.J = hb5Var2;
        ko0 ko0Var2 = new ko0(hb5Var2, hb5Var2, hb5Var2);
        this.K = ko0Var2;
        ko0Var.g = hq9Var;
        ko0Var.f = hq9Var2;
        ko0Var2.g = hq9Var;
        ko0Var2.f = hq9Var2;
        this.a = false;
        ygb.v(this.currentAccount, false).U();
        pgb pgbVar = new pgb(this.currentAccount, 0L, false);
        this.b = pgbVar;
        pgbVar.g(8, false);
        pgbVar.a();
        pgb pgbVar2 = new pgb(this.currentAccount, 0L, false);
        this.c = pgbVar2;
        pgbVar2.g(8, false);
        pgbVar2.f = true;
        pgbVar2.a();
        this.resourceProvider = new af(this, (byte) 3);
        this.x = new fh7(0, false, false, this.resourceProvider);
        this.y = new fh7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        return l8c.a(0.5f, (cn.B(i) > 0.2f ? 1 : (cn.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public static boolean M0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r6 != (r10 instanceof org.telegram.tgnet.TLRPC.TL_peerColorCollectible ? r10.collectible_id : 0)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x010c, code lost:
    
        if (r6 != (r10 instanceof org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible ? ((org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible) r10).collectible_id : 0)) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [org.telegram.tgnet.TLRPC$TL_emojiStatusEmpty] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17, types: [org.telegram.tgnet.TLRPC$TL_inputEmojiStatusCollectible] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0() {
        TLRPC.PeerColor peerColor;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        if (this.a0) {
            return;
        }
        byte b = 2;
        if (this.a) {
            finishFragment();
        } else {
            if (!getUserConfig().p()) {
                return;
            }
            TLRPC.User f = getUserConfig().f();
            ArrayList arrayList = new ArrayList();
            if (f.color == null) {
                TLRPC.TL_peerColor tL_peerColor = new TLRPC.TL_peerColor();
                f.color = tL_peerColor;
                tL_peerColor.flags |= 1;
                tL_peerColor.color = (int) (f.id % 7);
            }
            if (this.h.h == uwc.f(f) && this.h.n == uwc.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.Y = true;
            TLMethod_account_updateColor tLMethod_account_updateColor = new TLMethod_account_updateColor();
            f.flags2 |= 256;
            f.color.flags |= 1;
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.h.s;
            int i = tLMethod_account_updateColor.flags | 4;
            if (tL_peerColorCollectible2 != null) {
                tLMethod_account_updateColor.flags = i;
                TLRPC.TL_inputPeerColorCollectible tL_inputPeerColorCollectible = new TLRPC.TL_inputPeerColorCollectible();
                tLMethod_account_updateColor.color = tL_inputPeerColorCollectible;
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = this.h.s;
                tL_inputPeerColorCollectible.collectible_id = tL_peerColorCollectible3.collectible_id;
                f.color = tL_peerColorCollectible3;
            } else {
                tLMethod_account_updateColor.flags = i;
                TLRPC.TL_peerColor tL_peerColor2 = new TLRPC.TL_peerColor();
                tLMethod_account_updateColor.color = tL_peerColor2;
                tL_peerColor2.flags |= 1;
                wk8 wk8Var = this.h;
                int i2 = wk8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = wk8Var.n;
                if (j2 != 0) {
                    tLMethod_account_updateColor.flags |= 1;
                    peerColor3.flags = i3 | 3;
                    tL_peerColor2.flags |= 2;
                    peerColor3.background_emoji_id = j2;
                    tL_peerColor2.background_emoji_id = j2;
                } else {
                    peerColor3.flags = i4 & (-3);
                    peerColor3.background_emoji_id = 0L;
                }
            }
            arrayList.add(tLMethod_account_updateColor);
            if (this.n.h == uwc.n(f) && this.n.n == uwc.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.Z = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            TLMethod_account_updateColor tLMethod_account_updateColor2 = new TLMethod_account_updateColor();
            tLMethod_account_updateColor2.for_profile = true;
            f.flags2 |= 512;
            wk8 wk8Var2 = this.n;
            if (wk8Var2.h < 0) {
                peerColor = f.profile_color;
                peerColor.flags &= -2;
            } else {
                TLRPC.PeerColor peerColor4 = tLMethod_account_updateColor2.color;
                if (peerColor4 == null) {
                    tLMethod_account_updateColor2.flags |= 4;
                    peerColor4 = new TLRPC.TL_peerColor();
                    tLMethod_account_updateColor2.color = peerColor4;
                }
                peerColor4.flags |= 1;
                wk8 wk8Var3 = this.n;
                int i5 = wk8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                wk8Var2 = wk8Var3;
            }
            if (wk8Var2.n != 0) {
                int i6 = tLMethod_account_updateColor2.flags;
                tLMethod_account_updateColor2.flags = i6 | 1;
                peerColor.flags |= 2;
                TLRPC.PeerColor peerColor6 = tLMethod_account_updateColor2.color;
                if (peerColor6 == null) {
                    tLMethod_account_updateColor2.flags = i6 | 5;
                    peerColor6 = new TLRPC.TL_peerColor();
                    tLMethod_account_updateColor2.color = peerColor6;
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
            arrayList.add(tLMethod_account_updateColor2);
            if (!M0(f.emoji_status, this.n.r) && (this.n.r != null || km3.A(f.emoji_status))) {
                ?? tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.n.r;
                if (tL_emojiStatusCollectible2 != null) {
                    long j5 = tL_emojiStatusCollectible2.collectible_id;
                    for (int i7 = 0; i7 < this.n.p0.size(); i7++) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.n.p0.get(i7);
                        if (tL_starGiftUnique2.id == j5) {
                            tL_starGiftUnique = tL_starGiftUnique2;
                            break;
                        }
                    }
                }
                tL_starGiftUnique = null;
                if (tL_starGiftUnique != null) {
                    tL_emojiStatusEmpty = new TLRPC.TL_inputEmojiStatusCollectible();
                    tL_emojiStatusEmpty.collectible_id = tL_starGiftUnique.id;
                }
                TLRPC.EmojiStatus emojiStatus2 = tL_emojiStatusEmpty;
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                getMessagesController().z5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new bj8(this, arrayList2, b));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                pq7 messagesController = getMessagesController();
                messagesController.D4++;
                messagesController.E4++;
                getConnectionsManager().sendRequest((TLMethod_account_updateColor) obj, new zk7(messagesController, (byte) 27));
            }
            getMessagesController().n4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            Q0();
        }
        this.a0 = true;
        j38 notificationCenter = getNotificationCenter();
        int i9 = pq7.A5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }

    public final void J0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new z19((e) this, 23, true));
            return;
        }
        wk8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        wk8 wk8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (N0 == wk8Var) {
                wk8Var = this.n;
            }
            if (wk8Var.M != null) {
                wk8Var.c();
            }
            I0();
            finishFragment();
            Q0();
            return;
        }
        if (N0 == wk8Var) {
            wk8Var = this.n;
        }
        wk8Var.c();
        this.r = true;
        this.U.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
        bk8 bk8Var = new bk8(this, b);
        long e = hwc.h(this.currentAccount).e();
        kl klVar = tL_starGiftUnique2.resale_ton_only ? kl.b : kl.a;
        ygb.u(this.currentAccount, klVar).E(tL_starGiftUnique2, e, null, true, new dk8(this, klVar, tL_starGiftUnique2, e, bk8Var));
    }

    public final void K0() {
        this.H.a(getThemedColor(l8c.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((io0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((io0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int f = ((double) cn.B(getThemedColor(l8c.X5))) > 0.72d ? or2.f(0.085f, getThemedColor(l8c.U6), this.e.getColor()) : getThemedColor(l8c.U6);
        this.d.setBackgroundColor(f);
        hb5 hb5Var = this.J;
        if (hb5Var.b != f) {
            hb5Var.a(f);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((io0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final wk8 N0() {
        gu1 gu1Var = this.M;
        return (gu1Var == null || gu1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void O0(kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, bk8 bk8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        pdb pdbVar = new pdb(klVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        rdb rdbVar = new rdb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, pdbVar, this.currentAccount, j, yz6.k(tL_starGiftUnique.num, ',', sb), false, new ek8(this, zArr, tL_starGiftUnique, j, bk8Var, (byte) 0));
        rdbVar.h.setOnDismissListener(new ch(zArr, bk8Var, (byte) 13));
        rdbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, bk8 bk8Var, pdb pdbVar, l31 l31Var) {
        zArr[0] = true;
        l31Var.d();
        ygb.u(this.currentAccount, pdbVar.a).f(pdbVar.b, tL_starGiftUnique, j, null, true, new nn7(l31Var, bk8Var, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((r18.M.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.h) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        if ((r18.M.getCurrentPosition() == 0 ? r18.n : r18.h) == r18.n) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0() {
        ArrayList<Integer> arrayList;
        xk8 xk8Var;
        if (this.L != null) {
            boolean z = this.Y;
            boolean z2 = this.a;
            if (z) {
                if (this.Z) {
                }
                wk8 wk8Var = this.h;
                if (wk8Var.h >= 0) {
                    d61.b0(this.L).M(xk8.a(this.currentAccount, this.h.h), xo6.M0(z2 ? 2131752369 : 2131743202, null)).j();
                } else {
                    if (wk8Var.s == null) {
                        return;
                    }
                    d61 b0 = d61.b0(this.L);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = xk8.j;
                    if (!l8c.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        xk8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        xk8Var = new xk8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(xk8Var, xo6.M0(z2 ? 2131752369 : 2131743202, null)).j();
                }
                this.L = null;
            }
            if (this.Z) {
                if (this.Y) {
                }
                wk8 wk8Var2 = this.n;
                if (wk8Var2.h < 0) {
                    long j = wk8Var2.n;
                    e eVar = this.L;
                    if (j != 0) {
                        d61 b02 = d61.b0(eVar);
                        TLRPC.Document e = rn.e(this.currentAccount, this.n.n);
                        String M0 = xo6.M0(z2 ? 2131752254 : 2131743184, null);
                        b02.getClass();
                        d51 d51Var = new d51(b02.X(), b02.c);
                        boolean N4 = fi7.N4(e);
                        yj9 yj9Var = d51Var.a;
                        if (N4) {
                            n9c.s(yj9Var, l8c.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        d51Var.i(e, new String[0]);
                        yj9Var.i();
                        d51Var.b.setText(M0);
                        d51Var.b.setTextSize(1, 14.0f);
                        d51Var.b.setSingleLine(false);
                        d51Var.b.setMaxLines(3);
                        b02.b(d51Var, 2750).j();
                    } else {
                        ax2.v(null, z2 ? 2131752252 : 2131743182, d61.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    d61.b0(this.L).M(xk8.c(this.currentAccount, this.n.h), xo6.M0(z2 ? 2131752255 : 2131743185, null)).j();
                }
            }
            this.L = null;
        }
    }

    public final void R0() {
        p5b p5bVar = this.R;
        if (p5bVar != null) {
            p5bVar.setTextColor(getThemedColor(l8c.u8));
        }
        this.h.g();
        this.n.g();
        gk8 gk8Var = this.e;
        if (gk8Var != null) {
            gk8Var.a = l8c.u0(l8c.U6, gk8Var.b);
            gk8Var.a();
            gk8Var.invalidate();
        }
        S0();
        K0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void S0() {
        if (this.e != null) {
            L0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.Q != null) {
                gu1 gu1Var = this.M;
                float a = qhf.a(((gu1Var == null ? 0.0f : gu1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                nm4 nm4Var = this.Q;
                int f = or2.f(a, tabsViewBackgroundColor, getThemedColor(l8c.X5));
                int f2 = or2.f(a, -1, getThemedColor(l8c.U6));
                int f3 = or2.f(a, -1, getThemedColor(l8c.t6));
                int f4 = or2.f(a, tabsViewBackgroundColor, getThemedColor(l8c.A6));
                nm4Var.a.setColor(f);
                nm4Var.b.setColor(f2);
                nm4Var.d = f3;
                nm4Var.e = f4;
                nm4Var.invalidate();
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
        if6 if6Var = new if6((byte) 6, context, this);
        this.d = if6Var;
        this.fragmentView = if6Var;
        this.h = new wk8(this, context, 1);
        this.n = new wk8(this, context, 0);
        gk8 gk8Var = new gk8(this, context, this.resourceProvider);
        this.e = gk8Var;
        gk8Var.I = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, mgf.e(-1, -2, 55));
        gu1 gu1Var = new gu1((byte) 5, context, this);
        this.M = gu1Var;
        gu1Var.setAdapter(new fr2(this, (byte) 4));
        if6Var.addView(this.M, mgf.e(-1, -1, j38.D1));
        f81 f81Var = new f81(getResourceProvider(), context, true);
        this.U = f81Var;
        f81Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ck8
            public final /* synthetic */ dl8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                dl8 dl8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        dl8Var.J0();
                        break;
                    case 1:
                        if (dl8Var.onBackPressed(true)) {
                            dl8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        dl8 dl8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) dl8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        dl8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        dl8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        dl8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        kk1 kk1Var = new kk1(dl8Var2, dl8Var2.getParentActivity(), canvas, (dl8Var2.O.getMeasuredWidth() / 2.0f) + f, (dl8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        dl8Var2.b0 = kk1Var;
                        kk1Var.setOnTouchListener(new x72((byte) 13));
                        dl8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        dl8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new lk1(dl8Var2, b5));
                        dl8Var2.d0.addListener(new o58(dl8Var2, (byte) 7));
                        dl8Var2.d0.setDuration(400L);
                        dl8Var2.d0.setInterpolator(zz3.e);
                        dl8Var2.d0.start();
                        frameLayout2.addView(dl8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new x28(dl8Var2, (byte) 21));
                        break;
                }
            }
        });
        this.S.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.S.addView(this.U, mgf.c(-1.0f, -1));
        View view = this.S;
        io0 c = this.I.c(view, null, false);
        c.q(fie.j(this.resourceProvider));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        view.setBackground(c);
        anf.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.addView(this.S, mgf.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ro0 ro0Var = new ro0(this.K.c(this.T, null, false));
        ro0Var.b(cn.M(40.0f), true);
        ro0Var.K = j38.w3;
        this.T.setBackground(ro0Var);
        wk8 N0 = N0();
        f81 f81Var2 = this.U;
        if (f81Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            aj4 aj4Var = N0.e;
            f81Var2.i((CharSequence) aj4Var.b, false, true);
            this.U.g((SpannableStringBuilder) aj4Var.c, false);
        }
        if6Var.addView(this.T, mgf.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.P = frameLayout3;
        if6Var.addView(frameLayout3, mgf.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            p5b p5bVar = new p5b(context);
            this.R = p5bVar;
            p5bVar.l(xo6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            n9c.W(this.R, l8c.u8, getResourceProvider());
            this.R.setTypeface(cn.o());
            this.P.addView(this.R, mgf.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            nm4 nm4Var = new nm4(context);
            this.Q = nm4Var;
            nm4Var.setTabs(xo6.M0(z ? 2131752361 : 2131743192, null), xo6.M0(z ? 2131752362 : 2131743193, null));
            this.Q.r = new bk8(this, b2);
            S0();
            this.P.addView(this.Q, mgf.e(-1, 40, 17));
        }
        gk8 gk8Var2 = this.e;
        if (gk8Var2 != null) {
            gk8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                cn.o3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i = l8c.o8;
        n9c.R(imageView2, l8c.d0(getThemedColor(i), 1, -1), null, n9c.M(i), getResourceProvider());
        this.N.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: ck8
            public final /* synthetic */ dl8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                dl8 dl8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        dl8Var.J0();
                        break;
                    case 1:
                        if (dl8Var.onBackPressed(true)) {
                            dl8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        dl8 dl8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) dl8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        dl8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        dl8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        dl8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        kk1 kk1Var = new kk1(dl8Var2, dl8Var2.getParentActivity(), canvas, (dl8Var2.O.getMeasuredWidth() / 2.0f) + f, (dl8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        dl8Var2.b0 = kk1Var;
                        kk1Var.setOnTouchListener(new x72((byte) 13));
                        dl8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        dl8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new lk1(dl8Var2, b5));
                        dl8Var2.d0.addListener(new o58(dl8Var2, (byte) 7));
                        dl8Var2.d0.setDuration(400L);
                        dl8Var2.d0.setInterpolator(zz3.e);
                        dl8Var2.d0.start();
                        frameLayout22.addView(dl8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new x28(dl8Var2, (byte) 21));
                        break;
                }
            }
        });
        anf.a(this.N);
        this.P.addView(this.N, mgf.e(54, 54, 19));
        vj9 vj9Var = new vj9(R.raw.sun_outline, cn.M(28.0f), cn.M(28.0f), true, null);
        this.X = vj9Var;
        vj9Var.h = true;
        if (this.W) {
            vj9Var.I(35);
            this.X.L(36);
        } else {
            vj9Var.L(0);
            this.X.I(0);
        }
        this.X.d0 = true;
        int v0 = l8c.v0(null, l8c.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        n9c.R(this.O, l8c.d0(getThemedColor(i), 1, -1), null, n9c.M(i), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ck8
            public final /* synthetic */ dl8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                dl8 dl8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        dl8Var.J0();
                        break;
                    case 1:
                        if (dl8Var.onBackPressed(true)) {
                            dl8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        dl8 dl8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) dl8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        dl8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        dl8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        dl8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        kk1 kk1Var = new kk1(dl8Var2, dl8Var2.getParentActivity(), canvas, (dl8Var2.O.getMeasuredWidth() / 2.0f) + f, (dl8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        dl8Var2.b0 = kk1Var;
                        kk1Var.setOnTouchListener(new x72((byte) 13));
                        dl8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        dl8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new lk1(dl8Var2, b5));
                        dl8Var2.d0.addListener(new o58(dl8Var2, (byte) 7));
                        dl8Var2.d0.setDuration(400L);
                        dl8Var2.d0.setInterpolator(zz3.e);
                        dl8Var2.d0.start();
                        frameLayout22.addView(dl8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new x28(dl8Var2, (byte) 21));
                        break;
                }
            }
        });
        this.P.addView(this.O, mgf.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        gk8 gk8Var3 = this.e;
        gk8Var3.getClass();
        gk8Var3.a = l8c.u0(l8c.U6, gk8Var3.b);
        gk8Var3.a();
        gk8Var3.invalidate();
        K0();
        L0();
        View view2 = this.fragmentView;
        fk8 fk8Var = new fk8(this, b2);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(view2, fk8Var);
        return this.d;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == j38.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == j38.M3) {
                this.h.d();
                this.n.d();
            } else if (i == j38.L3) {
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
    public final f04 getEdgeToEdgeSupportMode() {
        return f04.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return qnf.a(new m30(this, (byte) 12), l8c.X5, l8c.A6, l8c.t6, l8c.c6, l8c.U6, l8c.v6, l8c.j7, l8c.Z5, l8c.a6, l8c.I6, l8c.J6, l8c.K6, l8c.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        gk8 gk8Var = this.e;
        return gk8Var == null ? super.isLightStatusBar() : or2.h(gk8Var.getColor()) > 0.699999988079071d;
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
            String M0 = xo6.M0(z2 ? 2131752359 : 2131743191, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(z2 ? 2131752358 : 2131743190, null);
            alertDialog$Builder.g(xo6.M0(2131751292, null), new fk8(this, (byte) 1));
            alertDialog$Builder.j(xo6.M0(2131754169, null), new fk8(this, (byte) 2));
            showDialog(efVar);
            n9c.X((TextView) efVar.d(-2), l8c.k7, getResourceProvider());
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
        getNotificationCenter().b(this, j38.o5);
        getNotificationCenter().b(this, j38.M3);
        getNotificationCenter().b(this, j38.L3);
        setBulletinDelegate(new f10((byte) 9));
        x57 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = ds1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = l.getString("replyicons", null);
        long j = l.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.R1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    tk4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TLMethod_account_getDefaultBackgroundEmojis tLMethod_account_getDefaultBackgroundEmojis = new TLMethod_account_getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(tLMethod_account_getDefaultBackgroundEmojis, new v27(mediaDataController, l, (byte) 2));
                    if (pq7.v1(this.currentAccount).K3 == null) {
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
            TLMethod_account_getDefaultBackgroundEmojis tLMethod_account_getDefaultBackgroundEmojis2 = new TLMethod_account_getDefaultBackgroundEmojis();
            if (tL_emojiList2 != null) {
                tLMethod_account_getDefaultBackgroundEmojis2.hash = tL_emojiList2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(tLMethod_account_getDefaultBackgroundEmojis2, new v27(mediaDataController, l, (byte) 2));
        } else {
            boolean z = g41.a;
        }
        if (pq7.v1(this.currentAccount).K3 == null) {
            boolean z2 = g41.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.o5);
        getNotificationCenter().n(this, j38.M3);
        getNotificationCenter().n(this, j38.L3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            R0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(h8c h8cVar) {
        this.s = h8cVar;
    }
}
