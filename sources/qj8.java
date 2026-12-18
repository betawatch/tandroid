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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qj8 extends e implements r18 {
    public final y95 H;
    public final jn0 I;
    public final y95 J;
    public final jn0 K;
    public e L;
    public jt1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public jl4 Q;
    public t3b R;
    public FrameLayout S;
    public FrameLayout T;
    public f71 U;
    public jj8 V;
    public boolean W;
    public bi9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final reb b;
    public mj1 b0;
    public final reb c;
    public float c0;
    public la6 d;
    public ValueAnimator d0;
    public ti8 e;
    public boolean e0;
    public final int f;
    public u16 f0;
    public final oo9 g0;
    public jj8 h;
    public final oo9 h0;
    public jj8 n;
    public boolean r;
    public f6c s;
    public final SparseIntArray w;
    public final sf7 x;
    public final sf7 y;

    public qj8() {
        super(null);
        this.f = cm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = j6c.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = u16.e;
        oo9 oo9Var = new oo9(0, false);
        this.g0 = oo9Var;
        oo9 oo9Var2 = new oo9(0, false);
        this.h0 = oo9Var2;
        y95 y95Var = new y95();
        this.H = y95Var;
        jn0 jn0Var = new jn0(y95Var, y95Var, y95Var);
        this.I = jn0Var;
        y95 y95Var2 = new y95();
        this.J = y95Var2;
        jn0 jn0Var2 = new jn0(y95Var2, y95Var2, y95Var2);
        this.K = jn0Var2;
        jn0Var.g = oo9Var;
        jn0Var.f = oo9Var2;
        jn0Var2.g = oo9Var;
        jn0Var2.f = oo9Var2;
        this.a = false;
        afb.v(this.currentAccount, false).U();
        reb rebVar = new reb(this.currentAccount, 0L, false);
        this.b = rebVar;
        rebVar.g(8, false);
        rebVar.a();
        reb rebVar2 = new reb(this.currentAccount, 0L, false);
        this.c = rebVar2;
        rebVar2.g(8, false);
        rebVar2.f = true;
        rebVar2.a();
        this.resourceProvider = new ae(this, (byte) 3);
        this.x = new sf7(0, false, false, this.resourceProvider);
        this.y = new sf7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        return j6c.a(0.5f, (cm.B(i) > 0.2f ? 1 : (cm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
            if (this.h.h == muc.f(f) && this.h.n == muc.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.Y = true;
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
                jj8 jj8Var = this.h;
                int i2 = jj8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = jj8Var.n;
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
            if (this.n.h == muc.n(f) && this.n.n == muc.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.Z = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            TL_account.updateColor updatecolor2 = new TL_account.updateColor();
            updatecolor2.for_profile = true;
            f.flags2 |= 512;
            jj8 jj8Var2 = this.n;
            if (jj8Var2.h < 0) {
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
                jj8 jj8Var3 = this.n;
                int i5 = jj8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                jj8Var2 = jj8Var3;
            }
            if (jj8Var2.n != 0) {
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
            if (!M0(f.emoji_status, this.n.r) && (this.n.r != null || gl3.A(f.emoji_status))) {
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
                getMessagesController().v5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new j18(this, arrayList2, (byte) 29));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ep7 messagesController = getMessagesController();
                messagesController.C4++;
                messagesController.D4++;
                getConnectionsManager().sendRequest((TL_account.updateColor) obj, new pj7(messagesController, (byte) 26));
            }
            getMessagesController().j4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            Q0();
        }
        this.a0 = true;
        v18 notificationCenter = getNotificationCenter();
        int i9 = ep7.z5;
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
            showDialog(new m09((e) this, 23, true));
            return;
        }
        jj8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        jj8 jj8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (N0 == jj8Var) {
                jj8Var = this.n;
            }
            if (jj8Var.M != null) {
                jj8Var.c();
            }
            I0();
            finishFragment();
            Q0();
            return;
        }
        if (N0 == jj8Var) {
            jj8Var = this.n;
        }
        jj8Var.c();
        this.r = true;
        this.U.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
        oi8 oi8Var = new oi8(this, b);
        long e = ztc.h(this.currentAccount).e();
        kk kkVar = tL_starGiftUnique2.resale_ton_only ? kk.b : kk.a;
        afb.u(this.currentAccount, kkVar).E(tL_starGiftUnique2, e, null, true, new qi8(this, kkVar, tL_starGiftUnique2, e, oi8Var));
    }

    public final void K0() {
        this.H.a(getThemedColor(j6c.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((hn0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((hn0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int f = ((double) cm.B(getThemedColor(j6c.X5))) > 0.72d ? lq2.f(0.085f, getThemedColor(j6c.U6), this.e.getColor()) : getThemedColor(j6c.U6);
        this.d.setBackgroundColor(f);
        y95 y95Var = this.J;
        if (y95Var.b != f) {
            y95Var.a(f);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((hn0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final jj8 N0() {
        jt1 jt1Var = this.M;
        return (jt1Var == null || jt1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void O0(kk kkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, oi8 oi8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        sbb sbbVar = new sbb(kkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        ubb ubbVar = new ubb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, sbbVar, this.currentAccount, j, ny6.k(tL_starGiftUnique.num, ',', sb), false, new ri8(this, zArr, tL_starGiftUnique, j, oi8Var, (byte) 0));
        ubbVar.h.setOnDismissListener(new cg(zArr, oi8Var, (byte) 13));
        ubbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, oi8 oi8Var, sbb sbbVar, k21 k21Var) {
        zArr[0] = true;
        k21Var.d();
        afb.u(this.currentAccount, sbbVar.a).f(sbbVar.b, tL_starGiftUnique, j, null, true, new tm7(k21Var, oi8Var, (byte) 7));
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
        kj8 kj8Var;
        if (this.L != null) {
            boolean z = this.Y;
            boolean z2 = this.a;
            if (z) {
                if (this.Z) {
                }
                jj8 jj8Var = this.h;
                if (jj8Var.h >= 0) {
                    d51.b0(this.L).M(kj8.a(this.currentAccount, this.h.h), on6.M0(z2 ? 2131752404 : 2131743278, null)).j();
                } else {
                    if (jj8Var.s == null) {
                        return;
                    }
                    d51 b0 = d51.b0(this.L);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = kj8.j;
                    if (!j6c.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        kj8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        kj8Var = new kj8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(kj8Var, on6.M0(z2 ? 2131752404 : 2131743278, null)).j();
                }
                this.L = null;
            }
            if (this.Z) {
                if (this.Y) {
                }
                jj8 jj8Var2 = this.n;
                if (jj8Var2.h < 0) {
                    long j = jj8Var2.n;
                    e eVar = this.L;
                    if (j != 0) {
                        d51 b02 = d51.b0(eVar);
                        TLRPC.Document e = rm.e(this.currentAccount, this.n.n);
                        String M0 = on6.M0(z2 ? 2131752289 : 2131743260, null);
                        b02.getClass();
                        d41 d41Var = new d41(b02.X(), b02.c);
                        boolean G4 = ug7.G4(e);
                        ei9 ei9Var = d41Var.a;
                        if (G4) {
                            m7c.s(ei9Var, j6c.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        d41Var.i(e, new String[0]);
                        ei9Var.i();
                        d41Var.b.setText(M0);
                        d41Var.b.setTextSize(1, 14.0f);
                        d41Var.b.setSingleLine(false);
                        d41Var.b.setMaxLines(3);
                        b02.b(d41Var, 2750).j();
                    } else {
                        xv2.v(null, z2 ? 2131752287 : 2131743258, d51.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    d51.b0(this.L).M(kj8.c(this.currentAccount, this.n.h), on6.M0(z2 ? 2131752290 : 2131743261, null)).j();
                }
            }
            this.L = null;
        }
    }

    public final void R0() {
        t3b t3bVar = this.R;
        if (t3bVar != null) {
            t3bVar.setTextColor(getThemedColor(j6c.u8));
        }
        this.h.g();
        this.n.g();
        ti8 ti8Var = this.e;
        if (ti8Var != null) {
            ti8Var.a = j6c.u0(j6c.U6, ti8Var.b);
            ti8Var.a();
            ti8Var.invalidate();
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
                jt1 jt1Var = this.M;
                float a = dff.a(((jt1Var == null ? 0.0f : jt1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                jl4 jl4Var = this.Q;
                int f = lq2.f(a, tabsViewBackgroundColor, getThemedColor(j6c.X5));
                int f2 = lq2.f(a, -1, getThemedColor(j6c.U6));
                int f3 = lq2.f(a, -1, getThemedColor(j6c.t6));
                int f4 = lq2.f(a, tabsViewBackgroundColor, getThemedColor(j6c.A6));
                jl4Var.a.setColor(f);
                jl4Var.b.setColor(f2);
                jl4Var.d = f3;
                jl4Var.e = f4;
                jl4Var.invalidate();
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
        la6 la6Var = new la6((byte) 7, context, this);
        this.d = la6Var;
        this.fragmentView = la6Var;
        this.h = new jj8(this, context, 1);
        this.n = new jj8(this, context, 0);
        ti8 ti8Var = new ti8(this, context, this.resourceProvider);
        this.e = ti8Var;
        ti8Var.I = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, zdf.e(-1, -2, 55));
        jt1 jt1Var = new jt1((byte) 5, context, this);
        this.M = jt1Var;
        jt1Var.setAdapter(new cq2(this, (byte) 4));
        la6Var.addView(this.M, zdf.e(-1, -1, v18.D1));
        f71 f71Var = new f71(getResourceProvider(), context, true);
        this.U = f71Var;
        f71Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: pi8
            public final /* synthetic */ qj8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                qj8 qj8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        qj8Var.J0();
                        break;
                    case 1:
                        if (qj8Var.onBackPressed(true)) {
                            qj8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        qj8 qj8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) qj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        qj8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        qj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        qj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        mj1 mj1Var = new mj1(qj8Var2, qj8Var2.getParentActivity(), canvas, (qj8Var2.O.getMeasuredWidth() / 2.0f) + f, (qj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        qj8Var2.b0 = mj1Var;
                        mj1Var.setOnTouchListener(new a72((byte) 13));
                        qj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new nj1(qj8Var2, b5));
                        qj8Var2.d0.addListener(new ra8(qj8Var2, (byte) 5));
                        qj8Var2.d0.setDuration(400L);
                        qj8Var2.d0.setInterpolator(ry3.e);
                        qj8Var2.d0.start();
                        frameLayout2.addView(qj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cm.f3(new p88(qj8Var2, (byte) 15));
                        break;
                }
            }
        });
        this.S.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        this.S.addView(this.U, zdf.c(-1.0f, -1));
        View view = this.S;
        hn0 c = this.I.c(view, null, false);
        c.q(pfe.j(this.resourceProvider));
        c.s(cm.M(28.0f));
        c.r(cm.M(5.0f));
        view.setBackground(c);
        nkf.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.addView(this.S, zdf.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(this.K.c(this.T, null, false));
        rn0Var.b(cm.M(40.0f), true);
        rn0Var.K = v18.w3;
        this.T.setBackground(rn0Var);
        jj8 N0 = N0();
        f71 f71Var2 = this.U;
        if (f71Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            bb4 bb4Var = N0.e;
            f71Var2.i((CharSequence) bb4Var.b, false, true);
            this.U.g((SpannableStringBuilder) bb4Var.c, false);
        }
        la6Var.addView(this.T, zdf.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.P = frameLayout3;
        la6Var.addView(frameLayout3, zdf.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            t3b t3bVar = new t3b(context);
            this.R = t3bVar;
            t3bVar.l(on6.M0(2131752395, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            m7c.W(this.R, j6c.u8, getResourceProvider());
            this.R.setTypeface(cm.o());
            this.P.addView(this.R, zdf.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            jl4 jl4Var = new jl4(context);
            this.Q = jl4Var;
            jl4Var.setTabs(on6.M0(z ? 2131752396 : 2131743268, null), on6.M0(z ? 2131752397 : 2131743269, null));
            this.Q.r = new oi8(this, b2);
            S0();
            this.P.addView(this.Q, zdf.e(-1, 40, 17));
        }
        ti8 ti8Var2 = this.e;
        if (ti8Var2 != null) {
            ti8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                cm.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i = j6c.o8;
        m7c.R(imageView2, j6c.c0(getThemedColor(i), 1, -1), null, m7c.M(i), getResourceProvider());
        this.N.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: pi8
            public final /* synthetic */ qj8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                qj8 qj8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        qj8Var.J0();
                        break;
                    case 1:
                        if (qj8Var.onBackPressed(true)) {
                            qj8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        qj8 qj8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) qj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        qj8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        qj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        qj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        mj1 mj1Var = new mj1(qj8Var2, qj8Var2.getParentActivity(), canvas, (qj8Var2.O.getMeasuredWidth() / 2.0f) + f, (qj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        qj8Var2.b0 = mj1Var;
                        mj1Var.setOnTouchListener(new a72((byte) 13));
                        qj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new nj1(qj8Var2, b5));
                        qj8Var2.d0.addListener(new ra8(qj8Var2, (byte) 5));
                        qj8Var2.d0.setDuration(400L);
                        qj8Var2.d0.setInterpolator(ry3.e);
                        qj8Var2.d0.start();
                        frameLayout22.addView(qj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cm.f3(new p88(qj8Var2, (byte) 15));
                        break;
                }
            }
        });
        nkf.a(this.N);
        this.P.addView(this.N, zdf.e(54, 54, 19));
        bi9 bi9Var = new bi9(R.raw.sun_outline, cm.M(28.0f), cm.M(28.0f), true, null);
        this.X = bi9Var;
        bi9Var.h = true;
        if (this.W) {
            bi9Var.I(35);
            this.X.L(36);
        } else {
            bi9Var.L(0);
            this.X.I(0);
        }
        this.X.d0 = true;
        int v0 = j6c.v0(null, j6c.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        m7c.R(this.O, j6c.c0(getThemedColor(i), 1, -1), null, m7c.M(i), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: pi8
            public final /* synthetic */ qj8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                qj8 qj8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        qj8Var.J0();
                        break;
                    case 1:
                        if (qj8Var.onBackPressed(true)) {
                            qj8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        qj8 qj8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) qj8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        qj8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        qj8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        qj8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        mj1 mj1Var = new mj1(qj8Var2, qj8Var2.getParentActivity(), canvas, (qj8Var2.O.getMeasuredWidth() / 2.0f) + f, (qj8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        qj8Var2.b0 = mj1Var;
                        mj1Var.setOnTouchListener(new a72((byte) 13));
                        qj8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        qj8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new nj1(qj8Var2, b5));
                        qj8Var2.d0.addListener(new ra8(qj8Var2, (byte) 5));
                        qj8Var2.d0.setDuration(400L);
                        qj8Var2.d0.setInterpolator(ry3.e);
                        qj8Var2.d0.start();
                        frameLayout22.addView(qj8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cm.f3(new p88(qj8Var2, (byte) 15));
                        break;
                }
            }
        });
        this.P.addView(this.O, zdf.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        ti8 ti8Var3 = this.e;
        ti8Var3.getClass();
        ti8Var3.a = j6c.u0(j6c.U6, ti8Var3.b);
        ti8Var3.a();
        ti8Var3.invalidate();
        K0();
        L0();
        View view2 = this.fragmentView;
        si8 si8Var = new si8(this, b2);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(view2, si8Var);
        return this.d;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == v18.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == v18.J3) {
                this.h.d();
                this.n.d();
            } else if (i == v18.I3) {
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
    public final xy3 getEdgeToEdgeSupportMode() {
        return xy3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dlf.a(new l20(this, (byte) 12), j6c.X5, j6c.A6, j6c.t6, j6c.c6, j6c.U6, j6c.v6, j6c.j7, j6c.Z5, j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        ti8 ti8Var = this.e;
        return ti8Var == null ? super.isLightStatusBar() : lq2.h(ti8Var.getColor()) > 0.699999988079071d;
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
            String M0 = on6.M0(z2 ? 2131752394 : 2131743267, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(z2 ? 2131752393 : 2131743266, null);
            alertDialog$Builder.g(on6.M0(2131751328, null), new si8(this, (byte) 1));
            alertDialog$Builder.j(on6.M0(2131754201, null), new si8(this, (byte) 2));
            showDialog(eeVar);
            m7c.X((TextView) eeVar.d(-2), j6c.k7, getResourceProvider());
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
        getNotificationCenter().b(this, v18.k5);
        getNotificationCenter().b(this, v18.J3);
        getNotificationCenter().b(this, v18.I3);
        setBulletinDelegate(new f00((byte) 10));
        l47 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = fr1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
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
                    pj4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new j17(mediaDataController, l, (byte) 2));
                    if (ep7.s1(this.currentAccount).K3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new j17(mediaDataController, l, (byte) 2));
        } else {
            boolean z = g31.a;
        }
        if (ep7.s1(this.currentAccount).K3 == null) {
            boolean z2 = g31.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.k5);
        getNotificationCenter().n(this, v18.J3);
        getNotificationCenter().n(this, v18.I3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            R0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(f6c f6cVar) {
        this.s = f6cVar;
    }
}
