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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lh5 extends FrameLayout implements ji5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public eg7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final ne2 J;
    public int J0;
    public final mg5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final hua P;
    public int Q;
    public final vy0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final hh5 a;
    public final sa9 a0;
    public boolean b;
    public final ImageView b0;
    public sg5 c;
    public boolean c0;
    public qg5 d;
    public float d0;
    public sg5 e;
    public final kh5 e0;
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
    public ki5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public oe2 x;
    public final z53 x0;
    public final fi5 y;
    public final Drawable y0;
    public float z0;

    public lh5(fi5 fi5Var, ne2 ne2Var, mg5 mg5Var) {
        super(fi5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = ne2Var;
        int i = mg5Var.a;
        this.O = i;
        z53 z53Var = new z53(fi5Var.getContext(), R.drawable.calls_video);
        this.x0 = z53Var;
        z53Var.a(true, false);
        float f = -nm.M(4.0f);
        float M = nm.M(6.0f);
        float M2 = nm.M(6.0f);
        z53Var.i = f;
        z53Var.j = M;
        z53Var.k = M2;
        z53Var.invalidateSelf();
        float O = nm.O(3.4f);
        z53Var.c.setStrokeWidth(O);
        z53Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = fi5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(nm.o());
        textPaint2.setTextSize(nm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = ki6.M0(2131742669, null);
        String M02 = ki6.M0(2131742666, null);
        int M3 = nm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(ki6.a0("VoipVideoNotAvailable", null, 2131742671, ki6.G(gj7.w1(i).r4.c1.f(), "Participants", new Object[0])), textPaint, nm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = ki6.M0(2131742667, null);
        hh5 hh5Var = new hh5(this, fi5Var.getContext(), ne2Var, fi5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, mg5Var, M0, textPaint.measureText(M0));
        this.a = hh5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ijf ijfVar = hh5Var.d;
        ijfVar.setScalingType(scalingType);
        this.y = fi5Var;
        this.K = mg5Var;
        ijfVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ih5(this));
        TextureView textureView = hh5Var.e;
        if (textureView != null) {
            ijfVar.setBackgroundRenderer(textureView);
            if (!ijfVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        ijfVar.setAlpha(0.0f);
        addView(hh5Var);
        kh5 kh5Var = new kh5(this, getContext());
        this.e0 = kh5Var;
        addView(kh5Var);
        hua huaVar = new hua(fi5Var.getContext());
        this.P = huaVar;
        huaVar.setTextSize(13);
        huaVar.setTextColor(ro2.p(-1, yv7.F3));
        huaVar.setTypeface(nm.o());
        huaVar.setFullTextMaxLines(1);
        huaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(fi5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(huaVar, nqh.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, nqh.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setColor(aje.v0(null, aje.Zg, false));
        frameLayout.setClipChildren(false);
        sa9 sa9Var = new sa9(fi5Var.getContext());
        this.a0 = sa9Var;
        addView(sa9Var, nqh.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(fi5Var.getContext());
        this.b0 = imageView;
        addView(imageView, nqh.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        imageView.setImageDrawable(fi5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = nm.M(19.0f);
        int p = ro2.p(-1, 100);
        wu9 h0 = aje.h0(M4, M4, M4, M4, 0, p, p);
        vy0 vy0Var = new vy0((byte) 4, fi5Var.getContext(), this);
        this.R = vy0Var;
        vy0Var.setText(ki6.M0(2131742665, null));
        vy0Var.setTextSize(1, 15.0f);
        vy0Var.setTypeface(nm.o());
        vy0Var.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        vy0Var.setTextColor(-1);
        vy0Var.setBackground(h0);
        vy0Var.setGravity(17);
        vy0Var.setOnClickListener(new s35(this, (byte) 3));
        addView(vy0Var, nqh.e(-2, 38, 51));
    }

    public static lh5 c(ArrayList arrayList, we5 we5Var, sg5 sg5Var, qg5 qg5Var, sg5 sg5Var2, oe2 oe2Var, ne2 ne2Var, mg5 mg5Var) {
        lh5 lh5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                lh5Var = null;
                break;
            }
            if (oe2Var.equals(((lh5) arrayList.get(i)).x)) {
                lh5Var = (lh5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (lh5Var == null) {
            lh5Var = new lh5(we5Var, ne2Var, mg5Var);
        }
        if (sg5Var != null) {
            lh5Var.setPrimaryView(sg5Var);
        }
        if (qg5Var != null) {
            lh5Var.setSecondaryView(qg5Var);
        }
        if (sg5Var2 != null) {
            lh5Var.setTabletGridView(sg5Var2);
        }
        return lh5Var;
    }

    @Override // ji5
    public final void a() {
        invalidate();
        k(true);
        kh5 kh5Var = this.e0;
        if (kh5Var.getVisibility() == 0) {
            kh5Var.a(true);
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
                oe2 oe2Var = this.x;
                sharedInstance.removeRemoteSink(oe2Var.a, oe2Var.b);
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
            oe2 oe2Var = this.x;
            boolean z = oe2Var.b;
            d1c d1cVar = oe2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long G1 = xa7.G1(this.x.a.peer);
                oe2 oe2Var2 = this.x;
                boolean z2 = oe2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && oe2Var2.b) {
                    imageReceiver.e0(new wn7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (G1 > 0) {
                    qzc b2 = gj7.w1(i).b2(Long.valueOf(G1));
                    yt5 l = yt5.l(i, 1, b2);
                    int c = b2 != null ? sd0.c(b2.id) : ro2.f(0.2f, -16777216, -1);
                    imageReceiver.b0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ro2.f(0.2f, c, -16777216), ro2.f(0.4f, c, -16777216)}), null, b2, 0);
                    return;
                }
                tub O0 = gj7.w1(i).O0(Long.valueOf(-G1));
                yt5 a = yt5.a(1, O0);
                int c2 = O0 != null ? sd0.c(O0.id) : ro2.f(0.2f, -16777216, -1);
                imageReceiver.b0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ro2.f(0.2f, c2, -16777216), ro2.f(0.4f, c2, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        fi5 fi5Var = this.y;
        hh5 hh5Var = this.a;
        if (z) {
            float y = (hh5Var.getY() + hh5Var.getMeasuredHeight()) - hh5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            sa9 sa9Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - fi5Var.n);
                sa9Var.setAlpha(1.0f - fi5Var.n);
            } else if (this.b || this.r) {
                if (!mg5.t5 && !mg5.u5) {
                    measuredHeight = g59.d(1.0f, fi5Var.d0, nm.M(90.0f) * fi5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                sa9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - fi5Var.c);
                sa9Var.setAlpha(1.0f - fi5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                sa9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            hua huaVar = this.P;
            if (z3 || this.r) {
                huaVar.setFullAlpha(fi5Var.c);
            } else {
                huaVar.setFullAlpha(0.0f);
            }
            sa9Var.setTranslationX(frameLayout.getX());
            sa9Var.setTranslationY(measuredHeight - nm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((hh5Var.getMeasuredWidth() - (hh5Var.S * 2.0f)) - nm.M(32.0f));
                imageView.setTranslationY(measuredHeight - nm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - fi5Var.c, 1.0f - fi5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : nm.M(6.0f) * fi5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            ki5 ki5Var = this.q0;
            if (ki5Var != null) {
                boolean z4 = ki5Var.e;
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
            float f5 = (1.0f - fi5Var.n) * (1.0f - fi5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / nm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(hh5Var.getX() + hh5Var.S, hh5Var.getY() + hh5Var.R, (hh5Var.getX() + hh5Var.getMeasuredWidth()) - hh5Var.S, (hh5Var.getY() + hh5Var.getMeasuredHeight()) - hh5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = hh5Var.b;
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
        ki5 ki5Var = this.q0;
        if (ki5Var != null) {
            this.K.k4.add(ki5Var);
            this.q0.b();
            ki5 ki5Var2 = this.q0;
            ki5Var2.c = null;
            ki5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        s15 s15Var = new s15((Object) this, (byte) 11);
        cie cieVar = this.a.d.c;
        synchronized (cieVar.c) {
            try {
                c1 c1Var = cieVar.d;
                if (c1Var != null) {
                    c1Var.post(new g7f((Object) cieVar, (Object) s15Var, (byte) 23));
                }
            } catch (Exception e) {
                tg4.g(e, true);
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
        long G1 = xa7.G1(this.x.a.peer);
        boolean D = fj3.D(G1);
        int i = b6f.w0;
        return D ? n6f.r(gj7.w1(j5.a(i).a).b2(Long.valueOf(G1))) : gj7.w1(j5.a(i).a).O0(Long.valueOf(-G1)).title;
    }

    public sg5 getPrimaryView() {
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
        sg5 sg5Var = this.c;
        if (sg5Var != null) {
            sg5Var.invalidate();
            mg5 mg5Var = this.K;
            if (mg5Var.L4 == this.c) {
                mg5Var.b.invalidate();
            }
        }
        qg5 qg5Var = this.d;
        if (qg5Var != null) {
            qg5Var.invalidate();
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
        ki5 ki5Var;
        boolean z2;
        boolean z3;
        oe2 oe2Var;
        oe2 oe2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        oe2 oe2Var3;
        boolean z7;
        ijf ijfVar;
        boolean E;
        kh5 kh5Var;
        long G1;
        yt5 a;
        yt5 a2;
        tub tubVar;
        boolean z8;
        Drawable y;
        e1c e1cVar;
        boolean z9;
        e1c e1cVar2;
        ValueAnimator valueAnimator;
        oe2 oe2Var4;
        sg5 sg5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((sg5Var = this.c) != null || this.d != null || this.e != null)) {
            if (sg5Var != null) {
                this.x = sg5Var.getParticipant();
            } else {
                sg5 sg5Var2 = this.e;
                if (sg5Var2 != null) {
                    this.x = sg5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        sa9 sa9Var = this.a0;
        ne2 ne2Var = this.J;
        fi5 fi5Var = this.y;
        hh5 hh5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (mg5.v5 || (oe2Var4 = this.x) == null || (this.d == null && (!ne2.E(oe2Var4.a, oe2Var4.b, ne2Var) || (!ne2Var.x && this.x != ne2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = fna.o() <= 0;
                    if (hh5Var.f0 == null && z11) {
                        if (z12) {
                            fi5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new yx((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (fi5Var.s) {
                            eg7 eg7Var = this.D0;
                            if (eg7Var != null) {
                                nm.r(eg7Var);
                                this.D0 = null;
                            }
                            eg7 eg7Var2 = new eg7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = eg7Var2;
                            nm.h3(eg7Var2);
                        } else {
                            if (z12) {
                                fi5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            fi5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        oe2 oe2Var5 = this.x;
                        sharedInstance.removeRemoteSink(oe2Var5.a, oe2Var5.b);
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
            sg5 sg5Var3 = this.c;
            if (sg5Var3 != null || this.d != null || this.e != null || this.b) {
                if (sg5Var3 != null) {
                    this.x = sg5Var3.getParticipant();
                } else {
                    qg5 qg5Var = this.d;
                    if (qg5Var != null) {
                        this.x = qg5Var.getVideoParticipant();
                    } else {
                        sg5 sg5Var4 = this.e;
                        if (sg5Var4 != null) {
                            this.x = sg5Var4.getParticipant();
                        }
                    }
                }
                oe2 oe2Var6 = this.x;
                d1c d1cVar = oe2Var6.a;
                boolean z13 = !d1cVar.self ? !((ne2Var.x || oe2Var6 == ne2Var.z) && ne2.E(d1cVar, oe2Var6.b, ne2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    oe2 oe2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(oe2Var7.a, oe2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        oe2 oe2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(oe2Var8.a, oe2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                mg5 mg5Var = this.K;
                if (mg5Var.k4.size() > 0) {
                    ki5Var = (ki5) rh4.n(1, mg5Var.k4);
                    this.q0 = ki5Var;
                } else {
                    ki5Var = new ki5();
                    this.q0 = ki5Var;
                }
                ki5Var.g = this;
                ki5Var.c = sa9Var;
                ki5Var.c(false);
                k(false);
                eg7 eg7Var3 = this.D0;
                if (eg7Var3 != null) {
                    nm.r(eg7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    fi5Var.addView(this, nqh.e(46, 46, 51));
                    fi5Var.L.add(this);
                    long G12 = xa7.G1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = fi5Var.x;
                    longSparseIntArray.put(G12, longSparseIntArray.get(G12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (hh5Var.f0 != null || this.d == null || this.c != null || hh5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new jh5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                oe2Var = this.x;
                oe2Var2 = ne2Var.z;
                hua huaVar = this.P;
                if (oe2Var != oe2Var2) {
                    if (huaVar.getVisibility() != 4) {
                        huaVar.setVisibility(4);
                        sa9Var.setVisibility(4);
                    }
                } else if (huaVar.getVisibility() != 0) {
                    huaVar.setVisibility(0);
                    sa9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = mg5.u5 && (!fi5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        qg5 qg5Var2 = this.d;
                        if (qg5Var2 == null || this.c != null || fi5Var.b) {
                            if (!this.h) {
                                if (qg5Var2 == null || this.c != null) {
                                    sg5 sg5Var5 = this.e;
                                    if (sg5Var5 == null || !z14) {
                                        sg5 sg5Var6 = this.c;
                                        if ((sg5Var6 == null || qg5Var2 != null) && this.n) {
                                            if (sg5Var6 != null) {
                                                i = nm.M(80.0f);
                                            }
                                        } else if (sg5Var6 != null) {
                                            f = sg5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = nm.M(46.0f);
                                        }
                                    } else {
                                        float f2 = sg5Var5.a;
                                        z6 = sg5Var5.b.e.size();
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
                                            hh5Var.requestLayout();
                                        } else {
                                            hh5Var.a();
                                            this.s = true;
                                        }
                                        nm.h3(new r45(this, (byte) 15));
                                        fi5Var.requestLayout();
                                        invalidate();
                                    }
                                    oe2Var3 = this.x;
                                    if (oe2Var3.a.self || oe2Var3.b || VoIPService.getSharedInstance() == null) {
                                        ijf ijfVar2 = hh5Var.d;
                                        ijf ijfVar3 = hh5Var.d;
                                        ijfVar2.setMirror(false);
                                        ijfVar3.setRotateTextureWithScreen(true);
                                        ijfVar3.setUseCameraRotation(false);
                                    } else {
                                        ijf ijfVar4 = hh5Var.d;
                                        ijf ijfVar5 = hh5Var.d;
                                        ijfVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        ijfVar5.setRotateTextureWithScreen(true);
                                        ijfVar5.setUseCameraRotation(true);
                                    }
                                    z7 = hh5Var.a;
                                    ijfVar = hh5Var.d;
                                    if (!z7) {
                                        ((WindowManager) hh5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        ijfVar.setMaxTextureSize(0);
                                    } else {
                                        ijfVar.setMaxTextureSize(720);
                                    }
                                    oe2 oe2Var9 = this.x;
                                    E = ne2.E(oe2Var9.a, oe2Var9.b, ne2Var);
                                    kh5Var = this.e0;
                                    if (E || !(ne2Var.x || this.x == ne2Var.z)) {
                                        ImageReceiver imageReceiver = kh5Var.a;
                                        sd0 sd0Var = kh5Var.c;
                                        imageReceiver.d = i2;
                                        G1 = xa7.G1(this.x.a.peer);
                                        if (fj3.D(G1)) {
                                            tub O0 = gj7.w1(j5.a(b6f.w0).a).O0(Long.valueOf(-G1));
                                            sd0Var.o(O0);
                                            a = yt5.a(0, O0);
                                            a2 = yt5.a(1, O0);
                                            tubVar = O0;
                                        } else {
                                            qzc b22 = gj7.w1(j5.a(i2).a).b2(Long.valueOf(G1));
                                            sd0Var.p(b22);
                                            a = yt5.l(i2, 0, b22);
                                            a2 = yt5.l(i2, 1, b22);
                                            tubVar = b22;
                                        }
                                        tub tubVar2 = tubVar;
                                        yt5 yt5Var = a;
                                        kh5Var.a.b0(yt5Var, null, (a2 != null || (y = xt5.z().y(a2.f)) == null) ? sd0Var : y, null, tubVar2, 0);
                                        kh5Var.b.b0(yt5Var, "50_50_b", new ColorDrawable(aje.v0(null, aje.ch, false)), null, tubVar2, 0);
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
                                            kh5Var.setVisibility(z16 ? 8 : 0);
                                            kh5Var.setAlpha(this.d0);
                                            hh5Var.invalidate();
                                        } else {
                                            if (!z16 && kh5Var.getVisibility() != 0) {
                                                kh5Var.setVisibility(0);
                                                kh5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new gh5(this, b2));
                                            this.f0.addListener(new jh5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            kh5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(ijfVar, this.x.b);
                                    }
                                    ki5 ki5Var2 = this.q0;
                                    ki5Var2.h = this.x.a;
                                    ki5Var2.c(z3);
                                    if (kh5Var.getVisibility() == 0) {
                                        kh5Var.a(true);
                                    }
                                    oe2 oe2Var10 = this.x;
                                    boolean z17 = oe2Var10.b;
                                    d1c d1cVar2 = oe2Var10.a;
                                    z9 = z17 ? !((e1cVar = d1cVar2.video) == null || !e1cVar.paused) : !((e1cVar2 = d1cVar2.presentation) == null || !e1cVar2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        ijfVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        hh5Var.invalidate();
                                    }
                                    if (mg5.v5 && this.c0) {
                                        if (!ijfVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(ijfVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            oe2 oe2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(oe2Var11.a, oe2Var11.b, ijfVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            oe2 oe2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(oe2Var12.a, oe2Var12.b, ijfVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                oe2 oe2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(oe2Var13.a, oe2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                oe2 oe2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(oe2Var14.a, oe2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (mg5.v5 && ijfVar.c.S) {
                                            f();
                                            cie cieVar = ijfVar.c;
                                            cieVar.a = false;
                                            cieVar.S = false;
                                            ijfVar.setAlpha(0.0f);
                                            hh5Var.e.setAlpha(0.0f);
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
                                    nm.h3(new r45(this, (byte) 15));
                                    fi5Var.requestLayout();
                                    invalidate();
                                }
                                oe2Var3 = this.x;
                                if (oe2Var3.a.self) {
                                }
                                ijf ijfVar22 = hh5Var.d;
                                ijf ijfVar32 = hh5Var.d;
                                ijfVar22.setMirror(false);
                                ijfVar32.setRotateTextureWithScreen(true);
                                ijfVar32.setUseCameraRotation(false);
                                z7 = hh5Var.a;
                                ijfVar = hh5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                oe2 oe2Var92 = this.x;
                                E = ne2.E(oe2Var92.a, oe2Var92.b, ne2Var);
                                kh5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = kh5Var.a;
                                sd0 sd0Var2 = kh5Var.c;
                                imageReceiver2.d = i2;
                                G1 = xa7.G1(this.x.a.peer);
                                if (fj3.D(G1)) {
                                }
                                tub tubVar22 = tubVar;
                                yt5 yt5Var2 = a;
                                kh5Var.a.b0(yt5Var2, null, (a2 != null || (y = xt5.z().y(a2.f)) == null) ? sd0Var2 : y, null, tubVar22, 0);
                                kh5Var.b.b0(yt5Var2, "50_50_b", new ColorDrawable(aje.v0(null, aje.ch, false)), null, tubVar22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(ijfVar, this.x.b);
                                }
                                ki5 ki5Var22 = this.q0;
                                ki5Var22.h = this.x.a;
                                ki5Var22.c(z3);
                                if (kh5Var.getVisibility() == 0) {
                                }
                                oe2 oe2Var102 = this.x;
                                boolean z172 = oe2Var102.b;
                                d1c d1cVar22 = oe2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (mg5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (mg5.v5) {
                                    f();
                                    cie cieVar2 = ijfVar.c;
                                    cieVar2.a = false;
                                    cieVar2.S = false;
                                    ijfVar.setAlpha(0.0f);
                                    hh5Var.e.setAlpha(0.0f);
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
                        oe2Var3 = this.x;
                        if (oe2Var3.a.self) {
                        }
                        ijf ijfVar222 = hh5Var.d;
                        ijf ijfVar322 = hh5Var.d;
                        ijfVar222.setMirror(false);
                        ijfVar322.setRotateTextureWithScreen(true);
                        ijfVar322.setUseCameraRotation(false);
                        z7 = hh5Var.a;
                        ijfVar = hh5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        oe2 oe2Var922 = this.x;
                        E = ne2.E(oe2Var922.a, oe2Var922.b, ne2Var);
                        kh5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = kh5Var.a;
                        sd0 sd0Var22 = kh5Var.c;
                        imageReceiver22.d = i2;
                        G1 = xa7.G1(this.x.a.peer);
                        if (fj3.D(G1)) {
                        }
                        tub tubVar222 = tubVar;
                        yt5 yt5Var22 = a;
                        kh5Var.a.b0(yt5Var22, null, (a2 != null || (y = xt5.z().y(a2.f)) == null) ? sd0Var22 : y, null, tubVar222, 0);
                        kh5Var.b.b0(yt5Var22, "50_50_b", new ColorDrawable(aje.v0(null, aje.ch, false)), null, tubVar222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        ki5 ki5Var222 = this.q0;
                        ki5Var222.h = this.x.a;
                        ki5Var222.c(z3);
                        if (kh5Var.getVisibility() == 0) {
                        }
                        oe2 oe2Var1022 = this.x;
                        boolean z1722 = oe2Var1022.b;
                        d1c d1cVar222 = oe2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (mg5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (mg5.v5) {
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
                    oe2Var3 = this.x;
                    if (oe2Var3.a.self) {
                    }
                    ijf ijfVar2222 = hh5Var.d;
                    ijf ijfVar3222 = hh5Var.d;
                    ijfVar2222.setMirror(false);
                    ijfVar3222.setRotateTextureWithScreen(true);
                    ijfVar3222.setUseCameraRotation(false);
                    z7 = hh5Var.a;
                    ijfVar = hh5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    oe2 oe2Var9222 = this.x;
                    E = ne2.E(oe2Var9222.a, oe2Var9222.b, ne2Var);
                    kh5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = kh5Var.a;
                    sd0 sd0Var222 = kh5Var.c;
                    imageReceiver222.d = i2;
                    G1 = xa7.G1(this.x.a.peer);
                    if (fj3.D(G1)) {
                    }
                    tub tubVar2222 = tubVar;
                    yt5 yt5Var222 = a;
                    kh5Var.a.b0(yt5Var222, null, (a2 != null || (y = xt5.z().y(a2.f)) == null) ? sd0Var222 : y, null, tubVar2222, 0);
                    kh5Var.b.b0(yt5Var222, "50_50_b", new ColorDrawable(aje.v0(null, aje.ch, false)), null, tubVar2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    ki5 ki5Var2222 = this.q0;
                    ki5Var2222.h = this.x.a;
                    ki5Var2222.c(z3);
                    if (kh5Var.getVisibility() == 0) {
                    }
                    oe2 oe2Var10222 = this.x;
                    boolean z17222 = oe2Var10222.b;
                    d1c d1cVar2222 = oe2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (mg5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (mg5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long G13 = xa7.G1(this.x.a.peer);
                if (fj3.D(G13)) {
                    str2 = n6f.r(gj7.w1(j5.a(i2).a).b2(Long.valueOf(G13)));
                } else {
                    tub O02 = gj7.w1(j5.a(i2).a).O0(Long.valueOf(-G13));
                    str2 = O02 != null ? O02.title : str;
                }
                huaVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        oe2Var = this.x;
        oe2Var2 = ne2Var.z;
        hua huaVar2 = this.P;
        if (oe2Var != oe2Var2) {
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
        ki5 ki5Var = this.q0;
        if (ki5Var == null) {
            return;
        }
        if (ki5Var.k) {
            v02 = aje.v0(null, aje.bh, false);
        } else {
            if (!ki5Var.e) {
                v0 = aje.v0(null, aje.Zg, false);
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
                ofFloat.addUpdateListener(new pg5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new cy0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = aje.v0(null, aje.Zg, false);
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
        sg5 sg5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = mg5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = nm.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        sa9 sa9Var = this.a0;
        hua huaVar = this.P;
        if (z3) {
            huaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            sa9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            huaVar.animate().cancel();
            huaVar.setScaleX(1.0f);
            huaVar.setScaleY(1.0f);
            sa9Var.animate().cancel();
            sa9Var.setScaleX(1.0f);
            sa9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (mg5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - nm.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - nm.M(4.0f), TLObject.FLAG_30));
            } else if (mg5.t5) {
                super.onMeasure(vs8.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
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
            if ((!mg5.u5 || this.e == null) && !mg5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - nm.M(344.0f);
            } else if (mg5.u5) {
                M = nm.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (nm.M(14.0f) << 1)) + (mg5.t5 ? -nm.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                sg5Var = this.e;
                if (sg5Var == null) {
                    f = sg5Var.getItemHeight() - nm.M(4.0f);
                    M2 = nm.M(4.0f);
                } else {
                    if (mg5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (mg5.t5 ? 3 : 2);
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
            sg5Var = this.e;
            if (sg5Var == null) {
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
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(120.0f), 0, ro2.p(-16777216, yv7.E1), Shader.TileMode.CLAMP));
        }
        huaVar.setPivotX(0.0f);
        huaVar.setPivotY(huaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        kh5 kh5Var = this.e0;
        kh5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        kh5Var.r = f;
        kh5Var.s = (f - kh5Var.n) / 200.0f;
    }

    public void setPrimaryView(sg5 sg5Var) {
        if (this.c != sg5Var) {
            this.c = sg5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(qg5 qg5Var) {
        if (this.d != qg5Var) {
            this.d = qg5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(sg5 sg5Var) {
        if (this.e != sg5Var) {
            this.e = sg5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
