// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class aa7 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final b8 E;
    public final fa7 F;
    public final FrameLayout G;
    public final fa7 H;
    public final fa7 I;
    public final int J;
    public final z17 K;
    public boolean L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public final Rect R;
    public int S;
    public float T;
    public int U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final x91 b;
    public int b0;
    public final n97 c;
    public boolean c0;
    public final xtb d;
    public final /* synthetic */ ga7 d0;
    public final u97 e;
    public final su f;
    public final w97 h;
    public final wr n;
    public g97 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final t97 w;
    public final t97 x;
    public final b8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, fwb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aa7(ga7 ga7Var, Context context, int i) {
        super(r5);
        i97 i97Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        aa7 aa7Var;
        boolean z;
        fa7 fa7Var;
        fa7 fa7Var2;
        aa7 aa7Var2;
        int i2;
        xtb m;
        boolean z2;
        ?? r11;
        int i3;
        i97 i97Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = ga7Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new z17((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new b7(this, (byte) 11));
        byte b3 = 6;
        x91 x91Var = new x91(b3, context3, this);
        this.b = x91Var;
        ca7 ca7Var = ga7Var.G;
        boolean z4 = ga7Var.b;
        i97 i97Var3 = ga7Var.d;
        Drawable l = ((zv1) ca7Var).l();
        if (((zv1) ca7Var).f == null) {
            int i4 = lvb.a;
        }
        x91Var.W(l);
        x91Var.setOccupyStatusBar(false);
        x91Var.setOutlineProvider(new bm0(this, b3));
        x91Var.setClipToOutline(true);
        x91Var.setElevation(pl.M(4.0f));
        n97 n97Var = new n97(context3, ca7Var);
        this.c = n97Var;
        jwb.h(lvb.s8, ca7Var, n97Var);
        u97 u97Var = new u97(this);
        this.e = u97Var;
        u97Var.D = new us1(this, b);
        byte b4 = 26;
        su suVar = new su(this, context3, ca7Var, b4);
        this.f = suVar;
        w97 w97Var = new w97(this, suVar, ca7Var);
        this.h = w97Var;
        suVar.setItemAnimator(w97Var);
        suVar.setOnScrollListener(new hq2(this, b4));
        suVar.setOnItemClickListener(new x97(this));
        wr wrVar = new wr(this, (byte) 5);
        this.n = wrVar;
        suVar.setAdapter(wrVar);
        suVar.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
        l87 l87Var = new l87(this, b);
        byte b5 = 9;
        l87Var.O = new as1(this, b5);
        suVar.setClipToPadding(false);
        suVar.setLayoutManager(l87Var);
        suVar.i(new bs1(b5));
        x91Var.addView(suVar);
        addView(x91Var, j0f.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        x91Var.addView(n97Var, j0f.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, ca7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new r97(this, (byte) 1));
        hm0 c = ga7Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(x1e.k(ca7Var));
        c.r(pl.M(8.0f));
        c.S.e = true;
        c.s(pl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, j0f.c(-2.0f, -2));
        if (i == 0) {
            g97 g97Var = i97Var3.a;
            boolean z5 = i97Var3.s;
            if (g97Var != null) {
                boolean z6 = g97Var.j;
                float f = 48.0f;
                if (!z6 || i97Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    i97Var = i97Var3;
                } else {
                    LinearLayout i5 = io9.i(context3, 1);
                    if (z4) {
                        i3 = 2131746104;
                        i97Var2 = i97Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        i97Var2 = i97Var3;
                        obj = null;
                        b8 b8Var = new b8(0, ga7Var.G, context3, true, false);
                        b8Var.j(ag6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        b8Var.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                            public final /* synthetic */ aa7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b6 = b2;
                                aa7 aa7Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        aa7Var3.d0.d.d = null;
                                        aa7Var3.e.e(false);
                                        aa7Var3.g(false, false);
                                        aa7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        u97 u97Var2 = aa7Var3.e;
                                        ga7 ga7Var2 = aa7Var3.d0;
                                        if (aa7Var3.a(null) != null) {
                                            if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                                ttb ttbVar = u97Var2.W;
                                                e97 a = aa7Var3.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                                i97 i97Var4 = ga7Var2.d;
                                                int i7 = u97Var2.u;
                                                i97Var4.e = i7;
                                                int i8 = u97Var2.v;
                                                i97Var4.f = i8;
                                                i97Var4.d = qv1.b(i7, i8, a);
                                                ga7Var2.b();
                                                ga7Var2.a(true);
                                                break;
                                            } else {
                                                aa7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        u97 u97Var3 = aa7Var3.e;
                                        ga7 ga7Var3 = aa7Var3.d0;
                                        i97 i97Var5 = ga7Var3.d;
                                        int i9 = ga7Var3.x;
                                        boolean z7 = ga7Var3.b;
                                        if (i97Var5.d != null && !z7) {
                                            i97Var5.d = null;
                                            u97Var3.e(false);
                                            aa7Var3.g(false, true);
                                            aa7Var3.l(true);
                                            break;
                                        } else if (u97Var3.v - u97Var3.u <= kh7.s1(i9).n4.Y1.f()) {
                                            e97 a2 = aa7Var3.a(null);
                                            if (a2 != null) {
                                                if (!u97Var3.w()) {
                                                    i97Var5.e = 0;
                                                    int min = Math.min(kh7.s1(i9).n4.Y1.f(), qv1.d(a2));
                                                    i97Var5.f = min;
                                                    i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                    View b7 = aa7Var3.b();
                                                    if (b7 instanceof ld2) {
                                                        u97Var3.Z((ld2) b7, i97Var5.e, i97Var5.f);
                                                    }
                                                    if (!z7) {
                                                        aa7Var3.s.getSwipeBack().e(aa7Var3.J);
                                                    }
                                                    aa7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    i97Var5.e = u97Var3.u;
                                                    i97Var5.f = u97Var3.v;
                                                    ttb ttbVar2 = u97Var3.W;
                                                    i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var3.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                    ga7Var3.b();
                                                    ga7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            aa7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        aa7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        aa7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        aa7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        ga7 ga7Var4 = aa7Var3.d0;
                                        if (!ga7Var4.b) {
                                            lt1 lt1Var = (lt1) ga7Var4;
                                            lt1Var.a(true);
                                            bw1 bw1Var = lt1Var.I;
                                            bw1Var.F5 = null;
                                            bw1Var.D5 = null;
                                            bw1Var.x5.f(null, null, bw1Var.l6, null);
                                            bw1Var.D6();
                                            break;
                                        } else {
                                            lt1 lt1Var2 = (lt1) ga7Var4;
                                            lt1Var2.a(true);
                                            bw1 bw1Var2 = lt1Var2.I;
                                            bw1Var2.D5 = null;
                                            bw1Var2.dc(bw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        aa7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        aa7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        lt1 lt1Var3 = (lt1) aa7Var3.d0;
                                        lt1Var3.a(true);
                                        bw1 bw1Var3 = lt1Var3.I;
                                        bw1Var3.x5.d(null, bw1Var3.l6);
                                        bw1Var3.D6();
                                        break;
                                    case 10:
                                        aa7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        lt1 lt1Var4 = (lt1) aa7Var3.d0;
                                        lt1Var4.a(true);
                                        bw1 bw1Var4 = lt1Var4.I;
                                        bw1Var4.Y5 = null;
                                        ns1 ns1Var = bw1Var4.a0;
                                        if (ns1Var != null) {
                                            ns1Var.M3 = null;
                                            ns1Var.N3 = false;
                                        }
                                        i97 i97Var6 = bw1Var4.x5;
                                        if (i97Var6 != null) {
                                            i6 = ((e) bw1Var4).currentAccount;
                                            e97 e97Var = bw1Var4.F5;
                                            i97Var6.e(i6, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                        }
                                        bw1Var4.D6();
                                        break;
                                    case 12:
                                        i97 i97Var7 = aa7Var3.d0.d;
                                        if (i97Var7.o) {
                                            boolean z8 = !i97Var7.q;
                                            i97Var7.q = z8;
                                            aa7Var3.H.a(z8, true);
                                            aa7Var3.I.a(i97Var7.q, true);
                                            if (aa7Var3.r.e.size() > 0 && (message2 = ((e97) aa7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = i97Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (aa7Var3.r.f.size() > 0 && (message = ((e97) aa7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = i97Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            aa7Var3.i();
                                            aa7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        i97 i97Var8 = aa7Var3.d0.d;
                                        boolean z11 = i97Var8.r;
                                        i97Var8.r = !z11;
                                        aa7Var3.F.a(z11, true);
                                        if (aa7Var3.r.e.size() > 0 && (message4 = ((e97) aa7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = i97Var8.r;
                                        }
                                        if (aa7Var3.r.f.size() > 0 && (message3 = ((e97) aa7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = i97Var8.r;
                                        }
                                        aa7Var3.i();
                                        aa7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(b8Var, j0f.o(-1, 48));
                        k8 k8Var = new k8(context3, ca7Var);
                        jwb.i(k8Var, jwb.K(0.06f, lvb.E8), ca7Var);
                        k8Var.setTag(R.id.fit_width_tag, 1);
                        i5.addView(k8Var, j0f.o(-1, 8));
                        b8 b8Var2 = new b8(0, ga7Var.G, context3, false, true);
                        i3 = 2131746104;
                        b8Var2.j(ag6.M0(2131746104, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        b8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                            public final /* synthetic */ aa7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b6 = z7;
                                aa7 aa7Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        aa7Var3.d0.d.d = null;
                                        aa7Var3.e.e(false);
                                        aa7Var3.g(false, false);
                                        aa7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        u97 u97Var2 = aa7Var3.e;
                                        ga7 ga7Var2 = aa7Var3.d0;
                                        if (aa7Var3.a(null) != null) {
                                            if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                                ttb ttbVar = u97Var2.W;
                                                e97 a = aa7Var3.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                                i97 i97Var4 = ga7Var2.d;
                                                int i7 = u97Var2.u;
                                                i97Var4.e = i7;
                                                int i8 = u97Var2.v;
                                                i97Var4.f = i8;
                                                i97Var4.d = qv1.b(i7, i8, a);
                                                ga7Var2.b();
                                                ga7Var2.a(true);
                                                break;
                                            } else {
                                                aa7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        u97 u97Var3 = aa7Var3.e;
                                        ga7 ga7Var3 = aa7Var3.d0;
                                        i97 i97Var5 = ga7Var3.d;
                                        int i9 = ga7Var3.x;
                                        boolean z72 = ga7Var3.b;
                                        if (i97Var5.d != null && !z72) {
                                            i97Var5.d = null;
                                            u97Var3.e(false);
                                            aa7Var3.g(false, true);
                                            aa7Var3.l(true);
                                            break;
                                        } else if (u97Var3.v - u97Var3.u <= kh7.s1(i9).n4.Y1.f()) {
                                            e97 a2 = aa7Var3.a(null);
                                            if (a2 != null) {
                                                if (!u97Var3.w()) {
                                                    i97Var5.e = 0;
                                                    int min = Math.min(kh7.s1(i9).n4.Y1.f(), qv1.d(a2));
                                                    i97Var5.f = min;
                                                    i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                    View b7 = aa7Var3.b();
                                                    if (b7 instanceof ld2) {
                                                        u97Var3.Z((ld2) b7, i97Var5.e, i97Var5.f);
                                                    }
                                                    if (!z72) {
                                                        aa7Var3.s.getSwipeBack().e(aa7Var3.J);
                                                    }
                                                    aa7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    i97Var5.e = u97Var3.u;
                                                    i97Var5.f = u97Var3.v;
                                                    ttb ttbVar2 = u97Var3.W;
                                                    i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var3.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                    ga7Var3.b();
                                                    ga7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            aa7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        aa7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        aa7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        aa7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        ga7 ga7Var4 = aa7Var3.d0;
                                        if (!ga7Var4.b) {
                                            lt1 lt1Var = (lt1) ga7Var4;
                                            lt1Var.a(true);
                                            bw1 bw1Var = lt1Var.I;
                                            bw1Var.F5 = null;
                                            bw1Var.D5 = null;
                                            bw1Var.x5.f(null, null, bw1Var.l6, null);
                                            bw1Var.D6();
                                            break;
                                        } else {
                                            lt1 lt1Var2 = (lt1) ga7Var4;
                                            lt1Var2.a(true);
                                            bw1 bw1Var2 = lt1Var2.I;
                                            bw1Var2.D5 = null;
                                            bw1Var2.dc(bw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        aa7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        aa7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        lt1 lt1Var3 = (lt1) aa7Var3.d0;
                                        lt1Var3.a(true);
                                        bw1 bw1Var3 = lt1Var3.I;
                                        bw1Var3.x5.d(null, bw1Var3.l6);
                                        bw1Var3.D6();
                                        break;
                                    case 10:
                                        aa7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        lt1 lt1Var4 = (lt1) aa7Var3.d0;
                                        lt1Var4.a(true);
                                        bw1 bw1Var4 = lt1Var4.I;
                                        bw1Var4.Y5 = null;
                                        ns1 ns1Var = bw1Var4.a0;
                                        if (ns1Var != null) {
                                            ns1Var.M3 = null;
                                            ns1Var.N3 = false;
                                        }
                                        i97 i97Var6 = bw1Var4.x5;
                                        if (i97Var6 != null) {
                                            i6 = ((e) bw1Var4).currentAccount;
                                            e97 e97Var = bw1Var4.F5;
                                            i97Var6.e(i6, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                        }
                                        bw1Var4.D6();
                                        break;
                                    case 12:
                                        i97 i97Var7 = aa7Var3.d0.d;
                                        if (i97Var7.o) {
                                            boolean z8 = !i97Var7.q;
                                            i97Var7.q = z8;
                                            aa7Var3.H.a(z8, true);
                                            aa7Var3.I.a(i97Var7.q, true);
                                            if (aa7Var3.r.e.size() > 0 && (message2 = ((e97) aa7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = i97Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (aa7Var3.r.f.size() > 0 && (message = ((e97) aa7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = i97Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            aa7Var3.i();
                                            aa7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        i97 i97Var8 = aa7Var3.d0.d;
                                        boolean z11 = i97Var8.r;
                                        i97Var8.r = !z11;
                                        aa7Var3.F.a(z11, true);
                                        if (aa7Var3.r.e.size() > 0 && (message4 = ((e97) aa7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = i97Var8.r;
                                        }
                                        if (aa7Var3.r.f.size() > 0 && (message3 = ((e97) aa7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = i97Var8.r;
                                        }
                                        aa7Var3.i();
                                        aa7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(b8Var2, j0f.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i6 = i3;
                    ?? r112 = obj;
                    t97 t97Var = new t97(context, 1, true, false, ga7Var.G, (byte) 0);
                    this.w = t97Var;
                    t97Var.j(ag6.M0(z4 ? i6 : 2131745325, r112), R.drawable.menu_select_quote, r112);
                    t97 t97Var2 = new t97(context, 1, true, false, ga7Var.G, (byte) 1);
                    context3 = context;
                    this.x = t97Var2;
                    t97Var2.j(ag6.M0(2131752029, r112), R.drawable.menu_quote_delete, r112);
                    int i7 = lvb.I5;
                    Drawable Y = lvb.Y(lvb.v0(i7, ca7Var), 6, 0);
                    fwb M = jwb.M(i7);
                    frameLayout.setBackground(Y);
                    jwb.j(frameLayout, Y, r112, M, ca7Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                        public final /* synthetic */ aa7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b6;
                            aa7 aa7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    aa7Var3.d0.d.d = null;
                                    aa7Var3.e.e(false);
                                    aa7Var3.g(false, false);
                                    aa7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    u97 u97Var2 = aa7Var3.e;
                                    ga7 ga7Var2 = aa7Var3.d0;
                                    if (aa7Var3.a(null) != null) {
                                        if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                            ttb ttbVar = u97Var2.W;
                                            e97 a = aa7Var3.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                            i97 i97Var4 = ga7Var2.d;
                                            int i72 = u97Var2.u;
                                            i97Var4.e = i72;
                                            int i8 = u97Var2.v;
                                            i97Var4.f = i8;
                                            i97Var4.d = qv1.b(i72, i8, a);
                                            ga7Var2.b();
                                            ga7Var2.a(true);
                                            break;
                                        } else {
                                            aa7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    u97 u97Var3 = aa7Var3.e;
                                    ga7 ga7Var3 = aa7Var3.d0;
                                    i97 i97Var5 = ga7Var3.d;
                                    int i9 = ga7Var3.x;
                                    boolean z72 = ga7Var3.b;
                                    if (i97Var5.d != null && !z72) {
                                        i97Var5.d = null;
                                        u97Var3.e(false);
                                        aa7Var3.g(false, true);
                                        aa7Var3.l(true);
                                        break;
                                    } else if (u97Var3.v - u97Var3.u <= kh7.s1(i9).n4.Y1.f()) {
                                        e97 a2 = aa7Var3.a(null);
                                        if (a2 != null) {
                                            if (!u97Var3.w()) {
                                                i97Var5.e = 0;
                                                int min = Math.min(kh7.s1(i9).n4.Y1.f(), qv1.d(a2));
                                                i97Var5.f = min;
                                                i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                View b7 = aa7Var3.b();
                                                if (b7 instanceof ld2) {
                                                    u97Var3.Z((ld2) b7, i97Var5.e, i97Var5.f);
                                                }
                                                if (!z72) {
                                                    aa7Var3.s.getSwipeBack().e(aa7Var3.J);
                                                }
                                                aa7Var3.g(true, true);
                                                break;
                                            } else {
                                                i97Var5.e = u97Var3.u;
                                                i97Var5.f = u97Var3.v;
                                                ttb ttbVar2 = u97Var3.W;
                                                i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var3.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                ga7Var3.b();
                                                ga7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aa7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aa7Var3.d0.c(false);
                                    break;
                                case 4:
                                    aa7Var3.d0.c(false);
                                    break;
                                case 5:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 6:
                                    ga7 ga7Var4 = aa7Var3.d0;
                                    if (!ga7Var4.b) {
                                        lt1 lt1Var = (lt1) ga7Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) ga7Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    aa7Var3.d0.c(true);
                                    break;
                                case 8:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) aa7Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) aa7Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    i97 i97Var6 = bw1Var4.x5;
                                    if (i97Var6 != null) {
                                        i62 = ((e) bw1Var4).currentAccount;
                                        e97 e97Var = bw1Var4.F5;
                                        i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    i97 i97Var7 = aa7Var3.d0.d;
                                    if (i97Var7.o) {
                                        boolean z8 = !i97Var7.q;
                                        i97Var7.q = z8;
                                        aa7Var3.H.a(z8, true);
                                        aa7Var3.I.a(i97Var7.q, true);
                                        if (aa7Var3.r.e.size() > 0 && (message2 = ((e97) aa7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = i97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (aa7Var3.r.f.size() > 0 && (message = ((e97) aa7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = i97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        aa7Var3.i();
                                        aa7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    i97 i97Var8 = aa7Var3.d0.d;
                                    boolean z11 = i97Var8.r;
                                    i97Var8.r = !z11;
                                    aa7Var3.F.a(z11, true);
                                    if (aa7Var3.r.e.size() > 0 && (message4 = ((e97) aa7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = i97Var8.r;
                                    }
                                    if (aa7Var3.r.f.size() > 0 && (message3 = ((e97) aa7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = i97Var8.r;
                                    }
                                    aa7Var3.i();
                                    aa7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(t97Var, j0f.c(48.0f, -1));
                    frameLayout.addView(t97Var2, j0f.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, j0f.o(-1, 48));
                    i97Var = i97Var2;
                    r11 = r112;
                }
                if (!i97Var.t && !z2 && !i97Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    b8 b8Var3 = new b8(1, ga7Var.G, context3, false, false);
                    this.y = b8Var3;
                    b8Var3.j(ag6.M0(2131745925, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    b8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                        public final /* synthetic */ aa7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b7;
                            aa7 aa7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    aa7Var3.d0.d.d = null;
                                    aa7Var3.e.e(false);
                                    aa7Var3.g(false, false);
                                    aa7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    u97 u97Var2 = aa7Var3.e;
                                    ga7 ga7Var2 = aa7Var3.d0;
                                    if (aa7Var3.a(null) != null) {
                                        if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                            ttb ttbVar = u97Var2.W;
                                            e97 a = aa7Var3.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                            i97 i97Var4 = ga7Var2.d;
                                            int i72 = u97Var2.u;
                                            i97Var4.e = i72;
                                            int i8 = u97Var2.v;
                                            i97Var4.f = i8;
                                            i97Var4.d = qv1.b(i72, i8, a);
                                            ga7Var2.b();
                                            ga7Var2.a(true);
                                            break;
                                        } else {
                                            aa7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    u97 u97Var3 = aa7Var3.e;
                                    ga7 ga7Var3 = aa7Var3.d0;
                                    i97 i97Var5 = ga7Var3.d;
                                    int i9 = ga7Var3.x;
                                    boolean z72 = ga7Var3.b;
                                    if (i97Var5.d != null && !z72) {
                                        i97Var5.d = null;
                                        u97Var3.e(false);
                                        aa7Var3.g(false, true);
                                        aa7Var3.l(true);
                                        break;
                                    } else if (u97Var3.v - u97Var3.u <= kh7.s1(i9).n4.Y1.f()) {
                                        e97 a2 = aa7Var3.a(null);
                                        if (a2 != null) {
                                            if (!u97Var3.w()) {
                                                i97Var5.e = 0;
                                                int min = Math.min(kh7.s1(i9).n4.Y1.f(), qv1.d(a2));
                                                i97Var5.f = min;
                                                i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                View b72 = aa7Var3.b();
                                                if (b72 instanceof ld2) {
                                                    u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                                }
                                                if (!z72) {
                                                    aa7Var3.s.getSwipeBack().e(aa7Var3.J);
                                                }
                                                aa7Var3.g(true, true);
                                                break;
                                            } else {
                                                i97Var5.e = u97Var3.u;
                                                i97Var5.f = u97Var3.v;
                                                ttb ttbVar2 = u97Var3.W;
                                                i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var3.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                ga7Var3.b();
                                                ga7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aa7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aa7Var3.d0.c(false);
                                    break;
                                case 4:
                                    aa7Var3.d0.c(false);
                                    break;
                                case 5:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 6:
                                    ga7 ga7Var4 = aa7Var3.d0;
                                    if (!ga7Var4.b) {
                                        lt1 lt1Var = (lt1) ga7Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) ga7Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    aa7Var3.d0.c(true);
                                    break;
                                case 8:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) aa7Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) aa7Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    i97 i97Var6 = bw1Var4.x5;
                                    if (i97Var6 != null) {
                                        i62 = ((e) bw1Var4).currentAccount;
                                        e97 e97Var = bw1Var4.F5;
                                        i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    i97 i97Var7 = aa7Var3.d0.d;
                                    if (i97Var7.o) {
                                        boolean z8 = !i97Var7.q;
                                        i97Var7.q = z8;
                                        aa7Var3.H.a(z8, true);
                                        aa7Var3.I.a(i97Var7.q, true);
                                        if (aa7Var3.r.e.size() > 0 && (message2 = ((e97) aa7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = i97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (aa7Var3.r.f.size() > 0 && (message = ((e97) aa7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = i97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        aa7Var3.i();
                                        aa7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    i97 i97Var8 = aa7Var3.d0.d;
                                    boolean z11 = i97Var8.r;
                                    i97Var8.r = !z11;
                                    aa7Var3.F.a(z11, true);
                                    if (aa7Var3.r.e.size() > 0 && (message4 = ((e97) aa7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = i97Var8.r;
                                    }
                                    if (aa7Var3.r.f.size() > 0 && (message3 = ((e97) aa7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = i97Var8.r;
                                    }
                                    aa7Var3.i();
                                    aa7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    b8 b8Var4 = new b8(1, ga7Var.G, context3, false, false);
                    this.E = b8Var4;
                    b8Var4.j(ag6.M0(2131746102, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    b8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                        public final /* synthetic */ aa7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b8;
                            aa7 aa7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    aa7Var3.d0.d.d = null;
                                    aa7Var3.e.e(false);
                                    aa7Var3.g(false, false);
                                    aa7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    u97 u97Var2 = aa7Var3.e;
                                    ga7 ga7Var2 = aa7Var3.d0;
                                    if (aa7Var3.a(null) != null) {
                                        if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                            ttb ttbVar = u97Var2.W;
                                            e97 a = aa7Var3.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                            i97 i97Var4 = ga7Var2.d;
                                            int i72 = u97Var2.u;
                                            i97Var4.e = i72;
                                            int i8 = u97Var2.v;
                                            i97Var4.f = i8;
                                            i97Var4.d = qv1.b(i72, i8, a);
                                            ga7Var2.b();
                                            ga7Var2.a(true);
                                            break;
                                        } else {
                                            aa7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    u97 u97Var3 = aa7Var3.e;
                                    ga7 ga7Var3 = aa7Var3.d0;
                                    i97 i97Var5 = ga7Var3.d;
                                    int i9 = ga7Var3.x;
                                    boolean z72 = ga7Var3.b;
                                    if (i97Var5.d != null && !z72) {
                                        i97Var5.d = null;
                                        u97Var3.e(false);
                                        aa7Var3.g(false, true);
                                        aa7Var3.l(true);
                                        break;
                                    } else if (u97Var3.v - u97Var3.u <= kh7.s1(i9).n4.Y1.f()) {
                                        e97 a2 = aa7Var3.a(null);
                                        if (a2 != null) {
                                            if (!u97Var3.w()) {
                                                i97Var5.e = 0;
                                                int min = Math.min(kh7.s1(i9).n4.Y1.f(), qv1.d(a2));
                                                i97Var5.f = min;
                                                i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                View b72 = aa7Var3.b();
                                                if (b72 instanceof ld2) {
                                                    u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                                }
                                                if (!z72) {
                                                    aa7Var3.s.getSwipeBack().e(aa7Var3.J);
                                                }
                                                aa7Var3.g(true, true);
                                                break;
                                            } else {
                                                i97Var5.e = u97Var3.u;
                                                i97Var5.f = u97Var3.v;
                                                ttb ttbVar2 = u97Var3.W;
                                                i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var3.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                ga7Var3.b();
                                                ga7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aa7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aa7Var3.d0.c(false);
                                    break;
                                case 4:
                                    aa7Var3.d0.c(false);
                                    break;
                                case 5:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 6:
                                    ga7 ga7Var4 = aa7Var3.d0;
                                    if (!ga7Var4.b) {
                                        lt1 lt1Var = (lt1) ga7Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) ga7Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    aa7Var3.d0.c(true);
                                    break;
                                case 8:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) aa7Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    aa7Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) aa7Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    i97 i97Var6 = bw1Var4.x5;
                                    if (i97Var6 != null) {
                                        i62 = ((e) bw1Var4).currentAccount;
                                        e97 e97Var = bw1Var4.F5;
                                        i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    i97 i97Var7 = aa7Var3.d0.d;
                                    if (i97Var7.o) {
                                        boolean z8 = !i97Var7.q;
                                        i97Var7.q = z8;
                                        aa7Var3.H.a(z8, true);
                                        aa7Var3.I.a(i97Var7.q, true);
                                        if (aa7Var3.r.e.size() > 0 && (message2 = ((e97) aa7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = i97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (aa7Var3.r.f.size() > 0 && (message = ((e97) aa7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = i97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        aa7Var3.i();
                                        aa7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    i97 i97Var8 = aa7Var3.d0.d;
                                    boolean z11 = i97Var8.r;
                                    i97Var8.r = !z11;
                                    aa7Var3.F.a(z11, true);
                                    if (aa7Var3.r.e.size() > 0 && (message4 = ((e97) aa7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = i97Var8.r;
                                    }
                                    if (aa7Var3.r.f.size() > 0 && (message3 = ((e97) aa7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = i97Var8.r;
                                    }
                                    aa7Var3.i();
                                    aa7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(b8Var4, j0f.c(f2, -1));
                    frameLayout2.addView(b8Var3, j0f.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, j0f.o(-1, 48));
                }
                if (!z2 && !i97Var.u) {
                    View k8Var2 = new k8(context3, ca7Var);
                    jwb.i(k8Var2, jwb.K(0.06f, lvb.E8), ca7Var);
                    k8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(k8Var2, j0f.o(-1, 8));
                }
                g(i97Var.d != null, false);
                b8 b8Var5 = new b8(1, ga7Var.G, context3, false, false);
                b8Var5.j(ag6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                b8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                    public final /* synthetic */ aa7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i62;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b62 = b9;
                        aa7 aa7Var3 = this.b;
                        switch (b62) {
                            case 0:
                                aa7Var3.d0.d.d = null;
                                aa7Var3.e.e(false);
                                aa7Var3.g(false, false);
                                aa7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                u97 u97Var2 = aa7Var3.e;
                                ga7 ga7Var2 = aa7Var3.d0;
                                if (aa7Var3.a(null) != null) {
                                    if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                        ttb ttbVar = u97Var2.W;
                                        e97 a = aa7Var3.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                        i97 i97Var4 = ga7Var2.d;
                                        int i72 = u97Var2.u;
                                        i97Var4.e = i72;
                                        int i8 = u97Var2.v;
                                        i97Var4.f = i8;
                                        i97Var4.d = qv1.b(i72, i8, a);
                                        ga7Var2.b();
                                        ga7Var2.a(true);
                                        break;
                                    } else {
                                        aa7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                u97 u97Var3 = aa7Var3.e;
                                ga7 ga7Var3 = aa7Var3.d0;
                                i97 i97Var5 = ga7Var3.d;
                                int i9 = ga7Var3.x;
                                boolean z72 = ga7Var3.b;
                                if (i97Var5.d != null && !z72) {
                                    i97Var5.d = null;
                                    u97Var3.e(false);
                                    aa7Var3.g(false, true);
                                    aa7Var3.l(true);
                                    break;
                                } else if (u97Var3.v - u97Var3.u <= kh7.s1(i9).n4.Y1.f()) {
                                    e97 a2 = aa7Var3.a(null);
                                    if (a2 != null) {
                                        if (!u97Var3.w()) {
                                            i97Var5.e = 0;
                                            int min = Math.min(kh7.s1(i9).n4.Y1.f(), qv1.d(a2));
                                            i97Var5.f = min;
                                            i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                            View b72 = aa7Var3.b();
                                            if (b72 instanceof ld2) {
                                                u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                            }
                                            if (!z72) {
                                                aa7Var3.s.getSwipeBack().e(aa7Var3.J);
                                            }
                                            aa7Var3.g(true, true);
                                            break;
                                        } else {
                                            i97Var5.e = u97Var3.u;
                                            i97Var5.f = u97Var3.v;
                                            ttb ttbVar2 = u97Var3.W;
                                            i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var3.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                            ga7Var3.b();
                                            ga7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    aa7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                aa7Var3.d0.c(false);
                                break;
                            case 4:
                                aa7Var3.d0.c(false);
                                break;
                            case 5:
                                aa7Var3.d0.a(true);
                                break;
                            case 6:
                                ga7 ga7Var4 = aa7Var3.d0;
                                if (!ga7Var4.b) {
                                    lt1 lt1Var = (lt1) ga7Var4;
                                    lt1Var.a(true);
                                    bw1 bw1Var = lt1Var.I;
                                    bw1Var.F5 = null;
                                    bw1Var.D5 = null;
                                    bw1Var.x5.f(null, null, bw1Var.l6, null);
                                    bw1Var.D6();
                                    break;
                                } else {
                                    lt1 lt1Var2 = (lt1) ga7Var4;
                                    lt1Var2.a(true);
                                    bw1 bw1Var2 = lt1Var2.I;
                                    bw1Var2.D5 = null;
                                    bw1Var2.dc(bw1Var2.F5);
                                    break;
                                }
                            case 7:
                                aa7Var3.d0.c(true);
                                break;
                            case 8:
                                aa7Var3.d0.a(true);
                                break;
                            case 9:
                                lt1 lt1Var3 = (lt1) aa7Var3.d0;
                                lt1Var3.a(true);
                                bw1 bw1Var3 = lt1Var3.I;
                                bw1Var3.x5.d(null, bw1Var3.l6);
                                bw1Var3.D6();
                                break;
                            case 10:
                                aa7Var3.d0.a(true);
                                break;
                            case 11:
                                lt1 lt1Var4 = (lt1) aa7Var3.d0;
                                lt1Var4.a(true);
                                bw1 bw1Var4 = lt1Var4.I;
                                bw1Var4.Y5 = null;
                                ns1 ns1Var = bw1Var4.a0;
                                if (ns1Var != null) {
                                    ns1Var.M3 = null;
                                    ns1Var.N3 = false;
                                }
                                i97 i97Var6 = bw1Var4.x5;
                                if (i97Var6 != null) {
                                    i62 = ((e) bw1Var4).currentAccount;
                                    e97 e97Var = bw1Var4.F5;
                                    i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                }
                                bw1Var4.D6();
                                break;
                            case 12:
                                i97 i97Var7 = aa7Var3.d0.d;
                                if (i97Var7.o) {
                                    boolean z8 = !i97Var7.q;
                                    i97Var7.q = z8;
                                    aa7Var3.H.a(z8, true);
                                    aa7Var3.I.a(i97Var7.q, true);
                                    if (aa7Var3.r.e.size() > 0 && (message2 = ((e97) aa7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = i97Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (aa7Var3.r.f.size() > 0 && (message = ((e97) aa7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = i97Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    aa7Var3.i();
                                    aa7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                i97 i97Var8 = aa7Var3.d0.d;
                                boolean z11 = i97Var8.r;
                                i97Var8.r = !z11;
                                aa7Var3.F.a(z11, true);
                                if (aa7Var3.r.e.size() > 0 && (message4 = ((e97) aa7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = i97Var8.r;
                                }
                                if (aa7Var3.r.f.size() > 0 && (message3 = ((e97) aa7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = i97Var8.r;
                                }
                                aa7Var3.i();
                                aa7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var5, j0f.o(-1, 48));
                b8 b8Var6 = new b8(1, ga7Var.G, context, false, true);
                b8Var6.j(ag6.M0(z4 ? 2131751317 : 2131751316, r11), R.drawable.msg_delete, r11);
                int i8 = lvb.q7;
                int i9 = lvb.p7;
                b8Var6.c(i8, i9);
                b8Var6.h(0.12f, i9);
                final byte b10 = 6;
                b8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                    public final /* synthetic */ aa7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i62;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b62 = b10;
                        aa7 aa7Var3 = this.b;
                        switch (b62) {
                            case 0:
                                aa7Var3.d0.d.d = null;
                                aa7Var3.e.e(false);
                                aa7Var3.g(false, false);
                                aa7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                u97 u97Var2 = aa7Var3.e;
                                ga7 ga7Var2 = aa7Var3.d0;
                                if (aa7Var3.a(null) != null) {
                                    if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                        ttb ttbVar = u97Var2.W;
                                        e97 a = aa7Var3.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                        i97 i97Var4 = ga7Var2.d;
                                        int i72 = u97Var2.u;
                                        i97Var4.e = i72;
                                        int i82 = u97Var2.v;
                                        i97Var4.f = i82;
                                        i97Var4.d = qv1.b(i72, i82, a);
                                        ga7Var2.b();
                                        ga7Var2.a(true);
                                        break;
                                    } else {
                                        aa7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                u97 u97Var3 = aa7Var3.e;
                                ga7 ga7Var3 = aa7Var3.d0;
                                i97 i97Var5 = ga7Var3.d;
                                int i92 = ga7Var3.x;
                                boolean z72 = ga7Var3.b;
                                if (i97Var5.d != null && !z72) {
                                    i97Var5.d = null;
                                    u97Var3.e(false);
                                    aa7Var3.g(false, true);
                                    aa7Var3.l(true);
                                    break;
                                } else if (u97Var3.v - u97Var3.u <= kh7.s1(i92).n4.Y1.f()) {
                                    e97 a2 = aa7Var3.a(null);
                                    if (a2 != null) {
                                        if (!u97Var3.w()) {
                                            i97Var5.e = 0;
                                            int min = Math.min(kh7.s1(i92).n4.Y1.f(), qv1.d(a2));
                                            i97Var5.f = min;
                                            i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                            View b72 = aa7Var3.b();
                                            if (b72 instanceof ld2) {
                                                u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                            }
                                            if (!z72) {
                                                aa7Var3.s.getSwipeBack().e(aa7Var3.J);
                                            }
                                            aa7Var3.g(true, true);
                                            break;
                                        } else {
                                            i97Var5.e = u97Var3.u;
                                            i97Var5.f = u97Var3.v;
                                            ttb ttbVar2 = u97Var3.W;
                                            i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var3.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                            ga7Var3.b();
                                            ga7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    aa7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                aa7Var3.d0.c(false);
                                break;
                            case 4:
                                aa7Var3.d0.c(false);
                                break;
                            case 5:
                                aa7Var3.d0.a(true);
                                break;
                            case 6:
                                ga7 ga7Var4 = aa7Var3.d0;
                                if (!ga7Var4.b) {
                                    lt1 lt1Var = (lt1) ga7Var4;
                                    lt1Var.a(true);
                                    bw1 bw1Var = lt1Var.I;
                                    bw1Var.F5 = null;
                                    bw1Var.D5 = null;
                                    bw1Var.x5.f(null, null, bw1Var.l6, null);
                                    bw1Var.D6();
                                    break;
                                } else {
                                    lt1 lt1Var2 = (lt1) ga7Var4;
                                    lt1Var2.a(true);
                                    bw1 bw1Var2 = lt1Var2.I;
                                    bw1Var2.D5 = null;
                                    bw1Var2.dc(bw1Var2.F5);
                                    break;
                                }
                            case 7:
                                aa7Var3.d0.c(true);
                                break;
                            case 8:
                                aa7Var3.d0.a(true);
                                break;
                            case 9:
                                lt1 lt1Var3 = (lt1) aa7Var3.d0;
                                lt1Var3.a(true);
                                bw1 bw1Var3 = lt1Var3.I;
                                bw1Var3.x5.d(null, bw1Var3.l6);
                                bw1Var3.D6();
                                break;
                            case 10:
                                aa7Var3.d0.a(true);
                                break;
                            case 11:
                                lt1 lt1Var4 = (lt1) aa7Var3.d0;
                                lt1Var4.a(true);
                                bw1 bw1Var4 = lt1Var4.I;
                                bw1Var4.Y5 = null;
                                ns1 ns1Var = bw1Var4.a0;
                                if (ns1Var != null) {
                                    ns1Var.M3 = null;
                                    ns1Var.N3 = false;
                                }
                                i97 i97Var6 = bw1Var4.x5;
                                if (i97Var6 != null) {
                                    i62 = ((e) bw1Var4).currentAccount;
                                    e97 e97Var = bw1Var4.F5;
                                    i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                }
                                bw1Var4.D6();
                                break;
                            case 12:
                                i97 i97Var7 = aa7Var3.d0.d;
                                if (i97Var7.o) {
                                    boolean z8 = !i97Var7.q;
                                    i97Var7.q = z8;
                                    aa7Var3.H.a(z8, true);
                                    aa7Var3.I.a(i97Var7.q, true);
                                    if (aa7Var3.r.e.size() > 0 && (message2 = ((e97) aa7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = i97Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (aa7Var3.r.f.size() > 0 && (message = ((e97) aa7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = i97Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    aa7Var3.i();
                                    aa7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                i97 i97Var8 = aa7Var3.d0.d;
                                boolean z11 = i97Var8.r;
                                i97Var8.r = !z11;
                                aa7Var3.F.a(z11, true);
                                if (aa7Var3.r.e.size() > 0 && (message4 = ((e97) aa7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = i97Var8.r;
                                }
                                if (aa7Var3.r.f.size() > 0 && (message3 = ((e97) aa7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = i97Var8.r;
                                }
                                aa7Var3.i();
                                aa7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var6, j0f.o(-1, 48));
                context2 = context;
                aa7Var2 = this;
                viewOutlineProvider = r11;
                i2 = aa7Var2.a;
                if (i2 == 1) {
                    aa7Var2.r = i97Var.b;
                } else if (i2 == 0) {
                    aa7Var2.r = i97Var.a;
                } else if (i2 == 2) {
                    aa7Var2.r = i97Var.c;
                }
                m = aa7Var2.e.m(context2);
                aa7Var2.d = m;
                m.setElevation(pl.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                aa7Var2.addView(m, j0f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pl.p, 0.0f, 0.0f));
                aa7Var2.e.Q(aa7Var2.f);
            }
        }
        i97Var = i97Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || i97Var.b == null) {
            final aa7 aa7Var3 = this;
            aa7Var = aa7Var3;
            if (i == 2) {
                aa7Var = aa7Var3;
                if (i97Var.c != null) {
                    fa7 fa7Var3 = new fa7(context, R.raw.position_below, ag6.M0(2131748670, null), R.raw.position_above, ag6.M0(2131748666, null), ga7Var.G);
                    aa7Var3.F = fa7Var3;
                    fa7Var3.a(!i97Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(fa7Var3, j0f.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    aa7Var3.G = frameLayout3;
                    int i10 = lvb.I5;
                    fg0 Y2 = lvb.Y(lvb.v0(i10, ca7Var), 0, 0);
                    fwb M2 = jwb.M(i10);
                    frameLayout3.setBackground(Y2);
                    jwb.j(frameLayout3, Y2, null, M2, ca7Var);
                    fa7 fa7Var4 = new fa7(context, R.raw.media_shrink, ag6.M0(2131748642, null), R.raw.media_enlarge, ag6.M0(2131748641, null), ga7Var.G);
                    aa7Var3.H = fa7Var4;
                    fa7Var4.setBackground(null);
                    fa7Var4.setVisibility(i97Var.p ? 4 : 0);
                    frameLayout3.addView(fa7Var4, j0f.o(-1, 48));
                    fa7 fa7Var5 = new fa7(context, R.raw.media_shrink, ag6.M0(2131748628, null), R.raw.media_enlarge, ag6.M0(2131748627, null), ga7Var.G);
                    aa7Var3.I = fa7Var5;
                    fa7Var5.setBackground(null);
                    fa7Var5.setVisibility(!i97Var.p ? 4 : 0);
                    frameLayout3.setAlpha(i97Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(fa7Var5, j0f.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, j0f.o(-1, 48));
                    frameLayout3.setVisibility((!i97Var.n || i97Var.o) ? 0 : 8);
                    fa7Var4.a(i97Var.q, false);
                    fa7Var5.a(i97Var.q, false);
                    View k8Var3 = new k8(context, ca7Var);
                    jwb.i(k8Var3, jwb.K(0.06f, lvb.E8), ca7Var);
                    k8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(k8Var3, j0f.o(-1, 8));
                    b8 b8Var7 = new b8(1, ga7Var.G, context, false, false);
                    b8Var7.j(ag6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    b8Var7.setOnClickListener(new View.OnClickListener(aa7Var3) { // from class: o97
                        public final /* synthetic */ aa7 b;

                        {
                            this.b = aa7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b11;
                            aa7 aa7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    aa7Var32.d0.d.d = null;
                                    aa7Var32.e.e(false);
                                    aa7Var32.g(false, false);
                                    aa7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    u97 u97Var2 = aa7Var32.e;
                                    ga7 ga7Var2 = aa7Var32.d0;
                                    if (aa7Var32.a(null) != null) {
                                        if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                            ttb ttbVar = u97Var2.W;
                                            e97 a = aa7Var32.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                            i97 i97Var4 = ga7Var2.d;
                                            int i72 = u97Var2.u;
                                            i97Var4.e = i72;
                                            int i82 = u97Var2.v;
                                            i97Var4.f = i82;
                                            i97Var4.d = qv1.b(i72, i82, a);
                                            ga7Var2.b();
                                            ga7Var2.a(true);
                                            break;
                                        } else {
                                            aa7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    u97 u97Var3 = aa7Var32.e;
                                    ga7 ga7Var3 = aa7Var32.d0;
                                    i97 i97Var5 = ga7Var3.d;
                                    int i92 = ga7Var3.x;
                                    boolean z72 = ga7Var3.b;
                                    if (i97Var5.d != null && !z72) {
                                        i97Var5.d = null;
                                        u97Var3.e(false);
                                        aa7Var32.g(false, true);
                                        aa7Var32.l(true);
                                        break;
                                    } else if (u97Var3.v - u97Var3.u <= kh7.s1(i92).n4.Y1.f()) {
                                        e97 a2 = aa7Var32.a(null);
                                        if (a2 != null) {
                                            if (!u97Var3.w()) {
                                                i97Var5.e = 0;
                                                int min = Math.min(kh7.s1(i92).n4.Y1.f(), qv1.d(a2));
                                                i97Var5.f = min;
                                                i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                View b72 = aa7Var32.b();
                                                if (b72 instanceof ld2) {
                                                    u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                                }
                                                if (!z72) {
                                                    aa7Var32.s.getSwipeBack().e(aa7Var32.J);
                                                }
                                                aa7Var32.g(true, true);
                                                break;
                                            } else {
                                                i97Var5.e = u97Var3.u;
                                                i97Var5.f = u97Var3.v;
                                                ttb ttbVar2 = u97Var3.W;
                                                i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var32.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                ga7Var3.b();
                                                ga7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aa7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aa7Var32.d0.c(false);
                                    break;
                                case 4:
                                    aa7Var32.d0.c(false);
                                    break;
                                case 5:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 6:
                                    ga7 ga7Var4 = aa7Var32.d0;
                                    if (!ga7Var4.b) {
                                        lt1 lt1Var = (lt1) ga7Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) ga7Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    aa7Var32.d0.c(true);
                                    break;
                                case 8:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) aa7Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) aa7Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    i97 i97Var6 = bw1Var4.x5;
                                    if (i97Var6 != null) {
                                        i62 = ((e) bw1Var4).currentAccount;
                                        e97 e97Var = bw1Var4.F5;
                                        i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    i97 i97Var7 = aa7Var32.d0.d;
                                    if (i97Var7.o) {
                                        boolean z8 = !i97Var7.q;
                                        i97Var7.q = z8;
                                        aa7Var32.H.a(z8, true);
                                        aa7Var32.I.a(i97Var7.q, true);
                                        if (aa7Var32.r.e.size() > 0 && (message2 = ((e97) aa7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = i97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (aa7Var32.r.f.size() > 0 && (message = ((e97) aa7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = i97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        aa7Var32.i();
                                        aa7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    i97 i97Var8 = aa7Var32.d0.d;
                                    boolean z11 = i97Var8.r;
                                    i97Var8.r = !z11;
                                    aa7Var32.F.a(z11, true);
                                    if (aa7Var32.r.e.size() > 0 && (message4 = ((e97) aa7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = i97Var8.r;
                                    }
                                    if (aa7Var32.r.f.size() > 0 && (message3 = ((e97) aa7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = i97Var8.r;
                                    }
                                    aa7Var32.i();
                                    aa7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var7, j0f.o(-1, 48));
                    b8 b8Var8 = new b8(1, ga7Var.G, context, false, true);
                    context2 = context;
                    b8Var8.j(ag6.M0(2131751318, null), R.drawable.msg_delete, null);
                    int i11 = lvb.q7;
                    int i12 = lvb.p7;
                    b8Var8.c(i11, i12);
                    final byte b12 = 11;
                    b8Var8.setOnClickListener(new View.OnClickListener(aa7Var3) { // from class: o97
                        public final /* synthetic */ aa7 b;

                        {
                            this.b = aa7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b12;
                            aa7 aa7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    aa7Var32.d0.d.d = null;
                                    aa7Var32.e.e(false);
                                    aa7Var32.g(false, false);
                                    aa7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    u97 u97Var2 = aa7Var32.e;
                                    ga7 ga7Var2 = aa7Var32.d0;
                                    if (aa7Var32.a(null) != null) {
                                        if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                            ttb ttbVar = u97Var2.W;
                                            e97 a = aa7Var32.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                            i97 i97Var4 = ga7Var2.d;
                                            int i72 = u97Var2.u;
                                            i97Var4.e = i72;
                                            int i82 = u97Var2.v;
                                            i97Var4.f = i82;
                                            i97Var4.d = qv1.b(i72, i82, a);
                                            ga7Var2.b();
                                            ga7Var2.a(true);
                                            break;
                                        } else {
                                            aa7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    u97 u97Var3 = aa7Var32.e;
                                    ga7 ga7Var3 = aa7Var32.d0;
                                    i97 i97Var5 = ga7Var3.d;
                                    int i92 = ga7Var3.x;
                                    boolean z72 = ga7Var3.b;
                                    if (i97Var5.d != null && !z72) {
                                        i97Var5.d = null;
                                        u97Var3.e(false);
                                        aa7Var32.g(false, true);
                                        aa7Var32.l(true);
                                        break;
                                    } else if (u97Var3.v - u97Var3.u <= kh7.s1(i92).n4.Y1.f()) {
                                        e97 a2 = aa7Var32.a(null);
                                        if (a2 != null) {
                                            if (!u97Var3.w()) {
                                                i97Var5.e = 0;
                                                int min = Math.min(kh7.s1(i92).n4.Y1.f(), qv1.d(a2));
                                                i97Var5.f = min;
                                                i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                View b72 = aa7Var32.b();
                                                if (b72 instanceof ld2) {
                                                    u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                                }
                                                if (!z72) {
                                                    aa7Var32.s.getSwipeBack().e(aa7Var32.J);
                                                }
                                                aa7Var32.g(true, true);
                                                break;
                                            } else {
                                                i97Var5.e = u97Var3.u;
                                                i97Var5.f = u97Var3.v;
                                                ttb ttbVar2 = u97Var3.W;
                                                i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var32.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                ga7Var3.b();
                                                ga7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aa7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aa7Var32.d0.c(false);
                                    break;
                                case 4:
                                    aa7Var32.d0.c(false);
                                    break;
                                case 5:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 6:
                                    ga7 ga7Var4 = aa7Var32.d0;
                                    if (!ga7Var4.b) {
                                        lt1 lt1Var = (lt1) ga7Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) ga7Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    aa7Var32.d0.c(true);
                                    break;
                                case 8:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) aa7Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) aa7Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    i97 i97Var6 = bw1Var4.x5;
                                    if (i97Var6 != null) {
                                        i62 = ((e) bw1Var4).currentAccount;
                                        e97 e97Var = bw1Var4.F5;
                                        i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    i97 i97Var7 = aa7Var32.d0.d;
                                    if (i97Var7.o) {
                                        boolean z8 = !i97Var7.q;
                                        i97Var7.q = z8;
                                        aa7Var32.H.a(z8, true);
                                        aa7Var32.I.a(i97Var7.q, true);
                                        if (aa7Var32.r.e.size() > 0 && (message2 = ((e97) aa7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = i97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (aa7Var32.r.f.size() > 0 && (message = ((e97) aa7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = i97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        aa7Var32.i();
                                        aa7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    i97 i97Var8 = aa7Var32.d0.d;
                                    boolean z11 = i97Var8.r;
                                    i97Var8.r = !z11;
                                    aa7Var32.F.a(z11, true);
                                    if (aa7Var32.r.e.size() > 0 && (message4 = ((e97) aa7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = i97Var8.r;
                                    }
                                    if (aa7Var32.r.f.size() > 0 && (message3 = ((e97) aa7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = i97Var8.r;
                                    }
                                    aa7Var32.i();
                                    aa7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    b8Var8.h(0.12f, i12);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var8, j0f.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(aa7Var3) { // from class: o97
                        public final /* synthetic */ aa7 b;

                        {
                            this.b = aa7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b13;
                            aa7 aa7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    aa7Var32.d0.d.d = null;
                                    aa7Var32.e.e(false);
                                    aa7Var32.g(false, false);
                                    aa7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    u97 u97Var2 = aa7Var32.e;
                                    ga7 ga7Var2 = aa7Var32.d0;
                                    if (aa7Var32.a(null) != null) {
                                        if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                            ttb ttbVar = u97Var2.W;
                                            e97 a = aa7Var32.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                            i97 i97Var4 = ga7Var2.d;
                                            int i72 = u97Var2.u;
                                            i97Var4.e = i72;
                                            int i82 = u97Var2.v;
                                            i97Var4.f = i82;
                                            i97Var4.d = qv1.b(i72, i82, a);
                                            ga7Var2.b();
                                            ga7Var2.a(true);
                                            break;
                                        } else {
                                            aa7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    u97 u97Var3 = aa7Var32.e;
                                    ga7 ga7Var3 = aa7Var32.d0;
                                    i97 i97Var5 = ga7Var3.d;
                                    int i92 = ga7Var3.x;
                                    boolean z72 = ga7Var3.b;
                                    if (i97Var5.d != null && !z72) {
                                        i97Var5.d = null;
                                        u97Var3.e(false);
                                        aa7Var32.g(false, true);
                                        aa7Var32.l(true);
                                        break;
                                    } else if (u97Var3.v - u97Var3.u <= kh7.s1(i92).n4.Y1.f()) {
                                        e97 a2 = aa7Var32.a(null);
                                        if (a2 != null) {
                                            if (!u97Var3.w()) {
                                                i97Var5.e = 0;
                                                int min = Math.min(kh7.s1(i92).n4.Y1.f(), qv1.d(a2));
                                                i97Var5.f = min;
                                                i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                View b72 = aa7Var32.b();
                                                if (b72 instanceof ld2) {
                                                    u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                                }
                                                if (!z72) {
                                                    aa7Var32.s.getSwipeBack().e(aa7Var32.J);
                                                }
                                                aa7Var32.g(true, true);
                                                break;
                                            } else {
                                                i97Var5.e = u97Var3.u;
                                                i97Var5.f = u97Var3.v;
                                                ttb ttbVar2 = u97Var3.W;
                                                i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var32.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                ga7Var3.b();
                                                ga7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aa7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aa7Var32.d0.c(false);
                                    break;
                                case 4:
                                    aa7Var32.d0.c(false);
                                    break;
                                case 5:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 6:
                                    ga7 ga7Var4 = aa7Var32.d0;
                                    if (!ga7Var4.b) {
                                        lt1 lt1Var = (lt1) ga7Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) ga7Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    aa7Var32.d0.c(true);
                                    break;
                                case 8:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) aa7Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) aa7Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    i97 i97Var6 = bw1Var4.x5;
                                    if (i97Var6 != null) {
                                        i62 = ((e) bw1Var4).currentAccount;
                                        e97 e97Var = bw1Var4.F5;
                                        i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    i97 i97Var7 = aa7Var32.d0.d;
                                    if (i97Var7.o) {
                                        boolean z8 = !i97Var7.q;
                                        i97Var7.q = z8;
                                        aa7Var32.H.a(z8, true);
                                        aa7Var32.I.a(i97Var7.q, true);
                                        if (aa7Var32.r.e.size() > 0 && (message2 = ((e97) aa7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = i97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (aa7Var32.r.f.size() > 0 && (message = ((e97) aa7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = i97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        aa7Var32.i();
                                        aa7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    i97 i97Var8 = aa7Var32.d0.d;
                                    boolean z11 = i97Var8.r;
                                    i97Var8.r = !z11;
                                    aa7Var32.F.a(z11, true);
                                    if (aa7Var32.r.e.size() > 0 && (message4 = ((e97) aa7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = i97Var8.r;
                                    }
                                    if (aa7Var32.r.f.size() > 0 && (message3 = ((e97) aa7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = i97Var8.r;
                                    }
                                    aa7Var32.i();
                                    aa7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    fa7Var3.setOnClickListener(new View.OnClickListener(aa7Var3) { // from class: o97
                        public final /* synthetic */ aa7 b;

                        {
                            this.b = aa7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b62 = b14;
                            aa7 aa7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    aa7Var32.d0.d.d = null;
                                    aa7Var32.e.e(false);
                                    aa7Var32.g(false, false);
                                    aa7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    u97 u97Var2 = aa7Var32.e;
                                    ga7 ga7Var2 = aa7Var32.d0;
                                    if (aa7Var32.a(null) != null) {
                                        if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                            ttb ttbVar = u97Var2.W;
                                            e97 a = aa7Var32.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                            i97 i97Var4 = ga7Var2.d;
                                            int i72 = u97Var2.u;
                                            i97Var4.e = i72;
                                            int i82 = u97Var2.v;
                                            i97Var4.f = i82;
                                            i97Var4.d = qv1.b(i72, i82, a);
                                            ga7Var2.b();
                                            ga7Var2.a(true);
                                            break;
                                        } else {
                                            aa7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    u97 u97Var3 = aa7Var32.e;
                                    ga7 ga7Var3 = aa7Var32.d0;
                                    i97 i97Var5 = ga7Var3.d;
                                    int i92 = ga7Var3.x;
                                    boolean z72 = ga7Var3.b;
                                    if (i97Var5.d != null && !z72) {
                                        i97Var5.d = null;
                                        u97Var3.e(false);
                                        aa7Var32.g(false, true);
                                        aa7Var32.l(true);
                                        break;
                                    } else if (u97Var3.v - u97Var3.u <= kh7.s1(i92).n4.Y1.f()) {
                                        e97 a2 = aa7Var32.a(null);
                                        if (a2 != null) {
                                            if (!u97Var3.w()) {
                                                i97Var5.e = 0;
                                                int min = Math.min(kh7.s1(i92).n4.Y1.f(), qv1.d(a2));
                                                i97Var5.f = min;
                                                i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                                View b72 = aa7Var32.b();
                                                if (b72 instanceof ld2) {
                                                    u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                                }
                                                if (!z72) {
                                                    aa7Var32.s.getSwipeBack().e(aa7Var32.J);
                                                }
                                                aa7Var32.g(true, true);
                                                break;
                                            } else {
                                                i97Var5.e = u97Var3.u;
                                                i97Var5.f = u97Var3.v;
                                                ttb ttbVar2 = u97Var3.W;
                                                i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var32.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                                ga7Var3.b();
                                                ga7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aa7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aa7Var32.d0.c(false);
                                    break;
                                case 4:
                                    aa7Var32.d0.c(false);
                                    break;
                                case 5:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 6:
                                    ga7 ga7Var4 = aa7Var32.d0;
                                    if (!ga7Var4.b) {
                                        lt1 lt1Var = (lt1) ga7Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) ga7Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    aa7Var32.d0.c(true);
                                    break;
                                case 8:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) aa7Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    aa7Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) aa7Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    i97 i97Var6 = bw1Var4.x5;
                                    if (i97Var6 != null) {
                                        i62 = ((e) bw1Var4).currentAccount;
                                        e97 e97Var = bw1Var4.F5;
                                        i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    i97 i97Var7 = aa7Var32.d0.d;
                                    if (i97Var7.o) {
                                        boolean z8 = !i97Var7.q;
                                        i97Var7.q = z8;
                                        aa7Var32.H.a(z8, true);
                                        aa7Var32.I.a(i97Var7.q, true);
                                        if (aa7Var32.r.e.size() > 0 && (message2 = ((e97) aa7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = i97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (aa7Var32.r.f.size() > 0 && (message = ((e97) aa7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = i97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        aa7Var32.i();
                                        aa7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    i97 i97Var8 = aa7Var32.d0.d;
                                    boolean z11 = i97Var8.r;
                                    i97Var8.r = !z11;
                                    aa7Var32.F.a(z11, true);
                                    if (aa7Var32.r.e.size() > 0 && (message4 = ((e97) aa7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = i97Var8.r;
                                    }
                                    if (aa7Var32.r.f.size() > 0 && (message3 = ((e97) aa7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = i97Var8.r;
                                    }
                                    aa7Var32.i();
                                    aa7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    aa7Var2 = aa7Var3;
                    i2 = aa7Var2.a;
                    if (i2 == 1) {
                    }
                    m = aa7Var2.e.m(context2);
                    aa7Var2.d = m;
                    m.setElevation(pl.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    aa7Var2.addView(m, j0f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pl.p, 0.0f, 0.0f));
                    aa7Var2.e.Q(aa7Var2.f);
                }
            }
        } else {
            if (!nic.h(ga7Var.x).p()) {
                for (int i13 = 0; i13 < i97Var.b.e.size(); i13++) {
                    if (((e97) i97Var.b.e.get(i13)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            fa7 fa7Var6 = new fa7(context, R.raw.name_hide, ag6.M0(i97Var.j ? 2131745004 : 2131745003, null), R.raw.name_show, ag6.M0(i97Var.j ? 2131749055 : 2131749054, null), ga7Var.G);
            this.s.a(fa7Var6, j0f.o(-1, 48));
            if (i97Var.g) {
                fa7Var = fa7Var6;
                fa7 fa7Var7 = new fa7(context, R.raw.caption_hide, ag6.M0(2131745016, null), R.raw.caption_show, ag6.M0(2131749067, null), ga7Var.G);
                fa7Var7.a(i97Var.l, false);
                this.s.a(fa7Var7, j0f.o(-1, 48));
                fa7Var2 = fa7Var7;
            } else {
                fa7Var = fa7Var6;
                fa7Var2 = null;
            }
            b8 b8Var9 = new b8(0, ga7Var.G, context, true, false);
            final byte b15 = 7;
            b8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                public final /* synthetic */ aa7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i62;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b62 = b15;
                    aa7 aa7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            aa7Var32.d0.d.d = null;
                            aa7Var32.e.e(false);
                            aa7Var32.g(false, false);
                            aa7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            u97 u97Var2 = aa7Var32.e;
                            ga7 ga7Var2 = aa7Var32.d0;
                            if (aa7Var32.a(null) != null) {
                                if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                    ttb ttbVar = u97Var2.W;
                                    e97 a = aa7Var32.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                    i97 i97Var4 = ga7Var2.d;
                                    int i72 = u97Var2.u;
                                    i97Var4.e = i72;
                                    int i82 = u97Var2.v;
                                    i97Var4.f = i82;
                                    i97Var4.d = qv1.b(i72, i82, a);
                                    ga7Var2.b();
                                    ga7Var2.a(true);
                                    break;
                                } else {
                                    aa7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            u97 u97Var3 = aa7Var32.e;
                            ga7 ga7Var3 = aa7Var32.d0;
                            i97 i97Var5 = ga7Var3.d;
                            int i92 = ga7Var3.x;
                            boolean z72 = ga7Var3.b;
                            if (i97Var5.d != null && !z72) {
                                i97Var5.d = null;
                                u97Var3.e(false);
                                aa7Var32.g(false, true);
                                aa7Var32.l(true);
                                break;
                            } else if (u97Var3.v - u97Var3.u <= kh7.s1(i92).n4.Y1.f()) {
                                e97 a2 = aa7Var32.a(null);
                                if (a2 != null) {
                                    if (!u97Var3.w()) {
                                        i97Var5.e = 0;
                                        int min = Math.min(kh7.s1(i92).n4.Y1.f(), qv1.d(a2));
                                        i97Var5.f = min;
                                        i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                        View b72 = aa7Var32.b();
                                        if (b72 instanceof ld2) {
                                            u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                        }
                                        if (!z72) {
                                            aa7Var32.s.getSwipeBack().e(aa7Var32.J);
                                        }
                                        aa7Var32.g(true, true);
                                        break;
                                    } else {
                                        i97Var5.e = u97Var3.u;
                                        i97Var5.f = u97Var3.v;
                                        ttb ttbVar2 = u97Var3.W;
                                        i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var32.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                        ga7Var3.b();
                                        ga7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                aa7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            aa7Var32.d0.c(false);
                            break;
                        case 4:
                            aa7Var32.d0.c(false);
                            break;
                        case 5:
                            aa7Var32.d0.a(true);
                            break;
                        case 6:
                            ga7 ga7Var4 = aa7Var32.d0;
                            if (!ga7Var4.b) {
                                lt1 lt1Var = (lt1) ga7Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) ga7Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            aa7Var32.d0.c(true);
                            break;
                        case 8:
                            aa7Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) aa7Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            aa7Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) aa7Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            i97 i97Var6 = bw1Var4.x5;
                            if (i97Var6 != null) {
                                i62 = ((e) bw1Var4).currentAccount;
                                e97 e97Var = bw1Var4.F5;
                                i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            i97 i97Var7 = aa7Var32.d0.d;
                            if (i97Var7.o) {
                                boolean z8 = !i97Var7.q;
                                i97Var7.q = z8;
                                aa7Var32.H.a(z8, true);
                                aa7Var32.I.a(i97Var7.q, true);
                                if (aa7Var32.r.e.size() > 0 && (message2 = ((e97) aa7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = i97Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (aa7Var32.r.f.size() > 0 && (message = ((e97) aa7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = i97Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                aa7Var32.i();
                                aa7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            i97 i97Var8 = aa7Var32.d0.d;
                            boolean z11 = i97Var8.r;
                            i97Var8.r = !z11;
                            aa7Var32.F.a(z11, true);
                            if (aa7Var32.r.e.size() > 0 && (message4 = ((e97) aa7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = i97Var8.r;
                            }
                            if (aa7Var32.r.f.size() > 0 && (message3 = ((e97) aa7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = i97Var8.r;
                            }
                            aa7Var32.i();
                            aa7Var32.V = true;
                            break;
                    }
                }
            });
            b8Var9.j(ag6.M0(2131752505, null), R.drawable.msg_forward_replace, null);
            this.s.a(b8Var9, j0f.o(-1, 48));
            k8 k8Var4 = new k8(context, ca7Var);
            jwb.i(k8Var4, jwb.K(0.06f, lvb.E8), ca7Var);
            k8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(k8Var4, j0f.o(-1, 8));
            b8 b8Var10 = new b8(1, ga7Var.G, context, false, false);
            b8Var10.j(ag6.M0(2131754203, null), R.drawable.msg_select, null);
            b8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                public final /* synthetic */ aa7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i62;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b62 = b16;
                    aa7 aa7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            aa7Var32.d0.d.d = null;
                            aa7Var32.e.e(false);
                            aa7Var32.g(false, false);
                            aa7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            u97 u97Var2 = aa7Var32.e;
                            ga7 ga7Var2 = aa7Var32.d0;
                            if (aa7Var32.a(null) != null) {
                                if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                    ttb ttbVar = u97Var2.W;
                                    e97 a = aa7Var32.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                    i97 i97Var4 = ga7Var2.d;
                                    int i72 = u97Var2.u;
                                    i97Var4.e = i72;
                                    int i82 = u97Var2.v;
                                    i97Var4.f = i82;
                                    i97Var4.d = qv1.b(i72, i82, a);
                                    ga7Var2.b();
                                    ga7Var2.a(true);
                                    break;
                                } else {
                                    aa7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            u97 u97Var3 = aa7Var32.e;
                            ga7 ga7Var3 = aa7Var32.d0;
                            i97 i97Var5 = ga7Var3.d;
                            int i92 = ga7Var3.x;
                            boolean z72 = ga7Var3.b;
                            if (i97Var5.d != null && !z72) {
                                i97Var5.d = null;
                                u97Var3.e(false);
                                aa7Var32.g(false, true);
                                aa7Var32.l(true);
                                break;
                            } else if (u97Var3.v - u97Var3.u <= kh7.s1(i92).n4.Y1.f()) {
                                e97 a2 = aa7Var32.a(null);
                                if (a2 != null) {
                                    if (!u97Var3.w()) {
                                        i97Var5.e = 0;
                                        int min = Math.min(kh7.s1(i92).n4.Y1.f(), qv1.d(a2));
                                        i97Var5.f = min;
                                        i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                        View b72 = aa7Var32.b();
                                        if (b72 instanceof ld2) {
                                            u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                        }
                                        if (!z72) {
                                            aa7Var32.s.getSwipeBack().e(aa7Var32.J);
                                        }
                                        aa7Var32.g(true, true);
                                        break;
                                    } else {
                                        i97Var5.e = u97Var3.u;
                                        i97Var5.f = u97Var3.v;
                                        ttb ttbVar2 = u97Var3.W;
                                        i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var32.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                        ga7Var3.b();
                                        ga7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                aa7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            aa7Var32.d0.c(false);
                            break;
                        case 4:
                            aa7Var32.d0.c(false);
                            break;
                        case 5:
                            aa7Var32.d0.a(true);
                            break;
                        case 6:
                            ga7 ga7Var4 = aa7Var32.d0;
                            if (!ga7Var4.b) {
                                lt1 lt1Var = (lt1) ga7Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) ga7Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            aa7Var32.d0.c(true);
                            break;
                        case 8:
                            aa7Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) aa7Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            aa7Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) aa7Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            i97 i97Var6 = bw1Var4.x5;
                            if (i97Var6 != null) {
                                i62 = ((e) bw1Var4).currentAccount;
                                e97 e97Var = bw1Var4.F5;
                                i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            i97 i97Var7 = aa7Var32.d0.d;
                            if (i97Var7.o) {
                                boolean z8 = !i97Var7.q;
                                i97Var7.q = z8;
                                aa7Var32.H.a(z8, true);
                                aa7Var32.I.a(i97Var7.q, true);
                                if (aa7Var32.r.e.size() > 0 && (message2 = ((e97) aa7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = i97Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (aa7Var32.r.f.size() > 0 && (message = ((e97) aa7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = i97Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                aa7Var32.i();
                                aa7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            i97 i97Var8 = aa7Var32.d0.d;
                            boolean z11 = i97Var8.r;
                            i97Var8.r = !z11;
                            aa7Var32.F.a(z11, true);
                            if (aa7Var32.r.e.size() > 0 && (message4 = ((e97) aa7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = i97Var8.r;
                            }
                            if (aa7Var32.r.f.size() > 0 && (message3 = ((e97) aa7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = i97Var8.r;
                            }
                            aa7Var32.i();
                            aa7Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(b8Var10, j0f.o(-1, 48));
            b8 b8Var11 = new b8(1, ga7Var.G, context, false, true);
            b8Var11.j(ag6.M0(2131751319, null), R.drawable.msg_delete, null);
            int i14 = lvb.q7;
            int i15 = lvb.p7;
            b8Var11.c(i14, i15);
            final byte b17 = 9;
            b8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: o97
                public final /* synthetic */ aa7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i62;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b62 = b17;
                    aa7 aa7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            aa7Var32.d0.d.d = null;
                            aa7Var32.e.e(false);
                            aa7Var32.g(false, false);
                            aa7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            u97 u97Var2 = aa7Var32.e;
                            ga7 ga7Var2 = aa7Var32.d0;
                            if (aa7Var32.a(null) != null) {
                                if (u97Var2.v - u97Var2.u <= kh7.s1(ga7Var2.x).n4.Y1.f()) {
                                    ttb ttbVar = u97Var2.W;
                                    e97 a = aa7Var32.a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                                    i97 i97Var4 = ga7Var2.d;
                                    int i72 = u97Var2.u;
                                    i97Var4.e = i72;
                                    int i82 = u97Var2.v;
                                    i97Var4.f = i82;
                                    i97Var4.d = qv1.b(i72, i82, a);
                                    ga7Var2.b();
                                    ga7Var2.a(true);
                                    break;
                                } else {
                                    aa7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            u97 u97Var3 = aa7Var32.e;
                            ga7 ga7Var3 = aa7Var32.d0;
                            i97 i97Var5 = ga7Var3.d;
                            int i92 = ga7Var3.x;
                            boolean z72 = ga7Var3.b;
                            if (i97Var5.d != null && !z72) {
                                i97Var5.d = null;
                                u97Var3.e(false);
                                aa7Var32.g(false, true);
                                aa7Var32.l(true);
                                break;
                            } else if (u97Var3.v - u97Var3.u <= kh7.s1(i92).n4.Y1.f()) {
                                e97 a2 = aa7Var32.a(null);
                                if (a2 != null) {
                                    if (!u97Var3.w()) {
                                        i97Var5.e = 0;
                                        int min = Math.min(kh7.s1(i92).n4.Y1.f(), qv1.d(a2));
                                        i97Var5.f = min;
                                        i97Var5.d = qv1.b(i97Var5.e, min, a2);
                                        View b72 = aa7Var32.b();
                                        if (b72 instanceof ld2) {
                                            u97Var3.Z((ld2) b72, i97Var5.e, i97Var5.f);
                                        }
                                        if (!z72) {
                                            aa7Var32.s.getSwipeBack().e(aa7Var32.J);
                                        }
                                        aa7Var32.g(true, true);
                                        break;
                                    } else {
                                        i97Var5.e = u97Var3.u;
                                        i97Var5.f = u97Var3.v;
                                        ttb ttbVar2 = u97Var3.W;
                                        i97Var5.d = qv1.b(i97Var5.e, i97Var5.f, aa7Var32.a(ttbVar2 != null ? ((ld2) ttbVar2).getMessageObject() : null));
                                        ga7Var3.b();
                                        ga7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                aa7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            aa7Var32.d0.c(false);
                            break;
                        case 4:
                            aa7Var32.d0.c(false);
                            break;
                        case 5:
                            aa7Var32.d0.a(true);
                            break;
                        case 6:
                            ga7 ga7Var4 = aa7Var32.d0;
                            if (!ga7Var4.b) {
                                lt1 lt1Var = (lt1) ga7Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) ga7Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            aa7Var32.d0.c(true);
                            break;
                        case 8:
                            aa7Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) aa7Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            aa7Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) aa7Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            i97 i97Var6 = bw1Var4.x5;
                            if (i97Var6 != null) {
                                i62 = ((e) bw1Var4).currentAccount;
                                e97 e97Var = bw1Var4.F5;
                                i97Var6.e(i62, null, null, e97Var == bw1Var4.m4 ? null : e97Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            i97 i97Var7 = aa7Var32.d0.d;
                            if (i97Var7.o) {
                                boolean z8 = !i97Var7.q;
                                i97Var7.q = z8;
                                aa7Var32.H.a(z8, true);
                                aa7Var32.I.a(i97Var7.q, true);
                                if (aa7Var32.r.e.size() > 0 && (message2 = ((e97) aa7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = i97Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (aa7Var32.r.f.size() > 0 && (message = ((e97) aa7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = i97Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                aa7Var32.i();
                                aa7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            i97 i97Var8 = aa7Var32.d0.d;
                            boolean z11 = i97Var8.r;
                            i97Var8.r = !z11;
                            aa7Var32.F.a(z11, true);
                            if (aa7Var32.r.e.size() > 0 && (message4 = ((e97) aa7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = i97Var8.r;
                            }
                            if (aa7Var32.r.f.size() > 0 && (message3 = ((e97) aa7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = i97Var8.r;
                            }
                            aa7Var32.i();
                            aa7Var32.V = true;
                            break;
                    }
                }
            });
            b8Var11.h(0.12f, i15);
            this.s.a(b8Var11, j0f.o(-1, 48));
            fa7 fa7Var8 = fa7Var;
            fa7Var8.a(i97Var.k, false);
            fa7 fa7Var9 = fa7Var2;
            aa7 aa7Var4 = this;
            fa7Var8.setOnClickListener(new s97(this, z, context, fa7Var9, fa7Var8, (byte) 0));
            aa7Var = aa7Var4;
            if (fa7Var9 != null) {
                fa7Var9.setOnClickListener(new d05(aa7Var4, fa7Var9, fa7Var8, (byte) 8));
                aa7Var = aa7Var4;
            }
        }
        context2 = context;
        aa7Var2 = aa7Var;
        i2 = aa7Var2.a;
        if (i2 == 1) {
        }
        m = aa7Var2.e.m(context2);
        aa7Var2.d = m;
        m.setElevation(pl.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        aa7Var2.addView(m, j0f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pl.p, 0.0f, 0.0f));
        aa7Var2.e.Q(aa7Var2.f);
    }

    public final e97 a(e97 e97Var) {
        z87 z87Var;
        i97 i97Var = this.d0.d;
        g97 g97Var = i97Var.a;
        if (g97Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = g97Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (z87Var = (z87) i97Var.a.d.valueAt(0)) == null) {
            return (e97) i97Var.a.e.get(0);
        }
        if (z87Var.i) {
            if (e97Var != null) {
                return e97Var;
            }
            qv1 qv1Var = i97Var.d;
            if (qv1Var != null) {
                return qv1Var.a;
            }
        }
        return z87Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        e97 a = a(null);
        if (a != null) {
            while (true) {
                su suVar = this.f;
                if (i >= suVar.getChildCount()) {
                    break;
                }
                childAt = suVar.getChildAt(i);
                so5 so5Var = (so5) childAt;
                i = (so5Var.getMessageObject() == null || !(so5Var.getMessageObject() == a || so5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final z87 c(e97 e97Var) {
        if (e97Var.d1() == 0) {
            return null;
        }
        z87 z87Var = (z87) this.r.d.get(e97Var.d1());
        if (z87Var == null || (z87Var.d.size() > 1 && z87Var.d(e97Var) != null)) {
            return z87Var;
        }
        return null;
    }

    public final boolean d(ld2 ld2Var) {
        e97 a;
        if (ld2Var == null || ld2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return ld2Var.getMessageObject() == a || ld2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        x91 x91Var = this.b;
        n97 n97Var = this.c;
        if (z) {
            n97Var.setTranslationY(0.0f);
            x91Var.invalidateOutline();
            x91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            n97Var.setTranslationY(i);
            x91Var.invalidateOutline();
            x91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + x91Var.getMeasuredHeight()) - pl.M(2.0f));
        }
        float x = x91Var.getX();
        xtb xtbVar = this.d;
        xtbVar.setTranslationX(x);
        xtbVar.setTranslationY(x91Var.getY());
    }

    public final void f() {
        ga7 ga7Var = this.d0;
        new c41(ga7Var, ga7Var.G).I(R.raw.error, ag6.M0(2131746111, null), ag6.M0(2131746110, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        if (this.d0.b) {
            z = false;
        }
        if (z2 && this.P == z) {
            return;
        }
        this.P = z;
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q = null;
        }
        b8 b8Var = this.E;
        b8 b8Var2 = this.y;
        t97 t97Var = this.x;
        t97 t97Var2 = this.w;
        if (!z2) {
            if (t97Var2 != null) {
                t97Var2.setAlpha(!z ? 1.0f : 0.0f);
                t97Var2.setVisibility(!z ? 0 : 4);
            }
            if (t97Var != null) {
                t97Var.setAlpha(z ? 1.0f : 0.0f);
                t97Var.setVisibility(z ? 0 : 4);
            }
            if (b8Var2 != null) {
                b8Var2.setAlpha(!z ? 1.0f : 0.0f);
                b8Var2.setVisibility(!z ? 0 : 4);
            }
            if (b8Var != null) {
                b8Var.setAlpha(z ? 1.0f : 0.0f);
                b8Var.setVisibility(z ? 0 : 4);
                return;
            }
            return;
        }
        this.Q = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (t97Var2 != null) {
            t97Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(t97Var2, (Property<t97, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (t97Var != null) {
            t97Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(t97Var, (Property<t97, Float>) property, z ? 1.0f : 0.0f));
        }
        if (b8Var2 != null) {
            b8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(b8Var2, (Property<b8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (b8Var != null) {
            b8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(b8Var, (Property<b8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.Q.playTogether(arrayList);
        this.Q.setDuration(360L);
        this.Q.setInterpolator(j63.h);
        this.Q.addListener(new ki4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(ld2 ld2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            i97 i97Var = this.d0.d;
            if (!i97Var.n && (uRLSpan = i97Var.w) != null && (webPage = i97Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                ld2Var.t3(uRLSpan);
                return;
            }
        }
        ld2Var.t3(null);
    }

    public final void i() {
        int i;
        ga7 ga7Var = this.d0;
        i97 i97Var = ga7Var.d;
        w97 w97Var = this.h;
        if (w97Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            e97 e97Var = (e97) this.r.f.get(i2);
            e97Var.M1 = true;
            e97Var.h2 = ga7Var.a;
            boolean z = i97Var.k;
            TLRPC.Message message = e97Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                e97Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                e97Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = i97Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = e97Var.k.media;
                        messageMedia2.webpage = i97Var.v;
                        boolean z2 = i97Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        e97Var.y = null;
                        e97Var.o0();
                        e97Var.p0 = null;
                        e97Var.q0 = null;
                        e97Var.n0 = null;
                        e97Var.o0 = null;
                        e97Var.r0(true);
                        e97Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (i97Var.l) {
                e97Var.z = null;
            } else {
                e97Var.k0();
            }
            if (e97Var.T3()) {
                h97 h97Var = (h97) e97Var.k.media;
                h97Var.results.total_voters = i97Var.l ? 0 : h97Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !i97Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            w97Var.U((z87) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        ga7 ga7Var = this.d0;
        boolean z = ga7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        su suVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(pl.M(8.0f) + suVar.getMeasuredWidth());
        } else {
            int measuredHeight = suVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < suVar.getChildCount(); i3++) {
                View childAt = suVar.getChildAt(i3);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            g97 g97Var = this.r;
            if (g97Var == null || i2 == 0 || i2 > g97Var.f.size()) {
                this.S = 0;
            } else {
                int d = a10.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((suVar.getMeasuredHeight() - this.S) + d) - ((int) ((((pl.q.y - (Build.VERSION.SDK_INT >= 35 ? pl.n : 0)) * 0.8f) - this.a0) - pl.M(8.0f))), this.S);
            }
            float y = cq1.y(getMeasuredHeight() - pl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - pl.M(8.0f)), 2.0f, pl.M(8.0f)) - this.S;
            this.T = y;
            if (y > pl.M(8.0f)) {
                this.T = pl.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        }
        if (this.L) {
            float f2 = this.T;
            int i4 = this.S;
            this.U = i4;
            e(f2, i4);
            return;
        }
        if (this.S == i && this.T == f) {
            return;
        }
        ValueAnimator valueAnimator = ga7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ga7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p97
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                aa7 aa7Var = aa7.this;
                int i5 = (int) ((aa7Var.S * floatValue) + (i * f3));
                aa7Var.U = i5;
                aa7Var.e((aa7Var.T * floatValue) + (f * f3), i5);
            }
        });
        ga7Var.h.setDuration(250L);
        ga7Var.h.setInterpolator(pc2.V);
        ga7Var.h.addListener(new sw4((Object) this, (byte) 22));
        pl.f3(ga7Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        e97 e97Var;
        ga7 ga7Var = this.d0;
        i97 i97Var = ga7Var.d;
        if (this.a == 0) {
            u97 u97Var = this.e;
            if (u97Var.v - u97Var.u <= kh7.s1(ga7Var.x).n4.Y1.f()) {
                ttb ttbVar = u97Var.W;
                e97 a = a(ttbVar != null ? ((ld2) ttbVar).getMessageObject() : null);
                if (i97Var.d != null && u97Var.w()) {
                    i97Var.e = u97Var.u;
                    i97Var.f = u97Var.v;
                    if (a != null) {
                        qv1 qv1Var = i97Var.d;
                        if (qv1Var.m || (e97Var = qv1Var.a) == null || e97Var.f1() != a.f1()) {
                            i97Var.d = qv1.b(i97Var.e, i97Var.f, a);
                            ga7Var.b();
                        }
                    }
                }
                u97Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        ga7 ga7Var = this.d0;
        TLRPC.User user = ga7Var.n;
        i97 i97Var = ga7Var.d;
        TLRPC.Chat chat = ga7Var.r;
        n97 n97Var = this.c;
        int i = this.a;
        if (i == 1) {
            g97 g97Var = i97Var.b;
            n97Var.b(ag6.G(g97Var == null ? 0 : g97Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            n97Var.a(!i97Var.h ? i97Var.m ? user != null ? ag6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? ag6.M0(2131750529, null) : ag6.M0(2131750530, null) : user != null ? ag6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? ag6.M0(2131750532, null) : ag6.M0(2131750533, null) : !i97Var.k ? user != null ? ag6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? ag6.M0(2131750529, null) : ag6.M0(2131750530, null) : user != null ? ag6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? ag6.M0(2131750532, null) : ag6.M0(2131750533, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    n97Var.b(ag6.M0(2131748291, null), z);
                    n97Var.a(ag6.M0(2131748292, null), z);
                    return;
                }
                return;
            }
            if (i97Var.d == null || !i97Var.a.j) {
                n97Var.b(ag6.M0(2131748288, null), z);
                n97Var.a(i97Var.a.j ? ag6.M0(2131748289, null) : "", z);
            } else {
                n97Var.b(ag6.M0(2131746556, null), z);
                n97Var.a(ag6.M0(2131746555, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            pl.e0(this.f, new wl3(this, (byte) 28));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.c0 = true;
        this.L = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.L = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        ga7 ga7Var = this.d0;
        ga7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = ga7Var.w;
        x91 x91Var = this.b;
        if (z2) {
            x91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) x91Var.getLayoutParams()).topMargin = pl.M(8.0f);
            ((ViewGroup.MarginLayoutParams) x91Var.getLayoutParams()).bottomMargin = pl.M(8.0f);
            x91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(pl.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) x91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) x91Var.getLayoutParams()).bottomMargin = 0;
            x91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - pl.M(6.0f)) - this.a0;
            if (x91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                x91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            x91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - x91Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                e97 e97Var = (e97) this.r.f.get(i4);
                e97Var.d2 = ga7Var.w ? x91Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - pl.M(16.0f);
                e97Var.S1 = false;
                e97Var.M1 = true;
                wr wrVar = this.n;
                if (wrVar != null) {
                    wrVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
