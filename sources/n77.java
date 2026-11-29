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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n77 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final a8 E;
    public final s77 F;
    public final FrameLayout G;
    public final s77 H;
    public final s77 I;
    public final int J;
    public final oz6 K;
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
    public final y91 b;
    public int b0;
    public final a77 c;
    public boolean c0;
    public final npb d;
    public final /* synthetic */ t77 d0;
    public final h77 e;
    public final fv f;
    public final j77 h;
    public final js n;
    public u67 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final g77 w;
    public final g77 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, wrb] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n77(t77 t77Var, Context context, int i) {
        super(r5);
        w67 w67Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        n77 n77Var;
        boolean z;
        s77 s77Var;
        s77 s77Var2;
        n77 n77Var2;
        int i2;
        npb m;
        boolean z2;
        ?? r11;
        int i3;
        w67 w67Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = t77Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new oz6((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new a7(this, (byte) 11));
        byte b3 = 6;
        y91 y91Var = new y91(b3, context3, this);
        this.b = y91Var;
        p77 p77Var = t77Var.G;
        boolean z4 = t77Var.b;
        w67 w67Var3 = t77Var.d;
        Drawable l = ((xv1) p77Var).l();
        if (((xv1) p77Var).f == null) {
            int i4 = brb.a;
        }
        y91Var.U(l);
        y91Var.setOccupyStatusBar(false);
        y91Var.setOutlineProvider(new dm0(this, b3));
        y91Var.setClipToOutline(true);
        y91Var.setElevation(hm.L(4.0f));
        a77 a77Var = new a77(context3, p77Var);
        this.c = a77Var;
        asb.h(brb.s8, p77Var, a77Var);
        h77 h77Var = new h77(this);
        this.e = h77Var;
        h77Var.D = new us1(this, b);
        byte b4 = 26;
        fv fvVar = new fv(this, context3, p77Var, b4);
        this.f = fvVar;
        j77 j77Var = new j77(this, fvVar, p77Var);
        this.h = j77Var;
        fvVar.setItemAnimator(j77Var);
        fvVar.setOnScrollListener(new wp2(this, b4));
        fvVar.setOnItemClickListener(new k77(this));
        js jsVar = new js(this, (byte) 5);
        this.n = jsVar;
        fvVar.setAdapter(jsVar);
        fvVar.setPadding(0, hm.L(4.0f), 0, hm.L(4.0f));
        z57 z57Var = new z57(this, b);
        byte b5 = 9;
        z57Var.O = new as1(this, b5);
        fvVar.setClipToPadding(false);
        fvVar.setLayoutManager(z57Var);
        fvVar.i(new bs1(b5));
        y91Var.addView(fvVar);
        addView(y91Var, dve.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        y91Var.addView(a77Var, dve.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, p77Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new e77(this, (byte) 1));
        jm0 c = t77Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(swd.k(p77Var));
        c.r(hm.L(8.0f));
        c.S.e = true;
        c.s(hm.L(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, dve.c(-2.0f, -2));
        if (i == 0) {
            u67 u67Var = w67Var3.a;
            boolean z5 = w67Var3.s;
            if (u67Var != null) {
                boolean z6 = u67Var.j;
                float f = 48.0f;
                if (!z6 || w67Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    w67Var = w67Var3;
                } else {
                    LinearLayout j = mk9.j(context3, 1);
                    if (z4) {
                        i3 = 2131746125;
                        w67Var2 = w67Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        w67Var2 = w67Var3;
                        obj = null;
                        a8 a8Var = new a8(0, t77Var.G, context3, true, false);
                        a8Var.j(nd6.M0(2131753717, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                            public final /* synthetic */ n77 b;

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
                                n77 n77Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        n77Var3.d0.d.d = null;
                                        n77Var3.e.e(false);
                                        n77Var3.g(false, false);
                                        n77Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        h77 h77Var2 = n77Var3.e;
                                        t77 t77Var2 = n77Var3.d0;
                                        if (n77Var3.a(null) != null) {
                                            if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                                jpb jpbVar = h77Var2.W;
                                                s67 a = n77Var3.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                                w67 w67Var4 = t77Var2.d;
                                                int i6 = h77Var2.u;
                                                w67Var4.e = i6;
                                                int i7 = h77Var2.v;
                                                w67Var4.f = i7;
                                                w67Var4.d = ov1.b(i6, i7, a);
                                                t77Var2.b();
                                                t77Var2.a(true);
                                                break;
                                            } else {
                                                n77Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        h77 h77Var3 = n77Var3.e;
                                        t77 t77Var3 = n77Var3.d0;
                                        w67 w67Var5 = t77Var3.d;
                                        int i8 = t77Var3.x;
                                        boolean z7 = t77Var3.b;
                                        if (w67Var5.d != null && !z7) {
                                            w67Var5.d = null;
                                            h77Var3.e(false);
                                            n77Var3.g(false, true);
                                            n77Var3.l(true);
                                            break;
                                        } else if (h77Var3.v - h77Var3.u <= ye7.t1(i8).m4.V1.f()) {
                                            s67 a2 = n77Var3.a(null);
                                            if (a2 != null) {
                                                if (!h77Var3.w()) {
                                                    w67Var5.e = 0;
                                                    int min = Math.min(ye7.t1(i8).m4.V1.f(), ov1.d(a2));
                                                    w67Var5.f = min;
                                                    w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                    View b7 = n77Var3.b();
                                                    if (b7 instanceof bd2) {
                                                        h77Var3.Z((bd2) b7, w67Var5.e, w67Var5.f);
                                                    }
                                                    if (!z7) {
                                                        n77Var3.s.getSwipeBack().e(n77Var3.J);
                                                    }
                                                    n77Var3.g(true, true);
                                                    break;
                                                } else {
                                                    w67Var5.e = h77Var3.u;
                                                    w67Var5.f = h77Var3.v;
                                                    jpb jpbVar2 = h77Var3.W;
                                                    w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var3.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                    t77Var3.b();
                                                    t77Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            n77Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        n77Var3.d0.c(false);
                                        break;
                                    case 4:
                                        n77Var3.d0.c(false);
                                        break;
                                    case 5:
                                        n77Var3.d0.a(true);
                                        break;
                                    case 6:
                                        t77 t77Var4 = n77Var3.d0;
                                        if (!t77Var4.b) {
                                            kt1 kt1Var = (kt1) t77Var4;
                                            kt1Var.a(true);
                                            zv1 zv1Var = kt1Var.I;
                                            zv1Var.F5 = null;
                                            zv1Var.D5 = null;
                                            zv1Var.x5.f(null, null, zv1Var.l6, null);
                                            zv1Var.D6();
                                            break;
                                        } else {
                                            kt1 kt1Var2 = (kt1) t77Var4;
                                            kt1Var2.a(true);
                                            zv1 zv1Var2 = kt1Var2.I;
                                            zv1Var2.D5 = null;
                                            zv1Var2.ec(zv1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        n77Var3.d0.c(true);
                                        break;
                                    case 8:
                                        n77Var3.d0.a(true);
                                        break;
                                    case 9:
                                        kt1 kt1Var3 = (kt1) n77Var3.d0;
                                        kt1Var3.a(true);
                                        zv1 zv1Var3 = kt1Var3.I;
                                        zv1Var3.x5.d(null, zv1Var3.l6);
                                        zv1Var3.D6();
                                        break;
                                    case 10:
                                        n77Var3.d0.a(true);
                                        break;
                                    case 11:
                                        kt1 kt1Var4 = (kt1) n77Var3.d0;
                                        kt1Var4.a(true);
                                        zv1 zv1Var4 = kt1Var4.I;
                                        zv1Var4.Y5 = null;
                                        ns1 ns1Var = zv1Var4.a0;
                                        if (ns1Var != null) {
                                            ns1Var.M3 = null;
                                            ns1Var.N3 = false;
                                        }
                                        w67 w67Var6 = zv1Var4.x5;
                                        if (w67Var6 != null) {
                                            i5 = ((e) zv1Var4).currentAccount;
                                            s67 s67Var = zv1Var4.F5;
                                            w67Var6.e(i5, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                        }
                                        zv1Var4.D6();
                                        break;
                                    case 12:
                                        w67 w67Var7 = n77Var3.d0.d;
                                        if (w67Var7.o) {
                                            boolean z8 = !w67Var7.q;
                                            w67Var7.q = z8;
                                            n77Var3.H.a(z8, true);
                                            n77Var3.I.a(w67Var7.q, true);
                                            if (n77Var3.r.e.size() > 0 && (message2 = ((s67) n77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = w67Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (n77Var3.r.f.size() > 0 && (message = ((s67) n77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = w67Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            n77Var3.i();
                                            n77Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        w67 w67Var8 = n77Var3.d0.d;
                                        boolean z11 = w67Var8.r;
                                        w67Var8.r = !z11;
                                        n77Var3.F.a(z11, true);
                                        if (n77Var3.r.e.size() > 0 && (message4 = ((s67) n77Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = w67Var8.r;
                                        }
                                        if (n77Var3.r.f.size() > 0 && (message3 = ((s67) n77Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = w67Var8.r;
                                        }
                                        n77Var3.i();
                                        n77Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var, dve.o(-1, 48));
                        j8 j8Var = new j8(context3, p77Var);
                        asb.i(j8Var, asb.K(0.06f, brb.E8), p77Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(j8Var, dve.o(-1, 8));
                        a8 a8Var2 = new a8(0, t77Var.G, context3, false, true);
                        i3 = 2131746125;
                        a8Var2.j(nd6.M0(2131746125, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                            public final /* synthetic */ n77 b;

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
                                n77 n77Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        n77Var3.d0.d.d = null;
                                        n77Var3.e.e(false);
                                        n77Var3.g(false, false);
                                        n77Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        h77 h77Var2 = n77Var3.e;
                                        t77 t77Var2 = n77Var3.d0;
                                        if (n77Var3.a(null) != null) {
                                            if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                                jpb jpbVar = h77Var2.W;
                                                s67 a = n77Var3.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                                w67 w67Var4 = t77Var2.d;
                                                int i6 = h77Var2.u;
                                                w67Var4.e = i6;
                                                int i7 = h77Var2.v;
                                                w67Var4.f = i7;
                                                w67Var4.d = ov1.b(i6, i7, a);
                                                t77Var2.b();
                                                t77Var2.a(true);
                                                break;
                                            } else {
                                                n77Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        h77 h77Var3 = n77Var3.e;
                                        t77 t77Var3 = n77Var3.d0;
                                        w67 w67Var5 = t77Var3.d;
                                        int i8 = t77Var3.x;
                                        boolean z72 = t77Var3.b;
                                        if (w67Var5.d != null && !z72) {
                                            w67Var5.d = null;
                                            h77Var3.e(false);
                                            n77Var3.g(false, true);
                                            n77Var3.l(true);
                                            break;
                                        } else if (h77Var3.v - h77Var3.u <= ye7.t1(i8).m4.V1.f()) {
                                            s67 a2 = n77Var3.a(null);
                                            if (a2 != null) {
                                                if (!h77Var3.w()) {
                                                    w67Var5.e = 0;
                                                    int min = Math.min(ye7.t1(i8).m4.V1.f(), ov1.d(a2));
                                                    w67Var5.f = min;
                                                    w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                    View b7 = n77Var3.b();
                                                    if (b7 instanceof bd2) {
                                                        h77Var3.Z((bd2) b7, w67Var5.e, w67Var5.f);
                                                    }
                                                    if (!z72) {
                                                        n77Var3.s.getSwipeBack().e(n77Var3.J);
                                                    }
                                                    n77Var3.g(true, true);
                                                    break;
                                                } else {
                                                    w67Var5.e = h77Var3.u;
                                                    w67Var5.f = h77Var3.v;
                                                    jpb jpbVar2 = h77Var3.W;
                                                    w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var3.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                    t77Var3.b();
                                                    t77Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            n77Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        n77Var3.d0.c(false);
                                        break;
                                    case 4:
                                        n77Var3.d0.c(false);
                                        break;
                                    case 5:
                                        n77Var3.d0.a(true);
                                        break;
                                    case 6:
                                        t77 t77Var4 = n77Var3.d0;
                                        if (!t77Var4.b) {
                                            kt1 kt1Var = (kt1) t77Var4;
                                            kt1Var.a(true);
                                            zv1 zv1Var = kt1Var.I;
                                            zv1Var.F5 = null;
                                            zv1Var.D5 = null;
                                            zv1Var.x5.f(null, null, zv1Var.l6, null);
                                            zv1Var.D6();
                                            break;
                                        } else {
                                            kt1 kt1Var2 = (kt1) t77Var4;
                                            kt1Var2.a(true);
                                            zv1 zv1Var2 = kt1Var2.I;
                                            zv1Var2.D5 = null;
                                            zv1Var2.ec(zv1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        n77Var3.d0.c(true);
                                        break;
                                    case 8:
                                        n77Var3.d0.a(true);
                                        break;
                                    case 9:
                                        kt1 kt1Var3 = (kt1) n77Var3.d0;
                                        kt1Var3.a(true);
                                        zv1 zv1Var3 = kt1Var3.I;
                                        zv1Var3.x5.d(null, zv1Var3.l6);
                                        zv1Var3.D6();
                                        break;
                                    case 10:
                                        n77Var3.d0.a(true);
                                        break;
                                    case 11:
                                        kt1 kt1Var4 = (kt1) n77Var3.d0;
                                        kt1Var4.a(true);
                                        zv1 zv1Var4 = kt1Var4.I;
                                        zv1Var4.Y5 = null;
                                        ns1 ns1Var = zv1Var4.a0;
                                        if (ns1Var != null) {
                                            ns1Var.M3 = null;
                                            ns1Var.N3 = false;
                                        }
                                        w67 w67Var6 = zv1Var4.x5;
                                        if (w67Var6 != null) {
                                            i5 = ((e) zv1Var4).currentAccount;
                                            s67 s67Var = zv1Var4.F5;
                                            w67Var6.e(i5, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                        }
                                        zv1Var4.D6();
                                        break;
                                    case 12:
                                        w67 w67Var7 = n77Var3.d0.d;
                                        if (w67Var7.o) {
                                            boolean z8 = !w67Var7.q;
                                            w67Var7.q = z8;
                                            n77Var3.H.a(z8, true);
                                            n77Var3.I.a(w67Var7.q, true);
                                            if (n77Var3.r.e.size() > 0 && (message2 = ((s67) n77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = w67Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (n77Var3.r.f.size() > 0 && (message = ((s67) n77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = w67Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            n77Var3.i();
                                            n77Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        w67 w67Var8 = n77Var3.d0.d;
                                        boolean z11 = w67Var8.r;
                                        w67Var8.r = !z11;
                                        n77Var3.F.a(z11, true);
                                        if (n77Var3.r.e.size() > 0 && (message4 = ((s67) n77Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = w67Var8.r;
                                        }
                                        if (n77Var3.r.f.size() > 0 && (message3 = ((s67) n77Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = w67Var8.r;
                                        }
                                        n77Var3.i();
                                        n77Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var2, dve.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i5 = i3;
                    ?? r112 = obj;
                    g77 g77Var = new g77(context, 1, true, false, t77Var.G, (byte) 0);
                    this.w = g77Var;
                    g77Var.j(nd6.M0(z4 ? i5 : 2131745349, r112), R.drawable.menu_select_quote, r112);
                    g77 g77Var2 = new g77(context, 1, true, false, t77Var.G, (byte) 1);
                    context3 = context;
                    this.x = g77Var2;
                    g77Var2.j(nd6.M0(2131752005, r112), R.drawable.menu_quote_delete, r112);
                    int i6 = brb.I5;
                    Drawable Y = brb.Y(brb.v0(i6, p77Var), 6, 0);
                    wrb M = asb.M(i6);
                    frameLayout.setBackground(Y);
                    asb.j(frameLayout, Y, r112, M, p77Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                        public final /* synthetic */ n77 b;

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
                            n77 n77Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    n77Var3.d0.d.d = null;
                                    n77Var3.e.e(false);
                                    n77Var3.g(false, false);
                                    n77Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    h77 h77Var2 = n77Var3.e;
                                    t77 t77Var2 = n77Var3.d0;
                                    if (n77Var3.a(null) != null) {
                                        if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                            jpb jpbVar = h77Var2.W;
                                            s67 a = n77Var3.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                            w67 w67Var4 = t77Var2.d;
                                            int i62 = h77Var2.u;
                                            w67Var4.e = i62;
                                            int i7 = h77Var2.v;
                                            w67Var4.f = i7;
                                            w67Var4.d = ov1.b(i62, i7, a);
                                            t77Var2.b();
                                            t77Var2.a(true);
                                            break;
                                        } else {
                                            n77Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    h77 h77Var3 = n77Var3.e;
                                    t77 t77Var3 = n77Var3.d0;
                                    w67 w67Var5 = t77Var3.d;
                                    int i8 = t77Var3.x;
                                    boolean z72 = t77Var3.b;
                                    if (w67Var5.d != null && !z72) {
                                        w67Var5.d = null;
                                        h77Var3.e(false);
                                        n77Var3.g(false, true);
                                        n77Var3.l(true);
                                        break;
                                    } else if (h77Var3.v - h77Var3.u <= ye7.t1(i8).m4.V1.f()) {
                                        s67 a2 = n77Var3.a(null);
                                        if (a2 != null) {
                                            if (!h77Var3.w()) {
                                                w67Var5.e = 0;
                                                int min = Math.min(ye7.t1(i8).m4.V1.f(), ov1.d(a2));
                                                w67Var5.f = min;
                                                w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                View b7 = n77Var3.b();
                                                if (b7 instanceof bd2) {
                                                    h77Var3.Z((bd2) b7, w67Var5.e, w67Var5.f);
                                                }
                                                if (!z72) {
                                                    n77Var3.s.getSwipeBack().e(n77Var3.J);
                                                }
                                                n77Var3.g(true, true);
                                                break;
                                            } else {
                                                w67Var5.e = h77Var3.u;
                                                w67Var5.f = h77Var3.v;
                                                jpb jpbVar2 = h77Var3.W;
                                                w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var3.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                t77Var3.b();
                                                t77Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        n77Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    n77Var3.d0.c(false);
                                    break;
                                case 4:
                                    n77Var3.d0.c(false);
                                    break;
                                case 5:
                                    n77Var3.d0.a(true);
                                    break;
                                case 6:
                                    t77 t77Var4 = n77Var3.d0;
                                    if (!t77Var4.b) {
                                        kt1 kt1Var = (kt1) t77Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.F5 = null;
                                        zv1Var.D5 = null;
                                        zv1Var.x5.f(null, null, zv1Var.l6, null);
                                        zv1Var.D6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) t77Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.D5 = null;
                                        zv1Var2.ec(zv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    n77Var3.d0.c(true);
                                    break;
                                case 8:
                                    n77Var3.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) n77Var3.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.x5.d(null, zv1Var3.l6);
                                    zv1Var3.D6();
                                    break;
                                case 10:
                                    n77Var3.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) n77Var3.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Y5 = null;
                                    ns1 ns1Var = zv1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w67 w67Var6 = zv1Var4.x5;
                                    if (w67Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        s67 s67Var = zv1Var4.F5;
                                        w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                    }
                                    zv1Var4.D6();
                                    break;
                                case 12:
                                    w67 w67Var7 = n77Var3.d0.d;
                                    if (w67Var7.o) {
                                        boolean z8 = !w67Var7.q;
                                        w67Var7.q = z8;
                                        n77Var3.H.a(z8, true);
                                        n77Var3.I.a(w67Var7.q, true);
                                        if (n77Var3.r.e.size() > 0 && (message2 = ((s67) n77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (n77Var3.r.f.size() > 0 && (message = ((s67) n77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        n77Var3.i();
                                        n77Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w67 w67Var8 = n77Var3.d0.d;
                                    boolean z11 = w67Var8.r;
                                    w67Var8.r = !z11;
                                    n77Var3.F.a(z11, true);
                                    if (n77Var3.r.e.size() > 0 && (message4 = ((s67) n77Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = w67Var8.r;
                                    }
                                    if (n77Var3.r.f.size() > 0 && (message3 = ((s67) n77Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = w67Var8.r;
                                    }
                                    n77Var3.i();
                                    n77Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(g77Var, dve.c(48.0f, -1));
                    frameLayout.addView(g77Var2, dve.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, dve.o(-1, 48));
                    w67Var = w67Var2;
                    r11 = r112;
                }
                if (!w67Var.t && !z2 && !w67Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    a8 a8Var3 = new a8(1, t77Var.G, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.j(nd6.M0(2131745948, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                        public final /* synthetic */ n77 b;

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
                            n77 n77Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    n77Var3.d0.d.d = null;
                                    n77Var3.e.e(false);
                                    n77Var3.g(false, false);
                                    n77Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    h77 h77Var2 = n77Var3.e;
                                    t77 t77Var2 = n77Var3.d0;
                                    if (n77Var3.a(null) != null) {
                                        if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                            jpb jpbVar = h77Var2.W;
                                            s67 a = n77Var3.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                            w67 w67Var4 = t77Var2.d;
                                            int i62 = h77Var2.u;
                                            w67Var4.e = i62;
                                            int i7 = h77Var2.v;
                                            w67Var4.f = i7;
                                            w67Var4.d = ov1.b(i62, i7, a);
                                            t77Var2.b();
                                            t77Var2.a(true);
                                            break;
                                        } else {
                                            n77Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    h77 h77Var3 = n77Var3.e;
                                    t77 t77Var3 = n77Var3.d0;
                                    w67 w67Var5 = t77Var3.d;
                                    int i8 = t77Var3.x;
                                    boolean z72 = t77Var3.b;
                                    if (w67Var5.d != null && !z72) {
                                        w67Var5.d = null;
                                        h77Var3.e(false);
                                        n77Var3.g(false, true);
                                        n77Var3.l(true);
                                        break;
                                    } else if (h77Var3.v - h77Var3.u <= ye7.t1(i8).m4.V1.f()) {
                                        s67 a2 = n77Var3.a(null);
                                        if (a2 != null) {
                                            if (!h77Var3.w()) {
                                                w67Var5.e = 0;
                                                int min = Math.min(ye7.t1(i8).m4.V1.f(), ov1.d(a2));
                                                w67Var5.f = min;
                                                w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                View b72 = n77Var3.b();
                                                if (b72 instanceof bd2) {
                                                    h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                                }
                                                if (!z72) {
                                                    n77Var3.s.getSwipeBack().e(n77Var3.J);
                                                }
                                                n77Var3.g(true, true);
                                                break;
                                            } else {
                                                w67Var5.e = h77Var3.u;
                                                w67Var5.f = h77Var3.v;
                                                jpb jpbVar2 = h77Var3.W;
                                                w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var3.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                t77Var3.b();
                                                t77Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        n77Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    n77Var3.d0.c(false);
                                    break;
                                case 4:
                                    n77Var3.d0.c(false);
                                    break;
                                case 5:
                                    n77Var3.d0.a(true);
                                    break;
                                case 6:
                                    t77 t77Var4 = n77Var3.d0;
                                    if (!t77Var4.b) {
                                        kt1 kt1Var = (kt1) t77Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.F5 = null;
                                        zv1Var.D5 = null;
                                        zv1Var.x5.f(null, null, zv1Var.l6, null);
                                        zv1Var.D6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) t77Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.D5 = null;
                                        zv1Var2.ec(zv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    n77Var3.d0.c(true);
                                    break;
                                case 8:
                                    n77Var3.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) n77Var3.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.x5.d(null, zv1Var3.l6);
                                    zv1Var3.D6();
                                    break;
                                case 10:
                                    n77Var3.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) n77Var3.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Y5 = null;
                                    ns1 ns1Var = zv1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w67 w67Var6 = zv1Var4.x5;
                                    if (w67Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        s67 s67Var = zv1Var4.F5;
                                        w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                    }
                                    zv1Var4.D6();
                                    break;
                                case 12:
                                    w67 w67Var7 = n77Var3.d0.d;
                                    if (w67Var7.o) {
                                        boolean z8 = !w67Var7.q;
                                        w67Var7.q = z8;
                                        n77Var3.H.a(z8, true);
                                        n77Var3.I.a(w67Var7.q, true);
                                        if (n77Var3.r.e.size() > 0 && (message2 = ((s67) n77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (n77Var3.r.f.size() > 0 && (message = ((s67) n77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        n77Var3.i();
                                        n77Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w67 w67Var8 = n77Var3.d0.d;
                                    boolean z11 = w67Var8.r;
                                    w67Var8.r = !z11;
                                    n77Var3.F.a(z11, true);
                                    if (n77Var3.r.e.size() > 0 && (message4 = ((s67) n77Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = w67Var8.r;
                                    }
                                    if (n77Var3.r.f.size() > 0 && (message3 = ((s67) n77Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = w67Var8.r;
                                    }
                                    n77Var3.i();
                                    n77Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    a8 a8Var4 = new a8(1, t77Var.G, context3, false, false);
                    this.E = a8Var4;
                    a8Var4.j(nd6.M0(2131746123, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                        public final /* synthetic */ n77 b;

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
                            n77 n77Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    n77Var3.d0.d.d = null;
                                    n77Var3.e.e(false);
                                    n77Var3.g(false, false);
                                    n77Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    h77 h77Var2 = n77Var3.e;
                                    t77 t77Var2 = n77Var3.d0;
                                    if (n77Var3.a(null) != null) {
                                        if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                            jpb jpbVar = h77Var2.W;
                                            s67 a = n77Var3.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                            w67 w67Var4 = t77Var2.d;
                                            int i62 = h77Var2.u;
                                            w67Var4.e = i62;
                                            int i7 = h77Var2.v;
                                            w67Var4.f = i7;
                                            w67Var4.d = ov1.b(i62, i7, a);
                                            t77Var2.b();
                                            t77Var2.a(true);
                                            break;
                                        } else {
                                            n77Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    h77 h77Var3 = n77Var3.e;
                                    t77 t77Var3 = n77Var3.d0;
                                    w67 w67Var5 = t77Var3.d;
                                    int i8 = t77Var3.x;
                                    boolean z72 = t77Var3.b;
                                    if (w67Var5.d != null && !z72) {
                                        w67Var5.d = null;
                                        h77Var3.e(false);
                                        n77Var3.g(false, true);
                                        n77Var3.l(true);
                                        break;
                                    } else if (h77Var3.v - h77Var3.u <= ye7.t1(i8).m4.V1.f()) {
                                        s67 a2 = n77Var3.a(null);
                                        if (a2 != null) {
                                            if (!h77Var3.w()) {
                                                w67Var5.e = 0;
                                                int min = Math.min(ye7.t1(i8).m4.V1.f(), ov1.d(a2));
                                                w67Var5.f = min;
                                                w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                View b72 = n77Var3.b();
                                                if (b72 instanceof bd2) {
                                                    h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                                }
                                                if (!z72) {
                                                    n77Var3.s.getSwipeBack().e(n77Var3.J);
                                                }
                                                n77Var3.g(true, true);
                                                break;
                                            } else {
                                                w67Var5.e = h77Var3.u;
                                                w67Var5.f = h77Var3.v;
                                                jpb jpbVar2 = h77Var3.W;
                                                w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var3.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                t77Var3.b();
                                                t77Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        n77Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    n77Var3.d0.c(false);
                                    break;
                                case 4:
                                    n77Var3.d0.c(false);
                                    break;
                                case 5:
                                    n77Var3.d0.a(true);
                                    break;
                                case 6:
                                    t77 t77Var4 = n77Var3.d0;
                                    if (!t77Var4.b) {
                                        kt1 kt1Var = (kt1) t77Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.F5 = null;
                                        zv1Var.D5 = null;
                                        zv1Var.x5.f(null, null, zv1Var.l6, null);
                                        zv1Var.D6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) t77Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.D5 = null;
                                        zv1Var2.ec(zv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    n77Var3.d0.c(true);
                                    break;
                                case 8:
                                    n77Var3.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) n77Var3.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.x5.d(null, zv1Var3.l6);
                                    zv1Var3.D6();
                                    break;
                                case 10:
                                    n77Var3.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) n77Var3.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Y5 = null;
                                    ns1 ns1Var = zv1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w67 w67Var6 = zv1Var4.x5;
                                    if (w67Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        s67 s67Var = zv1Var4.F5;
                                        w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                    }
                                    zv1Var4.D6();
                                    break;
                                case 12:
                                    w67 w67Var7 = n77Var3.d0.d;
                                    if (w67Var7.o) {
                                        boolean z8 = !w67Var7.q;
                                        w67Var7.q = z8;
                                        n77Var3.H.a(z8, true);
                                        n77Var3.I.a(w67Var7.q, true);
                                        if (n77Var3.r.e.size() > 0 && (message2 = ((s67) n77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (n77Var3.r.f.size() > 0 && (message = ((s67) n77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        n77Var3.i();
                                        n77Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w67 w67Var8 = n77Var3.d0.d;
                                    boolean z11 = w67Var8.r;
                                    w67Var8.r = !z11;
                                    n77Var3.F.a(z11, true);
                                    if (n77Var3.r.e.size() > 0 && (message4 = ((s67) n77Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = w67Var8.r;
                                    }
                                    if (n77Var3.r.f.size() > 0 && (message3 = ((s67) n77Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = w67Var8.r;
                                    }
                                    n77Var3.i();
                                    n77Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, dve.c(f2, -1));
                    frameLayout2.addView(a8Var3, dve.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, dve.o(-1, 48));
                }
                if (!z2 && !w67Var.u) {
                    View j8Var2 = new j8(context3, p77Var);
                    asb.i(j8Var2, asb.K(0.06f, brb.E8), p77Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var2, dve.o(-1, 8));
                }
                g(w67Var.d != null, false);
                a8 a8Var5 = new a8(1, t77Var.G, context3, false, false);
                a8Var5.j(nd6.M0(2131754179, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                    public final /* synthetic */ n77 b;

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
                        n77 n77Var3 = this.b;
                        switch (b62) {
                            case 0:
                                n77Var3.d0.d.d = null;
                                n77Var3.e.e(false);
                                n77Var3.g(false, false);
                                n77Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                h77 h77Var2 = n77Var3.e;
                                t77 t77Var2 = n77Var3.d0;
                                if (n77Var3.a(null) != null) {
                                    if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                        jpb jpbVar = h77Var2.W;
                                        s67 a = n77Var3.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                        w67 w67Var4 = t77Var2.d;
                                        int i62 = h77Var2.u;
                                        w67Var4.e = i62;
                                        int i7 = h77Var2.v;
                                        w67Var4.f = i7;
                                        w67Var4.d = ov1.b(i62, i7, a);
                                        t77Var2.b();
                                        t77Var2.a(true);
                                        break;
                                    } else {
                                        n77Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                h77 h77Var3 = n77Var3.e;
                                t77 t77Var3 = n77Var3.d0;
                                w67 w67Var5 = t77Var3.d;
                                int i8 = t77Var3.x;
                                boolean z72 = t77Var3.b;
                                if (w67Var5.d != null && !z72) {
                                    w67Var5.d = null;
                                    h77Var3.e(false);
                                    n77Var3.g(false, true);
                                    n77Var3.l(true);
                                    break;
                                } else if (h77Var3.v - h77Var3.u <= ye7.t1(i8).m4.V1.f()) {
                                    s67 a2 = n77Var3.a(null);
                                    if (a2 != null) {
                                        if (!h77Var3.w()) {
                                            w67Var5.e = 0;
                                            int min = Math.min(ye7.t1(i8).m4.V1.f(), ov1.d(a2));
                                            w67Var5.f = min;
                                            w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                            View b72 = n77Var3.b();
                                            if (b72 instanceof bd2) {
                                                h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                            }
                                            if (!z72) {
                                                n77Var3.s.getSwipeBack().e(n77Var3.J);
                                            }
                                            n77Var3.g(true, true);
                                            break;
                                        } else {
                                            w67Var5.e = h77Var3.u;
                                            w67Var5.f = h77Var3.v;
                                            jpb jpbVar2 = h77Var3.W;
                                            w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var3.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                            t77Var3.b();
                                            t77Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    n77Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                n77Var3.d0.c(false);
                                break;
                            case 4:
                                n77Var3.d0.c(false);
                                break;
                            case 5:
                                n77Var3.d0.a(true);
                                break;
                            case 6:
                                t77 t77Var4 = n77Var3.d0;
                                if (!t77Var4.b) {
                                    kt1 kt1Var = (kt1) t77Var4;
                                    kt1Var.a(true);
                                    zv1 zv1Var = kt1Var.I;
                                    zv1Var.F5 = null;
                                    zv1Var.D5 = null;
                                    zv1Var.x5.f(null, null, zv1Var.l6, null);
                                    zv1Var.D6();
                                    break;
                                } else {
                                    kt1 kt1Var2 = (kt1) t77Var4;
                                    kt1Var2.a(true);
                                    zv1 zv1Var2 = kt1Var2.I;
                                    zv1Var2.D5 = null;
                                    zv1Var2.ec(zv1Var2.F5);
                                    break;
                                }
                            case 7:
                                n77Var3.d0.c(true);
                                break;
                            case 8:
                                n77Var3.d0.a(true);
                                break;
                            case 9:
                                kt1 kt1Var3 = (kt1) n77Var3.d0;
                                kt1Var3.a(true);
                                zv1 zv1Var3 = kt1Var3.I;
                                zv1Var3.x5.d(null, zv1Var3.l6);
                                zv1Var3.D6();
                                break;
                            case 10:
                                n77Var3.d0.a(true);
                                break;
                            case 11:
                                kt1 kt1Var4 = (kt1) n77Var3.d0;
                                kt1Var4.a(true);
                                zv1 zv1Var4 = kt1Var4.I;
                                zv1Var4.Y5 = null;
                                ns1 ns1Var = zv1Var4.a0;
                                if (ns1Var != null) {
                                    ns1Var.M3 = null;
                                    ns1Var.N3 = false;
                                }
                                w67 w67Var6 = zv1Var4.x5;
                                if (w67Var6 != null) {
                                    i52 = ((e) zv1Var4).currentAccount;
                                    s67 s67Var = zv1Var4.F5;
                                    w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                }
                                zv1Var4.D6();
                                break;
                            case 12:
                                w67 w67Var7 = n77Var3.d0.d;
                                if (w67Var7.o) {
                                    boolean z8 = !w67Var7.q;
                                    w67Var7.q = z8;
                                    n77Var3.H.a(z8, true);
                                    n77Var3.I.a(w67Var7.q, true);
                                    if (n77Var3.r.e.size() > 0 && (message2 = ((s67) n77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = w67Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (n77Var3.r.f.size() > 0 && (message = ((s67) n77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = w67Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    n77Var3.i();
                                    n77Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                w67 w67Var8 = n77Var3.d0.d;
                                boolean z11 = w67Var8.r;
                                w67Var8.r = !z11;
                                n77Var3.F.a(z11, true);
                                if (n77Var3.r.e.size() > 0 && (message4 = ((s67) n77Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = w67Var8.r;
                                }
                                if (n77Var3.r.f.size() > 0 && (message3 = ((s67) n77Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = w67Var8.r;
                                }
                                n77Var3.i();
                                n77Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var5, dve.o(-1, 48));
                a8 a8Var6 = new a8(1, t77Var.G, context, false, true);
                a8Var6.j(nd6.M0(z4 ? 2131751293 : 2131751292, r11), R.drawable.msg_delete, r11);
                int i7 = brb.q7;
                int i8 = brb.p7;
                a8Var6.c(i7, i8);
                a8Var6.h(0.12f, i8);
                final byte b10 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                    public final /* synthetic */ n77 b;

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
                        n77 n77Var3 = this.b;
                        switch (b62) {
                            case 0:
                                n77Var3.d0.d.d = null;
                                n77Var3.e.e(false);
                                n77Var3.g(false, false);
                                n77Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                h77 h77Var2 = n77Var3.e;
                                t77 t77Var2 = n77Var3.d0;
                                if (n77Var3.a(null) != null) {
                                    if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                        jpb jpbVar = h77Var2.W;
                                        s67 a = n77Var3.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                        w67 w67Var4 = t77Var2.d;
                                        int i62 = h77Var2.u;
                                        w67Var4.e = i62;
                                        int i72 = h77Var2.v;
                                        w67Var4.f = i72;
                                        w67Var4.d = ov1.b(i62, i72, a);
                                        t77Var2.b();
                                        t77Var2.a(true);
                                        break;
                                    } else {
                                        n77Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                h77 h77Var3 = n77Var3.e;
                                t77 t77Var3 = n77Var3.d0;
                                w67 w67Var5 = t77Var3.d;
                                int i82 = t77Var3.x;
                                boolean z72 = t77Var3.b;
                                if (w67Var5.d != null && !z72) {
                                    w67Var5.d = null;
                                    h77Var3.e(false);
                                    n77Var3.g(false, true);
                                    n77Var3.l(true);
                                    break;
                                } else if (h77Var3.v - h77Var3.u <= ye7.t1(i82).m4.V1.f()) {
                                    s67 a2 = n77Var3.a(null);
                                    if (a2 != null) {
                                        if (!h77Var3.w()) {
                                            w67Var5.e = 0;
                                            int min = Math.min(ye7.t1(i82).m4.V1.f(), ov1.d(a2));
                                            w67Var5.f = min;
                                            w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                            View b72 = n77Var3.b();
                                            if (b72 instanceof bd2) {
                                                h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                            }
                                            if (!z72) {
                                                n77Var3.s.getSwipeBack().e(n77Var3.J);
                                            }
                                            n77Var3.g(true, true);
                                            break;
                                        } else {
                                            w67Var5.e = h77Var3.u;
                                            w67Var5.f = h77Var3.v;
                                            jpb jpbVar2 = h77Var3.W;
                                            w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var3.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                            t77Var3.b();
                                            t77Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    n77Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                n77Var3.d0.c(false);
                                break;
                            case 4:
                                n77Var3.d0.c(false);
                                break;
                            case 5:
                                n77Var3.d0.a(true);
                                break;
                            case 6:
                                t77 t77Var4 = n77Var3.d0;
                                if (!t77Var4.b) {
                                    kt1 kt1Var = (kt1) t77Var4;
                                    kt1Var.a(true);
                                    zv1 zv1Var = kt1Var.I;
                                    zv1Var.F5 = null;
                                    zv1Var.D5 = null;
                                    zv1Var.x5.f(null, null, zv1Var.l6, null);
                                    zv1Var.D6();
                                    break;
                                } else {
                                    kt1 kt1Var2 = (kt1) t77Var4;
                                    kt1Var2.a(true);
                                    zv1 zv1Var2 = kt1Var2.I;
                                    zv1Var2.D5 = null;
                                    zv1Var2.ec(zv1Var2.F5);
                                    break;
                                }
                            case 7:
                                n77Var3.d0.c(true);
                                break;
                            case 8:
                                n77Var3.d0.a(true);
                                break;
                            case 9:
                                kt1 kt1Var3 = (kt1) n77Var3.d0;
                                kt1Var3.a(true);
                                zv1 zv1Var3 = kt1Var3.I;
                                zv1Var3.x5.d(null, zv1Var3.l6);
                                zv1Var3.D6();
                                break;
                            case 10:
                                n77Var3.d0.a(true);
                                break;
                            case 11:
                                kt1 kt1Var4 = (kt1) n77Var3.d0;
                                kt1Var4.a(true);
                                zv1 zv1Var4 = kt1Var4.I;
                                zv1Var4.Y5 = null;
                                ns1 ns1Var = zv1Var4.a0;
                                if (ns1Var != null) {
                                    ns1Var.M3 = null;
                                    ns1Var.N3 = false;
                                }
                                w67 w67Var6 = zv1Var4.x5;
                                if (w67Var6 != null) {
                                    i52 = ((e) zv1Var4).currentAccount;
                                    s67 s67Var = zv1Var4.F5;
                                    w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                }
                                zv1Var4.D6();
                                break;
                            case 12:
                                w67 w67Var7 = n77Var3.d0.d;
                                if (w67Var7.o) {
                                    boolean z8 = !w67Var7.q;
                                    w67Var7.q = z8;
                                    n77Var3.H.a(z8, true);
                                    n77Var3.I.a(w67Var7.q, true);
                                    if (n77Var3.r.e.size() > 0 && (message2 = ((s67) n77Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = w67Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (n77Var3.r.f.size() > 0 && (message = ((s67) n77Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = w67Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    n77Var3.i();
                                    n77Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                w67 w67Var8 = n77Var3.d0.d;
                                boolean z11 = w67Var8.r;
                                w67Var8.r = !z11;
                                n77Var3.F.a(z11, true);
                                if (n77Var3.r.e.size() > 0 && (message4 = ((s67) n77Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = w67Var8.r;
                                }
                                if (n77Var3.r.f.size() > 0 && (message3 = ((s67) n77Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = w67Var8.r;
                                }
                                n77Var3.i();
                                n77Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var6, dve.o(-1, 48));
                context2 = context;
                n77Var2 = this;
                viewOutlineProvider = r11;
                i2 = n77Var2.a;
                if (i2 == 1) {
                    n77Var2.r = w67Var.b;
                } else if (i2 == 0) {
                    n77Var2.r = w67Var.a;
                } else if (i2 == 2) {
                    n77Var2.r = w67Var.c;
                }
                m = n77Var2.e.m(context2);
                n77Var2.d = m;
                m.setElevation(hm.L(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                n77Var2.addView(m, dve.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / hm.p, 0.0f, 0.0f));
                n77Var2.e.Q(n77Var2.f);
            }
        }
        w67Var = w67Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || w67Var.b == null) {
            final n77 n77Var3 = this;
            n77Var = n77Var3;
            if (i == 2) {
                n77Var = n77Var3;
                if (w67Var.c != null) {
                    s77 s77Var3 = new s77(context, R.raw.position_below, nd6.M0(2131748649, null), R.raw.position_above, nd6.M0(2131748645, null), t77Var.G);
                    n77Var3.F = s77Var3;
                    s77Var3.a(!w67Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(s77Var3, dve.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    n77Var3.G = frameLayout3;
                    int i9 = brb.I5;
                    hg0 Y2 = brb.Y(brb.v0(i9, p77Var), 0, 0);
                    wrb M2 = asb.M(i9);
                    frameLayout3.setBackground(Y2);
                    asb.j(frameLayout3, Y2, null, M2, p77Var);
                    s77 s77Var4 = new s77(context, R.raw.media_shrink, nd6.M0(2131748621, null), R.raw.media_enlarge, nd6.M0(2131748620, null), t77Var.G);
                    n77Var3.H = s77Var4;
                    s77Var4.setBackground(null);
                    s77Var4.setVisibility(w67Var.p ? 4 : 0);
                    frameLayout3.addView(s77Var4, dve.o(-1, 48));
                    s77 s77Var5 = new s77(context, R.raw.media_shrink, nd6.M0(2131748607, null), R.raw.media_enlarge, nd6.M0(2131748606, null), t77Var.G);
                    n77Var3.I = s77Var5;
                    s77Var5.setBackground(null);
                    s77Var5.setVisibility(!w67Var.p ? 4 : 0);
                    frameLayout3.setAlpha(w67Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(s77Var5, dve.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, dve.o(-1, 48));
                    frameLayout3.setVisibility((!w67Var.n || w67Var.o) ? 0 : 8);
                    s77Var4.a(w67Var.q, false);
                    s77Var5.a(w67Var.q, false);
                    View j8Var3 = new j8(context, p77Var);
                    asb.i(j8Var3, asb.K(0.06f, brb.E8), p77Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, dve.o(-1, 8));
                    a8 a8Var7 = new a8(1, t77Var.G, context, false, false);
                    a8Var7.j(nd6.M0(2131754179, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(n77Var3) { // from class: b77
                        public final /* synthetic */ n77 b;

                        {
                            this.b = n77Var3;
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
                            n77 n77Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    n77Var32.d0.d.d = null;
                                    n77Var32.e.e(false);
                                    n77Var32.g(false, false);
                                    n77Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    h77 h77Var2 = n77Var32.e;
                                    t77 t77Var2 = n77Var32.d0;
                                    if (n77Var32.a(null) != null) {
                                        if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                            jpb jpbVar = h77Var2.W;
                                            s67 a = n77Var32.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                            w67 w67Var4 = t77Var2.d;
                                            int i62 = h77Var2.u;
                                            w67Var4.e = i62;
                                            int i72 = h77Var2.v;
                                            w67Var4.f = i72;
                                            w67Var4.d = ov1.b(i62, i72, a);
                                            t77Var2.b();
                                            t77Var2.a(true);
                                            break;
                                        } else {
                                            n77Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    h77 h77Var3 = n77Var32.e;
                                    t77 t77Var3 = n77Var32.d0;
                                    w67 w67Var5 = t77Var3.d;
                                    int i82 = t77Var3.x;
                                    boolean z72 = t77Var3.b;
                                    if (w67Var5.d != null && !z72) {
                                        w67Var5.d = null;
                                        h77Var3.e(false);
                                        n77Var32.g(false, true);
                                        n77Var32.l(true);
                                        break;
                                    } else if (h77Var3.v - h77Var3.u <= ye7.t1(i82).m4.V1.f()) {
                                        s67 a2 = n77Var32.a(null);
                                        if (a2 != null) {
                                            if (!h77Var3.w()) {
                                                w67Var5.e = 0;
                                                int min = Math.min(ye7.t1(i82).m4.V1.f(), ov1.d(a2));
                                                w67Var5.f = min;
                                                w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                View b72 = n77Var32.b();
                                                if (b72 instanceof bd2) {
                                                    h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                                }
                                                if (!z72) {
                                                    n77Var32.s.getSwipeBack().e(n77Var32.J);
                                                }
                                                n77Var32.g(true, true);
                                                break;
                                            } else {
                                                w67Var5.e = h77Var3.u;
                                                w67Var5.f = h77Var3.v;
                                                jpb jpbVar2 = h77Var3.W;
                                                w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var32.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                t77Var3.b();
                                                t77Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        n77Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    n77Var32.d0.c(false);
                                    break;
                                case 4:
                                    n77Var32.d0.c(false);
                                    break;
                                case 5:
                                    n77Var32.d0.a(true);
                                    break;
                                case 6:
                                    t77 t77Var4 = n77Var32.d0;
                                    if (!t77Var4.b) {
                                        kt1 kt1Var = (kt1) t77Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.F5 = null;
                                        zv1Var.D5 = null;
                                        zv1Var.x5.f(null, null, zv1Var.l6, null);
                                        zv1Var.D6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) t77Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.D5 = null;
                                        zv1Var2.ec(zv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    n77Var32.d0.c(true);
                                    break;
                                case 8:
                                    n77Var32.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) n77Var32.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.x5.d(null, zv1Var3.l6);
                                    zv1Var3.D6();
                                    break;
                                case 10:
                                    n77Var32.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) n77Var32.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Y5 = null;
                                    ns1 ns1Var = zv1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w67 w67Var6 = zv1Var4.x5;
                                    if (w67Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        s67 s67Var = zv1Var4.F5;
                                        w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                    }
                                    zv1Var4.D6();
                                    break;
                                case 12:
                                    w67 w67Var7 = n77Var32.d0.d;
                                    if (w67Var7.o) {
                                        boolean z8 = !w67Var7.q;
                                        w67Var7.q = z8;
                                        n77Var32.H.a(z8, true);
                                        n77Var32.I.a(w67Var7.q, true);
                                        if (n77Var32.r.e.size() > 0 && (message2 = ((s67) n77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (n77Var32.r.f.size() > 0 && (message = ((s67) n77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        n77Var32.i();
                                        n77Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w67 w67Var8 = n77Var32.d0.d;
                                    boolean z11 = w67Var8.r;
                                    w67Var8.r = !z11;
                                    n77Var32.F.a(z11, true);
                                    if (n77Var32.r.e.size() > 0 && (message4 = ((s67) n77Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = w67Var8.r;
                                    }
                                    if (n77Var32.r.f.size() > 0 && (message3 = ((s67) n77Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = w67Var8.r;
                                    }
                                    n77Var32.i();
                                    n77Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, dve.o(-1, 48));
                    a8 a8Var8 = new a8(1, t77Var.G, context, false, true);
                    context2 = context;
                    a8Var8.j(nd6.M0(2131751294, null), R.drawable.msg_delete, null);
                    int i10 = brb.q7;
                    int i11 = brb.p7;
                    a8Var8.c(i10, i11);
                    final byte b12 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(n77Var3) { // from class: b77
                        public final /* synthetic */ n77 b;

                        {
                            this.b = n77Var3;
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
                            n77 n77Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    n77Var32.d0.d.d = null;
                                    n77Var32.e.e(false);
                                    n77Var32.g(false, false);
                                    n77Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    h77 h77Var2 = n77Var32.e;
                                    t77 t77Var2 = n77Var32.d0;
                                    if (n77Var32.a(null) != null) {
                                        if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                            jpb jpbVar = h77Var2.W;
                                            s67 a = n77Var32.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                            w67 w67Var4 = t77Var2.d;
                                            int i62 = h77Var2.u;
                                            w67Var4.e = i62;
                                            int i72 = h77Var2.v;
                                            w67Var4.f = i72;
                                            w67Var4.d = ov1.b(i62, i72, a);
                                            t77Var2.b();
                                            t77Var2.a(true);
                                            break;
                                        } else {
                                            n77Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    h77 h77Var3 = n77Var32.e;
                                    t77 t77Var3 = n77Var32.d0;
                                    w67 w67Var5 = t77Var3.d;
                                    int i82 = t77Var3.x;
                                    boolean z72 = t77Var3.b;
                                    if (w67Var5.d != null && !z72) {
                                        w67Var5.d = null;
                                        h77Var3.e(false);
                                        n77Var32.g(false, true);
                                        n77Var32.l(true);
                                        break;
                                    } else if (h77Var3.v - h77Var3.u <= ye7.t1(i82).m4.V1.f()) {
                                        s67 a2 = n77Var32.a(null);
                                        if (a2 != null) {
                                            if (!h77Var3.w()) {
                                                w67Var5.e = 0;
                                                int min = Math.min(ye7.t1(i82).m4.V1.f(), ov1.d(a2));
                                                w67Var5.f = min;
                                                w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                View b72 = n77Var32.b();
                                                if (b72 instanceof bd2) {
                                                    h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                                }
                                                if (!z72) {
                                                    n77Var32.s.getSwipeBack().e(n77Var32.J);
                                                }
                                                n77Var32.g(true, true);
                                                break;
                                            } else {
                                                w67Var5.e = h77Var3.u;
                                                w67Var5.f = h77Var3.v;
                                                jpb jpbVar2 = h77Var3.W;
                                                w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var32.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                t77Var3.b();
                                                t77Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        n77Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    n77Var32.d0.c(false);
                                    break;
                                case 4:
                                    n77Var32.d0.c(false);
                                    break;
                                case 5:
                                    n77Var32.d0.a(true);
                                    break;
                                case 6:
                                    t77 t77Var4 = n77Var32.d0;
                                    if (!t77Var4.b) {
                                        kt1 kt1Var = (kt1) t77Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.F5 = null;
                                        zv1Var.D5 = null;
                                        zv1Var.x5.f(null, null, zv1Var.l6, null);
                                        zv1Var.D6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) t77Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.D5 = null;
                                        zv1Var2.ec(zv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    n77Var32.d0.c(true);
                                    break;
                                case 8:
                                    n77Var32.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) n77Var32.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.x5.d(null, zv1Var3.l6);
                                    zv1Var3.D6();
                                    break;
                                case 10:
                                    n77Var32.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) n77Var32.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Y5 = null;
                                    ns1 ns1Var = zv1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w67 w67Var6 = zv1Var4.x5;
                                    if (w67Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        s67 s67Var = zv1Var4.F5;
                                        w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                    }
                                    zv1Var4.D6();
                                    break;
                                case 12:
                                    w67 w67Var7 = n77Var32.d0.d;
                                    if (w67Var7.o) {
                                        boolean z8 = !w67Var7.q;
                                        w67Var7.q = z8;
                                        n77Var32.H.a(z8, true);
                                        n77Var32.I.a(w67Var7.q, true);
                                        if (n77Var32.r.e.size() > 0 && (message2 = ((s67) n77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (n77Var32.r.f.size() > 0 && (message = ((s67) n77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        n77Var32.i();
                                        n77Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w67 w67Var8 = n77Var32.d0.d;
                                    boolean z11 = w67Var8.r;
                                    w67Var8.r = !z11;
                                    n77Var32.F.a(z11, true);
                                    if (n77Var32.r.e.size() > 0 && (message4 = ((s67) n77Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = w67Var8.r;
                                    }
                                    if (n77Var32.r.f.size() > 0 && (message3 = ((s67) n77Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = w67Var8.r;
                                    }
                                    n77Var32.i();
                                    n77Var32.V = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.h(0.12f, i11);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, dve.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(n77Var3) { // from class: b77
                        public final /* synthetic */ n77 b;

                        {
                            this.b = n77Var3;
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
                            n77 n77Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    n77Var32.d0.d.d = null;
                                    n77Var32.e.e(false);
                                    n77Var32.g(false, false);
                                    n77Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    h77 h77Var2 = n77Var32.e;
                                    t77 t77Var2 = n77Var32.d0;
                                    if (n77Var32.a(null) != null) {
                                        if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                            jpb jpbVar = h77Var2.W;
                                            s67 a = n77Var32.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                            w67 w67Var4 = t77Var2.d;
                                            int i62 = h77Var2.u;
                                            w67Var4.e = i62;
                                            int i72 = h77Var2.v;
                                            w67Var4.f = i72;
                                            w67Var4.d = ov1.b(i62, i72, a);
                                            t77Var2.b();
                                            t77Var2.a(true);
                                            break;
                                        } else {
                                            n77Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    h77 h77Var3 = n77Var32.e;
                                    t77 t77Var3 = n77Var32.d0;
                                    w67 w67Var5 = t77Var3.d;
                                    int i82 = t77Var3.x;
                                    boolean z72 = t77Var3.b;
                                    if (w67Var5.d != null && !z72) {
                                        w67Var5.d = null;
                                        h77Var3.e(false);
                                        n77Var32.g(false, true);
                                        n77Var32.l(true);
                                        break;
                                    } else if (h77Var3.v - h77Var3.u <= ye7.t1(i82).m4.V1.f()) {
                                        s67 a2 = n77Var32.a(null);
                                        if (a2 != null) {
                                            if (!h77Var3.w()) {
                                                w67Var5.e = 0;
                                                int min = Math.min(ye7.t1(i82).m4.V1.f(), ov1.d(a2));
                                                w67Var5.f = min;
                                                w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                View b72 = n77Var32.b();
                                                if (b72 instanceof bd2) {
                                                    h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                                }
                                                if (!z72) {
                                                    n77Var32.s.getSwipeBack().e(n77Var32.J);
                                                }
                                                n77Var32.g(true, true);
                                                break;
                                            } else {
                                                w67Var5.e = h77Var3.u;
                                                w67Var5.f = h77Var3.v;
                                                jpb jpbVar2 = h77Var3.W;
                                                w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var32.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                t77Var3.b();
                                                t77Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        n77Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    n77Var32.d0.c(false);
                                    break;
                                case 4:
                                    n77Var32.d0.c(false);
                                    break;
                                case 5:
                                    n77Var32.d0.a(true);
                                    break;
                                case 6:
                                    t77 t77Var4 = n77Var32.d0;
                                    if (!t77Var4.b) {
                                        kt1 kt1Var = (kt1) t77Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.F5 = null;
                                        zv1Var.D5 = null;
                                        zv1Var.x5.f(null, null, zv1Var.l6, null);
                                        zv1Var.D6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) t77Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.D5 = null;
                                        zv1Var2.ec(zv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    n77Var32.d0.c(true);
                                    break;
                                case 8:
                                    n77Var32.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) n77Var32.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.x5.d(null, zv1Var3.l6);
                                    zv1Var3.D6();
                                    break;
                                case 10:
                                    n77Var32.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) n77Var32.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Y5 = null;
                                    ns1 ns1Var = zv1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w67 w67Var6 = zv1Var4.x5;
                                    if (w67Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        s67 s67Var = zv1Var4.F5;
                                        w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                    }
                                    zv1Var4.D6();
                                    break;
                                case 12:
                                    w67 w67Var7 = n77Var32.d0.d;
                                    if (w67Var7.o) {
                                        boolean z8 = !w67Var7.q;
                                        w67Var7.q = z8;
                                        n77Var32.H.a(z8, true);
                                        n77Var32.I.a(w67Var7.q, true);
                                        if (n77Var32.r.e.size() > 0 && (message2 = ((s67) n77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (n77Var32.r.f.size() > 0 && (message = ((s67) n77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        n77Var32.i();
                                        n77Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w67 w67Var8 = n77Var32.d0.d;
                                    boolean z11 = w67Var8.r;
                                    w67Var8.r = !z11;
                                    n77Var32.F.a(z11, true);
                                    if (n77Var32.r.e.size() > 0 && (message4 = ((s67) n77Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = w67Var8.r;
                                    }
                                    if (n77Var32.r.f.size() > 0 && (message3 = ((s67) n77Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = w67Var8.r;
                                    }
                                    n77Var32.i();
                                    n77Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    s77Var3.setOnClickListener(new View.OnClickListener(n77Var3) { // from class: b77
                        public final /* synthetic */ n77 b;

                        {
                            this.b = n77Var3;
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
                            n77 n77Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    n77Var32.d0.d.d = null;
                                    n77Var32.e.e(false);
                                    n77Var32.g(false, false);
                                    n77Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    h77 h77Var2 = n77Var32.e;
                                    t77 t77Var2 = n77Var32.d0;
                                    if (n77Var32.a(null) != null) {
                                        if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                            jpb jpbVar = h77Var2.W;
                                            s67 a = n77Var32.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                            w67 w67Var4 = t77Var2.d;
                                            int i62 = h77Var2.u;
                                            w67Var4.e = i62;
                                            int i72 = h77Var2.v;
                                            w67Var4.f = i72;
                                            w67Var4.d = ov1.b(i62, i72, a);
                                            t77Var2.b();
                                            t77Var2.a(true);
                                            break;
                                        } else {
                                            n77Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    h77 h77Var3 = n77Var32.e;
                                    t77 t77Var3 = n77Var32.d0;
                                    w67 w67Var5 = t77Var3.d;
                                    int i82 = t77Var3.x;
                                    boolean z72 = t77Var3.b;
                                    if (w67Var5.d != null && !z72) {
                                        w67Var5.d = null;
                                        h77Var3.e(false);
                                        n77Var32.g(false, true);
                                        n77Var32.l(true);
                                        break;
                                    } else if (h77Var3.v - h77Var3.u <= ye7.t1(i82).m4.V1.f()) {
                                        s67 a2 = n77Var32.a(null);
                                        if (a2 != null) {
                                            if (!h77Var3.w()) {
                                                w67Var5.e = 0;
                                                int min = Math.min(ye7.t1(i82).m4.V1.f(), ov1.d(a2));
                                                w67Var5.f = min;
                                                w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                                View b72 = n77Var32.b();
                                                if (b72 instanceof bd2) {
                                                    h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                                }
                                                if (!z72) {
                                                    n77Var32.s.getSwipeBack().e(n77Var32.J);
                                                }
                                                n77Var32.g(true, true);
                                                break;
                                            } else {
                                                w67Var5.e = h77Var3.u;
                                                w67Var5.f = h77Var3.v;
                                                jpb jpbVar2 = h77Var3.W;
                                                w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var32.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                                t77Var3.b();
                                                t77Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        n77Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    n77Var32.d0.c(false);
                                    break;
                                case 4:
                                    n77Var32.d0.c(false);
                                    break;
                                case 5:
                                    n77Var32.d0.a(true);
                                    break;
                                case 6:
                                    t77 t77Var4 = n77Var32.d0;
                                    if (!t77Var4.b) {
                                        kt1 kt1Var = (kt1) t77Var4;
                                        kt1Var.a(true);
                                        zv1 zv1Var = kt1Var.I;
                                        zv1Var.F5 = null;
                                        zv1Var.D5 = null;
                                        zv1Var.x5.f(null, null, zv1Var.l6, null);
                                        zv1Var.D6();
                                        break;
                                    } else {
                                        kt1 kt1Var2 = (kt1) t77Var4;
                                        kt1Var2.a(true);
                                        zv1 zv1Var2 = kt1Var2.I;
                                        zv1Var2.D5 = null;
                                        zv1Var2.ec(zv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    n77Var32.d0.c(true);
                                    break;
                                case 8:
                                    n77Var32.d0.a(true);
                                    break;
                                case 9:
                                    kt1 kt1Var3 = (kt1) n77Var32.d0;
                                    kt1Var3.a(true);
                                    zv1 zv1Var3 = kt1Var3.I;
                                    zv1Var3.x5.d(null, zv1Var3.l6);
                                    zv1Var3.D6();
                                    break;
                                case 10:
                                    n77Var32.d0.a(true);
                                    break;
                                case 11:
                                    kt1 kt1Var4 = (kt1) n77Var32.d0;
                                    kt1Var4.a(true);
                                    zv1 zv1Var4 = kt1Var4.I;
                                    zv1Var4.Y5 = null;
                                    ns1 ns1Var = zv1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w67 w67Var6 = zv1Var4.x5;
                                    if (w67Var6 != null) {
                                        i52 = ((e) zv1Var4).currentAccount;
                                        s67 s67Var = zv1Var4.F5;
                                        w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                                    }
                                    zv1Var4.D6();
                                    break;
                                case 12:
                                    w67 w67Var7 = n77Var32.d0.d;
                                    if (w67Var7.o) {
                                        boolean z8 = !w67Var7.q;
                                        w67Var7.q = z8;
                                        n77Var32.H.a(z8, true);
                                        n77Var32.I.a(w67Var7.q, true);
                                        if (n77Var32.r.e.size() > 0 && (message2 = ((s67) n77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (n77Var32.r.f.size() > 0 && (message = ((s67) n77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        n77Var32.i();
                                        n77Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w67 w67Var8 = n77Var32.d0.d;
                                    boolean z11 = w67Var8.r;
                                    w67Var8.r = !z11;
                                    n77Var32.F.a(z11, true);
                                    if (n77Var32.r.e.size() > 0 && (message4 = ((s67) n77Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = w67Var8.r;
                                    }
                                    if (n77Var32.r.f.size() > 0 && (message3 = ((s67) n77Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = w67Var8.r;
                                    }
                                    n77Var32.i();
                                    n77Var32.V = true;
                                    break;
                            }
                        }
                    });
                    n77Var2 = n77Var3;
                    i2 = n77Var2.a;
                    if (i2 == 1) {
                    }
                    m = n77Var2.e.m(context2);
                    n77Var2.d = m;
                    m.setElevation(hm.L(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    n77Var2.addView(m, dve.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / hm.p, 0.0f, 0.0f));
                    n77Var2.e.Q(n77Var2.f);
                }
            }
        } else {
            if (!aec.h(t77Var.x).p()) {
                for (int i12 = 0; i12 < w67Var.b.e.size(); i12++) {
                    if (((s67) w67Var.b.e.get(i12)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            s77 s77Var6 = new s77(context, R.raw.name_hide, nd6.M0(w67Var.j ? 2131745028 : 2131745027, null), R.raw.name_show, nd6.M0(w67Var.j ? 2131749031 : 2131749030, null), t77Var.G);
            this.s.a(s77Var6, dve.o(-1, 48));
            if (w67Var.g) {
                s77Var = s77Var6;
                s77 s77Var7 = new s77(context, R.raw.caption_hide, nd6.M0(2131745040, null), R.raw.caption_show, nd6.M0(2131749043, null), t77Var.G);
                s77Var7.a(w67Var.l, false);
                this.s.a(s77Var7, dve.o(-1, 48));
                s77Var2 = s77Var7;
            } else {
                s77Var = s77Var6;
                s77Var2 = null;
            }
            a8 a8Var9 = new a8(0, t77Var.G, context, true, false);
            final byte b15 = 7;
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                public final /* synthetic */ n77 b;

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
                    n77 n77Var32 = this.b;
                    switch (b62) {
                        case 0:
                            n77Var32.d0.d.d = null;
                            n77Var32.e.e(false);
                            n77Var32.g(false, false);
                            n77Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            h77 h77Var2 = n77Var32.e;
                            t77 t77Var2 = n77Var32.d0;
                            if (n77Var32.a(null) != null) {
                                if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                    jpb jpbVar = h77Var2.W;
                                    s67 a = n77Var32.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                    w67 w67Var4 = t77Var2.d;
                                    int i62 = h77Var2.u;
                                    w67Var4.e = i62;
                                    int i72 = h77Var2.v;
                                    w67Var4.f = i72;
                                    w67Var4.d = ov1.b(i62, i72, a);
                                    t77Var2.b();
                                    t77Var2.a(true);
                                    break;
                                } else {
                                    n77Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            h77 h77Var3 = n77Var32.e;
                            t77 t77Var3 = n77Var32.d0;
                            w67 w67Var5 = t77Var3.d;
                            int i82 = t77Var3.x;
                            boolean z72 = t77Var3.b;
                            if (w67Var5.d != null && !z72) {
                                w67Var5.d = null;
                                h77Var3.e(false);
                                n77Var32.g(false, true);
                                n77Var32.l(true);
                                break;
                            } else if (h77Var3.v - h77Var3.u <= ye7.t1(i82).m4.V1.f()) {
                                s67 a2 = n77Var32.a(null);
                                if (a2 != null) {
                                    if (!h77Var3.w()) {
                                        w67Var5.e = 0;
                                        int min = Math.min(ye7.t1(i82).m4.V1.f(), ov1.d(a2));
                                        w67Var5.f = min;
                                        w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                        View b72 = n77Var32.b();
                                        if (b72 instanceof bd2) {
                                            h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                        }
                                        if (!z72) {
                                            n77Var32.s.getSwipeBack().e(n77Var32.J);
                                        }
                                        n77Var32.g(true, true);
                                        break;
                                    } else {
                                        w67Var5.e = h77Var3.u;
                                        w67Var5.f = h77Var3.v;
                                        jpb jpbVar2 = h77Var3.W;
                                        w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var32.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                        t77Var3.b();
                                        t77Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                n77Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            n77Var32.d0.c(false);
                            break;
                        case 4:
                            n77Var32.d0.c(false);
                            break;
                        case 5:
                            n77Var32.d0.a(true);
                            break;
                        case 6:
                            t77 t77Var4 = n77Var32.d0;
                            if (!t77Var4.b) {
                                kt1 kt1Var = (kt1) t77Var4;
                                kt1Var.a(true);
                                zv1 zv1Var = kt1Var.I;
                                zv1Var.F5 = null;
                                zv1Var.D5 = null;
                                zv1Var.x5.f(null, null, zv1Var.l6, null);
                                zv1Var.D6();
                                break;
                            } else {
                                kt1 kt1Var2 = (kt1) t77Var4;
                                kt1Var2.a(true);
                                zv1 zv1Var2 = kt1Var2.I;
                                zv1Var2.D5 = null;
                                zv1Var2.ec(zv1Var2.F5);
                                break;
                            }
                        case 7:
                            n77Var32.d0.c(true);
                            break;
                        case 8:
                            n77Var32.d0.a(true);
                            break;
                        case 9:
                            kt1 kt1Var3 = (kt1) n77Var32.d0;
                            kt1Var3.a(true);
                            zv1 zv1Var3 = kt1Var3.I;
                            zv1Var3.x5.d(null, zv1Var3.l6);
                            zv1Var3.D6();
                            break;
                        case 10:
                            n77Var32.d0.a(true);
                            break;
                        case 11:
                            kt1 kt1Var4 = (kt1) n77Var32.d0;
                            kt1Var4.a(true);
                            zv1 zv1Var4 = kt1Var4.I;
                            zv1Var4.Y5 = null;
                            ns1 ns1Var = zv1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            w67 w67Var6 = zv1Var4.x5;
                            if (w67Var6 != null) {
                                i52 = ((e) zv1Var4).currentAccount;
                                s67 s67Var = zv1Var4.F5;
                                w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                            }
                            zv1Var4.D6();
                            break;
                        case 12:
                            w67 w67Var7 = n77Var32.d0.d;
                            if (w67Var7.o) {
                                boolean z8 = !w67Var7.q;
                                w67Var7.q = z8;
                                n77Var32.H.a(z8, true);
                                n77Var32.I.a(w67Var7.q, true);
                                if (n77Var32.r.e.size() > 0 && (message2 = ((s67) n77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = w67Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (n77Var32.r.f.size() > 0 && (message = ((s67) n77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = w67Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                n77Var32.i();
                                n77Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            w67 w67Var8 = n77Var32.d0.d;
                            boolean z11 = w67Var8.r;
                            w67Var8.r = !z11;
                            n77Var32.F.a(z11, true);
                            if (n77Var32.r.e.size() > 0 && (message4 = ((s67) n77Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = w67Var8.r;
                            }
                            if (n77Var32.r.f.size() > 0 && (message3 = ((s67) n77Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = w67Var8.r;
                            }
                            n77Var32.i();
                            n77Var32.V = true;
                            break;
                    }
                }
            });
            a8Var9.j(nd6.M0(2131752481, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, dve.o(-1, 48));
            j8 j8Var4 = new j8(context, p77Var);
            asb.i(j8Var4, asb.K(0.06f, brb.E8), p77Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(j8Var4, dve.o(-1, 8));
            a8 a8Var10 = new a8(1, t77Var.G, context, false, false);
            a8Var10.j(nd6.M0(2131754179, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                public final /* synthetic */ n77 b;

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
                    n77 n77Var32 = this.b;
                    switch (b62) {
                        case 0:
                            n77Var32.d0.d.d = null;
                            n77Var32.e.e(false);
                            n77Var32.g(false, false);
                            n77Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            h77 h77Var2 = n77Var32.e;
                            t77 t77Var2 = n77Var32.d0;
                            if (n77Var32.a(null) != null) {
                                if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                    jpb jpbVar = h77Var2.W;
                                    s67 a = n77Var32.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                    w67 w67Var4 = t77Var2.d;
                                    int i62 = h77Var2.u;
                                    w67Var4.e = i62;
                                    int i72 = h77Var2.v;
                                    w67Var4.f = i72;
                                    w67Var4.d = ov1.b(i62, i72, a);
                                    t77Var2.b();
                                    t77Var2.a(true);
                                    break;
                                } else {
                                    n77Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            h77 h77Var3 = n77Var32.e;
                            t77 t77Var3 = n77Var32.d0;
                            w67 w67Var5 = t77Var3.d;
                            int i82 = t77Var3.x;
                            boolean z72 = t77Var3.b;
                            if (w67Var5.d != null && !z72) {
                                w67Var5.d = null;
                                h77Var3.e(false);
                                n77Var32.g(false, true);
                                n77Var32.l(true);
                                break;
                            } else if (h77Var3.v - h77Var3.u <= ye7.t1(i82).m4.V1.f()) {
                                s67 a2 = n77Var32.a(null);
                                if (a2 != null) {
                                    if (!h77Var3.w()) {
                                        w67Var5.e = 0;
                                        int min = Math.min(ye7.t1(i82).m4.V1.f(), ov1.d(a2));
                                        w67Var5.f = min;
                                        w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                        View b72 = n77Var32.b();
                                        if (b72 instanceof bd2) {
                                            h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                        }
                                        if (!z72) {
                                            n77Var32.s.getSwipeBack().e(n77Var32.J);
                                        }
                                        n77Var32.g(true, true);
                                        break;
                                    } else {
                                        w67Var5.e = h77Var3.u;
                                        w67Var5.f = h77Var3.v;
                                        jpb jpbVar2 = h77Var3.W;
                                        w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var32.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                        t77Var3.b();
                                        t77Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                n77Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            n77Var32.d0.c(false);
                            break;
                        case 4:
                            n77Var32.d0.c(false);
                            break;
                        case 5:
                            n77Var32.d0.a(true);
                            break;
                        case 6:
                            t77 t77Var4 = n77Var32.d0;
                            if (!t77Var4.b) {
                                kt1 kt1Var = (kt1) t77Var4;
                                kt1Var.a(true);
                                zv1 zv1Var = kt1Var.I;
                                zv1Var.F5 = null;
                                zv1Var.D5 = null;
                                zv1Var.x5.f(null, null, zv1Var.l6, null);
                                zv1Var.D6();
                                break;
                            } else {
                                kt1 kt1Var2 = (kt1) t77Var4;
                                kt1Var2.a(true);
                                zv1 zv1Var2 = kt1Var2.I;
                                zv1Var2.D5 = null;
                                zv1Var2.ec(zv1Var2.F5);
                                break;
                            }
                        case 7:
                            n77Var32.d0.c(true);
                            break;
                        case 8:
                            n77Var32.d0.a(true);
                            break;
                        case 9:
                            kt1 kt1Var3 = (kt1) n77Var32.d0;
                            kt1Var3.a(true);
                            zv1 zv1Var3 = kt1Var3.I;
                            zv1Var3.x5.d(null, zv1Var3.l6);
                            zv1Var3.D6();
                            break;
                        case 10:
                            n77Var32.d0.a(true);
                            break;
                        case 11:
                            kt1 kt1Var4 = (kt1) n77Var32.d0;
                            kt1Var4.a(true);
                            zv1 zv1Var4 = kt1Var4.I;
                            zv1Var4.Y5 = null;
                            ns1 ns1Var = zv1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            w67 w67Var6 = zv1Var4.x5;
                            if (w67Var6 != null) {
                                i52 = ((e) zv1Var4).currentAccount;
                                s67 s67Var = zv1Var4.F5;
                                w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                            }
                            zv1Var4.D6();
                            break;
                        case 12:
                            w67 w67Var7 = n77Var32.d0.d;
                            if (w67Var7.o) {
                                boolean z8 = !w67Var7.q;
                                w67Var7.q = z8;
                                n77Var32.H.a(z8, true);
                                n77Var32.I.a(w67Var7.q, true);
                                if (n77Var32.r.e.size() > 0 && (message2 = ((s67) n77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = w67Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (n77Var32.r.f.size() > 0 && (message = ((s67) n77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = w67Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                n77Var32.i();
                                n77Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            w67 w67Var8 = n77Var32.d0.d;
                            boolean z11 = w67Var8.r;
                            w67Var8.r = !z11;
                            n77Var32.F.a(z11, true);
                            if (n77Var32.r.e.size() > 0 && (message4 = ((s67) n77Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = w67Var8.r;
                            }
                            if (n77Var32.r.f.size() > 0 && (message3 = ((s67) n77Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = w67Var8.r;
                            }
                            n77Var32.i();
                            n77Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, dve.o(-1, 48));
            a8 a8Var11 = new a8(1, t77Var.G, context, false, true);
            a8Var11.j(nd6.M0(2131751295, null), R.drawable.msg_delete, null);
            int i13 = brb.q7;
            int i14 = brb.p7;
            a8Var11.c(i13, i14);
            final byte b17 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: b77
                public final /* synthetic */ n77 b;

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
                    n77 n77Var32 = this.b;
                    switch (b62) {
                        case 0:
                            n77Var32.d0.d.d = null;
                            n77Var32.e.e(false);
                            n77Var32.g(false, false);
                            n77Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            h77 h77Var2 = n77Var32.e;
                            t77 t77Var2 = n77Var32.d0;
                            if (n77Var32.a(null) != null) {
                                if (h77Var2.v - h77Var2.u <= ye7.t1(t77Var2.x).m4.V1.f()) {
                                    jpb jpbVar = h77Var2.W;
                                    s67 a = n77Var32.a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                                    w67 w67Var4 = t77Var2.d;
                                    int i62 = h77Var2.u;
                                    w67Var4.e = i62;
                                    int i72 = h77Var2.v;
                                    w67Var4.f = i72;
                                    w67Var4.d = ov1.b(i62, i72, a);
                                    t77Var2.b();
                                    t77Var2.a(true);
                                    break;
                                } else {
                                    n77Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            h77 h77Var3 = n77Var32.e;
                            t77 t77Var3 = n77Var32.d0;
                            w67 w67Var5 = t77Var3.d;
                            int i82 = t77Var3.x;
                            boolean z72 = t77Var3.b;
                            if (w67Var5.d != null && !z72) {
                                w67Var5.d = null;
                                h77Var3.e(false);
                                n77Var32.g(false, true);
                                n77Var32.l(true);
                                break;
                            } else if (h77Var3.v - h77Var3.u <= ye7.t1(i82).m4.V1.f()) {
                                s67 a2 = n77Var32.a(null);
                                if (a2 != null) {
                                    if (!h77Var3.w()) {
                                        w67Var5.e = 0;
                                        int min = Math.min(ye7.t1(i82).m4.V1.f(), ov1.d(a2));
                                        w67Var5.f = min;
                                        w67Var5.d = ov1.b(w67Var5.e, min, a2);
                                        View b72 = n77Var32.b();
                                        if (b72 instanceof bd2) {
                                            h77Var3.Z((bd2) b72, w67Var5.e, w67Var5.f);
                                        }
                                        if (!z72) {
                                            n77Var32.s.getSwipeBack().e(n77Var32.J);
                                        }
                                        n77Var32.g(true, true);
                                        break;
                                    } else {
                                        w67Var5.e = h77Var3.u;
                                        w67Var5.f = h77Var3.v;
                                        jpb jpbVar2 = h77Var3.W;
                                        w67Var5.d = ov1.b(w67Var5.e, w67Var5.f, n77Var32.a(jpbVar2 != null ? ((bd2) jpbVar2).getMessageObject() : null));
                                        t77Var3.b();
                                        t77Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                n77Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            n77Var32.d0.c(false);
                            break;
                        case 4:
                            n77Var32.d0.c(false);
                            break;
                        case 5:
                            n77Var32.d0.a(true);
                            break;
                        case 6:
                            t77 t77Var4 = n77Var32.d0;
                            if (!t77Var4.b) {
                                kt1 kt1Var = (kt1) t77Var4;
                                kt1Var.a(true);
                                zv1 zv1Var = kt1Var.I;
                                zv1Var.F5 = null;
                                zv1Var.D5 = null;
                                zv1Var.x5.f(null, null, zv1Var.l6, null);
                                zv1Var.D6();
                                break;
                            } else {
                                kt1 kt1Var2 = (kt1) t77Var4;
                                kt1Var2.a(true);
                                zv1 zv1Var2 = kt1Var2.I;
                                zv1Var2.D5 = null;
                                zv1Var2.ec(zv1Var2.F5);
                                break;
                            }
                        case 7:
                            n77Var32.d0.c(true);
                            break;
                        case 8:
                            n77Var32.d0.a(true);
                            break;
                        case 9:
                            kt1 kt1Var3 = (kt1) n77Var32.d0;
                            kt1Var3.a(true);
                            zv1 zv1Var3 = kt1Var3.I;
                            zv1Var3.x5.d(null, zv1Var3.l6);
                            zv1Var3.D6();
                            break;
                        case 10:
                            n77Var32.d0.a(true);
                            break;
                        case 11:
                            kt1 kt1Var4 = (kt1) n77Var32.d0;
                            kt1Var4.a(true);
                            zv1 zv1Var4 = kt1Var4.I;
                            zv1Var4.Y5 = null;
                            ns1 ns1Var = zv1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            w67 w67Var6 = zv1Var4.x5;
                            if (w67Var6 != null) {
                                i52 = ((e) zv1Var4).currentAccount;
                                s67 s67Var = zv1Var4.F5;
                                w67Var6.e(i52, null, null, s67Var == zv1Var4.m4 ? null : s67Var, zv1Var4.D5, zv1Var4.H5);
                            }
                            zv1Var4.D6();
                            break;
                        case 12:
                            w67 w67Var7 = n77Var32.d0.d;
                            if (w67Var7.o) {
                                boolean z8 = !w67Var7.q;
                                w67Var7.q = z8;
                                n77Var32.H.a(z8, true);
                                n77Var32.I.a(w67Var7.q, true);
                                if (n77Var32.r.e.size() > 0 && (message2 = ((s67) n77Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = w67Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (n77Var32.r.f.size() > 0 && (message = ((s67) n77Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = w67Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                n77Var32.i();
                                n77Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            w67 w67Var8 = n77Var32.d0.d;
                            boolean z11 = w67Var8.r;
                            w67Var8.r = !z11;
                            n77Var32.F.a(z11, true);
                            if (n77Var32.r.e.size() > 0 && (message4 = ((s67) n77Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = w67Var8.r;
                            }
                            if (n77Var32.r.f.size() > 0 && (message3 = ((s67) n77Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = w67Var8.r;
                            }
                            n77Var32.i();
                            n77Var32.V = true;
                            break;
                    }
                }
            });
            a8Var11.h(0.12f, i14);
            this.s.a(a8Var11, dve.o(-1, 48));
            s77 s77Var8 = s77Var;
            s77Var8.a(w67Var.k, false);
            s77 s77Var9 = s77Var2;
            n77 n77Var4 = this;
            s77Var8.setOnClickListener(new f77(this, z, context, s77Var9, s77Var8, (byte) 0));
            n77Var = n77Var4;
            if (s77Var9 != null) {
                s77Var9.setOnClickListener(new ey4(n77Var4, s77Var9, s77Var8, (byte) 8));
                n77Var = n77Var4;
            }
        }
        context2 = context;
        n77Var2 = n77Var;
        i2 = n77Var2.a;
        if (i2 == 1) {
        }
        m = n77Var2.e.m(context2);
        n77Var2.d = m;
        m.setElevation(hm.L(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        n77Var2.addView(m, dve.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / hm.p, 0.0f, 0.0f));
        n77Var2.e.Q(n77Var2.f);
    }

    public final s67 a(s67 s67Var) {
        n67 n67Var;
        w67 w67Var = this.d0.d;
        u67 u67Var = w67Var.a;
        if (u67Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = u67Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (n67Var = (n67) w67Var.a.d.valueAt(0)) == null) {
            return (s67) w67Var.a.e.get(0);
        }
        if (n67Var.i) {
            if (s67Var != null) {
                return s67Var;
            }
            ov1 ov1Var = w67Var.d;
            if (ov1Var != null) {
                return ov1Var.a;
            }
        }
        return n67Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        s67 a = a(null);
        if (a != null) {
            while (true) {
                fv fvVar = this.f;
                if (i >= fvVar.getChildCount()) {
                    break;
                }
                childAt = fvVar.getChildAt(i);
                jm5 jm5Var = (jm5) childAt;
                i = (jm5Var.getMessageObject() == null || !(jm5Var.getMessageObject() == a || jm5Var.getMessageObject().e1() == a.e1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final n67 c(s67 s67Var) {
        if (s67Var.c1() == 0) {
            return null;
        }
        n67 n67Var = (n67) this.r.d.get(s67Var.c1());
        if (n67Var == null || (n67Var.d.size() > 1 && n67Var.d(s67Var) != null)) {
            return n67Var;
        }
        return null;
    }

    public final boolean d(bd2 bd2Var) {
        s67 a;
        if (bd2Var == null || bd2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return bd2Var.getMessageObject() == a || bd2Var.getMessageObject().e1() == a.e1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        y91 y91Var = this.b;
        a77 a77Var = this.c;
        if (z) {
            a77Var.setTranslationY(0.0f);
            y91Var.invalidateOutline();
            y91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            a77Var.setTranslationY(i);
            y91Var.invalidateOutline();
            y91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + y91Var.getMeasuredHeight()) - hm.L(2.0f));
        }
        float x = y91Var.getX();
        npb npbVar = this.d;
        npbVar.setTranslationX(x);
        npbVar.setTranslationY(y91Var.getY());
    }

    public final void f() {
        t77 t77Var = this.d0;
        new d41(t77Var, t77Var.G).I(R.raw.error, nd6.M0(2131746132, null), nd6.M0(2131746131, null)).j();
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
        a8 a8Var = this.E;
        a8 a8Var2 = this.y;
        g77 g77Var = this.x;
        g77 g77Var2 = this.w;
        if (!z2) {
            if (g77Var2 != null) {
                g77Var2.setAlpha(!z ? 1.0f : 0.0f);
                g77Var2.setVisibility(!z ? 0 : 4);
            }
            if (g77Var != null) {
                g77Var.setAlpha(z ? 1.0f : 0.0f);
                g77Var.setVisibility(z ? 0 : 4);
            }
            if (a8Var2 != null) {
                a8Var2.setAlpha(!z ? 1.0f : 0.0f);
                a8Var2.setVisibility(!z ? 0 : 4);
            }
            if (a8Var != null) {
                a8Var.setAlpha(z ? 1.0f : 0.0f);
                a8Var.setVisibility(z ? 0 : 4);
                return;
            }
            return;
        }
        this.Q = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        if (g77Var2 != null) {
            g77Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(g77Var2, (Property<g77, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (g77Var != null) {
            g77Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(g77Var, (Property<g77, Float>) property, z ? 1.0f : 0.0f));
        }
        if (a8Var2 != null) {
            a8Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a8Var2, (Property<a8, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (a8Var != null) {
            a8Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(a8Var, (Property<a8, Float>) property, z ? 1.0f : 0.0f));
        }
        this.Q.playTogether(arrayList);
        this.Q.setDuration(360L);
        this.Q.setInterpolator(r53.h);
        this.Q.addListener(new kg4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(bd2 bd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            w67 w67Var = this.d0.d;
            if (!w67Var.n && (uRLSpan = w67Var.w) != null && (webPage = w67Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                bd2Var.t3(uRLSpan);
                return;
            }
        }
        bd2Var.t3(null);
    }

    public final void i() {
        int i;
        t77 t77Var = this.d0;
        w67 w67Var = t77Var.d;
        j77 j77Var = this.h;
        if (j77Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            s67 s67Var = (s67) this.r.f.get(i2);
            s67Var.M1 = true;
            s67Var.h2 = t77Var.a;
            boolean z = w67Var.k;
            TLRPC.Message message = s67Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                s67Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                s67Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = w67Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = s67Var.k.media;
                        messageMedia2.webpage = w67Var.v;
                        boolean z2 = w67Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        s67Var.y = null;
                        s67Var.o0();
                        s67Var.p0 = null;
                        s67Var.q0 = null;
                        s67Var.n0 = null;
                        s67Var.o0 = null;
                        s67Var.r0(true);
                        s67Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (w67Var.l) {
                s67Var.z = null;
            } else {
                s67Var.k0();
            }
            if (s67Var.S3()) {
                v67 v67Var = (v67) s67Var.k.media;
                v67Var.results.total_voters = w67Var.l ? 0 : v67Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !w67Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            j77Var.U((n67) this.r.d.valueAt(i4));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        t77 t77Var = this.d0;
        boolean z = t77Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        fv fvVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(hm.L(8.0f) + fvVar.getMeasuredWidth());
        } else {
            int measuredHeight = fvVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < fvVar.getChildCount(); i3++) {
                View childAt = fvVar.getChildAt(i3);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            u67 u67Var = this.r;
            if (u67Var == null || i2 == 0 || i2 > u67Var.f.size()) {
                this.S = 0;
            } else {
                int d = b10.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((fvVar.getMeasuredHeight() - this.S) + d) - ((int) ((((hm.q.y - (Build.VERSION.SDK_INT >= 35 ? hm.n : 0)) * 0.8f) - this.a0) - hm.L(8.0f))), this.S);
            }
            float z2 = bq1.z(getMeasuredHeight() - hm.L(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - hm.L(8.0f)), 2.0f, hm.L(8.0f)) - this.S;
            this.T = z2;
            if (z2 > hm.L(8.0f)) {
                this.T = hm.L(8.0f);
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
        ValueAnimator valueAnimator = t77Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        t77Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c77
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                n77 n77Var = n77.this;
                int i5 = (int) ((n77Var.S * floatValue) + (i * f3));
                n77Var.U = i5;
                n77Var.e((n77Var.T * floatValue) + (f * f3), i5);
            }
        });
        t77Var.h.setDuration(250L);
        t77Var.h.setInterpolator(fc2.V);
        t77Var.h.addListener(new zb5(this, (byte) 18));
        hm.d3(t77Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        s67 s67Var;
        t77 t77Var = this.d0;
        w67 w67Var = t77Var.d;
        if (this.a == 0) {
            h77 h77Var = this.e;
            if (h77Var.v - h77Var.u <= ye7.t1(t77Var.x).m4.V1.f()) {
                jpb jpbVar = h77Var.W;
                s67 a = a(jpbVar != null ? ((bd2) jpbVar).getMessageObject() : null);
                if (w67Var.d != null && h77Var.w()) {
                    w67Var.e = h77Var.u;
                    w67Var.f = h77Var.v;
                    if (a != null) {
                        ov1 ov1Var = w67Var.d;
                        if (ov1Var.m || (s67Var = ov1Var.a) == null || s67Var.e1() != a.e1()) {
                            w67Var.d = ov1.b(w67Var.e, w67Var.f, a);
                            t77Var.b();
                        }
                    }
                }
                h77Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        t77 t77Var = this.d0;
        TLRPC.User user = t77Var.n;
        w67 w67Var = t77Var.d;
        TLRPC.Chat chat = t77Var.r;
        a77 a77Var = this.c;
        int i = this.a;
        if (i == 1) {
            u67 u67Var = w67Var.b;
            a77Var.b(nd6.G(u67Var == null ? 0 : u67Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            a77Var.a(!w67Var.h ? w67Var.m ? user != null ? nd6.a0("ForwardPreviewSendersNameVisible", null, 2131750507, rw2.m(0, user.first_name, user.last_name)) : (!de2.T(chat) || chat.megagroup) ? nd6.M0(2131750505, null) : nd6.M0(2131750506, null) : user != null ? nd6.a0("ForwardPreviewSendersNameVisible", null, 2131750507, rw2.m(0, user.first_name, user.last_name)) : (!de2.T(chat) || chat.megagroup) ? nd6.M0(2131750508, null) : nd6.M0(2131750509, null) : !w67Var.k ? user != null ? nd6.a0("ForwardPreviewSendersNameVisible", null, 2131750507, rw2.m(0, user.first_name, user.last_name)) : (!de2.T(chat) || chat.megagroup) ? nd6.M0(2131750505, null) : nd6.M0(2131750506, null) : user != null ? nd6.a0("ForwardPreviewSendersNameHidden", null, 2131750510, rw2.m(0, user.first_name, user.last_name)) : (!de2.T(chat) || chat.megagroup) ? nd6.M0(2131750508, null) : nd6.M0(2131750509, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    a77Var.b(nd6.M0(2131748270, null), z);
                    a77Var.a(nd6.M0(2131748271, null), z);
                    return;
                }
                return;
            }
            if (w67Var.d == null || !w67Var.a.j) {
                a77Var.b(nd6.M0(2131748267, null), z);
                a77Var.a(w67Var.a.j ? nd6.M0(2131748268, null) : "", z);
            } else {
                a77Var.b(nd6.M0(2131746577, null), z);
                a77Var.a(nd6.M0(2131746576, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            hm.d0(this.f, new gl3(this, (byte) 28));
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
        t77 t77Var = this.d0;
        t77Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = t77Var.w;
        y91 y91Var = this.b;
        if (z2) {
            y91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) y91Var.getLayoutParams()).topMargin = hm.L(8.0f);
            ((ViewGroup.MarginLayoutParams) y91Var.getLayoutParams()).bottomMargin = hm.L(8.0f);
            y91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(hm.L(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) y91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) y91Var.getLayoutParams()).bottomMargin = 0;
            y91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - hm.L(6.0f)) - this.a0;
            if (y91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                y91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            y91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - y91Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                s67 s67Var = (s67) this.r.f.get(i4);
                s67Var.d2 = t77Var.w ? y91Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - hm.L(16.0f);
                s67Var.S1 = false;
                s67Var.M1 = true;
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
