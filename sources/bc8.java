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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bc8 extends e implements zu7 {
    public final s45 E;
    public final sm0 F;
    public final s45 G;
    public final sm0 H;
    public e I;
    public ts1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public fh4 N;
    public qua O;
    public FrameLayout P;
    public FrameLayout Q;
    public l61 R;
    public ub8 S;
    public boolean T;
    public ia9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public ri1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final j5b b;
    public boolean b0;
    public final j5b c;
    public yv5 c0;
    public i46 d;
    public final ug9 d0;
    public db8 e;
    public final ug9 e0;
    public final int f;
    public ub8 h;
    public ub8 n;
    public boolean r;
    public iwb s;
    public final SparseIntArray w;
    public final n97 x;
    public final n97 y;

    public bc8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = nwb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = yv5.e;
        ug9 ug9Var = new ug9(0, false);
        this.d0 = ug9Var;
        ug9 ug9Var2 = new ug9(0, false);
        this.e0 = ug9Var2;
        s45 s45Var = new s45();
        this.E = s45Var;
        sm0 sm0Var = new sm0(s45Var, s45Var, s45Var);
        this.F = sm0Var;
        s45 s45Var2 = new s45();
        this.G = s45Var2;
        sm0 sm0Var2 = new sm0(s45Var2, s45Var2, s45Var2);
        this.H = sm0Var2;
        sm0Var.g = ug9Var;
        sm0Var.f = ug9Var2;
        sm0Var2.g = ug9Var;
        sm0Var2.f = ug9Var2;
        this.a = false;
        s5b.v(this.currentAccount, false).U();
        j5b j5bVar = new j5b(this.currentAccount, 0L, false);
        this.b = j5bVar;
        j5bVar.g(8, false);
        j5bVar.a();
        j5b j5bVar2 = new j5b(this.currentAccount, 0L, false);
        this.c = j5bVar2;
        j5bVar2.g(8, false);
        j5bVar2.f = true;
        j5bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new n97(0, false, false, this.resourceProvider);
        this.y = new n97(0, false, true, this.resourceProvider);
    }

    public static boolean E0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    public static int z0(int i) {
        return nwb.a(0.5f, (bm.B(i) > 0.2f ? 1 : (bm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
    public final void A0() {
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
            if (this.h.h == bkc.f(f) && this.h.n == bkc.g(f)) {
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
                ub8 ub8Var = this.h;
                int i2 = ub8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = ub8Var.n;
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
            if (this.n.h == bkc.n(f) && this.n.n == bkc.m(f)) {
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
            ub8 ub8Var2 = this.n;
            if (ub8Var2.h < 0) {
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
                ub8 ub8Var3 = this.n;
                int i5 = ub8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                ub8Var2 = ub8Var3;
            }
            if (ub8Var2.n != 0) {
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
            if (!E0(f.emoji_status, this.n.r) && (this.n.r != null || gi3.A(f.emoji_status))) {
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
                getMessagesController().v5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new y38(this, arrayList2, (byte) 16));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                xi7 messagesController = getMessagesController();
                messagesController.z4++;
                messagesController.A4++;
                getConnectionsManager().sendRequest((TL_account.updateColor) obj, new id7(messagesController, (byte) 26));
            }
            getMessagesController().j4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            I0();
        }
        this.X = true;
        dv7 notificationCenter = getNotificationCenter();
        int i9 = xi7.w5;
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
            showDialog(new ys8((e) this, 23, true));
            return;
        }
        ub8 F0 = F0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = F0.J;
        ub8 ub8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (F0 == ub8Var) {
                ub8Var = this.n;
            }
            if (ub8Var.J != null) {
                ub8Var.c();
            }
            A0();
            finishFragment();
            I0();
            return;
        }
        if (F0 == ub8Var) {
            ub8Var = this.n;
        }
        ub8Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = F0.J;
        ya8 ya8Var = new ya8(this, b);
        long e = njc.h(this.currentAccount).e();
        jk jkVar = tL_starGiftUnique2.resale_ton_only ? jk.b : jk.a;
        s5b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new ab8(this, jkVar, tL_starGiftUnique2, e, ya8Var));
    }

    public final void C0() {
        this.E.a(getThemedColor(nwb.d6));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((qm0) this.P.getBackground()).updateColors();
        D0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((qm0) it.next()).updateColors();
        }
    }

    public final void D0() {
        int f = ((double) bm.B(getThemedColor(nwb.d6))) > 0.72d ? vo2.f(0.085f, getThemedColor(nwb.a7), this.e.getColor()) : getThemedColor(nwb.a7);
        this.d.setBackgroundColor(f);
        s45 s45Var = this.G;
        if (s45Var.b != f) {
            s45Var.a(f);
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((qm0) it.next()).updateColors();
            }
            Iterator it2 = this.d0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final ub8 F0() {
        ts1 ts1Var = this.J;
        return (ts1Var == null || ts1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void G0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ya8 ya8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        k2b k2bVar = new k2b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        m2b m2bVar = new m2b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, k2bVar, this.currentAccount, j, j07.m(tL_starGiftUnique.num, ',', sb), false, new bb8(this, zArr, tL_starGiftUnique, j, ya8Var, (byte) 0));
        m2bVar.h.setOnDismissListener(new bg(zArr, ya8Var, (byte) 13));
        m2bVar.b();
    }

    public final void H0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ya8 ya8Var, k2b k2bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        s5b.u(this.currentAccount, k2bVar.a).f(k2bVar.b, tL_starGiftUnique, j, null, true, new lg7(u11Var, ya8Var, (byte) 7));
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
        vb8 vb8Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                ub8 ub8Var = this.h;
                if (ub8Var.h >= 0) {
                    m41.b0(this.I).M(vb8.a(this.currentAccount, this.h.h), kh6.M0(z2 ? 2131752403 : 2131743344, null)).j();
                } else {
                    if (ub8Var.s == null) {
                        return;
                    }
                    m41 b0 = m41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = vb8.j;
                    if (!nwb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        vb8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        vb8Var = new vb8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(vb8Var, kh6.M0(z2 ? 2131752403 : 2131743344, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                ub8 ub8Var2 = this.n;
                if (ub8Var2.h < 0) {
                    long j = ub8Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        m41 b02 = m41.b0(eVar);
                        TLRPC.Document e = qm.e(this.currentAccount, this.n.n);
                        String M0 = kh6.M0(z2 ? 2131752288 : 2131743326, null);
                        b02.getClass();
                        l31 l31Var = new l31(b02.X(), b02.c);
                        boolean C4 = pa7.C4(e);
                        la9 la9Var = l31Var.a;
                        if (C4) {
                            lxb.s(la9Var, nwb.wj, null, PorterDuff.Mode.SRC_IN);
                        }
                        l31Var.i(e, new String[0]);
                        la9Var.i();
                        l31Var.b.setText(M0);
                        l31Var.b.setTextSize(1, 14.0f);
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(3);
                        b02.b(l31Var, 2750).j();
                    } else {
                        lu2.u(null, z2 ? 2131752286 : 2131743324, m41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    m41.b0(this.I).M(vb8.c(this.currentAccount, this.n.h), kh6.M0(z2 ? 2131752289 : 2131743327, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void J0() {
        qua quaVar = this.O;
        if (quaVar != null) {
            quaVar.setTextColor(getThemedColor(nwb.A8));
        }
        this.h.g();
        this.n.g();
        db8 db8Var = this.e;
        if (db8Var != null) {
            db8Var.a = nwb.w0(nwb.a7, db8Var.b);
            db8Var.a();
            db8Var.invalidate();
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
                ts1 ts1Var = this.J;
                float a = r2f.a(((ts1Var == null ? 0.0f : ts1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                fh4 fh4Var = this.N;
                int f = vo2.f(a, tabsViewBackgroundColor, getThemedColor(nwb.d6));
                int f2 = vo2.f(a, -1, getThemedColor(nwb.a7));
                int f3 = vo2.f(a, -1, getThemedColor(nwb.z6));
                int f4 = vo2.f(a, tabsViewBackgroundColor, getThemedColor(nwb.G6));
                fh4Var.a.setColor(f);
                fh4Var.b.setColor(f2);
                fh4Var.d = f3;
                fh4Var.e = f4;
                fh4Var.invalidate();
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
        i46 i46Var = new i46((byte) 7, context, this);
        this.d = i46Var;
        this.fragmentView = i46Var;
        this.h = new ub8(this, context, 1);
        this.n = new ub8(this, context, 0);
        db8 db8Var = new db8(this, context, this.resourceProvider);
        this.e = db8Var;
        db8Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, k1f.e(-1, -2, 55));
        ts1 ts1Var = new ts1((byte) 5, context, this);
        this.J = ts1Var;
        ts1Var.setAdapter(new mo2(this, (byte) 4));
        i46Var.addView(this.J, k1f.e(-1, -1, dv7.D1));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        this.R = l61Var;
        l61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: za8
            public final /* synthetic */ bc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                bc8 bc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        bc8Var.B0();
                        break;
                    case 1:
                        if (bc8Var.onBackPressed(true)) {
                            bc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        bc8 bc8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) bc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bc8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        bc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ri1 ri1Var = new ri1(bc8Var2, bc8Var2.getParentActivity(), canvas, (bc8Var2.L.getMeasuredWidth() / 2.0f) + f, (bc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        bc8Var2.Y = ri1Var;
                        ri1Var.setOnTouchListener(new m12((byte) 17));
                        bc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new si1(bc8Var2, b5));
                        bc8Var2.a0.addListener(new v48(bc8Var2, (byte) 4));
                        bc8Var2.a0.setDuration(400L);
                        bc8Var2.a0.setInterpolator(pv3.e);
                        bc8Var2.a0.start();
                        frameLayout2.addView(bc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new o28(bc8Var2, (byte) 13));
                        break;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, k1f.c(-1.0f, -1));
        View view = this.P;
        qm0 c = this.F.c(view, null, false);
        c.q(v2e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        view.setBackground(c);
        w7f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, k1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        zm0 zm0Var = new zm0(this.H.c(this.Q, null, false));
        zm0Var.b(bm.M(40.0f), true);
        zm0Var.H = dv7.w3;
        this.Q.setBackground(zm0Var);
        ub8 F0 = F0();
        l61 l61Var2 = this.R;
        if (l61Var2 != null && F0 != null && F0 != this.S) {
            this.S = F0;
            dq4 dq4Var = F0.e;
            l61Var2.i((CharSequence) dq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) dq4Var.c, false);
        }
        i46Var.addView(this.Q, k1f.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        i46Var.addView(frameLayout3, k1f.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            qua quaVar = new qua(context);
            this.O = quaVar;
            quaVar.l(kh6.M0(2131752394, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            lxb.W(this.O, nwb.A8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, k1f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            fh4 fh4Var = new fh4(context);
            this.N = fh4Var;
            fh4Var.setTabs(kh6.M0(z ? 2131752395 : 2131743334, null), kh6.M0(z ? 2131752396 : 2131743335, null));
            this.N.r = new ya8(this, b2);
            K0();
            this.M.addView(this.N, k1f.e(-1, 40, 17));
        }
        db8 db8Var2 = this.e;
        if (db8Var2 != null) {
            db8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = nwb.u8;
        lxb.R(imageView2, nwb.f0(getThemedColor(i), 1, -1), null, lxb.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: za8
            public final /* synthetic */ bc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                bc8 bc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        bc8Var.B0();
                        break;
                    case 1:
                        if (bc8Var.onBackPressed(true)) {
                            bc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        bc8 bc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) bc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        bc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ri1 ri1Var = new ri1(bc8Var2, bc8Var2.getParentActivity(), canvas, (bc8Var2.L.getMeasuredWidth() / 2.0f) + f, (bc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        bc8Var2.Y = ri1Var;
                        ri1Var.setOnTouchListener(new m12((byte) 17));
                        bc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new si1(bc8Var2, b5));
                        bc8Var2.a0.addListener(new v48(bc8Var2, (byte) 4));
                        bc8Var2.a0.setDuration(400L);
                        bc8Var2.a0.setInterpolator(pv3.e);
                        bc8Var2.a0.start();
                        frameLayout22.addView(bc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new o28(bc8Var2, (byte) 13));
                        break;
                }
            }
        });
        w7f.a(this.K);
        this.M.addView(this.K, k1f.e(54, 54, 19));
        ia9 ia9Var = new ia9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = ia9Var;
        ia9Var.h = true;
        if (this.T) {
            ia9Var.I(35);
            this.U.L(36);
        } else {
            ia9Var.L(0);
            this.U.I(0);
        }
        this.U.a0 = true;
        int x0 = nwb.x0(null, nwb.J9, false);
        this.U.M(x0, "Sunny");
        this.U.M(x0, "Path 6");
        this.U.M(x0, "Path");
        this.U.M(x0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        lxb.R(this.L, nwb.f0(getThemedColor(i), 1, -1), null, lxb.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: za8
            public final /* synthetic */ bc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                bc8 bc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        bc8Var.B0();
                        break;
                    case 1:
                        if (bc8Var.onBackPressed(true)) {
                            bc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        bc8 bc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) bc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        bc8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        bc8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        bc8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ri1 ri1Var = new ri1(bc8Var2, bc8Var2.getParentActivity(), canvas, (bc8Var2.L.getMeasuredWidth() / 2.0f) + f, (bc8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        bc8Var2.Y = ri1Var;
                        ri1Var.setOnTouchListener(new m12((byte) 17));
                        bc8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bc8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new si1(bc8Var2, b5));
                        bc8Var2.a0.addListener(new v48(bc8Var2, (byte) 4));
                        bc8Var2.a0.setDuration(400L);
                        bc8Var2.a0.setInterpolator(pv3.e);
                        bc8Var2.a0.start();
                        frameLayout22.addView(bc8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.f3(new o28(bc8Var2, (byte) 13));
                        break;
                }
            }
        });
        this.M.addView(this.L, k1f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        db8 db8Var3 = this.e;
        db8Var3.getClass();
        db8Var3.a = nwb.w0(nwb.a7, db8Var3.b);
        db8Var3.a();
        db8Var3.invalidate();
        C0();
        D0();
        View view2 = this.fragmentView;
        cb8 cb8Var = new cb8(this, b2);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(view2, cb8Var);
        return this.d;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == dv7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == dv7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == dv7.I3) {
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
    public final vv3 getEdgeToEdgeSupportMode() {
        return vv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 12), nwb.d6, nwb.G6, nwb.z6, nwb.i6, nwb.a7, nwb.B6, nwb.p7, nwb.f6, nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        db8 db8Var = this.e;
        return db8Var == null ? super.isLightStatusBar() : vo2.h(db8Var.getColor()) > 0.699999988079071d;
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
            String M0 = kh6.M0(z2 ? 2131752393 : 2131743333, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(z2 ? 2131752392 : 2131743332, null);
            alertDialog$Builder.g(kh6.M0(2131751327, null), new cb8(this, (byte) 1));
            alertDialog$Builder.j(kh6.M0(2131754201, null), new cb8(this, (byte) 2));
            showDialog(deVar);
            lxb.X((TextView) deVar.d(-2), nwb.q7, getResourceProvider());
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
        getNotificationCenter().b(this, dv7.k5);
        getNotificationCenter().b(this, dv7.J3);
        getNotificationCenter().b(this, dv7.I3);
        setBulletinDelegate(new zz((byte) 10));
        dy6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences m = nq1.m(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        TLRPC.TL_emojiList tL_emojiList2 = null;
        String string = m.getString("replyicons", null);
        long j = m.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_emojiList = (TLRPC.TL_emojiList) TLRPC.EmojiList.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.O1 = tL_emojiList;
                } catch (Throwable th2) {
                    th = th2;
                    mf4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new bv6(mediaDataController, m, (byte) 2));
                    if (xi7.s1(this.currentAccount).H3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new bv6(mediaDataController, m, (byte) 2));
        } else {
            boolean z = o21.a;
        }
        if (xi7.s1(this.currentAccount).H3 == null) {
            boolean z2 = o21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.k5);
        getNotificationCenter().n(this, dv7.J3);
        getNotificationCenter().n(this, dv7.I3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            J0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(iwb iwbVar) {
        this.s = iwbVar;
    }
}
