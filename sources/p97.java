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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class p97 extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final a8 E;
    public final u97 F;
    public final FrameLayout G;
    public final u97 H;
    public final u97 I;
    public final int J;
    public final o17 K;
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
    public final c97 c;
    public boolean c0;
    public final ksb d;
    public final /* synthetic */ v97 d0;
    public final j97 e;
    public final ru f;
    public final l97 h;
    public final vr n;
    public v87 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final i97 w;
    public final i97 x;
    public final a8 y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x06db  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [android.graphics.drawable.Drawable, java.lang.String, rub] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p97(v97 v97Var, Context context, int i) {
        super(r5);
        x87 x87Var;
        ViewOutlineProvider viewOutlineProvider;
        Context context2;
        p97 p97Var;
        boolean z;
        u97 u97Var;
        u97 u97Var2;
        p97 p97Var2;
        int i2;
        ksb m;
        boolean z2;
        ?? r11;
        int i3;
        x87 x87Var2;
        boolean z3;
        Object obj;
        Context context3 = context;
        this.d0 = v97Var;
        byte b = 1;
        this.L = true;
        this.M = -1;
        this.N = -1;
        final byte b2 = 0;
        this.O = false;
        this.R = new Rect();
        this.V = false;
        this.c0 = true;
        this.K = new o17((Object) context3, (byte) 20);
        this.a = i;
        setOnTouchListener(new a7(this, (byte) 11));
        byte b3 = 6;
        w91 w91Var = new w91(b3, context3, this);
        this.b = w91Var;
        r97 r97Var = v97Var.G;
        boolean z4 = v97Var.b;
        x87 x87Var3 = v97Var.d;
        Drawable l = ((zv1) r97Var).l();
        if (((zv1) r97Var).f == null) {
            int i4 = xtb.a;
        }
        w91Var.W(l);
        w91Var.setOccupyStatusBar(false);
        w91Var.setOutlineProvider(new am0(this, b3));
        w91Var.setClipToOutline(true);
        w91Var.setElevation(ol.M(4.0f));
        c97 c97Var = new c97(context3, r97Var);
        this.c = c97Var;
        vub.h(xtb.s8, r97Var, c97Var);
        j97 j97Var = new j97(this);
        this.e = j97Var;
        j97Var.D = new us1(this, b);
        byte b4 = 26;
        ru ruVar = new ru(this, context3, r97Var, b4);
        this.f = ruVar;
        l97 l97Var = new l97(this, ruVar, r97Var);
        this.h = l97Var;
        ruVar.setItemAnimator(l97Var);
        ruVar.setOnScrollListener(new gq2(this, b4));
        ruVar.setOnItemClickListener(new m97(this));
        vr vrVar = new vr(this, (byte) 5);
        this.n = vrVar;
        ruVar.setAdapter(vrVar);
        ruVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        a87 a87Var = new a87(this, b);
        byte b5 = 9;
        a87Var.O = new as1(this, b5);
        ruVar.setClipToPadding(false);
        ruVar.setLayoutManager(a87Var);
        ruVar.i(new bs1(b5));
        w91Var.addView(ruVar);
        addView(w91Var, tye.d(-1, 400.0f, 0, 8.0f, 0.0f, 8.0f, 0.0f));
        w91Var.addView(c97Var, tye.c(-2.0f, -1));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, r97Var, getContext());
        this.s = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setOnForegroundOpenFinished(new g97(this, (byte) 1));
        gm0 c = v97Var.H.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(i0e.k(r97Var));
        c.r(ol.M(8.0f));
        c.S.e = true;
        c.s(ol.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tye.c(-2.0f, -2));
        if (i == 0) {
            v87 v87Var = x87Var3.a;
            boolean z5 = x87Var3.s;
            if (v87Var != null) {
                boolean z6 = v87Var.j;
                float f = 48.0f;
                if (!z6 || x87Var3.i) {
                    z2 = z5;
                    r11 = 0;
                    x87Var = x87Var3;
                } else {
                    LinearLayout j = dn9.j(context3, 1);
                    if (z4) {
                        i3 = 2131746144;
                        x87Var2 = x87Var3;
                        z2 = z5;
                        z3 = true;
                        obj = null;
                    } else {
                        z2 = z5;
                        x87Var2 = x87Var3;
                        obj = null;
                        a8 a8Var = new a8(0, v97Var.G, context3, true, false);
                        a8Var.j(pf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                            public final /* synthetic */ p97 b;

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
                                p97 p97Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        p97Var3.d0.d.d = null;
                                        p97Var3.e.e(false);
                                        p97Var3.g(false, false);
                                        p97Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        j97 j97Var2 = p97Var3.e;
                                        v97 v97Var2 = p97Var3.d0;
                                        if (p97Var3.a(null) != null) {
                                            if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                                gsb gsbVar = j97Var2.W;
                                                t87 a = p97Var3.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                                x87 x87Var4 = v97Var2.d;
                                                int i6 = j97Var2.u;
                                                x87Var4.e = i6;
                                                int i7 = j97Var2.v;
                                                x87Var4.f = i7;
                                                x87Var4.d = qv1.b(i6, i7, a);
                                                v97Var2.b();
                                                v97Var2.a(true);
                                                break;
                                            } else {
                                                p97Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        j97 j97Var3 = p97Var3.e;
                                        v97 v97Var3 = p97Var3.d0;
                                        x87 x87Var5 = v97Var3.d;
                                        int i8 = v97Var3.x;
                                        boolean z7 = v97Var3.b;
                                        if (x87Var5.d != null && !z7) {
                                            x87Var5.d = null;
                                            j97Var3.e(false);
                                            p97Var3.g(false, true);
                                            p97Var3.l(true);
                                            break;
                                        } else if (j97Var3.v - j97Var3.u <= zg7.s1(i8).l4.W1.f()) {
                                            t87 a2 = p97Var3.a(null);
                                            if (a2 != null) {
                                                if (!j97Var3.w()) {
                                                    x87Var5.e = 0;
                                                    int min = Math.min(zg7.s1(i8).l4.W1.f(), qv1.d(a2));
                                                    x87Var5.f = min;
                                                    x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                    View b7 = p97Var3.b();
                                                    if (b7 instanceof ld2) {
                                                        j97Var3.Z((ld2) b7, x87Var5.e, x87Var5.f);
                                                    }
                                                    if (!z7) {
                                                        p97Var3.s.getSwipeBack().e(p97Var3.J);
                                                    }
                                                    p97Var3.g(true, true);
                                                    break;
                                                } else {
                                                    x87Var5.e = j97Var3.u;
                                                    x87Var5.f = j97Var3.v;
                                                    gsb gsbVar2 = j97Var3.W;
                                                    x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var3.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                    v97Var3.b();
                                                    v97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            p97Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        p97Var3.d0.c(false);
                                        break;
                                    case 4:
                                        p97Var3.d0.c(false);
                                        break;
                                    case 5:
                                        p97Var3.d0.a(true);
                                        break;
                                    case 6:
                                        v97 v97Var4 = p97Var3.d0;
                                        if (!v97Var4.b) {
                                            lt1 lt1Var = (lt1) v97Var4;
                                            lt1Var.a(true);
                                            bw1 bw1Var = lt1Var.I;
                                            bw1Var.F5 = null;
                                            bw1Var.D5 = null;
                                            bw1Var.x5.f(null, null, bw1Var.l6, null);
                                            bw1Var.D6();
                                            break;
                                        } else {
                                            lt1 lt1Var2 = (lt1) v97Var4;
                                            lt1Var2.a(true);
                                            bw1 bw1Var2 = lt1Var2.I;
                                            bw1Var2.D5 = null;
                                            bw1Var2.dc(bw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        p97Var3.d0.c(true);
                                        break;
                                    case 8:
                                        p97Var3.d0.a(true);
                                        break;
                                    case 9:
                                        lt1 lt1Var3 = (lt1) p97Var3.d0;
                                        lt1Var3.a(true);
                                        bw1 bw1Var3 = lt1Var3.I;
                                        bw1Var3.x5.d(null, bw1Var3.l6);
                                        bw1Var3.D6();
                                        break;
                                    case 10:
                                        p97Var3.d0.a(true);
                                        break;
                                    case 11:
                                        lt1 lt1Var4 = (lt1) p97Var3.d0;
                                        lt1Var4.a(true);
                                        bw1 bw1Var4 = lt1Var4.I;
                                        bw1Var4.Y5 = null;
                                        ns1 ns1Var = bw1Var4.a0;
                                        if (ns1Var != null) {
                                            ns1Var.M3 = null;
                                            ns1Var.N3 = false;
                                        }
                                        x87 x87Var6 = bw1Var4.x5;
                                        if (x87Var6 != null) {
                                            i5 = ((e) bw1Var4).currentAccount;
                                            t87 t87Var = bw1Var4.F5;
                                            x87Var6.e(i5, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                        }
                                        bw1Var4.D6();
                                        break;
                                    case 12:
                                        x87 x87Var7 = p97Var3.d0.d;
                                        if (x87Var7.o) {
                                            boolean z8 = !x87Var7.q;
                                            x87Var7.q = z8;
                                            p97Var3.H.a(z8, true);
                                            p97Var3.I.a(x87Var7.q, true);
                                            if (p97Var3.r.e.size() > 0 && (message2 = ((t87) p97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = x87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (p97Var3.r.f.size() > 0 && (message = ((t87) p97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = x87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            p97Var3.i();
                                            p97Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        x87 x87Var8 = p97Var3.d0.d;
                                        boolean z11 = x87Var8.r;
                                        x87Var8.r = !z11;
                                        p97Var3.F.a(z11, true);
                                        if (p97Var3.r.e.size() > 0 && (message4 = ((t87) p97Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = x87Var8.r;
                                        }
                                        if (p97Var3.r.f.size() > 0 && (message3 = ((t87) p97Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = x87Var8.r;
                                        }
                                        p97Var3.i();
                                        p97Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var, tye.o(-1, 48));
                        j8 j8Var = new j8(context3, r97Var);
                        vub.i(j8Var, vub.K(0.06f, xtb.E8), r97Var);
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        j.addView(j8Var, tye.o(-1, 8));
                        a8 a8Var2 = new a8(0, v97Var.G, context3, false, true);
                        i3 = 2131746144;
                        a8Var2.j(pf6.M0(2131746144, null), R.drawable.menu_quote_specific, null);
                        z3 = true;
                        final boolean z7 = true ? 1 : 0;
                        a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                            public final /* synthetic */ p97 b;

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
                                p97 p97Var3 = this.b;
                                switch (b6) {
                                    case 0:
                                        p97Var3.d0.d.d = null;
                                        p97Var3.e.e(false);
                                        p97Var3.g(false, false);
                                        p97Var3.s.getSwipeBack().b(true);
                                        break;
                                    case 1:
                                        j97 j97Var2 = p97Var3.e;
                                        v97 v97Var2 = p97Var3.d0;
                                        if (p97Var3.a(null) != null) {
                                            if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                                gsb gsbVar = j97Var2.W;
                                                t87 a = p97Var3.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                                x87 x87Var4 = v97Var2.d;
                                                int i6 = j97Var2.u;
                                                x87Var4.e = i6;
                                                int i7 = j97Var2.v;
                                                x87Var4.f = i7;
                                                x87Var4.d = qv1.b(i6, i7, a);
                                                v97Var2.b();
                                                v97Var2.a(true);
                                                break;
                                            } else {
                                                p97Var3.f();
                                                break;
                                            }
                                        }
                                        break;
                                    case 2:
                                        j97 j97Var3 = p97Var3.e;
                                        v97 v97Var3 = p97Var3.d0;
                                        x87 x87Var5 = v97Var3.d;
                                        int i8 = v97Var3.x;
                                        boolean z72 = v97Var3.b;
                                        if (x87Var5.d != null && !z72) {
                                            x87Var5.d = null;
                                            j97Var3.e(false);
                                            p97Var3.g(false, true);
                                            p97Var3.l(true);
                                            break;
                                        } else if (j97Var3.v - j97Var3.u <= zg7.s1(i8).l4.W1.f()) {
                                            t87 a2 = p97Var3.a(null);
                                            if (a2 != null) {
                                                if (!j97Var3.w()) {
                                                    x87Var5.e = 0;
                                                    int min = Math.min(zg7.s1(i8).l4.W1.f(), qv1.d(a2));
                                                    x87Var5.f = min;
                                                    x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                    View b7 = p97Var3.b();
                                                    if (b7 instanceof ld2) {
                                                        j97Var3.Z((ld2) b7, x87Var5.e, x87Var5.f);
                                                    }
                                                    if (!z72) {
                                                        p97Var3.s.getSwipeBack().e(p97Var3.J);
                                                    }
                                                    p97Var3.g(true, true);
                                                    break;
                                                } else {
                                                    x87Var5.e = j97Var3.u;
                                                    x87Var5.f = j97Var3.v;
                                                    gsb gsbVar2 = j97Var3.W;
                                                    x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var3.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                    v97Var3.b();
                                                    v97Var3.a(true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            p97Var3.f();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        p97Var3.d0.c(false);
                                        break;
                                    case 4:
                                        p97Var3.d0.c(false);
                                        break;
                                    case 5:
                                        p97Var3.d0.a(true);
                                        break;
                                    case 6:
                                        v97 v97Var4 = p97Var3.d0;
                                        if (!v97Var4.b) {
                                            lt1 lt1Var = (lt1) v97Var4;
                                            lt1Var.a(true);
                                            bw1 bw1Var = lt1Var.I;
                                            bw1Var.F5 = null;
                                            bw1Var.D5 = null;
                                            bw1Var.x5.f(null, null, bw1Var.l6, null);
                                            bw1Var.D6();
                                            break;
                                        } else {
                                            lt1 lt1Var2 = (lt1) v97Var4;
                                            lt1Var2.a(true);
                                            bw1 bw1Var2 = lt1Var2.I;
                                            bw1Var2.D5 = null;
                                            bw1Var2.dc(bw1Var2.F5);
                                            break;
                                        }
                                    case 7:
                                        p97Var3.d0.c(true);
                                        break;
                                    case 8:
                                        p97Var3.d0.a(true);
                                        break;
                                    case 9:
                                        lt1 lt1Var3 = (lt1) p97Var3.d0;
                                        lt1Var3.a(true);
                                        bw1 bw1Var3 = lt1Var3.I;
                                        bw1Var3.x5.d(null, bw1Var3.l6);
                                        bw1Var3.D6();
                                        break;
                                    case 10:
                                        p97Var3.d0.a(true);
                                        break;
                                    case 11:
                                        lt1 lt1Var4 = (lt1) p97Var3.d0;
                                        lt1Var4.a(true);
                                        bw1 bw1Var4 = lt1Var4.I;
                                        bw1Var4.Y5 = null;
                                        ns1 ns1Var = bw1Var4.a0;
                                        if (ns1Var != null) {
                                            ns1Var.M3 = null;
                                            ns1Var.N3 = false;
                                        }
                                        x87 x87Var6 = bw1Var4.x5;
                                        if (x87Var6 != null) {
                                            i5 = ((e) bw1Var4).currentAccount;
                                            t87 t87Var = bw1Var4.F5;
                                            x87Var6.e(i5, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                        }
                                        bw1Var4.D6();
                                        break;
                                    case 12:
                                        x87 x87Var7 = p97Var3.d0.d;
                                        if (x87Var7.o) {
                                            boolean z8 = !x87Var7.q;
                                            x87Var7.q = z8;
                                            p97Var3.H.a(z8, true);
                                            p97Var3.I.a(x87Var7.q, true);
                                            if (p97Var3.r.e.size() > 0 && (message2 = ((t87) p97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                                boolean z9 = x87Var7.q;
                                                messageMedia2.force_small_media = z9;
                                                messageMedia2.force_large_media = !z9;
                                            }
                                            if (p97Var3.r.f.size() > 0 && (message = ((t87) p97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                                boolean z10 = x87Var7.q;
                                                messageMedia.force_small_media = z10;
                                                messageMedia.force_large_media = !z10;
                                            }
                                            p97Var3.i();
                                            p97Var3.V = true;
                                            break;
                                        }
                                        break;
                                    default:
                                        x87 x87Var8 = p97Var3.d0.d;
                                        boolean z11 = x87Var8.r;
                                        x87Var8.r = !z11;
                                        p97Var3.F.a(z11, true);
                                        if (p97Var3.r.e.size() > 0 && (message4 = ((t87) p97Var3.r.e.get(0)).k) != null) {
                                            message4.invert_media = x87Var8.r;
                                        }
                                        if (p97Var3.r.f.size() > 0 && (message3 = ((t87) p97Var3.r.f.get(0)).k) != null) {
                                            message3.invert_media = x87Var8.r;
                                        }
                                        p97Var3.i();
                                        p97Var3.V = true;
                                        break;
                                }
                            }
                        });
                        j.addView(a8Var2, tye.o(-1, 48));
                    }
                    this.J = actionBarPopupWindow$ActionBarPopupWindowLayout.b(j);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().setStickToRight(z3);
                    FrameLayout frameLayout = new FrameLayout(context3);
                    int i5 = i3;
                    ?? r112 = obj;
                    i97 i97Var = new i97(context, 1, true, false, v97Var.G, (byte) 0);
                    this.w = i97Var;
                    i97Var.j(pf6.M0(z4 ? i5 : 2131745368, r112), R.drawable.menu_select_quote, r112);
                    i97 i97Var2 = new i97(context, 1, true, false, v97Var.G, (byte) 1);
                    context3 = context;
                    this.x = i97Var2;
                    i97Var2.j(pf6.M0(2131752029, r112), R.drawable.menu_quote_delete, r112);
                    int i6 = xtb.I5;
                    Drawable Y = xtb.Y(xtb.v0(i6, r97Var), 6, 0);
                    rub M = vub.M(i6);
                    frameLayout.setBackground(Y);
                    vub.j(frameLayout, Y, r112, M, r97Var);
                    final byte b6 = 2;
                    frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                        public final /* synthetic */ p97 b;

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
                            p97 p97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    p97Var3.d0.d.d = null;
                                    p97Var3.e.e(false);
                                    p97Var3.g(false, false);
                                    p97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    j97 j97Var2 = p97Var3.e;
                                    v97 v97Var2 = p97Var3.d0;
                                    if (p97Var3.a(null) != null) {
                                        if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                            gsb gsbVar = j97Var2.W;
                                            t87 a = p97Var3.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                            x87 x87Var4 = v97Var2.d;
                                            int i62 = j97Var2.u;
                                            x87Var4.e = i62;
                                            int i7 = j97Var2.v;
                                            x87Var4.f = i7;
                                            x87Var4.d = qv1.b(i62, i7, a);
                                            v97Var2.b();
                                            v97Var2.a(true);
                                            break;
                                        } else {
                                            p97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    j97 j97Var3 = p97Var3.e;
                                    v97 v97Var3 = p97Var3.d0;
                                    x87 x87Var5 = v97Var3.d;
                                    int i8 = v97Var3.x;
                                    boolean z72 = v97Var3.b;
                                    if (x87Var5.d != null && !z72) {
                                        x87Var5.d = null;
                                        j97Var3.e(false);
                                        p97Var3.g(false, true);
                                        p97Var3.l(true);
                                        break;
                                    } else if (j97Var3.v - j97Var3.u <= zg7.s1(i8).l4.W1.f()) {
                                        t87 a2 = p97Var3.a(null);
                                        if (a2 != null) {
                                            if (!j97Var3.w()) {
                                                x87Var5.e = 0;
                                                int min = Math.min(zg7.s1(i8).l4.W1.f(), qv1.d(a2));
                                                x87Var5.f = min;
                                                x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                View b7 = p97Var3.b();
                                                if (b7 instanceof ld2) {
                                                    j97Var3.Z((ld2) b7, x87Var5.e, x87Var5.f);
                                                }
                                                if (!z72) {
                                                    p97Var3.s.getSwipeBack().e(p97Var3.J);
                                                }
                                                p97Var3.g(true, true);
                                                break;
                                            } else {
                                                x87Var5.e = j97Var3.u;
                                                x87Var5.f = j97Var3.v;
                                                gsb gsbVar2 = j97Var3.W;
                                                x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var3.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                v97Var3.b();
                                                v97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        p97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    p97Var3.d0.c(false);
                                    break;
                                case 4:
                                    p97Var3.d0.c(false);
                                    break;
                                case 5:
                                    p97Var3.d0.a(true);
                                    break;
                                case 6:
                                    v97 v97Var4 = p97Var3.d0;
                                    if (!v97Var4.b) {
                                        lt1 lt1Var = (lt1) v97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) v97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    p97Var3.d0.c(true);
                                    break;
                                case 8:
                                    p97Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) p97Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    p97Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) p97Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    x87 x87Var6 = bw1Var4.x5;
                                    if (x87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        t87 t87Var = bw1Var4.F5;
                                        x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    x87 x87Var7 = p97Var3.d0.d;
                                    if (x87Var7.o) {
                                        boolean z8 = !x87Var7.q;
                                        x87Var7.q = z8;
                                        p97Var3.H.a(z8, true);
                                        p97Var3.I.a(x87Var7.q, true);
                                        if (p97Var3.r.e.size() > 0 && (message2 = ((t87) p97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = x87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (p97Var3.r.f.size() > 0 && (message = ((t87) p97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = x87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        p97Var3.i();
                                        p97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    x87 x87Var8 = p97Var3.d0.d;
                                    boolean z11 = x87Var8.r;
                                    x87Var8.r = !z11;
                                    p97Var3.F.a(z11, true);
                                    if (p97Var3.r.e.size() > 0 && (message4 = ((t87) p97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = x87Var8.r;
                                    }
                                    if (p97Var3.r.f.size() > 0 && (message3 = ((t87) p97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = x87Var8.r;
                                    }
                                    p97Var3.i();
                                    p97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    f = 48.0f;
                    frameLayout.addView(i97Var, tye.c(48.0f, -1));
                    frameLayout.addView(i97Var2, tye.c(48.0f, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, tye.o(-1, 48));
                    x87Var = x87Var2;
                    r11 = r112;
                }
                if (!x87Var.t && !z2 && !x87Var.u) {
                    FrameLayout frameLayout2 = new FrameLayout(context3);
                    float f2 = f;
                    a8 a8Var3 = new a8(1, v97Var.G, context3, false, false);
                    this.y = a8Var3;
                    a8Var3.j(pf6.M0(2131745967, r11), R.drawable.msg_forward_replace, r11);
                    final byte b7 = 3;
                    a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                        public final /* synthetic */ p97 b;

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
                            p97 p97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    p97Var3.d0.d.d = null;
                                    p97Var3.e.e(false);
                                    p97Var3.g(false, false);
                                    p97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    j97 j97Var2 = p97Var3.e;
                                    v97 v97Var2 = p97Var3.d0;
                                    if (p97Var3.a(null) != null) {
                                        if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                            gsb gsbVar = j97Var2.W;
                                            t87 a = p97Var3.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                            x87 x87Var4 = v97Var2.d;
                                            int i62 = j97Var2.u;
                                            x87Var4.e = i62;
                                            int i7 = j97Var2.v;
                                            x87Var4.f = i7;
                                            x87Var4.d = qv1.b(i62, i7, a);
                                            v97Var2.b();
                                            v97Var2.a(true);
                                            break;
                                        } else {
                                            p97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    j97 j97Var3 = p97Var3.e;
                                    v97 v97Var3 = p97Var3.d0;
                                    x87 x87Var5 = v97Var3.d;
                                    int i8 = v97Var3.x;
                                    boolean z72 = v97Var3.b;
                                    if (x87Var5.d != null && !z72) {
                                        x87Var5.d = null;
                                        j97Var3.e(false);
                                        p97Var3.g(false, true);
                                        p97Var3.l(true);
                                        break;
                                    } else if (j97Var3.v - j97Var3.u <= zg7.s1(i8).l4.W1.f()) {
                                        t87 a2 = p97Var3.a(null);
                                        if (a2 != null) {
                                            if (!j97Var3.w()) {
                                                x87Var5.e = 0;
                                                int min = Math.min(zg7.s1(i8).l4.W1.f(), qv1.d(a2));
                                                x87Var5.f = min;
                                                x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                View b72 = p97Var3.b();
                                                if (b72 instanceof ld2) {
                                                    j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                                }
                                                if (!z72) {
                                                    p97Var3.s.getSwipeBack().e(p97Var3.J);
                                                }
                                                p97Var3.g(true, true);
                                                break;
                                            } else {
                                                x87Var5.e = j97Var3.u;
                                                x87Var5.f = j97Var3.v;
                                                gsb gsbVar2 = j97Var3.W;
                                                x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var3.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                v97Var3.b();
                                                v97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        p97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    p97Var3.d0.c(false);
                                    break;
                                case 4:
                                    p97Var3.d0.c(false);
                                    break;
                                case 5:
                                    p97Var3.d0.a(true);
                                    break;
                                case 6:
                                    v97 v97Var4 = p97Var3.d0;
                                    if (!v97Var4.b) {
                                        lt1 lt1Var = (lt1) v97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) v97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    p97Var3.d0.c(true);
                                    break;
                                case 8:
                                    p97Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) p97Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    p97Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) p97Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    x87 x87Var6 = bw1Var4.x5;
                                    if (x87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        t87 t87Var = bw1Var4.F5;
                                        x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    x87 x87Var7 = p97Var3.d0.d;
                                    if (x87Var7.o) {
                                        boolean z8 = !x87Var7.q;
                                        x87Var7.q = z8;
                                        p97Var3.H.a(z8, true);
                                        p97Var3.I.a(x87Var7.q, true);
                                        if (p97Var3.r.e.size() > 0 && (message2 = ((t87) p97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = x87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (p97Var3.r.f.size() > 0 && (message = ((t87) p97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = x87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        p97Var3.i();
                                        p97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    x87 x87Var8 = p97Var3.d0.d;
                                    boolean z11 = x87Var8.r;
                                    x87Var8.r = !z11;
                                    p97Var3.F.a(z11, true);
                                    if (p97Var3.r.e.size() > 0 && (message4 = ((t87) p97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = x87Var8.r;
                                    }
                                    if (p97Var3.r.f.size() > 0 && (message3 = ((t87) p97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = x87Var8.r;
                                    }
                                    p97Var3.i();
                                    p97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    context3 = context;
                    a8 a8Var4 = new a8(1, v97Var.G, context3, false, false);
                    this.E = a8Var4;
                    a8Var4.j(pf6.M0(2131746142, r11), R.drawable.msg_forward_replace, r11);
                    final byte b8 = 4;
                    a8Var4.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                        public final /* synthetic */ p97 b;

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
                            p97 p97Var3 = this.b;
                            switch (b62) {
                                case 0:
                                    p97Var3.d0.d.d = null;
                                    p97Var3.e.e(false);
                                    p97Var3.g(false, false);
                                    p97Var3.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    j97 j97Var2 = p97Var3.e;
                                    v97 v97Var2 = p97Var3.d0;
                                    if (p97Var3.a(null) != null) {
                                        if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                            gsb gsbVar = j97Var2.W;
                                            t87 a = p97Var3.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                            x87 x87Var4 = v97Var2.d;
                                            int i62 = j97Var2.u;
                                            x87Var4.e = i62;
                                            int i7 = j97Var2.v;
                                            x87Var4.f = i7;
                                            x87Var4.d = qv1.b(i62, i7, a);
                                            v97Var2.b();
                                            v97Var2.a(true);
                                            break;
                                        } else {
                                            p97Var3.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    j97 j97Var3 = p97Var3.e;
                                    v97 v97Var3 = p97Var3.d0;
                                    x87 x87Var5 = v97Var3.d;
                                    int i8 = v97Var3.x;
                                    boolean z72 = v97Var3.b;
                                    if (x87Var5.d != null && !z72) {
                                        x87Var5.d = null;
                                        j97Var3.e(false);
                                        p97Var3.g(false, true);
                                        p97Var3.l(true);
                                        break;
                                    } else if (j97Var3.v - j97Var3.u <= zg7.s1(i8).l4.W1.f()) {
                                        t87 a2 = p97Var3.a(null);
                                        if (a2 != null) {
                                            if (!j97Var3.w()) {
                                                x87Var5.e = 0;
                                                int min = Math.min(zg7.s1(i8).l4.W1.f(), qv1.d(a2));
                                                x87Var5.f = min;
                                                x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                View b72 = p97Var3.b();
                                                if (b72 instanceof ld2) {
                                                    j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                                }
                                                if (!z72) {
                                                    p97Var3.s.getSwipeBack().e(p97Var3.J);
                                                }
                                                p97Var3.g(true, true);
                                                break;
                                            } else {
                                                x87Var5.e = j97Var3.u;
                                                x87Var5.f = j97Var3.v;
                                                gsb gsbVar2 = j97Var3.W;
                                                x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var3.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                v97Var3.b();
                                                v97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        p97Var3.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    p97Var3.d0.c(false);
                                    break;
                                case 4:
                                    p97Var3.d0.c(false);
                                    break;
                                case 5:
                                    p97Var3.d0.a(true);
                                    break;
                                case 6:
                                    v97 v97Var4 = p97Var3.d0;
                                    if (!v97Var4.b) {
                                        lt1 lt1Var = (lt1) v97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) v97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    p97Var3.d0.c(true);
                                    break;
                                case 8:
                                    p97Var3.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) p97Var3.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    p97Var3.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) p97Var3.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    x87 x87Var6 = bw1Var4.x5;
                                    if (x87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        t87 t87Var = bw1Var4.F5;
                                        x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    x87 x87Var7 = p97Var3.d0.d;
                                    if (x87Var7.o) {
                                        boolean z8 = !x87Var7.q;
                                        x87Var7.q = z8;
                                        p97Var3.H.a(z8, true);
                                        p97Var3.I.a(x87Var7.q, true);
                                        if (p97Var3.r.e.size() > 0 && (message2 = ((t87) p97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = x87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (p97Var3.r.f.size() > 0 && (message = ((t87) p97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = x87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        p97Var3.i();
                                        p97Var3.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    x87 x87Var8 = p97Var3.d0.d;
                                    boolean z11 = x87Var8.r;
                                    x87Var8.r = !z11;
                                    p97Var3.F.a(z11, true);
                                    if (p97Var3.r.e.size() > 0 && (message4 = ((t87) p97Var3.r.e.get(0)).k) != null) {
                                        message4.invert_media = x87Var8.r;
                                    }
                                    if (p97Var3.r.f.size() > 0 && (message3 = ((t87) p97Var3.r.f.get(0)).k) != null) {
                                        message3.invert_media = x87Var8.r;
                                    }
                                    p97Var3.i();
                                    p97Var3.V = true;
                                    break;
                            }
                        }
                    });
                    frameLayout2.addView(a8Var4, tye.c(f2, -1));
                    frameLayout2.addView(a8Var3, tye.c(f2, -1));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout2, tye.o(-1, 48));
                }
                if (!z2 && !x87Var.u) {
                    View j8Var2 = new j8(context3, r97Var);
                    vub.i(j8Var2, vub.K(0.06f, xtb.E8), r97Var);
                    j8Var2.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var2, tye.o(-1, 8));
                }
                g(x87Var.d != null, false);
                a8 a8Var5 = new a8(1, v97Var.G, context3, false, false);
                a8Var5.j(pf6.M0(2131754203, r11), R.drawable.msg_select, r11);
                final byte b9 = 5;
                a8Var5.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                    public final /* synthetic */ p97 b;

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
                        p97 p97Var3 = this.b;
                        switch (b62) {
                            case 0:
                                p97Var3.d0.d.d = null;
                                p97Var3.e.e(false);
                                p97Var3.g(false, false);
                                p97Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                j97 j97Var2 = p97Var3.e;
                                v97 v97Var2 = p97Var3.d0;
                                if (p97Var3.a(null) != null) {
                                    if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                        gsb gsbVar = j97Var2.W;
                                        t87 a = p97Var3.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                        x87 x87Var4 = v97Var2.d;
                                        int i62 = j97Var2.u;
                                        x87Var4.e = i62;
                                        int i7 = j97Var2.v;
                                        x87Var4.f = i7;
                                        x87Var4.d = qv1.b(i62, i7, a);
                                        v97Var2.b();
                                        v97Var2.a(true);
                                        break;
                                    } else {
                                        p97Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                j97 j97Var3 = p97Var3.e;
                                v97 v97Var3 = p97Var3.d0;
                                x87 x87Var5 = v97Var3.d;
                                int i8 = v97Var3.x;
                                boolean z72 = v97Var3.b;
                                if (x87Var5.d != null && !z72) {
                                    x87Var5.d = null;
                                    j97Var3.e(false);
                                    p97Var3.g(false, true);
                                    p97Var3.l(true);
                                    break;
                                } else if (j97Var3.v - j97Var3.u <= zg7.s1(i8).l4.W1.f()) {
                                    t87 a2 = p97Var3.a(null);
                                    if (a2 != null) {
                                        if (!j97Var3.w()) {
                                            x87Var5.e = 0;
                                            int min = Math.min(zg7.s1(i8).l4.W1.f(), qv1.d(a2));
                                            x87Var5.f = min;
                                            x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                            View b72 = p97Var3.b();
                                            if (b72 instanceof ld2) {
                                                j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                            }
                                            if (!z72) {
                                                p97Var3.s.getSwipeBack().e(p97Var3.J);
                                            }
                                            p97Var3.g(true, true);
                                            break;
                                        } else {
                                            x87Var5.e = j97Var3.u;
                                            x87Var5.f = j97Var3.v;
                                            gsb gsbVar2 = j97Var3.W;
                                            x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var3.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                            v97Var3.b();
                                            v97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    p97Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                p97Var3.d0.c(false);
                                break;
                            case 4:
                                p97Var3.d0.c(false);
                                break;
                            case 5:
                                p97Var3.d0.a(true);
                                break;
                            case 6:
                                v97 v97Var4 = p97Var3.d0;
                                if (!v97Var4.b) {
                                    lt1 lt1Var = (lt1) v97Var4;
                                    lt1Var.a(true);
                                    bw1 bw1Var = lt1Var.I;
                                    bw1Var.F5 = null;
                                    bw1Var.D5 = null;
                                    bw1Var.x5.f(null, null, bw1Var.l6, null);
                                    bw1Var.D6();
                                    break;
                                } else {
                                    lt1 lt1Var2 = (lt1) v97Var4;
                                    lt1Var2.a(true);
                                    bw1 bw1Var2 = lt1Var2.I;
                                    bw1Var2.D5 = null;
                                    bw1Var2.dc(bw1Var2.F5);
                                    break;
                                }
                            case 7:
                                p97Var3.d0.c(true);
                                break;
                            case 8:
                                p97Var3.d0.a(true);
                                break;
                            case 9:
                                lt1 lt1Var3 = (lt1) p97Var3.d0;
                                lt1Var3.a(true);
                                bw1 bw1Var3 = lt1Var3.I;
                                bw1Var3.x5.d(null, bw1Var3.l6);
                                bw1Var3.D6();
                                break;
                            case 10:
                                p97Var3.d0.a(true);
                                break;
                            case 11:
                                lt1 lt1Var4 = (lt1) p97Var3.d0;
                                lt1Var4.a(true);
                                bw1 bw1Var4 = lt1Var4.I;
                                bw1Var4.Y5 = null;
                                ns1 ns1Var = bw1Var4.a0;
                                if (ns1Var != null) {
                                    ns1Var.M3 = null;
                                    ns1Var.N3 = false;
                                }
                                x87 x87Var6 = bw1Var4.x5;
                                if (x87Var6 != null) {
                                    i52 = ((e) bw1Var4).currentAccount;
                                    t87 t87Var = bw1Var4.F5;
                                    x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                }
                                bw1Var4.D6();
                                break;
                            case 12:
                                x87 x87Var7 = p97Var3.d0.d;
                                if (x87Var7.o) {
                                    boolean z8 = !x87Var7.q;
                                    x87Var7.q = z8;
                                    p97Var3.H.a(z8, true);
                                    p97Var3.I.a(x87Var7.q, true);
                                    if (p97Var3.r.e.size() > 0 && (message2 = ((t87) p97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = x87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (p97Var3.r.f.size() > 0 && (message = ((t87) p97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = x87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    p97Var3.i();
                                    p97Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                x87 x87Var8 = p97Var3.d0.d;
                                boolean z11 = x87Var8.r;
                                x87Var8.r = !z11;
                                p97Var3.F.a(z11, true);
                                if (p97Var3.r.e.size() > 0 && (message4 = ((t87) p97Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = x87Var8.r;
                                }
                                if (p97Var3.r.f.size() > 0 && (message3 = ((t87) p97Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = x87Var8.r;
                                }
                                p97Var3.i();
                                p97Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var5, tye.o(-1, 48));
                a8 a8Var6 = new a8(1, v97Var.G, context, false, true);
                a8Var6.j(pf6.M0(z4 ? 2131751317 : 2131751316, r11), R.drawable.msg_delete, r11);
                int i7 = xtb.q7;
                int i8 = xtb.p7;
                a8Var6.c(i7, i8);
                a8Var6.h(0.12f, i8);
                final byte b10 = 6;
                a8Var6.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                    public final /* synthetic */ p97 b;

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
                        p97 p97Var3 = this.b;
                        switch (b62) {
                            case 0:
                                p97Var3.d0.d.d = null;
                                p97Var3.e.e(false);
                                p97Var3.g(false, false);
                                p97Var3.s.getSwipeBack().b(true);
                                break;
                            case 1:
                                j97 j97Var2 = p97Var3.e;
                                v97 v97Var2 = p97Var3.d0;
                                if (p97Var3.a(null) != null) {
                                    if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                        gsb gsbVar = j97Var2.W;
                                        t87 a = p97Var3.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                        x87 x87Var4 = v97Var2.d;
                                        int i62 = j97Var2.u;
                                        x87Var4.e = i62;
                                        int i72 = j97Var2.v;
                                        x87Var4.f = i72;
                                        x87Var4.d = qv1.b(i62, i72, a);
                                        v97Var2.b();
                                        v97Var2.a(true);
                                        break;
                                    } else {
                                        p97Var3.f();
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                j97 j97Var3 = p97Var3.e;
                                v97 v97Var3 = p97Var3.d0;
                                x87 x87Var5 = v97Var3.d;
                                int i82 = v97Var3.x;
                                boolean z72 = v97Var3.b;
                                if (x87Var5.d != null && !z72) {
                                    x87Var5.d = null;
                                    j97Var3.e(false);
                                    p97Var3.g(false, true);
                                    p97Var3.l(true);
                                    break;
                                } else if (j97Var3.v - j97Var3.u <= zg7.s1(i82).l4.W1.f()) {
                                    t87 a2 = p97Var3.a(null);
                                    if (a2 != null) {
                                        if (!j97Var3.w()) {
                                            x87Var5.e = 0;
                                            int min = Math.min(zg7.s1(i82).l4.W1.f(), qv1.d(a2));
                                            x87Var5.f = min;
                                            x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                            View b72 = p97Var3.b();
                                            if (b72 instanceof ld2) {
                                                j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                            }
                                            if (!z72) {
                                                p97Var3.s.getSwipeBack().e(p97Var3.J);
                                            }
                                            p97Var3.g(true, true);
                                            break;
                                        } else {
                                            x87Var5.e = j97Var3.u;
                                            x87Var5.f = j97Var3.v;
                                            gsb gsbVar2 = j97Var3.W;
                                            x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var3.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                            v97Var3.b();
                                            v97Var3.a(true);
                                            break;
                                        }
                                    }
                                } else {
                                    p97Var3.f();
                                    break;
                                }
                                break;
                            case 3:
                                p97Var3.d0.c(false);
                                break;
                            case 4:
                                p97Var3.d0.c(false);
                                break;
                            case 5:
                                p97Var3.d0.a(true);
                                break;
                            case 6:
                                v97 v97Var4 = p97Var3.d0;
                                if (!v97Var4.b) {
                                    lt1 lt1Var = (lt1) v97Var4;
                                    lt1Var.a(true);
                                    bw1 bw1Var = lt1Var.I;
                                    bw1Var.F5 = null;
                                    bw1Var.D5 = null;
                                    bw1Var.x5.f(null, null, bw1Var.l6, null);
                                    bw1Var.D6();
                                    break;
                                } else {
                                    lt1 lt1Var2 = (lt1) v97Var4;
                                    lt1Var2.a(true);
                                    bw1 bw1Var2 = lt1Var2.I;
                                    bw1Var2.D5 = null;
                                    bw1Var2.dc(bw1Var2.F5);
                                    break;
                                }
                            case 7:
                                p97Var3.d0.c(true);
                                break;
                            case 8:
                                p97Var3.d0.a(true);
                                break;
                            case 9:
                                lt1 lt1Var3 = (lt1) p97Var3.d0;
                                lt1Var3.a(true);
                                bw1 bw1Var3 = lt1Var3.I;
                                bw1Var3.x5.d(null, bw1Var3.l6);
                                bw1Var3.D6();
                                break;
                            case 10:
                                p97Var3.d0.a(true);
                                break;
                            case 11:
                                lt1 lt1Var4 = (lt1) p97Var3.d0;
                                lt1Var4.a(true);
                                bw1 bw1Var4 = lt1Var4.I;
                                bw1Var4.Y5 = null;
                                ns1 ns1Var = bw1Var4.a0;
                                if (ns1Var != null) {
                                    ns1Var.M3 = null;
                                    ns1Var.N3 = false;
                                }
                                x87 x87Var6 = bw1Var4.x5;
                                if (x87Var6 != null) {
                                    i52 = ((e) bw1Var4).currentAccount;
                                    t87 t87Var = bw1Var4.F5;
                                    x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                }
                                bw1Var4.D6();
                                break;
                            case 12:
                                x87 x87Var7 = p97Var3.d0.d;
                                if (x87Var7.o) {
                                    boolean z8 = !x87Var7.q;
                                    x87Var7.q = z8;
                                    p97Var3.H.a(z8, true);
                                    p97Var3.I.a(x87Var7.q, true);
                                    if (p97Var3.r.e.size() > 0 && (message2 = ((t87) p97Var3.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                        boolean z9 = x87Var7.q;
                                        messageMedia2.force_small_media = z9;
                                        messageMedia2.force_large_media = !z9;
                                    }
                                    if (p97Var3.r.f.size() > 0 && (message = ((t87) p97Var3.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                        boolean z10 = x87Var7.q;
                                        messageMedia.force_small_media = z10;
                                        messageMedia.force_large_media = !z10;
                                    }
                                    p97Var3.i();
                                    p97Var3.V = true;
                                    break;
                                }
                                break;
                            default:
                                x87 x87Var8 = p97Var3.d0.d;
                                boolean z11 = x87Var8.r;
                                x87Var8.r = !z11;
                                p97Var3.F.a(z11, true);
                                if (p97Var3.r.e.size() > 0 && (message4 = ((t87) p97Var3.r.e.get(0)).k) != null) {
                                    message4.invert_media = x87Var8.r;
                                }
                                if (p97Var3.r.f.size() > 0 && (message3 = ((t87) p97Var3.r.f.get(0)).k) != null) {
                                    message3.invert_media = x87Var8.r;
                                }
                                p97Var3.i();
                                p97Var3.V = true;
                                break;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var6, tye.o(-1, 48));
                context2 = context;
                p97Var2 = this;
                viewOutlineProvider = r11;
                i2 = p97Var2.a;
                if (i2 == 1) {
                    p97Var2.r = x87Var.b;
                } else if (i2 == 0) {
                    p97Var2.r = x87Var.a;
                } else if (i2 == 2) {
                    p97Var2.r = x87Var.c;
                }
                m = p97Var2.e.m(context2);
                p97Var2.d = m;
                m.setElevation(ol.M(8.0f));
                m.setOutlineProvider(viewOutlineProvider);
                if (m.getParent() instanceof ViewGroup) {
                    ((ViewGroup) m.getParent()).removeView(m);
                }
                p97Var2.addView(m, tye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ol.p, 0.0f, 0.0f));
                p97Var2.e.Q(p97Var2.f);
            }
        }
        x87Var = x87Var3;
        viewOutlineProvider = null;
        viewOutlineProvider = null;
        if (i != 1 || x87Var.b == null) {
            final p97 p97Var3 = this;
            p97Var = p97Var3;
            if (i == 2) {
                p97Var = p97Var3;
                if (x87Var.c != null) {
                    u97 u97Var3 = new u97(context, R.raw.position_below, pf6.M0(2131748670, null), R.raw.position_above, pf6.M0(2131748666, null), v97Var.G);
                    p97Var3.F = u97Var3;
                    u97Var3.a(!x87Var.r, false);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(u97Var3, tye.o(-1, 48));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    p97Var3.G = frameLayout3;
                    int i9 = xtb.I5;
                    eg0 Y2 = xtb.Y(xtb.v0(i9, r97Var), 0, 0);
                    rub M2 = vub.M(i9);
                    frameLayout3.setBackground(Y2);
                    vub.j(frameLayout3, Y2, null, M2, r97Var);
                    u97 u97Var4 = new u97(context, R.raw.media_shrink, pf6.M0(2131748642, null), R.raw.media_enlarge, pf6.M0(2131748641, null), v97Var.G);
                    p97Var3.H = u97Var4;
                    u97Var4.setBackground(null);
                    u97Var4.setVisibility(x87Var.p ? 4 : 0);
                    frameLayout3.addView(u97Var4, tye.o(-1, 48));
                    u97 u97Var5 = new u97(context, R.raw.media_shrink, pf6.M0(2131748628, null), R.raw.media_enlarge, pf6.M0(2131748627, null), v97Var.G);
                    p97Var3.I = u97Var5;
                    u97Var5.setBackground(null);
                    u97Var5.setVisibility(!x87Var.p ? 4 : 0);
                    frameLayout3.setAlpha(x87Var.o ? 1.0f : 0.5f);
                    frameLayout3.addView(u97Var5, tye.o(-1, 48));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout3, tye.o(-1, 48));
                    frameLayout3.setVisibility((!x87Var.n || x87Var.o) ? 0 : 8);
                    u97Var4.a(x87Var.q, false);
                    u97Var5.a(x87Var.q, false);
                    View j8Var3 = new j8(context, r97Var);
                    vub.i(j8Var3, vub.K(0.06f, xtb.E8), r97Var);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var3, tye.o(-1, 8));
                    a8 a8Var7 = new a8(1, v97Var.G, context, false, false);
                    a8Var7.j(pf6.M0(2131754203, null), R.drawable.msg_select, null);
                    final byte b11 = 10;
                    a8Var7.setOnClickListener(new View.OnClickListener(p97Var3) { // from class: d97
                        public final /* synthetic */ p97 b;

                        {
                            this.b = p97Var3;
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
                            p97 p97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    p97Var32.d0.d.d = null;
                                    p97Var32.e.e(false);
                                    p97Var32.g(false, false);
                                    p97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    j97 j97Var2 = p97Var32.e;
                                    v97 v97Var2 = p97Var32.d0;
                                    if (p97Var32.a(null) != null) {
                                        if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                            gsb gsbVar = j97Var2.W;
                                            t87 a = p97Var32.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                            x87 x87Var4 = v97Var2.d;
                                            int i62 = j97Var2.u;
                                            x87Var4.e = i62;
                                            int i72 = j97Var2.v;
                                            x87Var4.f = i72;
                                            x87Var4.d = qv1.b(i62, i72, a);
                                            v97Var2.b();
                                            v97Var2.a(true);
                                            break;
                                        } else {
                                            p97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    j97 j97Var3 = p97Var32.e;
                                    v97 v97Var3 = p97Var32.d0;
                                    x87 x87Var5 = v97Var3.d;
                                    int i82 = v97Var3.x;
                                    boolean z72 = v97Var3.b;
                                    if (x87Var5.d != null && !z72) {
                                        x87Var5.d = null;
                                        j97Var3.e(false);
                                        p97Var32.g(false, true);
                                        p97Var32.l(true);
                                        break;
                                    } else if (j97Var3.v - j97Var3.u <= zg7.s1(i82).l4.W1.f()) {
                                        t87 a2 = p97Var32.a(null);
                                        if (a2 != null) {
                                            if (!j97Var3.w()) {
                                                x87Var5.e = 0;
                                                int min = Math.min(zg7.s1(i82).l4.W1.f(), qv1.d(a2));
                                                x87Var5.f = min;
                                                x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                View b72 = p97Var32.b();
                                                if (b72 instanceof ld2) {
                                                    j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                                }
                                                if (!z72) {
                                                    p97Var32.s.getSwipeBack().e(p97Var32.J);
                                                }
                                                p97Var32.g(true, true);
                                                break;
                                            } else {
                                                x87Var5.e = j97Var3.u;
                                                x87Var5.f = j97Var3.v;
                                                gsb gsbVar2 = j97Var3.W;
                                                x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var32.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                v97Var3.b();
                                                v97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        p97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    p97Var32.d0.c(false);
                                    break;
                                case 4:
                                    p97Var32.d0.c(false);
                                    break;
                                case 5:
                                    p97Var32.d0.a(true);
                                    break;
                                case 6:
                                    v97 v97Var4 = p97Var32.d0;
                                    if (!v97Var4.b) {
                                        lt1 lt1Var = (lt1) v97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) v97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    p97Var32.d0.c(true);
                                    break;
                                case 8:
                                    p97Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) p97Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    p97Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) p97Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    x87 x87Var6 = bw1Var4.x5;
                                    if (x87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        t87 t87Var = bw1Var4.F5;
                                        x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    x87 x87Var7 = p97Var32.d0.d;
                                    if (x87Var7.o) {
                                        boolean z8 = !x87Var7.q;
                                        x87Var7.q = z8;
                                        p97Var32.H.a(z8, true);
                                        p97Var32.I.a(x87Var7.q, true);
                                        if (p97Var32.r.e.size() > 0 && (message2 = ((t87) p97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = x87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (p97Var32.r.f.size() > 0 && (message = ((t87) p97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = x87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        p97Var32.i();
                                        p97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    x87 x87Var8 = p97Var32.d0.d;
                                    boolean z11 = x87Var8.r;
                                    x87Var8.r = !z11;
                                    p97Var32.F.a(z11, true);
                                    if (p97Var32.r.e.size() > 0 && (message4 = ((t87) p97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = x87Var8.r;
                                    }
                                    if (p97Var32.r.f.size() > 0 && (message3 = ((t87) p97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = x87Var8.r;
                                    }
                                    p97Var32.i();
                                    p97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var7, tye.o(-1, 48));
                    a8 a8Var8 = new a8(1, v97Var.G, context, false, true);
                    context2 = context;
                    a8Var8.j(pf6.M0(2131751318, null), R.drawable.msg_delete, null);
                    int i10 = xtb.q7;
                    int i11 = xtb.p7;
                    a8Var8.c(i10, i11);
                    final byte b12 = 11;
                    a8Var8.setOnClickListener(new View.OnClickListener(p97Var3) { // from class: d97
                        public final /* synthetic */ p97 b;

                        {
                            this.b = p97Var3;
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
                            p97 p97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    p97Var32.d0.d.d = null;
                                    p97Var32.e.e(false);
                                    p97Var32.g(false, false);
                                    p97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    j97 j97Var2 = p97Var32.e;
                                    v97 v97Var2 = p97Var32.d0;
                                    if (p97Var32.a(null) != null) {
                                        if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                            gsb gsbVar = j97Var2.W;
                                            t87 a = p97Var32.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                            x87 x87Var4 = v97Var2.d;
                                            int i62 = j97Var2.u;
                                            x87Var4.e = i62;
                                            int i72 = j97Var2.v;
                                            x87Var4.f = i72;
                                            x87Var4.d = qv1.b(i62, i72, a);
                                            v97Var2.b();
                                            v97Var2.a(true);
                                            break;
                                        } else {
                                            p97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    j97 j97Var3 = p97Var32.e;
                                    v97 v97Var3 = p97Var32.d0;
                                    x87 x87Var5 = v97Var3.d;
                                    int i82 = v97Var3.x;
                                    boolean z72 = v97Var3.b;
                                    if (x87Var5.d != null && !z72) {
                                        x87Var5.d = null;
                                        j97Var3.e(false);
                                        p97Var32.g(false, true);
                                        p97Var32.l(true);
                                        break;
                                    } else if (j97Var3.v - j97Var3.u <= zg7.s1(i82).l4.W1.f()) {
                                        t87 a2 = p97Var32.a(null);
                                        if (a2 != null) {
                                            if (!j97Var3.w()) {
                                                x87Var5.e = 0;
                                                int min = Math.min(zg7.s1(i82).l4.W1.f(), qv1.d(a2));
                                                x87Var5.f = min;
                                                x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                View b72 = p97Var32.b();
                                                if (b72 instanceof ld2) {
                                                    j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                                }
                                                if (!z72) {
                                                    p97Var32.s.getSwipeBack().e(p97Var32.J);
                                                }
                                                p97Var32.g(true, true);
                                                break;
                                            } else {
                                                x87Var5.e = j97Var3.u;
                                                x87Var5.f = j97Var3.v;
                                                gsb gsbVar2 = j97Var3.W;
                                                x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var32.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                v97Var3.b();
                                                v97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        p97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    p97Var32.d0.c(false);
                                    break;
                                case 4:
                                    p97Var32.d0.c(false);
                                    break;
                                case 5:
                                    p97Var32.d0.a(true);
                                    break;
                                case 6:
                                    v97 v97Var4 = p97Var32.d0;
                                    if (!v97Var4.b) {
                                        lt1 lt1Var = (lt1) v97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) v97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    p97Var32.d0.c(true);
                                    break;
                                case 8:
                                    p97Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) p97Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    p97Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) p97Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    x87 x87Var6 = bw1Var4.x5;
                                    if (x87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        t87 t87Var = bw1Var4.F5;
                                        x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    x87 x87Var7 = p97Var32.d0.d;
                                    if (x87Var7.o) {
                                        boolean z8 = !x87Var7.q;
                                        x87Var7.q = z8;
                                        p97Var32.H.a(z8, true);
                                        p97Var32.I.a(x87Var7.q, true);
                                        if (p97Var32.r.e.size() > 0 && (message2 = ((t87) p97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = x87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (p97Var32.r.f.size() > 0 && (message = ((t87) p97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = x87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        p97Var32.i();
                                        p97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    x87 x87Var8 = p97Var32.d0.d;
                                    boolean z11 = x87Var8.r;
                                    x87Var8.r = !z11;
                                    p97Var32.F.a(z11, true);
                                    if (p97Var32.r.e.size() > 0 && (message4 = ((t87) p97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = x87Var8.r;
                                    }
                                    if (p97Var32.r.f.size() > 0 && (message3 = ((t87) p97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = x87Var8.r;
                                    }
                                    p97Var32.i();
                                    p97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    a8Var8.h(0.12f, i11);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var8, tye.o(-1, 48));
                    final byte b13 = 12;
                    frameLayout3.setOnClickListener(new View.OnClickListener(p97Var3) { // from class: d97
                        public final /* synthetic */ p97 b;

                        {
                            this.b = p97Var3;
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
                            p97 p97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    p97Var32.d0.d.d = null;
                                    p97Var32.e.e(false);
                                    p97Var32.g(false, false);
                                    p97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    j97 j97Var2 = p97Var32.e;
                                    v97 v97Var2 = p97Var32.d0;
                                    if (p97Var32.a(null) != null) {
                                        if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                            gsb gsbVar = j97Var2.W;
                                            t87 a = p97Var32.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                            x87 x87Var4 = v97Var2.d;
                                            int i62 = j97Var2.u;
                                            x87Var4.e = i62;
                                            int i72 = j97Var2.v;
                                            x87Var4.f = i72;
                                            x87Var4.d = qv1.b(i62, i72, a);
                                            v97Var2.b();
                                            v97Var2.a(true);
                                            break;
                                        } else {
                                            p97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    j97 j97Var3 = p97Var32.e;
                                    v97 v97Var3 = p97Var32.d0;
                                    x87 x87Var5 = v97Var3.d;
                                    int i82 = v97Var3.x;
                                    boolean z72 = v97Var3.b;
                                    if (x87Var5.d != null && !z72) {
                                        x87Var5.d = null;
                                        j97Var3.e(false);
                                        p97Var32.g(false, true);
                                        p97Var32.l(true);
                                        break;
                                    } else if (j97Var3.v - j97Var3.u <= zg7.s1(i82).l4.W1.f()) {
                                        t87 a2 = p97Var32.a(null);
                                        if (a2 != null) {
                                            if (!j97Var3.w()) {
                                                x87Var5.e = 0;
                                                int min = Math.min(zg7.s1(i82).l4.W1.f(), qv1.d(a2));
                                                x87Var5.f = min;
                                                x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                View b72 = p97Var32.b();
                                                if (b72 instanceof ld2) {
                                                    j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                                }
                                                if (!z72) {
                                                    p97Var32.s.getSwipeBack().e(p97Var32.J);
                                                }
                                                p97Var32.g(true, true);
                                                break;
                                            } else {
                                                x87Var5.e = j97Var3.u;
                                                x87Var5.f = j97Var3.v;
                                                gsb gsbVar2 = j97Var3.W;
                                                x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var32.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                v97Var3.b();
                                                v97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        p97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    p97Var32.d0.c(false);
                                    break;
                                case 4:
                                    p97Var32.d0.c(false);
                                    break;
                                case 5:
                                    p97Var32.d0.a(true);
                                    break;
                                case 6:
                                    v97 v97Var4 = p97Var32.d0;
                                    if (!v97Var4.b) {
                                        lt1 lt1Var = (lt1) v97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) v97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    p97Var32.d0.c(true);
                                    break;
                                case 8:
                                    p97Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) p97Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    p97Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) p97Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    x87 x87Var6 = bw1Var4.x5;
                                    if (x87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        t87 t87Var = bw1Var4.F5;
                                        x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    x87 x87Var7 = p97Var32.d0.d;
                                    if (x87Var7.o) {
                                        boolean z8 = !x87Var7.q;
                                        x87Var7.q = z8;
                                        p97Var32.H.a(z8, true);
                                        p97Var32.I.a(x87Var7.q, true);
                                        if (p97Var32.r.e.size() > 0 && (message2 = ((t87) p97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = x87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (p97Var32.r.f.size() > 0 && (message = ((t87) p97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = x87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        p97Var32.i();
                                        p97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    x87 x87Var8 = p97Var32.d0.d;
                                    boolean z11 = x87Var8.r;
                                    x87Var8.r = !z11;
                                    p97Var32.F.a(z11, true);
                                    if (p97Var32.r.e.size() > 0 && (message4 = ((t87) p97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = x87Var8.r;
                                    }
                                    if (p97Var32.r.f.size() > 0 && (message3 = ((t87) p97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = x87Var8.r;
                                    }
                                    p97Var32.i();
                                    p97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    final byte b14 = 13;
                    u97Var3.setOnClickListener(new View.OnClickListener(p97Var3) { // from class: d97
                        public final /* synthetic */ p97 b;

                        {
                            this.b = p97Var3;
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
                            p97 p97Var32 = this.b;
                            switch (b62) {
                                case 0:
                                    p97Var32.d0.d.d = null;
                                    p97Var32.e.e(false);
                                    p97Var32.g(false, false);
                                    p97Var32.s.getSwipeBack().b(true);
                                    break;
                                case 1:
                                    j97 j97Var2 = p97Var32.e;
                                    v97 v97Var2 = p97Var32.d0;
                                    if (p97Var32.a(null) != null) {
                                        if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                            gsb gsbVar = j97Var2.W;
                                            t87 a = p97Var32.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                            x87 x87Var4 = v97Var2.d;
                                            int i62 = j97Var2.u;
                                            x87Var4.e = i62;
                                            int i72 = j97Var2.v;
                                            x87Var4.f = i72;
                                            x87Var4.d = qv1.b(i62, i72, a);
                                            v97Var2.b();
                                            v97Var2.a(true);
                                            break;
                                        } else {
                                            p97Var32.f();
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    j97 j97Var3 = p97Var32.e;
                                    v97 v97Var3 = p97Var32.d0;
                                    x87 x87Var5 = v97Var3.d;
                                    int i82 = v97Var3.x;
                                    boolean z72 = v97Var3.b;
                                    if (x87Var5.d != null && !z72) {
                                        x87Var5.d = null;
                                        j97Var3.e(false);
                                        p97Var32.g(false, true);
                                        p97Var32.l(true);
                                        break;
                                    } else if (j97Var3.v - j97Var3.u <= zg7.s1(i82).l4.W1.f()) {
                                        t87 a2 = p97Var32.a(null);
                                        if (a2 != null) {
                                            if (!j97Var3.w()) {
                                                x87Var5.e = 0;
                                                int min = Math.min(zg7.s1(i82).l4.W1.f(), qv1.d(a2));
                                                x87Var5.f = min;
                                                x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                                View b72 = p97Var32.b();
                                                if (b72 instanceof ld2) {
                                                    j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                                }
                                                if (!z72) {
                                                    p97Var32.s.getSwipeBack().e(p97Var32.J);
                                                }
                                                p97Var32.g(true, true);
                                                break;
                                            } else {
                                                x87Var5.e = j97Var3.u;
                                                x87Var5.f = j97Var3.v;
                                                gsb gsbVar2 = j97Var3.W;
                                                x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var32.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                                v97Var3.b();
                                                v97Var3.a(true);
                                                break;
                                            }
                                        }
                                    } else {
                                        p97Var32.f();
                                        break;
                                    }
                                    break;
                                case 3:
                                    p97Var32.d0.c(false);
                                    break;
                                case 4:
                                    p97Var32.d0.c(false);
                                    break;
                                case 5:
                                    p97Var32.d0.a(true);
                                    break;
                                case 6:
                                    v97 v97Var4 = p97Var32.d0;
                                    if (!v97Var4.b) {
                                        lt1 lt1Var = (lt1) v97Var4;
                                        lt1Var.a(true);
                                        bw1 bw1Var = lt1Var.I;
                                        bw1Var.F5 = null;
                                        bw1Var.D5 = null;
                                        bw1Var.x5.f(null, null, bw1Var.l6, null);
                                        bw1Var.D6();
                                        break;
                                    } else {
                                        lt1 lt1Var2 = (lt1) v97Var4;
                                        lt1Var2.a(true);
                                        bw1 bw1Var2 = lt1Var2.I;
                                        bw1Var2.D5 = null;
                                        bw1Var2.dc(bw1Var2.F5);
                                        break;
                                    }
                                case 7:
                                    p97Var32.d0.c(true);
                                    break;
                                case 8:
                                    p97Var32.d0.a(true);
                                    break;
                                case 9:
                                    lt1 lt1Var3 = (lt1) p97Var32.d0;
                                    lt1Var3.a(true);
                                    bw1 bw1Var3 = lt1Var3.I;
                                    bw1Var3.x5.d(null, bw1Var3.l6);
                                    bw1Var3.D6();
                                    break;
                                case 10:
                                    p97Var32.d0.a(true);
                                    break;
                                case 11:
                                    lt1 lt1Var4 = (lt1) p97Var32.d0;
                                    lt1Var4.a(true);
                                    bw1 bw1Var4 = lt1Var4.I;
                                    bw1Var4.Y5 = null;
                                    ns1 ns1Var = bw1Var4.a0;
                                    if (ns1Var != null) {
                                        ns1Var.M3 = null;
                                        ns1Var.N3 = false;
                                    }
                                    x87 x87Var6 = bw1Var4.x5;
                                    if (x87Var6 != null) {
                                        i52 = ((e) bw1Var4).currentAccount;
                                        t87 t87Var = bw1Var4.F5;
                                        x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                                    }
                                    bw1Var4.D6();
                                    break;
                                case 12:
                                    x87 x87Var7 = p97Var32.d0.d;
                                    if (x87Var7.o) {
                                        boolean z8 = !x87Var7.q;
                                        x87Var7.q = z8;
                                        p97Var32.H.a(z8, true);
                                        p97Var32.I.a(x87Var7.q, true);
                                        if (p97Var32.r.e.size() > 0 && (message2 = ((t87) p97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                            boolean z9 = x87Var7.q;
                                            messageMedia2.force_small_media = z9;
                                            messageMedia2.force_large_media = !z9;
                                        }
                                        if (p97Var32.r.f.size() > 0 && (message = ((t87) p97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                            boolean z10 = x87Var7.q;
                                            messageMedia.force_small_media = z10;
                                            messageMedia.force_large_media = !z10;
                                        }
                                        p97Var32.i();
                                        p97Var32.V = true;
                                        break;
                                    }
                                    break;
                                default:
                                    x87 x87Var8 = p97Var32.d0.d;
                                    boolean z11 = x87Var8.r;
                                    x87Var8.r = !z11;
                                    p97Var32.F.a(z11, true);
                                    if (p97Var32.r.e.size() > 0 && (message4 = ((t87) p97Var32.r.e.get(0)).k) != null) {
                                        message4.invert_media = x87Var8.r;
                                    }
                                    if (p97Var32.r.f.size() > 0 && (message3 = ((t87) p97Var32.r.f.get(0)).k) != null) {
                                        message3.invert_media = x87Var8.r;
                                    }
                                    p97Var32.i();
                                    p97Var32.V = true;
                                    break;
                            }
                        }
                    });
                    p97Var2 = p97Var3;
                    i2 = p97Var2.a;
                    if (i2 == 1) {
                    }
                    m = p97Var2.e.m(context2);
                    p97Var2.d = m;
                    m.setElevation(ol.M(8.0f));
                    m.setOutlineProvider(viewOutlineProvider);
                    if (m.getParent() instanceof ViewGroup) {
                    }
                    p97Var2.addView(m, tye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ol.p, 0.0f, 0.0f));
                    p97Var2.e.Q(p97Var2.f);
                }
            }
        } else {
            if (!ygc.h(v97Var.x).p()) {
                for (int i12 = 0; i12 < x87Var.b.e.size(); i12++) {
                    if (((t87) x87Var.b.e.get(i12)).D == 36) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            u97 u97Var6 = new u97(context, R.raw.name_hide, pf6.M0(x87Var.j ? 2131745047 : 2131745046, null), R.raw.name_show, pf6.M0(x87Var.j ? 2131749055 : 2131749054, null), v97Var.G);
            this.s.a(u97Var6, tye.o(-1, 48));
            if (x87Var.g) {
                u97Var = u97Var6;
                u97 u97Var7 = new u97(context, R.raw.caption_hide, pf6.M0(2131745059, null), R.raw.caption_show, pf6.M0(2131749067, null), v97Var.G);
                u97Var7.a(x87Var.l, false);
                this.s.a(u97Var7, tye.o(-1, 48));
                u97Var2 = u97Var7;
            } else {
                u97Var = u97Var6;
                u97Var2 = null;
            }
            a8 a8Var9 = new a8(0, v97Var.G, context, true, false);
            final byte b15 = 7;
            a8Var9.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                public final /* synthetic */ p97 b;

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
                    p97 p97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            p97Var32.d0.d.d = null;
                            p97Var32.e.e(false);
                            p97Var32.g(false, false);
                            p97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            j97 j97Var2 = p97Var32.e;
                            v97 v97Var2 = p97Var32.d0;
                            if (p97Var32.a(null) != null) {
                                if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                    gsb gsbVar = j97Var2.W;
                                    t87 a = p97Var32.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                    x87 x87Var4 = v97Var2.d;
                                    int i62 = j97Var2.u;
                                    x87Var4.e = i62;
                                    int i72 = j97Var2.v;
                                    x87Var4.f = i72;
                                    x87Var4.d = qv1.b(i62, i72, a);
                                    v97Var2.b();
                                    v97Var2.a(true);
                                    break;
                                } else {
                                    p97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            j97 j97Var3 = p97Var32.e;
                            v97 v97Var3 = p97Var32.d0;
                            x87 x87Var5 = v97Var3.d;
                            int i82 = v97Var3.x;
                            boolean z72 = v97Var3.b;
                            if (x87Var5.d != null && !z72) {
                                x87Var5.d = null;
                                j97Var3.e(false);
                                p97Var32.g(false, true);
                                p97Var32.l(true);
                                break;
                            } else if (j97Var3.v - j97Var3.u <= zg7.s1(i82).l4.W1.f()) {
                                t87 a2 = p97Var32.a(null);
                                if (a2 != null) {
                                    if (!j97Var3.w()) {
                                        x87Var5.e = 0;
                                        int min = Math.min(zg7.s1(i82).l4.W1.f(), qv1.d(a2));
                                        x87Var5.f = min;
                                        x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                        View b72 = p97Var32.b();
                                        if (b72 instanceof ld2) {
                                            j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                        }
                                        if (!z72) {
                                            p97Var32.s.getSwipeBack().e(p97Var32.J);
                                        }
                                        p97Var32.g(true, true);
                                        break;
                                    } else {
                                        x87Var5.e = j97Var3.u;
                                        x87Var5.f = j97Var3.v;
                                        gsb gsbVar2 = j97Var3.W;
                                        x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var32.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                        v97Var3.b();
                                        v97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                p97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            p97Var32.d0.c(false);
                            break;
                        case 4:
                            p97Var32.d0.c(false);
                            break;
                        case 5:
                            p97Var32.d0.a(true);
                            break;
                        case 6:
                            v97 v97Var4 = p97Var32.d0;
                            if (!v97Var4.b) {
                                lt1 lt1Var = (lt1) v97Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) v97Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            p97Var32.d0.c(true);
                            break;
                        case 8:
                            p97Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) p97Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            p97Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) p97Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            x87 x87Var6 = bw1Var4.x5;
                            if (x87Var6 != null) {
                                i52 = ((e) bw1Var4).currentAccount;
                                t87 t87Var = bw1Var4.F5;
                                x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            x87 x87Var7 = p97Var32.d0.d;
                            if (x87Var7.o) {
                                boolean z8 = !x87Var7.q;
                                x87Var7.q = z8;
                                p97Var32.H.a(z8, true);
                                p97Var32.I.a(x87Var7.q, true);
                                if (p97Var32.r.e.size() > 0 && (message2 = ((t87) p97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = x87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (p97Var32.r.f.size() > 0 && (message = ((t87) p97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = x87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                p97Var32.i();
                                p97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            x87 x87Var8 = p97Var32.d0.d;
                            boolean z11 = x87Var8.r;
                            x87Var8.r = !z11;
                            p97Var32.F.a(z11, true);
                            if (p97Var32.r.e.size() > 0 && (message4 = ((t87) p97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = x87Var8.r;
                            }
                            if (p97Var32.r.f.size() > 0 && (message3 = ((t87) p97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = x87Var8.r;
                            }
                            p97Var32.i();
                            p97Var32.V = true;
                            break;
                    }
                }
            });
            a8Var9.j(pf6.M0(2131752505, null), R.drawable.msg_forward_replace, null);
            this.s.a(a8Var9, tye.o(-1, 48));
            j8 j8Var4 = new j8(context, r97Var);
            vub.i(j8Var4, vub.K(0.06f, xtb.E8), r97Var);
            j8Var4.setTag(R.id.fit_width_tag, 1);
            final byte b16 = 8;
            this.s.a(j8Var4, tye.o(-1, 8));
            a8 a8Var10 = new a8(1, v97Var.G, context, false, false);
            a8Var10.j(pf6.M0(2131754203, null), R.drawable.msg_select, null);
            a8Var10.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                public final /* synthetic */ p97 b;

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
                    p97 p97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            p97Var32.d0.d.d = null;
                            p97Var32.e.e(false);
                            p97Var32.g(false, false);
                            p97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            j97 j97Var2 = p97Var32.e;
                            v97 v97Var2 = p97Var32.d0;
                            if (p97Var32.a(null) != null) {
                                if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                    gsb gsbVar = j97Var2.W;
                                    t87 a = p97Var32.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                    x87 x87Var4 = v97Var2.d;
                                    int i62 = j97Var2.u;
                                    x87Var4.e = i62;
                                    int i72 = j97Var2.v;
                                    x87Var4.f = i72;
                                    x87Var4.d = qv1.b(i62, i72, a);
                                    v97Var2.b();
                                    v97Var2.a(true);
                                    break;
                                } else {
                                    p97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            j97 j97Var3 = p97Var32.e;
                            v97 v97Var3 = p97Var32.d0;
                            x87 x87Var5 = v97Var3.d;
                            int i82 = v97Var3.x;
                            boolean z72 = v97Var3.b;
                            if (x87Var5.d != null && !z72) {
                                x87Var5.d = null;
                                j97Var3.e(false);
                                p97Var32.g(false, true);
                                p97Var32.l(true);
                                break;
                            } else if (j97Var3.v - j97Var3.u <= zg7.s1(i82).l4.W1.f()) {
                                t87 a2 = p97Var32.a(null);
                                if (a2 != null) {
                                    if (!j97Var3.w()) {
                                        x87Var5.e = 0;
                                        int min = Math.min(zg7.s1(i82).l4.W1.f(), qv1.d(a2));
                                        x87Var5.f = min;
                                        x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                        View b72 = p97Var32.b();
                                        if (b72 instanceof ld2) {
                                            j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                        }
                                        if (!z72) {
                                            p97Var32.s.getSwipeBack().e(p97Var32.J);
                                        }
                                        p97Var32.g(true, true);
                                        break;
                                    } else {
                                        x87Var5.e = j97Var3.u;
                                        x87Var5.f = j97Var3.v;
                                        gsb gsbVar2 = j97Var3.W;
                                        x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var32.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                        v97Var3.b();
                                        v97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                p97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            p97Var32.d0.c(false);
                            break;
                        case 4:
                            p97Var32.d0.c(false);
                            break;
                        case 5:
                            p97Var32.d0.a(true);
                            break;
                        case 6:
                            v97 v97Var4 = p97Var32.d0;
                            if (!v97Var4.b) {
                                lt1 lt1Var = (lt1) v97Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) v97Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            p97Var32.d0.c(true);
                            break;
                        case 8:
                            p97Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) p97Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            p97Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) p97Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            x87 x87Var6 = bw1Var4.x5;
                            if (x87Var6 != null) {
                                i52 = ((e) bw1Var4).currentAccount;
                                t87 t87Var = bw1Var4.F5;
                                x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            x87 x87Var7 = p97Var32.d0.d;
                            if (x87Var7.o) {
                                boolean z8 = !x87Var7.q;
                                x87Var7.q = z8;
                                p97Var32.H.a(z8, true);
                                p97Var32.I.a(x87Var7.q, true);
                                if (p97Var32.r.e.size() > 0 && (message2 = ((t87) p97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = x87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (p97Var32.r.f.size() > 0 && (message = ((t87) p97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = x87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                p97Var32.i();
                                p97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            x87 x87Var8 = p97Var32.d0.d;
                            boolean z11 = x87Var8.r;
                            x87Var8.r = !z11;
                            p97Var32.F.a(z11, true);
                            if (p97Var32.r.e.size() > 0 && (message4 = ((t87) p97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = x87Var8.r;
                            }
                            if (p97Var32.r.f.size() > 0 && (message3 = ((t87) p97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = x87Var8.r;
                            }
                            p97Var32.i();
                            p97Var32.V = true;
                            break;
                    }
                }
            });
            this.s.a(a8Var10, tye.o(-1, 48));
            a8 a8Var11 = new a8(1, v97Var.G, context, false, true);
            a8Var11.j(pf6.M0(2131751319, null), R.drawable.msg_delete, null);
            int i13 = xtb.q7;
            int i14 = xtb.p7;
            a8Var11.c(i13, i14);
            final byte b17 = 9;
            a8Var11.setOnClickListener(new View.OnClickListener(this) { // from class: d97
                public final /* synthetic */ p97 b;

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
                    p97 p97Var32 = this.b;
                    switch (b62) {
                        case 0:
                            p97Var32.d0.d.d = null;
                            p97Var32.e.e(false);
                            p97Var32.g(false, false);
                            p97Var32.s.getSwipeBack().b(true);
                            break;
                        case 1:
                            j97 j97Var2 = p97Var32.e;
                            v97 v97Var2 = p97Var32.d0;
                            if (p97Var32.a(null) != null) {
                                if (j97Var2.v - j97Var2.u <= zg7.s1(v97Var2.x).l4.W1.f()) {
                                    gsb gsbVar = j97Var2.W;
                                    t87 a = p97Var32.a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                                    x87 x87Var4 = v97Var2.d;
                                    int i62 = j97Var2.u;
                                    x87Var4.e = i62;
                                    int i72 = j97Var2.v;
                                    x87Var4.f = i72;
                                    x87Var4.d = qv1.b(i62, i72, a);
                                    v97Var2.b();
                                    v97Var2.a(true);
                                    break;
                                } else {
                                    p97Var32.f();
                                    break;
                                }
                            }
                            break;
                        case 2:
                            j97 j97Var3 = p97Var32.e;
                            v97 v97Var3 = p97Var32.d0;
                            x87 x87Var5 = v97Var3.d;
                            int i82 = v97Var3.x;
                            boolean z72 = v97Var3.b;
                            if (x87Var5.d != null && !z72) {
                                x87Var5.d = null;
                                j97Var3.e(false);
                                p97Var32.g(false, true);
                                p97Var32.l(true);
                                break;
                            } else if (j97Var3.v - j97Var3.u <= zg7.s1(i82).l4.W1.f()) {
                                t87 a2 = p97Var32.a(null);
                                if (a2 != null) {
                                    if (!j97Var3.w()) {
                                        x87Var5.e = 0;
                                        int min = Math.min(zg7.s1(i82).l4.W1.f(), qv1.d(a2));
                                        x87Var5.f = min;
                                        x87Var5.d = qv1.b(x87Var5.e, min, a2);
                                        View b72 = p97Var32.b();
                                        if (b72 instanceof ld2) {
                                            j97Var3.Z((ld2) b72, x87Var5.e, x87Var5.f);
                                        }
                                        if (!z72) {
                                            p97Var32.s.getSwipeBack().e(p97Var32.J);
                                        }
                                        p97Var32.g(true, true);
                                        break;
                                    } else {
                                        x87Var5.e = j97Var3.u;
                                        x87Var5.f = j97Var3.v;
                                        gsb gsbVar2 = j97Var3.W;
                                        x87Var5.d = qv1.b(x87Var5.e, x87Var5.f, p97Var32.a(gsbVar2 != null ? ((ld2) gsbVar2).getMessageObject() : null));
                                        v97Var3.b();
                                        v97Var3.a(true);
                                        break;
                                    }
                                }
                            } else {
                                p97Var32.f();
                                break;
                            }
                            break;
                        case 3:
                            p97Var32.d0.c(false);
                            break;
                        case 4:
                            p97Var32.d0.c(false);
                            break;
                        case 5:
                            p97Var32.d0.a(true);
                            break;
                        case 6:
                            v97 v97Var4 = p97Var32.d0;
                            if (!v97Var4.b) {
                                lt1 lt1Var = (lt1) v97Var4;
                                lt1Var.a(true);
                                bw1 bw1Var = lt1Var.I;
                                bw1Var.F5 = null;
                                bw1Var.D5 = null;
                                bw1Var.x5.f(null, null, bw1Var.l6, null);
                                bw1Var.D6();
                                break;
                            } else {
                                lt1 lt1Var2 = (lt1) v97Var4;
                                lt1Var2.a(true);
                                bw1 bw1Var2 = lt1Var2.I;
                                bw1Var2.D5 = null;
                                bw1Var2.dc(bw1Var2.F5);
                                break;
                            }
                        case 7:
                            p97Var32.d0.c(true);
                            break;
                        case 8:
                            p97Var32.d0.a(true);
                            break;
                        case 9:
                            lt1 lt1Var3 = (lt1) p97Var32.d0;
                            lt1Var3.a(true);
                            bw1 bw1Var3 = lt1Var3.I;
                            bw1Var3.x5.d(null, bw1Var3.l6);
                            bw1Var3.D6();
                            break;
                        case 10:
                            p97Var32.d0.a(true);
                            break;
                        case 11:
                            lt1 lt1Var4 = (lt1) p97Var32.d0;
                            lt1Var4.a(true);
                            bw1 bw1Var4 = lt1Var4.I;
                            bw1Var4.Y5 = null;
                            ns1 ns1Var = bw1Var4.a0;
                            if (ns1Var != null) {
                                ns1Var.M3 = null;
                                ns1Var.N3 = false;
                            }
                            x87 x87Var6 = bw1Var4.x5;
                            if (x87Var6 != null) {
                                i52 = ((e) bw1Var4).currentAccount;
                                t87 t87Var = bw1Var4.F5;
                                x87Var6.e(i52, null, null, t87Var == bw1Var4.m4 ? null : t87Var, bw1Var4.D5, bw1Var4.H5);
                            }
                            bw1Var4.D6();
                            break;
                        case 12:
                            x87 x87Var7 = p97Var32.d0.d;
                            if (x87Var7.o) {
                                boolean z8 = !x87Var7.q;
                                x87Var7.q = z8;
                                p97Var32.H.a(z8, true);
                                p97Var32.I.a(x87Var7.q, true);
                                if (p97Var32.r.e.size() > 0 && (message2 = ((t87) p97Var32.r.e.get(0)).k) != null && (messageMedia2 = message2.media) != null) {
                                    boolean z9 = x87Var7.q;
                                    messageMedia2.force_small_media = z9;
                                    messageMedia2.force_large_media = !z9;
                                }
                                if (p97Var32.r.f.size() > 0 && (message = ((t87) p97Var32.r.f.get(0)).k) != null && (messageMedia = message.media) != null) {
                                    boolean z10 = x87Var7.q;
                                    messageMedia.force_small_media = z10;
                                    messageMedia.force_large_media = !z10;
                                }
                                p97Var32.i();
                                p97Var32.V = true;
                                break;
                            }
                            break;
                        default:
                            x87 x87Var8 = p97Var32.d0.d;
                            boolean z11 = x87Var8.r;
                            x87Var8.r = !z11;
                            p97Var32.F.a(z11, true);
                            if (p97Var32.r.e.size() > 0 && (message4 = ((t87) p97Var32.r.e.get(0)).k) != null) {
                                message4.invert_media = x87Var8.r;
                            }
                            if (p97Var32.r.f.size() > 0 && (message3 = ((t87) p97Var32.r.f.get(0)).k) != null) {
                                message3.invert_media = x87Var8.r;
                            }
                            p97Var32.i();
                            p97Var32.V = true;
                            break;
                    }
                }
            });
            a8Var11.h(0.12f, i14);
            this.s.a(a8Var11, tye.o(-1, 48));
            u97 u97Var8 = u97Var;
            u97Var8.a(x87Var.k, false);
            u97 u97Var9 = u97Var2;
            p97 p97Var4 = this;
            u97Var8.setOnClickListener(new h97(this, z, context, u97Var9, u97Var8, (byte) 0));
            p97Var = p97Var4;
            if (u97Var9 != null) {
                u97Var9.setOnClickListener(new uz4(p97Var4, u97Var9, u97Var8, (byte) 8));
                p97Var = p97Var4;
            }
        }
        context2 = context;
        p97Var2 = p97Var;
        i2 = p97Var2.a;
        if (i2 == 1) {
        }
        m = p97Var2.e.m(context2);
        p97Var2.d = m;
        m.setElevation(ol.M(8.0f));
        m.setOutlineProvider(viewOutlineProvider);
        if (m.getParent() instanceof ViewGroup) {
        }
        p97Var2.addView(m, tye.d(-1, -1.0f, 51, 0.0f, a.getCurrentActionBarHeight() / ol.p, 0.0f, 0.0f));
        p97Var2.e.Q(p97Var2.f);
    }

    public final t87 a(t87 t87Var) {
        o87 o87Var;
        x87 x87Var = this.d0.d;
        v87 v87Var = x87Var.a;
        if (v87Var == null) {
            return null;
        }
        LongSparseArray longSparseArray = v87Var.d;
        if (longSparseArray == null || longSparseArray.size() <= 0 || (o87Var = (o87) x87Var.a.d.valueAt(0)) == null) {
            return (t87) x87Var.a.e.get(0);
        }
        if (o87Var.i) {
            if (t87Var != null) {
                return t87Var;
            }
            qv1 qv1Var = x87Var.d;
            if (qv1Var != null) {
                return qv1Var.a;
            }
        }
        return o87Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b() {
        int i;
        View childAt;
        t87 a = a(null);
        if (a != null) {
            while (true) {
                ru ruVar = this.f;
                if (i >= ruVar.getChildCount()) {
                    break;
                }
                childAt = ruVar.getChildAt(i);
                ko5 ko5Var = (ko5) childAt;
                i = (ko5Var.getMessageObject() == null || !(ko5Var.getMessageObject() == a || ko5Var.getMessageObject().e1() == a.e1())) ? i + 1 : 0;
            }
            return childAt;
        }
        return null;
    }

    public final o87 c(t87 t87Var) {
        if (t87Var.c1() == 0) {
            return null;
        }
        o87 o87Var = (o87) this.r.d.get(t87Var.c1());
        if (o87Var == null || (o87Var.d.size() > 1 && o87Var.d(t87Var) != null)) {
            return o87Var;
        }
        return null;
    }

    public final boolean d(ld2 ld2Var) {
        t87 a;
        if (ld2Var == null || ld2Var.getMessageObject() == null || (a = a(null)) == null) {
            return false;
        }
        return ld2Var.getMessageObject() == a || ld2Var.getMessageObject().e1() == a.e1();
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        w91 w91Var = this.b;
        c97 c97Var = this.c;
        if (z) {
            c97Var.setTranslationY(0.0f);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            c97Var.setTranslationY(i);
            w91Var.invalidateOutline();
            w91Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + w91Var.getMeasuredHeight()) - ol.M(2.0f));
        }
        float x = w91Var.getX();
        ksb ksbVar = this.d;
        ksbVar.setTranslationX(x);
        ksbVar.setTranslationY(w91Var.getY());
    }

    public final void f() {
        v97 v97Var = this.d0;
        new b41(v97Var, v97Var.G).I(R.raw.error, pf6.M0(2131746151, null), pf6.M0(2131746150, null)).j();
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
        i97 i97Var = this.x;
        i97 i97Var2 = this.w;
        if (!z2) {
            if (i97Var2 != null) {
                i97Var2.setAlpha(!z ? 1.0f : 0.0f);
                i97Var2.setVisibility(!z ? 0 : 4);
            }
            if (i97Var != null) {
                i97Var.setAlpha(z ? 1.0f : 0.0f);
                i97Var.setVisibility(z ? 0 : 4);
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
        if (i97Var2 != null) {
            i97Var2.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(i97Var2, (Property<i97, Float>) property, !z ? 1.0f : 0.0f));
        }
        if (i97Var != null) {
            i97Var.setVisibility(0);
            arrayList.add(ObjectAnimator.ofFloat(i97Var, (Property<i97, Float>) property, z ? 1.0f : 0.0f));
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
        this.Q.addListener(new ai4((byte) 14, this, z));
        this.Q.start();
    }

    public final void h(ld2 ld2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            x87 x87Var = this.d0.d;
            if (!x87Var.n && (uRLSpan = x87Var.w) != null && (webPage = x87Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                ld2Var.t3(uRLSpan);
                return;
            }
        }
        ld2Var.t3(null);
    }

    public final void i() {
        int i;
        v97 v97Var = this.d0;
        x87 x87Var = v97Var.d;
        l97 l97Var = this.h;
        if (l97Var.k()) {
            this.W = true;
            return;
        }
        for (int i2 = 0; i2 < this.r.f.size(); i2++) {
            t87 t87Var = (t87) this.r.f.get(i2);
            t87Var.M1 = true;
            t87Var.h2 = v97Var.a;
            boolean z = x87Var.k;
            TLRPC.Message message = t87Var.k;
            if (z) {
                i = message.flags & (-5);
                message.flags = i;
                t87Var.g2 = true;
            } else {
                i = message.flags | 4;
                message.flags = i;
                t87Var.g2 = false;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = x87Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = t87Var.k.media;
                        messageMedia2.webpage = x87Var.v;
                        boolean z2 = x87Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        t87Var.y = null;
                        t87Var.o0();
                        t87Var.p0 = null;
                        t87Var.q0 = null;
                        t87Var.n0 = null;
                        t87Var.o0 = null;
                        t87Var.r0(true);
                        t87Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (x87Var.l) {
                t87Var.z = null;
            } else {
                t87Var.k0();
            }
            if (t87Var.S3()) {
                w87 w87Var = (w87) t87Var.k.media;
                w87Var.results.total_voters = x87Var.l ? 0 : w87Var.a;
            }
        }
        for (int i3 = 0; i3 < this.r.h.size(); i3++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i3)).chosen = !x87Var.k;
        }
        for (int i4 = 0; i4 < this.r.d.size(); i4++) {
            l97Var.U((o87) this.r.d.valueAt(i4));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        v97 v97Var = this.d0;
        boolean z = v97Var.w;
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
            v87 v87Var = this.r;
            if (v87Var == null || i2 == 0 || i2 > v87Var.f.size()) {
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
        ValueAnimator valueAnimator = v97Var.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        v97Var.h = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e97
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f3 = 1.0f - floatValue;
                p97 p97Var = p97.this;
                int i5 = (int) ((p97Var.S * floatValue) + (i * f3));
                p97Var.U = i5;
                p97Var.e((p97Var.T * floatValue) + (f * f3), i5);
            }
        });
        v97Var.h.setDuration(250L);
        v97Var.h.setInterpolator(pc2.V);
        v97Var.h.addListener(new ae5((Object) this, (byte) 18));
        ol.e3(v97Var.E, 50L);
        this.U = i;
        e(f, i);
    }

    public final void k() {
        t87 t87Var;
        v97 v97Var = this.d0;
        x87 x87Var = v97Var.d;
        if (this.a == 0) {
            j97 j97Var = this.e;
            if (j97Var.v - j97Var.u <= zg7.s1(v97Var.x).l4.W1.f()) {
                gsb gsbVar = j97Var.W;
                t87 a = a(gsbVar != null ? ((ld2) gsbVar).getMessageObject() : null);
                if (x87Var.d != null && j97Var.w()) {
                    x87Var.e = j97Var.u;
                    x87Var.f = j97Var.v;
                    if (a != null) {
                        qv1 qv1Var = x87Var.d;
                        if (qv1Var.m || (t87Var = qv1Var.a) == null || t87Var.e1() != a.e1()) {
                            x87Var.d = qv1.b(x87Var.e, x87Var.f, a);
                            v97Var.b();
                        }
                    }
                }
                j97Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        v97 v97Var = this.d0;
        TLRPC.User user = v97Var.n;
        x87 x87Var = v97Var.d;
        TLRPC.Chat chat = v97Var.r;
        c97 c97Var = this.c;
        int i = this.a;
        if (i == 1) {
            v87 v87Var = x87Var.b;
            c97Var.b(pf6.G(v87Var == null ? 0 : v87Var.g.size(), "PreviewForwardMessagesCount", new Object[0]), z);
            c97Var.a(!x87Var.h ? x87Var.m ? user != null ? pf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? pf6.M0(2131750529, null) : pf6.M0(2131750530, null) : user != null ? pf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? pf6.M0(2131750532, null) : pf6.M0(2131750533, null) : !x87Var.k ? user != null ? pf6.a0("ForwardPreviewSendersNameVisible", null, 2131750531, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? pf6.M0(2131750529, null) : pf6.M0(2131750530, null) : user != null ? pf6.a0("ForwardPreviewSendersNameHidden", null, 2131750534, ix2.m(0, user.first_name, user.last_name)) : (!ne2.T(chat) || chat.megagroup) ? pf6.M0(2131750532, null) : pf6.M0(2131750533, null), z);
        } else {
            if (i != 0) {
                if (i == 2) {
                    c97Var.b(pf6.M0(2131748291, null), z);
                    c97Var.a(pf6.M0(2131748292, null), z);
                    return;
                }
                return;
            }
            if (x87Var.d == null || !x87Var.a.j) {
                c97Var.b(pf6.M0(2131748288, null), z);
                c97Var.a(x87Var.a.j ? pf6.M0(2131748289, null) : "", z);
            } else {
                c97Var.b(pf6.M0(2131746596, null), z);
                c97Var.a(pf6.M0(2131746595, null), z);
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
        v97 v97Var = this.d0;
        v97Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = v97Var.w;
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
                t87 t87Var = (t87) this.r.f.get(i4);
                t87Var.d2 = v97Var.w ? w91Var.getLayoutParams().width : View.MeasureSpec.getSize(i) - ol.M(16.0f);
                t87Var.S1 = false;
                t87Var.M1 = true;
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
