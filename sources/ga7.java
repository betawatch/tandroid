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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ga7 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final c8 E;
    public final la7 F;
    public final FrameLayout G;
    public final la7 H;
    public final la7 I;
    public final int J;
    public final f27 K;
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
    public final ca1 b;
    public int b0;
    public final t97 c;
    public boolean c0;
    public final eub d;
    public final /* synthetic */ ma7 d0;
    public final aa7 e;
    public final xu f;
    public final ca7 h;
    public final bs n;
    public m97 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final z97 w;
    public final z97 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, mwb] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ga7(ma7 ma7Var, Context context, int i) {
        super(r5);
        o97 o97Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        ga7 ga7Var;
        boolean z;
        la7 la7Var;
        la7 la7Var2;
        ga7 ga7Var2;
        int i2;
        eub m;
        boolean z2;
        ?? r11;
        int i3;
        o97 o97Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = ma7Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new f27((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new c7(this, (byte) 11));
        byte b3 = 6;
        ca1 ca1Var = new ca1(b3, context3, this);
        this.b = ca1Var;
        ia7 ia7Var = ma7Var.G;
        boolean z4 = ma7Var.b;
        o97 o97Var3 = ma7Var.d;
        Drawable m2 = ((ew1) ia7Var).m();
        if (((ew1) ia7Var).f == null) {
            int i4 = svb.a;
        }
        ca1Var.P(m2);
        ca1Var.setOccupyStatusBar(false);
        ca1Var.setOutlineProvider(new fm0(this, b3));
        ca1Var.setClipToOutline(true);
        ca1Var.setElevation(ul.M(4.0f));
        t97 t97Var = new t97(context3, ia7Var);
        this.c = t97Var;
        qwb.h(svb.s8, ia7Var, t97Var);
        aa7 aa7Var = new aa7(this);
        this.e = aa7Var;
        aa7Var.D = new at1(this, b);
        byte b4 = 26;
        xu xuVar = new xu(this, context3, ia7Var, b4);
        this.f = xuVar;
        ca7 ca7Var = new ca7(this, xuVar, ia7Var);
        this.h = ca7Var;
        xuVar.setItemAnimator(ca7Var);
        xuVar.setOnScrollListener(new lq2(this, b4));
        xuVar.setOnItemClickListener(new da7(this));
        bs bsVar = new bs(this, (byte) 5);
        this.n = bsVar;
        xuVar.setAdapter(bsVar);
        xuVar.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
        r87 r87Var = new r87(this, b);
        byte b5 = 9;
        r87Var.O = new gs1(this, b5);
        xuVar.setClipToPadding(false);
        xuVar.setLayoutManager(r87Var);
        xuVar.i(new hs1(b5));
        ca1Var.addView(xuVar);
        addView(ca1Var, n0f.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        ca1Var.addView(t97Var, n0f.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, ia7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new x97(this, (byte) 1));
        lm0 c = ma7Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(c2e.k(ia7Var));
        c.r(ul.M(8.0f));
        c.T.e = true;
        c.s(ul.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n0f.c(-2.0f, -2));
        if (i == 0) {
            m97 m97Var = o97Var3.a;
            boolean z5 = o97Var3.s;
            if (m97Var != null) {
                boolean z6 = m97Var.j;
                float f = 48.0f;
                if (!z6 || o97Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    o97Var = o97Var3;
                } else {
                    LinearLayout j = to9.j(context3, 1);
                    if (z4) {
                        i3 = 2131746105;
                        o97Var2 = o97Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        o97Var2 = o97Var3;
                        obj = null;
                        c8 c8Var = new c8(0, ma7Var.G, context3, true, false);
                        c8Var.k(fg6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                            public final /* synthetic */ ga7 b;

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
                                ga7 ga7Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        ga7Var3.d0.d.d = null;
                                        ga7Var3.e.e(false);
                                        ga7Var3.g(false, false);
                                        ga7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        aa7 aa7Var2 = ga7Var3.e;
                                        ma7 ma7Var2 = ga7Var3.d0;
                                        if (ga7Var3.a(null) != null) {
                                            if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                                aub aubVar = aa7Var2.W;
                                                k97 a = ga7Var3.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                                o97 o97Var4 = ma7Var2.d;
                                                int i6 = aa7Var2.u;
                                                o97Var4.e = i6;
                                                int i7 = aa7Var2.v;
                                                o97Var4.f = i7;
                                                o97Var4.d = vv1.b(i6, i7, a);
                                                ma7Var2.b();
                                                ma7Var2.a(true);
                                                break;
                                            } else {
                                                ga7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        aa7 aa7Var3 = ga7Var3.e;
                                        ma7 ma7Var3 = ga7Var3.d0;
                                        o97 o97Var5 = ma7Var3.d;
                                        int i8 = ma7Var3.x;
                                        boolean z7 = ma7Var3.b;
                                        if (o97Var5.d != null && !z7) {
                                            o97Var5.d = null;
                                            aa7Var3.e(false);
                                            ga7Var3.g(false, true);
                                            ga7Var3.l(true);
                                            break;
                                        } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i8).n4.Y1.f()) {
                                            k97 a2 = ga7Var3.a(null);
                                            if (a2 != null) {
                                                if (!aa7Var3.w()) {
                                                    o97Var5.e = 0;
                                                    int min = Math.min(qh7.s1(i8).n4.Y1.f(), vv1.d(a2));
                                                    o97Var5.f = min;
                                                    o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                    View b7 = ga7Var3.b();
                                                    if (b7 instanceof qd2) {
                                                        aa7Var3.Z((qd2) b7, o97Var5.e, o97Var5.f);
                                                    }
                                                    if (!z7) {
                                                        ga7Var3.s.getSwipeBack().e(ga7Var3.J);
                                                    }
                                                    ga7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    o97Var5.e = aa7Var3.u;
                                                    o97Var5.f = aa7Var3.v;
                                                    aub aubVar2 = aa7Var3.W;
                                                    o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var3.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                    ma7Var3.b();
                                                    ma7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ga7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ga7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        ga7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        ga7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        ma7 ma7Var4 = ga7Var3.d0;
                                        if (!ma7Var4.b) {
                                            qt1 qt1Var = (qt1) ma7Var4;
                                            qt1Var.a(true);
                                            gw1 gw1Var = qt1Var.I;
                                            gw1Var.F5 = null;
                                            gw1Var.D5 = null;
                                            gw1Var.x5.f(null, null, gw1Var.l6, null);
                                            gw1Var.D6();
                                            break;
                                        } else {
                                            qt1 qt1Var2 = (qt1) ma7Var4;
                                            qt1Var2.a(true);
                                            gw1 gw1Var2 = qt1Var2.I;
                                            gw1Var2.D5 = null;
                                            gw1Var2.ec(gw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        ga7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        ga7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        qt1 qt1Var3 = (qt1) ga7Var3.d0;
                                        qt1Var3.a(true);
                                        gw1 gw1Var3 = qt1Var3.I;
                                        gw1Var3.x5.d(null, gw1Var3.l6);
                                        gw1Var3.D6();
                                        break;
                                    case 10:
                                        ga7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        qt1 qt1Var4 = (qt1) ga7Var3.d0;
                                        qt1Var4.a(true);
                                        gw1 gw1Var4 = qt1Var4.I;
                                        gw1Var4.Y5 = null;
                                        ts1 ts1Var = gw1Var4.a0;
                                        if (ts1Var != null) {
                                            ts1Var.M3 = null;
                                            ts1Var.N3 = false;
                                        }
                                        o97 o97Var6 = gw1Var4.x5;
                                        if (o97Var6 != null) {
                                            i5 = ((e) gw1Var4).currentAccount;
                                            k97 k97Var = gw1Var4.F5;
                                            o97Var6.e(i5, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                        }
                                        gw1Var4.D6();
                                        break;
                                    case 12:
                                        o97 o97Var7 = ga7Var3.d0.d;
                                        if (o97Var7.o) {
                                            boolean z8 = !o97Var7.q;
                                            o97Var7.q = z8;
                                            ga7Var3.H.a(z8, true);
                                            ga7Var3.I.a(o97Var7.q, true);
                                            if (ga7Var3.r.e.size() > 0 && (message2 = ((k97) ga7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = o97Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (ga7Var3.r.f.size() > 0 && (message = ((k97) ga7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = o97Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            ga7Var3.i();
                                            ga7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        o97 o97Var8 = ga7Var3.d0.d;
                                        boolean z11 = o97Var8.r;
                                        o97Var8.r = !z11;
                                        ga7Var3.F.a(z11, true);
                                        if (ga7Var3.r.e.size() > 0 && (message4 = ((k97) ga7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = o97Var8.r;
                                        }
                                        if (ga7Var3.r.f.size() > 0 && (message3 = ((k97) ga7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = o97Var8.r;
                                        }
                                        ga7Var3.i();
                                        ga7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var, n0f.o(-1, 48));
                        l8 l8Var = new l8(context3, ia7Var);
                        qwb.i(l8Var, qwb.K(0.06f, svb.E8), ia7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(l8Var, n0f.o(-1, 8));
                        c8 c8Var2 = new c8(0, ma7Var.G, context3, false, true);
                        i3 = 2131746105;
                        c8Var2.k(fg6.M0(2131746105, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                            public final /* synthetic */ ga7 b;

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
                                ga7 ga7Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        ga7Var3.d0.d.d = null;
                                        ga7Var3.e.e(false);
                                        ga7Var3.g(false, false);
                                        ga7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        aa7 aa7Var2 = ga7Var3.e;
                                        ma7 ma7Var2 = ga7Var3.d0;
                                        if (ga7Var3.a(null) != null) {
                                            if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                                aub aubVar = aa7Var2.W;
                                                k97 a = ga7Var3.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                                o97 o97Var4 = ma7Var2.d;
                                                int i6 = aa7Var2.u;
                                                o97Var4.e = i6;
                                                int i7 = aa7Var2.v;
                                                o97Var4.f = i7;
                                                o97Var4.d = vv1.b(i6, i7, a);
                                                ma7Var2.b();
                                                ma7Var2.a(true);
                                                break;
                                            } else {
                                                ga7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        aa7 aa7Var3 = ga7Var3.e;
                                        ma7 ma7Var3 = ga7Var3.d0;
                                        o97 o97Var5 = ma7Var3.d;
                                        int i8 = ma7Var3.x;
                                        boolean z72 = ma7Var3.b;
                                        if (o97Var5.d != null && !z72) {
                                            o97Var5.d = null;
                                            aa7Var3.e(false);
                                            ga7Var3.g(false, true);
                                            ga7Var3.l(true);
                                            break;
                                        } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i8).n4.Y1.f()) {
                                            k97 a2 = ga7Var3.a(null);
                                            if (a2 != null) {
                                                if (!aa7Var3.w()) {
                                                    o97Var5.e = 0;
                                                    int min = Math.min(qh7.s1(i8).n4.Y1.f(), vv1.d(a2));
                                                    o97Var5.f = min;
                                                    o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                    View b7 = ga7Var3.b();
                                                    if (b7 instanceof qd2) {
                                                        aa7Var3.Z((qd2) b7, o97Var5.e, o97Var5.f);
                                                    }
                                                    if (!z72) {
                                                        ga7Var3.s.getSwipeBack().e(ga7Var3.J);
                                                    }
                                                    ga7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    o97Var5.e = aa7Var3.u;
                                                    o97Var5.f = aa7Var3.v;
                                                    aub aubVar2 = aa7Var3.W;
                                                    o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var3.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                    ma7Var3.b();
                                                    ma7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ga7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ga7Var3.d0.c(false);
                                        break;
                                    case 4:
                                        ga7Var3.d0.c(false);
                                        break;
                                    case 5:
                                        ga7Var3.d0.a(true);
                                        break;
                                    case 6:
                                        ma7 ma7Var4 = ga7Var3.d0;
                                        if (!ma7Var4.b) {
                                            qt1 qt1Var = (qt1) ma7Var4;
                                            qt1Var.a(true);
                                            gw1 gw1Var = qt1Var.I;
                                            gw1Var.F5 = null;
                                            gw1Var.D5 = null;
                                            gw1Var.x5.f(null, null, gw1Var.l6, null);
                                            gw1Var.D6();
                                            break;
                                        } else {
                                            qt1 qt1Var2 = (qt1) ma7Var4;
                                            qt1Var2.a(true);
                                            gw1 gw1Var2 = qt1Var2.I;
                                            gw1Var2.D5 = null;
                                            gw1Var2.ec(gw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        ga7Var3.d0.c(true);
                                        break;
                                    case 8:
                                        ga7Var3.d0.a(true);
                                        break;
                                    case 9:
                                        qt1 qt1Var3 = (qt1) ga7Var3.d0;
                                        qt1Var3.a(true);
                                        gw1 gw1Var3 = qt1Var3.I;
                                        gw1Var3.x5.d(null, gw1Var3.l6);
                                        gw1Var3.D6();
                                        break;
                                    case 10:
                                        ga7Var3.d0.a(true);
                                        break;
                                    case 11:
                                        qt1 qt1Var4 = (qt1) ga7Var3.d0;
                                        qt1Var4.a(true);
                                        gw1 gw1Var4 = qt1Var4.I;
                                        gw1Var4.Y5 = null;
                                        ts1 ts1Var = gw1Var4.a0;
                                        if (ts1Var != null) {
                                            ts1Var.M3 = null;
                                            ts1Var.N3 = false;
                                        }
                                        o97 o97Var6 = gw1Var4.x5;
                                        if (o97Var6 != null) {
                                            i5 = ((e) gw1Var4).currentAccount;
                                            k97 k97Var = gw1Var4.F5;
                                            o97Var6.e(i5, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                        }
                                        gw1Var4.D6();
                                        break;
                                    case 12:
                                        o97 o97Var7 = ga7Var3.d0.d;
                                        if (o97Var7.o) {
                                            boolean z8 = !o97Var7.q;
                                            o97Var7.q = z8;
                                            ga7Var3.H.a(z8, true);
                                            ga7Var3.I.a(o97Var7.q, true);
                                            if (ga7Var3.r.e.size() > 0 && (message2 = ((k97) ga7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = o97Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (ga7Var3.r.f.size() > 0 && (message = ((k97) ga7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = o97Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            ga7Var3.i();
                                            ga7Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        o97 o97Var8 = ga7Var3.d0.d;
                                        boolean z11 = o97Var8.r;
                                        o97Var8.r = !z11;
                                        ga7Var3.F.a(z11, true);
                                        if (ga7Var3.r.e.size() > 0 && (message4 = ((k97) ga7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = o97Var8.r;
                                        }
                                        if (ga7Var3.r.f.size() > 0 && (message3 = ((k97) ga7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = o97Var8.r;
                                        }
                                        ga7Var3.i();
                                        ga7Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(c8Var2, n0f.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i5 = i3;
                    ?? r112 = obj;
                    z97 z97Var = new z97(context, 1, true, false, ma7Var.G, (byte) 0);
                    this.w = z97Var;
                    z97Var.k(fg6.M0(z4 ? i5 : 2131745326, r112), R.drawable.menu_select_quote, r112);
                    z97 z97Var2 = new z97(context, 1, true, false, ma7Var.G, (byte) 1);
                    context3 = context;
                    this.x = z97Var2;
                    z97Var2.k(fg6.M0(2131752030, r112), R.drawable.menu_quote_delete, r112);
                    int i6 = svb.I5;
                    Drawable Y = svb.Y(svb.w0(i6, ia7Var), 6, 0);
                    mwb M = qwb.M(i6);
                    frameLayout.setBackground(Y);
                    qwb.j(frameLayout, Y, r112, M, ia7Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                        public final /* synthetic */ ga7 b;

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
                            ga7 ga7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    ga7Var3.d0.d.d = null;
                                    ga7Var3.e.e(false);
                                    ga7Var3.g(false, false);
                                    ga7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    aa7 aa7Var2 = ga7Var3.e;
                                    ma7 ma7Var2 = ga7Var3.d0;
                                    if (ga7Var3.a(null) != null) {
                                        if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                            aub aubVar = aa7Var2.W;
                                            k97 a = ga7Var3.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                            o97 o97Var4 = ma7Var2.d;
                                            int i62 = aa7Var2.u;
                                            o97Var4.e = i62;
                                            int i7 = aa7Var2.v;
                                            o97Var4.f = i7;
                                            o97Var4.d = vv1.b(i62, i7, a);
                                            ma7Var2.b();
                                            ma7Var2.a(true);
                                            break;
                                        } else {
                                            ga7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    aa7 aa7Var3 = ga7Var3.e;
                                    ma7 ma7Var3 = ga7Var3.d0;
                                    o97 o97Var5 = ma7Var3.d;
                                    int i8 = ma7Var3.x;
                                    boolean z72 = ma7Var3.b;
                                    if (o97Var5.d != null && !z72) {
                                        o97Var5.d = null;
                                        aa7Var3.e(false);
                                        ga7Var3.g(false, true);
                                        ga7Var3.l(true);
                                        break;
                                    } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i8).n4.Y1.f()) {
                                        k97 a2 = ga7Var3.a(null);
                                        if (a2 != null) {
                                            if (!aa7Var3.w()) {
                                                o97Var5.e = 0;
                                                int min = Math.min(qh7.s1(i8).n4.Y1.f(), vv1.d(a2));
                                                o97Var5.f = min;
                                                o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                View b7 = ga7Var3.b();
                                                if (b7 instanceof qd2) {
                                                    aa7Var3.Z((qd2) b7, o97Var5.e, o97Var5.f);
                                                }
                                                if (!z72) {
                                                    ga7Var3.s.getSwipeBack().e(ga7Var3.J);
                                                }
                                                ga7Var3.g(true, true);
                                                break;
                                            } else {
                                                o97Var5.e = aa7Var3.u;
                                                o97Var5.f = aa7Var3.v;
                                                aub aubVar2 = aa7Var3.W;
                                                o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var3.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                ma7Var3.b();
                                                ma7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ga7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ga7Var3.d0.c(false);
                                    break;
                                case 4:
                                    ga7Var3.d0.c(false);
                                    break;
                                case 5:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 6:
                                    ma7 ma7Var4 = ga7Var3.d0;
                                    if (!ma7Var4.b) {
                                        qt1 qt1Var = (qt1) ma7Var4;
                                        qt1Var.a(true);
                                        gw1 gw1Var = qt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.D6();
                                        break;
                                    } else {
                                        qt1 qt1Var2 = (qt1) ma7Var4;
                                        qt1Var2.a(true);
                                        gw1 gw1Var2 = qt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.ec(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ga7Var3.d0.c(true);
                                    break;
                                case 8:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 9:
                                    qt1 qt1Var3 = (qt1) ga7Var3.d0;
                                    qt1Var3.a(true);
                                    gw1 gw1Var3 = qt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.D6();
                                    break;
                                case 10:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 11:
                                    qt1 qt1Var4 = (qt1) ga7Var3.d0;
                                    qt1Var4.a(true);
                                    gw1 gw1Var4 = qt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ts1 ts1Var = gw1Var4.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M3 = null;
                                        ts1Var.N3 = false;
                                    }
                                    o97 o97Var6 = gw1Var4.x5;
                                    if (o97Var6 != null) {
                                        i52 = ((e) gw1Var4).currentAccount;
                                        k97 k97Var = gw1Var4.F5;
                                        o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.D6();
                                    break;
                                case 12:
                                    o97 o97Var7 = ga7Var3.d0.d;
                                    if (o97Var7.o) {
                                        boolean z8 = !o97Var7.q;
                                        o97Var7.q = z8;
                                        ga7Var3.H.a(z8, true);
                                        ga7Var3.I.a(o97Var7.q, true);
                                        if (ga7Var3.r.e.size() > 0 && (message2 = ((k97) ga7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = o97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ga7Var3.r.f.size() > 0 && (message = ((k97) ga7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = o97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ga7Var3.i();
                                        ga7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    o97 o97Var8 = ga7Var3.d0.d;
                                    boolean z11 = o97Var8.r;
                                    o97Var8.r = !z11;
                                    ga7Var3.F.a(z11, true);
                                    if (ga7Var3.r.e.size() > 0 && (message4 = ((k97) ga7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = o97Var8.r;
                                    }
                                    if (ga7Var3.r.f.size() > 0 && (message3 = ((k97) ga7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = o97Var8.r;
                                    }
                                    ga7Var3.i();
                                    ga7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(z97Var, n0f.c(48.0f, -1));
                    frameLayout.addView(z97Var2, n0f.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, n0f.o(-1, 48));
                    o97Var = o97Var2;
                    r11 = r112;
                }
                if (!o97Var.t && !z2 && !o97Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    c8 c8Var3 = new c8(1, ma7Var.G, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(fg6.M0(2131745926, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                        public final /* synthetic */ ga7 b;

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
                            ga7 ga7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    ga7Var3.d0.d.d = null;
                                    ga7Var3.e.e(false);
                                    ga7Var3.g(false, false);
                                    ga7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    aa7 aa7Var2 = ga7Var3.e;
                                    ma7 ma7Var2 = ga7Var3.d0;
                                    if (ga7Var3.a(null) != null) {
                                        if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                            aub aubVar = aa7Var2.W;
                                            k97 a = ga7Var3.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                            o97 o97Var4 = ma7Var2.d;
                                            int i62 = aa7Var2.u;
                                            o97Var4.e = i62;
                                            int i7 = aa7Var2.v;
                                            o97Var4.f = i7;
                                            o97Var4.d = vv1.b(i62, i7, a);
                                            ma7Var2.b();
                                            ma7Var2.a(true);
                                            break;
                                        } else {
                                            ga7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    aa7 aa7Var3 = ga7Var3.e;
                                    ma7 ma7Var3 = ga7Var3.d0;
                                    o97 o97Var5 = ma7Var3.d;
                                    int i8 = ma7Var3.x;
                                    boolean z72 = ma7Var3.b;
                                    if (o97Var5.d != null && !z72) {
                                        o97Var5.d = null;
                                        aa7Var3.e(false);
                                        ga7Var3.g(false, true);
                                        ga7Var3.l(true);
                                        break;
                                    } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i8).n4.Y1.f()) {
                                        k97 a2 = ga7Var3.a(null);
                                        if (a2 != null) {
                                            if (!aa7Var3.w()) {
                                                o97Var5.e = 0;
                                                int min = Math.min(qh7.s1(i8).n4.Y1.f(), vv1.d(a2));
                                                o97Var5.f = min;
                                                o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                View b72 = ga7Var3.b();
                                                if (b72 instanceof qd2) {
                                                    aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                                }
                                                if (!z72) {
                                                    ga7Var3.s.getSwipeBack().e(ga7Var3.J);
                                                }
                                                ga7Var3.g(true, true);
                                                break;
                                            } else {
                                                o97Var5.e = aa7Var3.u;
                                                o97Var5.f = aa7Var3.v;
                                                aub aubVar2 = aa7Var3.W;
                                                o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var3.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                ma7Var3.b();
                                                ma7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ga7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ga7Var3.d0.c(false);
                                    break;
                                case 4:
                                    ga7Var3.d0.c(false);
                                    break;
                                case 5:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 6:
                                    ma7 ma7Var4 = ga7Var3.d0;
                                    if (!ma7Var4.b) {
                                        qt1 qt1Var = (qt1) ma7Var4;
                                        qt1Var.a(true);
                                        gw1 gw1Var = qt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.D6();
                                        break;
                                    } else {
                                        qt1 qt1Var2 = (qt1) ma7Var4;
                                        qt1Var2.a(true);
                                        gw1 gw1Var2 = qt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.ec(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ga7Var3.d0.c(true);
                                    break;
                                case 8:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 9:
                                    qt1 qt1Var3 = (qt1) ga7Var3.d0;
                                    qt1Var3.a(true);
                                    gw1 gw1Var3 = qt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.D6();
                                    break;
                                case 10:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 11:
                                    qt1 qt1Var4 = (qt1) ga7Var3.d0;
                                    qt1Var4.a(true);
                                    gw1 gw1Var4 = qt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ts1 ts1Var = gw1Var4.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M3 = null;
                                        ts1Var.N3 = false;
                                    }
                                    o97 o97Var6 = gw1Var4.x5;
                                    if (o97Var6 != null) {
                                        i52 = ((e) gw1Var4).currentAccount;
                                        k97 k97Var = gw1Var4.F5;
                                        o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.D6();
                                    break;
                                case 12:
                                    o97 o97Var7 = ga7Var3.d0.d;
                                    if (o97Var7.o) {
                                        boolean z8 = !o97Var7.q;
                                        o97Var7.q = z8;
                                        ga7Var3.H.a(z8, true);
                                        ga7Var3.I.a(o97Var7.q, true);
                                        if (ga7Var3.r.e.size() > 0 && (message2 = ((k97) ga7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = o97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ga7Var3.r.f.size() > 0 && (message = ((k97) ga7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = o97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ga7Var3.i();
                                        ga7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    o97 o97Var8 = ga7Var3.d0.d;
                                    boolean z11 = o97Var8.r;
                                    o97Var8.r = !z11;
                                    ga7Var3.F.a(z11, true);
                                    if (ga7Var3.r.e.size() > 0 && (message4 = ((k97) ga7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = o97Var8.r;
                                    }
                                    if (ga7Var3.r.f.size() > 0 && (message3 = ((k97) ga7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = o97Var8.r;
                                    }
                                    ga7Var3.i();
                                    ga7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    c8 c8Var4 = new c8(1, ma7Var.G, context3, false, false);
                    this.E = c8Var4;
                    c8Var4.k(fg6.M0(2131746103, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                        public final /* synthetic */ ga7 b;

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
                            ga7 ga7Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    ga7Var3.d0.d.d = null;
                                    ga7Var3.e.e(false);
                                    ga7Var3.g(false, false);
                                    ga7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    aa7 aa7Var2 = ga7Var3.e;
                                    ma7 ma7Var2 = ga7Var3.d0;
                                    if (ga7Var3.a(null) != null) {
                                        if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                            aub aubVar = aa7Var2.W;
                                            k97 a = ga7Var3.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                            o97 o97Var4 = ma7Var2.d;
                                            int i62 = aa7Var2.u;
                                            o97Var4.e = i62;
                                            int i7 = aa7Var2.v;
                                            o97Var4.f = i7;
                                            o97Var4.d = vv1.b(i62, i7, a);
                                            ma7Var2.b();
                                            ma7Var2.a(true);
                                            break;
                                        } else {
                                            ga7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    aa7 aa7Var3 = ga7Var3.e;
                                    ma7 ma7Var3 = ga7Var3.d0;
                                    o97 o97Var5 = ma7Var3.d;
                                    int i8 = ma7Var3.x;
                                    boolean z72 = ma7Var3.b;
                                    if (o97Var5.d != null && !z72) {
                                        o97Var5.d = null;
                                        aa7Var3.e(false);
                                        ga7Var3.g(false, true);
                                        ga7Var3.l(true);
                                        break;
                                    } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i8).n4.Y1.f()) {
                                        k97 a2 = ga7Var3.a(null);
                                        if (a2 != null) {
                                            if (!aa7Var3.w()) {
                                                o97Var5.e = 0;
                                                int min = Math.min(qh7.s1(i8).n4.Y1.f(), vv1.d(a2));
                                                o97Var5.f = min;
                                                o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                View b72 = ga7Var3.b();
                                                if (b72 instanceof qd2) {
                                                    aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                                }
                                                if (!z72) {
                                                    ga7Var3.s.getSwipeBack().e(ga7Var3.J);
                                                }
                                                ga7Var3.g(true, true);
                                                break;
                                            } else {
                                                o97Var5.e = aa7Var3.u;
                                                o97Var5.f = aa7Var3.v;
                                                aub aubVar2 = aa7Var3.W;
                                                o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var3.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                ma7Var3.b();
                                                ma7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ga7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ga7Var3.d0.c(false);
                                    break;
                                case 4:
                                    ga7Var3.d0.c(false);
                                    break;
                                case 5:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 6:
                                    ma7 ma7Var4 = ga7Var3.d0;
                                    if (!ma7Var4.b) {
                                        qt1 qt1Var = (qt1) ma7Var4;
                                        qt1Var.a(true);
                                        gw1 gw1Var = qt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.D6();
                                        break;
                                    } else {
                                        qt1 qt1Var2 = (qt1) ma7Var4;
                                        qt1Var2.a(true);
                                        gw1 gw1Var2 = qt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.ec(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ga7Var3.d0.c(true);
                                    break;
                                case 8:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 9:
                                    qt1 qt1Var3 = (qt1) ga7Var3.d0;
                                    qt1Var3.a(true);
                                    gw1 gw1Var3 = qt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.D6();
                                    break;
                                case 10:
                                    ga7Var3.d0.a(true);
                                    break;
                                case 11:
                                    qt1 qt1Var4 = (qt1) ga7Var3.d0;
                                    qt1Var4.a(true);
                                    gw1 gw1Var4 = qt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ts1 ts1Var = gw1Var4.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M3 = null;
                                        ts1Var.N3 = false;
                                    }
                                    o97 o97Var6 = gw1Var4.x5;
                                    if (o97Var6 != null) {
                                        i52 = ((e) gw1Var4).currentAccount;
                                        k97 k97Var = gw1Var4.F5;
                                        o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.D6();
                                    break;
                                case 12:
                                    o97 o97Var7 = ga7Var3.d0.d;
                                    if (o97Var7.o) {
                                        boolean z8 = !o97Var7.q;
                                        o97Var7.q = z8;
                                        ga7Var3.H.a(z8, true);
                                        ga7Var3.I.a(o97Var7.q, true);
                                        if (ga7Var3.r.e.size() > 0 && (message2 = ((k97) ga7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = o97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ga7Var3.r.f.size() > 0 && (message = ((k97) ga7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = o97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ga7Var3.i();
                                        ga7Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    o97 o97Var8 = ga7Var3.d0.d;
                                    boolean z11 = o97Var8.r;
                                    o97Var8.r = !z11;
                                    ga7Var3.F.a(z11, true);
                                    if (ga7Var3.r.e.size() > 0 && (message4 = ((k97) ga7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = o97Var8.r;
                                    }
                                    if (ga7Var3.r.f.size() > 0 && (message3 = ((k97) ga7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = o97Var8.r;
                                    }
                                    ga7Var3.i();
                                    ga7Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, n0f.c(f2, -1));
                    frameLayout2.addView(c8Var3, n0f.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, n0f.o(-1, 48));
                }
                if (!z2 && !o97Var.u) {
                    View l8Var2 = new l8(context3, ia7Var);
                    qwb.i(l8Var2, qwb.K(0.06f, svb.E8), ia7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, n0f.o(-1, 8));
                }
                g(o97Var.d != null, false);
                c8 c8Var5 = new c8(1, ma7Var.G, context3, false, false);
                c8Var5.k(fg6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                    public final /* synthetic */ ga7 b;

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
                        ga7 ga7Var3 = this.b;
                        switch (b62) {
                            case 0:
                                ga7Var3.d0.d.d = null;
                                ga7Var3.e.e(false);
                                ga7Var3.g(false, false);
                                ga7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                aa7 aa7Var2 = ga7Var3.e;
                                ma7 ma7Var2 = ga7Var3.d0;
                                if (ga7Var3.a(null) != null) {
                                    if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                        aub aubVar = aa7Var2.W;
                                        k97 a = ga7Var3.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                        o97 o97Var4 = ma7Var2.d;
                                        int i62 = aa7Var2.u;
                                        o97Var4.e = i62;
                                        int i7 = aa7Var2.v;
                                        o97Var4.f = i7;
                                        o97Var4.d = vv1.b(i62, i7, a);
                                        ma7Var2.b();
                                        ma7Var2.a(true);
                                        break;
                                    } else {
                                        ga7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                aa7 aa7Var3 = ga7Var3.e;
                                ma7 ma7Var3 = ga7Var3.d0;
                                o97 o97Var5 = ma7Var3.d;
                                int i8 = ma7Var3.x;
                                boolean z72 = ma7Var3.b;
                                if (o97Var5.d != null && !z72) {
                                    o97Var5.d = null;
                                    aa7Var3.e(false);
                                    ga7Var3.g(false, true);
                                    ga7Var3.l(true);
                                    break;
                                } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i8).n4.Y1.f()) {
                                    k97 a2 = ga7Var3.a(null);
                                    if (a2 != null) {
                                        if (!aa7Var3.w()) {
                                            o97Var5.e = 0;
                                            int min = Math.min(qh7.s1(i8).n4.Y1.f(), vv1.d(a2));
                                            o97Var5.f = min;
                                            o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                            View b72 = ga7Var3.b();
                                            if (b72 instanceof qd2) {
                                                aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                            }
                                            if (!z72) {
                                                ga7Var3.s.getSwipeBack().e(ga7Var3.J);
                                            }
                                            ga7Var3.g(true, true);
                                            break;
                                        } else {
                                            o97Var5.e = aa7Var3.u;
                                            o97Var5.f = aa7Var3.v;
                                            aub aubVar2 = aa7Var3.W;
                                            o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var3.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                            ma7Var3.b();
                                            ma7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    ga7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                ga7Var3.d0.c(false);
                                break;
                            case 4:
                                ga7Var3.d0.c(false);
                                break;
                            case 5:
                                ga7Var3.d0.a(true);
                                break;
                            case 6:
                                ma7 ma7Var4 = ga7Var3.d0;
                                if (!ma7Var4.b) {
                                    qt1 qt1Var = (qt1) ma7Var4;
                                    qt1Var.a(true);
                                    gw1 gw1Var = qt1Var.I;
                                    gw1Var.F5 = null;
                                    gw1Var.D5 = null;
                                    gw1Var.x5.f(null, null, gw1Var.l6, null);
                                    gw1Var.D6();
                                    break;
                                } else {
                                    qt1 qt1Var2 = (qt1) ma7Var4;
                                    qt1Var2.a(true);
                                    gw1 gw1Var2 = qt1Var2.I;
                                    gw1Var2.D5 = null;
                                    gw1Var2.ec(gw1Var2.F5);
                                    break;
                                }
                            case 7:
                                ga7Var3.d0.c(true);
                                break;
                            case 8:
                                ga7Var3.d0.a(true);
                                break;
                            case 9:
                                qt1 qt1Var3 = (qt1) ga7Var3.d0;
                                qt1Var3.a(true);
                                gw1 gw1Var3 = qt1Var3.I;
                                gw1Var3.x5.d(null, gw1Var3.l6);
                                gw1Var3.D6();
                                break;
                            case 10:
                                ga7Var3.d0.a(true);
                                break;
                            case 11:
                                qt1 qt1Var4 = (qt1) ga7Var3.d0;
                                qt1Var4.a(true);
                                gw1 gw1Var4 = qt1Var4.I;
                                gw1Var4.Y5 = null;
                                ts1 ts1Var = gw1Var4.a0;
                                if (ts1Var != null) {
                                    ts1Var.M3 = null;
                                    ts1Var.N3 = false;
                                }
                                o97 o97Var6 = gw1Var4.x5;
                                if (o97Var6 != null) {
                                    i52 = ((e) gw1Var4).currentAccount;
                                    k97 k97Var = gw1Var4.F5;
                                    o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                }
                                gw1Var4.D6();
                                break;
                            case 12:
                                o97 o97Var7 = ga7Var3.d0.d;
                                if (o97Var7.o) {
                                    boolean z8 = !o97Var7.q;
                                    o97Var7.q = z8;
                                    ga7Var3.H.a(z8, true);
                                    ga7Var3.I.a(o97Var7.q, true);
                                    if (ga7Var3.r.e.size() > 0 && (message2 = ((k97) ga7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = o97Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (ga7Var3.r.f.size() > 0 && (message = ((k97) ga7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = o97Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    ga7Var3.i();
                                    ga7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                o97 o97Var8 = ga7Var3.d0.d;
                                boolean z11 = o97Var8.r;
                                o97Var8.r = !z11;
                                ga7Var3.F.a(z11, true);
                                if (ga7Var3.r.e.size() > 0 && (message4 = ((k97) ga7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = o97Var8.r;
                                }
                                if (ga7Var3.r.f.size() > 0 && (message3 = ((k97) ga7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = o97Var8.r;
                                }
                                ga7Var3.i();
                                ga7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, n0f.o(-1, 48));
                c8 c8Var6 = new c8(1, ma7Var.G, context, false, true);
                c8Var6.k(fg6.M0(z4 ? 2131751318 : 2131751317, r11), R.drawable.msg_delete, r11);
                int i7 = svb.q7;
                int i8 = svb.p7;
                c8Var6.c(i7, i8);
                c8Var6.i(0.12f, i8);
                final byte b10 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                    public final /* synthetic */ ga7 b;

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
                        ga7 ga7Var3 = this.b;
                        switch (b62) {
                            case 0:
                                ga7Var3.d0.d.d = null;
                                ga7Var3.e.e(false);
                                ga7Var3.g(false, false);
                                ga7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                aa7 aa7Var2 = ga7Var3.e;
                                ma7 ma7Var2 = ga7Var3.d0;
                                if (ga7Var3.a(null) != null) {
                                    if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                        aub aubVar = aa7Var2.W;
                                        k97 a = ga7Var3.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                        o97 o97Var4 = ma7Var2.d;
                                        int i62 = aa7Var2.u;
                                        o97Var4.e = i62;
                                        int i72 = aa7Var2.v;
                                        o97Var4.f = i72;
                                        o97Var4.d = vv1.b(i62, i72, a);
                                        ma7Var2.b();
                                        ma7Var2.a(true);
                                        break;
                                    } else {
                                        ga7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                aa7 aa7Var3 = ga7Var3.e;
                                ma7 ma7Var3 = ga7Var3.d0;
                                o97 o97Var5 = ma7Var3.d;
                                int i82 = ma7Var3.x;
                                boolean z72 = ma7Var3.b;
                                if (o97Var5.d != null && !z72) {
                                    o97Var5.d = null;
                                    aa7Var3.e(false);
                                    ga7Var3.g(false, true);
                                    ga7Var3.l(true);
                                    break;
                                } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i82).n4.Y1.f()) {
                                    k97 a2 = ga7Var3.a(null);
                                    if (a2 != null) {
                                        if (!aa7Var3.w()) {
                                            o97Var5.e = 0;
                                            int min = Math.min(qh7.s1(i82).n4.Y1.f(), vv1.d(a2));
                                            o97Var5.f = min;
                                            o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                            View b72 = ga7Var3.b();
                                            if (b72 instanceof qd2) {
                                                aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                            }
                                            if (!z72) {
                                                ga7Var3.s.getSwipeBack().e(ga7Var3.J);
                                            }
                                            ga7Var3.g(true, true);
                                            break;
                                        } else {
                                            o97Var5.e = aa7Var3.u;
                                            o97Var5.f = aa7Var3.v;
                                            aub aubVar2 = aa7Var3.W;
                                            o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var3.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                            ma7Var3.b();
                                            ma7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    ga7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                ga7Var3.d0.c(false);
                                break;
                            case 4:
                                ga7Var3.d0.c(false);
                                break;
                            case 5:
                                ga7Var3.d0.a(true);
                                break;
                            case 6:
                                ma7 ma7Var4 = ga7Var3.d0;
                                if (!ma7Var4.b) {
                                    qt1 qt1Var = (qt1) ma7Var4;
                                    qt1Var.a(true);
                                    gw1 gw1Var = qt1Var.I;
                                    gw1Var.F5 = null;
                                    gw1Var.D5 = null;
                                    gw1Var.x5.f(null, null, gw1Var.l6, null);
                                    gw1Var.D6();
                                    break;
                                } else {
                                    qt1 qt1Var2 = (qt1) ma7Var4;
                                    qt1Var2.a(true);
                                    gw1 gw1Var2 = qt1Var2.I;
                                    gw1Var2.D5 = null;
                                    gw1Var2.ec(gw1Var2.F5);
                                    break;
                                }
                            case 7:
                                ga7Var3.d0.c(true);
                                break;
                            case 8:
                                ga7Var3.d0.a(true);
                                break;
                            case 9:
                                qt1 qt1Var3 = (qt1) ga7Var3.d0;
                                qt1Var3.a(true);
                                gw1 gw1Var3 = qt1Var3.I;
                                gw1Var3.x5.d(null, gw1Var3.l6);
                                gw1Var3.D6();
                                break;
                            case 10:
                                ga7Var3.d0.a(true);
                                break;
                            case 11:
                                qt1 qt1Var4 = (qt1) ga7Var3.d0;
                                qt1Var4.a(true);
                                gw1 gw1Var4 = qt1Var4.I;
                                gw1Var4.Y5 = null;
                                ts1 ts1Var = gw1Var4.a0;
                                if (ts1Var != null) {
                                    ts1Var.M3 = null;
                                    ts1Var.N3 = false;
                                }
                                o97 o97Var6 = gw1Var4.x5;
                                if (o97Var6 != null) {
                                    i52 = ((e) gw1Var4).currentAccount;
                                    k97 k97Var = gw1Var4.F5;
                                    o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                }
                                gw1Var4.D6();
                                break;
                            case 12:
                                o97 o97Var7 = ga7Var3.d0.d;
                                if (o97Var7.o) {
                                    boolean z8 = !o97Var7.q;
                                    o97Var7.q = z8;
                                    ga7Var3.H.a(z8, true);
                                    ga7Var3.I.a(o97Var7.q, true);
                                    if (ga7Var3.r.e.size() > 0 && (message2 = ((k97) ga7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = o97Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (ga7Var3.r.f.size() > 0 && (message = ((k97) ga7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = o97Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    ga7Var3.i();
                                    ga7Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                o97 o97Var8 = ga7Var3.d0.d;
                                boolean z11 = o97Var8.r;
                                o97Var8.r = !z11;
                                ga7Var3.F.a(z11, true);
                                if (ga7Var3.r.e.size() > 0 && (message4 = ((k97) ga7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = o97Var8.r;
                                }
                                if (ga7Var3.r.f.size() > 0 && (message3 = ((k97) ga7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = o97Var8.r;
                                }
                                ga7Var3.i();
                                ga7Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, n0f.o(-1, 48));
                context2 = context;
                ga7Var2 = this;
                viewOutlineProvider = r11;
                i2 = ga7Var2.a;
                if (i2 == 1) {
                    ga7Var2.r = o97Var.b;
                } else if (i2 == 0) {
                    ga7Var2.r = o97Var.a;
                } else if (i2 == 2) {
                    ga7Var2.r = o97Var.c;
                }
                m = ga7Var2.e.m(context2);
                ga7Var2.d = m;
                m.setElevation(ul.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                ga7Var2.addView(m, n0f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ul.p, 0.0f, 0.0f));
                ga7Var2.e.Q(ga7Var2.f);
            }
        }
        o97Var = o97Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || o97Var.b == null) {
            final ga7 ga7Var3 = this;
            ga7Var = ga7Var3;
            if (i == 2) {
                ga7Var = ga7Var3;
                if (o97Var.c != null) {
                    la7 la7Var3 = new la7(context, R.raw.position_below, fg6.M0(2131748671, null), R.raw.position_above, fg6.M0(2131748667, null), ma7Var.G);
                    ga7Var3.F = la7Var3;
                    la7Var3.a(!o97Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(la7Var3, n0f.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    ga7Var3.G = frameLayout3;
                    int i9 = svb.I5;
                    kg0 Y2 = svb.Y(svb.w0(i9, ia7Var), 0, 0);
                    mwb M2 = qwb.M(i9);
                    frameLayout3.setBackground(Y2);
                    qwb.j(frameLayout3, Y2, null, M2, ia7Var);
                    la7 la7Var4 = new la7(context, R.raw.media_shrink, fg6.M0(2131748643, null), R.raw.media_enlarge, fg6.M0(2131748642, null), ma7Var.G);
                    ga7Var3.H = la7Var4;
                    la7Var4.setBackground(null);
                    la7Var4.setVisibility(o97Var.p ? 4 : 0);
                    frameLayout3.addView(la7Var4, n0f.o(-1, 48));
                    la7 la7Var5 = new la7(context, R.raw.media_shrink, fg6.M0(2131748629, null), R.raw.media_enlarge, fg6.M0(2131748628, null), ma7Var.G);
                    ga7Var3.I = la7Var5;
                    la7Var5.setBackground(null);
                    la7Var5.setVisibility(!o97Var.p ? 4 : 0);
                    frameLayout3.setAlpha(o97Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(la7Var5, n0f.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, n0f.o(-1, 48));
                    frameLayout3.setVisibility((!o97Var.n || o97Var.o) ? 0 : 8);
                    la7Var4.a(o97Var.q, false);
                    la7Var5.a(o97Var.q, false);
                    View l8Var3 = new l8(context, ia7Var);
                    qwb.i(l8Var3, qwb.K(0.06f, svb.E8), ia7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, n0f.o(-1, 8));
                    c8 c8Var7 = new c8(1, ma7Var.G, context, false, false);
                    c8Var7.k(fg6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(ga7Var3) { // from class: u97
                        public final /* synthetic */ ga7 b;

                        {
                            this.b = ga7Var3;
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
                            ga7 ga7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    ga7Var32.d0.d.d = null;
                                    ga7Var32.e.e(false);
                                    ga7Var32.g(false, false);
                                    ga7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    aa7 aa7Var2 = ga7Var32.e;
                                    ma7 ma7Var2 = ga7Var32.d0;
                                    if (ga7Var32.a(null) != null) {
                                        if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                            aub aubVar = aa7Var2.W;
                                            k97 a = ga7Var32.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                            o97 o97Var4 = ma7Var2.d;
                                            int i62 = aa7Var2.u;
                                            o97Var4.e = i62;
                                            int i72 = aa7Var2.v;
                                            o97Var4.f = i72;
                                            o97Var4.d = vv1.b(i62, i72, a);
                                            ma7Var2.b();
                                            ma7Var2.a(true);
                                            break;
                                        } else {
                                            ga7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    aa7 aa7Var3 = ga7Var32.e;
                                    ma7 ma7Var3 = ga7Var32.d0;
                                    o97 o97Var5 = ma7Var3.d;
                                    int i82 = ma7Var3.x;
                                    boolean z72 = ma7Var3.b;
                                    if (o97Var5.d != null && !z72) {
                                        o97Var5.d = null;
                                        aa7Var3.e(false);
                                        ga7Var32.g(false, true);
                                        ga7Var32.l(true);
                                        break;
                                    } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i82).n4.Y1.f()) {
                                        k97 a2 = ga7Var32.a(null);
                                        if (a2 != null) {
                                            if (!aa7Var3.w()) {
                                                o97Var5.e = 0;
                                                int min = Math.min(qh7.s1(i82).n4.Y1.f(), vv1.d(a2));
                                                o97Var5.f = min;
                                                o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                View b72 = ga7Var32.b();
                                                if (b72 instanceof qd2) {
                                                    aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                                }
                                                if (!z72) {
                                                    ga7Var32.s.getSwipeBack().e(ga7Var32.J);
                                                }
                                                ga7Var32.g(true, true);
                                                break;
                                            } else {
                                                o97Var5.e = aa7Var3.u;
                                                o97Var5.f = aa7Var3.v;
                                                aub aubVar2 = aa7Var3.W;
                                                o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var32.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                ma7Var3.b();
                                                ma7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ga7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ga7Var32.d0.c(false);
                                    break;
                                case 4:
                                    ga7Var32.d0.c(false);
                                    break;
                                case 5:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 6:
                                    ma7 ma7Var4 = ga7Var32.d0;
                                    if (!ma7Var4.b) {
                                        qt1 qt1Var = (qt1) ma7Var4;
                                        qt1Var.a(true);
                                        gw1 gw1Var = qt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.D6();
                                        break;
                                    } else {
                                        qt1 qt1Var2 = (qt1) ma7Var4;
                                        qt1Var2.a(true);
                                        gw1 gw1Var2 = qt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.ec(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ga7Var32.d0.c(true);
                                    break;
                                case 8:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 9:
                                    qt1 qt1Var3 = (qt1) ga7Var32.d0;
                                    qt1Var3.a(true);
                                    gw1 gw1Var3 = qt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.D6();
                                    break;
                                case 10:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 11:
                                    qt1 qt1Var4 = (qt1) ga7Var32.d0;
                                    qt1Var4.a(true);
                                    gw1 gw1Var4 = qt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ts1 ts1Var = gw1Var4.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M3 = null;
                                        ts1Var.N3 = false;
                                    }
                                    o97 o97Var6 = gw1Var4.x5;
                                    if (o97Var6 != null) {
                                        i52 = ((e) gw1Var4).currentAccount;
                                        k97 k97Var = gw1Var4.F5;
                                        o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.D6();
                                    break;
                                case 12:
                                    o97 o97Var7 = ga7Var32.d0.d;
                                    if (o97Var7.o) {
                                        boolean z8 = !o97Var7.q;
                                        o97Var7.q = z8;
                                        ga7Var32.H.a(z8, true);
                                        ga7Var32.I.a(o97Var7.q, true);
                                        if (ga7Var32.r.e.size() > 0 && (message2 = ((k97) ga7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = o97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ga7Var32.r.f.size() > 0 && (message = ((k97) ga7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = o97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ga7Var32.i();
                                        ga7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    o97 o97Var8 = ga7Var32.d0.d;
                                    boolean z11 = o97Var8.r;
                                    o97Var8.r = !z11;
                                    ga7Var32.F.a(z11, true);
                                    if (ga7Var32.r.e.size() > 0 && (message4 = ((k97) ga7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = o97Var8.r;
                                    }
                                    if (ga7Var32.r.f.size() > 0 && (message3 = ((k97) ga7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = o97Var8.r;
                                    }
                                    ga7Var32.i();
                                    ga7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, n0f.o(-1, 48));
                    c8 c8Var8 = new c8(1, ma7Var.G, context, false, true);
                    context2 = context;
                    c8Var8.k(fg6.M0(2131751319, null), R.drawable.msg_delete, null);
                    int i10 = svb.q7;
                    int i11 = svb.p7;
                    c8Var8.c(i10, i11);
                    final byte b12 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(ga7Var3) { // from class: u97
                        public final /* synthetic */ ga7 b;

                        {
                            this.b = ga7Var3;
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
                            ga7 ga7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    ga7Var32.d0.d.d = null;
                                    ga7Var32.e.e(false);
                                    ga7Var32.g(false, false);
                                    ga7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    aa7 aa7Var2 = ga7Var32.e;
                                    ma7 ma7Var2 = ga7Var32.d0;
                                    if (ga7Var32.a(null) != null) {
                                        if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                            aub aubVar = aa7Var2.W;
                                            k97 a = ga7Var32.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                            o97 o97Var4 = ma7Var2.d;
                                            int i62 = aa7Var2.u;
                                            o97Var4.e = i62;
                                            int i72 = aa7Var2.v;
                                            o97Var4.f = i72;
                                            o97Var4.d = vv1.b(i62, i72, a);
                                            ma7Var2.b();
                                            ma7Var2.a(true);
                                            break;
                                        } else {
                                            ga7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    aa7 aa7Var3 = ga7Var32.e;
                                    ma7 ma7Var3 = ga7Var32.d0;
                                    o97 o97Var5 = ma7Var3.d;
                                    int i82 = ma7Var3.x;
                                    boolean z72 = ma7Var3.b;
                                    if (o97Var5.d != null && !z72) {
                                        o97Var5.d = null;
                                        aa7Var3.e(false);
                                        ga7Var32.g(false, true);
                                        ga7Var32.l(true);
                                        break;
                                    } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i82).n4.Y1.f()) {
                                        k97 a2 = ga7Var32.a(null);
                                        if (a2 != null) {
                                            if (!aa7Var3.w()) {
                                                o97Var5.e = 0;
                                                int min = Math.min(qh7.s1(i82).n4.Y1.f(), vv1.d(a2));
                                                o97Var5.f = min;
                                                o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                View b72 = ga7Var32.b();
                                                if (b72 instanceof qd2) {
                                                    aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                                }
                                                if (!z72) {
                                                    ga7Var32.s.getSwipeBack().e(ga7Var32.J);
                                                }
                                                ga7Var32.g(true, true);
                                                break;
                                            } else {
                                                o97Var5.e = aa7Var3.u;
                                                o97Var5.f = aa7Var3.v;
                                                aub aubVar2 = aa7Var3.W;
                                                o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var32.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                ma7Var3.b();
                                                ma7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ga7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ga7Var32.d0.c(false);
                                    break;
                                case 4:
                                    ga7Var32.d0.c(false);
                                    break;
                                case 5:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 6:
                                    ma7 ma7Var4 = ga7Var32.d0;
                                    if (!ma7Var4.b) {
                                        qt1 qt1Var = (qt1) ma7Var4;
                                        qt1Var.a(true);
                                        gw1 gw1Var = qt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.D6();
                                        break;
                                    } else {
                                        qt1 qt1Var2 = (qt1) ma7Var4;
                                        qt1Var2.a(true);
                                        gw1 gw1Var2 = qt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.ec(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ga7Var32.d0.c(true);
                                    break;
                                case 8:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 9:
                                    qt1 qt1Var3 = (qt1) ga7Var32.d0;
                                    qt1Var3.a(true);
                                    gw1 gw1Var3 = qt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.D6();
                                    break;
                                case 10:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 11:
                                    qt1 qt1Var4 = (qt1) ga7Var32.d0;
                                    qt1Var4.a(true);
                                    gw1 gw1Var4 = qt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ts1 ts1Var = gw1Var4.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M3 = null;
                                        ts1Var.N3 = false;
                                    }
                                    o97 o97Var6 = gw1Var4.x5;
                                    if (o97Var6 != null) {
                                        i52 = ((e) gw1Var4).currentAccount;
                                        k97 k97Var = gw1Var4.F5;
                                        o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.D6();
                                    break;
                                case 12:
                                    o97 o97Var7 = ga7Var32.d0.d;
                                    if (o97Var7.o) {
                                        boolean z8 = !o97Var7.q;
                                        o97Var7.q = z8;
                                        ga7Var32.H.a(z8, true);
                                        ga7Var32.I.a(o97Var7.q, true);
                                        if (ga7Var32.r.e.size() > 0 && (message2 = ((k97) ga7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = o97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ga7Var32.r.f.size() > 0 && (message = ((k97) ga7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = o97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ga7Var32.i();
                                        ga7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    o97 o97Var8 = ga7Var32.d0.d;
                                    boolean z11 = o97Var8.r;
                                    o97Var8.r = !z11;
                                    ga7Var32.F.a(z11, true);
                                    if (ga7Var32.r.e.size() > 0 && (message4 = ((k97) ga7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = o97Var8.r;
                                    }
                                    if (ga7Var32.r.f.size() > 0 && (message3 = ((k97) ga7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = o97Var8.r;
                                    }
                                    ga7Var32.i();
                                    ga7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i11);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, n0f.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(ga7Var3) { // from class: u97
                        public final /* synthetic */ ga7 b;

                        {
                            this.b = ga7Var3;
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
                            ga7 ga7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    ga7Var32.d0.d.d = null;
                                    ga7Var32.e.e(false);
                                    ga7Var32.g(false, false);
                                    ga7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    aa7 aa7Var2 = ga7Var32.e;
                                    ma7 ma7Var2 = ga7Var32.d0;
                                    if (ga7Var32.a(null) != null) {
                                        if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                            aub aubVar = aa7Var2.W;
                                            k97 a = ga7Var32.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                            o97 o97Var4 = ma7Var2.d;
                                            int i62 = aa7Var2.u;
                                            o97Var4.e = i62;
                                            int i72 = aa7Var2.v;
                                            o97Var4.f = i72;
                                            o97Var4.d = vv1.b(i62, i72, a);
                                            ma7Var2.b();
                                            ma7Var2.a(true);
                                            break;
                                        } else {
                                            ga7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    aa7 aa7Var3 = ga7Var32.e;
                                    ma7 ma7Var3 = ga7Var32.d0;
                                    o97 o97Var5 = ma7Var3.d;
                                    int i82 = ma7Var3.x;
                                    boolean z72 = ma7Var3.b;
                                    if (o97Var5.d != null && !z72) {
                                        o97Var5.d = null;
                                        aa7Var3.e(false);
                                        ga7Var32.g(false, true);
                                        ga7Var32.l(true);
                                        break;
                                    } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i82).n4.Y1.f()) {
                                        k97 a2 = ga7Var32.a(null);
                                        if (a2 != null) {
                                            if (!aa7Var3.w()) {
                                                o97Var5.e = 0;
                                                int min = Math.min(qh7.s1(i82).n4.Y1.f(), vv1.d(a2));
                                                o97Var5.f = min;
                                                o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                View b72 = ga7Var32.b();
                                                if (b72 instanceof qd2) {
                                                    aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                                }
                                                if (!z72) {
                                                    ga7Var32.s.getSwipeBack().e(ga7Var32.J);
                                                }
                                                ga7Var32.g(true, true);
                                                break;
                                            } else {
                                                o97Var5.e = aa7Var3.u;
                                                o97Var5.f = aa7Var3.v;
                                                aub aubVar2 = aa7Var3.W;
                                                o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var32.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                ma7Var3.b();
                                                ma7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ga7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ga7Var32.d0.c(false);
                                    break;
                                case 4:
                                    ga7Var32.d0.c(false);
                                    break;
                                case 5:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 6:
                                    ma7 ma7Var4 = ga7Var32.d0;
                                    if (!ma7Var4.b) {
                                        qt1 qt1Var = (qt1) ma7Var4;
                                        qt1Var.a(true);
                                        gw1 gw1Var = qt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.D6();
                                        break;
                                    } else {
                                        qt1 qt1Var2 = (qt1) ma7Var4;
                                        qt1Var2.a(true);
                                        gw1 gw1Var2 = qt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.ec(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ga7Var32.d0.c(true);
                                    break;
                                case 8:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 9:
                                    qt1 qt1Var3 = (qt1) ga7Var32.d0;
                                    qt1Var3.a(true);
                                    gw1 gw1Var3 = qt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.D6();
                                    break;
                                case 10:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 11:
                                    qt1 qt1Var4 = (qt1) ga7Var32.d0;
                                    qt1Var4.a(true);
                                    gw1 gw1Var4 = qt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ts1 ts1Var = gw1Var4.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M3 = null;
                                        ts1Var.N3 = false;
                                    }
                                    o97 o97Var6 = gw1Var4.x5;
                                    if (o97Var6 != null) {
                                        i52 = ((e) gw1Var4).currentAccount;
                                        k97 k97Var = gw1Var4.F5;
                                        o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.D6();
                                    break;
                                case 12:
                                    o97 o97Var7 = ga7Var32.d0.d;
                                    if (o97Var7.o) {
                                        boolean z8 = !o97Var7.q;
                                        o97Var7.q = z8;
                                        ga7Var32.H.a(z8, true);
                                        ga7Var32.I.a(o97Var7.q, true);
                                        if (ga7Var32.r.e.size() > 0 && (message2 = ((k97) ga7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = o97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ga7Var32.r.f.size() > 0 && (message = ((k97) ga7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = o97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ga7Var32.i();
                                        ga7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    o97 o97Var8 = ga7Var32.d0.d;
                                    boolean z11 = o97Var8.r;
                                    o97Var8.r = !z11;
                                    ga7Var32.F.a(z11, true);
                                    if (ga7Var32.r.e.size() > 0 && (message4 = ((k97) ga7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = o97Var8.r;
                                    }
                                    if (ga7Var32.r.f.size() > 0 && (message3 = ((k97) ga7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = o97Var8.r;
                                    }
                                    ga7Var32.i();
                                    ga7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    la7Var3.setOnClickListener(new View.OnClickListener(ga7Var3) { // from class: u97
                        public final /* synthetic */ ga7 b;

                        {
                            this.b = ga7Var3;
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
                            ga7 ga7Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    ga7Var32.d0.d.d = null;
                                    ga7Var32.e.e(false);
                                    ga7Var32.g(false, false);
                                    ga7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    aa7 aa7Var2 = ga7Var32.e;
                                    ma7 ma7Var2 = ga7Var32.d0;
                                    if (ga7Var32.a(null) != null) {
                                        if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                            aub aubVar = aa7Var2.W;
                                            k97 a = ga7Var32.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                            o97 o97Var4 = ma7Var2.d;
                                            int i62 = aa7Var2.u;
                                            o97Var4.e = i62;
                                            int i72 = aa7Var2.v;
                                            o97Var4.f = i72;
                                            o97Var4.d = vv1.b(i62, i72, a);
                                            ma7Var2.b();
                                            ma7Var2.a(true);
                                            break;
                                        } else {
                                            ga7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    aa7 aa7Var3 = ga7Var32.e;
                                    ma7 ma7Var3 = ga7Var32.d0;
                                    o97 o97Var5 = ma7Var3.d;
                                    int i82 = ma7Var3.x;
                                    boolean z72 = ma7Var3.b;
                                    if (o97Var5.d != null && !z72) {
                                        o97Var5.d = null;
                                        aa7Var3.e(false);
                                        ga7Var32.g(false, true);
                                        ga7Var32.l(true);
                                        break;
                                    } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i82).n4.Y1.f()) {
                                        k97 a2 = ga7Var32.a(null);
                                        if (a2 != null) {
                                            if (!aa7Var3.w()) {
                                                o97Var5.e = 0;
                                                int min = Math.min(qh7.s1(i82).n4.Y1.f(), vv1.d(a2));
                                                o97Var5.f = min;
                                                o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                                View b72 = ga7Var32.b();
                                                if (b72 instanceof qd2) {
                                                    aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                                }
                                                if (!z72) {
                                                    ga7Var32.s.getSwipeBack().e(ga7Var32.J);
                                                }
                                                ga7Var32.g(true, true);
                                                break;
                                            } else {
                                                o97Var5.e = aa7Var3.u;
                                                o97Var5.f = aa7Var3.v;
                                                aub aubVar2 = aa7Var3.W;
                                                o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var32.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                                ma7Var3.b();
                                                ma7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ga7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ga7Var32.d0.c(false);
                                    break;
                                case 4:
                                    ga7Var32.d0.c(false);
                                    break;
                                case 5:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 6:
                                    ma7 ma7Var4 = ga7Var32.d0;
                                    if (!ma7Var4.b) {
                                        qt1 qt1Var = (qt1) ma7Var4;
                                        qt1Var.a(true);
                                        gw1 gw1Var = qt1Var.I;
                                        gw1Var.F5 = null;
                                        gw1Var.D5 = null;
                                        gw1Var.x5.f(null, null, gw1Var.l6, null);
                                        gw1Var.D6();
                                        break;
                                    } else {
                                        qt1 qt1Var2 = (qt1) ma7Var4;
                                        qt1Var2.a(true);
                                        gw1 gw1Var2 = qt1Var2.I;
                                        gw1Var2.D5 = null;
                                        gw1Var2.ec(gw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    ga7Var32.d0.c(true);
                                    break;
                                case 8:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 9:
                                    qt1 qt1Var3 = (qt1) ga7Var32.d0;
                                    qt1Var3.a(true);
                                    gw1 gw1Var3 = qt1Var3.I;
                                    gw1Var3.x5.d(null, gw1Var3.l6);
                                    gw1Var3.D6();
                                    break;
                                case 10:
                                    ga7Var32.d0.a(true);
                                    break;
                                case 11:
                                    qt1 qt1Var4 = (qt1) ga7Var32.d0;
                                    qt1Var4.a(true);
                                    gw1 gw1Var4 = qt1Var4.I;
                                    gw1Var4.Y5 = null;
                                    ts1 ts1Var = gw1Var4.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M3 = null;
                                        ts1Var.N3 = false;
                                    }
                                    o97 o97Var6 = gw1Var4.x5;
                                    if (o97Var6 != null) {
                                        i52 = ((e) gw1Var4).currentAccount;
                                        k97 k97Var = gw1Var4.F5;
                                        o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                                    }
                                    gw1Var4.D6();
                                    break;
                                case 12:
                                    o97 o97Var7 = ga7Var32.d0.d;
                                    if (o97Var7.o) {
                                        boolean z8 = !o97Var7.q;
                                        o97Var7.q = z8;
                                        ga7Var32.H.a(z8, true);
                                        ga7Var32.I.a(o97Var7.q, true);
                                        if (ga7Var32.r.e.size() > 0 && (message2 = ((k97) ga7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = o97Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (ga7Var32.r.f.size() > 0 && (message = ((k97) ga7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = o97Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        ga7Var32.i();
                                        ga7Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    o97 o97Var8 = ga7Var32.d0.d;
                                    boolean z11 = o97Var8.r;
                                    o97Var8.r = !z11;
                                    ga7Var32.F.a(z11, true);
                                    if (ga7Var32.r.e.size() > 0 && (message4 = ((k97) ga7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = o97Var8.r;
                                    }
                                    if (ga7Var32.r.f.size() > 0 && (message3 = ((k97) ga7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = o97Var8.r;
                                    }
                                    ga7Var32.i();
                                    ga7Var32.V = true;
                                    break;
                            }
                        }
                    });
                    ga7Var2 = ga7Var3;
                    i2 = ga7Var2.a;
                    if (i2 == 1) {
                    }
                    m = ga7Var2.e.m(context2);
                    ga7Var2.d = m;
                    m.setElevation(ul.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    ga7Var2.addView(m, n0f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ul.p, 0.0f, 0.0f));
                    ga7Var2.e.Q(ga7Var2.f);
                }
            }
        } else {
            if (!uic.h(ma7Var.x).p()) {
                for (int i12 = 0; i12 < o97Var.b.e.size(); i12++) {
                    if (((k97) o97Var.b.e.get(i12)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            la7 la7Var6 = new la7(context, R.raw.name_hide, fg6.M0(o97Var.j ? 2131745005 : 2131745004, null), R.raw.name_show, fg6.M0(o97Var.j ? 2131749056 : 2131749055, null), ma7Var.G);
            this.s.a(la7Var6, n0f.o(-1, 48));
            if (o97Var.g) {
                la7Var = la7Var6;
                la7 la7Var7 = new la7(context, R.raw.caption_hide, fg6.M0(2131745017, null), R.raw.caption_show, fg6.M0(2131749068, null), ma7Var.G);
                la7Var7.a(o97Var.l, false);
                this.s.a(la7Var7, n0f.o(-1, 48));
                la7Var2 = la7Var7;
            } else {
                la7Var = la7Var6;
                la7Var2 = null;
            }
            c8 c8Var9 = new c8(0, ma7Var.G, context, true, false);
            final byte b15 = 7;
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                public final /* synthetic */ ga7 b;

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
                    ga7 ga7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            ga7Var32.d0.d.d = null;
                            ga7Var32.e.e(false);
                            ga7Var32.g(false, false);
                            ga7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            aa7 aa7Var2 = ga7Var32.e;
                            ma7 ma7Var2 = ga7Var32.d0;
                            if (ga7Var32.a(null) != null) {
                                if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                    aub aubVar = aa7Var2.W;
                                    k97 a = ga7Var32.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                    o97 o97Var4 = ma7Var2.d;
                                    int i62 = aa7Var2.u;
                                    o97Var4.e = i62;
                                    int i72 = aa7Var2.v;
                                    o97Var4.f = i72;
                                    o97Var4.d = vv1.b(i62, i72, a);
                                    ma7Var2.b();
                                    ma7Var2.a(true);
                                    break;
                                } else {
                                    ga7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            aa7 aa7Var3 = ga7Var32.e;
                            ma7 ma7Var3 = ga7Var32.d0;
                            o97 o97Var5 = ma7Var3.d;
                            int i82 = ma7Var3.x;
                            boolean z72 = ma7Var3.b;
                            if (o97Var5.d != null && !z72) {
                                o97Var5.d = null;
                                aa7Var3.e(false);
                                ga7Var32.g(false, true);
                                ga7Var32.l(true);
                                break;
                            } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i82).n4.Y1.f()) {
                                k97 a2 = ga7Var32.a(null);
                                if (a2 != null) {
                                    if (!aa7Var3.w()) {
                                        o97Var5.e = 0;
                                        int min = Math.min(qh7.s1(i82).n4.Y1.f(), vv1.d(a2));
                                        o97Var5.f = min;
                                        o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                        View b72 = ga7Var32.b();
                                        if (b72 instanceof qd2) {
                                            aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                        }
                                        if (!z72) {
                                            ga7Var32.s.getSwipeBack().e(ga7Var32.J);
                                        }
                                        ga7Var32.g(true, true);
                                        break;
                                    } else {
                                        o97Var5.e = aa7Var3.u;
                                        o97Var5.f = aa7Var3.v;
                                        aub aubVar2 = aa7Var3.W;
                                        o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var32.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                        ma7Var3.b();
                                        ma7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ga7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ga7Var32.d0.c(false);
                            break;
                        case 4:
                            ga7Var32.d0.c(false);
                            break;
                        case 5:
                            ga7Var32.d0.a(true);
                            break;
                        case 6:
                            ma7 ma7Var4 = ga7Var32.d0;
                            if (!ma7Var4.b) {
                                qt1 qt1Var = (qt1) ma7Var4;
                                qt1Var.a(true);
                                gw1 gw1Var = qt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.D6();
                                break;
                            } else {
                                qt1 qt1Var2 = (qt1) ma7Var4;
                                qt1Var2.a(true);
                                gw1 gw1Var2 = qt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.ec(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            ga7Var32.d0.c(true);
                            break;
                        case 8:
                            ga7Var32.d0.a(true);
                            break;
                        case 9:
                            qt1 qt1Var3 = (qt1) ga7Var32.d0;
                            qt1Var3.a(true);
                            gw1 gw1Var3 = qt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.D6();
                            break;
                        case 10:
                            ga7Var32.d0.a(true);
                            break;
                        case 11:
                            qt1 qt1Var4 = (qt1) ga7Var32.d0;
                            qt1Var4.a(true);
                            gw1 gw1Var4 = qt1Var4.I;
                            gw1Var4.Y5 = null;
                            ts1 ts1Var = gw1Var4.a0;
                            if (ts1Var != null) {
                                ts1Var.M3 = null;
                                ts1Var.N3 = false;
                            }
                            o97 o97Var6 = gw1Var4.x5;
                            if (o97Var6 != null) {
                                i52 = ((e) gw1Var4).currentAccount;
                                k97 k97Var = gw1Var4.F5;
                                o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.D6();
                            break;
                        case 12:
                            o97 o97Var7 = ga7Var32.d0.d;
                            if (o97Var7.o) {
                                boolean z8 = !o97Var7.q;
                                o97Var7.q = z8;
                                ga7Var32.H.a(z8, true);
                                ga7Var32.I.a(o97Var7.q, true);
                                if (ga7Var32.r.e.size() > 0 && (message2 = ((k97) ga7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = o97Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (ga7Var32.r.f.size() > 0 && (message = ((k97) ga7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = o97Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                ga7Var32.i();
                                ga7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            o97 o97Var8 = ga7Var32.d0.d;
                            boolean z11 = o97Var8.r;
                            o97Var8.r = !z11;
                            ga7Var32.F.a(z11, true);
                            if (ga7Var32.r.e.size() > 0 && (message4 = ((k97) ga7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = o97Var8.r;
                            }
                            if (ga7Var32.r.f.size() > 0 && (message3 = ((k97) ga7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = o97Var8.r;
                            }
                            ga7Var32.i();
                            ga7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var9.k(fg6.M0(2131752506, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, n0f.o(-1, 48));
            l8 l8Var4 = new l8(context, ia7Var);
            qwb.i(l8Var4, qwb.K(0.06f, svb.E8), ia7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(l8Var4, n0f.o(-1, 8));
            c8 c8Var10 = new c8(1, ma7Var.G, context, false, false);
            c8Var10.k(fg6.M0(2131754203, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                public final /* synthetic */ ga7 b;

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
                    ga7 ga7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            ga7Var32.d0.d.d = null;
                            ga7Var32.e.e(false);
                            ga7Var32.g(false, false);
                            ga7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            aa7 aa7Var2 = ga7Var32.e;
                            ma7 ma7Var2 = ga7Var32.d0;
                            if (ga7Var32.a(null) != null) {
                                if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                    aub aubVar = aa7Var2.W;
                                    k97 a = ga7Var32.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                    o97 o97Var4 = ma7Var2.d;
                                    int i62 = aa7Var2.u;
                                    o97Var4.e = i62;
                                    int i72 = aa7Var2.v;
                                    o97Var4.f = i72;
                                    o97Var4.d = vv1.b(i62, i72, a);
                                    ma7Var2.b();
                                    ma7Var2.a(true);
                                    break;
                                } else {
                                    ga7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            aa7 aa7Var3 = ga7Var32.e;
                            ma7 ma7Var3 = ga7Var32.d0;
                            o97 o97Var5 = ma7Var3.d;
                            int i82 = ma7Var3.x;
                            boolean z72 = ma7Var3.b;
                            if (o97Var5.d != null && !z72) {
                                o97Var5.d = null;
                                aa7Var3.e(false);
                                ga7Var32.g(false, true);
                                ga7Var32.l(true);
                                break;
                            } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i82).n4.Y1.f()) {
                                k97 a2 = ga7Var32.a(null);
                                if (a2 != null) {
                                    if (!aa7Var3.w()) {
                                        o97Var5.e = 0;
                                        int min = Math.min(qh7.s1(i82).n4.Y1.f(), vv1.d(a2));
                                        o97Var5.f = min;
                                        o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                        View b72 = ga7Var32.b();
                                        if (b72 instanceof qd2) {
                                            aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                        }
                                        if (!z72) {
                                            ga7Var32.s.getSwipeBack().e(ga7Var32.J);
                                        }
                                        ga7Var32.g(true, true);
                                        break;
                                    } else {
                                        o97Var5.e = aa7Var3.u;
                                        o97Var5.f = aa7Var3.v;
                                        aub aubVar2 = aa7Var3.W;
                                        o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var32.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                        ma7Var3.b();
                                        ma7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ga7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ga7Var32.d0.c(false);
                            break;
                        case 4:
                            ga7Var32.d0.c(false);
                            break;
                        case 5:
                            ga7Var32.d0.a(true);
                            break;
                        case 6:
                            ma7 ma7Var4 = ga7Var32.d0;
                            if (!ma7Var4.b) {
                                qt1 qt1Var = (qt1) ma7Var4;
                                qt1Var.a(true);
                                gw1 gw1Var = qt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.D6();
                                break;
                            } else {
                                qt1 qt1Var2 = (qt1) ma7Var4;
                                qt1Var2.a(true);
                                gw1 gw1Var2 = qt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.ec(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            ga7Var32.d0.c(true);
                            break;
                        case 8:
                            ga7Var32.d0.a(true);
                            break;
                        case 9:
                            qt1 qt1Var3 = (qt1) ga7Var32.d0;
                            qt1Var3.a(true);
                            gw1 gw1Var3 = qt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.D6();
                            break;
                        case 10:
                            ga7Var32.d0.a(true);
                            break;
                        case 11:
                            qt1 qt1Var4 = (qt1) ga7Var32.d0;
                            qt1Var4.a(true);
                            gw1 gw1Var4 = qt1Var4.I;
                            gw1Var4.Y5 = null;
                            ts1 ts1Var = gw1Var4.a0;
                            if (ts1Var != null) {
                                ts1Var.M3 = null;
                                ts1Var.N3 = false;
                            }
                            o97 o97Var6 = gw1Var4.x5;
                            if (o97Var6 != null) {
                                i52 = ((e) gw1Var4).currentAccount;
                                k97 k97Var = gw1Var4.F5;
                                o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.D6();
                            break;
                        case 12:
                            o97 o97Var7 = ga7Var32.d0.d;
                            if (o97Var7.o) {
                                boolean z8 = !o97Var7.q;
                                o97Var7.q = z8;
                                ga7Var32.H.a(z8, true);
                                ga7Var32.I.a(o97Var7.q, true);
                                if (ga7Var32.r.e.size() > 0 && (message2 = ((k97) ga7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = o97Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (ga7Var32.r.f.size() > 0 && (message = ((k97) ga7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = o97Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                ga7Var32.i();
                                ga7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            o97 o97Var8 = ga7Var32.d0.d;
                            boolean z11 = o97Var8.r;
                            o97Var8.r = !z11;
                            ga7Var32.F.a(z11, true);
                            if (ga7Var32.r.e.size() > 0 && (message4 = ((k97) ga7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = o97Var8.r;
                            }
                            if (ga7Var32.r.f.size() > 0 && (message3 = ((k97) ga7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = o97Var8.r;
                            }
                            ga7Var32.i();
                            ga7Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, n0f.o(-1, 48));
            c8 c8Var11 = new c8(1, ma7Var.G, context, false, true);
            c8Var11.k(fg6.M0(2131751320, null), R.drawable.msg_delete, null);
            int i13 = svb.q7;
            int i14 = svb.p7;
            c8Var11.c(i13, i14);
            final byte b17 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: u97
                public final /* synthetic */ ga7 b;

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
                    ga7 ga7Var32 = this.b;
                    switch (b62) {
                        case 0:
                            ga7Var32.d0.d.d = null;
                            ga7Var32.e.e(false);
                            ga7Var32.g(false, false);
                            ga7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            aa7 aa7Var2 = ga7Var32.e;
                            ma7 ma7Var2 = ga7Var32.d0;
                            if (ga7Var32.a(null) != null) {
                                if (aa7Var2.v - aa7Var2.u <= qh7.s1(ma7Var2.x).n4.Y1.f()) {
                                    aub aubVar = aa7Var2.W;
                                    k97 a = ga7Var32.a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                                    o97 o97Var4 = ma7Var2.d;
                                    int i62 = aa7Var2.u;
                                    o97Var4.e = i62;
                                    int i72 = aa7Var2.v;
                                    o97Var4.f = i72;
                                    o97Var4.d = vv1.b(i62, i72, a);
                                    ma7Var2.b();
                                    ma7Var2.a(true);
                                    break;
                                } else {
                                    ga7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            aa7 aa7Var3 = ga7Var32.e;
                            ma7 ma7Var3 = ga7Var32.d0;
                            o97 o97Var5 = ma7Var3.d;
                            int i82 = ma7Var3.x;
                            boolean z72 = ma7Var3.b;
                            if (o97Var5.d != null && !z72) {
                                o97Var5.d = null;
                                aa7Var3.e(false);
                                ga7Var32.g(false, true);
                                ga7Var32.l(true);
                                break;
                            } else if (aa7Var3.v - aa7Var3.u <= qh7.s1(i82).n4.Y1.f()) {
                                k97 a2 = ga7Var32.a(null);
                                if (a2 != null) {
                                    if (!aa7Var3.w()) {
                                        o97Var5.e = 0;
                                        int min = Math.min(qh7.s1(i82).n4.Y1.f(), vv1.d(a2));
                                        o97Var5.f = min;
                                        o97Var5.d = vv1.b(o97Var5.e, min, a2);
                                        View b72 = ga7Var32.b();
                                        if (b72 instanceof qd2) {
                                            aa7Var3.Z((qd2) b72, o97Var5.e, o97Var5.f);
                                        }
                                        if (!z72) {
                                            ga7Var32.s.getSwipeBack().e(ga7Var32.J);
                                        }
                                        ga7Var32.g(true, true);
                                        break;
                                    } else {
                                        o97Var5.e = aa7Var3.u;
                                        o97Var5.f = aa7Var3.v;
                                        aub aubVar2 = aa7Var3.W;
                                        o97Var5.d = vv1.b(o97Var5.e, o97Var5.f, ga7Var32.a(aubVar2 != null ? ((qd2) aubVar2).getMessageObject() : null));
                                        ma7Var3.b();
                                        ma7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ga7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ga7Var32.d0.c(false);
                            break;
                        case 4:
                            ga7Var32.d0.c(false);
                            break;
                        case 5:
                            ga7Var32.d0.a(true);
                            break;
                        case 6:
                            ma7 ma7Var4 = ga7Var32.d0;
                            if (!ma7Var4.b) {
                                qt1 qt1Var = (qt1) ma7Var4;
                                qt1Var.a(true);
                                gw1 gw1Var = qt1Var.I;
                                gw1Var.F5 = null;
                                gw1Var.D5 = null;
                                gw1Var.x5.f(null, null, gw1Var.l6, null);
                                gw1Var.D6();
                                break;
                            } else {
                                qt1 qt1Var2 = (qt1) ma7Var4;
                                qt1Var2.a(true);
                                gw1 gw1Var2 = qt1Var2.I;
                                gw1Var2.D5 = null;
                                gw1Var2.ec(gw1Var2.F5);
                                break;
                            }
                        case 7:
                            ga7Var32.d0.c(true);
                            break;
                        case 8:
                            ga7Var32.d0.a(true);
                            break;
                        case 9:
                            qt1 qt1Var3 = (qt1) ga7Var32.d0;
                            qt1Var3.a(true);
                            gw1 gw1Var3 = qt1Var3.I;
                            gw1Var3.x5.d(null, gw1Var3.l6);
                            gw1Var3.D6();
                            break;
                        case 10:
                            ga7Var32.d0.a(true);
                            break;
                        case 11:
                            qt1 qt1Var4 = (qt1) ga7Var32.d0;
                            qt1Var4.a(true);
                            gw1 gw1Var4 = qt1Var4.I;
                            gw1Var4.Y5 = null;
                            ts1 ts1Var = gw1Var4.a0;
                            if (ts1Var != null) {
                                ts1Var.M3 = null;
                                ts1Var.N3 = false;
                            }
                            o97 o97Var6 = gw1Var4.x5;
                            if (o97Var6 != null) {
                                i52 = ((e) gw1Var4).currentAccount;
                                k97 k97Var = gw1Var4.F5;
                                o97Var6.e(i52, null, null, k97Var == gw1Var4.m4 ? null : k97Var, gw1Var4.D5, gw1Var4.H5);
                            }
                            gw1Var4.D6();
                            break;
                        case 12:
                            o97 o97Var7 = ga7Var32.d0.d;
                            if (o97Var7.o) {
                                boolean z8 = !o97Var7.q;
                                o97Var7.q = z8;
                                ga7Var32.H.a(z8, true);
                                ga7Var32.I.a(o97Var7.q, true);
                                if (ga7Var32.r.e.size() > 0 && (message2 = ((k97) ga7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = o97Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (ga7Var32.r.f.size() > 0 && (message = ((k97) ga7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = o97Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                ga7Var32.i();
                                ga7Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            o97 o97Var8 = ga7Var32.d0.d;
                            boolean z11 = o97Var8.r;
                            o97Var8.r = !z11;
                            ga7Var32.F.a(z11, true);
                            if (ga7Var32.r.e.size() > 0 && (message4 = ((k97) ga7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = o97Var8.r;
                            }
                            if (ga7Var32.r.f.size() > 0 && (message3 = ((k97) ga7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = o97Var8.r;
                            }
                            ga7Var32.i();
                            ga7Var32.V = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i14);
            this.s.a(c8Var11, n0f.o(-1, 48));
            la7 la7Var8 = la7Var;
            la7Var8.a(o97Var.k, false);
            la7 la7Var9 = la7Var2;
            ga7 ga7Var4 = this;
            la7Var8.setOnClickListener(new y97(this, z, context, la7Var9, la7Var8, (byte) 0));
            ga7Var = ga7Var4;
            if (la7Var9 != null) {
                la7Var9.setOnClickListener(new j05(ga7Var4, la7Var9, la7Var8, (byte) 8));
                ga7Var = ga7Var4;
            }
        }
        context2 = context;
        ga7Var2 = ga7Var;
        i2 = ga7Var2.a;
        if (i2 == 1) {
        }
        m = ga7Var2.e.m(context2);
        ga7Var2.d = m;
        m.setElevation(ul.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        ga7Var2.addView(m, n0f.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ul.p, 0.0f, 0.0f));
        ga7Var2.e.Q(ga7Var2.f);
    }

    public final k97 a(k97 k97Var) {
        f97 f97Var;
        o97 o97Var = this.d0.d;
        m97 m97Var = o97Var.a;
        if (m97Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = m97Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (f97Var = (f97) o97Var.a.d.valueAt(0)) == null) {
            return (k97) o97Var.a.e.get(0);
        }
        if (f97Var.i) {
            if (k97Var != null) {
                return k97Var;
            }
            vv1 vv1Var = o97Var.d;
            if (vv1Var != null) {
                return vv1Var.a;
            }
        }
        return f97Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        k97 a = a(null);
        if (a != null) {
            while (true) {
                xu xuVar = this.f;
                if (i >= xuVar.getChildCount()) {
                    break;
                }
                childAt = xuVar.getChildAt(i);
                yo5 yo5Var = (yo5) childAt;
                i = (yo5Var.getMessageObject() == null || !(yo5Var.getMessageObject() == a || yo5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final f97 c(k97 k97Var) {
        if (k97Var.d1() == 0) {
            return null;
        }
        f97 f97Var = (f97) this.r.d.get(k97Var.d1());
        if (f97Var == null || (f97Var.d.size() > 1 && f97Var.d(k97Var) != null)) {
            return f97Var;
        }
        return null;
    }

    public final boolean d(qd2 qd2Var) {
        k97 a;
        if (qd2Var == null || qd2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return qd2Var.getMessageObject() == a || qd2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ca1 ca1Var = this.b;
        t97 t97Var = this.c;
        if (z) {
            t97Var.setTranslationY(0.0f);
            ca1Var.invalidateOutline();
            ca1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            t97Var.setTranslationY(i);
            ca1Var.invalidateOutline();
            ca1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ca1Var.getMeasuredHeight()) - ul.M(2.0f));
        }
        float x = ca1Var.getX();
        eub eubVar = this.d;
        eubVar.setTranslationX(x);
        eubVar.setTranslationY(ca1Var.getY());
    }

    public final void f() {
        ma7 ma7Var = this.d0;
        new h41(ma7Var, ma7Var.G).I(R.raw.error, fg6.M0(2131746112, null), fg6.M0(2131746111, null)).j();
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
        z97 z97Var = this.x;
        z97 z97Var2 = this.w;
        if (!z2) {
            if (z97Var2 != null) {
                z97Var2.setAlpha(!z ? 1.0f : 0.0f);
                z97Var2.setVisibility(!z ? 0 : 4);
            }
            if (z97Var != null) {
                z97Var.setAlpha(z ? 1.0f : 0.0f);
                z97Var.setVisibility(z ? 0 : 4);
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
        if (z97Var2 != null) {
            z97Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(z97Var2, (Property<z97, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (z97Var != null) {
            z97Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(z97Var, (Property<z97, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.setInterpolator(n63.h);
        this.Q.addListener(new oi4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(qd2 qd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            o97 o97Var = this.d0.d;
            if (!o97Var.n && (uRLSpan = o97Var.w) != null && (webPage = o97Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                qd2Var.q3(uRLSpan);
                return;
            }
        }
        qd2Var.q3(null);
    }

    public final void i() {
        int i;
        ma7 ma7Var = this.d0;
        o97 o97Var = ma7Var.d;
        ca7 ca7Var = this.h;
        if (ca7Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            k97 k97Var = (k97) this.r.f.get(i2);
            k97Var.M1 = true;
            k97Var.h2 = ma7Var.a;
            boolean z = o97Var.k;
            TLRPC.Message message = k97Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                k97Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                k97Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = o97Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = k97Var.k.media;
                        messageMedia2.webpage = o97Var.v;
                        boolean z2 = o97Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        k97Var.y = null;
                        k97Var.o0();
                        k97Var.p0 = null;
                        k97Var.q0 = null;
                        k97Var.n0 = null;
                        k97Var.o0 = null;
                        k97Var.r0(true);
                        k97Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (o97Var.l) {
                k97Var.z = null;
            } else {
                k97Var.k0();
            }
            if (k97Var.T3()) {
                n97 n97Var = (n97) k97Var.k.media;
                n97Var.results.total_voters = o97Var.l ? 0 : n97Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !o97Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            ca7Var.U((f97) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        ma7 ma7Var = this.d0;
        boolean z = ma7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        xu xuVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(ul.M(8.0f) + xuVar.getMeasuredWidth());
        } else {
            int measuredHeight = xuVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < xuVar.getChildCount(); i3++) {
                View childAt = xuVar.getChildAt(i3);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            m97 m97Var = this.r;
            if (m97Var == null || i2 == 0 || i2 > m97Var.f.size()) {
                this.S = 0;
            } else {
                int d = f10.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((xuVar.getMeasuredHeight() - this.S) + d) - ((int) ((((ul.q.y - (Build.VERSION.SDK_INT >= 35 ? ul.n : 0)) * 0.8f) - this.a0) - ul.M(8.0f))), this.S);
            }
            float y = iq1.y(getMeasuredHeight() - ul.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - ul.M(8.0f)), 2.0f, ul.M(8.0f)) - this.S;
            this.T = y;
            if (y > ul.M(8.0f)) {
                this.T = ul.M(8.0f);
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
        ValueAnimator valueAnimator = ma7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ma7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v97
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                ga7 ga7Var = ga7.this;
                int i5 = (int) ((ga7Var.S * floatValue) + (i * f3));
                ga7Var.U = i5;
                ga7Var.e((ga7Var.T * floatValue) + (f * f3), i5);
            }
        });
        ma7Var.h.setDuration(250L);
        ma7Var.h.setInterpolator(uc2.V);
        ma7Var.h.addListener(new xw4((Object) this, (byte) 22));
        ul.f3(ma7Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        k97 k97Var;
        ma7 ma7Var = this.d0;
        o97 o97Var = ma7Var.d;
        if (this.a == 0) {
            aa7 aa7Var = this.e;
            if (aa7Var.v - aa7Var.u <= qh7.s1(ma7Var.x).n4.Y1.f()) {
                aub aubVar = aa7Var.W;
                k97 a = a(aubVar != null ? ((qd2) aubVar).getMessageObject() : null);
                if (o97Var.d != null && aa7Var.w()) {
                    o97Var.e = aa7Var.u;
                    o97Var.f = aa7Var.v;
                    if (a != null) {
                        vv1 vv1Var = o97Var.d;
                        if (vv1Var.m || (k97Var = vv1Var.a) == null || k97Var.f1() != a.f1()) {
                            o97Var.d = vv1.b(o97Var.e, o97Var.f, a);
                            ma7Var.b();
                        }
                    }
                }
                aa7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        ma7 ma7Var = this.d0;
        TLRPC.User user = ma7Var.n;
        o97 o97Var = ma7Var.d;
        TLRPC.Chat chat = ma7Var.r;
        t97 t97Var = this.c;
        int i = this.a;
        if (i == 1) {
            m97 m97Var = o97Var.b;
            t97Var.b(fg6.G(m97Var == null ? 0 : m97Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            t97Var.a(!o97Var.h ? o97Var.m ? user != null ? fg6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, nx2.m(0, user.first_name, user.last_name)) : (!se2.T(chat) || chat.megagroup) ? fg6.M0(2131750530, null) : fg6.M0(2131750531, null) : user != null ? fg6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, nx2.m(0, user.first_name, user.last_name)) : (!se2.T(chat) || chat.megagroup) ? fg6.M0(2131750533, null) : fg6.M0(2131750534, null) : !o97Var.k ? user != null ? fg6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, nx2.m(0, user.first_name, user.last_name)) : (!se2.T(chat) || chat.megagroup) ? fg6.M0(2131750530, null) : fg6.M0(2131750531, null) : user != null ? fg6.a0("ForwardPreviewSendersNameHidden", null, 2131750535, nx2.m(0, user.first_name, user.last_name)) : (!se2.T(chat) || chat.megagroup) ? fg6.M0(2131750533, null) : fg6.M0(2131750534, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    t97Var.b(fg6.M0(2131748292, null), z);
                    t97Var.a(fg6.M0(2131748293, null), z);
                    return;
                }
                return;
            }
            if (o97Var.d == null || !o97Var.a.j) {
                t97Var.b(fg6.M0(2131748289, null), z);
                t97Var.a(o97Var.a.j ? fg6.M0(2131748290, null) : "", z);
            } else {
                t97Var.b(fg6.M0(2131746557, null), z);
                t97Var.a(fg6.M0(2131746556, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            ul.e0(this.f, new cm3(this, (byte) 28));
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
        ma7 ma7Var = this.d0;
        ma7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = ma7Var.w;
        ca1 ca1Var = this.b;
        if (z2) {
            ca1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).topMargin = ul.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).bottomMargin = ul.M(8.0f);
            ca1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(ul.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ca1Var.getLayoutParams()).bottomMargin = 0;
            ca1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - ul.M(6.0f)) - this.a0;
            if (ca1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ca1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ca1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ca1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                k97 k97Var = (k97) this.r.f.get(i4);
                k97Var.d2 = ma7Var.w ? ca1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - ul.M(16.0f);
                k97Var.S1 = false;
                k97Var.M1 = true;
                bs bsVar = this.n;
                if (bsVar != null) {
                    bsVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
