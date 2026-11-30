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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t67 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final a8 E;
    public final y67 F;
    public final FrameLayout G;
    public final y67 H;
    public final y67 I;
    public final int J;
    public final vy6 K;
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
    public final y81 b;
    public int b0;
    public final g67 c;
    public boolean c0;
    public final bpb d;
    public final /* synthetic */ z67 d0;
    public final n67 e;
    public final fu f;
    public final p67 h;
    public final jr n;
    public a67 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final m67 w;
    public final m67 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06dd  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, jrb] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t67(z67 z67Var, Context context, int i) {
        super(r5);
        c67 c67Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        t67 t67Var;
        boolean z;
        y67 y67Var;
        y67 y67Var2;
        t67 t67Var2;
        int i2;
        bpb m;
        boolean z2;
        ?? r11;
        int i3;
        c67 c67Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = z67Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new vy6((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new a7(this, (byte) 11));
        byte b3 = 6;
        y81 y81Var = new y81(b3, context3, this);
        this.b = y81Var;
        v67 v67Var = z67Var.G;
        boolean z4 = z67Var.b;
        c67 c67Var3 = z67Var.d;
        Drawable l = ((av1) v67Var).l();
        if (((av1) v67Var).f == null) {
            int i4 = pqb.a;
        }
        y81Var.U(l);
        y81Var.setOccupyStatusBar(false);
        y81Var.setOutlineProvider(new dl0(this, b3));
        y81Var.setClipToOutline(true);
        y81Var.setElevation(gl.M(4.0f));
        g67 g67Var = new g67(context3, v67Var);
        this.c = g67Var;
        nrb.h(pqb.s8, v67Var, g67Var);
        n67 n67Var = new n67(this);
        this.e = n67Var;
        n67Var.D = new wr1(this, b);
        fu fuVar = new fu(this, context3, v67Var, (byte) 26);
        this.f = fuVar;
        p67 p67Var = new p67(this, fuVar, v67Var);
        this.h = p67Var;
        fuVar.setItemAnimator(p67Var);
        fuVar.setOnScrollListener(new cp2(this, (byte) 25));
        fuVar.setOnItemClickListener(new q67(this));
        jr jrVar = new jr(this, (byte) 5);
        this.n = jrVar;
        fuVar.setAdapter(jrVar);
        fuVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        f57 f57Var = new f57(this, b);
        byte b4 = 9;
        f57Var.O = new cr1(this, b4);
        fuVar.setClipToPadding(false);
        fuVar.setLayoutManager(f57Var);
        fuVar.i(new dr1(b4));
        y81Var.addView(fuVar);
        addView(y81Var, que.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        y81Var.addView(g67Var, que.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, v67Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new k67(this, (byte) 1));
        jl0 c = z67Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(awd.k(v67Var));
        c.r(gl.M(8.0f));
        c.S.e = true;
        c.s(gl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, que.c(-2.0f, -2));
        if (i == 0) {
            a67 a67Var = c67Var3.a;
            boolean z5 = c67Var3.s;
            if (a67Var != null) {
                boolean z6 = a67Var.j;
                float f = 48.0f;
                if (!z6 || c67Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    c67Var = c67Var3;
                } else {
                    LinearLayout j = ck9.j(context3, 1);
                    if (z4) {
                        i3 = 2131746149;
                        c67Var2 = c67Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        c67Var2 = c67Var3;
                        obj = null;
                        a8 a8Var = new a8(0, z67Var.G, context3, true, false);
                        a8Var.j(sc6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                            public final /* synthetic */ t67 b;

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
                                t67 t67Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        t67Var3.d0.d.d = null;
                                        t67Var3.e.e(false);
                                        t67Var3.g(false, false);
                                        t67Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        n67 n67Var2 = t67Var3.e;
                                        z67 z67Var2 = t67Var3.d0;
                                        if (t67Var3.a(null) != null) {
                                            if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                                xob xobVar = n67Var2.W;
                                                y57 a = t67Var3.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                                c67 c67Var4 = z67Var2.d;
                                                int i6 = n67Var2.u;
                                                c67Var4.e = i6;
                                                int i7 = n67Var2.v;
                                                c67Var4.f = i7;
                                                c67Var4.d = ru1.b(i6, i7, a);
                                                z67Var2.b();
                                                z67Var2.a(true);
                                                break;
                                            } else {
                                                t67Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        n67 n67Var3 = t67Var3.e;
                                        z67 z67Var3 = t67Var3.d0;
                                        c67 c67Var5 = z67Var3.d;
                                        int i8 = z67Var3.x;
                                        boolean z7 = z67Var3.b;
                                        if (c67Var5.d != null && !z7) {
                                            c67Var5.d = null;
                                            n67Var3.e(false);
                                            t67Var3.g(false, true);
                                            t67Var3.l(true);
                                            break;
                                        } else if (n67Var3.v - n67Var3.u <= ce7.s1(i8).l4.V1.f()) {
                                            y57 a2 = t67Var3.a(null);
                                            if (a2 != null) {
                                                if (!n67Var3.w()) {
                                                    c67Var5.e = 0;
                                                    int min = Math.min(ce7.s1(i8).l4.V1.f(), ru1.d(a2));
                                                    c67Var5.f = min;
                                                    c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                    View b6 = t67Var3.b();
                                                    if (b6 instanceof ec2) {
                                                        n67Var3.Z((ec2) b6, c67Var5.e, c67Var5.f);
                                                    }
                                                    if (!z7) {
                                                        t67Var3.s.getSwipeBack().e(t67Var3.J);
                                                    }
                                                    t67Var3.g(true, true);
                                                    break;
                                                } else {
                                                    c67Var5.e = n67Var3.u;
                                                    c67Var5.f = n67Var3.v;
                                                    xob xobVar2 = n67Var3.W;
                                                    c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var3.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                    z67Var3.b();
                                                    z67Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            t67Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        t67Var3.d0.c(false);
                                        break;
                                    case 4:
                                        t67Var3.d0.c(false);
                                        break;
                                    case 5:
                                        t67Var3.d0.a(true);
                                        break;
                                    case 6:
                                        z67 z67Var4 = t67Var3.d0;
                                        if (!z67Var4.b) {
                                            ms1 ms1Var = (ms1) z67Var4;
                                            ms1Var.a(true);
                                            cv1 cv1Var = ms1Var.I;
                                            cv1Var.F5 = null;
                                            cv1Var.D5 = null;
                                            cv1Var.x5.f(null, null, cv1Var.l6, null);
                                            cv1Var.C6();
                                            break;
                                        } else {
                                            ms1 ms1Var2 = (ms1) z67Var4;
                                            ms1Var2.a(true);
                                            cv1 cv1Var2 = ms1Var2.I;
                                            cv1Var2.D5 = null;
                                            cv1Var2.cc(cv1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        t67Var3.d0.c(true);
                                        break;
                                    case 8:
                                        t67Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ms1 ms1Var3 = (ms1) t67Var3.d0;
                                        ms1Var3.a(true);
                                        cv1 cv1Var3 = ms1Var3.I;
                                        cv1Var3.x5.d(null, cv1Var3.l6);
                                        cv1Var3.C6();
                                        break;
                                    case 10:
                                        t67Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ms1 ms1Var4 = (ms1) t67Var3.d0;
                                        ms1Var4.a(true);
                                        cv1 cv1Var4 = ms1Var4.I;
                                        cv1Var4.Y5 = null;
                                        pr1 pr1Var = cv1Var4.a0;
                                        if (pr1Var != null) {
                                            pr1Var.M3 = null;
                                            pr1Var.N3 = false;
                                        }
                                        c67 c67Var6 = cv1Var4.x5;
                                        if (c67Var6 != null) {
                                            i5 = ((e) cv1Var4).currentAccount;
                                            y57 y57Var = cv1Var4.F5;
                                            c67Var6.e(i5, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                        }
                                        cv1Var4.C6();
                                        break;
                                    case 12:
                                        c67 c67Var7 = t67Var3.d0.d;
                                        if (c67Var7.o) {
                                            boolean z8 = !c67Var7.q;
                                            c67Var7.q = z8;
                                            t67Var3.H.a(z8, true);
                                            t67Var3.I.a(c67Var7.q, true);
                                            if (t67Var3.r.e.size() > 0 && (message2 = ((y57) t67Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = c67Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (t67Var3.r.f.size() > 0 && (message = ((y57) t67Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = c67Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            t67Var3.i();
                                            t67Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        c67 c67Var8 = t67Var3.d0.d;
                                        boolean z11 = c67Var8.r;
                                        c67Var8.r = !z11;
                                        t67Var3.F.a(z11, true);
                                        if (t67Var3.r.e.size() > 0 && (message4 = ((y57) t67Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = c67Var8.r;
                                        }
                                        if (t67Var3.r.f.size() > 0 && (message3 = ((y57) t67Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = c67Var8.r;
                                        }
                                        t67Var3.i();
                                        t67Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var, que.o(-1, 48));
                        j8 j8Var = new j8(context3, v67Var);
                        nrb.i(j8Var, nrb.K(0.06f, pqb.E8), v67Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(j8Var, que.o(-1, 8));
                        a8 a8Var2 = new a8(0, z67Var.G, context3, false, true);
                        i3 = 2131746149;
                        a8Var2.j(sc6.M0(2131746149, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                            public final /* synthetic */ t67 b;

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
                                byte b5 = z7;
                                t67 t67Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        t67Var3.d0.d.d = null;
                                        t67Var3.e.e(false);
                                        t67Var3.g(false, false);
                                        t67Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        n67 n67Var2 = t67Var3.e;
                                        z67 z67Var2 = t67Var3.d0;
                                        if (t67Var3.a(null) != null) {
                                            if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                                xob xobVar = n67Var2.W;
                                                y57 a = t67Var3.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                                c67 c67Var4 = z67Var2.d;
                                                int i6 = n67Var2.u;
                                                c67Var4.e = i6;
                                                int i7 = n67Var2.v;
                                                c67Var4.f = i7;
                                                c67Var4.d = ru1.b(i6, i7, a);
                                                z67Var2.b();
                                                z67Var2.a(true);
                                                break;
                                            } else {
                                                t67Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        n67 n67Var3 = t67Var3.e;
                                        z67 z67Var3 = t67Var3.d0;
                                        c67 c67Var5 = z67Var3.d;
                                        int i8 = z67Var3.x;
                                        boolean z72 = z67Var3.b;
                                        if (c67Var5.d != null && !z72) {
                                            c67Var5.d = null;
                                            n67Var3.e(false);
                                            t67Var3.g(false, true);
                                            t67Var3.l(true);
                                            break;
                                        } else if (n67Var3.v - n67Var3.u <= ce7.s1(i8).l4.V1.f()) {
                                            y57 a2 = t67Var3.a(null);
                                            if (a2 != null) {
                                                if (!n67Var3.w()) {
                                                    c67Var5.e = 0;
                                                    int min = Math.min(ce7.s1(i8).l4.V1.f(), ru1.d(a2));
                                                    c67Var5.f = min;
                                                    c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                    View b6 = t67Var3.b();
                                                    if (b6 instanceof ec2) {
                                                        n67Var3.Z((ec2) b6, c67Var5.e, c67Var5.f);
                                                    }
                                                    if (!z72) {
                                                        t67Var3.s.getSwipeBack().e(t67Var3.J);
                                                    }
                                                    t67Var3.g(true, true);
                                                    break;
                                                } else {
                                                    c67Var5.e = n67Var3.u;
                                                    c67Var5.f = n67Var3.v;
                                                    xob xobVar2 = n67Var3.W;
                                                    c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var3.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                    z67Var3.b();
                                                    z67Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            t67Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        t67Var3.d0.c(false);
                                        break;
                                    case 4:
                                        t67Var3.d0.c(false);
                                        break;
                                    case 5:
                                        t67Var3.d0.a(true);
                                        break;
                                    case 6:
                                        z67 z67Var4 = t67Var3.d0;
                                        if (!z67Var4.b) {
                                            ms1 ms1Var = (ms1) z67Var4;
                                            ms1Var.a(true);
                                            cv1 cv1Var = ms1Var.I;
                                            cv1Var.F5 = null;
                                            cv1Var.D5 = null;
                                            cv1Var.x5.f(null, null, cv1Var.l6, null);
                                            cv1Var.C6();
                                            break;
                                        } else {
                                            ms1 ms1Var2 = (ms1) z67Var4;
                                            ms1Var2.a(true);
                                            cv1 cv1Var2 = ms1Var2.I;
                                            cv1Var2.D5 = null;
                                            cv1Var2.cc(cv1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        t67Var3.d0.c(true);
                                        break;
                                    case 8:
                                        t67Var3.d0.a(true);
                                        break;
                                    case 9:
                                        ms1 ms1Var3 = (ms1) t67Var3.d0;
                                        ms1Var3.a(true);
                                        cv1 cv1Var3 = ms1Var3.I;
                                        cv1Var3.x5.d(null, cv1Var3.l6);
                                        cv1Var3.C6();
                                        break;
                                    case 10:
                                        t67Var3.d0.a(true);
                                        break;
                                    case 11:
                                        ms1 ms1Var4 = (ms1) t67Var3.d0;
                                        ms1Var4.a(true);
                                        cv1 cv1Var4 = ms1Var4.I;
                                        cv1Var4.Y5 = null;
                                        pr1 pr1Var = cv1Var4.a0;
                                        if (pr1Var != null) {
                                            pr1Var.M3 = null;
                                            pr1Var.N3 = false;
                                        }
                                        c67 c67Var6 = cv1Var4.x5;
                                        if (c67Var6 != null) {
                                            i5 = ((e) cv1Var4).currentAccount;
                                            y57 y57Var = cv1Var4.F5;
                                            c67Var6.e(i5, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                        }
                                        cv1Var4.C6();
                                        break;
                                    case 12:
                                        c67 c67Var7 = t67Var3.d0.d;
                                        if (c67Var7.o) {
                                            boolean z8 = !c67Var7.q;
                                            c67Var7.q = z8;
                                            t67Var3.H.a(z8, true);
                                            t67Var3.I.a(c67Var7.q, true);
                                            if (t67Var3.r.e.size() > 0 && (message2 = ((y57) t67Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = c67Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (t67Var3.r.f.size() > 0 && (message = ((y57) t67Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = c67Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            t67Var3.i();
                                            t67Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        c67 c67Var8 = t67Var3.d0.d;
                                        boolean z11 = c67Var8.r;
                                        c67Var8.r = !z11;
                                        t67Var3.F.a(z11, true);
                                        if (t67Var3.r.e.size() > 0 && (message4 = ((y57) t67Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = c67Var8.r;
                                        }
                                        if (t67Var3.r.f.size() > 0 && (message3 = ((y57) t67Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = c67Var8.r;
                                        }
                                        t67Var3.i();
                                        t67Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var2, que.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i5 = i3;
                    ?? r112 = obj;
                    m67 m67Var = new m67(context, 1, true, false, z67Var.G, (byte) 0);
                    this.w = m67Var;
                    m67Var.j(sc6.M0(z4 ? i5 : 2131745373, r112), R.drawable.menu_select_quote, r112);
                    m67 m67Var2 = new m67(context, 1, true, false, z67Var.G, (byte) 1);
                    context3 = context;
                    this.x = m67Var2;
                    m67Var2.j(sc6.M0(2131752029, r112), R.drawable.menu_quote_delete, r112);
                    int i6 = pqb.I5;
                    Drawable Y = pqb.Y(pqb.v0(i6, v67Var), 6, 0);
                    jrb M = nrb.M(i6);
                    frameLayout.setBackground(Y);
                    nrb.j(frameLayout, Y, r112, M, v67Var);
                    final byte b5 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                        public final /* synthetic */ t67 b;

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
                            t67 t67Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    t67Var3.d0.d.d = null;
                                    t67Var3.e.e(false);
                                    t67Var3.g(false, false);
                                    t67Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n67 n67Var2 = t67Var3.e;
                                    z67 z67Var2 = t67Var3.d0;
                                    if (t67Var3.a(null) != null) {
                                        if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                            xob xobVar = n67Var2.W;
                                            y57 a = t67Var3.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                            c67 c67Var4 = z67Var2.d;
                                            int i62 = n67Var2.u;
                                            c67Var4.e = i62;
                                            int i7 = n67Var2.v;
                                            c67Var4.f = i7;
                                            c67Var4.d = ru1.b(i62, i7, a);
                                            z67Var2.b();
                                            z67Var2.a(true);
                                            break;
                                        } else {
                                            t67Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n67 n67Var3 = t67Var3.e;
                                    z67 z67Var3 = t67Var3.d0;
                                    c67 c67Var5 = z67Var3.d;
                                    int i8 = z67Var3.x;
                                    boolean z72 = z67Var3.b;
                                    if (c67Var5.d != null && !z72) {
                                        c67Var5.d = null;
                                        n67Var3.e(false);
                                        t67Var3.g(false, true);
                                        t67Var3.l(true);
                                        break;
                                    } else if (n67Var3.v - n67Var3.u <= ce7.s1(i8).l4.V1.f()) {
                                        y57 a2 = t67Var3.a(null);
                                        if (a2 != null) {
                                            if (!n67Var3.w()) {
                                                c67Var5.e = 0;
                                                int min = Math.min(ce7.s1(i8).l4.V1.f(), ru1.d(a2));
                                                c67Var5.f = min;
                                                c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                View b6 = t67Var3.b();
                                                if (b6 instanceof ec2) {
                                                    n67Var3.Z((ec2) b6, c67Var5.e, c67Var5.f);
                                                }
                                                if (!z72) {
                                                    t67Var3.s.getSwipeBack().e(t67Var3.J);
                                                }
                                                t67Var3.g(true, true);
                                                break;
                                            } else {
                                                c67Var5.e = n67Var3.u;
                                                c67Var5.f = n67Var3.v;
                                                xob xobVar2 = n67Var3.W;
                                                c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var3.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                z67Var3.b();
                                                z67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        t67Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    t67Var3.d0.c(false);
                                    break;
                                case 4:
                                    t67Var3.d0.c(false);
                                    break;
                                case 5:
                                    t67Var3.d0.a(true);
                                    break;
                                case 6:
                                    z67 z67Var4 = t67Var3.d0;
                                    if (!z67Var4.b) {
                                        ms1 ms1Var = (ms1) z67Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) z67Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    t67Var3.d0.c(true);
                                    break;
                                case 8:
                                    t67Var3.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) t67Var3.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    t67Var3.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) t67Var3.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    c67 c67Var6 = cv1Var4.x5;
                                    if (c67Var6 != null) {
                                        i52 = ((e) cv1Var4).currentAccount;
                                        y57 y57Var = cv1Var4.F5;
                                        c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    c67 c67Var7 = t67Var3.d0.d;
                                    if (c67Var7.o) {
                                        boolean z8 = !c67Var7.q;
                                        c67Var7.q = z8;
                                        t67Var3.H.a(z8, true);
                                        t67Var3.I.a(c67Var7.q, true);
                                        if (t67Var3.r.e.size() > 0 && (message2 = ((y57) t67Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = c67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (t67Var3.r.f.size() > 0 && (message = ((y57) t67Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = c67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        t67Var3.i();
                                        t67Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    c67 c67Var8 = t67Var3.d0.d;
                                    boolean z11 = c67Var8.r;
                                    c67Var8.r = !z11;
                                    t67Var3.F.a(z11, true);
                                    if (t67Var3.r.e.size() > 0 && (message4 = ((y57) t67Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = c67Var8.r;
                                    }
                                    if (t67Var3.r.f.size() > 0 && (message3 = ((y57) t67Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = c67Var8.r;
                                    }
                                    t67Var3.i();
                                    t67Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(m67Var, que.c(48.0f, -1));
                    frameLayout.addView(m67Var2, que.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, que.o(-1, 48));
                    c67Var = c67Var2;
                    r11 = r112;
                }
                if (!c67Var.t && !z2 && !c67Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    a8 a8Var3 = new a8(1, z67Var.G, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.j(sc6.M0(2131745972, r11), R.drawable.msg_forward_replace, r11);
                    final byte b6 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                        public final /* synthetic */ t67 b;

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
                            t67 t67Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    t67Var3.d0.d.d = null;
                                    t67Var3.e.e(false);
                                    t67Var3.g(false, false);
                                    t67Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n67 n67Var2 = t67Var3.e;
                                    z67 z67Var2 = t67Var3.d0;
                                    if (t67Var3.a(null) != null) {
                                        if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                            xob xobVar = n67Var2.W;
                                            y57 a = t67Var3.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                            c67 c67Var4 = z67Var2.d;
                                            int i62 = n67Var2.u;
                                            c67Var4.e = i62;
                                            int i7 = n67Var2.v;
                                            c67Var4.f = i7;
                                            c67Var4.d = ru1.b(i62, i7, a);
                                            z67Var2.b();
                                            z67Var2.a(true);
                                            break;
                                        } else {
                                            t67Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n67 n67Var3 = t67Var3.e;
                                    z67 z67Var3 = t67Var3.d0;
                                    c67 c67Var5 = z67Var3.d;
                                    int i8 = z67Var3.x;
                                    boolean z72 = z67Var3.b;
                                    if (c67Var5.d != null && !z72) {
                                        c67Var5.d = null;
                                        n67Var3.e(false);
                                        t67Var3.g(false, true);
                                        t67Var3.l(true);
                                        break;
                                    } else if (n67Var3.v - n67Var3.u <= ce7.s1(i8).l4.V1.f()) {
                                        y57 a2 = t67Var3.a(null);
                                        if (a2 != null) {
                                            if (!n67Var3.w()) {
                                                c67Var5.e = 0;
                                                int min = Math.min(ce7.s1(i8).l4.V1.f(), ru1.d(a2));
                                                c67Var5.f = min;
                                                c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                View b62 = t67Var3.b();
                                                if (b62 instanceof ec2) {
                                                    n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                                }
                                                if (!z72) {
                                                    t67Var3.s.getSwipeBack().e(t67Var3.J);
                                                }
                                                t67Var3.g(true, true);
                                                break;
                                            } else {
                                                c67Var5.e = n67Var3.u;
                                                c67Var5.f = n67Var3.v;
                                                xob xobVar2 = n67Var3.W;
                                                c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var3.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                z67Var3.b();
                                                z67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        t67Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    t67Var3.d0.c(false);
                                    break;
                                case 4:
                                    t67Var3.d0.c(false);
                                    break;
                                case 5:
                                    t67Var3.d0.a(true);
                                    break;
                                case 6:
                                    z67 z67Var4 = t67Var3.d0;
                                    if (!z67Var4.b) {
                                        ms1 ms1Var = (ms1) z67Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) z67Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    t67Var3.d0.c(true);
                                    break;
                                case 8:
                                    t67Var3.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) t67Var3.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    t67Var3.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) t67Var3.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    c67 c67Var6 = cv1Var4.x5;
                                    if (c67Var6 != null) {
                                        i52 = ((e) cv1Var4).currentAccount;
                                        y57 y57Var = cv1Var4.F5;
                                        c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    c67 c67Var7 = t67Var3.d0.d;
                                    if (c67Var7.o) {
                                        boolean z8 = !c67Var7.q;
                                        c67Var7.q = z8;
                                        t67Var3.H.a(z8, true);
                                        t67Var3.I.a(c67Var7.q, true);
                                        if (t67Var3.r.e.size() > 0 && (message2 = ((y57) t67Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = c67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (t67Var3.r.f.size() > 0 && (message = ((y57) t67Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = c67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        t67Var3.i();
                                        t67Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    c67 c67Var8 = t67Var3.d0.d;
                                    boolean z11 = c67Var8.r;
                                    c67Var8.r = !z11;
                                    t67Var3.F.a(z11, true);
                                    if (t67Var3.r.e.size() > 0 && (message4 = ((y57) t67Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = c67Var8.r;
                                    }
                                    if (t67Var3.r.f.size() > 0 && (message3 = ((y57) t67Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = c67Var8.r;
                                    }
                                    t67Var3.i();
                                    t67Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    a8 a8Var4 = new a8(1, z67Var.G, context3, false, false);
                    this.E = a8Var4;
                    a8Var4.j(sc6.M0(2131746147, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                        public final /* synthetic */ t67 b;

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
                            t67 t67Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    t67Var3.d0.d.d = null;
                                    t67Var3.e.e(false);
                                    t67Var3.g(false, false);
                                    t67Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n67 n67Var2 = t67Var3.e;
                                    z67 z67Var2 = t67Var3.d0;
                                    if (t67Var3.a(null) != null) {
                                        if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                            xob xobVar = n67Var2.W;
                                            y57 a = t67Var3.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                            c67 c67Var4 = z67Var2.d;
                                            int i62 = n67Var2.u;
                                            c67Var4.e = i62;
                                            int i7 = n67Var2.v;
                                            c67Var4.f = i7;
                                            c67Var4.d = ru1.b(i62, i7, a);
                                            z67Var2.b();
                                            z67Var2.a(true);
                                            break;
                                        } else {
                                            t67Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n67 n67Var3 = t67Var3.e;
                                    z67 z67Var3 = t67Var3.d0;
                                    c67 c67Var5 = z67Var3.d;
                                    int i8 = z67Var3.x;
                                    boolean z72 = z67Var3.b;
                                    if (c67Var5.d != null && !z72) {
                                        c67Var5.d = null;
                                        n67Var3.e(false);
                                        t67Var3.g(false, true);
                                        t67Var3.l(true);
                                        break;
                                    } else if (n67Var3.v - n67Var3.u <= ce7.s1(i8).l4.V1.f()) {
                                        y57 a2 = t67Var3.a(null);
                                        if (a2 != null) {
                                            if (!n67Var3.w()) {
                                                c67Var5.e = 0;
                                                int min = Math.min(ce7.s1(i8).l4.V1.f(), ru1.d(a2));
                                                c67Var5.f = min;
                                                c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                View b62 = t67Var3.b();
                                                if (b62 instanceof ec2) {
                                                    n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                                }
                                                if (!z72) {
                                                    t67Var3.s.getSwipeBack().e(t67Var3.J);
                                                }
                                                t67Var3.g(true, true);
                                                break;
                                            } else {
                                                c67Var5.e = n67Var3.u;
                                                c67Var5.f = n67Var3.v;
                                                xob xobVar2 = n67Var3.W;
                                                c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var3.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                z67Var3.b();
                                                z67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        t67Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    t67Var3.d0.c(false);
                                    break;
                                case 4:
                                    t67Var3.d0.c(false);
                                    break;
                                case 5:
                                    t67Var3.d0.a(true);
                                    break;
                                case 6:
                                    z67 z67Var4 = t67Var3.d0;
                                    if (!z67Var4.b) {
                                        ms1 ms1Var = (ms1) z67Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) z67Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    t67Var3.d0.c(true);
                                    break;
                                case 8:
                                    t67Var3.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) t67Var3.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    t67Var3.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) t67Var3.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    c67 c67Var6 = cv1Var4.x5;
                                    if (c67Var6 != null) {
                                        i52 = ((e) cv1Var4).currentAccount;
                                        y57 y57Var = cv1Var4.F5;
                                        c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    c67 c67Var7 = t67Var3.d0.d;
                                    if (c67Var7.o) {
                                        boolean z8 = !c67Var7.q;
                                        c67Var7.q = z8;
                                        t67Var3.H.a(z8, true);
                                        t67Var3.I.a(c67Var7.q, true);
                                        if (t67Var3.r.e.size() > 0 && (message2 = ((y57) t67Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = c67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (t67Var3.r.f.size() > 0 && (message = ((y57) t67Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = c67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        t67Var3.i();
                                        t67Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    c67 c67Var8 = t67Var3.d0.d;
                                    boolean z11 = c67Var8.r;
                                    c67Var8.r = !z11;
                                    t67Var3.F.a(z11, true);
                                    if (t67Var3.r.e.size() > 0 && (message4 = ((y57) t67Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = c67Var8.r;
                                    }
                                    if (t67Var3.r.f.size() > 0 && (message3 = ((y57) t67Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = c67Var8.r;
                                    }
                                    t67Var3.i();
                                    t67Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, que.c(f2, -1));
                    frameLayout2.addView(a8Var3, que.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, que.o(-1, 48));
                }
                if (!z2 && !c67Var.u) {
                    View j8Var2 = new j8(context3, v67Var);
                    nrb.i(j8Var2, nrb.K(0.06f, pqb.E8), v67Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var2, que.o(-1, 8));
                }
                g(c67Var.d != null, false);
                a8 a8Var5 = new a8(1, z67Var.G, context3, false, false);
                a8Var5.j(sc6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b8 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                    public final /* synthetic */ t67 b;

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
                        t67 t67Var3 = this.b;
                        switch (b52) {
                            case 0:
                                t67Var3.d0.d.d = null;
                                t67Var3.e.e(false);
                                t67Var3.g(false, false);
                                t67Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                n67 n67Var2 = t67Var3.e;
                                z67 z67Var2 = t67Var3.d0;
                                if (t67Var3.a(null) != null) {
                                    if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                        xob xobVar = n67Var2.W;
                                        y57 a = t67Var3.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                        c67 c67Var4 = z67Var2.d;
                                        int i62 = n67Var2.u;
                                        c67Var4.e = i62;
                                        int i7 = n67Var2.v;
                                        c67Var4.f = i7;
                                        c67Var4.d = ru1.b(i62, i7, a);
                                        z67Var2.b();
                                        z67Var2.a(true);
                                        break;
                                    } else {
                                        t67Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                n67 n67Var3 = t67Var3.e;
                                z67 z67Var3 = t67Var3.d0;
                                c67 c67Var5 = z67Var3.d;
                                int i8 = z67Var3.x;
                                boolean z72 = z67Var3.b;
                                if (c67Var5.d != null && !z72) {
                                    c67Var5.d = null;
                                    n67Var3.e(false);
                                    t67Var3.g(false, true);
                                    t67Var3.l(true);
                                    break;
                                } else if (n67Var3.v - n67Var3.u <= ce7.s1(i8).l4.V1.f()) {
                                    y57 a2 = t67Var3.a(null);
                                    if (a2 != null) {
                                        if (!n67Var3.w()) {
                                            c67Var5.e = 0;
                                            int min = Math.min(ce7.s1(i8).l4.V1.f(), ru1.d(a2));
                                            c67Var5.f = min;
                                            c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                            View b62 = t67Var3.b();
                                            if (b62 instanceof ec2) {
                                                n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                            }
                                            if (!z72) {
                                                t67Var3.s.getSwipeBack().e(t67Var3.J);
                                            }
                                            t67Var3.g(true, true);
                                            break;
                                        } else {
                                            c67Var5.e = n67Var3.u;
                                            c67Var5.f = n67Var3.v;
                                            xob xobVar2 = n67Var3.W;
                                            c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var3.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                            z67Var3.b();
                                            z67Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    t67Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                t67Var3.d0.c(false);
                                break;
                            case 4:
                                t67Var3.d0.c(false);
                                break;
                            case 5:
                                t67Var3.d0.a(true);
                                break;
                            case 6:
                                z67 z67Var4 = t67Var3.d0;
                                if (!z67Var4.b) {
                                    ms1 ms1Var = (ms1) z67Var4;
                                    ms1Var.a(true);
                                    cv1 cv1Var = ms1Var.I;
                                    cv1Var.F5 = null;
                                    cv1Var.D5 = null;
                                    cv1Var.x5.f(null, null, cv1Var.l6, null);
                                    cv1Var.C6();
                                    break;
                                } else {
                                    ms1 ms1Var2 = (ms1) z67Var4;
                                    ms1Var2.a(true);
                                    cv1 cv1Var2 = ms1Var2.I;
                                    cv1Var2.D5 = null;
                                    cv1Var2.cc(cv1Var2.F5);
                                    break;
                                }
                            case 7:
                                t67Var3.d0.c(true);
                                break;
                            case 8:
                                t67Var3.d0.a(true);
                                break;
                            case 9:
                                ms1 ms1Var3 = (ms1) t67Var3.d0;
                                ms1Var3.a(true);
                                cv1 cv1Var3 = ms1Var3.I;
                                cv1Var3.x5.d(null, cv1Var3.l6);
                                cv1Var3.C6();
                                break;
                            case 10:
                                t67Var3.d0.a(true);
                                break;
                            case 11:
                                ms1 ms1Var4 = (ms1) t67Var3.d0;
                                ms1Var4.a(true);
                                cv1 cv1Var4 = ms1Var4.I;
                                cv1Var4.Y5 = null;
                                pr1 pr1Var = cv1Var4.a0;
                                if (pr1Var != null) {
                                    pr1Var.M3 = null;
                                    pr1Var.N3 = false;
                                }
                                c67 c67Var6 = cv1Var4.x5;
                                if (c67Var6 != null) {
                                    i52 = ((e) cv1Var4).currentAccount;
                                    y57 y57Var = cv1Var4.F5;
                                    c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                }
                                cv1Var4.C6();
                                break;
                            case 12:
                                c67 c67Var7 = t67Var3.d0.d;
                                if (c67Var7.o) {
                                    boolean z8 = !c67Var7.q;
                                    c67Var7.q = z8;
                                    t67Var3.H.a(z8, true);
                                    t67Var3.I.a(c67Var7.q, true);
                                    if (t67Var3.r.e.size() > 0 && (message2 = ((y57) t67Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = c67Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (t67Var3.r.f.size() > 0 && (message = ((y57) t67Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = c67Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    t67Var3.i();
                                    t67Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                c67 c67Var8 = t67Var3.d0.d;
                                boolean z11 = c67Var8.r;
                                c67Var8.r = !z11;
                                t67Var3.F.a(z11, true);
                                if (t67Var3.r.e.size() > 0 && (message4 = ((y57) t67Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = c67Var8.r;
                                }
                                if (t67Var3.r.f.size() > 0 && (message3 = ((y57) t67Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = c67Var8.r;
                                }
                                t67Var3.i();
                                t67Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var5, que.o(-1, 48));
                a8 a8Var6 = new a8(1, z67Var.G, context, false, true);
                a8Var6.j(sc6.M0(z4 ? 2131751317 : 2131751316, r11), R.drawable.msg_delete, r11);
                int i7 = pqb.q7;
                int i8 = pqb.p7;
                a8Var6.c(i7, i8);
                a8Var6.h(0.12f, i8);
                final byte b9 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                    public final /* synthetic */ t67 b;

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
                        t67 t67Var3 = this.b;
                        switch (b52) {
                            case 0:
                                t67Var3.d0.d.d = null;
                                t67Var3.e.e(false);
                                t67Var3.g(false, false);
                                t67Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                n67 n67Var2 = t67Var3.e;
                                z67 z67Var2 = t67Var3.d0;
                                if (t67Var3.a(null) != null) {
                                    if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                        xob xobVar = n67Var2.W;
                                        y57 a = t67Var3.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                        c67 c67Var4 = z67Var2.d;
                                        int i62 = n67Var2.u;
                                        c67Var4.e = i62;
                                        int i72 = n67Var2.v;
                                        c67Var4.f = i72;
                                        c67Var4.d = ru1.b(i62, i72, a);
                                        z67Var2.b();
                                        z67Var2.a(true);
                                        break;
                                    } else {
                                        t67Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                n67 n67Var3 = t67Var3.e;
                                z67 z67Var3 = t67Var3.d0;
                                c67 c67Var5 = z67Var3.d;
                                int i82 = z67Var3.x;
                                boolean z72 = z67Var3.b;
                                if (c67Var5.d != null && !z72) {
                                    c67Var5.d = null;
                                    n67Var3.e(false);
                                    t67Var3.g(false, true);
                                    t67Var3.l(true);
                                    break;
                                } else if (n67Var3.v - n67Var3.u <= ce7.s1(i82).l4.V1.f()) {
                                    y57 a2 = t67Var3.a(null);
                                    if (a2 != null) {
                                        if (!n67Var3.w()) {
                                            c67Var5.e = 0;
                                            int min = Math.min(ce7.s1(i82).l4.V1.f(), ru1.d(a2));
                                            c67Var5.f = min;
                                            c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                            View b62 = t67Var3.b();
                                            if (b62 instanceof ec2) {
                                                n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                            }
                                            if (!z72) {
                                                t67Var3.s.getSwipeBack().e(t67Var3.J);
                                            }
                                            t67Var3.g(true, true);
                                            break;
                                        } else {
                                            c67Var5.e = n67Var3.u;
                                            c67Var5.f = n67Var3.v;
                                            xob xobVar2 = n67Var3.W;
                                            c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var3.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                            z67Var3.b();
                                            z67Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    t67Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                t67Var3.d0.c(false);
                                break;
                            case 4:
                                t67Var3.d0.c(false);
                                break;
                            case 5:
                                t67Var3.d0.a(true);
                                break;
                            case 6:
                                z67 z67Var4 = t67Var3.d0;
                                if (!z67Var4.b) {
                                    ms1 ms1Var = (ms1) z67Var4;
                                    ms1Var.a(true);
                                    cv1 cv1Var = ms1Var.I;
                                    cv1Var.F5 = null;
                                    cv1Var.D5 = null;
                                    cv1Var.x5.f(null, null, cv1Var.l6, null);
                                    cv1Var.C6();
                                    break;
                                } else {
                                    ms1 ms1Var2 = (ms1) z67Var4;
                                    ms1Var2.a(true);
                                    cv1 cv1Var2 = ms1Var2.I;
                                    cv1Var2.D5 = null;
                                    cv1Var2.cc(cv1Var2.F5);
                                    break;
                                }
                            case 7:
                                t67Var3.d0.c(true);
                                break;
                            case 8:
                                t67Var3.d0.a(true);
                                break;
                            case 9:
                                ms1 ms1Var3 = (ms1) t67Var3.d0;
                                ms1Var3.a(true);
                                cv1 cv1Var3 = ms1Var3.I;
                                cv1Var3.x5.d(null, cv1Var3.l6);
                                cv1Var3.C6();
                                break;
                            case 10:
                                t67Var3.d0.a(true);
                                break;
                            case 11:
                                ms1 ms1Var4 = (ms1) t67Var3.d0;
                                ms1Var4.a(true);
                                cv1 cv1Var4 = ms1Var4.I;
                                cv1Var4.Y5 = null;
                                pr1 pr1Var = cv1Var4.a0;
                                if (pr1Var != null) {
                                    pr1Var.M3 = null;
                                    pr1Var.N3 = false;
                                }
                                c67 c67Var6 = cv1Var4.x5;
                                if (c67Var6 != null) {
                                    i52 = ((e) cv1Var4).currentAccount;
                                    y57 y57Var = cv1Var4.F5;
                                    c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                }
                                cv1Var4.C6();
                                break;
                            case 12:
                                c67 c67Var7 = t67Var3.d0.d;
                                if (c67Var7.o) {
                                    boolean z8 = !c67Var7.q;
                                    c67Var7.q = z8;
                                    t67Var3.H.a(z8, true);
                                    t67Var3.I.a(c67Var7.q, true);
                                    if (t67Var3.r.e.size() > 0 && (message2 = ((y57) t67Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = c67Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (t67Var3.r.f.size() > 0 && (message = ((y57) t67Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = c67Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    t67Var3.i();
                                    t67Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                c67 c67Var8 = t67Var3.d0.d;
                                boolean z11 = c67Var8.r;
                                c67Var8.r = !z11;
                                t67Var3.F.a(z11, true);
                                if (t67Var3.r.e.size() > 0 && (message4 = ((y57) t67Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = c67Var8.r;
                                }
                                if (t67Var3.r.f.size() > 0 && (message3 = ((y57) t67Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = c67Var8.r;
                                }
                                t67Var3.i();
                                t67Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var6, que.o(-1, 48));
                context2 = context;
                t67Var2 = this;
                viewOutlineProvider = r11;
                i2 = t67Var2.a;
                if (i2 == 1) {
                    t67Var2.r = c67Var.b;
                } else if (i2 == 0) {
                    t67Var2.r = c67Var.a;
                } else if (i2 == 2) {
                    t67Var2.r = c67Var.c;
                }
                m = t67Var2.e.m(context2);
                t67Var2.d = m;
                m.setElevation(gl.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                t67Var2.addView(m, que.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
                t67Var2.e.Q(t67Var2.f);
            }
        }
        c67Var = c67Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || c67Var.b == null) {
            final t67 t67Var3 = this;
            t67Var = t67Var3;
            if (i == 2) {
                t67Var = t67Var3;
                if (c67Var.c != null) {
                    y67 y67Var3 = new y67(context, R.raw.position_below, sc6.M0(2131748673, null), R.raw.position_above, sc6.M0(2131748669, null), z67Var.G);
                    t67Var3.F = y67Var3;
                    y67Var3.a(!c67Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(y67Var3, que.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    t67Var3.G = frameLayout3;
                    int i9 = pqb.I5;
                    hf0 Y2 = pqb.Y(pqb.v0(i9, v67Var), 0, 0);
                    jrb M2 = nrb.M(i9);
                    frameLayout3.setBackground(Y2);
                    nrb.j(frameLayout3, Y2, null, M2, v67Var);
                    y67 y67Var4 = new y67(context, R.raw.media_shrink, sc6.M0(2131748645, null), R.raw.media_enlarge, sc6.M0(2131748644, null), z67Var.G);
                    t67Var3.H = y67Var4;
                    y67Var4.setBackground(null);
                    y67Var4.setVisibility(c67Var.p ? 4 : 0);
                    frameLayout3.addView(y67Var4, que.o(-1, 48));
                    y67 y67Var5 = new y67(context, R.raw.media_shrink, sc6.M0(2131748631, null), R.raw.media_enlarge, sc6.M0(2131748630, null), z67Var.G);
                    t67Var3.I = y67Var5;
                    y67Var5.setBackground(null);
                    y67Var5.setVisibility(!c67Var.p ? 4 : 0);
                    frameLayout3.setAlpha(c67Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(y67Var5, que.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, que.o(-1, 48));
                    frameLayout3.setVisibility((!c67Var.n || c67Var.o) ? 0 : 8);
                    y67Var4.a(c67Var.q, false);
                    y67Var5.a(c67Var.q, false);
                    View j8Var3 = new j8(context, v67Var);
                    nrb.i(j8Var3, nrb.K(0.06f, pqb.E8), v67Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, que.o(-1, 8));
                    a8 a8Var7 = new a8(1, z67Var.G, context, false, false);
                    a8Var7.j(sc6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b10 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(t67Var3) { // from class: h67
                        public final /* synthetic */ t67 b;

                        {
                            this.b = t67Var3;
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
                            t67 t67Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    t67Var32.d0.d.d = null;
                                    t67Var32.e.e(false);
                                    t67Var32.g(false, false);
                                    t67Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n67 n67Var2 = t67Var32.e;
                                    z67 z67Var2 = t67Var32.d0;
                                    if (t67Var32.a(null) != null) {
                                        if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                            xob xobVar = n67Var2.W;
                                            y57 a = t67Var32.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                            c67 c67Var4 = z67Var2.d;
                                            int i62 = n67Var2.u;
                                            c67Var4.e = i62;
                                            int i72 = n67Var2.v;
                                            c67Var4.f = i72;
                                            c67Var4.d = ru1.b(i62, i72, a);
                                            z67Var2.b();
                                            z67Var2.a(true);
                                            break;
                                        } else {
                                            t67Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n67 n67Var3 = t67Var32.e;
                                    z67 z67Var3 = t67Var32.d0;
                                    c67 c67Var5 = z67Var3.d;
                                    int i82 = z67Var3.x;
                                    boolean z72 = z67Var3.b;
                                    if (c67Var5.d != null && !z72) {
                                        c67Var5.d = null;
                                        n67Var3.e(false);
                                        t67Var32.g(false, true);
                                        t67Var32.l(true);
                                        break;
                                    } else if (n67Var3.v - n67Var3.u <= ce7.s1(i82).l4.V1.f()) {
                                        y57 a2 = t67Var32.a(null);
                                        if (a2 != null) {
                                            if (!n67Var3.w()) {
                                                c67Var5.e = 0;
                                                int min = Math.min(ce7.s1(i82).l4.V1.f(), ru1.d(a2));
                                                c67Var5.f = min;
                                                c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                View b62 = t67Var32.b();
                                                if (b62 instanceof ec2) {
                                                    n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                                }
                                                if (!z72) {
                                                    t67Var32.s.getSwipeBack().e(t67Var32.J);
                                                }
                                                t67Var32.g(true, true);
                                                break;
                                            } else {
                                                c67Var5.e = n67Var3.u;
                                                c67Var5.f = n67Var3.v;
                                                xob xobVar2 = n67Var3.W;
                                                c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var32.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                z67Var3.b();
                                                z67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        t67Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    t67Var32.d0.c(false);
                                    break;
                                case 4:
                                    t67Var32.d0.c(false);
                                    break;
                                case 5:
                                    t67Var32.d0.a(true);
                                    break;
                                case 6:
                                    z67 z67Var4 = t67Var32.d0;
                                    if (!z67Var4.b) {
                                        ms1 ms1Var = (ms1) z67Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) z67Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    t67Var32.d0.c(true);
                                    break;
                                case 8:
                                    t67Var32.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) t67Var32.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    t67Var32.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) t67Var32.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    c67 c67Var6 = cv1Var4.x5;
                                    if (c67Var6 != null) {
                                        i52 = ((e) cv1Var4).currentAccount;
                                        y57 y57Var = cv1Var4.F5;
                                        c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    c67 c67Var7 = t67Var32.d0.d;
                                    if (c67Var7.o) {
                                        boolean z8 = !c67Var7.q;
                                        c67Var7.q = z8;
                                        t67Var32.H.a(z8, true);
                                        t67Var32.I.a(c67Var7.q, true);
                                        if (t67Var32.r.e.size() > 0 && (message2 = ((y57) t67Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = c67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (t67Var32.r.f.size() > 0 && (message = ((y57) t67Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = c67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        t67Var32.i();
                                        t67Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    c67 c67Var8 = t67Var32.d0.d;
                                    boolean z11 = c67Var8.r;
                                    c67Var8.r = !z11;
                                    t67Var32.F.a(z11, true);
                                    if (t67Var32.r.e.size() > 0 && (message4 = ((y57) t67Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = c67Var8.r;
                                    }
                                    if (t67Var32.r.f.size() > 0 && (message3 = ((y57) t67Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = c67Var8.r;
                                    }
                                    t67Var32.i();
                                    t67Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, que.o(-1, 48));
                    a8 a8Var8 = new a8(1, z67Var.G, context, false, true);
                    context2 = context;
                    a8Var8.j(sc6.M0(2131751318, null), R.drawable.msg_delete, null);
                    int i10 = pqb.q7;
                    int i11 = pqb.p7;
                    a8Var8.c(i10, i11);
                    final byte b11 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(t67Var3) { // from class: h67
                        public final /* synthetic */ t67 b;

                        {
                            this.b = t67Var3;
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
                            t67 t67Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    t67Var32.d0.d.d = null;
                                    t67Var32.e.e(false);
                                    t67Var32.g(false, false);
                                    t67Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n67 n67Var2 = t67Var32.e;
                                    z67 z67Var2 = t67Var32.d0;
                                    if (t67Var32.a(null) != null) {
                                        if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                            xob xobVar = n67Var2.W;
                                            y57 a = t67Var32.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                            c67 c67Var4 = z67Var2.d;
                                            int i62 = n67Var2.u;
                                            c67Var4.e = i62;
                                            int i72 = n67Var2.v;
                                            c67Var4.f = i72;
                                            c67Var4.d = ru1.b(i62, i72, a);
                                            z67Var2.b();
                                            z67Var2.a(true);
                                            break;
                                        } else {
                                            t67Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n67 n67Var3 = t67Var32.e;
                                    z67 z67Var3 = t67Var32.d0;
                                    c67 c67Var5 = z67Var3.d;
                                    int i82 = z67Var3.x;
                                    boolean z72 = z67Var3.b;
                                    if (c67Var5.d != null && !z72) {
                                        c67Var5.d = null;
                                        n67Var3.e(false);
                                        t67Var32.g(false, true);
                                        t67Var32.l(true);
                                        break;
                                    } else if (n67Var3.v - n67Var3.u <= ce7.s1(i82).l4.V1.f()) {
                                        y57 a2 = t67Var32.a(null);
                                        if (a2 != null) {
                                            if (!n67Var3.w()) {
                                                c67Var5.e = 0;
                                                int min = Math.min(ce7.s1(i82).l4.V1.f(), ru1.d(a2));
                                                c67Var5.f = min;
                                                c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                View b62 = t67Var32.b();
                                                if (b62 instanceof ec2) {
                                                    n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                                }
                                                if (!z72) {
                                                    t67Var32.s.getSwipeBack().e(t67Var32.J);
                                                }
                                                t67Var32.g(true, true);
                                                break;
                                            } else {
                                                c67Var5.e = n67Var3.u;
                                                c67Var5.f = n67Var3.v;
                                                xob xobVar2 = n67Var3.W;
                                                c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var32.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                z67Var3.b();
                                                z67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        t67Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    t67Var32.d0.c(false);
                                    break;
                                case 4:
                                    t67Var32.d0.c(false);
                                    break;
                                case 5:
                                    t67Var32.d0.a(true);
                                    break;
                                case 6:
                                    z67 z67Var4 = t67Var32.d0;
                                    if (!z67Var4.b) {
                                        ms1 ms1Var = (ms1) z67Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) z67Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    t67Var32.d0.c(true);
                                    break;
                                case 8:
                                    t67Var32.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) t67Var32.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    t67Var32.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) t67Var32.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    c67 c67Var6 = cv1Var4.x5;
                                    if (c67Var6 != null) {
                                        i52 = ((e) cv1Var4).currentAccount;
                                        y57 y57Var = cv1Var4.F5;
                                        c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    c67 c67Var7 = t67Var32.d0.d;
                                    if (c67Var7.o) {
                                        boolean z8 = !c67Var7.q;
                                        c67Var7.q = z8;
                                        t67Var32.H.a(z8, true);
                                        t67Var32.I.a(c67Var7.q, true);
                                        if (t67Var32.r.e.size() > 0 && (message2 = ((y57) t67Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = c67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (t67Var32.r.f.size() > 0 && (message = ((y57) t67Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = c67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        t67Var32.i();
                                        t67Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    c67 c67Var8 = t67Var32.d0.d;
                                    boolean z11 = c67Var8.r;
                                    c67Var8.r = !z11;
                                    t67Var32.F.a(z11, true);
                                    if (t67Var32.r.e.size() > 0 && (message4 = ((y57) t67Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = c67Var8.r;
                                    }
                                    if (t67Var32.r.f.size() > 0 && (message3 = ((y57) t67Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = c67Var8.r;
                                    }
                                    t67Var32.i();
                                    t67Var32.V = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.h(0.12f, i11);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, que.o(-1, 48));
                    final byte b12 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(t67Var3) { // from class: h67
                        public final /* synthetic */ t67 b;

                        {
                            this.b = t67Var3;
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
                            t67 t67Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    t67Var32.d0.d.d = null;
                                    t67Var32.e.e(false);
                                    t67Var32.g(false, false);
                                    t67Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n67 n67Var2 = t67Var32.e;
                                    z67 z67Var2 = t67Var32.d0;
                                    if (t67Var32.a(null) != null) {
                                        if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                            xob xobVar = n67Var2.W;
                                            y57 a = t67Var32.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                            c67 c67Var4 = z67Var2.d;
                                            int i62 = n67Var2.u;
                                            c67Var4.e = i62;
                                            int i72 = n67Var2.v;
                                            c67Var4.f = i72;
                                            c67Var4.d = ru1.b(i62, i72, a);
                                            z67Var2.b();
                                            z67Var2.a(true);
                                            break;
                                        } else {
                                            t67Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n67 n67Var3 = t67Var32.e;
                                    z67 z67Var3 = t67Var32.d0;
                                    c67 c67Var5 = z67Var3.d;
                                    int i82 = z67Var3.x;
                                    boolean z72 = z67Var3.b;
                                    if (c67Var5.d != null && !z72) {
                                        c67Var5.d = null;
                                        n67Var3.e(false);
                                        t67Var32.g(false, true);
                                        t67Var32.l(true);
                                        break;
                                    } else if (n67Var3.v - n67Var3.u <= ce7.s1(i82).l4.V1.f()) {
                                        y57 a2 = t67Var32.a(null);
                                        if (a2 != null) {
                                            if (!n67Var3.w()) {
                                                c67Var5.e = 0;
                                                int min = Math.min(ce7.s1(i82).l4.V1.f(), ru1.d(a2));
                                                c67Var5.f = min;
                                                c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                View b62 = t67Var32.b();
                                                if (b62 instanceof ec2) {
                                                    n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                                }
                                                if (!z72) {
                                                    t67Var32.s.getSwipeBack().e(t67Var32.J);
                                                }
                                                t67Var32.g(true, true);
                                                break;
                                            } else {
                                                c67Var5.e = n67Var3.u;
                                                c67Var5.f = n67Var3.v;
                                                xob xobVar2 = n67Var3.W;
                                                c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var32.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                z67Var3.b();
                                                z67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        t67Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    t67Var32.d0.c(false);
                                    break;
                                case 4:
                                    t67Var32.d0.c(false);
                                    break;
                                case 5:
                                    t67Var32.d0.a(true);
                                    break;
                                case 6:
                                    z67 z67Var4 = t67Var32.d0;
                                    if (!z67Var4.b) {
                                        ms1 ms1Var = (ms1) z67Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) z67Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    t67Var32.d0.c(true);
                                    break;
                                case 8:
                                    t67Var32.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) t67Var32.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    t67Var32.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) t67Var32.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    c67 c67Var6 = cv1Var4.x5;
                                    if (c67Var6 != null) {
                                        i52 = ((e) cv1Var4).currentAccount;
                                        y57 y57Var = cv1Var4.F5;
                                        c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    c67 c67Var7 = t67Var32.d0.d;
                                    if (c67Var7.o) {
                                        boolean z8 = !c67Var7.q;
                                        c67Var7.q = z8;
                                        t67Var32.H.a(z8, true);
                                        t67Var32.I.a(c67Var7.q, true);
                                        if (t67Var32.r.e.size() > 0 && (message2 = ((y57) t67Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = c67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (t67Var32.r.f.size() > 0 && (message = ((y57) t67Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = c67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        t67Var32.i();
                                        t67Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    c67 c67Var8 = t67Var32.d0.d;
                                    boolean z11 = c67Var8.r;
                                    c67Var8.r = !z11;
                                    t67Var32.F.a(z11, true);
                                    if (t67Var32.r.e.size() > 0 && (message4 = ((y57) t67Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = c67Var8.r;
                                    }
                                    if (t67Var32.r.f.size() > 0 && (message3 = ((y57) t67Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = c67Var8.r;
                                    }
                                    t67Var32.i();
                                    t67Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b13 = 13;
                    y67Var3.setOnClickListener(new View.OnClickListener(t67Var3) { // from class: h67
                        public final /* synthetic */ t67 b;

                        {
                            this.b = t67Var3;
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
                            t67 t67Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    t67Var32.d0.d.d = null;
                                    t67Var32.e.e(false);
                                    t67Var32.g(false, false);
                                    t67Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    n67 n67Var2 = t67Var32.e;
                                    z67 z67Var2 = t67Var32.d0;
                                    if (t67Var32.a(null) != null) {
                                        if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                            xob xobVar = n67Var2.W;
                                            y57 a = t67Var32.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                            c67 c67Var4 = z67Var2.d;
                                            int i62 = n67Var2.u;
                                            c67Var4.e = i62;
                                            int i72 = n67Var2.v;
                                            c67Var4.f = i72;
                                            c67Var4.d = ru1.b(i62, i72, a);
                                            z67Var2.b();
                                            z67Var2.a(true);
                                            break;
                                        } else {
                                            t67Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    n67 n67Var3 = t67Var32.e;
                                    z67 z67Var3 = t67Var32.d0;
                                    c67 c67Var5 = z67Var3.d;
                                    int i82 = z67Var3.x;
                                    boolean z72 = z67Var3.b;
                                    if (c67Var5.d != null && !z72) {
                                        c67Var5.d = null;
                                        n67Var3.e(false);
                                        t67Var32.g(false, true);
                                        t67Var32.l(true);
                                        break;
                                    } else if (n67Var3.v - n67Var3.u <= ce7.s1(i82).l4.V1.f()) {
                                        y57 a2 = t67Var32.a(null);
                                        if (a2 != null) {
                                            if (!n67Var3.w()) {
                                                c67Var5.e = 0;
                                                int min = Math.min(ce7.s1(i82).l4.V1.f(), ru1.d(a2));
                                                c67Var5.f = min;
                                                c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                                View b62 = t67Var32.b();
                                                if (b62 instanceof ec2) {
                                                    n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                                }
                                                if (!z72) {
                                                    t67Var32.s.getSwipeBack().e(t67Var32.J);
                                                }
                                                t67Var32.g(true, true);
                                                break;
                                            } else {
                                                c67Var5.e = n67Var3.u;
                                                c67Var5.f = n67Var3.v;
                                                xob xobVar2 = n67Var3.W;
                                                c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var32.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                                z67Var3.b();
                                                z67Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        t67Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    t67Var32.d0.c(false);
                                    break;
                                case 4:
                                    t67Var32.d0.c(false);
                                    break;
                                case 5:
                                    t67Var32.d0.a(true);
                                    break;
                                case 6:
                                    z67 z67Var4 = t67Var32.d0;
                                    if (!z67Var4.b) {
                                        ms1 ms1Var = (ms1) z67Var4;
                                        ms1Var.a(true);
                                        cv1 cv1Var = ms1Var.I;
                                        cv1Var.F5 = null;
                                        cv1Var.D5 = null;
                                        cv1Var.x5.f(null, null, cv1Var.l6, null);
                                        cv1Var.C6();
                                        break;
                                    } else {
                                        ms1 ms1Var2 = (ms1) z67Var4;
                                        ms1Var2.a(true);
                                        cv1 cv1Var2 = ms1Var2.I;
                                        cv1Var2.D5 = null;
                                        cv1Var2.cc(cv1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    t67Var32.d0.c(true);
                                    break;
                                case 8:
                                    t67Var32.d0.a(true);
                                    break;
                                case 9:
                                    ms1 ms1Var3 = (ms1) t67Var32.d0;
                                    ms1Var3.a(true);
                                    cv1 cv1Var3 = ms1Var3.I;
                                    cv1Var3.x5.d(null, cv1Var3.l6);
                                    cv1Var3.C6();
                                    break;
                                case 10:
                                    t67Var32.d0.a(true);
                                    break;
                                case 11:
                                    ms1 ms1Var4 = (ms1) t67Var32.d0;
                                    ms1Var4.a(true);
                                    cv1 cv1Var4 = ms1Var4.I;
                                    cv1Var4.Y5 = null;
                                    pr1 pr1Var = cv1Var4.a0;
                                    if (pr1Var != null) {
                                        pr1Var.M3 = null;
                                        pr1Var.N3 = false;
                                    }
                                    c67 c67Var6 = cv1Var4.x5;
                                    if (c67Var6 != null) {
                                        i52 = ((e) cv1Var4).currentAccount;
                                        y57 y57Var = cv1Var4.F5;
                                        c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                                    }
                                    cv1Var4.C6();
                                    break;
                                case 12:
                                    c67 c67Var7 = t67Var32.d0.d;
                                    if (c67Var7.o) {
                                        boolean z8 = !c67Var7.q;
                                        c67Var7.q = z8;
                                        t67Var32.H.a(z8, true);
                                        t67Var32.I.a(c67Var7.q, true);
                                        if (t67Var32.r.e.size() > 0 && (message2 = ((y57) t67Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = c67Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (t67Var32.r.f.size() > 0 && (message = ((y57) t67Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = c67Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        t67Var32.i();
                                        t67Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    c67 c67Var8 = t67Var32.d0.d;
                                    boolean z11 = c67Var8.r;
                                    c67Var8.r = !z11;
                                    t67Var32.F.a(z11, true);
                                    if (t67Var32.r.e.size() > 0 && (message4 = ((y57) t67Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = c67Var8.r;
                                    }
                                    if (t67Var32.r.f.size() > 0 && (message3 = ((y57) t67Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = c67Var8.r;
                                    }
                                    t67Var32.i();
                                    t67Var32.V = true;
                                    break;
                            }
                        }
                    });
                    t67Var2 = t67Var3;
                    i2 = t67Var2.a;
                    if (i2 == 1) {
                    }
                    m = t67Var2.e.m(context2);
                    t67Var2.d = m;
                    m.setElevation(gl.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    t67Var2.addView(m, que.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
                    t67Var2.e.Q(t67Var2.f);
                }
            }
        } else {
            if (!pdc.h(z67Var.x).p()) {
                for (int i12 = 0; i12 < c67Var.b.e.size(); i12++) {
                    if (((y57) c67Var.b.e.get(i12)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            y67 y67Var6 = new y67(context, R.raw.name_hide, sc6.M0(c67Var.j ? 2131745052 : 2131745051, null), R.raw.name_show, sc6.M0(c67Var.j ? 2131749055 : 2131749054, null), z67Var.G);
            this.s.a(y67Var6, que.o(-1, 48));
            if (c67Var.g) {
                y67Var = y67Var6;
                y67 y67Var7 = new y67(context, R.raw.caption_hide, sc6.M0(2131745064, null), R.raw.caption_show, sc6.M0(2131749067, null), z67Var.G);
                y67Var7.a(c67Var.l, false);
                this.s.a(y67Var7, que.o(-1, 48));
                y67Var2 = y67Var7;
            } else {
                y67Var = y67Var6;
                y67Var2 = null;
            }
            a8 a8Var9 = new a8(0, z67Var.G, context, true, false);
            final byte b14 = 7;
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                public final /* synthetic */ t67 b;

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
                    t67 t67Var32 = this.b;
                    switch (b52) {
                        case 0:
                            t67Var32.d0.d.d = null;
                            t67Var32.e.e(false);
                            t67Var32.g(false, false);
                            t67Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            n67 n67Var2 = t67Var32.e;
                            z67 z67Var2 = t67Var32.d0;
                            if (t67Var32.a(null) != null) {
                                if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                    xob xobVar = n67Var2.W;
                                    y57 a = t67Var32.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                    c67 c67Var4 = z67Var2.d;
                                    int i62 = n67Var2.u;
                                    c67Var4.e = i62;
                                    int i72 = n67Var2.v;
                                    c67Var4.f = i72;
                                    c67Var4.d = ru1.b(i62, i72, a);
                                    z67Var2.b();
                                    z67Var2.a(true);
                                    break;
                                } else {
                                    t67Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            n67 n67Var3 = t67Var32.e;
                            z67 z67Var3 = t67Var32.d0;
                            c67 c67Var5 = z67Var3.d;
                            int i82 = z67Var3.x;
                            boolean z72 = z67Var3.b;
                            if (c67Var5.d != null && !z72) {
                                c67Var5.d = null;
                                n67Var3.e(false);
                                t67Var32.g(false, true);
                                t67Var32.l(true);
                                break;
                            } else if (n67Var3.v - n67Var3.u <= ce7.s1(i82).l4.V1.f()) {
                                y57 a2 = t67Var32.a(null);
                                if (a2 != null) {
                                    if (!n67Var3.w()) {
                                        c67Var5.e = 0;
                                        int min = Math.min(ce7.s1(i82).l4.V1.f(), ru1.d(a2));
                                        c67Var5.f = min;
                                        c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                        View b62 = t67Var32.b();
                                        if (b62 instanceof ec2) {
                                            n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                        }
                                        if (!z72) {
                                            t67Var32.s.getSwipeBack().e(t67Var32.J);
                                        }
                                        t67Var32.g(true, true);
                                        break;
                                    } else {
                                        c67Var5.e = n67Var3.u;
                                        c67Var5.f = n67Var3.v;
                                        xob xobVar2 = n67Var3.W;
                                        c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var32.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                        z67Var3.b();
                                        z67Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                t67Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            t67Var32.d0.c(false);
                            break;
                        case 4:
                            t67Var32.d0.c(false);
                            break;
                        case 5:
                            t67Var32.d0.a(true);
                            break;
                        case 6:
                            z67 z67Var4 = t67Var32.d0;
                            if (!z67Var4.b) {
                                ms1 ms1Var = (ms1) z67Var4;
                                ms1Var.a(true);
                                cv1 cv1Var = ms1Var.I;
                                cv1Var.F5 = null;
                                cv1Var.D5 = null;
                                cv1Var.x5.f(null, null, cv1Var.l6, null);
                                cv1Var.C6();
                                break;
                            } else {
                                ms1 ms1Var2 = (ms1) z67Var4;
                                ms1Var2.a(true);
                                cv1 cv1Var2 = ms1Var2.I;
                                cv1Var2.D5 = null;
                                cv1Var2.cc(cv1Var2.F5);
                                break;
                            }
                        case 7:
                            t67Var32.d0.c(true);
                            break;
                        case 8:
                            t67Var32.d0.a(true);
                            break;
                        case 9:
                            ms1 ms1Var3 = (ms1) t67Var32.d0;
                            ms1Var3.a(true);
                            cv1 cv1Var3 = ms1Var3.I;
                            cv1Var3.x5.d(null, cv1Var3.l6);
                            cv1Var3.C6();
                            break;
                        case 10:
                            t67Var32.d0.a(true);
                            break;
                        case 11:
                            ms1 ms1Var4 = (ms1) t67Var32.d0;
                            ms1Var4.a(true);
                            cv1 cv1Var4 = ms1Var4.I;
                            cv1Var4.Y5 = null;
                            pr1 pr1Var = cv1Var4.a0;
                            if (pr1Var != null) {
                                pr1Var.M3 = null;
                                pr1Var.N3 = false;
                            }
                            c67 c67Var6 = cv1Var4.x5;
                            if (c67Var6 != null) {
                                i52 = ((e) cv1Var4).currentAccount;
                                y57 y57Var = cv1Var4.F5;
                                c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                            }
                            cv1Var4.C6();
                            break;
                        case 12:
                            c67 c67Var7 = t67Var32.d0.d;
                            if (c67Var7.o) {
                                boolean z8 = !c67Var7.q;
                                c67Var7.q = z8;
                                t67Var32.H.a(z8, true);
                                t67Var32.I.a(c67Var7.q, true);
                                if (t67Var32.r.e.size() > 0 && (message2 = ((y57) t67Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = c67Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (t67Var32.r.f.size() > 0 && (message = ((y57) t67Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = c67Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                t67Var32.i();
                                t67Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            c67 c67Var8 = t67Var32.d0.d;
                            boolean z11 = c67Var8.r;
                            c67Var8.r = !z11;
                            t67Var32.F.a(z11, true);
                            if (t67Var32.r.e.size() > 0 && (message4 = ((y57) t67Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = c67Var8.r;
                            }
                            if (t67Var32.r.f.size() > 0 && (message3 = ((y57) t67Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = c67Var8.r;
                            }
                            t67Var32.i();
                            t67Var32.V = true;
                            break;
                    }
                }
            });
            a8Var9.j(sc6.M0(2131752505, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, que.o(-1, 48));
            j8 j8Var4 = new j8(context, v67Var);
            nrb.i(j8Var4, nrb.K(0.06f, pqb.E8), v67Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b15 = 8;
            this.s.a(j8Var4, que.o(-1, 8));
            a8 a8Var10 = new a8(1, z67Var.G, context, false, false);
            a8Var10.j(sc6.M0(2131754203, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                public final /* synthetic */ t67 b;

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
                    t67 t67Var32 = this.b;
                    switch (b52) {
                        case 0:
                            t67Var32.d0.d.d = null;
                            t67Var32.e.e(false);
                            t67Var32.g(false, false);
                            t67Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            n67 n67Var2 = t67Var32.e;
                            z67 z67Var2 = t67Var32.d0;
                            if (t67Var32.a(null) != null) {
                                if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                    xob xobVar = n67Var2.W;
                                    y57 a = t67Var32.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                    c67 c67Var4 = z67Var2.d;
                                    int i62 = n67Var2.u;
                                    c67Var4.e = i62;
                                    int i72 = n67Var2.v;
                                    c67Var4.f = i72;
                                    c67Var4.d = ru1.b(i62, i72, a);
                                    z67Var2.b();
                                    z67Var2.a(true);
                                    break;
                                } else {
                                    t67Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            n67 n67Var3 = t67Var32.e;
                            z67 z67Var3 = t67Var32.d0;
                            c67 c67Var5 = z67Var3.d;
                            int i82 = z67Var3.x;
                            boolean z72 = z67Var3.b;
                            if (c67Var5.d != null && !z72) {
                                c67Var5.d = null;
                                n67Var3.e(false);
                                t67Var32.g(false, true);
                                t67Var32.l(true);
                                break;
                            } else if (n67Var3.v - n67Var3.u <= ce7.s1(i82).l4.V1.f()) {
                                y57 a2 = t67Var32.a(null);
                                if (a2 != null) {
                                    if (!n67Var3.w()) {
                                        c67Var5.e = 0;
                                        int min = Math.min(ce7.s1(i82).l4.V1.f(), ru1.d(a2));
                                        c67Var5.f = min;
                                        c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                        View b62 = t67Var32.b();
                                        if (b62 instanceof ec2) {
                                            n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                        }
                                        if (!z72) {
                                            t67Var32.s.getSwipeBack().e(t67Var32.J);
                                        }
                                        t67Var32.g(true, true);
                                        break;
                                    } else {
                                        c67Var5.e = n67Var3.u;
                                        c67Var5.f = n67Var3.v;
                                        xob xobVar2 = n67Var3.W;
                                        c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var32.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                        z67Var3.b();
                                        z67Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                t67Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            t67Var32.d0.c(false);
                            break;
                        case 4:
                            t67Var32.d0.c(false);
                            break;
                        case 5:
                            t67Var32.d0.a(true);
                            break;
                        case 6:
                            z67 z67Var4 = t67Var32.d0;
                            if (!z67Var4.b) {
                                ms1 ms1Var = (ms1) z67Var4;
                                ms1Var.a(true);
                                cv1 cv1Var = ms1Var.I;
                                cv1Var.F5 = null;
                                cv1Var.D5 = null;
                                cv1Var.x5.f(null, null, cv1Var.l6, null);
                                cv1Var.C6();
                                break;
                            } else {
                                ms1 ms1Var2 = (ms1) z67Var4;
                                ms1Var2.a(true);
                                cv1 cv1Var2 = ms1Var2.I;
                                cv1Var2.D5 = null;
                                cv1Var2.cc(cv1Var2.F5);
                                break;
                            }
                        case 7:
                            t67Var32.d0.c(true);
                            break;
                        case 8:
                            t67Var32.d0.a(true);
                            break;
                        case 9:
                            ms1 ms1Var3 = (ms1) t67Var32.d0;
                            ms1Var3.a(true);
                            cv1 cv1Var3 = ms1Var3.I;
                            cv1Var3.x5.d(null, cv1Var3.l6);
                            cv1Var3.C6();
                            break;
                        case 10:
                            t67Var32.d0.a(true);
                            break;
                        case 11:
                            ms1 ms1Var4 = (ms1) t67Var32.d0;
                            ms1Var4.a(true);
                            cv1 cv1Var4 = ms1Var4.I;
                            cv1Var4.Y5 = null;
                            pr1 pr1Var = cv1Var4.a0;
                            if (pr1Var != null) {
                                pr1Var.M3 = null;
                                pr1Var.N3 = false;
                            }
                            c67 c67Var6 = cv1Var4.x5;
                            if (c67Var6 != null) {
                                i52 = ((e) cv1Var4).currentAccount;
                                y57 y57Var = cv1Var4.F5;
                                c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                            }
                            cv1Var4.C6();
                            break;
                        case 12:
                            c67 c67Var7 = t67Var32.d0.d;
                            if (c67Var7.o) {
                                boolean z8 = !c67Var7.q;
                                c67Var7.q = z8;
                                t67Var32.H.a(z8, true);
                                t67Var32.I.a(c67Var7.q, true);
                                if (t67Var32.r.e.size() > 0 && (message2 = ((y57) t67Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = c67Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (t67Var32.r.f.size() > 0 && (message = ((y57) t67Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = c67Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                t67Var32.i();
                                t67Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            c67 c67Var8 = t67Var32.d0.d;
                            boolean z11 = c67Var8.r;
                            c67Var8.r = !z11;
                            t67Var32.F.a(z11, true);
                            if (t67Var32.r.e.size() > 0 && (message4 = ((y57) t67Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = c67Var8.r;
                            }
                            if (t67Var32.r.f.size() > 0 && (message3 = ((y57) t67Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = c67Var8.r;
                            }
                            t67Var32.i();
                            t67Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, que.o(-1, 48));
            a8 a8Var11 = new a8(1, z67Var.G, context, false, true);
            a8Var11.j(sc6.M0(2131751319, null), R.drawable.msg_delete, null);
            int i13 = pqb.q7;
            int i14 = pqb.p7;
            a8Var11.c(i13, i14);
            final byte b16 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: h67
                public final /* synthetic */ t67 b;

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
                    t67 t67Var32 = this.b;
                    switch (b52) {
                        case 0:
                            t67Var32.d0.d.d = null;
                            t67Var32.e.e(false);
                            t67Var32.g(false, false);
                            t67Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            n67 n67Var2 = t67Var32.e;
                            z67 z67Var2 = t67Var32.d0;
                            if (t67Var32.a(null) != null) {
                                if (n67Var2.v - n67Var2.u <= ce7.s1(z67Var2.x).l4.V1.f()) {
                                    xob xobVar = n67Var2.W;
                                    y57 a = t67Var32.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                                    c67 c67Var4 = z67Var2.d;
                                    int i62 = n67Var2.u;
                                    c67Var4.e = i62;
                                    int i72 = n67Var2.v;
                                    c67Var4.f = i72;
                                    c67Var4.d = ru1.b(i62, i72, a);
                                    z67Var2.b();
                                    z67Var2.a(true);
                                    break;
                                } else {
                                    t67Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            n67 n67Var3 = t67Var32.e;
                            z67 z67Var3 = t67Var32.d0;
                            c67 c67Var5 = z67Var3.d;
                            int i82 = z67Var3.x;
                            boolean z72 = z67Var3.b;
                            if (c67Var5.d != null && !z72) {
                                c67Var5.d = null;
                                n67Var3.e(false);
                                t67Var32.g(false, true);
                                t67Var32.l(true);
                                break;
                            } else if (n67Var3.v - n67Var3.u <= ce7.s1(i82).l4.V1.f()) {
                                y57 a2 = t67Var32.a(null);
                                if (a2 != null) {
                                    if (!n67Var3.w()) {
                                        c67Var5.e = 0;
                                        int min = Math.min(ce7.s1(i82).l4.V1.f(), ru1.d(a2));
                                        c67Var5.f = min;
                                        c67Var5.d = ru1.b(c67Var5.e, min, a2);
                                        View b62 = t67Var32.b();
                                        if (b62 instanceof ec2) {
                                            n67Var3.Z((ec2) b62, c67Var5.e, c67Var5.f);
                                        }
                                        if (!z72) {
                                            t67Var32.s.getSwipeBack().e(t67Var32.J);
                                        }
                                        t67Var32.g(true, true);
                                        break;
                                    } else {
                                        c67Var5.e = n67Var3.u;
                                        c67Var5.f = n67Var3.v;
                                        xob xobVar2 = n67Var3.W;
                                        c67Var5.d = ru1.b(c67Var5.e, c67Var5.f, t67Var32.a(xobVar2 != null ? ((ec2) xobVar2).getMessageObject() : null));
                                        z67Var3.b();
                                        z67Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                t67Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            t67Var32.d0.c(false);
                            break;
                        case 4:
                            t67Var32.d0.c(false);
                            break;
                        case 5:
                            t67Var32.d0.a(true);
                            break;
                        case 6:
                            z67 z67Var4 = t67Var32.d0;
                            if (!z67Var4.b) {
                                ms1 ms1Var = (ms1) z67Var4;
                                ms1Var.a(true);
                                cv1 cv1Var = ms1Var.I;
                                cv1Var.F5 = null;
                                cv1Var.D5 = null;
                                cv1Var.x5.f(null, null, cv1Var.l6, null);
                                cv1Var.C6();
                                break;
                            } else {
                                ms1 ms1Var2 = (ms1) z67Var4;
                                ms1Var2.a(true);
                                cv1 cv1Var2 = ms1Var2.I;
                                cv1Var2.D5 = null;
                                cv1Var2.cc(cv1Var2.F5);
                                break;
                            }
                        case 7:
                            t67Var32.d0.c(true);
                            break;
                        case 8:
                            t67Var32.d0.a(true);
                            break;
                        case 9:
                            ms1 ms1Var3 = (ms1) t67Var32.d0;
                            ms1Var3.a(true);
                            cv1 cv1Var3 = ms1Var3.I;
                            cv1Var3.x5.d(null, cv1Var3.l6);
                            cv1Var3.C6();
                            break;
                        case 10:
                            t67Var32.d0.a(true);
                            break;
                        case 11:
                            ms1 ms1Var4 = (ms1) t67Var32.d0;
                            ms1Var4.a(true);
                            cv1 cv1Var4 = ms1Var4.I;
                            cv1Var4.Y5 = null;
                            pr1 pr1Var = cv1Var4.a0;
                            if (pr1Var != null) {
                                pr1Var.M3 = null;
                                pr1Var.N3 = false;
                            }
                            c67 c67Var6 = cv1Var4.x5;
                            if (c67Var6 != null) {
                                i52 = ((e) cv1Var4).currentAccount;
                                y57 y57Var = cv1Var4.F5;
                                c67Var6.e(i52, null, null, y57Var == cv1Var4.m4 ? null : y57Var, cv1Var4.D5, cv1Var4.H5);
                            }
                            cv1Var4.C6();
                            break;
                        case 12:
                            c67 c67Var7 = t67Var32.d0.d;
                            if (c67Var7.o) {
                                boolean z8 = !c67Var7.q;
                                c67Var7.q = z8;
                                t67Var32.H.a(z8, true);
                                t67Var32.I.a(c67Var7.q, true);
                                if (t67Var32.r.e.size() > 0 && (message2 = ((y57) t67Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = c67Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (t67Var32.r.f.size() > 0 && (message = ((y57) t67Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = c67Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                t67Var32.i();
                                t67Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            c67 c67Var8 = t67Var32.d0.d;
                            boolean z11 = c67Var8.r;
                            c67Var8.r = !z11;
                            t67Var32.F.a(z11, true);
                            if (t67Var32.r.e.size() > 0 && (message4 = ((y57) t67Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = c67Var8.r;
                            }
                            if (t67Var32.r.f.size() > 0 && (message3 = ((y57) t67Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = c67Var8.r;
                            }
                            t67Var32.i();
                            t67Var32.V = true;
                            break;
                    }
                }
            });
            a8Var11.h(0.12f, i14);
            this.s.a(a8Var11, que.o(-1, 48));
            y67 y67Var8 = y67Var;
            y67Var8.a(c67Var.k, false);
            y67 y67Var9 = y67Var2;
            t67 t67Var4 = this;
            y67Var8.setOnClickListener(new l67(this, z, context, y67Var9, y67Var8, (byte) 0));
            t67Var = t67Var4;
            if (y67Var9 != null) {
                y67Var9.setOnClickListener(new ix4(t67Var4, y67Var9, y67Var8, (byte) 8));
                t67Var = t67Var4;
            }
        }
        context2 = context;
        t67Var2 = t67Var;
        i2 = t67Var2.a;
        if (i2 == 1) {
        }
        m = t67Var2.e.m(context2);
        t67Var2.d = m;
        m.setElevation(gl.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        t67Var2.addView(m, que.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / gl.p, 0.0f, 0.0f));
        t67Var2.e.Q(t67Var2.f);
    }

    public final y57 a(y57 y57Var) {
        t57 t57Var;
        c67 c67Var = this.d0.d;
        a67 a67Var = c67Var.a;
        if (a67Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = a67Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (t57Var = (t57) c67Var.a.d.valueAt(0)) == null) {
            return (y57) c67Var.a.e.get(0);
        }
        if (t57Var.i) {
            if (y57Var != null) {
                return y57Var;
            }
            ru1 ru1Var = c67Var.d;
            if (ru1Var != null) {
                return ru1Var.a;
            }
        }
        return t57Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        y57 a = a(null);
        if (a != null) {
            while (true) {
                fu fuVar = this.f;
                if (i >= fuVar.getChildCount()) {
                    break;
                }
                childAt = fuVar.getChildAt(i);
                ol5 ol5Var = (ol5) childAt;
                i = (ol5Var.getMessageObject() == null || !(ol5Var.getMessageObject() == a || ol5Var.getMessageObject().e1() == a.e1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final t57 c(y57 y57Var) {
        if (y57Var.c1() == 0) {
            return null;
        }
        t57 t57Var = (t57) this.r.d.get(y57Var.c1());
        if (t57Var == null || (t57Var.d.size() > 1 && t57Var.d(y57Var) != null)) {
            return t57Var;
        }
        return null;
    }

    public final boolean d(ec2 ec2Var) {
        y57 a;
        if (ec2Var == null || ec2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return ec2Var.getMessageObject() == a || ec2Var.getMessageObject().e1() == a.e1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        y81 y81Var = this.b;
        g67 g67Var = this.c;
        if (z) {
            g67Var.setTranslationY(0.0f);
            y81Var.invalidateOutline();
            y81Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            g67Var.setTranslationY(i);
            y81Var.invalidateOutline();
            y81Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + y81Var.getMeasuredHeight()) - gl.M(2.0f));
        }
        float x = y81Var.getX();
        bpb bpbVar = this.d;
        bpbVar.setTranslationX(x);
        bpbVar.setTranslationY(y81Var.getY());
    }

    public final void f() {
        z67 z67Var = this.d0;
        new e31(z67Var, z67Var.G).I(R.raw.error, sc6.M0(2131746156, null), sc6.M0(2131746155, null)).j();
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
        m67 m67Var = this.x;
        m67 m67Var2 = this.w;
        if (!z2) {
            if (m67Var2 != null) {
                m67Var2.setAlpha(!z ? 1.0f : 0.0f);
                m67Var2.setVisibility(!z ? 0 : 4);
            }
            if (m67Var != null) {
                m67Var.setAlpha(z ? 1.0f : 0.0f);
                m67Var.setVisibility(z ? 0 : 4);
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
        if (m67Var2 != null) {
            m67Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(m67Var2, (Property<m67, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (m67Var != null) {
            m67Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(m67Var, (Property<m67, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.setInterpolator(t43.h);
        this.Q.addListener(new dg4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(ec2 ec2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            c67 c67Var = this.d0.d;
            if (!c67Var.n && (uRLSpan = c67Var.w) != null && (webPage = c67Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                ec2Var.t3(uRLSpan);
                return;
            }
        }
        ec2Var.t3(null);
    }

    public final void i() {
        int i;
        z67 z67Var = this.d0;
        c67 c67Var = z67Var.d;
        p67 p67Var = this.h;
        if (p67Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            y57 y57Var = (y57) this.r.f.get(i2);
            y57Var.M1 = true;
            y57Var.h2 = z67Var.a;
            boolean z = c67Var.k;
            TLRPC.Message message = y57Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                y57Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                y57Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = c67Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = y57Var.k.media;
                        messageMedia2.webpage = c67Var.v;
                        boolean z2 = c67Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        y57Var.y = null;
                        y57Var.o0();
                        y57Var.p0 = null;
                        y57Var.q0 = null;
                        y57Var.n0 = null;
                        y57Var.o0 = null;
                        y57Var.r0(true);
                        y57Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (c67Var.l) {
                y57Var.z = null;
            } else {
                y57Var.k0();
            }
            if (y57Var.S3()) {
                b67 b67Var = (b67) y57Var.k.media;
                b67Var.results.total_voters = c67Var.l ? 0 : b67Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !c67Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            p67Var.U((t57) this.r.d.valueAt(i4));
        }
        this.n.l(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        z67 z67Var = this.d0;
        boolean z = z67Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        fu fuVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(gl.M(8.0f) + fuVar.getMeasuredWidth());
        } else {
            int measuredHeight = fuVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < fuVar.getChildCount(); i3++) {
                View childAt = fuVar.getChildAt(i3);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            a67 a67Var = this.r;
            if (a67Var == null || i2 == 0 || i2 > a67Var.f.size()) {
                this.S = 0;
            } else {
                int d = b00.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((fuVar.getMeasuredHeight() - this.S) + d) - ((int) ((((gl.q.y - (Build.VERSION.SDK_INT >= 35 ? gl.n : 0)) * 0.8f) - this.a0) - gl.M(8.0f))), this.S);
            }
            float z2 = dp1.z(getMeasuredHeight() - gl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - gl.M(8.0f)), 2.0f, gl.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > gl.M(8.0f)) {
                this.T = gl.M(8.0f);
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
        ValueAnimator valueAnimator = z67Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        z67Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: i67
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                t67 t67Var = t67.this;
                int i5 = (int) ((t67Var.S * floatValue) + (i * f3));
                t67Var.U = i5;
                t67Var.e((t67Var.T * floatValue) + (f * f3), i5);
            }
        });
        z67Var.h.setDuration(250L);
        z67Var.h.setInterpolator(ib2.V);
        z67Var.h.addListener(new yd5((Object) this, (byte) 16));
        gl.e3(z67Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        y57 y57Var;
        z67 z67Var = this.d0;
        c67 c67Var = z67Var.d;
        if (this.a == 0) {
            n67 n67Var = this.e;
            if (n67Var.v - n67Var.u <= ce7.s1(z67Var.x).l4.V1.f()) {
                xob xobVar = n67Var.W;
                y57 a = a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                if (c67Var.d != null && n67Var.w()) {
                    c67Var.e = n67Var.u;
                    c67Var.f = n67Var.v;
                    if (a != null) {
                        ru1 ru1Var = c67Var.d;
                        if (ru1Var.m || (y57Var = ru1Var.a) == null || y57Var.e1() != a.e1()) {
                            c67Var.d = ru1.b(c67Var.e, c67Var.f, a);
                            z67Var.b();
                        }
                    }
                }
                n67Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        z67 z67Var = this.d0;
        TLRPC.User user = z67Var.n;
        c67 c67Var = z67Var.d;
        TLRPC.Chat chat = z67Var.r;
        g67 g67Var = this.c;
        int i = this.a;
        if (i == 1) {
            a67 a67Var = c67Var.b;
            g67Var.b(sc6.G(a67Var == null ? 0 : a67Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            g67Var.a(!c67Var.h ? c67Var.m ? user != null ? sc6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, uv2.m(0, user.first_name, user.last_name)) : (!fd2.T(chat) || chat.megagroup) ? sc6.M0(2131750529, null) : sc6.M0(2131750530, null) : user != null ? sc6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, uv2.m(0, user.first_name, user.last_name)) : (!fd2.T(chat) || chat.megagroup) ? sc6.M0(2131750532, null) : sc6.M0(2131750533, null) : !c67Var.k ? user != null ? sc6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, uv2.m(0, user.first_name, user.last_name)) : (!fd2.T(chat) || chat.megagroup) ? sc6.M0(2131750529, null) : sc6.M0(2131750530, null) : user != null ? sc6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, uv2.m(0, user.first_name, user.last_name)) : (!fd2.T(chat) || chat.megagroup) ? sc6.M0(2131750532, null) : sc6.M0(2131750533, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    g67Var.b(sc6.M0(2131748294, null), z);
                    g67Var.a(sc6.M0(2131748295, null), z);
                    return;
                }
                return;
            }
            if (c67Var.d == null || !c67Var.a.j) {
                g67Var.b(sc6.M0(2131748291, null), z);
                g67Var.a(c67Var.a.j ? sc6.M0(2131748292, null) : "", z);
            } else {
                g67Var.b(sc6.M0(2131746601, null), z);
                g67Var.a(sc6.M0(2131746600, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            gl.e0(this.f, new ik3(this, (byte) 28));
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
        z67 z67Var = this.d0;
        z67Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = z67Var.w;
        y81 y81Var = this.b;
        if (z2) {
            y81Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).topMargin = gl.M(8.0f);
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).bottomMargin = gl.M(8.0f);
            y81Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(gl.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) y81Var.getLayoutParams()).bottomMargin = 0;
            y81Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - gl.M(6.0f)) - this.a0;
            if (y81Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                y81Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            y81Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - y81Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                y57 y57Var = (y57) this.r.f.get(i4);
                y57Var.d2 = z67Var.w ? y81Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - gl.M(16.0f);
                y57Var.S1 = false;
                y57Var.M1 = true;
                jr jrVar = this.n;
                if (jrVar != null) {
                    jrVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
