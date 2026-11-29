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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uxa {
    public float A;
    public float B;
    public qnb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final s2b G;
    public final v51 H;
    public final v51 I;
    public final v51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public s67 R;
    public boolean S;
    public final w94 T;
    public sx4 U;
    public sx4 V;
    public final int a;
    public final View b;
    public final wqb c;
    public final ImageReceiver d;
    public final um e;
    public int g;
    public RadialGradient h;
    public final oz4 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public qnb r;
    public float s;
    public qnb t;
    public float u;
    public float v;
    public float x;
    public final by4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public uxa(int i, wqb wqbVar, View view) {
        by4 by4Var = new by4();
        this.y = by4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new s2b(1, 25);
        this.K = new RectF();
        this.T = new w94(0, new eha(this, (byte) 8), r53.h, 320L);
        this.a = i;
        this.b = view;
        this.c = wqbVar;
        this.j = new oz4(view, 1.0f);
        this.H = new v51(view);
        this.I = new v51(view);
        this.J = new v51(view);
        this.d = new ImageReceiver(view);
        this.e = new um(hm.L(28.0f), view);
        by4Var.r = view;
        by4Var.d.p0(view);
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
        oz4 oz4Var = this.j;
        if (z && oz4Var != null) {
            int i = this.M;
            int i2 = asb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    oz4Var.f(brb.v0(brb.q7, this.c));
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
        w94 w94Var = this.T;
        float f = w94Var.f;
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
        this.o.addRoundRect(rectF, hm.L(14.0f), hm.L(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, hm.L(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        um umVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            umVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        sta.a(canvas, 1, umVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float L = hm.L(10.0f);
        float L2 = hm.L(110.0f);
        float L3 = hm.L(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (hm.L(110.0f) / 2.0f), L, L2, L3);
        imageReceiver.h(canvas, null);
        int p1 = brb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = w94Var.f - hm.L(12.0f);
        qnb qnbVar = this.r;
        qnbVar.c(f2 - (qnbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = w94Var.f - hm.L(12.0f);
        qnb qnbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        qnbVar2.c(f2 - (qnbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            by4 by4Var = this.y;
            int i5 = by4Var.t;
            int i6 = by4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            by4Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            by4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float L4 = this.u + hm.L(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                txa txaVar = (txa) arrayList.get(i10);
                qnb qnbVar3 = txaVar.b;
                float f6 = f2 - (L4 / 2.0f);
                qnbVar3.c((f6 + this.u) - qnbVar3.c, txaVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                txaVar.c.c(f6 + this.u + hm.L(r19), txaVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float L5 = f2 - ((this.C.c + hm.L(30.0f)) / 2.0f);
            float f7 = this.A;
            float e2 = te4.e(this.C.c, hm.L(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(L5, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = brb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            oz4Var.setBounds(((int) rectF.right) - hm.L(46.67f), ((int) rectF.top) - hm.L(1.33f), hm.L(1.33f) + ((int) rectF.right), hm.L(46.67f) + ((int) rectF.top));
            oz4Var.y = i12;
            oz4Var.draw(canvas2);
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
        s2b s2bVar = this.G;
        s2bVar.g(rectF2);
        s2bVar.d();
        s2bVar.a(canvas, brb.p1(0.7f, -1));
        this.C.c(rectF2.left + hm.L(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof dm1) {
            ((dm1) view).V();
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
                v51 v51Var = this.J;
                v51 v51Var2 = this.H;
                v51 v51Var3 = this.I;
                if (action != 0) {
                    v51Var3.c((!contains2 || contains || z) ? false : true);
                    v51Var2.c(contains);
                    v51Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (v51Var2.i && !contains) {
                        v51Var2.c(false);
                    } else if (v51Var.i && !z) {
                        v51Var.c(false);
                    } else if (v51Var3.i && !contains2) {
                        v51Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && v51Var.i) {
                        v51Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = v51Var2.i) || v51Var3.i)) {
                        sx4 sx4Var = this.V;
                        if (sx4Var != null) {
                            if (z2) {
                                sx4Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                ht2.v(null, 2131743503, d41.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            sxa sxaVar = new sxa(this.b.getContext(), this.a, s67.B0(this.R.k), this.c, null);
                            sxaVar.m2(this.R, null);
                            sxaVar.show();
                        }
                        v51Var2.c(false);
                        v51Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (v51Var2.i || v51Var3.i || v51Var.i)) {
                        v51Var2.c(false);
                        v51Var3.c(false);
                        v51Var.c(false);
                        return true;
                    }
                }
                return !v51Var2.i || v51Var3.i || v51Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        v51 v51Var4 = this.J;
        v51 v51Var22 = this.H;
        v51 v51Var32 = this.I;
        if (action != 0) {
        }
        if (v51Var22.i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(s67 s67Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        um umVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = s67Var;
        if (s67Var != null && (message = s67Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                umVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.I();
                    umVar.a();
                    this.y.d.I();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = s67Var == null && s67Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) e0b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        umVar.i(stargiftattributepattern.document, z);
                    } else {
                        umVar.g(null, z);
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
                        h2b.e1(imageReceiver, this.m.document, op7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    oz4 oz4Var = this.j;
                    if (z3) {
                        oz4Var.f(brb.v0(brb.q7, this.c));
                        this.M = asb.b;
                        oz4Var.h(11, nd6.M0(2131749807, null), true);
                    } else {
                        oz4Var.e(this.k, true, false);
                        oz4Var.h(11, nd6.M0(2131749808, null), true);
                    }
                    if (this.p) {
                        this.O = hm.L(200.0f);
                    } else {
                        this.O = b10.y(64.0f, (hm.q.y - a.getCurrentActionBarHeight()) - hm.m, (int) (hm.O1() ? hm.P0() * 0.6f : (hm.q.x * 0.62f) - hm.L(34.0f)));
                        if (!hm.O1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= hm.L(8.0f);
                    }
                    g(s67Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    w94 w94Var = this.T;
                    if (!z) {
                        w94Var.c(this.O);
                        return;
                    }
                    int round = Math.round(w94Var.h ? w94Var.g : w94Var.f);
                    int i = this.O;
                    if (round != i) {
                        w94Var.a(i);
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
        umVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.I();
            umVar.a();
            this.y.d.I();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = s67Var == null && s67Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    public final void g(s67 s67Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        qnb qnbVar;
        float f;
        qnb qnbVar2;
        int i;
        int L;
        float f2 = this.O;
        boolean O3 = s67Var.O3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == O3 ? aec.h(i2).e() : s67.B0(s67Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = fh3.n(peer);
        }
        String s = fh3.s(e);
        float L2 = hm.L(10.0f) + 0.0f + hm.L(110.0f) + hm.L(9.33f);
        if (this.p) {
            qnbVar = new qnb(tL_starGiftUnique.title, 14.0f, hm.o());
            this.r = qnbVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || nec.C(s67.B0(s67Var.k))) {
            qnbVar = new qnb(nd6.M0(2131749805, null), 14.0f, hm.o());
            this.r = qnbVar;
        } else if (s67.B0(s67Var.k) != aec.h(i2).e()) {
            qnb qnbVar3 = new qnb(nd6.a0(null, null, 2131749806, s), 14.0f, hm.o());
            this.r = qnbVar3;
            qnbVar = qnbVar3;
        } else if (tL_starGiftUnique.crafted) {
            qnbVar = new qnb(nd6.M0(2131750390, null), 14.0f, hm.o());
            this.r = qnbVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            qnbVar = new qnb(nd6.M0(2131750377, null), 14.0f, hm.o());
            this.r = qnbVar;
        } else {
            qnbVar = new qnb(nd6.M0(2131750355, null), 14.0f, hm.o());
            this.r = qnbVar;
        }
        this.q = (qnbVar.h() / 2.0f) + L2;
        float h = this.r.h() + L2 + hm.L(3.0f);
        if (this.p) {
            f = 2.0f;
            qnbVar2 = new qnb(nd6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, hm.o());
            this.t = qnbVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            qnbVar2 = new qnb(ow6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = qnbVar2;
        }
        this.s = (qnbVar2.h() / f) + h;
        float h2 = this.t.h() + h + hm.L(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        by4 by4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = by4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            s67.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable A5 = s67.A5(uw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject c2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? ye7.t1(i).c2(fh3.n(tL_messageActionStarGiftUnique.from_id)) : ye7.t1(i).c2(s67Var.Z0());
            this.z = true;
            by4Var.c(c2);
            by4Var.m = A5;
            by4Var.s = -1;
            by4Var.b(((int) f2) - hm.L(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = by4Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((by4Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    g(s67Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float L3 = h2 + hm.L(4.0f);
            this.x = L3;
            h2 = L3 + by4Var.u + hm.L(3.0f);
        } else {
            this.z = false;
            by4Var.c(null);
            by4Var.m = null;
            by4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += hm.L(6.0f);
                }
                txa txaVar = new txa(h2, nd6.M0(2131750316, null), this.m.name);
                arrayList.add(txaVar);
                float f3 = f2 * 0.5f;
                qnb qnbVar4 = txaVar.b;
                qnbVar4.p = f3;
                this.u = Math.max(this.u, qnbVar4.c);
                qnb qnbVar5 = txaVar.c;
                qnbVar5.p = f3;
                this.v = Math.max(this.v, qnbVar5.c);
                h2 += txaVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += hm.L(6.0f);
                }
                txa txaVar2 = new txa(h2, nd6.M0(2131750317, null), this.k.name);
                arrayList.add(txaVar2);
                float f4 = f2 * 0.5f;
                qnb qnbVar6 = txaVar2.b;
                qnbVar6.p = f4;
                this.u = Math.max(this.u, qnbVar6.c);
                qnb qnbVar7 = txaVar2.c;
                qnbVar7.p = f4;
                this.v = Math.max(this.v, qnbVar7.c);
                h2 = txaVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += hm.L(6.0f);
                }
                txa txaVar3 = new txa(h2, nd6.M0(2131750309, null), this.l.name);
                arrayList.add(txaVar3);
                float f5 = f2 * 0.5f;
                qnb qnbVar8 = txaVar3.b;
                qnbVar8.p = f5;
                this.u = Math.max(this.u, qnbVar8.c);
                qnb qnbVar9 = txaVar3.c;
                qnbVar9.p = f5;
                this.v = Math.max(this.v, qnbVar9.c);
                h2 += txaVar3.a();
            }
        }
        float L4 = h2 + hm.L(11.66f);
        if (this.p) {
            L = hm.L(10.0f);
        } else {
            this.A = L4;
            this.C = new qnb(nd6.M0(2131749802, null), 14.0f, hm.o());
            float L5 = hm.L(30.0f);
            this.B = L5;
            L4 += L5;
            L = hm.L(11.0f);
        }
        this.P = (int) (L4 + L);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float L = hm.L(10.0f) + 0.0f + hm.L(110.0f) + hm.L(9.33f);
        qnb qnbVar = new qnb(nd6.a0(null, null, 2131749806, fh3.s(j)), 14.0f, hm.o());
        this.r = qnbVar;
        this.q = (qnbVar.h() / 2.0f) + L;
        float h = this.r.h() + L + hm.L(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        qnb qnbVar2 = new qnb(ow6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = qnbVar2;
        this.s = (qnbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + hm.L(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        by4 by4Var = this.y;
        TextPaint textPaint = by4Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131749661, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            s67.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = s67.A5(uw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject c2 = j != 0 ? ye7.t1(this.a).c2(j) : null;
        this.z = true;
        by4Var.c(c2);
        by4Var.m = spanned;
        by4Var.s = -1;
        by4Var.b(((int) f) - hm.L(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = by4Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((by4Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float L2 = h2 + hm.L(4.0f);
        this.x = L2;
        float L3 = L2 + by4Var.u + hm.L(3.0f) + hm.L(11.66f);
        this.A = L3;
        this.C = new qnb(str, 14.0f, hm.o());
        float L4 = hm.L(30.0f);
        this.B = L4;
        this.P = (int) (L3 + L4 + hm.L(11.0f));
    }
}
