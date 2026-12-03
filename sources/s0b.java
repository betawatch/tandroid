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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class s0b {
    public float A;
    public float B;
    public nqb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final q5b G;
    public final u51 H;
    public final u51 I;
    public final u51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public u87 R;
    public boolean S;
    public final ua4 T;
    public kz4 U;
    public kz4 V;
    public final int a;
    public final View b;
    public final stb c;
    public final ImageReceiver d;
    public final cm e;
    public int g;
    public RadialGradient h;
    public final f15 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public nqb r;
    public float s;
    public nqb t;
    public float u;
    public float v;
    public float x;
    public final sz4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public s0b(int i, stb stbVar, View view) {
        sz4 sz4Var = new sz4();
        this.y = sz4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new q5b(1, 25);
        this.K = new RectF();
        this.T = new ua4(0, new xoa(this, (byte) 5), k63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = stbVar;
        this.j = new f15(view, 1.0f);
        this.H = new u51(view);
        this.I = new u51(view);
        this.J = new u51(view);
        this.d = new ImageReceiver(view);
        this.e = new cm(pl.M(28.0f), view);
        sz4Var.r = view;
        sz4Var.d.p0(view);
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
        f15 f15Var = this.j;
        if (z && f15Var != null) {
            int i = this.M;
            int i2 = uub.b;
            if (i != i2) {
                this.M = i2;
                try {
                    f15Var.f(wtb.v0(wtb.q7, this.c));
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
        ua4 ua4Var = this.T;
        float f = ua4Var.f;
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
        this.o.addRoundRect(rectF, pl.M(14.0f), pl.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, pl.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        cm cmVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            cmVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        pwa.a(canvas, 1, cmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = pl.M(10.0f);
        float M2 = pl.M(110.0f);
        float M3 = pl.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (pl.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.h(canvas, null);
        int p1 = wtb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ua4Var.f - pl.M(12.0f);
        nqb nqbVar = this.r;
        nqbVar.c(f2 - (nqbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ua4Var.f - pl.M(12.0f);
        nqb nqbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        nqbVar2.c(f2 - (nqbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            sz4 sz4Var = this.y;
            int i5 = sz4Var.t;
            int i6 = sz4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            sz4Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            sz4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + pl.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                r0b r0bVar = (r0b) arrayList.get(i10);
                nqb nqbVar3 = r0bVar.b;
                float f6 = f2 - (M4 / 2.0f);
                nqbVar3.c((f6 + this.u) - nqbVar3.c, r0bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                r0bVar.c.c(f6 + this.u + pl.M(r19), r0bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = zt2.B(this.C.c, pl.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = en4.e(this.C.c, pl.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = wtb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            f15Var.setBounds(((int) rectF.right) - pl.M(46.67f), ((int) rectF.top) - pl.M(1.33f), pl.M(1.33f) + ((int) rectF.right), pl.M(46.67f) + ((int) rectF.top));
            f15Var.y = i12;
            f15Var.draw(canvas2);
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
        q5b q5bVar = this.G;
        q5bVar.g(rectF2);
        q5bVar.d();
        q5bVar.a(canvas, wtb.p1(0.7f, -1));
        this.C.c(rectF2.left + pl.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof fm1) {
            ((fm1) view).W();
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
                u51 u51Var = this.J;
                u51 u51Var2 = this.H;
                u51 u51Var3 = this.I;
                if (action != 0) {
                    u51Var3.c((!contains2 || contains || z) ? false : true);
                    u51Var2.c(contains);
                    u51Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (u51Var2.i && !contains) {
                        u51Var2.c(false);
                    } else if (u51Var.i && !z) {
                        u51Var.c(false);
                    } else if (u51Var3.i && !contains2) {
                        u51Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && u51Var.i) {
                        u51Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = u51Var2.i) || u51Var3.i)) {
                        kz4 kz4Var = this.V;
                        if (kz4Var != null) {
                            if (z2) {
                                kz4Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                zt2.v(null, 2131743519, c41.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            q0b q0bVar = new q0b(this.b.getContext(), this.a, u87.B0(this.R.k), this.c, null);
                            q0bVar.g2(this.R, null);
                            q0bVar.show();
                        }
                        u51Var2.c(false);
                        u51Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (u51Var2.i || u51Var3.i || u51Var.i)) {
                        u51Var2.c(false);
                        u51Var3.c(false);
                        u51Var.c(false);
                        return true;
                    }
                }
                return !u51Var2.i || u51Var3.i || u51Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        u51 u51Var4 = this.J;
        u51 u51Var22 = this.H;
        u51 u51Var32 = this.I;
        if (action != 0) {
        }
        if (u51Var22.i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(u87 u87Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        cm cmVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = u87Var;
        if (u87Var != null && (message = u87Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique != null || tL_messageActionStarGiftUnique.refunded || !(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                    tL_messageActionStarGiftUnique = null;
                }
                z2 = this.S;
                cmVar = this.e;
                imageReceiver = this.d;
                if (z2 && tL_messageActionStarGiftUnique != null && this.Q == null) {
                    imageReceiver.I();
                    cmVar.a();
                    this.y.d.I();
                }
                this.Q = tL_messageActionStarGiftUnique;
                this.p = u87Var == null && u87Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
                    this.h = null;
                    this.f.setShader(null);
                    TL_stars.starGiftAttributePattern stargiftattributepattern = this.l;
                    if (stargiftattributepattern != null) {
                        cmVar.i(stargiftattributepattern.document, z);
                    } else {
                        cmVar.g(null, z);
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
                        f5b.e1(imageReceiver, this.m.document, es7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    f15 f15Var = this.j;
                    if (z3) {
                        f15Var.f(wtb.v0(wtb.q7, this.c));
                        this.M = uub.b;
                        f15Var.h(11, qf6.M0(2131749831, null), true);
                    } else {
                        f15Var.e(this.k, true, false);
                        f15Var.h(11, qf6.M0(2131749832, null), true);
                    }
                    if (this.p) {
                        this.O = pl.M(200.0f);
                    } else {
                        this.O = a10.y(64.0f, (pl.q.y - a.getCurrentActionBarHeight()) - pl.m, (int) (pl.Q1() ? pl.Q0() * 0.6f : (pl.q.x * 0.62f) - pl.M(34.0f)));
                        if (!pl.Q1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= pl.M(8.0f);
                    }
                    g(u87Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    ua4 ua4Var = this.T;
                    if (!z) {
                        ua4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(ua4Var.h ? ua4Var.g : ua4Var.f);
                    int i = this.O;
                    if (round != i) {
                        ua4Var.a(i);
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
        cmVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.I();
            cmVar.a();
            this.y.d.I();
        }
        this.Q = tL_messageActionStarGiftUnique;
        this.p = u87Var == null && u87Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    public final void g(u87 u87Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        nqb nqbVar;
        float f;
        nqb nqbVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean P3 = u87Var.P3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == P3 ? ygc.h(i2).e() : u87.B0(u87Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = vh3.n(peer);
        }
        String s = vh3.s(e);
        float M2 = pl.M(10.0f) + 0.0f + pl.M(110.0f) + pl.M(9.33f);
        if (this.p) {
            nqbVar = new nqb(tL_starGiftUnique.title, 14.0f, pl.o());
            this.r = nqbVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || mhc.C(u87.B0(u87Var.k))) {
            nqbVar = new nqb(qf6.M0(2131749829, null), 14.0f, pl.o());
            this.r = nqbVar;
        } else if (u87.B0(u87Var.k) != ygc.h(i2).e()) {
            nqb nqbVar3 = new nqb(qf6.a0(null, null, 2131749830, s), 14.0f, pl.o());
            this.r = nqbVar3;
            nqbVar = nqbVar3;
        } else if (tL_starGiftUnique.crafted) {
            nqbVar = new nqb(qf6.M0(2131750414, null), 14.0f, pl.o());
            this.r = nqbVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            nqbVar = new nqb(qf6.M0(2131750401, null), 14.0f, pl.o());
            this.r = nqbVar;
        } else {
            nqbVar = new nqb(qf6.M0(2131750379, null), 14.0f, pl.o());
            this.r = nqbVar;
        }
        this.q = (nqbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + pl.M(3.0f);
        if (this.p) {
            f = 2.0f;
            nqbVar2 = new nqb(qf6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, pl.o());
            this.t = nqbVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            nqbVar2 = new nqb(x07.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = nqbVar2;
        }
        this.s = (nqbVar2.h() / f) + h;
        float h2 = this.t.h() + h + pl.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        sz4 sz4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = sz4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            u87.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable C5 = u87.C5(tx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject b2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? ah7.s1(i).b2(vh3.n(tL_messageActionStarGiftUnique.from_id)) : ah7.s1(i).b2(u87Var.a1());
            this.z = true;
            sz4Var.c(b2);
            sz4Var.m = C5;
            sz4Var.s = -1;
            sz4Var.b(((int) f2) - pl.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = sz4Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((sz4Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    g(u87Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + pl.M(4.0f);
            this.x = M3;
            h2 = M3 + sz4Var.u + pl.M(3.0f);
        } else {
            this.z = false;
            sz4Var.c(null);
            sz4Var.m = null;
            sz4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pl.M(6.0f);
                }
                r0b r0bVar = new r0b(h2, qf6.M0(2131750340, null), this.m.name);
                arrayList.add(r0bVar);
                float f3 = f2 * 0.5f;
                nqb nqbVar4 = r0bVar.b;
                nqbVar4.p = f3;
                this.u = Math.max(this.u, nqbVar4.c);
                nqb nqbVar5 = r0bVar.c;
                nqbVar5.p = f3;
                this.v = Math.max(this.v, nqbVar5.c);
                h2 += r0bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pl.M(6.0f);
                }
                r0b r0bVar2 = new r0b(h2, qf6.M0(2131750341, null), this.k.name);
                arrayList.add(r0bVar2);
                float f4 = f2 * 0.5f;
                nqb nqbVar6 = r0bVar2.b;
                nqbVar6.p = f4;
                this.u = Math.max(this.u, nqbVar6.c);
                nqb nqbVar7 = r0bVar2.c;
                nqbVar7.p = f4;
                this.v = Math.max(this.v, nqbVar7.c);
                h2 = r0bVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pl.M(6.0f);
                }
                r0b r0bVar3 = new r0b(h2, qf6.M0(2131750333, null), this.l.name);
                arrayList.add(r0bVar3);
                float f5 = f2 * 0.5f;
                nqb nqbVar8 = r0bVar3.b;
                nqbVar8.p = f5;
                this.u = Math.max(this.u, nqbVar8.c);
                nqb nqbVar9 = r0bVar3.c;
                nqbVar9.p = f5;
                this.v = Math.max(this.v, nqbVar9.c);
                h2 += r0bVar3.a();
            }
        }
        float M4 = h2 + pl.M(11.66f);
        if (this.p) {
            M = pl.M(10.0f);
        } else {
            this.A = M4;
            this.C = new nqb(qf6.M0(2131749826, null), 14.0f, pl.o());
            float M5 = pl.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = pl.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = pl.M(10.0f) + 0.0f + pl.M(110.0f) + pl.M(9.33f);
        nqb nqbVar = new nqb(qf6.a0(null, null, 2131749830, vh3.s(j)), 14.0f, pl.o());
        this.r = nqbVar;
        this.q = (nqbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + pl.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        nqb nqbVar2 = new nqb(x07.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = nqbVar2;
        this.s = (nqbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + pl.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        sz4 sz4Var = this.y;
        TextPaint textPaint = sz4Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131749685, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            u87.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = u87.C5(tx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject b2 = j != 0 ? ah7.s1(this.a).b2(j) : null;
        this.z = true;
        sz4Var.c(b2);
        sz4Var.m = spanned;
        sz4Var.s = -1;
        sz4Var.b(((int) f) - pl.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = sz4Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((sz4Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + pl.M(4.0f);
        this.x = M2;
        float M3 = M2 + sz4Var.u + pl.M(3.0f) + pl.M(11.66f);
        this.A = M3;
        this.C = new nqb(str, 14.0f, pl.o());
        float M4 = pl.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + pl.M(11.0f));
    }
}
