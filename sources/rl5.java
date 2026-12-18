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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rl5 extends FrameLayout implements wm5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public hm7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final bg2 J;
    public int J0;
    public final rk5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final t3b P;
    public int Q;
    public final bz0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final nl5 a;
    public final ei9 a0;
    public boolean b;
    public final ImageView b0;
    public yk5 c;
    public boolean c0;
    public wk5 d;
    public float d0;
    public yk5 e;
    public final ql5 e0;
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
    public xm5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public cg2 x;
    public final a83 x0;
    public final sm5 y;
    public final Drawable y0;
    public float z0;

    public rl5(sm5 sm5Var, bg2 bg2Var, rk5 rk5Var) {
        super(sm5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = bg2Var;
        int i = rk5Var.a;
        this.O = i;
        a83 a83Var = new a83(sm5Var.getContext(), R.drawable.calls_video, -1);
        this.x0 = a83Var;
        a83Var.a(true, false);
        float f = -cm.M(4.0f);
        float M = cm.M(6.0f);
        float M2 = cm.M(6.0f);
        a83Var.i = f;
        a83Var.j = M;
        a83Var.k = M2;
        a83Var.invalidateSelf();
        float O = cm.O(3.4f);
        a83Var.c.setStrokeWidth(O);
        a83Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = sm5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cm.o());
        textPaint.setTextSize(cm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(cm.o());
        textPaint2.setTextSize(cm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = on6.M0(2131742742, null);
        String M02 = on6.M0(2131742739, null);
        int M3 = cm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(on6.a0("VoipVideoNotAvailable", null, 2131742744, on6.G(ep7.s1(i).q4.W0.f(), "Participants", new Object[0])), textPaint, cm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = on6.M0(2131742740, null);
        nl5 nl5Var = new nl5(this, sm5Var.getContext(), bg2Var, sm5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, rk5Var, M0, textPaint.measureText(M0));
        this.a = nl5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        d7d d7dVar = nl5Var.d;
        d7dVar.setScalingType(scalingType);
        this.y = sm5Var;
        this.K = rk5Var;
        d7dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ol5(this));
        TextureView textureView = nl5Var.e;
        if (textureView != null) {
            d7dVar.setBackgroundRenderer(textureView);
            if (!d7dVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        d7dVar.setAlpha(0.0f);
        addView(nl5Var);
        ql5 ql5Var = new ql5(this, getContext());
        this.e0 = ql5Var;
        addView(ql5Var);
        t3b t3bVar = new t3b(sm5Var.getContext());
        this.P = t3bVar;
        t3bVar.setTextSize(13);
        t3bVar.setTextColor(lq2.o(-1, v18.F3));
        t3bVar.setTypeface(cm.o());
        t3bVar.setFullTextMaxLines(1);
        t3bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(sm5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(t3bVar, zdf.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, zdf.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setColor(j6c.v0(null, j6c.Zg, false));
        frameLayout.setClipChildren(false);
        ei9 ei9Var = new ei9(sm5Var.getContext());
        this.a0 = ei9Var;
        addView(ei9Var, zdf.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(sm5Var.getContext());
        this.b0 = imageView;
        addView(imageView, zdf.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        imageView.setImageDrawable(sm5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = cm.M(19.0f);
        int o = lq2.o(-1, 100);
        w2a g0 = j6c.g0(M4, M4, M4, M4, 0, o, o);
        bz0 bz0Var = new bz0((byte) 4, sm5Var.getContext(), this);
        this.R = bz0Var;
        bz0Var.setText(on6.M0(2131742738, null));
        bz0Var.setTextSize(1, 15.0f);
        bz0Var.setTypeface(cm.o());
        bz0Var.setPadding(cm.M(21.0f), 0, cm.M(21.0f), 0);
        bz0Var.setTextColor(-1);
        bz0Var.setBackground(g0);
        bz0Var.setGravity(17);
        bz0Var.setOnClickListener(new ck5(this, (byte) 1));
        addView(bz0Var, zdf.e(-2, 38, 51));
    }

    public static rl5 c(ArrayList arrayList, mi5 mi5Var, yk5 yk5Var, wk5 wk5Var, yk5 yk5Var2, cg2 cg2Var, bg2 bg2Var, rk5 rk5Var) {
        rl5 rl5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                rl5Var = null;
                break;
            }
            if (cg2Var.equals(((rl5) arrayList.get(i)).x)) {
                rl5Var = (rl5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (rl5Var == null) {
            rl5Var = new rl5(mi5Var, bg2Var, rk5Var);
        }
        if (yk5Var != null) {
            rl5Var.setPrimaryView(yk5Var);
        }
        if (wk5Var != null) {
            rl5Var.setSecondaryView(wk5Var);
        }
        if (yk5Var2 != null) {
            rl5Var.setTabletGridView(yk5Var2);
        }
        return rl5Var;
    }

    @Override // wm5
    public final void a() {
        invalidate();
        k(true);
        ql5 ql5Var = this.e0;
        if (ql5Var.getVisibility() == 0) {
            ql5Var.a(true);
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
                cg2 cg2Var = this.x;
                sharedInstance.removeRemoteSink(cg2Var.a, cg2Var.b);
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
            cg2 cg2Var = this.x;
            boolean z = cg2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = cg2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long C1 = ug7.C1(this.x.a.peer);
                cg2 cg2Var2 = this.x;
                boolean z2 = cg2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && cg2Var2.b) {
                    imageReceiver.f0(new rt7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (C1 > 0) {
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(C1));
                    qy5 l = qy5.l(i, 1, X1);
                    int c = X1 != null ? ld0.c(X1.id) : lq2.f(0.2f, -16777216, -1);
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lq2.f(0.2f, c, -16777216), lq2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-C1));
                qy5 a = qy5.a(1, M0);
                int c2 = M0 != null ? ld0.c(M0.id) : lq2.f(0.2f, -16777216, -1);
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lq2.f(0.2f, c2, -16777216), lq2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        sm5 sm5Var = this.y;
        nl5 nl5Var = this.a;
        if (z) {
            float y = (nl5Var.getY() + nl5Var.getMeasuredHeight()) - nl5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            ei9 ei9Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - sm5Var.n);
                ei9Var.setAlpha(1.0f - sm5Var.n);
            } else if (this.b || this.r) {
                if (!rk5.t5 && !rk5.u5) {
                    measuredHeight = le9.e(1.0f, sm5Var.d0, cm.M(90.0f) * sm5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                ei9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - sm5Var.c);
                ei9Var.setAlpha(1.0f - sm5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                ei9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            t3b t3bVar = this.P;
            if (z3 || this.r) {
                t3bVar.setFullAlpha(sm5Var.c);
            } else {
                t3bVar.setFullAlpha(0.0f);
            }
            ei9Var.setTranslationX(frameLayout.getX());
            ei9Var.setTranslationY(measuredHeight - cm.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((nl5Var.getMeasuredWidth() - (nl5Var.S * 2.0f)) - cm.M(32.0f));
                imageView.setTranslationY(measuredHeight - cm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - sm5Var.c, 1.0f - sm5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : cm.M(6.0f) * sm5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            xm5 xm5Var = this.q0;
            if (xm5Var != null) {
                boolean z4 = xm5Var.e;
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
            float f5 = (1.0f - sm5Var.n) * (1.0f - sm5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = cm.P;
                rectF.set(nl5Var.getX() + nl5Var.S, nl5Var.getY() + nl5Var.R, (nl5Var.getX() + nl5Var.getMeasuredWidth()) - nl5Var.S, (nl5Var.getY() + nl5Var.getMeasuredHeight()) - nl5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = nl5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cm.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.s0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        xm5 xm5Var = this.q0;
        if (xm5Var != null) {
            this.K.k4.add(xm5Var);
            this.q0.b();
            xm5 xm5Var2 = this.q0;
            xm5Var2.c = null;
            xm5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        qa5 qa5Var = new qa5((Object) this, (byte) 7);
        k5c k5cVar = this.a.d.c;
        synchronized (k5cVar.c) {
            try {
                c1 c1Var = k5cVar.d;
                if (c1Var != null) {
                    c1Var.post(new gyc(k5cVar, qa5Var, (byte) 16));
                }
            } catch (Exception e) {
                pj4.g(e, true);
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
        long C1 = ug7.C1(this.x.a.peer);
        boolean D = gl3.D(C1);
        int i = ztc.w0;
        return D ? muc.r(ep7.s1(k5.a(i).a).X1(Long.valueOf(C1))) : ep7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public yk5 getPrimaryView() {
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
        yk5 yk5Var = this.c;
        if (yk5Var != null) {
            yk5Var.invalidate();
            rk5 rk5Var = this.K;
            if (rk5Var.L4 == this.c) {
                rk5Var.b.invalidate();
            }
        }
        wk5 wk5Var = this.d;
        if (wk5Var != null) {
            wk5Var.invalidate();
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
        xm5 xm5Var;
        boolean z2;
        boolean z3;
        cg2 cg2Var;
        cg2 cg2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        cg2 cg2Var3;
        boolean z7;
        d7d d7dVar;
        boolean E;
        ql5 ql5Var;
        long C1;
        qy5 a;
        qy5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        cg2 cg2Var4;
        yk5 yk5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((yk5Var = this.c) != null || this.d != null || this.e != null)) {
            if (yk5Var != null) {
                this.x = yk5Var.getParticipant();
            } else {
                yk5 yk5Var2 = this.e;
                if (yk5Var2 != null) {
                    this.x = yk5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        ei9 ei9Var = this.a0;
        bg2 bg2Var = this.J;
        sm5 sm5Var = this.y;
        nl5 nl5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (rk5.v5 || (cg2Var4 = this.x) == null || (this.d == null && (!bg2.E(cg2Var4.a, cg2Var4.b, bg2Var) || (!bg2Var.x && this.x != bg2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = hwa.o() <= 0;
                    if (nl5Var.f0 == null && z11) {
                        if (z12) {
                            sm5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new px((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (sm5Var.s) {
                            hm7 hm7Var = this.D0;
                            if (hm7Var != null) {
                                cm.r(hm7Var);
                                this.D0 = null;
                            }
                            hm7 hm7Var2 = new hm7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = hm7Var2;
                            cm.f3(hm7Var2);
                        } else {
                            if (z12) {
                                sm5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            sm5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        cg2 cg2Var5 = this.x;
                        sharedInstance.removeRemoteSink(cg2Var5.a, cg2Var5.b);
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
            yk5 yk5Var3 = this.c;
            if (yk5Var3 != null || this.d != null || this.e != null || this.b) {
                if (yk5Var3 != null) {
                    this.x = yk5Var3.getParticipant();
                } else {
                    wk5 wk5Var = this.d;
                    if (wk5Var != null) {
                        this.x = wk5Var.getVideoParticipant();
                    } else {
                        yk5 yk5Var4 = this.e;
                        if (yk5Var4 != null) {
                            this.x = yk5Var4.getParticipant();
                        }
                    }
                }
                cg2 cg2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = cg2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((bg2Var.x || cg2Var6 == bg2Var.z) && bg2.E(groupCallParticipant, cg2Var6.b, bg2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    cg2 cg2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(cg2Var7.a, cg2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        cg2 cg2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(cg2Var8.a, cg2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                rk5 rk5Var = this.K;
                if (rk5Var.k4.size() > 0) {
                    xm5Var = (xm5) nk4.n(1, rk5Var.k4);
                    this.q0 = xm5Var;
                } else {
                    xm5Var = new xm5();
                    this.q0 = xm5Var;
                }
                xm5Var.g = this;
                xm5Var.c = ei9Var;
                xm5Var.c(false);
                k(false);
                hm7 hm7Var3 = this.D0;
                if (hm7Var3 != null) {
                    cm.r(hm7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    sm5Var.addView(this, zdf.e(46, 46, 51));
                    sm5Var.L.add(this);
                    long C12 = ug7.C1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = sm5Var.x;
                    longSparseIntArray.put(C12, longSparseIntArray.get(C12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (nl5Var.f0 != null || this.d == null || this.c != null || nl5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new pl5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                cg2Var = this.x;
                cg2Var2 = bg2Var.z;
                t3b t3bVar = this.P;
                if (cg2Var != cg2Var2) {
                    if (t3bVar.getVisibility() != 4) {
                        t3bVar.setVisibility(4);
                        ei9Var.setVisibility(4);
                    }
                } else if (t3bVar.getVisibility() != 0) {
                    t3bVar.setVisibility(0);
                    ei9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = rk5.u5 && (!sm5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        wk5 wk5Var2 = this.d;
                        if (wk5Var2 == null || this.c != null || sm5Var.b) {
                            if (!this.h) {
                                if (wk5Var2 == null || this.c != null) {
                                    yk5 yk5Var5 = this.e;
                                    if (yk5Var5 == null || !z14) {
                                        yk5 yk5Var6 = this.c;
                                        if ((yk5Var6 == null || wk5Var2 != null) && this.n) {
                                            if (yk5Var6 != null) {
                                                i = cm.M(80.0f);
                                            }
                                        } else if (yk5Var6 != null) {
                                            f = yk5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = cm.M(46.0f);
                                        }
                                    } else {
                                        float f2 = yk5Var5.a;
                                        z6 = yk5Var5.b.e.size();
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
                                            nl5Var.requestLayout();
                                        } else {
                                            nl5Var.a();
                                            this.s = true;
                                        }
                                        cm.f3(new ff5(this, (byte) 7));
                                        sm5Var.requestLayout();
                                        invalidate();
                                    }
                                    cg2Var3 = this.x;
                                    if (cg2Var3.a.self || cg2Var3.b || VoIPService.getSharedInstance() == null) {
                                        d7d d7dVar2 = nl5Var.d;
                                        d7d d7dVar3 = nl5Var.d;
                                        d7dVar2.setMirror(false);
                                        d7dVar3.setRotateTextureWithScreen(true);
                                        d7dVar3.setUseCameraRotation(false);
                                    } else {
                                        d7d d7dVar4 = nl5Var.d;
                                        d7d d7dVar5 = nl5Var.d;
                                        d7dVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        d7dVar5.setRotateTextureWithScreen(true);
                                        d7dVar5.setUseCameraRotation(true);
                                    }
                                    z7 = nl5Var.a;
                                    d7dVar = nl5Var.d;
                                    if (!z7) {
                                        ((WindowManager) nl5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        d7dVar.setMaxTextureSize(0);
                                    } else {
                                        d7dVar.setMaxTextureSize(720);
                                    }
                                    cg2 cg2Var9 = this.x;
                                    E = bg2.E(cg2Var9.a, cg2Var9.b, bg2Var);
                                    ql5Var = this.e0;
                                    if (E || !(bg2Var.x || this.x == bg2Var.z)) {
                                        ImageReceiver imageReceiver = ql5Var.a;
                                        ld0 ld0Var = ql5Var.c;
                                        imageReceiver.d = i2;
                                        C1 = ug7.C1(this.x.a.peer);
                                        if (gl3.D(C1)) {
                                            TLRPC.Chat M0 = ep7.s1(k5.a(ztc.w0).a).M0(Long.valueOf(-C1));
                                            ld0Var.p(M0);
                                            a = qy5.a(0, M0);
                                            a2 = qy5.a(1, M0);
                                            chat = M0;
                                        } else {
                                            TLRPC.User X1 = ep7.s1(k5.a(i2).a).X1(Long.valueOf(C1));
                                            ld0Var.q(X1);
                                            a = qy5.l(i2, 0, X1);
                                            a2 = qy5.l(i2, 1, X1);
                                            chat = X1;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        qy5 qy5Var = a;
                                        ql5Var.a.c0(qy5Var, null, (a2 != null || (y = py5.z().y(a2.f)) == null) ? ld0Var : y, null, chat2, 0);
                                        ql5Var.b.c0(qy5Var, "50_50_b", new ColorDrawable(j6c.v0(null, j6c.ch, false)), null, chat2, 0);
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
                                            ql5Var.setVisibility(z16 ? 8 : 0);
                                            ql5Var.setAlpha(this.d0);
                                            nl5Var.invalidate();
                                        } else {
                                            if (!z16 && ql5Var.getVisibility() != 0) {
                                                ql5Var.setVisibility(0);
                                                ql5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new ml5(this, b2));
                                            this.f0.addListener(new pl5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            ql5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(d7dVar, this.x.b);
                                    }
                                    xm5 xm5Var2 = this.q0;
                                    xm5Var2.h = this.x.a;
                                    xm5Var2.c(z3);
                                    if (ql5Var.getVisibility() == 0) {
                                        ql5Var.a(true);
                                    }
                                    cg2 cg2Var10 = this.x;
                                    boolean z17 = cg2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = cg2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        d7dVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        nl5Var.invalidate();
                                    }
                                    if (rk5.v5 && this.c0) {
                                        if (!d7dVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(d7dVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            cg2 cg2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(cg2Var11.a, cg2Var11.b, d7dVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            cg2 cg2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(cg2Var12.a, cg2Var12.b, d7dVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                cg2 cg2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(cg2Var13.a, cg2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                cg2 cg2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(cg2Var14.a, cg2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (rk5.v5 && d7dVar.c.S) {
                                            f();
                                            k5c k5cVar = d7dVar.c;
                                            k5cVar.a = false;
                                            k5cVar.S = false;
                                            d7dVar.setAlpha(0.0f);
                                            nl5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = cm.M(80.0f);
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
                                    cm.f3(new ff5(this, (byte) 7));
                                    sm5Var.requestLayout();
                                    invalidate();
                                }
                                cg2Var3 = this.x;
                                if (cg2Var3.a.self) {
                                }
                                d7d d7dVar22 = nl5Var.d;
                                d7d d7dVar32 = nl5Var.d;
                                d7dVar22.setMirror(false);
                                d7dVar32.setRotateTextureWithScreen(true);
                                d7dVar32.setUseCameraRotation(false);
                                z7 = nl5Var.a;
                                d7dVar = nl5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                cg2 cg2Var92 = this.x;
                                E = bg2.E(cg2Var92.a, cg2Var92.b, bg2Var);
                                ql5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = ql5Var.a;
                                ld0 ld0Var2 = ql5Var.c;
                                imageReceiver2.d = i2;
                                C1 = ug7.C1(this.x.a.peer);
                                if (gl3.D(C1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                qy5 qy5Var2 = a;
                                ql5Var.a.c0(qy5Var2, null, (a2 != null || (y = py5.z().y(a2.f)) == null) ? ld0Var2 : y, null, chat22, 0);
                                ql5Var.b.c0(qy5Var2, "50_50_b", new ColorDrawable(j6c.v0(null, j6c.ch, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(d7dVar, this.x.b);
                                }
                                xm5 xm5Var22 = this.q0;
                                xm5Var22.h = this.x.a;
                                xm5Var22.c(z3);
                                if (ql5Var.getVisibility() == 0) {
                                }
                                cg2 cg2Var102 = this.x;
                                boolean z172 = cg2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = cg2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (rk5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (rk5.v5) {
                                    f();
                                    k5c k5cVar2 = d7dVar.c;
                                    k5cVar2.a = false;
                                    k5cVar2.S = false;
                                    d7dVar.setAlpha(0.0f);
                                    nl5Var.e.setAlpha(0.0f);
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
                        cg2Var3 = this.x;
                        if (cg2Var3.a.self) {
                        }
                        d7d d7dVar222 = nl5Var.d;
                        d7d d7dVar322 = nl5Var.d;
                        d7dVar222.setMirror(false);
                        d7dVar322.setRotateTextureWithScreen(true);
                        d7dVar322.setUseCameraRotation(false);
                        z7 = nl5Var.a;
                        d7dVar = nl5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        cg2 cg2Var922 = this.x;
                        E = bg2.E(cg2Var922.a, cg2Var922.b, bg2Var);
                        ql5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = ql5Var.a;
                        ld0 ld0Var22 = ql5Var.c;
                        imageReceiver22.d = i2;
                        C1 = ug7.C1(this.x.a.peer);
                        if (gl3.D(C1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        qy5 qy5Var22 = a;
                        ql5Var.a.c0(qy5Var22, null, (a2 != null || (y = py5.z().y(a2.f)) == null) ? ld0Var22 : y, null, chat222, 0);
                        ql5Var.b.c0(qy5Var22, "50_50_b", new ColorDrawable(j6c.v0(null, j6c.ch, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        xm5 xm5Var222 = this.q0;
                        xm5Var222.h = this.x.a;
                        xm5Var222.c(z3);
                        if (ql5Var.getVisibility() == 0) {
                        }
                        cg2 cg2Var1022 = this.x;
                        boolean z1722 = cg2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = cg2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (rk5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (rk5.v5) {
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
                    cg2Var3 = this.x;
                    if (cg2Var3.a.self) {
                    }
                    d7d d7dVar2222 = nl5Var.d;
                    d7d d7dVar3222 = nl5Var.d;
                    d7dVar2222.setMirror(false);
                    d7dVar3222.setRotateTextureWithScreen(true);
                    d7dVar3222.setUseCameraRotation(false);
                    z7 = nl5Var.a;
                    d7dVar = nl5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    cg2 cg2Var9222 = this.x;
                    E = bg2.E(cg2Var9222.a, cg2Var9222.b, bg2Var);
                    ql5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = ql5Var.a;
                    ld0 ld0Var222 = ql5Var.c;
                    imageReceiver222.d = i2;
                    C1 = ug7.C1(this.x.a.peer);
                    if (gl3.D(C1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    qy5 qy5Var222 = a;
                    ql5Var.a.c0(qy5Var222, null, (a2 != null || (y = py5.z().y(a2.f)) == null) ? ld0Var222 : y, null, chat2222, 0);
                    ql5Var.b.c0(qy5Var222, "50_50_b", new ColorDrawable(j6c.v0(null, j6c.ch, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    xm5 xm5Var2222 = this.q0;
                    xm5Var2222.h = this.x.a;
                    xm5Var2222.c(z3);
                    if (ql5Var.getVisibility() == 0) {
                    }
                    cg2 cg2Var10222 = this.x;
                    boolean z17222 = cg2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = cg2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (rk5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (rk5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long C13 = ug7.C1(this.x.a.peer);
                if (gl3.D(C13)) {
                    str2 = muc.r(ep7.s1(k5.a(i2).a).X1(Long.valueOf(C13)));
                } else {
                    TLRPC.Chat M02 = ep7.s1(k5.a(i2).a).M0(Long.valueOf(-C13));
                    str2 = M02 != null ? M02.title : str;
                }
                t3bVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        cg2Var = this.x;
        cg2Var2 = bg2Var.z;
        t3b t3bVar2 = this.P;
        if (cg2Var != cg2Var2) {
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
        xm5 xm5Var = this.q0;
        if (xm5Var == null) {
            return;
        }
        if (xm5Var.k) {
            v02 = j6c.v0(null, j6c.bh, false);
        } else {
            if (!xm5Var.e) {
                v0 = j6c.v0(null, j6c.Zg, false);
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
                ofFloat.addUpdateListener(new vk5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new iy0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = j6c.v0(null, j6c.Zg, false);
        }
        i = v02;
        v0 = i;
        if (this.F0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - cm.M(6.0f);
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
        yk5 yk5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = rk5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = cm.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        ei9 ei9Var = this.a0;
        t3b t3bVar = this.P;
        if (z3) {
            t3bVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            ei9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            t3bVar.animate().cancel();
            t3bVar.setScaleX(1.0f);
            t3bVar.setScaleY(1.0f);
            ei9Var.animate().cancel();
            ei9Var.setScaleX(1.0f);
            ei9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (rk5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - cm.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - cm.M(4.0f), TLObject.FLAG_30));
            } else if (rk5.t5) {
                super.onMeasure(wz8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - cm.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.z0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (cm.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.L) {
            this.z0 = 1.0f;
            int i4 = 6;
            if ((!rk5.u5 || this.e == null) && !rk5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - cm.M(344.0f);
            } else if (rk5.u5) {
                M = cm.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (cm.M(14.0f) << 1)) + (rk5.t5 ? -cm.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                yk5Var = this.e;
                if (yk5Var == null) {
                    f = yk5Var.getItemHeight() - cm.M(4.0f);
                    M2 = cm.M(4.0f);
                } else {
                    if (rk5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (rk5.t5 ? 3 : 2);
                    }
                    M2 = cm.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.b0.getVisibility() != 0 ? f3 - cm.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.M / i4) * size;
            yk5Var = this.e;
            if (yk5Var == null) {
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
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(120.0f), 0, lq2.o(-16777216, v18.E1), Shader.TileMode.CLAMP));
        }
        t3bVar.setPivotX(0.0f);
        t3bVar.setPivotY(t3bVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        ql5 ql5Var = this.e0;
        ql5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        ql5Var.r = f;
        ql5Var.s = (f - ql5Var.n) / 200.0f;
    }

    public void setPrimaryView(yk5 yk5Var) {
        if (this.c != yk5Var) {
            this.c = yk5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(wk5 wk5Var) {
        if (this.d != wk5Var) {
            this.d = wk5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(yk5 yk5Var) {
        if (this.e != yk5Var) {
            this.e = yk5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
