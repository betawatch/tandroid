// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pa8 extends FrameLayout {
    public static final /* synthetic */ int r0 = 0;
    public oa8 E;
    public final va8 F;
    public View G;
    public boolean H;
    public boolean I;
    public TL_stars.TL_starGiftUnique J;
    public gk9 K;
    public TL_stars.StarGift L;
    public final ArrayList M;
    public final HashMap N;
    public final SpannableStringBuilder O;
    public final String P;
    public final String Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public int V;
    public int W;
    public final ua8 a;
    public int a0;
    public final fa8 b;
    public int b0;
    public final ba5 c;
    public int c0;
    public final ia8 d;
    public int d0;
    public final xp4 e;
    public int e0;
    public sa8 f;
    public int f0;
    public int g0;
    public int h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public final ArrayList m0;
    public long n;
    public final boolean n0;
    public int o0;
    public ma8 p0;
    public final /* synthetic */ wa8 q0;
    public TLRPC.TL_emojiStatusCollectible r;
    public TLRPC.TL_peerColorCollectible s;
    public final ka8 w;
    public final View x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public pa8(wa8 wa8Var, Context context, final int i) {
        super(context);
        fp5 fp5Var;
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        int i2;
        nvb nvbVar4;
        this.q0 = wa8Var;
        this.e = new xp4((byte) 14);
        this.h = -1;
        this.n = 0L;
        this.r = null;
        this.s = null;
        this.L = null;
        this.M = new ArrayList();
        this.N = new HashMap();
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        byte b = 0;
        this.g0 = 0;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.m0 = new ArrayList();
        this.n0 = i;
        c();
        Context context2 = getContext();
        nvb resourceProvider = wa8Var.getResourceProvider();
        nm0 nm0Var = wa8Var.H;
        fa8 fa8Var = new fa8(this, context2, resourceProvider, i);
        this.b = fa8Var;
        fa8Var.setClipToPadding(false);
        fa8Var.setSections(true);
        ((ee3) fa8Var.getItemAnimator()).m = false;
        getContext();
        ba5 ba5Var = new ba5(3);
        this.c = ba5Var;
        ba5Var.O = new gs1(this, (byte) 11);
        fa8Var.i(new cs(this, (byte) 8));
        fa8Var.setLayoutManager(ba5Var);
        ia8 ia8Var = new ia8(this, context, i);
        this.d = ia8Var;
        fa8Var.setAdapter(ia8Var);
        fa8Var.setOnItemClickListener(new qd9() { // from class: da8
            @Override // qd9
            public final void d(int i3, View view) {
                ua8 ua8Var;
                pa8 pa8Var;
                int i4;
                int i5;
                pa8 pa8Var2 = pa8.this;
                wa8 wa8Var2 = pa8Var2.q0;
                ArrayList arrayList = pa8Var2.m0;
                if (view instanceof oa8) {
                    oa8 oa8Var = (oa8) view;
                    boolean z = pa8Var2.n0;
                    if (pa8Var2.p0 == null) {
                        hm hmVar = oa8Var.c;
                        h8a[] h8aVarArr = new h8a[1];
                        float M = ul.M(330.0f);
                        Point point = ul.q;
                        int min = (int) Math.min(M, point.y * 0.75f);
                        int min2 = (int) Math.min(ul.M(324.0f), point.x * 0.95f);
                        if (hmVar != null) {
                            hmVar.f();
                            oa8Var.c();
                            Rect rect = ul.Q;
                            rect.set(hmVar.getBounds());
                            i5 = z ? (ul.M(12.0f) + (-rect.centerY())) - min : (-(oa8Var.getHeight() - rect.centerY())) - ul.M(16.0f);
                            i4 = ul.M(12.0f) + (rect.centerX() - (point.x - min2));
                        } else {
                            i4 = 0;
                            i5 = 0;
                        }
                        int i6 = i5;
                        la8 la8Var = new la8(pa8Var2, wa8Var2, pa8Var2.getContext(), Integer.valueOf(i4), z ? 5 : 7, wa8Var2.getResourceProvider(), z ? 24 : 16, oa8Var.a(), oa8Var, h8aVarArr);
                        la8Var.h1 = true;
                        long j = pa8Var2.n;
                        la8Var.setSelected(j == 0 ? null : Long.valueOf(j));
                        la8Var.setSaveState(3);
                        la8Var.y(hmVar, oa8Var);
                        ma8 ma8Var = new ma8(pa8Var2, la8Var);
                        pa8Var2.p0 = ma8Var;
                        h8aVarArr[0] = ma8Var;
                        ma8Var.showAsDropDown(oa8Var, 0, i6, (fg6.a0 ? 3 : 5) | 48);
                        h8aVarArr[0].a();
                        return;
                    }
                    return;
                }
                int i7 = pa8Var2.W;
                boolean z2 = i;
                if (i3 == i7) {
                    pa8Var2.h = -1;
                    pa8Var2.n = 0L;
                    pa8Var2.r = null;
                    pa8Var2.s = null;
                    pa8Var2.J = null;
                    pa8Var2.i();
                    if (!z2) {
                        wa8Var2.h.i();
                    }
                    oa8 oa8Var2 = pa8Var2.E;
                    if (oa8Var2 != null) {
                        oa8Var2.b(true);
                    }
                    pa8Var2.j(true);
                    pa8Var2.f(true);
                    pa8 pa8Var3 = wa8Var2.n;
                    if (pa8Var3 == null || (ua8Var = pa8Var3.a) == null || (pa8Var = wa8Var2.h) == null) {
                        return;
                    }
                    ua8Var.a(pa8Var.h);
                    return;
                }
                int i8 = pa8Var2.c0;
                if (i3 < i8 || i3 >= pa8Var2.d0) {
                    return;
                }
                int i9 = i3 - i8;
                if (pa8Var2.L == null) {
                    if (i9 < 0 || i9 >= arrayList.size()) {
                        return;
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                    if (z2) {
                        TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                        if (!(peerColor instanceof TLRPC.TL_peerColorCollectible)) {
                            return;
                        }
                        pa8Var2.n = 0L;
                        pa8Var2.h = -1;
                        pa8Var2.J = null;
                        pa8Var2.r = null;
                        pa8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    } else {
                        pa8Var2.n = 0L;
                        pa8Var2.h = -1;
                        pa8Var2.J = null;
                        pa8Var2.r = qh7.p0(tL_starGiftUnique);
                        pa8Var2.s = null;
                    }
                    pa8Var2.j(true);
                    pa8Var2.i();
                    pa8Var2.f(true);
                    oa8 oa8Var3 = pa8Var2.E;
                    if (oa8Var3 != null) {
                        oa8Var3.b(true);
                        return;
                    }
                    return;
                }
                if (pa8Var2.K == null || i9 < 0 || i9 >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i9);
                if (z2) {
                    TLRPC.PeerColor peerColor2 = tL_starGiftUnique2.peer_color;
                    if (!(peerColor2 instanceof TLRPC.TL_peerColorCollectible)) {
                        return;
                    }
                    pa8Var2.n = 0L;
                    pa8Var2.h = -1;
                    pa8Var2.r = null;
                    pa8Var2.s = (TLRPC.TL_peerColorCollectible) peerColor2;
                } else {
                    pa8Var2.n = 0L;
                    pa8Var2.h = -1;
                    pa8Var2.r = qh7.p0(tL_starGiftUnique2);
                    pa8Var2.s = null;
                }
                pa8Var2.J = tL_starGiftUnique2;
                pa8Var2.j(true);
                pa8Var2.i();
                pa8Var2.f(true);
                oa8 oa8Var4 = pa8Var2.E;
                if (oa8Var4 != null) {
                    oa8Var4.b(true);
                }
            }
        });
        fa8Var.j(new ja8(this, i));
        addView(fa8Var, n0f.c(-1.0f, -1));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
        spannableStringBuilder.setSpan(new ro2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        String M0 = fg6.M0(wa8Var.a ? 2131752402 : 2131743352, null);
        this.P = M0;
        this.O = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) " ").append((CharSequence) M0);
        this.Q = fg6.M0(2131743351, null);
        f(false);
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        fa8Var.setItemAnimator(ee3Var);
        View view = new View(getContext());
        this.x = view;
        um0 um0Var = new um0(nm0Var.c(view, null, false));
        um0Var.b(-ul.M(24.0f), true);
        um0Var.H = yt7.w3;
        view.setBackground(um0Var);
        addView(view, n0f.e(-1, 72, 55));
        if (i == 0) {
            Context context3 = getContext();
            i2 = ((e) wa8Var).currentAccount;
            nvbVar4 = ((e) wa8Var).resourceProvider;
            this.a = new ua8(i2, 0L, nvbVar4, context3);
            j(false);
        } else {
            View view2 = new View(getContext());
            this.y = view2;
            um0 um0Var2 = new um0(nm0Var.c(view2, null, false));
            um0Var2.b(-ul.M(16.0f), false);
            view2.setBackground(um0Var2);
            addView(view2, n0f.e(-1, 16, 55));
            Context context4 = getContext();
            fp5Var = ((e) wa8Var).parentLayout;
            nvbVar = ((e) wa8Var).resourceProvider;
            ka8 ka8Var = new ka8(context4, fp5Var, 3, 0L, nvbVar);
            this.w = ka8Var;
            ka8Var.setImportantForAccessibility(4);
            ka8Var.x = wa8Var;
            ka8Var.setClipToOutline(true);
            float M = ul.M(16.0f);
            mj mjVar = wpc.a;
            ka8Var.setOutlineProvider(new upc(0, M));
            addView(ka8Var, n0f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        }
        Context context5 = getContext();
        nvbVar2 = ((e) wa8Var).resourceProvider;
        va8 va8Var = new va8(context5, nvbVar2);
        this.F = va8Var;
        lm0 c = wa8Var.F.c(va8Var, null, false);
        nvbVar3 = ((e) wa8Var).resourceProvider;
        rm0 rm0Var = new rm0(nvbVar3);
        rm0Var.e = new b10((byte) 19);
        rm0Var.d(0, 0);
        rm0Var.c(0, 0);
        rm0Var.b(0, 0);
        c.q(rm0Var);
        c.s(ul.M(18.0f));
        c.T.e = true;
        va8Var.I = c;
        va8Var.H = c;
        va8Var.G = new ea8(this, b);
        va8Var.setVisibility(4);
        addView(va8Var, n0f.d(-1, 36.0f, 55, 12.0f, 0.0f, 12.0f, 0.0f));
        View view3 = this.a;
        if (view3 != null) {
            addView(view3, n0f.e(-1, -2, 55));
        }
        g();
        k();
        setWillNotDraw(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0107 A[RETURN] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        wa8 wa8Var = this.q0;
        boolean z = wa8Var.a;
        boolean z2 = this.n0;
        if (!z) {
            TLRPC.User f = wa8Var.getUserConfig().f();
            if (f != null) {
                int i = this.h;
                if (z2) {
                    ?? r1 = i == (f.color instanceof TLRPC.TL_peerColorCollectible ? -1 : ijc.f(f));
                    ?? r2 = this.n == ijc.g(f);
                    TLRPC.PeerColor peerColor = f.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = peerColor instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = this.s;
                    ?? r11 = tL_peerColorCollectible == tL_peerColorCollectible2 || (tL_peerColorCollectible != null ? !(tL_peerColorCollectible2 == null || tL_peerColorCollectible.collectible_id != tL_peerColorCollectible2.collectible_id) : tL_peerColorCollectible2 == null);
                    if (r1 == false || r2 == false || r11 == false) {
                        return true;
                    }
                } else {
                    ?? r12 = i == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : ijc.n(f));
                    ?? r22 = this.n == (f.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? 0L : ijc.m(f));
                    TLRPC.EmojiStatus emojiStatus = f.emoji_status;
                    boolean E0 = wa8.E0(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? (TLRPC.TL_emojiStatusCollectible) emojiStatus : null, this.r);
                    if (r12 == false || r22 == false || !E0) {
                    }
                }
            }
            return false;
        }
        TLRPC.Chat M0 = wa8Var.getMessagesController().M0(0L);
        if (M0 != null) {
            int i2 = this.h;
            if (z2) {
                if (i2 == se2.F(M0) && this.n == se2.G(M0)) {
                    TLRPC.PeerColor peerColor2 = M0.color;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = peerColor2 instanceof TLRPC.TL_peerColorCollectible ? (TLRPC.TL_peerColorCollectible) peerColor2 : null;
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible4 = this.s;
                    if (tL_peerColorCollectible3 == tL_peerColorCollectible4 || (tL_peerColorCollectible3 != null ? !(tL_peerColorCollectible4 == null || tL_peerColorCollectible3.collectible_id != tL_peerColorCollectible4.collectible_id) : tL_peerColorCollectible4 == null)) {
                    }
                }
                return true;
            }
            if (i2 == (M0.emoji_status instanceof TLRPC.TL_emojiStatusCollectible ? -1 : se2.I(M0))) {
                long j = this.n;
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if (!(emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible)) {
                    TLRPC.PeerColor peerColor3 = M0.profile_color;
                    if ((peerColor3 instanceof TLRPC.TL_peerColor) && (peerColor3.flags & 2) != 0) {
                        r3 = peerColor3.background_emoji_id;
                    }
                }
                if (j != r3 || !wa8.E0(emojiStatus2, this.r)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b() {
        fa8 fa8Var = this.b;
        if (fa8Var != null) {
            for (int i = 0; i < fa8Var.getChildCount(); i++) {
                if (fa8Var.getChildAt(i) instanceof wn4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible;
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = null;
        boolean z = this.n0;
        wa8 wa8Var = this.q0;
        if (z) {
            TLRPC.User f = wa8Var.getUserConfig().f();
            this.h = ijc.f(f);
            this.n = ijc.g(f);
            this.r = null;
            if (f != null) {
                TLRPC.PeerColor peerColor = f.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    this.s = tL_peerColorCollectible;
                }
            }
            tL_peerColorCollectible = null;
            this.s = tL_peerColorCollectible;
        } else {
            TLRPC.User f2 = wa8Var.getUserConfig().f();
            this.h = ijc.n(f2);
            this.n = ijc.o(f2);
            if (f2 != null) {
                TLRPC.EmojiStatus emojiStatus = f2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    this.r = tL_emojiStatusCollectible;
                    this.s = null;
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = tL_emojiStatusCollectible;
                    tL_peerColorCollectible = null;
                    tL_emojiStatusCollectible2 = tL_emojiStatusCollectible3;
                }
            }
            tL_emojiStatusCollectible = null;
            this.r = tL_emojiStatusCollectible;
            this.s = null;
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible32 = tL_emojiStatusCollectible;
            tL_peerColorCollectible = null;
            tL_emojiStatusCollectible2 = tL_emojiStatusCollectible32;
        }
        if (tL_emojiStatusCollectible2 == null && tL_peerColorCollectible == null) {
            return;
        }
        this.h = -1;
        this.n = 0L;
    }

    public final void d() {
        k();
        this.d.f();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.F || this.I) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public final void e() {
        int i;
        boolean z = this.I;
        fa8 fa8Var = this.b;
        if (z) {
            fa8Var.G0();
        }
        d();
        if (!z || (i = this.i0) < 0) {
            return;
        }
        this.c.g1(i, this.q0.f);
        fa8Var.post(new ea8(this, (byte) 1));
    }

    public final void f(boolean z) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.J;
        wa8 wa8Var = this.q0;
        xp4 xp4Var = this.e;
        if (tL_starGiftUnique != null) {
            ck resellAmount = tL_starGiftUnique.getResellAmount(dk.a);
            if (tL_starGiftUnique.resale_ton_only) {
                xp4Var.b = c7b.t1(c7b.V0(fg6.a0(null, null, 2131745818, tL_starGiftUnique.getResellAmount(dk.b).d()), true), true);
                xp4Var.c = c7b.T0(fg6.H(',', "ResellGiftBuyEq", (int) resellAmount.a()));
            } else {
                xp4Var.b = c7b.T0(fg6.H(',', "ResellGiftBuy", (int) resellAmount.a()));
                xp4Var.c = null;
            }
        } else {
            xp4Var.b = (wa8Var.getUserConfig().p() || wa8Var.a) ? this.r != null ? this.Q : this.P : this.O;
            xp4Var.c = null;
        }
        if (wa8Var.F0() == this) {
            wa8Var.S = this;
            wa8Var.R.i((CharSequence) xp4Var.b, z, true);
            wa8Var.R.g((SpannableStringBuilder) xp4Var.c, z);
        }
    }

    public final void g() {
        g61 g61Var = this.q0.R;
        if (g61Var != null) {
            g61Var.updateColors();
        }
        ka8 ka8Var = this.w;
        if (ka8Var != null) {
            ka8Var.invalidate();
        }
        j(true);
        ul.e0(this.b, new cn7(this, (byte) 9));
        va8 va8Var = this.F;
        if (va8Var != null) {
            l(va8Var);
        }
    }

    public final void h() {
        int i;
        int i2 = this.q0.f;
        View view = this.x;
        va8 va8Var = this.F;
        if (va8Var == null || (i = this.i0) < 0) {
            this.H = false;
            this.I = false;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            if (va8Var != null) {
                va8Var.setVisibility(4);
                boolean z = this.H;
                if (va8Var.J != z) {
                    va8Var.J = z;
                    va8Var.invalidate();
                    return;
                }
                return;
            }
            return;
        }
        ba5 ba5Var = this.c;
        this.G = ba5Var.m(i);
        fa8 fa8Var = this.b;
        int paddingTop = fa8Var.getPaddingTop() + i2;
        int K0 = ba5Var.K0();
        View view2 = this.G;
        if (view2 != null) {
            boolean z2 = view2.getTop() <= paddingTop;
            this.I = z2;
            this.H = !z2;
            va8Var.setVisibility(0);
            va8Var.setTranslationY((Math.max(this.G.getTop(), paddingTop) + fa8Var.getTop()) - va8Var.getTop());
        } else if (K0 == -1 || K0 <= this.i0) {
            this.I = false;
            this.H = false;
            va8Var.setVisibility(0);
            va8Var.setTranslationY((ul.M(1.0f) + getHeight()) - va8Var.getTop());
        } else {
            this.I = true;
            this.H = false;
            va8Var.setVisibility(0);
            va8Var.setTranslationY((fa8Var.getTop() + paddingTop) - va8Var.getTop());
        }
        boolean z3 = this.H;
        if (va8Var.J != z3) {
            va8Var.J = z3;
            va8Var.invalidate();
        }
        view.setTranslationY(this.I ? ul.M(36.0f) + i2 : 0.0f);
        fa8Var.invalidate();
        invalidate();
    }

    public final void i() {
        k97 messageObject;
        ka8 ka8Var = this.w;
        if (ka8Var != null) {
            qd2[] cells = ka8Var.getCells();
            for (int i = 0; i < cells.length; i++) {
                qd2 qd2Var = cells[i];
                if (qd2Var != null && (messageObject = qd2Var.getMessageObject()) != null) {
                    messageObject.w1 = true;
                    sa8 sa8Var = this.f;
                    if (sa8Var != null) {
                        messageObject.e1 = sa8Var.getColorId();
                    }
                    messageObject.f1 = this.n;
                    messageObject.g1 = this.s;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
        }
    }

    public final void j(boolean z) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        wa8 wa8Var;
        y98 y98Var;
        int i;
        sa8 sa8Var = this.f;
        if (sa8Var != null) {
            sa8Var.a(this.h, z);
        }
        ua8 ua8Var = this.a;
        if (ua8Var != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.r;
            if (tL_emojiStatusCollectible != null) {
                ua8Var.e(tL_emojiStatusCollectible.document_id, true, z);
                ua8Var.c(gh7.a(this.r), z);
                ua8Var.d(this.r.pattern_document_id, true, z);
            } else {
                if (ai3.z()) {
                    ua8Var.e(0L, false, z);
                } else {
                    TLRPC.User X1 = qh7.s1(uic.t0).X1(0L);
                    ua8Var.e(X1 != null ? ai3.f(X1.emoji_status) : 0L, ai3.z(), z);
                }
                ua8Var.b(this.h, z);
                ua8Var.d(this.n, false, z);
            }
        }
        boolean z2 = this.n0;
        if (!z2 && (y98Var = (wa8Var = this.q0).e) != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = this.r;
            if (tL_emojiStatusCollectible2 != null) {
                y98Var.c(gh7.a(tL_emojiStatusCollectible2), z);
            } else {
                i = ((e) wa8Var).currentAccount;
                y98Var.b(i, this.h, z);
            }
        }
        if (!z2) {
            int i2 = this.W;
            k();
            int i3 = this.W;
            ia8 ia8Var = this.d;
            if (i2 >= 0) {
                if (i3 < 0) {
                    ia8Var.q(i2, 2);
                }
            } else if (i3 >= 0) {
                ia8Var.p(i3, 2);
            }
        }
        int i4 = 0;
        while (true) {
            fa8 fa8Var = this.b;
            if (i4 >= fa8Var.getChildCount()) {
                return;
            }
            View childAt = fa8Var.getChildAt(i4);
            if (childAt instanceof ca8) {
                ca8 ca8Var = (ca8) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible3 = this.r;
                ca8Var.b((tL_emojiStatusCollectible3 != null && tL_emojiStatusCollectible3.collectible_id == ca8Var.getGiftId()) || ((tL_peerColorCollectible2 = this.s) != null && tL_peerColorCollectible2.collectible_id == ca8Var.getGiftId()), true);
            } else if (childAt instanceof q15) {
                q15 q15Var = (q15) childAt;
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible4 = this.r;
                q15Var.f((tL_emojiStatusCollectible4 != null && tL_emojiStatusCollectible4.collectible_id == q15Var.getGiftId()) || ((tL_peerColorCollectible = this.s) != null && tL_peerColorCollectible.collectible_id == q15Var.getGiftId()), true);
            }
            i4++;
        }
    }

    public final void k() {
        int i;
        int i2;
        wa8 wa8Var = this.q0;
        o4b o4bVar = wa8Var.b;
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.d0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.g0 = 0;
        ArrayList arrayList = this.m0;
        arrayList.clear();
        this.R = 0;
        byte b = 1;
        this.T = 1;
        int i3 = 3;
        this.l0 = 3;
        this.S = 2;
        boolean z = this.n0;
        if (z || (this.h < 0 && this.r == null && this.s == null)) {
            i = 3;
        } else {
            this.W = 3;
            i = 5;
            this.l0 = 5;
            this.a0 = 4;
        }
        o4b o4bVar2 = z ? wa8Var.c : o4bVar;
        if ((!z || z) && o4bVar2 != null) {
            ArrayList arrayList2 = o4bVar2.l;
            this.l0 = i + 1;
            this.i0 = i;
            if (this.L == null) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) arrayList2.get(i4)).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                int i5 = this.l0;
                this.c0 = i5;
                this.l0 = arrayList.size() + i5;
                int size = arrayList.size() + this.g0;
                this.g0 = size;
                int i6 = this.l0;
                this.d0 = i6;
                if (o4bVar.i || !o4bVar.j) {
                    this.e0 = i6;
                    int i7 = 3 - (size % 3);
                    if (size <= 0) {
                        i3 = 9;
                    } else if (i7 > 0) {
                        i3 = i7;
                    }
                    int i8 = i6 + i3;
                    this.l0 = i8;
                    this.g0 = size + i3;
                    this.f0 = i8;
                } else if (arrayList.isEmpty()) {
                    int i9 = this.l0;
                    this.k0 = i9;
                    this.l0 = i9 + 2;
                    this.j0 = i9 + 1;
                }
                if (b()) {
                    o4bVar2.a();
                }
            } else if (this.K != null) {
                i2 = ((e) wa8Var).currentAccount;
                long e = uic.h(i2).e();
                for (int i10 = 0; i10 < this.K.e.size(); i10++) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.K.e.get(i10);
                    if (ai3.n(tL_starGiftUnique.owner_id) != e && ai3.n(tL_starGiftUnique.host_id) != e) {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                int i11 = this.l0;
                this.c0 = i11;
                this.l0 = arrayList.size() + i11;
                int size2 = arrayList.size() + this.g0;
                this.g0 = size2;
                int i12 = this.l0;
                this.d0 = i12;
                gk9 gk9Var = this.K;
                if (gk9Var.z || !gk9Var.A) {
                    this.e0 = i12;
                    int i13 = 3 - (size2 % 3);
                    if (size2 <= 0) {
                        i3 = 9;
                    } else if (i13 > 0) {
                        i3 = i13;
                    }
                    int i14 = i12 + i3;
                    this.l0 = i14;
                    this.g0 = size2 + i3;
                    this.f0 = i14;
                }
                if (b()) {
                    this.K.o(false);
                }
            }
            int i15 = this.l0;
            i = i15 + 1;
            this.l0 = i;
            this.h0 = i15;
        }
        this.l0 = i + 1;
        this.V = i;
        va8 va8Var = this.F;
        if (va8Var != null) {
            va8Var.post(new ea8(this, b));
        }
    }

    public final void l(va8 va8Var) {
        int i = svb.d6;
        wa8 wa8Var = this.q0;
        int themedColor = wa8Var.getThemedColor(i);
        wa8Var.getThemedColor(svb.a7);
        int themedColor2 = wa8Var.getThemedColor(svb.z6);
        int themedColor3 = wa8Var.getThemedColor(svb.G6);
        va8Var.w.setColor(themedColor);
        va8Var.y = svb.r1(0.06f, themedColor3);
        va8Var.E = themedColor2;
        va8Var.F = themedColor3;
        xu xuVar = va8Var.a;
        for (int i2 = 0; i2 < xuVar.getChildCount(); i2++) {
            View childAt = xuVar.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S != -1 && (childAt instanceof TextView)) {
                ((TextView) childAt).setTextColor(S == va8Var.d ? va8Var.F : va8Var.E);
                childAt.invalidate();
            }
        }
        xuVar.invalidate();
        va8Var.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.n0;
        View view = this.x;
        fa8 fa8Var = this.b;
        if (z) {
            super.onMeasure(i, i2);
            ka8 ka8Var = this.w;
            this.o0 = a.getCurrentActionBarHeight() + ka8Var.getMeasuredHeight() + ul.m;
            ((ViewGroup.MarginLayoutParams) ka8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ul.m;
            ((ViewGroup.MarginLayoutParams) fa8Var.getLayoutParams()).topMargin = this.o0 - ul.M(16.0f);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - ul.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.y.getLayoutParams()).topMargin = this.o0 - ul.M(16.0f);
            fa8Var.setPadding(fa8Var.getPaddingLeft(), ul.M(16.0f), fa8Var.getPaddingRight(), fa8Var.getPaddingBottom());
        } else {
            this.o0 = ul.M(230.0f) + ul.m;
            ((ViewGroup.MarginLayoutParams) fa8Var.getLayoutParams()).topMargin = this.o0;
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = this.o0 - ul.M(64.0f);
            ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).height = this.o0;
        }
        super.onMeasure(i, i2);
    }
}
