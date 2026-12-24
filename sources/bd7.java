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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bd7 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final c8 E;
    public final gd7 F;
    public final FrameLayout G;
    public final gd7 H;
    public final gd7 I;
    public final int J;
    public final b57 K;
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
    public final ha1 b;
    public int b0;
    public final nc7 c;
    public boolean c0;
    public final bzb d;
    public final /* synthetic */ hd7 d0;
    public final vc7 e;
    public final cv f;
    public final xc7 h;
    public final js n;
    public hc7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final uc7 w;
    public final uc7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06d9  */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, n1c] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v59, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v60, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v64, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v65, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v72, types: [android.view.View, c8, uc7] */
    /* JADX WARN: Type inference failed for: r2v73, types: [android.view.View, c8, uc7] */
    /* JADX WARN: Type inference failed for: r2v75, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r36v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, bd7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, ha1, oya] */
    /* JADX WARN: Type inference failed for: r3v6, types: [sm0] */
    /* JADX WARN: Type inference failed for: r4v48, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r8v18, types: [org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bd7(hd7 hd7Var, Context context, int i) {
        super(r5);
        jc7 jc7Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        bd7 bd7Var;
        boolean z;
        gd7 gd7Var;
        gd7 gd7Var2;
        bd7 bd7Var2;
        int i2;
        bzb m;
        Object obj;
        ?? r11;
        ?? r8;
        jc7 jc7Var2;
        boolean z2;
        ?? r112;
        Context context3 = context;
        this.d0 = hd7Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new b57((Object) context3, (byte) 21);
        this.a = i;
        setOnTouchListener(new c7(this, (byte) 11));
        byte b3 = 6;
        ?? ha1Var = new ha1(b3, context3, this);
        this.b = ha1Var;
        dd7 dd7Var = hd7Var.G;
        boolean z3 = hd7Var.b;
        jc7 jc7Var3 = hd7Var.d;
        Drawable l = ((xv1) dd7Var).l();
        if (((xv1) dd7Var).f == null) {
            int i3 = p0c.a;
        }
        ha1Var.P(l);
        ha1Var.setOccupyStatusBar(false);
        ha1Var.setOutlineProvider(new km0(this, b3));
        ha1Var.setClipToOutline(true);
        ha1Var.setElevation(bm.M(4.0f));
        nc7 nc7Var = new nc7(context3, dd7Var);
        this.c = nc7Var;
        r1c.h(p0c.m8, dd7Var, nc7Var);
        vc7 vc7Var = new vc7(this);
        this.e = vc7Var;
        vc7Var.D = new ws1(this, b);
        byte b4 = 27;
        cv cvVar = new cv(this, context3, dd7Var, b4);
        this.f = cvVar;
        xc7 xc7Var = new xc7(this, cvVar, dd7Var);
        this.h = xc7Var;
        cvVar.setItemAnimator(xc7Var);
        cvVar.setOnScrollListener(new zq2(this, b4));
        cvVar.setOnItemClickListener(new yc7(this));
        js jsVar = new js(this, (byte) 5);
        this.n = jsVar;
        cvVar.setAdapter(jsVar);
        cvVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        mb7 mb7Var = new mb7(this, b);
        mb7Var.O = new es0(this, (byte) 10);
        cvVar.setClipToPadding(false);
        cvVar.setLayoutManager(mb7Var);
        cvVar.i(new ej3((byte) 8));
        ha1Var.addView(cvVar);
        addView(ha1Var, o6f.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ha1Var.addView(nc7Var, o6f.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, dd7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new sc7(this, (byte) 1));
        qm0 c = hd7Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(v7e.k(dd7Var));
        c.r(bm.M(8.0f));
        c.S.e = true;
        c.s(bm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, o6f.c(-2.0f, -2));
        if (i == 0) {
            hc7 hc7Var = jc7Var3.a;
            boolean z4 = jc7Var3.s;
            if (hc7Var != null) {
                if (!hc7Var.j || jc7Var3.i) {
                    obj = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r11 = 0;
                    jc7Var = jc7Var3;
                } else {
                    LinearLayout i4 = nu9.i(context3, 1);
                    if (z3) {
                        jc7Var2 = jc7Var3;
                        z2 = true;
                        r112 = 0;
                    } else {
                        jc7Var2 = jc7Var3;
                        r112 = 0;
                        c8 c8Var = new c8(0, hd7Var.G, context3, true, false);
                        c8Var.k(wi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                            public final /* synthetic */ bd7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i5;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b5 = b2;
                                bd7 bd7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        bd7Var3.d0.d.d = null;
                                        bd7Var3.e.e(false);
                                        bd7Var3.g(false, false);
                                        bd7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        vc7 vc7Var2 = bd7Var3.e;
                                        hd7 hd7Var2 = bd7Var3.d0;
                                        if (bd7Var3.a(null) != null) {
                                            if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                                xyb xybVar = vc7Var2.W;
                                                fc7 a = bd7Var3.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                                jc7 jc7Var4 = hd7Var2.d;
                                                int i6 = vc7Var2.u;
                                                jc7Var4.e = i6;
                                                int i7 = vc7Var2.v;
                                                jc7Var4.f = i7;
                                                jc7Var4.d = ov1.b(i6, i7, a);
                                                hd7Var2.b();
                                                hd7Var2.a(true);
                                                break;
                                            } else {
                                                bd7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        vc7 vc7Var3 = bd7Var3.e;
                                        hd7 hd7Var3 = bd7Var3.d0;
                                        jc7 jc7Var5 = hd7Var3.d;
                                        int i8 = hd7Var3.x;
                                        boolean z5 = hd7Var3.b;
                                        if (jc7Var5.d != null && !z5) {
                                            jc7Var5.d = null;
                                            vc7Var3.e(false);
                                            bd7Var3.g(false, true);
                                            bd7Var3.l(true);
                                            break;
                                        } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i8).n4.c2.f()) {
                                            fc7 a2 = bd7Var3.a(null);
                                            if (a2 != null) {
                                                if (!vc7Var3.w()) {
                                                    jc7Var5.e = 0;
                                                    int min = Math.min(pk7.u1(i8).n4.c2.f(), ov1.d(a2));
                                                    jc7Var5.f = min;
                                                    jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                    View b6 = bd7Var3.b();
                                                    if (b6 instanceof yd2) {
                                                        vc7Var3.Z((yd2) b6, jc7Var5.e, jc7Var5.f);
                                                    }
                                                    if (!z5) {
                                                        bd7Var3.s.getSwipeBack().e(bd7Var3.J);
                                                    }
                                                    bd7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    jc7Var5.e = vc7Var3.u;
                                                    jc7Var5.f = vc7Var3.v;
                                                    xyb xybVar2 = vc7Var3.W;
                                                    jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var3.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                    hd7Var3.b();
                                                    hd7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            bd7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        bd7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        bd7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        bd7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        hd7 hd7Var4 = bd7Var3.d0;
                                        if (!hd7Var4.b) {
                                            kt1 kt1Var = (kt1) hd7Var4;
                                            kt1Var.a(true);
                                            zv1 zv1Var = kt1Var.I;
                                            zv1Var.G5 = null;
                                            zv1Var.E5 = null;
                                            zv1Var.y5.f(null, null, zv1Var.m6, null);
                                            zv1Var.C6();
                                            break;
                                        } else {
                                            kt1 kt1Var2 = (kt1) hd7Var4;
                                            kt1Var2.a(true);
                                            zv1 zv1Var2 = kt1Var2.I;
                                            zv1Var2.E5 = null;
                                            zv1Var2.fc(zv1Var2.G5);
                                            break;
                                        }
                                    case 7:
                                        bd7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        bd7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        kt1 kt1Var3 = (kt1) bd7Var3.d0;
                                        kt1Var3.a(true);
                                        zv1 zv1Var3 = kt1Var3.I;
                                        zv1Var3.y5.d(null, zv1Var3.m6);
                                        zv1Var3.C6();
                                        break;
                                    case 10:
                                        bd7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        kt1 kt1Var4 = (kt1) bd7Var3.d0;
                                        kt1Var4.a(true);
                                        zv1 zv1Var4 = kt1Var4.I;
                                        zv1Var4.Z5 = null;
                                        ps1 ps1Var = zv1Var4.b0;
                                        if (ps1Var != null) {
                                            ps1Var.M3 = null;
                                            ps1Var.N3 = false;
                                        }
                                        jc7 jc7Var6 = zv1Var4.y5;
                                        if (jc7Var6 != null) {
                                            i5 = ((e) zv1Var4).currentAccount;
                                            fc7 fc7Var = zv1Var4.G5;
                                            jc7Var6.e(i5, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                        }
                                        zv1Var4.C6();
                                        break;
                                    case 12:
                                        jc7 jc7Var7 = bd7Var3.d0.d;
                                        if (jc7Var7.o) {
                                            boolean z6 = !jc7Var7.q;
                                            jc7Var7.q = z6;
                                            bd7Var3.H.a(z6, true);
                                            bd7Var3.I.a(jc7Var7.q, true);
                                            if (bd7Var3.r.e.size() > 0 && (message2 = ((fc7) bd7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = jc7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (bd7Var3.r.f.size() > 0 && (message = ((fc7) bd7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = jc7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            bd7Var3.i();
                                            bd7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        jc7 jc7Var8 = bd7Var3.d0.d;
                                        boolean z9 = jc7Var8.r;
                                        jc7Var8.r = !z9;
                                        bd7Var3.F.a(z9, true);
                                        if (bd7Var3.r.e.size() > 0 && (message4 = ((fc7) bd7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = jc7Var8.r;
                                        }
                                        if (bd7Var3.r.f.size() > 0 && (message3 = ((fc7) bd7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = jc7Var8.r;
                                        }
                                        bd7Var3.i();
                                        bd7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i4.addView(c8Var, o6f.o(-1, 48));
                        l8 l8Var = new l8(context3, dd7Var);
                        r1c.i(l8Var, r1c.K(0.06f, p0c.y8), dd7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        i4.addView(l8Var, o6f.o(-1, 8));
                        c8 c8Var2 = new c8(0, hd7Var.G, context3, false, true);
                        c8Var2.k(wi6.M0(2131746022, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                            public final /* synthetic */ bd7 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i5;
                                TLRPC.Message message;
                                TLRPC.MessageMedia messageMedia;
                                TLRPC.Message message2;
                                TLRPC.MessageMedia messageMedia2;
                                TLRPC.Message message3;
                                TLRPC.Message message4;
                                byte b5 = z5;
                                bd7 bd7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        bd7Var3.d0.d.d = null;
                                        bd7Var3.e.e(false);
                                        bd7Var3.g(false, false);
                                        bd7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        vc7 vc7Var2 = bd7Var3.e;
                                        hd7 hd7Var2 = bd7Var3.d0;
                                        if (bd7Var3.a(null) != null) {
                                            if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                                xyb xybVar = vc7Var2.W;
                                                fc7 a = bd7Var3.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                                jc7 jc7Var4 = hd7Var2.d;
                                                int i6 = vc7Var2.u;
                                                jc7Var4.e = i6;
                                                int i7 = vc7Var2.v;
                                                jc7Var4.f = i7;
                                                jc7Var4.d = ov1.b(i6, i7, a);
                                                hd7Var2.b();
                                                hd7Var2.a(true);
                                                break;
                                            } else {
                                                bd7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        vc7 vc7Var3 = bd7Var3.e;
                                        hd7 hd7Var3 = bd7Var3.d0;
                                        jc7 jc7Var5 = hd7Var3.d;
                                        int i8 = hd7Var3.x;
                                        boolean z52 = hd7Var3.b;
                                        if (jc7Var5.d != null && !z52) {
                                            jc7Var5.d = null;
                                            vc7Var3.e(false);
                                            bd7Var3.g(false, true);
                                            bd7Var3.l(true);
                                            break;
                                        } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i8).n4.c2.f()) {
                                            fc7 a2 = bd7Var3.a(null);
                                            if (a2 != null) {
                                                if (!vc7Var3.w()) {
                                                    jc7Var5.e = 0;
                                                    int min = Math.min(pk7.u1(i8).n4.c2.f(), ov1.d(a2));
                                                    jc7Var5.f = min;
                                                    jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                    View b6 = bd7Var3.b();
                                                    if (b6 instanceof yd2) {
                                                        vc7Var3.Z((yd2) b6, jc7Var5.e, jc7Var5.f);
                                                    }
                                                    if (!z52) {
                                                        bd7Var3.s.getSwipeBack().e(bd7Var3.J);
                                                    }
                                                    bd7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    jc7Var5.e = vc7Var3.u;
                                                    jc7Var5.f = vc7Var3.v;
                                                    xyb xybVar2 = vc7Var3.W;
                                                    jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var3.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                    hd7Var3.b();
                                                    hd7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            bd7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        bd7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        bd7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        bd7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        hd7 hd7Var4 = bd7Var3.d0;
                                        if (!hd7Var4.b) {
                                            kt1 kt1Var = (kt1) hd7Var4;
                                            kt1Var.a(true);
                                            zv1 zv1Var = kt1Var.I;
                                            zv1Var.G5 = null;
                                            zv1Var.E5 = null;
                                            zv1Var.y5.f(null, null, zv1Var.m6, null);
                                            zv1Var.C6();
                                            break;
                                        } else {
                                            kt1 kt1Var2 = (kt1) hd7Var4;
                                            kt1Var2.a(true);
                                            zv1 zv1Var2 = kt1Var2.I;
                                            zv1Var2.E5 = null;
                                            zv1Var2.fc(zv1Var2.G5);
                                            break;
                                        }
                                    case 7:
                                        bd7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        bd7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        kt1 kt1Var3 = (kt1) bd7Var3.d0;
                                        kt1Var3.a(true);
                                        zv1 zv1Var3 = kt1Var3.I;
                                        zv1Var3.y5.d(null, zv1Var3.m6);
                                        zv1Var3.C6();
                                        break;
                                    case 10:
                                        bd7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        kt1 kt1Var4 = (kt1) bd7Var3.d0;
                                        kt1Var4.a(true);
                                        zv1 zv1Var4 = kt1Var4.I;
                                        zv1Var4.Z5 = null;
                                        ps1 ps1Var = zv1Var4.b0;
                                        if (ps1Var != null) {
                                            ps1Var.M3 = null;
                                            ps1Var.N3 = false;
                                        }
                                        jc7 jc7Var6 = zv1Var4.y5;
                                        if (jc7Var6 != null) {
                                            i5 = ((e) zv1Var4).currentAccount;
                                            fc7 fc7Var = zv1Var4.G5;
                                            jc7Var6.e(i5, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                        }
                                        zv1Var4.C6();
                                        break;
                                    case 12:
                                        jc7 jc7Var7 = bd7Var3.d0.d;
                                        if (jc7Var7.o) {
                                            boolean z6 = !jc7Var7.q;
                                            jc7Var7.q = z6;
                                            bd7Var3.H.a(z6, true);
                                            bd7Var3.I.a(jc7Var7.q, true);
                                            if (bd7Var3.r.e.size() > 0 && (message2 = ((fc7) bd7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = jc7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (bd7Var3.r.f.size() > 0 && (message = ((fc7) bd7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = jc7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            bd7Var3.i();
                                            bd7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        jc7 jc7Var8 = bd7Var3.d0.d;
                                        boolean z9 = jc7Var8.r;
                                        jc7Var8.r = !z9;
                                        bd7Var3.F.a(z9, true);
                                        if (bd7Var3.r.e.size() > 0 && (message4 = ((fc7) bd7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = jc7Var8.r;
                                        }
                                        if (bd7Var3.r.f.size() > 0 && (message3 = ((fc7) bd7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = jc7Var8.r;
                                        }
                                        bd7Var3.i();
                                        bd7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i4.addView(c8Var2, o6f.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i4);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    ?? frameLayout = new FrameLayout(context3);
                    ?? uc7Var = new uc7(context, 1, true, false, hd7Var.G, (byte) 0);
                    this.w = uc7Var;
                    uc7Var.k(wi6.M0(z3 ? 2131746022 : 2131745237, r112), R.drawable.menu_select_quote, r112);
                    ?? uc7Var2 = new uc7(context, 1, true, false, hd7Var.G, (byte) 1);
                    context3 = context;
                    this.x = uc7Var2;
                    uc7Var2.k(wi6.M0(2131752028, r112), R.drawable.menu_quote_delete, r112);
                    int i5 = p0c.C5;
                    tx9 W = p0c.W(p0c.u0(i5, dd7Var), 6, 0);
                    n1c M = r1c.M(i5);
                    frameLayout.setBackground(W);
                    r1c.j(frameLayout, W, r112, M, dd7Var);
                    final byte b5 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                        public final /* synthetic */ bd7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b5;
                            bd7 bd7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    bd7Var3.d0.d.d = null;
                                    bd7Var3.e.e(false);
                                    bd7Var3.g(false, false);
                                    bd7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    vc7 vc7Var2 = bd7Var3.e;
                                    hd7 hd7Var2 = bd7Var3.d0;
                                    if (bd7Var3.a(null) != null) {
                                        if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                            xyb xybVar = vc7Var2.W;
                                            fc7 a = bd7Var3.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                            jc7 jc7Var4 = hd7Var2.d;
                                            int i6 = vc7Var2.u;
                                            jc7Var4.e = i6;
                                            int i7 = vc7Var2.v;
                                            jc7Var4.f = i7;
                                            jc7Var4.d = ov1.b(i6, i7, a);
                                            hd7Var2.b();
                                            hd7Var2.a(true);
                                            break;
                                        } else {
                                            bd7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    vc7 vc7Var3 = bd7Var3.e;
                                    hd7 hd7Var3 = bd7Var3.d0;
                                    jc7 jc7Var5 = hd7Var3.d;
                                    int i8 = hd7Var3.x;
                                    boolean z52 = hd7Var3.b;
                                    if (jc7Var5.d != null && !z52) {
                                        jc7Var5.d = null;
                                        vc7Var3.e(false);
                                        bd7Var3.g(false, true);
                                        bd7Var3.l(true);
                                        break;
                                    } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i8).n4.c2.f()) {
                                        fc7 a2 = bd7Var3.a(null);
                                        if (a2 != null) {
                                            if (!vc7Var3.w()) {
                                                jc7Var5.e = 0;
                                                int min = Math.min(pk7.u1(i8).n4.c2.f(), ov1.d(a2));
                                                jc7Var5.f = min;
                                                jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                View b6 = bd7Var3.b();
                                                if (b6 instanceof yd2) {
                                                    vc7Var3.Z((yd2) b6, jc7Var5.e, jc7Var5.f);
                                                }
                                                if (!z52) {
                                                    bd7Var3.s.getSwipeBack().e(bd7Var3.J);
                                                }
                                                bd7Var3.g(true, true);
                                                break;
                                            } else {
                                                jc7Var5.e = vc7Var3.u;
                                                jc7Var5.f = vc7Var3.v;
                                                xyb xybVar2 = vc7Var3.W;
                                                jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var3.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                hd7Var3.b();
                                                hd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        bd7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    bd7Var3.d0.c(false);
                                    break;
                                case 4:
                                    bd7Var3.d0.c(false);
                                    break;
                                case 5:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 6:
                                    hd7 hd7Var4 = bd7Var3.d0;
                                    if (!hd7Var4.b) {
                                        kt1 kt1Var = (kt1) hd7Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.G5 = null;
                                        zv1Var.E5 = null;
                                        zv1Var.y5.f(null, null, zv1Var.m6, null);
                                        zv1Var.C6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) hd7Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.E5 = null;
                                        zv1Var2.fc(zv1Var2.G5);
                                        break;
                                    }
                                case 7:
                                    bd7Var3.d0.c(true);
                                    break;
                                case 8:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) bd7Var3.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.y5.d(null, zv1Var3.m6);
                                    zv1Var3.C6();
                                    break;
                                case 10:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) bd7Var3.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Z5 = null;
                                    ps1 ps1Var = zv1Var4.b0;
                                    if (ps1Var != null) {
                                        ps1Var.M3 = null;
                                        ps1Var.N3 = false;
                                    }
                                    jc7 jc7Var6 = zv1Var4.y5;
                                    if (jc7Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        fc7 fc7Var = zv1Var4.G5;
                                        jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                    }
                                    zv1Var4.C6();
                                    break;
                                case 12:
                                    jc7 jc7Var7 = bd7Var3.d0.d;
                                    if (jc7Var7.o) {
                                        boolean z6 = !jc7Var7.q;
                                        jc7Var7.q = z6;
                                        bd7Var3.H.a(z6, true);
                                        bd7Var3.I.a(jc7Var7.q, true);
                                        if (bd7Var3.r.e.size() > 0 && (message2 = ((fc7) bd7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = jc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (bd7Var3.r.f.size() > 0 && (message = ((fc7) bd7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = jc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        bd7Var3.i();
                                        bd7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    jc7 jc7Var8 = bd7Var3.d0.d;
                                    boolean z9 = jc7Var8.r;
                                    jc7Var8.r = !z9;
                                    bd7Var3.F.a(z9, true);
                                    if (bd7Var3.r.e.size() > 0 && (message4 = ((fc7) bd7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = jc7Var8.r;
                                    }
                                    if (bd7Var3.r.f.size() > 0 && (message3 = ((fc7) bd7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = jc7Var8.r;
                                    }
                                    bd7Var3.i();
                                    bd7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout.addView(uc7Var, o6f.c(48.0f, -1));
                    frameLayout.addView(uc7Var2, o6f.c(48.0f, -1));
                    ?? r2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r2.a(frameLayout, o6f.o(-1, 48));
                    jc7Var = jc7Var2;
                    obj = r2;
                    r11 = r112;
                }
                if (jc7Var.t || z4 || jc7Var.u) {
                    r8 = obj;
                } else {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? r82 = obj;
                    ?? c8Var3 = new c8(1, hd7Var.G, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(wi6.M0(2131745843, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                        public final /* synthetic */ bd7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b6;
                            bd7 bd7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    bd7Var3.d0.d.d = null;
                                    bd7Var3.e.e(false);
                                    bd7Var3.g(false, false);
                                    bd7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    vc7 vc7Var2 = bd7Var3.e;
                                    hd7 hd7Var2 = bd7Var3.d0;
                                    if (bd7Var3.a(null) != null) {
                                        if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                            xyb xybVar = vc7Var2.W;
                                            fc7 a = bd7Var3.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                            jc7 jc7Var4 = hd7Var2.d;
                                            int i6 = vc7Var2.u;
                                            jc7Var4.e = i6;
                                            int i7 = vc7Var2.v;
                                            jc7Var4.f = i7;
                                            jc7Var4.d = ov1.b(i6, i7, a);
                                            hd7Var2.b();
                                            hd7Var2.a(true);
                                            break;
                                        } else {
                                            bd7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    vc7 vc7Var3 = bd7Var3.e;
                                    hd7 hd7Var3 = bd7Var3.d0;
                                    jc7 jc7Var5 = hd7Var3.d;
                                    int i8 = hd7Var3.x;
                                    boolean z52 = hd7Var3.b;
                                    if (jc7Var5.d != null && !z52) {
                                        jc7Var5.d = null;
                                        vc7Var3.e(false);
                                        bd7Var3.g(false, true);
                                        bd7Var3.l(true);
                                        break;
                                    } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i8).n4.c2.f()) {
                                        fc7 a2 = bd7Var3.a(null);
                                        if (a2 != null) {
                                            if (!vc7Var3.w()) {
                                                jc7Var5.e = 0;
                                                int min = Math.min(pk7.u1(i8).n4.c2.f(), ov1.d(a2));
                                                jc7Var5.f = min;
                                                jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                View b62 = bd7Var3.b();
                                                if (b62 instanceof yd2) {
                                                    vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                                }
                                                if (!z52) {
                                                    bd7Var3.s.getSwipeBack().e(bd7Var3.J);
                                                }
                                                bd7Var3.g(true, true);
                                                break;
                                            } else {
                                                jc7Var5.e = vc7Var3.u;
                                                jc7Var5.f = vc7Var3.v;
                                                xyb xybVar2 = vc7Var3.W;
                                                jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var3.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                hd7Var3.b();
                                                hd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        bd7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    bd7Var3.d0.c(false);
                                    break;
                                case 4:
                                    bd7Var3.d0.c(false);
                                    break;
                                case 5:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 6:
                                    hd7 hd7Var4 = bd7Var3.d0;
                                    if (!hd7Var4.b) {
                                        kt1 kt1Var = (kt1) hd7Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.G5 = null;
                                        zv1Var.E5 = null;
                                        zv1Var.y5.f(null, null, zv1Var.m6, null);
                                        zv1Var.C6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) hd7Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.E5 = null;
                                        zv1Var2.fc(zv1Var2.G5);
                                        break;
                                    }
                                case 7:
                                    bd7Var3.d0.c(true);
                                    break;
                                case 8:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) bd7Var3.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.y5.d(null, zv1Var3.m6);
                                    zv1Var3.C6();
                                    break;
                                case 10:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) bd7Var3.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Z5 = null;
                                    ps1 ps1Var = zv1Var4.b0;
                                    if (ps1Var != null) {
                                        ps1Var.M3 = null;
                                        ps1Var.N3 = false;
                                    }
                                    jc7 jc7Var6 = zv1Var4.y5;
                                    if (jc7Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        fc7 fc7Var = zv1Var4.G5;
                                        jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                    }
                                    zv1Var4.C6();
                                    break;
                                case 12:
                                    jc7 jc7Var7 = bd7Var3.d0.d;
                                    if (jc7Var7.o) {
                                        boolean z6 = !jc7Var7.q;
                                        jc7Var7.q = z6;
                                        bd7Var3.H.a(z6, true);
                                        bd7Var3.I.a(jc7Var7.q, true);
                                        if (bd7Var3.r.e.size() > 0 && (message2 = ((fc7) bd7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = jc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (bd7Var3.r.f.size() > 0 && (message = ((fc7) bd7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = jc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        bd7Var3.i();
                                        bd7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    jc7 jc7Var8 = bd7Var3.d0.d;
                                    boolean z9 = jc7Var8.r;
                                    jc7Var8.r = !z9;
                                    bd7Var3.F.a(z9, true);
                                    if (bd7Var3.r.e.size() > 0 && (message4 = ((fc7) bd7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = jc7Var8.r;
                                    }
                                    if (bd7Var3.r.f.size() > 0 && (message3 = ((fc7) bd7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = jc7Var8.r;
                                    }
                                    bd7Var3.i();
                                    bd7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? c8Var4 = new c8(1, hd7Var.G, context3, false, false);
                    this.E = c8Var4;
                    c8Var4.k(wi6.M0(2131746020, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                        public final /* synthetic */ bd7 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b7;
                            bd7 bd7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    bd7Var3.d0.d.d = null;
                                    bd7Var3.e.e(false);
                                    bd7Var3.g(false, false);
                                    bd7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    vc7 vc7Var2 = bd7Var3.e;
                                    hd7 hd7Var2 = bd7Var3.d0;
                                    if (bd7Var3.a(null) != null) {
                                        if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                            xyb xybVar = vc7Var2.W;
                                            fc7 a = bd7Var3.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                            jc7 jc7Var4 = hd7Var2.d;
                                            int i6 = vc7Var2.u;
                                            jc7Var4.e = i6;
                                            int i7 = vc7Var2.v;
                                            jc7Var4.f = i7;
                                            jc7Var4.d = ov1.b(i6, i7, a);
                                            hd7Var2.b();
                                            hd7Var2.a(true);
                                            break;
                                        } else {
                                            bd7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    vc7 vc7Var3 = bd7Var3.e;
                                    hd7 hd7Var3 = bd7Var3.d0;
                                    jc7 jc7Var5 = hd7Var3.d;
                                    int i8 = hd7Var3.x;
                                    boolean z52 = hd7Var3.b;
                                    if (jc7Var5.d != null && !z52) {
                                        jc7Var5.d = null;
                                        vc7Var3.e(false);
                                        bd7Var3.g(false, true);
                                        bd7Var3.l(true);
                                        break;
                                    } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i8).n4.c2.f()) {
                                        fc7 a2 = bd7Var3.a(null);
                                        if (a2 != null) {
                                            if (!vc7Var3.w()) {
                                                jc7Var5.e = 0;
                                                int min = Math.min(pk7.u1(i8).n4.c2.f(), ov1.d(a2));
                                                jc7Var5.f = min;
                                                jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                View b62 = bd7Var3.b();
                                                if (b62 instanceof yd2) {
                                                    vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                                }
                                                if (!z52) {
                                                    bd7Var3.s.getSwipeBack().e(bd7Var3.J);
                                                }
                                                bd7Var3.g(true, true);
                                                break;
                                            } else {
                                                jc7Var5.e = vc7Var3.u;
                                                jc7Var5.f = vc7Var3.v;
                                                xyb xybVar2 = vc7Var3.W;
                                                jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var3.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                hd7Var3.b();
                                                hd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        bd7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    bd7Var3.d0.c(false);
                                    break;
                                case 4:
                                    bd7Var3.d0.c(false);
                                    break;
                                case 5:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 6:
                                    hd7 hd7Var4 = bd7Var3.d0;
                                    if (!hd7Var4.b) {
                                        kt1 kt1Var = (kt1) hd7Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.G5 = null;
                                        zv1Var.E5 = null;
                                        zv1Var.y5.f(null, null, zv1Var.m6, null);
                                        zv1Var.C6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) hd7Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.E5 = null;
                                        zv1Var2.fc(zv1Var2.G5);
                                        break;
                                    }
                                case 7:
                                    bd7Var3.d0.c(true);
                                    break;
                                case 8:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) bd7Var3.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.y5.d(null, zv1Var3.m6);
                                    zv1Var3.C6();
                                    break;
                                case 10:
                                    bd7Var3.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) bd7Var3.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Z5 = null;
                                    ps1 ps1Var = zv1Var4.b0;
                                    if (ps1Var != null) {
                                        ps1Var.M3 = null;
                                        ps1Var.N3 = false;
                                    }
                                    jc7 jc7Var6 = zv1Var4.y5;
                                    if (jc7Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        fc7 fc7Var = zv1Var4.G5;
                                        jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                    }
                                    zv1Var4.C6();
                                    break;
                                case 12:
                                    jc7 jc7Var7 = bd7Var3.d0.d;
                                    if (jc7Var7.o) {
                                        boolean z6 = !jc7Var7.q;
                                        jc7Var7.q = z6;
                                        bd7Var3.H.a(z6, true);
                                        bd7Var3.I.a(jc7Var7.q, true);
                                        if (bd7Var3.r.e.size() > 0 && (message2 = ((fc7) bd7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = jc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (bd7Var3.r.f.size() > 0 && (message = ((fc7) bd7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = jc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        bd7Var3.i();
                                        bd7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    jc7 jc7Var8 = bd7Var3.d0.d;
                                    boolean z9 = jc7Var8.r;
                                    jc7Var8.r = !z9;
                                    bd7Var3.F.a(z9, true);
                                    if (bd7Var3.r.e.size() > 0 && (message4 = ((fc7) bd7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = jc7Var8.r;
                                    }
                                    if (bd7Var3.r.f.size() > 0 && (message3 = ((fc7) bd7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = jc7Var8.r;
                                    }
                                    bd7Var3.i();
                                    bd7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, o6f.c(48.0f, -1));
                    frameLayout2.addView(c8Var3, o6f.c(48.0f, -1));
                    r82.a(frameLayout2, o6f.o(-1, 48));
                    r8 = r82;
                }
                if (!z4 && !jc7Var.u) {
                    l8 l8Var2 = new l8(context3, dd7Var);
                    r1c.i(l8Var2, r1c.K(0.06f, p0c.y8), dd7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    r8.a(l8Var2, o6f.o(-1, 8));
                }
                g(jc7Var.d != null, false);
                ?? c8Var5 = new c8(1, hd7Var.G, context3, false, false);
                c8Var5.k(wi6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b8 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                    public final /* synthetic */ bd7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i52;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b52 = b8;
                        bd7 bd7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                bd7Var3.d0.d.d = null;
                                bd7Var3.e.e(false);
                                bd7Var3.g(false, false);
                                bd7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                vc7 vc7Var2 = bd7Var3.e;
                                hd7 hd7Var2 = bd7Var3.d0;
                                if (bd7Var3.a(null) != null) {
                                    if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                        xyb xybVar = vc7Var2.W;
                                        fc7 a = bd7Var3.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                        jc7 jc7Var4 = hd7Var2.d;
                                        int i6 = vc7Var2.u;
                                        jc7Var4.e = i6;
                                        int i7 = vc7Var2.v;
                                        jc7Var4.f = i7;
                                        jc7Var4.d = ov1.b(i6, i7, a);
                                        hd7Var2.b();
                                        hd7Var2.a(true);
                                        break;
                                    } else {
                                        bd7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                vc7 vc7Var3 = bd7Var3.e;
                                hd7 hd7Var3 = bd7Var3.d0;
                                jc7 jc7Var5 = hd7Var3.d;
                                int i8 = hd7Var3.x;
                                boolean z52 = hd7Var3.b;
                                if (jc7Var5.d != null && !z52) {
                                    jc7Var5.d = null;
                                    vc7Var3.e(false);
                                    bd7Var3.g(false, true);
                                    bd7Var3.l(true);
                                    break;
                                } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i8).n4.c2.f()) {
                                    fc7 a2 = bd7Var3.a(null);
                                    if (a2 != null) {
                                        if (!vc7Var3.w()) {
                                            jc7Var5.e = 0;
                                            int min = Math.min(pk7.u1(i8).n4.c2.f(), ov1.d(a2));
                                            jc7Var5.f = min;
                                            jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                            View b62 = bd7Var3.b();
                                            if (b62 instanceof yd2) {
                                                vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                            }
                                            if (!z52) {
                                                bd7Var3.s.getSwipeBack().e(bd7Var3.J);
                                            }
                                            bd7Var3.g(true, true);
                                            break;
                                        } else {
                                            jc7Var5.e = vc7Var3.u;
                                            jc7Var5.f = vc7Var3.v;
                                            xyb xybVar2 = vc7Var3.W;
                                            jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var3.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                            hd7Var3.b();
                                            hd7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    bd7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                bd7Var3.d0.c(false);
                                break;
                            case 4:
                                bd7Var3.d0.c(false);
                                break;
                            case 5:
                                bd7Var3.d0.a(true);
                                break;
                            case 6:
                                hd7 hd7Var4 = bd7Var3.d0;
                                if (!hd7Var4.b) {
                                    kt1 kt1Var = (kt1) hd7Var4;
                                    kt1Var.a(true);
                                    zv1 zv1Var = kt1Var.I;
                                    zv1Var.G5 = null;
                                    zv1Var.E5 = null;
                                    zv1Var.y5.f(null, null, zv1Var.m6, null);
                                    zv1Var.C6();
                                    break;
                                } else {
                                    kt1 kt1Var2 = (kt1) hd7Var4;
                                    kt1Var2.a(true);
                                    zv1 zv1Var2 = kt1Var2.I;
                                    zv1Var2.E5 = null;
                                    zv1Var2.fc(zv1Var2.G5);
                                    break;
                                }
                            case 7:
                                bd7Var3.d0.c(true);
                                break;
                            case 8:
                                bd7Var3.d0.a(true);
                                break;
                            case 9:
                                kt1 kt1Var3 = (kt1) bd7Var3.d0;
                                kt1Var3.a(true);
                                zv1 zv1Var3 = kt1Var3.I;
                                zv1Var3.y5.d(null, zv1Var3.m6);
                                zv1Var3.C6();
                                break;
                            case 10:
                                bd7Var3.d0.a(true);
                                break;
                            case 11:
                                kt1 kt1Var4 = (kt1) bd7Var3.d0;
                                kt1Var4.a(true);
                                zv1 zv1Var4 = kt1Var4.I;
                                zv1Var4.Z5 = null;
                                ps1 ps1Var = zv1Var4.b0;
                                if (ps1Var != null) {
                                    ps1Var.M3 = null;
                                    ps1Var.N3 = false;
                                }
                                jc7 jc7Var6 = zv1Var4.y5;
                                if (jc7Var6 != null) {
                                    i52 = ((e) zv1Var4).currentAccount;
                                    fc7 fc7Var = zv1Var4.G5;
                                    jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                }
                                zv1Var4.C6();
                                break;
                            case 12:
                                jc7 jc7Var7 = bd7Var3.d0.d;
                                if (jc7Var7.o) {
                                    boolean z6 = !jc7Var7.q;
                                    jc7Var7.q = z6;
                                    bd7Var3.H.a(z6, true);
                                    bd7Var3.I.a(jc7Var7.q, true);
                                    if (bd7Var3.r.e.size() > 0 && (message2 = ((fc7) bd7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = jc7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (bd7Var3.r.f.size() > 0 && (message = ((fc7) bd7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = jc7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    bd7Var3.i();
                                    bd7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                jc7 jc7Var8 = bd7Var3.d0.d;
                                boolean z9 = jc7Var8.r;
                                jc7Var8.r = !z9;
                                bd7Var3.F.a(z9, true);
                                if (bd7Var3.r.e.size() > 0 && (message4 = ((fc7) bd7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = jc7Var8.r;
                                }
                                if (bd7Var3.r.f.size() > 0 && (message3 = ((fc7) bd7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = jc7Var8.r;
                                }
                                bd7Var3.i();
                                bd7Var3.V = true;
                                break;
                        }
                    }
                });
                r8.a(c8Var5, o6f.o(-1, 48));
                ?? c8Var6 = new c8(1, hd7Var.G, context, false, true);
                c8Var6.k(wi6.M0(z3 ? 2131751316 : 2131751315, r11), R.drawable.msg_delete, r11);
                int i6 = p0c.k7;
                int i7 = p0c.j7;
                c8Var6.c(i6, i7);
                c8Var6.i(0.12f, i7);
                final byte b9 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                    public final /* synthetic */ bd7 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i52;
                        TLRPC.Message message;
                        TLRPC.MessageMedia messageMedia;
                        TLRPC.Message message2;
                        TLRPC.MessageMedia messageMedia2;
                        TLRPC.Message message3;
                        TLRPC.Message message4;
                        byte b52 = b9;
                        bd7 bd7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                bd7Var3.d0.d.d = null;
                                bd7Var3.e.e(false);
                                bd7Var3.g(false, false);
                                bd7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                vc7 vc7Var2 = bd7Var3.e;
                                hd7 hd7Var2 = bd7Var3.d0;
                                if (bd7Var3.a(null) != null) {
                                    if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                        xyb xybVar = vc7Var2.W;
                                        fc7 a = bd7Var3.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                        jc7 jc7Var4 = hd7Var2.d;
                                        int i62 = vc7Var2.u;
                                        jc7Var4.e = i62;
                                        int i72 = vc7Var2.v;
                                        jc7Var4.f = i72;
                                        jc7Var4.d = ov1.b(i62, i72, a);
                                        hd7Var2.b();
                                        hd7Var2.a(true);
                                        break;
                                    } else {
                                        bd7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                vc7 vc7Var3 = bd7Var3.e;
                                hd7 hd7Var3 = bd7Var3.d0;
                                jc7 jc7Var5 = hd7Var3.d;
                                int i8 = hd7Var3.x;
                                boolean z52 = hd7Var3.b;
                                if (jc7Var5.d != null && !z52) {
                                    jc7Var5.d = null;
                                    vc7Var3.e(false);
                                    bd7Var3.g(false, true);
                                    bd7Var3.l(true);
                                    break;
                                } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i8).n4.c2.f()) {
                                    fc7 a2 = bd7Var3.a(null);
                                    if (a2 != null) {
                                        if (!vc7Var3.w()) {
                                            jc7Var5.e = 0;
                                            int min = Math.min(pk7.u1(i8).n4.c2.f(), ov1.d(a2));
                                            jc7Var5.f = min;
                                            jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                            View b62 = bd7Var3.b();
                                            if (b62 instanceof yd2) {
                                                vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                            }
                                            if (!z52) {
                                                bd7Var3.s.getSwipeBack().e(bd7Var3.J);
                                            }
                                            bd7Var3.g(true, true);
                                            break;
                                        } else {
                                            jc7Var5.e = vc7Var3.u;
                                            jc7Var5.f = vc7Var3.v;
                                            xyb xybVar2 = vc7Var3.W;
                                            jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var3.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                            hd7Var3.b();
                                            hd7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    bd7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                bd7Var3.d0.c(false);
                                break;
                            case 4:
                                bd7Var3.d0.c(false);
                                break;
                            case 5:
                                bd7Var3.d0.a(true);
                                break;
                            case 6:
                                hd7 hd7Var4 = bd7Var3.d0;
                                if (!hd7Var4.b) {
                                    kt1 kt1Var = (kt1) hd7Var4;
                                    kt1Var.a(true);
                                    zv1 zv1Var = kt1Var.I;
                                    zv1Var.G5 = null;
                                    zv1Var.E5 = null;
                                    zv1Var.y5.f(null, null, zv1Var.m6, null);
                                    zv1Var.C6();
                                    break;
                                } else {
                                    kt1 kt1Var2 = (kt1) hd7Var4;
                                    kt1Var2.a(true);
                                    zv1 zv1Var2 = kt1Var2.I;
                                    zv1Var2.E5 = null;
                                    zv1Var2.fc(zv1Var2.G5);
                                    break;
                                }
                            case 7:
                                bd7Var3.d0.c(true);
                                break;
                            case 8:
                                bd7Var3.d0.a(true);
                                break;
                            case 9:
                                kt1 kt1Var3 = (kt1) bd7Var3.d0;
                                kt1Var3.a(true);
                                zv1 zv1Var3 = kt1Var3.I;
                                zv1Var3.y5.d(null, zv1Var3.m6);
                                zv1Var3.C6();
                                break;
                            case 10:
                                bd7Var3.d0.a(true);
                                break;
                            case 11:
                                kt1 kt1Var4 = (kt1) bd7Var3.d0;
                                kt1Var4.a(true);
                                zv1 zv1Var4 = kt1Var4.I;
                                zv1Var4.Z5 = null;
                                ps1 ps1Var = zv1Var4.b0;
                                if (ps1Var != null) {
                                    ps1Var.M3 = null;
                                    ps1Var.N3 = false;
                                }
                                jc7 jc7Var6 = zv1Var4.y5;
                                if (jc7Var6 != null) {
                                    i52 = ((e) zv1Var4).currentAccount;
                                    fc7 fc7Var = zv1Var4.G5;
                                    jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                }
                                zv1Var4.C6();
                                break;
                            case 12:
                                jc7 jc7Var7 = bd7Var3.d0.d;
                                if (jc7Var7.o) {
                                    boolean z6 = !jc7Var7.q;
                                    jc7Var7.q = z6;
                                    bd7Var3.H.a(z6, true);
                                    bd7Var3.I.a(jc7Var7.q, true);
                                    if (bd7Var3.r.e.size() > 0 && (message2 = ((fc7) bd7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = jc7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (bd7Var3.r.f.size() > 0 && (message = ((fc7) bd7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = jc7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    bd7Var3.i();
                                    bd7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                jc7 jc7Var8 = bd7Var3.d0.d;
                                boolean z9 = jc7Var8.r;
                                jc7Var8.r = !z9;
                                bd7Var3.F.a(z9, true);
                                if (bd7Var3.r.e.size() > 0 && (message4 = ((fc7) bd7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = jc7Var8.r;
                                }
                                if (bd7Var3.r.f.size() > 0 && (message3 = ((fc7) bd7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = jc7Var8.r;
                                }
                                bd7Var3.i();
                                bd7Var3.V = true;
                                break;
                        }
                    }
                });
                r8.a(c8Var6, o6f.o(-1, 48));
                context2 = context;
                bd7Var2 = this;
                viewOutlineProvider = r11;
                i2 = bd7Var2.a;
                if (i2 == 1) {
                    bd7Var2.r = jc7Var.b;
                } else if (i2 == 0) {
                    bd7Var2.r = jc7Var.a;
                } else if (i2 == 2) {
                    bd7Var2.r = jc7Var.c;
                }
                m = bd7Var2.e.m(context2);
                bd7Var2.d = m;
                m.setElevation(bm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                bd7Var2.addView(m, o6f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                bd7Var2.e.Q(bd7Var2.f);
            }
        }
        jc7Var = jc7Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || jc7Var.b == null) {
            final bd7 bd7Var3 = this;
            bd7Var = bd7Var3;
            if (i == 2) {
                bd7Var = bd7Var3;
                if (jc7Var.c != null) {
                    gd7 gd7Var3 = new gd7(context, R.raw.position_below, wi6.M0(2131748596, null), R.raw.position_above, wi6.M0(2131748592, null), hd7Var.G);
                    bd7Var3.F = gd7Var3;
                    gd7Var3.a(!jc7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(gd7Var3, o6f.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    bd7Var3.G = frameLayout3;
                    int i8 = p0c.C5;
                    tx9 W2 = p0c.W(p0c.u0(i8, dd7Var), 0, 0);
                    n1c M2 = r1c.M(i8);
                    frameLayout3.setBackground(W2);
                    r1c.j(frameLayout3, W2, null, M2, dd7Var);
                    gd7 gd7Var4 = new gd7(context, R.raw.media_shrink, wi6.M0(2131748568, null), R.raw.media_enlarge, wi6.M0(2131748567, null), hd7Var.G);
                    bd7Var3.H = gd7Var4;
                    gd7Var4.setBackground(null);
                    gd7Var4.setVisibility(jc7Var.p ? 4 : 0);
                    frameLayout3.addView(gd7Var4, o6f.o(-1, 48));
                    gd7 gd7Var5 = new gd7(context, R.raw.media_shrink, wi6.M0(2131748554, null), R.raw.media_enlarge, wi6.M0(2131748553, null), hd7Var.G);
                    bd7Var3.I = gd7Var5;
                    gd7Var5.setBackground(null);
                    gd7Var5.setVisibility(!jc7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(jc7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(gd7Var5, o6f.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, o6f.o(-1, 48));
                    frameLayout3.setVisibility((!jc7Var.n || jc7Var.o) ? 0 : 8);
                    gd7Var4.a(jc7Var.q, false);
                    gd7Var5.a(jc7Var.q, false);
                    l8 l8Var3 = new l8(context, dd7Var);
                    r1c.i(l8Var3, r1c.K(0.06f, p0c.y8), dd7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, o6f.o(-1, 8));
                    c8 c8Var7 = new c8(1, hd7Var.G, context, false, false);
                    c8Var7.k(wi6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b10 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(bd7Var3) { // from class: oc7
                        public final /* synthetic */ bd7 b;

                        {
                            this.b = bd7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b10;
                            bd7 bd7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    bd7Var32.d0.d.d = null;
                                    bd7Var32.e.e(false);
                                    bd7Var32.g(false, false);
                                    bd7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    vc7 vc7Var2 = bd7Var32.e;
                                    hd7 hd7Var2 = bd7Var32.d0;
                                    if (bd7Var32.a(null) != null) {
                                        if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                            xyb xybVar = vc7Var2.W;
                                            fc7 a = bd7Var32.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                            jc7 jc7Var4 = hd7Var2.d;
                                            int i62 = vc7Var2.u;
                                            jc7Var4.e = i62;
                                            int i72 = vc7Var2.v;
                                            jc7Var4.f = i72;
                                            jc7Var4.d = ov1.b(i62, i72, a);
                                            hd7Var2.b();
                                            hd7Var2.a(true);
                                            break;
                                        } else {
                                            bd7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    vc7 vc7Var3 = bd7Var32.e;
                                    hd7 hd7Var3 = bd7Var32.d0;
                                    jc7 jc7Var5 = hd7Var3.d;
                                    int i82 = hd7Var3.x;
                                    boolean z52 = hd7Var3.b;
                                    if (jc7Var5.d != null && !z52) {
                                        jc7Var5.d = null;
                                        vc7Var3.e(false);
                                        bd7Var32.g(false, true);
                                        bd7Var32.l(true);
                                        break;
                                    } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i82).n4.c2.f()) {
                                        fc7 a2 = bd7Var32.a(null);
                                        if (a2 != null) {
                                            if (!vc7Var3.w()) {
                                                jc7Var5.e = 0;
                                                int min = Math.min(pk7.u1(i82).n4.c2.f(), ov1.d(a2));
                                                jc7Var5.f = min;
                                                jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                View b62 = bd7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                                }
                                                if (!z52) {
                                                    bd7Var32.s.getSwipeBack().e(bd7Var32.J);
                                                }
                                                bd7Var32.g(true, true);
                                                break;
                                            } else {
                                                jc7Var5.e = vc7Var3.u;
                                                jc7Var5.f = vc7Var3.v;
                                                xyb xybVar2 = vc7Var3.W;
                                                jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var32.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                hd7Var3.b();
                                                hd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        bd7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    bd7Var32.d0.c(false);
                                    break;
                                case 4:
                                    bd7Var32.d0.c(false);
                                    break;
                                case 5:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 6:
                                    hd7 hd7Var4 = bd7Var32.d0;
                                    if (!hd7Var4.b) {
                                        kt1 kt1Var = (kt1) hd7Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.G5 = null;
                                        zv1Var.E5 = null;
                                        zv1Var.y5.f(null, null, zv1Var.m6, null);
                                        zv1Var.C6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) hd7Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.E5 = null;
                                        zv1Var2.fc(zv1Var2.G5);
                                        break;
                                    }
                                case 7:
                                    bd7Var32.d0.c(true);
                                    break;
                                case 8:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) bd7Var32.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.y5.d(null, zv1Var3.m6);
                                    zv1Var3.C6();
                                    break;
                                case 10:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) bd7Var32.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Z5 = null;
                                    ps1 ps1Var = zv1Var4.b0;
                                    if (ps1Var != null) {
                                        ps1Var.M3 = null;
                                        ps1Var.N3 = false;
                                    }
                                    jc7 jc7Var6 = zv1Var4.y5;
                                    if (jc7Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        fc7 fc7Var = zv1Var4.G5;
                                        jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                    }
                                    zv1Var4.C6();
                                    break;
                                case 12:
                                    jc7 jc7Var7 = bd7Var32.d0.d;
                                    if (jc7Var7.o) {
                                        boolean z6 = !jc7Var7.q;
                                        jc7Var7.q = z6;
                                        bd7Var32.H.a(z6, true);
                                        bd7Var32.I.a(jc7Var7.q, true);
                                        if (bd7Var32.r.e.size() > 0 && (message2 = ((fc7) bd7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = jc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (bd7Var32.r.f.size() > 0 && (message = ((fc7) bd7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = jc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        bd7Var32.i();
                                        bd7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    jc7 jc7Var8 = bd7Var32.d0.d;
                                    boolean z9 = jc7Var8.r;
                                    jc7Var8.r = !z9;
                                    bd7Var32.F.a(z9, true);
                                    if (bd7Var32.r.e.size() > 0 && (message4 = ((fc7) bd7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = jc7Var8.r;
                                    }
                                    if (bd7Var32.r.f.size() > 0 && (message3 = ((fc7) bd7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = jc7Var8.r;
                                    }
                                    bd7Var32.i();
                                    bd7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, o6f.o(-1, 48));
                    c8 c8Var8 = new c8(1, hd7Var.G, context, false, true);
                    context2 = context;
                    c8Var8.k(wi6.M0(2131751317, null), R.drawable.msg_delete, null);
                    int i9 = p0c.k7;
                    int i10 = p0c.j7;
                    c8Var8.c(i9, i10);
                    final byte b11 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(bd7Var3) { // from class: oc7
                        public final /* synthetic */ bd7 b;

                        {
                            this.b = bd7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b11;
                            bd7 bd7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    bd7Var32.d0.d.d = null;
                                    bd7Var32.e.e(false);
                                    bd7Var32.g(false, false);
                                    bd7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    vc7 vc7Var2 = bd7Var32.e;
                                    hd7 hd7Var2 = bd7Var32.d0;
                                    if (bd7Var32.a(null) != null) {
                                        if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                            xyb xybVar = vc7Var2.W;
                                            fc7 a = bd7Var32.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                            jc7 jc7Var4 = hd7Var2.d;
                                            int i62 = vc7Var2.u;
                                            jc7Var4.e = i62;
                                            int i72 = vc7Var2.v;
                                            jc7Var4.f = i72;
                                            jc7Var4.d = ov1.b(i62, i72, a);
                                            hd7Var2.b();
                                            hd7Var2.a(true);
                                            break;
                                        } else {
                                            bd7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    vc7 vc7Var3 = bd7Var32.e;
                                    hd7 hd7Var3 = bd7Var32.d0;
                                    jc7 jc7Var5 = hd7Var3.d;
                                    int i82 = hd7Var3.x;
                                    boolean z52 = hd7Var3.b;
                                    if (jc7Var5.d != null && !z52) {
                                        jc7Var5.d = null;
                                        vc7Var3.e(false);
                                        bd7Var32.g(false, true);
                                        bd7Var32.l(true);
                                        break;
                                    } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i82).n4.c2.f()) {
                                        fc7 a2 = bd7Var32.a(null);
                                        if (a2 != null) {
                                            if (!vc7Var3.w()) {
                                                jc7Var5.e = 0;
                                                int min = Math.min(pk7.u1(i82).n4.c2.f(), ov1.d(a2));
                                                jc7Var5.f = min;
                                                jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                View b62 = bd7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                                }
                                                if (!z52) {
                                                    bd7Var32.s.getSwipeBack().e(bd7Var32.J);
                                                }
                                                bd7Var32.g(true, true);
                                                break;
                                            } else {
                                                jc7Var5.e = vc7Var3.u;
                                                jc7Var5.f = vc7Var3.v;
                                                xyb xybVar2 = vc7Var3.W;
                                                jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var32.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                hd7Var3.b();
                                                hd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        bd7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    bd7Var32.d0.c(false);
                                    break;
                                case 4:
                                    bd7Var32.d0.c(false);
                                    break;
                                case 5:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 6:
                                    hd7 hd7Var4 = bd7Var32.d0;
                                    if (!hd7Var4.b) {
                                        kt1 kt1Var = (kt1) hd7Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.G5 = null;
                                        zv1Var.E5 = null;
                                        zv1Var.y5.f(null, null, zv1Var.m6, null);
                                        zv1Var.C6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) hd7Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.E5 = null;
                                        zv1Var2.fc(zv1Var2.G5);
                                        break;
                                    }
                                case 7:
                                    bd7Var32.d0.c(true);
                                    break;
                                case 8:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) bd7Var32.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.y5.d(null, zv1Var3.m6);
                                    zv1Var3.C6();
                                    break;
                                case 10:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) bd7Var32.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Z5 = null;
                                    ps1 ps1Var = zv1Var4.b0;
                                    if (ps1Var != null) {
                                        ps1Var.M3 = null;
                                        ps1Var.N3 = false;
                                    }
                                    jc7 jc7Var6 = zv1Var4.y5;
                                    if (jc7Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        fc7 fc7Var = zv1Var4.G5;
                                        jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                    }
                                    zv1Var4.C6();
                                    break;
                                case 12:
                                    jc7 jc7Var7 = bd7Var32.d0.d;
                                    if (jc7Var7.o) {
                                        boolean z6 = !jc7Var7.q;
                                        jc7Var7.q = z6;
                                        bd7Var32.H.a(z6, true);
                                        bd7Var32.I.a(jc7Var7.q, true);
                                        if (bd7Var32.r.e.size() > 0 && (message2 = ((fc7) bd7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = jc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (bd7Var32.r.f.size() > 0 && (message = ((fc7) bd7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = jc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        bd7Var32.i();
                                        bd7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    jc7 jc7Var8 = bd7Var32.d0.d;
                                    boolean z9 = jc7Var8.r;
                                    jc7Var8.r = !z9;
                                    bd7Var32.F.a(z9, true);
                                    if (bd7Var32.r.e.size() > 0 && (message4 = ((fc7) bd7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = jc7Var8.r;
                                    }
                                    if (bd7Var32.r.f.size() > 0 && (message3 = ((fc7) bd7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = jc7Var8.r;
                                    }
                                    bd7Var32.i();
                                    bd7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i10);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, o6f.o(-1, 48));
                    final byte b12 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(bd7Var3) { // from class: oc7
                        public final /* synthetic */ bd7 b;

                        {
                            this.b = bd7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b12;
                            bd7 bd7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    bd7Var32.d0.d.d = null;
                                    bd7Var32.e.e(false);
                                    bd7Var32.g(false, false);
                                    bd7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    vc7 vc7Var2 = bd7Var32.e;
                                    hd7 hd7Var2 = bd7Var32.d0;
                                    if (bd7Var32.a(null) != null) {
                                        if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                            xyb xybVar = vc7Var2.W;
                                            fc7 a = bd7Var32.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                            jc7 jc7Var4 = hd7Var2.d;
                                            int i62 = vc7Var2.u;
                                            jc7Var4.e = i62;
                                            int i72 = vc7Var2.v;
                                            jc7Var4.f = i72;
                                            jc7Var4.d = ov1.b(i62, i72, a);
                                            hd7Var2.b();
                                            hd7Var2.a(true);
                                            break;
                                        } else {
                                            bd7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    vc7 vc7Var3 = bd7Var32.e;
                                    hd7 hd7Var3 = bd7Var32.d0;
                                    jc7 jc7Var5 = hd7Var3.d;
                                    int i82 = hd7Var3.x;
                                    boolean z52 = hd7Var3.b;
                                    if (jc7Var5.d != null && !z52) {
                                        jc7Var5.d = null;
                                        vc7Var3.e(false);
                                        bd7Var32.g(false, true);
                                        bd7Var32.l(true);
                                        break;
                                    } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i82).n4.c2.f()) {
                                        fc7 a2 = bd7Var32.a(null);
                                        if (a2 != null) {
                                            if (!vc7Var3.w()) {
                                                jc7Var5.e = 0;
                                                int min = Math.min(pk7.u1(i82).n4.c2.f(), ov1.d(a2));
                                                jc7Var5.f = min;
                                                jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                View b62 = bd7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                                }
                                                if (!z52) {
                                                    bd7Var32.s.getSwipeBack().e(bd7Var32.J);
                                                }
                                                bd7Var32.g(true, true);
                                                break;
                                            } else {
                                                jc7Var5.e = vc7Var3.u;
                                                jc7Var5.f = vc7Var3.v;
                                                xyb xybVar2 = vc7Var3.W;
                                                jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var32.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                hd7Var3.b();
                                                hd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        bd7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    bd7Var32.d0.c(false);
                                    break;
                                case 4:
                                    bd7Var32.d0.c(false);
                                    break;
                                case 5:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 6:
                                    hd7 hd7Var4 = bd7Var32.d0;
                                    if (!hd7Var4.b) {
                                        kt1 kt1Var = (kt1) hd7Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.G5 = null;
                                        zv1Var.E5 = null;
                                        zv1Var.y5.f(null, null, zv1Var.m6, null);
                                        zv1Var.C6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) hd7Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.E5 = null;
                                        zv1Var2.fc(zv1Var2.G5);
                                        break;
                                    }
                                case 7:
                                    bd7Var32.d0.c(true);
                                    break;
                                case 8:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) bd7Var32.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.y5.d(null, zv1Var3.m6);
                                    zv1Var3.C6();
                                    break;
                                case 10:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) bd7Var32.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Z5 = null;
                                    ps1 ps1Var = zv1Var4.b0;
                                    if (ps1Var != null) {
                                        ps1Var.M3 = null;
                                        ps1Var.N3 = false;
                                    }
                                    jc7 jc7Var6 = zv1Var4.y5;
                                    if (jc7Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        fc7 fc7Var = zv1Var4.G5;
                                        jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                    }
                                    zv1Var4.C6();
                                    break;
                                case 12:
                                    jc7 jc7Var7 = bd7Var32.d0.d;
                                    if (jc7Var7.o) {
                                        boolean z6 = !jc7Var7.q;
                                        jc7Var7.q = z6;
                                        bd7Var32.H.a(z6, true);
                                        bd7Var32.I.a(jc7Var7.q, true);
                                        if (bd7Var32.r.e.size() > 0 && (message2 = ((fc7) bd7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = jc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (bd7Var32.r.f.size() > 0 && (message = ((fc7) bd7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = jc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        bd7Var32.i();
                                        bd7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    jc7 jc7Var8 = bd7Var32.d0.d;
                                    boolean z9 = jc7Var8.r;
                                    jc7Var8.r = !z9;
                                    bd7Var32.F.a(z9, true);
                                    if (bd7Var32.r.e.size() > 0 && (message4 = ((fc7) bd7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = jc7Var8.r;
                                    }
                                    if (bd7Var32.r.f.size() > 0 && (message3 = ((fc7) bd7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = jc7Var8.r;
                                    }
                                    bd7Var32.i();
                                    bd7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b13 = 13;
                    gd7Var3.setOnClickListener(new View.OnClickListener(bd7Var3) { // from class: oc7
                        public final /* synthetic */ bd7 b;

                        {
                            this.b = bd7Var3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i52;
                            TLRPC.Message message;
                            TLRPC.MessageMedia messageMedia;
                            TLRPC.Message message2;
                            TLRPC.MessageMedia messageMedia2;
                            TLRPC.Message message3;
                            TLRPC.Message message4;
                            byte b52 = b13;
                            bd7 bd7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    bd7Var32.d0.d.d = null;
                                    bd7Var32.e.e(false);
                                    bd7Var32.g(false, false);
                                    bd7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    vc7 vc7Var2 = bd7Var32.e;
                                    hd7 hd7Var2 = bd7Var32.d0;
                                    if (bd7Var32.a(null) != null) {
                                        if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                            xyb xybVar = vc7Var2.W;
                                            fc7 a = bd7Var32.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                            jc7 jc7Var4 = hd7Var2.d;
                                            int i62 = vc7Var2.u;
                                            jc7Var4.e = i62;
                                            int i72 = vc7Var2.v;
                                            jc7Var4.f = i72;
                                            jc7Var4.d = ov1.b(i62, i72, a);
                                            hd7Var2.b();
                                            hd7Var2.a(true);
                                            break;
                                        } else {
                                            bd7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    vc7 vc7Var3 = bd7Var32.e;
                                    hd7 hd7Var3 = bd7Var32.d0;
                                    jc7 jc7Var5 = hd7Var3.d;
                                    int i82 = hd7Var3.x;
                                    boolean z52 = hd7Var3.b;
                                    if (jc7Var5.d != null && !z52) {
                                        jc7Var5.d = null;
                                        vc7Var3.e(false);
                                        bd7Var32.g(false, true);
                                        bd7Var32.l(true);
                                        break;
                                    } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i82).n4.c2.f()) {
                                        fc7 a2 = bd7Var32.a(null);
                                        if (a2 != null) {
                                            if (!vc7Var3.w()) {
                                                jc7Var5.e = 0;
                                                int min = Math.min(pk7.u1(i82).n4.c2.f(), ov1.d(a2));
                                                jc7Var5.f = min;
                                                jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                                View b62 = bd7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                                }
                                                if (!z52) {
                                                    bd7Var32.s.getSwipeBack().e(bd7Var32.J);
                                                }
                                                bd7Var32.g(true, true);
                                                break;
                                            } else {
                                                jc7Var5.e = vc7Var3.u;
                                                jc7Var5.f = vc7Var3.v;
                                                xyb xybVar2 = vc7Var3.W;
                                                jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var32.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                                hd7Var3.b();
                                                hd7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        bd7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    bd7Var32.d0.c(false);
                                    break;
                                case 4:
                                    bd7Var32.d0.c(false);
                                    break;
                                case 5:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 6:
                                    hd7 hd7Var4 = bd7Var32.d0;
                                    if (!hd7Var4.b) {
                                        kt1 kt1Var = (kt1) hd7Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.G5 = null;
                                        zv1Var.E5 = null;
                                        zv1Var.y5.f(null, null, zv1Var.m6, null);
                                        zv1Var.C6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) hd7Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.E5 = null;
                                        zv1Var2.fc(zv1Var2.G5);
                                        break;
                                    }
                                case 7:
                                    bd7Var32.d0.c(true);
                                    break;
                                case 8:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) bd7Var32.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.y5.d(null, zv1Var3.m6);
                                    zv1Var3.C6();
                                    break;
                                case 10:
                                    bd7Var32.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) bd7Var32.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Z5 = null;
                                    ps1 ps1Var = zv1Var4.b0;
                                    if (ps1Var != null) {
                                        ps1Var.M3 = null;
                                        ps1Var.N3 = false;
                                    }
                                    jc7 jc7Var6 = zv1Var4.y5;
                                    if (jc7Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        fc7 fc7Var = zv1Var4.G5;
                                        jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                                    }
                                    zv1Var4.C6();
                                    break;
                                case 12:
                                    jc7 jc7Var7 = bd7Var32.d0.d;
                                    if (jc7Var7.o) {
                                        boolean z6 = !jc7Var7.q;
                                        jc7Var7.q = z6;
                                        bd7Var32.H.a(z6, true);
                                        bd7Var32.I.a(jc7Var7.q, true);
                                        if (bd7Var32.r.e.size() > 0 && (message2 = ((fc7) bd7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = jc7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (bd7Var32.r.f.size() > 0 && (message = ((fc7) bd7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = jc7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        bd7Var32.i();
                                        bd7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    jc7 jc7Var8 = bd7Var32.d0.d;
                                    boolean z9 = jc7Var8.r;
                                    jc7Var8.r = !z9;
                                    bd7Var32.F.a(z9, true);
                                    if (bd7Var32.r.e.size() > 0 && (message4 = ((fc7) bd7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = jc7Var8.r;
                                    }
                                    if (bd7Var32.r.f.size() > 0 && (message3 = ((fc7) bd7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = jc7Var8.r;
                                    }
                                    bd7Var32.i();
                                    bd7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    bd7Var2 = bd7Var3;
                    i2 = bd7Var2.a;
                    if (i2 == 1) {
                    }
                    m = bd7Var2.e.m(context2);
                    bd7Var2.d = m;
                    m.setElevation(bm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    bd7Var2.addView(m, o6f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                    bd7Var2.e.Q(bd7Var2.f);
                }
            }
        } else {
            if (!znc.h(hd7Var.x).p()) {
                for (int i11 = 0; i11 < jc7Var.b.e.size(); i11++) {
                    if (((fc7) jc7Var.b.e.get(i11)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            gd7 gd7Var6 = new gd7(context, R.raw.name_hide, wi6.M0(jc7Var.j ? 2131744916 : 2131744915, null), R.raw.name_show, wi6.M0(jc7Var.j ? 2131748981 : 2131748980, null), hd7Var.G);
            this.s.a(gd7Var6, o6f.o(-1, 48));
            if (jc7Var.g) {
                gd7Var = gd7Var6;
                gd7 gd7Var7 = new gd7(context, R.raw.caption_hide, wi6.M0(2131744928, null), R.raw.caption_show, wi6.M0(2131748993, null), hd7Var.G);
                gd7Var7.a(jc7Var.l, false);
                this.s.a(gd7Var7, o6f.o(-1, 48));
                gd7Var2 = gd7Var7;
            } else {
                gd7Var = gd7Var6;
                gd7Var2 = null;
            }
            c8 c8Var9 = new c8(0, hd7Var.G, context, true, false);
            final byte b14 = 7;
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                public final /* synthetic */ bd7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i52;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b52 = b14;
                    bd7 bd7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            bd7Var32.d0.d.d = null;
                            bd7Var32.e.e(false);
                            bd7Var32.g(false, false);
                            bd7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            vc7 vc7Var2 = bd7Var32.e;
                            hd7 hd7Var2 = bd7Var32.d0;
                            if (bd7Var32.a(null) != null) {
                                if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                    xyb xybVar = vc7Var2.W;
                                    fc7 a = bd7Var32.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                    jc7 jc7Var4 = hd7Var2.d;
                                    int i62 = vc7Var2.u;
                                    jc7Var4.e = i62;
                                    int i72 = vc7Var2.v;
                                    jc7Var4.f = i72;
                                    jc7Var4.d = ov1.b(i62, i72, a);
                                    hd7Var2.b();
                                    hd7Var2.a(true);
                                    break;
                                } else {
                                    bd7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            vc7 vc7Var3 = bd7Var32.e;
                            hd7 hd7Var3 = bd7Var32.d0;
                            jc7 jc7Var5 = hd7Var3.d;
                            int i82 = hd7Var3.x;
                            boolean z52 = hd7Var3.b;
                            if (jc7Var5.d != null && !z52) {
                                jc7Var5.d = null;
                                vc7Var3.e(false);
                                bd7Var32.g(false, true);
                                bd7Var32.l(true);
                                break;
                            } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i82).n4.c2.f()) {
                                fc7 a2 = bd7Var32.a(null);
                                if (a2 != null) {
                                    if (!vc7Var3.w()) {
                                        jc7Var5.e = 0;
                                        int min = Math.min(pk7.u1(i82).n4.c2.f(), ov1.d(a2));
                                        jc7Var5.f = min;
                                        jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                        View b62 = bd7Var32.b();
                                        if (b62 instanceof yd2) {
                                            vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                        }
                                        if (!z52) {
                                            bd7Var32.s.getSwipeBack().e(bd7Var32.J);
                                        }
                                        bd7Var32.g(true, true);
                                        break;
                                    } else {
                                        jc7Var5.e = vc7Var3.u;
                                        jc7Var5.f = vc7Var3.v;
                                        xyb xybVar2 = vc7Var3.W;
                                        jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var32.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                        hd7Var3.b();
                                        hd7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                bd7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            bd7Var32.d0.c(false);
                            break;
                        case 4:
                            bd7Var32.d0.c(false);
                            break;
                        case 5:
                            bd7Var32.d0.a(true);
                            break;
                        case 6:
                            hd7 hd7Var4 = bd7Var32.d0;
                            if (!hd7Var4.b) {
                                kt1 kt1Var = (kt1) hd7Var4;
                                kt1Var.a(true);
                                zv1 zv1Var = kt1Var.I;
                                zv1Var.G5 = null;
                                zv1Var.E5 = null;
                                zv1Var.y5.f(null, null, zv1Var.m6, null);
                                zv1Var.C6();
                                break;
                            } else {
                                kt1 kt1Var2 = (kt1) hd7Var4;
                                kt1Var2.a(true);
                                zv1 zv1Var2 = kt1Var2.I;
                                zv1Var2.E5 = null;
                                zv1Var2.fc(zv1Var2.G5);
                                break;
                            }
                        case 7:
                            bd7Var32.d0.c(true);
                            break;
                        case 8:
                            bd7Var32.d0.a(true);
                            break;
                        case 9:
                            kt1 kt1Var3 = (kt1) bd7Var32.d0;
                            kt1Var3.a(true);
                            zv1 zv1Var3 = kt1Var3.I;
                            zv1Var3.y5.d(null, zv1Var3.m6);
                            zv1Var3.C6();
                            break;
                        case 10:
                            bd7Var32.d0.a(true);
                            break;
                        case 11:
                            kt1 kt1Var4 = (kt1) bd7Var32.d0;
                            kt1Var4.a(true);
                            zv1 zv1Var4 = kt1Var4.I;
                            zv1Var4.Z5 = null;
                            ps1 ps1Var = zv1Var4.b0;
                            if (ps1Var != null) {
                                ps1Var.M3 = null;
                                ps1Var.N3 = false;
                            }
                            jc7 jc7Var6 = zv1Var4.y5;
                            if (jc7Var6 != null) {
                                i52 = ((e) zv1Var4).currentAccount;
                                fc7 fc7Var = zv1Var4.G5;
                                jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                            }
                            zv1Var4.C6();
                            break;
                        case 12:
                            jc7 jc7Var7 = bd7Var32.d0.d;
                            if (jc7Var7.o) {
                                boolean z6 = !jc7Var7.q;
                                jc7Var7.q = z6;
                                bd7Var32.H.a(z6, true);
                                bd7Var32.I.a(jc7Var7.q, true);
                                if (bd7Var32.r.e.size() > 0 && (message2 = ((fc7) bd7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = jc7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (bd7Var32.r.f.size() > 0 && (message = ((fc7) bd7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = jc7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                bd7Var32.i();
                                bd7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            jc7 jc7Var8 = bd7Var32.d0.d;
                            boolean z9 = jc7Var8.r;
                            jc7Var8.r = !z9;
                            bd7Var32.F.a(z9, true);
                            if (bd7Var32.r.e.size() > 0 && (message4 = ((fc7) bd7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = jc7Var8.r;
                            }
                            if (bd7Var32.r.f.size() > 0 && (message3 = ((fc7) bd7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = jc7Var8.r;
                            }
                            bd7Var32.i();
                            bd7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var9.k(wi6.M0(2131752507, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, o6f.o(-1, 48));
            l8 l8Var4 = new l8(context, dd7Var);
            r1c.i(l8Var4, r1c.K(0.06f, p0c.y8), dd7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b15 = 8;
            this.s.a(l8Var4, o6f.o(-1, 8));
            c8 c8Var10 = new c8(1, hd7Var.G, context, false, false);
            c8Var10.k(wi6.M0(2131754203, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                public final /* synthetic */ bd7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i52;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b52 = b15;
                    bd7 bd7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            bd7Var32.d0.d.d = null;
                            bd7Var32.e.e(false);
                            bd7Var32.g(false, false);
                            bd7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            vc7 vc7Var2 = bd7Var32.e;
                            hd7 hd7Var2 = bd7Var32.d0;
                            if (bd7Var32.a(null) != null) {
                                if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                    xyb xybVar = vc7Var2.W;
                                    fc7 a = bd7Var32.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                    jc7 jc7Var4 = hd7Var2.d;
                                    int i62 = vc7Var2.u;
                                    jc7Var4.e = i62;
                                    int i72 = vc7Var2.v;
                                    jc7Var4.f = i72;
                                    jc7Var4.d = ov1.b(i62, i72, a);
                                    hd7Var2.b();
                                    hd7Var2.a(true);
                                    break;
                                } else {
                                    bd7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            vc7 vc7Var3 = bd7Var32.e;
                            hd7 hd7Var3 = bd7Var32.d0;
                            jc7 jc7Var5 = hd7Var3.d;
                            int i82 = hd7Var3.x;
                            boolean z52 = hd7Var3.b;
                            if (jc7Var5.d != null && !z52) {
                                jc7Var5.d = null;
                                vc7Var3.e(false);
                                bd7Var32.g(false, true);
                                bd7Var32.l(true);
                                break;
                            } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i82).n4.c2.f()) {
                                fc7 a2 = bd7Var32.a(null);
                                if (a2 != null) {
                                    if (!vc7Var3.w()) {
                                        jc7Var5.e = 0;
                                        int min = Math.min(pk7.u1(i82).n4.c2.f(), ov1.d(a2));
                                        jc7Var5.f = min;
                                        jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                        View b62 = bd7Var32.b();
                                        if (b62 instanceof yd2) {
                                            vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                        }
                                        if (!z52) {
                                            bd7Var32.s.getSwipeBack().e(bd7Var32.J);
                                        }
                                        bd7Var32.g(true, true);
                                        break;
                                    } else {
                                        jc7Var5.e = vc7Var3.u;
                                        jc7Var5.f = vc7Var3.v;
                                        xyb xybVar2 = vc7Var3.W;
                                        jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var32.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                        hd7Var3.b();
                                        hd7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                bd7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            bd7Var32.d0.c(false);
                            break;
                        case 4:
                            bd7Var32.d0.c(false);
                            break;
                        case 5:
                            bd7Var32.d0.a(true);
                            break;
                        case 6:
                            hd7 hd7Var4 = bd7Var32.d0;
                            if (!hd7Var4.b) {
                                kt1 kt1Var = (kt1) hd7Var4;
                                kt1Var.a(true);
                                zv1 zv1Var = kt1Var.I;
                                zv1Var.G5 = null;
                                zv1Var.E5 = null;
                                zv1Var.y5.f(null, null, zv1Var.m6, null);
                                zv1Var.C6();
                                break;
                            } else {
                                kt1 kt1Var2 = (kt1) hd7Var4;
                                kt1Var2.a(true);
                                zv1 zv1Var2 = kt1Var2.I;
                                zv1Var2.E5 = null;
                                zv1Var2.fc(zv1Var2.G5);
                                break;
                            }
                        case 7:
                            bd7Var32.d0.c(true);
                            break;
                        case 8:
                            bd7Var32.d0.a(true);
                            break;
                        case 9:
                            kt1 kt1Var3 = (kt1) bd7Var32.d0;
                            kt1Var3.a(true);
                            zv1 zv1Var3 = kt1Var3.I;
                            zv1Var3.y5.d(null, zv1Var3.m6);
                            zv1Var3.C6();
                            break;
                        case 10:
                            bd7Var32.d0.a(true);
                            break;
                        case 11:
                            kt1 kt1Var4 = (kt1) bd7Var32.d0;
                            kt1Var4.a(true);
                            zv1 zv1Var4 = kt1Var4.I;
                            zv1Var4.Z5 = null;
                            ps1 ps1Var = zv1Var4.b0;
                            if (ps1Var != null) {
                                ps1Var.M3 = null;
                                ps1Var.N3 = false;
                            }
                            jc7 jc7Var6 = zv1Var4.y5;
                            if (jc7Var6 != null) {
                                i52 = ((e) zv1Var4).currentAccount;
                                fc7 fc7Var = zv1Var4.G5;
                                jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                            }
                            zv1Var4.C6();
                            break;
                        case 12:
                            jc7 jc7Var7 = bd7Var32.d0.d;
                            if (jc7Var7.o) {
                                boolean z6 = !jc7Var7.q;
                                jc7Var7.q = z6;
                                bd7Var32.H.a(z6, true);
                                bd7Var32.I.a(jc7Var7.q, true);
                                if (bd7Var32.r.e.size() > 0 && (message2 = ((fc7) bd7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = jc7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (bd7Var32.r.f.size() > 0 && (message = ((fc7) bd7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = jc7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                bd7Var32.i();
                                bd7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            jc7 jc7Var8 = bd7Var32.d0.d;
                            boolean z9 = jc7Var8.r;
                            jc7Var8.r = !z9;
                            bd7Var32.F.a(z9, true);
                            if (bd7Var32.r.e.size() > 0 && (message4 = ((fc7) bd7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = jc7Var8.r;
                            }
                            if (bd7Var32.r.f.size() > 0 && (message3 = ((fc7) bd7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = jc7Var8.r;
                            }
                            bd7Var32.i();
                            bd7Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, o6f.o(-1, 48));
            c8 c8Var11 = new c8(1, hd7Var.G, context, false, true);
            c8Var11.k(wi6.M0(2131751318, null), R.drawable.msg_delete, null);
            int i12 = p0c.k7;
            int i13 = p0c.j7;
            c8Var11.c(i12, i13);
            final byte b16 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: oc7
                public final /* synthetic */ bd7 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i52;
                    TLRPC.Message message;
                    TLRPC.MessageMedia messageMedia;
                    TLRPC.Message message2;
                    TLRPC.MessageMedia messageMedia2;
                    TLRPC.Message message3;
                    TLRPC.Message message4;
                    byte b52 = b16;
                    bd7 bd7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            bd7Var32.d0.d.d = null;
                            bd7Var32.e.e(false);
                            bd7Var32.g(false, false);
                            bd7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            vc7 vc7Var2 = bd7Var32.e;
                            hd7 hd7Var2 = bd7Var32.d0;
                            if (bd7Var32.a(null) != null) {
                                if (vc7Var2.v - vc7Var2.u <= pk7.u1(hd7Var2.x).n4.c2.f()) {
                                    xyb xybVar = vc7Var2.W;
                                    fc7 a = bd7Var32.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                                    jc7 jc7Var4 = hd7Var2.d;
                                    int i62 = vc7Var2.u;
                                    jc7Var4.e = i62;
                                    int i72 = vc7Var2.v;
                                    jc7Var4.f = i72;
                                    jc7Var4.d = ov1.b(i62, i72, a);
                                    hd7Var2.b();
                                    hd7Var2.a(true);
                                    break;
                                } else {
                                    bd7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            vc7 vc7Var3 = bd7Var32.e;
                            hd7 hd7Var3 = bd7Var32.d0;
                            jc7 jc7Var5 = hd7Var3.d;
                            int i82 = hd7Var3.x;
                            boolean z52 = hd7Var3.b;
                            if (jc7Var5.d != null && !z52) {
                                jc7Var5.d = null;
                                vc7Var3.e(false);
                                bd7Var32.g(false, true);
                                bd7Var32.l(true);
                                break;
                            } else if (vc7Var3.v - vc7Var3.u <= pk7.u1(i82).n4.c2.f()) {
                                fc7 a2 = bd7Var32.a(null);
                                if (a2 != null) {
                                    if (!vc7Var3.w()) {
                                        jc7Var5.e = 0;
                                        int min = Math.min(pk7.u1(i82).n4.c2.f(), ov1.d(a2));
                                        jc7Var5.f = min;
                                        jc7Var5.d = ov1.b(jc7Var5.e, min, a2);
                                        View b62 = bd7Var32.b();
                                        if (b62 instanceof yd2) {
                                            vc7Var3.Z((yd2) b62, jc7Var5.e, jc7Var5.f);
                                        }
                                        if (!z52) {
                                            bd7Var32.s.getSwipeBack().e(bd7Var32.J);
                                        }
                                        bd7Var32.g(true, true);
                                        break;
                                    } else {
                                        jc7Var5.e = vc7Var3.u;
                                        jc7Var5.f = vc7Var3.v;
                                        xyb xybVar2 = vc7Var3.W;
                                        jc7Var5.d = ov1.b(jc7Var5.e, jc7Var5.f, bd7Var32.a(xybVar2 != null ? ((yd2) xybVar2).getMessageObject() : null));
                                        hd7Var3.b();
                                        hd7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                bd7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            bd7Var32.d0.c(false);
                            break;
                        case 4:
                            bd7Var32.d0.c(false);
                            break;
                        case 5:
                            bd7Var32.d0.a(true);
                            break;
                        case 6:
                            hd7 hd7Var4 = bd7Var32.d0;
                            if (!hd7Var4.b) {
                                kt1 kt1Var = (kt1) hd7Var4;
                                kt1Var.a(true);
                                zv1 zv1Var = kt1Var.I;
                                zv1Var.G5 = null;
                                zv1Var.E5 = null;
                                zv1Var.y5.f(null, null, zv1Var.m6, null);
                                zv1Var.C6();
                                break;
                            } else {
                                kt1 kt1Var2 = (kt1) hd7Var4;
                                kt1Var2.a(true);
                                zv1 zv1Var2 = kt1Var2.I;
                                zv1Var2.E5 = null;
                                zv1Var2.fc(zv1Var2.G5);
                                break;
                            }
                        case 7:
                            bd7Var32.d0.c(true);
                            break;
                        case 8:
                            bd7Var32.d0.a(true);
                            break;
                        case 9:
                            kt1 kt1Var3 = (kt1) bd7Var32.d0;
                            kt1Var3.a(true);
                            zv1 zv1Var3 = kt1Var3.I;
                            zv1Var3.y5.d(null, zv1Var3.m6);
                            zv1Var3.C6();
                            break;
                        case 10:
                            bd7Var32.d0.a(true);
                            break;
                        case 11:
                            kt1 kt1Var4 = (kt1) bd7Var32.d0;
                            kt1Var4.a(true);
                            zv1 zv1Var4 = kt1Var4.I;
                            zv1Var4.Z5 = null;
                            ps1 ps1Var = zv1Var4.b0;
                            if (ps1Var != null) {
                                ps1Var.M3 = null;
                                ps1Var.N3 = false;
                            }
                            jc7 jc7Var6 = zv1Var4.y5;
                            if (jc7Var6 != null) {
                                i52 = ((e) zv1Var4).currentAccount;
                                fc7 fc7Var = zv1Var4.G5;
                                jc7Var6.e(i52, null, null, fc7Var == zv1Var4.n4 ? null : fc7Var, zv1Var4.E5, zv1Var4.I5);
                            }
                            zv1Var4.C6();
                            break;
                        case 12:
                            jc7 jc7Var7 = bd7Var32.d0.d;
                            if (jc7Var7.o) {
                                boolean z6 = !jc7Var7.q;
                                jc7Var7.q = z6;
                                bd7Var32.H.a(z6, true);
                                bd7Var32.I.a(jc7Var7.q, true);
                                if (bd7Var32.r.e.size() > 0 && (message2 = ((fc7) bd7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = jc7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (bd7Var32.r.f.size() > 0 && (message = ((fc7) bd7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = jc7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                bd7Var32.i();
                                bd7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            jc7 jc7Var8 = bd7Var32.d0.d;
                            boolean z9 = jc7Var8.r;
                            jc7Var8.r = !z9;
                            bd7Var32.F.a(z9, true);
                            if (bd7Var32.r.e.size() > 0 && (message4 = ((fc7) bd7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = jc7Var8.r;
                            }
                            if (bd7Var32.r.f.size() > 0 && (message3 = ((fc7) bd7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = jc7Var8.r;
                            }
                            bd7Var32.i();
                            bd7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i13);
            this.s.a(c8Var11, o6f.o(-1, 48));
            gd7 gd7Var8 = gd7Var;
            gd7Var8.a(jc7Var.k, false);
            gd7 gd7Var9 = gd7Var2;
            boolean z6 = z;
            bd7 bd7Var4 = this;
            gd7Var8.setOnClickListener(new tc7(this, z6, context, gd7Var9, gd7Var8, (byte) 0));
            bd7Var = bd7Var4;
            if (gd7Var9 != null) {
                gd7Var9.setOnClickListener(new p25(bd7Var4, gd7Var9, gd7Var8, (byte) 8));
                bd7Var = bd7Var4;
            }
        }
        context2 = context;
        bd7Var2 = bd7Var;
        i2 = bd7Var2.a;
        if (i2 == 1) {
        }
        m = bd7Var2.e.m(context2);
        bd7Var2.d = m;
        m.setElevation(bm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        bd7Var2.addView(m, o6f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
        bd7Var2.e.Q(bd7Var2.f);
    }

    public final fc7 a(fc7 fc7Var) {
        ac7 ac7Var;
        jc7 jc7Var = this.d0.d;
        hc7 hc7Var = jc7Var.a;
        if (hc7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = hc7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (ac7Var = (ac7) jc7Var.a.d.valueAt(0)) == null) {
            return (fc7) jc7Var.a.e.get(0);
        }
        if (ac7Var.i) {
            if (fc7Var != null) {
                return fc7Var;
            }
            ov1 ov1Var = jc7Var.d;
            if (ov1Var != null) {
                return ov1Var.a;
            }
        }
        return ac7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        fc7 a = a(null);
        if (a != null) {
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                mr5 mr5Var = (mr5) childAt;
                i = (mr5Var.getMessageObject() == null || !(mr5Var.getMessageObject() == a || mr5Var.getMessageObject().i1() == a.i1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final ac7 c(fc7 fc7Var) {
        if (fc7Var.g1() == 0) {
            return null;
        }
        ac7 ac7Var = (ac7) this.r.d.get(fc7Var.g1());
        if (ac7Var == null || (ac7Var.d.size() > 1 && ac7Var.e(fc7Var) != null)) {
            return ac7Var;
        }
        return null;
    }

    public final boolean d(yd2 yd2Var) {
        fc7 a;
        if (yd2Var == null || yd2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return yd2Var.getMessageObject() == a || yd2Var.getMessageObject().i1() == a.i1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ha1 ha1Var = this.b;
        nc7 nc7Var = this.c;
        if (z) {
            nc7Var.setTranslationY(0.0f);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            nc7Var.setTranslationY(i);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ha1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ha1Var.getX();
        bzb bzbVar = this.d;
        bzbVar.setTranslationX(x);
        bzbVar.setTranslationY(ha1Var.getY());
    }

    public final void f() {
        hd7 hd7Var = this.d0;
        new j41(hd7Var, hd7Var.G).I(R.raw.error, wi6.M0(2131746029, null), wi6.M0(2131746028, null)).j();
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
        c8 c8Var = this.E;
        c8 c8Var2 = this.y;
        uc7 uc7Var = this.x;
        uc7 uc7Var2 = this.w;
        if (!z2) {
            if (uc7Var2 != null) {
                uc7Var2.setAlpha(!z ? 1.0f : 0.0f);
                uc7Var2.setVisibility(!z ? 0 : 4);
            }
            if (uc7Var != null) {
                uc7Var.setAlpha(z ? 1.0f : 0.0f);
                uc7Var.setVisibility(z ? 0 : 4);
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
        this.Q = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (uc7Var2 != null) {
            uc7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(uc7Var2, (Property<uc7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (uc7Var != null) {
            uc7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(uc7Var, (Property<uc7, Float>) property, z ? 1.0f : 0.0f));
        }
        if (c8Var2 != null) {
            c8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(c8Var2, (Property<c8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (c8Var != null) {
            c8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(c8Var, (Property<c8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.Q.playTogether(arrayList);
        this.Q.setDuration(360L);
        this.Q.setInterpolator(a73.h);
        this.Q.addListener(new xk4((byte) 13, this, z));
        this.Q.start();
    }

    public final void h(yd2 yd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            jc7 jc7Var = this.d0.d;
            if (!jc7Var.n && (uRLSpan = jc7Var.w) != null && (webPage = jc7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yd2Var.E3(uRLSpan);
                return;
            }
        }
        yd2Var.E3(null);
    }

    public final void i() {
        int i;
        hd7 hd7Var = this.d0;
        jc7 jc7Var = hd7Var.d;
        xc7 xc7Var = this.h;
        if (xc7Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            fc7 fc7Var = (fc7) this.r.f.get(i2);
            fc7Var.M1 = true;
            fc7Var.i2 = hd7Var.a;
            boolean z = jc7Var.k;
            TLRPC.Message message = fc7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                fc7Var.h2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                fc7Var.h2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = jc7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = fc7Var.k.media;
                        messageMedia2.webpage = jc7Var.v;
                        boolean z2 = jc7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        fc7Var.y = null;
                        fc7Var.p0();
                        fc7Var.p0 = null;
                        fc7Var.q0 = null;
                        fc7Var.n0 = null;
                        fc7Var.o0 = null;
                        fc7Var.s0(true);
                        fc7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (jc7Var.l) {
                fc7Var.z = null;
            } else {
                fc7Var.l0();
            }
            if (fc7Var.c4()) {
                ic7 ic7Var = (ic7) fc7Var.k.media;
                ic7Var.results.total_voters = jc7Var.l ? 0 : ic7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !jc7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            xc7Var.U((ac7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        hd7 hd7Var = this.d0;
        boolean z = hd7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        cv cvVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(bm.M(8.0f) + cvVar.getMeasuredWidth());
        } else {
            int measuredHeight = cvVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
                View childAt = cvVar.getChildAt(i3);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            hc7 hc7Var = this.r;
            if (hc7Var == null || i2 == 0 || i2 > hc7Var.f.size()) {
                this.S = 0;
            } else {
                int d = o40.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((cvVar.getMeasuredHeight() - this.S) + d) - ((int) ((((bm.q.y - (Build.VERSION.SDK_INT >= 35 ? bm.n : 0)) * 0.8f) - this.a0) - bm.M(8.0f))), this.S);
            }
            float y = xr1.y(getMeasuredHeight() - bm.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - bm.M(8.0f)), 2.0f, bm.M(8.0f)) - this.S;
            this.T = y;
            if (y > bm.M(8.0f)) {
                this.T = bm.M(8.0f);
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
        ValueAnimator valueAnimator = hd7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        hd7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pc7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                bd7 bd7Var = bd7.this;
                int i5 = (int) ((bd7Var.S * floatValue) + (i * f3));
                bd7Var.U = i5;
                bd7Var.e((bd7Var.T * floatValue) + (f * f3), i5);
            }
        });
        hd7Var.h.setDuration(250L);
        hd7Var.h.setInterpolator(bd2.V);
        hd7Var.h.addListener(new xx4((Object) this, (byte) 25));
        bm.h3(hd7Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        fc7 fc7Var;
        hd7 hd7Var = this.d0;
        jc7 jc7Var = hd7Var.d;
        if (this.a == 0) {
            vc7 vc7Var = this.e;
            if (vc7Var.v - vc7Var.u <= pk7.u1(hd7Var.x).n4.c2.f()) {
                xyb xybVar = vc7Var.W;
                fc7 a = a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                if (jc7Var.d != null && vc7Var.w()) {
                    jc7Var.e = vc7Var.u;
                    jc7Var.f = vc7Var.v;
                    if (a != null) {
                        ov1 ov1Var = jc7Var.d;
                        if (ov1Var.m || (fc7Var = ov1Var.a) == null || fc7Var.i1() != a.i1()) {
                            jc7Var.d = ov1.b(jc7Var.e, jc7Var.f, a);
                            hd7Var.b();
                        }
                    }
                }
                vc7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        hd7 hd7Var = this.d0;
        TLRPC.User user = hd7Var.n;
        jc7 jc7Var = hd7Var.d;
        TLRPC.Chat chat = hd7Var.r;
        nc7 nc7Var = this.c;
        int i = this.a;
        if (i == 1) {
            hc7 hc7Var = jc7Var.b;
            nc7Var.b(wi6.G(hc7Var == null ? 0 : hc7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            nc7Var.a(!jc7Var.h ? jc7Var.m ? user != null ? wi6.a0("ForwardPreviewSendersNameVisible", null, 2131750530, yx2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? wi6.M0(2131750528, null) : wi6.M0(2131750529, null) : user != null ? wi6.a0("ForwardPreviewSendersNameVisible", null, 2131750530, yx2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? wi6.M0(2131750531, null) : wi6.M0(2131750532, null) : !jc7Var.k ? user != null ? wi6.a0("ForwardPreviewSendersNameVisible", null, 2131750530, yx2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? wi6.M0(2131750528, null) : wi6.M0(2131750529, null) : user != null ? wi6.a0("ForwardPreviewSendersNameHidden", null, 2131750533, yx2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? wi6.M0(2131750531, null) : wi6.M0(2131750532, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    nc7Var.b(wi6.M0(2131748217, null), z);
                    nc7Var.a(wi6.M0(2131748218, null), z);
                    return;
                }
                return;
            }
            if (jc7Var.d == null || !jc7Var.a.j) {
                nc7Var.b(wi6.M0(2131748214, null), z);
                nc7Var.a(jc7Var.a.j ? wi6.M0(2131748215, null) : "", z);
            } else {
                nc7Var.b(wi6.M0(2131746474, null), z);
                nc7Var.a(wi6.M0(2131746473, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new qc7(this, (byte) 0));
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
        hd7 hd7Var = this.d0;
        hd7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = hd7Var.w;
        ha1 ha1Var = this.b;
        if (z2) {
            ha1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = bm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = bm.M(8.0f);
            ha1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(bm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = 0;
            ha1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - bm.M(6.0f)) - this.a0;
            if (ha1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ha1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ha1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ha1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                fc7 fc7Var = (fc7) this.r.f.get(i4);
                fc7Var.e2 = hd7Var.w ? ha1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - bm.M(16.0f);
                fc7Var.S1 = false;
                fc7Var.M1 = true;
                js jsVar = this.n;
                if (jsVar != null) {
                    jsVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
