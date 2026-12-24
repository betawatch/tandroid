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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aj7 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final c8 H;
    public final fj7 I;
    public final FrameLayout J;
    public final fj7 K;
    public final fj7 L;
    public final int M;
    public final bb7 N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public AnimatorSet T;
    public final Rect U;
    public int V;
    public float W;
    public final int a;
    public int a0;
    public final ac1 b;
    public boolean b0;
    public final ni7 c;
    public boolean c0;
    public final x6c d;
    public int d0;
    public final ui7 e;
    public int e0;
    public final ew f;
    public boolean f0;
    public final /* synthetic */ gj7 g0;
    public final wi7 h;
    public final lt n;
    public hi7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final ti7 w;
    public final ti7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06d3  */
    /* JADX WARN: Type inference failed for: r11v8, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r2v54, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v55, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v60, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v61, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v62, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r35v0, types: [aj7, android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [ac1, android.view.View, android.view.ViewGroup, i6b] */
    /* JADX WARN: Type inference failed for: r3v6, types: [ko0] */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aj7(gj7 gj7Var, Context context, int i) {
        super(r5);
        ji7 ji7Var;
        Context context2;
        aj7 aj7Var;
        boolean z;
        fj7 fj7Var;
        fj7 fj7Var2;
        ViewOutlineProvider viewOutlineProvider;
        aj7 aj7Var2;
        int i2;
        x6c m;
        ?? r12;
        LinearLayout linearLayout;
        ji7 ji7Var2;
        boolean z2;
        Context context3 = context;
        this.g0 = gj7Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new bb7((Object) context3, (byte) 24);
        this.a = i;
        byte b3 = 10;
        setOnTouchListener(new c7(this, (byte) 10));
        ?? ac1Var = new ac1((byte) 6, context3, this);
        this.b = ac1Var;
        cj7 cj7Var = gj7Var.J;
        boolean z3 = gj7Var.b;
        ji7 ji7Var3 = gj7Var.d;
        Drawable m2 = ((wx1) cj7Var).m();
        if (((wx1) cj7Var).f == null) {
            int i3 = l8c.a;
        }
        ac1Var.O(m2);
        ac1Var.setOccupyStatusBar(false);
        ac1Var.setOutlineProvider(new co0(this, (byte) 7));
        ac1Var.setClipToOutline(true);
        ac1Var.setElevation(cn.M(4.0f));
        ni7 ni7Var = new ni7(context3, cj7Var);
        this.c = ni7Var;
        n9c.h(l8c.m8, cj7Var, ni7Var);
        ui7 ui7Var = new ui7(this);
        this.e = ui7Var;
        ui7Var.D = new su1(this, b);
        ew ewVar = new ew(this, context3, cj7Var, (byte) 27);
        this.f = ewVar;
        wi7 wi7Var = new wi7(this, ewVar, cj7Var);
        this.h = wi7Var;
        ewVar.setItemAnimator(wi7Var);
        ewVar.setOnScrollListener(new bt2(this, (byte) 28));
        ewVar.setOnItemClickListener(new xi7(this));
        lt ltVar = new lt(this, (byte) 5);
        this.n = ltVar;
        ewVar.setAdapter(ltVar);
        ewVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        mh7 mh7Var = new mh7(this, b);
        mh7Var.O = new wt0(this, b3);
        ewVar.setClipToPadding(false);
        ewVar.setLayoutManager(mh7Var);
        ewVar.i(new ym3((byte) 8));
        ac1Var.addView(ewVar);
        addView(ac1Var, mgf.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ac1Var.addView(ni7Var, mgf.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, cj7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new ri7(this, b));
        io0 c = gj7Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(fie.k(cj7Var));
        c.r(cn.M(8.0f));
        c.V.e = true;
        c.s(cn.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, mgf.c(-2.0f, -2));
        if (i == 0) {
            hi7 hi7Var = ji7Var3.a;
            boolean z4 = ji7Var3.s;
            if (hi7Var != null) {
                if (!hi7Var.j || ji7Var3.i) {
                    r12 = 0;
                    ji7Var = ji7Var3;
                } else {
                    LinearLayout j = dg9.j(context3, 1);
                    if (z3) {
                        linearLayout = j;
                        ji7Var2 = ji7Var3;
                        z2 = true;
                    } else {
                        ?? r9 = j;
                        ji7Var2 = ji7Var3;
                        c8 c8Var = new c8(0, gj7Var.J, context3, true, false);
                        c8Var.k(xo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                            public final /* synthetic */ aj7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b4 = b2;
                                aj7 aj7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        aj7Var3.g0.d.d = null;
                                        aj7Var3.e.e(false);
                                        aj7Var3.g(false, false);
                                        aj7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        ui7 ui7Var2 = aj7Var3.e;
                                        gj7 gj7Var2 = aj7Var3.g0;
                                        if (aj7Var3.a(null) != null) {
                                            if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                                t6c t6cVar = ui7Var2.W;
                                                fi7 a = aj7Var3.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                                ji7 ji7Var4 = gj7Var2.d;
                                                int i5 = ui7Var2.u;
                                                ji7Var4.e = i5;
                                                int i6 = ui7Var2.v;
                                                ji7Var4.f = i6;
                                                ji7Var4.d = nx1.b(i5, i6, a);
                                                gj7Var2.b();
                                                gj7Var2.a(true);
                                                break;
                                            } else {
                                                aj7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        ui7 ui7Var3 = aj7Var3.e;
                                        gj7 gj7Var3 = aj7Var3.g0;
                                        ji7 ji7Var5 = gj7Var3.d;
                                        int i7 = gj7Var3.x;
                                        boolean z5 = gj7Var3.b;
                                        if (ji7Var5.d != null && !z5) {
                                            ji7Var5.d = null;
                                            ui7Var3.e(false);
                                            aj7Var3.g(false, true);
                                            aj7Var3.l(true);
                                            break;
                                        } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i7).r4.c2.f()) {
                                            fi7 a2 = aj7Var3.a(null);
                                            if (a2 != null) {
                                                if (!ui7Var3.w()) {
                                                    ji7Var5.e = 0;
                                                    int min = Math.min(pq7.v1(i7).r4.c2.f(), nx1.d(a2));
                                                    ji7Var5.f = min;
                                                    ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                    View b5 = aj7Var3.b();
                                                    if (b5 instanceof eg2) {
                                                        ui7Var3.Z((eg2) b5, ji7Var5.e, ji7Var5.f);
                                                    }
                                                    if (!z5) {
                                                        aj7Var3.s.getSwipeBack().e(aj7Var3.M);
                                                    }
                                                    aj7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    ji7Var5.e = ui7Var3.u;
                                                    ji7Var5.f = ui7Var3.v;
                                                    t6c t6cVar2 = ui7Var3.W;
                                                    ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var3.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                    gj7Var3.b();
                                                    gj7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            aj7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        aj7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        aj7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        aj7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        gj7 gj7Var4 = aj7Var3.g0;
                                        if (!gj7Var4.b) {
                                            hv1 hv1Var = (hv1) gj7Var4;
                                            hv1Var.a(true);
                                            yx1 yx1Var = hv1Var.L;
                                            yx1Var.J5 = null;
                                            yx1Var.H5 = null;
                                            yx1Var.B5.f(null, null, yx1Var.p6, null);
                                            yx1Var.K6();
                                            break;
                                        } else {
                                            hv1 hv1Var2 = (hv1) gj7Var4;
                                            hv1Var2.a(true);
                                            yx1 yx1Var2 = hv1Var2.L;
                                            yx1Var2.H5 = null;
                                            yx1Var2.oc(yx1Var2.J5);
                                            break;
                                        }
                                    case 7:
                                        aj7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        aj7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        hv1 hv1Var3 = (hv1) aj7Var3.g0;
                                        hv1Var3.a(true);
                                        yx1 yx1Var3 = hv1Var3.L;
                                        yx1Var3.B5.d(null, yx1Var3.p6);
                                        yx1Var3.K6();
                                        break;
                                    case 10:
                                        aj7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        hv1 hv1Var4 = (hv1) aj7Var3.g0;
                                        hv1Var4.a(true);
                                        yx1 yx1Var4 = hv1Var4.L;
                                        yx1Var4.c6 = null;
                                        lu1 lu1Var = yx1Var4.e0;
                                        if (lu1Var != null) {
                                            lu1Var.P3 = null;
                                            lu1Var.Q3 = false;
                                        }
                                        ji7 ji7Var6 = yx1Var4.B5;
                                        if (ji7Var6 != null) {
                                            i4 = ((e) yx1Var4).currentAccount;
                                            fi7 fi7Var = yx1Var4.J5;
                                            ji7Var6.e(i4, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                        }
                                        yx1Var4.K6();
                                        break;
                                    case 12:
                                        ji7 ji7Var7 = aj7Var3.g0.d;
                                        if (ji7Var7.o) {
                                            boolean z6 = !ji7Var7.q;
                                            ji7Var7.q = z6;
                                            aj7Var3.K.a(z6, true);
                                            aj7Var3.L.a(ji7Var7.q, true);
                                            if (aj7Var3.r.e.size() > 0 && (message2 = ((fi7) aj7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = ji7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (aj7Var3.r.f.size() > 0 && (message = ((fi7) aj7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = ji7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            aj7Var3.i();
                                            aj7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        ji7 ji7Var8 = aj7Var3.g0.d;
                                        boolean z9 = ji7Var8.r;
                                        ji7Var8.r = !z9;
                                        aj7Var3.I.a(z9, true);
                                        if (aj7Var3.r.e.size() > 0 && (message4 = ((fi7) aj7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = ji7Var8.r;
                                        }
                                        if (aj7Var3.r.f.size() > 0 && (message3 = ((fi7) aj7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = ji7Var8.r;
                                        }
                                        aj7Var3.i();
                                        aj7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var, mgf.o(-1, 48));
                        l8 l8Var = new l8(context3, cj7Var);
                        n9c.i(l8Var, n9c.K(0.06f, l8c.y8), cj7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        r9.addView(l8Var, mgf.o(-1, 8));
                        c8 c8Var2 = new c8(0, gj7Var.J, context3, false, true);
                        c8Var2.k(xo6.M0(2131745991, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                            public final /* synthetic */ aj7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b4 = z5;
                                aj7 aj7Var3 = this.b;
                                switch (b4) {
                                    case 0:
                                        aj7Var3.g0.d.d = null;
                                        aj7Var3.e.e(false);
                                        aj7Var3.g(false, false);
                                        aj7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        ui7 ui7Var2 = aj7Var3.e;
                                        gj7 gj7Var2 = aj7Var3.g0;
                                        if (aj7Var3.a(null) != null) {
                                            if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                                t6c t6cVar = ui7Var2.W;
                                                fi7 a = aj7Var3.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                                ji7 ji7Var4 = gj7Var2.d;
                                                int i5 = ui7Var2.u;
                                                ji7Var4.e = i5;
                                                int i6 = ui7Var2.v;
                                                ji7Var4.f = i6;
                                                ji7Var4.d = nx1.b(i5, i6, a);
                                                gj7Var2.b();
                                                gj7Var2.a(true);
                                                break;
                                            } else {
                                                aj7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        ui7 ui7Var3 = aj7Var3.e;
                                        gj7 gj7Var3 = aj7Var3.g0;
                                        ji7 ji7Var5 = gj7Var3.d;
                                        int i7 = gj7Var3.x;
                                        boolean z52 = gj7Var3.b;
                                        if (ji7Var5.d != null && !z52) {
                                            ji7Var5.d = null;
                                            ui7Var3.e(false);
                                            aj7Var3.g(false, true);
                                            aj7Var3.l(true);
                                            break;
                                        } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i7).r4.c2.f()) {
                                            fi7 a2 = aj7Var3.a(null);
                                            if (a2 != null) {
                                                if (!ui7Var3.w()) {
                                                    ji7Var5.e = 0;
                                                    int min = Math.min(pq7.v1(i7).r4.c2.f(), nx1.d(a2));
                                                    ji7Var5.f = min;
                                                    ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                    View b5 = aj7Var3.b();
                                                    if (b5 instanceof eg2) {
                                                        ui7Var3.Z((eg2) b5, ji7Var5.e, ji7Var5.f);
                                                    }
                                                    if (!z52) {
                                                        aj7Var3.s.getSwipeBack().e(aj7Var3.M);
                                                    }
                                                    aj7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    ji7Var5.e = ui7Var3.u;
                                                    ji7Var5.f = ui7Var3.v;
                                                    t6c t6cVar2 = ui7Var3.W;
                                                    ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var3.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                    gj7Var3.b();
                                                    gj7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            aj7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        aj7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        aj7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        aj7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        gj7 gj7Var4 = aj7Var3.g0;
                                        if (!gj7Var4.b) {
                                            hv1 hv1Var = (hv1) gj7Var4;
                                            hv1Var.a(true);
                                            yx1 yx1Var = hv1Var.L;
                                            yx1Var.J5 = null;
                                            yx1Var.H5 = null;
                                            yx1Var.B5.f(null, null, yx1Var.p6, null);
                                            yx1Var.K6();
                                            break;
                                        } else {
                                            hv1 hv1Var2 = (hv1) gj7Var4;
                                            hv1Var2.a(true);
                                            yx1 yx1Var2 = hv1Var2.L;
                                            yx1Var2.H5 = null;
                                            yx1Var2.oc(yx1Var2.J5);
                                            break;
                                        }
                                    case 7:
                                        aj7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        aj7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        hv1 hv1Var3 = (hv1) aj7Var3.g0;
                                        hv1Var3.a(true);
                                        yx1 yx1Var3 = hv1Var3.L;
                                        yx1Var3.B5.d(null, yx1Var3.p6);
                                        yx1Var3.K6();
                                        break;
                                    case 10:
                                        aj7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        hv1 hv1Var4 = (hv1) aj7Var3.g0;
                                        hv1Var4.a(true);
                                        yx1 yx1Var4 = hv1Var4.L;
                                        yx1Var4.c6 = null;
                                        lu1 lu1Var = yx1Var4.e0;
                                        if (lu1Var != null) {
                                            lu1Var.P3 = null;
                                            lu1Var.Q3 = false;
                                        }
                                        ji7 ji7Var6 = yx1Var4.B5;
                                        if (ji7Var6 != null) {
                                            i4 = ((e) yx1Var4).currentAccount;
                                            fi7 fi7Var = yx1Var4.J5;
                                            ji7Var6.e(i4, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                        }
                                        yx1Var4.K6();
                                        break;
                                    case 12:
                                        ji7 ji7Var7 = aj7Var3.g0.d;
                                        if (ji7Var7.o) {
                                            boolean z6 = !ji7Var7.q;
                                            ji7Var7.q = z6;
                                            aj7Var3.K.a(z6, true);
                                            aj7Var3.L.a(ji7Var7.q, true);
                                            if (aj7Var3.r.e.size() > 0 && (message2 = ((fi7) aj7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = ji7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (aj7Var3.r.f.size() > 0 && (message = ((fi7) aj7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = ji7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            aj7Var3.i();
                                            aj7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        ji7 ji7Var8 = aj7Var3.g0.d;
                                        boolean z9 = ji7Var8.r;
                                        ji7Var8.r = !z9;
                                        aj7Var3.I.a(z9, true);
                                        if (aj7Var3.r.e.size() > 0 && (message4 = ((fi7) aj7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = ji7Var8.r;
                                        }
                                        if (aj7Var3.r.f.size() > 0 && (message3 = ((fi7) aj7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = ji7Var8.r;
                                        }
                                        aj7Var3.i();
                                        aj7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var2, mgf.o(-1, 48));
                        linearLayout = r9;
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    r12 = 0;
                    ti7 ti7Var = new ti7(context, 1, true, false, gj7Var.J, (byte) 0);
                    this.w = ti7Var;
                    ti7Var.k(xo6.M0(z3 ? 2131745991 : 2131745206, null), R.drawable.menu_select_quote, null);
                    ti7 ti7Var2 = new ti7(context, 1, true, false, gj7Var.J, (byte) 1);
                    context3 = context;
                    this.x = ti7Var2;
                    ti7Var2.k(xo6.M0(2131751995, null), R.drawable.menu_quote_delete, null);
                    int i4 = l8c.C5;
                    l4a W = l8c.W(l8c.u0(i4, cj7Var), 6, 0);
                    j9c M = n9c.M(i4);
                    frameLayout.setBackground(W);
                    n9c.j(frameLayout, W, null, M, cj7Var);
                    final byte b4 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                        public final /* synthetic */ aj7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b4;
                            aj7 aj7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    aj7Var3.g0.d.d = null;
                                    aj7Var3.e.e(false);
                                    aj7Var3.g(false, false);
                                    aj7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    ui7 ui7Var2 = aj7Var3.e;
                                    gj7 gj7Var2 = aj7Var3.g0;
                                    if (aj7Var3.a(null) != null) {
                                        if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                            t6c t6cVar = ui7Var2.W;
                                            fi7 a = aj7Var3.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                            ji7 ji7Var4 = gj7Var2.d;
                                            int i5 = ui7Var2.u;
                                            ji7Var4.e = i5;
                                            int i6 = ui7Var2.v;
                                            ji7Var4.f = i6;
                                            ji7Var4.d = nx1.b(i5, i6, a);
                                            gj7Var2.b();
                                            gj7Var2.a(true);
                                            break;
                                        } else {
                                            aj7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    ui7 ui7Var3 = aj7Var3.e;
                                    gj7 gj7Var3 = aj7Var3.g0;
                                    ji7 ji7Var5 = gj7Var3.d;
                                    int i7 = gj7Var3.x;
                                    boolean z52 = gj7Var3.b;
                                    if (ji7Var5.d != null && !z52) {
                                        ji7Var5.d = null;
                                        ui7Var3.e(false);
                                        aj7Var3.g(false, true);
                                        aj7Var3.l(true);
                                        break;
                                    } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i7).r4.c2.f()) {
                                        fi7 a2 = aj7Var3.a(null);
                                        if (a2 != null) {
                                            if (!ui7Var3.w()) {
                                                ji7Var5.e = 0;
                                                int min = Math.min(pq7.v1(i7).r4.c2.f(), nx1.d(a2));
                                                ji7Var5.f = min;
                                                ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                View b5 = aj7Var3.b();
                                                if (b5 instanceof eg2) {
                                                    ui7Var3.Z((eg2) b5, ji7Var5.e, ji7Var5.f);
                                                }
                                                if (!z52) {
                                                    aj7Var3.s.getSwipeBack().e(aj7Var3.M);
                                                }
                                                aj7Var3.g(true, true);
                                                break;
                                            } else {
                                                ji7Var5.e = ui7Var3.u;
                                                ji7Var5.f = ui7Var3.v;
                                                t6c t6cVar2 = ui7Var3.W;
                                                ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var3.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                gj7Var3.b();
                                                gj7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aj7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aj7Var3.g0.c(false);
                                    break;
                                case 4:
                                    aj7Var3.g0.c(false);
                                    break;
                                case 5:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 6:
                                    gj7 gj7Var4 = aj7Var3.g0;
                                    if (!gj7Var4.b) {
                                        hv1 hv1Var = (hv1) gj7Var4;
                                        hv1Var.a(true);
                                        yx1 yx1Var = hv1Var.L;
                                        yx1Var.J5 = null;
                                        yx1Var.H5 = null;
                                        yx1Var.B5.f(null, null, yx1Var.p6, null);
                                        yx1Var.K6();
                                        break;
                                    } else {
                                        hv1 hv1Var2 = (hv1) gj7Var4;
                                        hv1Var2.a(true);
                                        yx1 yx1Var2 = hv1Var2.L;
                                        yx1Var2.H5 = null;
                                        yx1Var2.oc(yx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    aj7Var3.g0.c(true);
                                    break;
                                case 8:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 9:
                                    hv1 hv1Var3 = (hv1) aj7Var3.g0;
                                    hv1Var3.a(true);
                                    yx1 yx1Var3 = hv1Var3.L;
                                    yx1Var3.B5.d(null, yx1Var3.p6);
                                    yx1Var3.K6();
                                    break;
                                case 10:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 11:
                                    hv1 hv1Var4 = (hv1) aj7Var3.g0;
                                    hv1Var4.a(true);
                                    yx1 yx1Var4 = hv1Var4.L;
                                    yx1Var4.c6 = null;
                                    lu1 lu1Var = yx1Var4.e0;
                                    if (lu1Var != null) {
                                        lu1Var.P3 = null;
                                        lu1Var.Q3 = false;
                                    }
                                    ji7 ji7Var6 = yx1Var4.B5;
                                    if (ji7Var6 != null) {
                                        i42 = ((e) yx1Var4).currentAccount;
                                        fi7 fi7Var = yx1Var4.J5;
                                        ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                    }
                                    yx1Var4.K6();
                                    break;
                                case 12:
                                    ji7 ji7Var7 = aj7Var3.g0.d;
                                    if (ji7Var7.o) {
                                        boolean z6 = !ji7Var7.q;
                                        ji7Var7.q = z6;
                                        aj7Var3.K.a(z6, true);
                                        aj7Var3.L.a(ji7Var7.q, true);
                                        if (aj7Var3.r.e.size() > 0 && (message2 = ((fi7) aj7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = ji7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (aj7Var3.r.f.size() > 0 && (message = ((fi7) aj7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = ji7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        aj7Var3.i();
                                        aj7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ji7 ji7Var8 = aj7Var3.g0.d;
                                    boolean z9 = ji7Var8.r;
                                    ji7Var8.r = !z9;
                                    aj7Var3.I.a(z9, true);
                                    if (aj7Var3.r.e.size() > 0 && (message4 = ((fi7) aj7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ji7Var8.r;
                                    }
                                    if (aj7Var3.r.f.size() > 0 && (message3 = ((fi7) aj7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ji7Var8.r;
                                    }
                                    aj7Var3.i();
                                    aj7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout.addView(ti7Var, mgf.c(48.0f, -1));
                    frameLayout.addView(ti7Var2, mgf.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, mgf.o(-1, 48));
                    ji7Var = ji7Var2;
                }
                if (!ji7Var.t && !z4 && !ji7Var.u) {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? c8Var3 = new c8(1, gj7Var.J, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(xo6.M0(2131745812, r12), R.drawable.msg_forward_replace, r12);
                    final byte b5 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                        public final /* synthetic */ aj7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b5;
                            aj7 aj7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    aj7Var3.g0.d.d = null;
                                    aj7Var3.e.e(false);
                                    aj7Var3.g(false, false);
                                    aj7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    ui7 ui7Var2 = aj7Var3.e;
                                    gj7 gj7Var2 = aj7Var3.g0;
                                    if (aj7Var3.a(null) != null) {
                                        if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                            t6c t6cVar = ui7Var2.W;
                                            fi7 a = aj7Var3.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                            ji7 ji7Var4 = gj7Var2.d;
                                            int i5 = ui7Var2.u;
                                            ji7Var4.e = i5;
                                            int i6 = ui7Var2.v;
                                            ji7Var4.f = i6;
                                            ji7Var4.d = nx1.b(i5, i6, a);
                                            gj7Var2.b();
                                            gj7Var2.a(true);
                                            break;
                                        } else {
                                            aj7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    ui7 ui7Var3 = aj7Var3.e;
                                    gj7 gj7Var3 = aj7Var3.g0;
                                    ji7 ji7Var5 = gj7Var3.d;
                                    int i7 = gj7Var3.x;
                                    boolean z52 = gj7Var3.b;
                                    if (ji7Var5.d != null && !z52) {
                                        ji7Var5.d = null;
                                        ui7Var3.e(false);
                                        aj7Var3.g(false, true);
                                        aj7Var3.l(true);
                                        break;
                                    } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i7).r4.c2.f()) {
                                        fi7 a2 = aj7Var3.a(null);
                                        if (a2 != null) {
                                            if (!ui7Var3.w()) {
                                                ji7Var5.e = 0;
                                                int min = Math.min(pq7.v1(i7).r4.c2.f(), nx1.d(a2));
                                                ji7Var5.f = min;
                                                ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                View b52 = aj7Var3.b();
                                                if (b52 instanceof eg2) {
                                                    ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                                }
                                                if (!z52) {
                                                    aj7Var3.s.getSwipeBack().e(aj7Var3.M);
                                                }
                                                aj7Var3.g(true, true);
                                                break;
                                            } else {
                                                ji7Var5.e = ui7Var3.u;
                                                ji7Var5.f = ui7Var3.v;
                                                t6c t6cVar2 = ui7Var3.W;
                                                ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var3.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                gj7Var3.b();
                                                gj7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aj7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aj7Var3.g0.c(false);
                                    break;
                                case 4:
                                    aj7Var3.g0.c(false);
                                    break;
                                case 5:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 6:
                                    gj7 gj7Var4 = aj7Var3.g0;
                                    if (!gj7Var4.b) {
                                        hv1 hv1Var = (hv1) gj7Var4;
                                        hv1Var.a(true);
                                        yx1 yx1Var = hv1Var.L;
                                        yx1Var.J5 = null;
                                        yx1Var.H5 = null;
                                        yx1Var.B5.f(null, null, yx1Var.p6, null);
                                        yx1Var.K6();
                                        break;
                                    } else {
                                        hv1 hv1Var2 = (hv1) gj7Var4;
                                        hv1Var2.a(true);
                                        yx1 yx1Var2 = hv1Var2.L;
                                        yx1Var2.H5 = null;
                                        yx1Var2.oc(yx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    aj7Var3.g0.c(true);
                                    break;
                                case 8:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 9:
                                    hv1 hv1Var3 = (hv1) aj7Var3.g0;
                                    hv1Var3.a(true);
                                    yx1 yx1Var3 = hv1Var3.L;
                                    yx1Var3.B5.d(null, yx1Var3.p6);
                                    yx1Var3.K6();
                                    break;
                                case 10:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 11:
                                    hv1 hv1Var4 = (hv1) aj7Var3.g0;
                                    hv1Var4.a(true);
                                    yx1 yx1Var4 = hv1Var4.L;
                                    yx1Var4.c6 = null;
                                    lu1 lu1Var = yx1Var4.e0;
                                    if (lu1Var != null) {
                                        lu1Var.P3 = null;
                                        lu1Var.Q3 = false;
                                    }
                                    ji7 ji7Var6 = yx1Var4.B5;
                                    if (ji7Var6 != null) {
                                        i42 = ((e) yx1Var4).currentAccount;
                                        fi7 fi7Var = yx1Var4.J5;
                                        ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                    }
                                    yx1Var4.K6();
                                    break;
                                case 12:
                                    ji7 ji7Var7 = aj7Var3.g0.d;
                                    if (ji7Var7.o) {
                                        boolean z6 = !ji7Var7.q;
                                        ji7Var7.q = z6;
                                        aj7Var3.K.a(z6, true);
                                        aj7Var3.L.a(ji7Var7.q, true);
                                        if (aj7Var3.r.e.size() > 0 && (message2 = ((fi7) aj7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = ji7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (aj7Var3.r.f.size() > 0 && (message = ((fi7) aj7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = ji7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        aj7Var3.i();
                                        aj7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ji7 ji7Var8 = aj7Var3.g0.d;
                                    boolean z9 = ji7Var8.r;
                                    ji7Var8.r = !z9;
                                    aj7Var3.I.a(z9, true);
                                    if (aj7Var3.r.e.size() > 0 && (message4 = ((fi7) aj7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ji7Var8.r;
                                    }
                                    if (aj7Var3.r.f.size() > 0 && (message3 = ((fi7) aj7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ji7Var8.r;
                                    }
                                    aj7Var3.i();
                                    aj7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? c8Var4 = new c8(1, gj7Var.J, context3, false, false);
                    this.H = c8Var4;
                    c8Var4.k(xo6.M0(2131745989, r12), R.drawable.msg_forward_replace, r12);
                    final byte b6 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                        public final /* synthetic */ aj7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b6;
                            aj7 aj7Var3 = this.b;
                            switch (b42) {
                                case 0:
                                    aj7Var3.g0.d.d = null;
                                    aj7Var3.e.e(false);
                                    aj7Var3.g(false, false);
                                    aj7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    ui7 ui7Var2 = aj7Var3.e;
                                    gj7 gj7Var2 = aj7Var3.g0;
                                    if (aj7Var3.a(null) != null) {
                                        if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                            t6c t6cVar = ui7Var2.W;
                                            fi7 a = aj7Var3.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                            ji7 ji7Var4 = gj7Var2.d;
                                            int i5 = ui7Var2.u;
                                            ji7Var4.e = i5;
                                            int i6 = ui7Var2.v;
                                            ji7Var4.f = i6;
                                            ji7Var4.d = nx1.b(i5, i6, a);
                                            gj7Var2.b();
                                            gj7Var2.a(true);
                                            break;
                                        } else {
                                            aj7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    ui7 ui7Var3 = aj7Var3.e;
                                    gj7 gj7Var3 = aj7Var3.g0;
                                    ji7 ji7Var5 = gj7Var3.d;
                                    int i7 = gj7Var3.x;
                                    boolean z52 = gj7Var3.b;
                                    if (ji7Var5.d != null && !z52) {
                                        ji7Var5.d = null;
                                        ui7Var3.e(false);
                                        aj7Var3.g(false, true);
                                        aj7Var3.l(true);
                                        break;
                                    } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i7).r4.c2.f()) {
                                        fi7 a2 = aj7Var3.a(null);
                                        if (a2 != null) {
                                            if (!ui7Var3.w()) {
                                                ji7Var5.e = 0;
                                                int min = Math.min(pq7.v1(i7).r4.c2.f(), nx1.d(a2));
                                                ji7Var5.f = min;
                                                ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                View b52 = aj7Var3.b();
                                                if (b52 instanceof eg2) {
                                                    ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                                }
                                                if (!z52) {
                                                    aj7Var3.s.getSwipeBack().e(aj7Var3.M);
                                                }
                                                aj7Var3.g(true, true);
                                                break;
                                            } else {
                                                ji7Var5.e = ui7Var3.u;
                                                ji7Var5.f = ui7Var3.v;
                                                t6c t6cVar2 = ui7Var3.W;
                                                ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var3.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                gj7Var3.b();
                                                gj7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aj7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aj7Var3.g0.c(false);
                                    break;
                                case 4:
                                    aj7Var3.g0.c(false);
                                    break;
                                case 5:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 6:
                                    gj7 gj7Var4 = aj7Var3.g0;
                                    if (!gj7Var4.b) {
                                        hv1 hv1Var = (hv1) gj7Var4;
                                        hv1Var.a(true);
                                        yx1 yx1Var = hv1Var.L;
                                        yx1Var.J5 = null;
                                        yx1Var.H5 = null;
                                        yx1Var.B5.f(null, null, yx1Var.p6, null);
                                        yx1Var.K6();
                                        break;
                                    } else {
                                        hv1 hv1Var2 = (hv1) gj7Var4;
                                        hv1Var2.a(true);
                                        yx1 yx1Var2 = hv1Var2.L;
                                        yx1Var2.H5 = null;
                                        yx1Var2.oc(yx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    aj7Var3.g0.c(true);
                                    break;
                                case 8:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 9:
                                    hv1 hv1Var3 = (hv1) aj7Var3.g0;
                                    hv1Var3.a(true);
                                    yx1 yx1Var3 = hv1Var3.L;
                                    yx1Var3.B5.d(null, yx1Var3.p6);
                                    yx1Var3.K6();
                                    break;
                                case 10:
                                    aj7Var3.g0.a(true);
                                    break;
                                case 11:
                                    hv1 hv1Var4 = (hv1) aj7Var3.g0;
                                    hv1Var4.a(true);
                                    yx1 yx1Var4 = hv1Var4.L;
                                    yx1Var4.c6 = null;
                                    lu1 lu1Var = yx1Var4.e0;
                                    if (lu1Var != null) {
                                        lu1Var.P3 = null;
                                        lu1Var.Q3 = false;
                                    }
                                    ji7 ji7Var6 = yx1Var4.B5;
                                    if (ji7Var6 != null) {
                                        i42 = ((e) yx1Var4).currentAccount;
                                        fi7 fi7Var = yx1Var4.J5;
                                        ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                    }
                                    yx1Var4.K6();
                                    break;
                                case 12:
                                    ji7 ji7Var7 = aj7Var3.g0.d;
                                    if (ji7Var7.o) {
                                        boolean z6 = !ji7Var7.q;
                                        ji7Var7.q = z6;
                                        aj7Var3.K.a(z6, true);
                                        aj7Var3.L.a(ji7Var7.q, true);
                                        if (aj7Var3.r.e.size() > 0 && (message2 = ((fi7) aj7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = ji7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (aj7Var3.r.f.size() > 0 && (message = ((fi7) aj7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = ji7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        aj7Var3.i();
                                        aj7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ji7 ji7Var8 = aj7Var3.g0.d;
                                    boolean z9 = ji7Var8.r;
                                    ji7Var8.r = !z9;
                                    aj7Var3.I.a(z9, true);
                                    if (aj7Var3.r.e.size() > 0 && (message4 = ((fi7) aj7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ji7Var8.r;
                                    }
                                    if (aj7Var3.r.f.size() > 0 && (message3 = ((fi7) aj7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ji7Var8.r;
                                    }
                                    aj7Var3.i();
                                    aj7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, mgf.c(48.0f, -1));
                    frameLayout2.addView(c8Var3, mgf.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, mgf.o(-1, 48));
                }
                if (!z4 && !ji7Var.u) {
                    l8 l8Var2 = new l8(context3, cj7Var);
                    n9c.i(l8Var2, n9c.K(0.06f, l8c.y8), cj7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, mgf.o(-1, 8));
                }
                g(ji7Var.d != null, false);
                ?? c8Var5 = new c8(1, gj7Var.J, context3, false, false);
                c8Var5.k(xo6.M0(2131754171, r12), R.drawable.msg_select, r12);
                final byte b7 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                    public final /* synthetic */ aj7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b42 = b7;
                        aj7 aj7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                aj7Var3.g0.d.d = null;
                                aj7Var3.e.e(false);
                                aj7Var3.g(false, false);
                                aj7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                ui7 ui7Var2 = aj7Var3.e;
                                gj7 gj7Var2 = aj7Var3.g0;
                                if (aj7Var3.a(null) != null) {
                                    if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                        t6c t6cVar = ui7Var2.W;
                                        fi7 a = aj7Var3.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                        ji7 ji7Var4 = gj7Var2.d;
                                        int i5 = ui7Var2.u;
                                        ji7Var4.e = i5;
                                        int i6 = ui7Var2.v;
                                        ji7Var4.f = i6;
                                        ji7Var4.d = nx1.b(i5, i6, a);
                                        gj7Var2.b();
                                        gj7Var2.a(true);
                                        break;
                                    } else {
                                        aj7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ui7 ui7Var3 = aj7Var3.e;
                                gj7 gj7Var3 = aj7Var3.g0;
                                ji7 ji7Var5 = gj7Var3.d;
                                int i7 = gj7Var3.x;
                                boolean z52 = gj7Var3.b;
                                if (ji7Var5.d != null && !z52) {
                                    ji7Var5.d = null;
                                    ui7Var3.e(false);
                                    aj7Var3.g(false, true);
                                    aj7Var3.l(true);
                                    break;
                                } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i7).r4.c2.f()) {
                                    fi7 a2 = aj7Var3.a(null);
                                    if (a2 != null) {
                                        if (!ui7Var3.w()) {
                                            ji7Var5.e = 0;
                                            int min = Math.min(pq7.v1(i7).r4.c2.f(), nx1.d(a2));
                                            ji7Var5.f = min;
                                            ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                            View b52 = aj7Var3.b();
                                            if (b52 instanceof eg2) {
                                                ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                            }
                                            if (!z52) {
                                                aj7Var3.s.getSwipeBack().e(aj7Var3.M);
                                            }
                                            aj7Var3.g(true, true);
                                            break;
                                        } else {
                                            ji7Var5.e = ui7Var3.u;
                                            ji7Var5.f = ui7Var3.v;
                                            t6c t6cVar2 = ui7Var3.W;
                                            ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var3.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                            gj7Var3.b();
                                            gj7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    aj7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                aj7Var3.g0.c(false);
                                break;
                            case 4:
                                aj7Var3.g0.c(false);
                                break;
                            case 5:
                                aj7Var3.g0.a(true);
                                break;
                            case 6:
                                gj7 gj7Var4 = aj7Var3.g0;
                                if (!gj7Var4.b) {
                                    hv1 hv1Var = (hv1) gj7Var4;
                                    hv1Var.a(true);
                                    yx1 yx1Var = hv1Var.L;
                                    yx1Var.J5 = null;
                                    yx1Var.H5 = null;
                                    yx1Var.B5.f(null, null, yx1Var.p6, null);
                                    yx1Var.K6();
                                    break;
                                } else {
                                    hv1 hv1Var2 = (hv1) gj7Var4;
                                    hv1Var2.a(true);
                                    yx1 yx1Var2 = hv1Var2.L;
                                    yx1Var2.H5 = null;
                                    yx1Var2.oc(yx1Var2.J5);
                                    break;
                                }
                            case 7:
                                aj7Var3.g0.c(true);
                                break;
                            case 8:
                                aj7Var3.g0.a(true);
                                break;
                            case 9:
                                hv1 hv1Var3 = (hv1) aj7Var3.g0;
                                hv1Var3.a(true);
                                yx1 yx1Var3 = hv1Var3.L;
                                yx1Var3.B5.d(null, yx1Var3.p6);
                                yx1Var3.K6();
                                break;
                            case 10:
                                aj7Var3.g0.a(true);
                                break;
                            case 11:
                                hv1 hv1Var4 = (hv1) aj7Var3.g0;
                                hv1Var4.a(true);
                                yx1 yx1Var4 = hv1Var4.L;
                                yx1Var4.c6 = null;
                                lu1 lu1Var = yx1Var4.e0;
                                if (lu1Var != null) {
                                    lu1Var.P3 = null;
                                    lu1Var.Q3 = false;
                                }
                                ji7 ji7Var6 = yx1Var4.B5;
                                if (ji7Var6 != null) {
                                    i42 = ((e) yx1Var4).currentAccount;
                                    fi7 fi7Var = yx1Var4.J5;
                                    ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                }
                                yx1Var4.K6();
                                break;
                            case 12:
                                ji7 ji7Var7 = aj7Var3.g0.d;
                                if (ji7Var7.o) {
                                    boolean z6 = !ji7Var7.q;
                                    ji7Var7.q = z6;
                                    aj7Var3.K.a(z6, true);
                                    aj7Var3.L.a(ji7Var7.q, true);
                                    if (aj7Var3.r.e.size() > 0 && (message2 = ((fi7) aj7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = ji7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (aj7Var3.r.f.size() > 0 && (message = ((fi7) aj7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = ji7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    aj7Var3.i();
                                    aj7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                ji7 ji7Var8 = aj7Var3.g0.d;
                                boolean z9 = ji7Var8.r;
                                ji7Var8.r = !z9;
                                aj7Var3.I.a(z9, true);
                                if (aj7Var3.r.e.size() > 0 && (message4 = ((fi7) aj7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = ji7Var8.r;
                                }
                                if (aj7Var3.r.f.size() > 0 && (message3 = ((fi7) aj7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = ji7Var8.r;
                                }
                                aj7Var3.i();
                                aj7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, mgf.o(-1, 48));
                ?? c8Var6 = new c8(1, gj7Var.J, context, false, true);
                c8Var6.k(xo6.M0(z3 ? 2131751283 : 2131751282, r12), R.drawable.msg_delete, r12);
                int i5 = l8c.k7;
                int i6 = l8c.j7;
                c8Var6.c(i5, i6);
                c8Var6.i(0.12f, i6);
                final byte b8 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                    public final /* synthetic */ aj7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i42;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b42 = b8;
                        aj7 aj7Var3 = this.b;
                        switch (b42) {
                            case 0:
                                aj7Var3.g0.d.d = null;
                                aj7Var3.e.e(false);
                                aj7Var3.g(false, false);
                                aj7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                ui7 ui7Var2 = aj7Var3.e;
                                gj7 gj7Var2 = aj7Var3.g0;
                                if (aj7Var3.a(null) != null) {
                                    if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                        t6c t6cVar = ui7Var2.W;
                                        fi7 a = aj7Var3.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                        ji7 ji7Var4 = gj7Var2.d;
                                        int i52 = ui7Var2.u;
                                        ji7Var4.e = i52;
                                        int i62 = ui7Var2.v;
                                        ji7Var4.f = i62;
                                        ji7Var4.d = nx1.b(i52, i62, a);
                                        gj7Var2.b();
                                        gj7Var2.a(true);
                                        break;
                                    } else {
                                        aj7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                ui7 ui7Var3 = aj7Var3.e;
                                gj7 gj7Var3 = aj7Var3.g0;
                                ji7 ji7Var5 = gj7Var3.d;
                                int i7 = gj7Var3.x;
                                boolean z52 = gj7Var3.b;
                                if (ji7Var5.d != null && !z52) {
                                    ji7Var5.d = null;
                                    ui7Var3.e(false);
                                    aj7Var3.g(false, true);
                                    aj7Var3.l(true);
                                    break;
                                } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i7).r4.c2.f()) {
                                    fi7 a2 = aj7Var3.a(null);
                                    if (a2 != null) {
                                        if (!ui7Var3.w()) {
                                            ji7Var5.e = 0;
                                            int min = Math.min(pq7.v1(i7).r4.c2.f(), nx1.d(a2));
                                            ji7Var5.f = min;
                                            ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                            View b52 = aj7Var3.b();
                                            if (b52 instanceof eg2) {
                                                ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                            }
                                            if (!z52) {
                                                aj7Var3.s.getSwipeBack().e(aj7Var3.M);
                                            }
                                            aj7Var3.g(true, true);
                                            break;
                                        } else {
                                            ji7Var5.e = ui7Var3.u;
                                            ji7Var5.f = ui7Var3.v;
                                            t6c t6cVar2 = ui7Var3.W;
                                            ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var3.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                            gj7Var3.b();
                                            gj7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    aj7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                aj7Var3.g0.c(false);
                                break;
                            case 4:
                                aj7Var3.g0.c(false);
                                break;
                            case 5:
                                aj7Var3.g0.a(true);
                                break;
                            case 6:
                                gj7 gj7Var4 = aj7Var3.g0;
                                if (!gj7Var4.b) {
                                    hv1 hv1Var = (hv1) gj7Var4;
                                    hv1Var.a(true);
                                    yx1 yx1Var = hv1Var.L;
                                    yx1Var.J5 = null;
                                    yx1Var.H5 = null;
                                    yx1Var.B5.f(null, null, yx1Var.p6, null);
                                    yx1Var.K6();
                                    break;
                                } else {
                                    hv1 hv1Var2 = (hv1) gj7Var4;
                                    hv1Var2.a(true);
                                    yx1 yx1Var2 = hv1Var2.L;
                                    yx1Var2.H5 = null;
                                    yx1Var2.oc(yx1Var2.J5);
                                    break;
                                }
                            case 7:
                                aj7Var3.g0.c(true);
                                break;
                            case 8:
                                aj7Var3.g0.a(true);
                                break;
                            case 9:
                                hv1 hv1Var3 = (hv1) aj7Var3.g0;
                                hv1Var3.a(true);
                                yx1 yx1Var3 = hv1Var3.L;
                                yx1Var3.B5.d(null, yx1Var3.p6);
                                yx1Var3.K6();
                                break;
                            case 10:
                                aj7Var3.g0.a(true);
                                break;
                            case 11:
                                hv1 hv1Var4 = (hv1) aj7Var3.g0;
                                hv1Var4.a(true);
                                yx1 yx1Var4 = hv1Var4.L;
                                yx1Var4.c6 = null;
                                lu1 lu1Var = yx1Var4.e0;
                                if (lu1Var != null) {
                                    lu1Var.P3 = null;
                                    lu1Var.Q3 = false;
                                }
                                ji7 ji7Var6 = yx1Var4.B5;
                                if (ji7Var6 != null) {
                                    i42 = ((e) yx1Var4).currentAccount;
                                    fi7 fi7Var = yx1Var4.J5;
                                    ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                }
                                yx1Var4.K6();
                                break;
                            case 12:
                                ji7 ji7Var7 = aj7Var3.g0.d;
                                if (ji7Var7.o) {
                                    boolean z6 = !ji7Var7.q;
                                    ji7Var7.q = z6;
                                    aj7Var3.K.a(z6, true);
                                    aj7Var3.L.a(ji7Var7.q, true);
                                    if (aj7Var3.r.e.size() > 0 && (message2 = ((fi7) aj7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = ji7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (aj7Var3.r.f.size() > 0 && (message = ((fi7) aj7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = ji7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    aj7Var3.i();
                                    aj7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                ji7 ji7Var8 = aj7Var3.g0.d;
                                boolean z9 = ji7Var8.r;
                                ji7Var8.r = !z9;
                                aj7Var3.I.a(z9, true);
                                if (aj7Var3.r.e.size() > 0 && (message4 = ((fi7) aj7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = ji7Var8.r;
                                }
                                if (aj7Var3.r.f.size() > 0 && (message3 = ((fi7) aj7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = ji7Var8.r;
                                }
                                aj7Var3.i();
                                aj7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, mgf.o(-1, 48));
                context2 = context;
                aj7Var2 = this;
                viewOutlineProvider = r12;
                i2 = aj7Var2.a;
                if (i2 == 1) {
                    aj7Var2.r = ji7Var.b;
                } else if (i2 == 0) {
                    aj7Var2.r = ji7Var.a;
                } else if (i2 == 2) {
                    aj7Var2.r = ji7Var.c;
                }
                m = aj7Var2.e.m(context2);
                aj7Var2.d = m;
                m.setElevation(cn.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                aj7Var2.addView(m, mgf.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cn.p, 0.0f, 0.0f));
                aj7Var2.e.Q(aj7Var2.f);
            }
        }
        ji7Var = ji7Var3;
        if (i != 1 || ji7Var.b == null) {
            final aj7 aj7Var3 = this;
            aj7Var = aj7Var3;
            if (i == 2) {
                aj7Var = aj7Var3;
                if (ji7Var.c != null) {
                    fj7 fj7Var3 = new fj7(context, R.raw.position_below, xo6.M0(2131748563, null), R.raw.position_above, xo6.M0(2131748559, null), gj7Var.J);
                    aj7Var3.I = fj7Var3;
                    fj7Var3.a(!ji7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(fj7Var3, mgf.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    aj7Var3.J = frameLayout3;
                    int i7 = l8c.C5;
                    l4a W2 = l8c.W(l8c.u0(i7, cj7Var), 0, 0);
                    j9c M2 = n9c.M(i7);
                    frameLayout3.setBackground(W2);
                    n9c.j(frameLayout3, W2, null, M2, cj7Var);
                    fj7 fj7Var4 = new fj7(context, R.raw.media_shrink, xo6.M0(2131748535, null), R.raw.media_enlarge, xo6.M0(2131748534, null), gj7Var.J);
                    aj7Var3.K = fj7Var4;
                    fj7Var4.setBackground(null);
                    fj7Var4.setVisibility(ji7Var.p ? 4 : 0);
                    frameLayout3.addView(fj7Var4, mgf.o(-1, 48));
                    fj7 fj7Var5 = new fj7(context, R.raw.media_shrink, xo6.M0(2131748521, null), R.raw.media_enlarge, xo6.M0(2131748520, null), gj7Var.J);
                    aj7Var3.L = fj7Var5;
                    fj7Var5.setBackground(null);
                    fj7Var5.setVisibility(!ji7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(ji7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(fj7Var5, mgf.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, mgf.o(-1, 48));
                    frameLayout3.setVisibility((!ji7Var.n || ji7Var.o) ? 0 : 8);
                    fj7Var4.a(ji7Var.q, false);
                    fj7Var5.a(ji7Var.q, false);
                    l8 l8Var3 = new l8(context, cj7Var);
                    n9c.i(l8Var3, n9c.K(0.06f, l8c.y8), cj7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, mgf.o(-1, 8));
                    c8 c8Var7 = new c8(1, gj7Var.J, context, false, false);
                    c8Var7.k(xo6.M0(2131754171, null), R.drawable.msg_select, null);
                    final byte b9 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(aj7Var3) { // from class: oi7
                        public final /* synthetic */ aj7 b;

                        {
                            this.b = aj7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b9;
                            aj7 aj7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    aj7Var32.g0.d.d = null;
                                    aj7Var32.e.e(false);
                                    aj7Var32.g(false, false);
                                    aj7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    ui7 ui7Var2 = aj7Var32.e;
                                    gj7 gj7Var2 = aj7Var32.g0;
                                    if (aj7Var32.a(null) != null) {
                                        if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                            t6c t6cVar = ui7Var2.W;
                                            fi7 a = aj7Var32.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                            ji7 ji7Var4 = gj7Var2.d;
                                            int i52 = ui7Var2.u;
                                            ji7Var4.e = i52;
                                            int i62 = ui7Var2.v;
                                            ji7Var4.f = i62;
                                            ji7Var4.d = nx1.b(i52, i62, a);
                                            gj7Var2.b();
                                            gj7Var2.a(true);
                                            break;
                                        } else {
                                            aj7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    ui7 ui7Var3 = aj7Var32.e;
                                    gj7 gj7Var3 = aj7Var32.g0;
                                    ji7 ji7Var5 = gj7Var3.d;
                                    int i72 = gj7Var3.x;
                                    boolean z52 = gj7Var3.b;
                                    if (ji7Var5.d != null && !z52) {
                                        ji7Var5.d = null;
                                        ui7Var3.e(false);
                                        aj7Var32.g(false, true);
                                        aj7Var32.l(true);
                                        break;
                                    } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i72).r4.c2.f()) {
                                        fi7 a2 = aj7Var32.a(null);
                                        if (a2 != null) {
                                            if (!ui7Var3.w()) {
                                                ji7Var5.e = 0;
                                                int min = Math.min(pq7.v1(i72).r4.c2.f(), nx1.d(a2));
                                                ji7Var5.f = min;
                                                ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                View b52 = aj7Var32.b();
                                                if (b52 instanceof eg2) {
                                                    ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                                }
                                                if (!z52) {
                                                    aj7Var32.s.getSwipeBack().e(aj7Var32.M);
                                                }
                                                aj7Var32.g(true, true);
                                                break;
                                            } else {
                                                ji7Var5.e = ui7Var3.u;
                                                ji7Var5.f = ui7Var3.v;
                                                t6c t6cVar2 = ui7Var3.W;
                                                ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var32.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                gj7Var3.b();
                                                gj7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aj7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aj7Var32.g0.c(false);
                                    break;
                                case 4:
                                    aj7Var32.g0.c(false);
                                    break;
                                case 5:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 6:
                                    gj7 gj7Var4 = aj7Var32.g0;
                                    if (!gj7Var4.b) {
                                        hv1 hv1Var = (hv1) gj7Var4;
                                        hv1Var.a(true);
                                        yx1 yx1Var = hv1Var.L;
                                        yx1Var.J5 = null;
                                        yx1Var.H5 = null;
                                        yx1Var.B5.f(null, null, yx1Var.p6, null);
                                        yx1Var.K6();
                                        break;
                                    } else {
                                        hv1 hv1Var2 = (hv1) gj7Var4;
                                        hv1Var2.a(true);
                                        yx1 yx1Var2 = hv1Var2.L;
                                        yx1Var2.H5 = null;
                                        yx1Var2.oc(yx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    aj7Var32.g0.c(true);
                                    break;
                                case 8:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 9:
                                    hv1 hv1Var3 = (hv1) aj7Var32.g0;
                                    hv1Var3.a(true);
                                    yx1 yx1Var3 = hv1Var3.L;
                                    yx1Var3.B5.d(null, yx1Var3.p6);
                                    yx1Var3.K6();
                                    break;
                                case 10:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 11:
                                    hv1 hv1Var4 = (hv1) aj7Var32.g0;
                                    hv1Var4.a(true);
                                    yx1 yx1Var4 = hv1Var4.L;
                                    yx1Var4.c6 = null;
                                    lu1 lu1Var = yx1Var4.e0;
                                    if (lu1Var != null) {
                                        lu1Var.P3 = null;
                                        lu1Var.Q3 = false;
                                    }
                                    ji7 ji7Var6 = yx1Var4.B5;
                                    if (ji7Var6 != null) {
                                        i42 = ((e) yx1Var4).currentAccount;
                                        fi7 fi7Var = yx1Var4.J5;
                                        ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                    }
                                    yx1Var4.K6();
                                    break;
                                case 12:
                                    ji7 ji7Var7 = aj7Var32.g0.d;
                                    if (ji7Var7.o) {
                                        boolean z6 = !ji7Var7.q;
                                        ji7Var7.q = z6;
                                        aj7Var32.K.a(z6, true);
                                        aj7Var32.L.a(ji7Var7.q, true);
                                        if (aj7Var32.r.e.size() > 0 && (message2 = ((fi7) aj7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = ji7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (aj7Var32.r.f.size() > 0 && (message = ((fi7) aj7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = ji7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        aj7Var32.i();
                                        aj7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ji7 ji7Var8 = aj7Var32.g0.d;
                                    boolean z9 = ji7Var8.r;
                                    ji7Var8.r = !z9;
                                    aj7Var32.I.a(z9, true);
                                    if (aj7Var32.r.e.size() > 0 && (message4 = ((fi7) aj7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ji7Var8.r;
                                    }
                                    if (aj7Var32.r.f.size() > 0 && (message3 = ((fi7) aj7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ji7Var8.r;
                                    }
                                    aj7Var32.i();
                                    aj7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, mgf.o(-1, 48));
                    c8 c8Var8 = new c8(1, gj7Var.J, context, false, true);
                    context2 = context;
                    c8Var8.k(xo6.M0(2131751284, null), R.drawable.msg_delete, null);
                    int i8 = l8c.k7;
                    int i9 = l8c.j7;
                    c8Var8.c(i8, i9);
                    final byte b10 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(aj7Var3) { // from class: oi7
                        public final /* synthetic */ aj7 b;

                        {
                            this.b = aj7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b10;
                            aj7 aj7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    aj7Var32.g0.d.d = null;
                                    aj7Var32.e.e(false);
                                    aj7Var32.g(false, false);
                                    aj7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    ui7 ui7Var2 = aj7Var32.e;
                                    gj7 gj7Var2 = aj7Var32.g0;
                                    if (aj7Var32.a(null) != null) {
                                        if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                            t6c t6cVar = ui7Var2.W;
                                            fi7 a = aj7Var32.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                            ji7 ji7Var4 = gj7Var2.d;
                                            int i52 = ui7Var2.u;
                                            ji7Var4.e = i52;
                                            int i62 = ui7Var2.v;
                                            ji7Var4.f = i62;
                                            ji7Var4.d = nx1.b(i52, i62, a);
                                            gj7Var2.b();
                                            gj7Var2.a(true);
                                            break;
                                        } else {
                                            aj7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    ui7 ui7Var3 = aj7Var32.e;
                                    gj7 gj7Var3 = aj7Var32.g0;
                                    ji7 ji7Var5 = gj7Var3.d;
                                    int i72 = gj7Var3.x;
                                    boolean z52 = gj7Var3.b;
                                    if (ji7Var5.d != null && !z52) {
                                        ji7Var5.d = null;
                                        ui7Var3.e(false);
                                        aj7Var32.g(false, true);
                                        aj7Var32.l(true);
                                        break;
                                    } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i72).r4.c2.f()) {
                                        fi7 a2 = aj7Var32.a(null);
                                        if (a2 != null) {
                                            if (!ui7Var3.w()) {
                                                ji7Var5.e = 0;
                                                int min = Math.min(pq7.v1(i72).r4.c2.f(), nx1.d(a2));
                                                ji7Var5.f = min;
                                                ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                View b52 = aj7Var32.b();
                                                if (b52 instanceof eg2) {
                                                    ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                                }
                                                if (!z52) {
                                                    aj7Var32.s.getSwipeBack().e(aj7Var32.M);
                                                }
                                                aj7Var32.g(true, true);
                                                break;
                                            } else {
                                                ji7Var5.e = ui7Var3.u;
                                                ji7Var5.f = ui7Var3.v;
                                                t6c t6cVar2 = ui7Var3.W;
                                                ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var32.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                gj7Var3.b();
                                                gj7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aj7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aj7Var32.g0.c(false);
                                    break;
                                case 4:
                                    aj7Var32.g0.c(false);
                                    break;
                                case 5:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 6:
                                    gj7 gj7Var4 = aj7Var32.g0;
                                    if (!gj7Var4.b) {
                                        hv1 hv1Var = (hv1) gj7Var4;
                                        hv1Var.a(true);
                                        yx1 yx1Var = hv1Var.L;
                                        yx1Var.J5 = null;
                                        yx1Var.H5 = null;
                                        yx1Var.B5.f(null, null, yx1Var.p6, null);
                                        yx1Var.K6();
                                        break;
                                    } else {
                                        hv1 hv1Var2 = (hv1) gj7Var4;
                                        hv1Var2.a(true);
                                        yx1 yx1Var2 = hv1Var2.L;
                                        yx1Var2.H5 = null;
                                        yx1Var2.oc(yx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    aj7Var32.g0.c(true);
                                    break;
                                case 8:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 9:
                                    hv1 hv1Var3 = (hv1) aj7Var32.g0;
                                    hv1Var3.a(true);
                                    yx1 yx1Var3 = hv1Var3.L;
                                    yx1Var3.B5.d(null, yx1Var3.p6);
                                    yx1Var3.K6();
                                    break;
                                case 10:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 11:
                                    hv1 hv1Var4 = (hv1) aj7Var32.g0;
                                    hv1Var4.a(true);
                                    yx1 yx1Var4 = hv1Var4.L;
                                    yx1Var4.c6 = null;
                                    lu1 lu1Var = yx1Var4.e0;
                                    if (lu1Var != null) {
                                        lu1Var.P3 = null;
                                        lu1Var.Q3 = false;
                                    }
                                    ji7 ji7Var6 = yx1Var4.B5;
                                    if (ji7Var6 != null) {
                                        i42 = ((e) yx1Var4).currentAccount;
                                        fi7 fi7Var = yx1Var4.J5;
                                        ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                    }
                                    yx1Var4.K6();
                                    break;
                                case 12:
                                    ji7 ji7Var7 = aj7Var32.g0.d;
                                    if (ji7Var7.o) {
                                        boolean z6 = !ji7Var7.q;
                                        ji7Var7.q = z6;
                                        aj7Var32.K.a(z6, true);
                                        aj7Var32.L.a(ji7Var7.q, true);
                                        if (aj7Var32.r.e.size() > 0 && (message2 = ((fi7) aj7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = ji7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (aj7Var32.r.f.size() > 0 && (message = ((fi7) aj7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = ji7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        aj7Var32.i();
                                        aj7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ji7 ji7Var8 = aj7Var32.g0.d;
                                    boolean z9 = ji7Var8.r;
                                    ji7Var8.r = !z9;
                                    aj7Var32.I.a(z9, true);
                                    if (aj7Var32.r.e.size() > 0 && (message4 = ((fi7) aj7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ji7Var8.r;
                                    }
                                    if (aj7Var32.r.f.size() > 0 && (message3 = ((fi7) aj7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ji7Var8.r;
                                    }
                                    aj7Var32.i();
                                    aj7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, mgf.o(-1, 48));
                    final byte b11 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(aj7Var3) { // from class: oi7
                        public final /* synthetic */ aj7 b;

                        {
                            this.b = aj7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b11;
                            aj7 aj7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    aj7Var32.g0.d.d = null;
                                    aj7Var32.e.e(false);
                                    aj7Var32.g(false, false);
                                    aj7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    ui7 ui7Var2 = aj7Var32.e;
                                    gj7 gj7Var2 = aj7Var32.g0;
                                    if (aj7Var32.a(null) != null) {
                                        if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                            t6c t6cVar = ui7Var2.W;
                                            fi7 a = aj7Var32.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                            ji7 ji7Var4 = gj7Var2.d;
                                            int i52 = ui7Var2.u;
                                            ji7Var4.e = i52;
                                            int i62 = ui7Var2.v;
                                            ji7Var4.f = i62;
                                            ji7Var4.d = nx1.b(i52, i62, a);
                                            gj7Var2.b();
                                            gj7Var2.a(true);
                                            break;
                                        } else {
                                            aj7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    ui7 ui7Var3 = aj7Var32.e;
                                    gj7 gj7Var3 = aj7Var32.g0;
                                    ji7 ji7Var5 = gj7Var3.d;
                                    int i72 = gj7Var3.x;
                                    boolean z52 = gj7Var3.b;
                                    if (ji7Var5.d != null && !z52) {
                                        ji7Var5.d = null;
                                        ui7Var3.e(false);
                                        aj7Var32.g(false, true);
                                        aj7Var32.l(true);
                                        break;
                                    } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i72).r4.c2.f()) {
                                        fi7 a2 = aj7Var32.a(null);
                                        if (a2 != null) {
                                            if (!ui7Var3.w()) {
                                                ji7Var5.e = 0;
                                                int min = Math.min(pq7.v1(i72).r4.c2.f(), nx1.d(a2));
                                                ji7Var5.f = min;
                                                ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                View b52 = aj7Var32.b();
                                                if (b52 instanceof eg2) {
                                                    ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                                }
                                                if (!z52) {
                                                    aj7Var32.s.getSwipeBack().e(aj7Var32.M);
                                                }
                                                aj7Var32.g(true, true);
                                                break;
                                            } else {
                                                ji7Var5.e = ui7Var3.u;
                                                ji7Var5.f = ui7Var3.v;
                                                t6c t6cVar2 = ui7Var3.W;
                                                ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var32.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                gj7Var3.b();
                                                gj7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aj7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aj7Var32.g0.c(false);
                                    break;
                                case 4:
                                    aj7Var32.g0.c(false);
                                    break;
                                case 5:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 6:
                                    gj7 gj7Var4 = aj7Var32.g0;
                                    if (!gj7Var4.b) {
                                        hv1 hv1Var = (hv1) gj7Var4;
                                        hv1Var.a(true);
                                        yx1 yx1Var = hv1Var.L;
                                        yx1Var.J5 = null;
                                        yx1Var.H5 = null;
                                        yx1Var.B5.f(null, null, yx1Var.p6, null);
                                        yx1Var.K6();
                                        break;
                                    } else {
                                        hv1 hv1Var2 = (hv1) gj7Var4;
                                        hv1Var2.a(true);
                                        yx1 yx1Var2 = hv1Var2.L;
                                        yx1Var2.H5 = null;
                                        yx1Var2.oc(yx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    aj7Var32.g0.c(true);
                                    break;
                                case 8:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 9:
                                    hv1 hv1Var3 = (hv1) aj7Var32.g0;
                                    hv1Var3.a(true);
                                    yx1 yx1Var3 = hv1Var3.L;
                                    yx1Var3.B5.d(null, yx1Var3.p6);
                                    yx1Var3.K6();
                                    break;
                                case 10:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 11:
                                    hv1 hv1Var4 = (hv1) aj7Var32.g0;
                                    hv1Var4.a(true);
                                    yx1 yx1Var4 = hv1Var4.L;
                                    yx1Var4.c6 = null;
                                    lu1 lu1Var = yx1Var4.e0;
                                    if (lu1Var != null) {
                                        lu1Var.P3 = null;
                                        lu1Var.Q3 = false;
                                    }
                                    ji7 ji7Var6 = yx1Var4.B5;
                                    if (ji7Var6 != null) {
                                        i42 = ((e) yx1Var4).currentAccount;
                                        fi7 fi7Var = yx1Var4.J5;
                                        ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                    }
                                    yx1Var4.K6();
                                    break;
                                case 12:
                                    ji7 ji7Var7 = aj7Var32.g0.d;
                                    if (ji7Var7.o) {
                                        boolean z6 = !ji7Var7.q;
                                        ji7Var7.q = z6;
                                        aj7Var32.K.a(z6, true);
                                        aj7Var32.L.a(ji7Var7.q, true);
                                        if (aj7Var32.r.e.size() > 0 && (message2 = ((fi7) aj7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = ji7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (aj7Var32.r.f.size() > 0 && (message = ((fi7) aj7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = ji7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        aj7Var32.i();
                                        aj7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ji7 ji7Var8 = aj7Var32.g0.d;
                                    boolean z9 = ji7Var8.r;
                                    ji7Var8.r = !z9;
                                    aj7Var32.I.a(z9, true);
                                    if (aj7Var32.r.e.size() > 0 && (message4 = ((fi7) aj7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ji7Var8.r;
                                    }
                                    if (aj7Var32.r.f.size() > 0 && (message3 = ((fi7) aj7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ji7Var8.r;
                                    }
                                    aj7Var32.i();
                                    aj7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b12 = 13;
                    fj7Var3.setOnClickListener(new View.OnClickListener(aj7Var3) { // from class: oi7
                        public final /* synthetic */ aj7 b;

                        {
                            this.b = aj7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b42 = b12;
                            aj7 aj7Var32 = this.b;
                            switch (b42) {
                                case 0:
                                    aj7Var32.g0.d.d = null;
                                    aj7Var32.e.e(false);
                                    aj7Var32.g(false, false);
                                    aj7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    ui7 ui7Var2 = aj7Var32.e;
                                    gj7 gj7Var2 = aj7Var32.g0;
                                    if (aj7Var32.a(null) != null) {
                                        if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                            t6c t6cVar = ui7Var2.W;
                                            fi7 a = aj7Var32.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                            ji7 ji7Var4 = gj7Var2.d;
                                            int i52 = ui7Var2.u;
                                            ji7Var4.e = i52;
                                            int i62 = ui7Var2.v;
                                            ji7Var4.f = i62;
                                            ji7Var4.d = nx1.b(i52, i62, a);
                                            gj7Var2.b();
                                            gj7Var2.a(true);
                                            break;
                                        } else {
                                            aj7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    ui7 ui7Var3 = aj7Var32.e;
                                    gj7 gj7Var3 = aj7Var32.g0;
                                    ji7 ji7Var5 = gj7Var3.d;
                                    int i72 = gj7Var3.x;
                                    boolean z52 = gj7Var3.b;
                                    if (ji7Var5.d != null && !z52) {
                                        ji7Var5.d = null;
                                        ui7Var3.e(false);
                                        aj7Var32.g(false, true);
                                        aj7Var32.l(true);
                                        break;
                                    } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i72).r4.c2.f()) {
                                        fi7 a2 = aj7Var32.a(null);
                                        if (a2 != null) {
                                            if (!ui7Var3.w()) {
                                                ji7Var5.e = 0;
                                                int min = Math.min(pq7.v1(i72).r4.c2.f(), nx1.d(a2));
                                                ji7Var5.f = min;
                                                ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                                View b52 = aj7Var32.b();
                                                if (b52 instanceof eg2) {
                                                    ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                                }
                                                if (!z52) {
                                                    aj7Var32.s.getSwipeBack().e(aj7Var32.M);
                                                }
                                                aj7Var32.g(true, true);
                                                break;
                                            } else {
                                                ji7Var5.e = ui7Var3.u;
                                                ji7Var5.f = ui7Var3.v;
                                                t6c t6cVar2 = ui7Var3.W;
                                                ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var32.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                                gj7Var3.b();
                                                gj7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        aj7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    aj7Var32.g0.c(false);
                                    break;
                                case 4:
                                    aj7Var32.g0.c(false);
                                    break;
                                case 5:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 6:
                                    gj7 gj7Var4 = aj7Var32.g0;
                                    if (!gj7Var4.b) {
                                        hv1 hv1Var = (hv1) gj7Var4;
                                        hv1Var.a(true);
                                        yx1 yx1Var = hv1Var.L;
                                        yx1Var.J5 = null;
                                        yx1Var.H5 = null;
                                        yx1Var.B5.f(null, null, yx1Var.p6, null);
                                        yx1Var.K6();
                                        break;
                                    } else {
                                        hv1 hv1Var2 = (hv1) gj7Var4;
                                        hv1Var2.a(true);
                                        yx1 yx1Var2 = hv1Var2.L;
                                        yx1Var2.H5 = null;
                                        yx1Var2.oc(yx1Var2.J5);
                                        break;
                                    }
                                case 7:
                                    aj7Var32.g0.c(true);
                                    break;
                                case 8:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 9:
                                    hv1 hv1Var3 = (hv1) aj7Var32.g0;
                                    hv1Var3.a(true);
                                    yx1 yx1Var3 = hv1Var3.L;
                                    yx1Var3.B5.d(null, yx1Var3.p6);
                                    yx1Var3.K6();
                                    break;
                                case 10:
                                    aj7Var32.g0.a(true);
                                    break;
                                case 11:
                                    hv1 hv1Var4 = (hv1) aj7Var32.g0;
                                    hv1Var4.a(true);
                                    yx1 yx1Var4 = hv1Var4.L;
                                    yx1Var4.c6 = null;
                                    lu1 lu1Var = yx1Var4.e0;
                                    if (lu1Var != null) {
                                        lu1Var.P3 = null;
                                        lu1Var.Q3 = false;
                                    }
                                    ji7 ji7Var6 = yx1Var4.B5;
                                    if (ji7Var6 != null) {
                                        i42 = ((e) yx1Var4).currentAccount;
                                        fi7 fi7Var = yx1Var4.J5;
                                        ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                                    }
                                    yx1Var4.K6();
                                    break;
                                case 12:
                                    ji7 ji7Var7 = aj7Var32.g0.d;
                                    if (ji7Var7.o) {
                                        boolean z6 = !ji7Var7.q;
                                        ji7Var7.q = z6;
                                        aj7Var32.K.a(z6, true);
                                        aj7Var32.L.a(ji7Var7.q, true);
                                        if (aj7Var32.r.e.size() > 0 && (message2 = ((fi7) aj7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = ji7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (aj7Var32.r.f.size() > 0 && (message = ((fi7) aj7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = ji7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        aj7Var32.i();
                                        aj7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ji7 ji7Var8 = aj7Var32.g0.d;
                                    boolean z9 = ji7Var8.r;
                                    ji7Var8.r = !z9;
                                    aj7Var32.I.a(z9, true);
                                    if (aj7Var32.r.e.size() > 0 && (message4 = ((fi7) aj7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ji7Var8.r;
                                    }
                                    if (aj7Var32.r.f.size() > 0 && (message3 = ((fi7) aj7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ji7Var8.r;
                                    }
                                    aj7Var32.i();
                                    aj7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    aj7Var2 = aj7Var3;
                    viewOutlineProvider = null;
                    i2 = aj7Var2.a;
                    if (i2 == 1) {
                    }
                    m = aj7Var2.e.m(context2);
                    aj7Var2.d = m;
                    m.setElevation(cn.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    aj7Var2.addView(m, mgf.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cn.p, 0.0f, 0.0f));
                    aj7Var2.e.Q(aj7Var2.f);
                }
            }
        } else {
            if (!hwc.h(gj7Var.x).p()) {
                for (int i10 = 0; i10 < ji7Var.b.e.size(); i10++) {
                    if (((fi7) ji7Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b13 = 7;
            fj7 fj7Var6 = new fj7(context, R.raw.name_hide, xo6.M0(ji7Var.j ? 2131744885 : 2131744884, null), R.raw.name_show, xo6.M0(ji7Var.j ? 2131748948 : 2131748947, null), gj7Var.J);
            this.s.a(fj7Var6, mgf.o(-1, 48));
            if (ji7Var.g) {
                fj7Var = fj7Var6;
                fj7 fj7Var7 = new fj7(context, R.raw.caption_hide, xo6.M0(2131744897, null), R.raw.caption_show, xo6.M0(2131748960, null), gj7Var.J);
                fj7Var7.a(ji7Var.l, false);
                this.s.a(fj7Var7, mgf.o(-1, 48));
                fj7Var2 = fj7Var7;
            } else {
                fj7Var = fj7Var6;
                fj7Var2 = null;
            }
            c8 c8Var9 = new c8(0, gj7Var.J, context, true, false);
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                public final /* synthetic */ aj7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b13;
                    aj7 aj7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            aj7Var32.g0.d.d = null;
                            aj7Var32.e.e(false);
                            aj7Var32.g(false, false);
                            aj7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            ui7 ui7Var2 = aj7Var32.e;
                            gj7 gj7Var2 = aj7Var32.g0;
                            if (aj7Var32.a(null) != null) {
                                if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                    t6c t6cVar = ui7Var2.W;
                                    fi7 a = aj7Var32.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                    ji7 ji7Var4 = gj7Var2.d;
                                    int i52 = ui7Var2.u;
                                    ji7Var4.e = i52;
                                    int i62 = ui7Var2.v;
                                    ji7Var4.f = i62;
                                    ji7Var4.d = nx1.b(i52, i62, a);
                                    gj7Var2.b();
                                    gj7Var2.a(true);
                                    break;
                                } else {
                                    aj7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ui7 ui7Var3 = aj7Var32.e;
                            gj7 gj7Var3 = aj7Var32.g0;
                            ji7 ji7Var5 = gj7Var3.d;
                            int i72 = gj7Var3.x;
                            boolean z52 = gj7Var3.b;
                            if (ji7Var5.d != null && !z52) {
                                ji7Var5.d = null;
                                ui7Var3.e(false);
                                aj7Var32.g(false, true);
                                aj7Var32.l(true);
                                break;
                            } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i72).r4.c2.f()) {
                                fi7 a2 = aj7Var32.a(null);
                                if (a2 != null) {
                                    if (!ui7Var3.w()) {
                                        ji7Var5.e = 0;
                                        int min = Math.min(pq7.v1(i72).r4.c2.f(), nx1.d(a2));
                                        ji7Var5.f = min;
                                        ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                        View b52 = aj7Var32.b();
                                        if (b52 instanceof eg2) {
                                            ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                        }
                                        if (!z52) {
                                            aj7Var32.s.getSwipeBack().e(aj7Var32.M);
                                        }
                                        aj7Var32.g(true, true);
                                        break;
                                    } else {
                                        ji7Var5.e = ui7Var3.u;
                                        ji7Var5.f = ui7Var3.v;
                                        t6c t6cVar2 = ui7Var3.W;
                                        ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var32.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                        gj7Var3.b();
                                        gj7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                aj7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            aj7Var32.g0.c(false);
                            break;
                        case 4:
                            aj7Var32.g0.c(false);
                            break;
                        case 5:
                            aj7Var32.g0.a(true);
                            break;
                        case 6:
                            gj7 gj7Var4 = aj7Var32.g0;
                            if (!gj7Var4.b) {
                                hv1 hv1Var = (hv1) gj7Var4;
                                hv1Var.a(true);
                                yx1 yx1Var = hv1Var.L;
                                yx1Var.J5 = null;
                                yx1Var.H5 = null;
                                yx1Var.B5.f(null, null, yx1Var.p6, null);
                                yx1Var.K6();
                                break;
                            } else {
                                hv1 hv1Var2 = (hv1) gj7Var4;
                                hv1Var2.a(true);
                                yx1 yx1Var2 = hv1Var2.L;
                                yx1Var2.H5 = null;
                                yx1Var2.oc(yx1Var2.J5);
                                break;
                            }
                        case 7:
                            aj7Var32.g0.c(true);
                            break;
                        case 8:
                            aj7Var32.g0.a(true);
                            break;
                        case 9:
                            hv1 hv1Var3 = (hv1) aj7Var32.g0;
                            hv1Var3.a(true);
                            yx1 yx1Var3 = hv1Var3.L;
                            yx1Var3.B5.d(null, yx1Var3.p6);
                            yx1Var3.K6();
                            break;
                        case 10:
                            aj7Var32.g0.a(true);
                            break;
                        case 11:
                            hv1 hv1Var4 = (hv1) aj7Var32.g0;
                            hv1Var4.a(true);
                            yx1 yx1Var4 = hv1Var4.L;
                            yx1Var4.c6 = null;
                            lu1 lu1Var = yx1Var4.e0;
                            if (lu1Var != null) {
                                lu1Var.P3 = null;
                                lu1Var.Q3 = false;
                            }
                            ji7 ji7Var6 = yx1Var4.B5;
                            if (ji7Var6 != null) {
                                i42 = ((e) yx1Var4).currentAccount;
                                fi7 fi7Var = yx1Var4.J5;
                                ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                            }
                            yx1Var4.K6();
                            break;
                        case 12:
                            ji7 ji7Var7 = aj7Var32.g0.d;
                            if (ji7Var7.o) {
                                boolean z6 = !ji7Var7.q;
                                ji7Var7.q = z6;
                                aj7Var32.K.a(z6, true);
                                aj7Var32.L.a(ji7Var7.q, true);
                                if (aj7Var32.r.e.size() > 0 && (message2 = ((fi7) aj7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = ji7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (aj7Var32.r.f.size() > 0 && (message = ((fi7) aj7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = ji7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                aj7Var32.i();
                                aj7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            ji7 ji7Var8 = aj7Var32.g0.d;
                            boolean z9 = ji7Var8.r;
                            ji7Var8.r = !z9;
                            aj7Var32.I.a(z9, true);
                            if (aj7Var32.r.e.size() > 0 && (message4 = ((fi7) aj7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ji7Var8.r;
                            }
                            if (aj7Var32.r.f.size() > 0 && (message3 = ((fi7) aj7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ji7Var8.r;
                            }
                            aj7Var32.i();
                            aj7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var9.k(xo6.M0(2131752475, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, mgf.o(-1, 48));
            l8 l8Var4 = new l8(context, cj7Var);
            n9c.i(l8Var4, n9c.K(0.06f, l8c.y8), cj7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b14 = 8;
            this.s.a(l8Var4, mgf.o(-1, 8));
            c8 c8Var10 = new c8(1, gj7Var.J, context, false, false);
            c8Var10.k(xo6.M0(2131754171, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                public final /* synthetic */ aj7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b14;
                    aj7 aj7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            aj7Var32.g0.d.d = null;
                            aj7Var32.e.e(false);
                            aj7Var32.g(false, false);
                            aj7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            ui7 ui7Var2 = aj7Var32.e;
                            gj7 gj7Var2 = aj7Var32.g0;
                            if (aj7Var32.a(null) != null) {
                                if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                    t6c t6cVar = ui7Var2.W;
                                    fi7 a = aj7Var32.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                    ji7 ji7Var4 = gj7Var2.d;
                                    int i52 = ui7Var2.u;
                                    ji7Var4.e = i52;
                                    int i62 = ui7Var2.v;
                                    ji7Var4.f = i62;
                                    ji7Var4.d = nx1.b(i52, i62, a);
                                    gj7Var2.b();
                                    gj7Var2.a(true);
                                    break;
                                } else {
                                    aj7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ui7 ui7Var3 = aj7Var32.e;
                            gj7 gj7Var3 = aj7Var32.g0;
                            ji7 ji7Var5 = gj7Var3.d;
                            int i72 = gj7Var3.x;
                            boolean z52 = gj7Var3.b;
                            if (ji7Var5.d != null && !z52) {
                                ji7Var5.d = null;
                                ui7Var3.e(false);
                                aj7Var32.g(false, true);
                                aj7Var32.l(true);
                                break;
                            } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i72).r4.c2.f()) {
                                fi7 a2 = aj7Var32.a(null);
                                if (a2 != null) {
                                    if (!ui7Var3.w()) {
                                        ji7Var5.e = 0;
                                        int min = Math.min(pq7.v1(i72).r4.c2.f(), nx1.d(a2));
                                        ji7Var5.f = min;
                                        ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                        View b52 = aj7Var32.b();
                                        if (b52 instanceof eg2) {
                                            ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                        }
                                        if (!z52) {
                                            aj7Var32.s.getSwipeBack().e(aj7Var32.M);
                                        }
                                        aj7Var32.g(true, true);
                                        break;
                                    } else {
                                        ji7Var5.e = ui7Var3.u;
                                        ji7Var5.f = ui7Var3.v;
                                        t6c t6cVar2 = ui7Var3.W;
                                        ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var32.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                        gj7Var3.b();
                                        gj7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                aj7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            aj7Var32.g0.c(false);
                            break;
                        case 4:
                            aj7Var32.g0.c(false);
                            break;
                        case 5:
                            aj7Var32.g0.a(true);
                            break;
                        case 6:
                            gj7 gj7Var4 = aj7Var32.g0;
                            if (!gj7Var4.b) {
                                hv1 hv1Var = (hv1) gj7Var4;
                                hv1Var.a(true);
                                yx1 yx1Var = hv1Var.L;
                                yx1Var.J5 = null;
                                yx1Var.H5 = null;
                                yx1Var.B5.f(null, null, yx1Var.p6, null);
                                yx1Var.K6();
                                break;
                            } else {
                                hv1 hv1Var2 = (hv1) gj7Var4;
                                hv1Var2.a(true);
                                yx1 yx1Var2 = hv1Var2.L;
                                yx1Var2.H5 = null;
                                yx1Var2.oc(yx1Var2.J5);
                                break;
                            }
                        case 7:
                            aj7Var32.g0.c(true);
                            break;
                        case 8:
                            aj7Var32.g0.a(true);
                            break;
                        case 9:
                            hv1 hv1Var3 = (hv1) aj7Var32.g0;
                            hv1Var3.a(true);
                            yx1 yx1Var3 = hv1Var3.L;
                            yx1Var3.B5.d(null, yx1Var3.p6);
                            yx1Var3.K6();
                            break;
                        case 10:
                            aj7Var32.g0.a(true);
                            break;
                        case 11:
                            hv1 hv1Var4 = (hv1) aj7Var32.g0;
                            hv1Var4.a(true);
                            yx1 yx1Var4 = hv1Var4.L;
                            yx1Var4.c6 = null;
                            lu1 lu1Var = yx1Var4.e0;
                            if (lu1Var != null) {
                                lu1Var.P3 = null;
                                lu1Var.Q3 = false;
                            }
                            ji7 ji7Var6 = yx1Var4.B5;
                            if (ji7Var6 != null) {
                                i42 = ((e) yx1Var4).currentAccount;
                                fi7 fi7Var = yx1Var4.J5;
                                ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                            }
                            yx1Var4.K6();
                            break;
                        case 12:
                            ji7 ji7Var7 = aj7Var32.g0.d;
                            if (ji7Var7.o) {
                                boolean z6 = !ji7Var7.q;
                                ji7Var7.q = z6;
                                aj7Var32.K.a(z6, true);
                                aj7Var32.L.a(ji7Var7.q, true);
                                if (aj7Var32.r.e.size() > 0 && (message2 = ((fi7) aj7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = ji7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (aj7Var32.r.f.size() > 0 && (message = ((fi7) aj7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = ji7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                aj7Var32.i();
                                aj7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            ji7 ji7Var8 = aj7Var32.g0.d;
                            boolean z9 = ji7Var8.r;
                            ji7Var8.r = !z9;
                            aj7Var32.I.a(z9, true);
                            if (aj7Var32.r.e.size() > 0 && (message4 = ((fi7) aj7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ji7Var8.r;
                            }
                            if (aj7Var32.r.f.size() > 0 && (message3 = ((fi7) aj7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ji7Var8.r;
                            }
                            aj7Var32.i();
                            aj7Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, mgf.o(-1, 48));
            c8 c8Var11 = new c8(1, gj7Var.J, context, false, true);
            c8Var11.k(xo6.M0(2131751285, null), R.drawable.msg_delete, null);
            int i11 = l8c.k7;
            int i12 = l8c.j7;
            c8Var11.c(i11, i12);
            final byte b15 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: oi7
                public final /* synthetic */ aj7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b42 = b15;
                    aj7 aj7Var32 = this.b;
                    switch (b42) {
                        case 0:
                            aj7Var32.g0.d.d = null;
                            aj7Var32.e.e(false);
                            aj7Var32.g(false, false);
                            aj7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            ui7 ui7Var2 = aj7Var32.e;
                            gj7 gj7Var2 = aj7Var32.g0;
                            if (aj7Var32.a(null) != null) {
                                if (ui7Var2.v - ui7Var2.u <= pq7.v1(gj7Var2.x).r4.c2.f()) {
                                    t6c t6cVar = ui7Var2.W;
                                    fi7 a = aj7Var32.a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                                    ji7 ji7Var4 = gj7Var2.d;
                                    int i52 = ui7Var2.u;
                                    ji7Var4.e = i52;
                                    int i62 = ui7Var2.v;
                                    ji7Var4.f = i62;
                                    ji7Var4.d = nx1.b(i52, i62, a);
                                    gj7Var2.b();
                                    gj7Var2.a(true);
                                    break;
                                } else {
                                    aj7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ui7 ui7Var3 = aj7Var32.e;
                            gj7 gj7Var3 = aj7Var32.g0;
                            ji7 ji7Var5 = gj7Var3.d;
                            int i72 = gj7Var3.x;
                            boolean z52 = gj7Var3.b;
                            if (ji7Var5.d != null && !z52) {
                                ji7Var5.d = null;
                                ui7Var3.e(false);
                                aj7Var32.g(false, true);
                                aj7Var32.l(true);
                                break;
                            } else if (ui7Var3.v - ui7Var3.u <= pq7.v1(i72).r4.c2.f()) {
                                fi7 a2 = aj7Var32.a(null);
                                if (a2 != null) {
                                    if (!ui7Var3.w()) {
                                        ji7Var5.e = 0;
                                        int min = Math.min(pq7.v1(i72).r4.c2.f(), nx1.d(a2));
                                        ji7Var5.f = min;
                                        ji7Var5.d = nx1.b(ji7Var5.e, min, a2);
                                        View b52 = aj7Var32.b();
                                        if (b52 instanceof eg2) {
                                            ui7Var3.Z((eg2) b52, ji7Var5.e, ji7Var5.f);
                                        }
                                        if (!z52) {
                                            aj7Var32.s.getSwipeBack().e(aj7Var32.M);
                                        }
                                        aj7Var32.g(true, true);
                                        break;
                                    } else {
                                        ji7Var5.e = ui7Var3.u;
                                        ji7Var5.f = ui7Var3.v;
                                        t6c t6cVar2 = ui7Var3.W;
                                        ji7Var5.d = nx1.b(ji7Var5.e, ji7Var5.f, aj7Var32.a(t6cVar2 != null ? ((eg2) t6cVar2).getMessageObject() : null));
                                        gj7Var3.b();
                                        gj7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                aj7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            aj7Var32.g0.c(false);
                            break;
                        case 4:
                            aj7Var32.g0.c(false);
                            break;
                        case 5:
                            aj7Var32.g0.a(true);
                            break;
                        case 6:
                            gj7 gj7Var4 = aj7Var32.g0;
                            if (!gj7Var4.b) {
                                hv1 hv1Var = (hv1) gj7Var4;
                                hv1Var.a(true);
                                yx1 yx1Var = hv1Var.L;
                                yx1Var.J5 = null;
                                yx1Var.H5 = null;
                                yx1Var.B5.f(null, null, yx1Var.p6, null);
                                yx1Var.K6();
                                break;
                            } else {
                                hv1 hv1Var2 = (hv1) gj7Var4;
                                hv1Var2.a(true);
                                yx1 yx1Var2 = hv1Var2.L;
                                yx1Var2.H5 = null;
                                yx1Var2.oc(yx1Var2.J5);
                                break;
                            }
                        case 7:
                            aj7Var32.g0.c(true);
                            break;
                        case 8:
                            aj7Var32.g0.a(true);
                            break;
                        case 9:
                            hv1 hv1Var3 = (hv1) aj7Var32.g0;
                            hv1Var3.a(true);
                            yx1 yx1Var3 = hv1Var3.L;
                            yx1Var3.B5.d(null, yx1Var3.p6);
                            yx1Var3.K6();
                            break;
                        case 10:
                            aj7Var32.g0.a(true);
                            break;
                        case 11:
                            hv1 hv1Var4 = (hv1) aj7Var32.g0;
                            hv1Var4.a(true);
                            yx1 yx1Var4 = hv1Var4.L;
                            yx1Var4.c6 = null;
                            lu1 lu1Var = yx1Var4.e0;
                            if (lu1Var != null) {
                                lu1Var.P3 = null;
                                lu1Var.Q3 = false;
                            }
                            ji7 ji7Var6 = yx1Var4.B5;
                            if (ji7Var6 != null) {
                                i42 = ((e) yx1Var4).currentAccount;
                                fi7 fi7Var = yx1Var4.J5;
                                ji7Var6.e(i42, null, null, fi7Var == yx1Var4.q4 ? null : fi7Var, yx1Var4.H5, yx1Var4.L5);
                            }
                            yx1Var4.K6();
                            break;
                        case 12:
                            ji7 ji7Var7 = aj7Var32.g0.d;
                            if (ji7Var7.o) {
                                boolean z6 = !ji7Var7.q;
                                ji7Var7.q = z6;
                                aj7Var32.K.a(z6, true);
                                aj7Var32.L.a(ji7Var7.q, true);
                                if (aj7Var32.r.e.size() > 0 && (message2 = ((fi7) aj7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = ji7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (aj7Var32.r.f.size() > 0 && (message = ((fi7) aj7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = ji7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                aj7Var32.i();
                                aj7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            ji7 ji7Var8 = aj7Var32.g0.d;
                            boolean z9 = ji7Var8.r;
                            ji7Var8.r = !z9;
                            aj7Var32.I.a(z9, true);
                            if (aj7Var32.r.e.size() > 0 && (message4 = ((fi7) aj7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ji7Var8.r;
                            }
                            if (aj7Var32.r.f.size() > 0 && (message3 = ((fi7) aj7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ji7Var8.r;
                            }
                            aj7Var32.i();
                            aj7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i12);
            this.s.a(c8Var11, mgf.o(-1, 48));
            fj7 fj7Var8 = fj7Var;
            fj7Var8.a(ji7Var.k, false);
            fj7 fj7Var9 = fj7Var2;
            aj7 aj7Var4 = this;
            fj7Var8.setOnClickListener(new si7(this, z, context, fj7Var9, fj7Var8, (byte) 0));
            aj7Var = aj7Var4;
            if (fj7Var9 != null) {
                fj7Var9.setOnClickListener(new r75(aj7Var4, fj7Var9, fj7Var8, (byte) 8));
                aj7Var = aj7Var4;
            }
        }
        context2 = context;
        aj7Var2 = aj7Var;
        viewOutlineProvider = null;
        i2 = aj7Var2.a;
        if (i2 == 1) {
        }
        m = aj7Var2.e.m(context2);
        aj7Var2.d = m;
        m.setElevation(cn.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        aj7Var2.addView(m, mgf.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cn.p, 0.0f, 0.0f));
        aj7Var2.e.Q(aj7Var2.f);
    }

    public final fi7 a(fi7 fi7Var) {
        ai7 ai7Var;
        ji7 ji7Var = this.g0.d;
        hi7 hi7Var = ji7Var.a;
        if (hi7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = hi7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (ai7Var = (ai7) ji7Var.a.d.valueAt(0)) == null) {
            return (fi7) ji7Var.a.e.get(0);
        }
        if (ai7Var.i) {
            if (fi7Var != null) {
                return fi7Var;
            }
            nx1 nx1Var = ji7Var.d;
            if (nx1Var != null) {
                return nx1Var.a;
            }
        }
        return ai7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        fi7 a = a(null);
        if (a != null) {
            while (true) {
                ew ewVar = this.f;
                if (i >= ewVar.getChildCount()) {
                    break;
                }
                childAt = ewVar.getChildAt(i);
                ax5 ax5Var = (ax5) childAt;
                i = (ax5Var.getMessageObject() == null || !(ax5Var.getMessageObject() == a || ax5Var.getMessageObject().i1() == a.i1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final ai7 c(fi7 fi7Var) {
        if (fi7Var.g1() == 0) {
            return null;
        }
        ai7 ai7Var = (ai7) this.r.d.get(fi7Var.g1());
        if (ai7Var == null || (ai7Var.d.size() > 1 && ai7Var.e(fi7Var) != null)) {
            return ai7Var;
        }
        return null;
    }

    public final boolean d(eg2 eg2Var) {
        fi7 a;
        if (eg2Var == null || eg2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return eg2Var.getMessageObject() == a || eg2Var.getMessageObject().i1() == a.i1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ac1 ac1Var = this.b;
        ni7 ni7Var = this.c;
        if (z) {
            ni7Var.setTranslationY(0.0f);
            ac1Var.invalidateOutline();
            ac1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ni7Var.setTranslationY(i);
            ac1Var.invalidateOutline();
            ac1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ac1Var.getMeasuredHeight()) - cn.M(2.0f));
        }
        float x = ac1Var.getX();
        x6c x6cVar = this.d;
        x6cVar.setTranslationX(x);
        x6cVar.setTranslationY(ac1Var.getY());
    }

    public final void f() {
        gj7 gj7Var = this.g0;
        new d61(gj7Var, gj7Var.J).I(R.raw.error, xo6.M0(2131745998, null), xo6.M0(2131745997, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        if (this.g0.b) {
            z = false;
        }
        if (z2 && this.S == z) {
            return;
        }
        this.S = z;
        AnimatorSet animatorSet = this.T;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.T = null;
        }
        c8 c8Var = this.H;
        c8 c8Var2 = this.y;
        ti7 ti7Var = this.x;
        ti7 ti7Var2 = this.w;
        if (!z2) {
            if (ti7Var2 != null) {
                ti7Var2.setAlpha(!z ? 1.0f : 0.0f);
                ti7Var2.setVisibility(!z ? 0 : 4);
            }
            if (ti7Var != null) {
                ti7Var.setAlpha(z ? 1.0f : 0.0f);
                ti7Var.setVisibility(z ? 0 : 4);
            }
            if (c8Var2 != null) {
                c8Var2.setAlpha(!z ? 1.0f : 0.0f);
                c8Var2.setVisibility(!z ? 0 : 4);
            }
            if (c8Var != null) {
                c8Var.setAlpha(z ? 1.0f : 0.0f);
                c8Var.setVisibility(z ? 0 : 4);
                return;
            }
            return;
        }
        this.T = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (ti7Var2 != null) {
            ti7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(ti7Var2, (Property<ti7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (ti7Var != null) {
            ti7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(ti7Var, (Property<ti7, Float>) property, z ? 1.0f : 0.0f));
        }
        if (c8Var2 != null) {
            c8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(c8Var2, (Property<c8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (c8Var != null) {
            c8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(c8Var, (Property<c8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.T.playTogether(arrayList);
        this.T.setDuration(360L);
        this.T.setInterpolator(m93.h);
        this.T.addListener(new yp4((byte) 13, this, z));
        this.T.start();
    }

    public final void h(eg2 eg2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            ji7 ji7Var = this.g0.d;
            if (!ji7Var.n && (uRLSpan = ji7Var.w) != null && (webPage = ji7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                eg2Var.F3(uRLSpan);
                return;
            }
        }
        eg2Var.F3(null);
    }

    public final void i() {
        int i;
        gj7 gj7Var = this.g0;
        ji7 ji7Var = gj7Var.d;
        wi7 wi7Var = this.h;
        if (wi7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            fi7 fi7Var = (fi7) this.r.f.get(i2);
            fi7Var.M1 = true;
            fi7Var.i2 = gj7Var.a;
            boolean z = ji7Var.k;
            TLRPC.Message message = fi7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                fi7Var.h2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                fi7Var.h2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = ji7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = fi7Var.k.media;
                        messageMedia2.webpage = ji7Var.v;
                        boolean z2 = ji7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        fi7Var.y = null;
                        fi7Var.p0();
                        fi7Var.p0 = null;
                        fi7Var.q0 = null;
                        fi7Var.n0 = null;
                        fi7Var.o0 = null;
                        fi7Var.s0(true);
                        fi7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (ji7Var.l) {
                fi7Var.z = null;
            } else {
                fi7Var.l0();
            }
            if (fi7Var.e4()) {
                ii7 ii7Var = (ii7) fi7Var.k.media;
                ii7Var.results.total_voters = ji7Var.l ? 0 : ii7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !ji7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            wi7Var.U((ai7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        gj7 gj7Var = this.g0;
        boolean z = gj7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ew ewVar = this.f;
        if (z) {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(cn.M(8.0f) + ewVar.getMeasuredWidth());
        } else {
            int measuredHeight = ewVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < ewVar.getChildCount(); i3++) {
                View childAt = ewVar.getChildAt(i3);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            hi7 hi7Var = this.r;
            if (hi7Var == null || i2 == 0 || i2 > hi7Var.f.size()) {
                this.V = 0;
            } else {
                int d = y50.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((ewVar.getMeasuredHeight() - this.V) + d) - ((int) ((((cn.q.y - (Build.VERSION.SDK_INT >= 35 ? cn.n : 0)) * 0.8f) - this.d0) - cn.M(8.0f))), this.V);
            }
            float x = ds1.x(getMeasuredHeight() - cn.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - cn.M(8.0f)), 2.0f, cn.M(8.0f)) - this.V;
            this.W = x;
            if (x > cn.M(8.0f)) {
                this.W = cn.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        }
        if (this.O) {
            float f2 = this.W;
            int i4 = this.V;
            this.a0 = i4;
            e(f2, i4);
            return;
        }
        if (this.V == i && this.W == f) {
            return;
        }
        ValueAnimator valueAnimator = gj7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        gj7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pi7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                aj7 aj7Var = aj7.this;
                int i5 = (int) ((aj7Var.V * floatValue) + (i * f3));
                aj7Var.a0 = i5;
                aj7Var.e((aj7Var.W * floatValue) + (f * f3), i5);
            }
        });
        gj7Var.h.setDuration(250L);
        gj7Var.h.setInterpolator(gf2.V);
        gj7Var.h.addListener(new so4((Object) this, (byte) 27));
        cn.h3(gj7Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        fi7 fi7Var;
        gj7 gj7Var = this.g0;
        ji7 ji7Var = gj7Var.d;
        if (this.a == 0) {
            ui7 ui7Var = this.e;
            if (ui7Var.v - ui7Var.u <= pq7.v1(gj7Var.x).r4.c2.f()) {
                t6c t6cVar = ui7Var.W;
                fi7 a = a(t6cVar != null ? ((eg2) t6cVar).getMessageObject() : null);
                if (ji7Var.d != null && ui7Var.w()) {
                    ji7Var.e = ui7Var.u;
                    ji7Var.f = ui7Var.v;
                    if (a != null) {
                        nx1 nx1Var = ji7Var.d;
                        if (nx1Var.m || (fi7Var = nx1Var.a) == null || fi7Var.i1() != a.i1()) {
                            ji7Var.d = nx1.b(ji7Var.e, ji7Var.f, a);
                            gj7Var.b();
                        }
                    }
                }
                ui7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        gj7 gj7Var = this.g0;
        TLRPC.User user = gj7Var.n;
        ji7 ji7Var = gj7Var.d;
        TLRPC.Chat chat = gj7Var.r;
        ni7 ni7Var = this.c;
        int i = this.a;
        if (i == 1) {
            hi7 hi7Var = ji7Var.b;
            ni7Var.b(xo6.G(hi7Var == null ? 0 : hi7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            ni7Var.a(!ji7Var.h ? ji7Var.m ? user != null ? xo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, j03.m(0, user.first_name, user.last_name)) : (!hh2.T(chat) || chat.megagroup) ? xo6.M0(2131750495, null) : xo6.M0(2131750496, null) : user != null ? xo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, j03.m(0, user.first_name, user.last_name)) : (!hh2.T(chat) || chat.megagroup) ? xo6.M0(2131750498, null) : xo6.M0(2131750499, null) : !ji7Var.k ? user != null ? xo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, j03.m(0, user.first_name, user.last_name)) : (!hh2.T(chat) || chat.megagroup) ? xo6.M0(2131750495, null) : xo6.M0(2131750496, null) : user != null ? xo6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, j03.m(0, user.first_name, user.last_name)) : (!hh2.T(chat) || chat.megagroup) ? xo6.M0(2131750498, null) : xo6.M0(2131750499, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    ni7Var.b(xo6.M0(2131748184, null), z);
                    ni7Var.a(xo6.M0(2131748185, null), z);
                    return;
                }
                return;
            }
            if (ji7Var.d == null || !ji7Var.a.j) {
                ni7Var.b(xo6.M0(2131748181, null), z);
                ni7Var.a(ji7Var.a.j ? xo6.M0(2131748182, null) : "", z);
            } else {
                ni7Var.b(xo6.M0(2131746443, null), z);
                ni7Var.a(xo6.M0(2131746442, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            cn.e0(this.f, new lq3(this, (byte) 29));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.f0 = true;
        this.O = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.O = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        gj7 gj7Var = this.g0;
        gj7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = gj7Var.w;
        ac1 ac1Var = this.b;
        if (z2) {
            ac1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ac1Var.getLayoutParams()).topMargin = cn.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ac1Var.getLayoutParams()).bottomMargin = cn.M(8.0f);
            ac1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(cn.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ac1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ac1Var.getLayoutParams()).bottomMargin = 0;
            ac1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - cn.M(6.0f)) - this.d0;
            if (ac1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ac1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ac1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ac1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                fi7 fi7Var = (fi7) this.r.f.get(i4);
                fi7Var.e2 = gj7Var.w ? ac1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - cn.M(16.0f);
                fi7Var.S1 = false;
                fi7Var.M1 = true;
                lt ltVar = this.n;
                if (ltVar != null) {
                    ltVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size;
        super.onMeasure(i, i2);
    }
}
