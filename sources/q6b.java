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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class q6b implements q8 {
    public float A;
    public float B;
    public dxb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final qbb G;
    public final b61 H;
    public final b61 I;
    public final b61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public fc7 R;
    public boolean S;
    public final ob4 T;
    public d25 U;
    public d25 V;
    public final int a;
    public final View b;
    public final k0c c;
    public final ImageReceiver d;
    public final om e;
    public int g;
    public RadialGradient h;
    public final x35 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public dxb r;
    public float s;
    public dxb t;
    public float u;
    public float v;
    public float x;
    public final l25 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public q6b(int i, k0c k0cVar, View view) {
        l25 l25Var = new l25();
        this.y = l25Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new qbb(1, 25);
        this.K = new RectF();
        this.T = new ob4(0, new eea(this, (byte) 10), a73.h, 320L);
        this.a = i;
        this.b = view;
        this.c = k0cVar;
        this.j = new x35(view, 1.0f);
        this.H = new b61(view);
        this.I = new b61(view);
        this.J = new b61(view);
        this.d = new ImageReceiver(view);
        this.e = new om(bm.M(28.0f), view);
        l25Var.r = view;
        l25Var.d.n0(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fc7 fc7Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        om omVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = fc7Var;
        if (fc7Var != null && (message = fc7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                omVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.H();
                    omVar.a();
                    this.y.d.H();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = fc7Var == null && fc7Var.k2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) a9b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        omVar.i(stargiftattributepattern.document, z);
                    } else {
                        omVar.g(null, z);
                    }
                    TL_stars.starGiftAttributeModel stargiftattributemodel2 = this.m;
                    if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
                        if (this.p) {
                            imageReceiver.v0 = true;
                            imageReceiver.u0 = true;
                            imageReceiver.L(1);
                        } else {
                            imageReceiver.M(0);
                            imageReceiver.e();
                            imageReceiver.L(0);
                        }
                        fbb.f1(imageReceiver, this.m.document, xw7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    x35 x35Var = this.j;
                    if (z3) {
                        x35Var.f(p0c.u0(p0c.k7, this.c));
                        this.M = r1c.b;
                        x35Var.h(11, wi6.M0(2131749793, null), true);
                    } else {
                        x35Var.e(this.k, true, false);
                        x35Var.h(11, wi6.M0(2131749794, null), true);
                    }
                    if (this.p) {
                        this.O = bm.M(200.0f);
                    } else {
                        this.O = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) (bm.S1() ? bm.S0() * 0.6f : (bm.q.x * 0.62f) - bm.M(34.0f)));
                        if (!bm.S1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= bm.M(8.0f);
                    }
                    l(fc7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    ob4 ob4Var = this.T;
                    if (!z) {
                        ob4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(ob4Var.h ? ob4Var.g : ob4Var.f);
                    int i = this.O;
                    if (round != i) {
                        ob4Var.a(i);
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
        omVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.H();
            omVar.a();
            this.y.d.H();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = fc7Var == null && fc7Var.k2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    @Override // q8
    public final void b(Canvas canvas) {
        boolean z = this.L;
        x35 x35Var = this.j;
        if (z && x35Var != null) {
            int i = this.M;
            int i2 = r1c.b;
            if (i != i2) {
                this.M = i2;
                try {
                    x35Var.f(p0c.u0(p0c.k7, this.c));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
        ob4 ob4Var = this.T;
        float f = ob4Var.f;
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
        this.o.addRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, bm.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        om omVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            omVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        l2b.a(canvas, 1, omVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = bm.M(10.0f);
        float M2 = bm.M(110.0f);
        float M3 = bm.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(f2 - (bm.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.g(canvas);
        int p1 = p0c.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ob4Var.f - bm.M(12.0f);
        dxb dxbVar = this.r;
        dxbVar.c(f2 - (dxbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ob4Var.f - bm.M(12.0f);
        dxb dxbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        dxbVar2.c(f2 - (dxbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            l25 l25Var = this.y;
            int i5 = l25Var.t;
            int i6 = l25Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            l25Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            l25Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + bm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                p6b p6bVar = (p6b) arrayList.get(i10);
                dxb dxbVar3 = p6bVar.b;
                float f6 = f2 - (M4 / 2.0f);
                dxbVar3.c((f6 + this.u) - dxbVar3.c, p6bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                p6bVar.c.c(f6 + this.u + bm.M(r19), p6bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = xu2.A(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float w = ho4.w(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, w, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = p0c.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            x35Var.setBounds(((int) rectF.right) - bm.M(46.67f), ((int) rectF.top) - bm.M(1.33f), bm.M(1.33f) + ((int) rectF.right), bm.M(46.67f) + ((int) rectF.top));
            x35Var.y = i12;
            x35Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override // q8
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        l25 l25Var = this.y;
        l25Var.d.J();
        bn.release((View) null, l25Var.q);
        l25Var.q = null;
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(-bm.M(4.0f), -bm.M(4.0f), this.T.f + bm.M(4.0f), this.P + bm.M(4.0f));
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
        qbb qbbVar = this.G;
        qbbVar.g(rectF2);
        qbbVar.d();
        qbbVar.a(canvas, p0c.p1(0.7f, -1));
        this.C.c(rectF2.left + bm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof im1) {
            ((im1) view).X();
        } else {
            view.invalidate();
        }
    }

    @Override // q8
    public final float f(int i) {
        return this.p ? bm.M(4.0f) : bm.M(16.0f) + i;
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
                b61 b61Var = this.J;
                b61 b61Var2 = this.H;
                b61 b61Var3 = this.I;
                if (action != 0) {
                    b61Var3.c((!contains2 || contains || z) ? false : true);
                    b61Var2.c(contains);
                    b61Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (b61Var2.i && !contains) {
                        b61Var2.c(false);
                    } else if (b61Var.i && !z) {
                        b61Var.c(false);
                    } else if (b61Var3.i && !contains2) {
                        b61Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && b61Var.i) {
                        b61Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = b61Var2.i) || b61Var3.i)) {
                        d25 d25Var = this.V;
                        if (d25Var != null) {
                            if (z2) {
                                d25Var.run();
                            }
                        } else if (this.L) {
                            e T = LaunchActivity.T();
                            if (T != null) {
                                xu2.u(null, 2131743357, j41.b0(T), R.raw.fire_on, 36);
                            }
                        } else {
                            o6b o6bVar = new o6b(this.b.getContext(), this.a, fc7.E0(this.R.k), this.c, null);
                            o6bVar.l2(this.R, null);
                            o6bVar.show();
                        }
                        b61Var2.c(false);
                        b61Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (b61Var2.i || b61Var3.i || b61Var.i)) {
                        b61Var2.c(false);
                        b61Var3.c(false);
                        b61Var.c(false);
                        return true;
                    }
                }
                return !b61Var2.i || b61Var3.i || b61Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        b61 b61Var4 = this.J;
        b61 b61Var22 = this.H;
        b61 b61Var32 = this.I;
        if (action != 0) {
        }
        if (b61Var22.i) {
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
        return bm.M(this.p ? 4.0f : 8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
    }

    public final void l(fc7 fc7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        dxb dxbVar;
        float f;
        dxb dxbVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean Y3 = fc7Var.Y3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == Y3 ? znc.h(i2).e() : fc7.E0(fc7Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = qi3.n(peer);
        }
        String s = qi3.s(e);
        float M2 = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        if (this.p) {
            dxbVar = new dxb(tL_starGiftUnique.title, 14.0f, bm.o());
            this.r = dxbVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || moc.C(fc7.E0(fc7Var.k))) {
            dxbVar = new dxb(wi6.M0(2131749791, null), 14.0f, bm.o());
            this.r = dxbVar;
        } else if (fc7.E0(fc7Var.k) != znc.h(i2).e()) {
            dxb dxbVar3 = new dxb(wi6.a0(null, null, 2131749792, s), 14.0f, bm.o());
            this.r = dxbVar3;
            dxbVar = dxbVar3;
        } else if (tL_starGiftUnique.crafted) {
            dxbVar = new dxb(wi6.M0(2131750375, null), 14.0f, bm.o());
            this.r = dxbVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            dxbVar = new dxb(wi6.M0(2131750362, null), 14.0f, bm.o());
            this.r = dxbVar;
        } else {
            dxbVar = new dxb(wi6.M0(2131750340, null), 14.0f, bm.o());
            this.r = dxbVar;
        }
        this.q = (dxbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + bm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            dxbVar2 = new dxb(wi6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, bm.o());
            this.t = dxbVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            dxbVar2 = new dxb(j47.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = dxbVar2;
        }
        this.s = (dxbVar2.h() / f) + h;
        float h2 = this.t.h() + h + bm.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        l25 l25Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = l25Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            fc7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable M5 = fc7.M5(sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject d2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? pk7.u1(i).d2(qi3.n(tL_messageActionStarGiftUnique.from_id)) : pk7.u1(i).d2(fc7Var.d1());
            this.z = true;
            l25Var.c(d2);
            l25Var.m = M5;
            l25Var.s = -1;
            l25Var.b(((int) f2) - bm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = l25Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((l25Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    l(fc7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + bm.M(4.0f);
            this.x = M3;
            h2 = M3 + l25Var.u + bm.M(3.0f);
        } else {
            this.z = false;
            l25Var.c(null);
            l25Var.m = null;
            l25Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                p6b p6bVar = new p6b(h2, wi6.M0(2131750301, null), this.m.name);
                arrayList.add(p6bVar);
                float f3 = f2 * 0.5f;
                dxb dxbVar4 = p6bVar.b;
                dxbVar4.p = f3;
                this.u = Math.max(this.u, dxbVar4.c);
                dxb dxbVar5 = p6bVar.c;
                dxbVar5.p = f3;
                this.v = Math.max(this.v, dxbVar5.c);
                h2 += p6bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                p6b p6bVar2 = new p6b(h2, wi6.M0(2131750302, null), this.k.name);
                arrayList.add(p6bVar2);
                float f4 = f2 * 0.5f;
                dxb dxbVar6 = p6bVar2.b;
                dxbVar6.p = f4;
                this.u = Math.max(this.u, dxbVar6.c);
                dxb dxbVar7 = p6bVar2.c;
                dxbVar7.p = f4;
                this.v = Math.max(this.v, dxbVar7.c);
                h2 = p6bVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                p6b p6bVar3 = new p6b(h2, wi6.M0(2131750294, null), this.l.name);
                arrayList.add(p6bVar3);
                float f5 = f2 * 0.5f;
                dxb dxbVar8 = p6bVar3.b;
                dxbVar8.p = f5;
                this.u = Math.max(this.u, dxbVar8.c);
                dxb dxbVar9 = p6bVar3.c;
                dxbVar9.p = f5;
                this.v = Math.max(this.v, dxbVar9.c);
                h2 += p6bVar3.a();
            }
        }
        float M4 = h2 + bm.M(11.66f);
        if (this.p) {
            M = bm.M(10.0f);
        } else {
            this.A = M4;
            this.C = new dxb(wi6.M0(2131749788, null), 14.0f, bm.o());
            float M6 = bm.M(30.0f);
            this.B = M6;
            M4 += M6;
            M = bm.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        dxb dxbVar = new dxb(wi6.a0(null, null, 2131749792, qi3.s(j)), 14.0f, bm.o());
        this.r = dxbVar;
        this.q = (dxbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + bm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        dxb dxbVar2 = new dxb(j47.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = dxbVar2;
        this.s = (dxbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + bm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        l25 l25Var = this.y;
        TextPaint textPaint = l25Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131749626, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            fc7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = fc7.M5(sy3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject d2 = j != 0 ? pk7.u1(this.a).d2(j) : null;
        this.z = true;
        l25Var.c(d2);
        l25Var.m = spanned;
        l25Var.s = -1;
        l25Var.b(((int) f) - bm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = l25Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((l25Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + bm.M(4.0f);
        this.x = M2;
        float M3 = M2 + l25Var.u + bm.M(3.0f) + bm.M(11.66f);
        this.A = M3;
        this.C = new dxb(str, 14.0f, bm.o());
        float M4 = bm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + bm.M(11.0f));
    }
}
