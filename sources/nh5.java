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
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nh5 extends FrameLayout implements li5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public lh7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final oe2 J;
    public int J0;
    public final og5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final bwa P;
    public int Q;
    public final vy0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final jh5 a;
    public final lc9 a0;
    public boolean b;
    public final ImageView b0;
    public ug5 c;
    public boolean c0;
    public sg5 d;
    public float d0;
    public ug5 e;
    public final mh5 e0;
    public boolean f;
    public ValueAnimator f0;
    public boolean g0;
    public boolean h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public boolean m0;
    public boolean n;
    public float n0;
    public final ImageReceiver o0;
    public final ArrayList p0;
    public mi5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public pe2 x;
    public final a63 x0;
    public final hi5 y;
    public final Drawable y0;
    public float z0;

    public nh5(hi5 hi5Var, oe2 oe2Var, og5 og5Var) {
        super(hi5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = oe2Var;
        int i = og5Var.a;
        this.O = i;
        a63 a63Var = new a63(hi5Var.getContext(), R.drawable.calls_video);
        this.x0 = a63Var;
        a63Var.a(true, false);
        float f = -nm.M(4.0f);
        float M = nm.M(6.0f);
        float M2 = nm.M(6.0f);
        a63Var.i = f;
        a63Var.j = M;
        a63Var.k = M2;
        a63Var.invalidateSelf();
        float O = nm.O(3.4f);
        a63Var.c.setStrokeWidth(O);
        a63Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = hi5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(nm.o());
        textPaint2.setTextSize(nm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = fj6.M0(2131742634, null);
        String M02 = fj6.M0(2131742631, null);
        int M3 = nm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(fj6.a0("VoipVideoNotAvailable", null, 2131742636, fj6.G(mk7.w1(i).r4.e1.f(), "Participants", new Object[0])), textPaint, nm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = fj6.M0(2131742632, null);
        jh5 jh5Var = new jh5(this, hi5Var.getContext(), oe2Var, hi5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, og5Var, M0, textPaint.measureText(M0));
        this.a = jh5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        dnf dnfVar = jh5Var.d;
        dnfVar.setScalingType(scalingType);
        this.y = hi5Var;
        this.K = og5Var;
        dnfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new kh5(this));
        TextureView textureView = jh5Var.e;
        if (textureView != null) {
            dnfVar.setBackgroundRenderer(textureView);
            if (!dnfVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        dnfVar.setAlpha(0.0f);
        addView(jh5Var);
        mh5 mh5Var = new mh5(this, getContext());
        this.e0 = mh5Var;
        addView(mh5Var);
        bwa bwaVar = new bwa(hi5Var.getContext());
        this.P = bwaVar;
        bwaVar.setTextSize(13);
        bwaVar.setTextColor(so2.p(-1, ex7.F3));
        bwaVar.setTypeface(nm.o());
        bwaVar.setFullTextMaxLines(1);
        bwaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(hi5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(bwaVar, euh.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, euh.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setColor(yle.v0(null, yle.Zg, false));
        frameLayout.setClipChildren(false);
        lc9 lc9Var = new lc9(hi5Var.getContext());
        this.a0 = lc9Var;
        addView(lc9Var, euh.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(hi5Var.getContext());
        this.b0 = imageView;
        addView(imageView, euh.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        imageView.setImageDrawable(hi5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = nm.M(19.0f);
        int p = so2.p(-1, 100);
        qw9 h0 = yle.h0(M4, M4, M4, M4, 0, p, p);
        vy0 vy0Var = new vy0((byte) 4, hi5Var.getContext(), this);
        this.R = vy0Var;
        vy0Var.setText(fj6.M0(2131742630, null));
        vy0Var.setTextSize(1, 15.0f);
        vy0Var.setTypeface(nm.o());
        vy0Var.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        vy0Var.setTextColor(-1);
        vy0Var.setBackground(h0);
        vy0Var.setGravity(17);
        vy0Var.setOnClickListener(new t35(this, (byte) 3));
        addView(vy0Var, euh.e(-2, 38, 51));
    }

    public static nh5 c(ArrayList arrayList, ye5 ye5Var, ug5 ug5Var, sg5 sg5Var, ug5 ug5Var2, pe2 pe2Var, oe2 oe2Var, og5 og5Var) {
        nh5 nh5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                nh5Var = null;
                break;
            }
            if (pe2Var.equals(((nh5) arrayList.get(i)).x)) {
                nh5Var = (nh5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (nh5Var == null) {
            nh5Var = new nh5(ye5Var, oe2Var, og5Var);
        }
        if (ug5Var != null) {
            nh5Var.setPrimaryView(ug5Var);
        }
        if (sg5Var != null) {
            nh5Var.setSecondaryView(sg5Var);
        }
        if (ug5Var2 != null) {
            nh5Var.setTabletGridView(ug5Var2);
        }
        return nh5Var;
    }

    @Override // li5
    public final void a() {
        invalidate();
        k(true);
        mh5 mh5Var = this.e0;
        if (mh5Var.getVisibility() == 0) {
            mh5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.S = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                pe2 pe2Var = this.x;
                sharedInstance.removeRemoteSink(pe2Var.a, pe2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        if (this.t0 == null) {
            HashMap hashMap = this.J.h;
            pe2 pe2Var = this.x;
            boolean z = pe2Var.b;
            u3c u3cVar = pe2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long G1 = dc7.G1(this.x.a.peer);
                pe2 pe2Var2 = this.x;
                boolean z2 = pe2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && pe2Var2.b) {
                    imageReceiver.e0(new bp7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (G1 > 0) {
                    k2d b2 = mk7.w1(i).b2(Long.valueOf(G1));
                    au5 l = au5.l(i, 1, b2);
                    int c = b2 != null ? sd0.c(b2.id) : so2.f(0.2f, -16777216, -1);
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{so2.f(0.2f, c, -16777216), so2.f(0.4f, c, -16777216)}), null, b2, 0);
                    return;
                }
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-G1));
                au5 a = au5.a(1, O0);
                int c2 = O0 != null ? sd0.c(O0.id) : so2.f(0.2f, -16777216, -1);
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{so2.f(0.2f, c2, -16777216), so2.f(0.4f, c2, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        hi5 hi5Var = this.y;
        jh5 jh5Var = this.a;
        if (z) {
            float y = (jh5Var.getY() + jh5Var.getMeasuredHeight()) - jh5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            lc9 lc9Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - hi5Var.n);
                lc9Var.setAlpha(1.0f - hi5Var.n);
            } else if (this.b || this.r) {
                if (!og5.t5 && !og5.u5) {
                    measuredHeight = y69.d(1.0f, hi5Var.d0, nm.M(90.0f) * hi5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                lc9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - hi5Var.c);
                lc9Var.setAlpha(1.0f - hi5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                lc9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            bwa bwaVar = this.P;
            if (z3 || this.r) {
                bwaVar.setFullAlpha(hi5Var.c);
            } else {
                bwaVar.setFullAlpha(0.0f);
            }
            lc9Var.setTranslationX(frameLayout.getX());
            lc9Var.setTranslationY(measuredHeight - nm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((jh5Var.getMeasuredWidth() - (jh5Var.S * 2.0f)) - nm.M(32.0f));
                imageView.setTranslationY(measuredHeight - nm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - hi5Var.c, 1.0f - hi5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : nm.M(6.0f) * hi5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            mi5 mi5Var = this.q0;
            if (mi5Var != null) {
                boolean z4 = mi5Var.e;
                float f = this.V;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.V = f2;
                        if (f2 > 1.0f) {
                            this.V = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.V = f3;
                    if (f3 < 0.0f) {
                        this.V = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.V;
            float f5 = (1.0f - hi5Var.n) * (1.0f - hi5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / nm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(jh5Var.getX() + jh5Var.S, jh5Var.getY() + jh5Var.R, (jh5Var.getX() + jh5Var.getMeasuredWidth()) - jh5Var.S, (jh5Var.getY() + jh5Var.getMeasuredHeight()) - jh5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = jh5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.r0 || (view != this.a && view != this.e0)) {
            return super.drawChild(canvas, view, j);
        }
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / nm.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.s0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        mi5 mi5Var = this.q0;
        if (mi5Var != null) {
            this.K.k4.add(mi5Var);
            this.q0.b();
            mi5 mi5Var2 = this.q0;
            mi5Var2.c = null;
            mi5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        t15 t15Var = new t15((Object) this, (byte) 11);
        ale aleVar = this.a.d.c;
        synchronized (aleVar.c) {
            try {
                c1 c1Var = aleVar.d;
                if (c1Var != null) {
                    c1Var.post(new lkf(aleVar, t15Var, (byte) 0));
                }
            } catch (Exception e) {
                ug4.g(e, true);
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
        long G1 = dc7.G1(this.x.a.peer);
        boolean D = gj3.D(G1);
        int i = t9f.w0;
        return D ? faf.r(mk7.w1(j5.a(i).a).b2(Long.valueOf(G1))) : mk7.w1(j5.a(i).a).O0(Long.valueOf(-G1)).title;
    }

    public ug5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.U = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.h0 == f && this.i0 == f2 && this.j0 == f3 && this.k0 == f4 && this.l0 == f5) {
            return;
        }
        this.m0 = z;
        this.h0 = f;
        this.i0 = f2;
        this.j0 = f3;
        this.k0 = f4;
        this.l0 = f5;
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (!this.T) {
            this.a.invalidate();
        }
        ug5 ug5Var = this.c;
        if (ug5Var != null) {
            ug5Var.invalidate();
            og5 og5Var = this.K;
            if (og5Var.L4 == this.c) {
                og5Var.b.invalidate();
            }
        }
        sg5 sg5Var = this.d;
        if (sg5Var != null) {
            sg5Var.invalidate();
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
    /* JADX WARN: Removed duplicated region for block: B:129:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x049c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /* JADX WARN: Type inference failed for: r4v19, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        mi5 mi5Var;
        boolean z2;
        boolean z3;
        pe2 pe2Var;
        pe2 pe2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        pe2 pe2Var3;
        boolean z7;
        dnf dnfVar;
        boolean E;
        mh5 mh5Var;
        long G1;
        au5 a;
        au5 a2;
        bxb bxbVar;
        boolean z8;
        Drawable y;
        v3c v3cVar;
        boolean z9;
        v3c v3cVar2;
        ValueAnimator valueAnimator;
        pe2 pe2Var4;
        ug5 ug5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((ug5Var = this.c) != null || this.d != null || this.e != null)) {
            if (ug5Var != null) {
                this.x = ug5Var.getParticipant();
            } else {
                ug5 ug5Var2 = this.e;
                if (ug5Var2 != null) {
                    this.x = ug5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        lc9 lc9Var = this.a0;
        oe2 oe2Var = this.J;
        hi5 hi5Var = this.y;
        jh5 jh5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (og5.v5 || (pe2Var4 = this.x) == null || (this.d == null && (!oe2.E(pe2Var4.a, pe2Var4.b, oe2Var) || (!oe2Var.x && this.x != oe2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = apa.o() <= 0;
                    if (jh5Var.f0 == null && z11) {
                        if (z12) {
                            hi5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new yx((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (hi5Var.s) {
                            lh7 lh7Var = this.D0;
                            if (lh7Var != null) {
                                nm.r(lh7Var);
                                this.D0 = null;
                            }
                            lh7 lh7Var2 = new lh7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = lh7Var2;
                            nm.h3(lh7Var2);
                        } else {
                            if (z12) {
                                hi5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            hi5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        pe2 pe2Var5 = this.x;
                        sharedInstance.removeRemoteSink(pe2Var5.a, pe2Var5.b);
                    }
                    invalidate();
                    ValueAnimator valueAnimator2 = this.f0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.removeAllListeners();
                        this.f0.cancel();
                    }
                }
            }
        } else {
            if (VoIPService.getSharedInstance() == null) {
                return;
            }
            ug5 ug5Var3 = this.c;
            if (ug5Var3 != null || this.d != null || this.e != null || this.b) {
                if (ug5Var3 != null) {
                    this.x = ug5Var3.getParticipant();
                } else {
                    sg5 sg5Var = this.d;
                    if (sg5Var != null) {
                        this.x = sg5Var.getVideoParticipant();
                    } else {
                        ug5 ug5Var4 = this.e;
                        if (ug5Var4 != null) {
                            this.x = ug5Var4.getParticipant();
                        }
                    }
                }
                pe2 pe2Var6 = this.x;
                u3c u3cVar = pe2Var6.a;
                boolean z13 = !u3cVar.self ? !((oe2Var.x || pe2Var6 == oe2Var.z) && oe2.E(u3cVar, pe2Var6.b, oe2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    pe2 pe2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(pe2Var7.a, pe2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        pe2 pe2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(pe2Var8.a, pe2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                og5 og5Var = this.K;
                if (og5Var.k4.size() > 0) {
                    mi5Var = (mi5) sh4.n(1, og5Var.k4);
                    this.q0 = mi5Var;
                } else {
                    mi5Var = new mi5();
                    this.q0 = mi5Var;
                }
                mi5Var.g = this;
                mi5Var.c = lc9Var;
                mi5Var.c(false);
                k(false);
                lh7 lh7Var3 = this.D0;
                if (lh7Var3 != null) {
                    nm.r(lh7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    hi5Var.addView(this, euh.e(46, 46, 51));
                    hi5Var.L.add(this);
                    long G12 = dc7.G1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = hi5Var.x;
                    longSparseIntArray.put(G12, longSparseIntArray.get(G12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (jh5Var.f0 != null || this.d == null || this.c != null || jh5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new lh5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                pe2Var = this.x;
                pe2Var2 = oe2Var.z;
                bwa bwaVar = this.P;
                if (pe2Var != pe2Var2) {
                    if (bwaVar.getVisibility() != 4) {
                        bwaVar.setVisibility(4);
                        lc9Var.setVisibility(4);
                    }
                } else if (bwaVar.getVisibility() != 0) {
                    bwaVar.setVisibility(0);
                    lc9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = og5.u5 && (!hi5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        sg5 sg5Var2 = this.d;
                        if (sg5Var2 == null || this.c != null || hi5Var.b) {
                            if (!this.h) {
                                if (sg5Var2 == null || this.c != null) {
                                    ug5 ug5Var5 = this.e;
                                    if (ug5Var5 == null || !z14) {
                                        ug5 ug5Var6 = this.c;
                                        if ((ug5Var6 == null || sg5Var2 != null) && this.n) {
                                            if (ug5Var6 != null) {
                                                i = nm.M(80.0f);
                                            }
                                        } else if (ug5Var6 != null) {
                                            f = ug5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = nm.M(46.0f);
                                        }
                                    } else {
                                        float f2 = ug5Var5.a;
                                        z6 = ug5Var5.b.e.size();
                                        z5 = true;
                                        f = f2;
                                    }
                                    i = -1;
                                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                    if (i != 0 && (marginLayoutParams.height != i || z2 || this.L != z5 || ((z5 && this.M != f) || z6))) {
                                        marginLayoutParams.height = i;
                                        if (z5) {
                                            i = -1;
                                        }
                                        marginLayoutParams.width = i;
                                        this.L = z5;
                                        this.M = f;
                                        this.U = true;
                                        if (z3) {
                                            jh5Var.requestLayout();
                                        } else {
                                            jh5Var.a();
                                            this.s = true;
                                        }
                                        nm.h3(new s45(this, (byte) 15));
                                        hi5Var.requestLayout();
                                        invalidate();
                                    }
                                    pe2Var3 = this.x;
                                    if (pe2Var3.a.self || pe2Var3.b || VoIPService.getSharedInstance() == null) {
                                        dnf dnfVar2 = jh5Var.d;
                                        dnf dnfVar3 = jh5Var.d;
                                        dnfVar2.setMirror(false);
                                        dnfVar3.setRotateTextureWithScreen(true);
                                        dnfVar3.setUseCameraRotation(false);
                                    } else {
                                        dnf dnfVar4 = jh5Var.d;
                                        dnf dnfVar5 = jh5Var.d;
                                        dnfVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        dnfVar5.setRotateTextureWithScreen(true);
                                        dnfVar5.setUseCameraRotation(true);
                                    }
                                    z7 = jh5Var.a;
                                    dnfVar = jh5Var.d;
                                    if (!z7) {
                                        ((WindowManager) jh5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        dnfVar.setMaxTextureSize(0);
                                    } else {
                                        dnfVar.setMaxTextureSize(720);
                                    }
                                    pe2 pe2Var9 = this.x;
                                    E = oe2.E(pe2Var9.a, pe2Var9.b, oe2Var);
                                    mh5Var = this.e0;
                                    if (E || !(oe2Var.x || this.x == oe2Var.z)) {
                                        ImageReceiver imageReceiver = mh5Var.a;
                                        sd0 sd0Var = mh5Var.c;
                                        imageReceiver.d = i2;
                                        G1 = dc7.G1(this.x.a.peer);
                                        if (gj3.D(G1)) {
                                            bxb O0 = mk7.w1(j5.a(t9f.w0).a).O0(Long.valueOf(-G1));
                                            sd0Var.o(O0);
                                            a = au5.a(0, O0);
                                            a2 = au5.a(1, O0);
                                            bxbVar = O0;
                                        } else {
                                            k2d b22 = mk7.w1(j5.a(i2).a).b2(Long.valueOf(G1));
                                            sd0Var.p(b22);
                                            a = au5.l(i2, 0, b22);
                                            a2 = au5.l(i2, 1, b22);
                                            bxbVar = b22;
                                        }
                                        bxb bxbVar2 = bxbVar;
                                        au5 au5Var = a;
                                        mh5Var.a.b0(au5Var, null, (a2 != null || (y = zt5.z().y(a2.f)) == null) ? sd0Var : y, null, bxbVar2, 0);
                                        mh5Var.b.b0(au5Var, "50_50_b", new ColorDrawable(yle.v0(null, yle.ch, false)), null, bxbVar2, 0);
                                        z8 = false;
                                    } else {
                                        z8 = true;
                                    }
                                    boolean z15 = (z3 || this.d == null || this.b || z8) ? false : true;
                                    if (z8 != this.c0 && !z15) {
                                        this.c0 = z8;
                                        valueAnimator = this.f0;
                                        if (valueAnimator != null) {
                                            valueAnimator.removeAllListeners();
                                            this.f0.cancel();
                                        }
                                        boolean z16 = this.c0;
                                        if (z3) {
                                            this.d0 = z16 ? 0.0f : 1.0f;
                                            mh5Var.setVisibility(z16 ? 8 : 0);
                                            mh5Var.setAlpha(this.d0);
                                            jh5Var.invalidate();
                                        } else {
                                            if (!z16 && mh5Var.getVisibility() != 0) {
                                                mh5Var.setVisibility(0);
                                                mh5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new ih5(this, b2));
                                            this.f0.addListener(new lh5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            mh5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(dnfVar, this.x.b);
                                    }
                                    mi5 mi5Var2 = this.q0;
                                    mi5Var2.h = this.x.a;
                                    mi5Var2.c(z3);
                                    if (mh5Var.getVisibility() == 0) {
                                        mh5Var.a(true);
                                    }
                                    pe2 pe2Var10 = this.x;
                                    boolean z17 = pe2Var10.b;
                                    u3c u3cVar2 = pe2Var10.a;
                                    z9 = z17 ? !((v3cVar = u3cVar2.video) == null || !v3cVar.paused) : !((v3cVar2 = u3cVar2.presentation) == null || !v3cVar2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        dnfVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        jh5Var.invalidate();
                                    }
                                    if (og5.v5 && this.c0) {
                                        if (!dnfVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(dnfVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            pe2 pe2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(pe2Var11.a, pe2Var11.b, dnfVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            pe2 pe2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(pe2Var12.a, pe2Var12.b, dnfVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                pe2 pe2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(pe2Var13.a, pe2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                pe2 pe2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(pe2Var14.a, pe2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (og5.v5 && dnfVar.c.S) {
                                            f();
                                            ale aleVar = dnfVar.c;
                                            aleVar.a = false;
                                            aleVar.S = false;
                                            dnfVar.setAlpha(0.0f);
                                            jh5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = nm.M(80.0f);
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
                                    this.L = z5;
                                    this.M = f;
                                    this.U = true;
                                    if (z3) {
                                    }
                                    nm.h3(new s45(this, (byte) 15));
                                    hi5Var.requestLayout();
                                    invalidate();
                                }
                                pe2Var3 = this.x;
                                if (pe2Var3.a.self) {
                                }
                                dnf dnfVar22 = jh5Var.d;
                                dnf dnfVar32 = jh5Var.d;
                                dnfVar22.setMirror(false);
                                dnfVar32.setRotateTextureWithScreen(true);
                                dnfVar32.setUseCameraRotation(false);
                                z7 = jh5Var.a;
                                dnfVar = jh5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                pe2 pe2Var92 = this.x;
                                E = oe2.E(pe2Var92.a, pe2Var92.b, oe2Var);
                                mh5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = mh5Var.a;
                                sd0 sd0Var2 = mh5Var.c;
                                imageReceiver2.d = i2;
                                G1 = dc7.G1(this.x.a.peer);
                                if (gj3.D(G1)) {
                                }
                                bxb bxbVar22 = bxbVar;
                                au5 au5Var2 = a;
                                mh5Var.a.b0(au5Var2, null, (a2 != null || (y = zt5.z().y(a2.f)) == null) ? sd0Var2 : y, null, bxbVar22, 0);
                                mh5Var.b.b0(au5Var2, "50_50_b", new ColorDrawable(yle.v0(null, yle.ch, false)), null, bxbVar22, 0);
                                z8 = false;
                                if (z3) {
                                }
                                if (z8 != this.c0) {
                                    this.c0 = z8;
                                    valueAnimator = this.f0;
                                    if (valueAnimator != null) {
                                    }
                                    boolean z162 = this.c0;
                                    if (z3) {
                                    }
                                    if (this.c0) {
                                    }
                                }
                                if (this.x.a.self) {
                                    VoIPService.getSharedInstance().setLocalSink(dnfVar, this.x.b);
                                }
                                mi5 mi5Var22 = this.q0;
                                mi5Var22.h = this.x.a;
                                mi5Var22.c(z3);
                                if (mh5Var.getVisibility() == 0) {
                                }
                                pe2 pe2Var102 = this.x;
                                boolean z172 = pe2Var102.b;
                                u3c u3cVar22 = pe2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (og5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (og5.v5) {
                                    f();
                                    ale aleVar2 = dnfVar.c;
                                    aleVar2.a = false;
                                    aleVar2.S = false;
                                    dnfVar.setAlpha(0.0f);
                                    jh5Var.e.setAlpha(0.0f);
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
                        pe2Var3 = this.x;
                        if (pe2Var3.a.self) {
                        }
                        dnf dnfVar222 = jh5Var.d;
                        dnf dnfVar322 = jh5Var.d;
                        dnfVar222.setMirror(false);
                        dnfVar322.setRotateTextureWithScreen(true);
                        dnfVar322.setUseCameraRotation(false);
                        z7 = jh5Var.a;
                        dnfVar = jh5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        pe2 pe2Var922 = this.x;
                        E = oe2.E(pe2Var922.a, pe2Var922.b, oe2Var);
                        mh5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = mh5Var.a;
                        sd0 sd0Var22 = mh5Var.c;
                        imageReceiver22.d = i2;
                        G1 = dc7.G1(this.x.a.peer);
                        if (gj3.D(G1)) {
                        }
                        bxb bxbVar222 = bxbVar;
                        au5 au5Var22 = a;
                        mh5Var.a.b0(au5Var22, null, (a2 != null || (y = zt5.z().y(a2.f)) == null) ? sd0Var22 : y, null, bxbVar222, 0);
                        mh5Var.b.b0(au5Var22, "50_50_b", new ColorDrawable(yle.v0(null, yle.ch, false)), null, bxbVar222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        mi5 mi5Var222 = this.q0;
                        mi5Var222.h = this.x.a;
                        mi5Var222.c(z3);
                        if (mh5Var.getVisibility() == 0) {
                        }
                        pe2 pe2Var1022 = this.x;
                        boolean z1722 = pe2Var1022.b;
                        u3c u3cVar222 = pe2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (og5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (og5.v5) {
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
                    pe2Var3 = this.x;
                    if (pe2Var3.a.self) {
                    }
                    dnf dnfVar2222 = jh5Var.d;
                    dnf dnfVar3222 = jh5Var.d;
                    dnfVar2222.setMirror(false);
                    dnfVar3222.setRotateTextureWithScreen(true);
                    dnfVar3222.setUseCameraRotation(false);
                    z7 = jh5Var.a;
                    dnfVar = jh5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    pe2 pe2Var9222 = this.x;
                    E = oe2.E(pe2Var9222.a, pe2Var9222.b, oe2Var);
                    mh5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = mh5Var.a;
                    sd0 sd0Var222 = mh5Var.c;
                    imageReceiver222.d = i2;
                    G1 = dc7.G1(this.x.a.peer);
                    if (gj3.D(G1)) {
                    }
                    bxb bxbVar2222 = bxbVar;
                    au5 au5Var222 = a;
                    mh5Var.a.b0(au5Var222, null, (a2 != null || (y = zt5.z().y(a2.f)) == null) ? sd0Var222 : y, null, bxbVar2222, 0);
                    mh5Var.b.b0(au5Var222, "50_50_b", new ColorDrawable(yle.v0(null, yle.ch, false)), null, bxbVar2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    mi5 mi5Var2222 = this.q0;
                    mi5Var2222.h = this.x.a;
                    mi5Var2222.c(z3);
                    if (mh5Var.getVisibility() == 0) {
                    }
                    pe2 pe2Var10222 = this.x;
                    boolean z17222 = pe2Var10222.b;
                    u3c u3cVar2222 = pe2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (og5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (og5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long G13 = dc7.G1(this.x.a.peer);
                if (gj3.D(G13)) {
                    str2 = faf.r(mk7.w1(j5.a(i2).a).b2(Long.valueOf(G13)));
                } else {
                    bxb O02 = mk7.w1(j5.a(i2).a).O0(Long.valueOf(-G13));
                    str2 = O02 != null ? O02.title : str;
                }
                bwaVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        pe2Var = this.x;
        pe2Var2 = oe2Var.z;
        bwa bwaVar2 = this.P;
        if (pe2Var != pe2Var2) {
        }
        z4 = this.w;
        int i22 = this.O;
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
        mi5 mi5Var = this.q0;
        if (mi5Var == null) {
            return;
        }
        if (mi5Var.k) {
            v02 = yle.v0(null, yle.bh, false);
        } else {
            if (!mi5Var.e) {
                v0 = yle.v0(null, yle.Zg, false);
                i = -1;
                if (this.F0 != i) {
                    return;
                }
                ValueAnimator valueAnimator = this.H0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.H0.cancel();
                }
                if (!z) {
                    this.G0 = v0;
                    this.W.setColor(v0);
                    return;
                }
                int i2 = this.E0;
                int i3 = this.G0;
                this.F0 = i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H0 = ofFloat;
                ofFloat.addUpdateListener(new rg5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new cy0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = yle.v0(null, yle.Zg, false);
        }
        i = v02;
        v0 = i;
        if (this.F0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - nm.M(6.0f);
        if ((this.I0 == i || i <= 0) && (this.J0 == measuredWidth || measuredWidth <= 0)) {
            return;
        }
        if (i != 0) {
            this.I0 = i;
        }
        if (measuredWidth != 0) {
            this.J0 = measuredWidth;
        }
        this.P.h(measuredWidth - i, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0.J();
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
        ug5 ug5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = og5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = nm.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        lc9 lc9Var = this.a0;
        bwa bwaVar = this.P;
        if (z3) {
            bwaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            lc9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            bwaVar.animate().cancel();
            bwaVar.setScaleX(1.0f);
            bwaVar.setScaleY(1.0f);
            lc9Var.animate().cancel();
            lc9Var.setScaleX(1.0f);
            lc9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (og5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - nm.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - nm.M(4.0f), TLObject.FLAG_30));
            } else if (og5.t5) {
                super.onMeasure(nu8.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - nm.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.z0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (nm.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.L) {
            this.z0 = 1.0f;
            int i4 = 6;
            if ((!og5.u5 || this.e == null) && !og5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - nm.M(344.0f);
            } else if (og5.u5) {
                M = nm.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (nm.M(14.0f) << 1)) + (og5.t5 ? -nm.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                ug5Var = this.e;
                if (ug5Var == null) {
                    f = ug5Var.getItemHeight() - nm.M(4.0f);
                    M2 = nm.M(4.0f);
                } else {
                    if (og5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (og5.t5 ? 3 : 2);
                    }
                    M2 = nm.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.b0.getVisibility() != 0 ? f3 - nm.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.M / i4) * size;
            ug5Var = this.e;
            if (ug5Var == null) {
            }
            float f32 = f22 - M2;
            FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (this.b0.getVisibility() != 0) {
            }
            l((int) M4);
            layoutParams22.width = (int) (M4 - (layoutParams22.leftMargin << 1));
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f32, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
        } else {
            this.z0 = 0.0f;
            super.onMeasure(i, i2);
        }
        int size2 = View.MeasureSpec.getSize(i2) + (View.MeasureSpec.getSize(i) << 16);
        if (this.Q != size2) {
            this.Q = size2;
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(120.0f), 0, so2.p(-16777216, ex7.E1), Shader.TileMode.CLAMP));
        }
        bwaVar.setPivotX(0.0f);
        bwaVar.setPivotY(bwaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        mh5 mh5Var = this.e0;
        mh5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        mh5Var.r = f;
        mh5Var.s = (f - mh5Var.n) / 200.0f;
    }

    public void setPrimaryView(ug5 ug5Var) {
        if (this.c != ug5Var) {
            this.c = ug5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(sg5 sg5Var) {
        if (this.d != sg5Var) {
            this.d = sg5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(ug5 ug5Var) {
        if (this.e != ug5Var) {
            this.e = ug5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
