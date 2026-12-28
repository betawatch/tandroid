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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uc8 extends e implements uv7 {
    public final z65 H;
    public final kn0 I;
    public final z65 J;
    public final kn0 K;
    public e L;
    public ms1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public ni4 Q;
    public hua R;
    public FrameLayout S;
    public FrameLayout T;
    public v61 U;
    public mc8 V;
    public boolean W;
    public pa9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final f5b b;
    public ti1 b0;
    public final f5b c;
    public float c0;
    public sx5 d;
    public ValueAnimator d0;
    public vb8 e;
    public boolean e0;
    public final int f;
    public dx5 f0;
    public final wg9 g0;
    public mc8 h;
    public final wg9 h0;
    public mc8 n;
    public boolean r;
    public wie s;
    public final SparseIntArray w;
    public final x97 x;
    public final x97 y;

    public uc8() {
        super(null);
        this.f = nm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = aje.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = dx5.e;
        wg9 wg9Var = new wg9(0, false);
        this.g0 = wg9Var;
        wg9 wg9Var2 = new wg9(0, false);
        this.h0 = wg9Var2;
        z65 z65Var = new z65();
        this.H = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.I = kn0Var;
        z65 z65Var2 = new z65();
        this.J = z65Var2;
        kn0 kn0Var2 = new kn0(z65Var2, z65Var2, z65Var2);
        this.K = kn0Var2;
        kn0Var.g = wg9Var;
        kn0Var.f = wg9Var2;
        kn0Var2.g = wg9Var;
        kn0Var2.f = wg9Var2;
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
        this.resourceProvider = new ve(this, (byte) 3);
        this.x = new x97(0, false, false, this.resourceProvider);
        this.y = new x97(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        return aje.a(0.5f, (nm.B(i) > 0.2f ? 1 : (nm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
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
            qzc f = getUserConfig().f();
            ArrayList arrayList = new ArrayList();
            if (f.color == null) {
                TLRPC.TL_peerColor tL_peerColor = new TLRPC.TL_peerColor();
                f.color = tL_peerColor;
                tL_peerColor.flags |= 1;
                tL_peerColor.color = (int) (f.id % 7);
            }
            if (this.h.h == n6f.f(f) && this.h.n == n6f.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.Y = true;
            end endVar = new end();
            f.flags2 |= 256;
            f.color.flags |= 1;
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.h.s;
            int i = endVar.flags | 4;
            if (tL_peerColorCollectible2 != null) {
                endVar.flags = i;
                TLRPC.TL_inputPeerColorCollectible tL_inputPeerColorCollectible = new TLRPC.TL_inputPeerColorCollectible();
                endVar.color = tL_inputPeerColorCollectible;
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = this.h.s;
                tL_inputPeerColorCollectible.collectible_id = tL_peerColorCollectible3.collectible_id;
                f.color = tL_peerColorCollectible3;
            } else {
                endVar.flags = i;
                TLRPC.TL_peerColor tL_peerColor2 = new TLRPC.TL_peerColor();
                endVar.color = tL_peerColor2;
                tL_peerColor2.flags |= 1;
                mc8 mc8Var = this.h;
                int i2 = mc8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = mc8Var.n;
                if (j2 != 0) {
                    endVar.flags |= 1;
                    peerColor3.flags = i3 | 3;
                    tL_peerColor2.flags |= 2;
                    peerColor3.background_emoji_id = j2;
                    tL_peerColor2.background_emoji_id = j2;
                } else {
                    peerColor3.flags = i4 & (-3);
                    peerColor3.background_emoji_id = 0L;
                }
            }
            arrayList.add(endVar);
            if (this.n.h == n6f.n(f) && this.n.n == n6f.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.Z = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            end endVar2 = new end();
            endVar2.for_profile = true;
            f.flags2 |= 512;
            mc8 mc8Var2 = this.n;
            if (mc8Var2.h < 0) {
                peerColor = f.profile_color;
                peerColor.flags &= -2;
            } else {
                TLRPC.PeerColor peerColor4 = endVar2.color;
                if (peerColor4 == null) {
                    endVar2.flags |= 4;
                    peerColor4 = new TLRPC.TL_peerColor();
                    endVar2.color = peerColor4;
                }
                peerColor4.flags |= 1;
                mc8 mc8Var3 = this.n;
                int i5 = mc8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                mc8Var2 = mc8Var3;
            }
            if (mc8Var2.n != 0) {
                int i6 = endVar2.flags;
                endVar2.flags = i6 | 1;
                peerColor.flags |= 2;
                TLRPC.PeerColor peerColor6 = endVar2.color;
                if (peerColor6 == null) {
                    endVar2.flags = i6 | 5;
                    peerColor6 = new TLRPC.TL_peerColor();
                    endVar2.color = peerColor6;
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
            arrayList.add(endVar2);
            if (!M0(f.emoji_status, this.n.r) && (this.n.r != null || fj3.A(f.emoji_status))) {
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
                getMessagesController().B5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new wu7(this, arrayList2, (byte) 29));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                gj7 messagesController = getMessagesController();
                messagesController.D4++;
                messagesController.E4++;
                getConnectionsManager().sendRequest((end) obj, new ld7(messagesController, (byte) 27));
            }
            getMessagesController().p4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            Q0();
        }
        this.a0 = true;
        yv7 notificationCenter = getNotificationCenter();
        int i9 = gj7.A5;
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
            showDialog(new lt8((e) this, 23, true));
            return;
        }
        mc8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        mc8 mc8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (N0 == mc8Var) {
                mc8Var = this.n;
            }
            if (mc8Var.M != null) {
                mc8Var.c();
            }
            I0();
            finishFragment();
            Q0();
            return;
        }
        if (N0 == mc8Var) {
            mc8Var = this.n;
        }
        mc8Var.c();
        this.r = true;
        this.U.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
        qb8 qb8Var = new qb8(this, b);
        long e = b6f.h(this.currentAccount).e();
        vk vkVar = tL_starGiftUnique2.resale_ton_only ? vk.b : vk.a;
        o5b.u(this.currentAccount, vkVar).E(tL_starGiftUnique2, e, null, true, new sb8(this, vkVar, tL_starGiftUnique2, e, qb8Var));
    }

    public final void K0() {
        this.H.a(getThemedColor(aje.X5));
        this.S.invalidate();
        this.T.invalidate();
        this.h.x.invalidate();
        this.h.y.invalidate();
        this.n.x.invalidate();
        this.h.b.invalidate();
        this.n.b.invalidate();
        ((in0) this.S.getBackground()).updateColors();
        L0();
        Iterator it = this.h0.iterator();
        while (it.hasNext()) {
            ((in0) it.next()).updateColors();
        }
    }

    public final void L0() {
        int f = ((double) nm.B(getThemedColor(aje.X5))) > 0.72d ? ro2.f(0.085f, getThemedColor(aje.U6), this.e.getColor()) : getThemedColor(aje.U6);
        this.d.setBackgroundColor(f);
        z65 z65Var = this.J;
        if (z65Var.b != f) {
            z65Var.a(f);
            Iterator it = this.h0.iterator();
            while (it.hasNext()) {
                ((in0) it.next()).updateColors();
            }
            Iterator it2 = this.g0.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).invalidate();
            }
        }
    }

    public final mc8 N0() {
        ms1 ms1Var = this.M;
        return (ms1Var == null || ms1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void O0(vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, qb8 qb8Var, afd afdVar) {
        if (afdVar == null) {
            return;
        }
        f2b f2bVar = new f2b(vkVar, afdVar);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        h2b h2bVar = new h2b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, f2bVar, this.currentAccount, j, ss6.m(tL_starGiftUnique.num, ',', sb), false, new tb8(this, zArr, tL_starGiftUnique, j, qb8Var, (byte) 0));
        h2bVar.h.setOnDismissListener(new yg(zArr, qb8Var, (byte) 13));
        h2bVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, qb8 qb8Var, f2b f2bVar, d21 d21Var) {
        zArr[0] = true;
        d21Var.d();
        o5b.u(this.currentAccount, f2bVar.a).f(f2bVar.b, tL_starGiftUnique, j, null, true, new yf7(d21Var, qb8Var, (byte) 9));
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
        nc8 nc8Var;
        if (this.L != null) {
            boolean z = this.Y;
            boolean z2 = this.a;
            if (z) {
                if (this.Z) {
                }
                mc8 mc8Var = this.h;
                if (mc8Var.h >= 0) {
                    u41.b0(this.L).M(nc8.a(this.currentAccount, this.h.h), ki6.M0(z2 ? 2131752369 : 2131743205, null)).j();
                } else {
                    if (mc8Var.s == null) {
                        return;
                    }
                    u41 b0 = u41.b0(this.L);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = nc8.j;
                    if (!aje.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        nc8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        nc8Var = new nc8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(nc8Var, ki6.M0(z2 ? 2131752369 : 2131743205, null)).j();
                }
                this.L = null;
            }
            if (this.Z) {
                if (this.Y) {
                }
                mc8 mc8Var2 = this.n;
                if (mc8Var2.h < 0) {
                    long j = mc8Var2.n;
                    e eVar = this.L;
                    if (j != 0) {
                        u41 b02 = u41.b0(eVar);
                        TLRPC.Document e = cn.e(this.currentAccount, this.n.n);
                        String M0 = ki6.M0(z2 ? 2131752254 : 2131743187, null);
                        b02.getClass();
                        u31 u31Var = new u31(b02.X(), b02.c);
                        boolean O4 = xa7.O4(e);
                        sa9 sa9Var = u31Var.a;
                        if (O4) {
                            cke.s(sa9Var, aje.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        u31Var.i(e, new String[0]);
                        sa9Var.i();
                        u31Var.b.setText(M0);
                        u31Var.b.setTextSize(1, 14.0f);
                        u31Var.b.setSingleLine(false);
                        u31Var.b.setMaxLines(3);
                        b02.b(u31Var, 2750).j();
                    } else {
                        du2.v(null, z2 ? 2131752252 : 2131743185, u41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    u41.b0(this.L).M(nc8.c(this.currentAccount, this.n.h), ki6.M0(z2 ? 2131752255 : 2131743188, null)).j();
                }
            }
            this.L = null;
        }
    }

    public final void R0() {
        hua huaVar = this.R;
        if (huaVar != null) {
            huaVar.setTextColor(getThemedColor(aje.u8));
        }
        this.h.g();
        this.n.g();
        vb8 vb8Var = this.e;
        if (vb8Var != null) {
            vb8Var.a = aje.u0(aje.U6, vb8Var.b);
            vb8Var.a();
            vb8Var.invalidate();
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
                ms1 ms1Var = this.M;
                float a = trh.a(((ms1Var == null ? 0.0f : ms1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                ni4 ni4Var = this.Q;
                int f = ro2.f(a, tabsViewBackgroundColor, getThemedColor(aje.X5));
                int f2 = ro2.f(a, -1, getThemedColor(aje.U6));
                int f3 = ro2.f(a, -1, getThemedColor(aje.t6));
                int f4 = ro2.f(a, tabsViewBackgroundColor, getThemedColor(aje.A6));
                ni4Var.a.setColor(f);
                ni4Var.b.setColor(f2);
                ni4Var.d = f3;
                ni4Var.e = f4;
                ni4Var.invalidate();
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
        sx5 sx5Var = new sx5((byte) 9, context, this);
        this.d = sx5Var;
        this.fragmentView = sx5Var;
        this.h = new mc8(this, context, 1);
        this.n = new mc8(this, context, 0);
        vb8 vb8Var = new vb8(this, context, this.resourceProvider);
        this.e = vb8Var;
        vb8Var.I = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, nqh.e(-1, -2, 55));
        ms1 ms1Var = new ms1((byte) 6, context, this);
        this.M = ms1Var;
        ms1Var.setAdapter(new io2(this, (byte) 4));
        sx5Var.addView(this.M, nqh.e(-1, -1, yv7.D1));
        v61 v61Var = new v61(getResourceProvider(), context, true);
        this.U = v61Var;
        v61Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: rb8
            public final /* synthetic */ uc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                uc8 uc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        uc8Var.J0();
                        break;
                    case 1:
                        if (uc8Var.onBackPressed(true)) {
                            uc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        uc8 uc8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) uc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        uc8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        uc8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ti1 ti1Var = new ti1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.O.getMeasuredWidth() / 2.0f) + f, (uc8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.b0 = ti1Var;
                        ti1Var.setOnTouchListener(new q52((byte) 13));
                        uc8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ui1(uc8Var2, b5));
                        uc8Var2.d0.addListener(new gx7(uc8Var2, (byte) 8));
                        uc8Var2.d0.setDuration(400L);
                        uc8Var2.d0.setInterpolator(sw3.e);
                        uc8Var2.d0.start();
                        frameLayout2.addView(uc8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new su7(uc8Var2, (byte) 23));
                        break;
                }
            }
        });
        this.S.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.S.addView(this.U, nqh.c(-1.0f, -1));
        View view = this.S;
        in0 c = this.I.c(view, null, false);
        c.q(ksg.j(this.resourceProvider));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        view.setBackground(c);
        cxh.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.addView(this.S, nqh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(this.K.c(this.T, null, false));
        rn0Var.b(nm.M(40.0f), true);
        rn0Var.K = yv7.w3;
        this.T.setBackground(rn0Var);
        mc8 N0 = N0();
        v61 v61Var2 = this.U;
        if (v61Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            jf4 jf4Var = N0.e;
            v61Var2.i((CharSequence) jf4Var.b, false, true);
            this.U.g((SpannableStringBuilder) jf4Var.c, false);
        }
        sx5Var.addView(this.T, nqh.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.P = frameLayout3;
        sx5Var.addView(frameLayout3, nqh.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            hua huaVar = new hua(context);
            this.R = huaVar;
            huaVar.l(ki6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            cke.W(this.R, aje.u8, getResourceProvider());
            this.R.setTypeface(nm.o());
            this.P.addView(this.R, nqh.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            ni4 ni4Var = new ni4(context);
            this.Q = ni4Var;
            ni4Var.setTabs(ki6.M0(z ? 2131752361 : 2131743195, null), ki6.M0(z ? 2131752362 : 2131743196, null));
            this.Q.r = new qb8(this, b2);
            S0();
            this.P.addView(this.Q, nqh.e(-1, 40, 17));
        }
        vb8 vb8Var2 = this.e;
        if (vb8Var2 != null) {
            vb8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                nm.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i = aje.o8;
        cke.R(imageView2, aje.d0(getThemedColor(i), 1, -1), null, cke.M(i), getResourceProvider());
        this.N.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: rb8
            public final /* synthetic */ uc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                uc8 uc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        uc8Var.J0();
                        break;
                    case 1:
                        if (uc8Var.onBackPressed(true)) {
                            uc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        uc8 uc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) uc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        uc8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        uc8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ti1 ti1Var = new ti1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.O.getMeasuredWidth() / 2.0f) + f, (uc8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.b0 = ti1Var;
                        ti1Var.setOnTouchListener(new q52((byte) 13));
                        uc8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ui1(uc8Var2, b5));
                        uc8Var2.d0.addListener(new gx7(uc8Var2, (byte) 8));
                        uc8Var2.d0.setDuration(400L);
                        uc8Var2.d0.setInterpolator(sw3.e);
                        uc8Var2.d0.start();
                        frameLayout22.addView(uc8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new su7(uc8Var2, (byte) 23));
                        break;
                }
            }
        });
        cxh.a(this.N);
        this.P.addView(this.N, nqh.e(54, 54, 19));
        pa9 pa9Var = new pa9(R.raw.sun_outline, nm.M(28.0f), nm.M(28.0f), true, null);
        this.X = pa9Var;
        pa9Var.h = true;
        if (this.W) {
            pa9Var.I(35);
            this.X.L(36);
        } else {
            pa9Var.L(0);
            this.X.I(0);
        }
        this.X.d0 = true;
        int v0 = aje.v0(null, aje.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        cke.R(this.O, aje.d0(getThemedColor(i), 1, -1), null, cke.M(i), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: rb8
            public final /* synthetic */ uc8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                uc8 uc8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        uc8Var.J0();
                        break;
                    case 1:
                        if (uc8Var.onBackPressed(true)) {
                            uc8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        uc8 uc8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) uc8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        uc8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        uc8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        uc8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ti1 ti1Var = new ti1(uc8Var2, uc8Var2.getParentActivity(), canvas, (uc8Var2.O.getMeasuredWidth() / 2.0f) + f, (uc8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        uc8Var2.b0 = ti1Var;
                        ti1Var.setOnTouchListener(new q52((byte) 13));
                        uc8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        uc8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new ui1(uc8Var2, b5));
                        uc8Var2.d0.addListener(new gx7(uc8Var2, (byte) 8));
                        uc8Var2.d0.setDuration(400L);
                        uc8Var2.d0.setInterpolator(sw3.e);
                        uc8Var2.d0.start();
                        frameLayout22.addView(uc8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new su7(uc8Var2, (byte) 23));
                        break;
                }
            }
        });
        this.P.addView(this.O, nqh.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        vb8 vb8Var3 = this.e;
        vb8Var3.getClass();
        vb8Var3.a = aje.u0(aje.U6, vb8Var3.b);
        vb8Var3.a();
        vb8Var3.invalidate();
        K0();
        L0();
        View view2 = this.fragmentView;
        ub8 ub8Var = new ub8(this, b2);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(view2, ub8Var);
        return this.d;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == yv7.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == yv7.M3) {
                this.h.d();
                this.n.d();
            } else if (i == yv7.L3) {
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
    public final yw3 getEdgeToEdgeSupportMode() {
        return yw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 12), aje.X5, aje.A6, aje.t6, aje.c6, aje.U6, aje.v6, aje.j7, aje.Z5, aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        vb8 vb8Var = this.e;
        return vb8Var == null ? super.isLightStatusBar() : ro2.h(vb8Var.getColor()) > 0.699999988079071d;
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
            String M0 = ki6.M0(z2 ? 2131752359 : 2131743194, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(z2 ? 2131752358 : 2131743193, null);
            alertDialog$Builder.g(ki6.M0(2131751292, null), new ub8(this, (byte) 1));
            alertDialog$Builder.j(ki6.M0(2131754169, null), new ub8(this, (byte) 2));
            showDialog(zeVar);
            cke.X((TextView) zeVar.d(-2), aje.k7, getResourceProvider());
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
        jzb jzbVar;
        Throwable th;
        getNotificationCenter().b(this, yv7.o5);
        getNotificationCenter().b(this, yv7.M3);
        getNotificationCenter().b(this, yv7.L3);
        setBulletinDelegate(new o00((byte) 9));
        sy6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = mq1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        jzb jzbVar2 = null;
        String string = l.getString("replyicons", null);
        long j = l.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                jzbVar = (jzb) izb.a(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.R1 = jzbVar;
                } catch (Throwable th2) {
                    th = th2;
                    tg4.g(th, true);
                    jzbVar2 = jzbVar;
                    if (jzbVar2 != null) {
                    }
                    qkd qkdVar = new qkd();
                    if (jzbVar2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(qkdVar, new rv6(mediaDataController, l, (byte) 2));
                    if (gj7.w1(this.currentAccount).K3 == null) {
                    }
                    return super.onFragmentCreate();
                }
            } catch (Throwable th3) {
                jzbVar = null;
                th = th3;
            }
            jzbVar2 = jzbVar;
        }
        if (jzbVar2 != null || System.currentTimeMillis() - j > 86400000) {
            qkd qkdVar2 = new qkd();
            if (jzbVar2 != null) {
                qkdVar2.hash = jzbVar2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(qkdVar2, new rv6(mediaDataController, l, (byte) 2));
        } else {
            boolean z = y21.a;
        }
        if (gj7.w1(this.currentAccount).K3 == null) {
            boolean z2 = y21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.o5);
        getNotificationCenter().n(this, yv7.M3);
        getNotificationCenter().n(this, yv7.L3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            R0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(wie wieVar) {
        this.s = wieVar;
    }
}
