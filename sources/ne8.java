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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ne8 extends e implements ax7 {
    public final a75 H;
    public final kn0 I;
    public final a75 J;
    public final kn0 K;
    public e L;
    public os1 M;
    public ImageView N;
    public ImageView O;
    public FrameLayout P;
    public oi4 Q;
    public bwa R;
    public FrameLayout S;
    public FrameLayout T;
    public w61 U;
    public fe8 V;
    public boolean W;
    public ic9 X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public boolean a0;
    public final y6b b;
    public ui1 b0;
    public final y6b c;
    public float c0;
    public tx5 d;
    public ValueAnimator d0;
    public pd8 e;
    public boolean e0;
    public final int f;
    public ex5 f0;
    public final oi9 g0;
    public fe8 h;
    public final oi9 h0;
    public fe8 n;
    public boolean r;
    public ule s;
    public final SparseIntArray w;
    public final db7 x;
    public final db7 y;

    public ne8() {
        super(null);
        this.f = nm.M(6.0f);
        this.w = new SparseIntArray();
        boolean o = yle.I.o();
        this.W = o;
        this.e0 = o;
        this.f0 = ex5.e;
        oi9 oi9Var = new oi9(0, false);
        this.g0 = oi9Var;
        oi9 oi9Var2 = new oi9(0, false);
        this.h0 = oi9Var2;
        a75 a75Var = new a75();
        this.H = a75Var;
        kn0 kn0Var = new kn0(a75Var, a75Var, a75Var);
        this.I = kn0Var;
        a75 a75Var2 = new a75();
        this.J = a75Var2;
        kn0 kn0Var2 = new kn0(a75Var2, a75Var2, a75Var2);
        this.K = kn0Var2;
        kn0Var.g = oi9Var;
        kn0Var.f = oi9Var2;
        kn0Var2.g = oi9Var;
        kn0Var2.f = oi9Var2;
        this.a = false;
        h7b.v(this.currentAccount, false).U();
        y6b y6bVar = new y6b(this.currentAccount, 0L, false);
        this.b = y6bVar;
        y6bVar.g(8, false);
        y6bVar.a();
        y6b y6bVar2 = new y6b(this.currentAccount, 0L, false);
        this.c = y6bVar2;
        y6bVar2.g(8, false);
        y6bVar2.f = true;
        y6bVar2.a();
        this.resourceProvider = new ve(this, (byte) 3);
        this.x = new db7(0, false, false, this.resourceProvider);
        this.y = new db7(0, false, true, this.resourceProvider);
    }

    public static int H0(int i) {
        return yle.a(0.5f, (nm.B(i) > 0.2f ? 1 : (nm.B(i) == 0.2f ? 0 : -1)) < 0 ? 0.28f : -0.28f, i);
    }

    public static boolean M0(TLRPC.EmojiStatus emojiStatus, TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible) {
        if (tL_emojiStatusCollectible == emojiStatus) {
            return true;
        }
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        return (tL_emojiStatusCollectible != null) == z && tL_emojiStatusCollectible != null && z && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_emojiStatusCollectible.collectible_id;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (r6 != (r11 instanceof org.telegram.tgnet.TLRPC.TL_peerColorCollectible ? r11.collectible_id : 0)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x010c, code lost:
    
        if (r6 != (r11 instanceof org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible ? ((org.telegram.tgnet.TLRPC.TL_emojiStatusCollectible) r11).collectible_id : 0)) goto L47;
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
            k2d f = getUserConfig().f();
            ArrayList arrayList = new ArrayList();
            if (f.color == null) {
                TLRPC.TL_peerColor tL_peerColor = new TLRPC.TL_peerColor();
                f.color = tL_peerColor;
                tL_peerColor.flags |= 1;
                tL_peerColor.color = (int) (f.id % 7);
            }
            byte b = 4;
            if (this.h.h == faf.f(f) && this.h.n == faf.g(f)) {
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                long j = tL_peerColorCollectible == null ? 0L : tL_peerColorCollectible.collectible_id;
                TLRPC.PeerColor peerColor2 = f.color;
            }
            this.Y = true;
            zpd zpdVar = new zpd();
            f.flags2 |= 256;
            f.color.flags |= 1;
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.h.s;
            int i = zpdVar.flags | 4;
            if (tL_peerColorCollectible2 != null) {
                zpdVar.flags = i;
                TLRPC.TL_inputPeerColorCollectible tL_inputPeerColorCollectible = new TLRPC.TL_inputPeerColorCollectible();
                zpdVar.color = tL_inputPeerColorCollectible;
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = this.h.s;
                tL_inputPeerColorCollectible.collectible_id = tL_peerColorCollectible3.collectible_id;
                f.color = tL_peerColorCollectible3;
            } else {
                zpdVar.flags = i;
                TLRPC.TL_peerColor tL_peerColor2 = new TLRPC.TL_peerColor();
                zpdVar.color = tL_peerColor2;
                tL_peerColor2.flags |= 1;
                fe8 fe8Var = this.h;
                int i2 = fe8Var.h;
                tL_peerColor2.color = i2;
                TLRPC.PeerColor peerColor3 = f.color;
                int i3 = peerColor3.flags;
                int i4 = i3 | 1;
                peerColor3.flags = i4;
                peerColor3.color = i2;
                long j2 = fe8Var.n;
                if (j2 != 0) {
                    zpdVar.flags |= 1;
                    peerColor3.flags = i3 | 3;
                    tL_peerColor2.flags |= 2;
                    peerColor3.background_emoji_id = j2;
                    tL_peerColor2.background_emoji_id = j2;
                } else {
                    peerColor3.flags = i4 & (-3);
                    peerColor3.background_emoji_id = 0L;
                }
            }
            arrayList.add(zpdVar);
            if (this.n.h == faf.n(f) && this.n.n == faf.m(f)) {
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.n.r;
                long j3 = tL_emojiStatusCollectible == null ? 0L : tL_emojiStatusCollectible.collectible_id;
                TLRPC.EmojiStatus emojiStatus = f.emoji_status;
            }
            this.Z = true;
            if (f.profile_color == null) {
                f.profile_color = new TLRPC.TL_peerColor();
            }
            zpd zpdVar2 = new zpd();
            zpdVar2.for_profile = true;
            f.flags2 |= 512;
            fe8 fe8Var2 = this.n;
            if (fe8Var2.h < 0) {
                peerColor = f.profile_color;
                peerColor.flags &= -2;
            } else {
                TLRPC.PeerColor peerColor4 = zpdVar2.color;
                if (peerColor4 == null) {
                    zpdVar2.flags |= 4;
                    peerColor4 = new TLRPC.TL_peerColor();
                    zpdVar2.color = peerColor4;
                }
                peerColor4.flags |= 1;
                fe8 fe8Var3 = this.n;
                int i5 = fe8Var3.h;
                peerColor4.color = i5;
                TLRPC.PeerColor peerColor5 = f.profile_color;
                peerColor5.flags |= 1;
                peerColor5.color = i5;
                peerColor = peerColor5;
                fe8Var2 = fe8Var3;
            }
            if (fe8Var2.n != 0) {
                int i6 = zpdVar2.flags;
                zpdVar2.flags = i6 | 1;
                peerColor.flags |= 2;
                TLRPC.PeerColor peerColor6 = zpdVar2.color;
                if (peerColor6 == null) {
                    zpdVar2.flags = i6 | 5;
                    peerColor6 = new TLRPC.TL_peerColor();
                    zpdVar2.color = peerColor6;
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
            arrayList.add(zpdVar2);
            if (!M0(f.emoji_status, this.n.r) && (this.n.r != null || gj3.A(f.emoji_status))) {
                ?? tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.n.r;
                if (tL_emojiStatusCollectible2 != null) {
                    long j5 = tL_emojiStatusCollectible2.collectible_id;
                    for (int i7 = 0; i7 < this.n.p0.size(); i7++) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.n.p0.get(i7);
                        if (tL_starGiftUnique.id == j5) {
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
                getMessagesController().z5(0L, emojiStatus2, tL_starGiftUnique, arrayList2.isEmpty() ? null : new oc8(this, arrayList2, b));
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                mk7 messagesController = getMessagesController();
                messagesController.D4++;
                messagesController.E4++;
                getConnectionsManager().sendRequest((zpd) obj, new re7(messagesController, (byte) 27));
            }
            getMessagesController().n4(f, false, false);
            getUserConfig().u(true);
            finishFragment();
            Q0();
        }
        this.a0 = true;
        ex7 notificationCenter = getNotificationCenter();
        int i9 = mk7.A5;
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
            showDialog(new dv8((e) this, 23, true));
            return;
        }
        fe8 N0 = N0();
        TL_stars.TL_starGiftUnique tL_starGiftUnique = N0.M;
        fe8 fe8Var = this.h;
        if (tL_starGiftUnique == null) {
            if (N0 == fe8Var) {
                fe8Var = this.n;
            }
            if (fe8Var.M != null) {
                fe8Var.c();
            }
            I0();
            finishFragment();
            Q0();
            return;
        }
        if (N0 == fe8Var) {
            fe8Var = this.n;
        }
        fe8Var.c();
        this.r = true;
        this.U.setLoading(true);
        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = N0.M;
        kd8 kd8Var = new kd8(this, b);
        long e = t9f.h(this.currentAccount).e();
        vk vkVar = tL_starGiftUnique2.resale_ton_only ? vk.b : vk.a;
        h7b.u(this.currentAccount, vkVar).E(tL_starGiftUnique2, e, null, true, new md8(this, vkVar, tL_starGiftUnique2, e, kd8Var));
    }

    public final void K0() {
        this.H.a(getThemedColor(yle.X5));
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
        int f = ((double) nm.B(getThemedColor(yle.X5))) > 0.72d ? so2.f(0.085f, getThemedColor(yle.U6), this.e.getColor()) : getThemedColor(yle.U6);
        this.d.setBackgroundColor(f);
        a75 a75Var = this.J;
        if (a75Var.b != f) {
            a75Var.a(f);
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

    public final fe8 N0() {
        os1 os1Var = this.M;
        return (os1Var == null || os1Var.getPositionAnimated() < 0.5f) ? this.n : this.h;
    }

    public final void O0(vk vkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, kd8 kd8Var, uhd uhdVar) {
        if (uhdVar == null) {
            return;
        }
        y3b y3bVar = new y3b(vkVar, uhdVar);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        boolean[] zArr = new boolean[1];
        a4b a4bVar = new a4b(getParentActivity(), this.resourceProvider, tL_starGiftUnique, y3bVar, this.currentAccount, j, zt6.m(tL_starGiftUnique.num, ',', sb), false, new nd8(this, zArr, tL_starGiftUnique, j, kd8Var, (byte) 0));
        a4bVar.h.setOnDismissListener(new yg(zArr, kd8Var, (byte) 13));
        a4bVar.b();
    }

    public final void P0(boolean[] zArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, kd8 kd8Var, y3b y3bVar, e21 e21Var) {
        zArr[0] = true;
        e21Var.d();
        h7b.u(this.currentAccount, y3bVar.a).f(y3bVar.b, tL_starGiftUnique, j, null, true, new fh7(e21Var, kd8Var, (byte) 9));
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
        ge8 ge8Var;
        if (this.L != null) {
            boolean z = this.Y;
            boolean z2 = this.a;
            if (z) {
                if (this.Z) {
                }
                fe8 fe8Var = this.h;
                if (fe8Var.h >= 0) {
                    v41.b0(this.L).M(ge8.a(this.currentAccount, this.h.h), fj6.M0(z2 ? 2131752369 : 2131743171, null)).j();
                } else {
                    if (fe8Var.s == null) {
                        return;
                    }
                    v41 b0 = v41.b0(this.L);
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = this.h.s;
                    int i = ge8.j;
                    if (!yle.I.o() || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    if (arrayList == null || arrayList.isEmpty()) {
                        ge8Var = null;
                    } else {
                        int intValue = arrayList.get(0).intValue() | (-16777216);
                        ge8Var = new ge8(intValue, arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue, arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue, tL_peerColorCollectible.gift_emoji_id);
                    }
                    b0.M(ge8Var, fj6.M0(z2 ? 2131752369 : 2131743171, null)).j();
                }
                this.L = null;
            }
            if (this.Z) {
                if (this.Y) {
                }
                fe8 fe8Var2 = this.n;
                if (fe8Var2.h < 0) {
                    long j = fe8Var2.n;
                    e eVar = this.L;
                    if (j != 0) {
                        v41 b02 = v41.b0(eVar);
                        TLRPC.Document e = cn.e(this.currentAccount, this.n.n);
                        String M0 = fj6.M0(z2 ? 2131752254 : 2131743153, null);
                        b02.getClass();
                        v31 v31Var = new v31(b02.X(), b02.c);
                        boolean P4 = dc7.P4(e);
                        lc9 lc9Var = v31Var.a;
                        if (P4) {
                            ane.s(lc9Var, yle.qj, null, PorterDuff.Mode.SRC_IN);
                        }
                        v31Var.i(e, new String[0]);
                        lc9Var.i();
                        v31Var.b.setText(M0);
                        v31Var.b.setTextSize(1, 14.0f);
                        v31Var.b.setSingleLine(false);
                        v31Var.b.setMaxLines(3);
                        b02.b(v31Var, 2750).j();
                    } else {
                        eu2.v(null, z2 ? 2131752252 : 2131743151, v41.b0(eVar), R.raw.contact_check, 36);
                    }
                } else {
                    v41.b0(this.L).M(ge8.c(this.currentAccount, this.n.h), fj6.M0(z2 ? 2131752255 : 2131743154, null)).j();
                }
            }
            this.L = null;
        }
    }

    public final void R0() {
        bwa bwaVar = this.R;
        if (bwaVar != null) {
            bwaVar.setTextColor(getThemedColor(yle.u8));
        }
        this.h.g();
        this.n.g();
        pd8 pd8Var = this.e;
        if (pd8Var != null) {
            pd8Var.a = yle.u0(yle.U6, pd8Var.b);
            pd8Var.a();
            pd8Var.invalidate();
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
                os1 os1Var = this.M;
                float a = mvh.a(((os1Var == null ? 0.0f : os1Var.getPositionAnimated()) - 0.333333f) / 0.333333f, 0.0f, 1.0f);
                oi4 oi4Var = this.Q;
                int f = so2.f(a, tabsViewBackgroundColor, getThemedColor(yle.X5));
                int f2 = so2.f(a, -1, getThemedColor(yle.U6));
                int f3 = so2.f(a, -1, getThemedColor(yle.t6));
                int f4 = so2.f(a, tabsViewBackgroundColor, getThemedColor(yle.A6));
                oi4Var.a.setColor(f);
                oi4Var.b.setColor(f2);
                oi4Var.d = f3;
                oi4Var.e = f4;
                oi4Var.invalidate();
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
        tx5 tx5Var = new tx5((byte) 9, context, this);
        this.d = tx5Var;
        this.fragmentView = tx5Var;
        this.h = new fe8(this, context, 1);
        this.n = new fe8(this, context, 0);
        pd8 pd8Var = new pd8(this, context, this.resourceProvider);
        this.e = pd8Var;
        pd8Var.I = true;
        this.n.j(false);
        final byte b3 = 2;
        this.n.addView(this.e, 2, euh.e(-1, -2, 55));
        os1 os1Var = new os1((byte) 6, context, this);
        this.M = os1Var;
        os1Var.setAdapter(new jo2(this, (byte) 4));
        tx5Var.addView(this.M, euh.e(-1, -1, ex7.D1));
        w61 w61Var = new w61(getResourceProvider(), context, true);
        this.U = w61Var;
        w61Var.setStateListAnimator(null);
        this.U.f();
        this.U.d.r(true, true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ld8
            public final /* synthetic */ ne8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                ne8 ne8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ne8Var.J0();
                        break;
                    case 1:
                        if (ne8Var.onBackPressed(true)) {
                            ne8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ne8 ne8Var2 = this.b;
                        FrameLayout frameLayout2 = (FrameLayout) ne8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ne8Var2.O.setAlpha(0.0f);
                        frameLayout2.draw(canvas);
                        ne8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ne8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ui1 ui1Var = new ui1(ne8Var2, ne8Var2.getParentActivity(), canvas, (ne8Var2.O.getMeasuredWidth() / 2.0f) + f, (ne8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ne8Var2.b0 = ui1Var;
                        ui1Var.setOnTouchListener(new r52((byte) 13));
                        ne8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ne8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(ne8Var2, b5));
                        ne8Var2.d0.addListener(new my7(ne8Var2, (byte) 8));
                        ne8Var2.d0.setDuration(400L);
                        ne8Var2.d0.setInterpolator(tw3.e);
                        ne8Var2.d0.start();
                        frameLayout2.addView(ne8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new kv7(ne8Var2, (byte) 25));
                        break;
                }
            }
        });
        this.S.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.S.addView(this.U, euh.c(-1.0f, -1));
        View view = this.S;
        in0 c = this.I.c(view, null, false);
        c.q(awg.j(this.resourceProvider));
        c.s(nm.M(28.0f));
        c.r(nm.M(5.0f));
        view.setBackground(c);
        u0i.b(this.S, 0.02f, 1.5f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.addView(this.S, euh.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        rn0 rn0Var = new rn0(this.K.c(this.T, null, false));
        rn0Var.b(nm.M(40.0f), true);
        rn0Var.K = ex7.w3;
        this.T.setBackground(rn0Var);
        fe8 N0 = N0();
        w61 w61Var2 = this.U;
        if (w61Var2 != null && N0 != null && N0 != this.V) {
            this.V = N0;
            kf4 kf4Var = N0.e;
            w61Var2.i((CharSequence) kf4Var.b, false, true);
            this.U.g((SpannableStringBuilder) kf4Var.c, false);
        }
        tx5Var.addView(this.T, euh.e(-1, -2, 80));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.P = frameLayout3;
        tx5Var.addView(frameLayout3, euh.e(-1, -2, 55));
        boolean z = this.a;
        if (z) {
            bwa bwaVar = new bwa(context);
            this.R = bwaVar;
            bwaVar.l(fj6.M0(2131752360, null), false);
            this.R.setEllipsizeByGradient(true);
            this.R.setTextSize(20);
            ane.W(this.R, yle.u8, getResourceProvider());
            this.R.setTypeface(nm.o());
            this.P.addView(this.R, euh.d(-2, -2.0f, 19, 72.0f, 0.0f, 72.0f, 0.0f));
        } else {
            oi4 oi4Var = new oi4(context);
            this.Q = oi4Var;
            oi4Var.setTabs(fj6.M0(z ? 2131752361 : 2131743161, null), fj6.M0(z ? 2131752362 : 2131743162, null));
            this.Q.r = new kd8(this, b2);
            S0();
            this.P.addView(this.Q, euh.e(-1, 40, 17));
        }
        pd8 pd8Var2 = this.e;
        if (pd8Var2 != null) {
            pd8Var2.setProgressToGradient(1.0f);
            if (getParentActivity() != null) {
                nm.p3(getParentActivity(), isLightStatusBar());
            }
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.N;
        int i = yle.o8;
        ane.R(imageView2, yle.d0(getThemedColor(i), 1, -1), null, ane.M(i), getResourceProvider());
        this.N.setImageResource(R.drawable.ic_ab_back);
        ImageView imageView3 = this.N;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: ld8
            public final /* synthetic */ ne8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                ne8 ne8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ne8Var.J0();
                        break;
                    case 1:
                        if (ne8Var.onBackPressed(true)) {
                            ne8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ne8 ne8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ne8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ne8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ne8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ne8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ui1 ui1Var = new ui1(ne8Var2, ne8Var2.getParentActivity(), canvas, (ne8Var2.O.getMeasuredWidth() / 2.0f) + f, (ne8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ne8Var2.b0 = ui1Var;
                        ui1Var.setOnTouchListener(new r52((byte) 13));
                        ne8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ne8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(ne8Var2, b5));
                        ne8Var2.d0.addListener(new my7(ne8Var2, (byte) 8));
                        ne8Var2.d0.setDuration(400L);
                        ne8Var2.d0.setInterpolator(tw3.e);
                        ne8Var2.d0.start();
                        frameLayout22.addView(ne8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new kv7(ne8Var2, (byte) 25));
                        break;
                }
            }
        });
        u0i.a(this.N);
        this.P.addView(this.N, euh.e(54, 54, 19));
        ic9 ic9Var = new ic9(R.raw.sun_outline, nm.M(28.0f), nm.M(28.0f), true, null);
        this.X = ic9Var;
        ic9Var.h = true;
        if (this.W) {
            ic9Var.I(35);
            this.X.L(36);
        } else {
            ic9Var.L(0);
            this.X.I(0);
        }
        this.X.d0 = true;
        int v0 = yle.v0(null, yle.D9, false);
        this.X.M(v0, "Sunny");
        this.X.M(v0, "Path 6");
        this.X.M(v0, "Path");
        this.X.M(v0, "Path 5");
        this.X.j();
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setScaleType(scaleType);
        ane.R(this.O, yle.d0(getThemedColor(i), 1, -1), null, ane.M(i), getResourceProvider());
        this.O.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ld8
            public final /* synthetic */ ne8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                ne8 ne8Var = this.b;
                byte b5 = 1;
                switch (b4) {
                    case 0:
                        ne8Var.J0();
                        break;
                    case 1:
                        if (ne8Var.onBackPressed(true)) {
                            ne8Var.finishFragment();
                            break;
                        }
                        break;
                    default:
                        ne8 ne8Var2 = this.b;
                        FrameLayout frameLayout22 = (FrameLayout) ne8Var2.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout22.getWidth(), frameLayout22.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        ne8Var2.O.setAlpha(0.0f);
                        frameLayout22.draw(canvas);
                        ne8Var2.O.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        ne8Var2.O.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        ui1 ui1Var = new ui1(ne8Var2, ne8Var2.getParentActivity(), canvas, (ne8Var2.O.getMeasuredWidth() / 2.0f) + f, (ne8Var2.O.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 1);
                        ne8Var2.b0 = ui1Var;
                        ui1Var.setOnTouchListener(new r52((byte) 13));
                        ne8Var2.c0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ne8Var2.d0 = ofFloat;
                        ofFloat.addUpdateListener(new vi1(ne8Var2, b5));
                        ne8Var2.d0.addListener(new my7(ne8Var2, (byte) 8));
                        ne8Var2.d0.setDuration(400L);
                        ne8Var2.d0.setInterpolator(tw3.e);
                        ne8Var2.d0.start();
                        frameLayout22.addView(ne8Var2.b0, new ViewGroup.LayoutParams(-1, -1));
                        nm.h3(new kv7(ne8Var2, (byte) 25));
                        break;
                }
            }
        });
        this.P.addView(this.O, euh.e(54, 54, 21));
        this.O.setImageDrawable(this.X);
        pd8 pd8Var3 = this.e;
        pd8Var3.getClass();
        pd8Var3.a = yle.u0(yle.U6, pd8Var3.b);
        pd8Var3.a();
        pd8Var3.invalidate();
        K0();
        L0();
        View view2 = this.fragmentView;
        od8 od8Var = new od8(this, b2);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(view2, od8Var);
        return this.d;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ex7.o5) {
                this.h.f(true);
                this.n.f(true);
            } else if (i == ex7.M3) {
                this.h.d();
                this.n.d();
            } else if (i == ex7.L3) {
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
    public final zw3 getEdgeToEdgeSupportMode() {
        return zw3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 12), yle.X5, yle.A6, yle.t6, yle.c6, yle.U6, yle.v6, yle.j7, yle.Z5, yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        pd8 pd8Var = this.e;
        return pd8Var == null ? super.isLightStatusBar() : so2.h(pd8Var.getColor()) > 0.699999988079071d;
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
            String M0 = fj6.M0(z2 ? 2131752359 : 2131743160, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(z2 ? 2131752358 : 2131743159, null);
            alertDialog$Builder.g(fj6.M0(2131751292, null), new od8(this, (byte) 1));
            alertDialog$Builder.j(fj6.M0(2131754169, null), new od8(this, (byte) 2));
            showDialog(zeVar);
            ane.X((TextView) zeVar.d(-2), yle.k7, getResourceProvider());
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
        a2c a2cVar;
        Throwable th;
        getNotificationCenter().b(this, ex7.o5);
        getNotificationCenter().b(this, ex7.M3);
        getNotificationCenter().b(this, ex7.L3);
        setBulletinDelegate(new o00((byte) 9));
        zz6 mediaDataController = getMediaDataController();
        mediaDataController.getClass();
        SharedPreferences l = oq1.l(new StringBuilder("replyicons_"), mediaDataController.currentAccount, a.b, 0);
        a2c a2cVar2 = null;
        String string = l.getString("replyicons", null);
        long j = l.getLong("replyicons_last_check", 0L);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            try {
                a2cVar = (a2c) z1c.a(serializedData, serializedData.readInt32(true), true);
                try {
                    mediaDataController.R1 = a2cVar;
                } catch (Throwable th2) {
                    th = th2;
                    ug4.g(th, true);
                    a2cVar2 = a2cVar;
                    if (a2cVar2 != null) {
                    }
                    lnd lndVar = new lnd();
                    if (a2cVar2 != null) {
                    }
                    mediaDataController.getConnectionsManager().sendRequest(lndVar, new xw6(mediaDataController, l, (byte) 2));
                    if (mk7.w1(this.currentAccount).K3 == null) {
                    }
                    return super.onFragmentCreate();
                }
            } catch (Throwable th3) {
                a2cVar = null;
                th = th3;
            }
            a2cVar2 = a2cVar;
        }
        if (a2cVar2 != null || System.currentTimeMillis() - j > 86400000) {
            lnd lndVar2 = new lnd();
            if (a2cVar2 != null) {
                lndVar2.hash = a2cVar2.hash;
            }
            mediaDataController.getConnectionsManager().sendRequest(lndVar2, new xw6(mediaDataController, l, (byte) 2));
        } else {
            boolean z = z21.a;
        }
        if (mk7.w1(this.currentAccount).K3 == null) {
            boolean z2 = z21.a;
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.o5);
        getNotificationCenter().n(this, ex7.M3);
        getNotificationCenter().n(this, ex7.L3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.h == null || this.n == null) {
                return;
            }
            R0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(ule uleVar) {
        this.s = uleVar;
    }
}
