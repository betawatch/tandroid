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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class oe8 extends e implements tw7 {
    public final u55 E;
    public final sm0 F;
    public final u55 G;
    public final sm0 H;
    public e I;
    public ks1 J;
    public ImageView K;
    public ImageView L;
    public FrameLayout M;
    public rh4 N;
    public xxa O;
    public FrameLayout P;
    public FrameLayout Q;
    public l61 R;
    public he8 S;
    public boolean T;
    public cd9 U;
    public boolean V;
    public boolean W;
    public boolean X;
    public pi1 Y;
    public float Z;
    public final boolean a;
    public ValueAnimator a0;
    public final r8b b;
    public boolean b0;
    public final r8b c;
    public hx5 c0;
    public bm6 d;
    public final oj9 d0;
    public rd8 e;
    public final oj9 e0;
    public final int f;
    public he8 h;
    public he8 n;
    public boolean r;
    public k0c s;
    public final SparseIntArray w;
    public final eb7 x;
    public final eb7 y;

    public oe8() {
        super(null);
        this.f = bm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = p0c.I.o();
        this.T = o;
        this.b0 = o;
        this.c0 = hx5.e;
        oj9 oj9Var = new oj9(0, false);
        this.d0 = oj9Var;
        oj9 oj9Var2 = new oj9(0, false);
        this.e0 = oj9Var2;
        u55 u55Var = new u55();
        this.E = u55Var;
        sm0 sm0Var = new sm0(u55Var, u55Var, u55Var);
        this.F = sm0Var;
        u55 u55Var2 = new u55();
        this.G = u55Var2;
        sm0 sm0Var2 = new sm0(u55Var2, u55Var2, u55Var2);
        this.H = sm0Var2;
        sm0Var.g = oj9Var;
        sm0Var.f = oj9Var2;
        sm0Var2.g = oj9Var;
        sm0Var2.f = oj9Var2;
        this.a = false;
        a9b.v(this.currentAccount, false).U();
        r8b r8bVar = new r8b(this.currentAccount, 0L, false);
        this.b = r8bVar;
        r8bVar.g(8, false);
        r8bVar.a();
        r8b r8bVar2 = new r8b(this.currentAccount, 0L, false);
        this.c = r8bVar2;
        r8bVar2.g(8, false);
        r8bVar2.f = true;
        r8bVar2.a();
        this.resourceProvider = new zd(this, (byte) 3);
        this.x = new eb7(0, false, false, this.resourceProvider);
        this.y = new eb7(0, false, true, this.resourceProvider);
    }

    public static int A0(int i) {
        return p0c.a(0.5f, (bm.B(i) > 0.2f ? 1 : (bm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
            if (this.h.h == moc.f(f) && this.h.n == moc.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.V = true;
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
                he8 he8Var = this.h;
                int i2 = he8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = he8Var.n;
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
            if (this.n.h == moc.n(f) && this.n.n == moc.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.W = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            TLMethod_account_updateColor tLMethod_account_updateColor2 = new TLMethod_account_updateColor();
            tLMethod_account_updateColor2.for_profile = true;
            f.flags2 |= 512;
            he8 he8Var2 = this.n;
            if (he8Var2.h < 0) {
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
                he8 he8Var3 = this.n;
                int i5 = he8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                he8Var2 = he8Var3;
            }
            if (he8Var2.n != 0) {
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
            if (!F0(f.emoji_status, this.n.r) && (this.n.r != null || qi3.A(f.emoji_status))) {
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
                getMessagesController().x5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new b08(this, arrayList2, (byte) 22));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                pk7 messagesController = getMessagesController();
                messagesController.z4++;
                messagesController.A4++;
                getConnectionsManager().sendRequest((TLMethod_account_updateColor) obj, new ye7(messagesController, (byte) 27));
            }
            getMessagesController().l4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            J0();
        }
        this.X = true;
        xw7 notificationCenter = getNotificationCenter();
        int i9 = pk7.w5;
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
            showDialog(new lv8((e) this, 23, true));
            return;
        }
        he8 G0 = G0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = G0.J;
        he8 he8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (G0 == he8Var) {
                he8Var = this.n;
            }
            if (he8Var.J != null) {
                he8Var.c();
            }
            B0();
            finishFragment();
            J0();
            return;
        }
        if (G0 == he8Var) {
            he8Var = this.n;
        }
        he8Var.c();
        this.r = true;
        this.R.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = G0.J;
        md8 md8Var = new md8(this, b);
        long e = znc.h(this.currentAccount).e();
        jk jkVar = tL_starGiftUnique2.resale_ton_only ? jk.b : jk.a;
        a9b.u(this.currentAccount, jkVar).E(tL_starGiftUnique2, e, null, true, new od8(this, jkVar, tL_starGiftUnique2, e, md8Var));
    }

    public final void D0() {
        this.E.a(getThemedColor(p0c.X5));
        this.P.invalidate();
        this.Q.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((qm0) this.P.getBackground()).updateColors();
        E0();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((qm0) it.next()).updateColors();
        }
    }

    public final void E0() {
        int f = ((double) bm.B(getThemedColor(p0c.X5))) > 0.72d ? fp2.f(0.085f, getThemedColor(p0c.U6), this.e.getColor()) : getThemedColor(p0c.U6);
        this.d.setBackgroundColor(f);
        u55 u55Var = this.G;
        if (u55Var.b != f) {
            u55Var.a(f);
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

    public final he8 G0() {
        ks1 ks1Var = this.J;
        return (ks1Var == null || ks1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void H0(jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, md8 md8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        r5b r5bVar = new r5b(jkVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        t5b t5bVar = new t5b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, r5bVar, this.currentAccount, j, j47.m(tL_starGiftUnique.num, ',', sb), false, new pd8(this, zArr, tL_starGiftUnique, j, md8Var, (byte) 0));
        t5bVar.h.setOnDismissListener(new bg(zArr, md8Var, (byte) 13));
        t5bVar.b();
    }

    public final void I0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, md8 md8Var, r5b r5bVar, r11 r11Var) {
        zArr[0] = true;
        r11Var.d();
        a9b.u(this.currentAccount, r5bVar.a).f(r5bVar.b, tL_starGiftUnique, j, null, true, new ji7(r11Var, md8Var, (byte) 7));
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
        ie8 ie8Var;
        if (this.I != null) {
            boolean z = this.V;
            boolean z2 = this.a;
            if (z) {
                if (this.W) {
                }
                he8 he8Var = this.h;
                if (he8Var.h >= 0) {
                    j41.b0(this.I).M(ie8.a(this.currentAccount, this.h.h), wi6.M0(z2 ? 2131752401 : 2131743233, null)).j();
                } else {
                    if (he8Var.s == null) {
                        return;
                    }
                    j41 b0 = j41.b0(this.I);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = ie8.j;
                    if (!p0c.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        ie8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        ie8Var = new ie8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(ie8Var, wi6.M0(z2 ? 2131752401 : 2131743233, null)).j();
                }
                this.I = null;
            }
            if (this.W) {
                if (this.V) {
                }
                he8 he8Var2 = this.n;
                if (he8Var2.h < 0) {
                    long j = he8Var2.n;
                    e eVar = this.I;
                    if (j != 0) {
                        j41 b02 = j41.b0(eVar);
                        TLRPC.Document e = qm.e(this.currentAccount, this.n.n);
                        String M0 = wi6.M0(z2 ? 2131752286 : 2131743215, null);
                        b02.getClass();
                        i31 i31Var = new i31(b02.X(), b02.c);
                        boolean L4 = fc7.L4(e);
                        fd9 fd9Var = i31Var.a;
                        if (L4) {
                            r1c.s(fd9Var, p0c.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        i31Var.i(e, new String[0]);
                        fd9Var.i();
                        i31Var.b.setText(M0);
                        i31Var.b.setTextSize(1, 14.0f);
                        i31Var.b.setSingleLine(false);
                        i31Var.b.setMaxLines(3);
                        b02.b(i31Var, 2750).j();
                    } else {
                        xu2.u(null, z2 ? 2131752284 : 2131743213, j41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    j41.b0(this.I).M(ie8.c(this.currentAccount, this.n.h), wi6.M0(z2 ? 2131752287 : 2131743216, null)).j();
                }
            }
            this.I = null;
        }
    }

    public final void K0() {
        xxa xxaVar = this.O;
        if (xxaVar != null) {
            xxaVar.setTextColor(getThemedColor(p0c.u8));
        }
        this.h.g();
        this.n.g();
        rd8 rd8Var = this.e;
        if (rd8Var != null) {
            rd8Var.a = p0c.u0(p0c.U6, rd8Var.b);
            rd8Var.a();
            rd8Var.invalidate();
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
                ks1 ks1Var = this.J;
                float a = u7f.a(((ks1Var == null ? 0.0f : ks1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                rh4 rh4Var = this.N;
                int f = fp2.f(a, tabsViewBackgroundColor, getThemedColor(p0c.X5));
                int f2 = fp2.f(a, -1, getThemedColor(p0c.U6));
                int f3 = fp2.f(a, -1, getThemedColor(p0c.t6));
                int f4 = fp2.f(a, tabsViewBackgroundColor, getThemedColor(p0c.A6));
                rh4Var.a.setColor(f);
                rh4Var.b.setColor(f2);
                rh4Var.d = f3;
                rh4Var.e = f4;
                rh4Var.invalidate();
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
        byte b3 = 5;
        bm6 bm6Var = new bm6(b3, context, this);
        this.d = bm6Var;
        this.fragmentView = bm6Var;
        this.h = new he8(this, context, 1);
        this.n = new he8(this, context, 0);
        rd8 rd8Var = new rd8(this, context, this.resourceProvider);
        this.e = rd8Var;
        rd8Var.F = true;
        this.n.j(false);
        final byte b4 = 2;
        this.n.addView(this.e, 2, o6f.e(-1, -2, 55));
        ks1 ks1Var = new ks1(b3, context, this);
        this.J = ks1Var;
        ks1Var.setAdapter(new wo2(this, (byte) 4));
        bm6Var.addView(this.J, o6f.e(-1, -1, xw7.D1));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        this.R = l61Var;
        l61Var.setStateListAnimator(null);
        this.R.f();
        this.R.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: nd8
            public final /* synthetic */ oe8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b2;
                oe8 oe8Var = this.b;
                byte b6 = 1;
                switch (b5) {
                    case 0:
                        oe8Var.C0();
                        break;
                    case 1:
                        if (oe8Var.onBackPressed(true)) {
                            oe8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        oe8 oe8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) oe8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        oe8Var2.L.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        oe8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        oe8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(oe8Var2, oe8Var2.getParentActivity(), canvas, (oe8Var2.L.getMeasuredWidth() / 2.0f) + f, (oe8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        oe8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new s52((byte) 13));
                        oe8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        oe8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(oe8Var2, b6));
                        oe8Var2.a0.addListener(new t58(oe8Var2, (byte) 5));
                        oe8Var2.a0.setDuration(400L);
                        oe8Var2.a0.setInterpolator(fw3.e);
                        oe8Var2.a0.start();
                        frameLayout2.addView(oe8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.g3(new a58(oe8Var2, (byte) 13));
                        break;
                }
            }
        });
        this.P.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        this.P.addView(this.R, o6f.c(-1.0f, -1));
        View view = this.P;
        qm0 c = this.F.c(view, null, false);
        c.q(v7e.j(this.resourceProvider));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        view.setBackground(c);
        cdf.b(this.P, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.addView(this.P, o6f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        ym0 ym0Var = new ym0(this.H.c(this.Q, null, false));
        ym0Var.b(bm.M(40.0f), true);
        ym0Var.H = xw7.w3;
        this.Q.setBackground(ym0Var);
        he8 G0 = G0();
        l61 l61Var2 = this.R;
        if (l61Var2 != null && G0 != null && G0 != this.S) {
            this.S = G0;
            fn4 fn4Var = G0.e;
            l61Var2.i((CharSequence) fn4Var.b, false, true);
            this.R.g((SpannableStringBuilder) fn4Var.c, false);
        }
        bm6Var.addView(this.Q, o6f.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.M = frameLayout3;
        bm6Var.addView(frameLayout3, o6f.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            xxa xxaVar = new xxa(context);
            this.O = xxaVar;
            xxaVar.l(wi6.M0(2131752392, null), false);
            this.O.setEllipsizeByGradient(true);
            this.O.setTextSize(20);
            r1c.W(this.O, p0c.u8, getResourceProvider());
            this.O.setTypeface(bm.o());
            this.M.addView(this.O, o6f.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            rh4 rh4Var = new rh4(context);
            this.N = rh4Var;
            rh4Var.setTabs(wi6.M0(z ? 2131752393 : 2131743223, null), wi6.M0(z ? 2131752394 : 2131743224, null));
            this.N.r = new md8(this, b2);
            L0();
            this.M.addView(this.N, o6f.e(-1, 40, 17));
        }
        rd8 rd8Var2 = this.e;
        if (rd8Var2 != null) {
            rd8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                bm.o3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.K;
        int i = p0c.o8;
        r1c.R(imageView2, p0c.d0(getThemedColor(i), 1, -1), null, r1c.M(i), getResourceProvider());
        this.K.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.K;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.K.setOnClickListener(new View.OnClickListener(this) { // from class: nd8
            public final /* synthetic */ oe8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b;
                oe8 oe8Var = this.b;
                byte b6 = 1;
                switch (b5) {
                    case 0:
                        oe8Var.C0();
                        break;
                    case 1:
                        if (oe8Var.onBackPressed(true)) {
                            oe8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        oe8 oe8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) oe8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        oe8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        oe8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        oe8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(oe8Var2, oe8Var2.getParentActivity(), canvas, (oe8Var2.L.getMeasuredWidth() / 2.0f) + f, (oe8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        oe8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new s52((byte) 13));
                        oe8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        oe8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(oe8Var2, b6));
                        oe8Var2.a0.addListener(new t58(oe8Var2, (byte) 5));
                        oe8Var2.a0.setDuration(400L);
                        oe8Var2.a0.setInterpolator(fw3.e);
                        oe8Var2.a0.start();
                        frameLayout22.addView(oe8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.g3(new a58(oe8Var2, (byte) 13));
                        break;
                }
            }
        });
        cdf.a(this.K);
        this.M.addView(this.K, o6f.e(54, 54, 19));
        cd9 cd9Var = new cd9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
        this.U = cd9Var;
        cd9Var.h = true;
        if (this.T) {
            cd9Var.I(35);
            this.U.L(36);
        } else {
            cd9Var.L(0);
            this.U.I(0);
        }
        this.U.a0 = true;
        int v0 = p0c.v0(null, p0c.D9, false);
        this.U.M(v0, "Sunny");
        this.U.M(v0, "Path 6");
        this.U.M(v0, "Path");
        this.U.M(v0, "Path 5");
        this.U.j();
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setScaleType(scaleType);
        r1c.R(this.L, p0c.d0(getThemedColor(i), 1, -1), null, r1c.M(i), getResourceProvider());
        this.L.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: nd8
            public final /* synthetic */ oe8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b4;
                oe8 oe8Var = this.b;
                byte b6 = 1;
                switch (b5) {
                    case 0:
                        oe8Var.C0();
                        break;
                    case 1:
                        if (oe8Var.onBackPressed(true)) {
                            oe8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        oe8 oe8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) oe8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        oe8Var2.L.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        oe8Var2.L.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        oe8Var2.L.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        pi1 pi1Var = new pi1(oe8Var2, oe8Var2.getParentActivity(), canvas, (oe8Var2.L.getMeasuredWidth() / 2.0f) + f, (oe8Var2.L.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        oe8Var2.Y = pi1Var;
                        pi1Var.setOnTouchListener(new s52((byte) 13));
                        oe8Var2.Z = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        oe8Var2.a0 = ofFloat;
                        ofFloat.addUpdateListener(new qi1(oe8Var2, b6));
                        oe8Var2.a0.addListener(new t58(oe8Var2, (byte) 5));
                        oe8Var2.a0.setDuration(400L);
                        oe8Var2.a0.setInterpolator(fw3.e);
                        oe8Var2.a0.start();
                        frameLayout22.addView(oe8Var2.Y, new ViewGroup.LayoutParams(-1, -1));
                        bm.g3(new a58(oe8Var2, (byte) 13));
                        break;
                }
            }
        });
        this.M.addView(this.L, o6f.e(54, 54, 21));
        this.L.setImageDrawable(this.U);
        rd8 rd8Var3 = this.e;
        rd8Var3.getClass();
        rd8Var3.a = p0c.u0(p0c.U6, rd8Var3.b);
        rd8Var3.a();
        rd8Var3.invalidate();
        D0();
        E0();
        View view2 = this.fragmentView;
        qd8 qd8Var = new qd8(this, b2);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(view2, qd8Var);
        return this.d;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == xw7.n5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == xw7.M3) {
                this.h.d();
                this.n.d();
            } else if (i == xw7.L3) {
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
    public final lw3 getEdgeToEdgeSupportMode() {
        return lw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return sdf.a(new b20(this, (byte) 12), p0c.X5, p0c.A6, p0c.t6, p0c.c6, p0c.U6, p0c.v6, p0c.j7, p0c.Z5, p0c.a6, p0c.I6, p0c.J6, p0c.K6, p0c.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        rd8 rd8Var = this.e;
        return rd8Var == null ? super.isLightStatusBar() : fp2.h(rd8Var.getColor()) > 0.699999988079071d;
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
            String M0 = wi6.M0(z2 ? 2131752391 : 2131743222, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(z2 ? 2131752390 : 2131743221, null);
            alertDialog$Builder.g(wi6.M0(2131751325, null), new qd8(this, (byte) 1));
            alertDialog$Builder.j(wi6.M0(2131754201, null), new qd8(this, (byte) 2));
            showDialog(deVar);
            r1c.X((TextView) deVar.d(-2), p0c.k7, getResourceProvider());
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
        getNotificationCenter().b(this, xw7.n5);
        getNotificationCenter().b(this, xw7.M3);
        getNotificationCenter().b(this, xw7.L3);
        setBulletinDelegate(new a00((byte) 9));
        uz6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences o = xr1.o(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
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
                    zf4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TLMethod_account_getDefaultBackgroundEmojis tLMethod_account_getDefaultBackgroundEmojis = new TLMethod_account_getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(tLMethod_account_getDefaultBackgroundEmojis, new sw6(mediaDataController, o, (byte) 2));
                    if (pk7.u1(this.currentAccount).H3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(tLMethod_account_getDefaultBackgroundEmojis2, new sw6(mediaDataController, o, (byte) 2));
        } else {
            boolean z = l21.a;
        }
        if (pk7.u1(this.currentAccount).H3 == null) {
            boolean z2 = l21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.n5);
        getNotificationCenter().n(this, xw7.M3);
        getNotificationCenter().n(this, xw7.L3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            K0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(k0c k0cVar) {
        this.s = k0cVar;
    }
}
