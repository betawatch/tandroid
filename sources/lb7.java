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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lb7 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final c8 E;
    public final qb7 F;
    public final FrameLayout G;
    public final qb7 H;
    public final qb7 I;
    public final int J;
    public final j37 K;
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
    public final ya7 c;
    public boolean c0;
    public final avb d;
    public final /* synthetic */ rb7 d0;
    public final fb7 e;
    public final cv f;
    public final hb7 h;
    public final is n;
    public ra7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final eb7 w;
    public final eb7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, hxb, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lb7(rb7 rb7Var, Context context, int i) {
        super(r5);
        ta7 ta7Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        lb7 lb7Var;
        boolean z;
        qb7 qb7Var;
        qb7 qb7Var2;
        lb7 lb7Var2;
        int i2;
        avb m;
        boolean z2;
        ?? r11;
        int i3;
        ta7 ta7Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = rb7Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new j37((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new c7(this, (byte) 11));
        byte b3 = 6;
        ha1 ha1Var = new ha1(b3, context3, this);
        this.b = ha1Var;
        nb7 nb7Var = rb7Var.G;
        boolean z4 = rb7Var.b;
        ta7 ta7Var3 = rb7Var.d;
        Drawable m2 = ((iw1) nb7Var).m();
        if (((iw1) nb7Var).f == null) {
            int i4 = nwb.a;
        }
        ha1Var.P(m2);
        ha1Var.setOccupyStatusBar(false);
        ha1Var.setOutlineProvider(new km0(this, b3));
        ha1Var.setClipToOutline(true);
        ha1Var.setElevation(bm.M(4.0f));
        ya7 ya7Var = new ya7(context3, nb7Var);
        this.c = ya7Var;
        lxb.h(nwb.s8, nb7Var, ya7Var);
        fb7 fb7Var = new fb7(this);
        this.e = fb7Var;
        fb7Var.D = new ft1(this, b);
        byte b4 = 27;
        cv cvVar = new cv(this, context3, nb7Var, b4);
        this.f = cvVar;
        hb7 hb7Var = new hb7(this, cvVar, nb7Var);
        this.h = hb7Var;
        cvVar.setItemAnimator(hb7Var);
        cvVar.setOnScrollListener(new qq2(this, b4));
        cvVar.setOnItemClickListener(new ib7(this));
        is isVar = new is(this, (byte) 5);
        this.n = isVar;
        cvVar.setAdapter(isVar);
        cvVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        w97 w97Var = new w97(this, b);
        byte b5 = 9;
        w97Var.O = new ls1(this, b5);
        cvVar.setClipToPadding(false);
        cvVar.setLayoutManager(w97Var);
        cvVar.i(new ms1(b5));
        ha1Var.addView(cvVar);
        addView(ha1Var, k1f.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ha1Var.addView(ya7Var, k1f.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, nb7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new cb7(this, (byte) 1));
        qm0 c = rb7Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(v2e.k(nb7Var));
        c.r(bm.M(8.0f));
        c.T.e = true;
        c.s(bm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, k1f.c(-2.0f, -2));
        if (i == 0) {
            ra7 ra7Var = ta7Var3.a;
            boolean z5 = ta7Var3.s;
            if (ra7Var != null) {
                boolean z6 = ra7Var.j;
                float f = 48.0f;
                if (!z6 || ta7Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    ta7Var = ta7Var3;
                } else {
                    LinearLayout j = op9.j(context3, 1);
                    if (z4) {
                        i3 = 2131746096;
                        ta7Var2 = ta7Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        ta7Var2 = ta7Var3;
                        obj = null;
                        c8 c8Var = new c8(0, rb7Var.G, context3, true, false);
                        c8Var.k(kh6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                            public final /* synthetic */ lb7 b;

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
                                byte b6 = b2;
                                lb7 lb7Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        lb7Var3.d0.d.d = null;
                                        lb7Var3.e.e(false);
                                        lb7Var3.g(false, false);
                                        lb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        fb7 fb7Var2 = lb7Var3.e;
                                        rb7 rb7Var2 = lb7Var3.d0;
                                        if (lb7Var3.a(null) != null) {
                                            if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                                wub wubVar = fb7Var2.W;
                                                pa7 a = lb7Var3.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                                ta7 ta7Var4 = rb7Var2.d;
                                                int i6 = fb7Var2.u;
                                                ta7Var4.e = i6;
                                                int i7 = fb7Var2.v;
                                                ta7Var4.f = i7;
                                                ta7Var4.d = zv1.b(i6, i7, a);
                                                rb7Var2.b();
                                                rb7Var2.a(true);
                                                break;
                                            } else {
                                                lb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        fb7 fb7Var3 = lb7Var3.e;
                                        rb7 rb7Var3 = lb7Var3.d0;
                                        ta7 ta7Var5 = rb7Var3.d;
                                        int i8 = rb7Var3.x;
                                        boolean z7 = rb7Var3.b;
                                        if (ta7Var5.d != null && !z7) {
                                            ta7Var5.d = null;
                                            fb7Var3.e(false);
                                            lb7Var3.g(false, true);
                                            lb7Var3.l(true);
                                            break;
                                        } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i8).n4.Y1.f()) {
                                            pa7 a2 = lb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!fb7Var3.w()) {
                                                    ta7Var5.e = 0;
                                                    int min = Math.min(xi7.s1(i8).n4.Y1.f(), zv1.d(a2));
                                                    ta7Var5.f = min;
                                                    ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                    View b7 = lb7Var3.b();
                                                    if (b7 instanceof vd2) {
                                                        fb7Var3.Z((vd2) b7, ta7Var5.e, ta7Var5.f);
                                                    }
                                                    if (!z7) {
                                                        lb7Var3.s.getSwipeBack().e(lb7Var3.J);
                                                    }
                                                    lb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    ta7Var5.e = fb7Var3.u;
                                                    ta7Var5.f = fb7Var3.v;
                                                    wub wubVar2 = fb7Var3.W;
                                                    ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var3.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                    rb7Var3.b();
                                                    rb7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            lb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        lb7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        lb7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        lb7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        rb7 rb7Var4 = lb7Var3.d0;
                                        if (!rb7Var4.b) {
                                            ut1 ut1Var = (ut1) rb7Var4;
                                            ut1Var.a(true);
                                            kw1 kw1Var = ut1Var.I;
                                            kw1Var.F5 = null;
                                            kw1Var.D5 = null;
                                            kw1Var.x5.f(null, null, kw1Var.l6, null);
                                            kw1Var.D6();
                                            break;
                                        } else {
                                            ut1 ut1Var2 = (ut1) rb7Var4;
                                            ut1Var2.a(true);
                                            kw1 kw1Var2 = ut1Var2.I;
                                            kw1Var2.D5 = null;
                                            kw1Var2.ec(kw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        lb7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        lb7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ut1 ut1Var3 = (ut1) lb7Var3.d0;
                                        ut1Var3.a(true);
                                        kw1 kw1Var3 = ut1Var3.I;
                                        kw1Var3.x5.d(null, kw1Var3.l6);
                                        kw1Var3.D6();
                                        break;
                                    case 10:
                                        lb7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ut1 ut1Var4 = (ut1) lb7Var3.d0;
                                        ut1Var4.a(true);
                                        kw1 kw1Var4 = ut1Var4.I;
                                        kw1Var4.Y5 = null;
                                        ys1 ys1Var = kw1Var4.a0;
                                        if (ys1Var != null) {
                                            ys1Var.M3 = null;
                                            ys1Var.N3 = false;
                                        }
                                        ta7 ta7Var6 = kw1Var4.x5;
                                        if (ta7Var6 != null) {
                                            i5 = ((e) kw1Var4).currentAccount;
                                            pa7 pa7Var = kw1Var4.F5;
                                            ta7Var6.e(i5, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                        }
                                        kw1Var4.D6();
                                        break;
                                    case 12:
                                        ta7 ta7Var7 = lb7Var3.d0.d;
                                        if (ta7Var7.o) {
                                            boolean z8 = !ta7Var7.q;
                                            ta7Var7.q = z8;
                                            lb7Var3.H.a(z8, true);
                                            lb7Var3.I.a(ta7Var7.q, true);
                                            if (lb7Var3.r.e.size() > 0 && (message2 = ((pa7) lb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = ta7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (lb7Var3.r.f.size() > 0 && (message = ((pa7) lb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = ta7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            lb7Var3.i();
                                            lb7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        ta7 ta7Var8 = lb7Var3.d0.d;
                                        boolean z11 = ta7Var8.r;
                                        ta7Var8.r = !z11;
                                        lb7Var3.F.a(z11, true);
                                        if (lb7Var3.r.e.size() > 0 && (message4 = ((pa7) lb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = ta7Var8.r;
                                        }
                                        if (lb7Var3.r.f.size() > 0 && (message3 = ((pa7) lb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = ta7Var8.r;
                                        }
                                        lb7Var3.i();
                                        lb7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var, k1f.o(-1, 48));
                        l8 l8Var = new l8(context3, nb7Var);
                        lxb.i(l8Var, lxb.K(0.06f, nwb.E8), nb7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(l8Var, k1f.o(-1, 8));
                        c8 c8Var2 = new c8(0, rb7Var.G, context3, false, true);
                        i3 = 2131746096;
                        c8Var2.k(kh6.M0(2131746096, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                            public final /* synthetic */ lb7 b;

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
                                byte b6 = z7;
                                lb7 lb7Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        lb7Var3.d0.d.d = null;
                                        lb7Var3.e.e(false);
                                        lb7Var3.g(false, false);
                                        lb7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        fb7 fb7Var2 = lb7Var3.e;
                                        rb7 rb7Var2 = lb7Var3.d0;
                                        if (lb7Var3.a(null) != null) {
                                            if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                                wub wubVar = fb7Var2.W;
                                                pa7 a = lb7Var3.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                                ta7 ta7Var4 = rb7Var2.d;
                                                int i6 = fb7Var2.u;
                                                ta7Var4.e = i6;
                                                int i7 = fb7Var2.v;
                                                ta7Var4.f = i7;
                                                ta7Var4.d = zv1.b(i6, i7, a);
                                                rb7Var2.b();
                                                rb7Var2.a(true);
                                                break;
                                            } else {
                                                lb7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        fb7 fb7Var3 = lb7Var3.e;
                                        rb7 rb7Var3 = lb7Var3.d0;
                                        ta7 ta7Var5 = rb7Var3.d;
                                        int i8 = rb7Var3.x;
                                        boolean z72 = rb7Var3.b;
                                        if (ta7Var5.d != null && !z72) {
                                            ta7Var5.d = null;
                                            fb7Var3.e(false);
                                            lb7Var3.g(false, true);
                                            lb7Var3.l(true);
                                            break;
                                        } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i8).n4.Y1.f()) {
                                            pa7 a2 = lb7Var3.a(null);
                                            if (a2 != null) {
                                                if (!fb7Var3.w()) {
                                                    ta7Var5.e = 0;
                                                    int min = Math.min(xi7.s1(i8).n4.Y1.f(), zv1.d(a2));
                                                    ta7Var5.f = min;
                                                    ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                    View b7 = lb7Var3.b();
                                                    if (b7 instanceof vd2) {
                                                        fb7Var3.Z((vd2) b7, ta7Var5.e, ta7Var5.f);
                                                    }
                                                    if (!z72) {
                                                        lb7Var3.s.getSwipeBack().e(lb7Var3.J);
                                                    }
                                                    lb7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    ta7Var5.e = fb7Var3.u;
                                                    ta7Var5.f = fb7Var3.v;
                                                    wub wubVar2 = fb7Var3.W;
                                                    ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var3.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                    rb7Var3.b();
                                                    rb7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            lb7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        lb7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        lb7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        lb7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        rb7 rb7Var4 = lb7Var3.d0;
                                        if (!rb7Var4.b) {
                                            ut1 ut1Var = (ut1) rb7Var4;
                                            ut1Var.a(true);
                                            kw1 kw1Var = ut1Var.I;
                                            kw1Var.F5 = null;
                                            kw1Var.D5 = null;
                                            kw1Var.x5.f(null, null, kw1Var.l6, null);
                                            kw1Var.D6();
                                            break;
                                        } else {
                                            ut1 ut1Var2 = (ut1) rb7Var4;
                                            ut1Var2.a(true);
                                            kw1 kw1Var2 = ut1Var2.I;
                                            kw1Var2.D5 = null;
                                            kw1Var2.ec(kw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        lb7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        lb7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ut1 ut1Var3 = (ut1) lb7Var3.d0;
                                        ut1Var3.a(true);
                                        kw1 kw1Var3 = ut1Var3.I;
                                        kw1Var3.x5.d(null, kw1Var3.l6);
                                        kw1Var3.D6();
                                        break;
                                    case 10:
                                        lb7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ut1 ut1Var4 = (ut1) lb7Var3.d0;
                                        ut1Var4.a(true);
                                        kw1 kw1Var4 = ut1Var4.I;
                                        kw1Var4.Y5 = null;
                                        ys1 ys1Var = kw1Var4.a0;
                                        if (ys1Var != null) {
                                            ys1Var.M3 = null;
                                            ys1Var.N3 = false;
                                        }
                                        ta7 ta7Var6 = kw1Var4.x5;
                                        if (ta7Var6 != null) {
                                            i5 = ((e) kw1Var4).currentAccount;
                                            pa7 pa7Var = kw1Var4.F5;
                                            ta7Var6.e(i5, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                        }
                                        kw1Var4.D6();
                                        break;
                                    case 12:
                                        ta7 ta7Var7 = lb7Var3.d0.d;
                                        if (ta7Var7.o) {
                                            boolean z8 = !ta7Var7.q;
                                            ta7Var7.q = z8;
                                            lb7Var3.H.a(z8, true);
                                            lb7Var3.I.a(ta7Var7.q, true);
                                            if (lb7Var3.r.e.size() > 0 && (message2 = ((pa7) lb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = ta7Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (lb7Var3.r.f.size() > 0 && (message = ((pa7) lb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = ta7Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            lb7Var3.i();
                                            lb7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        ta7 ta7Var8 = lb7Var3.d0.d;
                                        boolean z11 = ta7Var8.r;
                                        ta7Var8.r = !z11;
                                        lb7Var3.F.a(z11, true);
                                        if (lb7Var3.r.e.size() > 0 && (message4 = ((pa7) lb7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = ta7Var8.r;
                                        }
                                        if (lb7Var3.r.f.size() > 0 && (message3 = ((pa7) lb7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = ta7Var8.r;
                                        }
                                        lb7Var3.i();
                                        lb7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var2, k1f.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i5 = i3;
                    ?? r112 = obj;
                    eb7 eb7Var = new eb7(context, 1, true, false, rb7Var.G, (byte) 0);
                    this.w = eb7Var;
                    eb7Var.k(kh6.M0(z4 ? i5 : 2131745317, r112), R.drawable.menu_select_quote, r112);
                    eb7 eb7Var2 = new eb7(context, 1, true, false, rb7Var.G, (byte) 1);
                    context3 = context;
                    this.x = eb7Var2;
                    eb7Var2.k(kh6.M0(2131752030, r112), R.drawable.menu_quote_delete, r112);
                    int i6 = nwb.I5;
                    Drawable Y = nwb.Y(nwb.w0(i6, nb7Var), 6, 0);
                    hxb M = lxb.M(i6);
                    frameLayout.setBackground(Y);
                    lxb.j(frameLayout, Y, r112, M, nb7Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                        public final /* synthetic */ lb7 b;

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
                            byte b62 = b6;
                            lb7 lb7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    lb7Var3.d0.d.d = null;
                                    lb7Var3.e.e(false);
                                    lb7Var3.g(false, false);
                                    lb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    fb7 fb7Var2 = lb7Var3.e;
                                    rb7 rb7Var2 = lb7Var3.d0;
                                    if (lb7Var3.a(null) != null) {
                                        if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                            wub wubVar = fb7Var2.W;
                                            pa7 a = lb7Var3.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                            ta7 ta7Var4 = rb7Var2.d;
                                            int i62 = fb7Var2.u;
                                            ta7Var4.e = i62;
                                            int i7 = fb7Var2.v;
                                            ta7Var4.f = i7;
                                            ta7Var4.d = zv1.b(i62, i7, a);
                                            rb7Var2.b();
                                            rb7Var2.a(true);
                                            break;
                                        } else {
                                            lb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    fb7 fb7Var3 = lb7Var3.e;
                                    rb7 rb7Var3 = lb7Var3.d0;
                                    ta7 ta7Var5 = rb7Var3.d;
                                    int i8 = rb7Var3.x;
                                    boolean z72 = rb7Var3.b;
                                    if (ta7Var5.d != null && !z72) {
                                        ta7Var5.d = null;
                                        fb7Var3.e(false);
                                        lb7Var3.g(false, true);
                                        lb7Var3.l(true);
                                        break;
                                    } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i8).n4.Y1.f()) {
                                        pa7 a2 = lb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!fb7Var3.w()) {
                                                ta7Var5.e = 0;
                                                int min = Math.min(xi7.s1(i8).n4.Y1.f(), zv1.d(a2));
                                                ta7Var5.f = min;
                                                ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                View b7 = lb7Var3.b();
                                                if (b7 instanceof vd2) {
                                                    fb7Var3.Z((vd2) b7, ta7Var5.e, ta7Var5.f);
                                                }
                                                if (!z72) {
                                                    lb7Var3.s.getSwipeBack().e(lb7Var3.J);
                                                }
                                                lb7Var3.g(true, true);
                                                break;
                                            } else {
                                                ta7Var5.e = fb7Var3.u;
                                                ta7Var5.f = fb7Var3.v;
                                                wub wubVar2 = fb7Var3.W;
                                                ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var3.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                rb7Var3.b();
                                                rb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        lb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    lb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    lb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    rb7 rb7Var4 = lb7Var3.d0;
                                    if (!rb7Var4.b) {
                                        ut1 ut1Var = (ut1) rb7Var4;
                                        ut1Var.a(true);
                                        kw1 kw1Var = ut1Var.I;
                                        kw1Var.F5 = null;
                                        kw1Var.D5 = null;
                                        kw1Var.x5.f(null, null, kw1Var.l6, null);
                                        kw1Var.D6();
                                        break;
                                    } else {
                                        ut1 ut1Var2 = (ut1) rb7Var4;
                                        ut1Var2.a(true);
                                        kw1 kw1Var2 = ut1Var2.I;
                                        kw1Var2.D5 = null;
                                        kw1Var2.ec(kw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    lb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    ut1 ut1Var3 = (ut1) lb7Var3.d0;
                                    ut1Var3.a(true);
                                    kw1 kw1Var3 = ut1Var3.I;
                                    kw1Var3.x5.d(null, kw1Var3.l6);
                                    kw1Var3.D6();
                                    break;
                                case 10:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    ut1 ut1Var4 = (ut1) lb7Var3.d0;
                                    ut1Var4.a(true);
                                    kw1 kw1Var4 = ut1Var4.I;
                                    kw1Var4.Y5 = null;
                                    ys1 ys1Var = kw1Var4.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M3 = null;
                                        ys1Var.N3 = false;
                                    }
                                    ta7 ta7Var6 = kw1Var4.x5;
                                    if (ta7Var6 != null) {
                                        i52 = ((e) kw1Var4).currentAccount;
                                        pa7 pa7Var = kw1Var4.F5;
                                        ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                    }
                                    kw1Var4.D6();
                                    break;
                                case 12:
                                    ta7 ta7Var7 = lb7Var3.d0.d;
                                    if (ta7Var7.o) {
                                        boolean z8 = !ta7Var7.q;
                                        ta7Var7.q = z8;
                                        lb7Var3.H.a(z8, true);
                                        lb7Var3.I.a(ta7Var7.q, true);
                                        if (lb7Var3.r.e.size() > 0 && (message2 = ((pa7) lb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ta7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (lb7Var3.r.f.size() > 0 && (message = ((pa7) lb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ta7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        lb7Var3.i();
                                        lb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ta7 ta7Var8 = lb7Var3.d0.d;
                                    boolean z11 = ta7Var8.r;
                                    ta7Var8.r = !z11;
                                    lb7Var3.F.a(z11, true);
                                    if (lb7Var3.r.e.size() > 0 && (message4 = ((pa7) lb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ta7Var8.r;
                                    }
                                    if (lb7Var3.r.f.size() > 0 && (message3 = ((pa7) lb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ta7Var8.r;
                                    }
                                    lb7Var3.i();
                                    lb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(eb7Var, k1f.c(48.0f, -1));
                    frameLayout.addView(eb7Var2, k1f.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, k1f.o(-1, 48));
                    ta7Var = ta7Var2;
                    r11 = r112;
                }
                if (!ta7Var.t && !z2 && !ta7Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    c8 c8Var3 = new c8(1, rb7Var.G, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(kh6.M0(2131745917, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                        public final /* synthetic */ lb7 b;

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
                            byte b62 = b7;
                            lb7 lb7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    lb7Var3.d0.d.d = null;
                                    lb7Var3.e.e(false);
                                    lb7Var3.g(false, false);
                                    lb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    fb7 fb7Var2 = lb7Var3.e;
                                    rb7 rb7Var2 = lb7Var3.d0;
                                    if (lb7Var3.a(null) != null) {
                                        if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                            wub wubVar = fb7Var2.W;
                                            pa7 a = lb7Var3.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                            ta7 ta7Var4 = rb7Var2.d;
                                            int i62 = fb7Var2.u;
                                            ta7Var4.e = i62;
                                            int i7 = fb7Var2.v;
                                            ta7Var4.f = i7;
                                            ta7Var4.d = zv1.b(i62, i7, a);
                                            rb7Var2.b();
                                            rb7Var2.a(true);
                                            break;
                                        } else {
                                            lb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    fb7 fb7Var3 = lb7Var3.e;
                                    rb7 rb7Var3 = lb7Var3.d0;
                                    ta7 ta7Var5 = rb7Var3.d;
                                    int i8 = rb7Var3.x;
                                    boolean z72 = rb7Var3.b;
                                    if (ta7Var5.d != null && !z72) {
                                        ta7Var5.d = null;
                                        fb7Var3.e(false);
                                        lb7Var3.g(false, true);
                                        lb7Var3.l(true);
                                        break;
                                    } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i8).n4.Y1.f()) {
                                        pa7 a2 = lb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!fb7Var3.w()) {
                                                ta7Var5.e = 0;
                                                int min = Math.min(xi7.s1(i8).n4.Y1.f(), zv1.d(a2));
                                                ta7Var5.f = min;
                                                ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                View b72 = lb7Var3.b();
                                                if (b72 instanceof vd2) {
                                                    fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                                }
                                                if (!z72) {
                                                    lb7Var3.s.getSwipeBack().e(lb7Var3.J);
                                                }
                                                lb7Var3.g(true, true);
                                                break;
                                            } else {
                                                ta7Var5.e = fb7Var3.u;
                                                ta7Var5.f = fb7Var3.v;
                                                wub wubVar2 = fb7Var3.W;
                                                ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var3.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                rb7Var3.b();
                                                rb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        lb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    lb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    lb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    rb7 rb7Var4 = lb7Var3.d0;
                                    if (!rb7Var4.b) {
                                        ut1 ut1Var = (ut1) rb7Var4;
                                        ut1Var.a(true);
                                        kw1 kw1Var = ut1Var.I;
                                        kw1Var.F5 = null;
                                        kw1Var.D5 = null;
                                        kw1Var.x5.f(null, null, kw1Var.l6, null);
                                        kw1Var.D6();
                                        break;
                                    } else {
                                        ut1 ut1Var2 = (ut1) rb7Var4;
                                        ut1Var2.a(true);
                                        kw1 kw1Var2 = ut1Var2.I;
                                        kw1Var2.D5 = null;
                                        kw1Var2.ec(kw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    lb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    ut1 ut1Var3 = (ut1) lb7Var3.d0;
                                    ut1Var3.a(true);
                                    kw1 kw1Var3 = ut1Var3.I;
                                    kw1Var3.x5.d(null, kw1Var3.l6);
                                    kw1Var3.D6();
                                    break;
                                case 10:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    ut1 ut1Var4 = (ut1) lb7Var3.d0;
                                    ut1Var4.a(true);
                                    kw1 kw1Var4 = ut1Var4.I;
                                    kw1Var4.Y5 = null;
                                    ys1 ys1Var = kw1Var4.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M3 = null;
                                        ys1Var.N3 = false;
                                    }
                                    ta7 ta7Var6 = kw1Var4.x5;
                                    if (ta7Var6 != null) {
                                        i52 = ((e) kw1Var4).currentAccount;
                                        pa7 pa7Var = kw1Var4.F5;
                                        ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                    }
                                    kw1Var4.D6();
                                    break;
                                case 12:
                                    ta7 ta7Var7 = lb7Var3.d0.d;
                                    if (ta7Var7.o) {
                                        boolean z8 = !ta7Var7.q;
                                        ta7Var7.q = z8;
                                        lb7Var3.H.a(z8, true);
                                        lb7Var3.I.a(ta7Var7.q, true);
                                        if (lb7Var3.r.e.size() > 0 && (message2 = ((pa7) lb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ta7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (lb7Var3.r.f.size() > 0 && (message = ((pa7) lb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ta7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        lb7Var3.i();
                                        lb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ta7 ta7Var8 = lb7Var3.d0.d;
                                    boolean z11 = ta7Var8.r;
                                    ta7Var8.r = !z11;
                                    lb7Var3.F.a(z11, true);
                                    if (lb7Var3.r.e.size() > 0 && (message4 = ((pa7) lb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ta7Var8.r;
                                    }
                                    if (lb7Var3.r.f.size() > 0 && (message3 = ((pa7) lb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ta7Var8.r;
                                    }
                                    lb7Var3.i();
                                    lb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    c8 c8Var4 = new c8(1, rb7Var.G, context3, false, false);
                    this.E = c8Var4;
                    c8Var4.k(kh6.M0(2131746094, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                        public final /* synthetic */ lb7 b;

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
                            byte b62 = b8;
                            lb7 lb7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    lb7Var3.d0.d.d = null;
                                    lb7Var3.e.e(false);
                                    lb7Var3.g(false, false);
                                    lb7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    fb7 fb7Var2 = lb7Var3.e;
                                    rb7 rb7Var2 = lb7Var3.d0;
                                    if (lb7Var3.a(null) != null) {
                                        if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                            wub wubVar = fb7Var2.W;
                                            pa7 a = lb7Var3.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                            ta7 ta7Var4 = rb7Var2.d;
                                            int i62 = fb7Var2.u;
                                            ta7Var4.e = i62;
                                            int i7 = fb7Var2.v;
                                            ta7Var4.f = i7;
                                            ta7Var4.d = zv1.b(i62, i7, a);
                                            rb7Var2.b();
                                            rb7Var2.a(true);
                                            break;
                                        } else {
                                            lb7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    fb7 fb7Var3 = lb7Var3.e;
                                    rb7 rb7Var3 = lb7Var3.d0;
                                    ta7 ta7Var5 = rb7Var3.d;
                                    int i8 = rb7Var3.x;
                                    boolean z72 = rb7Var3.b;
                                    if (ta7Var5.d != null && !z72) {
                                        ta7Var5.d = null;
                                        fb7Var3.e(false);
                                        lb7Var3.g(false, true);
                                        lb7Var3.l(true);
                                        break;
                                    } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i8).n4.Y1.f()) {
                                        pa7 a2 = lb7Var3.a(null);
                                        if (a2 != null) {
                                            if (!fb7Var3.w()) {
                                                ta7Var5.e = 0;
                                                int min = Math.min(xi7.s1(i8).n4.Y1.f(), zv1.d(a2));
                                                ta7Var5.f = min;
                                                ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                View b72 = lb7Var3.b();
                                                if (b72 instanceof vd2) {
                                                    fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                                }
                                                if (!z72) {
                                                    lb7Var3.s.getSwipeBack().e(lb7Var3.J);
                                                }
                                                lb7Var3.g(true, true);
                                                break;
                                            } else {
                                                ta7Var5.e = fb7Var3.u;
                                                ta7Var5.f = fb7Var3.v;
                                                wub wubVar2 = fb7Var3.W;
                                                ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var3.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                rb7Var3.b();
                                                rb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        lb7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    lb7Var3.d0.c(false);
                                    break;
                                case 4:
                                    lb7Var3.d0.c(false);
                                    break;
                                case 5:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 6:
                                    rb7 rb7Var4 = lb7Var3.d0;
                                    if (!rb7Var4.b) {
                                        ut1 ut1Var = (ut1) rb7Var4;
                                        ut1Var.a(true);
                                        kw1 kw1Var = ut1Var.I;
                                        kw1Var.F5 = null;
                                        kw1Var.D5 = null;
                                        kw1Var.x5.f(null, null, kw1Var.l6, null);
                                        kw1Var.D6();
                                        break;
                                    } else {
                                        ut1 ut1Var2 = (ut1) rb7Var4;
                                        ut1Var2.a(true);
                                        kw1 kw1Var2 = ut1Var2.I;
                                        kw1Var2.D5 = null;
                                        kw1Var2.ec(kw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    lb7Var3.d0.c(true);
                                    break;
                                case 8:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 9:
                                    ut1 ut1Var3 = (ut1) lb7Var3.d0;
                                    ut1Var3.a(true);
                                    kw1 kw1Var3 = ut1Var3.I;
                                    kw1Var3.x5.d(null, kw1Var3.l6);
                                    kw1Var3.D6();
                                    break;
                                case 10:
                                    lb7Var3.d0.a(true);
                                    break;
                                case 11:
                                    ut1 ut1Var4 = (ut1) lb7Var3.d0;
                                    ut1Var4.a(true);
                                    kw1 kw1Var4 = ut1Var4.I;
                                    kw1Var4.Y5 = null;
                                    ys1 ys1Var = kw1Var4.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M3 = null;
                                        ys1Var.N3 = false;
                                    }
                                    ta7 ta7Var6 = kw1Var4.x5;
                                    if (ta7Var6 != null) {
                                        i52 = ((e) kw1Var4).currentAccount;
                                        pa7 pa7Var = kw1Var4.F5;
                                        ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                    }
                                    kw1Var4.D6();
                                    break;
                                case 12:
                                    ta7 ta7Var7 = lb7Var3.d0.d;
                                    if (ta7Var7.o) {
                                        boolean z8 = !ta7Var7.q;
                                        ta7Var7.q = z8;
                                        lb7Var3.H.a(z8, true);
                                        lb7Var3.I.a(ta7Var7.q, true);
                                        if (lb7Var3.r.e.size() > 0 && (message2 = ((pa7) lb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ta7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (lb7Var3.r.f.size() > 0 && (message = ((pa7) lb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ta7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        lb7Var3.i();
                                        lb7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ta7 ta7Var8 = lb7Var3.d0.d;
                                    boolean z11 = ta7Var8.r;
                                    ta7Var8.r = !z11;
                                    lb7Var3.F.a(z11, true);
                                    if (lb7Var3.r.e.size() > 0 && (message4 = ((pa7) lb7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = ta7Var8.r;
                                    }
                                    if (lb7Var3.r.f.size() > 0 && (message3 = ((pa7) lb7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = ta7Var8.r;
                                    }
                                    lb7Var3.i();
                                    lb7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, k1f.c(f2, -1));
                    frameLayout2.addView(c8Var3, k1f.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, k1f.o(-1, 48));
                }
                if (!z2 && !ta7Var.u) {
                    View l8Var2 = new l8(context3, nb7Var);
                    lxb.i(l8Var2, lxb.K(0.06f, nwb.E8), nb7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, k1f.o(-1, 8));
                }
                g(ta7Var.d != null, false);
                c8 c8Var5 = new c8(1, rb7Var.G, context3, false, false);
                c8Var5.k(kh6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                    public final /* synthetic */ lb7 b;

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
                        byte b62 = b9;
                        lb7 lb7Var3 = this.b;
                        switch (b62) {
                            case 0:
                                lb7Var3.d0.d.d = null;
                                lb7Var3.e.e(false);
                                lb7Var3.g(false, false);
                                lb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                fb7 fb7Var2 = lb7Var3.e;
                                rb7 rb7Var2 = lb7Var3.d0;
                                if (lb7Var3.a(null) != null) {
                                    if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                        wub wubVar = fb7Var2.W;
                                        pa7 a = lb7Var3.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                        ta7 ta7Var4 = rb7Var2.d;
                                        int i62 = fb7Var2.u;
                                        ta7Var4.e = i62;
                                        int i7 = fb7Var2.v;
                                        ta7Var4.f = i7;
                                        ta7Var4.d = zv1.b(i62, i7, a);
                                        rb7Var2.b();
                                        rb7Var2.a(true);
                                        break;
                                    } else {
                                        lb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                fb7 fb7Var3 = lb7Var3.e;
                                rb7 rb7Var3 = lb7Var3.d0;
                                ta7 ta7Var5 = rb7Var3.d;
                                int i8 = rb7Var3.x;
                                boolean z72 = rb7Var3.b;
                                if (ta7Var5.d != null && !z72) {
                                    ta7Var5.d = null;
                                    fb7Var3.e(false);
                                    lb7Var3.g(false, true);
                                    lb7Var3.l(true);
                                    break;
                                } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i8).n4.Y1.f()) {
                                    pa7 a2 = lb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!fb7Var3.w()) {
                                            ta7Var5.e = 0;
                                            int min = Math.min(xi7.s1(i8).n4.Y1.f(), zv1.d(a2));
                                            ta7Var5.f = min;
                                            ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                            View b72 = lb7Var3.b();
                                            if (b72 instanceof vd2) {
                                                fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                            }
                                            if (!z72) {
                                                lb7Var3.s.getSwipeBack().e(lb7Var3.J);
                                            }
                                            lb7Var3.g(true, true);
                                            break;
                                        } else {
                                            ta7Var5.e = fb7Var3.u;
                                            ta7Var5.f = fb7Var3.v;
                                            wub wubVar2 = fb7Var3.W;
                                            ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var3.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                            rb7Var3.b();
                                            rb7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    lb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                lb7Var3.d0.c(false);
                                break;
                            case 4:
                                lb7Var3.d0.c(false);
                                break;
                            case 5:
                                lb7Var3.d0.a(true);
                                break;
                            case 6:
                                rb7 rb7Var4 = lb7Var3.d0;
                                if (!rb7Var4.b) {
                                    ut1 ut1Var = (ut1) rb7Var4;
                                    ut1Var.a(true);
                                    kw1 kw1Var = ut1Var.I;
                                    kw1Var.F5 = null;
                                    kw1Var.D5 = null;
                                    kw1Var.x5.f(null, null, kw1Var.l6, null);
                                    kw1Var.D6();
                                    break;
                                } else {
                                    ut1 ut1Var2 = (ut1) rb7Var4;
                                    ut1Var2.a(true);
                                    kw1 kw1Var2 = ut1Var2.I;
                                    kw1Var2.D5 = null;
                                    kw1Var2.ec(kw1Var2.F5);
                                    break;
                                }
                            case 7:
                                lb7Var3.d0.c(true);
                                break;
                            case 8:
                                lb7Var3.d0.a(true);
                                break;
                            case 9:
                                ut1 ut1Var3 = (ut1) lb7Var3.d0;
                                ut1Var3.a(true);
                                kw1 kw1Var3 = ut1Var3.I;
                                kw1Var3.x5.d(null, kw1Var3.l6);
                                kw1Var3.D6();
                                break;
                            case 10:
                                lb7Var3.d0.a(true);
                                break;
                            case 11:
                                ut1 ut1Var4 = (ut1) lb7Var3.d0;
                                ut1Var4.a(true);
                                kw1 kw1Var4 = ut1Var4.I;
                                kw1Var4.Y5 = null;
                                ys1 ys1Var = kw1Var4.a0;
                                if (ys1Var != null) {
                                    ys1Var.M3 = null;
                                    ys1Var.N3 = false;
                                }
                                ta7 ta7Var6 = kw1Var4.x5;
                                if (ta7Var6 != null) {
                                    i52 = ((e) kw1Var4).currentAccount;
                                    pa7 pa7Var = kw1Var4.F5;
                                    ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                }
                                kw1Var4.D6();
                                break;
                            case 12:
                                ta7 ta7Var7 = lb7Var3.d0.d;
                                if (ta7Var7.o) {
                                    boolean z8 = !ta7Var7.q;
                                    ta7Var7.q = z8;
                                    lb7Var3.H.a(z8, true);
                                    lb7Var3.I.a(ta7Var7.q, true);
                                    if (lb7Var3.r.e.size() > 0 && (message2 = ((pa7) lb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = ta7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (lb7Var3.r.f.size() > 0 && (message = ((pa7) lb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = ta7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    lb7Var3.i();
                                    lb7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                ta7 ta7Var8 = lb7Var3.d0.d;
                                boolean z11 = ta7Var8.r;
                                ta7Var8.r = !z11;
                                lb7Var3.F.a(z11, true);
                                if (lb7Var3.r.e.size() > 0 && (message4 = ((pa7) lb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = ta7Var8.r;
                                }
                                if (lb7Var3.r.f.size() > 0 && (message3 = ((pa7) lb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = ta7Var8.r;
                                }
                                lb7Var3.i();
                                lb7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, k1f.o(-1, 48));
                c8 c8Var6 = new c8(1, rb7Var.G, context, false, true);
                c8Var6.k(kh6.M0(z4 ? 2131751318 : 2131751317, r11), R.drawable.msg_delete, r11);
                int i7 = nwb.q7;
                int i8 = nwb.p7;
                c8Var6.c(i7, i8);
                c8Var6.i(0.12f, i8);
                final byte b10 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                    public final /* synthetic */ lb7 b;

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
                        byte b62 = b10;
                        lb7 lb7Var3 = this.b;
                        switch (b62) {
                            case 0:
                                lb7Var3.d0.d.d = null;
                                lb7Var3.e.e(false);
                                lb7Var3.g(false, false);
                                lb7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                fb7 fb7Var2 = lb7Var3.e;
                                rb7 rb7Var2 = lb7Var3.d0;
                                if (lb7Var3.a(null) != null) {
                                    if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                        wub wubVar = fb7Var2.W;
                                        pa7 a = lb7Var3.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                        ta7 ta7Var4 = rb7Var2.d;
                                        int i62 = fb7Var2.u;
                                        ta7Var4.e = i62;
                                        int i72 = fb7Var2.v;
                                        ta7Var4.f = i72;
                                        ta7Var4.d = zv1.b(i62, i72, a);
                                        rb7Var2.b();
                                        rb7Var2.a(true);
                                        break;
                                    } else {
                                        lb7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                fb7 fb7Var3 = lb7Var3.e;
                                rb7 rb7Var3 = lb7Var3.d0;
                                ta7 ta7Var5 = rb7Var3.d;
                                int i82 = rb7Var3.x;
                                boolean z72 = rb7Var3.b;
                                if (ta7Var5.d != null && !z72) {
                                    ta7Var5.d = null;
                                    fb7Var3.e(false);
                                    lb7Var3.g(false, true);
                                    lb7Var3.l(true);
                                    break;
                                } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i82).n4.Y1.f()) {
                                    pa7 a2 = lb7Var3.a(null);
                                    if (a2 != null) {
                                        if (!fb7Var3.w()) {
                                            ta7Var5.e = 0;
                                            int min = Math.min(xi7.s1(i82).n4.Y1.f(), zv1.d(a2));
                                            ta7Var5.f = min;
                                            ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                            View b72 = lb7Var3.b();
                                            if (b72 instanceof vd2) {
                                                fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                            }
                                            if (!z72) {
                                                lb7Var3.s.getSwipeBack().e(lb7Var3.J);
                                            }
                                            lb7Var3.g(true, true);
                                            break;
                                        } else {
                                            ta7Var5.e = fb7Var3.u;
                                            ta7Var5.f = fb7Var3.v;
                                            wub wubVar2 = fb7Var3.W;
                                            ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var3.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                            rb7Var3.b();
                                            rb7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    lb7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                lb7Var3.d0.c(false);
                                break;
                            case 4:
                                lb7Var3.d0.c(false);
                                break;
                            case 5:
                                lb7Var3.d0.a(true);
                                break;
                            case 6:
                                rb7 rb7Var4 = lb7Var3.d0;
                                if (!rb7Var4.b) {
                                    ut1 ut1Var = (ut1) rb7Var4;
                                    ut1Var.a(true);
                                    kw1 kw1Var = ut1Var.I;
                                    kw1Var.F5 = null;
                                    kw1Var.D5 = null;
                                    kw1Var.x5.f(null, null, kw1Var.l6, null);
                                    kw1Var.D6();
                                    break;
                                } else {
                                    ut1 ut1Var2 = (ut1) rb7Var4;
                                    ut1Var2.a(true);
                                    kw1 kw1Var2 = ut1Var2.I;
                                    kw1Var2.D5 = null;
                                    kw1Var2.ec(kw1Var2.F5);
                                    break;
                                }
                            case 7:
                                lb7Var3.d0.c(true);
                                break;
                            case 8:
                                lb7Var3.d0.a(true);
                                break;
                            case 9:
                                ut1 ut1Var3 = (ut1) lb7Var3.d0;
                                ut1Var3.a(true);
                                kw1 kw1Var3 = ut1Var3.I;
                                kw1Var3.x5.d(null, kw1Var3.l6);
                                kw1Var3.D6();
                                break;
                            case 10:
                                lb7Var3.d0.a(true);
                                break;
                            case 11:
                                ut1 ut1Var4 = (ut1) lb7Var3.d0;
                                ut1Var4.a(true);
                                kw1 kw1Var4 = ut1Var4.I;
                                kw1Var4.Y5 = null;
                                ys1 ys1Var = kw1Var4.a0;
                                if (ys1Var != null) {
                                    ys1Var.M3 = null;
                                    ys1Var.N3 = false;
                                }
                                ta7 ta7Var6 = kw1Var4.x5;
                                if (ta7Var6 != null) {
                                    i52 = ((e) kw1Var4).currentAccount;
                                    pa7 pa7Var = kw1Var4.F5;
                                    ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                }
                                kw1Var4.D6();
                                break;
                            case 12:
                                ta7 ta7Var7 = lb7Var3.d0.d;
                                if (ta7Var7.o) {
                                    boolean z8 = !ta7Var7.q;
                                    ta7Var7.q = z8;
                                    lb7Var3.H.a(z8, true);
                                    lb7Var3.I.a(ta7Var7.q, true);
                                    if (lb7Var3.r.e.size() > 0 && (message2 = ((pa7) lb7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = ta7Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (lb7Var3.r.f.size() > 0 && (message = ((pa7) lb7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = ta7Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    lb7Var3.i();
                                    lb7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                ta7 ta7Var8 = lb7Var3.d0.d;
                                boolean z11 = ta7Var8.r;
                                ta7Var8.r = !z11;
                                lb7Var3.F.a(z11, true);
                                if (lb7Var3.r.e.size() > 0 && (message4 = ((pa7) lb7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = ta7Var8.r;
                                }
                                if (lb7Var3.r.f.size() > 0 && (message3 = ((pa7) lb7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = ta7Var8.r;
                                }
                                lb7Var3.i();
                                lb7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, k1f.o(-1, 48));
                context2 = context;
                lb7Var2 = this;
                viewOutlineProvider = r11;
                i2 = lb7Var2.a;
                if (i2 == 1) {
                    lb7Var2.r = ta7Var.b;
                } else if (i2 == 0) {
                    lb7Var2.r = ta7Var.a;
                } else if (i2 == 2) {
                    lb7Var2.r = ta7Var.c;
                }
                m = lb7Var2.e.m(context2);
                lb7Var2.d = m;
                m.setElevation(bm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                lb7Var2.addView(m, k1f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                lb7Var2.e.Q(lb7Var2.f);
            }
        }
        ta7Var = ta7Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || ta7Var.b == null) {
            final lb7 lb7Var3 = this;
            lb7Var = lb7Var3;
            if (i == 2) {
                lb7Var = lb7Var3;
                if (ta7Var.c != null) {
                    qb7 qb7Var3 = new qb7(context, R.raw.position_below, kh6.M0(2131748662, null), R.raw.position_above, kh6.M0(2131748658, null), rb7Var.G);
                    lb7Var3.F = qb7Var3;
                    qb7Var3.a(!ta7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(qb7Var3, k1f.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    lb7Var3.G = frameLayout3;
                    int i9 = nwb.I5;
                    pg0 Y2 = nwb.Y(nwb.w0(i9, nb7Var), 0, 0);
                    hxb M2 = lxb.M(i9);
                    frameLayout3.setBackground(Y2);
                    lxb.j(frameLayout3, Y2, null, M2, nb7Var);
                    qb7 qb7Var4 = new qb7(context, R.raw.media_shrink, kh6.M0(2131748634, null), R.raw.media_enlarge, kh6.M0(2131748633, null), rb7Var.G);
                    lb7Var3.H = qb7Var4;
                    qb7Var4.setBackground(null);
                    qb7Var4.setVisibility(ta7Var.p ? 4 : 0);
                    frameLayout3.addView(qb7Var4, k1f.o(-1, 48));
                    qb7 qb7Var5 = new qb7(context, R.raw.media_shrink, kh6.M0(2131748620, null), R.raw.media_enlarge, kh6.M0(2131748619, null), rb7Var.G);
                    lb7Var3.I = qb7Var5;
                    qb7Var5.setBackground(null);
                    qb7Var5.setVisibility(!ta7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(ta7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(qb7Var5, k1f.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, k1f.o(-1, 48));
                    frameLayout3.setVisibility((!ta7Var.n || ta7Var.o) ? 0 : 8);
                    qb7Var4.a(ta7Var.q, false);
                    qb7Var5.a(ta7Var.q, false);
                    View l8Var3 = new l8(context, nb7Var);
                    lxb.i(l8Var3, lxb.K(0.06f, nwb.E8), nb7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, k1f.o(-1, 8));
                    c8 c8Var7 = new c8(1, rb7Var.G, context, false, false);
                    c8Var7.k(kh6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(lb7Var3) { // from class: za7
                        public final /* synthetic */ lb7 b;

                        {
                            this.b = lb7Var3;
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
                            byte b62 = b11;
                            lb7 lb7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    lb7Var32.d0.d.d = null;
                                    lb7Var32.e.e(false);
                                    lb7Var32.g(false, false);
                                    lb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    fb7 fb7Var2 = lb7Var32.e;
                                    rb7 rb7Var2 = lb7Var32.d0;
                                    if (lb7Var32.a(null) != null) {
                                        if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                            wub wubVar = fb7Var2.W;
                                            pa7 a = lb7Var32.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                            ta7 ta7Var4 = rb7Var2.d;
                                            int i62 = fb7Var2.u;
                                            ta7Var4.e = i62;
                                            int i72 = fb7Var2.v;
                                            ta7Var4.f = i72;
                                            ta7Var4.d = zv1.b(i62, i72, a);
                                            rb7Var2.b();
                                            rb7Var2.a(true);
                                            break;
                                        } else {
                                            lb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    fb7 fb7Var3 = lb7Var32.e;
                                    rb7 rb7Var3 = lb7Var32.d0;
                                    ta7 ta7Var5 = rb7Var3.d;
                                    int i82 = rb7Var3.x;
                                    boolean z72 = rb7Var3.b;
                                    if (ta7Var5.d != null && !z72) {
                                        ta7Var5.d = null;
                                        fb7Var3.e(false);
                                        lb7Var32.g(false, true);
                                        lb7Var32.l(true);
                                        break;
                                    } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i82).n4.Y1.f()) {
                                        pa7 a2 = lb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!fb7Var3.w()) {
                                                ta7Var5.e = 0;
                                                int min = Math.min(xi7.s1(i82).n4.Y1.f(), zv1.d(a2));
                                                ta7Var5.f = min;
                                                ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                View b72 = lb7Var32.b();
                                                if (b72 instanceof vd2) {
                                                    fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                                }
                                                if (!z72) {
                                                    lb7Var32.s.getSwipeBack().e(lb7Var32.J);
                                                }
                                                lb7Var32.g(true, true);
                                                break;
                                            } else {
                                                ta7Var5.e = fb7Var3.u;
                                                ta7Var5.f = fb7Var3.v;
                                                wub wubVar2 = fb7Var3.W;
                                                ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var32.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                rb7Var3.b();
                                                rb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        lb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    lb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    lb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    rb7 rb7Var4 = lb7Var32.d0;
                                    if (!rb7Var4.b) {
                                        ut1 ut1Var = (ut1) rb7Var4;
                                        ut1Var.a(true);
                                        kw1 kw1Var = ut1Var.I;
                                        kw1Var.F5 = null;
                                        kw1Var.D5 = null;
                                        kw1Var.x5.f(null, null, kw1Var.l6, null);
                                        kw1Var.D6();
                                        break;
                                    } else {
                                        ut1 ut1Var2 = (ut1) rb7Var4;
                                        ut1Var2.a(true);
                                        kw1 kw1Var2 = ut1Var2.I;
                                        kw1Var2.D5 = null;
                                        kw1Var2.ec(kw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    lb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    ut1 ut1Var3 = (ut1) lb7Var32.d0;
                                    ut1Var3.a(true);
                                    kw1 kw1Var3 = ut1Var3.I;
                                    kw1Var3.x5.d(null, kw1Var3.l6);
                                    kw1Var3.D6();
                                    break;
                                case 10:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    ut1 ut1Var4 = (ut1) lb7Var32.d0;
                                    ut1Var4.a(true);
                                    kw1 kw1Var4 = ut1Var4.I;
                                    kw1Var4.Y5 = null;
                                    ys1 ys1Var = kw1Var4.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M3 = null;
                                        ys1Var.N3 = false;
                                    }
                                    ta7 ta7Var6 = kw1Var4.x5;
                                    if (ta7Var6 != null) {
                                        i52 = ((e) kw1Var4).currentAccount;
                                        pa7 pa7Var = kw1Var4.F5;
                                        ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                    }
                                    kw1Var4.D6();
                                    break;
                                case 12:
                                    ta7 ta7Var7 = lb7Var32.d0.d;
                                    if (ta7Var7.o) {
                                        boolean z8 = !ta7Var7.q;
                                        ta7Var7.q = z8;
                                        lb7Var32.H.a(z8, true);
                                        lb7Var32.I.a(ta7Var7.q, true);
                                        if (lb7Var32.r.e.size() > 0 && (message2 = ((pa7) lb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ta7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (lb7Var32.r.f.size() > 0 && (message = ((pa7) lb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ta7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        lb7Var32.i();
                                        lb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ta7 ta7Var8 = lb7Var32.d0.d;
                                    boolean z11 = ta7Var8.r;
                                    ta7Var8.r = !z11;
                                    lb7Var32.F.a(z11, true);
                                    if (lb7Var32.r.e.size() > 0 && (message4 = ((pa7) lb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ta7Var8.r;
                                    }
                                    if (lb7Var32.r.f.size() > 0 && (message3 = ((pa7) lb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ta7Var8.r;
                                    }
                                    lb7Var32.i();
                                    lb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, k1f.o(-1, 48));
                    c8 c8Var8 = new c8(1, rb7Var.G, context, false, true);
                    context2 = context;
                    c8Var8.k(kh6.M0(2131751319, null), R.drawable.msg_delete, null);
                    int i10 = nwb.q7;
                    int i11 = nwb.p7;
                    c8Var8.c(i10, i11);
                    final byte b12 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(lb7Var3) { // from class: za7
                        public final /* synthetic */ lb7 b;

                        {
                            this.b = lb7Var3;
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
                            byte b62 = b12;
                            lb7 lb7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    lb7Var32.d0.d.d = null;
                                    lb7Var32.e.e(false);
                                    lb7Var32.g(false, false);
                                    lb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    fb7 fb7Var2 = lb7Var32.e;
                                    rb7 rb7Var2 = lb7Var32.d0;
                                    if (lb7Var32.a(null) != null) {
                                        if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                            wub wubVar = fb7Var2.W;
                                            pa7 a = lb7Var32.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                            ta7 ta7Var4 = rb7Var2.d;
                                            int i62 = fb7Var2.u;
                                            ta7Var4.e = i62;
                                            int i72 = fb7Var2.v;
                                            ta7Var4.f = i72;
                                            ta7Var4.d = zv1.b(i62, i72, a);
                                            rb7Var2.b();
                                            rb7Var2.a(true);
                                            break;
                                        } else {
                                            lb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    fb7 fb7Var3 = lb7Var32.e;
                                    rb7 rb7Var3 = lb7Var32.d0;
                                    ta7 ta7Var5 = rb7Var3.d;
                                    int i82 = rb7Var3.x;
                                    boolean z72 = rb7Var3.b;
                                    if (ta7Var5.d != null && !z72) {
                                        ta7Var5.d = null;
                                        fb7Var3.e(false);
                                        lb7Var32.g(false, true);
                                        lb7Var32.l(true);
                                        break;
                                    } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i82).n4.Y1.f()) {
                                        pa7 a2 = lb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!fb7Var3.w()) {
                                                ta7Var5.e = 0;
                                                int min = Math.min(xi7.s1(i82).n4.Y1.f(), zv1.d(a2));
                                                ta7Var5.f = min;
                                                ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                View b72 = lb7Var32.b();
                                                if (b72 instanceof vd2) {
                                                    fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                                }
                                                if (!z72) {
                                                    lb7Var32.s.getSwipeBack().e(lb7Var32.J);
                                                }
                                                lb7Var32.g(true, true);
                                                break;
                                            } else {
                                                ta7Var5.e = fb7Var3.u;
                                                ta7Var5.f = fb7Var3.v;
                                                wub wubVar2 = fb7Var3.W;
                                                ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var32.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                rb7Var3.b();
                                                rb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        lb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    lb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    lb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    rb7 rb7Var4 = lb7Var32.d0;
                                    if (!rb7Var4.b) {
                                        ut1 ut1Var = (ut1) rb7Var4;
                                        ut1Var.a(true);
                                        kw1 kw1Var = ut1Var.I;
                                        kw1Var.F5 = null;
                                        kw1Var.D5 = null;
                                        kw1Var.x5.f(null, null, kw1Var.l6, null);
                                        kw1Var.D6();
                                        break;
                                    } else {
                                        ut1 ut1Var2 = (ut1) rb7Var4;
                                        ut1Var2.a(true);
                                        kw1 kw1Var2 = ut1Var2.I;
                                        kw1Var2.D5 = null;
                                        kw1Var2.ec(kw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    lb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    ut1 ut1Var3 = (ut1) lb7Var32.d0;
                                    ut1Var3.a(true);
                                    kw1 kw1Var3 = ut1Var3.I;
                                    kw1Var3.x5.d(null, kw1Var3.l6);
                                    kw1Var3.D6();
                                    break;
                                case 10:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    ut1 ut1Var4 = (ut1) lb7Var32.d0;
                                    ut1Var4.a(true);
                                    kw1 kw1Var4 = ut1Var4.I;
                                    kw1Var4.Y5 = null;
                                    ys1 ys1Var = kw1Var4.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M3 = null;
                                        ys1Var.N3 = false;
                                    }
                                    ta7 ta7Var6 = kw1Var4.x5;
                                    if (ta7Var6 != null) {
                                        i52 = ((e) kw1Var4).currentAccount;
                                        pa7 pa7Var = kw1Var4.F5;
                                        ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                    }
                                    kw1Var4.D6();
                                    break;
                                case 12:
                                    ta7 ta7Var7 = lb7Var32.d0.d;
                                    if (ta7Var7.o) {
                                        boolean z8 = !ta7Var7.q;
                                        ta7Var7.q = z8;
                                        lb7Var32.H.a(z8, true);
                                        lb7Var32.I.a(ta7Var7.q, true);
                                        if (lb7Var32.r.e.size() > 0 && (message2 = ((pa7) lb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ta7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (lb7Var32.r.f.size() > 0 && (message = ((pa7) lb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ta7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        lb7Var32.i();
                                        lb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ta7 ta7Var8 = lb7Var32.d0.d;
                                    boolean z11 = ta7Var8.r;
                                    ta7Var8.r = !z11;
                                    lb7Var32.F.a(z11, true);
                                    if (lb7Var32.r.e.size() > 0 && (message4 = ((pa7) lb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ta7Var8.r;
                                    }
                                    if (lb7Var32.r.f.size() > 0 && (message3 = ((pa7) lb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ta7Var8.r;
                                    }
                                    lb7Var32.i();
                                    lb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i11);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, k1f.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(lb7Var3) { // from class: za7
                        public final /* synthetic */ lb7 b;

                        {
                            this.b = lb7Var3;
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
                            byte b62 = b13;
                            lb7 lb7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    lb7Var32.d0.d.d = null;
                                    lb7Var32.e.e(false);
                                    lb7Var32.g(false, false);
                                    lb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    fb7 fb7Var2 = lb7Var32.e;
                                    rb7 rb7Var2 = lb7Var32.d0;
                                    if (lb7Var32.a(null) != null) {
                                        if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                            wub wubVar = fb7Var2.W;
                                            pa7 a = lb7Var32.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                            ta7 ta7Var4 = rb7Var2.d;
                                            int i62 = fb7Var2.u;
                                            ta7Var4.e = i62;
                                            int i72 = fb7Var2.v;
                                            ta7Var4.f = i72;
                                            ta7Var4.d = zv1.b(i62, i72, a);
                                            rb7Var2.b();
                                            rb7Var2.a(true);
                                            break;
                                        } else {
                                            lb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    fb7 fb7Var3 = lb7Var32.e;
                                    rb7 rb7Var3 = lb7Var32.d0;
                                    ta7 ta7Var5 = rb7Var3.d;
                                    int i82 = rb7Var3.x;
                                    boolean z72 = rb7Var3.b;
                                    if (ta7Var5.d != null && !z72) {
                                        ta7Var5.d = null;
                                        fb7Var3.e(false);
                                        lb7Var32.g(false, true);
                                        lb7Var32.l(true);
                                        break;
                                    } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i82).n4.Y1.f()) {
                                        pa7 a2 = lb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!fb7Var3.w()) {
                                                ta7Var5.e = 0;
                                                int min = Math.min(xi7.s1(i82).n4.Y1.f(), zv1.d(a2));
                                                ta7Var5.f = min;
                                                ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                View b72 = lb7Var32.b();
                                                if (b72 instanceof vd2) {
                                                    fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                                }
                                                if (!z72) {
                                                    lb7Var32.s.getSwipeBack().e(lb7Var32.J);
                                                }
                                                lb7Var32.g(true, true);
                                                break;
                                            } else {
                                                ta7Var5.e = fb7Var3.u;
                                                ta7Var5.f = fb7Var3.v;
                                                wub wubVar2 = fb7Var3.W;
                                                ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var32.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                rb7Var3.b();
                                                rb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        lb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    lb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    lb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    rb7 rb7Var4 = lb7Var32.d0;
                                    if (!rb7Var4.b) {
                                        ut1 ut1Var = (ut1) rb7Var4;
                                        ut1Var.a(true);
                                        kw1 kw1Var = ut1Var.I;
                                        kw1Var.F5 = null;
                                        kw1Var.D5 = null;
                                        kw1Var.x5.f(null, null, kw1Var.l6, null);
                                        kw1Var.D6();
                                        break;
                                    } else {
                                        ut1 ut1Var2 = (ut1) rb7Var4;
                                        ut1Var2.a(true);
                                        kw1 kw1Var2 = ut1Var2.I;
                                        kw1Var2.D5 = null;
                                        kw1Var2.ec(kw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    lb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    ut1 ut1Var3 = (ut1) lb7Var32.d0;
                                    ut1Var3.a(true);
                                    kw1 kw1Var3 = ut1Var3.I;
                                    kw1Var3.x5.d(null, kw1Var3.l6);
                                    kw1Var3.D6();
                                    break;
                                case 10:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    ut1 ut1Var4 = (ut1) lb7Var32.d0;
                                    ut1Var4.a(true);
                                    kw1 kw1Var4 = ut1Var4.I;
                                    kw1Var4.Y5 = null;
                                    ys1 ys1Var = kw1Var4.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M3 = null;
                                        ys1Var.N3 = false;
                                    }
                                    ta7 ta7Var6 = kw1Var4.x5;
                                    if (ta7Var6 != null) {
                                        i52 = ((e) kw1Var4).currentAccount;
                                        pa7 pa7Var = kw1Var4.F5;
                                        ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                    }
                                    kw1Var4.D6();
                                    break;
                                case 12:
                                    ta7 ta7Var7 = lb7Var32.d0.d;
                                    if (ta7Var7.o) {
                                        boolean z8 = !ta7Var7.q;
                                        ta7Var7.q = z8;
                                        lb7Var32.H.a(z8, true);
                                        lb7Var32.I.a(ta7Var7.q, true);
                                        if (lb7Var32.r.e.size() > 0 && (message2 = ((pa7) lb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ta7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (lb7Var32.r.f.size() > 0 && (message = ((pa7) lb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ta7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        lb7Var32.i();
                                        lb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ta7 ta7Var8 = lb7Var32.d0.d;
                                    boolean z11 = ta7Var8.r;
                                    ta7Var8.r = !z11;
                                    lb7Var32.F.a(z11, true);
                                    if (lb7Var32.r.e.size() > 0 && (message4 = ((pa7) lb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ta7Var8.r;
                                    }
                                    if (lb7Var32.r.f.size() > 0 && (message3 = ((pa7) lb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ta7Var8.r;
                                    }
                                    lb7Var32.i();
                                    lb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    qb7Var3.setOnClickListener(new View.OnClickListener(lb7Var3) { // from class: za7
                        public final /* synthetic */ lb7 b;

                        {
                            this.b = lb7Var3;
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
                            byte b62 = b14;
                            lb7 lb7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    lb7Var32.d0.d.d = null;
                                    lb7Var32.e.e(false);
                                    lb7Var32.g(false, false);
                                    lb7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    fb7 fb7Var2 = lb7Var32.e;
                                    rb7 rb7Var2 = lb7Var32.d0;
                                    if (lb7Var32.a(null) != null) {
                                        if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                            wub wubVar = fb7Var2.W;
                                            pa7 a = lb7Var32.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                            ta7 ta7Var4 = rb7Var2.d;
                                            int i62 = fb7Var2.u;
                                            ta7Var4.e = i62;
                                            int i72 = fb7Var2.v;
                                            ta7Var4.f = i72;
                                            ta7Var4.d = zv1.b(i62, i72, a);
                                            rb7Var2.b();
                                            rb7Var2.a(true);
                                            break;
                                        } else {
                                            lb7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    fb7 fb7Var3 = lb7Var32.e;
                                    rb7 rb7Var3 = lb7Var32.d0;
                                    ta7 ta7Var5 = rb7Var3.d;
                                    int i82 = rb7Var3.x;
                                    boolean z72 = rb7Var3.b;
                                    if (ta7Var5.d != null && !z72) {
                                        ta7Var5.d = null;
                                        fb7Var3.e(false);
                                        lb7Var32.g(false, true);
                                        lb7Var32.l(true);
                                        break;
                                    } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i82).n4.Y1.f()) {
                                        pa7 a2 = lb7Var32.a(null);
                                        if (a2 != null) {
                                            if (!fb7Var3.w()) {
                                                ta7Var5.e = 0;
                                                int min = Math.min(xi7.s1(i82).n4.Y1.f(), zv1.d(a2));
                                                ta7Var5.f = min;
                                                ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                                View b72 = lb7Var32.b();
                                                if (b72 instanceof vd2) {
                                                    fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                                }
                                                if (!z72) {
                                                    lb7Var32.s.getSwipeBack().e(lb7Var32.J);
                                                }
                                                lb7Var32.g(true, true);
                                                break;
                                            } else {
                                                ta7Var5.e = fb7Var3.u;
                                                ta7Var5.f = fb7Var3.v;
                                                wub wubVar2 = fb7Var3.W;
                                                ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var32.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                                rb7Var3.b();
                                                rb7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        lb7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    lb7Var32.d0.c(false);
                                    break;
                                case 4:
                                    lb7Var32.d0.c(false);
                                    break;
                                case 5:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 6:
                                    rb7 rb7Var4 = lb7Var32.d0;
                                    if (!rb7Var4.b) {
                                        ut1 ut1Var = (ut1) rb7Var4;
                                        ut1Var.a(true);
                                        kw1 kw1Var = ut1Var.I;
                                        kw1Var.F5 = null;
                                        kw1Var.D5 = null;
                                        kw1Var.x5.f(null, null, kw1Var.l6, null);
                                        kw1Var.D6();
                                        break;
                                    } else {
                                        ut1 ut1Var2 = (ut1) rb7Var4;
                                        ut1Var2.a(true);
                                        kw1 kw1Var2 = ut1Var2.I;
                                        kw1Var2.D5 = null;
                                        kw1Var2.ec(kw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    lb7Var32.d0.c(true);
                                    break;
                                case 8:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 9:
                                    ut1 ut1Var3 = (ut1) lb7Var32.d0;
                                    ut1Var3.a(true);
                                    kw1 kw1Var3 = ut1Var3.I;
                                    kw1Var3.x5.d(null, kw1Var3.l6);
                                    kw1Var3.D6();
                                    break;
                                case 10:
                                    lb7Var32.d0.a(true);
                                    break;
                                case 11:
                                    ut1 ut1Var4 = (ut1) lb7Var32.d0;
                                    ut1Var4.a(true);
                                    kw1 kw1Var4 = ut1Var4.I;
                                    kw1Var4.Y5 = null;
                                    ys1 ys1Var = kw1Var4.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M3 = null;
                                        ys1Var.N3 = false;
                                    }
                                    ta7 ta7Var6 = kw1Var4.x5;
                                    if (ta7Var6 != null) {
                                        i52 = ((e) kw1Var4).currentAccount;
                                        pa7 pa7Var = kw1Var4.F5;
                                        ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                                    }
                                    kw1Var4.D6();
                                    break;
                                case 12:
                                    ta7 ta7Var7 = lb7Var32.d0.d;
                                    if (ta7Var7.o) {
                                        boolean z8 = !ta7Var7.q;
                                        ta7Var7.q = z8;
                                        lb7Var32.H.a(z8, true);
                                        lb7Var32.I.a(ta7Var7.q, true);
                                        if (lb7Var32.r.e.size() > 0 && (message2 = ((pa7) lb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = ta7Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (lb7Var32.r.f.size() > 0 && (message = ((pa7) lb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = ta7Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        lb7Var32.i();
                                        lb7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    ta7 ta7Var8 = lb7Var32.d0.d;
                                    boolean z11 = ta7Var8.r;
                                    ta7Var8.r = !z11;
                                    lb7Var32.F.a(z11, true);
                                    if (lb7Var32.r.e.size() > 0 && (message4 = ((pa7) lb7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = ta7Var8.r;
                                    }
                                    if (lb7Var32.r.f.size() > 0 && (message3 = ((pa7) lb7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = ta7Var8.r;
                                    }
                                    lb7Var32.i();
                                    lb7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    lb7Var2 = lb7Var3;
                    i2 = lb7Var2.a;
                    if (i2 == 1) {
                    }
                    m = lb7Var2.e.m(context2);
                    lb7Var2.d = m;
                    m.setElevation(bm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    lb7Var2.addView(m, k1f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
                    lb7Var2.e.Q(lb7Var2.f);
                }
            }
        } else {
            if (!njc.h(rb7Var.x).p()) {
                for (int i12 = 0; i12 < ta7Var.b.e.size(); i12++) {
                    if (((pa7) ta7Var.b.e.get(i12)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            qb7 qb7Var6 = new qb7(context, R.raw.name_hide, kh6.M0(ta7Var.j ? 2131744996 : 2131744995, null), R.raw.name_show, kh6.M0(ta7Var.j ? 2131749047 : 2131749046, null), rb7Var.G);
            this.s.a(qb7Var6, k1f.o(-1, 48));
            if (ta7Var.g) {
                qb7Var = qb7Var6;
                qb7 qb7Var7 = new qb7(context, R.raw.caption_hide, kh6.M0(2131745008, null), R.raw.caption_show, kh6.M0(2131749059, null), rb7Var.G);
                qb7Var7.a(ta7Var.l, false);
                this.s.a(qb7Var7, k1f.o(-1, 48));
                qb7Var2 = qb7Var7;
            } else {
                qb7Var = qb7Var6;
                qb7Var2 = null;
            }
            c8 c8Var9 = new c8(0, rb7Var.G, context, true, false);
            final byte b15 = 7;
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                public final /* synthetic */ lb7 b;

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
                    byte b62 = b15;
                    lb7 lb7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            lb7Var32.d0.d.d = null;
                            lb7Var32.e.e(false);
                            lb7Var32.g(false, false);
                            lb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            fb7 fb7Var2 = lb7Var32.e;
                            rb7 rb7Var2 = lb7Var32.d0;
                            if (lb7Var32.a(null) != null) {
                                if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                    wub wubVar = fb7Var2.W;
                                    pa7 a = lb7Var32.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                    ta7 ta7Var4 = rb7Var2.d;
                                    int i62 = fb7Var2.u;
                                    ta7Var4.e = i62;
                                    int i72 = fb7Var2.v;
                                    ta7Var4.f = i72;
                                    ta7Var4.d = zv1.b(i62, i72, a);
                                    rb7Var2.b();
                                    rb7Var2.a(true);
                                    break;
                                } else {
                                    lb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            fb7 fb7Var3 = lb7Var32.e;
                            rb7 rb7Var3 = lb7Var32.d0;
                            ta7 ta7Var5 = rb7Var3.d;
                            int i82 = rb7Var3.x;
                            boolean z72 = rb7Var3.b;
                            if (ta7Var5.d != null && !z72) {
                                ta7Var5.d = null;
                                fb7Var3.e(false);
                                lb7Var32.g(false, true);
                                lb7Var32.l(true);
                                break;
                            } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i82).n4.Y1.f()) {
                                pa7 a2 = lb7Var32.a(null);
                                if (a2 != null) {
                                    if (!fb7Var3.w()) {
                                        ta7Var5.e = 0;
                                        int min = Math.min(xi7.s1(i82).n4.Y1.f(), zv1.d(a2));
                                        ta7Var5.f = min;
                                        ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                        View b72 = lb7Var32.b();
                                        if (b72 instanceof vd2) {
                                            fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                        }
                                        if (!z72) {
                                            lb7Var32.s.getSwipeBack().e(lb7Var32.J);
                                        }
                                        lb7Var32.g(true, true);
                                        break;
                                    } else {
                                        ta7Var5.e = fb7Var3.u;
                                        ta7Var5.f = fb7Var3.v;
                                        wub wubVar2 = fb7Var3.W;
                                        ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var32.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                        rb7Var3.b();
                                        rb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                lb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            lb7Var32.d0.c(false);
                            break;
                        case 4:
                            lb7Var32.d0.c(false);
                            break;
                        case 5:
                            lb7Var32.d0.a(true);
                            break;
                        case 6:
                            rb7 rb7Var4 = lb7Var32.d0;
                            if (!rb7Var4.b) {
                                ut1 ut1Var = (ut1) rb7Var4;
                                ut1Var.a(true);
                                kw1 kw1Var = ut1Var.I;
                                kw1Var.F5 = null;
                                kw1Var.D5 = null;
                                kw1Var.x5.f(null, null, kw1Var.l6, null);
                                kw1Var.D6();
                                break;
                            } else {
                                ut1 ut1Var2 = (ut1) rb7Var4;
                                ut1Var2.a(true);
                                kw1 kw1Var2 = ut1Var2.I;
                                kw1Var2.D5 = null;
                                kw1Var2.ec(kw1Var2.F5);
                                break;
                            }
                        case 7:
                            lb7Var32.d0.c(true);
                            break;
                        case 8:
                            lb7Var32.d0.a(true);
                            break;
                        case 9:
                            ut1 ut1Var3 = (ut1) lb7Var32.d0;
                            ut1Var3.a(true);
                            kw1 kw1Var3 = ut1Var3.I;
                            kw1Var3.x5.d(null, kw1Var3.l6);
                            kw1Var3.D6();
                            break;
                        case 10:
                            lb7Var32.d0.a(true);
                            break;
                        case 11:
                            ut1 ut1Var4 = (ut1) lb7Var32.d0;
                            ut1Var4.a(true);
                            kw1 kw1Var4 = ut1Var4.I;
                            kw1Var4.Y5 = null;
                            ys1 ys1Var = kw1Var4.a0;
                            if (ys1Var != null) {
                                ys1Var.M3 = null;
                                ys1Var.N3 = false;
                            }
                            ta7 ta7Var6 = kw1Var4.x5;
                            if (ta7Var6 != null) {
                                i52 = ((e) kw1Var4).currentAccount;
                                pa7 pa7Var = kw1Var4.F5;
                                ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                            }
                            kw1Var4.D6();
                            break;
                        case 12:
                            ta7 ta7Var7 = lb7Var32.d0.d;
                            if (ta7Var7.o) {
                                boolean z8 = !ta7Var7.q;
                                ta7Var7.q = z8;
                                lb7Var32.H.a(z8, true);
                                lb7Var32.I.a(ta7Var7.q, true);
                                if (lb7Var32.r.e.size() > 0 && (message2 = ((pa7) lb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = ta7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (lb7Var32.r.f.size() > 0 && (message = ((pa7) lb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = ta7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                lb7Var32.i();
                                lb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            ta7 ta7Var8 = lb7Var32.d0.d;
                            boolean z11 = ta7Var8.r;
                            ta7Var8.r = !z11;
                            lb7Var32.F.a(z11, true);
                            if (lb7Var32.r.e.size() > 0 && (message4 = ((pa7) lb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ta7Var8.r;
                            }
                            if (lb7Var32.r.f.size() > 0 && (message3 = ((pa7) lb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ta7Var8.r;
                            }
                            lb7Var32.i();
                            lb7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var9.k(kh6.M0(2131752506, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, k1f.o(-1, 48));
            l8 l8Var4 = new l8(context, nb7Var);
            lxb.i(l8Var4, lxb.K(0.06f, nwb.E8), nb7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(l8Var4, k1f.o(-1, 8));
            c8 c8Var10 = new c8(1, rb7Var.G, context, false, false);
            c8Var10.k(kh6.M0(2131754203, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                public final /* synthetic */ lb7 b;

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
                    byte b62 = b16;
                    lb7 lb7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            lb7Var32.d0.d.d = null;
                            lb7Var32.e.e(false);
                            lb7Var32.g(false, false);
                            lb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            fb7 fb7Var2 = lb7Var32.e;
                            rb7 rb7Var2 = lb7Var32.d0;
                            if (lb7Var32.a(null) != null) {
                                if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                    wub wubVar = fb7Var2.W;
                                    pa7 a = lb7Var32.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                    ta7 ta7Var4 = rb7Var2.d;
                                    int i62 = fb7Var2.u;
                                    ta7Var4.e = i62;
                                    int i72 = fb7Var2.v;
                                    ta7Var4.f = i72;
                                    ta7Var4.d = zv1.b(i62, i72, a);
                                    rb7Var2.b();
                                    rb7Var2.a(true);
                                    break;
                                } else {
                                    lb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            fb7 fb7Var3 = lb7Var32.e;
                            rb7 rb7Var3 = lb7Var32.d0;
                            ta7 ta7Var5 = rb7Var3.d;
                            int i82 = rb7Var3.x;
                            boolean z72 = rb7Var3.b;
                            if (ta7Var5.d != null && !z72) {
                                ta7Var5.d = null;
                                fb7Var3.e(false);
                                lb7Var32.g(false, true);
                                lb7Var32.l(true);
                                break;
                            } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i82).n4.Y1.f()) {
                                pa7 a2 = lb7Var32.a(null);
                                if (a2 != null) {
                                    if (!fb7Var3.w()) {
                                        ta7Var5.e = 0;
                                        int min = Math.min(xi7.s1(i82).n4.Y1.f(), zv1.d(a2));
                                        ta7Var5.f = min;
                                        ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                        View b72 = lb7Var32.b();
                                        if (b72 instanceof vd2) {
                                            fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                        }
                                        if (!z72) {
                                            lb7Var32.s.getSwipeBack().e(lb7Var32.J);
                                        }
                                        lb7Var32.g(true, true);
                                        break;
                                    } else {
                                        ta7Var5.e = fb7Var3.u;
                                        ta7Var5.f = fb7Var3.v;
                                        wub wubVar2 = fb7Var3.W;
                                        ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var32.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                        rb7Var3.b();
                                        rb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                lb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            lb7Var32.d0.c(false);
                            break;
                        case 4:
                            lb7Var32.d0.c(false);
                            break;
                        case 5:
                            lb7Var32.d0.a(true);
                            break;
                        case 6:
                            rb7 rb7Var4 = lb7Var32.d0;
                            if (!rb7Var4.b) {
                                ut1 ut1Var = (ut1) rb7Var4;
                                ut1Var.a(true);
                                kw1 kw1Var = ut1Var.I;
                                kw1Var.F5 = null;
                                kw1Var.D5 = null;
                                kw1Var.x5.f(null, null, kw1Var.l6, null);
                                kw1Var.D6();
                                break;
                            } else {
                                ut1 ut1Var2 = (ut1) rb7Var4;
                                ut1Var2.a(true);
                                kw1 kw1Var2 = ut1Var2.I;
                                kw1Var2.D5 = null;
                                kw1Var2.ec(kw1Var2.F5);
                                break;
                            }
                        case 7:
                            lb7Var32.d0.c(true);
                            break;
                        case 8:
                            lb7Var32.d0.a(true);
                            break;
                        case 9:
                            ut1 ut1Var3 = (ut1) lb7Var32.d0;
                            ut1Var3.a(true);
                            kw1 kw1Var3 = ut1Var3.I;
                            kw1Var3.x5.d(null, kw1Var3.l6);
                            kw1Var3.D6();
                            break;
                        case 10:
                            lb7Var32.d0.a(true);
                            break;
                        case 11:
                            ut1 ut1Var4 = (ut1) lb7Var32.d0;
                            ut1Var4.a(true);
                            kw1 kw1Var4 = ut1Var4.I;
                            kw1Var4.Y5 = null;
                            ys1 ys1Var = kw1Var4.a0;
                            if (ys1Var != null) {
                                ys1Var.M3 = null;
                                ys1Var.N3 = false;
                            }
                            ta7 ta7Var6 = kw1Var4.x5;
                            if (ta7Var6 != null) {
                                i52 = ((e) kw1Var4).currentAccount;
                                pa7 pa7Var = kw1Var4.F5;
                                ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                            }
                            kw1Var4.D6();
                            break;
                        case 12:
                            ta7 ta7Var7 = lb7Var32.d0.d;
                            if (ta7Var7.o) {
                                boolean z8 = !ta7Var7.q;
                                ta7Var7.q = z8;
                                lb7Var32.H.a(z8, true);
                                lb7Var32.I.a(ta7Var7.q, true);
                                if (lb7Var32.r.e.size() > 0 && (message2 = ((pa7) lb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = ta7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (lb7Var32.r.f.size() > 0 && (message = ((pa7) lb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = ta7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                lb7Var32.i();
                                lb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            ta7 ta7Var8 = lb7Var32.d0.d;
                            boolean z11 = ta7Var8.r;
                            ta7Var8.r = !z11;
                            lb7Var32.F.a(z11, true);
                            if (lb7Var32.r.e.size() > 0 && (message4 = ((pa7) lb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ta7Var8.r;
                            }
                            if (lb7Var32.r.f.size() > 0 && (message3 = ((pa7) lb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ta7Var8.r;
                            }
                            lb7Var32.i();
                            lb7Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, k1f.o(-1, 48));
            c8 c8Var11 = new c8(1, rb7Var.G, context, false, true);
            c8Var11.k(kh6.M0(2131751320, null), R.drawable.msg_delete, null);
            int i13 = nwb.q7;
            int i14 = nwb.p7;
            c8Var11.c(i13, i14);
            final byte b17 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: za7
                public final /* synthetic */ lb7 b;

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
                    byte b62 = b17;
                    lb7 lb7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            lb7Var32.d0.d.d = null;
                            lb7Var32.e.e(false);
                            lb7Var32.g(false, false);
                            lb7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            fb7 fb7Var2 = lb7Var32.e;
                            rb7 rb7Var2 = lb7Var32.d0;
                            if (lb7Var32.a(null) != null) {
                                if (fb7Var2.v - fb7Var2.u <= xi7.s1(rb7Var2.x).n4.Y1.f()) {
                                    wub wubVar = fb7Var2.W;
                                    pa7 a = lb7Var32.a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                                    ta7 ta7Var4 = rb7Var2.d;
                                    int i62 = fb7Var2.u;
                                    ta7Var4.e = i62;
                                    int i72 = fb7Var2.v;
                                    ta7Var4.f = i72;
                                    ta7Var4.d = zv1.b(i62, i72, a);
                                    rb7Var2.b();
                                    rb7Var2.a(true);
                                    break;
                                } else {
                                    lb7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            fb7 fb7Var3 = lb7Var32.e;
                            rb7 rb7Var3 = lb7Var32.d0;
                            ta7 ta7Var5 = rb7Var3.d;
                            int i82 = rb7Var3.x;
                            boolean z72 = rb7Var3.b;
                            if (ta7Var5.d != null && !z72) {
                                ta7Var5.d = null;
                                fb7Var3.e(false);
                                lb7Var32.g(false, true);
                                lb7Var32.l(true);
                                break;
                            } else if (fb7Var3.v - fb7Var3.u <= xi7.s1(i82).n4.Y1.f()) {
                                pa7 a2 = lb7Var32.a(null);
                                if (a2 != null) {
                                    if (!fb7Var3.w()) {
                                        ta7Var5.e = 0;
                                        int min = Math.min(xi7.s1(i82).n4.Y1.f(), zv1.d(a2));
                                        ta7Var5.f = min;
                                        ta7Var5.d = zv1.b(ta7Var5.e, min, a2);
                                        View b72 = lb7Var32.b();
                                        if (b72 instanceof vd2) {
                                            fb7Var3.Z((vd2) b72, ta7Var5.e, ta7Var5.f);
                                        }
                                        if (!z72) {
                                            lb7Var32.s.getSwipeBack().e(lb7Var32.J);
                                        }
                                        lb7Var32.g(true, true);
                                        break;
                                    } else {
                                        ta7Var5.e = fb7Var3.u;
                                        ta7Var5.f = fb7Var3.v;
                                        wub wubVar2 = fb7Var3.W;
                                        ta7Var5.d = zv1.b(ta7Var5.e, ta7Var5.f, lb7Var32.a(wubVar2 != null ? ((vd2) wubVar2).getMessageObject() : null));
                                        rb7Var3.b();
                                        rb7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                lb7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            lb7Var32.d0.c(false);
                            break;
                        case 4:
                            lb7Var32.d0.c(false);
                            break;
                        case 5:
                            lb7Var32.d0.a(true);
                            break;
                        case 6:
                            rb7 rb7Var4 = lb7Var32.d0;
                            if (!rb7Var4.b) {
                                ut1 ut1Var = (ut1) rb7Var4;
                                ut1Var.a(true);
                                kw1 kw1Var = ut1Var.I;
                                kw1Var.F5 = null;
                                kw1Var.D5 = null;
                                kw1Var.x5.f(null, null, kw1Var.l6, null);
                                kw1Var.D6();
                                break;
                            } else {
                                ut1 ut1Var2 = (ut1) rb7Var4;
                                ut1Var2.a(true);
                                kw1 kw1Var2 = ut1Var2.I;
                                kw1Var2.D5 = null;
                                kw1Var2.ec(kw1Var2.F5);
                                break;
                            }
                        case 7:
                            lb7Var32.d0.c(true);
                            break;
                        case 8:
                            lb7Var32.d0.a(true);
                            break;
                        case 9:
                            ut1 ut1Var3 = (ut1) lb7Var32.d0;
                            ut1Var3.a(true);
                            kw1 kw1Var3 = ut1Var3.I;
                            kw1Var3.x5.d(null, kw1Var3.l6);
                            kw1Var3.D6();
                            break;
                        case 10:
                            lb7Var32.d0.a(true);
                            break;
                        case 11:
                            ut1 ut1Var4 = (ut1) lb7Var32.d0;
                            ut1Var4.a(true);
                            kw1 kw1Var4 = ut1Var4.I;
                            kw1Var4.Y5 = null;
                            ys1 ys1Var = kw1Var4.a0;
                            if (ys1Var != null) {
                                ys1Var.M3 = null;
                                ys1Var.N3 = false;
                            }
                            ta7 ta7Var6 = kw1Var4.x5;
                            if (ta7Var6 != null) {
                                i52 = ((e) kw1Var4).currentAccount;
                                pa7 pa7Var = kw1Var4.F5;
                                ta7Var6.e(i52, null, null, pa7Var == kw1Var4.m4 ? null : pa7Var, kw1Var4.D5, kw1Var4.H5);
                            }
                            kw1Var4.D6();
                            break;
                        case 12:
                            ta7 ta7Var7 = lb7Var32.d0.d;
                            if (ta7Var7.o) {
                                boolean z8 = !ta7Var7.q;
                                ta7Var7.q = z8;
                                lb7Var32.H.a(z8, true);
                                lb7Var32.I.a(ta7Var7.q, true);
                                if (lb7Var32.r.e.size() > 0 && (message2 = ((pa7) lb7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = ta7Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (lb7Var32.r.f.size() > 0 && (message = ((pa7) lb7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = ta7Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                lb7Var32.i();
                                lb7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            ta7 ta7Var8 = lb7Var32.d0.d;
                            boolean z11 = ta7Var8.r;
                            ta7Var8.r = !z11;
                            lb7Var32.F.a(z11, true);
                            if (lb7Var32.r.e.size() > 0 && (message4 = ((pa7) lb7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = ta7Var8.r;
                            }
                            if (lb7Var32.r.f.size() > 0 && (message3 = ((pa7) lb7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = ta7Var8.r;
                            }
                            lb7Var32.i();
                            lb7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i14);
            this.s.a(c8Var11, k1f.o(-1, 48));
            qb7 qb7Var8 = qb7Var;
            qb7Var8.a(ta7Var.k, false);
            qb7 qb7Var9 = qb7Var2;
            lb7 lb7Var4 = this;
            qb7Var8.setOnClickListener(new db7(this, z, context, qb7Var9, qb7Var8, (byte) 0));
            lb7Var = lb7Var4;
            if (qb7Var9 != null) {
                qb7Var9.setOnClickListener(new n15(lb7Var4, qb7Var9, qb7Var8, (byte) 8));
                lb7Var = lb7Var4;
            }
        }
        context2 = context;
        lb7Var2 = lb7Var;
        i2 = lb7Var2.a;
        if (i2 == 1) {
        }
        m = lb7Var2.e.m(context2);
        lb7Var2.d = m;
        m.setElevation(bm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        lb7Var2.addView(m, k1f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / bm.p, 0.0f, 0.0f));
        lb7Var2.e.Q(lb7Var2.f);
    }

    public final pa7 a(pa7 pa7Var) {
        ka7 ka7Var;
        ta7 ta7Var = this.d0.d;
        ra7 ra7Var = ta7Var.a;
        if (ra7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = ra7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (ka7Var = (ka7) ta7Var.a.d.valueAt(0)) == null) {
            return (pa7) ta7Var.a.e.get(0);
        }
        if (ka7Var.i) {
            if (pa7Var != null) {
                return pa7Var;
            }
            zv1 zv1Var = ta7Var.d;
            if (zv1Var != null) {
                return zv1Var.a;
            }
        }
        return ka7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        pa7 a = a(null);
        if (a != null) {
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                cq5 cq5Var = (cq5) childAt;
                i = (cq5Var.getMessageObject() == null || !(cq5Var.getMessageObject() == a || cq5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final ka7 c(pa7 pa7Var) {
        if (pa7Var.d1() == 0) {
            return null;
        }
        ka7 ka7Var = (ka7) this.r.d.get(pa7Var.d1());
        if (ka7Var == null || (ka7Var.d.size() > 1 && ka7Var.d(pa7Var) != null)) {
            return ka7Var;
        }
        return null;
    }

    public final boolean d(vd2 vd2Var) {
        pa7 a;
        if (vd2Var == null || vd2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return vd2Var.getMessageObject() == a || vd2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ha1 ha1Var = this.b;
        ya7 ya7Var = this.c;
        if (z) {
            ya7Var.setTranslationY(0.0f);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ya7Var.setTranslationY(i);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ha1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ha1Var.getX();
        avb avbVar = this.d;
        avbVar.setTranslationX(x);
        avbVar.setTranslationY(ha1Var.getY());
    }

    public final void f() {
        rb7 rb7Var = this.d0;
        new m41(rb7Var, rb7Var.G).I(R.raw.error, kh6.M0(2131746103, null), kh6.M0(2131746102, null)).j();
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
        eb7 eb7Var = this.x;
        eb7 eb7Var2 = this.w;
        if (!z2) {
            if (eb7Var2 != null) {
                eb7Var2.setAlpha(!z ? 1.0f : 0.0f);
                eb7Var2.setVisibility(!z ? 0 : 4);
            }
            if (eb7Var != null) {
                eb7Var.setAlpha(z ? 1.0f : 0.0f);
                eb7Var.setVisibility(z ? 0 : 4);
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
        if (eb7Var2 != null) {
            eb7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(eb7Var2, (Property<eb7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (eb7Var != null) {
            eb7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(eb7Var, (Property<eb7, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.setInterpolator(t63.h);
        this.Q.addListener(new si4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(vd2 vd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            ta7 ta7Var = this.d0.d;
            if (!ta7Var.n && (uRLSpan = ta7Var.w) != null && (webPage = ta7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                vd2Var.q3(uRLSpan);
                return;
            }
        }
        vd2Var.q3(null);
    }

    public final void i() {
        int i;
        rb7 rb7Var = this.d0;
        ta7 ta7Var = rb7Var.d;
        hb7 hb7Var = this.h;
        if (hb7Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            pa7 pa7Var = (pa7) this.r.f.get(i2);
            pa7Var.M1 = true;
            pa7Var.h2 = rb7Var.a;
            boolean z = ta7Var.k;
            TLRPC.Message message = pa7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                pa7Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                pa7Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = ta7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = pa7Var.k.media;
                        messageMedia2.webpage = ta7Var.v;
                        boolean z2 = ta7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        pa7Var.y = null;
                        pa7Var.o0();
                        pa7Var.p0 = null;
                        pa7Var.q0 = null;
                        pa7Var.n0 = null;
                        pa7Var.o0 = null;
                        pa7Var.r0(true);
                        pa7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (ta7Var.l) {
                pa7Var.z = null;
            } else {
                pa7Var.k0();
            }
            if (pa7Var.T3()) {
                sa7 sa7Var = (sa7) pa7Var.k.media;
                sa7Var.results.total_voters = ta7Var.l ? 0 : sa7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !ta7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            hb7Var.U((ka7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        rb7 rb7Var = this.d0;
        boolean z = rb7Var.w;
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
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            ra7 ra7Var = this.r;
            if (ra7Var == null || i2 == 0 || i2 > ra7Var.f.size()) {
                this.S = 0;
            } else {
                int d = k10.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((cvVar.getMeasuredHeight() - this.S) + d) - ((int) ((((bm.q.y - (Build.VERSION.SDK_INT >= 35 ? bm.n : 0)) * 0.8f) - this.a0) - bm.M(8.0f))), this.S);
            }
            float y = nq1.y(getMeasuredHeight() - bm.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - bm.M(8.0f)), 2.0f, bm.M(8.0f)) - this.S;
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
        ValueAnimator valueAnimator = rb7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        rb7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ab7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                lb7 lb7Var = lb7.this;
                int i5 = (int) ((lb7Var.S * floatValue) + (i * f3));
                lb7Var.U = i5;
                lb7Var.e((lb7Var.T * floatValue) + (f * f3), i5);
            }
        });
        rb7Var.h.setDuration(250L);
        rb7Var.h.setInterpolator(zc2.V);
        rb7Var.h.addListener(new cx4((Object) this, (byte) 24));
        bm.g3(rb7Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        pa7 pa7Var;
        rb7 rb7Var = this.d0;
        ta7 ta7Var = rb7Var.d;
        if (this.a == 0) {
            fb7 fb7Var = this.e;
            if (fb7Var.v - fb7Var.u <= xi7.s1(rb7Var.x).n4.Y1.f()) {
                wub wubVar = fb7Var.W;
                pa7 a = a(wubVar != null ? ((vd2) wubVar).getMessageObject() : null);
                if (ta7Var.d != null && fb7Var.w()) {
                    ta7Var.e = fb7Var.u;
                    ta7Var.f = fb7Var.v;
                    if (a != null) {
                        zv1 zv1Var = ta7Var.d;
                        if (zv1Var.m || (pa7Var = zv1Var.a) == null || pa7Var.f1() != a.f1()) {
                            ta7Var.d = zv1.b(ta7Var.e, ta7Var.f, a);
                            rb7Var.b();
                        }
                    }
                }
                fb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        rb7 rb7Var = this.d0;
        TLRPC.User user = rb7Var.n;
        ta7 ta7Var = rb7Var.d;
        TLRPC.Chat chat = rb7Var.r;
        ya7 ya7Var = this.c;
        int i = this.a;
        if (i == 1) {
            ra7 ra7Var = ta7Var.b;
            ya7Var.b(kh6.G(ra7Var == null ? 0 : ra7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            ya7Var.a(!ta7Var.h ? ta7Var.m ? user != null ? kh6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, sx2.m(0, user.first_name, user.last_name)) : (!we2.T(chat) || chat.megagroup) ? kh6.M0(2131750530, null) : kh6.M0(2131750531, null) : user != null ? kh6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, sx2.m(0, user.first_name, user.last_name)) : (!we2.T(chat) || chat.megagroup) ? kh6.M0(2131750533, null) : kh6.M0(2131750534, null) : !ta7Var.k ? user != null ? kh6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, sx2.m(0, user.first_name, user.last_name)) : (!we2.T(chat) || chat.megagroup) ? kh6.M0(2131750530, null) : kh6.M0(2131750531, null) : user != null ? kh6.a0("ForwardPreviewSendersNameHidden", null, 2131750535, sx2.m(0, user.first_name, user.last_name)) : (!we2.T(chat) || chat.megagroup) ? kh6.M0(2131750533, null) : kh6.M0(2131750534, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    ya7Var.b(kh6.M0(2131748283, null), z);
                    ya7Var.a(kh6.M0(2131748284, null), z);
                    return;
                }
                return;
            }
            if (ta7Var.d == null || !ta7Var.a.j) {
                ya7Var.b(kh6.M0(2131748280, null), z);
                ya7Var.a(ta7Var.a.j ? kh6.M0(2131748281, null) : "", z);
            } else {
                ya7Var.b(kh6.M0(2131746548, null), z);
                ya7Var.a(kh6.M0(2131746547, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new gm3(this, (byte) 28));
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
        rb7 rb7Var = this.d0;
        rb7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = rb7Var.w;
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
                pa7 pa7Var = (pa7) this.r.f.get(i4);
                pa7Var.d2 = rb7Var.w ? ha1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - bm.M(16.0f);
                pa7Var.S1 = false;
                pa7Var.M1 = true;
                is isVar = this.n;
                if (isVar != null) {
                    isVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
