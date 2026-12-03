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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o97 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final a8 E;
    public final t97 F;
    public final FrameLayout G;
    public final t97 H;
    public final t97 I;
    public final int J;
    public final n17 K;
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
    public final w91 b;
    public int b0;
    public final b97 c;
    public boolean c0;
    public final jsb d;
    public final /* synthetic */ u97 d0;
    public final i97 e;
    public final ru f;
    public final k97 h;
    public final vr n;
    public u87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final h97 w;
    public final h97 x;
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
    public o97(u97 u97Var, Context context, int i) {
        super(r5);
        w87 w87Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        o97 o97Var;
        boolean z;
        t97 t97Var;
        t97 t97Var2;
        o97 o97Var2;
        int i2;
        jsb m;
        boolean z2;
        ?? r11;
        int i3;
        w87 w87Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = u97Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new n17((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new a7(this, (byte) 11));
        byte b3 = 6;
        w91 w91Var = new w91(b3, context3, this);
        this.b = w91Var;
        q97 q97Var = u97Var.G;
        boolean z4 = u97Var.b;
        w87 w87Var3 = u97Var.d;
        Drawable l = ((zv1) q97Var).l();
        if (((zv1) q97Var).f == null) {
            int i4 = wtb.a;
        }
        w91Var.W(l);
        w91Var.setOccupyStatusBar(false);
        w91Var.setOutlineProvider(new am0(this, b3));
        w91Var.setClipToOutline(true);
        w91Var.setElevation(ol.M(4.0f));
        b97 b97Var = new b97(context3, q97Var);
        this.c = b97Var;
        uub.h(wtb.s8, q97Var, b97Var);
        i97 i97Var = new i97(this);
        this.e = i97Var;
        i97Var.D = new us1(this, b);
        byte b4 = 26;
        ru ruVar = new ru(this, context3, q97Var, b4);
        this.f = ruVar;
        k97 k97Var = new k97(this, ruVar, q97Var);
        this.h = k97Var;
        ruVar.setItemAnimator(k97Var);
        ruVar.setOnScrollListener(new gq2(this, b4));
        ruVar.setOnItemClickListener(new l97(this));
        vr vrVar = new vr(this, (byte) 5);
        this.n = vrVar;
        ruVar.setAdapter(vrVar);
        ruVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        z77 z77Var = new z77(this, b);
        byte b5 = 9;
        z77Var.O = new as1(this, b5);
        ruVar.setClipToPadding(false);
        ruVar.setLayoutManager(z77Var);
        ruVar.i(new bs1(b5));
        w91Var.addView(ruVar);
        addView(w91Var, sye.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        w91Var.addView(b97Var, sye.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, q97Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new f97(this, (byte) 1));
        gm0 c = u97Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(h0e.k(q97Var));
        c.r(ol.M(8.0f));
        c.S.e = true;
        c.s(ol.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.c(-2.0f, -2));
        if (i == 0) {
            u87 u87Var = w87Var3.a;
            boolean z5 = w87Var3.s;
            if (u87Var != null) {
                boolean z6 = u87Var.j;
                float f = 48.0f;
                if (!z6 || w87Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    w87Var = w87Var3;
                } else {
                    LinearLayout j = cn9.j(context3, 1);
                    if (z4) {
                        i3 = 2131746144;
                        w87Var2 = w87Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        w87Var2 = w87Var3;
                        obj = null;
                        a8 a8Var = new a8(0, u97Var.G, context3, true, false);
                        a8Var.j(of6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                            public final /* synthetic */ o97 b;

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
                                o97 o97Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        o97Var3.d0.d.d = null;
                                        o97Var3.e.e(false);
                                        o97Var3.g(false, false);
                                        o97Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        i97 i97Var2 = o97Var3.e;
                                        u97 u97Var2 = o97Var3.d0;
                                        if (o97Var3.a(null) != null) {
                                            if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                                fsb fsbVar = i97Var2.W;
                                                s87 a = o97Var3.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                                w87 w87Var4 = u97Var2.d;
                                                int i6 = i97Var2.u;
                                                w87Var4.e = i6;
                                                int i7 = i97Var2.v;
                                                w87Var4.f = i7;
                                                w87Var4.d = qv1.b(i6, i7, a);
                                                u97Var2.b();
                                                u97Var2.a(true);
                                                break;
                                            } else {
                                                o97Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        i97 i97Var3 = o97Var3.e;
                                        u97 u97Var3 = o97Var3.d0;
                                        w87 w87Var5 = u97Var3.d;
                                        int i8 = u97Var3.x;
                                        boolean z7 = u97Var3.b;
                                        if (w87Var5.d != null && !z7) {
                                            w87Var5.d = null;
                                            i97Var3.e(false);
                                            o97Var3.g(false, true);
                                            o97Var3.l(true);
                                            break;
                                        } else if (i97Var3.v - i97Var3.u <= yg7.s1(i8).l4.X1.f()) {
                                            s87 a2 = o97Var3.a(null);
                                            if (a2 != null) {
                                                if (!i97Var3.w()) {
                                                    w87Var5.e = 0;
                                                    int min = Math.min(yg7.s1(i8).l4.X1.f(), qv1.d(a2));
                                                    w87Var5.f = min;
                                                    w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                    View b7 = o97Var3.b();
                                                    if (b7 instanceof ld2) {
                                                        i97Var3.Z((ld2) b7, w87Var5.e, w87Var5.f);
                                                    }
                                                    if (!z7) {
                                                        o97Var3.s.getSwipeBack().e(o97Var3.J);
                                                    }
                                                    o97Var3.g(true, true);
                                                    break;
                                                } else {
                                                    w87Var5.e = i97Var3.u;
                                                    w87Var5.f = i97Var3.v;
                                                    fsb fsbVar2 = i97Var3.W;
                                                    w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var3.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                    u97Var3.b();
                                                    u97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            o97Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        o97Var3.d0.c(false);
                                        break;
                                    case 4:
                                        o97Var3.d0.c(false);
                                        break;
                                    case 5:
                                        o97Var3.d0.a(true);
                                        break;
                                    case 6:
                                        u97 u97Var4 = o97Var3.d0;
                                        if (!u97Var4.b) {
                                            lt1 lt1Var = (lt1) u97Var4;
                                            lt1Var.a(true);
                                            bw1 bw1Var = lt1Var.I;
                                            bw1Var.F5 = null;
                                            bw1Var.D5 = null;
                                            bw1Var.x5.f(null, null, bw1Var.l6, null);
                                            bw1Var.D6();
                                            break;
                                        } else {
                                            lt1 lt1Var2 = (lt1) u97Var4;
                                            lt1Var2.a(true);
                                            bw1 bw1Var2 = lt1Var2.I;
                                            bw1Var2.D5 = null;
                                            bw1Var2.dc(bw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        o97Var3.d0.c(true);
                                        break;
                                    case 8:
                                        o97Var3.d0.a(true);
                                        break;
                                    case 9:
                                        lt1 lt1Var3 = (lt1) o97Var3.d0;
                                        lt1Var3.a(true);
                                        bw1 bw1Var3 = lt1Var3.I;
                                        bw1Var3.x5.d(null, bw1Var3.l6);
                                        bw1Var3.D6();
                                        break;
                                    case 10:
                                        o97Var3.d0.a(true);
                                        break;
                                    case 11:
                                        lt1 lt1Var4 = (lt1) o97Var3.d0;
                                        lt1Var4.a(true);
                                        bw1 bw1Var4 = lt1Var4.I;
                                        bw1Var4.Y5 = null;
                                        ns1 ns1Var = bw1Var4.a0;
                                        if (ns1Var != null) {
                                            ns1Var.M3 = null;
                                            ns1Var.N3 = false;
                                        }
                                        w87 w87Var6 = bw1Var4.x5;
                                        if (w87Var6 != null) {
                                            i5 = ((e) bw1Var4).currentAccount;
                                            s87 s87Var = bw1Var4.F5;
                                            w87Var6.e(i5, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                        }
                                        bw1Var4.D6();
                                        break;
                                    case 12:
                                        w87 w87Var7 = o97Var3.d0.d;
                                        if (w87Var7.o) {
                                            boolean z8 = !w87Var7.q;
                                            w87Var7.q = z8;
                                            o97Var3.H.a(z8, true);
                                            o97Var3.I.a(w87Var7.q, true);
                                            if (o97Var3.r.e.size() > 0 && (message2 = ((s87) o97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = w87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (o97Var3.r.f.size() > 0 && (message = ((s87) o97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = w87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            o97Var3.i();
                                            o97Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        w87 w87Var8 = o97Var3.d0.d;
                                        boolean z11 = w87Var8.r;
                                        w87Var8.r = !z11;
                                        o97Var3.F.a(z11, true);
                                        if (o97Var3.r.e.size() > 0 && (message4 = ((s87) o97Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = w87Var8.r;
                                        }
                                        if (o97Var3.r.f.size() > 0 && (message3 = ((s87) o97Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = w87Var8.r;
                                        }
                                        o97Var3.i();
                                        o97Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var, sye.o(-1, 48));
                        j8 j8Var = new j8(context3, q97Var);
                        uub.i(j8Var, uub.K(0.06f, wtb.E8), q97Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(j8Var, sye.o(-1, 8));
                        a8 a8Var2 = new a8(0, u97Var.G, context3, false, true);
                        i3 = 2131746144;
                        a8Var2.j(of6.M0(2131746144, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                            public final /* synthetic */ o97 b;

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
                                o97 o97Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        o97Var3.d0.d.d = null;
                                        o97Var3.e.e(false);
                                        o97Var3.g(false, false);
                                        o97Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        i97 i97Var2 = o97Var3.e;
                                        u97 u97Var2 = o97Var3.d0;
                                        if (o97Var3.a(null) != null) {
                                            if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                                fsb fsbVar = i97Var2.W;
                                                s87 a = o97Var3.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                                w87 w87Var4 = u97Var2.d;
                                                int i6 = i97Var2.u;
                                                w87Var4.e = i6;
                                                int i7 = i97Var2.v;
                                                w87Var4.f = i7;
                                                w87Var4.d = qv1.b(i6, i7, a);
                                                u97Var2.b();
                                                u97Var2.a(true);
                                                break;
                                            } else {
                                                o97Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        i97 i97Var3 = o97Var3.e;
                                        u97 u97Var3 = o97Var3.d0;
                                        w87 w87Var5 = u97Var3.d;
                                        int i8 = u97Var3.x;
                                        boolean z72 = u97Var3.b;
                                        if (w87Var5.d != null && !z72) {
                                            w87Var5.d = null;
                                            i97Var3.e(false);
                                            o97Var3.g(false, true);
                                            o97Var3.l(true);
                                            break;
                                        } else if (i97Var3.v - i97Var3.u <= yg7.s1(i8).l4.X1.f()) {
                                            s87 a2 = o97Var3.a(null);
                                            if (a2 != null) {
                                                if (!i97Var3.w()) {
                                                    w87Var5.e = 0;
                                                    int min = Math.min(yg7.s1(i8).l4.X1.f(), qv1.d(a2));
                                                    w87Var5.f = min;
                                                    w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                    View b7 = o97Var3.b();
                                                    if (b7 instanceof ld2) {
                                                        i97Var3.Z((ld2) b7, w87Var5.e, w87Var5.f);
                                                    }
                                                    if (!z72) {
                                                        o97Var3.s.getSwipeBack().e(o97Var3.J);
                                                    }
                                                    o97Var3.g(true, true);
                                                    break;
                                                } else {
                                                    w87Var5.e = i97Var3.u;
                                                    w87Var5.f = i97Var3.v;
                                                    fsb fsbVar2 = i97Var3.W;
                                                    w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var3.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                    u97Var3.b();
                                                    u97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            o97Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        o97Var3.d0.c(false);
                                        break;
                                    case 4:
                                        o97Var3.d0.c(false);
                                        break;
                                    case 5:
                                        o97Var3.d0.a(true);
                                        break;
                                    case 6:
                                        u97 u97Var4 = o97Var3.d0;
                                        if (!u97Var4.b) {
                                            lt1 lt1Var = (lt1) u97Var4;
                                            lt1Var.a(true);
                                            bw1 bw1Var = lt1Var.I;
                                            bw1Var.F5 = null;
                                            bw1Var.D5 = null;
                                            bw1Var.x5.f(null, null, bw1Var.l6, null);
                                            bw1Var.D6();
                                            break;
                                        } else {
                                            lt1 lt1Var2 = (lt1) u97Var4;
                                            lt1Var2.a(true);
                                            bw1 bw1Var2 = lt1Var2.I;
                                            bw1Var2.D5 = null;
                                            bw1Var2.dc(bw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        o97Var3.d0.c(true);
                                        break;
                                    case 8:
                                        o97Var3.d0.a(true);
                                        break;
                                    case 9:
                                        lt1 lt1Var3 = (lt1) o97Var3.d0;
                                        lt1Var3.a(true);
                                        bw1 bw1Var3 = lt1Var3.I;
                                        bw1Var3.x5.d(null, bw1Var3.l6);
                                        bw1Var3.D6();
                                        break;
                                    case 10:
                                        o97Var3.d0.a(true);
                                        break;
                                    case 11:
                                        lt1 lt1Var4 = (lt1) o97Var3.d0;
                                        lt1Var4.a(true);
                                        bw1 bw1Var4 = lt1Var4.I;
                                        bw1Var4.Y5 = null;
                                        ns1 ns1Var = bw1Var4.a0;
                                        if (ns1Var != null) {
                                            ns1Var.M3 = null;
                                            ns1Var.N3 = false;
                                        }
                                        w87 w87Var6 = bw1Var4.x5;
                                        if (w87Var6 != null) {
                                            i5 = ((e) bw1Var4).currentAccount;
                                            s87 s87Var = bw1Var4.F5;
                                            w87Var6.e(i5, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                        }
                                        bw1Var4.D6();
                                        break;
                                    case 12:
                                        w87 w87Var7 = o97Var3.d0.d;
                                        if (w87Var7.o) {
                                            boolean z8 = !w87Var7.q;
                                            w87Var7.q = z8;
                                            o97Var3.H.a(z8, true);
                                            o97Var3.I.a(w87Var7.q, true);
                                            if (o97Var3.r.e.size() > 0 && (message2 = ((s87) o97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = w87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (o97Var3.r.f.size() > 0 && (message = ((s87) o97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = w87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            o97Var3.i();
                                            o97Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        w87 w87Var8 = o97Var3.d0.d;
                                        boolean z11 = w87Var8.r;
                                        w87Var8.r = !z11;
                                        o97Var3.F.a(z11, true);
                                        if (o97Var3.r.e.size() > 0 && (message4 = ((s87) o97Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = w87Var8.r;
                                        }
                                        if (o97Var3.r.f.size() > 0 && (message3 = ((s87) o97Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = w87Var8.r;
                                        }
                                        o97Var3.i();
                                        o97Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var2, sye.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i5 = i3;
                    ?? r112 = obj;
                    h97 h97Var = new h97(context, 1, true, false, u97Var.G, (byte) 0);
                    this.w = h97Var;
                    h97Var.j(of6.M0(z4 ? i5 : 2131745368, r112), R.drawable.menu_select_quote, r112);
                    h97 h97Var2 = new h97(context, 1, true, false, u97Var.G, (byte) 1);
                    context3 = context;
                    this.x = h97Var2;
                    h97Var2.j(of6.M0(2131752029, r112), R.drawable.menu_quote_delete, r112);
                    int i6 = wtb.I5;
                    Drawable Y = wtb.Y(wtb.v0(i6, q97Var), 6, 0);
                    qub M = uub.M(i6);
                    frameLayout.setBackground(Y);
                    uub.j(frameLayout, Y, r112, M, q97Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                        public final /* synthetic */ o97 b;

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
                            o97 o97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    o97Var3.d0.d.d = null;
                                    o97Var3.e.e(false);
                                    o97Var3.g(false, false);
                                    o97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    i97 i97Var2 = o97Var3.e;
                                    u97 u97Var2 = o97Var3.d0;
                                    if (o97Var3.a(null) != null) {
                                        if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                            fsb fsbVar = i97Var2.W;
                                            s87 a = o97Var3.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                            w87 w87Var4 = u97Var2.d;
                                            int i62 = i97Var2.u;
                                            w87Var4.e = i62;
                                            int i7 = i97Var2.v;
                                            w87Var4.f = i7;
                                            w87Var4.d = qv1.b(i62, i7, a);
                                            u97Var2.b();
                                            u97Var2.a(true);
                                            break;
                                        } else {
                                            o97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    i97 i97Var3 = o97Var3.e;
                                    u97 u97Var3 = o97Var3.d0;
                                    w87 w87Var5 = u97Var3.d;
                                    int i8 = u97Var3.x;
                                    boolean z72 = u97Var3.b;
                                    if (w87Var5.d != null && !z72) {
                                        w87Var5.d = null;
                                        i97Var3.e(false);
                                        o97Var3.g(false, true);
                                        o97Var3.l(true);
                                        break;
                                    } else if (i97Var3.v - i97Var3.u <= yg7.s1(i8).l4.X1.f()) {
                                        s87 a2 = o97Var3.a(null);
                                        if (a2 != null) {
                                            if (!i97Var3.w()) {
                                                w87Var5.e = 0;
                                                int min = Math.min(yg7.s1(i8).l4.X1.f(), qv1.d(a2));
                                                w87Var5.f = min;
                                                w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                View b7 = o97Var3.b();
                                                if (b7 instanceof ld2) {
                                                    i97Var3.Z((ld2) b7, w87Var5.e, w87Var5.f);
                                                }
                                                if (!z72) {
                                                    o97Var3.s.getSwipeBack().e(o97Var3.J);
                                                }
                                                o97Var3.g(true, true);
                                                break;
                                            } else {
                                                w87Var5.e = i97Var3.u;
                                                w87Var5.f = i97Var3.v;
                                                fsb fsbVar2 = i97Var3.W;
                                                w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var3.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                u97Var3.b();
                                                u97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        o97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    o97Var3.d0.c(false);
                                    break;
                                case 4:
                                    o97Var3.d0.c(false);
                                    break;
                                case 5:
                                    o97Var3.d0.a(true);
                                    break;
                                case 6:
                                    u97 u97Var4 = o97Var3.d0;
                                    if (!u97Var4.b) {
                                        lt1 lt1Var = (lt1) u97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) u97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    o97Var3.d0.c(true);
                                    break;
                                case 8:
                                    o97Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) o97Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    o97Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) o97Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w87 w87Var6 = bw1Var4.x5;
                                    if (w87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        s87 s87Var = bw1Var4.F5;
                                        w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    w87 w87Var7 = o97Var3.d0.d;
                                    if (w87Var7.o) {
                                        boolean z8 = !w87Var7.q;
                                        w87Var7.q = z8;
                                        o97Var3.H.a(z8, true);
                                        o97Var3.I.a(w87Var7.q, true);
                                        if (o97Var3.r.e.size() > 0 && (message2 = ((s87) o97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (o97Var3.r.f.size() > 0 && (message = ((s87) o97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        o97Var3.i();
                                        o97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w87 w87Var8 = o97Var3.d0.d;
                                    boolean z11 = w87Var8.r;
                                    w87Var8.r = !z11;
                                    o97Var3.F.a(z11, true);
                                    if (o97Var3.r.e.size() > 0 && (message4 = ((s87) o97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = w87Var8.r;
                                    }
                                    if (o97Var3.r.f.size() > 0 && (message3 = ((s87) o97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = w87Var8.r;
                                    }
                                    o97Var3.i();
                                    o97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(h97Var, sye.c(48.0f, -1));
                    frameLayout.addView(h97Var2, sye.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, sye.o(-1, 48));
                    w87Var = w87Var2;
                    r11 = r112;
                }
                if (!w87Var.t && !z2 && !w87Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    a8 a8Var3 = new a8(1, u97Var.G, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.j(of6.M0(2131745967, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                        public final /* synthetic */ o97 b;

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
                            o97 o97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    o97Var3.d0.d.d = null;
                                    o97Var3.e.e(false);
                                    o97Var3.g(false, false);
                                    o97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    i97 i97Var2 = o97Var3.e;
                                    u97 u97Var2 = o97Var3.d0;
                                    if (o97Var3.a(null) != null) {
                                        if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                            fsb fsbVar = i97Var2.W;
                                            s87 a = o97Var3.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                            w87 w87Var4 = u97Var2.d;
                                            int i62 = i97Var2.u;
                                            w87Var4.e = i62;
                                            int i7 = i97Var2.v;
                                            w87Var4.f = i7;
                                            w87Var4.d = qv1.b(i62, i7, a);
                                            u97Var2.b();
                                            u97Var2.a(true);
                                            break;
                                        } else {
                                            o97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    i97 i97Var3 = o97Var3.e;
                                    u97 u97Var3 = o97Var3.d0;
                                    w87 w87Var5 = u97Var3.d;
                                    int i8 = u97Var3.x;
                                    boolean z72 = u97Var3.b;
                                    if (w87Var5.d != null && !z72) {
                                        w87Var5.d = null;
                                        i97Var3.e(false);
                                        o97Var3.g(false, true);
                                        o97Var3.l(true);
                                        break;
                                    } else if (i97Var3.v - i97Var3.u <= yg7.s1(i8).l4.X1.f()) {
                                        s87 a2 = o97Var3.a(null);
                                        if (a2 != null) {
                                            if (!i97Var3.w()) {
                                                w87Var5.e = 0;
                                                int min = Math.min(yg7.s1(i8).l4.X1.f(), qv1.d(a2));
                                                w87Var5.f = min;
                                                w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                View b72 = o97Var3.b();
                                                if (b72 instanceof ld2) {
                                                    i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                                }
                                                if (!z72) {
                                                    o97Var3.s.getSwipeBack().e(o97Var3.J);
                                                }
                                                o97Var3.g(true, true);
                                                break;
                                            } else {
                                                w87Var5.e = i97Var3.u;
                                                w87Var5.f = i97Var3.v;
                                                fsb fsbVar2 = i97Var3.W;
                                                w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var3.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                u97Var3.b();
                                                u97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        o97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    o97Var3.d0.c(false);
                                    break;
                                case 4:
                                    o97Var3.d0.c(false);
                                    break;
                                case 5:
                                    o97Var3.d0.a(true);
                                    break;
                                case 6:
                                    u97 u97Var4 = o97Var3.d0;
                                    if (!u97Var4.b) {
                                        lt1 lt1Var = (lt1) u97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) u97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    o97Var3.d0.c(true);
                                    break;
                                case 8:
                                    o97Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) o97Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    o97Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) o97Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w87 w87Var6 = bw1Var4.x5;
                                    if (w87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        s87 s87Var = bw1Var4.F5;
                                        w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    w87 w87Var7 = o97Var3.d0.d;
                                    if (w87Var7.o) {
                                        boolean z8 = !w87Var7.q;
                                        w87Var7.q = z8;
                                        o97Var3.H.a(z8, true);
                                        o97Var3.I.a(w87Var7.q, true);
                                        if (o97Var3.r.e.size() > 0 && (message2 = ((s87) o97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (o97Var3.r.f.size() > 0 && (message = ((s87) o97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        o97Var3.i();
                                        o97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w87 w87Var8 = o97Var3.d0.d;
                                    boolean z11 = w87Var8.r;
                                    w87Var8.r = !z11;
                                    o97Var3.F.a(z11, true);
                                    if (o97Var3.r.e.size() > 0 && (message4 = ((s87) o97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = w87Var8.r;
                                    }
                                    if (o97Var3.r.f.size() > 0 && (message3 = ((s87) o97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = w87Var8.r;
                                    }
                                    o97Var3.i();
                                    o97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    a8 a8Var4 = new a8(1, u97Var.G, context3, false, false);
                    this.E = a8Var4;
                    a8Var4.j(of6.M0(2131746142, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                        public final /* synthetic */ o97 b;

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
                            o97 o97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    o97Var3.d0.d.d = null;
                                    o97Var3.e.e(false);
                                    o97Var3.g(false, false);
                                    o97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    i97 i97Var2 = o97Var3.e;
                                    u97 u97Var2 = o97Var3.d0;
                                    if (o97Var3.a(null) != null) {
                                        if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                            fsb fsbVar = i97Var2.W;
                                            s87 a = o97Var3.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                            w87 w87Var4 = u97Var2.d;
                                            int i62 = i97Var2.u;
                                            w87Var4.e = i62;
                                            int i7 = i97Var2.v;
                                            w87Var4.f = i7;
                                            w87Var4.d = qv1.b(i62, i7, a);
                                            u97Var2.b();
                                            u97Var2.a(true);
                                            break;
                                        } else {
                                            o97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    i97 i97Var3 = o97Var3.e;
                                    u97 u97Var3 = o97Var3.d0;
                                    w87 w87Var5 = u97Var3.d;
                                    int i8 = u97Var3.x;
                                    boolean z72 = u97Var3.b;
                                    if (w87Var5.d != null && !z72) {
                                        w87Var5.d = null;
                                        i97Var3.e(false);
                                        o97Var3.g(false, true);
                                        o97Var3.l(true);
                                        break;
                                    } else if (i97Var3.v - i97Var3.u <= yg7.s1(i8).l4.X1.f()) {
                                        s87 a2 = o97Var3.a(null);
                                        if (a2 != null) {
                                            if (!i97Var3.w()) {
                                                w87Var5.e = 0;
                                                int min = Math.min(yg7.s1(i8).l4.X1.f(), qv1.d(a2));
                                                w87Var5.f = min;
                                                w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                View b72 = o97Var3.b();
                                                if (b72 instanceof ld2) {
                                                    i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                                }
                                                if (!z72) {
                                                    o97Var3.s.getSwipeBack().e(o97Var3.J);
                                                }
                                                o97Var3.g(true, true);
                                                break;
                                            } else {
                                                w87Var5.e = i97Var3.u;
                                                w87Var5.f = i97Var3.v;
                                                fsb fsbVar2 = i97Var3.W;
                                                w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var3.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                u97Var3.b();
                                                u97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        o97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    o97Var3.d0.c(false);
                                    break;
                                case 4:
                                    o97Var3.d0.c(false);
                                    break;
                                case 5:
                                    o97Var3.d0.a(true);
                                    break;
                                case 6:
                                    u97 u97Var4 = o97Var3.d0;
                                    if (!u97Var4.b) {
                                        lt1 lt1Var = (lt1) u97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) u97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    o97Var3.d0.c(true);
                                    break;
                                case 8:
                                    o97Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) o97Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    o97Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) o97Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w87 w87Var6 = bw1Var4.x5;
                                    if (w87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        s87 s87Var = bw1Var4.F5;
                                        w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    w87 w87Var7 = o97Var3.d0.d;
                                    if (w87Var7.o) {
                                        boolean z8 = !w87Var7.q;
                                        w87Var7.q = z8;
                                        o97Var3.H.a(z8, true);
                                        o97Var3.I.a(w87Var7.q, true);
                                        if (o97Var3.r.e.size() > 0 && (message2 = ((s87) o97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (o97Var3.r.f.size() > 0 && (message = ((s87) o97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        o97Var3.i();
                                        o97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w87 w87Var8 = o97Var3.d0.d;
                                    boolean z11 = w87Var8.r;
                                    w87Var8.r = !z11;
                                    o97Var3.F.a(z11, true);
                                    if (o97Var3.r.e.size() > 0 && (message4 = ((s87) o97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = w87Var8.r;
                                    }
                                    if (o97Var3.r.f.size() > 0 && (message3 = ((s87) o97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = w87Var8.r;
                                    }
                                    o97Var3.i();
                                    o97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, sye.c(f2, -1));
                    frameLayout2.addView(a8Var3, sye.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, sye.o(-1, 48));
                }
                if (!z2 && !w87Var.u) {
                    View j8Var2 = new j8(context3, q97Var);
                    uub.i(j8Var2, uub.K(0.06f, wtb.E8), q97Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var2, sye.o(-1, 8));
                }
                g(w87Var.d != null, false);
                a8 a8Var5 = new a8(1, u97Var.G, context3, false, false);
                a8Var5.j(of6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                    public final /* synthetic */ o97 b;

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
                        o97 o97Var3 = this.b;
                        switch (b62) {
                            case 0:
                                o97Var3.d0.d.d = null;
                                o97Var3.e.e(false);
                                o97Var3.g(false, false);
                                o97Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                i97 i97Var2 = o97Var3.e;
                                u97 u97Var2 = o97Var3.d0;
                                if (o97Var3.a(null) != null) {
                                    if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                        fsb fsbVar = i97Var2.W;
                                        s87 a = o97Var3.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                        w87 w87Var4 = u97Var2.d;
                                        int i62 = i97Var2.u;
                                        w87Var4.e = i62;
                                        int i7 = i97Var2.v;
                                        w87Var4.f = i7;
                                        w87Var4.d = qv1.b(i62, i7, a);
                                        u97Var2.b();
                                        u97Var2.a(true);
                                        break;
                                    } else {
                                        o97Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                i97 i97Var3 = o97Var3.e;
                                u97 u97Var3 = o97Var3.d0;
                                w87 w87Var5 = u97Var3.d;
                                int i8 = u97Var3.x;
                                boolean z72 = u97Var3.b;
                                if (w87Var5.d != null && !z72) {
                                    w87Var5.d = null;
                                    i97Var3.e(false);
                                    o97Var3.g(false, true);
                                    o97Var3.l(true);
                                    break;
                                } else if (i97Var3.v - i97Var3.u <= yg7.s1(i8).l4.X1.f()) {
                                    s87 a2 = o97Var3.a(null);
                                    if (a2 != null) {
                                        if (!i97Var3.w()) {
                                            w87Var5.e = 0;
                                            int min = Math.min(yg7.s1(i8).l4.X1.f(), qv1.d(a2));
                                            w87Var5.f = min;
                                            w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                            View b72 = o97Var3.b();
                                            if (b72 instanceof ld2) {
                                                i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                            }
                                            if (!z72) {
                                                o97Var3.s.getSwipeBack().e(o97Var3.J);
                                            }
                                            o97Var3.g(true, true);
                                            break;
                                        } else {
                                            w87Var5.e = i97Var3.u;
                                            w87Var5.f = i97Var3.v;
                                            fsb fsbVar2 = i97Var3.W;
                                            w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var3.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                            u97Var3.b();
                                            u97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    o97Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                o97Var3.d0.c(false);
                                break;
                            case 4:
                                o97Var3.d0.c(false);
                                break;
                            case 5:
                                o97Var3.d0.a(true);
                                break;
                            case 6:
                                u97 u97Var4 = o97Var3.d0;
                                if (!u97Var4.b) {
                                    lt1 lt1Var = (lt1) u97Var4;
                                    lt1Var.a(true);
                                    bw1 bw1Var = lt1Var.I;
                                    bw1Var.F5 = null;
                                    bw1Var.D5 = null;
                                    bw1Var.x5.f(null, null, bw1Var.l6, null);
                                    bw1Var.D6();
                                    break;
                                } else {
                                    lt1 lt1Var2 = (lt1) u97Var4;
                                    lt1Var2.a(true);
                                    bw1 bw1Var2 = lt1Var2.I;
                                    bw1Var2.D5 = null;
                                    bw1Var2.dc(bw1Var2.F5);
                                    break;
                                }
                            case 7:
                                o97Var3.d0.c(true);
                                break;
                            case 8:
                                o97Var3.d0.a(true);
                                break;
                            case 9:
                                lt1 lt1Var3 = (lt1) o97Var3.d0;
                                lt1Var3.a(true);
                                bw1 bw1Var3 = lt1Var3.I;
                                bw1Var3.x5.d(null, bw1Var3.l6);
                                bw1Var3.D6();
                                break;
                            case 10:
                                o97Var3.d0.a(true);
                                break;
                            case 11:
                                lt1 lt1Var4 = (lt1) o97Var3.d0;
                                lt1Var4.a(true);
                                bw1 bw1Var4 = lt1Var4.I;
                                bw1Var4.Y5 = null;
                                ns1 ns1Var = bw1Var4.a0;
                                if (ns1Var != null) {
                                    ns1Var.M3 = null;
                                    ns1Var.N3 = false;
                                }
                                w87 w87Var6 = bw1Var4.x5;
                                if (w87Var6 != null) {
                                    i52 = ((e) bw1Var4).currentAccount;
                                    s87 s87Var = bw1Var4.F5;
                                    w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                }
                                bw1Var4.D6();
                                break;
                            case 12:
                                w87 w87Var7 = o97Var3.d0.d;
                                if (w87Var7.o) {
                                    boolean z8 = !w87Var7.q;
                                    w87Var7.q = z8;
                                    o97Var3.H.a(z8, true);
                                    o97Var3.I.a(w87Var7.q, true);
                                    if (o97Var3.r.e.size() > 0 && (message2 = ((s87) o97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = w87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (o97Var3.r.f.size() > 0 && (message = ((s87) o97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = w87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    o97Var3.i();
                                    o97Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                w87 w87Var8 = o97Var3.d0.d;
                                boolean z11 = w87Var8.r;
                                w87Var8.r = !z11;
                                o97Var3.F.a(z11, true);
                                if (o97Var3.r.e.size() > 0 && (message4 = ((s87) o97Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = w87Var8.r;
                                }
                                if (o97Var3.r.f.size() > 0 && (message3 = ((s87) o97Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = w87Var8.r;
                                }
                                o97Var3.i();
                                o97Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var5, sye.o(-1, 48));
                a8 a8Var6 = new a8(1, u97Var.G, context, false, true);
                a8Var6.j(of6.M0(z4 ? 2131751317 : 2131751316, r11), R.drawable.msg_delete, r11);
                int i7 = wtb.q7;
                int i8 = wtb.p7;
                a8Var6.c(i7, i8);
                a8Var6.h(0.12f, i8);
                final byte b10 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                    public final /* synthetic */ o97 b;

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
                        o97 o97Var3 = this.b;
                        switch (b62) {
                            case 0:
                                o97Var3.d0.d.d = null;
                                o97Var3.e.e(false);
                                o97Var3.g(false, false);
                                o97Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                i97 i97Var2 = o97Var3.e;
                                u97 u97Var2 = o97Var3.d0;
                                if (o97Var3.a(null) != null) {
                                    if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                        fsb fsbVar = i97Var2.W;
                                        s87 a = o97Var3.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                        w87 w87Var4 = u97Var2.d;
                                        int i62 = i97Var2.u;
                                        w87Var4.e = i62;
                                        int i72 = i97Var2.v;
                                        w87Var4.f = i72;
                                        w87Var4.d = qv1.b(i62, i72, a);
                                        u97Var2.b();
                                        u97Var2.a(true);
                                        break;
                                    } else {
                                        o97Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                i97 i97Var3 = o97Var3.e;
                                u97 u97Var3 = o97Var3.d0;
                                w87 w87Var5 = u97Var3.d;
                                int i82 = u97Var3.x;
                                boolean z72 = u97Var3.b;
                                if (w87Var5.d != null && !z72) {
                                    w87Var5.d = null;
                                    i97Var3.e(false);
                                    o97Var3.g(false, true);
                                    o97Var3.l(true);
                                    break;
                                } else if (i97Var3.v - i97Var3.u <= yg7.s1(i82).l4.X1.f()) {
                                    s87 a2 = o97Var3.a(null);
                                    if (a2 != null) {
                                        if (!i97Var3.w()) {
                                            w87Var5.e = 0;
                                            int min = Math.min(yg7.s1(i82).l4.X1.f(), qv1.d(a2));
                                            w87Var5.f = min;
                                            w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                            View b72 = o97Var3.b();
                                            if (b72 instanceof ld2) {
                                                i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                            }
                                            if (!z72) {
                                                o97Var3.s.getSwipeBack().e(o97Var3.J);
                                            }
                                            o97Var3.g(true, true);
                                            break;
                                        } else {
                                            w87Var5.e = i97Var3.u;
                                            w87Var5.f = i97Var3.v;
                                            fsb fsbVar2 = i97Var3.W;
                                            w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var3.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                            u97Var3.b();
                                            u97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    o97Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                o97Var3.d0.c(false);
                                break;
                            case 4:
                                o97Var3.d0.c(false);
                                break;
                            case 5:
                                o97Var3.d0.a(true);
                                break;
                            case 6:
                                u97 u97Var4 = o97Var3.d0;
                                if (!u97Var4.b) {
                                    lt1 lt1Var = (lt1) u97Var4;
                                    lt1Var.a(true);
                                    bw1 bw1Var = lt1Var.I;
                                    bw1Var.F5 = null;
                                    bw1Var.D5 = null;
                                    bw1Var.x5.f(null, null, bw1Var.l6, null);
                                    bw1Var.D6();
                                    break;
                                } else {
                                    lt1 lt1Var2 = (lt1) u97Var4;
                                    lt1Var2.a(true);
                                    bw1 bw1Var2 = lt1Var2.I;
                                    bw1Var2.D5 = null;
                                    bw1Var2.dc(bw1Var2.F5);
                                    break;
                                }
                            case 7:
                                o97Var3.d0.c(true);
                                break;
                            case 8:
                                o97Var3.d0.a(true);
                                break;
                            case 9:
                                lt1 lt1Var3 = (lt1) o97Var3.d0;
                                lt1Var3.a(true);
                                bw1 bw1Var3 = lt1Var3.I;
                                bw1Var3.x5.d(null, bw1Var3.l6);
                                bw1Var3.D6();
                                break;
                            case 10:
                                o97Var3.d0.a(true);
                                break;
                            case 11:
                                lt1 lt1Var4 = (lt1) o97Var3.d0;
                                lt1Var4.a(true);
                                bw1 bw1Var4 = lt1Var4.I;
                                bw1Var4.Y5 = null;
                                ns1 ns1Var = bw1Var4.a0;
                                if (ns1Var != null) {
                                    ns1Var.M3 = null;
                                    ns1Var.N3 = false;
                                }
                                w87 w87Var6 = bw1Var4.x5;
                                if (w87Var6 != null) {
                                    i52 = ((e) bw1Var4).currentAccount;
                                    s87 s87Var = bw1Var4.F5;
                                    w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                }
                                bw1Var4.D6();
                                break;
                            case 12:
                                w87 w87Var7 = o97Var3.d0.d;
                                if (w87Var7.o) {
                                    boolean z8 = !w87Var7.q;
                                    w87Var7.q = z8;
                                    o97Var3.H.a(z8, true);
                                    o97Var3.I.a(w87Var7.q, true);
                                    if (o97Var3.r.e.size() > 0 && (message2 = ((s87) o97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = w87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (o97Var3.r.f.size() > 0 && (message = ((s87) o97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = w87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    o97Var3.i();
                                    o97Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                w87 w87Var8 = o97Var3.d0.d;
                                boolean z11 = w87Var8.r;
                                w87Var8.r = !z11;
                                o97Var3.F.a(z11, true);
                                if (o97Var3.r.e.size() > 0 && (message4 = ((s87) o97Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = w87Var8.r;
                                }
                                if (o97Var3.r.f.size() > 0 && (message3 = ((s87) o97Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = w87Var8.r;
                                }
                                o97Var3.i();
                                o97Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var6, sye.o(-1, 48));
                context2 = context;
                o97Var2 = this;
                viewOutlineProvider = r11;
                i2 = o97Var2.a;
                if (i2 == 1) {
                    o97Var2.r = w87Var.b;
                } else if (i2 == 0) {
                    o97Var2.r = w87Var.a;
                } else if (i2 == 2) {
                    o97Var2.r = w87Var.c;
                }
                m = o97Var2.e.m(context2);
                o97Var2.d = m;
                m.setElevation(ol.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                o97Var2.addView(m, sye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ol.p, 0.0f, 0.0f));
                o97Var2.e.Q(o97Var2.f);
            }
        }
        w87Var = w87Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || w87Var.b == null) {
            final o97 o97Var3 = this;
            o97Var = o97Var3;
            if (i == 2) {
                o97Var = o97Var3;
                if (w87Var.c != null) {
                    t97 t97Var3 = new t97(context, R.raw.position_below, of6.M0(2131748670, null), R.raw.position_above, of6.M0(2131748666, null), u97Var.G);
                    o97Var3.F = t97Var3;
                    t97Var3.a(!w87Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(t97Var3, sye.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    o97Var3.G = frameLayout3;
                    int i9 = wtb.I5;
                    eg0 Y2 = wtb.Y(wtb.v0(i9, q97Var), 0, 0);
                    qub M2 = uub.M(i9);
                    frameLayout3.setBackground(Y2);
                    uub.j(frameLayout3, Y2, null, M2, q97Var);
                    t97 t97Var4 = new t97(context, R.raw.media_shrink, of6.M0(2131748642, null), R.raw.media_enlarge, of6.M0(2131748641, null), u97Var.G);
                    o97Var3.H = t97Var4;
                    t97Var4.setBackground(null);
                    t97Var4.setVisibility(w87Var.p ? 4 : 0);
                    frameLayout3.addView(t97Var4, sye.o(-1, 48));
                    t97 t97Var5 = new t97(context, R.raw.media_shrink, of6.M0(2131748628, null), R.raw.media_enlarge, of6.M0(2131748627, null), u97Var.G);
                    o97Var3.I = t97Var5;
                    t97Var5.setBackground(null);
                    t97Var5.setVisibility(!w87Var.p ? 4 : 0);
                    frameLayout3.setAlpha(w87Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(t97Var5, sye.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, sye.o(-1, 48));
                    frameLayout3.setVisibility((!w87Var.n || w87Var.o) ? 0 : 8);
                    t97Var4.a(w87Var.q, false);
                    t97Var5.a(w87Var.q, false);
                    View j8Var3 = new j8(context, q97Var);
                    uub.i(j8Var3, uub.K(0.06f, wtb.E8), q97Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, sye.o(-1, 8));
                    a8 a8Var7 = new a8(1, u97Var.G, context, false, false);
                    a8Var7.j(of6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(o97Var3) { // from class: c97
                        public final /* synthetic */ o97 b;

                        {
                            this.b = o97Var3;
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
                            o97 o97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    o97Var32.d0.d.d = null;
                                    o97Var32.e.e(false);
                                    o97Var32.g(false, false);
                                    o97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    i97 i97Var2 = o97Var32.e;
                                    u97 u97Var2 = o97Var32.d0;
                                    if (o97Var32.a(null) != null) {
                                        if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                            fsb fsbVar = i97Var2.W;
                                            s87 a = o97Var32.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                            w87 w87Var4 = u97Var2.d;
                                            int i62 = i97Var2.u;
                                            w87Var4.e = i62;
                                            int i72 = i97Var2.v;
                                            w87Var4.f = i72;
                                            w87Var4.d = qv1.b(i62, i72, a);
                                            u97Var2.b();
                                            u97Var2.a(true);
                                            break;
                                        } else {
                                            o97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    i97 i97Var3 = o97Var32.e;
                                    u97 u97Var3 = o97Var32.d0;
                                    w87 w87Var5 = u97Var3.d;
                                    int i82 = u97Var3.x;
                                    boolean z72 = u97Var3.b;
                                    if (w87Var5.d != null && !z72) {
                                        w87Var5.d = null;
                                        i97Var3.e(false);
                                        o97Var32.g(false, true);
                                        o97Var32.l(true);
                                        break;
                                    } else if (i97Var3.v - i97Var3.u <= yg7.s1(i82).l4.X1.f()) {
                                        s87 a2 = o97Var32.a(null);
                                        if (a2 != null) {
                                            if (!i97Var3.w()) {
                                                w87Var5.e = 0;
                                                int min = Math.min(yg7.s1(i82).l4.X1.f(), qv1.d(a2));
                                                w87Var5.f = min;
                                                w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                View b72 = o97Var32.b();
                                                if (b72 instanceof ld2) {
                                                    i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                                }
                                                if (!z72) {
                                                    o97Var32.s.getSwipeBack().e(o97Var32.J);
                                                }
                                                o97Var32.g(true, true);
                                                break;
                                            } else {
                                                w87Var5.e = i97Var3.u;
                                                w87Var5.f = i97Var3.v;
                                                fsb fsbVar2 = i97Var3.W;
                                                w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var32.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                u97Var3.b();
                                                u97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        o97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    o97Var32.d0.c(false);
                                    break;
                                case 4:
                                    o97Var32.d0.c(false);
                                    break;
                                case 5:
                                    o97Var32.d0.a(true);
                                    break;
                                case 6:
                                    u97 u97Var4 = o97Var32.d0;
                                    if (!u97Var4.b) {
                                        lt1 lt1Var = (lt1) u97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) u97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    o97Var32.d0.c(true);
                                    break;
                                case 8:
                                    o97Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) o97Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    o97Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) o97Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w87 w87Var6 = bw1Var4.x5;
                                    if (w87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        s87 s87Var = bw1Var4.F5;
                                        w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    w87 w87Var7 = o97Var32.d0.d;
                                    if (w87Var7.o) {
                                        boolean z8 = !w87Var7.q;
                                        w87Var7.q = z8;
                                        o97Var32.H.a(z8, true);
                                        o97Var32.I.a(w87Var7.q, true);
                                        if (o97Var32.r.e.size() > 0 && (message2 = ((s87) o97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (o97Var32.r.f.size() > 0 && (message = ((s87) o97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        o97Var32.i();
                                        o97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w87 w87Var8 = o97Var32.d0.d;
                                    boolean z11 = w87Var8.r;
                                    w87Var8.r = !z11;
                                    o97Var32.F.a(z11, true);
                                    if (o97Var32.r.e.size() > 0 && (message4 = ((s87) o97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = w87Var8.r;
                                    }
                                    if (o97Var32.r.f.size() > 0 && (message3 = ((s87) o97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = w87Var8.r;
                                    }
                                    o97Var32.i();
                                    o97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, sye.o(-1, 48));
                    a8 a8Var8 = new a8(1, u97Var.G, context, false, true);
                    context2 = context;
                    a8Var8.j(of6.M0(2131751318, null), R.drawable.msg_delete, null);
                    int i10 = wtb.q7;
                    int i11 = wtb.p7;
                    a8Var8.c(i10, i11);
                    final byte b12 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(o97Var3) { // from class: c97
                        public final /* synthetic */ o97 b;

                        {
                            this.b = o97Var3;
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
                            o97 o97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    o97Var32.d0.d.d = null;
                                    o97Var32.e.e(false);
                                    o97Var32.g(false, false);
                                    o97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    i97 i97Var2 = o97Var32.e;
                                    u97 u97Var2 = o97Var32.d0;
                                    if (o97Var32.a(null) != null) {
                                        if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                            fsb fsbVar = i97Var2.W;
                                            s87 a = o97Var32.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                            w87 w87Var4 = u97Var2.d;
                                            int i62 = i97Var2.u;
                                            w87Var4.e = i62;
                                            int i72 = i97Var2.v;
                                            w87Var4.f = i72;
                                            w87Var4.d = qv1.b(i62, i72, a);
                                            u97Var2.b();
                                            u97Var2.a(true);
                                            break;
                                        } else {
                                            o97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    i97 i97Var3 = o97Var32.e;
                                    u97 u97Var3 = o97Var32.d0;
                                    w87 w87Var5 = u97Var3.d;
                                    int i82 = u97Var3.x;
                                    boolean z72 = u97Var3.b;
                                    if (w87Var5.d != null && !z72) {
                                        w87Var5.d = null;
                                        i97Var3.e(false);
                                        o97Var32.g(false, true);
                                        o97Var32.l(true);
                                        break;
                                    } else if (i97Var3.v - i97Var3.u <= yg7.s1(i82).l4.X1.f()) {
                                        s87 a2 = o97Var32.a(null);
                                        if (a2 != null) {
                                            if (!i97Var3.w()) {
                                                w87Var5.e = 0;
                                                int min = Math.min(yg7.s1(i82).l4.X1.f(), qv1.d(a2));
                                                w87Var5.f = min;
                                                w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                View b72 = o97Var32.b();
                                                if (b72 instanceof ld2) {
                                                    i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                                }
                                                if (!z72) {
                                                    o97Var32.s.getSwipeBack().e(o97Var32.J);
                                                }
                                                o97Var32.g(true, true);
                                                break;
                                            } else {
                                                w87Var5.e = i97Var3.u;
                                                w87Var5.f = i97Var3.v;
                                                fsb fsbVar2 = i97Var3.W;
                                                w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var32.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                u97Var3.b();
                                                u97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        o97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    o97Var32.d0.c(false);
                                    break;
                                case 4:
                                    o97Var32.d0.c(false);
                                    break;
                                case 5:
                                    o97Var32.d0.a(true);
                                    break;
                                case 6:
                                    u97 u97Var4 = o97Var32.d0;
                                    if (!u97Var4.b) {
                                        lt1 lt1Var = (lt1) u97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) u97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    o97Var32.d0.c(true);
                                    break;
                                case 8:
                                    o97Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) o97Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    o97Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) o97Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w87 w87Var6 = bw1Var4.x5;
                                    if (w87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        s87 s87Var = bw1Var4.F5;
                                        w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    w87 w87Var7 = o97Var32.d0.d;
                                    if (w87Var7.o) {
                                        boolean z8 = !w87Var7.q;
                                        w87Var7.q = z8;
                                        o97Var32.H.a(z8, true);
                                        o97Var32.I.a(w87Var7.q, true);
                                        if (o97Var32.r.e.size() > 0 && (message2 = ((s87) o97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (o97Var32.r.f.size() > 0 && (message = ((s87) o97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        o97Var32.i();
                                        o97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w87 w87Var8 = o97Var32.d0.d;
                                    boolean z11 = w87Var8.r;
                                    w87Var8.r = !z11;
                                    o97Var32.F.a(z11, true);
                                    if (o97Var32.r.e.size() > 0 && (message4 = ((s87) o97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = w87Var8.r;
                                    }
                                    if (o97Var32.r.f.size() > 0 && (message3 = ((s87) o97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = w87Var8.r;
                                    }
                                    o97Var32.i();
                                    o97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.h(0.12f, i11);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, sye.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(o97Var3) { // from class: c97
                        public final /* synthetic */ o97 b;

                        {
                            this.b = o97Var3;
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
                            o97 o97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    o97Var32.d0.d.d = null;
                                    o97Var32.e.e(false);
                                    o97Var32.g(false, false);
                                    o97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    i97 i97Var2 = o97Var32.e;
                                    u97 u97Var2 = o97Var32.d0;
                                    if (o97Var32.a(null) != null) {
                                        if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                            fsb fsbVar = i97Var2.W;
                                            s87 a = o97Var32.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                            w87 w87Var4 = u97Var2.d;
                                            int i62 = i97Var2.u;
                                            w87Var4.e = i62;
                                            int i72 = i97Var2.v;
                                            w87Var4.f = i72;
                                            w87Var4.d = qv1.b(i62, i72, a);
                                            u97Var2.b();
                                            u97Var2.a(true);
                                            break;
                                        } else {
                                            o97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    i97 i97Var3 = o97Var32.e;
                                    u97 u97Var3 = o97Var32.d0;
                                    w87 w87Var5 = u97Var3.d;
                                    int i82 = u97Var3.x;
                                    boolean z72 = u97Var3.b;
                                    if (w87Var5.d != null && !z72) {
                                        w87Var5.d = null;
                                        i97Var3.e(false);
                                        o97Var32.g(false, true);
                                        o97Var32.l(true);
                                        break;
                                    } else if (i97Var3.v - i97Var3.u <= yg7.s1(i82).l4.X1.f()) {
                                        s87 a2 = o97Var32.a(null);
                                        if (a2 != null) {
                                            if (!i97Var3.w()) {
                                                w87Var5.e = 0;
                                                int min = Math.min(yg7.s1(i82).l4.X1.f(), qv1.d(a2));
                                                w87Var5.f = min;
                                                w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                View b72 = o97Var32.b();
                                                if (b72 instanceof ld2) {
                                                    i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                                }
                                                if (!z72) {
                                                    o97Var32.s.getSwipeBack().e(o97Var32.J);
                                                }
                                                o97Var32.g(true, true);
                                                break;
                                            } else {
                                                w87Var5.e = i97Var3.u;
                                                w87Var5.f = i97Var3.v;
                                                fsb fsbVar2 = i97Var3.W;
                                                w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var32.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                u97Var3.b();
                                                u97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        o97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    o97Var32.d0.c(false);
                                    break;
                                case 4:
                                    o97Var32.d0.c(false);
                                    break;
                                case 5:
                                    o97Var32.d0.a(true);
                                    break;
                                case 6:
                                    u97 u97Var4 = o97Var32.d0;
                                    if (!u97Var4.b) {
                                        lt1 lt1Var = (lt1) u97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) u97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    o97Var32.d0.c(true);
                                    break;
                                case 8:
                                    o97Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) o97Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    o97Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) o97Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w87 w87Var6 = bw1Var4.x5;
                                    if (w87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        s87 s87Var = bw1Var4.F5;
                                        w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    w87 w87Var7 = o97Var32.d0.d;
                                    if (w87Var7.o) {
                                        boolean z8 = !w87Var7.q;
                                        w87Var7.q = z8;
                                        o97Var32.H.a(z8, true);
                                        o97Var32.I.a(w87Var7.q, true);
                                        if (o97Var32.r.e.size() > 0 && (message2 = ((s87) o97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (o97Var32.r.f.size() > 0 && (message = ((s87) o97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        o97Var32.i();
                                        o97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w87 w87Var8 = o97Var32.d0.d;
                                    boolean z11 = w87Var8.r;
                                    w87Var8.r = !z11;
                                    o97Var32.F.a(z11, true);
                                    if (o97Var32.r.e.size() > 0 && (message4 = ((s87) o97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = w87Var8.r;
                                    }
                                    if (o97Var32.r.f.size() > 0 && (message3 = ((s87) o97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = w87Var8.r;
                                    }
                                    o97Var32.i();
                                    o97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    t97Var3.setOnClickListener(new View.OnClickListener(o97Var3) { // from class: c97
                        public final /* synthetic */ o97 b;

                        {
                            this.b = o97Var3;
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
                            o97 o97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    o97Var32.d0.d.d = null;
                                    o97Var32.e.e(false);
                                    o97Var32.g(false, false);
                                    o97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    i97 i97Var2 = o97Var32.e;
                                    u97 u97Var2 = o97Var32.d0;
                                    if (o97Var32.a(null) != null) {
                                        if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                            fsb fsbVar = i97Var2.W;
                                            s87 a = o97Var32.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                            w87 w87Var4 = u97Var2.d;
                                            int i62 = i97Var2.u;
                                            w87Var4.e = i62;
                                            int i72 = i97Var2.v;
                                            w87Var4.f = i72;
                                            w87Var4.d = qv1.b(i62, i72, a);
                                            u97Var2.b();
                                            u97Var2.a(true);
                                            break;
                                        } else {
                                            o97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    i97 i97Var3 = o97Var32.e;
                                    u97 u97Var3 = o97Var32.d0;
                                    w87 w87Var5 = u97Var3.d;
                                    int i82 = u97Var3.x;
                                    boolean z72 = u97Var3.b;
                                    if (w87Var5.d != null && !z72) {
                                        w87Var5.d = null;
                                        i97Var3.e(false);
                                        o97Var32.g(false, true);
                                        o97Var32.l(true);
                                        break;
                                    } else if (i97Var3.v - i97Var3.u <= yg7.s1(i82).l4.X1.f()) {
                                        s87 a2 = o97Var32.a(null);
                                        if (a2 != null) {
                                            if (!i97Var3.w()) {
                                                w87Var5.e = 0;
                                                int min = Math.min(yg7.s1(i82).l4.X1.f(), qv1.d(a2));
                                                w87Var5.f = min;
                                                w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                                View b72 = o97Var32.b();
                                                if (b72 instanceof ld2) {
                                                    i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                                }
                                                if (!z72) {
                                                    o97Var32.s.getSwipeBack().e(o97Var32.J);
                                                }
                                                o97Var32.g(true, true);
                                                break;
                                            } else {
                                                w87Var5.e = i97Var3.u;
                                                w87Var5.f = i97Var3.v;
                                                fsb fsbVar2 = i97Var3.W;
                                                w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var32.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                                u97Var3.b();
                                                u97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        o97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    o97Var32.d0.c(false);
                                    break;
                                case 4:
                                    o97Var32.d0.c(false);
                                    break;
                                case 5:
                                    o97Var32.d0.a(true);
                                    break;
                                case 6:
                                    u97 u97Var4 = o97Var32.d0;
                                    if (!u97Var4.b) {
                                        lt1 lt1Var = (lt1) u97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) u97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    o97Var32.d0.c(true);
                                    break;
                                case 8:
                                    o97Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) o97Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    o97Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) o97Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    w87 w87Var6 = bw1Var4.x5;
                                    if (w87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        s87 s87Var = bw1Var4.F5;
                                        w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    w87 w87Var7 = o97Var32.d0.d;
                                    if (w87Var7.o) {
                                        boolean z8 = !w87Var7.q;
                                        w87Var7.q = z8;
                                        o97Var32.H.a(z8, true);
                                        o97Var32.I.a(w87Var7.q, true);
                                        if (o97Var32.r.e.size() > 0 && (message2 = ((s87) o97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = w87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (o97Var32.r.f.size() > 0 && (message = ((s87) o97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = w87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        o97Var32.i();
                                        o97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    w87 w87Var8 = o97Var32.d0.d;
                                    boolean z11 = w87Var8.r;
                                    w87Var8.r = !z11;
                                    o97Var32.F.a(z11, true);
                                    if (o97Var32.r.e.size() > 0 && (message4 = ((s87) o97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = w87Var8.r;
                                    }
                                    if (o97Var32.r.f.size() > 0 && (message3 = ((s87) o97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = w87Var8.r;
                                    }
                                    o97Var32.i();
                                    o97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    o97Var2 = o97Var3;
                    i2 = o97Var2.a;
                    if (i2 == 1) {
                    }
                    m = o97Var2.e.m(context2);
                    o97Var2.d = m;
                    m.setElevation(ol.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    o97Var2.addView(m, sye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ol.p, 0.0f, 0.0f));
                    o97Var2.e.Q(o97Var2.f);
                }
            }
        } else {
            if (!xgc.h(u97Var.x).p()) {
                for (int i12 = 0; i12 < w87Var.b.e.size(); i12++) {
                    if (((s87) w87Var.b.e.get(i12)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            t97 t97Var6 = new t97(context, R.raw.name_hide, of6.M0(w87Var.j ? 2131745047 : 2131745046, null), R.raw.name_show, of6.M0(w87Var.j ? 2131749055 : 2131749054, null), u97Var.G);
            this.s.a(t97Var6, sye.o(-1, 48));
            if (w87Var.g) {
                t97Var = t97Var6;
                t97 t97Var7 = new t97(context, R.raw.caption_hide, of6.M0(2131745059, null), R.raw.caption_show, of6.M0(2131749067, null), u97Var.G);
                t97Var7.a(w87Var.l, false);
                this.s.a(t97Var7, sye.o(-1, 48));
                t97Var2 = t97Var7;
            } else {
                t97Var = t97Var6;
                t97Var2 = null;
            }
            a8 a8Var9 = new a8(0, u97Var.G, context, true, false);
            final byte b15 = 7;
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                public final /* synthetic */ o97 b;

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
                    o97 o97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            o97Var32.d0.d.d = null;
                            o97Var32.e.e(false);
                            o97Var32.g(false, false);
                            o97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            i97 i97Var2 = o97Var32.e;
                            u97 u97Var2 = o97Var32.d0;
                            if (o97Var32.a(null) != null) {
                                if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                    fsb fsbVar = i97Var2.W;
                                    s87 a = o97Var32.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                    w87 w87Var4 = u97Var2.d;
                                    int i62 = i97Var2.u;
                                    w87Var4.e = i62;
                                    int i72 = i97Var2.v;
                                    w87Var4.f = i72;
                                    w87Var4.d = qv1.b(i62, i72, a);
                                    u97Var2.b();
                                    u97Var2.a(true);
                                    break;
                                } else {
                                    o97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            i97 i97Var3 = o97Var32.e;
                            u97 u97Var3 = o97Var32.d0;
                            w87 w87Var5 = u97Var3.d;
                            int i82 = u97Var3.x;
                            boolean z72 = u97Var3.b;
                            if (w87Var5.d != null && !z72) {
                                w87Var5.d = null;
                                i97Var3.e(false);
                                o97Var32.g(false, true);
                                o97Var32.l(true);
                                break;
                            } else if (i97Var3.v - i97Var3.u <= yg7.s1(i82).l4.X1.f()) {
                                s87 a2 = o97Var32.a(null);
                                if (a2 != null) {
                                    if (!i97Var3.w()) {
                                        w87Var5.e = 0;
                                        int min = Math.min(yg7.s1(i82).l4.X1.f(), qv1.d(a2));
                                        w87Var5.f = min;
                                        w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                        View b72 = o97Var32.b();
                                        if (b72 instanceof ld2) {
                                            i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                        }
                                        if (!z72) {
                                            o97Var32.s.getSwipeBack().e(o97Var32.J);
                                        }
                                        o97Var32.g(true, true);
                                        break;
                                    } else {
                                        w87Var5.e = i97Var3.u;
                                        w87Var5.f = i97Var3.v;
                                        fsb fsbVar2 = i97Var3.W;
                                        w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var32.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                        u97Var3.b();
                                        u97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                o97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            o97Var32.d0.c(false);
                            break;
                        case 4:
                            o97Var32.d0.c(false);
                            break;
                        case 5:
                            o97Var32.d0.a(true);
                            break;
                        case 6:
                            u97 u97Var4 = o97Var32.d0;
                            if (!u97Var4.b) {
                                lt1 lt1Var = (lt1) u97Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) u97Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            o97Var32.d0.c(true);
                            break;
                        case 8:
                            o97Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) o97Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            o97Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) o97Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            w87 w87Var6 = bw1Var4.x5;
                            if (w87Var6 != null) {
                                i52 = ((e) bw1Var4).currentAccount;
                                s87 s87Var = bw1Var4.F5;
                                w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            w87 w87Var7 = o97Var32.d0.d;
                            if (w87Var7.o) {
                                boolean z8 = !w87Var7.q;
                                w87Var7.q = z8;
                                o97Var32.H.a(z8, true);
                                o97Var32.I.a(w87Var7.q, true);
                                if (o97Var32.r.e.size() > 0 && (message2 = ((s87) o97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = w87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (o97Var32.r.f.size() > 0 && (message = ((s87) o97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = w87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                o97Var32.i();
                                o97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            w87 w87Var8 = o97Var32.d0.d;
                            boolean z11 = w87Var8.r;
                            w87Var8.r = !z11;
                            o97Var32.F.a(z11, true);
                            if (o97Var32.r.e.size() > 0 && (message4 = ((s87) o97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = w87Var8.r;
                            }
                            if (o97Var32.r.f.size() > 0 && (message3 = ((s87) o97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = w87Var8.r;
                            }
                            o97Var32.i();
                            o97Var32.V = true;
                            break;
                    }
                }
            });
            a8Var9.j(of6.M0(2131752505, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, sye.o(-1, 48));
            j8 j8Var4 = new j8(context, q97Var);
            uub.i(j8Var4, uub.K(0.06f, wtb.E8), q97Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(j8Var4, sye.o(-1, 8));
            a8 a8Var10 = new a8(1, u97Var.G, context, false, false);
            a8Var10.j(of6.M0(2131754203, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                public final /* synthetic */ o97 b;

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
                    o97 o97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            o97Var32.d0.d.d = null;
                            o97Var32.e.e(false);
                            o97Var32.g(false, false);
                            o97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            i97 i97Var2 = o97Var32.e;
                            u97 u97Var2 = o97Var32.d0;
                            if (o97Var32.a(null) != null) {
                                if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                    fsb fsbVar = i97Var2.W;
                                    s87 a = o97Var32.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                    w87 w87Var4 = u97Var2.d;
                                    int i62 = i97Var2.u;
                                    w87Var4.e = i62;
                                    int i72 = i97Var2.v;
                                    w87Var4.f = i72;
                                    w87Var4.d = qv1.b(i62, i72, a);
                                    u97Var2.b();
                                    u97Var2.a(true);
                                    break;
                                } else {
                                    o97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            i97 i97Var3 = o97Var32.e;
                            u97 u97Var3 = o97Var32.d0;
                            w87 w87Var5 = u97Var3.d;
                            int i82 = u97Var3.x;
                            boolean z72 = u97Var3.b;
                            if (w87Var5.d != null && !z72) {
                                w87Var5.d = null;
                                i97Var3.e(false);
                                o97Var32.g(false, true);
                                o97Var32.l(true);
                                break;
                            } else if (i97Var3.v - i97Var3.u <= yg7.s1(i82).l4.X1.f()) {
                                s87 a2 = o97Var32.a(null);
                                if (a2 != null) {
                                    if (!i97Var3.w()) {
                                        w87Var5.e = 0;
                                        int min = Math.min(yg7.s1(i82).l4.X1.f(), qv1.d(a2));
                                        w87Var5.f = min;
                                        w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                        View b72 = o97Var32.b();
                                        if (b72 instanceof ld2) {
                                            i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                        }
                                        if (!z72) {
                                            o97Var32.s.getSwipeBack().e(o97Var32.J);
                                        }
                                        o97Var32.g(true, true);
                                        break;
                                    } else {
                                        w87Var5.e = i97Var3.u;
                                        w87Var5.f = i97Var3.v;
                                        fsb fsbVar2 = i97Var3.W;
                                        w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var32.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                        u97Var3.b();
                                        u97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                o97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            o97Var32.d0.c(false);
                            break;
                        case 4:
                            o97Var32.d0.c(false);
                            break;
                        case 5:
                            o97Var32.d0.a(true);
                            break;
                        case 6:
                            u97 u97Var4 = o97Var32.d0;
                            if (!u97Var4.b) {
                                lt1 lt1Var = (lt1) u97Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) u97Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            o97Var32.d0.c(true);
                            break;
                        case 8:
                            o97Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) o97Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            o97Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) o97Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            w87 w87Var6 = bw1Var4.x5;
                            if (w87Var6 != null) {
                                i52 = ((e) bw1Var4).currentAccount;
                                s87 s87Var = bw1Var4.F5;
                                w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            w87 w87Var7 = o97Var32.d0.d;
                            if (w87Var7.o) {
                                boolean z8 = !w87Var7.q;
                                w87Var7.q = z8;
                                o97Var32.H.a(z8, true);
                                o97Var32.I.a(w87Var7.q, true);
                                if (o97Var32.r.e.size() > 0 && (message2 = ((s87) o97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = w87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (o97Var32.r.f.size() > 0 && (message = ((s87) o97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = w87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                o97Var32.i();
                                o97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            w87 w87Var8 = o97Var32.d0.d;
                            boolean z11 = w87Var8.r;
                            w87Var8.r = !z11;
                            o97Var32.F.a(z11, true);
                            if (o97Var32.r.e.size() > 0 && (message4 = ((s87) o97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = w87Var8.r;
                            }
                            if (o97Var32.r.f.size() > 0 && (message3 = ((s87) o97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = w87Var8.r;
                            }
                            o97Var32.i();
                            o97Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, sye.o(-1, 48));
            a8 a8Var11 = new a8(1, u97Var.G, context, false, true);
            a8Var11.j(of6.M0(2131751319, null), R.drawable.msg_delete, null);
            int i13 = wtb.q7;
            int i14 = wtb.p7;
            a8Var11.c(i13, i14);
            final byte b17 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: c97
                public final /* synthetic */ o97 b;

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
                    o97 o97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            o97Var32.d0.d.d = null;
                            o97Var32.e.e(false);
                            o97Var32.g(false, false);
                            o97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            i97 i97Var2 = o97Var32.e;
                            u97 u97Var2 = o97Var32.d0;
                            if (o97Var32.a(null) != null) {
                                if (i97Var2.v - i97Var2.u <= yg7.s1(u97Var2.x).l4.X1.f()) {
                                    fsb fsbVar = i97Var2.W;
                                    s87 a = o97Var32.a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                                    w87 w87Var4 = u97Var2.d;
                                    int i62 = i97Var2.u;
                                    w87Var4.e = i62;
                                    int i72 = i97Var2.v;
                                    w87Var4.f = i72;
                                    w87Var4.d = qv1.b(i62, i72, a);
                                    u97Var2.b();
                                    u97Var2.a(true);
                                    break;
                                } else {
                                    o97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            i97 i97Var3 = o97Var32.e;
                            u97 u97Var3 = o97Var32.d0;
                            w87 w87Var5 = u97Var3.d;
                            int i82 = u97Var3.x;
                            boolean z72 = u97Var3.b;
                            if (w87Var5.d != null && !z72) {
                                w87Var5.d = null;
                                i97Var3.e(false);
                                o97Var32.g(false, true);
                                o97Var32.l(true);
                                break;
                            } else if (i97Var3.v - i97Var3.u <= yg7.s1(i82).l4.X1.f()) {
                                s87 a2 = o97Var32.a(null);
                                if (a2 != null) {
                                    if (!i97Var3.w()) {
                                        w87Var5.e = 0;
                                        int min = Math.min(yg7.s1(i82).l4.X1.f(), qv1.d(a2));
                                        w87Var5.f = min;
                                        w87Var5.d = qv1.b(w87Var5.e, min, a2);
                                        View b72 = o97Var32.b();
                                        if (b72 instanceof ld2) {
                                            i97Var3.Z((ld2) b72, w87Var5.e, w87Var5.f);
                                        }
                                        if (!z72) {
                                            o97Var32.s.getSwipeBack().e(o97Var32.J);
                                        }
                                        o97Var32.g(true, true);
                                        break;
                                    } else {
                                        w87Var5.e = i97Var3.u;
                                        w87Var5.f = i97Var3.v;
                                        fsb fsbVar2 = i97Var3.W;
                                        w87Var5.d = qv1.b(w87Var5.e, w87Var5.f, o97Var32.a(fsbVar2 != null ? ((ld2) fsbVar2).getMessageObject() : null));
                                        u97Var3.b();
                                        u97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                o97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            o97Var32.d0.c(false);
                            break;
                        case 4:
                            o97Var32.d0.c(false);
                            break;
                        case 5:
                            o97Var32.d0.a(true);
                            break;
                        case 6:
                            u97 u97Var4 = o97Var32.d0;
                            if (!u97Var4.b) {
                                lt1 lt1Var = (lt1) u97Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) u97Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            o97Var32.d0.c(true);
                            break;
                        case 8:
                            o97Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) o97Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            o97Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) o97Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            w87 w87Var6 = bw1Var4.x5;
                            if (w87Var6 != null) {
                                i52 = ((e) bw1Var4).currentAccount;
                                s87 s87Var = bw1Var4.F5;
                                w87Var6.e(i52, null, null, s87Var == bw1Var4.m4 ? null : s87Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            w87 w87Var7 = o97Var32.d0.d;
                            if (w87Var7.o) {
                                boolean z8 = !w87Var7.q;
                                w87Var7.q = z8;
                                o97Var32.H.a(z8, true);
                                o97Var32.I.a(w87Var7.q, true);
                                if (o97Var32.r.e.size() > 0 && (message2 = ((s87) o97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = w87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (o97Var32.r.f.size() > 0 && (message = ((s87) o97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = w87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                o97Var32.i();
                                o97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            w87 w87Var8 = o97Var32.d0.d;
                            boolean z11 = w87Var8.r;
                            w87Var8.r = !z11;
                            o97Var32.F.a(z11, true);
                            if (o97Var32.r.e.size() > 0 && (message4 = ((s87) o97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = w87Var8.r;
                            }
                            if (o97Var32.r.f.size() > 0 && (message3 = ((s87) o97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = w87Var8.r;
                            }
                            o97Var32.i();
                            o97Var32.V = true;
                            break;
                    }
                }
            });
            a8Var11.h(0.12f, i14);
            this.s.a(a8Var11, sye.o(-1, 48));
            t97 t97Var8 = t97Var;
            t97Var8.a(w87Var.k, false);
            t97 t97Var9 = t97Var2;
            o97 o97Var4 = this;
            t97Var8.setOnClickListener(new g97(this, z, context, t97Var9, t97Var8, (byte) 0));
            o97Var = o97Var4;
            if (t97Var9 != null) {
                t97Var9.setOnClickListener(new tz4(o97Var4, t97Var9, t97Var8, (byte) 8));
                o97Var = o97Var4;
            }
        }
        context2 = context;
        o97Var2 = o97Var;
        i2 = o97Var2.a;
        if (i2 == 1) {
        }
        m = o97Var2.e.m(context2);
        o97Var2.d = m;
        m.setElevation(ol.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        o97Var2.addView(m, sye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ol.p, 0.0f, 0.0f));
        o97Var2.e.Q(o97Var2.f);
    }

    public final s87 a(s87 s87Var) {
        n87 n87Var;
        w87 w87Var = this.d0.d;
        u87 u87Var = w87Var.a;
        if (u87Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = u87Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (n87Var = (n87) w87Var.a.d.valueAt(0)) == null) {
            return (s87) w87Var.a.e.get(0);
        }
        if (n87Var.i) {
            if (s87Var != null) {
                return s87Var;
            }
            qv1 qv1Var = w87Var.d;
            if (qv1Var != null) {
                return qv1Var.a;
            }
        }
        return n87Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        s87 a = a(null);
        if (a != null) {
            while (true) {
                ru ruVar = this.f;
                if (i >= ruVar.getChildCount()) {
                    break;
                }
                childAt = ruVar.getChildAt(i);
                jo5 jo5Var = (jo5) childAt;
                i = (jo5Var.getMessageObject() == null || !(jo5Var.getMessageObject() == a || jo5Var.getMessageObject().e1() == a.e1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final n87 c(s87 s87Var) {
        if (s87Var.c1() == 0) {
            return null;
        }
        n87 n87Var = (n87) this.r.d.get(s87Var.c1());
        if (n87Var == null || (n87Var.d.size() > 1 && n87Var.d(s87Var) != null)) {
            return n87Var;
        }
        return null;
    }

    public final boolean d(ld2 ld2Var) {
        s87 a;
        if (ld2Var == null || ld2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return ld2Var.getMessageObject() == a || ld2Var.getMessageObject().e1() == a.e1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        w91 w91Var = this.b;
        b97 b97Var = this.c;
        if (z) {
            b97Var.setTranslationY(0.0f);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            b97Var.setTranslationY(i);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + w91Var.getMeasuredHeight()) - ol.M(2.0f));
        }
        float x = w91Var.getX();
        jsb jsbVar = this.d;
        jsbVar.setTranslationX(x);
        jsbVar.setTranslationY(w91Var.getY());
    }

    public final void f() {
        u97 u97Var = this.d0;
        new b41(u97Var, u97Var.G).I(R.raw.error, of6.M0(2131746151, null), of6.M0(2131746150, null)).j();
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
        h97 h97Var = this.x;
        h97 h97Var2 = this.w;
        if (!z2) {
            if (h97Var2 != null) {
                h97Var2.setAlpha(!z ? 1.0f : 0.0f);
                h97Var2.setVisibility(!z ? 0 : 4);
            }
            if (h97Var != null) {
                h97Var.setAlpha(z ? 1.0f : 0.0f);
                h97Var.setVisibility(z ? 0 : 4);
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
        if (h97Var2 != null) {
            h97Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(h97Var2, (Property<h97, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (h97Var != null) {
            h97Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(h97Var, (Property<h97, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.setInterpolator(j63.h);
        this.Q.addListener(new zh4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(ld2 ld2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            w87 w87Var = this.d0.d;
            if (!w87Var.n && (uRLSpan = w87Var.w) != null && (webPage = w87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                ld2Var.t3(uRLSpan);
                return;
            }
        }
        ld2Var.t3(null);
    }

    public final void i() {
        int i;
        u97 u97Var = this.d0;
        w87 w87Var = u97Var.d;
        k97 k97Var = this.h;
        if (k97Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            s87 s87Var = (s87) this.r.f.get(i2);
            s87Var.M1 = true;
            s87Var.h2 = u97Var.a;
            boolean z = w87Var.k;
            TLRPC.Message message = s87Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                s87Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                s87Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = w87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = s87Var.k.media;
                        messageMedia2.webpage = w87Var.v;
                        boolean z2 = w87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        s87Var.y = null;
                        s87Var.o0();
                        s87Var.p0 = null;
                        s87Var.q0 = null;
                        s87Var.n0 = null;
                        s87Var.o0 = null;
                        s87Var.r0(true);
                        s87Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (w87Var.l) {
                s87Var.z = null;
            } else {
                s87Var.k0();
            }
            if (s87Var.S3()) {
                v87 v87Var = (v87) s87Var.k.media;
                v87Var.results.total_voters = w87Var.l ? 0 : v87Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !w87Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            k97Var.U((n87) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        u97 u97Var = this.d0;
        boolean z = u97Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ru ruVar = this.f;
        if (z) {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(ol.M(8.0f) + ruVar.getMeasuredWidth());
        } else {
            int measuredHeight = ruVar.getMeasuredHeight();
            int i2 = 0;
            for (int i3 = 0; i3 < ruVar.getChildCount(); i3++) {
                View childAt = ruVar.getChildAt(i3);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i2++;
                }
            }
            u87 u87Var = this.r;
            if (u87Var == null || i2 == 0 || i2 > u87Var.f.size()) {
                this.S = 0;
            } else {
                int d = z00.d(4.0f, measuredHeight, 0);
                this.S = d;
                this.S = Math.min(((ruVar.getMeasuredHeight() - this.S) + d) - ((int) ((((ol.q.y - (Build.VERSION.SDK_INT >= 35 ? ol.n : 0)) * 0.8f) - this.a0) - ol.M(8.0f))), this.S);
            }
            float z2 = cq1.z(getMeasuredHeight() - ol.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - ol.M(8.0f)), 2.0f, ol.M(8.0f)) - this.S;
            this.T = z2;
            if (z2 > ol.M(8.0f)) {
                this.T = ol.M(8.0f);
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
        ValueAnimator valueAnimator = u97Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        u97Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d97
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                o97 o97Var = o97.this;
                int i5 = (int) ((o97Var.S * floatValue) + (i * f3));
                o97Var.U = i5;
                o97Var.e((o97Var.T * floatValue) + (f * f3), i5);
            }
        });
        u97Var.h.setDuration(250L);
        u97Var.h.setInterpolator(pc2.V);
        u97Var.h.addListener(new zd5((Object) this, (byte) 18));
        ol.e3(u97Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        s87 s87Var;
        u97 u97Var = this.d0;
        w87 w87Var = u97Var.d;
        if (this.a == 0) {
            i97 i97Var = this.e;
            if (i97Var.v - i97Var.u <= yg7.s1(u97Var.x).l4.X1.f()) {
                fsb fsbVar = i97Var.W;
                s87 a = a(fsbVar != null ? ((ld2) fsbVar).getMessageObject() : null);
                if (w87Var.d != null && i97Var.w()) {
                    w87Var.e = i97Var.u;
                    w87Var.f = i97Var.v;
                    if (a != null) {
                        qv1 qv1Var = w87Var.d;
                        if (qv1Var.m || (s87Var = qv1Var.a) == null || s87Var.e1() != a.e1()) {
                            w87Var.d = qv1.b(w87Var.e, w87Var.f, a);
                            u97Var.b();
                        }
                    }
                }
                i97Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        u97 u97Var = this.d0;
        TLRPC.User user = u97Var.n;
        w87 w87Var = u97Var.d;
        TLRPC.Chat chat = u97Var.r;
        b97 b97Var = this.c;
        int i = this.a;
        if (i == 1) {
            u87 u87Var = w87Var.b;
            b97Var.b(of6.G(u87Var == null ? 0 : u87Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            b97Var.a(!w87Var.h ? w87Var.m ? user != null ? of6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? of6.M0(2131750529, null) : of6.M0(2131750530, null) : user != null ? of6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? of6.M0(2131750532, null) : of6.M0(2131750533, null) : !w87Var.k ? user != null ? of6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? of6.M0(2131750529, null) : of6.M0(2131750530, null) : user != null ? of6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? of6.M0(2131750532, null) : of6.M0(2131750533, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    b97Var.b(of6.M0(2131748291, null), z);
                    b97Var.a(of6.M0(2131748292, null), z);
                    return;
                }
                return;
            }
            if (w87Var.d == null || !w87Var.a.j) {
                b97Var.b(of6.M0(2131748288, null), z);
                b97Var.a(w87Var.a.j ? of6.M0(2131748289, null) : "", z);
            } else {
                b97Var.b(of6.M0(2131746596, null), z);
                b97Var.a(of6.M0(2131746595, null), z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            ol.e0(this.f, new wl3(this, (byte) 28));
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
        u97 u97Var = this.d0;
        u97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = u97Var.w;
        w91 w91Var = this.b;
        if (z2) {
            w91Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).topMargin = ol.M(8.0f);
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).bottomMargin = ol.M(8.0f);
            w91Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(ol.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) w91Var.getLayoutParams()).bottomMargin = 0;
            w91Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - ol.M(6.0f)) - this.a0;
            if (w91Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                w91Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            w91Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - w91Var.getLayoutParams().height;
        }
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                s87 s87Var = (s87) this.r.f.get(i4);
                s87Var.d2 = u97Var.w ? w91Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - ol.M(16.0f);
                s87Var.S1 = false;
                s87Var.M1 = true;
                vr vrVar = this.n;
                if (vrVar != null) {
                    vrVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size;
        super.onMeasure(i, i2);
    }
}
