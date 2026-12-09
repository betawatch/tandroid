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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j3b {
    public float A;
    public float B;
    public dtb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final j8b G;
    public final e61 H;
    public final e61 I;
    public final e61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public pa7 R;
    public boolean S;
    public final bb4 T;
    public c15 U;
    public c15 V;
    public final int a;
    public final View b;
    public final iwb c;
    public final ImageReceiver d;
    public final om e;
    public int g;
    public RadialGradient h;
    public final x25 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public dtb r;
    public float s;
    public dtb t;
    public float u;
    public float v;
    public float x;
    public final k15 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public j3b(int i, iwb iwbVar, View view) {
        k15 k15Var = new k15();
        this.y = k15Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new j8b(1, 25);
        this.K = new RectF();
        this.T = new bb4(0, new hoa(this, (byte) 6), t63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = iwbVar;
        this.j = new x25(view, 1.0f);
        this.H = new e61(view);
        this.I = new e61(view);
        this.J = new e61(view);
        this.d = new ImageReceiver(view);
        this.e = new om(bm.M(28.0f), view);
        k15Var.r = view;
        k15Var.d.p0(view);
    }

    public final void a() {
        this.S = true;
        if (this.Q != null) {
            this.d.I();
            this.e.a();
            this.y.d.I();
        }
    }

    public final void b(Canvas canvas) {
        boolean z = this.L;
        x25 x25Var = this.j;
        if (z && x25Var != null) {
            int i = this.M;
            int i2 = lxb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    x25Var.f(nwb.w0(nwb.q7, this.c));
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
        bb4 bb4Var = this.T;
        float f = bb4Var.f;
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
        hza.a(canvas, 1, omVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = bm.M(10.0f);
        float M2 = bm.M(110.0f);
        float M3 = bm.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (bm.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.h(canvas, null);
        int r1 = nwb.r1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            r1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = r1;
        this.r.p = bb4Var.f - bm.M(12.0f);
        dtb dtbVar = this.r;
        dtbVar.c(f2 - (dtbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = bb4Var.f - bm.M(12.0f);
        dtb dtbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        dtbVar2.c(f2 - (dtbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            k15 k15Var = this.y;
            int i5 = k15Var.t;
            int i6 = k15Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            k15Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            k15Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + bm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                i3b i3bVar = (i3b) arrayList.get(i10);
                dtb dtbVar3 = i3bVar.b;
                float f6 = f2 - (M4 / 2.0f);
                dtbVar3.c((f6 + this.u) - dtbVar3.c, i3bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                i3bVar.c.c(f6 + this.u + bm.M(r19), i3bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = lu2.A(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = bh4.e(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int r12 = nwb.r1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(r12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            x25Var.setBounds(((int) rectF.right) - bm.M(46.67f), ((int) rectF.top) - bm.M(1.33f), bm.M(1.33f) + ((int) rectF.right), bm.M(46.67f) + ((int) rectF.top));
            x25Var.y = i12;
            x25Var.draw(canvas2);
        }
        canvas2.restore();
    }

    public final void c(Canvas canvas) {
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
        j8b j8bVar = this.G;
        j8bVar.g(rectF2);
        j8bVar.d();
        j8bVar.a(canvas, nwb.r1(0.7f, -1));
        this.C.c(rectF2.left + bm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof pm1) {
            ((pm1) view).T();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        int action;
        boolean z2;
        boolean contains = this.D.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        if (this.U != null && this.z && !contains) {
            if (this.K.contains(motionEvent.getX() - f, motionEvent.getY() - f2)) {
                z = true;
                boolean contains2 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
                action = motionEvent.getAction();
                e61 e61Var = this.J;
                e61 e61Var2 = this.H;
                e61 e61Var3 = this.I;
                if (action != 0) {
                    e61Var3.c((!contains2 || contains || z) ? false : true);
                    e61Var2.c(contains);
                    e61Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (e61Var2.i && !contains) {
                        e61Var2.c(false);
                    } else if (e61Var.i && !z) {
                        e61Var.c(false);
                    } else if (e61Var3.i && !contains2) {
                        e61Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && e61Var.i) {
                        e61Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = e61Var2.i) || e61Var3.i)) {
                        c15 c15Var = this.V;
                        if (c15Var != null) {
                            if (z2) {
                                c15Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                lu2.u(null, 2131743468, m41.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            h3b h3bVar = new h3b(this.b.getContext(), this.a, pa7.B0(this.R.k), this.c, null);
                            h3bVar.g2(this.R, null);
                            h3bVar.show();
                        }
                        e61Var2.c(false);
                        e61Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (e61Var2.i || e61Var3.i || e61Var.i)) {
                        e61Var2.c(false);
                        e61Var3.c(false);
                        e61Var.c(false);
                        return true;
                    }
                }
                return !e61Var2.i || e61Var3.i || e61Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        e61 e61Var4 = this.J;
        e61 e61Var22 = this.H;
        e61 e61Var32 = this.I;
        if (action != 0) {
        }
        if (e61Var22.i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(pa7 pa7Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        om omVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = pa7Var;
        if (pa7Var != null && (message = pa7Var.k) != null) {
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
                    imageReceiver.I();
                    omVar.a();
                    this.y.d.I();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = pa7Var == null && pa7Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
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
                            imageReceiver.M(1);
                        } else {
                            imageReceiver.N(0);
                            imageReceiver.e();
                            imageReceiver.M(0);
                        }
                        y7b.e1(imageReceiver, this.m.document, dv7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    x25 x25Var = this.j;
                    if (z3) {
                        x25Var.f(nwb.w0(nwb.q7, this.c));
                        this.M = lxb.b;
                        x25Var.h(11, kh6.M0(2131749833, null), true);
                    } else {
                        x25Var.e(this.k, true, false);
                        x25Var.h(11, kh6.M0(2131749834, null), true);
                    }
                    if (this.p) {
                        this.O = bm.M(200.0f);
                    } else {
                        this.O = k10.y(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) (bm.R1() ? bm.R0() * 0.6f : (bm.q.x * 0.62f) - bm.M(34.0f)));
                        if (!bm.R1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= bm.M(8.0f);
                    }
                    g(pa7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    bb4 bb4Var = this.T;
                    if (!z) {
                        bb4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(bb4Var.h ? bb4Var.g : bb4Var.f);
                    int i = this.O;
                    if (round != i) {
                        bb4Var.a(i);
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
            imageReceiver.I();
            omVar.a();
            this.y.d.I();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = pa7Var == null && pa7Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    public final void g(pa7 pa7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        dtb dtbVar;
        float f;
        dtb dtbVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean P3 = pa7Var.P3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == P3 ? njc.h(i2).e() : pa7.B0(pa7Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = gi3.n(peer);
        }
        String s = gi3.s(e);
        float M2 = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        if (this.p) {
            dtbVar = new dtb(tL_starGiftUnique.title, 14.0f, bm.o());
            this.r = dtbVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || bkc.C(pa7.B0(pa7Var.k))) {
            dtbVar = new dtb(kh6.M0(2131749831, null), 14.0f, bm.o());
            this.r = dtbVar;
        } else if (pa7.B0(pa7Var.k) != njc.h(i2).e()) {
            dtb dtbVar3 = new dtb(kh6.a0(null, null, 2131749832, s), 14.0f, bm.o());
            this.r = dtbVar3;
            dtbVar = dtbVar3;
        } else if (tL_starGiftUnique.crafted) {
            dtbVar = new dtb(kh6.M0(2131750415, null), 14.0f, bm.o());
            this.r = dtbVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            dtbVar = new dtb(kh6.M0(2131750402, null), 14.0f, bm.o());
            this.r = dtbVar;
        } else {
            dtbVar = new dtb(kh6.M0(2131750380, null), 14.0f, bm.o());
            this.r = dtbVar;
        }
        this.q = (dtbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + bm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            dtbVar2 = new dtb(kh6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, bm.o());
            this.t = dtbVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            dtbVar2 = new dtb(j07.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = dtbVar2;
        }
        this.s = (dtbVar2.h() / f) + h;
        float h2 = this.t.h() + h + bm.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        k15 k15Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = k15Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            pa7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable C5 = pa7.C5(dy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject b2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? xi7.s1(i).b2(gi3.n(tL_messageActionStarGiftUnique.from_id)) : xi7.s1(i).b2(pa7Var.a1());
            this.z = true;
            k15Var.c(b2);
            k15Var.m = C5;
            k15Var.s = -1;
            k15Var.b(((int) f2) - bm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = k15Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((k15Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    g(pa7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + bm.M(4.0f);
            this.x = M3;
            h2 = M3 + k15Var.u + bm.M(3.0f);
        } else {
            this.z = false;
            k15Var.c(null);
            k15Var.m = null;
            k15Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                i3b i3bVar = new i3b(h2, kh6.M0(2131750341, null), this.m.name);
                arrayList.add(i3bVar);
                float f3 = f2 * 0.5f;
                dtb dtbVar4 = i3bVar.b;
                dtbVar4.p = f3;
                this.u = Math.max(this.u, dtbVar4.c);
                dtb dtbVar5 = i3bVar.c;
                dtbVar5.p = f3;
                this.v = Math.max(this.v, dtbVar5.c);
                h2 += i3bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                i3b i3bVar2 = new i3b(h2, kh6.M0(2131750342, null), this.k.name);
                arrayList.add(i3bVar2);
                float f4 = f2 * 0.5f;
                dtb dtbVar6 = i3bVar2.b;
                dtbVar6.p = f4;
                this.u = Math.max(this.u, dtbVar6.c);
                dtb dtbVar7 = i3bVar2.c;
                dtbVar7.p = f4;
                this.v = Math.max(this.v, dtbVar7.c);
                h2 = i3bVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += bm.M(6.0f);
                }
                i3b i3bVar3 = new i3b(h2, kh6.M0(2131750334, null), this.l.name);
                arrayList.add(i3bVar3);
                float f5 = f2 * 0.5f;
                dtb dtbVar8 = i3bVar3.b;
                dtbVar8.p = f5;
                this.u = Math.max(this.u, dtbVar8.c);
                dtb dtbVar9 = i3bVar3.c;
                dtbVar9.p = f5;
                this.v = Math.max(this.v, dtbVar9.c);
                h2 += i3bVar3.a();
            }
        }
        float M4 = h2 + bm.M(11.66f);
        if (this.p) {
            M = bm.M(10.0f);
        } else {
            this.A = M4;
            this.C = new dtb(kh6.M0(2131749828, null), 14.0f, bm.o());
            float M5 = bm.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = bm.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        dtb dtbVar = new dtb(kh6.a0(null, null, 2131749832, gi3.s(j)), 14.0f, bm.o());
        this.r = dtbVar;
        this.q = (dtbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + bm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        dtb dtbVar2 = new dtb(j07.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = dtbVar2;
        this.s = (dtbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + bm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        k15 k15Var = this.y;
        TextPaint textPaint = k15Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131749677, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            pa7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = pa7.C5(dy3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject b2 = j != 0 ? xi7.s1(this.a).b2(j) : null;
        this.z = true;
        k15Var.c(b2);
        k15Var.m = spanned;
        k15Var.s = -1;
        k15Var.b(((int) f) - bm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = k15Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((k15Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + bm.M(4.0f);
        this.x = M2;
        float M3 = M2 + k15Var.u + bm.M(3.0f) + bm.M(11.66f);
        this.A = M3;
        this.C = new dtb(str, 14.0f, bm.o());
        float M4 = bm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + bm.M(11.0f));
    }
}
