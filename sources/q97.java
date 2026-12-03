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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q97 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final a8 E;
    public final v97 F;
    public final FrameLayout G;
    public final v97 H;
    public final v97 I;
    public final int J;
    public final p17 K;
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
    public final d97 c;
    public boolean c0;
    public final ksb d;
    public final /* synthetic */ w97 d0;
    public final k97 e;
    public final su f;
    public final m97 h;
    public final wr n;
    public w87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final j97 w;
    public final j97 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, qub] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q97(w97 w97Var, Context context, int i) {
        super(r5);
        y87 y87Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        q97 q97Var;
        boolean z;
        v97 v97Var;
        v97 v97Var2;
        q97 q97Var2;
        int i2;
        ksb m;
        boolean z2;
        ?? r11;
        int i3;
        y87 y87Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = w97Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new p17((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new a7(this, (byte) 11));
        byte b3 = 6;
        x91 x91Var = new x91(b3, context3, this);
        this.b = x91Var;
        s97 s97Var = w97Var.G;
        boolean z4 = w97Var.b;
        y87 y87Var3 = w97Var.d;
        Drawable l = ((aw1) s97Var).l();
        if (((aw1) s97Var).f == null) {
            int i4 = wtb.a;
        }
        x91Var.W(l);
        x91Var.setOccupyStatusBar(false);
        x91Var.setOutlineProvider(new bm0(this, b3));
        x91Var.setClipToOutline(true);
        x91Var.setElevation(pl.M(4.0f));
        d97 d97Var = new d97(context3, s97Var);
        this.c = d97Var;
        uub.h(wtb.s8, s97Var, d97Var);
        k97 k97Var = new k97(this);
        this.e = k97Var;
        k97Var.D = new vs1(this, b);
        byte b4 = 26;
        su suVar = new su(this, context3, s97Var, b4);
        this.f = suVar;
        m97 m97Var = new m97(this, suVar, s97Var);
        this.h = m97Var;
        suVar.setItemAnimator(m97Var);
        suVar.setOnScrollListener(new hq2(this, b4));
        suVar.setOnItemClickListener(new n97(this));
        wr wrVar = new wr(this, (byte) 5);
        this.n = wrVar;
        suVar.setAdapter(wrVar);
        suVar.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
        b87 b87Var = new b87(this, b);
        byte b5 = 9;
        b87Var.O = new bs1(this, b5);
        suVar.setClipToPadding(false);
        suVar.setLayoutManager(b87Var);
        suVar.i(new cs1(b5));
        x91Var.addView(suVar);
        addView(x91Var, sye.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        x91Var.addView(d97Var, sye.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, s97Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new h97(this, (byte) 1));
        hm0 c = w97Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(h0e.k(s97Var));
        c.r(pl.M(8.0f));
        c.S.e = true;
        c.s(pl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.c(-2.0f, -2));
        if (i == 0) {
            w87 w87Var = y87Var3.a;
            boolean z5 = y87Var3.s;
            if (w87Var != null) {
                boolean z6 = w87Var.j;
                float f = 48.0f;
                if (!z6 || y87Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    y87Var = y87Var3;
                } else {
                    LinearLayout i5 = ep9.i(context3, 1);
                    if (z4) {
                        i3 = 2131746144;
                        y87Var2 = y87Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        y87Var2 = y87Var3;
                        obj = null;
                        a8 a8Var = new a8(0, w97Var.G, context3, true, false);
                        a8Var.j(qf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                            public final /* synthetic */ q97 b;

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
                                q97 q97Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        q97Var3.d0.d.d = null;
                                        q97Var3.e.e(false);
                                        q97Var3.g(false, false);
                                        q97Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        k97 k97Var2 = q97Var3.e;
                                        w97 w97Var2 = q97Var3.d0;
                                        if (q97Var3.a(null) != null) {
                                            if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                                gsb gsbVar = k97Var2.W;
                                                u87 a = q97Var3.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                                y87 y87Var4 = w97Var2.d;
                                                int i7 = k97Var2.u;
                                                y87Var4.e = i7;
                                                int i8 = k97Var2.v;
                                                y87Var4.f = i8;
                                                y87Var4.d = rv1.b(i7, i8, a);
                                                w97Var2.b();
                                                w97Var2.a(true);
                                                break;
                                            } else {
                                                q97Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        k97 k97Var3 = q97Var3.e;
                                        w97 w97Var3 = q97Var3.d0;
                                        y87 y87Var5 = w97Var3.d;
                                        int i9 = w97Var3.x;
                                        boolean z7 = w97Var3.b;
                                        if (y87Var5.d != null && !z7) {
                                            y87Var5.d = null;
                                            k97Var3.e(false);
                                            q97Var3.g(false, true);
                                            q97Var3.l(true);
                                            break;
                                        } else if (k97Var3.v - k97Var3.u <= ah7.s1(i9).n4.X1.f()) {
                                            u87 a2 = q97Var3.a(null);
                                            if (a2 != null) {
                                                if (!k97Var3.w()) {
                                                    y87Var5.e = 0;
                                                    int min = Math.min(ah7.s1(i9).n4.X1.f(), rv1.d(a2));
                                                    y87Var5.f = min;
                                                    y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                    View b7 = q97Var3.b();
                                                    if (b7 instanceof md2) {
                                                        k97Var3.Z((md2) b7, y87Var5.e, y87Var5.f);
                                                    }
                                                    if (!z7) {
                                                        q97Var3.s.getSwipeBack().e(q97Var3.J);
                                                    }
                                                    q97Var3.g(true, true);
                                                    break;
                                                } else {
                                                    y87Var5.e = k97Var3.u;
                                                    y87Var5.f = k97Var3.v;
                                                    gsb gsbVar2 = k97Var3.W;
                                                    y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var3.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                    w97Var3.b();
                                                    w97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            q97Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        q97Var3.d0.c(false);
                                        break;
                                    case 4:
                                        q97Var3.d0.c(false);
                                        break;
                                    case 5:
                                        q97Var3.d0.a(true);
                                        break;
                                    case 6:
                                        w97 w97Var4 = q97Var3.d0;
                                        if (!w97Var4.b) {
                                            mt1 mt1Var = (mt1) w97Var4;
                                            mt1Var.a(true);
                                            cw1 cw1Var = mt1Var.I;
                                            cw1Var.F5 = null;
                                            cw1Var.D5 = null;
                                            cw1Var.x5.f(null, null, cw1Var.l6, null);
                                            cw1Var.D6();
                                            break;
                                        } else {
                                            mt1 mt1Var2 = (mt1) w97Var4;
                                            mt1Var2.a(true);
                                            cw1 cw1Var2 = mt1Var2.I;
                                            cw1Var2.D5 = null;
                                            cw1Var2.cc(cw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        q97Var3.d0.c(true);
                                        break;
                                    case 8:
                                        q97Var3.d0.a(true);
                                        break;
                                    case 9:
                                        mt1 mt1Var3 = (mt1) q97Var3.d0;
                                        mt1Var3.a(true);
                                        cw1 cw1Var3 = mt1Var3.I;
                                        cw1Var3.x5.d(null, cw1Var3.l6);
                                        cw1Var3.D6();
                                        break;
                                    case 10:
                                        q97Var3.d0.a(true);
                                        break;
                                    case 11:
                                        mt1 mt1Var4 = (mt1) q97Var3.d0;
                                        mt1Var4.a(true);
                                        cw1 cw1Var4 = mt1Var4.I;
                                        cw1Var4.Y5 = null;
                                        os1 os1Var = cw1Var4.a0;
                                        if (os1Var != null) {
                                            os1Var.M3 = null;
                                            os1Var.N3 = false;
                                        }
                                        y87 y87Var6 = cw1Var4.x5;
                                        if (y87Var6 != null) {
                                            i6 = ((e) cw1Var4).currentAccount;
                                            u87 u87Var = cw1Var4.F5;
                                            y87Var6.e(i6, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                        }
                                        cw1Var4.D6();
                                        break;
                                    case 12:
                                        y87 y87Var7 = q97Var3.d0.d;
                                        if (y87Var7.o) {
                                            boolean z8 = !y87Var7.q;
                                            y87Var7.q = z8;
                                            q97Var3.H.a(z8, true);
                                            q97Var3.I.a(y87Var7.q, true);
                                            if (q97Var3.r.e.size() > 0 && (message2 = ((u87) q97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = y87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (q97Var3.r.f.size() > 0 && (message = ((u87) q97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = y87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            q97Var3.i();
                                            q97Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        y87 y87Var8 = q97Var3.d0.d;
                                        boolean z11 = y87Var8.r;
                                        y87Var8.r = !z11;
                                        q97Var3.F.a(z11, true);
                                        if (q97Var3.r.e.size() > 0 && (message4 = ((u87) q97Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = y87Var8.r;
                                        }
                                        if (q97Var3.r.f.size() > 0 && (message3 = ((u87) q97Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = y87Var8.r;
                                        }
                                        q97Var3.i();
                                        q97Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(a8Var, sye.o(-1, 48));
                        j8 j8Var = new j8(context3, s97Var);
                        uub.i(j8Var, uub.K(0.06f, wtb.E8), s97Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        i5.addView(j8Var, sye.o(-1, 8));
                        a8 a8Var2 = new a8(0, w97Var.G, context3, false, true);
                        i3 = 2131746144;
                        a8Var2.j(qf6.M0(2131746144, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                            public final /* synthetic */ q97 b;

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
                                q97 q97Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        q97Var3.d0.d.d = null;
                                        q97Var3.e.e(false);
                                        q97Var3.g(false, false);
                                        q97Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        k97 k97Var2 = q97Var3.e;
                                        w97 w97Var2 = q97Var3.d0;
                                        if (q97Var3.a(null) != null) {
                                            if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                                gsb gsbVar = k97Var2.W;
                                                u87 a = q97Var3.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                                y87 y87Var4 = w97Var2.d;
                                                int i7 = k97Var2.u;
                                                y87Var4.e = i7;
                                                int i8 = k97Var2.v;
                                                y87Var4.f = i8;
                                                y87Var4.d = rv1.b(i7, i8, a);
                                                w97Var2.b();
                                                w97Var2.a(true);
                                                break;
                                            } else {
                                                q97Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        k97 k97Var3 = q97Var3.e;
                                        w97 w97Var3 = q97Var3.d0;
                                        y87 y87Var5 = w97Var3.d;
                                        int i9 = w97Var3.x;
                                        boolean z72 = w97Var3.b;
                                        if (y87Var5.d != null && !z72) {
                                            y87Var5.d = null;
                                            k97Var3.e(false);
                                            q97Var3.g(false, true);
                                            q97Var3.l(true);
                                            break;
                                        } else if (k97Var3.v - k97Var3.u <= ah7.s1(i9).n4.X1.f()) {
                                            u87 a2 = q97Var3.a(null);
                                            if (a2 != null) {
                                                if (!k97Var3.w()) {
                                                    y87Var5.e = 0;
                                                    int min = Math.min(ah7.s1(i9).n4.X1.f(), rv1.d(a2));
                                                    y87Var5.f = min;
                                                    y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                    View b7 = q97Var3.b();
                                                    if (b7 instanceof md2) {
                                                        k97Var3.Z((md2) b7, y87Var5.e, y87Var5.f);
                                                    }
                                                    if (!z72) {
                                                        q97Var3.s.getSwipeBack().e(q97Var3.J);
                                                    }
                                                    q97Var3.g(true, true);
                                                    break;
                                                } else {
                                                    y87Var5.e = k97Var3.u;
                                                    y87Var5.f = k97Var3.v;
                                                    gsb gsbVar2 = k97Var3.W;
                                                    y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var3.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                    w97Var3.b();
                                                    w97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            q97Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        q97Var3.d0.c(false);
                                        break;
                                    case 4:
                                        q97Var3.d0.c(false);
                                        break;
                                    case 5:
                                        q97Var3.d0.a(true);
                                        break;
                                    case 6:
                                        w97 w97Var4 = q97Var3.d0;
                                        if (!w97Var4.b) {
                                            mt1 mt1Var = (mt1) w97Var4;
                                            mt1Var.a(true);
                                            cw1 cw1Var = mt1Var.I;
                                            cw1Var.F5 = null;
                                            cw1Var.D5 = null;
                                            cw1Var.x5.f(null, null, cw1Var.l6, null);
                                            cw1Var.D6();
                                            break;
                                        } else {
                                            mt1 mt1Var2 = (mt1) w97Var4;
                                            mt1Var2.a(true);
                                            cw1 cw1Var2 = mt1Var2.I;
                                            cw1Var2.D5 = null;
                                            cw1Var2.cc(cw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        q97Var3.d0.c(true);
                                        break;
                                    case 8:
                                        q97Var3.d0.a(true);
                                        break;
                                    case 9:
                                        mt1 mt1Var3 = (mt1) q97Var3.d0;
                                        mt1Var3.a(true);
                                        cw1 cw1Var3 = mt1Var3.I;
                                        cw1Var3.x5.d(null, cw1Var3.l6);
                                        cw1Var3.D6();
                                        break;
                                    case 10:
                                        q97Var3.d0.a(true);
                                        break;
                                    case 11:
                                        mt1 mt1Var4 = (mt1) q97Var3.d0;
                                        mt1Var4.a(true);
                                        cw1 cw1Var4 = mt1Var4.I;
                                        cw1Var4.Y5 = null;
                                        os1 os1Var = cw1Var4.a0;
                                        if (os1Var != null) {
                                            os1Var.M3 = null;
                                            os1Var.N3 = false;
                                        }
                                        y87 y87Var6 = cw1Var4.x5;
                                        if (y87Var6 != null) {
                                            i6 = ((e) cw1Var4).currentAccount;
                                            u87 u87Var = cw1Var4.F5;
                                            y87Var6.e(i6, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                        }
                                        cw1Var4.D6();
                                        break;
                                    case 12:
                                        y87 y87Var7 = q97Var3.d0.d;
                                        if (y87Var7.o) {
                                            boolean z8 = !y87Var7.q;
                                            y87Var7.q = z8;
                                            q97Var3.H.a(z8, true);
                                            q97Var3.I.a(y87Var7.q, true);
                                            if (q97Var3.r.e.size() > 0 && (message2 = ((u87) q97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = y87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (q97Var3.r.f.size() > 0 && (message = ((u87) q97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = y87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            q97Var3.i();
                                            q97Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        y87 y87Var8 = q97Var3.d0.d;
                                        boolean z11 = y87Var8.r;
                                        y87Var8.r = !z11;
                                        q97Var3.F.a(z11, true);
                                        if (q97Var3.r.e.size() > 0 && (message4 = ((u87) q97Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = y87Var8.r;
                                        }
                                        if (q97Var3.r.f.size() > 0 && (message3 = ((u87) q97Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = y87Var8.r;
                                        }
                                        q97Var3.i();
                                        q97Var3.V = true;
                                        break;
                                }
                            }
                        });
                        i5.addView(a8Var2, sye.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(i5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i6 = i3;
                    ?? r112 = obj;
                    j97 j97Var = new j97(context, 1, true, false, w97Var.G, (byte) 0);
                    this.w = j97Var;
                    j97Var.j(qf6.M0(z4 ? i6 : 2131745366, r112), R.drawable.menu_select_quote, r112);
                    j97 j97Var2 = new j97(context, 1, true, false, w97Var.G, (byte) 1);
                    context3 = context;
                    this.x = j97Var2;
                    j97Var2.j(qf6.M0(2131752029, r112), R.drawable.menu_quote_delete, r112);
                    int i7 = wtb.I5;
                    Drawable Y = wtb.Y(wtb.v0(i7, s97Var), 6, 0);
                    qub M = uub.M(i7);
                    frameLayout.setBackground(Y);
                    uub.j(frameLayout, Y, r112, M, s97Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                        public final /* synthetic */ q97 b;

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
                            q97 q97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    q97Var3.d0.d.d = null;
                                    q97Var3.e.e(false);
                                    q97Var3.g(false, false);
                                    q97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    k97 k97Var2 = q97Var3.e;
                                    w97 w97Var2 = q97Var3.d0;
                                    if (q97Var3.a(null) != null) {
                                        if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                            gsb gsbVar = k97Var2.W;
                                            u87 a = q97Var3.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                            y87 y87Var4 = w97Var2.d;
                                            int i72 = k97Var2.u;
                                            y87Var4.e = i72;
                                            int i8 = k97Var2.v;
                                            y87Var4.f = i8;
                                            y87Var4.d = rv1.b(i72, i8, a);
                                            w97Var2.b();
                                            w97Var2.a(true);
                                            break;
                                        } else {
                                            q97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    k97 k97Var3 = q97Var3.e;
                                    w97 w97Var3 = q97Var3.d0;
                                    y87 y87Var5 = w97Var3.d;
                                    int i9 = w97Var3.x;
                                    boolean z72 = w97Var3.b;
                                    if (y87Var5.d != null && !z72) {
                                        y87Var5.d = null;
                                        k97Var3.e(false);
                                        q97Var3.g(false, true);
                                        q97Var3.l(true);
                                        break;
                                    } else if (k97Var3.v - k97Var3.u <= ah7.s1(i9).n4.X1.f()) {
                                        u87 a2 = q97Var3.a(null);
                                        if (a2 != null) {
                                            if (!k97Var3.w()) {
                                                y87Var5.e = 0;
                                                int min = Math.min(ah7.s1(i9).n4.X1.f(), rv1.d(a2));
                                                y87Var5.f = min;
                                                y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                View b7 = q97Var3.b();
                                                if (b7 instanceof md2) {
                                                    k97Var3.Z((md2) b7, y87Var5.e, y87Var5.f);
                                                }
                                                if (!z72) {
                                                    q97Var3.s.getSwipeBack().e(q97Var3.J);
                                                }
                                                q97Var3.g(true, true);
                                                break;
                                            } else {
                                                y87Var5.e = k97Var3.u;
                                                y87Var5.f = k97Var3.v;
                                                gsb gsbVar2 = k97Var3.W;
                                                y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var3.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                w97Var3.b();
                                                w97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        q97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    q97Var3.d0.c(false);
                                    break;
                                case 4:
                                    q97Var3.d0.c(false);
                                    break;
                                case 5:
                                    q97Var3.d0.a(true);
                                    break;
                                case 6:
                                    w97 w97Var4 = q97Var3.d0;
                                    if (!w97Var4.b) {
                                        mt1 mt1Var = (mt1) w97Var4;
                                        mt1Var.a(true);
                                        cw1 cw1Var = mt1Var.I;
                                        cw1Var.F5 = null;
                                        cw1Var.D5 = null;
                                        cw1Var.x5.f(null, null, cw1Var.l6, null);
                                        cw1Var.D6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) w97Var4;
                                        mt1Var2.a(true);
                                        cw1 cw1Var2 = mt1Var2.I;
                                        cw1Var2.D5 = null;
                                        cw1Var2.cc(cw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    q97Var3.d0.c(true);
                                    break;
                                case 8:
                                    q97Var3.d0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) q97Var3.d0;
                                    mt1Var3.a(true);
                                    cw1 cw1Var3 = mt1Var3.I;
                                    cw1Var3.x5.d(null, cw1Var3.l6);
                                    cw1Var3.D6();
                                    break;
                                case 10:
                                    q97Var3.d0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) q97Var3.d0;
                                    mt1Var4.a(true);
                                    cw1 cw1Var4 = mt1Var4.I;
                                    cw1Var4.Y5 = null;
                                    os1 os1Var = cw1Var4.a0;
                                    if (os1Var != null) {
                                        os1Var.M3 = null;
                                        os1Var.N3 = false;
                                    }
                                    y87 y87Var6 = cw1Var4.x5;
                                    if (y87Var6 != null) {
                                        i62 = ((e) cw1Var4).currentAccount;
                                        u87 u87Var = cw1Var4.F5;
                                        y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                    }
                                    cw1Var4.D6();
                                    break;
                                case 12:
                                    y87 y87Var7 = q97Var3.d0.d;
                                    if (y87Var7.o) {
                                        boolean z8 = !y87Var7.q;
                                        y87Var7.q = z8;
                                        q97Var3.H.a(z8, true);
                                        q97Var3.I.a(y87Var7.q, true);
                                        if (q97Var3.r.e.size() > 0 && (message2 = ((u87) q97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = y87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (q97Var3.r.f.size() > 0 && (message = ((u87) q97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = y87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        q97Var3.i();
                                        q97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    y87 y87Var8 = q97Var3.d0.d;
                                    boolean z11 = y87Var8.r;
                                    y87Var8.r = !z11;
                                    q97Var3.F.a(z11, true);
                                    if (q97Var3.r.e.size() > 0 && (message4 = ((u87) q97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = y87Var8.r;
                                    }
                                    if (q97Var3.r.f.size() > 0 && (message3 = ((u87) q97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = y87Var8.r;
                                    }
                                    q97Var3.i();
                                    q97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(j97Var, sye.c(48.0f, -1));
                    frameLayout.addView(j97Var2, sye.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, sye.o(-1, 48));
                    y87Var = y87Var2;
                    r11 = r112;
                }
                if (!y87Var.t && !z2 && !y87Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    a8 a8Var3 = new a8(1, w97Var.G, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.j(qf6.M0(2131745965, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                        public final /* synthetic */ q97 b;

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
                            q97 q97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    q97Var3.d0.d.d = null;
                                    q97Var3.e.e(false);
                                    q97Var3.g(false, false);
                                    q97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    k97 k97Var2 = q97Var3.e;
                                    w97 w97Var2 = q97Var3.d0;
                                    if (q97Var3.a(null) != null) {
                                        if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                            gsb gsbVar = k97Var2.W;
                                            u87 a = q97Var3.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                            y87 y87Var4 = w97Var2.d;
                                            int i72 = k97Var2.u;
                                            y87Var4.e = i72;
                                            int i8 = k97Var2.v;
                                            y87Var4.f = i8;
                                            y87Var4.d = rv1.b(i72, i8, a);
                                            w97Var2.b();
                                            w97Var2.a(true);
                                            break;
                                        } else {
                                            q97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    k97 k97Var3 = q97Var3.e;
                                    w97 w97Var3 = q97Var3.d0;
                                    y87 y87Var5 = w97Var3.d;
                                    int i9 = w97Var3.x;
                                    boolean z72 = w97Var3.b;
                                    if (y87Var5.d != null && !z72) {
                                        y87Var5.d = null;
                                        k97Var3.e(false);
                                        q97Var3.g(false, true);
                                        q97Var3.l(true);
                                        break;
                                    } else if (k97Var3.v - k97Var3.u <= ah7.s1(i9).n4.X1.f()) {
                                        u87 a2 = q97Var3.a(null);
                                        if (a2 != null) {
                                            if (!k97Var3.w()) {
                                                y87Var5.e = 0;
                                                int min = Math.min(ah7.s1(i9).n4.X1.f(), rv1.d(a2));
                                                y87Var5.f = min;
                                                y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                View b72 = q97Var3.b();
                                                if (b72 instanceof md2) {
                                                    k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                                }
                                                if (!z72) {
                                                    q97Var3.s.getSwipeBack().e(q97Var3.J);
                                                }
                                                q97Var3.g(true, true);
                                                break;
                                            } else {
                                                y87Var5.e = k97Var3.u;
                                                y87Var5.f = k97Var3.v;
                                                gsb gsbVar2 = k97Var3.W;
                                                y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var3.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                w97Var3.b();
                                                w97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        q97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    q97Var3.d0.c(false);
                                    break;
                                case 4:
                                    q97Var3.d0.c(false);
                                    break;
                                case 5:
                                    q97Var3.d0.a(true);
                                    break;
                                case 6:
                                    w97 w97Var4 = q97Var3.d0;
                                    if (!w97Var4.b) {
                                        mt1 mt1Var = (mt1) w97Var4;
                                        mt1Var.a(true);
                                        cw1 cw1Var = mt1Var.I;
                                        cw1Var.F5 = null;
                                        cw1Var.D5 = null;
                                        cw1Var.x5.f(null, null, cw1Var.l6, null);
                                        cw1Var.D6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) w97Var4;
                                        mt1Var2.a(true);
                                        cw1 cw1Var2 = mt1Var2.I;
                                        cw1Var2.D5 = null;
                                        cw1Var2.cc(cw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    q97Var3.d0.c(true);
                                    break;
                                case 8:
                                    q97Var3.d0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) q97Var3.d0;
                                    mt1Var3.a(true);
                                    cw1 cw1Var3 = mt1Var3.I;
                                    cw1Var3.x5.d(null, cw1Var3.l6);
                                    cw1Var3.D6();
                                    break;
                                case 10:
                                    q97Var3.d0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) q97Var3.d0;
                                    mt1Var4.a(true);
                                    cw1 cw1Var4 = mt1Var4.I;
                                    cw1Var4.Y5 = null;
                                    os1 os1Var = cw1Var4.a0;
                                    if (os1Var != null) {
                                        os1Var.M3 = null;
                                        os1Var.N3 = false;
                                    }
                                    y87 y87Var6 = cw1Var4.x5;
                                    if (y87Var6 != null) {
                                        i62 = ((e) cw1Var4).currentAccount;
                                        u87 u87Var = cw1Var4.F5;
                                        y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                    }
                                    cw1Var4.D6();
                                    break;
                                case 12:
                                    y87 y87Var7 = q97Var3.d0.d;
                                    if (y87Var7.o) {
                                        boolean z8 = !y87Var7.q;
                                        y87Var7.q = z8;
                                        q97Var3.H.a(z8, true);
                                        q97Var3.I.a(y87Var7.q, true);
                                        if (q97Var3.r.e.size() > 0 && (message2 = ((u87) q97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = y87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (q97Var3.r.f.size() > 0 && (message = ((u87) q97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = y87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        q97Var3.i();
                                        q97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    y87 y87Var8 = q97Var3.d0.d;
                                    boolean z11 = y87Var8.r;
                                    y87Var8.r = !z11;
                                    q97Var3.F.a(z11, true);
                                    if (q97Var3.r.e.size() > 0 && (message4 = ((u87) q97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = y87Var8.r;
                                    }
                                    if (q97Var3.r.f.size() > 0 && (message3 = ((u87) q97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = y87Var8.r;
                                    }
                                    q97Var3.i();
                                    q97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    a8 a8Var4 = new a8(1, w97Var.G, context3, false, false);
                    this.E = a8Var4;
                    a8Var4.j(qf6.M0(2131746142, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                        public final /* synthetic */ q97 b;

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
                            q97 q97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    q97Var3.d0.d.d = null;
                                    q97Var3.e.e(false);
                                    q97Var3.g(false, false);
                                    q97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    k97 k97Var2 = q97Var3.e;
                                    w97 w97Var2 = q97Var3.d0;
                                    if (q97Var3.a(null) != null) {
                                        if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                            gsb gsbVar = k97Var2.W;
                                            u87 a = q97Var3.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                            y87 y87Var4 = w97Var2.d;
                                            int i72 = k97Var2.u;
                                            y87Var4.e = i72;
                                            int i8 = k97Var2.v;
                                            y87Var4.f = i8;
                                            y87Var4.d = rv1.b(i72, i8, a);
                                            w97Var2.b();
                                            w97Var2.a(true);
                                            break;
                                        } else {
                                            q97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    k97 k97Var3 = q97Var3.e;
                                    w97 w97Var3 = q97Var3.d0;
                                    y87 y87Var5 = w97Var3.d;
                                    int i9 = w97Var3.x;
                                    boolean z72 = w97Var3.b;
                                    if (y87Var5.d != null && !z72) {
                                        y87Var5.d = null;
                                        k97Var3.e(false);
                                        q97Var3.g(false, true);
                                        q97Var3.l(true);
                                        break;
                                    } else if (k97Var3.v - k97Var3.u <= ah7.s1(i9).n4.X1.f()) {
                                        u87 a2 = q97Var3.a(null);
                                        if (a2 != null) {
                                            if (!k97Var3.w()) {
                                                y87Var5.e = 0;
                                                int min = Math.min(ah7.s1(i9).n4.X1.f(), rv1.d(a2));
                                                y87Var5.f = min;
                                                y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                View b72 = q97Var3.b();
                                                if (b72 instanceof md2) {
                                                    k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                                }
                                                if (!z72) {
                                                    q97Var3.s.getSwipeBack().e(q97Var3.J);
                                                }
                                                q97Var3.g(true, true);
                                                break;
                                            } else {
                                                y87Var5.e = k97Var3.u;
                                                y87Var5.f = k97Var3.v;
                                                gsb gsbVar2 = k97Var3.W;
                                                y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var3.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                w97Var3.b();
                                                w97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        q97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    q97Var3.d0.c(false);
                                    break;
                                case 4:
                                    q97Var3.d0.c(false);
                                    break;
                                case 5:
                                    q97Var3.d0.a(true);
                                    break;
                                case 6:
                                    w97 w97Var4 = q97Var3.d0;
                                    if (!w97Var4.b) {
                                        mt1 mt1Var = (mt1) w97Var4;
                                        mt1Var.a(true);
                                        cw1 cw1Var = mt1Var.I;
                                        cw1Var.F5 = null;
                                        cw1Var.D5 = null;
                                        cw1Var.x5.f(null, null, cw1Var.l6, null);
                                        cw1Var.D6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) w97Var4;
                                        mt1Var2.a(true);
                                        cw1 cw1Var2 = mt1Var2.I;
                                        cw1Var2.D5 = null;
                                        cw1Var2.cc(cw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    q97Var3.d0.c(true);
                                    break;
                                case 8:
                                    q97Var3.d0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) q97Var3.d0;
                                    mt1Var3.a(true);
                                    cw1 cw1Var3 = mt1Var3.I;
                                    cw1Var3.x5.d(null, cw1Var3.l6);
                                    cw1Var3.D6();
                                    break;
                                case 10:
                                    q97Var3.d0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) q97Var3.d0;
                                    mt1Var4.a(true);
                                    cw1 cw1Var4 = mt1Var4.I;
                                    cw1Var4.Y5 = null;
                                    os1 os1Var = cw1Var4.a0;
                                    if (os1Var != null) {
                                        os1Var.M3 = null;
                                        os1Var.N3 = false;
                                    }
                                    y87 y87Var6 = cw1Var4.x5;
                                    if (y87Var6 != null) {
                                        i62 = ((e) cw1Var4).currentAccount;
                                        u87 u87Var = cw1Var4.F5;
                                        y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                    }
                                    cw1Var4.D6();
                                    break;
                                case 12:
                                    y87 y87Var7 = q97Var3.d0.d;
                                    if (y87Var7.o) {
                                        boolean z8 = !y87Var7.q;
                                        y87Var7.q = z8;
                                        q97Var3.H.a(z8, true);
                                        q97Var3.I.a(y87Var7.q, true);
                                        if (q97Var3.r.e.size() > 0 && (message2 = ((u87) q97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = y87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (q97Var3.r.f.size() > 0 && (message = ((u87) q97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = y87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        q97Var3.i();
                                        q97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    y87 y87Var8 = q97Var3.d0.d;
                                    boolean z11 = y87Var8.r;
                                    y87Var8.r = !z11;
                                    q97Var3.F.a(z11, true);
                                    if (q97Var3.r.e.size() > 0 && (message4 = ((u87) q97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = y87Var8.r;
                                    }
                                    if (q97Var3.r.f.size() > 0 && (message3 = ((u87) q97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = y87Var8.r;
                                    }
                                    q97Var3.i();
                                    q97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, sye.c(f2, -1));
                    frameLayout2.addView(a8Var3, sye.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, sye.o(-1, 48));
                }
                if (!z2 && !y87Var.u) {
                    View j8Var2 = new j8(context3, s97Var);
                    uub.i(j8Var2, uub.K(0.06f, wtb.E8), s97Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var2, sye.o(-1, 8));
                }
                g(y87Var.d != null, false);
                a8 a8Var5 = new a8(1, w97Var.G, context3, false, false);
                a8Var5.j(qf6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                    public final /* synthetic */ q97 b;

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
                        q97 q97Var3 = this.b;
                        switch (b62) {
                            case 0:
                                q97Var3.d0.d.d = null;
                                q97Var3.e.e(false);
                                q97Var3.g(false, false);
                                q97Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                k97 k97Var2 = q97Var3.e;
                                w97 w97Var2 = q97Var3.d0;
                                if (q97Var3.a(null) != null) {
                                    if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                        gsb gsbVar = k97Var2.W;
                                        u87 a = q97Var3.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                        y87 y87Var4 = w97Var2.d;
                                        int i72 = k97Var2.u;
                                        y87Var4.e = i72;
                                        int i8 = k97Var2.v;
                                        y87Var4.f = i8;
                                        y87Var4.d = rv1.b(i72, i8, a);
                                        w97Var2.b();
                                        w97Var2.a(true);
                                        break;
                                    } else {
                                        q97Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                k97 k97Var3 = q97Var3.e;
                                w97 w97Var3 = q97Var3.d0;
                                y87 y87Var5 = w97Var3.d;
                                int i9 = w97Var3.x;
                                boolean z72 = w97Var3.b;
                                if (y87Var5.d != null && !z72) {
                                    y87Var5.d = null;
                                    k97Var3.e(false);
                                    q97Var3.g(false, true);
                                    q97Var3.l(true);
                                    break;
                                } else if (k97Var3.v - k97Var3.u <= ah7.s1(i9).n4.X1.f()) {
                                    u87 a2 = q97Var3.a(null);
                                    if (a2 != null) {
                                        if (!k97Var3.w()) {
                                            y87Var5.e = 0;
                                            int min = Math.min(ah7.s1(i9).n4.X1.f(), rv1.d(a2));
                                            y87Var5.f = min;
                                            y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                            View b72 = q97Var3.b();
                                            if (b72 instanceof md2) {
                                                k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                            }
                                            if (!z72) {
                                                q97Var3.s.getSwipeBack().e(q97Var3.J);
                                            }
                                            q97Var3.g(true, true);
                                            break;
                                        } else {
                                            y87Var5.e = k97Var3.u;
                                            y87Var5.f = k97Var3.v;
                                            gsb gsbVar2 = k97Var3.W;
                                            y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var3.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                            w97Var3.b();
                                            w97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    q97Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                q97Var3.d0.c(false);
                                break;
                            case 4:
                                q97Var3.d0.c(false);
                                break;
                            case 5:
                                q97Var3.d0.a(true);
                                break;
                            case 6:
                                w97 w97Var4 = q97Var3.d0;
                                if (!w97Var4.b) {
                                    mt1 mt1Var = (mt1) w97Var4;
                                    mt1Var.a(true);
                                    cw1 cw1Var = mt1Var.I;
                                    cw1Var.F5 = null;
                                    cw1Var.D5 = null;
                                    cw1Var.x5.f(null, null, cw1Var.l6, null);
                                    cw1Var.D6();
                                    break;
                                } else {
                                    mt1 mt1Var2 = (mt1) w97Var4;
                                    mt1Var2.a(true);
                                    cw1 cw1Var2 = mt1Var2.I;
                                    cw1Var2.D5 = null;
                                    cw1Var2.cc(cw1Var2.F5);
                                    break;
                                }
                            case 7:
                                q97Var3.d0.c(true);
                                break;
                            case 8:
                                q97Var3.d0.a(true);
                                break;
                            case 9:
                                mt1 mt1Var3 = (mt1) q97Var3.d0;
                                mt1Var3.a(true);
                                cw1 cw1Var3 = mt1Var3.I;
                                cw1Var3.x5.d(null, cw1Var3.l6);
                                cw1Var3.D6();
                                break;
                            case 10:
                                q97Var3.d0.a(true);
                                break;
                            case 11:
                                mt1 mt1Var4 = (mt1) q97Var3.d0;
                                mt1Var4.a(true);
                                cw1 cw1Var4 = mt1Var4.I;
                                cw1Var4.Y5 = null;
                                os1 os1Var = cw1Var4.a0;
                                if (os1Var != null) {
                                    os1Var.M3 = null;
                                    os1Var.N3 = false;
                                }
                                y87 y87Var6 = cw1Var4.x5;
                                if (y87Var6 != null) {
                                    i62 = ((e) cw1Var4).currentAccount;
                                    u87 u87Var = cw1Var4.F5;
                                    y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                }
                                cw1Var4.D6();
                                break;
                            case 12:
                                y87 y87Var7 = q97Var3.d0.d;
                                if (y87Var7.o) {
                                    boolean z8 = !y87Var7.q;
                                    y87Var7.q = z8;
                                    q97Var3.H.a(z8, true);
                                    q97Var3.I.a(y87Var7.q, true);
                                    if (q97Var3.r.e.size() > 0 && (message2 = ((u87) q97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = y87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (q97Var3.r.f.size() > 0 && (message = ((u87) q97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = y87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    q97Var3.i();
                                    q97Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                y87 y87Var8 = q97Var3.d0.d;
                                boolean z11 = y87Var8.r;
                                y87Var8.r = !z11;
                                q97Var3.F.a(z11, true);
                                if (q97Var3.r.e.size() > 0 && (message4 = ((u87) q97Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = y87Var8.r;
                                }
                                if (q97Var3.r.f.size() > 0 && (message3 = ((u87) q97Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = y87Var8.r;
                                }
                                q97Var3.i();
                                q97Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var5, sye.o(-1, 48));
                a8 a8Var6 = new a8(1, w97Var.G, context, false, true);
                a8Var6.j(qf6.M0(z4 ? 2131751317 : 2131751316, r11), R.drawable.msg_delete, r11);
                int i8 = wtb.q7;
                int i9 = wtb.p7;
                a8Var6.c(i8, i9);
                a8Var6.h(0.12f, i9);
                final byte b10 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                    public final /* synthetic */ q97 b;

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
                        q97 q97Var3 = this.b;
                        switch (b62) {
                            case 0:
                                q97Var3.d0.d.d = null;
                                q97Var3.e.e(false);
                                q97Var3.g(false, false);
                                q97Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                k97 k97Var2 = q97Var3.e;
                                w97 w97Var2 = q97Var3.d0;
                                if (q97Var3.a(null) != null) {
                                    if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                        gsb gsbVar = k97Var2.W;
                                        u87 a = q97Var3.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                        y87 y87Var4 = w97Var2.d;
                                        int i72 = k97Var2.u;
                                        y87Var4.e = i72;
                                        int i82 = k97Var2.v;
                                        y87Var4.f = i82;
                                        y87Var4.d = rv1.b(i72, i82, a);
                                        w97Var2.b();
                                        w97Var2.a(true);
                                        break;
                                    } else {
                                        q97Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                k97 k97Var3 = q97Var3.e;
                                w97 w97Var3 = q97Var3.d0;
                                y87 y87Var5 = w97Var3.d;
                                int i92 = w97Var3.x;
                                boolean z72 = w97Var3.b;
                                if (y87Var5.d != null && !z72) {
                                    y87Var5.d = null;
                                    k97Var3.e(false);
                                    q97Var3.g(false, true);
                                    q97Var3.l(true);
                                    break;
                                } else if (k97Var3.v - k97Var3.u <= ah7.s1(i92).n4.X1.f()) {
                                    u87 a2 = q97Var3.a(null);
                                    if (a2 != null) {
                                        if (!k97Var3.w()) {
                                            y87Var5.e = 0;
                                            int min = Math.min(ah7.s1(i92).n4.X1.f(), rv1.d(a2));
                                            y87Var5.f = min;
                                            y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                            View b72 = q97Var3.b();
                                            if (b72 instanceof md2) {
                                                k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                            }
                                            if (!z72) {
                                                q97Var3.s.getSwipeBack().e(q97Var3.J);
                                            }
                                            q97Var3.g(true, true);
                                            break;
                                        } else {
                                            y87Var5.e = k97Var3.u;
                                            y87Var5.f = k97Var3.v;
                                            gsb gsbVar2 = k97Var3.W;
                                            y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var3.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                            w97Var3.b();
                                            w97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    q97Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                q97Var3.d0.c(false);
                                break;
                            case 4:
                                q97Var3.d0.c(false);
                                break;
                            case 5:
                                q97Var3.d0.a(true);
                                break;
                            case 6:
                                w97 w97Var4 = q97Var3.d0;
                                if (!w97Var4.b) {
                                    mt1 mt1Var = (mt1) w97Var4;
                                    mt1Var.a(true);
                                    cw1 cw1Var = mt1Var.I;
                                    cw1Var.F5 = null;
                                    cw1Var.D5 = null;
                                    cw1Var.x5.f(null, null, cw1Var.l6, null);
                                    cw1Var.D6();
                                    break;
                                } else {
                                    mt1 mt1Var2 = (mt1) w97Var4;
                                    mt1Var2.a(true);
                                    cw1 cw1Var2 = mt1Var2.I;
                                    cw1Var2.D5 = null;
                                    cw1Var2.cc(cw1Var2.F5);
                                    break;
                                }
                            case 7:
                                q97Var3.d0.c(true);
                                break;
                            case 8:
                                q97Var3.d0.a(true);
                                break;
                            case 9:
                                mt1 mt1Var3 = (mt1) q97Var3.d0;
                                mt1Var3.a(true);
                                cw1 cw1Var3 = mt1Var3.I;
                                cw1Var3.x5.d(null, cw1Var3.l6);
                                cw1Var3.D6();
                                break;
                            case 10:
                                q97Var3.d0.a(true);
                                break;
                            case 11:
                                mt1 mt1Var4 = (mt1) q97Var3.d0;
                                mt1Var4.a(true);
                                cw1 cw1Var4 = mt1Var4.I;
                                cw1Var4.Y5 = null;
                                os1 os1Var = cw1Var4.a0;
                                if (os1Var != null) {
                                    os1Var.M3 = null;
                                    os1Var.N3 = false;
                                }
                                y87 y87Var6 = cw1Var4.x5;
                                if (y87Var6 != null) {
                                    i62 = ((e) cw1Var4).currentAccount;
                                    u87 u87Var = cw1Var4.F5;
                                    y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                }
                                cw1Var4.D6();
                                break;
                            case 12:
                                y87 y87Var7 = q97Var3.d0.d;
                                if (y87Var7.o) {
                                    boolean z8 = !y87Var7.q;
                                    y87Var7.q = z8;
                                    q97Var3.H.a(z8, true);
                                    q97Var3.I.a(y87Var7.q, true);
                                    if (q97Var3.r.e.size() > 0 && (message2 = ((u87) q97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = y87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (q97Var3.r.f.size() > 0 && (message = ((u87) q97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = y87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    q97Var3.i();
                                    q97Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                y87 y87Var8 = q97Var3.d0.d;
                                boolean z11 = y87Var8.r;
                                y87Var8.r = !z11;
                                q97Var3.F.a(z11, true);
                                if (q97Var3.r.e.size() > 0 && (message4 = ((u87) q97Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = y87Var8.r;
                                }
                                if (q97Var3.r.f.size() > 0 && (message3 = ((u87) q97Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = y87Var8.r;
                                }
                                q97Var3.i();
                                q97Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var6, sye.o(-1, 48));
                context2 = context;
                q97Var2 = this;
                viewOutlineProvider = r11;
                i2 = q97Var2.a;
                if (i2 == 1) {
                    q97Var2.r = y87Var.b;
                } else if (i2 == 0) {
                    q97Var2.r = y87Var.a;
                } else if (i2 == 2) {
                    q97Var2.r = y87Var.c;
                }
                m = q97Var2.e.m(context2);
                q97Var2.d = m;
                m.setElevation(pl.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                q97Var2.addView(m, sye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pl.p, 0.0f, 0.0f));
                q97Var2.e.Q(q97Var2.f);
            }
        }
        y87Var = y87Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || y87Var.b == null) {
            final q97 q97Var3 = this;
            q97Var = q97Var3;
            if (i == 2) {
                q97Var = q97Var3;
                if (y87Var.c != null) {
                    v97 v97Var3 = new v97(context, R.raw.position_below, qf6.M0(2131748670, null), R.raw.position_above, qf6.M0(2131748666, null), w97Var.G);
                    q97Var3.F = v97Var3;
                    v97Var3.a(!y87Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(v97Var3, sye.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    q97Var3.G = frameLayout3;
                    int i10 = wtb.I5;
                    fg0 Y2 = wtb.Y(wtb.v0(i10, s97Var), 0, 0);
                    qub M2 = uub.M(i10);
                    frameLayout3.setBackground(Y2);
                    uub.j(frameLayout3, Y2, null, M2, s97Var);
                    v97 v97Var4 = new v97(context, R.raw.media_shrink, qf6.M0(2131748642, null), R.raw.media_enlarge, qf6.M0(2131748641, null), w97Var.G);
                    q97Var3.H = v97Var4;
                    v97Var4.setBackground(null);
                    v97Var4.setVisibility(y87Var.p ? 4 : 0);
                    frameLayout3.addView(v97Var4, sye.o(-1, 48));
                    v97 v97Var5 = new v97(context, R.raw.media_shrink, qf6.M0(2131748628, null), R.raw.media_enlarge, qf6.M0(2131748627, null), w97Var.G);
                    q97Var3.I = v97Var5;
                    v97Var5.setBackground(null);
                    v97Var5.setVisibility(!y87Var.p ? 4 : 0);
                    frameLayout3.setAlpha(y87Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(v97Var5, sye.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, sye.o(-1, 48));
                    frameLayout3.setVisibility((!y87Var.n || y87Var.o) ? 0 : 8);
                    v97Var4.a(y87Var.q, false);
                    v97Var5.a(y87Var.q, false);
                    View j8Var3 = new j8(context, s97Var);
                    uub.i(j8Var3, uub.K(0.06f, wtb.E8), s97Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, sye.o(-1, 8));
                    a8 a8Var7 = new a8(1, w97Var.G, context, false, false);
                    a8Var7.j(qf6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(q97Var3) { // from class: e97
                        public final /* synthetic */ q97 b;

                        {
                            this.b = q97Var3;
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
                            q97 q97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    q97Var32.d0.d.d = null;
                                    q97Var32.e.e(false);
                                    q97Var32.g(false, false);
                                    q97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    k97 k97Var2 = q97Var32.e;
                                    w97 w97Var2 = q97Var32.d0;
                                    if (q97Var32.a(null) != null) {
                                        if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                            gsb gsbVar = k97Var2.W;
                                            u87 a = q97Var32.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                            y87 y87Var4 = w97Var2.d;
                                            int i72 = k97Var2.u;
                                            y87Var4.e = i72;
                                            int i82 = k97Var2.v;
                                            y87Var4.f = i82;
                                            y87Var4.d = rv1.b(i72, i82, a);
                                            w97Var2.b();
                                            w97Var2.a(true);
                                            break;
                                        } else {
                                            q97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    k97 k97Var3 = q97Var32.e;
                                    w97 w97Var3 = q97Var32.d0;
                                    y87 y87Var5 = w97Var3.d;
                                    int i92 = w97Var3.x;
                                    boolean z72 = w97Var3.b;
                                    if (y87Var5.d != null && !z72) {
                                        y87Var5.d = null;
                                        k97Var3.e(false);
                                        q97Var32.g(false, true);
                                        q97Var32.l(true);
                                        break;
                                    } else if (k97Var3.v - k97Var3.u <= ah7.s1(i92).n4.X1.f()) {
                                        u87 a2 = q97Var32.a(null);
                                        if (a2 != null) {
                                            if (!k97Var3.w()) {
                                                y87Var5.e = 0;
                                                int min = Math.min(ah7.s1(i92).n4.X1.f(), rv1.d(a2));
                                                y87Var5.f = min;
                                                y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                View b72 = q97Var32.b();
                                                if (b72 instanceof md2) {
                                                    k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                                }
                                                if (!z72) {
                                                    q97Var32.s.getSwipeBack().e(q97Var32.J);
                                                }
                                                q97Var32.g(true, true);
                                                break;
                                            } else {
                                                y87Var5.e = k97Var3.u;
                                                y87Var5.f = k97Var3.v;
                                                gsb gsbVar2 = k97Var3.W;
                                                y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var32.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                w97Var3.b();
                                                w97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        q97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    q97Var32.d0.c(false);
                                    break;
                                case 4:
                                    q97Var32.d0.c(false);
                                    break;
                                case 5:
                                    q97Var32.d0.a(true);
                                    break;
                                case 6:
                                    w97 w97Var4 = q97Var32.d0;
                                    if (!w97Var4.b) {
                                        mt1 mt1Var = (mt1) w97Var4;
                                        mt1Var.a(true);
                                        cw1 cw1Var = mt1Var.I;
                                        cw1Var.F5 = null;
                                        cw1Var.D5 = null;
                                        cw1Var.x5.f(null, null, cw1Var.l6, null);
                                        cw1Var.D6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) w97Var4;
                                        mt1Var2.a(true);
                                        cw1 cw1Var2 = mt1Var2.I;
                                        cw1Var2.D5 = null;
                                        cw1Var2.cc(cw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    q97Var32.d0.c(true);
                                    break;
                                case 8:
                                    q97Var32.d0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) q97Var32.d0;
                                    mt1Var3.a(true);
                                    cw1 cw1Var3 = mt1Var3.I;
                                    cw1Var3.x5.d(null, cw1Var3.l6);
                                    cw1Var3.D6();
                                    break;
                                case 10:
                                    q97Var32.d0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) q97Var32.d0;
                                    mt1Var4.a(true);
                                    cw1 cw1Var4 = mt1Var4.I;
                                    cw1Var4.Y5 = null;
                                    os1 os1Var = cw1Var4.a0;
                                    if (os1Var != null) {
                                        os1Var.M3 = null;
                                        os1Var.N3 = false;
                                    }
                                    y87 y87Var6 = cw1Var4.x5;
                                    if (y87Var6 != null) {
                                        i62 = ((e) cw1Var4).currentAccount;
                                        u87 u87Var = cw1Var4.F5;
                                        y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                    }
                                    cw1Var4.D6();
                                    break;
                                case 12:
                                    y87 y87Var7 = q97Var32.d0.d;
                                    if (y87Var7.o) {
                                        boolean z8 = !y87Var7.q;
                                        y87Var7.q = z8;
                                        q97Var32.H.a(z8, true);
                                        q97Var32.I.a(y87Var7.q, true);
                                        if (q97Var32.r.e.size() > 0 && (message2 = ((u87) q97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = y87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (q97Var32.r.f.size() > 0 && (message = ((u87) q97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = y87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        q97Var32.i();
                                        q97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    y87 y87Var8 = q97Var32.d0.d;
                                    boolean z11 = y87Var8.r;
                                    y87Var8.r = !z11;
                                    q97Var32.F.a(z11, true);
                                    if (q97Var32.r.e.size() > 0 && (message4 = ((u87) q97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = y87Var8.r;
                                    }
                                    if (q97Var32.r.f.size() > 0 && (message3 = ((u87) q97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = y87Var8.r;
                                    }
                                    q97Var32.i();
                                    q97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, sye.o(-1, 48));
                    a8 a8Var8 = new a8(1, w97Var.G, context, false, true);
                    context2 = context;
                    a8Var8.j(qf6.M0(2131751318, null), R.drawable.msg_delete, null);
                    int i11 = wtb.q7;
                    int i12 = wtb.p7;
                    a8Var8.c(i11, i12);
                    final byte b12 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(q97Var3) { // from class: e97
                        public final /* synthetic */ q97 b;

                        {
                            this.b = q97Var3;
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
                            q97 q97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    q97Var32.d0.d.d = null;
                                    q97Var32.e.e(false);
                                    q97Var32.g(false, false);
                                    q97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    k97 k97Var2 = q97Var32.e;
                                    w97 w97Var2 = q97Var32.d0;
                                    if (q97Var32.a(null) != null) {
                                        if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                            gsb gsbVar = k97Var2.W;
                                            u87 a = q97Var32.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                            y87 y87Var4 = w97Var2.d;
                                            int i72 = k97Var2.u;
                                            y87Var4.e = i72;
                                            int i82 = k97Var2.v;
                                            y87Var4.f = i82;
                                            y87Var4.d = rv1.b(i72, i82, a);
                                            w97Var2.b();
                                            w97Var2.a(true);
                                            break;
                                        } else {
                                            q97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    k97 k97Var3 = q97Var32.e;
                                    w97 w97Var3 = q97Var32.d0;
                                    y87 y87Var5 = w97Var3.d;
                                    int i92 = w97Var3.x;
                                    boolean z72 = w97Var3.b;
                                    if (y87Var5.d != null && !z72) {
                                        y87Var5.d = null;
                                        k97Var3.e(false);
                                        q97Var32.g(false, true);
                                        q97Var32.l(true);
                                        break;
                                    } else if (k97Var3.v - k97Var3.u <= ah7.s1(i92).n4.X1.f()) {
                                        u87 a2 = q97Var32.a(null);
                                        if (a2 != null) {
                                            if (!k97Var3.w()) {
                                                y87Var5.e = 0;
                                                int min = Math.min(ah7.s1(i92).n4.X1.f(), rv1.d(a2));
                                                y87Var5.f = min;
                                                y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                View b72 = q97Var32.b();
                                                if (b72 instanceof md2) {
                                                    k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                                }
                                                if (!z72) {
                                                    q97Var32.s.getSwipeBack().e(q97Var32.J);
                                                }
                                                q97Var32.g(true, true);
                                                break;
                                            } else {
                                                y87Var5.e = k97Var3.u;
                                                y87Var5.f = k97Var3.v;
                                                gsb gsbVar2 = k97Var3.W;
                                                y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var32.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                w97Var3.b();
                                                w97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        q97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    q97Var32.d0.c(false);
                                    break;
                                case 4:
                                    q97Var32.d0.c(false);
                                    break;
                                case 5:
                                    q97Var32.d0.a(true);
                                    break;
                                case 6:
                                    w97 w97Var4 = q97Var32.d0;
                                    if (!w97Var4.b) {
                                        mt1 mt1Var = (mt1) w97Var4;
                                        mt1Var.a(true);
                                        cw1 cw1Var = mt1Var.I;
                                        cw1Var.F5 = null;
                                        cw1Var.D5 = null;
                                        cw1Var.x5.f(null, null, cw1Var.l6, null);
                                        cw1Var.D6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) w97Var4;
                                        mt1Var2.a(true);
                                        cw1 cw1Var2 = mt1Var2.I;
                                        cw1Var2.D5 = null;
                                        cw1Var2.cc(cw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    q97Var32.d0.c(true);
                                    break;
                                case 8:
                                    q97Var32.d0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) q97Var32.d0;
                                    mt1Var3.a(true);
                                    cw1 cw1Var3 = mt1Var3.I;
                                    cw1Var3.x5.d(null, cw1Var3.l6);
                                    cw1Var3.D6();
                                    break;
                                case 10:
                                    q97Var32.d0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) q97Var32.d0;
                                    mt1Var4.a(true);
                                    cw1 cw1Var4 = mt1Var4.I;
                                    cw1Var4.Y5 = null;
                                    os1 os1Var = cw1Var4.a0;
                                    if (os1Var != null) {
                                        os1Var.M3 = null;
                                        os1Var.N3 = false;
                                    }
                                    y87 y87Var6 = cw1Var4.x5;
                                    if (y87Var6 != null) {
                                        i62 = ((e) cw1Var4).currentAccount;
                                        u87 u87Var = cw1Var4.F5;
                                        y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                    }
                                    cw1Var4.D6();
                                    break;
                                case 12:
                                    y87 y87Var7 = q97Var32.d0.d;
                                    if (y87Var7.o) {
                                        boolean z8 = !y87Var7.q;
                                        y87Var7.q = z8;
                                        q97Var32.H.a(z8, true);
                                        q97Var32.I.a(y87Var7.q, true);
                                        if (q97Var32.r.e.size() > 0 && (message2 = ((u87) q97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = y87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (q97Var32.r.f.size() > 0 && (message = ((u87) q97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = y87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        q97Var32.i();
                                        q97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    y87 y87Var8 = q97Var32.d0.d;
                                    boolean z11 = y87Var8.r;
                                    y87Var8.r = !z11;
                                    q97Var32.F.a(z11, true);
                                    if (q97Var32.r.e.size() > 0 && (message4 = ((u87) q97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = y87Var8.r;
                                    }
                                    if (q97Var32.r.f.size() > 0 && (message3 = ((u87) q97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = y87Var8.r;
                                    }
                                    q97Var32.i();
                                    q97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.h(0.12f, i12);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, sye.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(q97Var3) { // from class: e97
                        public final /* synthetic */ q97 b;

                        {
                            this.b = q97Var3;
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
                            q97 q97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    q97Var32.d0.d.d = null;
                                    q97Var32.e.e(false);
                                    q97Var32.g(false, false);
                                    q97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    k97 k97Var2 = q97Var32.e;
                                    w97 w97Var2 = q97Var32.d0;
                                    if (q97Var32.a(null) != null) {
                                        if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                            gsb gsbVar = k97Var2.W;
                                            u87 a = q97Var32.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                            y87 y87Var4 = w97Var2.d;
                                            int i72 = k97Var2.u;
                                            y87Var4.e = i72;
                                            int i82 = k97Var2.v;
                                            y87Var4.f = i82;
                                            y87Var4.d = rv1.b(i72, i82, a);
                                            w97Var2.b();
                                            w97Var2.a(true);
                                            break;
                                        } else {
                                            q97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    k97 k97Var3 = q97Var32.e;
                                    w97 w97Var3 = q97Var32.d0;
                                    y87 y87Var5 = w97Var3.d;
                                    int i92 = w97Var3.x;
                                    boolean z72 = w97Var3.b;
                                    if (y87Var5.d != null && !z72) {
                                        y87Var5.d = null;
                                        k97Var3.e(false);
                                        q97Var32.g(false, true);
                                        q97Var32.l(true);
                                        break;
                                    } else if (k97Var3.v - k97Var3.u <= ah7.s1(i92).n4.X1.f()) {
                                        u87 a2 = q97Var32.a(null);
                                        if (a2 != null) {
                                            if (!k97Var3.w()) {
                                                y87Var5.e = 0;
                                                int min = Math.min(ah7.s1(i92).n4.X1.f(), rv1.d(a2));
                                                y87Var5.f = min;
                                                y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                View b72 = q97Var32.b();
                                                if (b72 instanceof md2) {
                                                    k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                                }
                                                if (!z72) {
                                                    q97Var32.s.getSwipeBack().e(q97Var32.J);
                                                }
                                                q97Var32.g(true, true);
                                                break;
                                            } else {
                                                y87Var5.e = k97Var3.u;
                                                y87Var5.f = k97Var3.v;
                                                gsb gsbVar2 = k97Var3.W;
                                                y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var32.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                w97Var3.b();
                                                w97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        q97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    q97Var32.d0.c(false);
                                    break;
                                case 4:
                                    q97Var32.d0.c(false);
                                    break;
                                case 5:
                                    q97Var32.d0.a(true);
                                    break;
                                case 6:
                                    w97 w97Var4 = q97Var32.d0;
                                    if (!w97Var4.b) {
                                        mt1 mt1Var = (mt1) w97Var4;
                                        mt1Var.a(true);
                                        cw1 cw1Var = mt1Var.I;
                                        cw1Var.F5 = null;
                                        cw1Var.D5 = null;
                                        cw1Var.x5.f(null, null, cw1Var.l6, null);
                                        cw1Var.D6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) w97Var4;
                                        mt1Var2.a(true);
                                        cw1 cw1Var2 = mt1Var2.I;
                                        cw1Var2.D5 = null;
                                        cw1Var2.cc(cw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    q97Var32.d0.c(true);
                                    break;
                                case 8:
                                    q97Var32.d0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) q97Var32.d0;
                                    mt1Var3.a(true);
                                    cw1 cw1Var3 = mt1Var3.I;
                                    cw1Var3.x5.d(null, cw1Var3.l6);
                                    cw1Var3.D6();
                                    break;
                                case 10:
                                    q97Var32.d0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) q97Var32.d0;
                                    mt1Var4.a(true);
                                    cw1 cw1Var4 = mt1Var4.I;
                                    cw1Var4.Y5 = null;
                                    os1 os1Var = cw1Var4.a0;
                                    if (os1Var != null) {
                                        os1Var.M3 = null;
                                        os1Var.N3 = false;
                                    }
                                    y87 y87Var6 = cw1Var4.x5;
                                    if (y87Var6 != null) {
                                        i62 = ((e) cw1Var4).currentAccount;
                                        u87 u87Var = cw1Var4.F5;
                                        y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                    }
                                    cw1Var4.D6();
                                    break;
                                case 12:
                                    y87 y87Var7 = q97Var32.d0.d;
                                    if (y87Var7.o) {
                                        boolean z8 = !y87Var7.q;
                                        y87Var7.q = z8;
                                        q97Var32.H.a(z8, true);
                                        q97Var32.I.a(y87Var7.q, true);
                                        if (q97Var32.r.e.size() > 0 && (message2 = ((u87) q97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = y87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (q97Var32.r.f.size() > 0 && (message = ((u87) q97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = y87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        q97Var32.i();
                                        q97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    y87 y87Var8 = q97Var32.d0.d;
                                    boolean z11 = y87Var8.r;
                                    y87Var8.r = !z11;
                                    q97Var32.F.a(z11, true);
                                    if (q97Var32.r.e.size() > 0 && (message4 = ((u87) q97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = y87Var8.r;
                                    }
                                    if (q97Var32.r.f.size() > 0 && (message3 = ((u87) q97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = y87Var8.r;
                                    }
                                    q97Var32.i();
                                    q97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    v97Var3.setOnClickListener(new View.OnClickListener(q97Var3) { // from class: e97
                        public final /* synthetic */ q97 b;

                        {
                            this.b = q97Var3;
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
                            q97 q97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    q97Var32.d0.d.d = null;
                                    q97Var32.e.e(false);
                                    q97Var32.g(false, false);
                                    q97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    k97 k97Var2 = q97Var32.e;
                                    w97 w97Var2 = q97Var32.d0;
                                    if (q97Var32.a(null) != null) {
                                        if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                            gsb gsbVar = k97Var2.W;
                                            u87 a = q97Var32.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                            y87 y87Var4 = w97Var2.d;
                                            int i72 = k97Var2.u;
                                            y87Var4.e = i72;
                                            int i82 = k97Var2.v;
                                            y87Var4.f = i82;
                                            y87Var4.d = rv1.b(i72, i82, a);
                                            w97Var2.b();
                                            w97Var2.a(true);
                                            break;
                                        } else {
                                            q97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    k97 k97Var3 = q97Var32.e;
                                    w97 w97Var3 = q97Var32.d0;
                                    y87 y87Var5 = w97Var3.d;
                                    int i92 = w97Var3.x;
                                    boolean z72 = w97Var3.b;
                                    if (y87Var5.d != null && !z72) {
                                        y87Var5.d = null;
                                        k97Var3.e(false);
                                        q97Var32.g(false, true);
                                        q97Var32.l(true);
                                        break;
                                    } else if (k97Var3.v - k97Var3.u <= ah7.s1(i92).n4.X1.f()) {
                                        u87 a2 = q97Var32.a(null);
                                        if (a2 != null) {
                                            if (!k97Var3.w()) {
                                                y87Var5.e = 0;
                                                int min = Math.min(ah7.s1(i92).n4.X1.f(), rv1.d(a2));
                                                y87Var5.f = min;
                                                y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                                View b72 = q97Var32.b();
                                                if (b72 instanceof md2) {
                                                    k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                                }
                                                if (!z72) {
                                                    q97Var32.s.getSwipeBack().e(q97Var32.J);
                                                }
                                                q97Var32.g(true, true);
                                                break;
                                            } else {
                                                y87Var5.e = k97Var3.u;
                                                y87Var5.f = k97Var3.v;
                                                gsb gsbVar2 = k97Var3.W;
                                                y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var32.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                                w97Var3.b();
                                                w97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        q97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    q97Var32.d0.c(false);
                                    break;
                                case 4:
                                    q97Var32.d0.c(false);
                                    break;
                                case 5:
                                    q97Var32.d0.a(true);
                                    break;
                                case 6:
                                    w97 w97Var4 = q97Var32.d0;
                                    if (!w97Var4.b) {
                                        mt1 mt1Var = (mt1) w97Var4;
                                        mt1Var.a(true);
                                        cw1 cw1Var = mt1Var.I;
                                        cw1Var.F5 = null;
                                        cw1Var.D5 = null;
                                        cw1Var.x5.f(null, null, cw1Var.l6, null);
                                        cw1Var.D6();
                                        break;
                                    } else {
                                        mt1 mt1Var2 = (mt1) w97Var4;
                                        mt1Var2.a(true);
                                        cw1 cw1Var2 = mt1Var2.I;
                                        cw1Var2.D5 = null;
                                        cw1Var2.cc(cw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    q97Var32.d0.c(true);
                                    break;
                                case 8:
                                    q97Var32.d0.a(true);
                                    break;
                                case 9:
                                    mt1 mt1Var3 = (mt1) q97Var32.d0;
                                    mt1Var3.a(true);
                                    cw1 cw1Var3 = mt1Var3.I;
                                    cw1Var3.x5.d(null, cw1Var3.l6);
                                    cw1Var3.D6();
                                    break;
                                case 10:
                                    q97Var32.d0.a(true);
                                    break;
                                case 11:
                                    mt1 mt1Var4 = (mt1) q97Var32.d0;
                                    mt1Var4.a(true);
                                    cw1 cw1Var4 = mt1Var4.I;
                                    cw1Var4.Y5 = null;
                                    os1 os1Var = cw1Var4.a0;
                                    if (os1Var != null) {
                                        os1Var.M3 = null;
                                        os1Var.N3 = false;
                                    }
                                    y87 y87Var6 = cw1Var4.x5;
                                    if (y87Var6 != null) {
                                        i62 = ((e) cw1Var4).currentAccount;
                                        u87 u87Var = cw1Var4.F5;
                                        y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                                    }
                                    cw1Var4.D6();
                                    break;
                                case 12:
                                    y87 y87Var7 = q97Var32.d0.d;
                                    if (y87Var7.o) {
                                        boolean z8 = !y87Var7.q;
                                        y87Var7.q = z8;
                                        q97Var32.H.a(z8, true);
                                        q97Var32.I.a(y87Var7.q, true);
                                        if (q97Var32.r.e.size() > 0 && (message2 = ((u87) q97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = y87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (q97Var32.r.f.size() > 0 && (message = ((u87) q97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = y87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        q97Var32.i();
                                        q97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    y87 y87Var8 = q97Var32.d0.d;
                                    boolean z11 = y87Var8.r;
                                    y87Var8.r = !z11;
                                    q97Var32.F.a(z11, true);
                                    if (q97Var32.r.e.size() > 0 && (message4 = ((u87) q97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = y87Var8.r;
                                    }
                                    if (q97Var32.r.f.size() > 0 && (message3 = ((u87) q97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = y87Var8.r;
                                    }
                                    q97Var32.i();
                                    q97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    q97Var2 = q97Var3;
                    i2 = q97Var2.a;
                    if (i2 == 1) {
                    }
                    m = q97Var2.e.m(context2);
                    q97Var2.d = m;
                    m.setElevation(pl.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    q97Var2.addView(m, sye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pl.p, 0.0f, 0.0f));
                    q97Var2.e.Q(q97Var2.f);
                }
            }
        } else {
            if (!ygc.h(w97Var.x).p()) {
                for (int i13 = 0; i13 < y87Var.b.e.size(); i13++) {
                    if (((u87) y87Var.b.e.get(i13)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            v97 v97Var6 = new v97(context, R.raw.name_hide, qf6.M0(y87Var.j ? 2131745045 : 2131745044, null), R.raw.name_show, qf6.M0(y87Var.j ? 2131749055 : 2131749054, null), w97Var.G);
            this.s.a(v97Var6, sye.o(-1, 48));
            if (y87Var.g) {
                v97Var = v97Var6;
                v97 v97Var7 = new v97(context, R.raw.caption_hide, qf6.M0(2131745057, null), R.raw.caption_show, qf6.M0(2131749067, null), w97Var.G);
                v97Var7.a(y87Var.l, false);
                this.s.a(v97Var7, sye.o(-1, 48));
                v97Var2 = v97Var7;
            } else {
                v97Var = v97Var6;
                v97Var2 = null;
            }
            a8 a8Var9 = new a8(0, w97Var.G, context, true, false);
            final byte b15 = 7;
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                public final /* synthetic */ q97 b;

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
                    q97 q97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            q97Var32.d0.d.d = null;
                            q97Var32.e.e(false);
                            q97Var32.g(false, false);
                            q97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            k97 k97Var2 = q97Var32.e;
                            w97 w97Var2 = q97Var32.d0;
                            if (q97Var32.a(null) != null) {
                                if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                    gsb gsbVar = k97Var2.W;
                                    u87 a = q97Var32.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                    y87 y87Var4 = w97Var2.d;
                                    int i72 = k97Var2.u;
                                    y87Var4.e = i72;
                                    int i82 = k97Var2.v;
                                    y87Var4.f = i82;
                                    y87Var4.d = rv1.b(i72, i82, a);
                                    w97Var2.b();
                                    w97Var2.a(true);
                                    break;
                                } else {
                                    q97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            k97 k97Var3 = q97Var32.e;
                            w97 w97Var3 = q97Var32.d0;
                            y87 y87Var5 = w97Var3.d;
                            int i92 = w97Var3.x;
                            boolean z72 = w97Var3.b;
                            if (y87Var5.d != null && !z72) {
                                y87Var5.d = null;
                                k97Var3.e(false);
                                q97Var32.g(false, true);
                                q97Var32.l(true);
                                break;
                            } else if (k97Var3.v - k97Var3.u <= ah7.s1(i92).n4.X1.f()) {
                                u87 a2 = q97Var32.a(null);
                                if (a2 != null) {
                                    if (!k97Var3.w()) {
                                        y87Var5.e = 0;
                                        int min = Math.min(ah7.s1(i92).n4.X1.f(), rv1.d(a2));
                                        y87Var5.f = min;
                                        y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                        View b72 = q97Var32.b();
                                        if (b72 instanceof md2) {
                                            k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                        }
                                        if (!z72) {
                                            q97Var32.s.getSwipeBack().e(q97Var32.J);
                                        }
                                        q97Var32.g(true, true);
                                        break;
                                    } else {
                                        y87Var5.e = k97Var3.u;
                                        y87Var5.f = k97Var3.v;
                                        gsb gsbVar2 = k97Var3.W;
                                        y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var32.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                        w97Var3.b();
                                        w97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                q97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            q97Var32.d0.c(false);
                            break;
                        case 4:
                            q97Var32.d0.c(false);
                            break;
                        case 5:
                            q97Var32.d0.a(true);
                            break;
                        case 6:
                            w97 w97Var4 = q97Var32.d0;
                            if (!w97Var4.b) {
                                mt1 mt1Var = (mt1) w97Var4;
                                mt1Var.a(true);
                                cw1 cw1Var = mt1Var.I;
                                cw1Var.F5 = null;
                                cw1Var.D5 = null;
                                cw1Var.x5.f(null, null, cw1Var.l6, null);
                                cw1Var.D6();
                                break;
                            } else {
                                mt1 mt1Var2 = (mt1) w97Var4;
                                mt1Var2.a(true);
                                cw1 cw1Var2 = mt1Var2.I;
                                cw1Var2.D5 = null;
                                cw1Var2.cc(cw1Var2.F5);
                                break;
                            }
                        case 7:
                            q97Var32.d0.c(true);
                            break;
                        case 8:
                            q97Var32.d0.a(true);
                            break;
                        case 9:
                            mt1 mt1Var3 = (mt1) q97Var32.d0;
                            mt1Var3.a(true);
                            cw1 cw1Var3 = mt1Var3.I;
                            cw1Var3.x5.d(null, cw1Var3.l6);
                            cw1Var3.D6();
                            break;
                        case 10:
                            q97Var32.d0.a(true);
                            break;
                        case 11:
                            mt1 mt1Var4 = (mt1) q97Var32.d0;
                            mt1Var4.a(true);
                            cw1 cw1Var4 = mt1Var4.I;
                            cw1Var4.Y5 = null;
                            os1 os1Var = cw1Var4.a0;
                            if (os1Var != null) {
                                os1Var.M3 = null;
                                os1Var.N3 = false;
                            }
                            y87 y87Var6 = cw1Var4.x5;
                            if (y87Var6 != null) {
                                i62 = ((e) cw1Var4).currentAccount;
                                u87 u87Var = cw1Var4.F5;
                                y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                            }
                            cw1Var4.D6();
                            break;
                        case 12:
                            y87 y87Var7 = q97Var32.d0.d;
                            if (y87Var7.o) {
                                boolean z8 = !y87Var7.q;
                                y87Var7.q = z8;
                                q97Var32.H.a(z8, true);
                                q97Var32.I.a(y87Var7.q, true);
                                if (q97Var32.r.e.size() > 0 && (message2 = ((u87) q97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = y87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (q97Var32.r.f.size() > 0 && (message = ((u87) q97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = y87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                q97Var32.i();
                                q97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            y87 y87Var8 = q97Var32.d0.d;
                            boolean z11 = y87Var8.r;
                            y87Var8.r = !z11;
                            q97Var32.F.a(z11, true);
                            if (q97Var32.r.e.size() > 0 && (message4 = ((u87) q97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = y87Var8.r;
                            }
                            if (q97Var32.r.f.size() > 0 && (message3 = ((u87) q97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = y87Var8.r;
                            }
                            q97Var32.i();
                            q97Var32.V = true;
                            break;
                    }
                }
            });
            a8Var9.j(qf6.M0(2131752505, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, sye.o(-1, 48));
            j8 j8Var4 = new j8(context, s97Var);
            uub.i(j8Var4, uub.K(0.06f, wtb.E8), s97Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(j8Var4, sye.o(-1, 8));
            a8 a8Var10 = new a8(1, w97Var.G, context, false, false);
            a8Var10.j(qf6.M0(2131754203, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                public final /* synthetic */ q97 b;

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
                    q97 q97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            q97Var32.d0.d.d = null;
                            q97Var32.e.e(false);
                            q97Var32.g(false, false);
                            q97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            k97 k97Var2 = q97Var32.e;
                            w97 w97Var2 = q97Var32.d0;
                            if (q97Var32.a(null) != null) {
                                if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                    gsb gsbVar = k97Var2.W;
                                    u87 a = q97Var32.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                    y87 y87Var4 = w97Var2.d;
                                    int i72 = k97Var2.u;
                                    y87Var4.e = i72;
                                    int i82 = k97Var2.v;
                                    y87Var4.f = i82;
                                    y87Var4.d = rv1.b(i72, i82, a);
                                    w97Var2.b();
                                    w97Var2.a(true);
                                    break;
                                } else {
                                    q97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            k97 k97Var3 = q97Var32.e;
                            w97 w97Var3 = q97Var32.d0;
                            y87 y87Var5 = w97Var3.d;
                            int i92 = w97Var3.x;
                            boolean z72 = w97Var3.b;
                            if (y87Var5.d != null && !z72) {
                                y87Var5.d = null;
                                k97Var3.e(false);
                                q97Var32.g(false, true);
                                q97Var32.l(true);
                                break;
                            } else if (k97Var3.v - k97Var3.u <= ah7.s1(i92).n4.X1.f()) {
                                u87 a2 = q97Var32.a(null);
                                if (a2 != null) {
                                    if (!k97Var3.w()) {
                                        y87Var5.e = 0;
                                        int min = Math.min(ah7.s1(i92).n4.X1.f(), rv1.d(a2));
                                        y87Var5.f = min;
                                        y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                        View b72 = q97Var32.b();
                                        if (b72 instanceof md2) {
                                            k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                        }
                                        if (!z72) {
                                            q97Var32.s.getSwipeBack().e(q97Var32.J);
                                        }
                                        q97Var32.g(true, true);
                                        break;
                                    } else {
                                        y87Var5.e = k97Var3.u;
                                        y87Var5.f = k97Var3.v;
                                        gsb gsbVar2 = k97Var3.W;
                                        y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var32.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                        w97Var3.b();
                                        w97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                q97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            q97Var32.d0.c(false);
                            break;
                        case 4:
                            q97Var32.d0.c(false);
                            break;
                        case 5:
                            q97Var32.d0.a(true);
                            break;
                        case 6:
                            w97 w97Var4 = q97Var32.d0;
                            if (!w97Var4.b) {
                                mt1 mt1Var = (mt1) w97Var4;
                                mt1Var.a(true);
                                cw1 cw1Var = mt1Var.I;
                                cw1Var.F5 = null;
                                cw1Var.D5 = null;
                                cw1Var.x5.f(null, null, cw1Var.l6, null);
                                cw1Var.D6();
                                break;
                            } else {
                                mt1 mt1Var2 = (mt1) w97Var4;
                                mt1Var2.a(true);
                                cw1 cw1Var2 = mt1Var2.I;
                                cw1Var2.D5 = null;
                                cw1Var2.cc(cw1Var2.F5);
                                break;
                            }
                        case 7:
                            q97Var32.d0.c(true);
                            break;
                        case 8:
                            q97Var32.d0.a(true);
                            break;
                        case 9:
                            mt1 mt1Var3 = (mt1) q97Var32.d0;
                            mt1Var3.a(true);
                            cw1 cw1Var3 = mt1Var3.I;
                            cw1Var3.x5.d(null, cw1Var3.l6);
                            cw1Var3.D6();
                            break;
                        case 10:
                            q97Var32.d0.a(true);
                            break;
                        case 11:
                            mt1 mt1Var4 = (mt1) q97Var32.d0;
                            mt1Var4.a(true);
                            cw1 cw1Var4 = mt1Var4.I;
                            cw1Var4.Y5 = null;
                            os1 os1Var = cw1Var4.a0;
                            if (os1Var != null) {
                                os1Var.M3 = null;
                                os1Var.N3 = false;
                            }
                            y87 y87Var6 = cw1Var4.x5;
                            if (y87Var6 != null) {
                                i62 = ((e) cw1Var4).currentAccount;
                                u87 u87Var = cw1Var4.F5;
                                y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                            }
                            cw1Var4.D6();
                            break;
                        case 12:
                            y87 y87Var7 = q97Var32.d0.d;
                            if (y87Var7.o) {
                                boolean z8 = !y87Var7.q;
                                y87Var7.q = z8;
                                q97Var32.H.a(z8, true);
                                q97Var32.I.a(y87Var7.q, true);
                                if (q97Var32.r.e.size() > 0 && (message2 = ((u87) q97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = y87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (q97Var32.r.f.size() > 0 && (message = ((u87) q97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = y87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                q97Var32.i();
                                q97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            y87 y87Var8 = q97Var32.d0.d;
                            boolean z11 = y87Var8.r;
                            y87Var8.r = !z11;
                            q97Var32.F.a(z11, true);
                            if (q97Var32.r.e.size() > 0 && (message4 = ((u87) q97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = y87Var8.r;
                            }
                            if (q97Var32.r.f.size() > 0 && (message3 = ((u87) q97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = y87Var8.r;
                            }
                            q97Var32.i();
                            q97Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, sye.o(-1, 48));
            a8 a8Var11 = new a8(1, w97Var.G, context, false, true);
            a8Var11.j(qf6.M0(2131751319, null), R.drawable.msg_delete, null);
            int i14 = wtb.q7;
            int i15 = wtb.p7;
            a8Var11.c(i14, i15);
            final byte b17 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: e97
                public final /* synthetic */ q97 b;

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
                    q97 q97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            q97Var32.d0.d.d = null;
                            q97Var32.e.e(false);
                            q97Var32.g(false, false);
                            q97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            k97 k97Var2 = q97Var32.e;
                            w97 w97Var2 = q97Var32.d0;
                            if (q97Var32.a(null) != null) {
                                if (k97Var2.v - k97Var2.u <= ah7.s1(w97Var2.x).n4.X1.f()) {
                                    gsb gsbVar = k97Var2.W;
                                    u87 a = q97Var32.a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                                    y87 y87Var4 = w97Var2.d;
                                    int i72 = k97Var2.u;
                                    y87Var4.e = i72;
                                    int i82 = k97Var2.v;
                                    y87Var4.f = i82;
                                    y87Var4.d = rv1.b(i72, i82, a);
                                    w97Var2.b();
                                    w97Var2.a(true);
                                    break;
                                } else {
                                    q97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            k97 k97Var3 = q97Var32.e;
                            w97 w97Var3 = q97Var32.d0;
                            y87 y87Var5 = w97Var3.d;
                            int i92 = w97Var3.x;
                            boolean z72 = w97Var3.b;
                            if (y87Var5.d != null && !z72) {
                                y87Var5.d = null;
                                k97Var3.e(false);
                                q97Var32.g(false, true);
                                q97Var32.l(true);
                                break;
                            } else if (k97Var3.v - k97Var3.u <= ah7.s1(i92).n4.X1.f()) {
                                u87 a2 = q97Var32.a(null);
                                if (a2 != null) {
                                    if (!k97Var3.w()) {
                                        y87Var5.e = 0;
                                        int min = Math.min(ah7.s1(i92).n4.X1.f(), rv1.d(a2));
                                        y87Var5.f = min;
                                        y87Var5.d = rv1.b(y87Var5.e, min, a2);
                                        View b72 = q97Var32.b();
                                        if (b72 instanceof md2) {
                                            k97Var3.Z((md2) b72, y87Var5.e, y87Var5.f);
                                        }
                                        if (!z72) {
                                            q97Var32.s.getSwipeBack().e(q97Var32.J);
                                        }
                                        q97Var32.g(true, true);
                                        break;
                                    } else {
                                        y87Var5.e = k97Var3.u;
                                        y87Var5.f = k97Var3.v;
                                        gsb gsbVar2 = k97Var3.W;
                                        y87Var5.d = rv1.b(y87Var5.e, y87Var5.f, q97Var32.a(gsbVar2 != null ? ((md2) gsbVar2).getMessageObject() : null));
                                        w97Var3.b();
                                        w97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                q97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            q97Var32.d0.c(false);
                            break;
                        case 4:
                            q97Var32.d0.c(false);
                            break;
                        case 5:
                            q97Var32.d0.a(true);
                            break;
                        case 6:
                            w97 w97Var4 = q97Var32.d0;
                            if (!w97Var4.b) {
                                mt1 mt1Var = (mt1) w97Var4;
                                mt1Var.a(true);
                                cw1 cw1Var = mt1Var.I;
                                cw1Var.F5 = null;
                                cw1Var.D5 = null;
                                cw1Var.x5.f(null, null, cw1Var.l6, null);
                                cw1Var.D6();
                                break;
                            } else {
                                mt1 mt1Var2 = (mt1) w97Var4;
                                mt1Var2.a(true);
                                cw1 cw1Var2 = mt1Var2.I;
                                cw1Var2.D5 = null;
                                cw1Var2.cc(cw1Var2.F5);
                                break;
                            }
                        case 7:
                            q97Var32.d0.c(true);
                            break;
                        case 8:
                            q97Var32.d0.a(true);
                            break;
                        case 9:
                            mt1 mt1Var3 = (mt1) q97Var32.d0;
                            mt1Var3.a(true);
                            cw1 cw1Var3 = mt1Var3.I;
                            cw1Var3.x5.d(null, cw1Var3.l6);
                            cw1Var3.D6();
                            break;
                        case 10:
                            q97Var32.d0.a(true);
                            break;
                        case 11:
                            mt1 mt1Var4 = (mt1) q97Var32.d0;
                            mt1Var4.a(true);
                            cw1 cw1Var4 = mt1Var4.I;
                            cw1Var4.Y5 = null;
                            os1 os1Var = cw1Var4.a0;
                            if (os1Var != null) {
                                os1Var.M3 = null;
                                os1Var.N3 = false;
                            }
                            y87 y87Var6 = cw1Var4.x5;
                            if (y87Var6 != null) {
                                i62 = ((e) cw1Var4).currentAccount;
                                u87 u87Var = cw1Var4.F5;
                                y87Var6.e(i62, null, null, u87Var == cw1Var4.m4 ? null : u87Var, cw1Var4.D5, cw1Var4.H5);
                            }
                            cw1Var4.D6();
                            break;
                        case 12:
                            y87 y87Var7 = q97Var32.d0.d;
                            if (y87Var7.o) {
                                boolean z8 = !y87Var7.q;
                                y87Var7.q = z8;
                                q97Var32.H.a(z8, true);
                                q97Var32.I.a(y87Var7.q, true);
                                if (q97Var32.r.e.size() > 0 && (message2 = ((u87) q97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = y87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (q97Var32.r.f.size() > 0 && (message = ((u87) q97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = y87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                q97Var32.i();
                                q97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            y87 y87Var8 = q97Var32.d0.d;
                            boolean z11 = y87Var8.r;
                            y87Var8.r = !z11;
                            q97Var32.F.a(z11, true);
                            if (q97Var32.r.e.size() > 0 && (message4 = ((u87) q97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = y87Var8.r;
                            }
                            if (q97Var32.r.f.size() > 0 && (message3 = ((u87) q97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = y87Var8.r;
                            }
                            q97Var32.i();
                            q97Var32.V = true;
                            break;
                    }
                }
            });
            a8Var11.h(0.12f, i15);
            this.s.a(a8Var11, sye.o(-1, 48));
            v97 v97Var8 = v97Var;
            v97Var8.a(y87Var.k, false);
            v97 v97Var9 = v97Var2;
            q97 q97Var4 = this;
            v97Var8.setOnClickListener(new i97(this, z, context, v97Var9, v97Var8, (byte) 0));
            q97Var = q97Var4;
            if (v97Var9 != null) {
                v97Var9.setOnClickListener(new vz4(q97Var4, v97Var9, v97Var8, (byte) 8));
                q97Var = q97Var4;
            }
        }
        context2 = context;
        q97Var2 = q97Var;
        i2 = q97Var2.a;
        if (i2 == 1) {
        }
        m = q97Var2.e.m(context2);
        q97Var2.d = m;
        m.setElevation(pl.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        q97Var2.addView(m, sye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / pl.p, 0.0f, 0.0f));
        q97Var2.e.Q(q97Var2.f);
    }

    public final u87 a(u87 u87Var) {
        p87 p87Var;
        y87 y87Var = this.d0.d;
        w87 w87Var = y87Var.a;
        if (w87Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = w87Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (p87Var = (p87) y87Var.a.d.valueAt(0)) == null) {
            return (u87) y87Var.a.e.get(0);
        }
        if (p87Var.i) {
            if (u87Var != null) {
                return u87Var;
            }
            rv1 rv1Var = y87Var.d;
            if (rv1Var != null) {
                return rv1Var.a;
            }
        }
        return p87Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        u87 a = a(null);
        if (a != null) {
            while (true) {
                su suVar = this.f;
                if (i >= suVar.getChildCount()) {
                    break;
                }
                childAt = suVar.getChildAt(i);
                lo5 lo5Var = (lo5) childAt;
                i = (lo5Var.getMessageObject() == null || !(lo5Var.getMessageObject() == a || lo5Var.getMessageObject().f1() == a.f1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final p87 c(u87 u87Var) {
        if (u87Var.d1() == 0) {
            return null;
        }
        p87 p87Var = (p87) this.r.d.get(u87Var.d1());
        if (p87Var == null || (p87Var.d.size() > 1 && p87Var.d(u87Var) != null)) {
            return p87Var;
        }
        return null;
    }

    public final boolean d(md2 md2Var) {
        u87 a;
        if (md2Var == null || md2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return md2Var.getMessageObject() == a || md2Var.getMessageObject().f1() == a.f1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        x91 x91Var = this.b;
        d97 d97Var = this.c;
        if (z) {
            d97Var.setTranslationY(0.0f);
            x91Var.invalidateOutline();
            x91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            d97Var.setTranslationY(i);
            x91Var.invalidateOutline();
            x91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + x91Var.getMeasuredHeight()) - pl.M(2.0f));
        }
        float x = x91Var.getX();
        ksb ksbVar = this.d;
        ksbVar.setTranslationX(x);
        ksbVar.setTranslationY(x91Var.getY());
    }

    public final void f() {
        w97 w97Var = this.d0;
        new c41(w97Var, w97Var.G).I(R.raw.error, qf6.M0(2131746151, null), qf6.M0(2131746150, null)).j();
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
        j97 j97Var = this.x;
        j97 j97Var2 = this.w;
        if (!z2) {
            if (j97Var2 != null) {
                j97Var2.setAlpha(!z ? 1.0f : 0.0f);
                j97Var2.setVisibility(!z ? 0 : 4);
            }
            if (j97Var != null) {
                j97Var.setAlpha(z ? 1.0f : 0.0f);
                j97Var.setVisibility(z ? 0 : 4);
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
        if (j97Var2 != null) {
            j97Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(j97Var2, (Property<j97, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (j97Var != null) {
            j97Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(j97Var, (Property<j97, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.setInterpolator(k63.h);
        this.Q.addListener(new ai4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(md2 md2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            y87 y87Var = this.d0.d;
            if (!y87Var.n && (uRLSpan = y87Var.w) != null && (webPage = y87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                md2Var.t3(uRLSpan);
                return;
            }
        }
        md2Var.t3(null);
    }

    public final void i() {
        int i;
        w97 w97Var = this.d0;
        y87 y87Var = w97Var.d;
        m97 m97Var = this.h;
        if (m97Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            u87 u87Var = (u87) this.r.f.get(i2);
            u87Var.M1 = true;
            u87Var.h2 = w97Var.a;
            boolean z = y87Var.k;
            TLRPC.Message message = u87Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                u87Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                u87Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = y87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = u87Var.k.media;
                        messageMedia2.webpage = y87Var.v;
                        boolean z2 = y87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        u87Var.y = null;
                        u87Var.o0();
                        u87Var.p0 = null;
                        u87Var.q0 = null;
                        u87Var.n0 = null;
                        u87Var.o0 = null;
                        u87Var.r0(true);
                        u87Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (y87Var.l) {
                u87Var.z = null;
            } else {
                u87Var.k0();
            }
            if (u87Var.T3()) {
                x87 x87Var = (x87) u87Var.k.media;
                x87Var.results.total_voters = y87Var.l ? 0 : x87Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !y87Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            m97Var.U((p87) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        w97 w97Var = this.d0;
        boolean z = w97Var.w;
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
            w87 w87Var = this.r;
            if (w87Var == null || i2 == 0 || i2 > w87Var.f.size()) {
                this.S = 0;
            } else {
                int d = a10.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((suVar.getMeasuredHeight() - this.S) + d) - ((int) ((((pl.q.y - (Build.VERSION.SDK_INT >= 35 ? pl.n : 0)) * 0.8f) - this.a0) - pl.M(8.0f))), this.S);
            }
            float z2 = dq1.z(getMeasuredHeight() - pl.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - pl.M(8.0f)), 2.0f, pl.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > pl.M(8.0f)) {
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
        ValueAnimator valueAnimator = w97Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        w97Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: f97
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                q97 q97Var = q97.this;
                int i5 = (int) ((q97Var.S * floatValue) + (i * f3));
                q97Var.U = i5;
                q97Var.e((q97Var.T * floatValue) + (f * f3), i5);
            }
        });
        w97Var.h.setDuration(250L);
        w97Var.h.setInterpolator(qc2.V);
        w97Var.h.addListener(new be5((Object) this, (byte) 18));
        pl.f3(w97Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        u87 u87Var;
        w97 w97Var = this.d0;
        y87 y87Var = w97Var.d;
        if (this.a == 0) {
            k97 k97Var = this.e;
            if (k97Var.v - k97Var.u <= ah7.s1(w97Var.x).n4.X1.f()) {
                gsb gsbVar = k97Var.W;
                u87 a = a(gsbVar != null ? ((md2) gsbVar).getMessageObject() : null);
                if (y87Var.d != null && k97Var.w()) {
                    y87Var.e = k97Var.u;
                    y87Var.f = k97Var.v;
                    if (a != null) {
                        rv1 rv1Var = y87Var.d;
                        if (rv1Var.m || (u87Var = rv1Var.a) == null || u87Var.f1() != a.f1()) {
                            y87Var.d = rv1.b(y87Var.e, y87Var.f, a);
                            w97Var.b();
                        }
                    }
                }
                k97Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        w97 w97Var = this.d0;
        TLRPC.User user = w97Var.n;
        y87 y87Var = w97Var.d;
        TLRPC.Chat chat = w97Var.r;
        d97 d97Var = this.c;
        int i = this.a;
        if (i == 1) {
            w87 w87Var = y87Var.b;
            d97Var.b(qf6.G(w87Var == null ? 0 : w87Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            d97Var.a(!y87Var.h ? y87Var.m ? user != null ? qf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, jx2.m(0, user.first_name, user.last_name)) : (!oe2.T(chat) || chat.megagroup) ? qf6.M0(2131750529, null) : qf6.M0(2131750530, null) : user != null ? qf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, jx2.m(0, user.first_name, user.last_name)) : (!oe2.T(chat) || chat.megagroup) ? qf6.M0(2131750532, null) : qf6.M0(2131750533, null) : !y87Var.k ? user != null ? qf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, jx2.m(0, user.first_name, user.last_name)) : (!oe2.T(chat) || chat.megagroup) ? qf6.M0(2131750529, null) : qf6.M0(2131750530, null) : user != null ? qf6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, jx2.m(0, user.first_name, user.last_name)) : (!oe2.T(chat) || chat.megagroup) ? qf6.M0(2131750532, null) : qf6.M0(2131750533, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    d97Var.b(qf6.M0(2131748291, null), z);
                    d97Var.a(qf6.M0(2131748292, null), z);
                    return;
                }
                return;
            }
            if (y87Var.d == null || !y87Var.a.j) {
                d97Var.b(qf6.M0(2131748288, null), z);
                d97Var.a(y87Var.a.j ? qf6.M0(2131748289, null) : "", z);
            } else {
                d97Var.b(qf6.M0(2131746596, null), z);
                d97Var.a(qf6.M0(2131746595, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            pl.e0(this.f, new xl3(this, (byte) 28));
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
        w97 w97Var = this.d0;
        w97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = w97Var.w;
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
                u87 u87Var = (u87) this.r.f.get(i4);
                u87Var.d2 = w97Var.w ? x91Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - pl.M(16.0f);
                u87Var.S1 = false;
                u87Var.M1 = true;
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
