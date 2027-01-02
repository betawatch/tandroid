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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uc5 extends FrameLayout implements qd5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public xa7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final jc2 J;
    public int J0;
    public final vb5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final nka P;
    public int Q;
    public final fy0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final qc5 a;
    public final p39 a0;
    public boolean b;
    public final ImageView b0;
    public bc5 c;
    public boolean c0;
    public zb5 d;
    public float d0;
    public bc5 e;
    public final tc5 e0;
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
    public rd5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public kc2 x;
    public final i33 x0;
    public final nd5 y;
    public final Drawable y0;
    public float z0;

    public uc5(nd5 nd5Var, jc2 jc2Var, vb5 vb5Var) {
        super(nd5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = jc2Var;
        int i = vb5Var.a;
        this.O = i;
        i33 i33Var = new i33(nd5Var.getContext(), R.drawable.calls_video);
        this.x0 = i33Var;
        i33Var.a(true, false);
        float f = -pm.M(4.0f);
        float M = pm.M(6.0f);
        float M2 = pm.M(6.0f);
        i33Var.i = f;
        i33Var.j = M;
        i33Var.k = M2;
        i33Var.invalidateSelf();
        float O = pm.O(3.4f);
        i33Var.c.setStrokeWidth(O);
        i33Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = nd5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(pm.o());
        textPaint2.setTextSize(pm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = md6.M0(2131742570, null);
        String M02 = md6.M0(2131742567, null);
        int M3 = pm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(md6.a0("VoipVideoNotAvailable", null, 2131742572, md6.G(rd7.w1(i).r4.e1.f(), "Participants", new Object[0])), textPaint, pm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = md6.M0(2131742568, null);
        qc5 qc5Var = new qc5(this, nd5Var.getContext(), jc2Var, nd5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, vb5Var, M0, textPaint.measureText(M0));
        this.a = qc5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        evf evfVar = qc5Var.d;
        evfVar.setScalingType(scalingType);
        this.y = nd5Var;
        this.K = vb5Var;
        evfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new rc5(this));
        TextureView textureView = qc5Var.e;
        if (textureView != null) {
            evfVar.setBackgroundRenderer(textureView);
            if (!evfVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        evfVar.setAlpha(0.0f);
        addView(qc5Var);
        tc5 tc5Var = new tc5(this, getContext());
        this.e0 = tc5Var;
        addView(tc5Var);
        nka nkaVar = new nka(nd5Var.getContext());
        this.P = nkaVar;
        nkaVar.setTextSize(13);
        nkaVar.setTextColor(im2.p(-1, jq7.F3));
        nkaVar.setTypeface(pm.o());
        nkaVar.setFullTextMaxLines(1);
        nkaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(nd5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(nkaVar, f2i.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, f2i.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setColor(eve.v0(null, eve.Zg, false));
        frameLayout.setClipChildren(false);
        p39 p39Var = new p39(nd5Var.getContext());
        this.a0 = p39Var;
        addView(p39Var, f2i.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(nd5Var.getContext());
        this.b0 = imageView;
        addView(imageView, f2i.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        imageView.setImageDrawable(nd5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = pm.M(19.0f);
        int p = im2.p(-1, 100);
        km9 h0 = eve.h0(M4, M4, M4, M4, 0, p, p);
        fy0 fy0Var = new fy0((byte) 4, nd5Var.getContext(), this);
        this.R = fy0Var;
        fy0Var.setText(md6.M0(2131742566, null));
        fy0Var.setTextSize(1, 15.0f);
        fy0Var.setTypeface(pm.o());
        fy0Var.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
        fy0Var.setTextColor(-1);
        fy0Var.setBackground(h0);
        fy0Var.setGravity(17);
        fy0Var.setOnClickListener(new gz4(this, (byte) 3));
        addView(fy0Var, f2i.e(-2, 38, 51));
    }

    public static uc5 c(ArrayList arrayList, ha5 ha5Var, bc5 bc5Var, zb5 zb5Var, bc5 bc5Var2, kc2 kc2Var, jc2 jc2Var, vb5 vb5Var) {
        uc5 uc5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                uc5Var = null;
                break;
            }
            if (kc2Var.equals(((uc5) arrayList.get(i)).x)) {
                uc5Var = (uc5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (uc5Var == null) {
            uc5Var = new uc5(ha5Var, jc2Var, vb5Var);
        }
        if (bc5Var != null) {
            uc5Var.setPrimaryView(bc5Var);
        }
        if (zb5Var != null) {
            uc5Var.setSecondaryView(zb5Var);
        }
        if (bc5Var2 != null) {
            uc5Var.setTabletGridView(bc5Var2);
        }
        return uc5Var;
    }

    @Override // qd5
    public final void a() {
        invalidate();
        k(true);
        tc5 tc5Var = this.e0;
        if (tc5Var.getVisibility() == 0) {
            tc5Var.a(true);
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
                kc2 kc2Var = this.x;
                sharedInstance.removeRemoteSink(kc2Var.a, kc2Var.b);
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
            kc2 kc2Var = this.x;
            boolean z = kc2Var.b;
            pwb pwbVar = kc2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? pwbVar.presentationEndpoint : pwbVar.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long G1 = n57.G1(this.x.a.peer);
                kc2 kc2Var2 = this.x;
                boolean z2 = kc2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && kc2Var2.b) {
                    imageReceiver.e0(new gi7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (G1 > 0) {
                    w8d b2 = rd7.w1(i).b2(Long.valueOf(G1));
                    vo5 l = vo5.l(i, 1, b2);
                    int c = b2 != null ? md0.c(b2.id) : im2.f(0.2f, -16777216, -1);
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{im2.f(0.2f, c, -16777216), im2.f(0.4f, c, -16777216)}), null, b2, 0);
                    return;
                }
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-G1));
                vo5 a = vo5.a(1, O0);
                int c2 = O0 != null ? md0.c(O0.id) : im2.f(0.2f, -16777216, -1);
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{im2.f(0.2f, c2, -16777216), im2.f(0.4f, c2, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        nd5 nd5Var = this.y;
        qc5 qc5Var = this.a;
        if (z) {
            float y = (qc5Var.getY() + qc5Var.getMeasuredHeight()) - qc5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            p39 p39Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - nd5Var.n);
                p39Var.setAlpha(1.0f - nd5Var.n);
            } else if (this.b || this.r) {
                if (!vb5.t5 && !vb5.u5) {
                    measuredHeight = s98.t(1.0f, nd5Var.d0, pm.M(90.0f) * nd5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                p39Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - nd5Var.c);
                p39Var.setAlpha(1.0f - nd5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                p39Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            nka nkaVar = this.P;
            if (z3 || this.r) {
                nkaVar.setFullAlpha(nd5Var.c);
            } else {
                nkaVar.setFullAlpha(0.0f);
            }
            p39Var.setTranslationX(frameLayout.getX());
            p39Var.setTranslationY(measuredHeight - pm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((qc5Var.getMeasuredWidth() - (qc5Var.S * 2.0f)) - pm.M(32.0f));
                imageView.setTranslationY(measuredHeight - pm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - nd5Var.c, 1.0f - nd5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : pm.M(6.0f) * nd5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            rd5 rd5Var = this.q0;
            if (rd5Var != null) {
                boolean z4 = rd5Var.e;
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
            float f5 = (1.0f - nd5Var.n) * (1.0f - nd5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / pm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(qc5Var.getX() + qc5Var.S, qc5Var.getY() + qc5Var.R, (qc5Var.getX() + qc5Var.getMeasuredWidth()) - qc5Var.S, (qc5Var.getY() + qc5Var.getMeasuredHeight()) - qc5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = qc5Var.b;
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
        rd5 rd5Var = this.q0;
        if (rd5Var != null) {
            this.K.k4.add(rd5Var);
            this.q0.b();
            rd5 rd5Var2 = this.q0;
            rd5Var2.c = null;
            rd5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        ix4 ix4Var = new ix4((Object) this, (byte) 11);
        gue gueVar = this.a.d.c;
        synchronized (gueVar.c) {
            try {
                c1 c1Var = gueVar.d;
                if (c1Var != null) {
                    c1Var.post(new nsf(gueVar, ix4Var, (byte) 0));
                }
            } catch (Exception e) {
                xc4.g(e, true);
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
        long G1 = n57.G1(this.x.a.peer);
        boolean D = pth.D(G1);
        int i = yhf.w0;
        return D ? hif.r(rd7.w1(l5.a(i).a).b2(Long.valueOf(G1))) : rd7.w1(l5.a(i).a).O0(Long.valueOf(-G1)).title;
    }

    public bc5 getPrimaryView() {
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
        bc5 bc5Var = this.c;
        if (bc5Var != null) {
            bc5Var.invalidate();
            vb5 vb5Var = this.K;
            if (vb5Var.L4 == this.c) {
                vb5Var.b.invalidate();
            }
        }
        zb5 zb5Var = this.d;
        if (zb5Var != null) {
            zb5Var.invalidate();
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
        rd5 rd5Var;
        boolean z2;
        boolean z3;
        kc2 kc2Var;
        kc2 kc2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        kc2 kc2Var3;
        boolean z7;
        evf evfVar;
        boolean E;
        tc5 tc5Var;
        long G1;
        vo5 a;
        vo5 a2;
        jlb jlbVar;
        boolean z8;
        Drawable y;
        qwb qwbVar;
        boolean z9;
        qwb qwbVar2;
        ValueAnimator valueAnimator;
        kc2 kc2Var4;
        bc5 bc5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((bc5Var = this.c) != null || this.d != null || this.e != null)) {
            if (bc5Var != null) {
                this.x = bc5Var.getParticipant();
            } else {
                bc5 bc5Var2 = this.e;
                if (bc5Var2 != null) {
                    this.x = bc5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        p39 p39Var = this.a0;
        jc2 jc2Var = this.J;
        nd5 nd5Var = this.y;
        qc5 qc5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (vb5.v5 || (kc2Var4 = this.x) == null || (this.d == null && (!jc2.E(kc2Var4.a, kc2Var4.b, jc2Var) || (!jc2Var.x && this.x != jc2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = yda.o() <= 0;
                    if (qc5Var.f0 == null && z11) {
                        if (z12) {
                            nd5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ux((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (nd5Var.s) {
                            xa7 xa7Var = this.D0;
                            if (xa7Var != null) {
                                pm.r(xa7Var);
                                this.D0 = null;
                            }
                            xa7 xa7Var2 = new xa7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = xa7Var2;
                            pm.h3(xa7Var2);
                        } else {
                            if (z12) {
                                nd5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            nd5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        kc2 kc2Var5 = this.x;
                        sharedInstance.removeRemoteSink(kc2Var5.a, kc2Var5.b);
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
            bc5 bc5Var3 = this.c;
            if (bc5Var3 != null || this.d != null || this.e != null || this.b) {
                if (bc5Var3 != null) {
                    this.x = bc5Var3.getParticipant();
                } else {
                    zb5 zb5Var = this.d;
                    if (zb5Var != null) {
                        this.x = zb5Var.getVideoParticipant();
                    } else {
                        bc5 bc5Var4 = this.e;
                        if (bc5Var4 != null) {
                            this.x = bc5Var4.getParticipant();
                        }
                    }
                }
                kc2 kc2Var6 = this.x;
                pwb pwbVar = kc2Var6.a;
                boolean z13 = !pwbVar.self ? !((jc2Var.x || kc2Var6 == jc2Var.z) && jc2.E(pwbVar, kc2Var6.b, jc2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    kc2 kc2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(kc2Var7.a, kc2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        kc2 kc2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(kc2Var8.a, kc2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                vb5 vb5Var = this.K;
                if (vb5Var.k4.size() > 0) {
                    rd5Var = (rd5) vd4.o(1, vb5Var.k4);
                    this.q0 = rd5Var;
                } else {
                    rd5Var = new rd5();
                    this.q0 = rd5Var;
                }
                rd5Var.g = this;
                rd5Var.c = p39Var;
                rd5Var.c(false);
                k(false);
                xa7 xa7Var3 = this.D0;
                if (xa7Var3 != null) {
                    pm.r(xa7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    nd5Var.addView(this, f2i.e(46, 46, 51));
                    nd5Var.L.add(this);
                    long G12 = n57.G1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = nd5Var.x;
                    longSparseIntArray.put(G12, longSparseIntArray.get(G12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (qc5Var.f0 != null || this.d == null || this.c != null || qc5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new sc5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                kc2Var = this.x;
                kc2Var2 = jc2Var.z;
                nka nkaVar = this.P;
                if (kc2Var != kc2Var2) {
                    if (nkaVar.getVisibility() != 4) {
                        nkaVar.setVisibility(4);
                        p39Var.setVisibility(4);
                    }
                } else if (nkaVar.getVisibility() != 0) {
                    nkaVar.setVisibility(0);
                    p39Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = vb5.u5 && (!nd5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        zb5 zb5Var2 = this.d;
                        if (zb5Var2 == null || this.c != null || nd5Var.b) {
                            if (!this.h) {
                                if (zb5Var2 == null || this.c != null) {
                                    bc5 bc5Var5 = this.e;
                                    if (bc5Var5 == null || !z14) {
                                        bc5 bc5Var6 = this.c;
                                        if ((bc5Var6 == null || zb5Var2 != null) && this.n) {
                                            if (bc5Var6 != null) {
                                                i = pm.M(80.0f);
                                            }
                                        } else if (bc5Var6 != null) {
                                            f = bc5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = pm.M(46.0f);
                                        }
                                    } else {
                                        float f2 = bc5Var5.a;
                                        z6 = bc5Var5.b.e.size();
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
                                            qc5Var.requestLayout();
                                        } else {
                                            qc5Var.a();
                                            this.s = true;
                                        }
                                        pm.h3(new c55(this, (byte) 11));
                                        nd5Var.requestLayout();
                                        invalidate();
                                    }
                                    kc2Var3 = this.x;
                                    if (kc2Var3.a.self || kc2Var3.b || VoIPService.getSharedInstance() == null) {
                                        evf evfVar2 = qc5Var.d;
                                        evf evfVar3 = qc5Var.d;
                                        evfVar2.setMirror(false);
                                        evfVar3.setRotateTextureWithScreen(true);
                                        evfVar3.setUseCameraRotation(false);
                                    } else {
                                        evf evfVar4 = qc5Var.d;
                                        evf evfVar5 = qc5Var.d;
                                        evfVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        evfVar5.setRotateTextureWithScreen(true);
                                        evfVar5.setUseCameraRotation(true);
                                    }
                                    z7 = qc5Var.a;
                                    evfVar = qc5Var.d;
                                    if (!z7) {
                                        ((WindowManager) qc5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        evfVar.setMaxTextureSize(0);
                                    } else {
                                        evfVar.setMaxTextureSize(720);
                                    }
                                    kc2 kc2Var9 = this.x;
                                    E = jc2.E(kc2Var9.a, kc2Var9.b, jc2Var);
                                    tc5Var = this.e0;
                                    if (E || !(jc2Var.x || this.x == jc2Var.z)) {
                                        ImageReceiver imageReceiver = tc5Var.a;
                                        md0 md0Var = tc5Var.c;
                                        imageReceiver.d = i2;
                                        G1 = n57.G1(this.x.a.peer);
                                        if (pth.D(G1)) {
                                            jlb O0 = rd7.w1(l5.a(yhf.w0).a).O0(Long.valueOf(-G1));
                                            md0Var.o(O0);
                                            a = vo5.a(0, O0);
                                            a2 = vo5.a(1, O0);
                                            jlbVar = O0;
                                        } else {
                                            w8d b22 = rd7.w1(l5.a(i2).a).b2(Long.valueOf(G1));
                                            md0Var.p(b22);
                                            a = vo5.l(i2, 0, b22);
                                            a2 = vo5.l(i2, 1, b22);
                                            jlbVar = b22;
                                        }
                                        jlb jlbVar2 = jlbVar;
                                        vo5 vo5Var = a;
                                        tc5Var.a.b0(vo5Var, null, (a2 != null || (y = uo5.z().y(a2.f)) == null) ? md0Var : y, null, jlbVar2, 0);
                                        tc5Var.b.b0(vo5Var, "50_50_b", new ColorDrawable(eve.v0(null, eve.ch, false)), null, jlbVar2, 0);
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
                                            tc5Var.setVisibility(z16 ? 8 : 0);
                                            tc5Var.setAlpha(this.d0);
                                            qc5Var.invalidate();
                                        } else {
                                            if (!z16 && tc5Var.getVisibility() != 0) {
                                                tc5Var.setVisibility(0);
                                                tc5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new pc5(this, b2));
                                            this.f0.addListener(new sc5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            tc5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(evfVar, this.x.b);
                                    }
                                    rd5 rd5Var2 = this.q0;
                                    rd5Var2.h = this.x.a;
                                    rd5Var2.c(z3);
                                    if (tc5Var.getVisibility() == 0) {
                                        tc5Var.a(true);
                                    }
                                    kc2 kc2Var10 = this.x;
                                    boolean z17 = kc2Var10.b;
                                    pwb pwbVar2 = kc2Var10.a;
                                    z9 = z17 ? !((qwbVar = pwbVar2.video) == null || !qwbVar.paused) : !((qwbVar2 = pwbVar2.presentation) == null || !qwbVar2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        evfVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        qc5Var.invalidate();
                                    }
                                    if (vb5.v5 && this.c0) {
                                        if (!evfVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(evfVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            kc2 kc2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(kc2Var11.a, kc2Var11.b, evfVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            kc2 kc2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(kc2Var12.a, kc2Var12.b, evfVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                kc2 kc2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(kc2Var13.a, kc2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                kc2 kc2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(kc2Var14.a, kc2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (vb5.v5 && evfVar.c.S) {
                                            f();
                                            gue gueVar = evfVar.c;
                                            gueVar.a = false;
                                            gueVar.S = false;
                                            evfVar.setAlpha(0.0f);
                                            qc5Var.e.setAlpha(0.0f);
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
                                    pm.h3(new c55(this, (byte) 11));
                                    nd5Var.requestLayout();
                                    invalidate();
                                }
                                kc2Var3 = this.x;
                                if (kc2Var3.a.self) {
                                }
                                evf evfVar22 = qc5Var.d;
                                evf evfVar32 = qc5Var.d;
                                evfVar22.setMirror(false);
                                evfVar32.setRotateTextureWithScreen(true);
                                evfVar32.setUseCameraRotation(false);
                                z7 = qc5Var.a;
                                evfVar = qc5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                kc2 kc2Var92 = this.x;
                                E = jc2.E(kc2Var92.a, kc2Var92.b, jc2Var);
                                tc5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = tc5Var.a;
                                md0 md0Var2 = tc5Var.c;
                                imageReceiver2.d = i2;
                                G1 = n57.G1(this.x.a.peer);
                                if (pth.D(G1)) {
                                }
                                jlb jlbVar22 = jlbVar;
                                vo5 vo5Var2 = a;
                                tc5Var.a.b0(vo5Var2, null, (a2 != null || (y = uo5.z().y(a2.f)) == null) ? md0Var2 : y, null, jlbVar22, 0);
                                tc5Var.b.b0(vo5Var2, "50_50_b", new ColorDrawable(eve.v0(null, eve.ch, false)), null, jlbVar22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(evfVar, this.x.b);
                                }
                                rd5 rd5Var22 = this.q0;
                                rd5Var22.h = this.x.a;
                                rd5Var22.c(z3);
                                if (tc5Var.getVisibility() == 0) {
                                }
                                kc2 kc2Var102 = this.x;
                                boolean z172 = kc2Var102.b;
                                pwb pwbVar22 = kc2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (vb5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (vb5.v5) {
                                    f();
                                    gue gueVar2 = evfVar.c;
                                    gueVar2.a = false;
                                    gueVar2.S = false;
                                    evfVar.setAlpha(0.0f);
                                    qc5Var.e.setAlpha(0.0f);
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
                        kc2Var3 = this.x;
                        if (kc2Var3.a.self) {
                        }
                        evf evfVar222 = qc5Var.d;
                        evf evfVar322 = qc5Var.d;
                        evfVar222.setMirror(false);
                        evfVar322.setRotateTextureWithScreen(true);
                        evfVar322.setUseCameraRotation(false);
                        z7 = qc5Var.a;
                        evfVar = qc5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        kc2 kc2Var922 = this.x;
                        E = jc2.E(kc2Var922.a, kc2Var922.b, jc2Var);
                        tc5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = tc5Var.a;
                        md0 md0Var22 = tc5Var.c;
                        imageReceiver22.d = i2;
                        G1 = n57.G1(this.x.a.peer);
                        if (pth.D(G1)) {
                        }
                        jlb jlbVar222 = jlbVar;
                        vo5 vo5Var22 = a;
                        tc5Var.a.b0(vo5Var22, null, (a2 != null || (y = uo5.z().y(a2.f)) == null) ? md0Var22 : y, null, jlbVar222, 0);
                        tc5Var.b.b0(vo5Var22, "50_50_b", new ColorDrawable(eve.v0(null, eve.ch, false)), null, jlbVar222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        rd5 rd5Var222 = this.q0;
                        rd5Var222.h = this.x.a;
                        rd5Var222.c(z3);
                        if (tc5Var.getVisibility() == 0) {
                        }
                        kc2 kc2Var1022 = this.x;
                        boolean z1722 = kc2Var1022.b;
                        pwb pwbVar222 = kc2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (vb5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (vb5.v5) {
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
                    kc2Var3 = this.x;
                    if (kc2Var3.a.self) {
                    }
                    evf evfVar2222 = qc5Var.d;
                    evf evfVar3222 = qc5Var.d;
                    evfVar2222.setMirror(false);
                    evfVar3222.setRotateTextureWithScreen(true);
                    evfVar3222.setUseCameraRotation(false);
                    z7 = qc5Var.a;
                    evfVar = qc5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    kc2 kc2Var9222 = this.x;
                    E = jc2.E(kc2Var9222.a, kc2Var9222.b, jc2Var);
                    tc5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = tc5Var.a;
                    md0 md0Var222 = tc5Var.c;
                    imageReceiver222.d = i2;
                    G1 = n57.G1(this.x.a.peer);
                    if (pth.D(G1)) {
                    }
                    jlb jlbVar2222 = jlbVar;
                    vo5 vo5Var222 = a;
                    tc5Var.a.b0(vo5Var222, null, (a2 != null || (y = uo5.z().y(a2.f)) == null) ? md0Var222 : y, null, jlbVar2222, 0);
                    tc5Var.b.b0(vo5Var222, "50_50_b", new ColorDrawable(eve.v0(null, eve.ch, false)), null, jlbVar2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    rd5 rd5Var2222 = this.q0;
                    rd5Var2222.h = this.x.a;
                    rd5Var2222.c(z3);
                    if (tc5Var.getVisibility() == 0) {
                    }
                    kc2 kc2Var10222 = this.x;
                    boolean z17222 = kc2Var10222.b;
                    pwb pwbVar2222 = kc2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (vb5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (vb5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long G13 = n57.G1(this.x.a.peer);
                if (pth.D(G13)) {
                    str2 = hif.r(rd7.w1(l5.a(i2).a).b2(Long.valueOf(G13)));
                } else {
                    jlb O02 = rd7.w1(l5.a(i2).a).O0(Long.valueOf(-G13));
                    str2 = O02 != null ? O02.title : str;
                }
                nkaVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        kc2Var = this.x;
        kc2Var2 = jc2Var.z;
        nka nkaVar2 = this.P;
        if (kc2Var != kc2Var2) {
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
        rd5 rd5Var = this.q0;
        if (rd5Var == null) {
            return;
        }
        if (rd5Var.k) {
            v02 = eve.v0(null, eve.bh, false);
        } else {
            if (!rd5Var.e) {
                v0 = eve.v0(null, eve.Zg, false);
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
                ofFloat.addUpdateListener(new yb5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new nx0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = eve.v0(null, eve.Zg, false);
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
        bc5 bc5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = vb5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = pm.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        p39 p39Var = this.a0;
        nka nkaVar = this.P;
        if (z3) {
            nkaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            p39Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            nkaVar.animate().cancel();
            nkaVar.setScaleX(1.0f);
            nkaVar.setScaleY(1.0f);
            p39Var.animate().cancel();
            p39Var.setScaleX(1.0f);
            p39Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (vb5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - pm.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - pm.M(4.0f), TLObject.FLAG_30));
            } else if (vb5.t5) {
                super.onMeasure(qm8.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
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
            if ((!vb5.u5 || this.e == null) && !vb5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - pm.M(344.0f);
            } else if (vb5.u5) {
                M = pm.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (pm.M(14.0f) << 1)) + (vb5.t5 ? -pm.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                bc5Var = this.e;
                if (bc5Var == null) {
                    f = bc5Var.getItemHeight() - pm.M(4.0f);
                    M2 = pm.M(4.0f);
                } else {
                    if (vb5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (vb5.t5 ? 3 : 2);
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
            bc5Var = this.e;
            if (bc5Var == null) {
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
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(120.0f), 0, im2.p(-16777216, jq7.E1), Shader.TileMode.CLAMP));
        }
        nkaVar.setPivotX(0.0f);
        nkaVar.setPivotY(nkaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        tc5 tc5Var = this.e0;
        tc5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        tc5Var.r = f;
        tc5Var.s = (f - tc5Var.n) / 200.0f;
    }

    public void setPrimaryView(bc5 bc5Var) {
        if (this.c != bc5Var) {
            this.c = bc5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(zb5 zb5Var) {
        if (this.d != zb5Var) {
            this.d = zb5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(bc5 bc5Var) {
        if (this.e != bc5Var) {
            this.e = bc5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
