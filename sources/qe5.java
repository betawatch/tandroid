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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qe5 extends FrameLayout implements mf5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public kd7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final ed2 J;
    public int J0;
    public final rd5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final kpa P;
    public int Q;
    public final ky0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final me5 a;
    public final d79 a0;
    public boolean b;
    public final ImageView b0;
    public xd5 c;
    public boolean c0;
    public vd5 d;
    public float d0;
    public xd5 e;
    public final pe5 e0;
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
    public nf5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public fd2 x;
    public final l43 x0;
    public final jf5 y;
    public final Drawable y0;
    public float z0;

    public qe5(jf5 jf5Var, ed2 ed2Var, rd5 rd5Var) {
        super(jf5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = ed2Var;
        int i = rd5Var.a;
        this.O = i;
        l43 l43Var = new l43(jf5Var.getContext(), R.drawable.calls_video);
        this.x0 = l43Var;
        l43Var.a(true, false);
        float f = -pm.M(4.0f);
        float M = pm.M(6.0f);
        float M2 = pm.M(6.0f);
        l43Var.i = f;
        l43Var.j = M;
        l43Var.k = M2;
        l43Var.invalidateSelf();
        float O = pm.O(3.4f);
        l43Var.c.setStrokeWidth(O);
        l43Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = jf5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(pm.o());
        textPaint2.setTextSize(pm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = rf6.M0(2131742632, null);
        String M02 = rf6.M0(2131742629, null);
        int M3 = pm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(rf6.a0("VoipVideoNotAvailable", null, 2131742634, rf6.G(gg7.w1(i).r4.e1.f(), "Participants", new Object[0])), textPaint, pm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = rf6.M0(2131742630, null);
        me5 me5Var = new me5(this, jf5Var.getContext(), ed2Var, jf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, rd5Var, M0, textPaint.measureText(M0));
        this.a = me5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        gvf gvfVar = me5Var.d;
        gvfVar.setScalingType(scalingType);
        this.y = jf5Var;
        this.K = rd5Var;
        gvfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ne5(this));
        TextureView textureView = me5Var.e;
        if (textureView != null) {
            gvfVar.setBackgroundRenderer(textureView);
            if (!gvfVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        gvfVar.setAlpha(0.0f);
        addView(me5Var);
        pe5 pe5Var = new pe5(this, getContext());
        this.e0 = pe5Var;
        addView(pe5Var);
        kpa kpaVar = new kpa(jf5Var.getContext());
        this.P = kpaVar;
        kpaVar.setTextSize(13);
        kpaVar.setTextColor(en2.p(-1, ws7.F3));
        kpaVar.setTypeface(pm.o());
        kpaVar.setFullTextMaxLines(1);
        kpaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(jf5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(kpaVar, g2i.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, g2i.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setColor(ave.v0(null, ave.Zg, false));
        frameLayout.setClipChildren(false);
        d79 d79Var = new d79(jf5Var.getContext());
        this.a0 = d79Var;
        addView(d79Var, g2i.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(jf5Var.getContext());
        this.b0 = imageView;
        addView(imageView, g2i.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        imageView.setImageDrawable(jf5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = pm.M(19.0f);
        int p = en2.p(-1, 100);
        rq9 h0 = ave.h0(M4, M4, M4, M4, 0, p, p);
        ky0 ky0Var = new ky0((byte) 4, jf5Var.getContext(), this);
        this.R = ky0Var;
        ky0Var.setText(rf6.M0(2131742628, null));
        ky0Var.setTextSize(1, 15.0f);
        ky0Var.setTypeface(pm.o());
        ky0Var.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
        ky0Var.setTextColor(-1);
        ky0Var.setBackground(h0);
        ky0Var.setGravity(17);
        ky0Var.setOnClickListener(new c15(this, (byte) 3));
        addView(ky0Var, g2i.e(-2, 38, 51));
    }

    public static qe5 c(ArrayList arrayList, dc5 dc5Var, xd5 xd5Var, vd5 vd5Var, xd5 xd5Var2, fd2 fd2Var, ed2 ed2Var, rd5 rd5Var) {
        qe5 qe5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                qe5Var = null;
                break;
            }
            if (fd2Var.equals(((qe5) arrayList.get(i)).x)) {
                qe5Var = (qe5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (qe5Var == null) {
            qe5Var = new qe5(dc5Var, ed2Var, rd5Var);
        }
        if (xd5Var != null) {
            qe5Var.setPrimaryView(xd5Var);
        }
        if (vd5Var != null) {
            qe5Var.setSecondaryView(vd5Var);
        }
        if (xd5Var2 != null) {
            qe5Var.setTabletGridView(xd5Var2);
        }
        return qe5Var;
    }

    @Override // mf5
    public final void a() {
        invalidate();
        k(true);
        pe5 pe5Var = this.e0;
        if (pe5Var.getVisibility() == 0) {
            pe5Var.a(true);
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
                fd2 fd2Var = this.x;
                sharedInstance.removeRemoteSink(fd2Var.a, fd2Var.b);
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
            fd2 fd2Var = this.x;
            boolean z = fd2Var.b;
            xyb xybVar = fd2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? xybVar.presentationEndpoint : xybVar.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long G1 = z77.G1(this.x.a.peer);
                fd2 fd2Var2 = this.x;
                boolean z2 = fd2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && fd2Var2.b) {
                    imageReceiver.e0(new vk7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (G1 > 0) {
                    s8d b2 = gg7.w1(i).b2(Long.valueOf(G1));
                    tq5 l = tq5.l(i, 1, b2);
                    int c = b2 != null ? nd0.c(b2.id) : en2.f(0.2f, -16777216, -1);
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, c, -16777216), en2.f(0.4f, c, -16777216)}), null, b2, 0);
                    return;
                }
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-G1));
                tq5 a = tq5.a(1, O0);
                int c2 = O0 != null ? nd0.c(O0.id) : en2.f(0.2f, -16777216, -1);
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, c2, -16777216), en2.f(0.4f, c2, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        jf5 jf5Var = this.y;
        me5 me5Var = this.a;
        if (z) {
            float y = (me5Var.getY() + me5Var.getMeasuredHeight()) - me5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            d79 d79Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - jf5Var.n);
                d79Var.setAlpha(1.0f - jf5Var.n);
            } else if (this.b || this.r) {
                if (!rd5.t5 && !rd5.u5) {
                    measuredHeight = dd8.u(1.0f, jf5Var.d0, pm.M(90.0f) * jf5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                d79Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - jf5Var.c);
                d79Var.setAlpha(1.0f - jf5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                d79Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            kpa kpaVar = this.P;
            if (z3 || this.r) {
                kpaVar.setFullAlpha(jf5Var.c);
            } else {
                kpaVar.setFullAlpha(0.0f);
            }
            d79Var.setTranslationX(frameLayout.getX());
            d79Var.setTranslationY(measuredHeight - pm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((me5Var.getMeasuredWidth() - (me5Var.S * 2.0f)) - pm.M(32.0f));
                imageView.setTranslationY(measuredHeight - pm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - jf5Var.c, 1.0f - jf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : pm.M(6.0f) * jf5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            nf5 nf5Var = this.q0;
            if (nf5Var != null) {
                boolean z4 = nf5Var.e;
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
            float f5 = (1.0f - jf5Var.n) * (1.0f - jf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / pm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(me5Var.getX() + me5Var.S, me5Var.getY() + me5Var.R, (me5Var.getX() + me5Var.getMeasuredWidth()) - me5Var.S, (me5Var.getY() + me5Var.getMeasuredHeight()) - me5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = me5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / pm.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.s0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        nf5 nf5Var = this.q0;
        if (nf5Var != null) {
            this.K.k4.add(nf5Var);
            this.q0.b();
            nf5 nf5Var2 = this.q0;
            nf5Var2.c = null;
            nf5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        dz4 dz4Var = new dz4((Object) this, (byte) 11);
        cue cueVar = this.a.d.c;
        synchronized (cueVar.c) {
            try {
                c1 c1Var = cueVar.d;
                if (c1Var != null) {
                    c1Var.post(new psf(cueVar, dz4Var, (byte) 0));
                }
            } catch (Exception e) {
                qe4.g(e, true);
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
        long G1 = z77.G1(this.x.a.peer);
        boolean D = nth.D(G1);
        int i = zhf.w0;
        return D ? iif.r(gg7.w1(l5.a(i).a).b2(Long.valueOf(G1))) : gg7.w1(l5.a(i).a).O0(Long.valueOf(-G1)).title;
    }

    public xd5 getPrimaryView() {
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
        xd5 xd5Var = this.c;
        if (xd5Var != null) {
            xd5Var.invalidate();
            rd5 rd5Var = this.K;
            if (rd5Var.L4 == this.c) {
                rd5Var.b.invalidate();
            }
        }
        vd5 vd5Var = this.d;
        if (vd5Var != null) {
            vd5Var.invalidate();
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
        nf5 nf5Var;
        boolean z2;
        boolean z3;
        fd2 fd2Var;
        fd2 fd2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        fd2 fd2Var3;
        boolean z7;
        gvf gvfVar;
        boolean E;
        pe5 pe5Var;
        long G1;
        tq5 a;
        tq5 a2;
        iqb iqbVar;
        boolean z8;
        Drawable y;
        yyb yybVar;
        boolean z9;
        yyb yybVar2;
        ValueAnimator valueAnimator;
        fd2 fd2Var4;
        xd5 xd5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((xd5Var = this.c) != null || this.d != null || this.e != null)) {
            if (xd5Var != null) {
                this.x = xd5Var.getParticipant();
            } else {
                xd5 xd5Var2 = this.e;
                if (xd5Var2 != null) {
                    this.x = xd5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        d79 d79Var = this.a0;
        ed2 ed2Var = this.J;
        jf5 jf5Var = this.y;
        me5 me5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (rd5.v5 || (fd2Var4 = this.x) == null || (this.d == null && (!ed2.E(fd2Var4.a, fd2Var4.b, ed2Var) || (!ed2Var.x && this.x != ed2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = oia.o() <= 0;
                    if (me5Var.f0 == null && z11) {
                        if (z12) {
                            jf5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ux((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (jf5Var.s) {
                            kd7 kd7Var = this.D0;
                            if (kd7Var != null) {
                                pm.r(kd7Var);
                                this.D0 = null;
                            }
                            kd7 kd7Var2 = new kd7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = kd7Var2;
                            pm.h3(kd7Var2);
                        } else {
                            if (z12) {
                                jf5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            jf5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        fd2 fd2Var5 = this.x;
                        sharedInstance.removeRemoteSink(fd2Var5.a, fd2Var5.b);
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
            xd5 xd5Var3 = this.c;
            if (xd5Var3 != null || this.d != null || this.e != null || this.b) {
                if (xd5Var3 != null) {
                    this.x = xd5Var3.getParticipant();
                } else {
                    vd5 vd5Var = this.d;
                    if (vd5Var != null) {
                        this.x = vd5Var.getVideoParticipant();
                    } else {
                        xd5 xd5Var4 = this.e;
                        if (xd5Var4 != null) {
                            this.x = xd5Var4.getParticipant();
                        }
                    }
                }
                fd2 fd2Var6 = this.x;
                xyb xybVar = fd2Var6.a;
                boolean z13 = !xybVar.self ? !((ed2Var.x || fd2Var6 == ed2Var.z) && ed2.E(xybVar, fd2Var6.b, ed2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    fd2 fd2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(fd2Var7.a, fd2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        fd2 fd2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(fd2Var8.a, fd2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                rd5 rd5Var = this.K;
                if (rd5Var.k4.size() > 0) {
                    nf5Var = (nf5) of4.o(1, rd5Var.k4);
                    this.q0 = nf5Var;
                } else {
                    nf5Var = new nf5();
                    this.q0 = nf5Var;
                }
                nf5Var.g = this;
                nf5Var.c = d79Var;
                nf5Var.c(false);
                k(false);
                kd7 kd7Var3 = this.D0;
                if (kd7Var3 != null) {
                    pm.r(kd7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    jf5Var.addView(this, g2i.e(46, 46, 51));
                    jf5Var.L.add(this);
                    long G12 = z77.G1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = jf5Var.x;
                    longSparseIntArray.put(G12, longSparseIntArray.get(G12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (me5Var.f0 != null || this.d == null || this.c != null || me5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new oe5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                fd2Var = this.x;
                fd2Var2 = ed2Var.z;
                kpa kpaVar = this.P;
                if (fd2Var != fd2Var2) {
                    if (kpaVar.getVisibility() != 4) {
                        kpaVar.setVisibility(4);
                        d79Var.setVisibility(4);
                    }
                } else if (kpaVar.getVisibility() != 0) {
                    kpaVar.setVisibility(0);
                    d79Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = rd5.u5 && (!jf5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        vd5 vd5Var2 = this.d;
                        if (vd5Var2 == null || this.c != null || jf5Var.b) {
                            if (!this.h) {
                                if (vd5Var2 == null || this.c != null) {
                                    xd5 xd5Var5 = this.e;
                                    if (xd5Var5 == null || !z14) {
                                        xd5 xd5Var6 = this.c;
                                        if ((xd5Var6 == null || vd5Var2 != null) && this.n) {
                                            if (xd5Var6 != null) {
                                                i = pm.M(80.0f);
                                            }
                                        } else if (xd5Var6 != null) {
                                            f = xd5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = pm.M(46.0f);
                                        }
                                    } else {
                                        float f2 = xd5Var5.a;
                                        z6 = xd5Var5.b.e.size();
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
                                            me5Var.requestLayout();
                                        } else {
                                            me5Var.a();
                                            this.s = true;
                                        }
                                        pm.h3(new u65(this, (byte) 12));
                                        jf5Var.requestLayout();
                                        invalidate();
                                    }
                                    fd2Var3 = this.x;
                                    if (fd2Var3.a.self || fd2Var3.b || VoIPService.getSharedInstance() == null) {
                                        gvf gvfVar2 = me5Var.d;
                                        gvf gvfVar3 = me5Var.d;
                                        gvfVar2.setMirror(false);
                                        gvfVar3.setRotateTextureWithScreen(true);
                                        gvfVar3.setUseCameraRotation(false);
                                    } else {
                                        gvf gvfVar4 = me5Var.d;
                                        gvf gvfVar5 = me5Var.d;
                                        gvfVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        gvfVar5.setRotateTextureWithScreen(true);
                                        gvfVar5.setUseCameraRotation(true);
                                    }
                                    z7 = me5Var.a;
                                    gvfVar = me5Var.d;
                                    if (!z7) {
                                        ((WindowManager) me5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        gvfVar.setMaxTextureSize(0);
                                    } else {
                                        gvfVar.setMaxTextureSize(720);
                                    }
                                    fd2 fd2Var9 = this.x;
                                    E = ed2.E(fd2Var9.a, fd2Var9.b, ed2Var);
                                    pe5Var = this.e0;
                                    if (E || !(ed2Var.x || this.x == ed2Var.z)) {
                                        ImageReceiver imageReceiver = pe5Var.a;
                                        nd0 nd0Var = pe5Var.c;
                                        imageReceiver.d = i2;
                                        G1 = z77.G1(this.x.a.peer);
                                        if (nth.D(G1)) {
                                            iqb O0 = gg7.w1(l5.a(zhf.w0).a).O0(Long.valueOf(-G1));
                                            nd0Var.o(O0);
                                            a = tq5.a(0, O0);
                                            a2 = tq5.a(1, O0);
                                            iqbVar = O0;
                                        } else {
                                            s8d b22 = gg7.w1(l5.a(i2).a).b2(Long.valueOf(G1));
                                            nd0Var.p(b22);
                                            a = tq5.l(i2, 0, b22);
                                            a2 = tq5.l(i2, 1, b22);
                                            iqbVar = b22;
                                        }
                                        iqb iqbVar2 = iqbVar;
                                        tq5 tq5Var = a;
                                        pe5Var.a.b0(tq5Var, null, (a2 != null || (y = sq5.z().y(a2.f)) == null) ? nd0Var : y, null, iqbVar2, 0);
                                        pe5Var.b.b0(tq5Var, "50_50_b", new ColorDrawable(ave.v0(null, ave.ch, false)), null, iqbVar2, 0);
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
                                            pe5Var.setVisibility(z16 ? 8 : 0);
                                            pe5Var.setAlpha(this.d0);
                                            me5Var.invalidate();
                                        } else {
                                            if (!z16 && pe5Var.getVisibility() != 0) {
                                                pe5Var.setVisibility(0);
                                                pe5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new le5(this, b2));
                                            this.f0.addListener(new oe5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            pe5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(gvfVar, this.x.b);
                                    }
                                    nf5 nf5Var2 = this.q0;
                                    nf5Var2.h = this.x.a;
                                    nf5Var2.c(z3);
                                    if (pe5Var.getVisibility() == 0) {
                                        pe5Var.a(true);
                                    }
                                    fd2 fd2Var10 = this.x;
                                    boolean z17 = fd2Var10.b;
                                    xyb xybVar2 = fd2Var10.a;
                                    z9 = z17 ? !((yybVar = xybVar2.video) == null || !yybVar.paused) : !((yybVar2 = xybVar2.presentation) == null || !yybVar2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        gvfVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        me5Var.invalidate();
                                    }
                                    if (rd5.v5 && this.c0) {
                                        if (!gvfVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(gvfVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            fd2 fd2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(fd2Var11.a, fd2Var11.b, gvfVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            fd2 fd2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(fd2Var12.a, fd2Var12.b, gvfVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                fd2 fd2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(fd2Var13.a, fd2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                fd2 fd2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(fd2Var14.a, fd2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (rd5.v5 && gvfVar.c.S) {
                                            f();
                                            cue cueVar = gvfVar.c;
                                            cueVar.a = false;
                                            cueVar.S = false;
                                            gvfVar.setAlpha(0.0f);
                                            me5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = pm.M(80.0f);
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
                                    pm.h3(new u65(this, (byte) 12));
                                    jf5Var.requestLayout();
                                    invalidate();
                                }
                                fd2Var3 = this.x;
                                if (fd2Var3.a.self) {
                                }
                                gvf gvfVar22 = me5Var.d;
                                gvf gvfVar32 = me5Var.d;
                                gvfVar22.setMirror(false);
                                gvfVar32.setRotateTextureWithScreen(true);
                                gvfVar32.setUseCameraRotation(false);
                                z7 = me5Var.a;
                                gvfVar = me5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                fd2 fd2Var92 = this.x;
                                E = ed2.E(fd2Var92.a, fd2Var92.b, ed2Var);
                                pe5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = pe5Var.a;
                                nd0 nd0Var2 = pe5Var.c;
                                imageReceiver2.d = i2;
                                G1 = z77.G1(this.x.a.peer);
                                if (nth.D(G1)) {
                                }
                                iqb iqbVar22 = iqbVar;
                                tq5 tq5Var2 = a;
                                pe5Var.a.b0(tq5Var2, null, (a2 != null || (y = sq5.z().y(a2.f)) == null) ? nd0Var2 : y, null, iqbVar22, 0);
                                pe5Var.b.b0(tq5Var2, "50_50_b", new ColorDrawable(ave.v0(null, ave.ch, false)), null, iqbVar22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(gvfVar, this.x.b);
                                }
                                nf5 nf5Var22 = this.q0;
                                nf5Var22.h = this.x.a;
                                nf5Var22.c(z3);
                                if (pe5Var.getVisibility() == 0) {
                                }
                                fd2 fd2Var102 = this.x;
                                boolean z172 = fd2Var102.b;
                                xyb xybVar22 = fd2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (rd5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (rd5.v5) {
                                    f();
                                    cue cueVar2 = gvfVar.c;
                                    cueVar2.a = false;
                                    cueVar2.S = false;
                                    gvfVar.setAlpha(0.0f);
                                    me5Var.e.setAlpha(0.0f);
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
                        fd2Var3 = this.x;
                        if (fd2Var3.a.self) {
                        }
                        gvf gvfVar222 = me5Var.d;
                        gvf gvfVar322 = me5Var.d;
                        gvfVar222.setMirror(false);
                        gvfVar322.setRotateTextureWithScreen(true);
                        gvfVar322.setUseCameraRotation(false);
                        z7 = me5Var.a;
                        gvfVar = me5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        fd2 fd2Var922 = this.x;
                        E = ed2.E(fd2Var922.a, fd2Var922.b, ed2Var);
                        pe5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = pe5Var.a;
                        nd0 nd0Var22 = pe5Var.c;
                        imageReceiver22.d = i2;
                        G1 = z77.G1(this.x.a.peer);
                        if (nth.D(G1)) {
                        }
                        iqb iqbVar222 = iqbVar;
                        tq5 tq5Var22 = a;
                        pe5Var.a.b0(tq5Var22, null, (a2 != null || (y = sq5.z().y(a2.f)) == null) ? nd0Var22 : y, null, iqbVar222, 0);
                        pe5Var.b.b0(tq5Var22, "50_50_b", new ColorDrawable(ave.v0(null, ave.ch, false)), null, iqbVar222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        nf5 nf5Var222 = this.q0;
                        nf5Var222.h = this.x.a;
                        nf5Var222.c(z3);
                        if (pe5Var.getVisibility() == 0) {
                        }
                        fd2 fd2Var1022 = this.x;
                        boolean z1722 = fd2Var1022.b;
                        xyb xybVar222 = fd2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (rd5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (rd5.v5) {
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
                    fd2Var3 = this.x;
                    if (fd2Var3.a.self) {
                    }
                    gvf gvfVar2222 = me5Var.d;
                    gvf gvfVar3222 = me5Var.d;
                    gvfVar2222.setMirror(false);
                    gvfVar3222.setRotateTextureWithScreen(true);
                    gvfVar3222.setUseCameraRotation(false);
                    z7 = me5Var.a;
                    gvfVar = me5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    fd2 fd2Var9222 = this.x;
                    E = ed2.E(fd2Var9222.a, fd2Var9222.b, ed2Var);
                    pe5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = pe5Var.a;
                    nd0 nd0Var222 = pe5Var.c;
                    imageReceiver222.d = i2;
                    G1 = z77.G1(this.x.a.peer);
                    if (nth.D(G1)) {
                    }
                    iqb iqbVar2222 = iqbVar;
                    tq5 tq5Var222 = a;
                    pe5Var.a.b0(tq5Var222, null, (a2 != null || (y = sq5.z().y(a2.f)) == null) ? nd0Var222 : y, null, iqbVar2222, 0);
                    pe5Var.b.b0(tq5Var222, "50_50_b", new ColorDrawable(ave.v0(null, ave.ch, false)), null, iqbVar2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    nf5 nf5Var2222 = this.q0;
                    nf5Var2222.h = this.x.a;
                    nf5Var2222.c(z3);
                    if (pe5Var.getVisibility() == 0) {
                    }
                    fd2 fd2Var10222 = this.x;
                    boolean z17222 = fd2Var10222.b;
                    xyb xybVar2222 = fd2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (rd5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (rd5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long G13 = z77.G1(this.x.a.peer);
                if (nth.D(G13)) {
                    str2 = iif.r(gg7.w1(l5.a(i2).a).b2(Long.valueOf(G13)));
                } else {
                    iqb O02 = gg7.w1(l5.a(i2).a).O0(Long.valueOf(-G13));
                    str2 = O02 != null ? O02.title : str;
                }
                kpaVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        fd2Var = this.x;
        fd2Var2 = ed2Var.z;
        kpa kpaVar2 = this.P;
        if (fd2Var != fd2Var2) {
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
        nf5 nf5Var = this.q0;
        if (nf5Var == null) {
            return;
        }
        if (nf5Var.k) {
            v02 = ave.v0(null, ave.bh, false);
        } else {
            if (!nf5Var.e) {
                v0 = ave.v0(null, ave.Zg, false);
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
                ofFloat.addUpdateListener(new ud5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new rx0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = ave.v0(null, ave.Zg, false);
        }
        i = v02;
        v0 = i;
        if (this.F0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - pm.M(6.0f);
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
        xd5 xd5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = rd5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = pm.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        d79 d79Var = this.a0;
        kpa kpaVar = this.P;
        if (z3) {
            kpaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            d79Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            kpaVar.animate().cancel();
            kpaVar.setScaleX(1.0f);
            kpaVar.setScaleY(1.0f);
            d79Var.animate().cancel();
            d79Var.setScaleX(1.0f);
            d79Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (rd5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - pm.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - pm.M(4.0f), TLObject.FLAG_30));
            } else if (rd5.t5) {
                super.onMeasure(qp8.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - pm.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.z0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (pm.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.L) {
            this.z0 = 1.0f;
            int i4 = 6;
            if ((!rd5.u5 || this.e == null) && !rd5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - pm.M(344.0f);
            } else if (rd5.u5) {
                M = pm.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (pm.M(14.0f) << 1)) + (rd5.t5 ? -pm.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                xd5Var = this.e;
                if (xd5Var == null) {
                    f = xd5Var.getItemHeight() - pm.M(4.0f);
                    M2 = pm.M(4.0f);
                } else {
                    if (rd5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (rd5.t5 ? 3 : 2);
                    }
                    M2 = pm.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.b0.getVisibility() != 0 ? f3 - pm.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.M / i4) * size;
            xd5Var = this.e;
            if (xd5Var == null) {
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
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(120.0f), 0, en2.p(-16777216, ws7.E1), Shader.TileMode.CLAMP));
        }
        kpaVar.setPivotX(0.0f);
        kpaVar.setPivotY(kpaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        pe5 pe5Var = this.e0;
        pe5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        pe5Var.r = f;
        pe5Var.s = (f - pe5Var.n) / 200.0f;
    }

    public void setPrimaryView(xd5 xd5Var) {
        if (this.c != xd5Var) {
            this.c = xd5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(vd5 vd5Var) {
        if (this.d != vd5Var) {
            this.d = vd5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(xd5 xd5Var) {
        if (this.e != xd5Var) {
            this.e = xd5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
