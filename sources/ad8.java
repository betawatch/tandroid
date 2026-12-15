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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ad8 extends e implements qv7 {
    public final l55 E;
    public final tm0 F;
    public final l55 G;
    public final tm0 H;
    public e I;
    public rs1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public uh4 N;
    public yva O;
    public FrameLayout P;
    public FrameLayout Q;
    public o61 R;
    public tc8 S;
    public boolean T;
    public gb9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public si1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final x6b b;
    public boolean b0;
    public final x6b c;
    public xw5 c0;
    public v86 d;
    public final th9 d0;
    public cc8 e;
    public final th9 e0;
    public final int f;
    public tc8 h;
    public tc8 n;
    public boolean r;
    public cyb s;
    public final SparseIntArray w;
    public final ca7 x;
    public final ca7 y;

    public ad8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = gyb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = xw5.e;
        th9 th9Var = new th9(0, false);
        this.d0 = th9Var;
        th9 th9Var2 = new th9(0, false);
        this.e0 = th9Var2;
        l55 l55Var = new l55();
        this.E = l55Var;
        tm0 tm0Var = new tm0(l55Var, l55Var, l55Var);
        this.F = tm0Var;
        l55 l55Var2 = new l55();
        this.G = l55Var2;
        tm0 tm0Var2 = new tm0(l55Var2, l55Var2, l55Var2);
        this.H = tm0Var2;
        tm0Var.g = th9Var;
        tm0Var.f = th9Var2;
        tm0Var2.g = th9Var;
        tm0Var2.f = th9Var2;
        this.a = false;
        g7b.v(this.currentAccount, false).U();
        x6b x6bVar = new x6b(this.currentAccount, 0L, false);
        this.b = x6bVar;
        x6bVar.g(8, false);
        x6bVar.a();
        x6b x6bVar2 = new x6b(this.currentAccount, 0L, false);
        this.c = x6bVar2;
        x6bVar2.g(8, false);
        x6bVar2.f = true;
        x6bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new ca7(0, false, false, this.resourceProvider);
        this.y = new ca7(0, false, true, this.resourceProvider);
    }

    public static int A0(int i) {
        return gyb.a(0.5f, (bm.B(i) > 0.2f ? 1 : (bm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public static boolean F0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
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
    public final void B0() {
        TLRPC.PeerColor peerColor;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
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
            ArrayList arrayList = new ArrayList();
            if (f.color == null) {
                TLRPC.TL_peerColor tL_peerColor = new TLRPC.TL_peerColor();
                f.color = tL_peerColor;
                tL_peerColor.flags |= 1;
                tL_peerColor.color = (int) (f.id % 7);
            }
            if (this.h.h == wlc.f(f) && this.h.n == wlc.g(f)) {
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
                tc8 tc8Var = this.h;
                int i2 = tc8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = tc8Var.n;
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
            arrayList.add(updatecolor);
            if (this.n.h == wlc.n(f) && this.n.n == wlc.m(f)) {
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
            tc8 tc8Var2 = this.n;
            if (tc8Var2.h < 0) {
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
                tc8 tc8Var3 = this.n;
                int i5 = tc8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                tc8Var2 = tc8Var3;
            }
            if (tc8Var2.n != 0) {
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
            arrayList.add(updatecolor2);
            if (!F0(f.emoji_status, this.n.r) && (this.n.r != null || si3.A(f.emoji_status))) {
                ?? tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.n.r;
                if (tL_emojiStatusCollectible2 != null) {
                    long j5 = tL_emojiStatusCollectible2.collectible_id;
                    for (int i7 = 0; i7 < this.n.m0.size(); i7++) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.n.m0.get(i7);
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
                getMessagesController().v5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new k28(this, arrayList2, (byte) 17));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                oj7 messagesController = getMessagesController();
                messagesController.z4++;
                messagesController.A4++;
                getConnectionsManager().sendRequest((TL_account.updateColor) obj, new zd7(messagesController, (byte) 26));
            }
            getMessagesController().j4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            J0();
        }
        this.X = true;
        uv7 notificationCenter = getNotificationCenter();
        int i9 = oj7.w5;
        notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_19));
    }

    public final void C0() {
        if (this.r) {
            return;
        }
        byte b = 1;
        if (this.a) {
            finishFragment();
        } else if (!getUserConfig().p()) {
            showDialog(new ut8((e) this, 23, true));
            return;
        }
        tc8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        tc8 tc8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (G0 == tc8Var) {
                tc8Var = this.n;
            }
            if (tc8Var.J != null) {
                tc8Var.c();
            }
            B0();
            finishFragment();
            J0();
            return;
        }
        if (G0 == tc8Var) {
            tc8Var = this.n;
        }
        tc8Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
        xb8 xb8Var = new xb8(this, b);
        long e = ilc.h(this.currentAccount).e();
        jk jkVar = tL_starGiftUnique2.resale_ton_only ? jk.b : jk.a;
        g7b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new zb8(this, jkVar, tL_starGiftUnique2, e, xb8Var));
    }

    public final void D0() {
        this.E.a(getThemedColor(gyb.X5));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((rm0) this.P.getBackground()).updateColors();
        E0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((rm0) it.next()).updateColors();
        }
    }

    public final void E0() {
        int f = ((double) bm.B(getThemedColor(gyb.X5))) > 0.72d ? hp2.f(0.085f, getThemedColor(gyb.U6), this.e.getColor()) : getThemedColor(gyb.U6);
        this.d.setBackgroundColor(f);
        l55 l55Var = this.G;
        if (l55Var.b != f) {
            l55Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((rm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final tc8 G0() {
        rs1 rs1Var = this.J;
        return (rs1Var == null || rs1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void H0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, xb8 xb8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        x3b x3bVar = new x3b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        z3b z3bVar = new z3b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, x3bVar, this.currentAccount, j, g37.m(tL_starGiftUnique.num, ',', sb), false, new ac8(this, zArr, tL_starGiftUnique, j, xb8Var, (byte) 0));
        z3bVar.h.setOnDismissListener(new bg(zArr, xb8Var, (byte) 13));
        z3bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, xb8 xb8Var, x3b x3bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        g7b.u(this.currentAccount, x3bVar.a).f(x3bVar.b, tL_starGiftUnique, j, null, true, new eh7(u11Var, xb8Var, (byte) 7));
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
    public final void J0() {
        ArrayList<Integer> arrayList;
        uc8 uc8Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                tc8 tc8Var = this.h;
                if (tc8Var.h >= 0) {
                    m41.b0(this.I).M(uc8.a(this.currentAccount, this.h.h), ki6.M0(z2 ? 2131752404 : 2131743314, null)).j();
                } else {
                    if (tc8Var.s == null) {
                        return;
                    }
                    m41 b0 = m41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = uc8.j;
                    if (!gyb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        uc8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        uc8Var = new uc8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(uc8Var, ki6.M0(z2 ? 2131752404 : 2131743314, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                tc8 tc8Var2 = this.n;
                if (tc8Var2.h < 0) {
                    long j = tc8Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        m41 b02 = m41.b0(eVar);
                        TLRPC.Document e = qm.e(this.currentAccount, this.n.n);
                        String M0 = ki6.M0(z2 ? 2131752289 : 2131743296, null);
                        b02.getClass();
                        l31 l31Var = new l31(b02.X(), b02.c);
                        boolean D4 = db7.D4(e);
                        jb9 jb9Var = l31Var.a;
                        if (D4) {
                            izb.s(jb9Var, gyb.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        l31Var.i(e, new String[0]);
                        jb9Var.i();
                        l31Var.b.setText(M0);
                        l31Var.b.setTextSize(1, 14.0f);
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(3);
                        b02.b(l31Var, 2750).j();
                    } else {
                        zu2.u(null, z2 ? 2131752287 : 2131743294, m41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    m41.b0(this.I).M(uc8.c(this.currentAccount, this.n.h), ki6.M0(z2 ? 2131752290 : 2131743297, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void K0() {
        yva yvaVar = this.O;
        if (yvaVar != null) {
            yvaVar.setTextColor(getThemedColor(gyb.u8));
        }
        this.h.g();
        this.n.g();
        cc8 cc8Var = this.e;
        if (cc8Var != null) {
            cc8Var.a = gyb.u0(gyb.U6, cc8Var.b);
            cc8Var.a();
            cc8Var.invalidate();
        }
        L0();
        D0();
        setNavigationBarColor(getNavigationBarColor());
    }

    public final void L0() {
        if (this.e != null) {
            E0();
            int tabsViewBackgroundColor = this.e.getTabsViewBackgroundColor();
            if (this.N != null) {
                rs1 rs1Var = this.J;
                float a = q4f.a(((rs1Var == null ? 0.0f : rs1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                uh4 uh4Var = this.N;
                int f = hp2.f(a, tabsViewBackgroundColor, getThemedColor(gyb.X5));
                int f2 = hp2.f(a, -1, getThemedColor(gyb.U6));
                int f3 = hp2.f(a, -1, getThemedColor(gyb.t6));
                int f4 = hp2.f(a, tabsViewBackgroundColor, getThemedColor(gyb.A6));
                uh4Var.a.setColor(f);
                uh4Var.b.setColor(f2);
                uh4Var.d = f3;
                uh4Var.e = f4;
                uh4Var.invalidate();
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
        v86 v86Var = new v86((byte) 6, context, this);
        this.d = v86Var;
        this.fragmentView = v86Var;
        this.h = new tc8(this, context, 1);
        this.n = new tc8(this, context, 0);
        cc8 cc8Var = new cc8(this, context, this.resourceProvider);
        this.e = cc8Var;
        cc8Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, l3f.e(-1, -2, 55));
        rs1 rs1Var = new rs1((byte) 5, context, this);
        this.J = rs1Var;
        rs1Var.setAdapter(new yo2(this, (byte) 4));
        v86Var.addView(this.J, l3f.e(-1, -1, uv7.D1));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        this.R = o61Var;
        o61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: yb8
            public final /* synthetic */ ad8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                ad8 ad8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ad8Var.C0();
                        break;
                    case 1:
                        if (ad8Var.onBackPressed(true)) {
                            ad8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ad8 ad8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) ad8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ad8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        ad8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ad8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(ad8Var2, ad8Var2.getParentActivity(), canvas, (ad8Var2.L.getMeasuredWidth() / 2.0f) + f, (ad8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ad8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        ad8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ad8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(ad8Var2, b5));
                        ad8Var2.a0.addListener(new e48(ad8Var2, (byte) 5));
                        ad8Var2.a0.setDuration(400L);
                        ad8Var2.a0.setInterpolator(ew3.e);
                        ad8Var2.a0.start();
                        frameLayout2.addView(ad8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j28(ad8Var2, (byte) 14));
                        break;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, l3f.c(-1.0f, -1));
        View view = this.P;
        rm0 c = this.F.c(view, null, false);
        c.q(u4e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        view.setBackground(c);
        v9f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, l3f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(this.H.c(this.Q, null, false));
        an0Var.b(bm.M(40.0f), true);
        an0Var.H = uv7.w3;
        this.Q.setBackground(an0Var);
        tc8 G0 = G0();
        o61 o61Var2 = this.R;
        if (o61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            rq4 rq4Var = G0.e;
            o61Var2.i((CharSequence) rq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) rq4Var.c, false);
        }
        v86Var.addView(this.Q, l3f.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        v86Var.addView(frameLayout3, l3f.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            yva yvaVar = new yva(context);
            this.O = yvaVar;
            yvaVar.l(ki6.M0(2131752395, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            izb.W(this.O, gyb.u8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, l3f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            uh4 uh4Var = new uh4(context);
            this.N = uh4Var;
            uh4Var.setTabs(ki6.M0(z ? 2131752396 : 2131743304, null), ki6.M0(z ? 2131752397 : 2131743305, null));
            this.N.r = new xb8(this, b2);
            L0();
            this.M.addView(this.N, l3f.e(-1, 40, 17));
        }
        cc8 cc8Var2 = this.e;
        if (cc8Var2 != null) {
            cc8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = gyb.o8;
        izb.R(imageView2, gyb.c0(getThemedColor(i), 1, -1), null, izb.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: yb8
            public final /* synthetic */ ad8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                ad8 ad8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ad8Var.C0();
                        break;
                    case 1:
                        if (ad8Var.onBackPressed(true)) {
                            ad8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ad8 ad8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ad8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ad8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ad8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ad8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(ad8Var2, ad8Var2.getParentActivity(), canvas, (ad8Var2.L.getMeasuredWidth() / 2.0f) + f, (ad8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ad8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        ad8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ad8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(ad8Var2, b5));
                        ad8Var2.a0.addListener(new e48(ad8Var2, (byte) 5));
                        ad8Var2.a0.setDuration(400L);
                        ad8Var2.a0.setInterpolator(ew3.e);
                        ad8Var2.a0.start();
                        frameLayout22.addView(ad8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j28(ad8Var2, (byte) 14));
                        break;
                }
            }
        });
        v9f.a(this.K);
        this.M.addView(this.K, l3f.e(54, 54, 19));
        gb9 gb9Var = new gb9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = gb9Var;
        gb9Var.h = true;
        if (this.T) {
            gb9Var.I(35);
            this.U.L(36);
        } else {
            gb9Var.L(0);
            this.U.I(0);
        }
        this.U.a0 = true;
        int v0 = gyb.v0(null, gyb.D9, false);
        this.U.M(v0, "Sunny");
        this.U.M(v0, "Path 6");
        this.U.M(v0, "Path");
        this.U.M(v0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        izb.R(this.L, gyb.c0(getThemedColor(i), 1, -1), null, izb.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: yb8
            public final /* synthetic */ ad8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                ad8 ad8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ad8Var.C0();
                        break;
                    case 1:
                        if (ad8Var.onBackPressed(true)) {
                            ad8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ad8 ad8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ad8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ad8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ad8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ad8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        si1 si1Var = new si1(ad8Var2, ad8Var2.getParentActivity(), canvas, (ad8Var2.L.getMeasuredWidth() / 2.0f) + f, (ad8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ad8Var2.Y = si1Var;
                        si1Var.setOnTouchListener(new y52((byte) 13));
                        ad8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ad8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new ti1(ad8Var2, b5));
                        ad8Var2.a0.addListener(new e48(ad8Var2, (byte) 5));
                        ad8Var2.a0.setDuration(400L);
                        ad8Var2.a0.setInterpolator(ew3.e);
                        ad8Var2.a0.start();
                        frameLayout22.addView(ad8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new j28(ad8Var2, (byte) 14));
                        break;
                }
            }
        });
        this.M.addView(this.L, l3f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        cc8 cc8Var3 = this.e;
        cc8Var3.getClass();
        cc8Var3.a = gyb.u0(gyb.U6, cc8Var3.b);
        cc8Var3.a();
        cc8Var3.invalidate();
        D0();
        E0();
        View view2 = this.fragmentView;
        bc8 bc8Var = new bc8(this, b2);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(view2, bc8Var);
        return this.d;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == uv7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == uv7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == uv7.I3) {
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
    public final kw3 getEdgeToEdgeSupportMode() {
        return kw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return naf.a(new b20(this, (byte) 12), gyb.X5, gyb.A6, gyb.t6, gyb.c6, gyb.U6, gyb.v6, gyb.j7, gyb.Z5, gyb.a6, gyb.I6, gyb.J6, gyb.K6, gyb.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        cc8 cc8Var = this.e;
        return cc8Var == null ? super.isLightStatusBar() : hp2.h(cc8Var.getColor()) > 0.699999988079071d;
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
            String M0 = ki6.M0(z2 ? 2131752394 : 2131743303, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(z2 ? 2131752393 : 2131743302, null);
            alertDialog$Builder.g(ki6.M0(2131751328, null), new bc8(this, (byte) 1));
            alertDialog$Builder.j(ki6.M0(2131754201, null), new bc8(this, (byte) 2));
            showDialog(deVar);
            izb.X((TextView) deVar.d(-2), gyb.k7, getResourceProvider());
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
        getNotificationCenter().b(this, uv7.k5);
        getNotificationCenter().b(this, uv7.J3);
        getNotificationCenter().b(this, uv7.I3);
        setBulletinDelegate(new zz((byte) 10));
        sy6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences o = ds1.o(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = o.getString("replyicons", null);
        long j = o.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.O1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    cg4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new qv6(mediaDataController, o, (byte) 2));
                    if (oj7.s1(this.currentAccount).H3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new qv6(mediaDataController, o, (byte) 2));
        } else {
            boolean z = o21.a;
        }
        if (oj7.s1(this.currentAccount).H3 == null) {
            boolean z2 = o21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, uv7.k5);
        getNotificationCenter().n(this, uv7.J3);
        getNotificationCenter().n(this, uv7.I3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            K0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(cyb cybVar) {
        this.s = cybVar;
    }
}
