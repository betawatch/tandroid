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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ck8 extends e implements r28 {
    public final fb5 H;
    public final jo0 I;
    public final fb5 J;
    public final jo0 K;
    public e L;
    public eu1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public lm4 Q;
    public q4b R;
    public FrameLayout S;
    public FrameLayout T;
    public d81 U;
    public vj8 V;
    public boolean W;
    public vi9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final qfb b;
    public ik1 b0;
    public final qfb c;
    public float c0;
    public ff6 d;
    public ValueAnimator d0;
    public ej8 e;
    public boolean e0;
    public final int f;
    public x26 f0;
    public final hp9 g0;
    public vj8 h;
    public final hp9 h0;
    public vj8 n;
    public boolean r;
    public z6c s;
    public final SparseIntArray w;
    public final qg7 x;
    public final qg7 y;

    public ck8() {
        super(null);
        this.f = cn.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = d7c.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = x26.e;
        hp9 hp9Var = new hp9(0, false);
        this.g0 = hp9Var;
        hp9 hp9Var2 = new hp9(0, false);
        this.h0 = hp9Var2;
        fb5 fb5Var = new fb5();
        this.H = fb5Var;
        jo0 jo0Var = new jo0(fb5Var, fb5Var, fb5Var);
        this.I = jo0Var;
        fb5 fb5Var2 = new fb5();
        this.J = fb5Var2;
        jo0 jo0Var2 = new jo0(fb5Var2, fb5Var2, fb5Var2);
        this.K = jo0Var2;
        jo0Var.g = hp9Var;
        jo0Var.f = hp9Var2;
        jo0Var2.g = hp9Var;
        jo0Var2.f = hp9Var2;
        this.a = false;
        zfb.v(this.currentAccount, false).U();
        qfb qfbVar = new qfb(this.currentAccount, 0L, false);
        this.b = qfbVar;
        qfbVar.g(8, false);
        qfbVar.a();
        qfb qfbVar2 = new qfb(this.currentAccount, 0L, false);
        this.c = qfbVar2;
        qfbVar2.g(8, false);
        qfbVar2.f = true;
        qfbVar2.a();
        this.resourceProvider = new af(this, (byte) 3);
        this.x = new qg7(0, false, false, this.resourceProvider);
        this.y = new qg7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        return d7c.a(0.5f, (cn.B(i) > 0.2f ? 1 : (cn.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
            if (this.h.h == lvc.f(f) && this.h.n == lvc.g(f)) {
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
                vj8 vj8Var = this.h;
                int i2 = vj8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = vj8Var.n;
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
            if (this.n.h == lvc.n(f) && this.n.n == lvc.m(f)) {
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
            vj8 vj8Var2 = this.n;
            if (vj8Var2.h < 0) {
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
                vj8 vj8Var3 = this.n;
                int i5 = vj8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                vj8Var2 = vj8Var3;
            }
            if (vj8Var2.n != 0) {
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
            if (!M0(f.emoji_status, this.n.r) && (this.n.r != null || im3.A(f.emoji_status))) {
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
                getMessagesController().A5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new t18(this, arrayList2, (byte) 29));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                cq7 messagesController = getMessagesController();
                messagesController.D4++;
                messagesController.E4++;
                getConnectionsManager().sendRequest((TLMethod_account_updateColor) obj, new kk7(messagesController, (byte) 27));
            }
            getMessagesController().o4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            Q0();
        }
        this.a0 = true;
        v28 notificationCenter = getNotificationCenter();
        int i9 = cq7.A5;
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
            showDialog(new a19((e) this, 23, true));
            return;
        }
        vj8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        vj8 vj8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (N0 == vj8Var) {
                vj8Var = this.n;
            }
            if (vj8Var.M != null) {
                vj8Var.c();
            }
            I0();
            finishFragment();
            Q0();
            return;
        }
        if (N0 == vj8Var) {
            vj8Var = this.n;
        }
        vj8Var.c();
        this.r = true;
        this.U.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
        zi8 zi8Var = new zi8(this, b);
        long e = yuc.h(this.currentAccount).e();
        kl klVar = tL_starGiftUnique2.resale_ton_only ? kl.b : kl.a;
        zfb.u(this.currentAccount, klVar).E(tL_starGiftUnique2, e, null, true, new bj8(this, klVar, tL_starGiftUnique2, e, zi8Var));
    }

    public final void K0() {
        this.H.a(getThemedColor(d7c.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((ho0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((ho0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int f = ((double) cn.B(getThemedColor(d7c.X5))) > 0.72d ? mr2.f(0.085f, getThemedColor(d7c.U6), this.e.getColor()) : getThemedColor(d7c.U6);
        this.d.setBackgroundColor(f);
        fb5 fb5Var = this.J;
        if (fb5Var.b != f) {
            fb5Var.a(f);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((ho0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final vj8 N0() {
        eu1 eu1Var = this.M;
        return (eu1Var == null || eu1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void O0(kl klVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, zi8 zi8Var, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        if (tL_payments_paymentFormStarGift == null) {
            return;
        }
        qcb qcbVar = new qcb(klVar, tL_payments_paymentFormStarGift);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        scb scbVar = new scb(getParentActivity(), this.resourceProvider, tL_starGiftUnique, qcbVar, this.currentAccount, j, jz6.l(tL_starGiftUnique.num, ',', sb), false, new cj8(this, zArr, tL_starGiftUnique, j, zi8Var, (byte) 0));
        scbVar.h.setOnDismissListener(new ch(zArr, zi8Var, (byte) 13));
        scbVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, zi8 zi8Var, qcb qcbVar, j31 j31Var) {
        zArr[0] = true;
        j31Var.d();
        zfb.u(this.currentAccount, qcbVar.a).f(qcbVar.b, tL_starGiftUnique, j, null, true, new ym7(j31Var, zi8Var, (byte) 9));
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
        wj8 wj8Var;
        if (this.L != null) {
            boolean z = this.Y;
            boolean z2 = this.a;
            if (z) {
                if (this.Z) {
                }
                vj8 vj8Var = this.h;
                if (vj8Var.h >= 0) {
                    b61.b0(this.L).M(wj8.a(this.currentAccount, this.h.h), uo6.M0(z2 ? 2131752369 : 2131743205, null)).j();
                } else {
                    if (vj8Var.s == null) {
                        return;
                    }
                    b61 b0 = b61.b0(this.L);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = wj8.j;
                    if (!d7c.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        wj8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        wj8Var = new wj8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(wj8Var, uo6.M0(z2 ? 2131752369 : 2131743205, null)).j();
                }
                this.L = null;
            }
            if (this.Z) {
                if (this.Y) {
                }
                vj8 vj8Var2 = this.n;
                if (vj8Var2.h < 0) {
                    long j = vj8Var2.n;
                    e eVar = this.L;
                    if (j != 0) {
                        b61 b02 = b61.b0(eVar);
                        TLRPC.Document e = rn.e(this.currentAccount, this.n.n);
                        String M0 = uo6.M0(z2 ? 2131752254 : 2131743187, null);
                        b02.getClass();
                        b51 b51Var = new b51(b02.X(), b02.c);
                        boolean N4 = qh7.N4(e);
                        yi9 yi9Var = b51Var.a;
                        if (N4) {
                            f8c.s(yi9Var, d7c.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        b51Var.i(e, new String[0]);
                        yi9Var.i();
                        b51Var.b.setText(M0);
                        b51Var.b.setTextSize(1, 14.0f);
                        b51Var.b.setSingleLine(false);
                        b51Var.b.setMaxLines(3);
                        b02.b(b51Var, 2750).j();
                    } else {
                        yw2.v(null, z2 ? 2131752252 : 2131743185, b61.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    b61.b0(this.L).M(wj8.c(this.currentAccount, this.n.h), uo6.M0(z2 ? 2131752255 : 2131743188, null)).j();
                }
            }
            this.L = null;
        }
    }

    public final void R0() {
        q4b q4bVar = this.R;
        if (q4bVar != null) {
            q4bVar.setTextColor(getThemedColor(d7c.u8));
        }
        this.h.g();
        this.n.g();
        ej8 ej8Var = this.e;
        if (ej8Var != null) {
            ej8Var.a = d7c.u0(d7c.U6, ej8Var.b);
            ej8Var.a();
            ej8Var.invalidate();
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
                eu1 eu1Var = this.M;
                float a = igf.a(((eu1Var == null ? 0.0f : eu1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                lm4 lm4Var = this.Q;
                int f = mr2.f(a, tabsViewBackgroundColor, getThemedColor(d7c.X5));
                int f2 = mr2.f(a, -1, getThemedColor(d7c.U6));
                int f3 = mr2.f(a, -1, getThemedColor(d7c.t6));
                int f4 = mr2.f(a, tabsViewBackgroundColor, getThemedColor(d7c.A6));
                lm4Var.a.setColor(f);
                lm4Var.b.setColor(f2);
                lm4Var.d = f3;
                lm4Var.e = f4;
                lm4Var.invalidate();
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
        ff6 ff6Var = new ff6((byte) 6, context, this);
        this.d = ff6Var;
        this.fragmentView = ff6Var;
        this.h = new vj8(this, context, 1);
        this.n = new vj8(this, context, 0);
        ej8 ej8Var = new ej8(this, context, this.resourceProvider);
        this.e = ej8Var;
        ej8Var.I = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, eff.e(-1, -2, 55));
        eu1 eu1Var = new eu1((byte) 5, context, this);
        this.M = eu1Var;
        eu1Var.setAdapter(new dr2(this, (byte) 4));
        ff6Var.addView(this.M, eff.e(-1, -1, v28.D1));
        d81 d81Var = new d81(getResourceProvider(), context, true);
        this.U = d81Var;
        d81Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: aj8
            public final /* synthetic */ ck8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                ck8 ck8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ck8Var.J0();
                        break;
                    case 1:
                        if (ck8Var.onBackPressed(true)) {
                            ck8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ck8 ck8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) ck8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ck8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        ck8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ck8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ik1 ik1Var = new ik1(ck8Var2, ck8Var2.getParentActivity(), canvas, (ck8Var2.O.getMeasuredWidth() / 2.0f) + f, (ck8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ck8Var2.b0 = ik1Var;
                        ik1Var.setOnTouchListener(new v72((byte) 13));
                        ck8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ck8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new jk1(ck8Var2, b5));
                        ck8Var2.d0.addListener(new a58(ck8Var2, (byte) 7));
                        ck8Var2.d0.setDuration(400L);
                        ck8Var2.d0.setInterpolator(xz3.e);
                        ck8Var2.d0.start();
                        frameLayout2.addView(ck8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new p18(ck8Var2, (byte) 23));
                        break;
                }
            }
        });
        this.S.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        this.S.addView(this.U, eff.c(-1.0f, -1));
        View view = this.S;
        ho0 c = this.I.c(view, null, false);
        c.q(che.j(this.resourceProvider));
        c.s(cn.M(28.0f));
        c.r(cn.M(5.0f));
        view.setBackground(c);
        slf.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.addView(this.S, eff.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        qo0 qo0Var = new qo0(this.K.c(this.T, null, false));
        qo0Var.b(cn.M(40.0f), true);
        qo0Var.K = v28.w3;
        this.T.setBackground(qo0Var);
        vj8 N0 = N0();
        d81 d81Var2 = this.U;
        if (d81Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            yi4 yi4Var = N0.e;
            d81Var2.i((CharSequence) yi4Var.b, false, true);
            this.U.g((SpannableStringBuilder) yi4Var.c, false);
        }
        ff6Var.addView(this.T, eff.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.P = frameLayout3;
        ff6Var.addView(frameLayout3, eff.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            q4b q4bVar = new q4b(context);
            this.R = q4bVar;
            q4bVar.l(uo6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            f8c.W(this.R, d7c.u8, getResourceProvider());
            this.R.setTypeface(cn.o());
            this.P.addView(this.R, eff.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            lm4 lm4Var = new lm4(context);
            this.Q = lm4Var;
            lm4Var.setTabs(uo6.M0(z ? 2131752361 : 2131743195, null), uo6.M0(z ? 2131752362 : 2131743196, null));
            this.Q.r = new zi8(this, b2);
            S0();
            this.P.addView(this.Q, eff.e(-1, 40, 17));
        }
        ej8 ej8Var2 = this.e;
        if (ej8Var2 != null) {
            ej8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                cn.o3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i = d7c.o8;
        f8c.R(imageView2, d7c.d0(getThemedColor(i), 1, -1), null, f8c.M(i), getResourceProvider());
        this.N.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: aj8
            public final /* synthetic */ ck8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                ck8 ck8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ck8Var.J0();
                        break;
                    case 1:
                        if (ck8Var.onBackPressed(true)) {
                            ck8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ck8 ck8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ck8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ck8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ck8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ck8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ik1 ik1Var = new ik1(ck8Var2, ck8Var2.getParentActivity(), canvas, (ck8Var2.O.getMeasuredWidth() / 2.0f) + f, (ck8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ck8Var2.b0 = ik1Var;
                        ik1Var.setOnTouchListener(new v72((byte) 13));
                        ck8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ck8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new jk1(ck8Var2, b5));
                        ck8Var2.d0.addListener(new a58(ck8Var2, (byte) 7));
                        ck8Var2.d0.setDuration(400L);
                        ck8Var2.d0.setInterpolator(xz3.e);
                        ck8Var2.d0.start();
                        frameLayout22.addView(ck8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new p18(ck8Var2, (byte) 23));
                        break;
                }
            }
        });
        slf.a(this.N);
        this.P.addView(this.N, eff.e(54, 54, 19));
        vi9 vi9Var = new vi9(R.raw.sun_outline, cn.M(28.0f), cn.M(28.0f), true, null);
        this.X = vi9Var;
        vi9Var.h = true;
        if (this.W) {
            vi9Var.I(35);
            this.X.L(36);
        } else {
            vi9Var.L(0);
            this.X.I(0);
        }
        this.X.d0 = true;
        int v0 = d7c.v0(null, d7c.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        f8c.R(this.O, d7c.d0(getThemedColor(i), 1, -1), null, f8c.M(i), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: aj8
            public final /* synthetic */ ck8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                ck8 ck8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ck8Var.J0();
                        break;
                    case 1:
                        if (ck8Var.onBackPressed(true)) {
                            ck8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ck8 ck8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ck8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ck8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ck8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ck8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ik1 ik1Var = new ik1(ck8Var2, ck8Var2.getParentActivity(), canvas, (ck8Var2.O.getMeasuredWidth() / 2.0f) + f, (ck8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ck8Var2.b0 = ik1Var;
                        ik1Var.setOnTouchListener(new v72((byte) 13));
                        ck8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ck8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new jk1(ck8Var2, b5));
                        ck8Var2.d0.addListener(new a58(ck8Var2, (byte) 7));
                        ck8Var2.d0.setDuration(400L);
                        ck8Var2.d0.setInterpolator(xz3.e);
                        ck8Var2.d0.start();
                        frameLayout22.addView(ck8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        cn.g3(new p18(ck8Var2, (byte) 23));
                        break;
                }
            }
        });
        this.P.addView(this.O, eff.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        ej8 ej8Var3 = this.e;
        ej8Var3.getClass();
        ej8Var3.a = d7c.u0(d7c.U6, ej8Var3.b);
        ej8Var3.a();
        ej8Var3.invalidate();
        K0();
        L0();
        View view2 = this.fragmentView;
        dj8 dj8Var = new dj8(this, b2);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(view2, dj8Var);
        return this.d;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == v28.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == v28.M3) {
                this.h.d();
                this.n.d();
            } else if (i == v28.L3) {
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
    public final d04 getEdgeToEdgeSupportMode() {
        return d04.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return jmf.a(new m30(this, (byte) 12), d7c.X5, d7c.A6, d7c.t6, d7c.c6, d7c.U6, d7c.v6, d7c.j7, d7c.Z5, d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        ej8 ej8Var = this.e;
        return ej8Var == null ? super.isLightStatusBar() : mr2.h(ej8Var.getColor()) > 0.699999988079071d;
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
            String M0 = uo6.M0(z2 ? 2131752359 : 2131743194, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(z2 ? 2131752358 : 2131743193, null);
            alertDialog$Builder.g(uo6.M0(2131751292, null), new dj8(this, (byte) 1));
            alertDialog$Builder.j(uo6.M0(2131754169, null), new dj8(this, (byte) 2));
            showDialog(efVar);
            f8c.X((TextView) efVar.d(-2), d7c.k7, getResourceProvider());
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
        getNotificationCenter().b(this, v28.o5);
        getNotificationCenter().b(this, v28.M3);
        getNotificationCenter().b(this, v28.L3);
        setBulletinDelegate(new f10((byte) 9));
        i57 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = bs1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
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
                    rk4.g(th, true);
                    tL_emojiList2 = tL_emojiList;
                    if (tL_emojiList2 != null) {
                    }
                    TLMethod_account_getDefaultBackgroundEmojis tLMethod_account_getDefaultBackgroundEmojis = new TLMethod_account_getDefaultBackgroundEmojis();
                    if (tL_emojiList2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(tLMethod_account_getDefaultBackgroundEmojis, new h27(mediaDataController, l, (byte) 2));
                    if (cq7.w1(this.currentAccount).K3 == null) {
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
            mediaDataController.getConnectionsManager().sendRequest(tLMethod_account_getDefaultBackgroundEmojis2, new h27(mediaDataController, l, (byte) 2));
        } else {
            boolean z = e41.a;
        }
        if (cq7.w1(this.currentAccount).K3 == null) {
            boolean z2 = e41.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.o5);
        getNotificationCenter().n(this, v28.M3);
        getNotificationCenter().n(this, v28.L3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            R0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(z6c z6cVar) {
        this.s = z6cVar;
    }
}
