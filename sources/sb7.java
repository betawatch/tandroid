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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sb7 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final c8 E;
    public final xb7 F;
    public final FrameLayout G;
    public final xb7 H;
    public final xb7 I;
    public final int J;
    public final s37 K;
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
    public final ka1 b;
    public int b0;
    public final fb7 c;
    public boolean c0;
    public final jwb d;
    public final /* synthetic */ yb7 d0;
    public final mb7 e;
    public final cv f;
    public final ob7 h;
    public final js n;
    public za7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final lb7 w;
    public final lb7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06dd  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, tyb] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sb7(yb7 yb7Var, Context context, int i) {
        super(r5);
        bb7 bb7Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        sb7 sb7Var;
        boolean z;
        xb7 xb7Var;
        xb7 xb7Var2;
        sb7 sb7Var2;
        int i2;
        jwb m;
        boolean z2;
        ?? r11;
        int i3;
        bb7 bb7Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = yb7Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new s37((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new c7(this, (byte) 11));
        byte b3 = 6;
        ka1 ka1Var = new ka1(b3, context3, this);
        this.b = ka1Var;
        ub7 ub7Var = yb7Var.G;
        boolean z4 = yb7Var.b;
        bb7 bb7Var3 = yb7Var.d;
        Drawable m2 = ((ew1) ub7Var).m();
        if (((ew1) ub7Var).f == null) {
            int i4 = vxb.a;
        }
        ka1Var.P(m2);
        ka1Var.setOccupyStatusBar(false);
        ka1Var.setOutlineProvider(new lm0(this, b3));
        ka1Var.setClipToOutline(true);
        ka1Var.setElevation(bm.M(4.0f));
        fb7 fb7Var = new fb7(context3, ub7Var);
        this.c = fb7Var;
        xyb.h(vxb.m8, ub7Var, fb7Var);
        mb7 mb7Var = new mb7(this);
        this.e = mb7Var;
        mb7Var.D = new dt1(this, b);
        cv cvVar = new cv(this, context3, ub7Var, (byte) 28);
        this.f = cvVar;
        ob7 ob7Var = new ob7(this, cvVar, ub7Var);
        this.h = ob7Var;
        cvVar.setItemAnimator(ob7Var);
        cvVar.setOnScrollListener(new br2(this, (byte) 27));
        cvVar.setOnItemClickListener(new pb7(this));
        js jsVar = new js(this, (byte) 5);
        this.n = jsVar;
        cvVar.setAdapter(jsVar);
        cvVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        ea7 ea7Var = new ea7(this, b);
        byte b4 = 9;
        ea7Var.O = new is1(this, b4);
        cvVar.setClipToPadding(false);
        cvVar.setLayoutManager(ea7Var);
        cvVar.i(new js1(b4));
        ka1Var.addView(cvVar);
        addView(ka1Var, x2f.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ka1Var.addView(fb7Var, x2f.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, ub7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new jb7(this, (byte) 1));
        rm0 c = yb7Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(g4e.k(ub7Var));
        c.r(bm.M(8.0f));
        c.T.e = true;
        c.s(bm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, x2f.c(-2.0f, -2));
        if (i == 0) {
            za7 za7Var = bb7Var3.a;
            boolean z5 = bb7Var3.s;
            if (za7Var != null) {
                boolean z6 = za7Var.j;
                float f = 48.0f;
                if (!z6 || bb7Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    bb7Var = bb7Var3;
                } else {
                    LinearLayout i5 = ms9.i(context3, 1);
                    if (z4) {
                        i3 = 2131746072;
                        bb7Var2 = bb7Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        bb7Var2 = bb7Var3;
                        obj = null;
                        c8 c8Var = new c8(0, yb7Var.G, context3, true, false);
                        c8Var.k(fi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                            public final /* synthetic */ sb7 b;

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
                                byte b5 = b2;
                                sb7 sb7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        sb7Var3.d0.d.d = null;
                                        sb7Var3.e.e(false);
                                        sb7Var3.g(false, false);
                                        sb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        mb7 mb7Var2 = sb7Var3.e;
                                        yb7 yb7Var2 = sb7Var3.d0;
                                        if (sb7Var3.a(null) != null) {
                                            if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                                fwb fwbVar = mb7Var2.W;
                                                xa7 a = sb7Var3.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                                bb7 bb7Var4 = yb7Var2.d;
                                                int i7 = mb7Var2.u;
                                                bb7Var4.e = i7;
                                                int i8 = mb7Var2.v;
                                                bb7Var4.f = i8;
                                                bb7Var4.d = vv1.b(i7, i8, a);
                                                yb7Var2.b();
                                                yb7Var2.a(true);
                                                break;
                                            } else {
                                                sb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        mb7 mb7Var3 = sb7Var3.e;
                                        yb7 yb7Var3 = sb7Var3.d0;
                                        bb7 bb7Var5 = yb7Var3.d;
                                        int i9 = yb7Var3.x;
                                        boolean z7 = yb7Var3.b;
                                        if (bb7Var5.d != null && !z7) {
                                            bb7Var5.d = null;
                                            mb7Var3.e(false);
                                            sb7Var3.g(false, true);
                                            sb7Var3.l(true);
                                            break;
                                        } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i9).n4.W1.f()) {
                                            xa7 a2 = sb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!mb7Var3.w()) {
                                                    bb7Var5.e = 0;
                                                    int min = Math.min(ij7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                    bb7Var5.f = min;
                                                    bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                    View b6 = sb7Var3.b();
                                                    if (b6 instanceof yd2) {
                                                        mb7Var3.Z((yd2) b6, bb7Var5.e, bb7Var5.f);
                                                    }
                                                    if (!z7) {
                                                        sb7Var3.s.getSwipeBack().e(sb7Var3.J);
                                                    }
                                                    sb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    bb7Var5.e = mb7Var3.u;
                                                    bb7Var5.f = mb7Var3.v;
                                                    fwb fwbVar2 = mb7Var3.W;
                                                    bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var3.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                    yb7Var3.b();
                                                    yb7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            sb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        sb7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        sb7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        sb7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        yb7 yb7Var4 = sb7Var3.d0;
                                        if (!yb7Var4.b) {
                                            rt1 rt1Var = (rt1) yb7Var4;
                                            rt1Var.a(true);
                                            gw1 gw1Var = rt1Var.I;
                                            gw1Var.F5 = null;
                                            gw1Var.D5 = null;
                                            gw1Var.x5.f(null, null, gw1Var.l6, null);
                                            gw1Var.C6();
                                            break;
                                        } else {
                                            rt1 rt1Var2 = (rt1) yb7Var4;
                                            rt1Var2.a(true);
                                            gw1 gw1Var2 = rt1Var2.I;
                                            gw1Var2.D5 = null;
                                            gw1Var2.cc(gw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        sb7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        sb7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        rt1 rt1Var3 = (rt1) sb7Var3.d0;
                                        rt1Var3.a(true);
                                        gw1 gw1Var3 = rt1Var3.I;
                                        gw1Var3.x5.d(null, gw1Var3.l6);
                                        gw1Var3.C6();
                                        break;
                                    case 10:
                                        sb7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        rt1 rt1Var4 = (rt1) sb7Var3.d0;
                                        rt1Var4.a(true);
                                        gw1 gw1Var4 = rt1Var4.I;
                                        gw1Var4.Y5 = null;
                                        ws1 ws1Var = gw1Var4.a0;
                                        if (ws1Var != null) {
                                            ws1Var.M3 = null;
                                            ws1Var.N3 = false;
                                        }
                                        bb7 bb7Var6 = gw1Var4.x5;
                                        if (bb7Var6 != null) {
                                            i6 = ((e) gw1Var4).currentAccount;
                                            xa7 xa7Var = gw1Var4.F5;
                                            bb7Var6.e(i6, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                        }
                                        gw1Var4.C6();
                                        break;
                                    case 12:
                                        bb7 bb7Var7 = sb7Var3.d0.d;
                                        if (bb7Var7.o) {
                                            boolean z8 = !bb7Var7.q;
                                            bb7Var7.q = z8;
                                            sb7Var3.H.a(z8, true);
                                            sb7Var3.I.a(bb7Var7.q, true);
                                            if (sb7Var3.r.e.size() > 0 && (message2 = ((xa7) sb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = bb7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (sb7Var3.r.f.size() > 0 && (message = ((xa7) sb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = bb7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            sb7Var3.i();
                                            sb7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        bb7 bb7Var8 = sb7Var3.d0.d;
                                        boolean z11 = bb7Var8.r;
                                        bb7Var8.r = !z11;
                                        sb7Var3.F.a(z11, true);
                                        if (sb7Var3.r.e.size() > 0 && (message4 = ((xa7) sb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = bb7Var8.r;
                                        }
                                        if (sb7Var3.r.f.size() > 0 && (message3 = ((xa7) sb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = bb7Var8.r;
                                        }
                                        sb7Var3.i();
                                        sb7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(c8Var, x2f.o(-1, 48));
                        l8 l8Var = new l8(context3, ub7Var);
                        xyb.i(l8Var, xyb.K(0.06f, vxb.y8), ub7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        i5.addView(l8Var, x2f.o(-1, 8));
                        c8 c8Var2 = new c8(0, yb7Var.G, context3, false, true);
                        i3 = 2131746072;
                        c8Var2.k(fi6.M0(2131746072, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                            public final /* synthetic */ sb7 b;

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
                                byte b5 = z7;
                                sb7 sb7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        sb7Var3.d0.d.d = null;
                                        sb7Var3.e.e(false);
                                        sb7Var3.g(false, false);
                                        sb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        mb7 mb7Var2 = sb7Var3.e;
                                        yb7 yb7Var2 = sb7Var3.d0;
                                        if (sb7Var3.a(null) != null) {
                                            if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                                fwb fwbVar = mb7Var2.W;
                                                xa7 a = sb7Var3.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                                bb7 bb7Var4 = yb7Var2.d;
                                                int i7 = mb7Var2.u;
                                                bb7Var4.e = i7;
                                                int i8 = mb7Var2.v;
                                                bb7Var4.f = i8;
                                                bb7Var4.d = vv1.b(i7, i8, a);
                                                yb7Var2.b();
                                                yb7Var2.a(true);
                                                break;
                                            } else {
                                                sb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        mb7 mb7Var3 = sb7Var3.e;
                                        yb7 yb7Var3 = sb7Var3.d0;
                                        bb7 bb7Var5 = yb7Var3.d;
                                        int i9 = yb7Var3.x;
                                        boolean z72 = yb7Var3.b;
                                        if (bb7Var5.d != null && !z72) {
                                            bb7Var5.d = null;
                                            mb7Var3.e(false);
                                            sb7Var3.g(false, true);
                                            sb7Var3.l(true);
                                            break;
                                        } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i9).n4.W1.f()) {
                                            xa7 a2 = sb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!mb7Var3.w()) {
                                                    bb7Var5.e = 0;
                                                    int min = Math.min(ij7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                    bb7Var5.f = min;
                                                    bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                    View b6 = sb7Var3.b();
                                                    if (b6 instanceof yd2) {
                                                        mb7Var3.Z((yd2) b6, bb7Var5.e, bb7Var5.f);
                                                    }
                                                    if (!z72) {
                                                        sb7Var3.s.getSwipeBack().e(sb7Var3.J);
                                                    }
                                                    sb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    bb7Var5.e = mb7Var3.u;
                                                    bb7Var5.f = mb7Var3.v;
                                                    fwb fwbVar2 = mb7Var3.W;
                                                    bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var3.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                    yb7Var3.b();
                                                    yb7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            sb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        sb7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        sb7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        sb7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        yb7 yb7Var4 = sb7Var3.d0;
                                        if (!yb7Var4.b) {
                                            rt1 rt1Var = (rt1) yb7Var4;
                                            rt1Var.a(true);
                                            gw1 gw1Var = rt1Var.I;
                                            gw1Var.F5 = null;
                                            gw1Var.D5 = null;
                                            gw1Var.x5.f(null, null, gw1Var.l6, null);
                                            gw1Var.C6();
                                            break;
                                        } else {
                                            rt1 rt1Var2 = (rt1) yb7Var4;
                                            rt1Var2.a(true);
                                            gw1 gw1Var2 = rt1Var2.I;
                                            gw1Var2.D5 = null;
                                            gw1Var2.cc(gw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        sb7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        sb7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        rt1 rt1Var3 = (rt1) sb7Var3.d0;
                                        rt1Var3.a(true);
                                        gw1 gw1Var3 = rt1Var3.I;
                                        gw1Var3.x5.d(null, gw1Var3.l6);
                                        gw1Var3.C6();
                                        break;
                                    case 10:
                                        sb7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        rt1 rt1Var4 = (rt1) sb7Var3.d0;
                                        rt1Var4.a(true);
                                        gw1 gw1Var4 = rt1Var4.I;
                                        gw1Var4.Y5 = null;
                                        ws1 ws1Var = gw1Var4.a0;
                                        if (ws1Var != null) {
                                            ws1Var.M3 = null;
                                            ws1Var.N3 = false;
                                        }
                                        bb7 bb7Var6 = gw1Var4.x5;
                                        if (bb7Var6 != null) {
                                            i6 = ((e) gw1Var4).currentAccount;
                                            xa7 xa7Var = gw1Var4.F5;
                                            bb7Var6.e(i6, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                        }
                                        gw1Var4.C6();
                                        break;
                                    case 12:
                                        bb7 bb7Var7 = sb7Var3.d0.d;
                                        if (bb7Var7.o) {
                                            boolean z8 = !bb7Var7.q;
                                            bb7Var7.q = z8;
                                            sb7Var3.H.a(z8, true);
                                            sb7Var3.I.a(bb7Var7.q, true);
                                            if (sb7Var3.r.e.size() > 0 && (message2 = ((xa7) sb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = bb7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (sb7Var3.r.f.size() > 0 && (message = ((xa7) sb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = bb7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            sb7Var3.i();
                                            sb7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        bb7 bb7Var8 = sb7Var3.d0.d;
                                        boolean z11 = bb7Var8.r;
                                        bb7Var8.r = !z11;
                                        sb7Var3.F.a(z11, true);
                                        if (sb7Var3.r.e.size() > 0 && (message4 = ((xa7) sb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = bb7Var8.r;
                                        }
                                        if (sb7Var3.r.f.size() > 0 && (message3 = ((xa7) sb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = bb7Var8.r;
                                        }
                                        sb7Var3.i();
                                        sb7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(c8Var2, x2f.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i6 = i3;
                    ?? r112 = obj;
                    lb7 lb7Var = new lb7(context, 1, true, false, yb7Var.G, (byte) 0);
                    this.w = lb7Var;
                    lb7Var.k(fi6.M0(z4 ? i6 : 2131745287, r112), R.drawable.menu_select_quote, r112);
                    lb7 lb7Var2 = new lb7(context, 1, true, false, yb7Var.G, (byte) 1);
                    context3 = context;
                    this.x = lb7Var2;
                    lb7Var2.k(fi6.M0(2131752031, r112), R.drawable.menu_quote_delete, r112);
                    int i7 = vxb.C5;
                    Drawable V = vxb.V(vxb.u0(i7, ub7Var), 6, 0);
                    tyb M = xyb.M(i7);
                    frameLayout.setBackground(V);
                    xyb.j(frameLayout, V, r112, M, ub7Var);
                    final byte b5 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                        public final /* synthetic */ sb7 b;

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
                            byte b52 = b5;
                            sb7 sb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    sb7Var3.d0.d.d = null;
                                    sb7Var3.e.e(false);
                                    sb7Var3.g(false, false);
                                    sb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    mb7 mb7Var2 = sb7Var3.e;
                                    yb7 yb7Var2 = sb7Var3.d0;
                                    if (sb7Var3.a(null) != null) {
                                        if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                            fwb fwbVar = mb7Var2.W;
                                            xa7 a = sb7Var3.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                            bb7 bb7Var4 = yb7Var2.d;
                                            int i72 = mb7Var2.u;
                                            bb7Var4.e = i72;
                                            int i8 = mb7Var2.v;
                                            bb7Var4.f = i8;
                                            bb7Var4.d = vv1.b(i72, i8, a);
                                            yb7Var2.b();
                                            yb7Var2.a(true);
                                            break;
                                        } else {
                                            sb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    mb7 mb7Var3 = sb7Var3.e;
                                    yb7 yb7Var3 = sb7Var3.d0;
                                    bb7 bb7Var5 = yb7Var3.d;
                                    int i9 = yb7Var3.x;
                                    boolean z72 = yb7Var3.b;
                                    if (bb7Var5.d != null && !z72) {
                                        bb7Var5.d = null;
                                        mb7Var3.e(false);
                                        sb7Var3.g(false, true);
                                        sb7Var3.l(true);
                                        break;
                                    } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i9).n4.W1.f()) {
                                        xa7 a2 = sb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!mb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(ij7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                View b6 = sb7Var3.b();
                                                if (b6 instanceof yd2) {
                                                    mb7Var3.Z((yd2) b6, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z72) {
                                                    sb7Var3.s.getSwipeBack().e(sb7Var3.J);
                                                }
                                                sb7Var3.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = mb7Var3.u;
                                                bb7Var5.f = mb7Var3.v;
                                                fwb fwbVar2 = mb7Var3.W;
                                                bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var3.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                yb7Var3.b();
                                                yb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        sb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    sb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    sb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    yb7 yb7Var4 = sb7Var3.d0;
                                    if (!yb7Var4.b) {
                                        rt1 rt1Var = (rt1) yb7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) yb7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    sb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) sb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) sb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    bb7 bb7Var6 = gw1Var4.x5;
                                    if (bb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        xa7 xa7Var = gw1Var4.F5;
                                        bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = sb7Var3.d0.d;
                                    if (bb7Var7.o) {
                                        boolean z8 = !bb7Var7.q;
                                        bb7Var7.q = z8;
                                        sb7Var3.H.a(z8, true);
                                        sb7Var3.I.a(bb7Var7.q, true);
                                        if (sb7Var3.r.e.size() > 0 && (message2 = ((xa7) sb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = bb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (sb7Var3.r.f.size() > 0 && (message = ((xa7) sb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = bb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        sb7Var3.i();
                                        sb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = sb7Var3.d0.d;
                                    boolean z11 = bb7Var8.r;
                                    bb7Var8.r = !z11;
                                    sb7Var3.F.a(z11, true);
                                    if (sb7Var3.r.e.size() > 0 && (message4 = ((xa7) sb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (sb7Var3.r.f.size() > 0 && (message3 = ((xa7) sb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    sb7Var3.i();
                                    sb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(lb7Var, x2f.c(48.0f, -1));
                    frameLayout.addView(lb7Var2, x2f.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, x2f.o(-1, 48));
                    bb7Var = bb7Var2;
                    r11 = r112;
                }
                if (!bb7Var.t && !z2 && !bb7Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    c8 c8Var3 = new c8(1, yb7Var.G, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(fi6.M0(2131745893, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                        public final /* synthetic */ sb7 b;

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
                            byte b52 = b6;
                            sb7 sb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    sb7Var3.d0.d.d = null;
                                    sb7Var3.e.e(false);
                                    sb7Var3.g(false, false);
                                    sb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    mb7 mb7Var2 = sb7Var3.e;
                                    yb7 yb7Var2 = sb7Var3.d0;
                                    if (sb7Var3.a(null) != null) {
                                        if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                            fwb fwbVar = mb7Var2.W;
                                            xa7 a = sb7Var3.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                            bb7 bb7Var4 = yb7Var2.d;
                                            int i72 = mb7Var2.u;
                                            bb7Var4.e = i72;
                                            int i8 = mb7Var2.v;
                                            bb7Var4.f = i8;
                                            bb7Var4.d = vv1.b(i72, i8, a);
                                            yb7Var2.b();
                                            yb7Var2.a(true);
                                            break;
                                        } else {
                                            sb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    mb7 mb7Var3 = sb7Var3.e;
                                    yb7 yb7Var3 = sb7Var3.d0;
                                    bb7 bb7Var5 = yb7Var3.d;
                                    int i9 = yb7Var3.x;
                                    boolean z72 = yb7Var3.b;
                                    if (bb7Var5.d != null && !z72) {
                                        bb7Var5.d = null;
                                        mb7Var3.e(false);
                                        sb7Var3.g(false, true);
                                        sb7Var3.l(true);
                                        break;
                                    } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i9).n4.W1.f()) {
                                        xa7 a2 = sb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!mb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(ij7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                View b62 = sb7Var3.b();
                                                if (b62 instanceof yd2) {
                                                    mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z72) {
                                                    sb7Var3.s.getSwipeBack().e(sb7Var3.J);
                                                }
                                                sb7Var3.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = mb7Var3.u;
                                                bb7Var5.f = mb7Var3.v;
                                                fwb fwbVar2 = mb7Var3.W;
                                                bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var3.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                yb7Var3.b();
                                                yb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        sb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    sb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    sb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    yb7 yb7Var4 = sb7Var3.d0;
                                    if (!yb7Var4.b) {
                                        rt1 rt1Var = (rt1) yb7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) yb7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    sb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) sb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) sb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    bb7 bb7Var6 = gw1Var4.x5;
                                    if (bb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        xa7 xa7Var = gw1Var4.F5;
                                        bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = sb7Var3.d0.d;
                                    if (bb7Var7.o) {
                                        boolean z8 = !bb7Var7.q;
                                        bb7Var7.q = z8;
                                        sb7Var3.H.a(z8, true);
                                        sb7Var3.I.a(bb7Var7.q, true);
                                        if (sb7Var3.r.e.size() > 0 && (message2 = ((xa7) sb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = bb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (sb7Var3.r.f.size() > 0 && (message = ((xa7) sb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = bb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        sb7Var3.i();
                                        sb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = sb7Var3.d0.d;
                                    boolean z11 = bb7Var8.r;
                                    bb7Var8.r = !z11;
                                    sb7Var3.F.a(z11, true);
                                    if (sb7Var3.r.e.size() > 0 && (message4 = ((xa7) sb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (sb7Var3.r.f.size() > 0 && (message3 = ((xa7) sb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    sb7Var3.i();
                                    sb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    c8 c8Var4 = new c8(1, yb7Var.G, context3, false, false);
                    this.E = c8Var4;
                    c8Var4.k(fi6.M0(2131746070, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                        public final /* synthetic */ sb7 b;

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
                            byte b52 = b7;
                            sb7 sb7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    sb7Var3.d0.d.d = null;
                                    sb7Var3.e.e(false);
                                    sb7Var3.g(false, false);
                                    sb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    mb7 mb7Var2 = sb7Var3.e;
                                    yb7 yb7Var2 = sb7Var3.d0;
                                    if (sb7Var3.a(null) != null) {
                                        if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                            fwb fwbVar = mb7Var2.W;
                                            xa7 a = sb7Var3.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                            bb7 bb7Var4 = yb7Var2.d;
                                            int i72 = mb7Var2.u;
                                            bb7Var4.e = i72;
                                            int i8 = mb7Var2.v;
                                            bb7Var4.f = i8;
                                            bb7Var4.d = vv1.b(i72, i8, a);
                                            yb7Var2.b();
                                            yb7Var2.a(true);
                                            break;
                                        } else {
                                            sb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    mb7 mb7Var3 = sb7Var3.e;
                                    yb7 yb7Var3 = sb7Var3.d0;
                                    bb7 bb7Var5 = yb7Var3.d;
                                    int i9 = yb7Var3.x;
                                    boolean z72 = yb7Var3.b;
                                    if (bb7Var5.d != null && !z72) {
                                        bb7Var5.d = null;
                                        mb7Var3.e(false);
                                        sb7Var3.g(false, true);
                                        sb7Var3.l(true);
                                        break;
                                    } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i9).n4.W1.f()) {
                                        xa7 a2 = sb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!mb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(ij7.s1(i9).n4.W1.f(), vv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                View b62 = sb7Var3.b();
                                                if (b62 instanceof yd2) {
                                                    mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z72) {
                                                    sb7Var3.s.getSwipeBack().e(sb7Var3.J);
                                                }
                                                sb7Var3.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = mb7Var3.u;
                                                bb7Var5.f = mb7Var3.v;
                                                fwb fwbVar2 = mb7Var3.W;
                                                bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var3.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                yb7Var3.b();
                                                yb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        sb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    sb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    sb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    yb7 yb7Var4 = sb7Var3.d0;
                                    if (!yb7Var4.b) {
                                        rt1 rt1Var = (rt1) yb7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) yb7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    sb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) sb7Var3.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    sb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) sb7Var3.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    bb7 bb7Var6 = gw1Var4.x5;
                                    if (bb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        xa7 xa7Var = gw1Var4.F5;
                                        bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = sb7Var3.d0.d;
                                    if (bb7Var7.o) {
                                        boolean z8 = !bb7Var7.q;
                                        bb7Var7.q = z8;
                                        sb7Var3.H.a(z8, true);
                                        sb7Var3.I.a(bb7Var7.q, true);
                                        if (sb7Var3.r.e.size() > 0 && (message2 = ((xa7) sb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = bb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (sb7Var3.r.f.size() > 0 && (message = ((xa7) sb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = bb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        sb7Var3.i();
                                        sb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = sb7Var3.d0.d;
                                    boolean z11 = bb7Var8.r;
                                    bb7Var8.r = !z11;
                                    sb7Var3.F.a(z11, true);
                                    if (sb7Var3.r.e.size() > 0 && (message4 = ((xa7) sb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (sb7Var3.r.f.size() > 0 && (message3 = ((xa7) sb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    sb7Var3.i();
                                    sb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, x2f.c(f2, -1));
                    frameLayout2.addView(c8Var3, x2f.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, x2f.o(-1, 48));
                }
                if (!z2 && !bb7Var.u) {
                    View l8Var2 = new l8(context3, ub7Var);
                    xyb.i(l8Var2, xyb.K(0.06f, vxb.y8), ub7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, x2f.o(-1, 8));
                }
                g(bb7Var.d != null, false);
                c8 c8Var5 = new c8(1, yb7Var.G, context3, false, false);
                c8Var5.k(fi6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b8 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                    public final /* synthetic */ sb7 b;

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
                        byte b52 = b8;
                        sb7 sb7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                sb7Var3.d0.d.d = null;
                                sb7Var3.e.e(false);
                                sb7Var3.g(false, false);
                                sb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                mb7 mb7Var2 = sb7Var3.e;
                                yb7 yb7Var2 = sb7Var3.d0;
                                if (sb7Var3.a(null) != null) {
                                    if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                        fwb fwbVar = mb7Var2.W;
                                        xa7 a = sb7Var3.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                        bb7 bb7Var4 = yb7Var2.d;
                                        int i72 = mb7Var2.u;
                                        bb7Var4.e = i72;
                                        int i8 = mb7Var2.v;
                                        bb7Var4.f = i8;
                                        bb7Var4.d = vv1.b(i72, i8, a);
                                        yb7Var2.b();
                                        yb7Var2.a(true);
                                        break;
                                    } else {
                                        sb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                mb7 mb7Var3 = sb7Var3.e;
                                yb7 yb7Var3 = sb7Var3.d0;
                                bb7 bb7Var5 = yb7Var3.d;
                                int i9 = yb7Var3.x;
                                boolean z72 = yb7Var3.b;
                                if (bb7Var5.d != null && !z72) {
                                    bb7Var5.d = null;
                                    mb7Var3.e(false);
                                    sb7Var3.g(false, true);
                                    sb7Var3.l(true);
                                    break;
                                } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i9).n4.W1.f()) {
                                    xa7 a2 = sb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!mb7Var3.w()) {
                                            bb7Var5.e = 0;
                                            int min = Math.min(ij7.s1(i9).n4.W1.f(), vv1.d(a2));
                                            bb7Var5.f = min;
                                            bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                            View b62 = sb7Var3.b();
                                            if (b62 instanceof yd2) {
                                                mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                            }
                                            if (!z72) {
                                                sb7Var3.s.getSwipeBack().e(sb7Var3.J);
                                            }
                                            sb7Var3.g(true, true);
                                            break;
                                        } else {
                                            bb7Var5.e = mb7Var3.u;
                                            bb7Var5.f = mb7Var3.v;
                                            fwb fwbVar2 = mb7Var3.W;
                                            bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var3.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                            yb7Var3.b();
                                            yb7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    sb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                sb7Var3.d0.c(false);
                                break;
                            case 4:
                                sb7Var3.d0.c(false);
                                break;
                            case 5:
                                sb7Var3.d0.a(true);
                                break;
                            case 6:
                                yb7 yb7Var4 = sb7Var3.d0;
                                if (!yb7Var4.b) {
                                    rt1 rt1Var = (rt1) yb7Var4;
                                    rt1Var.a(true);
                                    gw1 gw1Var = rt1Var.I;
                                    gw1Var.F5 = null;
                                    gw1Var.D5 = null;
                                    gw1Var.x5.f(null, null, gw1Var.l6, null);
                                    gw1Var.C6();
                                    break;
                                } else {
                                    rt1 rt1Var2 = (rt1) yb7Var4;
                                    rt1Var2.a(true);
                                    gw1 gw1Var2 = rt1Var2.I;
                                    gw1Var2.D5 = null;
                                    gw1Var2.cc(gw1Var2.F5);
                                    break;
                                }
                            case 7:
                                sb7Var3.d0.c(true);
                                break;
                            case 8:
                                sb7Var3.d0.a(true);
                                break;
                            case 9:
                                rt1 rt1Var3 = (rt1) sb7Var3.d0;
                                rt1Var3.a(true);
                                gw1 gw1Var3 = rt1Var3.I;
                                gw1Var3.x5.d(null, gw1Var3.l6);
                                gw1Var3.C6();
                                break;
                            case 10:
                                sb7Var3.d0.a(true);
                                break;
                            case 11:
                                rt1 rt1Var4 = (rt1) sb7Var3.d0;
                                rt1Var4.a(true);
                                gw1 gw1Var4 = rt1Var4.I;
                                gw1Var4.Y5 = null;
                                ws1 ws1Var = gw1Var4.a0;
                                if (ws1Var != null) {
                                    ws1Var.M3 = null;
                                    ws1Var.N3 = false;
                                }
                                bb7 bb7Var6 = gw1Var4.x5;
                                if (bb7Var6 != null) {
                                    i62 = ((e) gw1Var4).currentAccount;
                                    xa7 xa7Var = gw1Var4.F5;
                                    bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                }
                                gw1Var4.C6();
                                break;
                            case 12:
                                bb7 bb7Var7 = sb7Var3.d0.d;
                                if (bb7Var7.o) {
                                    boolean z8 = !bb7Var7.q;
                                    bb7Var7.q = z8;
                                    sb7Var3.H.a(z8, true);
                                    sb7Var3.I.a(bb7Var7.q, true);
                                    if (sb7Var3.r.e.size() > 0 && (message2 = ((xa7) sb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = bb7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (sb7Var3.r.f.size() > 0 && (message = ((xa7) sb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = bb7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    sb7Var3.i();
                                    sb7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                bb7 bb7Var8 = sb7Var3.d0.d;
                                boolean z11 = bb7Var8.r;
                                bb7Var8.r = !z11;
                                sb7Var3.F.a(z11, true);
                                if (sb7Var3.r.e.size() > 0 && (message4 = ((xa7) sb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = bb7Var8.r;
                                }
                                if (sb7Var3.r.f.size() > 0 && (message3 = ((xa7) sb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = bb7Var8.r;
                                }
                                sb7Var3.i();
                                sb7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, x2f.o(-1, 48));
                c8 c8Var6 = new c8(1, yb7Var.G, context, false, true);
                c8Var6.k(fi6.M0(z4 ? 2131751319 : 2131751318, r11), R.drawable.msg_delete, r11);
                int i8 = vxb.k7;
                int i9 = vxb.j7;
                c8Var6.c(i8, i9);
                c8Var6.i(0.12f, i9);
                final byte b9 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                    public final /* synthetic */ sb7 b;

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
                        byte b52 = b9;
                        sb7 sb7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                sb7Var3.d0.d.d = null;
                                sb7Var3.e.e(false);
                                sb7Var3.g(false, false);
                                sb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                mb7 mb7Var2 = sb7Var3.e;
                                yb7 yb7Var2 = sb7Var3.d0;
                                if (sb7Var3.a(null) != null) {
                                    if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                        fwb fwbVar = mb7Var2.W;
                                        xa7 a = sb7Var3.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                        bb7 bb7Var4 = yb7Var2.d;
                                        int i72 = mb7Var2.u;
                                        bb7Var4.e = i72;
                                        int i82 = mb7Var2.v;
                                        bb7Var4.f = i82;
                                        bb7Var4.d = vv1.b(i72, i82, a);
                                        yb7Var2.b();
                                        yb7Var2.a(true);
                                        break;
                                    } else {
                                        sb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                mb7 mb7Var3 = sb7Var3.e;
                                yb7 yb7Var3 = sb7Var3.d0;
                                bb7 bb7Var5 = yb7Var3.d;
                                int i92 = yb7Var3.x;
                                boolean z72 = yb7Var3.b;
                                if (bb7Var5.d != null && !z72) {
                                    bb7Var5.d = null;
                                    mb7Var3.e(false);
                                    sb7Var3.g(false, true);
                                    sb7Var3.l(true);
                                    break;
                                } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i92).n4.W1.f()) {
                                    xa7 a2 = sb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!mb7Var3.w()) {
                                            bb7Var5.e = 0;
                                            int min = Math.min(ij7.s1(i92).n4.W1.f(), vv1.d(a2));
                                            bb7Var5.f = min;
                                            bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                            View b62 = sb7Var3.b();
                                            if (b62 instanceof yd2) {
                                                mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                            }
                                            if (!z72) {
                                                sb7Var3.s.getSwipeBack().e(sb7Var3.J);
                                            }
                                            sb7Var3.g(true, true);
                                            break;
                                        } else {
                                            bb7Var5.e = mb7Var3.u;
                                            bb7Var5.f = mb7Var3.v;
                                            fwb fwbVar2 = mb7Var3.W;
                                            bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var3.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                            yb7Var3.b();
                                            yb7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    sb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                sb7Var3.d0.c(false);
                                break;
                            case 4:
                                sb7Var3.d0.c(false);
                                break;
                            case 5:
                                sb7Var3.d0.a(true);
                                break;
                            case 6:
                                yb7 yb7Var4 = sb7Var3.d0;
                                if (!yb7Var4.b) {
                                    rt1 rt1Var = (rt1) yb7Var4;
                                    rt1Var.a(true);
                                    gw1 gw1Var = rt1Var.I;
                                    gw1Var.F5 = null;
                                    gw1Var.D5 = null;
                                    gw1Var.x5.f(null, null, gw1Var.l6, null);
                                    gw1Var.C6();
                                    break;
                                } else {
                                    rt1 rt1Var2 = (rt1) yb7Var4;
                                    rt1Var2.a(true);
                                    gw1 gw1Var2 = rt1Var2.I;
                                    gw1Var2.D5 = null;
                                    gw1Var2.cc(gw1Var2.F5);
                                    break;
                                }
                            case 7:
                                sb7Var3.d0.c(true);
                                break;
                            case 8:
                                sb7Var3.d0.a(true);
                                break;
                            case 9:
                                rt1 rt1Var3 = (rt1) sb7Var3.d0;
                                rt1Var3.a(true);
                                gw1 gw1Var3 = rt1Var3.I;
                                gw1Var3.x5.d(null, gw1Var3.l6);
                                gw1Var3.C6();
                                break;
                            case 10:
                                sb7Var3.d0.a(true);
                                break;
                            case 11:
                                rt1 rt1Var4 = (rt1) sb7Var3.d0;
                                rt1Var4.a(true);
                                gw1 gw1Var4 = rt1Var4.I;
                                gw1Var4.Y5 = null;
                                ws1 ws1Var = gw1Var4.a0;
                                if (ws1Var != null) {
                                    ws1Var.M3 = null;
                                    ws1Var.N3 = false;
                                }
                                bb7 bb7Var6 = gw1Var4.x5;
                                if (bb7Var6 != null) {
                                    i62 = ((e) gw1Var4).currentAccount;
                                    xa7 xa7Var = gw1Var4.F5;
                                    bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                }
                                gw1Var4.C6();
                                break;
                            case 12:
                                bb7 bb7Var7 = sb7Var3.d0.d;
                                if (bb7Var7.o) {
                                    boolean z8 = !bb7Var7.q;
                                    bb7Var7.q = z8;
                                    sb7Var3.H.a(z8, true);
                                    sb7Var3.I.a(bb7Var7.q, true);
                                    if (sb7Var3.r.e.size() > 0 && (message2 = ((xa7) sb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = bb7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (sb7Var3.r.f.size() > 0 && (message = ((xa7) sb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = bb7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    sb7Var3.i();
                                    sb7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                bb7 bb7Var8 = sb7Var3.d0.d;
                                boolean z11 = bb7Var8.r;
                                bb7Var8.r = !z11;
                                sb7Var3.F.a(z11, true);
                                if (sb7Var3.r.e.size() > 0 && (message4 = ((xa7) sb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = bb7Var8.r;
                                }
                                if (sb7Var3.r.f.size() > 0 && (message3 = ((xa7) sb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = bb7Var8.r;
                                }
                                sb7Var3.i();
                                sb7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, x2f.o(-1, 48));
                context2 = context;
                sb7Var2 = this;
                viewOutlineProvider = r11;
                i2 = sb7Var2.a;
                if (i2 == 1) {
                    sb7Var2.r = bb7Var.b;
                } else if (i2 == 0) {
                    sb7Var2.r = bb7Var.a;
                } else if (i2 == 2) {
                    sb7Var2.r = bb7Var.c;
                }
                m = sb7Var2.e.m(context2);
                sb7Var2.d = m;
                m.setElevation(bm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                sb7Var2.addView(m, x2f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                sb7Var2.e.Q(sb7Var2.f);
            }
        }
        bb7Var = bb7Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || bb7Var.b == null) {
            final sb7 sb7Var3 = this;
            sb7Var = sb7Var3;
            if (i == 2) {
                sb7Var = sb7Var3;
                if (bb7Var.c != null) {
                    xb7 xb7Var3 = new xb7(context, R.raw.position_below, fi6.M0(2131748645, null), R.raw.position_above, fi6.M0(2131748641, null), yb7Var.G);
                    sb7Var3.F = xb7Var3;
                    xb7Var3.a(!bb7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(xb7Var3, x2f.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    sb7Var3.G = frameLayout3;
                    int i10 = vxb.C5;
                    tv9 V2 = vxb.V(vxb.u0(i10, ub7Var), 0, 0);
                    tyb M2 = xyb.M(i10);
                    frameLayout3.setBackground(V2);
                    xyb.j(frameLayout3, V2, null, M2, ub7Var);
                    xb7 xb7Var4 = new xb7(context, R.raw.media_shrink, fi6.M0(2131748617, null), R.raw.media_enlarge, fi6.M0(2131748616, null), yb7Var.G);
                    sb7Var3.H = xb7Var4;
                    xb7Var4.setBackground(null);
                    xb7Var4.setVisibility(bb7Var.p ? 4 : 0);
                    frameLayout3.addView(xb7Var4, x2f.o(-1, 48));
                    xb7 xb7Var5 = new xb7(context, R.raw.media_shrink, fi6.M0(2131748603, null), R.raw.media_enlarge, fi6.M0(2131748602, null), yb7Var.G);
                    sb7Var3.I = xb7Var5;
                    xb7Var5.setBackground(null);
                    xb7Var5.setVisibility(!bb7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(bb7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(xb7Var5, x2f.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, x2f.o(-1, 48));
                    frameLayout3.setVisibility((!bb7Var.n || bb7Var.o) ? 0 : 8);
                    xb7Var4.a(bb7Var.q, false);
                    xb7Var5.a(bb7Var.q, false);
                    View l8Var3 = new l8(context, ub7Var);
                    xyb.i(l8Var3, xyb.K(0.06f, vxb.y8), ub7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, x2f.o(-1, 8));
                    c8 c8Var7 = new c8(1, yb7Var.G, context, false, false);
                    c8Var7.k(fi6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b10 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(sb7Var3) { // from class: gb7
                        public final /* synthetic */ sb7 b;

                        {
                            this.b = sb7Var3;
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
                            byte b52 = b10;
                            sb7 sb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    sb7Var32.d0.d.d = null;
                                    sb7Var32.e.e(false);
                                    sb7Var32.g(false, false);
                                    sb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    mb7 mb7Var2 = sb7Var32.e;
                                    yb7 yb7Var2 = sb7Var32.d0;
                                    if (sb7Var32.a(null) != null) {
                                        if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                            fwb fwbVar = mb7Var2.W;
                                            xa7 a = sb7Var32.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                            bb7 bb7Var4 = yb7Var2.d;
                                            int i72 = mb7Var2.u;
                                            bb7Var4.e = i72;
                                            int i82 = mb7Var2.v;
                                            bb7Var4.f = i82;
                                            bb7Var4.d = vv1.b(i72, i82, a);
                                            yb7Var2.b();
                                            yb7Var2.a(true);
                                            break;
                                        } else {
                                            sb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    mb7 mb7Var3 = sb7Var32.e;
                                    yb7 yb7Var3 = sb7Var32.d0;
                                    bb7 bb7Var5 = yb7Var3.d;
                                    int i92 = yb7Var3.x;
                                    boolean z72 = yb7Var3.b;
                                    if (bb7Var5.d != null && !z72) {
                                        bb7Var5.d = null;
                                        mb7Var3.e(false);
                                        sb7Var32.g(false, true);
                                        sb7Var32.l(true);
                                        break;
                                    } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i92).n4.W1.f()) {
                                        xa7 a2 = sb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!mb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(ij7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                View b62 = sb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z72) {
                                                    sb7Var32.s.getSwipeBack().e(sb7Var32.J);
                                                }
                                                sb7Var32.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = mb7Var3.u;
                                                bb7Var5.f = mb7Var3.v;
                                                fwb fwbVar2 = mb7Var3.W;
                                                bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var32.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                yb7Var3.b();
                                                yb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        sb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    sb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    sb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    yb7 yb7Var4 = sb7Var32.d0;
                                    if (!yb7Var4.b) {
                                        rt1 rt1Var = (rt1) yb7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) yb7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    sb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) sb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) sb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    bb7 bb7Var6 = gw1Var4.x5;
                                    if (bb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        xa7 xa7Var = gw1Var4.F5;
                                        bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = sb7Var32.d0.d;
                                    if (bb7Var7.o) {
                                        boolean z8 = !bb7Var7.q;
                                        bb7Var7.q = z8;
                                        sb7Var32.H.a(z8, true);
                                        sb7Var32.I.a(bb7Var7.q, true);
                                        if (sb7Var32.r.e.size() > 0 && (message2 = ((xa7) sb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = bb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (sb7Var32.r.f.size() > 0 && (message = ((xa7) sb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = bb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        sb7Var32.i();
                                        sb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = sb7Var32.d0.d;
                                    boolean z11 = bb7Var8.r;
                                    bb7Var8.r = !z11;
                                    sb7Var32.F.a(z11, true);
                                    if (sb7Var32.r.e.size() > 0 && (message4 = ((xa7) sb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (sb7Var32.r.f.size() > 0 && (message3 = ((xa7) sb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    sb7Var32.i();
                                    sb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, x2f.o(-1, 48));
                    c8 c8Var8 = new c8(1, yb7Var.G, context, false, true);
                    context2 = context;
                    c8Var8.k(fi6.M0(2131751320, null), R.drawable.msg_delete, null);
                    int i11 = vxb.k7;
                    int i12 = vxb.j7;
                    c8Var8.c(i11, i12);
                    final byte b11 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(sb7Var3) { // from class: gb7
                        public final /* synthetic */ sb7 b;

                        {
                            this.b = sb7Var3;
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
                            byte b52 = b11;
                            sb7 sb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    sb7Var32.d0.d.d = null;
                                    sb7Var32.e.e(false);
                                    sb7Var32.g(false, false);
                                    sb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    mb7 mb7Var2 = sb7Var32.e;
                                    yb7 yb7Var2 = sb7Var32.d0;
                                    if (sb7Var32.a(null) != null) {
                                        if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                            fwb fwbVar = mb7Var2.W;
                                            xa7 a = sb7Var32.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                            bb7 bb7Var4 = yb7Var2.d;
                                            int i72 = mb7Var2.u;
                                            bb7Var4.e = i72;
                                            int i82 = mb7Var2.v;
                                            bb7Var4.f = i82;
                                            bb7Var4.d = vv1.b(i72, i82, a);
                                            yb7Var2.b();
                                            yb7Var2.a(true);
                                            break;
                                        } else {
                                            sb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    mb7 mb7Var3 = sb7Var32.e;
                                    yb7 yb7Var3 = sb7Var32.d0;
                                    bb7 bb7Var5 = yb7Var3.d;
                                    int i92 = yb7Var3.x;
                                    boolean z72 = yb7Var3.b;
                                    if (bb7Var5.d != null && !z72) {
                                        bb7Var5.d = null;
                                        mb7Var3.e(false);
                                        sb7Var32.g(false, true);
                                        sb7Var32.l(true);
                                        break;
                                    } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i92).n4.W1.f()) {
                                        xa7 a2 = sb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!mb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(ij7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                View b62 = sb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z72) {
                                                    sb7Var32.s.getSwipeBack().e(sb7Var32.J);
                                                }
                                                sb7Var32.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = mb7Var3.u;
                                                bb7Var5.f = mb7Var3.v;
                                                fwb fwbVar2 = mb7Var3.W;
                                                bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var32.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                yb7Var3.b();
                                                yb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        sb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    sb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    sb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    yb7 yb7Var4 = sb7Var32.d0;
                                    if (!yb7Var4.b) {
                                        rt1 rt1Var = (rt1) yb7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) yb7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    sb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) sb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) sb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    bb7 bb7Var6 = gw1Var4.x5;
                                    if (bb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        xa7 xa7Var = gw1Var4.F5;
                                        bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = sb7Var32.d0.d;
                                    if (bb7Var7.o) {
                                        boolean z8 = !bb7Var7.q;
                                        bb7Var7.q = z8;
                                        sb7Var32.H.a(z8, true);
                                        sb7Var32.I.a(bb7Var7.q, true);
                                        if (sb7Var32.r.e.size() > 0 && (message2 = ((xa7) sb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = bb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (sb7Var32.r.f.size() > 0 && (message = ((xa7) sb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = bb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        sb7Var32.i();
                                        sb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = sb7Var32.d0.d;
                                    boolean z11 = bb7Var8.r;
                                    bb7Var8.r = !z11;
                                    sb7Var32.F.a(z11, true);
                                    if (sb7Var32.r.e.size() > 0 && (message4 = ((xa7) sb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (sb7Var32.r.f.size() > 0 && (message3 = ((xa7) sb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    sb7Var32.i();
                                    sb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i12);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, x2f.o(-1, 48));
                    final byte b12 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(sb7Var3) { // from class: gb7
                        public final /* synthetic */ sb7 b;

                        {
                            this.b = sb7Var3;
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
                            byte b52 = b12;
                            sb7 sb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    sb7Var32.d0.d.d = null;
                                    sb7Var32.e.e(false);
                                    sb7Var32.g(false, false);
                                    sb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    mb7 mb7Var2 = sb7Var32.e;
                                    yb7 yb7Var2 = sb7Var32.d0;
                                    if (sb7Var32.a(null) != null) {
                                        if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                            fwb fwbVar = mb7Var2.W;
                                            xa7 a = sb7Var32.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                            bb7 bb7Var4 = yb7Var2.d;
                                            int i72 = mb7Var2.u;
                                            bb7Var4.e = i72;
                                            int i82 = mb7Var2.v;
                                            bb7Var4.f = i82;
                                            bb7Var4.d = vv1.b(i72, i82, a);
                                            yb7Var2.b();
                                            yb7Var2.a(true);
                                            break;
                                        } else {
                                            sb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    mb7 mb7Var3 = sb7Var32.e;
                                    yb7 yb7Var3 = sb7Var32.d0;
                                    bb7 bb7Var5 = yb7Var3.d;
                                    int i92 = yb7Var3.x;
                                    boolean z72 = yb7Var3.b;
                                    if (bb7Var5.d != null && !z72) {
                                        bb7Var5.d = null;
                                        mb7Var3.e(false);
                                        sb7Var32.g(false, true);
                                        sb7Var32.l(true);
                                        break;
                                    } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i92).n4.W1.f()) {
                                        xa7 a2 = sb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!mb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(ij7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                View b62 = sb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z72) {
                                                    sb7Var32.s.getSwipeBack().e(sb7Var32.J);
                                                }
                                                sb7Var32.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = mb7Var3.u;
                                                bb7Var5.f = mb7Var3.v;
                                                fwb fwbVar2 = mb7Var3.W;
                                                bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var32.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                yb7Var3.b();
                                                yb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        sb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    sb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    sb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    yb7 yb7Var4 = sb7Var32.d0;
                                    if (!yb7Var4.b) {
                                        rt1 rt1Var = (rt1) yb7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) yb7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    sb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) sb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) sb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    bb7 bb7Var6 = gw1Var4.x5;
                                    if (bb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        xa7 xa7Var = gw1Var4.F5;
                                        bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = sb7Var32.d0.d;
                                    if (bb7Var7.o) {
                                        boolean z8 = !bb7Var7.q;
                                        bb7Var7.q = z8;
                                        sb7Var32.H.a(z8, true);
                                        sb7Var32.I.a(bb7Var7.q, true);
                                        if (sb7Var32.r.e.size() > 0 && (message2 = ((xa7) sb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = bb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (sb7Var32.r.f.size() > 0 && (message = ((xa7) sb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = bb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        sb7Var32.i();
                                        sb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = sb7Var32.d0.d;
                                    boolean z11 = bb7Var8.r;
                                    bb7Var8.r = !z11;
                                    sb7Var32.F.a(z11, true);
                                    if (sb7Var32.r.e.size() > 0 && (message4 = ((xa7) sb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (sb7Var32.r.f.size() > 0 && (message3 = ((xa7) sb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    sb7Var32.i();
                                    sb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b13 = 13;
                    xb7Var3.setOnClickListener(new View.OnClickListener(sb7Var3) { // from class: gb7
                        public final /* synthetic */ sb7 b;

                        {
                            this.b = sb7Var3;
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
                            byte b52 = b13;
                            sb7 sb7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    sb7Var32.d0.d.d = null;
                                    sb7Var32.e.e(false);
                                    sb7Var32.g(false, false);
                                    sb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    mb7 mb7Var2 = sb7Var32.e;
                                    yb7 yb7Var2 = sb7Var32.d0;
                                    if (sb7Var32.a(null) != null) {
                                        if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                            fwb fwbVar = mb7Var2.W;
                                            xa7 a = sb7Var32.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                            bb7 bb7Var4 = yb7Var2.d;
                                            int i72 = mb7Var2.u;
                                            bb7Var4.e = i72;
                                            int i82 = mb7Var2.v;
                                            bb7Var4.f = i82;
                                            bb7Var4.d = vv1.b(i72, i82, a);
                                            yb7Var2.b();
                                            yb7Var2.a(true);
                                            break;
                                        } else {
                                            sb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    mb7 mb7Var3 = sb7Var32.e;
                                    yb7 yb7Var3 = sb7Var32.d0;
                                    bb7 bb7Var5 = yb7Var3.d;
                                    int i92 = yb7Var3.x;
                                    boolean z72 = yb7Var3.b;
                                    if (bb7Var5.d != null && !z72) {
                                        bb7Var5.d = null;
                                        mb7Var3.e(false);
                                        sb7Var32.g(false, true);
                                        sb7Var32.l(true);
                                        break;
                                    } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i92).n4.W1.f()) {
                                        xa7 a2 = sb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!mb7Var3.w()) {
                                                bb7Var5.e = 0;
                                                int min = Math.min(ij7.s1(i92).n4.W1.f(), vv1.d(a2));
                                                bb7Var5.f = min;
                                                bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                                View b62 = sb7Var32.b();
                                                if (b62 instanceof yd2) {
                                                    mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                                }
                                                if (!z72) {
                                                    sb7Var32.s.getSwipeBack().e(sb7Var32.J);
                                                }
                                                sb7Var32.g(true, true);
                                                break;
                                            } else {
                                                bb7Var5.e = mb7Var3.u;
                                                bb7Var5.f = mb7Var3.v;
                                                fwb fwbVar2 = mb7Var3.W;
                                                bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var32.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                                yb7Var3.b();
                                                yb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        sb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    sb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    sb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    yb7 yb7Var4 = sb7Var32.d0;
                                    if (!yb7Var4.b) {
                                        rt1 rt1Var = (rt1) yb7Var4;
                                        rt1Var.a(true);
                                        gw1 gw1Var = rt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.C6();
                                        break;
                                    } else {
                                        rt1 rt1Var2 = (rt1) yb7Var4;
                                        rt1Var2.a(true);
                                        gw1 gw1Var2 = rt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.cc(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    sb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    rt1 rt1Var3 = (rt1) sb7Var32.d0;
                                    rt1Var3.a(true);
                                    gw1 gw1Var3 = rt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.C6();
                                    break;
                                case 10:
                                    sb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    rt1 rt1Var4 = (rt1) sb7Var32.d0;
                                    rt1Var4.a(true);
                                    gw1 gw1Var4 = rt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ws1 ws1Var = gw1Var4.a0;
                                    if (ws1Var != null) {
                                        ws1Var.M3 = null;
                                        ws1Var.N3 = false;
                                    }
                                    bb7 bb7Var6 = gw1Var4.x5;
                                    if (bb7Var6 != null) {
                                        i62 = ((e) gw1Var4).currentAccount;
                                        xa7 xa7Var = gw1Var4.F5;
                                        bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.C6();
                                    break;
                                case 12:
                                    bb7 bb7Var7 = sb7Var32.d0.d;
                                    if (bb7Var7.o) {
                                        boolean z8 = !bb7Var7.q;
                                        bb7Var7.q = z8;
                                        sb7Var32.H.a(z8, true);
                                        sb7Var32.I.a(bb7Var7.q, true);
                                        if (sb7Var32.r.e.size() > 0 && (message2 = ((xa7) sb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = bb7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (sb7Var32.r.f.size() > 0 && (message = ((xa7) sb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = bb7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        sb7Var32.i();
                                        sb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    bb7 bb7Var8 = sb7Var32.d0.d;
                                    boolean z11 = bb7Var8.r;
                                    bb7Var8.r = !z11;
                                    sb7Var32.F.a(z11, true);
                                    if (sb7Var32.r.e.size() > 0 && (message4 = ((xa7) sb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = bb7Var8.r;
                                    }
                                    if (sb7Var32.r.f.size() > 0 && (message3 = ((xa7) sb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = bb7Var8.r;
                                    }
                                    sb7Var32.i();
                                    sb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    sb7Var2 = sb7Var3;
                    i2 = sb7Var2.a;
                    if (i2 == 1) {
                    }
                    m = sb7Var2.e.m(context2);
                    sb7Var2.d = m;
                    m.setElevation(bm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    sb7Var2.addView(m, x2f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                    sb7Var2.e.Q(sb7Var2.f);
                }
            }
        } else {
            if (!wkc.h(yb7Var.x).p()) {
                for (int i13 = 0; i13 < bb7Var.b.e.size(); i13++) {
                    if (((xa7) bb7Var.b.e.get(i13)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            xb7 xb7Var6 = new xb7(context, R.raw.name_hide, fi6.M0(bb7Var.j ? 2131744966 : 2131744965, null), R.raw.name_show, fi6.M0(bb7Var.j ? 2131749030 : 2131749029, null), yb7Var.G);
            this.s.a(xb7Var6, x2f.o(-1, 48));
            if (bb7Var.g) {
                xb7Var = xb7Var6;
                xb7 xb7Var7 = new xb7(context, R.raw.caption_hide, fi6.M0(2131744978, null), R.raw.caption_show, fi6.M0(2131749042, null), yb7Var.G);
                xb7Var7.a(bb7Var.l, false);
                this.s.a(xb7Var7, x2f.o(-1, 48));
                xb7Var2 = xb7Var7;
            } else {
                xb7Var = xb7Var6;
                xb7Var2 = null;
            }
            c8 c8Var9 = new c8(0, yb7Var.G, context, true, false);
            final byte b14 = 7;
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                public final /* synthetic */ sb7 b;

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
                    byte b52 = b14;
                    sb7 sb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            sb7Var32.d0.d.d = null;
                            sb7Var32.e.e(false);
                            sb7Var32.g(false, false);
                            sb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            mb7 mb7Var2 = sb7Var32.e;
                            yb7 yb7Var2 = sb7Var32.d0;
                            if (sb7Var32.a(null) != null) {
                                if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                    fwb fwbVar = mb7Var2.W;
                                    xa7 a = sb7Var32.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                    bb7 bb7Var4 = yb7Var2.d;
                                    int i72 = mb7Var2.u;
                                    bb7Var4.e = i72;
                                    int i82 = mb7Var2.v;
                                    bb7Var4.f = i82;
                                    bb7Var4.d = vv1.b(i72, i82, a);
                                    yb7Var2.b();
                                    yb7Var2.a(true);
                                    break;
                                } else {
                                    sb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            mb7 mb7Var3 = sb7Var32.e;
                            yb7 yb7Var3 = sb7Var32.d0;
                            bb7 bb7Var5 = yb7Var3.d;
                            int i92 = yb7Var3.x;
                            boolean z72 = yb7Var3.b;
                            if (bb7Var5.d != null && !z72) {
                                bb7Var5.d = null;
                                mb7Var3.e(false);
                                sb7Var32.g(false, true);
                                sb7Var32.l(true);
                                break;
                            } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i92).n4.W1.f()) {
                                xa7 a2 = sb7Var32.a(null);
                                if (a2 != null) {
                                    if (!mb7Var3.w()) {
                                        bb7Var5.e = 0;
                                        int min = Math.min(ij7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        bb7Var5.f = min;
                                        bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                        View b62 = sb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                        }
                                        if (!z72) {
                                            sb7Var32.s.getSwipeBack().e(sb7Var32.J);
                                        }
                                        sb7Var32.g(true, true);
                                        break;
                                    } else {
                                        bb7Var5.e = mb7Var3.u;
                                        bb7Var5.f = mb7Var3.v;
                                        fwb fwbVar2 = mb7Var3.W;
                                        bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var32.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                        yb7Var3.b();
                                        yb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                sb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            sb7Var32.d0.c(false);
                            break;
                        case 4:
                            sb7Var32.d0.c(false);
                            break;
                        case 5:
                            sb7Var32.d0.a(true);
                            break;
                        case 6:
                            yb7 yb7Var4 = sb7Var32.d0;
                            if (!yb7Var4.b) {
                                rt1 rt1Var = (rt1) yb7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) yb7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            sb7Var32.d0.c(true);
                            break;
                        case 8:
                            sb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) sb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            sb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) sb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            bb7 bb7Var6 = gw1Var4.x5;
                            if (bb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                xa7 xa7Var = gw1Var4.F5;
                                bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            bb7 bb7Var7 = sb7Var32.d0.d;
                            if (bb7Var7.o) {
                                boolean z8 = !bb7Var7.q;
                                bb7Var7.q = z8;
                                sb7Var32.H.a(z8, true);
                                sb7Var32.I.a(bb7Var7.q, true);
                                if (sb7Var32.r.e.size() > 0 && (message2 = ((xa7) sb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = bb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (sb7Var32.r.f.size() > 0 && (message = ((xa7) sb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = bb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                sb7Var32.i();
                                sb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            bb7 bb7Var8 = sb7Var32.d0.d;
                            boolean z11 = bb7Var8.r;
                            bb7Var8.r = !z11;
                            sb7Var32.F.a(z11, true);
                            if (sb7Var32.r.e.size() > 0 && (message4 = ((xa7) sb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = bb7Var8.r;
                            }
                            if (sb7Var32.r.f.size() > 0 && (message3 = ((xa7) sb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = bb7Var8.r;
                            }
                            sb7Var32.i();
                            sb7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var9.k(fi6.M0(2131752507, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, x2f.o(-1, 48));
            l8 l8Var4 = new l8(context, ub7Var);
            xyb.i(l8Var4, xyb.K(0.06f, vxb.y8), ub7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b15 = 8;
            this.s.a(l8Var4, x2f.o(-1, 8));
            c8 c8Var10 = new c8(1, yb7Var.G, context, false, false);
            c8Var10.k(fi6.M0(2131754203, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                public final /* synthetic */ sb7 b;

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
                    byte b52 = b15;
                    sb7 sb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            sb7Var32.d0.d.d = null;
                            sb7Var32.e.e(false);
                            sb7Var32.g(false, false);
                            sb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            mb7 mb7Var2 = sb7Var32.e;
                            yb7 yb7Var2 = sb7Var32.d0;
                            if (sb7Var32.a(null) != null) {
                                if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                    fwb fwbVar = mb7Var2.W;
                                    xa7 a = sb7Var32.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                    bb7 bb7Var4 = yb7Var2.d;
                                    int i72 = mb7Var2.u;
                                    bb7Var4.e = i72;
                                    int i82 = mb7Var2.v;
                                    bb7Var4.f = i82;
                                    bb7Var4.d = vv1.b(i72, i82, a);
                                    yb7Var2.b();
                                    yb7Var2.a(true);
                                    break;
                                } else {
                                    sb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            mb7 mb7Var3 = sb7Var32.e;
                            yb7 yb7Var3 = sb7Var32.d0;
                            bb7 bb7Var5 = yb7Var3.d;
                            int i92 = yb7Var3.x;
                            boolean z72 = yb7Var3.b;
                            if (bb7Var5.d != null && !z72) {
                                bb7Var5.d = null;
                                mb7Var3.e(false);
                                sb7Var32.g(false, true);
                                sb7Var32.l(true);
                                break;
                            } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i92).n4.W1.f()) {
                                xa7 a2 = sb7Var32.a(null);
                                if (a2 != null) {
                                    if (!mb7Var3.w()) {
                                        bb7Var5.e = 0;
                                        int min = Math.min(ij7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        bb7Var5.f = min;
                                        bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                        View b62 = sb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                        }
                                        if (!z72) {
                                            sb7Var32.s.getSwipeBack().e(sb7Var32.J);
                                        }
                                        sb7Var32.g(true, true);
                                        break;
                                    } else {
                                        bb7Var5.e = mb7Var3.u;
                                        bb7Var5.f = mb7Var3.v;
                                        fwb fwbVar2 = mb7Var3.W;
                                        bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var32.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                        yb7Var3.b();
                                        yb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                sb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            sb7Var32.d0.c(false);
                            break;
                        case 4:
                            sb7Var32.d0.c(false);
                            break;
                        case 5:
                            sb7Var32.d0.a(true);
                            break;
                        case 6:
                            yb7 yb7Var4 = sb7Var32.d0;
                            if (!yb7Var4.b) {
                                rt1 rt1Var = (rt1) yb7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) yb7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            sb7Var32.d0.c(true);
                            break;
                        case 8:
                            sb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) sb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            sb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) sb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            bb7 bb7Var6 = gw1Var4.x5;
                            if (bb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                xa7 xa7Var = gw1Var4.F5;
                                bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            bb7 bb7Var7 = sb7Var32.d0.d;
                            if (bb7Var7.o) {
                                boolean z8 = !bb7Var7.q;
                                bb7Var7.q = z8;
                                sb7Var32.H.a(z8, true);
                                sb7Var32.I.a(bb7Var7.q, true);
                                if (sb7Var32.r.e.size() > 0 && (message2 = ((xa7) sb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = bb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (sb7Var32.r.f.size() > 0 && (message = ((xa7) sb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = bb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                sb7Var32.i();
                                sb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            bb7 bb7Var8 = sb7Var32.d0.d;
                            boolean z11 = bb7Var8.r;
                            bb7Var8.r = !z11;
                            sb7Var32.F.a(z11, true);
                            if (sb7Var32.r.e.size() > 0 && (message4 = ((xa7) sb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = bb7Var8.r;
                            }
                            if (sb7Var32.r.f.size() > 0 && (message3 = ((xa7) sb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = bb7Var8.r;
                            }
                            sb7Var32.i();
                            sb7Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, x2f.o(-1, 48));
            c8 c8Var11 = new c8(1, yb7Var.G, context, false, true);
            c8Var11.k(fi6.M0(2131751321, null), R.drawable.msg_delete, null);
            int i14 = vxb.k7;
            int i15 = vxb.j7;
            c8Var11.c(i14, i15);
            final byte b16 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: gb7
                public final /* synthetic */ sb7 b;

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
                    byte b52 = b16;
                    sb7 sb7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            sb7Var32.d0.d.d = null;
                            sb7Var32.e.e(false);
                            sb7Var32.g(false, false);
                            sb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            mb7 mb7Var2 = sb7Var32.e;
                            yb7 yb7Var2 = sb7Var32.d0;
                            if (sb7Var32.a(null) != null) {
                                if (mb7Var2.v - mb7Var2.u <= ij7.s1(yb7Var2.x).n4.W1.f()) {
                                    fwb fwbVar = mb7Var2.W;
                                    xa7 a = sb7Var32.a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                                    bb7 bb7Var4 = yb7Var2.d;
                                    int i72 = mb7Var2.u;
                                    bb7Var4.e = i72;
                                    int i82 = mb7Var2.v;
                                    bb7Var4.f = i82;
                                    bb7Var4.d = vv1.b(i72, i82, a);
                                    yb7Var2.b();
                                    yb7Var2.a(true);
                                    break;
                                } else {
                                    sb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            mb7 mb7Var3 = sb7Var32.e;
                            yb7 yb7Var3 = sb7Var32.d0;
                            bb7 bb7Var5 = yb7Var3.d;
                            int i92 = yb7Var3.x;
                            boolean z72 = yb7Var3.b;
                            if (bb7Var5.d != null && !z72) {
                                bb7Var5.d = null;
                                mb7Var3.e(false);
                                sb7Var32.g(false, true);
                                sb7Var32.l(true);
                                break;
                            } else if (mb7Var3.v - mb7Var3.u <= ij7.s1(i92).n4.W1.f()) {
                                xa7 a2 = sb7Var32.a(null);
                                if (a2 != null) {
                                    if (!mb7Var3.w()) {
                                        bb7Var5.e = 0;
                                        int min = Math.min(ij7.s1(i92).n4.W1.f(), vv1.d(a2));
                                        bb7Var5.f = min;
                                        bb7Var5.d = vv1.b(bb7Var5.e, min, a2);
                                        View b62 = sb7Var32.b();
                                        if (b62 instanceof yd2) {
                                            mb7Var3.Z((yd2) b62, bb7Var5.e, bb7Var5.f);
                                        }
                                        if (!z72) {
                                            sb7Var32.s.getSwipeBack().e(sb7Var32.J);
                                        }
                                        sb7Var32.g(true, true);
                                        break;
                                    } else {
                                        bb7Var5.e = mb7Var3.u;
                                        bb7Var5.f = mb7Var3.v;
                                        fwb fwbVar2 = mb7Var3.W;
                                        bb7Var5.d = vv1.b(bb7Var5.e, bb7Var5.f, sb7Var32.a(fwbVar2 != null ? ((yd2) fwbVar2).getMessageObject() : null));
                                        yb7Var3.b();
                                        yb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                sb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            sb7Var32.d0.c(false);
                            break;
                        case 4:
                            sb7Var32.d0.c(false);
                            break;
                        case 5:
                            sb7Var32.d0.a(true);
                            break;
                        case 6:
                            yb7 yb7Var4 = sb7Var32.d0;
                            if (!yb7Var4.b) {
                                rt1 rt1Var = (rt1) yb7Var4;
                                rt1Var.a(true);
                                gw1 gw1Var = rt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.C6();
                                break;
                            } else {
                                rt1 rt1Var2 = (rt1) yb7Var4;
                                rt1Var2.a(true);
                                gw1 gw1Var2 = rt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.cc(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            sb7Var32.d0.c(true);
                            break;
                        case 8:
                            sb7Var32.d0.a(true);
                            break;
                        case 9:
                            rt1 rt1Var3 = (rt1) sb7Var32.d0;
                            rt1Var3.a(true);
                            gw1 gw1Var3 = rt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.C6();
                            break;
                        case 10:
                            sb7Var32.d0.a(true);
                            break;
                        case 11:
                            rt1 rt1Var4 = (rt1) sb7Var32.d0;
                            rt1Var4.a(true);
                            gw1 gw1Var4 = rt1Var4.I;
                            gw1Var4.Y5 = null;
                            ws1 ws1Var = gw1Var4.a0;
                            if (ws1Var != null) {
                                ws1Var.M3 = null;
                                ws1Var.N3 = false;
                            }
                            bb7 bb7Var6 = gw1Var4.x5;
                            if (bb7Var6 != null) {
                                i62 = ((e) gw1Var4).currentAccount;
                                xa7 xa7Var = gw1Var4.F5;
                                bb7Var6.e(i62, null, null, xa7Var == gw1Var4.m4 ? null : xa7Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.C6();
                            break;
                        case 12:
                            bb7 bb7Var7 = sb7Var32.d0.d;
                            if (bb7Var7.o) {
                                boolean z8 = !bb7Var7.q;
                                bb7Var7.q = z8;
                                sb7Var32.H.a(z8, true);
                                sb7Var32.I.a(bb7Var7.q, true);
                                if (sb7Var32.r.e.size() > 0 && (message2 = ((xa7) sb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = bb7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (sb7Var32.r.f.size() > 0 && (message = ((xa7) sb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = bb7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                sb7Var32.i();
                                sb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            bb7 bb7Var8 = sb7Var32.d0.d;
                            boolean z11 = bb7Var8.r;
                            bb7Var8.r = !z11;
                            sb7Var32.F.a(z11, true);
                            if (sb7Var32.r.e.size() > 0 && (message4 = ((xa7) sb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = bb7Var8.r;
                            }
                            if (sb7Var32.r.f.size() > 0 && (message3 = ((xa7) sb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = bb7Var8.r;
                            }
                            sb7Var32.i();
                            sb7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i15);
            this.s.a(c8Var11, x2f.o(-1, 48));
            xb7 xb7Var8 = xb7Var;
            xb7Var8.a(bb7Var.k, false);
            xb7 xb7Var9 = xb7Var2;
            sb7 sb7Var4 = this;
            xb7Var8.setOnClickListener(new kb7(this, z, context, xb7Var9, xb7Var8, (byte) 0));
            sb7Var = sb7Var4;
            if (xb7Var9 != null) {
                xb7Var9.setOnClickListener(new rx4(sb7Var4, xb7Var9, xb7Var8, (byte) 9));
                sb7Var = sb7Var4;
            }
        }
        context2 = context;
        sb7Var2 = sb7Var;
        i2 = sb7Var2.a;
        if (i2 == 1) {
        }
        m = sb7Var2.e.m(context2);
        sb7Var2.d = m;
        m.setElevation(bm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        sb7Var2.addView(m, x2f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
        sb7Var2.e.Q(sb7Var2.f);
    }

    public final xa7 a(xa7 xa7Var) {
        sa7 sa7Var;
        bb7 bb7Var = this.d0.d;
        za7 za7Var = bb7Var.a;
        if (za7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = za7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (sa7Var = (sa7) bb7Var.a.d.valueAt(0)) == null) {
            return (xa7) bb7Var.a.e.get(0);
        }
        if (sa7Var.i) {
            if (xa7Var != null) {
                return xa7Var;
            }
            vv1 vv1Var = bb7Var.d;
            if (vv1Var != null) {
                return vv1Var.a;
            }
        }
        return sa7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        xa7 a = a(null);
        if (a != null) {
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                wq5 wq5Var = (wq5) childAt;
                i = (wq5Var.getMessageObject() == null || !(wq5Var.getMessageObject() == a || wq5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final sa7 c(xa7 xa7Var) {
        if (xa7Var.d1() == 0) {
            return null;
        }
        sa7 sa7Var = (sa7) this.r.d.get(xa7Var.d1());
        if (sa7Var == null || (sa7Var.d.size() > 1 && sa7Var.d(xa7Var) != null)) {
            return sa7Var;
        }
        return null;
    }

    public final boolean d(yd2 yd2Var) {
        xa7 a;
        if (yd2Var == null || yd2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return yd2Var.getMessageObject() == a || yd2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ka1 ka1Var = this.b;
        fb7 fb7Var = this.c;
        if (z) {
            fb7Var.setTranslationY(0.0f);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            fb7Var.setTranslationY(i);
            ka1Var.invalidateOutline();
            ka1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ka1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ka1Var.getX();
        jwb jwbVar = this.d;
        jwbVar.setTranslationX(x);
        jwbVar.setTranslationY(ka1Var.getY());
    }

    public final void f() {
        yb7 yb7Var = this.d0;
        new m41(yb7Var, yb7Var.G).I(R.raw.error, fi6.M0(2131746079, null), fi6.M0(2131746078, null)).j();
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
        lb7 lb7Var = this.x;
        lb7 lb7Var2 = this.w;
        if (!z2) {
            if (lb7Var2 != null) {
                lb7Var2.setAlpha(!z ? 1.0f : 0.0f);
                lb7Var2.setVisibility(!z ? 0 : 4);
            }
            if (lb7Var != null) {
                lb7Var.setAlpha(z ? 1.0f : 0.0f);
                lb7Var.setVisibility(z ? 0 : 4);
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
        if (lb7Var2 != null) {
            lb7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(lb7Var2, (Property<lb7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (lb7Var != null) {
            lb7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(lb7Var, (Property<lb7, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.setInterpolator(f73.h);
        this.Q.addListener(new dj4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(yd2 yd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            bb7 bb7Var = this.d0.d;
            if (!bb7Var.n && (uRLSpan = bb7Var.w) != null && (webPage = bb7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                yd2Var.u3(uRLSpan);
                return;
            }
        }
        yd2Var.u3(null);
    }

    public final void i() {
        int i;
        yb7 yb7Var = this.d0;
        bb7 bb7Var = yb7Var.d;
        ob7 ob7Var = this.h;
        if (ob7Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            xa7 xa7Var = (xa7) this.r.f.get(i2);
            xa7Var.M1 = true;
            xa7Var.h2 = yb7Var.a;
            boolean z = bb7Var.k;
            TLRPC.Message message = xa7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                xa7Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                xa7Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = bb7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = xa7Var.k.media;
                        messageMedia2.webpage = bb7Var.v;
                        boolean z2 = bb7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        xa7Var.y = null;
                        xa7Var.o0();
                        xa7Var.p0 = null;
                        xa7Var.q0 = null;
                        xa7Var.n0 = null;
                        xa7Var.o0 = null;
                        xa7Var.r0(true);
                        xa7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (bb7Var.l) {
                xa7Var.z = null;
            } else {
                xa7Var.k0();
            }
            if (xa7Var.U3()) {
                ab7 ab7Var = (ab7) xa7Var.k.media;
                ab7Var.results.total_voters = bb7Var.l ? 0 : ab7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !bb7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            ob7Var.U((sa7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        yb7 yb7Var = this.d0;
        boolean z = yb7Var.w;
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
                if (RecyclerView.T(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            za7 za7Var = this.r;
            if (za7Var == null || i2 == 0 || i2 > za7Var.f.size()) {
                this.S = 0;
            } else {
                int d = o40.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((cvVar.getMeasuredHeight() - this.S) + d) - ((int) ((((bm.q.y - (Build.VERSION.SDK_INT >= 35 ? bm.n : 0)) * 0.8f) - this.a0) - bm.M(8.0f))), this.S);
            }
            float y = ds1.y(getMeasuredHeight() - bm.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - bm.M(8.0f)), 2.0f, bm.M(8.0f)) - this.S;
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
        ValueAnimator valueAnimator = yb7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        yb7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hb7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                sb7 sb7Var = sb7.this;
                int i5 = (int) ((sb7Var.S * floatValue) + (i * f3));
                sb7Var.U = i5;
                sb7Var.e((sb7Var.T * floatValue) + (f * f3), i5);
            }
        });
        yb7Var.h.setDuration(250L);
        yb7Var.h.setInterpolator(cd2.V);
        yb7Var.h.addListener(new nx4((Object) this, (byte) 25));
        bm.g3(yb7Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        xa7 xa7Var;
        yb7 yb7Var = this.d0;
        bb7 bb7Var = yb7Var.d;
        if (this.a == 0) {
            mb7 mb7Var = this.e;
            if (mb7Var.v - mb7Var.u <= ij7.s1(yb7Var.x).n4.W1.f()) {
                fwb fwbVar = mb7Var.W;
                xa7 a = a(fwbVar != null ? ((yd2) fwbVar).getMessageObject() : null);
                if (bb7Var.d != null && mb7Var.w()) {
                    bb7Var.e = mb7Var.u;
                    bb7Var.f = mb7Var.v;
                    if (a != null) {
                        vv1 vv1Var = bb7Var.d;
                        if (vv1Var.m || (xa7Var = vv1Var.a) == null || xa7Var.f1() != a.f1()) {
                            bb7Var.d = vv1.b(bb7Var.e, bb7Var.f, a);
                            yb7Var.b();
                        }
                    }
                }
                mb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        yb7 yb7Var = this.d0;
        TLRPC.User user = yb7Var.n;
        bb7 bb7Var = yb7Var.d;
        TLRPC.Chat chat = yb7Var.r;
        fb7 fb7Var = this.c;
        int i = this.a;
        if (i == 1) {
            za7 za7Var = bb7Var.b;
            fb7Var.b(fi6.G(za7Var == null ? 0 : za7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            fb7Var.a(!bb7Var.h ? bb7Var.m ? user != null ? fi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? fi6.M0(2131750531, null) : fi6.M0(2131750532, null) : user != null ? fi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? fi6.M0(2131750534, null) : fi6.M0(2131750535, null) : !bb7Var.k ? user != null ? fi6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? fi6.M0(2131750531, null) : fi6.M0(2131750532, null) : user != null ? fi6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, by2.m(0, user.first_name, user.last_name)) : (!bf2.T(chat) || chat.megagroup) ? fi6.M0(2131750534, null) : fi6.M0(2131750535, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    fb7Var.b(fi6.M0(2131748266, null), z);
                    fb7Var.a(fi6.M0(2131748267, null), z);
                    return;
                }
                return;
            }
            if (bb7Var.d == null || !bb7Var.a.j) {
                fb7Var.b(fi6.M0(2131748263, null), z);
                fb7Var.a(bb7Var.a.j ? fi6.M0(2131748264, null) : "", z);
            } else {
                fb7Var.b(fi6.M0(2131746524, null), z);
                fb7Var.a(fi6.M0(2131746523, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new sm3(this, (byte) 29));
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
        yb7 yb7Var = this.d0;
        yb7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = yb7Var.w;
        ka1 ka1Var = this.b;
        if (z2) {
            ka1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).topMargin = bm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).bottomMargin = bm.M(8.0f);
            ka1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(bm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ka1Var.getLayoutParams()).bottomMargin = 0;
            ka1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - bm.M(6.0f)) - this.a0;
            if (ka1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ka1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ka1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ka1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                xa7 xa7Var = (xa7) this.r.f.get(i4);
                xa7Var.d2 = yb7Var.w ? ka1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - bm.M(16.0f);
                xa7Var.S1 = false;
                xa7Var.M1 = true;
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
