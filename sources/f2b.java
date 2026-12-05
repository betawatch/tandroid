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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f2b {
    public float A;
    public float B;
    public asb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final e7b G;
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
    public e97 R;
    public boolean S;
    public final ta4 T;
    public sz4 U;
    public sz4 V;
    public final int a;
    public final View b;
    public final hvb c;
    public final ImageReceiver d;
    public final cm e;
    public int g;
    public RadialGradient h;
    public final n15 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public asb r;
    public float s;
    public asb t;
    public float u;
    public float v;
    public float x;
    public final a05 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public f2b(int i, hvb hvbVar, View view) {
        a05 a05Var = new a05();
        this.y = a05Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new e7b(1, 25);
        this.K = new RectF();
        this.T = new ta4(0, new eqa(this, (byte) 5), j63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = hvbVar;
        this.j = new n15(view, 1.0f);
        this.H = new u51(view);
        this.I = new u51(view);
        this.J = new u51(view);
        this.d = new ImageReceiver(view);
        this.e = new cm(pl.M(28.0f), view);
        a05Var.r = view;
        a05Var.d.p0(view);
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
        n15 n15Var = this.j;
        if (z && n15Var != null) {
            int i = this.M;
            int i2 = jwb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    n15Var.f(lvb.v0(lvb.q7, this.c));
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        }
        ta4 ta4Var = this.T;
        float f = ta4Var.f;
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
        cya.a(canvas, 1, cmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = pl.M(10.0f);
        float M2 = pl.M(110.0f);
        float M3 = pl.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (pl.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.h(canvas, null);
        int p1 = lvb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ta4Var.f - pl.M(12.0f);
        asb asbVar = this.r;
        asbVar.c(f2 - (asbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ta4Var.f - pl.M(12.0f);
        asb asbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        asbVar2.c(f2 - (asbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            a05 a05Var = this.y;
            int i5 = a05Var.t;
            int i6 = a05Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            a05Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            a05Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + pl.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                e2b e2bVar = (e2b) arrayList.get(i10);
                asb asbVar3 = e2bVar.b;
                float f6 = f2 - (M4 / 2.0f);
                asbVar3.c((f6 + this.u) - asbVar3.c, e2bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                e2bVar.c.c(f6 + this.u + pl.M(r19), e2bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = zt2.A(this.C.c, pl.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = tg4.e(this.C.c, pl.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = lvb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            n15Var.setBounds(((int) rectF.right) - pl.M(46.67f), ((int) rectF.top) - pl.M(1.33f), pl.M(1.33f) + ((int) rectF.right), pl.M(46.67f) + ((int) rectF.top));
            n15Var.y = i12;
            n15Var.draw(canvas2);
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
        e7b e7bVar = this.G;
        e7bVar.g(rectF2);
        e7bVar.d();
        e7bVar.a(canvas, lvb.p1(0.7f, -1));
        this.C.c(rectF2.left + pl.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof em1) {
            ((em1) view).U();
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
                        sz4 sz4Var = this.V;
                        if (sz4Var != null) {
                            if (z2) {
                                sz4Var.run();
                            }
                        } else if (this.L) {
                            e S = LaunchActivity.S();
                            if (S != null) {
                                zt2.u(null, 2131743476, c41.b0(S), R.raw.fire_on, 36);
                            }
                        } else {
                            d2b d2bVar = new d2b(this.b.getContext(), this.a, e97.B0(this.R.k), this.c, null);
                            d2bVar.g2(this.R, null);
                            d2bVar.show();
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
    public final void f(e97 e97Var, boolean z) {
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique;
        boolean z2;
        cm cmVar;
        ImageReceiver imageReceiver;
        TLRPC.Message message;
        this.N = false;
        this.R = e97Var;
        if (e97Var != null && (message = e97Var.k) != null) {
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
                this.p = e97Var == null && e97Var.j2;
                if (tL_messageActionStarGiftUnique == null) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    this.k = (TL_stars.starGiftAttributeBackdrop) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    this.l = (TL_stars.starGiftAttributePattern) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                    TL_stars.starGiftAttributeModel stargiftattributemodel = this.m;
                    this.m = (TL_stars.starGiftAttributeModel) o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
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
                        t6b.e1(imageReceiver, this.m.document, rt7.u1);
                    }
                    boolean z3 = tL_starGiftUnique.burned;
                    this.L = z3;
                    n15 n15Var = this.j;
                    if (z3) {
                        n15Var.f(lvb.v0(lvb.q7, this.c));
                        this.M = jwb.b;
                        n15Var.h(11, ag6.M0(2131749831, null), true);
                    } else {
                        n15Var.e(this.k, true, false);
                        n15Var.h(11, ag6.M0(2131749832, null), true);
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
                    g(e97Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    ta4 ta4Var = this.T;
                    if (!z) {
                        ta4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(ta4Var.h ? ta4Var.g : ta4Var.f);
                    int i = this.O;
                    if (round != i) {
                        ta4Var.a(i);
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
        this.p = e97Var == null && e97Var.j2;
        if (tL_messageActionStarGiftUnique == null) {
        }
    }

    public final void g(e97 e97Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        asb asbVar;
        float f;
        asb asbVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean P3 = e97Var.P3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i2 = this.a;
        long e = z == P3 ? nic.h(i2).e() : e97.B0(e97Var.k);
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            e = uh3.n(peer);
        }
        String s = uh3.s(e);
        float M2 = pl.M(10.0f) + 0.0f + pl.M(110.0f) + pl.M(9.33f);
        if (this.p) {
            asbVar = new asb(tL_starGiftUnique.title, 14.0f, pl.o());
            this.r = asbVar;
        } else if (tL_messageActionStarGiftUnique.peer != null || bjc.C(e97.B0(e97Var.k))) {
            asbVar = new asb(ag6.M0(2131749829, null), 14.0f, pl.o());
            this.r = asbVar;
        } else if (e97.B0(e97Var.k) != nic.h(i2).e()) {
            asb asbVar3 = new asb(ag6.a0(null, null, 2131749830, s), 14.0f, pl.o());
            this.r = asbVar3;
            asbVar = asbVar3;
        } else if (tL_starGiftUnique.crafted) {
            asbVar = new asb(ag6.M0(2131750414, null), 14.0f, pl.o());
            this.r = asbVar;
        } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
            asbVar = new asb(ag6.M0(2131750401, null), 14.0f, pl.o());
            this.r = asbVar;
        } else {
            asbVar = new asb(ag6.M0(2131750379, null), 14.0f, pl.o());
            this.r = asbVar;
        }
        this.q = (asbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + pl.M(3.0f);
        if (this.p) {
            f = 2.0f;
            asbVar2 = new asb(ag6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, pl.o());
            this.t = asbVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i2;
            asbVar2 = new asb(wx6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = asbVar2;
        }
        this.s = (asbVar2.h() / f) + h;
        float h2 = this.t.h() + h + pl.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        a05 a05Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = a05Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            e97.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable C5 = e97.C5(ux3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject b2 = tL_messageActionStarGiftUnique.name_hidden ? null : tL_messageActionStarGiftUnique.from_id != null ? kh7.s1(i).b2(uh3.n(tL_messageActionStarGiftUnique.from_id)) : kh7.s1(i).b2(e97Var.a1());
            this.z = true;
            a05Var.c(b2);
            a05Var.m = C5;
            a05Var.s = -1;
            a05Var.b(((int) f2) - pl.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = a05Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((a05Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    g(e97Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M3 = h2 + pl.M(4.0f);
            this.x = M3;
            h2 = M3 + a05Var.u + pl.M(3.0f);
        } else {
            this.z = false;
            a05Var.c(null);
            a05Var.m = null;
            a05Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pl.M(6.0f);
                }
                e2b e2bVar = new e2b(h2, ag6.M0(2131750340, null), this.m.name);
                arrayList.add(e2bVar);
                float f3 = f2 * 0.5f;
                asb asbVar4 = e2bVar.b;
                asbVar4.p = f3;
                this.u = Math.max(this.u, asbVar4.c);
                asb asbVar5 = e2bVar.c;
                asbVar5.p = f3;
                this.v = Math.max(this.v, asbVar5.c);
                h2 += e2bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pl.M(6.0f);
                }
                e2b e2bVar2 = new e2b(h2, ag6.M0(2131750341, null), this.k.name);
                arrayList.add(e2bVar2);
                float f4 = f2 * 0.5f;
                asb asbVar6 = e2bVar2.b;
                asbVar6.p = f4;
                this.u = Math.max(this.u, asbVar6.c);
                asb asbVar7 = e2bVar2.c;
                asbVar7.p = f4;
                this.v = Math.max(this.v, asbVar7.c);
                h2 = e2bVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pl.M(6.0f);
                }
                e2b e2bVar3 = new e2b(h2, ag6.M0(2131750333, null), this.l.name);
                arrayList.add(e2bVar3);
                float f5 = f2 * 0.5f;
                asb asbVar8 = e2bVar3.b;
                asbVar8.p = f5;
                this.u = Math.max(this.u, asbVar8.c);
                asb asbVar9 = e2bVar3.c;
                asbVar9.p = f5;
                this.v = Math.max(this.v, asbVar9.c);
                h2 += e2bVar3.a();
            }
        }
        float M4 = h2 + pl.M(11.66f);
        if (this.p) {
            M = pl.M(10.0f);
        } else {
            this.A = M4;
            this.C = new asb(ag6.M0(2131749826, null), 14.0f, pl.o());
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
        asb asbVar = new asb(ag6.a0(null, null, 2131749830, uh3.s(j)), 14.0f, pl.o());
        this.r = asbVar;
        this.q = (asbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + pl.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        asb asbVar2 = new asb(wx6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = asbVar2;
        this.s = (asbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + pl.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        a05 a05Var = this.y;
        TextPaint textPaint = a05Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131749685, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            e97.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = e97.C5(ux3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject b2 = j != 0 ? kh7.s1(this.a).b2(j) : null;
        this.z = true;
        a05Var.c(b2);
        a05Var.m = spanned;
        a05Var.s = -1;
        a05Var.b(((int) f) - pl.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = a05Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((a05Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + pl.M(4.0f);
        this.x = M2;
        float M3 = M2 + a05Var.u + pl.M(3.0f) + pl.M(11.66f);
        this.A = M3;
        this.C = new asb(str, 14.0f, pl.o());
        float M4 = pl.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + pl.M(11.0f));
    }
}
