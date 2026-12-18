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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ph7 extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final c8 H;
    public final uh7 I;
    public final FrameLayout J;
    public final uh7 K;
    public final uh7 L;
    public final int M;
    public final p97 N;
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
    public final bb1 b;
    public boolean b0;
    public final ch7 c;
    public boolean c0;
    public final v4c d;
    public int d0;
    public final jh7 e;
    public int e0;
    public final ev f;
    public boolean f0;
    public final /* synthetic */ vh7 g0;
    public final lh7 h;
    public final ks n;
    public wg7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final ih7 w;
    public final ih7 x;
    public final c8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06d1  */
    /* JADX WARN: Type inference failed for: r11v9, types: [android.view.View, org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r2v54, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v55, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v60, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v61, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r2v62, types: [android.view.View, c8] */
    /* JADX WARN: Type inference failed for: r34v0, types: [android.view.KeyEvent$Callback, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, ph7] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, android.view.ViewGroup, bb1, l4b] */
    /* JADX WARN: Type inference failed for: r3v6, types: [jn0] */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ph7(vh7 vh7Var, Context context, int i) {
        super(r5);
        yg7 yg7Var;
        Context context2;
        ph7 ph7Var;
        boolean z;
        uh7 uh7Var;
        uh7 uh7Var2;
        ViewOutlineProvider viewOutlineProvider;
        ph7 ph7Var2;
        int i2;
        v4c m;
        ?? r12;
        LinearLayout linearLayout;
        yg7 yg7Var2;
        boolean z2;
        Context context3 = context;
        this.g0 = vh7Var;
        byte b = 1;
        this.O = true;
        this.P = -1;
        this.Q = -1;
        final byte b2 = 0;
        this.R = false;
        this.U = new Rect();
        this.b0 = false;
        this.f0 = true;
        this.N = new p97((Object) context3, (byte) 23);
        this.a = i;
        byte b3 = 10;
        setOnTouchListener(new c7(this, (byte) 10));
        ?? bb1Var = new bb1((byte) 6, context3, this);
        this.b = bb1Var;
        rh7 rh7Var = vh7Var.J;
        boolean z3 = vh7Var.b;
        yg7 yg7Var3 = vh7Var.d;
        Drawable m2 = ((xw1) rh7Var).m();
        if (((xw1) rh7Var).f == null) {
            int i3 = j6c.a;
        }
        bb1Var.O(m2);
        bb1Var.setOccupyStatusBar(false);
        bb1Var.setOutlineProvider(new bn0(this, (byte) 7));
        bb1Var.setClipToOutline(true);
        bb1Var.setElevation(cm.M(4.0f));
        ch7 ch7Var = new ch7(context3, rh7Var);
        this.c = ch7Var;
        m7c.h(j6c.m8, rh7Var, ch7Var);
        jh7 jh7Var = new jh7(this);
        this.e = jh7Var;
        jh7Var.D = new vt1(this, b);
        byte b4 = 27;
        ev evVar = new ev(this, context3, rh7Var, b4);
        this.f = evVar;
        lh7 lh7Var = new lh7(this, evVar, rh7Var);
        this.h = lh7Var;
        evVar.setItemAnimator(lh7Var);
        evVar.setOnScrollListener(new gs2(this, b4));
        evVar.setOnItemClickListener(new mh7(this));
        ks ksVar = new ks(this, (byte) 5);
        this.n = ksVar;
        evVar.setAdapter(ksVar);
        evVar.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
        ag7 ag7Var = new ag7(this, b);
        ag7Var.O = new ws0(this, b3);
        evVar.setClipToPadding(false);
        evVar.setLayoutManager(ag7Var);
        evVar.i(new bt1((byte) 9));
        bb1Var.addView(evVar);
        addView(bb1Var, zdf.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        bb1Var.addView(ch7Var, zdf.c(-2.0f, -1));
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, rh7Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new gh7(this, b));
        hn0 c = vh7Var.K.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(pfe.k(rh7Var));
        c.r(cm.M(8.0f));
        c.W.e = true;
        c.s(cm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, zdf.c(-2.0f, -2));
        if (i == 0) {
            wg7 wg7Var = yg7Var3.a;
            boolean z4 = yg7Var3.s;
            if (wg7Var != null) {
                if (!wg7Var.j || yg7Var3.i) {
                    r12 = 0;
                    yg7Var = yg7Var3;
                } else {
                    LinearLayout k = le9.k(context3, 1);
                    if (z3) {
                        linearLayout = k;
                        yg7Var2 = yg7Var3;
                        z2 = true;
                    } else {
                        ?? r9 = k;
                        yg7Var2 = yg7Var3;
                        c8 c8Var = new c8(0, vh7Var.J, context3, true, false);
                        c8Var.k(on6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                        c8Var.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                            public final /* synthetic */ ph7 b;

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
                                byte b5 = b2;
                                ph7 ph7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        ph7Var3.g0.d.d = null;
                                        ph7Var3.e.e(false);
                                        ph7Var3.g(false, false);
                                        ph7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        jh7 jh7Var2 = ph7Var3.e;
                                        vh7 vh7Var2 = ph7Var3.g0;
                                        if (ph7Var3.a(null) != null) {
                                            if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                                r4c r4cVar = jh7Var2.W;
                                                ug7 a = ph7Var3.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                                yg7 yg7Var4 = vh7Var2.d;
                                                int i5 = jh7Var2.u;
                                                yg7Var4.e = i5;
                                                int i6 = jh7Var2.v;
                                                yg7Var4.f = i6;
                                                yg7Var4.d = ow1.b(i5, i6, a);
                                                vh7Var2.b();
                                                vh7Var2.a(true);
                                                break;
                                            } else {
                                                ph7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        jh7 jh7Var3 = ph7Var3.e;
                                        vh7 vh7Var3 = ph7Var3.g0;
                                        yg7 yg7Var5 = vh7Var3.d;
                                        int i7 = vh7Var3.x;
                                        boolean z5 = vh7Var3.b;
                                        if (yg7Var5.d != null && !z5) {
                                            yg7Var5.d = null;
                                            jh7Var3.e(false);
                                            ph7Var3.g(false, true);
                                            ph7Var3.l(true);
                                            break;
                                        } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i7).q4.X1.f()) {
                                            ug7 a2 = ph7Var3.a(null);
                                            if (a2 != null) {
                                                if (!jh7Var3.w()) {
                                                    yg7Var5.e = 0;
                                                    int min = Math.min(ep7.s1(i7).q4.X1.f(), ow1.d(a2));
                                                    yg7Var5.f = min;
                                                    yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                    View b6 = ph7Var3.b();
                                                    if (b6 instanceof bf2) {
                                                        jh7Var3.Z((bf2) b6, yg7Var5.e, yg7Var5.f);
                                                    }
                                                    if (!z5) {
                                                        ph7Var3.s.getSwipeBack().e(ph7Var3.M);
                                                    }
                                                    ph7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    yg7Var5.e = jh7Var3.u;
                                                    yg7Var5.f = jh7Var3.v;
                                                    r4c r4cVar2 = jh7Var3.W;
                                                    yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var3.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                    vh7Var3.b();
                                                    vh7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ph7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ph7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        ph7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        ph7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        vh7 vh7Var4 = ph7Var3.g0;
                                        if (!vh7Var4.b) {
                                            ju1 ju1Var = (ju1) vh7Var4;
                                            ju1Var.a(true);
                                            zw1 zw1Var = ju1Var.L;
                                            zw1Var.I5 = null;
                                            zw1Var.G5 = null;
                                            zw1Var.A5.f(null, null, zw1Var.o6, null);
                                            zw1Var.J6();
                                            break;
                                        } else {
                                            ju1 ju1Var2 = (ju1) vh7Var4;
                                            ju1Var2.a(true);
                                            zw1 zw1Var2 = ju1Var2.L;
                                            zw1Var2.G5 = null;
                                            zw1Var2.jc(zw1Var2.I5);
                                            break;
                                        }
                                    case 7:
                                        ph7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        ph7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        ju1 ju1Var3 = (ju1) ph7Var3.g0;
                                        ju1Var3.a(true);
                                        zw1 zw1Var3 = ju1Var3.L;
                                        zw1Var3.A5.d(null, zw1Var3.o6);
                                        zw1Var3.J6();
                                        break;
                                    case 10:
                                        ph7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        ju1 ju1Var4 = (ju1) ph7Var3.g0;
                                        ju1Var4.a(true);
                                        zw1 zw1Var4 = ju1Var4.L;
                                        zw1Var4.b6 = null;
                                        ot1 ot1Var = zw1Var4.d0;
                                        if (ot1Var != null) {
                                            ot1Var.P3 = null;
                                            ot1Var.Q3 = false;
                                        }
                                        yg7 yg7Var6 = zw1Var4.A5;
                                        if (yg7Var6 != null) {
                                            i4 = ((e) zw1Var4).currentAccount;
                                            ug7 ug7Var = zw1Var4.I5;
                                            yg7Var6.e(i4, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                        }
                                        zw1Var4.J6();
                                        break;
                                    case 12:
                                        yg7 yg7Var7 = ph7Var3.g0.d;
                                        if (yg7Var7.o) {
                                            boolean z6 = !yg7Var7.q;
                                            yg7Var7.q = z6;
                                            ph7Var3.K.a(z6, true);
                                            ph7Var3.L.a(yg7Var7.q, true);
                                            if (ph7Var3.r.e.size() > 0 && (message2 = ((ug7) ph7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = yg7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (ph7Var3.r.f.size() > 0 && (message = ((ug7) ph7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = yg7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            ph7Var3.i();
                                            ph7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        yg7 yg7Var8 = ph7Var3.g0.d;
                                        boolean z9 = yg7Var8.r;
                                        yg7Var8.r = !z9;
                                        ph7Var3.I.a(z9, true);
                                        if (ph7Var3.r.e.size() > 0 && (message4 = ((ug7) ph7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = yg7Var8.r;
                                        }
                                        if (ph7Var3.r.f.size() > 0 && (message3 = ((ug7) ph7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = yg7Var8.r;
                                        }
                                        ph7Var3.i();
                                        ph7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var, zdf.o(-1, 48));
                        l8 l8Var = new l8(context3, rh7Var);
                        m7c.i(l8Var, m7c.K(0.06f, j6c.y8), rh7Var);
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        r9.addView(l8Var, zdf.o(-1, 8));
                        c8 c8Var2 = new c8(0, vh7Var.J, context3, false, true);
                        c8Var2.k(on6.M0(2131746036, null), R.drawable.menu_quote_specific, null);
                        z2 = true;
                        final boolean z5 = true ? 1 : 0;
                        c8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                            public final /* synthetic */ ph7 b;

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
                                byte b5 = z5;
                                ph7 ph7Var3 = this.b;
                                switch (b5) {
                                    case 0:
                                        ph7Var3.g0.d.d = null;
                                        ph7Var3.e.e(false);
                                        ph7Var3.g(false, false);
                                        ph7Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        jh7 jh7Var2 = ph7Var3.e;
                                        vh7 vh7Var2 = ph7Var3.g0;
                                        if (ph7Var3.a(null) != null) {
                                            if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                                r4c r4cVar = jh7Var2.W;
                                                ug7 a = ph7Var3.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                                yg7 yg7Var4 = vh7Var2.d;
                                                int i5 = jh7Var2.u;
                                                yg7Var4.e = i5;
                                                int i6 = jh7Var2.v;
                                                yg7Var4.f = i6;
                                                yg7Var4.d = ow1.b(i5, i6, a);
                                                vh7Var2.b();
                                                vh7Var2.a(true);
                                                break;
                                            } else {
                                                ph7Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        jh7 jh7Var3 = ph7Var3.e;
                                        vh7 vh7Var3 = ph7Var3.g0;
                                        yg7 yg7Var5 = vh7Var3.d;
                                        int i7 = vh7Var3.x;
                                        boolean z52 = vh7Var3.b;
                                        if (yg7Var5.d != null && !z52) {
                                            yg7Var5.d = null;
                                            jh7Var3.e(false);
                                            ph7Var3.g(false, true);
                                            ph7Var3.l(true);
                                            break;
                                        } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i7).q4.X1.f()) {
                                            ug7 a2 = ph7Var3.a(null);
                                            if (a2 != null) {
                                                if (!jh7Var3.w()) {
                                                    yg7Var5.e = 0;
                                                    int min = Math.min(ep7.s1(i7).q4.X1.f(), ow1.d(a2));
                                                    yg7Var5.f = min;
                                                    yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                    View b6 = ph7Var3.b();
                                                    if (b6 instanceof bf2) {
                                                        jh7Var3.Z((bf2) b6, yg7Var5.e, yg7Var5.f);
                                                    }
                                                    if (!z52) {
                                                        ph7Var3.s.getSwipeBack().e(ph7Var3.M);
                                                    }
                                                    ph7Var3.g(true, true);
                                                    break;
                                                } else {
                                                    yg7Var5.e = jh7Var3.u;
                                                    yg7Var5.f = jh7Var3.v;
                                                    r4c r4cVar2 = jh7Var3.W;
                                                    yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var3.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                    vh7Var3.b();
                                                    vh7Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ph7Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        ph7Var3.g0.c(false);
                                        break;
                                    case 4:
                                        ph7Var3.g0.c(false);
                                        break;
                                    case 5:
                                        ph7Var3.g0.a(true);
                                        break;
                                    case 6:
                                        vh7 vh7Var4 = ph7Var3.g0;
                                        if (!vh7Var4.b) {
                                            ju1 ju1Var = (ju1) vh7Var4;
                                            ju1Var.a(true);
                                            zw1 zw1Var = ju1Var.L;
                                            zw1Var.I5 = null;
                                            zw1Var.G5 = null;
                                            zw1Var.A5.f(null, null, zw1Var.o6, null);
                                            zw1Var.J6();
                                            break;
                                        } else {
                                            ju1 ju1Var2 = (ju1) vh7Var4;
                                            ju1Var2.a(true);
                                            zw1 zw1Var2 = ju1Var2.L;
                                            zw1Var2.G5 = null;
                                            zw1Var2.jc(zw1Var2.I5);
                                            break;
                                        }
                                    case 7:
                                        ph7Var3.g0.c(true);
                                        break;
                                    case 8:
                                        ph7Var3.g0.a(true);
                                        break;
                                    case 9:
                                        ju1 ju1Var3 = (ju1) ph7Var3.g0;
                                        ju1Var3.a(true);
                                        zw1 zw1Var3 = ju1Var3.L;
                                        zw1Var3.A5.d(null, zw1Var3.o6);
                                        zw1Var3.J6();
                                        break;
                                    case 10:
                                        ph7Var3.g0.a(true);
                                        break;
                                    case 11:
                                        ju1 ju1Var4 = (ju1) ph7Var3.g0;
                                        ju1Var4.a(true);
                                        zw1 zw1Var4 = ju1Var4.L;
                                        zw1Var4.b6 = null;
                                        ot1 ot1Var = zw1Var4.d0;
                                        if (ot1Var != null) {
                                            ot1Var.P3 = null;
                                            ot1Var.Q3 = false;
                                        }
                                        yg7 yg7Var6 = zw1Var4.A5;
                                        if (yg7Var6 != null) {
                                            i4 = ((e) zw1Var4).currentAccount;
                                            ug7 ug7Var = zw1Var4.I5;
                                            yg7Var6.e(i4, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                        }
                                        zw1Var4.J6();
                                        break;
                                    case 12:
                                        yg7 yg7Var7 = ph7Var3.g0.d;
                                        if (yg7Var7.o) {
                                            boolean z6 = !yg7Var7.q;
                                            yg7Var7.q = z6;
                                            ph7Var3.K.a(z6, true);
                                            ph7Var3.L.a(yg7Var7.q, true);
                                            if (ph7Var3.r.e.size() > 0 && (message2 = ((ug7) ph7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z7 = yg7Var7.q;
                                                messageMedia2.force_small_media = z7;
                                                messageMedia2.force_large_media = !z7;
                                            }
                                            if (ph7Var3.r.f.size() > 0 && (message = ((ug7) ph7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z8 = yg7Var7.q;
                                                messageMedia.force_small_media = z8;
                                                messageMedia.force_large_media = !z8;
                                            }
                                            ph7Var3.i();
                                            ph7Var3.b0 = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        yg7 yg7Var8 = ph7Var3.g0.d;
                                        boolean z9 = yg7Var8.r;
                                        yg7Var8.r = !z9;
                                        ph7Var3.I.a(z9, true);
                                        if (ph7Var3.r.e.size() > 0 && (message4 = ((ug7) ph7Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = yg7Var8.r;
                                        }
                                        if (ph7Var3.r.f.size() > 0 && (message3 = ((ug7) ph7Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = yg7Var8.r;
                                        }
                                        ph7Var3.i();
                                        ph7Var3.b0 = true;
                                        break;
                                }
                            }
                        });
                        r9.addView(c8Var2, zdf.o(-1, 48));
                        linearLayout = r9;
                    }
                    this.M = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z2);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    r12 = 0;
                    ih7 ih7Var = new ih7(context, 1, true, false, vh7Var.J, (byte) 0);
                    this.w = ih7Var;
                    ih7Var.k(on6.M0(z3 ? 2131746036 : 2131745251, null), R.drawable.menu_select_quote, null);
                    ih7 ih7Var2 = new ih7(context, 1, true, false, vh7Var.J, (byte) 1);
                    context3 = context;
                    this.x = ih7Var2;
                    ih7Var2.k(on6.M0(2131752031, null), R.drawable.menu_quote_delete, null);
                    int i4 = j6c.C5;
                    w2a V = j6c.V(j6c.u0(i4, rh7Var), 6, 0);
                    i7c M = m7c.M(i4);
                    frameLayout.setBackground(V);
                    m7c.j(frameLayout, V, null, M, rh7Var);
                    final byte b5 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                        public final /* synthetic */ ph7 b;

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
                            byte b52 = b5;
                            ph7 ph7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    ph7Var3.g0.d.d = null;
                                    ph7Var3.e.e(false);
                                    ph7Var3.g(false, false);
                                    ph7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jh7 jh7Var2 = ph7Var3.e;
                                    vh7 vh7Var2 = ph7Var3.g0;
                                    if (ph7Var3.a(null) != null) {
                                        if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                            r4c r4cVar = jh7Var2.W;
                                            ug7 a = ph7Var3.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                            yg7 yg7Var4 = vh7Var2.d;
                                            int i5 = jh7Var2.u;
                                            yg7Var4.e = i5;
                                            int i6 = jh7Var2.v;
                                            yg7Var4.f = i6;
                                            yg7Var4.d = ow1.b(i5, i6, a);
                                            vh7Var2.b();
                                            vh7Var2.a(true);
                                            break;
                                        } else {
                                            ph7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jh7 jh7Var3 = ph7Var3.e;
                                    vh7 vh7Var3 = ph7Var3.g0;
                                    yg7 yg7Var5 = vh7Var3.d;
                                    int i7 = vh7Var3.x;
                                    boolean z52 = vh7Var3.b;
                                    if (yg7Var5.d != null && !z52) {
                                        yg7Var5.d = null;
                                        jh7Var3.e(false);
                                        ph7Var3.g(false, true);
                                        ph7Var3.l(true);
                                        break;
                                    } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i7).q4.X1.f()) {
                                        ug7 a2 = ph7Var3.a(null);
                                        if (a2 != null) {
                                            if (!jh7Var3.w()) {
                                                yg7Var5.e = 0;
                                                int min = Math.min(ep7.s1(i7).q4.X1.f(), ow1.d(a2));
                                                yg7Var5.f = min;
                                                yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                View b6 = ph7Var3.b();
                                                if (b6 instanceof bf2) {
                                                    jh7Var3.Z((bf2) b6, yg7Var5.e, yg7Var5.f);
                                                }
                                                if (!z52) {
                                                    ph7Var3.s.getSwipeBack().e(ph7Var3.M);
                                                }
                                                ph7Var3.g(true, true);
                                                break;
                                            } else {
                                                yg7Var5.e = jh7Var3.u;
                                                yg7Var5.f = jh7Var3.v;
                                                r4c r4cVar2 = jh7Var3.W;
                                                yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var3.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                vh7Var3.b();
                                                vh7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ph7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ph7Var3.g0.c(false);
                                    break;
                                case 4:
                                    ph7Var3.g0.c(false);
                                    break;
                                case 5:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 6:
                                    vh7 vh7Var4 = ph7Var3.g0;
                                    if (!vh7Var4.b) {
                                        ju1 ju1Var = (ju1) vh7Var4;
                                        ju1Var.a(true);
                                        zw1 zw1Var = ju1Var.L;
                                        zw1Var.I5 = null;
                                        zw1Var.G5 = null;
                                        zw1Var.A5.f(null, null, zw1Var.o6, null);
                                        zw1Var.J6();
                                        break;
                                    } else {
                                        ju1 ju1Var2 = (ju1) vh7Var4;
                                        ju1Var2.a(true);
                                        zw1 zw1Var2 = ju1Var2.L;
                                        zw1Var2.G5 = null;
                                        zw1Var2.jc(zw1Var2.I5);
                                        break;
                                    }
                                case 7:
                                    ph7Var3.g0.c(true);
                                    break;
                                case 8:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 9:
                                    ju1 ju1Var3 = (ju1) ph7Var3.g0;
                                    ju1Var3.a(true);
                                    zw1 zw1Var3 = ju1Var3.L;
                                    zw1Var3.A5.d(null, zw1Var3.o6);
                                    zw1Var3.J6();
                                    break;
                                case 10:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 11:
                                    ju1 ju1Var4 = (ju1) ph7Var3.g0;
                                    ju1Var4.a(true);
                                    zw1 zw1Var4 = ju1Var4.L;
                                    zw1Var4.b6 = null;
                                    ot1 ot1Var = zw1Var4.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P3 = null;
                                        ot1Var.Q3 = false;
                                    }
                                    yg7 yg7Var6 = zw1Var4.A5;
                                    if (yg7Var6 != null) {
                                        i42 = ((e) zw1Var4).currentAccount;
                                        ug7 ug7Var = zw1Var4.I5;
                                        yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                    }
                                    zw1Var4.J6();
                                    break;
                                case 12:
                                    yg7 yg7Var7 = ph7Var3.g0.d;
                                    if (yg7Var7.o) {
                                        boolean z6 = !yg7Var7.q;
                                        yg7Var7.q = z6;
                                        ph7Var3.K.a(z6, true);
                                        ph7Var3.L.a(yg7Var7.q, true);
                                        if (ph7Var3.r.e.size() > 0 && (message2 = ((ug7) ph7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = yg7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ph7Var3.r.f.size() > 0 && (message = ((ug7) ph7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = yg7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ph7Var3.i();
                                        ph7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    yg7 yg7Var8 = ph7Var3.g0.d;
                                    boolean z9 = yg7Var8.r;
                                    yg7Var8.r = !z9;
                                    ph7Var3.I.a(z9, true);
                                    if (ph7Var3.r.e.size() > 0 && (message4 = ((ug7) ph7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = yg7Var8.r;
                                    }
                                    if (ph7Var3.r.f.size() > 0 && (message3 = ((ug7) ph7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = yg7Var8.r;
                                    }
                                    ph7Var3.i();
                                    ph7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout.addView(ih7Var, zdf.c(48.0f, -1));
                    frameLayout.addView(ih7Var2, zdf.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, zdf.o(-1, 48));
                    yg7Var = yg7Var2;
                }
                if (!yg7Var.t && !z4 && !yg7Var.u) {
                    ?? frameLayout2 = new FrameLayout(context3);
                    ?? c8Var3 = new c8(1, vh7Var.J, context3, false, false);
                    this.y = c8Var3;
                    c8Var3.k(on6.M0(2131745857, r12), R.drawable.msg_forward_replace, r12);
                    final byte b6 = 3;
                    c8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                        public final /* synthetic */ ph7 b;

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
                            byte b52 = b6;
                            ph7 ph7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    ph7Var3.g0.d.d = null;
                                    ph7Var3.e.e(false);
                                    ph7Var3.g(false, false);
                                    ph7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jh7 jh7Var2 = ph7Var3.e;
                                    vh7 vh7Var2 = ph7Var3.g0;
                                    if (ph7Var3.a(null) != null) {
                                        if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                            r4c r4cVar = jh7Var2.W;
                                            ug7 a = ph7Var3.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                            yg7 yg7Var4 = vh7Var2.d;
                                            int i5 = jh7Var2.u;
                                            yg7Var4.e = i5;
                                            int i6 = jh7Var2.v;
                                            yg7Var4.f = i6;
                                            yg7Var4.d = ow1.b(i5, i6, a);
                                            vh7Var2.b();
                                            vh7Var2.a(true);
                                            break;
                                        } else {
                                            ph7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jh7 jh7Var3 = ph7Var3.e;
                                    vh7 vh7Var3 = ph7Var3.g0;
                                    yg7 yg7Var5 = vh7Var3.d;
                                    int i7 = vh7Var3.x;
                                    boolean z52 = vh7Var3.b;
                                    if (yg7Var5.d != null && !z52) {
                                        yg7Var5.d = null;
                                        jh7Var3.e(false);
                                        ph7Var3.g(false, true);
                                        ph7Var3.l(true);
                                        break;
                                    } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i7).q4.X1.f()) {
                                        ug7 a2 = ph7Var3.a(null);
                                        if (a2 != null) {
                                            if (!jh7Var3.w()) {
                                                yg7Var5.e = 0;
                                                int min = Math.min(ep7.s1(i7).q4.X1.f(), ow1.d(a2));
                                                yg7Var5.f = min;
                                                yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                View b62 = ph7Var3.b();
                                                if (b62 instanceof bf2) {
                                                    jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                                }
                                                if (!z52) {
                                                    ph7Var3.s.getSwipeBack().e(ph7Var3.M);
                                                }
                                                ph7Var3.g(true, true);
                                                break;
                                            } else {
                                                yg7Var5.e = jh7Var3.u;
                                                yg7Var5.f = jh7Var3.v;
                                                r4c r4cVar2 = jh7Var3.W;
                                                yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var3.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                vh7Var3.b();
                                                vh7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ph7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ph7Var3.g0.c(false);
                                    break;
                                case 4:
                                    ph7Var3.g0.c(false);
                                    break;
                                case 5:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 6:
                                    vh7 vh7Var4 = ph7Var3.g0;
                                    if (!vh7Var4.b) {
                                        ju1 ju1Var = (ju1) vh7Var4;
                                        ju1Var.a(true);
                                        zw1 zw1Var = ju1Var.L;
                                        zw1Var.I5 = null;
                                        zw1Var.G5 = null;
                                        zw1Var.A5.f(null, null, zw1Var.o6, null);
                                        zw1Var.J6();
                                        break;
                                    } else {
                                        ju1 ju1Var2 = (ju1) vh7Var4;
                                        ju1Var2.a(true);
                                        zw1 zw1Var2 = ju1Var2.L;
                                        zw1Var2.G5 = null;
                                        zw1Var2.jc(zw1Var2.I5);
                                        break;
                                    }
                                case 7:
                                    ph7Var3.g0.c(true);
                                    break;
                                case 8:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 9:
                                    ju1 ju1Var3 = (ju1) ph7Var3.g0;
                                    ju1Var3.a(true);
                                    zw1 zw1Var3 = ju1Var3.L;
                                    zw1Var3.A5.d(null, zw1Var3.o6);
                                    zw1Var3.J6();
                                    break;
                                case 10:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 11:
                                    ju1 ju1Var4 = (ju1) ph7Var3.g0;
                                    ju1Var4.a(true);
                                    zw1 zw1Var4 = ju1Var4.L;
                                    zw1Var4.b6 = null;
                                    ot1 ot1Var = zw1Var4.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P3 = null;
                                        ot1Var.Q3 = false;
                                    }
                                    yg7 yg7Var6 = zw1Var4.A5;
                                    if (yg7Var6 != null) {
                                        i42 = ((e) zw1Var4).currentAccount;
                                        ug7 ug7Var = zw1Var4.I5;
                                        yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                    }
                                    zw1Var4.J6();
                                    break;
                                case 12:
                                    yg7 yg7Var7 = ph7Var3.g0.d;
                                    if (yg7Var7.o) {
                                        boolean z6 = !yg7Var7.q;
                                        yg7Var7.q = z6;
                                        ph7Var3.K.a(z6, true);
                                        ph7Var3.L.a(yg7Var7.q, true);
                                        if (ph7Var3.r.e.size() > 0 && (message2 = ((ug7) ph7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = yg7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ph7Var3.r.f.size() > 0 && (message = ((ug7) ph7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = yg7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ph7Var3.i();
                                        ph7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    yg7 yg7Var8 = ph7Var3.g0.d;
                                    boolean z9 = yg7Var8.r;
                                    yg7Var8.r = !z9;
                                    ph7Var3.I.a(z9, true);
                                    if (ph7Var3.r.e.size() > 0 && (message4 = ((ug7) ph7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = yg7Var8.r;
                                    }
                                    if (ph7Var3.r.f.size() > 0 && (message3 = ((ug7) ph7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = yg7Var8.r;
                                    }
                                    ph7Var3.i();
                                    ph7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    ?? c8Var4 = new c8(1, vh7Var.J, context3, false, false);
                    this.H = c8Var4;
                    c8Var4.k(on6.M0(2131746034, r12), R.drawable.msg_forward_replace, r12);
                    final byte b7 = 4;
                    c8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                        public final /* synthetic */ ph7 b;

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
                            byte b52 = b7;
                            ph7 ph7Var3 = this.b;
                            switch (b52) {
                                case 0:
                                    ph7Var3.g0.d.d = null;
                                    ph7Var3.e.e(false);
                                    ph7Var3.g(false, false);
                                    ph7Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jh7 jh7Var2 = ph7Var3.e;
                                    vh7 vh7Var2 = ph7Var3.g0;
                                    if (ph7Var3.a(null) != null) {
                                        if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                            r4c r4cVar = jh7Var2.W;
                                            ug7 a = ph7Var3.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                            yg7 yg7Var4 = vh7Var2.d;
                                            int i5 = jh7Var2.u;
                                            yg7Var4.e = i5;
                                            int i6 = jh7Var2.v;
                                            yg7Var4.f = i6;
                                            yg7Var4.d = ow1.b(i5, i6, a);
                                            vh7Var2.b();
                                            vh7Var2.a(true);
                                            break;
                                        } else {
                                            ph7Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jh7 jh7Var3 = ph7Var3.e;
                                    vh7 vh7Var3 = ph7Var3.g0;
                                    yg7 yg7Var5 = vh7Var3.d;
                                    int i7 = vh7Var3.x;
                                    boolean z52 = vh7Var3.b;
                                    if (yg7Var5.d != null && !z52) {
                                        yg7Var5.d = null;
                                        jh7Var3.e(false);
                                        ph7Var3.g(false, true);
                                        ph7Var3.l(true);
                                        break;
                                    } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i7).q4.X1.f()) {
                                        ug7 a2 = ph7Var3.a(null);
                                        if (a2 != null) {
                                            if (!jh7Var3.w()) {
                                                yg7Var5.e = 0;
                                                int min = Math.min(ep7.s1(i7).q4.X1.f(), ow1.d(a2));
                                                yg7Var5.f = min;
                                                yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                View b62 = ph7Var3.b();
                                                if (b62 instanceof bf2) {
                                                    jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                                }
                                                if (!z52) {
                                                    ph7Var3.s.getSwipeBack().e(ph7Var3.M);
                                                }
                                                ph7Var3.g(true, true);
                                                break;
                                            } else {
                                                yg7Var5.e = jh7Var3.u;
                                                yg7Var5.f = jh7Var3.v;
                                                r4c r4cVar2 = jh7Var3.W;
                                                yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var3.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                vh7Var3.b();
                                                vh7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ph7Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ph7Var3.g0.c(false);
                                    break;
                                case 4:
                                    ph7Var3.g0.c(false);
                                    break;
                                case 5:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 6:
                                    vh7 vh7Var4 = ph7Var3.g0;
                                    if (!vh7Var4.b) {
                                        ju1 ju1Var = (ju1) vh7Var4;
                                        ju1Var.a(true);
                                        zw1 zw1Var = ju1Var.L;
                                        zw1Var.I5 = null;
                                        zw1Var.G5 = null;
                                        zw1Var.A5.f(null, null, zw1Var.o6, null);
                                        zw1Var.J6();
                                        break;
                                    } else {
                                        ju1 ju1Var2 = (ju1) vh7Var4;
                                        ju1Var2.a(true);
                                        zw1 zw1Var2 = ju1Var2.L;
                                        zw1Var2.G5 = null;
                                        zw1Var2.jc(zw1Var2.I5);
                                        break;
                                    }
                                case 7:
                                    ph7Var3.g0.c(true);
                                    break;
                                case 8:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 9:
                                    ju1 ju1Var3 = (ju1) ph7Var3.g0;
                                    ju1Var3.a(true);
                                    zw1 zw1Var3 = ju1Var3.L;
                                    zw1Var3.A5.d(null, zw1Var3.o6);
                                    zw1Var3.J6();
                                    break;
                                case 10:
                                    ph7Var3.g0.a(true);
                                    break;
                                case 11:
                                    ju1 ju1Var4 = (ju1) ph7Var3.g0;
                                    ju1Var4.a(true);
                                    zw1 zw1Var4 = ju1Var4.L;
                                    zw1Var4.b6 = null;
                                    ot1 ot1Var = zw1Var4.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P3 = null;
                                        ot1Var.Q3 = false;
                                    }
                                    yg7 yg7Var6 = zw1Var4.A5;
                                    if (yg7Var6 != null) {
                                        i42 = ((e) zw1Var4).currentAccount;
                                        ug7 ug7Var = zw1Var4.I5;
                                        yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                    }
                                    zw1Var4.J6();
                                    break;
                                case 12:
                                    yg7 yg7Var7 = ph7Var3.g0.d;
                                    if (yg7Var7.o) {
                                        boolean z6 = !yg7Var7.q;
                                        yg7Var7.q = z6;
                                        ph7Var3.K.a(z6, true);
                                        ph7Var3.L.a(yg7Var7.q, true);
                                        if (ph7Var3.r.e.size() > 0 && (message2 = ((ug7) ph7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = yg7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ph7Var3.r.f.size() > 0 && (message = ((ug7) ph7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = yg7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ph7Var3.i();
                                        ph7Var3.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    yg7 yg7Var8 = ph7Var3.g0.d;
                                    boolean z9 = yg7Var8.r;
                                    yg7Var8.r = !z9;
                                    ph7Var3.I.a(z9, true);
                                    if (ph7Var3.r.e.size() > 0 && (message4 = ((ug7) ph7Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = yg7Var8.r;
                                    }
                                    if (ph7Var3.r.f.size() > 0 && (message3 = ((ug7) ph7Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = yg7Var8.r;
                                    }
                                    ph7Var3.i();
                                    ph7Var3.b0 = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(c8Var4, zdf.c(48.0f, -1));
                    frameLayout2.addView(c8Var3, zdf.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, zdf.o(-1, 48));
                }
                if (!z4 && !yg7Var.u) {
                    l8 l8Var2 = new l8(context3, rh7Var);
                    m7c.i(l8Var2, m7c.K(0.06f, j6c.y8), rh7Var);
                    l8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var2, zdf.o(-1, 8));
                }
                g(yg7Var.d != null, false);
                ?? c8Var5 = new c8(1, vh7Var.J, context3, false, false);
                c8Var5.k(on6.M0(2131754203, r12), R.drawable.msg_select, r12);
                final byte b8 = 5;
                c8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                    public final /* synthetic */ ph7 b;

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
                        byte b52 = b8;
                        ph7 ph7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                ph7Var3.g0.d.d = null;
                                ph7Var3.e.e(false);
                                ph7Var3.g(false, false);
                                ph7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                jh7 jh7Var2 = ph7Var3.e;
                                vh7 vh7Var2 = ph7Var3.g0;
                                if (ph7Var3.a(null) != null) {
                                    if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                        r4c r4cVar = jh7Var2.W;
                                        ug7 a = ph7Var3.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                        yg7 yg7Var4 = vh7Var2.d;
                                        int i5 = jh7Var2.u;
                                        yg7Var4.e = i5;
                                        int i6 = jh7Var2.v;
                                        yg7Var4.f = i6;
                                        yg7Var4.d = ow1.b(i5, i6, a);
                                        vh7Var2.b();
                                        vh7Var2.a(true);
                                        break;
                                    } else {
                                        ph7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                jh7 jh7Var3 = ph7Var3.e;
                                vh7 vh7Var3 = ph7Var3.g0;
                                yg7 yg7Var5 = vh7Var3.d;
                                int i7 = vh7Var3.x;
                                boolean z52 = vh7Var3.b;
                                if (yg7Var5.d != null && !z52) {
                                    yg7Var5.d = null;
                                    jh7Var3.e(false);
                                    ph7Var3.g(false, true);
                                    ph7Var3.l(true);
                                    break;
                                } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i7).q4.X1.f()) {
                                    ug7 a2 = ph7Var3.a(null);
                                    if (a2 != null) {
                                        if (!jh7Var3.w()) {
                                            yg7Var5.e = 0;
                                            int min = Math.min(ep7.s1(i7).q4.X1.f(), ow1.d(a2));
                                            yg7Var5.f = min;
                                            yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                            View b62 = ph7Var3.b();
                                            if (b62 instanceof bf2) {
                                                jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                            }
                                            if (!z52) {
                                                ph7Var3.s.getSwipeBack().e(ph7Var3.M);
                                            }
                                            ph7Var3.g(true, true);
                                            break;
                                        } else {
                                            yg7Var5.e = jh7Var3.u;
                                            yg7Var5.f = jh7Var3.v;
                                            r4c r4cVar2 = jh7Var3.W;
                                            yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var3.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                            vh7Var3.b();
                                            vh7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    ph7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                ph7Var3.g0.c(false);
                                break;
                            case 4:
                                ph7Var3.g0.c(false);
                                break;
                            case 5:
                                ph7Var3.g0.a(true);
                                break;
                            case 6:
                                vh7 vh7Var4 = ph7Var3.g0;
                                if (!vh7Var4.b) {
                                    ju1 ju1Var = (ju1) vh7Var4;
                                    ju1Var.a(true);
                                    zw1 zw1Var = ju1Var.L;
                                    zw1Var.I5 = null;
                                    zw1Var.G5 = null;
                                    zw1Var.A5.f(null, null, zw1Var.o6, null);
                                    zw1Var.J6();
                                    break;
                                } else {
                                    ju1 ju1Var2 = (ju1) vh7Var4;
                                    ju1Var2.a(true);
                                    zw1 zw1Var2 = ju1Var2.L;
                                    zw1Var2.G5 = null;
                                    zw1Var2.jc(zw1Var2.I5);
                                    break;
                                }
                            case 7:
                                ph7Var3.g0.c(true);
                                break;
                            case 8:
                                ph7Var3.g0.a(true);
                                break;
                            case 9:
                                ju1 ju1Var3 = (ju1) ph7Var3.g0;
                                ju1Var3.a(true);
                                zw1 zw1Var3 = ju1Var3.L;
                                zw1Var3.A5.d(null, zw1Var3.o6);
                                zw1Var3.J6();
                                break;
                            case 10:
                                ph7Var3.g0.a(true);
                                break;
                            case 11:
                                ju1 ju1Var4 = (ju1) ph7Var3.g0;
                                ju1Var4.a(true);
                                zw1 zw1Var4 = ju1Var4.L;
                                zw1Var4.b6 = null;
                                ot1 ot1Var = zw1Var4.d0;
                                if (ot1Var != null) {
                                    ot1Var.P3 = null;
                                    ot1Var.Q3 = false;
                                }
                                yg7 yg7Var6 = zw1Var4.A5;
                                if (yg7Var6 != null) {
                                    i42 = ((e) zw1Var4).currentAccount;
                                    ug7 ug7Var = zw1Var4.I5;
                                    yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                }
                                zw1Var4.J6();
                                break;
                            case 12:
                                yg7 yg7Var7 = ph7Var3.g0.d;
                                if (yg7Var7.o) {
                                    boolean z6 = !yg7Var7.q;
                                    yg7Var7.q = z6;
                                    ph7Var3.K.a(z6, true);
                                    ph7Var3.L.a(yg7Var7.q, true);
                                    if (ph7Var3.r.e.size() > 0 && (message2 = ((ug7) ph7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = yg7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (ph7Var3.r.f.size() > 0 && (message = ((ug7) ph7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = yg7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    ph7Var3.i();
                                    ph7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                yg7 yg7Var8 = ph7Var3.g0.d;
                                boolean z9 = yg7Var8.r;
                                yg7Var8.r = !z9;
                                ph7Var3.I.a(z9, true);
                                if (ph7Var3.r.e.size() > 0 && (message4 = ((ug7) ph7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = yg7Var8.r;
                                }
                                if (ph7Var3.r.f.size() > 0 && (message3 = ((ug7) ph7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = yg7Var8.r;
                                }
                                ph7Var3.i();
                                ph7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var5, zdf.o(-1, 48));
                ?? c8Var6 = new c8(1, vh7Var.J, context, false, true);
                c8Var6.k(on6.M0(z3 ? 2131751319 : 2131751318, r12), R.drawable.msg_delete, r12);
                int i5 = j6c.k7;
                int i6 = j6c.j7;
                c8Var6.c(i5, i6);
                c8Var6.i(0.12f, i6);
                final byte b9 = 6;
                c8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                    public final /* synthetic */ ph7 b;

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
                        byte b52 = b9;
                        ph7 ph7Var3 = this.b;
                        switch (b52) {
                            case 0:
                                ph7Var3.g0.d.d = null;
                                ph7Var3.e.e(false);
                                ph7Var3.g(false, false);
                                ph7Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                jh7 jh7Var2 = ph7Var3.e;
                                vh7 vh7Var2 = ph7Var3.g0;
                                if (ph7Var3.a(null) != null) {
                                    if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                        r4c r4cVar = jh7Var2.W;
                                        ug7 a = ph7Var3.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                        yg7 yg7Var4 = vh7Var2.d;
                                        int i52 = jh7Var2.u;
                                        yg7Var4.e = i52;
                                        int i62 = jh7Var2.v;
                                        yg7Var4.f = i62;
                                        yg7Var4.d = ow1.b(i52, i62, a);
                                        vh7Var2.b();
                                        vh7Var2.a(true);
                                        break;
                                    } else {
                                        ph7Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                jh7 jh7Var3 = ph7Var3.e;
                                vh7 vh7Var3 = ph7Var3.g0;
                                yg7 yg7Var5 = vh7Var3.d;
                                int i7 = vh7Var3.x;
                                boolean z52 = vh7Var3.b;
                                if (yg7Var5.d != null && !z52) {
                                    yg7Var5.d = null;
                                    jh7Var3.e(false);
                                    ph7Var3.g(false, true);
                                    ph7Var3.l(true);
                                    break;
                                } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i7).q4.X1.f()) {
                                    ug7 a2 = ph7Var3.a(null);
                                    if (a2 != null) {
                                        if (!jh7Var3.w()) {
                                            yg7Var5.e = 0;
                                            int min = Math.min(ep7.s1(i7).q4.X1.f(), ow1.d(a2));
                                            yg7Var5.f = min;
                                            yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                            View b62 = ph7Var3.b();
                                            if (b62 instanceof bf2) {
                                                jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                            }
                                            if (!z52) {
                                                ph7Var3.s.getSwipeBack().e(ph7Var3.M);
                                            }
                                            ph7Var3.g(true, true);
                                            break;
                                        } else {
                                            yg7Var5.e = jh7Var3.u;
                                            yg7Var5.f = jh7Var3.v;
                                            r4c r4cVar2 = jh7Var3.W;
                                            yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var3.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                            vh7Var3.b();
                                            vh7Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    ph7Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                ph7Var3.g0.c(false);
                                break;
                            case 4:
                                ph7Var3.g0.c(false);
                                break;
                            case 5:
                                ph7Var3.g0.a(true);
                                break;
                            case 6:
                                vh7 vh7Var4 = ph7Var3.g0;
                                if (!vh7Var4.b) {
                                    ju1 ju1Var = (ju1) vh7Var4;
                                    ju1Var.a(true);
                                    zw1 zw1Var = ju1Var.L;
                                    zw1Var.I5 = null;
                                    zw1Var.G5 = null;
                                    zw1Var.A5.f(null, null, zw1Var.o6, null);
                                    zw1Var.J6();
                                    break;
                                } else {
                                    ju1 ju1Var2 = (ju1) vh7Var4;
                                    ju1Var2.a(true);
                                    zw1 zw1Var2 = ju1Var2.L;
                                    zw1Var2.G5 = null;
                                    zw1Var2.jc(zw1Var2.I5);
                                    break;
                                }
                            case 7:
                                ph7Var3.g0.c(true);
                                break;
                            case 8:
                                ph7Var3.g0.a(true);
                                break;
                            case 9:
                                ju1 ju1Var3 = (ju1) ph7Var3.g0;
                                ju1Var3.a(true);
                                zw1 zw1Var3 = ju1Var3.L;
                                zw1Var3.A5.d(null, zw1Var3.o6);
                                zw1Var3.J6();
                                break;
                            case 10:
                                ph7Var3.g0.a(true);
                                break;
                            case 11:
                                ju1 ju1Var4 = (ju1) ph7Var3.g0;
                                ju1Var4.a(true);
                                zw1 zw1Var4 = ju1Var4.L;
                                zw1Var4.b6 = null;
                                ot1 ot1Var = zw1Var4.d0;
                                if (ot1Var != null) {
                                    ot1Var.P3 = null;
                                    ot1Var.Q3 = false;
                                }
                                yg7 yg7Var6 = zw1Var4.A5;
                                if (yg7Var6 != null) {
                                    i42 = ((e) zw1Var4).currentAccount;
                                    ug7 ug7Var = zw1Var4.I5;
                                    yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                }
                                zw1Var4.J6();
                                break;
                            case 12:
                                yg7 yg7Var7 = ph7Var3.g0.d;
                                if (yg7Var7.o) {
                                    boolean z6 = !yg7Var7.q;
                                    yg7Var7.q = z6;
                                    ph7Var3.K.a(z6, true);
                                    ph7Var3.L.a(yg7Var7.q, true);
                                    if (ph7Var3.r.e.size() > 0 && (message2 = ((ug7) ph7Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z7 = yg7Var7.q;
                                        messageMedia2.force_small_media = z7;
                                        messageMedia2.force_large_media = !z7;
                                    }
                                    if (ph7Var3.r.f.size() > 0 && (message = ((ug7) ph7Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z8 = yg7Var7.q;
                                        messageMedia.force_small_media = z8;
                                        messageMedia.force_large_media = !z8;
                                    }
                                    ph7Var3.i();
                                    ph7Var3.b0 = true;
                                    break;
                                }
                                break;
                            default:
                                yg7 yg7Var8 = ph7Var3.g0.d;
                                boolean z9 = yg7Var8.r;
                                yg7Var8.r = !z9;
                                ph7Var3.I.a(z9, true);
                                if (ph7Var3.r.e.size() > 0 && (message4 = ((ug7) ph7Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = yg7Var8.r;
                                }
                                if (ph7Var3.r.f.size() > 0 && (message3 = ((ug7) ph7Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = yg7Var8.r;
                                }
                                ph7Var3.i();
                                ph7Var3.b0 = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var6, zdf.o(-1, 48));
                context2 = context;
                ph7Var2 = this;
                viewOutlineProvider = r12;
                i2 = ph7Var2.a;
                if (i2 == 1) {
                    ph7Var2.r = yg7Var.b;
                } else if (i2 == 0) {
                    ph7Var2.r = yg7Var.a;
                } else if (i2 == 2) {
                    ph7Var2.r = yg7Var.c;
                }
                m = ph7Var2.e.m(context2);
                ph7Var2.d = m;
                m.setElevation(cm.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                ph7Var2.addView(m, zdf.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cm.p, 0.0f, 0.0f));
                ph7Var2.e.Q(ph7Var2.f);
            }
        }
        yg7Var = yg7Var3;
        if (i != 1 || yg7Var.b == null) {
            final ph7 ph7Var3 = this;
            ph7Var = ph7Var3;
            if (i == 2) {
                ph7Var = ph7Var3;
                if (yg7Var.c != null) {
                    uh7 uh7Var3 = new uh7(context, R.raw.position_below, on6.M0(2131748609, null), R.raw.position_above, on6.M0(2131748605, null), vh7Var.J);
                    ph7Var3.I = uh7Var3;
                    uh7Var3.a(!yg7Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(uh7Var3, zdf.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    ph7Var3.J = frameLayout3;
                    int i7 = j6c.C5;
                    w2a V2 = j6c.V(j6c.u0(i7, rh7Var), 0, 0);
                    i7c M2 = m7c.M(i7);
                    frameLayout3.setBackground(V2);
                    m7c.j(frameLayout3, V2, null, M2, rh7Var);
                    uh7 uh7Var4 = new uh7(context, R.raw.media_shrink, on6.M0(2131748581, null), R.raw.media_enlarge, on6.M0(2131748580, null), vh7Var.J);
                    ph7Var3.K = uh7Var4;
                    uh7Var4.setBackground(null);
                    uh7Var4.setVisibility(yg7Var.p ? 4 : 0);
                    frameLayout3.addView(uh7Var4, zdf.o(-1, 48));
                    uh7 uh7Var5 = new uh7(context, R.raw.media_shrink, on6.M0(2131748567, null), R.raw.media_enlarge, on6.M0(2131748566, null), vh7Var.J);
                    ph7Var3.L = uh7Var5;
                    uh7Var5.setBackground(null);
                    uh7Var5.setVisibility(!yg7Var.p ? 4 : 0);
                    frameLayout3.setAlpha(yg7Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(uh7Var5, zdf.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, zdf.o(-1, 48));
                    frameLayout3.setVisibility((!yg7Var.n || yg7Var.o) ? 0 : 8);
                    uh7Var4.a(yg7Var.q, false);
                    uh7Var5.a(yg7Var.q, false);
                    l8 l8Var3 = new l8(context, rh7Var);
                    m7c.i(l8Var3, m7c.K(0.06f, j6c.y8), rh7Var);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var3, zdf.o(-1, 8));
                    c8 c8Var7 = new c8(1, vh7Var.J, context, false, false);
                    c8Var7.k(on6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b10 = 10;
                    c8Var7.setOnClickListener(new View.OnClickListener(ph7Var3) { // from class: dh7
                        public final /* synthetic */ ph7 b;

                        {
                            this.b = ph7Var3;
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
                            byte b52 = b10;
                            ph7 ph7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    ph7Var32.g0.d.d = null;
                                    ph7Var32.e.e(false);
                                    ph7Var32.g(false, false);
                                    ph7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jh7 jh7Var2 = ph7Var32.e;
                                    vh7 vh7Var2 = ph7Var32.g0;
                                    if (ph7Var32.a(null) != null) {
                                        if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                            r4c r4cVar = jh7Var2.W;
                                            ug7 a = ph7Var32.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                            yg7 yg7Var4 = vh7Var2.d;
                                            int i52 = jh7Var2.u;
                                            yg7Var4.e = i52;
                                            int i62 = jh7Var2.v;
                                            yg7Var4.f = i62;
                                            yg7Var4.d = ow1.b(i52, i62, a);
                                            vh7Var2.b();
                                            vh7Var2.a(true);
                                            break;
                                        } else {
                                            ph7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jh7 jh7Var3 = ph7Var32.e;
                                    vh7 vh7Var3 = ph7Var32.g0;
                                    yg7 yg7Var5 = vh7Var3.d;
                                    int i72 = vh7Var3.x;
                                    boolean z52 = vh7Var3.b;
                                    if (yg7Var5.d != null && !z52) {
                                        yg7Var5.d = null;
                                        jh7Var3.e(false);
                                        ph7Var32.g(false, true);
                                        ph7Var32.l(true);
                                        break;
                                    } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i72).q4.X1.f()) {
                                        ug7 a2 = ph7Var32.a(null);
                                        if (a2 != null) {
                                            if (!jh7Var3.w()) {
                                                yg7Var5.e = 0;
                                                int min = Math.min(ep7.s1(i72).q4.X1.f(), ow1.d(a2));
                                                yg7Var5.f = min;
                                                yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                View b62 = ph7Var32.b();
                                                if (b62 instanceof bf2) {
                                                    jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                                }
                                                if (!z52) {
                                                    ph7Var32.s.getSwipeBack().e(ph7Var32.M);
                                                }
                                                ph7Var32.g(true, true);
                                                break;
                                            } else {
                                                yg7Var5.e = jh7Var3.u;
                                                yg7Var5.f = jh7Var3.v;
                                                r4c r4cVar2 = jh7Var3.W;
                                                yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var32.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                vh7Var3.b();
                                                vh7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ph7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ph7Var32.g0.c(false);
                                    break;
                                case 4:
                                    ph7Var32.g0.c(false);
                                    break;
                                case 5:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 6:
                                    vh7 vh7Var4 = ph7Var32.g0;
                                    if (!vh7Var4.b) {
                                        ju1 ju1Var = (ju1) vh7Var4;
                                        ju1Var.a(true);
                                        zw1 zw1Var = ju1Var.L;
                                        zw1Var.I5 = null;
                                        zw1Var.G5 = null;
                                        zw1Var.A5.f(null, null, zw1Var.o6, null);
                                        zw1Var.J6();
                                        break;
                                    } else {
                                        ju1 ju1Var2 = (ju1) vh7Var4;
                                        ju1Var2.a(true);
                                        zw1 zw1Var2 = ju1Var2.L;
                                        zw1Var2.G5 = null;
                                        zw1Var2.jc(zw1Var2.I5);
                                        break;
                                    }
                                case 7:
                                    ph7Var32.g0.c(true);
                                    break;
                                case 8:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 9:
                                    ju1 ju1Var3 = (ju1) ph7Var32.g0;
                                    ju1Var3.a(true);
                                    zw1 zw1Var3 = ju1Var3.L;
                                    zw1Var3.A5.d(null, zw1Var3.o6);
                                    zw1Var3.J6();
                                    break;
                                case 10:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 11:
                                    ju1 ju1Var4 = (ju1) ph7Var32.g0;
                                    ju1Var4.a(true);
                                    zw1 zw1Var4 = ju1Var4.L;
                                    zw1Var4.b6 = null;
                                    ot1 ot1Var = zw1Var4.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P3 = null;
                                        ot1Var.Q3 = false;
                                    }
                                    yg7 yg7Var6 = zw1Var4.A5;
                                    if (yg7Var6 != null) {
                                        i42 = ((e) zw1Var4).currentAccount;
                                        ug7 ug7Var = zw1Var4.I5;
                                        yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                    }
                                    zw1Var4.J6();
                                    break;
                                case 12:
                                    yg7 yg7Var7 = ph7Var32.g0.d;
                                    if (yg7Var7.o) {
                                        boolean z6 = !yg7Var7.q;
                                        yg7Var7.q = z6;
                                        ph7Var32.K.a(z6, true);
                                        ph7Var32.L.a(yg7Var7.q, true);
                                        if (ph7Var32.r.e.size() > 0 && (message2 = ((ug7) ph7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = yg7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ph7Var32.r.f.size() > 0 && (message = ((ug7) ph7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = yg7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ph7Var32.i();
                                        ph7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    yg7 yg7Var8 = ph7Var32.g0.d;
                                    boolean z9 = yg7Var8.r;
                                    yg7Var8.r = !z9;
                                    ph7Var32.I.a(z9, true);
                                    if (ph7Var32.r.e.size() > 0 && (message4 = ((ug7) ph7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = yg7Var8.r;
                                    }
                                    if (ph7Var32.r.f.size() > 0 && (message3 = ((ug7) ph7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = yg7Var8.r;
                                    }
                                    ph7Var32.i();
                                    ph7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var7, zdf.o(-1, 48));
                    c8 c8Var8 = new c8(1, vh7Var.J, context, false, true);
                    context2 = context;
                    c8Var8.k(on6.M0(2131751320, null), R.drawable.msg_delete, null);
                    int i8 = j6c.k7;
                    int i9 = j6c.j7;
                    c8Var8.c(i8, i9);
                    final byte b11 = 11;
                    c8Var8.setOnClickListener(new View.OnClickListener(ph7Var3) { // from class: dh7
                        public final /* synthetic */ ph7 b;

                        {
                            this.b = ph7Var3;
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
                            byte b52 = b11;
                            ph7 ph7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    ph7Var32.g0.d.d = null;
                                    ph7Var32.e.e(false);
                                    ph7Var32.g(false, false);
                                    ph7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jh7 jh7Var2 = ph7Var32.e;
                                    vh7 vh7Var2 = ph7Var32.g0;
                                    if (ph7Var32.a(null) != null) {
                                        if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                            r4c r4cVar = jh7Var2.W;
                                            ug7 a = ph7Var32.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                            yg7 yg7Var4 = vh7Var2.d;
                                            int i52 = jh7Var2.u;
                                            yg7Var4.e = i52;
                                            int i62 = jh7Var2.v;
                                            yg7Var4.f = i62;
                                            yg7Var4.d = ow1.b(i52, i62, a);
                                            vh7Var2.b();
                                            vh7Var2.a(true);
                                            break;
                                        } else {
                                            ph7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jh7 jh7Var3 = ph7Var32.e;
                                    vh7 vh7Var3 = ph7Var32.g0;
                                    yg7 yg7Var5 = vh7Var3.d;
                                    int i72 = vh7Var3.x;
                                    boolean z52 = vh7Var3.b;
                                    if (yg7Var5.d != null && !z52) {
                                        yg7Var5.d = null;
                                        jh7Var3.e(false);
                                        ph7Var32.g(false, true);
                                        ph7Var32.l(true);
                                        break;
                                    } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i72).q4.X1.f()) {
                                        ug7 a2 = ph7Var32.a(null);
                                        if (a2 != null) {
                                            if (!jh7Var3.w()) {
                                                yg7Var5.e = 0;
                                                int min = Math.min(ep7.s1(i72).q4.X1.f(), ow1.d(a2));
                                                yg7Var5.f = min;
                                                yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                View b62 = ph7Var32.b();
                                                if (b62 instanceof bf2) {
                                                    jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                                }
                                                if (!z52) {
                                                    ph7Var32.s.getSwipeBack().e(ph7Var32.M);
                                                }
                                                ph7Var32.g(true, true);
                                                break;
                                            } else {
                                                yg7Var5.e = jh7Var3.u;
                                                yg7Var5.f = jh7Var3.v;
                                                r4c r4cVar2 = jh7Var3.W;
                                                yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var32.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                vh7Var3.b();
                                                vh7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ph7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ph7Var32.g0.c(false);
                                    break;
                                case 4:
                                    ph7Var32.g0.c(false);
                                    break;
                                case 5:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 6:
                                    vh7 vh7Var4 = ph7Var32.g0;
                                    if (!vh7Var4.b) {
                                        ju1 ju1Var = (ju1) vh7Var4;
                                        ju1Var.a(true);
                                        zw1 zw1Var = ju1Var.L;
                                        zw1Var.I5 = null;
                                        zw1Var.G5 = null;
                                        zw1Var.A5.f(null, null, zw1Var.o6, null);
                                        zw1Var.J6();
                                        break;
                                    } else {
                                        ju1 ju1Var2 = (ju1) vh7Var4;
                                        ju1Var2.a(true);
                                        zw1 zw1Var2 = ju1Var2.L;
                                        zw1Var2.G5 = null;
                                        zw1Var2.jc(zw1Var2.I5);
                                        break;
                                    }
                                case 7:
                                    ph7Var32.g0.c(true);
                                    break;
                                case 8:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 9:
                                    ju1 ju1Var3 = (ju1) ph7Var32.g0;
                                    ju1Var3.a(true);
                                    zw1 zw1Var3 = ju1Var3.L;
                                    zw1Var3.A5.d(null, zw1Var3.o6);
                                    zw1Var3.J6();
                                    break;
                                case 10:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 11:
                                    ju1 ju1Var4 = (ju1) ph7Var32.g0;
                                    ju1Var4.a(true);
                                    zw1 zw1Var4 = ju1Var4.L;
                                    zw1Var4.b6 = null;
                                    ot1 ot1Var = zw1Var4.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P3 = null;
                                        ot1Var.Q3 = false;
                                    }
                                    yg7 yg7Var6 = zw1Var4.A5;
                                    if (yg7Var6 != null) {
                                        i42 = ((e) zw1Var4).currentAccount;
                                        ug7 ug7Var = zw1Var4.I5;
                                        yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                    }
                                    zw1Var4.J6();
                                    break;
                                case 12:
                                    yg7 yg7Var7 = ph7Var32.g0.d;
                                    if (yg7Var7.o) {
                                        boolean z6 = !yg7Var7.q;
                                        yg7Var7.q = z6;
                                        ph7Var32.K.a(z6, true);
                                        ph7Var32.L.a(yg7Var7.q, true);
                                        if (ph7Var32.r.e.size() > 0 && (message2 = ((ug7) ph7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = yg7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ph7Var32.r.f.size() > 0 && (message = ((ug7) ph7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = yg7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ph7Var32.i();
                                        ph7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    yg7 yg7Var8 = ph7Var32.g0.d;
                                    boolean z9 = yg7Var8.r;
                                    yg7Var8.r = !z9;
                                    ph7Var32.I.a(z9, true);
                                    if (ph7Var32.r.e.size() > 0 && (message4 = ((ug7) ph7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = yg7Var8.r;
                                    }
                                    if (ph7Var32.r.f.size() > 0 && (message3 = ((ug7) ph7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = yg7Var8.r;
                                    }
                                    ph7Var32.i();
                                    ph7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    c8Var8.i(0.12f, i9);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var8, zdf.o(-1, 48));
                    final byte b12 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(ph7Var3) { // from class: dh7
                        public final /* synthetic */ ph7 b;

                        {
                            this.b = ph7Var3;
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
                            byte b52 = b12;
                            ph7 ph7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    ph7Var32.g0.d.d = null;
                                    ph7Var32.e.e(false);
                                    ph7Var32.g(false, false);
                                    ph7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jh7 jh7Var2 = ph7Var32.e;
                                    vh7 vh7Var2 = ph7Var32.g0;
                                    if (ph7Var32.a(null) != null) {
                                        if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                            r4c r4cVar = jh7Var2.W;
                                            ug7 a = ph7Var32.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                            yg7 yg7Var4 = vh7Var2.d;
                                            int i52 = jh7Var2.u;
                                            yg7Var4.e = i52;
                                            int i62 = jh7Var2.v;
                                            yg7Var4.f = i62;
                                            yg7Var4.d = ow1.b(i52, i62, a);
                                            vh7Var2.b();
                                            vh7Var2.a(true);
                                            break;
                                        } else {
                                            ph7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jh7 jh7Var3 = ph7Var32.e;
                                    vh7 vh7Var3 = ph7Var32.g0;
                                    yg7 yg7Var5 = vh7Var3.d;
                                    int i72 = vh7Var3.x;
                                    boolean z52 = vh7Var3.b;
                                    if (yg7Var5.d != null && !z52) {
                                        yg7Var5.d = null;
                                        jh7Var3.e(false);
                                        ph7Var32.g(false, true);
                                        ph7Var32.l(true);
                                        break;
                                    } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i72).q4.X1.f()) {
                                        ug7 a2 = ph7Var32.a(null);
                                        if (a2 != null) {
                                            if (!jh7Var3.w()) {
                                                yg7Var5.e = 0;
                                                int min = Math.min(ep7.s1(i72).q4.X1.f(), ow1.d(a2));
                                                yg7Var5.f = min;
                                                yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                View b62 = ph7Var32.b();
                                                if (b62 instanceof bf2) {
                                                    jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                                }
                                                if (!z52) {
                                                    ph7Var32.s.getSwipeBack().e(ph7Var32.M);
                                                }
                                                ph7Var32.g(true, true);
                                                break;
                                            } else {
                                                yg7Var5.e = jh7Var3.u;
                                                yg7Var5.f = jh7Var3.v;
                                                r4c r4cVar2 = jh7Var3.W;
                                                yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var32.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                vh7Var3.b();
                                                vh7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ph7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ph7Var32.g0.c(false);
                                    break;
                                case 4:
                                    ph7Var32.g0.c(false);
                                    break;
                                case 5:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 6:
                                    vh7 vh7Var4 = ph7Var32.g0;
                                    if (!vh7Var4.b) {
                                        ju1 ju1Var = (ju1) vh7Var4;
                                        ju1Var.a(true);
                                        zw1 zw1Var = ju1Var.L;
                                        zw1Var.I5 = null;
                                        zw1Var.G5 = null;
                                        zw1Var.A5.f(null, null, zw1Var.o6, null);
                                        zw1Var.J6();
                                        break;
                                    } else {
                                        ju1 ju1Var2 = (ju1) vh7Var4;
                                        ju1Var2.a(true);
                                        zw1 zw1Var2 = ju1Var2.L;
                                        zw1Var2.G5 = null;
                                        zw1Var2.jc(zw1Var2.I5);
                                        break;
                                    }
                                case 7:
                                    ph7Var32.g0.c(true);
                                    break;
                                case 8:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 9:
                                    ju1 ju1Var3 = (ju1) ph7Var32.g0;
                                    ju1Var3.a(true);
                                    zw1 zw1Var3 = ju1Var3.L;
                                    zw1Var3.A5.d(null, zw1Var3.o6);
                                    zw1Var3.J6();
                                    break;
                                case 10:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 11:
                                    ju1 ju1Var4 = (ju1) ph7Var32.g0;
                                    ju1Var4.a(true);
                                    zw1 zw1Var4 = ju1Var4.L;
                                    zw1Var4.b6 = null;
                                    ot1 ot1Var = zw1Var4.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P3 = null;
                                        ot1Var.Q3 = false;
                                    }
                                    yg7 yg7Var6 = zw1Var4.A5;
                                    if (yg7Var6 != null) {
                                        i42 = ((e) zw1Var4).currentAccount;
                                        ug7 ug7Var = zw1Var4.I5;
                                        yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                    }
                                    zw1Var4.J6();
                                    break;
                                case 12:
                                    yg7 yg7Var7 = ph7Var32.g0.d;
                                    if (yg7Var7.o) {
                                        boolean z6 = !yg7Var7.q;
                                        yg7Var7.q = z6;
                                        ph7Var32.K.a(z6, true);
                                        ph7Var32.L.a(yg7Var7.q, true);
                                        if (ph7Var32.r.e.size() > 0 && (message2 = ((ug7) ph7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = yg7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ph7Var32.r.f.size() > 0 && (message = ((ug7) ph7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = yg7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ph7Var32.i();
                                        ph7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    yg7 yg7Var8 = ph7Var32.g0.d;
                                    boolean z9 = yg7Var8.r;
                                    yg7Var8.r = !z9;
                                    ph7Var32.I.a(z9, true);
                                    if (ph7Var32.r.e.size() > 0 && (message4 = ((ug7) ph7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = yg7Var8.r;
                                    }
                                    if (ph7Var32.r.f.size() > 0 && (message3 = ((ug7) ph7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = yg7Var8.r;
                                    }
                                    ph7Var32.i();
                                    ph7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    final byte b13 = 13;
                    uh7Var3.setOnClickListener(new View.OnClickListener(ph7Var3) { // from class: dh7
                        public final /* synthetic */ ph7 b;

                        {
                            this.b = ph7Var3;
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
                            byte b52 = b13;
                            ph7 ph7Var32 = this.b;
                            switch (b52) {
                                case 0:
                                    ph7Var32.g0.d.d = null;
                                    ph7Var32.e.e(false);
                                    ph7Var32.g(false, false);
                                    ph7Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    jh7 jh7Var2 = ph7Var32.e;
                                    vh7 vh7Var2 = ph7Var32.g0;
                                    if (ph7Var32.a(null) != null) {
                                        if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                            r4c r4cVar = jh7Var2.W;
                                            ug7 a = ph7Var32.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                            yg7 yg7Var4 = vh7Var2.d;
                                            int i52 = jh7Var2.u;
                                            yg7Var4.e = i52;
                                            int i62 = jh7Var2.v;
                                            yg7Var4.f = i62;
                                            yg7Var4.d = ow1.b(i52, i62, a);
                                            vh7Var2.b();
                                            vh7Var2.a(true);
                                            break;
                                        } else {
                                            ph7Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    jh7 jh7Var3 = ph7Var32.e;
                                    vh7 vh7Var3 = ph7Var32.g0;
                                    yg7 yg7Var5 = vh7Var3.d;
                                    int i72 = vh7Var3.x;
                                    boolean z52 = vh7Var3.b;
                                    if (yg7Var5.d != null && !z52) {
                                        yg7Var5.d = null;
                                        jh7Var3.e(false);
                                        ph7Var32.g(false, true);
                                        ph7Var32.l(true);
                                        break;
                                    } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i72).q4.X1.f()) {
                                        ug7 a2 = ph7Var32.a(null);
                                        if (a2 != null) {
                                            if (!jh7Var3.w()) {
                                                yg7Var5.e = 0;
                                                int min = Math.min(ep7.s1(i72).q4.X1.f(), ow1.d(a2));
                                                yg7Var5.f = min;
                                                yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                                View b62 = ph7Var32.b();
                                                if (b62 instanceof bf2) {
                                                    jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                                }
                                                if (!z52) {
                                                    ph7Var32.s.getSwipeBack().e(ph7Var32.M);
                                                }
                                                ph7Var32.g(true, true);
                                                break;
                                            } else {
                                                yg7Var5.e = jh7Var3.u;
                                                yg7Var5.f = jh7Var3.v;
                                                r4c r4cVar2 = jh7Var3.W;
                                                yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var32.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                                vh7Var3.b();
                                                vh7Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        ph7Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    ph7Var32.g0.c(false);
                                    break;
                                case 4:
                                    ph7Var32.g0.c(false);
                                    break;
                                case 5:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 6:
                                    vh7 vh7Var4 = ph7Var32.g0;
                                    if (!vh7Var4.b) {
                                        ju1 ju1Var = (ju1) vh7Var4;
                                        ju1Var.a(true);
                                        zw1 zw1Var = ju1Var.L;
                                        zw1Var.I5 = null;
                                        zw1Var.G5 = null;
                                        zw1Var.A5.f(null, null, zw1Var.o6, null);
                                        zw1Var.J6();
                                        break;
                                    } else {
                                        ju1 ju1Var2 = (ju1) vh7Var4;
                                        ju1Var2.a(true);
                                        zw1 zw1Var2 = ju1Var2.L;
                                        zw1Var2.G5 = null;
                                        zw1Var2.jc(zw1Var2.I5);
                                        break;
                                    }
                                case 7:
                                    ph7Var32.g0.c(true);
                                    break;
                                case 8:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 9:
                                    ju1 ju1Var3 = (ju1) ph7Var32.g0;
                                    ju1Var3.a(true);
                                    zw1 zw1Var3 = ju1Var3.L;
                                    zw1Var3.A5.d(null, zw1Var3.o6);
                                    zw1Var3.J6();
                                    break;
                                case 10:
                                    ph7Var32.g0.a(true);
                                    break;
                                case 11:
                                    ju1 ju1Var4 = (ju1) ph7Var32.g0;
                                    ju1Var4.a(true);
                                    zw1 zw1Var4 = ju1Var4.L;
                                    zw1Var4.b6 = null;
                                    ot1 ot1Var = zw1Var4.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P3 = null;
                                        ot1Var.Q3 = false;
                                    }
                                    yg7 yg7Var6 = zw1Var4.A5;
                                    if (yg7Var6 != null) {
                                        i42 = ((e) zw1Var4).currentAccount;
                                        ug7 ug7Var = zw1Var4.I5;
                                        yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                                    }
                                    zw1Var4.J6();
                                    break;
                                case 12:
                                    yg7 yg7Var7 = ph7Var32.g0.d;
                                    if (yg7Var7.o) {
                                        boolean z6 = !yg7Var7.q;
                                        yg7Var7.q = z6;
                                        ph7Var32.K.a(z6, true);
                                        ph7Var32.L.a(yg7Var7.q, true);
                                        if (ph7Var32.r.e.size() > 0 && (message2 = ((ug7) ph7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z7 = yg7Var7.q;
                                            messageMedia2.force_small_media = z7;
                                            messageMedia2.force_large_media = !z7;
                                        }
                                        if (ph7Var32.r.f.size() > 0 && (message = ((ug7) ph7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z8 = yg7Var7.q;
                                            messageMedia.force_small_media = z8;
                                            messageMedia.force_large_media = !z8;
                                        }
                                        ph7Var32.i();
                                        ph7Var32.b0 = true;
                                        break;
                                    }
                                    break;
                                default:
                                    yg7 yg7Var8 = ph7Var32.g0.d;
                                    boolean z9 = yg7Var8.r;
                                    yg7Var8.r = !z9;
                                    ph7Var32.I.a(z9, true);
                                    if (ph7Var32.r.e.size() > 0 && (message4 = ((ug7) ph7Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = yg7Var8.r;
                                    }
                                    if (ph7Var32.r.f.size() > 0 && (message3 = ((ug7) ph7Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = yg7Var8.r;
                                    }
                                    ph7Var32.i();
                                    ph7Var32.b0 = true;
                                    break;
                            }
                        }
                    });
                    ph7Var2 = ph7Var3;
                    viewOutlineProvider = null;
                    i2 = ph7Var2.a;
                    if (i2 == 1) {
                    }
                    m = ph7Var2.e.m(context2);
                    ph7Var2.d = m;
                    m.setElevation(cm.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    ph7Var2.addView(m, zdf.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cm.p, 0.0f, 0.0f));
                    ph7Var2.e.Q(ph7Var2.f);
                }
            }
        } else {
            if (!ztc.h(vh7Var.x).p()) {
                for (int i10 = 0; i10 < yg7Var.b.e.size(); i10++) {
                    if (((ug7) yg7Var.b.e.get(i10)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            final byte b14 = 7;
            uh7 uh7Var6 = new uh7(context, R.raw.name_hide, on6.M0(yg7Var.j ? 2131744930 : 2131744929, null), R.raw.name_show, on6.M0(yg7Var.j ? 2131748994 : 2131748993, null), vh7Var.J);
            this.s.a(uh7Var6, zdf.o(-1, 48));
            if (yg7Var.g) {
                uh7Var = uh7Var6;
                uh7 uh7Var7 = new uh7(context, R.raw.caption_hide, on6.M0(2131744942, null), R.raw.caption_show, on6.M0(2131749006, null), vh7Var.J);
                uh7Var7.a(yg7Var.l, false);
                this.s.a(uh7Var7, zdf.o(-1, 48));
                uh7Var2 = uh7Var7;
            } else {
                uh7Var = uh7Var6;
                uh7Var2 = null;
            }
            c8 c8Var9 = new c8(0, vh7Var.J, context, true, false);
            c8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                public final /* synthetic */ ph7 b;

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
                    byte b52 = b14;
                    ph7 ph7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            ph7Var32.g0.d.d = null;
                            ph7Var32.e.e(false);
                            ph7Var32.g(false, false);
                            ph7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            jh7 jh7Var2 = ph7Var32.e;
                            vh7 vh7Var2 = ph7Var32.g0;
                            if (ph7Var32.a(null) != null) {
                                if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                    r4c r4cVar = jh7Var2.W;
                                    ug7 a = ph7Var32.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                    yg7 yg7Var4 = vh7Var2.d;
                                    int i52 = jh7Var2.u;
                                    yg7Var4.e = i52;
                                    int i62 = jh7Var2.v;
                                    yg7Var4.f = i62;
                                    yg7Var4.d = ow1.b(i52, i62, a);
                                    vh7Var2.b();
                                    vh7Var2.a(true);
                                    break;
                                } else {
                                    ph7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            jh7 jh7Var3 = ph7Var32.e;
                            vh7 vh7Var3 = ph7Var32.g0;
                            yg7 yg7Var5 = vh7Var3.d;
                            int i72 = vh7Var3.x;
                            boolean z52 = vh7Var3.b;
                            if (yg7Var5.d != null && !z52) {
                                yg7Var5.d = null;
                                jh7Var3.e(false);
                                ph7Var32.g(false, true);
                                ph7Var32.l(true);
                                break;
                            } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i72).q4.X1.f()) {
                                ug7 a2 = ph7Var32.a(null);
                                if (a2 != null) {
                                    if (!jh7Var3.w()) {
                                        yg7Var5.e = 0;
                                        int min = Math.min(ep7.s1(i72).q4.X1.f(), ow1.d(a2));
                                        yg7Var5.f = min;
                                        yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                        View b62 = ph7Var32.b();
                                        if (b62 instanceof bf2) {
                                            jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                        }
                                        if (!z52) {
                                            ph7Var32.s.getSwipeBack().e(ph7Var32.M);
                                        }
                                        ph7Var32.g(true, true);
                                        break;
                                    } else {
                                        yg7Var5.e = jh7Var3.u;
                                        yg7Var5.f = jh7Var3.v;
                                        r4c r4cVar2 = jh7Var3.W;
                                        yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var32.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                        vh7Var3.b();
                                        vh7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ph7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ph7Var32.g0.c(false);
                            break;
                        case 4:
                            ph7Var32.g0.c(false);
                            break;
                        case 5:
                            ph7Var32.g0.a(true);
                            break;
                        case 6:
                            vh7 vh7Var4 = ph7Var32.g0;
                            if (!vh7Var4.b) {
                                ju1 ju1Var = (ju1) vh7Var4;
                                ju1Var.a(true);
                                zw1 zw1Var = ju1Var.L;
                                zw1Var.I5 = null;
                                zw1Var.G5 = null;
                                zw1Var.A5.f(null, null, zw1Var.o6, null);
                                zw1Var.J6();
                                break;
                            } else {
                                ju1 ju1Var2 = (ju1) vh7Var4;
                                ju1Var2.a(true);
                                zw1 zw1Var2 = ju1Var2.L;
                                zw1Var2.G5 = null;
                                zw1Var2.jc(zw1Var2.I5);
                                break;
                            }
                        case 7:
                            ph7Var32.g0.c(true);
                            break;
                        case 8:
                            ph7Var32.g0.a(true);
                            break;
                        case 9:
                            ju1 ju1Var3 = (ju1) ph7Var32.g0;
                            ju1Var3.a(true);
                            zw1 zw1Var3 = ju1Var3.L;
                            zw1Var3.A5.d(null, zw1Var3.o6);
                            zw1Var3.J6();
                            break;
                        case 10:
                            ph7Var32.g0.a(true);
                            break;
                        case 11:
                            ju1 ju1Var4 = (ju1) ph7Var32.g0;
                            ju1Var4.a(true);
                            zw1 zw1Var4 = ju1Var4.L;
                            zw1Var4.b6 = null;
                            ot1 ot1Var = zw1Var4.d0;
                            if (ot1Var != null) {
                                ot1Var.P3 = null;
                                ot1Var.Q3 = false;
                            }
                            yg7 yg7Var6 = zw1Var4.A5;
                            if (yg7Var6 != null) {
                                i42 = ((e) zw1Var4).currentAccount;
                                ug7 ug7Var = zw1Var4.I5;
                                yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                            }
                            zw1Var4.J6();
                            break;
                        case 12:
                            yg7 yg7Var7 = ph7Var32.g0.d;
                            if (yg7Var7.o) {
                                boolean z6 = !yg7Var7.q;
                                yg7Var7.q = z6;
                                ph7Var32.K.a(z6, true);
                                ph7Var32.L.a(yg7Var7.q, true);
                                if (ph7Var32.r.e.size() > 0 && (message2 = ((ug7) ph7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = yg7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (ph7Var32.r.f.size() > 0 && (message = ((ug7) ph7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = yg7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                ph7Var32.i();
                                ph7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            yg7 yg7Var8 = ph7Var32.g0.d;
                            boolean z9 = yg7Var8.r;
                            yg7Var8.r = !z9;
                            ph7Var32.I.a(z9, true);
                            if (ph7Var32.r.e.size() > 0 && (message4 = ((ug7) ph7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = yg7Var8.r;
                            }
                            if (ph7Var32.r.f.size() > 0 && (message3 = ((ug7) ph7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = yg7Var8.r;
                            }
                            ph7Var32.i();
                            ph7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var9.k(on6.M0(2131752507, null), R.drawable.msg_forward_replace, null);
            this.s.a(c8Var9, zdf.o(-1, 48));
            l8 l8Var4 = new l8(context, rh7Var);
            m7c.i(l8Var4, m7c.K(0.06f, j6c.y8), rh7Var);
            l8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b15 = 8;
            this.s.a(l8Var4, zdf.o(-1, 8));
            c8 c8Var10 = new c8(1, vh7Var.J, context, false, false);
            c8Var10.k(on6.M0(2131754203, null), R.drawable.msg_select, null);
            c8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                public final /* synthetic */ ph7 b;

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
                    byte b52 = b15;
                    ph7 ph7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            ph7Var32.g0.d.d = null;
                            ph7Var32.e.e(false);
                            ph7Var32.g(false, false);
                            ph7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            jh7 jh7Var2 = ph7Var32.e;
                            vh7 vh7Var2 = ph7Var32.g0;
                            if (ph7Var32.a(null) != null) {
                                if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                    r4c r4cVar = jh7Var2.W;
                                    ug7 a = ph7Var32.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                    yg7 yg7Var4 = vh7Var2.d;
                                    int i52 = jh7Var2.u;
                                    yg7Var4.e = i52;
                                    int i62 = jh7Var2.v;
                                    yg7Var4.f = i62;
                                    yg7Var4.d = ow1.b(i52, i62, a);
                                    vh7Var2.b();
                                    vh7Var2.a(true);
                                    break;
                                } else {
                                    ph7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            jh7 jh7Var3 = ph7Var32.e;
                            vh7 vh7Var3 = ph7Var32.g0;
                            yg7 yg7Var5 = vh7Var3.d;
                            int i72 = vh7Var3.x;
                            boolean z52 = vh7Var3.b;
                            if (yg7Var5.d != null && !z52) {
                                yg7Var5.d = null;
                                jh7Var3.e(false);
                                ph7Var32.g(false, true);
                                ph7Var32.l(true);
                                break;
                            } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i72).q4.X1.f()) {
                                ug7 a2 = ph7Var32.a(null);
                                if (a2 != null) {
                                    if (!jh7Var3.w()) {
                                        yg7Var5.e = 0;
                                        int min = Math.min(ep7.s1(i72).q4.X1.f(), ow1.d(a2));
                                        yg7Var5.f = min;
                                        yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                        View b62 = ph7Var32.b();
                                        if (b62 instanceof bf2) {
                                            jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                        }
                                        if (!z52) {
                                            ph7Var32.s.getSwipeBack().e(ph7Var32.M);
                                        }
                                        ph7Var32.g(true, true);
                                        break;
                                    } else {
                                        yg7Var5.e = jh7Var3.u;
                                        yg7Var5.f = jh7Var3.v;
                                        r4c r4cVar2 = jh7Var3.W;
                                        yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var32.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                        vh7Var3.b();
                                        vh7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ph7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ph7Var32.g0.c(false);
                            break;
                        case 4:
                            ph7Var32.g0.c(false);
                            break;
                        case 5:
                            ph7Var32.g0.a(true);
                            break;
                        case 6:
                            vh7 vh7Var4 = ph7Var32.g0;
                            if (!vh7Var4.b) {
                                ju1 ju1Var = (ju1) vh7Var4;
                                ju1Var.a(true);
                                zw1 zw1Var = ju1Var.L;
                                zw1Var.I5 = null;
                                zw1Var.G5 = null;
                                zw1Var.A5.f(null, null, zw1Var.o6, null);
                                zw1Var.J6();
                                break;
                            } else {
                                ju1 ju1Var2 = (ju1) vh7Var4;
                                ju1Var2.a(true);
                                zw1 zw1Var2 = ju1Var2.L;
                                zw1Var2.G5 = null;
                                zw1Var2.jc(zw1Var2.I5);
                                break;
                            }
                        case 7:
                            ph7Var32.g0.c(true);
                            break;
                        case 8:
                            ph7Var32.g0.a(true);
                            break;
                        case 9:
                            ju1 ju1Var3 = (ju1) ph7Var32.g0;
                            ju1Var3.a(true);
                            zw1 zw1Var3 = ju1Var3.L;
                            zw1Var3.A5.d(null, zw1Var3.o6);
                            zw1Var3.J6();
                            break;
                        case 10:
                            ph7Var32.g0.a(true);
                            break;
                        case 11:
                            ju1 ju1Var4 = (ju1) ph7Var32.g0;
                            ju1Var4.a(true);
                            zw1 zw1Var4 = ju1Var4.L;
                            zw1Var4.b6 = null;
                            ot1 ot1Var = zw1Var4.d0;
                            if (ot1Var != null) {
                                ot1Var.P3 = null;
                                ot1Var.Q3 = false;
                            }
                            yg7 yg7Var6 = zw1Var4.A5;
                            if (yg7Var6 != null) {
                                i42 = ((e) zw1Var4).currentAccount;
                                ug7 ug7Var = zw1Var4.I5;
                                yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                            }
                            zw1Var4.J6();
                            break;
                        case 12:
                            yg7 yg7Var7 = ph7Var32.g0.d;
                            if (yg7Var7.o) {
                                boolean z6 = !yg7Var7.q;
                                yg7Var7.q = z6;
                                ph7Var32.K.a(z6, true);
                                ph7Var32.L.a(yg7Var7.q, true);
                                if (ph7Var32.r.e.size() > 0 && (message2 = ((ug7) ph7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = yg7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (ph7Var32.r.f.size() > 0 && (message = ((ug7) ph7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = yg7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                ph7Var32.i();
                                ph7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            yg7 yg7Var8 = ph7Var32.g0.d;
                            boolean z9 = yg7Var8.r;
                            yg7Var8.r = !z9;
                            ph7Var32.I.a(z9, true);
                            if (ph7Var32.r.e.size() > 0 && (message4 = ((ug7) ph7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = yg7Var8.r;
                            }
                            if (ph7Var32.r.f.size() > 0 && (message3 = ((ug7) ph7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = yg7Var8.r;
                            }
                            ph7Var32.i();
                            ph7Var32.b0 = true;
                            break;
                    }
                }
            });
            this.s.a(c8Var10, zdf.o(-1, 48));
            c8 c8Var11 = new c8(1, vh7Var.J, context, false, true);
            c8Var11.k(on6.M0(2131751321, null), R.drawable.msg_delete, null);
            int i11 = j6c.k7;
            int i12 = j6c.j7;
            c8Var11.c(i11, i12);
            final byte b16 = 9;
            c8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: dh7
                public final /* synthetic */ ph7 b;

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
                    byte b52 = b16;
                    ph7 ph7Var32 = this.b;
                    switch (b52) {
                        case 0:
                            ph7Var32.g0.d.d = null;
                            ph7Var32.e.e(false);
                            ph7Var32.g(false, false);
                            ph7Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            jh7 jh7Var2 = ph7Var32.e;
                            vh7 vh7Var2 = ph7Var32.g0;
                            if (ph7Var32.a(null) != null) {
                                if (jh7Var2.v - jh7Var2.u <= ep7.s1(vh7Var2.x).q4.X1.f()) {
                                    r4c r4cVar = jh7Var2.W;
                                    ug7 a = ph7Var32.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                                    yg7 yg7Var4 = vh7Var2.d;
                                    int i52 = jh7Var2.u;
                                    yg7Var4.e = i52;
                                    int i62 = jh7Var2.v;
                                    yg7Var4.f = i62;
                                    yg7Var4.d = ow1.b(i52, i62, a);
                                    vh7Var2.b();
                                    vh7Var2.a(true);
                                    break;
                                } else {
                                    ph7Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            jh7 jh7Var3 = ph7Var32.e;
                            vh7 vh7Var3 = ph7Var32.g0;
                            yg7 yg7Var5 = vh7Var3.d;
                            int i72 = vh7Var3.x;
                            boolean z52 = vh7Var3.b;
                            if (yg7Var5.d != null && !z52) {
                                yg7Var5.d = null;
                                jh7Var3.e(false);
                                ph7Var32.g(false, true);
                                ph7Var32.l(true);
                                break;
                            } else if (jh7Var3.v - jh7Var3.u <= ep7.s1(i72).q4.X1.f()) {
                                ug7 a2 = ph7Var32.a(null);
                                if (a2 != null) {
                                    if (!jh7Var3.w()) {
                                        yg7Var5.e = 0;
                                        int min = Math.min(ep7.s1(i72).q4.X1.f(), ow1.d(a2));
                                        yg7Var5.f = min;
                                        yg7Var5.d = ow1.b(yg7Var5.e, min, a2);
                                        View b62 = ph7Var32.b();
                                        if (b62 instanceof bf2) {
                                            jh7Var3.Z((bf2) b62, yg7Var5.e, yg7Var5.f);
                                        }
                                        if (!z52) {
                                            ph7Var32.s.getSwipeBack().e(ph7Var32.M);
                                        }
                                        ph7Var32.g(true, true);
                                        break;
                                    } else {
                                        yg7Var5.e = jh7Var3.u;
                                        yg7Var5.f = jh7Var3.v;
                                        r4c r4cVar2 = jh7Var3.W;
                                        yg7Var5.d = ow1.b(yg7Var5.e, yg7Var5.f, ph7Var32.a(r4cVar2 != null ? ((bf2) r4cVar2).getMessageObject() : null));
                                        vh7Var3.b();
                                        vh7Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                ph7Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            ph7Var32.g0.c(false);
                            break;
                        case 4:
                            ph7Var32.g0.c(false);
                            break;
                        case 5:
                            ph7Var32.g0.a(true);
                            break;
                        case 6:
                            vh7 vh7Var4 = ph7Var32.g0;
                            if (!vh7Var4.b) {
                                ju1 ju1Var = (ju1) vh7Var4;
                                ju1Var.a(true);
                                zw1 zw1Var = ju1Var.L;
                                zw1Var.I5 = null;
                                zw1Var.G5 = null;
                                zw1Var.A5.f(null, null, zw1Var.o6, null);
                                zw1Var.J6();
                                break;
                            } else {
                                ju1 ju1Var2 = (ju1) vh7Var4;
                                ju1Var2.a(true);
                                zw1 zw1Var2 = ju1Var2.L;
                                zw1Var2.G5 = null;
                                zw1Var2.jc(zw1Var2.I5);
                                break;
                            }
                        case 7:
                            ph7Var32.g0.c(true);
                            break;
                        case 8:
                            ph7Var32.g0.a(true);
                            break;
                        case 9:
                            ju1 ju1Var3 = (ju1) ph7Var32.g0;
                            ju1Var3.a(true);
                            zw1 zw1Var3 = ju1Var3.L;
                            zw1Var3.A5.d(null, zw1Var3.o6);
                            zw1Var3.J6();
                            break;
                        case 10:
                            ph7Var32.g0.a(true);
                            break;
                        case 11:
                            ju1 ju1Var4 = (ju1) ph7Var32.g0;
                            ju1Var4.a(true);
                            zw1 zw1Var4 = ju1Var4.L;
                            zw1Var4.b6 = null;
                            ot1 ot1Var = zw1Var4.d0;
                            if (ot1Var != null) {
                                ot1Var.P3 = null;
                                ot1Var.Q3 = false;
                            }
                            yg7 yg7Var6 = zw1Var4.A5;
                            if (yg7Var6 != null) {
                                i42 = ((e) zw1Var4).currentAccount;
                                ug7 ug7Var = zw1Var4.I5;
                                yg7Var6.e(i42, null, null, ug7Var == zw1Var4.p4 ? null : ug7Var, zw1Var4.G5, zw1Var4.K5);
                            }
                            zw1Var4.J6();
                            break;
                        case 12:
                            yg7 yg7Var7 = ph7Var32.g0.d;
                            if (yg7Var7.o) {
                                boolean z6 = !yg7Var7.q;
                                yg7Var7.q = z6;
                                ph7Var32.K.a(z6, true);
                                ph7Var32.L.a(yg7Var7.q, true);
                                if (ph7Var32.r.e.size() > 0 && (message2 = ((ug7) ph7Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z7 = yg7Var7.q;
                                    messageMedia2.force_small_media = z7;
                                    messageMedia2.force_large_media = !z7;
                                }
                                if (ph7Var32.r.f.size() > 0 && (message = ((ug7) ph7Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z8 = yg7Var7.q;
                                    messageMedia.force_small_media = z8;
                                    messageMedia.force_large_media = !z8;
                                }
                                ph7Var32.i();
                                ph7Var32.b0 = true;
                                break;
                            }
                            break;
                        default:
                            yg7 yg7Var8 = ph7Var32.g0.d;
                            boolean z9 = yg7Var8.r;
                            yg7Var8.r = !z9;
                            ph7Var32.I.a(z9, true);
                            if (ph7Var32.r.e.size() > 0 && (message4 = ((ug7) ph7Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = yg7Var8.r;
                            }
                            if (ph7Var32.r.f.size() > 0 && (message3 = ((ug7) ph7Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = yg7Var8.r;
                            }
                            ph7Var32.i();
                            ph7Var32.b0 = true;
                            break;
                    }
                }
            });
            c8Var11.i(0.12f, i12);
            this.s.a(c8Var11, zdf.o(-1, 48));
            uh7 uh7Var8 = uh7Var;
            uh7Var8.a(yg7Var.k, false);
            uh7 uh7Var9 = uh7Var2;
            ph7 ph7Var4 = this;
            uh7Var8.setOnClickListener(new hh7(this, z, context, uh7Var9, uh7Var8, (byte) 0));
            ph7Var = ph7Var4;
            if (uh7Var9 != null) {
                uh7Var9.setOnClickListener(new i65(ph7Var4, uh7Var9, uh7Var8, (byte) 8));
                ph7Var = ph7Var4;
            }
        }
        context2 = context;
        ph7Var2 = ph7Var;
        viewOutlineProvider = null;
        i2 = ph7Var2.a;
        if (i2 == 1) {
        }
        m = ph7Var2.e.m(context2);
        ph7Var2.d = m;
        m.setElevation(cm.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        ph7Var2.addView(m, zdf.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / cm.p, 0.0f, 0.0f));
        ph7Var2.e.Q(ph7Var2.f);
    }

    public final ug7 a(ug7 ug7Var) {
        pg7 pg7Var;
        yg7 yg7Var = this.g0.d;
        wg7 wg7Var = yg7Var.a;
        if (wg7Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = wg7Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (pg7Var = (pg7) yg7Var.a.d.valueAt(0)) == null) {
            return (ug7) yg7Var.a.e.get(0);
        }
        if (pg7Var.i) {
            if (ug7Var != null) {
                return ug7Var;
            }
            ow1 ow1Var = yg7Var.d;
            if (ow1Var != null) {
                return ow1Var.a;
            }
        }
        return pg7Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        ug7 a = a(null);
        if (a != null) {
            while (true) {
                ev evVar = this.f;
                if (i >= evVar.getChildCount()) {
                    break;
                }
                childAt = evVar.getChildAt(i);
                tv5 tv5Var = (tv5) childAt;
                i = (tv5Var.getMessageObject() == null || !(tv5Var.getMessageObject() == a || tv5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final pg7 c(ug7 ug7Var) {
        if (ug7Var.d1() == 0) {
            return null;
        }
        pg7 pg7Var = (pg7) this.r.d.get(ug7Var.d1());
        if (pg7Var == null || (pg7Var.d.size() > 1 && pg7Var.d(ug7Var) != null)) {
            return pg7Var;
        }
        return null;
    }

    public final boolean d(bf2 bf2Var) {
        ug7 a;
        if (bf2Var == null || bf2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return bf2Var.getMessageObject() == a || bf2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        bb1 bb1Var = this.b;
        ch7 ch7Var = this.c;
        if (z) {
            ch7Var.setTranslationY(0.0f);
            bb1Var.invalidateOutline();
            bb1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ch7Var.setTranslationY(i);
            bb1Var.invalidateOutline();
            bb1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + bb1Var.getMeasuredHeight()) - cm.M(2.0f));
        }
        float x = bb1Var.getX();
        v4c v4cVar = this.d;
        v4cVar.setTranslationX(x);
        v4cVar.setTranslationY(bb1Var.getY());
    }

    public final void f() {
        vh7 vh7Var = this.g0;
        new d51(vh7Var, vh7Var.J).I(R.raw.error, on6.M0(2131746043, null), on6.M0(2131746042, null)).j();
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
        ih7 ih7Var = this.x;
        ih7 ih7Var2 = this.w;
        if (!z2) {
            if (ih7Var2 != null) {
                ih7Var2.setAlpha(!z ? 1.0f : 0.0f);
                ih7Var2.setVisibility(!z ? 0 : 4);
            }
            if (ih7Var != null) {
                ih7Var.setAlpha(z ? 1.0f : 0.0f);
                ih7Var.setVisibility(z ? 0 : 4);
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
        if (ih7Var2 != null) {
            ih7Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(ih7Var2, (Property<ih7, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (ih7Var != null) {
            ih7Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(ih7Var, (Property<ih7, Float>) property, z ? 1.0f : 0.0f));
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
        this.T.setInterpolator(i83.h);
        this.T.addListener(new ro4((byte) 13, this, z));
        this.T.start();
    }

    public final void h(bf2 bf2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            yg7 yg7Var = this.g0.d;
            if (!yg7Var.n && (uRLSpan = yg7Var.w) != null && (webPage = yg7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                bf2Var.x3(uRLSpan);
                return;
            }
        }
        bf2Var.x3(null);
    }

    public final void i() {
        int i;
        vh7 vh7Var = this.g0;
        yg7 yg7Var = vh7Var.d;
        lh7 lh7Var = this.h;
        if (lh7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            ug7 ug7Var = (ug7) this.r.f.get(i2);
            ug7Var.M1 = true;
            ug7Var.h2 = vh7Var.a;
            boolean z = yg7Var.k;
            TLRPC.Message message = ug7Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                ug7Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                ug7Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = yg7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = ug7Var.k.media;
                        messageMedia2.webpage = yg7Var.v;
                        boolean z2 = yg7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        ug7Var.y = null;
                        ug7Var.o0();
                        ug7Var.p0 = null;
                        ug7Var.q0 = null;
                        ug7Var.n0 = null;
                        ug7Var.o0 = null;
                        ug7Var.r0(true);
                        ug7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (yg7Var.l) {
                ug7Var.z = null;
            } else {
                ug7Var.k0();
            }
            if (ug7Var.X3()) {
                xg7 xg7Var = (xg7) ug7Var.k.media;
                xg7Var.results.total_voters = yg7Var.l ? 0 : xg7Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !yg7Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            lh7Var.U((pg7) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        vh7 vh7Var = this.g0;
        boolean z = vh7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ev evVar = this.f;
        if (z) {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(cm.M(8.0f) + evVar.getMeasuredWidth());
        } else {
            int measuredHeight = evVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < evVar.getChildCount(); i3++) {
                View childAt = evVar.getChildAt(i3);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            wg7 wg7Var = this.r;
            if (wg7Var == null || i2 == 0 || i2 > wg7Var.f.size()) {
                this.V = 0;
            } else {
                int d = y40.d(4.0f, measuredHeight, 0);
                this.V = d;
                this.V = Math.min(((evVar.getMeasuredHeight() - this.V) + d) - ((int) ((((cm.q.y - (Build.VERSION.SDK_INT >= 35 ? cm.n : 0)) * 0.8f) - this.d0) - cm.M(8.0f))), this.V);
            }
            float x = fr1.x(getMeasuredHeight() - cm.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - cm.M(8.0f)), 2.0f, cm.M(8.0f)) - this.V;
            this.W = x;
            if (x > cm.M(8.0f)) {
                this.W = cm.M(8.0f);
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
        ValueAnimator valueAnimator = vh7Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        vh7Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: eh7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                ph7 ph7Var = ph7.this;
                int i5 = (int) ((ph7Var.V * floatValue) + (i * f3));
                ph7Var.a0 = i5;
                ph7Var.e((ph7Var.W * floatValue) + (f * f3), i5);
            }
        });
        vh7Var.h.setDuration(250L);
        vh7Var.h.setInterpolator(fe2.V);
        vh7Var.h.addListener(new g15((Object) this, (byte) 25));
        cm.g3(vh7Var.H, 50L);
        this.a0 = i;
        e(f, i);
    }

    public final void k() {
        ug7 ug7Var;
        vh7 vh7Var = this.g0;
        yg7 yg7Var = vh7Var.d;
        if (this.a == 0) {
            jh7 jh7Var = this.e;
            if (jh7Var.v - jh7Var.u <= ep7.s1(vh7Var.x).q4.X1.f()) {
                r4c r4cVar = jh7Var.W;
                ug7 a = a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                if (yg7Var.d != null && jh7Var.w()) {
                    yg7Var.e = jh7Var.u;
                    yg7Var.f = jh7Var.v;
                    if (a != null) {
                        ow1 ow1Var = yg7Var.d;
                        if (ow1Var.m || (ug7Var = ow1Var.a) == null || ug7Var.f1() != a.f1()) {
                            yg7Var.d = ow1.b(yg7Var.e, yg7Var.f, a);
                            vh7Var.b();
                        }
                    }
                }
                jh7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        vh7 vh7Var = this.g0;
        TLRPC.User user = vh7Var.n;
        yg7 yg7Var = vh7Var.d;
        TLRPC.Chat chat = vh7Var.r;
        ch7 ch7Var = this.c;
        int i = this.a;
        if (i == 1) {
            wg7 wg7Var = yg7Var.b;
            ch7Var.b(on6.G(wg7Var == null ? 0 : wg7Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            ch7Var.a(!yg7Var.h ? yg7Var.m ? user != null ? on6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, gz2.m(0, user.first_name, user.last_name)) : (!dg2.T(chat) || chat.megagroup) ? on6.M0(2131750531, null) : on6.M0(2131750532, null) : user != null ? on6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, gz2.m(0, user.first_name, user.last_name)) : (!dg2.T(chat) || chat.megagroup) ? on6.M0(2131750534, null) : on6.M0(2131750535, null) : !yg7Var.k ? user != null ? on6.a0("ForwardPreviewSendersNameVisible", null, 2131750533, gz2.m(0, user.first_name, user.last_name)) : (!dg2.T(chat) || chat.megagroup) ? on6.M0(2131750531, null) : on6.M0(2131750532, null) : user != null ? on6.a0("ForwardPreviewSendersNameHidden", null, 2131750536, gz2.m(0, user.first_name, user.last_name)) : (!dg2.T(chat) || chat.megagroup) ? on6.M0(2131750534, null) : on6.M0(2131750535, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    ch7Var.b(on6.M0(2131748230, null), z);
                    ch7Var.a(on6.M0(2131748231, null), z);
                    return;
                }
                return;
            }
            if (yg7Var.d == null || !yg7Var.a.j) {
                ch7Var.b(on6.M0(2131748227, null), z);
                ch7Var.a(yg7Var.a.j ? on6.M0(2131748228, null) : "", z);
            } else {
                ch7Var.b(on6.M0(2131746488, null), z);
                ch7Var.a(on6.M0(2131746487, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            cm.e0(this.f, new gp3(this, (byte) 29));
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
        vh7 vh7Var = this.g0;
        vh7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = vh7Var.w;
        bb1 bb1Var = this.b;
        if (z2) {
            bb1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) bb1Var.getLayoutParams()).topMargin = cm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) bb1Var.getLayoutParams()).bottomMargin = cm.M(8.0f);
            bb1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(cm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) bb1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) bb1Var.getLayoutParams()).bottomMargin = 0;
            bb1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - cm.M(6.0f)) - this.d0;
            if (bb1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                bb1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            bb1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - bb1Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                ug7 ug7Var = (ug7) this.r.f.get(i4);
                ug7Var.d2 = vh7Var.w ? bb1Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - cm.M(16.0f);
                ug7Var.S1 = false;
                ug7Var.M1 = true;
                ks ksVar = this.n;
                if (ksVar != null) {
                    ksVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size;
        super.onMeasure(i, i2);
    }
}
