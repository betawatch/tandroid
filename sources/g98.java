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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g98 extends e implements zr7 {
    public final x25 E;
    public final im0 F;
    public final x25 G;
    public final im0 H;
    public e I;
    public is1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public mg4 N;
    public tra O;
    public FrameLayout P;
    public FrameLayout Q;
    public a61 R;
    public z88 S;
    public boolean T;
    public k79 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public hi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final s2b b;
    public boolean b0;
    public final s2b c;
    public eu5 c0;
    public z56 d;
    public final ae9 d0;
    public i88 e;
    public final ae9 e0;
    public final int f;
    public z88 h;
    public z88 n;
    public boolean r;
    public rtb s;
    public final SparseIntArray w;
    public final r77 x;
    public final r77 y;

    public g98() {
        super(null);
        this.f = ol.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = wtb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = eu5.e;
        ae9 ae9Var = new ae9(0, false);
        this.d0 = ae9Var;
        ae9 ae9Var2 = new ae9(0, false);
        this.e0 = ae9Var2;
        x25 x25Var = new x25();
        this.E = x25Var;
        im0 im0Var = new im0(x25Var, x25Var, x25Var);
        this.F = im0Var;
        x25 x25Var2 = new x25();
        this.G = x25Var2;
        im0 im0Var2 = new im0(x25Var2, x25Var2, x25Var2);
        this.H = im0Var2;
        im0Var.g = ae9Var;
        im0Var.f = ae9Var2;
        im0Var2.g = ae9Var;
        im0Var2.f = ae9Var2;
        this.a = false;
        b3b.v(this.currentAccount, false).U();
        s2b s2bVar = new s2b(this.currentAccount, 0L, false);
        this.b = s2bVar;
        s2bVar.g(8, false);
        s2bVar.a();
        s2b s2bVar2 = new s2b(this.currentAccount, 0L, false);
        this.c = s2bVar2;
        s2bVar2.g(8, false);
        s2bVar2.f = true;
        s2bVar2.a();
        this.resourceProvider = new nd(this, (byte) 3);
        this.x = new r77(0, false, false, this.resourceProvider);
        this.y = new r77(0, false, true, this.resourceProvider);
    }

    public static boolean E0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    public static int z0(int i) {
        return wtb.a(0.5f, (ol.B(i) > 0.2f ? 1 : (ol.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
    /* JADX WARN: Type inference failed for: r6v34, types: [yg7] */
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
            if (this.h.h == lhc.f(f) && this.h.n == lhc.g(f)) {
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
                z88 z88Var = this.h;
                int i2 = z88Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = z88Var.n;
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
            if (this.n.h == lhc.n(f) && this.n.n == lhc.m(f)) {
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
            z88 z88Var2 = this.n;
            if (z88Var2.h < 0) {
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
                z88 z88Var3 = this.n;
                int i5 = z88Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                z88Var2 = z88Var3;
            }
            if (z88Var2.n != 0) {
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
            if (!E0(f.emoji_status, this.n.r) && (this.n.r != null || uh3.A(f.emoji_status))) {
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
                getMessagesController().t5(0L, tL_emojiStatusEmpty, tL_starGiftUnique);
            }
            getMessagesController().h4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            I0();
        }
        this.X = true;
        ds7 notificationCenter = getNotificationCenter();
        int i8 = yg7.s5;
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
            showDialog(new cq8((e) this, 23, true));
            return;
        }
        z88 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        z88 z88Var = this.h;
        if (tL_starGiftUnique == null) {
            if (F0 == z88Var) {
                z88Var = this.n;
            }
            if (z88Var.J != null) {
                z88Var.c();
            }
            A0();
            finishFragment();
            I0();
            return;
        }
        if (F0 == z88Var) {
            z88Var = this.n;
        }
        z88Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
        d88 d88Var = new d88(this, b);
        long e = xgc.h(this.currentAccount).e();
        wj wjVar = tL_starGiftUnique2.resale_ton_only ? wj.b : wj.a;
        b3b.u(this.currentAccount, wjVar).E(tL_starGiftUnique2, e, null, true, new f88(this, wjVar, tL_starGiftUnique2, e, d88Var));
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
        ((gm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((gm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int f = ((double) ol.B(getThemedColor(wtb.d6))) > 0.72d ? lo2.f(0.085f, getThemedColor(wtb.a7), this.e.getColor()) : getThemedColor(wtb.a7);
        this.d.setBackgroundColor(f);
        x25 x25Var = this.G;
        if (x25Var.b != f) {
            x25Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((gm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final z88 F0() {
        is1 is1Var = this.J;
        return (is1Var == null || is1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void G0(wj wjVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, d88 d88Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        sza szaVar = new sza(wjVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        uza uzaVar = new uza(getParentActivity(), this.resourceProvider, tL_starGiftUnique, szaVar, this.currentAccount, j, my6.m(tL_starGiftUnique.num, ',', sb), false, new g88(this, zArr, tL_starGiftUnique, j, d88Var, (byte) 0));
        uzaVar.h.setOnDismissListener(new of(zArr, d88Var, (byte) 13));
        uzaVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, d88 d88Var, sza szaVar, j11 j11Var) {
        zArr[0] = true;
        j11Var.d();
        b3b.u(this.currentAccount, szaVar.a).f(szaVar.b, tL_starGiftUnique, j, null, true, new le7(j11Var, d88Var, (byte) 7));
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
        a98 a98Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                z88 z88Var = this.h;
                if (z88Var.h >= 0) {
                    b41.b0(this.I).M(a98.a(this.currentAccount, this.h.h), of6.M0(z2 ? 2131752402 : 2131743397, null)).j();
                } else {
                    if (z88Var.s == null) {
                        return;
                    }
                    b41 b0 = b41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = a98.j;
                    if (!wtb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        a98Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        a98Var = new a98(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(a98Var, of6.M0(z2 ? 2131752402 : 2131743397, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                z88 z88Var2 = this.n;
                if (z88Var2.h < 0) {
                    long j = z88Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        b41 b02 = b41.b0(eVar);
                        TLRPC.Document e = dm.e(this.currentAccount, this.n.n);
                        String M0 = of6.M0(z2 ? 2131752287 : 2131743379, null);
                        b02.getClass();
                        a31 a31Var = new a31(b02.X(), b02.c);
                        boolean B4 = s87.B4(e);
                        n79 n79Var = a31Var.a;
                        if (B4) {
                            uub.s(n79Var, wtb.yj, null, PorterDuff.Mode.SRC_IN);
                        }
                        a31Var.i(e, new String[0]);
                        n79Var.i();
                        a31Var.b.setText(M0);
                        a31Var.b.setTextSize(1, 14.0f);
                        a31Var.b.setSingleLine(false);
                        a31Var.b.setMaxLines(3);
                        b02.b(a31Var, 2750).j();
                    } else {
                        wt2.v(null, z2 ? 2131752285 : 2131743377, b41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    b41.b0(this.I).M(a98.c(this.currentAccount, this.n.h), of6.M0(z2 ? 2131752288 : 2131743380, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void J0() {
        tra traVar = this.O;
        if (traVar != null) {
            traVar.setTextColor(getThemedColor(wtb.A8));
        }
        this.h.g();
        this.n.g();
        i88 i88Var = this.e;
        if (i88Var != null) {
            i88Var.a = wtb.v0(wtb.a7, i88Var.b);
            i88Var.a();
            i88Var.invalidate();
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
                float a = yze.a(((is1Var == null ? 0.0f : is1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                mg4 mg4Var = this.N;
                int f = lo2.f(a, tabsViewBackgroundColor, getThemedColor(wtb.d6));
                int f2 = lo2.f(a, -1, getThemedColor(wtb.a7));
                int f3 = lo2.f(a, -1, getThemedColor(wtb.z6));
                int f4 = lo2.f(a, tabsViewBackgroundColor, getThemedColor(wtb.G6));
                mg4Var.a.setColor(f);
                mg4Var.b.setColor(f2);
                mg4Var.d = f3;
                mg4Var.e = f4;
                mg4Var.invalidate();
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
        z56 z56Var = new z56((byte) 6, context, this);
        this.d = z56Var;
        this.fragmentView = z56Var;
        this.h = new z88(this, context, 1);
        this.n = new z88(this, context, 0);
        i88 i88Var = new i88(this, context, this.resourceProvider);
        this.e = i88Var;
        i88Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, sye.e(-1, -2, 55));
        is1 is1Var = new is1((byte) 5, context, this);
        this.J = is1Var;
        is1Var.setAdapter(new do2(this, (byte) 4));
        z56Var.addView(this.J, sye.e(-1, -1, ds7.D1));
        a61 a61Var = new a61(getResourceProvider(), context, true);
        this.R = a61Var;
        a61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: e88
            public final /* synthetic */ g98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                g98 g98Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        g98Var.B0();
                        break;
                    case 1:
                        if (g98Var.onBackPressed(true)) {
                            g98Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        g98 g98Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) g98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g98Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        g98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(g98Var2, g98Var2.getParentActivity(), canvas, (g98Var2.L.getMeasuredWidth() / 2.0f) + f, (g98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        g98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(g98Var2, b5));
                        g98Var2.a0.addListener(new zd5(g98Var2, (byte) 28));
                        g98Var2.a0.setDuration(400L);
                        g98Var2.a0.setInterpolator(fv3.e);
                        g98Var2.a0.start();
                        frameLayout2.addView(g98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new u58(g98Var2, (byte) 4));
                        break;
                }
            }
        });
        this.P.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        this.P.addView(this.R, sye.c(-1.0f, -1));
        View view = this.P;
        gm0 c = this.F.c(view, null, false);
        c.q(h0e.j(this.resourceProvider));
        c.s(ol.M(28.0f));
        c.r(ol.M(5.0f));
        view.setBackground(c);
        d5f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, sye.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        om0 om0Var = new om0(this.H.c(this.Q, null, false));
        om0Var.b(ol.M(40.0f), true);
        om0Var.H = ds7.w3;
        this.Q.setBackground(om0Var);
        z88 F0 = F0();
        a61 a61Var2 = this.R;
        if (a61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            dm4 dm4Var = F0.e;
            a61Var2.i((CharSequence) dm4Var.b, false, true);
            this.R.g((SpannableStringBuilder) dm4Var.c, false);
        }
        z56Var.addView(this.Q, sye.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        z56Var.addView(frameLayout3, sye.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            tra traVar = new tra(context);
            this.O = traVar;
            traVar.l(of6.M0(2131752393, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            uub.W(this.O, wtb.A8, getResourceProvider());
            this.O.setTypeface(ol.o());
            this.M.addView(this.O, sye.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            mg4 mg4Var = new mg4(context);
            this.N = mg4Var;
            mg4Var.setTabs(of6.M0(z ? 2131752394 : 2131743387, null), of6.M0(z ? 2131752395 : 2131743388, null));
            this.N.r = new d88(this, b2);
            K0();
            this.M.addView(this.N, sye.e(-1, 40, 17));
        }
        i88 i88Var2 = this.e;
        if (i88Var2 != null) {
            i88Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                ol.l3(getParentActivity(), isLightStatusBar());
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
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: e88
            public final /* synthetic */ g98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                g98 g98Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        g98Var.B0();
                        break;
                    case 1:
                        if (g98Var.onBackPressed(true)) {
                            g98Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        g98 g98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) g98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g98Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        g98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(g98Var2, g98Var2.getParentActivity(), canvas, (g98Var2.L.getMeasuredWidth() / 2.0f) + f, (g98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        g98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(g98Var2, b5));
                        g98Var2.a0.addListener(new zd5(g98Var2, (byte) 28));
                        g98Var2.a0.setDuration(400L);
                        g98Var2.a0.setInterpolator(fv3.e);
                        g98Var2.a0.start();
                        frameLayout22.addView(g98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new u58(g98Var2, (byte) 4));
                        break;
                }
            }
        });
        d5f.a(this.K);
        this.M.addView(this.K, sye.e(54, 54, 19));
        k79 k79Var = new k79(R.raw.sun_outline, ol.M(28.0f), ol.M(28.0f), true, null);
        this.U = k79Var;
        k79Var.h = true;
        if (this.T) {
            k79Var.I(35);
            this.U.L(36);
        } else {
            k79Var.L(0);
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
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: e88
            public final /* synthetic */ g98 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                g98 g98Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        g98Var.B0();
                        break;
                    case 1:
                        if (g98Var.onBackPressed(true)) {
                            g98Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        g98 g98Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) g98Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        g98Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        g98Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        g98Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(g98Var2, g98Var2.getParentActivity(), canvas, (g98Var2.L.getMeasuredWidth() / 2.0f) + f, (g98Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        g98Var2.Y = hi1Var;
                        hi1Var.setOnTouchListener(new d12((byte) 17));
                        g98Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        g98Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(g98Var2, b5));
                        g98Var2.a0.addListener(new zd5(g98Var2, (byte) 28));
                        g98Var2.a0.setDuration(400L);
                        g98Var2.a0.setInterpolator(fv3.e);
                        g98Var2.a0.start();
                        frameLayout22.addView(g98Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new u58(g98Var2, (byte) 4));
                        break;
                }
            }
        });
        this.M.addView(this.L, sye.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        i88 i88Var3 = this.e;
        i88Var3.getClass();
        i88Var3.a = wtb.v0(wtb.a7, i88Var3.b);
        i88Var3.a();
        i88Var3.invalidate();
        C0();
        D0();
        View view2 = this.fragmentView;
        h88 h88Var = new h88(this, b2);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(view2, h88Var);
        return this.d;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ds7.i5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ds7.H3) {
                this.h.d();
                this.n.d();
            } else if (i == ds7.G3) {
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
    public final lv3 getEdgeToEdgeSupportMode() {
        return lv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return u5f.a(new r10(this, (byte) 12), wtb.d6, wtb.G6, wtb.z6, wtb.i6, wtb.a7, wtb.B6, wtb.p7, wtb.f6, wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        i88 i88Var = this.e;
        return i88Var == null ? super.isLightStatusBar() : lo2.h(i88Var.getColor()) > 0.699999988079071d;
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
            String M0 = of6.M0(z2 ? 2131752392 : 2131743386, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(z2 ? 2131752391 : 2131743385, null);
            alertDialog$Builder.g(of6.M0(2131751326, null), new h88(this, (byte) 1));
            alertDialog$Builder.j(of6.M0(2131754201, null), new h88(this, (byte) 2));
            showDialog(pdVar);
            uub.X((TextView) pdVar.c(-2), wtb.q7, getResourceProvider());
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
        getNotificationCenter().b(this, ds7.i5);
        getNotificationCenter().b(this, ds7.H3);
        getNotificationCenter().b(this, ds7.G3);
        setBulletinDelegate(new nz((byte) 10));
        gw6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences k = cq1.k(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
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
                    ue4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new et6(mediaDataController, k, (byte) 2));
                    if (yg7.s1(this.currentAccount).F3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new et6(mediaDataController, k, (byte) 2));
        } else {
            boolean z = d21.a;
        }
        if (yg7.s1(this.currentAccount).F3 == null) {
            boolean z2 = d21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.i5);
        getNotificationCenter().n(this, ds7.H3);
        getNotificationCenter().n(this, ds7.G3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            J0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(rtb rtbVar) {
        this.s = rtbVar;
    }
}
