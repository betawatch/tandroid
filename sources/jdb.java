// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class jdb implements q8 {
    public float A;
    public float B;
    public vmd C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final iib G;
    public final o71 H;
    public final o71 I;
    public final o71 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public hh7 R;
    public boolean S;
    public final ag4 T;
    public x65 U;
    public x65 V;
    public final int a;
    public final View b;
    public final bqd c;
    public final ImageReceiver d;
    public final nn e;
    public int g;
    public RadialGradient h;
    public final t85 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public vmd r;
    public float s;
    public vmd t;
    public float u;
    public float v;
    public float x;
    public final g75 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public jdb(int i, bqd bqdVar, View view) {
        g75 g75Var = new g75();
        this.y = g75Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new iib(1, 25);
        this.K = new RectF();
        this.T = new ag4(0, new vja(this, (byte) 11), c93.h, 320L);
        this.a = i;
        this.b = view;
        this.c = bqdVar;
        this.j = new t85(view, 1.0f);
        this.H = new o71(view);
        this.I = new o71(view);
        this.J = new o71(view);
        this.d = new ImageReceiver(view);
        this.e = new nn(an.M(28.0f), view);
        g75Var.r = view;
        g75Var.d.o0(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(hh7 hh7Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        nn nnVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = hh7Var;
        if (hh7Var != null && (message = hh7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                nnVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.H();
                    nnVar.a();
                    this.y.d.H();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = hh7Var == null && hh7Var.k2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        nnVar.i(stargiftattributepattern.document, z);
                    } else {
                        nnVar.g(null, z);
                    }
                    TL_stars.starGiftAttributeModel stargiftattributemodel2 = this.m;
                    if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
                        if (this.p) {
                            imageReceiver.y0 = true;
                            imageReceiver.x0 = true;
                            imageReceiver.L(1);
                        } else {
                            imageReceiver.M(0);
                            imageReceiver.e();
                            imageReceiver.L(0);
                        }
                        xhb.m1(imageReceiver, this.m.document, q28.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    t85 t85Var = this.j;
                    if (z3) {
                        t85Var.f(fqd.u0(fqd.k7, this.c));
                        this.M = hrd.b;
                        t85Var.h(11, oo6.M0(2131749759, null), true);
                    } else {
                        t85Var.e(this.k, true, false);
                        t85Var.h(11, oo6.M0(2131749760, null), true);
                    }
                    if (this.p) {
                        this.O = an.M(200.0f);
                    } else {
                        this.O = w50.z(64.0f, (an.q.y - a.getCurrentActionBarHeight()) - an.m, (int) (an.S1() ? an.S0() * 0.6f : (an.q.x * 0.62f) - an.M(34.0f)));
                        if (!an.S1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= an.M(8.0f);
                    }
                    l(hh7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    ag4 ag4Var = this.T;
                    if (!z) {
                        ag4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(ag4Var.h ? ag4Var.g : ag4Var.f);
                    int i = this.O;
                    if (round != i) {
                        ag4Var.a(i);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        tL_messageActionStarGiftUnique = null;
        if (tL_messageActionStarGiftUnique != null) {
        }
        tL_messageActionStarGiftUnique = null;
        z2 = this.S;
        nnVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.H();
            nnVar.a();
            this.y.d.H();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = hh7Var == null && hh7Var.k2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    @Override // q8
    public final void b(Canvas canvas) {
        boolean z = this.L;
        t85 t85Var = this.j;
        if (z && t85Var != null) {
            int i = this.M;
            int i2 = hrd.b;
            if (i != i2) {
                this.M = i2;
                try {
                    t85Var.f(fqd.u0(fqd.k7, this.c));
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        }
        ag4 ag4Var = this.T;
        float f = ag4Var.f;
        float f2 = f / 2.0f;
        float f3 = this.P;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, f3);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        RadialGradient radialGradient = this.h;
        Paint paint = this.f;
        if (radialGradient != null) {
            Matrix matrix = this.i;
            matrix.reset();
            matrix.postTranslate(f2, f2);
            this.h.setLocalMatrix(matrix);
            paint.setShader(this.h);
        }
        this.o.rewind();
        this.o.addRoundRect(rectF, an.M(14.0f), an.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, an.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        nn nnVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            nnVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        a9b.a(canvas, 1, nnVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = an.M(10.0f);
        float M2 = an.M(110.0f);
        float M3 = an.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.h0(f2 - (an.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.g(canvas);
        int q1 = fqd.q1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            q1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = q1;
        this.r.p = ag4Var.f - an.M(12.0f);
        vmd vmdVar = this.r;
        vmdVar.c(f2 - (vmdVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ag4Var.f - an.M(12.0f);
        vmd vmdVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        vmdVar2.c(f2 - (vmdVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            g75 g75Var = this.y;
            int i5 = g75Var.t;
            int i6 = g75Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            g75Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            g75Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + an.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                idb idbVar = (idb) arrayList.get(i10);
                vmd vmdVar3 = idbVar.b;
                float f6 = f2 - (M4 / 2.0f);
                vmdVar3.c((f6 + this.u) - vmdVar3.c, idbVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                idbVar.c.c(f6 + this.u + an.M(r19), idbVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = rw2.B(this.C.c, an.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float x = jl4.x(this.C.c, an.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, x, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int q12 = fqd.q1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(q12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            t85Var.setBounds(((int) rectF.right) - an.M(46.67f), ((int) rectF.top) - an.M(1.33f), an.M(1.33f) + ((int) rectF.right), an.M(46.67f) + ((int) rectF.top));
            t85Var.y = i12;
            t85Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override // q8
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        g75 g75Var = this.y;
        g75Var.d.J();
        ao.release((View) null, g75Var.q);
        g75Var.q = null;
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(-an.M(4.0f), -an.M(4.0f), this.T.f + an.M(4.0f), this.P + an.M(4.0f));
    }

    @Override // q8
    public final void e(Canvas canvas) {
        if (this.p) {
            return;
        }
        canvas.save();
        float a = this.I.a(0.0125f);
        RectF rectF = this.n;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float a2 = this.H.a(0.075f);
        RectF rectF2 = this.D;
        canvas.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
        canvas.clipPath(this.E);
        iib iibVar = this.G;
        iibVar.g(rectF2);
        iibVar.d();
        iibVar.a(canvas, fqd.q1(0.7f, -1));
        this.C.c(rectF2.left + an.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof yn1) {
            ((yn1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override // q8
    public final float f(int i) {
        return this.p ? an.M(4.0f) : an.M(16.0f) + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    @Override // q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        int action;
        boolean z2;
        boolean contains = this.D.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        if (this.U != null && this.z && !contains) {
            if (this.K.contains(motionEvent.getX() - f, motionEvent.getY() - f2)) {
                z = true;
                boolean contains2 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
                action = motionEvent.getAction();
                o71 o71Var = this.J;
                o71 o71Var2 = this.H;
                o71 o71Var3 = this.I;
                if (action != 0) {
                    o71Var3.c((!contains2 || contains || z) ? false : true);
                    o71Var2.c(contains);
                    o71Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (o71Var2.i && !contains) {
                        o71Var2.c(false);
                    } else if (o71Var.i && !z) {
                        o71Var.c(false);
                    } else if (o71Var3.i && !contains2) {
                        o71Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && o71Var.i) {
                        o71Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = o71Var2.i) || o71Var3.i)) {
                        x65 x65Var = this.V;
                        if (x65Var != null) {
                            if (z2) {
                                x65Var.run();
                            }
                        } else if (this.L) {
                            e T = LaunchActivity.T();
                            if (T != null) {
                                rw2.v(null, 2131743329, w51.b0(T), R.raw.fire_on, 36);
                            }
                        } else {
                            hdb hdbVar = new hdb(this.b.getContext(), this.a, hh7.E0(this.R.k), this.c, null);
                            hdbVar.l2(this.R, null);
                            hdbVar.show();
                        }
                        o71Var2.c(false);
                        o71Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (o71Var2.i || o71Var3.i || o71Var.i)) {
                        o71Var2.c(false);
                        o71Var3.c(false);
                        o71Var.c(false);
                        return true;
                    }
                }
                return !o71Var2.i || o71Var3.i || o71Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        o71 o71Var4 = this.J;
        o71 o71Var22 = this.H;
        o71 o71Var32 = this.I;
        if (action != 0) {
        }
        if (o71Var22.i) {
        }
    }

    @Override // q8
    public final float getHeight() {
        return this.P;
    }

    @Override // q8
    public final float getWidth() {
        return this.T.f;
    }

    @Override // q8
    public final void h() {
        this.S = true;
        if (this.Q != null) {
            this.d.H();
            this.e.a();
            this.y.d.H();
        }
    }

    @Override // q8
    public final boolean i() {
        return false;
    }

    @Override // q8
    public final int j() {
        return an.M(this.p ? 4.0f : 8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), paint);
    }

    public final void l(hh7 hh7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        vmd vmdVar;
        float f;
        vmd vmdVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean a4 = hh7Var.a4();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == a4 ? aee.h(i2).e() : hh7.E0(hh7Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = cm3.n(peer);
        }
        String s = cm3.s(e);
        float M2 = an.M(10.0f) + 0.0f + an.M(110.0f) + an.M(9.33f);
        if (this.p) {
            vmdVar = new vmd(tL_starGiftUnique.title, 14.0f, an.o());
            this.r = vmdVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || nee.C(hh7.E0(hh7Var.k))) {
            vmdVar = new vmd(oo6.M0(2131749757, null), 14.0f, an.o());
            this.r = vmdVar;
        } else if (hh7.E0(hh7Var.k) != aee.h(i2).e()) {
            vmd vmdVar3 = new vmd(oo6.a0(null, null, 2131749758, s), 14.0f, an.o());
            this.r = vmdVar3;
            vmdVar = vmdVar3;
        } else if (tL_starGiftUnique.crafted) {
            vmdVar = new vmd(oo6.M0(2131750341, null), 14.0f, an.o());
            this.r = vmdVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            vmdVar = new vmd(oo6.M0(2131750328, null), 14.0f, an.o());
            this.r = vmdVar;
        } else {
            vmdVar = new vmd(oo6.M0(2131750306, null), 14.0f, an.o());
            this.r = vmdVar;
        }
        this.q = (vmdVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + an.M(3.0f);
        if (this.p) {
            f = 2.0f;
            vmdVar2 = new vmd(oo6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, an.o());
            this.t = vmdVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            vmdVar2 = new vmd(cz6.l(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = vmdVar2;
        }
        this.s = (vmdVar2.h() / f) + h;
        float h2 = this.t.h() + h + an.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        g75 g75Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = g75Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            hh7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable O5 = hh7.O5(o24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject f22 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? wp7.w1(i).f2(cm3.n(tL_messageActionStarGiftUnique.from_id)) : wp7.w1(i).f2(hh7Var.d1());
            this.z = true;
            g75Var.c(f22);
            g75Var.m = O5;
            g75Var.s = -1;
            g75Var.b(((int) f2) - an.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = g75Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((g75Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    l(hh7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + an.M(4.0f);
            this.x = M3;
            h2 = M3 + g75Var.u + an.M(3.0f);
        } else {
            this.z = false;
            g75Var.c(null);
            g75Var.m = null;
            g75Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += an.M(6.0f);
                }
                idb idbVar = new idb(h2, oo6.M0(2131750267, null), this.m.name);
                arrayList.add(idbVar);
                float f3 = f2 * 0.5f;
                vmd vmdVar4 = idbVar.b;
                vmdVar4.p = f3;
                this.u = Math.max(this.u, vmdVar4.c);
                vmd vmdVar5 = idbVar.c;
                vmdVar5.p = f3;
                this.v = Math.max(this.v, vmdVar5.c);
                h2 += idbVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += an.M(6.0f);
                }
                idb idbVar2 = new idb(h2, oo6.M0(2131750268, null), this.k.name);
                arrayList.add(idbVar2);
                float f4 = f2 * 0.5f;
                vmd vmdVar6 = idbVar2.b;
                vmdVar6.p = f4;
                this.u = Math.max(this.u, vmdVar6.c);
                vmd vmdVar7 = idbVar2.c;
                vmdVar7.p = f4;
                this.v = Math.max(this.v, vmdVar7.c);
                h2 = idbVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += an.M(6.0f);
                }
                idb idbVar3 = new idb(h2, oo6.M0(2131750260, null), this.l.name);
                arrayList.add(idbVar3);
                float f5 = f2 * 0.5f;
                vmd vmdVar8 = idbVar3.b;
                vmdVar8.p = f5;
                this.u = Math.max(this.u, vmdVar8.c);
                vmd vmdVar9 = idbVar3.c;
                vmdVar9.p = f5;
                this.v = Math.max(this.v, vmdVar9.c);
                h2 += idbVar3.a();
            }
        }
        float M4 = h2 + an.M(11.66f);
        if (this.p) {
            M = an.M(10.0f);
        } else {
            this.A = M4;
            this.C = new vmd(oo6.M0(2131749754, null), 14.0f, an.o());
            float M5 = an.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = an.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = an.M(10.0f) + 0.0f + an.M(110.0f) + an.M(9.33f);
        vmd vmdVar = new vmd(oo6.a0(null, null, 2131749758, cm3.s(j)), 14.0f, an.o());
        this.r = vmdVar;
        this.q = (vmdVar.h() / 2.0f) + M;
        float h = this.r.h() + M + an.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        vmd vmdVar2 = new vmd(cz6.l(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = vmdVar2;
        this.s = (vmdVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + an.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        g75 g75Var = this.y;
        TextPaint textPaint = g75Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131749596, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            hh7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = hh7.O5(o24.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject f2 = j != 0 ? wp7.w1(this.a).f2(j) : null;
        this.z = true;
        g75Var.c(f2);
        g75Var.m = spanned;
        g75Var.s = -1;
        g75Var.b(((int) f) - an.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = g75Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((g75Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + an.M(4.0f);
        this.x = M2;
        float M3 = M2 + g75Var.u + an.M(3.0f) + an.M(11.66f);
        this.A = M3;
        this.C = new vmd(str, 14.0f, an.o());
        float M4 = an.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + an.M(11.0f));
    }
}
