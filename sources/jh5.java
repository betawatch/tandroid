// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jh5 extends FrameLayout implements oi5 {
    public vh7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final ze2 G;
    public int G0;
    public final jg5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final xxa M;
    public int N;
    public final jy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final fd9 U;
    public final ImageView V;
    public boolean W;
    public final fh5 a;
    public float a0;
    public boolean b;
    public final ih5 b0;
    public qg5 c;
    public ValueAnimator c0;
    public og5 d;
    public boolean d0;
    public qg5 e;
    public float e0;
    public boolean f;
    public float f0;
    public float g0;
    public boolean h;
    public float h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final ImageReceiver l0;
    public final ArrayList m0;
    public boolean n;
    public pi5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final s63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public af2 x;
    public ImageView x0;
    public final ki5 y;
    public boolean y0;
    public final Rect z0;

    public jh5(ki5 ki5Var, ze2 ze2Var, jg5 jg5Var) {
        super(ki5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = ze2Var;
        int i = jg5Var.a;
        this.L = i;
        s63 s63Var = new s63(ki5Var.getContext(), R.drawable.calls_video);
        this.u0 = s63Var;
        s63Var.a(true, false);
        float f = -bm.M(4.0f);
        float M = bm.M(6.0f);
        float M2 = bm.M(6.0f);
        s63Var.i = f;
        s63Var.j = M;
        s63Var.k = M2;
        s63Var.invalidateSelf();
        float O = bm.O(3.4f);
        s63Var.c.setStrokeWidth(O);
        s63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = ki5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = wi6.M0(2131742697, null);
        String M02 = wi6.M0(2131742694, null);
        int M3 = bm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(wi6.a0("VoipVideoNotAvailable", null, 2131742699, wi6.G(pk7.u1(i).n4.b1.f(), "Participants", new Object[0])), textPaint, bm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = wi6.M0(2131742695, null);
        fh5 fh5Var = new fh5(this, ki5Var.getContext(), ze2Var, ki5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, jg5Var, M0, textPaint.measureText(M0));
        this.a = fh5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        b0d b0dVar = fh5Var.d;
        b0dVar.setScalingType(scalingType);
        this.y = ki5Var;
        this.H = jg5Var;
        b0dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gh5(this));
        TextureView textureView = fh5Var.e;
        if (textureView != null) {
            b0dVar.setBackgroundRenderer(textureView);
            if (!b0dVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        b0dVar.setAlpha(0.0f);
        addView(fh5Var);
        ih5 ih5Var = new ih5(this, getContext());
        this.b0 = ih5Var;
        addView(ih5Var);
        xxa xxaVar = new xxa(ki5Var.getContext());
        this.M = xxaVar;
        xxaVar.setTextSize(13);
        xxaVar.setTextColor(fp2.p(-1, xw7.F3));
        xxaVar.setTypeface(bm.o());
        xxaVar.setFullTextMaxLines(1);
        xxaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(ki5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(xxaVar, o6f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, o6f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setColor(p0c.v0(null, p0c.Zg, false));
        frameLayout.setClipChildren(false);
        fd9 fd9Var = new fd9(ki5Var.getContext());
        this.U = fd9Var;
        addView(fd9Var, o6f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(ki5Var.getContext());
        this.V = imageView;
        addView(imageView, o6f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        imageView.setImageDrawable(ki5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = bm.M(19.0f);
        int p = fp2.p(-1, 100);
        tx9 h0 = p0c.h0(M4, M4, M4, M4, 0, p, p);
        jy0 jy0Var = new jy0((byte) 4, ki5Var.getContext(), this);
        this.O = jy0Var;
        jy0Var.setText(wi6.M0(2131742693, null));
        jy0Var.setTextSize(1, 15.0f);
        jy0Var.setTypeface(bm.o());
        jy0Var.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        jy0Var.setTextColor(-1);
        jy0Var.setBackground(h0);
        jy0Var.setGravity(17);
        jy0Var.setOnClickListener(new uf5(this, (byte) 1));
        addView(jy0Var, o6f.e(-2, 38, 51));
    }

    public static jh5 c(ArrayList arrayList, de5 de5Var, qg5 qg5Var, og5 og5Var, qg5 qg5Var2, af2 af2Var, ze2 ze2Var, jg5 jg5Var) {
        jh5 jh5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                jh5Var = null;
                break;
            }
            if (af2Var.equals(((jh5) arrayList.get(i)).x)) {
                jh5Var = (jh5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (jh5Var == null) {
            jh5Var = new jh5(de5Var, ze2Var, jg5Var);
        }
        if (qg5Var != null) {
            jh5Var.setPrimaryView(qg5Var);
        }
        if (og5Var != null) {
            jh5Var.setSecondaryView(og5Var);
        }
        if (qg5Var2 != null) {
            jh5Var.setTabletGridView(qg5Var2);
        }
        return jh5Var;
    }

    @Override // oi5
    public final void a() {
        invalidate();
        k(true);
        ih5 ih5Var = this.b0;
        if (ih5Var.getVisibility() == 0) {
            ih5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.P = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                af2 af2Var = this.x;
                sharedInstance.removeRemoteSink(af2Var.a, af2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        if (this.q0 == null) {
            HashMap hashMap = this.G.h;
            af2 af2Var = this.x;
            boolean z = af2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = af2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long F1 = fc7.F1(this.x.a.peer);
                af2 af2Var2 = this.x;
                boolean z2 = af2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && af2Var2.b) {
                    imageReceiver.e0(new cp7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.L;
                if (F1 > 0) {
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(F1));
                    gu5 l = gu5.l(i, 1, Z1);
                    int c = Z1 != null ? ad0.c(Z1.id) : fp2.f(0.2f, -16777216, -1);
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fp2.f(0.2f, c, -16777216), fp2.f(0.4f, c, -16777216)}), null, Z1, 0);
                    return;
                }
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-F1));
                gu5 a = gu5.a(1, M0);
                int c2 = M0 != null ? ad0.c(M0.id) : fp2.f(0.2f, -16777216, -1);
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fp2.f(0.2f, c2, -16777216), fp2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        ki5 ki5Var = this.y;
        fh5 fh5Var = this.a;
        if (z) {
            float y = (fh5Var.getY() + fh5Var.getMeasuredHeight()) - fh5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            fd9 fd9Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - ki5Var.n);
                fd9Var.setAlpha(1.0f - ki5Var.n);
            } else if (this.b || this.r) {
                if (!jg5.q5 && !jg5.r5) {
                    measuredHeight = j47.z(1.0f, ki5Var.a0, bm.M(90.0f) * ki5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                fd9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - ki5Var.c);
                fd9Var.setAlpha(1.0f - ki5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                fd9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            xxa xxaVar = this.M;
            if (z3 || this.r) {
                xxaVar.setFullAlpha(ki5Var.c);
            } else {
                xxaVar.setFullAlpha(0.0f);
            }
            fd9Var.setTranslationX(frameLayout.getX());
            fd9Var.setTranslationY(measuredHeight - bm.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((fh5Var.getMeasuredWidth() - (fh5Var.P * 2.0f)) - bm.M(32.0f));
                imageView.setTranslationY(measuredHeight - bm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - ki5Var.c, 1.0f - ki5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : bm.M(6.0f) * ki5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            pi5 pi5Var = this.n0;
            if (pi5Var != null) {
                boolean z4 = pi5Var.e;
                float f = this.S;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.S = f2;
                        if (f2 > 1.0f) {
                            this.S = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.S = f3;
                    if (f3 < 0.0f) {
                        this.S = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.S;
            float f5 = (1.0f - ki5Var.n) * (1.0f - ki5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / bm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(fh5Var.getX() + fh5Var.P, fh5Var.getY() + fh5Var.O, (fh5Var.getX() + fh5Var.getMeasuredWidth()) - fh5Var.P, (fh5Var.getY() + fh5Var.getMeasuredHeight()) - fh5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = fh5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.o0 || (view != this.a && view != this.b0)) {
            return super.drawChild(canvas, view, j);
        }
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / bm.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.p0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        pi5 pi5Var = this.n0;
        if (pi5Var != null) {
            this.H.h4.add(pi5Var);
            this.n0.b();
            pi5 pi5Var2 = this.n0;
            pi5Var2.c = null;
            pi5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        c45 c45Var = new c45((Object) this, (byte) 8);
        pzb pzbVar = this.a.d.c;
        synchronized (pzbVar.c) {
            try {
                d1 d1Var = pzbVar.d;
                if (d1Var != null) {
                    d1Var.post(new dtc(pzbVar, c45Var, (byte) 11));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        if (this.n != z) {
            this.n = z;
            j(!(this.c == null && this.e == null) && z2);
        }
    }

    public String getName() {
        long F1 = fc7.F1(this.x.a.peer);
        boolean D = qi3.D(F1);
        int i = znc.t0;
        return D ? moc.r(pk7.u1(k5.a(i).a).Z1(Long.valueOf(F1))) : pk7.u1(k5.a(i).a).M0(Long.valueOf(-F1)).title;
    }

    public qg5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.R = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.e0 == f && this.f0 == f2 && this.g0 == f3 && this.h0 == f4 && this.i0 == f5) {
            return;
        }
        this.j0 = z;
        this.e0 = f;
        this.f0 = f2;
        this.g0 = f3;
        this.h0 = f4;
        this.i0 = f5;
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (!this.Q) {
            this.a.invalidate();
        }
        qg5 qg5Var = this.c;
        if (qg5Var != null) {
            qg5Var.invalidate();
            jg5 jg5Var = this.H;
            if (jg5Var.I4 == this.c) {
                jg5Var.b.invalidate();
            }
        }
        og5 og5Var = this.d;
        if (og5Var != null) {
            og5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:322:0x01ba, code lost:
    
        if (r1 != false) goto L123;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x049b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /* JADX WARN: Type inference failed for: r4v19, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        pi5 pi5Var;
        boolean z2;
        boolean z3;
        af2 af2Var;
        af2 af2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        af2 af2Var3;
        boolean z7;
        b0d b0dVar;
        boolean E;
        ih5 ih5Var;
        long F1;
        gu5 a;
        gu5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        af2 af2Var4;
        qg5 qg5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((qg5Var = this.c) != null || this.d != null || this.e != null)) {
            if (qg5Var != null) {
                this.x = qg5Var.getParticipant();
            } else {
                qg5 qg5Var2 = this.e;
                if (qg5Var2 != null) {
                    this.x = qg5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        fd9 fd9Var = this.U;
        ze2 ze2Var = this.G;
        ki5 ki5Var = this.y;
        fh5 fh5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (jg5.s5 || (af2Var4 = this.x) == null || (this.d == null && (!ze2.E(af2Var4.a, af2Var4.b, ze2Var) || (!ze2Var.x && this.x != ze2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = hqa.o() <= 0;
                    if (fh5Var.c0 == null && z11) {
                        if (z12) {
                            ki5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new nx((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (ki5Var.s) {
                            vh7 vh7Var = this.A0;
                            if (vh7Var != null) {
                                bm.r(vh7Var);
                                this.A0 = null;
                            }
                            vh7 vh7Var2 = new vh7((Object) this, z12, (Object) this, (byte) 23);
                            this.A0 = vh7Var2;
                            bm.g3(vh7Var2);
                        } else {
                            if (z12) {
                                ki5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            ki5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        af2 af2Var5 = this.x;
                        sharedInstance.removeRemoteSink(af2Var5.a, af2Var5.b);
                    }
                    invalidate();
                    ValueAnimator valueAnimator2 = this.c0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.removeAllListeners();
                        this.c0.cancel();
                    }
                }
            }
        } else {
            if (VoIPService.getSharedInstance() == null) {
                return;
            }
            qg5 qg5Var3 = this.c;
            if (qg5Var3 != null || this.d != null || this.e != null || this.b) {
                if (qg5Var3 != null) {
                    this.x = qg5Var3.getParticipant();
                } else {
                    og5 og5Var = this.d;
                    if (og5Var != null) {
                        this.x = og5Var.getVideoParticipant();
                    } else {
                        qg5 qg5Var4 = this.e;
                        if (qg5Var4 != null) {
                            this.x = qg5Var4.getParticipant();
                        }
                    }
                }
                af2 af2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = af2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((ze2Var.x || af2Var6 == ze2Var.z) && ze2.E(groupCallParticipant, af2Var6.b, ze2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    af2 af2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(af2Var7.a, af2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        af2 af2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(af2Var8.a, af2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                jg5 jg5Var = this.H;
                if (jg5Var.h4.size() > 0) {
                    pi5Var = (pi5) ho4.l(1, jg5Var.h4);
                    this.n0 = pi5Var;
                } else {
                    pi5Var = new pi5();
                    this.n0 = pi5Var;
                }
                pi5Var.g = this;
                pi5Var.c = fd9Var;
                pi5Var.c(false);
                k(false);
                vh7 vh7Var3 = this.A0;
                if (vh7Var3 != null) {
                    bm.r(vh7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    ki5Var.addView(this, o6f.e(46, 46, 51));
                    ki5Var.I.add(this);
                    long F12 = fc7.F1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = ki5Var.x;
                    longSparseIntArray.put(F12, longSparseIntArray.get(F12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (fh5Var.c0 != null || this.d == null || this.c != null || fh5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new hh5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                af2Var = this.x;
                af2Var2 = ze2Var.z;
                xxa xxaVar = this.M;
                if (af2Var != af2Var2) {
                    if (xxaVar.getVisibility() != 4) {
                        xxaVar.setVisibility(4);
                        fd9Var.setVisibility(4);
                    }
                } else if (xxaVar.getVisibility() != 0) {
                    xxaVar.setVisibility(0);
                    fd9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = jg5.r5 && (!ki5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        og5 og5Var2 = this.d;
                        if (og5Var2 == null || this.c != null || ki5Var.b) {
                            if (!this.h) {
                                if (og5Var2 == null || this.c != null) {
                                    qg5 qg5Var5 = this.e;
                                    if (qg5Var5 == null || !z14) {
                                        qg5 qg5Var6 = this.c;
                                        if ((qg5Var6 == null || og5Var2 != null) && this.n) {
                                            if (qg5Var6 != null) {
                                                i = bm.M(80.0f);
                                            }
                                        } else if (qg5Var6 != null) {
                                            f = qg5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = bm.M(46.0f);
                                        }
                                    } else {
                                        float f2 = qg5Var5.a;
                                        z6 = qg5Var5.b.e.size();
                                        z5 = true;
                                        f = f2;
                                    }
                                    i = -1;
                                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                    if (i != 0 && (marginLayoutParams.height != i || z2 || this.I != z5 || ((z5 && this.J != f) || z6))) {
                                        marginLayoutParams.height = i;
                                        if (z5) {
                                            i = -1;
                                        }
                                        marginLayoutParams.width = i;
                                        this.I = z5;
                                        this.J = f;
                                        this.R = true;
                                        if (z3) {
                                            fh5Var.requestLayout();
                                        } else {
                                            fh5Var.a();
                                            this.s = true;
                                        }
                                        bm.g3(new ya5(this, (byte) 7));
                                        ki5Var.requestLayout();
                                        invalidate();
                                    }
                                    af2Var3 = this.x;
                                    if (af2Var3.a.self || af2Var3.b || VoIPService.getSharedInstance() == null) {
                                        b0d b0dVar2 = fh5Var.d;
                                        b0d b0dVar3 = fh5Var.d;
                                        b0dVar2.setMirror(false);
                                        b0dVar3.setRotateTextureWithScreen(true);
                                        b0dVar3.setUseCameraRotation(false);
                                    } else {
                                        b0d b0dVar4 = fh5Var.d;
                                        b0d b0dVar5 = fh5Var.d;
                                        b0dVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        b0dVar5.setRotateTextureWithScreen(true);
                                        b0dVar5.setUseCameraRotation(true);
                                    }
                                    z7 = fh5Var.a;
                                    b0dVar = fh5Var.d;
                                    if (!z7) {
                                        ((WindowManager) fh5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        b0dVar.setMaxTextureSize(0);
                                    } else {
                                        b0dVar.setMaxTextureSize(720);
                                    }
                                    af2 af2Var9 = this.x;
                                    E = ze2.E(af2Var9.a, af2Var9.b, ze2Var);
                                    ih5Var = this.b0;
                                    if (E || !(ze2Var.x || this.x == ze2Var.z)) {
                                        ImageReceiver imageReceiver = ih5Var.a;
                                        ad0 ad0Var = ih5Var.c;
                                        imageReceiver.d = i2;
                                        F1 = fc7.F1(this.x.a.peer);
                                        if (qi3.D(F1)) {
                                            TLRPC.Chat M0 = pk7.u1(k5.a(znc.t0).a).M0(Long.valueOf(-F1));
                                            ad0Var.p(M0);
                                            a = gu5.a(0, M0);
                                            a2 = gu5.a(1, M0);
                                            chat = M0;
                                        } else {
                                            TLRPC.User Z1 = pk7.u1(k5.a(i2).a).Z1(Long.valueOf(F1));
                                            ad0Var.q(Z1);
                                            a = gu5.l(i2, 0, Z1);
                                            a2 = gu5.l(i2, 1, Z1);
                                            chat = Z1;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        gu5 gu5Var = a;
                                        ih5Var.a.b0(gu5Var, null, (a2 != null || (y = fu5.z().y(a2.f)) == null) ? ad0Var : y, null, chat2, 0);
                                        ih5Var.b.b0(gu5Var, "50_50_b", new ColorDrawable(p0c.v0(null, p0c.ch, false)), null, chat2, 0);
                                        z8 = false;
                                    } else {
                                        z8 = true;
                                    }
                                    boolean z15 = (z3 || this.d == null || this.b || z8) ? false : true;
                                    if (z8 != this.W && !z15) {
                                        this.W = z8;
                                        valueAnimator = this.c0;
                                        if (valueAnimator != null) {
                                            valueAnimator.removeAllListeners();
                                            this.c0.cancel();
                                        }
                                        boolean z16 = this.W;
                                        if (z3) {
                                            this.a0 = z16 ? 0.0f : 1.0f;
                                            ih5Var.setVisibility(z16 ? 8 : 0);
                                            ih5Var.setAlpha(this.a0);
                                            fh5Var.invalidate();
                                        } else {
                                            if (!z16 && ih5Var.getVisibility() != 0) {
                                                ih5Var.setVisibility(0);
                                                ih5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.W ? 0.0f : 1.0f);
                                            this.c0 = ofFloat;
                                            ofFloat.addUpdateListener(new eh5(this, b2));
                                            this.c0.addListener(new hh5(this, b));
                                            this.c0.start();
                                        }
                                        if (this.W) {
                                            ih5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(b0dVar, this.x.b);
                                    }
                                    pi5 pi5Var2 = this.n0;
                                    pi5Var2.h = this.x.a;
                                    pi5Var2.c(z3);
                                    if (ih5Var.getVisibility() == 0) {
                                        ih5Var.a(true);
                                    }
                                    af2 af2Var10 = this.x;
                                    boolean z17 = af2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = af2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.s0 != z9) {
                                        this.s0 = z9;
                                        b0dVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        fh5Var.invalidate();
                                    }
                                    if (jg5.s5 && this.W) {
                                        if (!b0dVar.c.P) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(b0dVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            af2 af2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(af2Var11.a, af2Var11.b, b0dVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            af2 af2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(af2Var12.a, af2Var12.b, b0dVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                af2 af2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(af2Var13.a, af2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                af2 af2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(af2Var14.a, af2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (jg5.s5 && b0dVar.c.P) {
                                            f();
                                            pzb pzbVar = b0dVar.c;
                                            pzbVar.a = false;
                                            pzbVar.P = false;
                                            b0dVar.setAlpha(0.0f);
                                            fh5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = bm.M(80.0f);
                                }
                                f = 1.0f;
                                z5 = false;
                                z6 = z5;
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                if (i != 0) {
                                    marginLayoutParams.height = i;
                                    if (z5) {
                                    }
                                    marginLayoutParams.width = i;
                                    this.I = z5;
                                    this.J = f;
                                    this.R = true;
                                    if (z3) {
                                    }
                                    bm.g3(new ya5(this, (byte) 7));
                                    ki5Var.requestLayout();
                                    invalidate();
                                }
                                af2Var3 = this.x;
                                if (af2Var3.a.self) {
                                }
                                b0d b0dVar22 = fh5Var.d;
                                b0d b0dVar32 = fh5Var.d;
                                b0dVar22.setMirror(false);
                                b0dVar32.setRotateTextureWithScreen(true);
                                b0dVar32.setUseCameraRotation(false);
                                z7 = fh5Var.a;
                                b0dVar = fh5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                af2 af2Var92 = this.x;
                                E = ze2.E(af2Var92.a, af2Var92.b, ze2Var);
                                ih5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = ih5Var.a;
                                ad0 ad0Var2 = ih5Var.c;
                                imageReceiver2.d = i2;
                                F1 = fc7.F1(this.x.a.peer);
                                if (qi3.D(F1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                gu5 gu5Var2 = a;
                                ih5Var.a.b0(gu5Var2, null, (a2 != null || (y = fu5.z().y(a2.f)) == null) ? ad0Var2 : y, null, chat22, 0);
                                ih5Var.b.b0(gu5Var2, "50_50_b", new ColorDrawable(p0c.v0(null, p0c.ch, false)), null, chat22, 0);
                                z8 = false;
                                if (z3) {
                                }
                                if (z8 != this.W) {
                                    this.W = z8;
                                    valueAnimator = this.c0;
                                    if (valueAnimator != null) {
                                    }
                                    boolean z162 = this.W;
                                    if (z3) {
                                    }
                                    if (this.W) {
                                    }
                                }
                                if (this.x.a.self) {
                                    VoIPService.getSharedInstance().setLocalSink(b0dVar, this.x.b);
                                }
                                pi5 pi5Var22 = this.n0;
                                pi5Var22.h = this.x.a;
                                pi5Var22.c(z3);
                                if (ih5Var.getVisibility() == 0) {
                                }
                                af2 af2Var102 = this.x;
                                boolean z172 = af2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = af2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z9) {
                                }
                                if (jg5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (jg5.s5) {
                                    f();
                                    pzb pzbVar2 = b0dVar.c;
                                    pzbVar2.a = false;
                                    pzbVar2.P = false;
                                    b0dVar.setAlpha(0.0f);
                                    fh5Var.e.setAlpha(0.0f);
                                }
                                k(true);
                            }
                        }
                        f = 1.0f;
                        i = 0;
                        z5 = false;
                        z6 = z5;
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                        if (i != 0) {
                        }
                        af2Var3 = this.x;
                        if (af2Var3.a.self) {
                        }
                        b0d b0dVar222 = fh5Var.d;
                        b0d b0dVar322 = fh5Var.d;
                        b0dVar222.setMirror(false);
                        b0dVar322.setRotateTextureWithScreen(true);
                        b0dVar322.setUseCameraRotation(false);
                        z7 = fh5Var.a;
                        b0dVar = fh5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        af2 af2Var922 = this.x;
                        E = ze2.E(af2Var922.a, af2Var922.b, ze2Var);
                        ih5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = ih5Var.a;
                        ad0 ad0Var22 = ih5Var.c;
                        imageReceiver22.d = i2;
                        F1 = fc7.F1(this.x.a.peer);
                        if (qi3.D(F1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        gu5 gu5Var22 = a;
                        ih5Var.a.b0(gu5Var22, null, (a2 != null || (y = fu5.z().y(a2.f)) == null) ? ad0Var22 : y, null, chat222, 0);
                        ih5Var.b.b0(gu5Var22, "50_50_b", new ColorDrawable(p0c.v0(null, p0c.ch, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        pi5 pi5Var222 = this.n0;
                        pi5Var222.h = this.x.a;
                        pi5Var222.c(z3);
                        if (ih5Var.getVisibility() == 0) {
                        }
                        af2 af2Var1022 = this.x;
                        boolean z1722 = af2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = af2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z9) {
                        }
                        if (jg5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (jg5.s5) {
                        }
                        k(true);
                    }
                    f = 1.0f;
                    z5 = false;
                    z6 = false;
                    i = -1;
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                    if (i != 0) {
                    }
                    af2Var3 = this.x;
                    if (af2Var3.a.self) {
                    }
                    b0d b0dVar2222 = fh5Var.d;
                    b0d b0dVar3222 = fh5Var.d;
                    b0dVar2222.setMirror(false);
                    b0dVar3222.setRotateTextureWithScreen(true);
                    b0dVar3222.setUseCameraRotation(false);
                    z7 = fh5Var.a;
                    b0dVar = fh5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    af2 af2Var9222 = this.x;
                    E = ze2.E(af2Var9222.a, af2Var9222.b, ze2Var);
                    ih5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = ih5Var.a;
                    ad0 ad0Var222 = ih5Var.c;
                    imageReceiver222.d = i2;
                    F1 = fc7.F1(this.x.a.peer);
                    if (qi3.D(F1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    gu5 gu5Var222 = a;
                    ih5Var.a.b0(gu5Var222, null, (a2 != null || (y = fu5.z().y(a2.f)) == null) ? ad0Var222 : y, null, chat2222, 0);
                    ih5Var.b.b0(gu5Var222, "50_50_b", new ColorDrawable(p0c.v0(null, p0c.ch, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    pi5 pi5Var2222 = this.n0;
                    pi5Var2222.h = this.x.a;
                    pi5Var2222.c(z3);
                    if (ih5Var.getVisibility() == 0) {
                    }
                    af2 af2Var10222 = this.x;
                    boolean z17222 = af2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = af2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z9) {
                    }
                    if (jg5.s5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (jg5.s5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long F13 = fc7.F1(this.x.a.peer);
                if (qi3.D(F13)) {
                    str2 = moc.r(pk7.u1(k5.a(i2).a).Z1(Long.valueOf(F13)));
                } else {
                    TLRPC.Chat M02 = pk7.u1(k5.a(i2).a).M0(Long.valueOf(-F13));
                    str2 = M02 != null ? M02.title : str;
                }
                xxaVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        af2Var = this.x;
        af2Var2 = ze2Var.z;
        xxa xxaVar2 = this.M;
        if (af2Var != af2Var2) {
        }
        z4 = this.w;
        int i22 = this.L;
        if (z4) {
        }
        if (this.w) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z) {
        int v0;
        int i;
        int v02;
        pi5 pi5Var = this.n0;
        if (pi5Var == null) {
            return;
        }
        if (pi5Var.k) {
            v02 = p0c.v0(null, p0c.bh, false);
        } else {
            if (!pi5Var.e) {
                v0 = p0c.v0(null, p0c.Zg, false);
                i = -1;
                if (this.C0 != i) {
                    return;
                }
                ValueAnimator valueAnimator = this.E0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.E0.cancel();
                }
                if (!z) {
                    this.D0 = v0;
                    this.T.setColor(v0);
                    return;
                }
                int i2 = this.B0;
                int i3 = this.D0;
                this.C0 = i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.E0 = ofFloat;
                ofFloat.addUpdateListener(new ng5(this, i2, i, i3, v0, (byte) 1));
                this.E0.addListener(new qx0(this, i, v0, (byte) 2));
                this.E0.start();
                return;
            }
            v02 = p0c.v0(null, p0c.Zg, false);
        }
        i = v02;
        v0 = i;
        if (this.C0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - bm.M(6.0f);
        if ((this.F0 == i || i <= 0) && (this.G0 == measuredWidth || measuredWidth <= 0)) {
            return;
        }
        if (i != 0) {
            this.F0 = i;
        }
        if (measuredWidth != 0) {
            this.G0 = measuredWidth;
        }
        this.M.h(measuredWidth - i, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.J();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0164  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float size;
        int M;
        qg5 qg5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = jg5.q5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = bm.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        fd9 fd9Var = this.U;
        xxa xxaVar = this.M;
        if (z3) {
            xxaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            fd9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            xxaVar.animate().cancel();
            xxaVar.setScaleX(1.0f);
            xxaVar.setScaleY(1.0f);
            fd9Var.animate().cancel();
            fd9Var.setScaleX(1.0f);
            fd9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (jg5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - bm.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - bm.M(4.0f), TLObject.FLAG_30));
            } else if (jg5.q5) {
                super.onMeasure(vu8.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - bm.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (bm.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!jg5.r5 || this.e == null) && !jg5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - bm.M(344.0f);
            } else if (jg5.r5) {
                M = bm.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (bm.M(14.0f) << 1)) + (jg5.q5 ? -bm.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                qg5Var = this.e;
                if (qg5Var == null) {
                    f = qg5Var.getItemHeight() - bm.M(4.0f);
                    M2 = bm.M(4.0f);
                } else {
                    if (jg5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (jg5.q5 ? 3 : 2);
                    }
                    M2 = bm.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.V.getVisibility() != 0 ? f3 - bm.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.J / i4) * size;
            qg5Var = this.e;
            if (qg5Var == null) {
            }
            float f32 = f22 - M2;
            FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (this.V.getVisibility() != 0) {
            }
            l((int) M4);
            layoutParams22.width = (int) (M4 - (layoutParams22.leftMargin << 1));
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f32, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
        } else {
            this.w0 = 0.0f;
            super.onMeasure(i, i2);
        }
        int size2 = View.MeasureSpec.getSize(i2) + (View.MeasureSpec.getSize(i) << 16);
        if (this.N != size2) {
            this.N = size2;
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(120.0f), 0, fp2.p(-16777216, xw7.E1), Shader.TileMode.CLAMP));
        }
        xxaVar.setPivotX(0.0f);
        xxaVar.setPivotY(xxaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        ih5 ih5Var = this.b0;
        ih5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        ih5Var.r = f;
        ih5Var.s = (f - ih5Var.n) / 200.0f;
    }

    public void setPrimaryView(qg5 qg5Var) {
        if (this.c != qg5Var) {
            this.c = qg5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(og5 og5Var) {
        if (this.d != og5Var) {
            this.d = og5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(qg5 qg5Var) {
        if (this.e != qg5Var) {
            this.e = qg5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
