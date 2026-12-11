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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sb8 extends e implements nu7 {
    public final s45 E;
    public final tm0 F;
    public final s45 G;
    public final tm0 H;
    public e I;
    public rs1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public eh4 N;
    public kua O;
    public FrameLayout P;
    public FrameLayout Q;
    public l61 R;
    public lb8 S;
    public boolean T;
    public z99 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public pi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final f5b b;
    public boolean b0;
    public final f5b c;
    public xv5 c0;
    public u76 d;
    public final lg9 d0;
    public ua8 e;
    public final lg9 e0;
    public final int f;
    public lb8 h;
    public lb8 n;
    public boolean r;
    public ewb s;
    public final SparseIntArray w;
    public final b97 x;
    public final b97 y;

    public sb8() {
        super(null);
        this.f = am.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = jwb.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = xv5.e;
        lg9 lg9Var = new lg9(0, false);
        this.d0 = lg9Var;
        lg9 lg9Var2 = new lg9(0, false);
        this.e0 = lg9Var2;
        s45 s45Var = new s45();
        this.E = s45Var;
        tm0 tm0Var = new tm0(s45Var, s45Var, s45Var);
        this.F = tm0Var;
        s45 s45Var2 = new s45();
        this.G = s45Var2;
        tm0 tm0Var2 = new tm0(s45Var2, s45Var2, s45Var2);
        this.H = tm0Var2;
        tm0Var.g = lg9Var;
        tm0Var.f = lg9Var2;
        tm0Var2.g = lg9Var;
        tm0Var2.f = lg9Var2;
        this.a = false;
        o5b.v(this.currentAccount, false).U();
        f5b f5bVar = new f5b(this.currentAccount, 0L, false);
        this.b = f5bVar;
        f5bVar.g(8, false);
        f5bVar.a();
        f5b f5bVar2 = new f5b(this.currentAccount, 0L, false);
        this.c = f5bVar2;
        f5bVar2.g(8, false);
        f5bVar2.f = true;
        f5bVar2.a();
        this.resourceProvider = new yd(this, (byte) 3);
        this.x = new b97(0, false, false, this.resourceProvider);
        this.y = new b97(0, false, true, this.resourceProvider);
    }

    public static int A0(int i) {
        return jwb.a(0.5f, (am.B(i) > 0.2f ? 1 : (am.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
            if (this.h.h == rjc.f(f) && this.h.n == rjc.g(f)) {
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
                lb8 lb8Var = this.h;
                int i2 = lb8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = lb8Var.n;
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
            if (this.n.h == rjc.n(f) && this.n.n == rjc.m(f)) {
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
            lb8 lb8Var2 = this.n;
            if (lb8Var2.h < 0) {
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
                lb8 lb8Var3 = this.n;
                int i5 = lb8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                lb8Var2 = lb8Var3;
            }
            if (lb8Var2.n != 0) {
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
            if (!F0(f.emoji_status, this.n.r) && (this.n.r != null || fi3.A(f.emoji_status))) {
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
                getMessagesController().v5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new m38(this, arrayList2, (byte) 16));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                li7 messagesController = getMessagesController();
                messagesController.z4++;
                messagesController.A4++;
                getConnectionsManager().sendRequest((TL_account.updateColor) obj, new wc7(messagesController, (byte) 26));
            }
            getMessagesController().j4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            J0();
        }
        this.X = true;
        ru7 notificationCenter = getNotificationCenter();
        int i9 = li7.w5;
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
            showDialog(new os8((e) this, 23, true));
            return;
        }
        lb8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        lb8 lb8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (G0 == lb8Var) {
                lb8Var = this.n;
            }
            if (lb8Var.J != null) {
                lb8Var.c();
            }
            B0();
            finishFragment();
            J0();
            return;
        }
        if (G0 == lb8Var) {
            lb8Var = this.n;
        }
        lb8Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
        pa8 pa8Var = new pa8(this, b);
        long e = djc.h(this.currentAccount).e();
        ik ikVar = tL_starGiftUnique2.resale_ton_only ? ik.b : ik.a;
        o5b.u(this.currentAccount, ikVar).E(tL_starGiftUnique2, e, null, true, new ra8(this, ikVar, tL_starGiftUnique2, e, pa8Var));
    }

    public final void D0() {
        this.E.a(getThemedColor(jwb.d6));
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
        int f = ((double) am.B(getThemedColor(jwb.d6))) > 0.72d ? vo2.f(0.085f, getThemedColor(jwb.a7), this.e.getColor()) : getThemedColor(jwb.a7);
        this.d.setBackgroundColor(f);
        s45 s45Var = this.G;
        if (s45Var.b != f) {
            s45Var.a(f);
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

    public final lb8 G0() {
        rs1 rs1Var = this.J;
        return (rs1Var == null || rs1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void H0(ik ikVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, pa8 pa8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        f2b f2bVar = new f2b(ikVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        h2b h2bVar = new h2b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, f2bVar, this.currentAccount, j, xz6.m(tL_starGiftUnique.num, ',', sb), false, new sa8(this, zArr, tL_starGiftUnique, j, pa8Var, (byte) 0));
        h2bVar.h.setOnDismissListener(new ag(zArr, pa8Var, (byte) 13));
        h2bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, pa8 pa8Var, f2b f2bVar, u11 u11Var) {
        zArr[0] = true;
        u11Var.d();
        o5b.u(this.currentAccount, f2bVar.a).f(f2bVar.b, tL_starGiftUnique, j, null, true, new yf7(u11Var, pa8Var, (byte) 7));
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
        mb8 mb8Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                lb8 lb8Var = this.h;
                if (lb8Var.h >= 0) {
                    m41.b0(this.I).M(mb8.a(this.currentAccount, this.h.h), jh6.M0(z2 ? 2131752404 : 2131743330, null)).j();
                } else {
                    if (lb8Var.s == null) {
                        return;
                    }
                    m41 b0 = m41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = mb8.j;
                    if (!jwb.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        mb8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        mb8Var = new mb8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(mb8Var, jh6.M0(z2 ? 2131752404 : 2131743330, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                lb8 lb8Var2 = this.n;
                if (lb8Var2.h < 0) {
                    long j = lb8Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        m41 b02 = m41.b0(eVar);
                        TLRPC.Document e = pm.e(this.currentAccount, this.n.n);
                        String M0 = jh6.M0(z2 ? 2131752289 : 2131743312, null);
                        b02.getClass();
                        l31 l31Var = new l31(b02.X(), b02.c);
                        boolean C4 = ca7.C4(e);
                        ca9 ca9Var = l31Var.a;
                        if (C4) {
                            hxb.s(ca9Var, jwb.wj, null, PorterDuff.Mode.SRC_IN);
                        }
                        l31Var.i(e, new String[0]);
                        ca9Var.i();
                        l31Var.b.setText(M0);
                        l31Var.b.setTextSize(1, 14.0f);
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(3);
                        b02.b(l31Var, 2750).j();
                    } else {
                        ku2.u(null, z2 ? 2131752287 : 2131743310, m41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    m41.b0(this.I).M(mb8.c(this.currentAccount, this.n.h), jh6.M0(z2 ? 2131752290 : 2131743313, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void K0() {
        kua kuaVar = this.O;
        if (kuaVar != null) {
            kuaVar.setTextColor(getThemedColor(jwb.A8));
        }
        this.h.g();
        this.n.g();
        ua8 ua8Var = this.e;
        if (ua8Var != null) {
            ua8Var.a = jwb.w0(jwb.a7, ua8Var.b);
            ua8Var.a();
            ua8Var.invalidate();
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
                float a = i2f.a(((rs1Var == null ? 0.0f : rs1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                eh4 eh4Var = this.N;
                int f = vo2.f(a, tabsViewBackgroundColor, getThemedColor(jwb.d6));
                int f2 = vo2.f(a, -1, getThemedColor(jwb.a7));
                int f3 = vo2.f(a, -1, getThemedColor(jwb.z6));
                int f4 = vo2.f(a, tabsViewBackgroundColor, getThemedColor(jwb.G6));
                eh4Var.a.setColor(f);
                eh4Var.b.setColor(f2);
                eh4Var.d = f3;
                eh4Var.e = f4;
                eh4Var.invalidate();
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
        u76 u76Var = new u76((byte) 6, context, this);
        this.d = u76Var;
        this.fragmentView = u76Var;
        this.h = new lb8(this, context, 1);
        this.n = new lb8(this, context, 0);
        ua8 ua8Var = new ua8(this, context, this.resourceProvider);
        this.e = ua8Var;
        ua8Var.F = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, b1f.e(-1, -2, 55));
        rs1 rs1Var = new rs1((byte) 5, context, this);
        this.J = rs1Var;
        rs1Var.setAdapter(new mo2(this, (byte) 4));
        u76Var.addView(this.J, b1f.e(-1, -1, ru7.D1));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        this.R = l61Var;
        l61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: qa8
            public final /* synthetic */ sb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                sb8 sb8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        sb8Var.C0();
                        break;
                    case 1:
                        if (sb8Var.onBackPressed(true)) {
                            sb8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        sb8 sb8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) sb8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        sb8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        sb8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        sb8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(sb8Var2, sb8Var2.getParentActivity(), canvas, (sb8Var2.L.getMeasuredWidth() / 2.0f) + f, (sb8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        sb8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new y52((byte) 13));
                        sb8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sb8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(sb8Var2, b5));
                        sb8Var2.a0.addListener(new j48(sb8Var2, (byte) 4));
                        sb8Var2.a0.setDuration(400L);
                        sb8Var2.a0.setInterpolator(nv3.e);
                        sb8Var2.a0.start();
                        frameLayout2.addView(sb8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        am.f3(new w48(sb8Var2, (byte) 11));
                        break;
                }
            }
        });
        this.P.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        this.P.addView(this.R, b1f.c(-1.0f, -1));
        View view = this.P;
        rm0 c = this.F.c(view, null, false);
        c.q(o2e.j(this.resourceProvider));
        c.s(am.M(28.0f));
        c.r(am.M(5.0f));
        view.setBackground(c);
        n7f.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, b1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        an0 an0Var = new an0(this.H.c(this.Q, null, false));
        an0Var.b(am.M(40.0f), true);
        an0Var.H = ru7.w3;
        this.Q.setBackground(an0Var);
        lb8 G0 = G0();
        l61 l61Var2 = this.R;
        if (l61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            bq4 bq4Var = G0.e;
            l61Var2.i((CharSequence) bq4Var.b, false, true);
            this.R.g((SpannableStringBuilder) bq4Var.c, false);
        }
        u76Var.addView(this.Q, b1f.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        u76Var.addView(frameLayout3, b1f.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            kua kuaVar = new kua(context);
            this.O = kuaVar;
            kuaVar.l(jh6.M0(2131752395, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            hxb.W(this.O, jwb.A8, getResourceProvider());
            this.O.setTypeface(am.o());
            this.M.addView(this.O, b1f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            eh4 eh4Var = new eh4(context);
            this.N = eh4Var;
            eh4Var.setTabs(jh6.M0(z ? 2131752396 : 2131743320, null), jh6.M0(z ? 2131752397 : 2131743321, null));
            this.N.r = new pa8(this, b2);
            L0();
            this.M.addView(this.N, b1f.e(-1, 40, 17));
        }
        ua8 ua8Var2 = this.e;
        if (ua8Var2 != null) {
            ua8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                am.n3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = jwb.u8;
        hxb.R(imageView2, jwb.f0(getThemedColor(i), 1, -1), null, hxb.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: qa8
            public final /* synthetic */ sb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                sb8 sb8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        sb8Var.C0();
                        break;
                    case 1:
                        if (sb8Var.onBackPressed(true)) {
                            sb8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        sb8 sb8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) sb8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        sb8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        sb8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        sb8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(sb8Var2, sb8Var2.getParentActivity(), canvas, (sb8Var2.L.getMeasuredWidth() / 2.0f) + f, (sb8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        sb8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new y52((byte) 13));
                        sb8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sb8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(sb8Var2, b5));
                        sb8Var2.a0.addListener(new j48(sb8Var2, (byte) 4));
                        sb8Var2.a0.setDuration(400L);
                        sb8Var2.a0.setInterpolator(nv3.e);
                        sb8Var2.a0.start();
                        frameLayout22.addView(sb8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        am.f3(new w48(sb8Var2, (byte) 11));
                        break;
                }
            }
        });
        n7f.a(this.K);
        this.M.addView(this.K, b1f.e(54, 54, 19));
        z99 z99Var = new z99(R.raw.sun_outline, am.M(28.0f), am.M(28.0f), true, null);
        this.U = z99Var;
        z99Var.h = true;
        if (this.T) {
            z99Var.I(35);
            this.U.L(36);
        } else {
            z99Var.L(0);
            this.U.I(0);
        }
        this.U.a0 = true;
        int x0 = jwb.x0(null, jwb.J9, false);
        this.U.M(x0, "Sunny");
        this.U.M(x0, "Path 6");
        this.U.M(x0, "Path");
        this.U.M(x0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        hxb.R(this.L, jwb.f0(getThemedColor(i), 1, -1), null, hxb.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: qa8
            public final /* synthetic */ sb8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                sb8 sb8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        sb8Var.C0();
                        break;
                    case 1:
                        if (sb8Var.onBackPressed(true)) {
                            sb8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        sb8 sb8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) sb8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        sb8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        sb8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        sb8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + am.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(sb8Var2, sb8Var2.getParentActivity(), canvas, (sb8Var2.L.getMeasuredWidth() / 2.0f) + f, (sb8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        sb8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new y52((byte) 13));
                        sb8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        sb8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(sb8Var2, b5));
                        sb8Var2.a0.addListener(new j48(sb8Var2, (byte) 4));
                        sb8Var2.a0.setDuration(400L);
                        sb8Var2.a0.setInterpolator(nv3.e);
                        sb8Var2.a0.start();
                        frameLayout22.addView(sb8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        am.f3(new w48(sb8Var2, (byte) 11));
                        break;
                }
            }
        });
        this.M.addView(this.L, b1f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        ua8 ua8Var3 = this.e;
        ua8Var3.getClass();
        ua8Var3.a = jwb.w0(jwb.a7, ua8Var3.b);
        ua8Var3.a();
        ua8Var3.invalidate();
        D0();
        E0();
        View view2 = this.fragmentView;
        ta8 ta8Var = new ta8(this, b2);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(view2, ta8Var);
        return this.d;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ru7.k5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ru7.J3) {
                this.h.d();
                this.n.d();
            } else if (i == ru7.I3) {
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
    public final tv3 getEdgeToEdgeSupportMode() {
        return tv3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 12), jwb.d6, jwb.G6, jwb.z6, jwb.i6, jwb.a7, jwb.B6, jwb.p7, jwb.f6, jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        ua8 ua8Var = this.e;
        return ua8Var == null ? super.isLightStatusBar() : vo2.h(ua8Var.getColor()) > 0.699999988079071d;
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
            String M0 = jh6.M0(z2 ? 2131752394 : 2131743319, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(z2 ? 2131752393 : 2131743318, null);
            alertDialog$Builder.g(jh6.M0(2131751328, null), new ta8(this, (byte) 1));
            alertDialog$Builder.j(jh6.M0(2131754201, null), new ta8(this, (byte) 2));
            showDialog(ceVar);
            hxb.X((TextView) ceVar.d(-2), jwb.q7, getResourceProvider());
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
        getNotificationCenter().b(this, ru7.k5);
        getNotificationCenter().b(this, ru7.J3);
        getNotificationCenter().b(this, ru7.I3);
        setBulletinDelegate(new yz((byte) 10));
        rx6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences m = kq1.m(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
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
                    lf4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TL_account.getDefaultBackgroundEmojis getdefaultbackgroundemojis = new TL_account.getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis, new pu6(mediaDataController, m, (byte) 2));
                    if (li7.s1(this.currentAccount).H3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(getdefaultbackgroundemojis2, new pu6(mediaDataController, m, (byte) 2));
        } else {
            boolean z = o21.a;
        }
        if (li7.s1(this.currentAccount).H3 == null) {
            boolean z2 = o21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.k5);
        getNotificationCenter().n(this, ru7.J3);
        getNotificationCenter().n(this, ru7.I3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            K0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ewb ewbVar) {
        this.s = ewbVar;
    }
}
