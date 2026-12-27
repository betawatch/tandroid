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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pm5 extends FrameLayout implements un5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public pn7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final wg2 J;
    public int J0;
    public final pl5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final i5b P;
    public int Q;
    public final vz0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final lm5 a;
    public final tj9 a0;
    public boolean b;
    public final ImageView b0;
    public wl5 c;
    public boolean c0;
    public ul5 d;
    public float d0;
    public wl5 e;
    public final om5 e0;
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
    public vn5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public xg2 x;
    public final v83 x0;
    public final qn5 y;
    public final Drawable y0;
    public float z0;

    public pm5(qn5 qn5Var, wg2 wg2Var, pl5 pl5Var) {
        super(qn5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = wg2Var;
        int i = pl5Var.a;
        this.O = i;
        v83 v83Var = new v83(qn5Var.getContext(), R.drawable.calls_video);
        this.x0 = v83Var;
        v83Var.a(true, false);
        float f = -an.M(4.0f);
        float M = an.M(6.0f);
        float M2 = an.M(6.0f);
        v83Var.i = f;
        v83Var.j = M;
        v83Var.k = M2;
        v83Var.invalidateSelf();
        float O = an.O(3.4f);
        v83Var.c.setStrokeWidth(O);
        v83Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = qn5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(an.o());
        textPaint2.setTextSize(an.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = qo6.M0(2131742669, null);
        String M02 = qo6.M0(2131742666, null);
        int M3 = an.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(qo6.a0("VoipVideoNotAvailable", null, 2131742671, qo6.G(kq7.w1(i).r4.d1.f(), "Participants", new Object[0])), textPaint, an.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = qo6.M0(2131742667, null);
        lm5 lm5Var = new lm5(this, qn5Var.getContext(), wg2Var, qn5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, pl5Var, M0, textPaint.measureText(M0));
        this.a = lm5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        wse wseVar = lm5Var.d;
        wseVar.setScalingType(scalingType);
        this.y = qn5Var;
        this.K = pl5Var;
        wseVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new mm5(this));
        TextureView textureView = lm5Var.e;
        if (textureView != null) {
            wseVar.setBackgroundRenderer(textureView);
            if (!wseVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        wseVar.setAlpha(0.0f);
        addView(lm5Var);
        om5 om5Var = new om5(this, getContext());
        this.e0 = om5Var;
        addView(om5Var);
        i5b i5bVar = new i5b(qn5Var.getContext());
        this.P = i5bVar;
        i5bVar.setTextSize(13);
        i5bVar.setTextColor(gr2.p(-1, e38.F3));
        i5bVar.setTypeface(an.o());
        i5bVar.setFullTextMaxLines(1);
        i5bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(qn5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(i5bVar, tzg.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, tzg.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setColor(ord.v0(null, ord.Zg, false));
        frameLayout.setClipChildren(false);
        tj9 tj9Var = new tj9(qn5Var.getContext());
        this.a0 = tj9Var;
        addView(tj9Var, tzg.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(qn5Var.getContext());
        this.b0 = imageView;
        addView(imageView, tzg.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        imageView.setImageDrawable(qn5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = an.M(19.0f);
        int p = gr2.p(-1, 100);
        e4a h0 = ord.h0(M4, M4, M4, M4, 0, p, p);
        vz0 vz0Var = new vz0((byte) 4, qn5Var.getContext(), this);
        this.R = vz0Var;
        vz0Var.setText(qo6.M0(2131742665, null));
        vz0Var.setTextSize(1, 15.0f);
        vz0Var.setTypeface(an.o());
        vz0Var.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
        vz0Var.setTextColor(-1);
        vz0Var.setBackground(h0);
        vz0Var.setGravity(17);
        vz0Var.setOnClickListener(new t75(this, (byte) 3));
        addView(vz0Var, tzg.e(-2, 38, 51));
    }

    public static pm5 c(ArrayList arrayList, kj5 kj5Var, wl5 wl5Var, ul5 ul5Var, wl5 wl5Var2, xg2 xg2Var, wg2 wg2Var, pl5 pl5Var) {
        pm5 pm5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                pm5Var = null;
                break;
            }
            if (xg2Var.equals(((pm5) arrayList.get(i)).x)) {
                pm5Var = (pm5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (pm5Var == null) {
            pm5Var = new pm5(kj5Var, wg2Var, pl5Var);
        }
        if (wl5Var != null) {
            pm5Var.setPrimaryView(wl5Var);
        }
        if (ul5Var != null) {
            pm5Var.setSecondaryView(ul5Var);
        }
        if (wl5Var2 != null) {
            pm5Var.setTabletGridView(wl5Var2);
        }
        return pm5Var;
    }

    @Override // un5
    public final void a() {
        invalidate();
        k(true);
        om5 om5Var = this.e0;
        if (om5Var.getVisibility() == 0) {
            om5Var.a(true);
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
                xg2 xg2Var = this.x;
                sharedInstance.removeRemoteSink(xg2Var.a, xg2Var.b);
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
            xg2 xg2Var = this.x;
            boolean z = xg2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = xg2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long F1 = vh7.F1(this.x.a.peer);
                xg2 xg2Var2 = this.x;
                boolean z2 = xg2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && xg2Var2.b) {
                    imageReceiver.f0(new zu7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (F1 > 0) {
                    TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(F1));
                    oz5 l = oz5.l(i, 1, b2);
                    int c = b2 != null ? je0.c(b2.id) : gr2.f(0.2f, -16777216, -1);
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{gr2.f(0.2f, c, -16777216), gr2.f(0.4f, c, -16777216)}), null, b2, 0);
                    return;
                }
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-F1));
                oz5 a = oz5.a(1, O0);
                int c2 = O0 != null ? je0.c(O0.id) : gr2.f(0.2f, -16777216, -1);
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{gr2.f(0.2f, c2, -16777216), gr2.f(0.4f, c2, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        qn5 qn5Var = this.y;
        lm5 lm5Var = this.a;
        if (z) {
            float y = (lm5Var.getY() + lm5Var.getMeasuredHeight()) - lm5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            tj9 tj9Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - qn5Var.n);
                tj9Var.setAlpha(1.0f - qn5Var.n);
            } else if (this.b || this.r) {
                if (!pl5.t5 && !pl5.u5) {
                    measuredHeight = de9.d(1.0f, qn5Var.d0, an.M(90.0f) * qn5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                tj9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - qn5Var.c);
                tj9Var.setAlpha(1.0f - qn5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                tj9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            i5b i5bVar = this.P;
            if (z3 || this.r) {
                i5bVar.setFullAlpha(qn5Var.c);
            } else {
                i5bVar.setFullAlpha(0.0f);
            }
            tj9Var.setTranslationX(frameLayout.getX());
            tj9Var.setTranslationY(measuredHeight - an.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((lm5Var.getMeasuredWidth() - (lm5Var.S * 2.0f)) - an.M(32.0f));
                imageView.setTranslationY(measuredHeight - an.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - qn5Var.c, 1.0f - qn5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : an.M(6.0f) * qn5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            vn5 vn5Var = this.q0;
            if (vn5Var != null) {
                boolean z4 = vn5Var.e;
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
            float f5 = (1.0f - qn5Var.n) * (1.0f - qn5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / an.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = an.P;
                rectF.set(lm5Var.getX() + lm5Var.S, lm5Var.getY() + lm5Var.R, (lm5Var.getX() + lm5Var.getMeasuredWidth()) - lm5Var.S, (lm5Var.getY() + lm5Var.getMeasuredHeight()) - lm5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = lm5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / an.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.s0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        vn5 vn5Var = this.q0;
        if (vn5Var != null) {
            this.K.k4.add(vn5Var);
            this.q0.b();
            vn5 vn5Var2 = this.q0;
            vn5Var2.c = null;
            vn5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        t55 t55Var = new t55((Object) this, (byte) 11);
        qqd qqdVar = this.a.d.c;
        synchronized (qqdVar.c) {
            try {
                c1 c1Var = qqdVar.d;
                if (c1Var != null) {
                    c1Var.post(new mge(qqdVar, t55Var, (byte) 26));
                }
            } catch (Exception e) {
                mk4.g(e, true);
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
        long F1 = vh7.F1(this.x.a.peer);
        boolean D = dm3.D(F1);
        int i = mfe.w0;
        return D ? zfe.r(kq7.w1(k5.a(i).a).b2(Long.valueOf(F1))) : kq7.w1(k5.a(i).a).O0(Long.valueOf(-F1)).title;
    }

    public wl5 getPrimaryView() {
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
        wl5 wl5Var = this.c;
        if (wl5Var != null) {
            wl5Var.invalidate();
            pl5 pl5Var = this.K;
            if (pl5Var.L4 == this.c) {
                pl5Var.b.invalidate();
            }
        }
        ul5 ul5Var = this.d;
        if (ul5Var != null) {
            ul5Var.invalidate();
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
        vn5 vn5Var;
        boolean z2;
        boolean z3;
        xg2 xg2Var;
        xg2 xg2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        xg2 xg2Var3;
        boolean z7;
        wse wseVar;
        boolean E;
        om5 om5Var;
        long F1;
        oz5 a;
        oz5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        xg2 xg2Var4;
        wl5 wl5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((wl5Var = this.c) != null || this.d != null || this.e != null)) {
            if (wl5Var != null) {
                this.x = wl5Var.getParticipant();
            } else {
                wl5 wl5Var2 = this.e;
                if (wl5Var2 != null) {
                    this.x = wl5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        tj9 tj9Var = this.a0;
        wg2 wg2Var = this.J;
        qn5 qn5Var = this.y;
        lm5 lm5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (pl5.v5 || (xg2Var4 = this.x) == null || (this.d == null && (!wg2.E(xg2Var4.a, xg2Var4.b, wg2Var) || (!wg2Var.x && this.x != wg2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = pxa.o() <= 0;
                    if (lm5Var.f0 == null && z11) {
                        if (z12) {
                            qn5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new oy((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (qn5Var.s) {
                            pn7 pn7Var = this.D0;
                            if (pn7Var != null) {
                                an.r(pn7Var);
                                this.D0 = null;
                            }
                            pn7 pn7Var2 = new pn7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = pn7Var2;
                            an.h3(pn7Var2);
                        } else {
                            if (z12) {
                                qn5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            qn5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        xg2 xg2Var5 = this.x;
                        sharedInstance.removeRemoteSink(xg2Var5.a, xg2Var5.b);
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
            wl5 wl5Var3 = this.c;
            if (wl5Var3 != null || this.d != null || this.e != null || this.b) {
                if (wl5Var3 != null) {
                    this.x = wl5Var3.getParticipant();
                } else {
                    ul5 ul5Var = this.d;
                    if (ul5Var != null) {
                        this.x = ul5Var.getVideoParticipant();
                    } else {
                        wl5 wl5Var4 = this.e;
                        if (wl5Var4 != null) {
                            this.x = wl5Var4.getParticipant();
                        }
                    }
                }
                xg2 xg2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = xg2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((wg2Var.x || xg2Var6 == wg2Var.z) && wg2.E(groupCallParticipant, xg2Var6.b, wg2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    xg2 xg2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(xg2Var7.a, xg2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        xg2 xg2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(xg2Var8.a, xg2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                pl5 pl5Var = this.K;
                if (pl5Var.k4.size() > 0) {
                    vn5Var = (vn5) kl4.n(1, pl5Var.k4);
                    this.q0 = vn5Var;
                } else {
                    vn5Var = new vn5();
                    this.q0 = vn5Var;
                }
                vn5Var.g = this;
                vn5Var.c = tj9Var;
                vn5Var.c(false);
                k(false);
                pn7 pn7Var3 = this.D0;
                if (pn7Var3 != null) {
                    an.r(pn7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    qn5Var.addView(this, tzg.e(46, 46, 51));
                    qn5Var.L.add(this);
                    long F12 = vh7.F1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = qn5Var.x;
                    longSparseIntArray.put(F12, longSparseIntArray.get(F12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (lm5Var.f0 != null || this.d == null || this.c != null || lm5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new nm5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                xg2Var = this.x;
                xg2Var2 = wg2Var.z;
                i5b i5bVar = this.P;
                if (xg2Var != xg2Var2) {
                    if (i5bVar.getVisibility() != 4) {
                        i5bVar.setVisibility(4);
                        tj9Var.setVisibility(4);
                    }
                } else if (i5bVar.getVisibility() != 0) {
                    i5bVar.setVisibility(0);
                    tj9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = pl5.u5 && (!qn5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        ul5 ul5Var2 = this.d;
                        if (ul5Var2 == null || this.c != null || qn5Var.b) {
                            if (!this.h) {
                                if (ul5Var2 == null || this.c != null) {
                                    wl5 wl5Var5 = this.e;
                                    if (wl5Var5 == null || !z14) {
                                        wl5 wl5Var6 = this.c;
                                        if ((wl5Var6 == null || ul5Var2 != null) && this.n) {
                                            if (wl5Var6 != null) {
                                                i = an.M(80.0f);
                                            }
                                        } else if (wl5Var6 != null) {
                                            f = wl5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = an.M(46.0f);
                                        }
                                    } else {
                                        float f2 = wl5Var5.a;
                                        z6 = wl5Var5.b.e.size();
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
                                            lm5Var.requestLayout();
                                        } else {
                                            lm5Var.a();
                                            this.s = true;
                                        }
                                        an.h3(new lb5(this, (byte) 13));
                                        qn5Var.requestLayout();
                                        invalidate();
                                    }
                                    xg2Var3 = this.x;
                                    if (xg2Var3.a.self || xg2Var3.b || VoIPService.getSharedInstance() == null) {
                                        wse wseVar2 = lm5Var.d;
                                        wse wseVar3 = lm5Var.d;
                                        wseVar2.setMirror(false);
                                        wseVar3.setRotateTextureWithScreen(true);
                                        wseVar3.setUseCameraRotation(false);
                                    } else {
                                        wse wseVar4 = lm5Var.d;
                                        wse wseVar5 = lm5Var.d;
                                        wseVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        wseVar5.setRotateTextureWithScreen(true);
                                        wseVar5.setUseCameraRotation(true);
                                    }
                                    z7 = lm5Var.a;
                                    wseVar = lm5Var.d;
                                    if (!z7) {
                                        ((WindowManager) lm5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        wseVar.setMaxTextureSize(0);
                                    } else {
                                        wseVar.setMaxTextureSize(720);
                                    }
                                    xg2 xg2Var9 = this.x;
                                    E = wg2.E(xg2Var9.a, xg2Var9.b, wg2Var);
                                    om5Var = this.e0;
                                    if (E || !(wg2Var.x || this.x == wg2Var.z)) {
                                        ImageReceiver imageReceiver = om5Var.a;
                                        je0 je0Var = om5Var.c;
                                        imageReceiver.d = i2;
                                        F1 = vh7.F1(this.x.a.peer);
                                        if (dm3.D(F1)) {
                                            TLRPC.Chat O0 = kq7.w1(k5.a(mfe.w0).a).O0(Long.valueOf(-F1));
                                            je0Var.p(O0);
                                            a = oz5.a(0, O0);
                                            a2 = oz5.a(1, O0);
                                            chat = O0;
                                        } else {
                                            TLRPC.User b22 = kq7.w1(k5.a(i2).a).b2(Long.valueOf(F1));
                                            je0Var.q(b22);
                                            a = oz5.l(i2, 0, b22);
                                            a2 = oz5.l(i2, 1, b22);
                                            chat = b22;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        oz5 oz5Var = a;
                                        om5Var.a.c0(oz5Var, null, (a2 != null || (y = nz5.z().y(a2.f)) == null) ? je0Var : y, null, chat2, 0);
                                        om5Var.b.c0(oz5Var, "50_50_b", new ColorDrawable(ord.v0(null, ord.ch, false)), null, chat2, 0);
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
                                            om5Var.setVisibility(z16 ? 8 : 0);
                                            om5Var.setAlpha(this.d0);
                                            lm5Var.invalidate();
                                        } else {
                                            if (!z16 && om5Var.getVisibility() != 0) {
                                                om5Var.setVisibility(0);
                                                om5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new km5(this, b2));
                                            this.f0.addListener(new nm5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            om5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(wseVar, this.x.b);
                                    }
                                    vn5 vn5Var2 = this.q0;
                                    vn5Var2.h = this.x.a;
                                    vn5Var2.c(z3);
                                    if (om5Var.getVisibility() == 0) {
                                        om5Var.a(true);
                                    }
                                    xg2 xg2Var10 = this.x;
                                    boolean z17 = xg2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = xg2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        wseVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        lm5Var.invalidate();
                                    }
                                    if (pl5.v5 && this.c0) {
                                        if (!wseVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(wseVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            xg2 xg2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(xg2Var11.a, xg2Var11.b, wseVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            xg2 xg2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(xg2Var12.a, xg2Var12.b, wseVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                xg2 xg2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(xg2Var13.a, xg2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                xg2 xg2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(xg2Var14.a, xg2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (pl5.v5 && wseVar.c.S) {
                                            f();
                                            qqd qqdVar = wseVar.c;
                                            qqdVar.a = false;
                                            qqdVar.S = false;
                                            wseVar.setAlpha(0.0f);
                                            lm5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = an.M(80.0f);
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
                                    an.h3(new lb5(this, (byte) 13));
                                    qn5Var.requestLayout();
                                    invalidate();
                                }
                                xg2Var3 = this.x;
                                if (xg2Var3.a.self) {
                                }
                                wse wseVar22 = lm5Var.d;
                                wse wseVar32 = lm5Var.d;
                                wseVar22.setMirror(false);
                                wseVar32.setRotateTextureWithScreen(true);
                                wseVar32.setUseCameraRotation(false);
                                z7 = lm5Var.a;
                                wseVar = lm5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                xg2 xg2Var92 = this.x;
                                E = wg2.E(xg2Var92.a, xg2Var92.b, wg2Var);
                                om5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = om5Var.a;
                                je0 je0Var2 = om5Var.c;
                                imageReceiver2.d = i2;
                                F1 = vh7.F1(this.x.a.peer);
                                if (dm3.D(F1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                oz5 oz5Var2 = a;
                                om5Var.a.c0(oz5Var2, null, (a2 != null || (y = nz5.z().y(a2.f)) == null) ? je0Var2 : y, null, chat22, 0);
                                om5Var.b.c0(oz5Var2, "50_50_b", new ColorDrawable(ord.v0(null, ord.ch, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(wseVar, this.x.b);
                                }
                                vn5 vn5Var22 = this.q0;
                                vn5Var22.h = this.x.a;
                                vn5Var22.c(z3);
                                if (om5Var.getVisibility() == 0) {
                                }
                                xg2 xg2Var102 = this.x;
                                boolean z172 = xg2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = xg2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (pl5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (pl5.v5) {
                                    f();
                                    qqd qqdVar2 = wseVar.c;
                                    qqdVar2.a = false;
                                    qqdVar2.S = false;
                                    wseVar.setAlpha(0.0f);
                                    lm5Var.e.setAlpha(0.0f);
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
                        xg2Var3 = this.x;
                        if (xg2Var3.a.self) {
                        }
                        wse wseVar222 = lm5Var.d;
                        wse wseVar322 = lm5Var.d;
                        wseVar222.setMirror(false);
                        wseVar322.setRotateTextureWithScreen(true);
                        wseVar322.setUseCameraRotation(false);
                        z7 = lm5Var.a;
                        wseVar = lm5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        xg2 xg2Var922 = this.x;
                        E = wg2.E(xg2Var922.a, xg2Var922.b, wg2Var);
                        om5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = om5Var.a;
                        je0 je0Var22 = om5Var.c;
                        imageReceiver22.d = i2;
                        F1 = vh7.F1(this.x.a.peer);
                        if (dm3.D(F1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        oz5 oz5Var22 = a;
                        om5Var.a.c0(oz5Var22, null, (a2 != null || (y = nz5.z().y(a2.f)) == null) ? je0Var22 : y, null, chat222, 0);
                        om5Var.b.c0(oz5Var22, "50_50_b", new ColorDrawable(ord.v0(null, ord.ch, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        vn5 vn5Var222 = this.q0;
                        vn5Var222.h = this.x.a;
                        vn5Var222.c(z3);
                        if (om5Var.getVisibility() == 0) {
                        }
                        xg2 xg2Var1022 = this.x;
                        boolean z1722 = xg2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = xg2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (pl5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (pl5.v5) {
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
                    xg2Var3 = this.x;
                    if (xg2Var3.a.self) {
                    }
                    wse wseVar2222 = lm5Var.d;
                    wse wseVar3222 = lm5Var.d;
                    wseVar2222.setMirror(false);
                    wseVar3222.setRotateTextureWithScreen(true);
                    wseVar3222.setUseCameraRotation(false);
                    z7 = lm5Var.a;
                    wseVar = lm5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    xg2 xg2Var9222 = this.x;
                    E = wg2.E(xg2Var9222.a, xg2Var9222.b, wg2Var);
                    om5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = om5Var.a;
                    je0 je0Var222 = om5Var.c;
                    imageReceiver222.d = i2;
                    F1 = vh7.F1(this.x.a.peer);
                    if (dm3.D(F1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    oz5 oz5Var222 = a;
                    om5Var.a.c0(oz5Var222, null, (a2 != null || (y = nz5.z().y(a2.f)) == null) ? je0Var222 : y, null, chat2222, 0);
                    om5Var.b.c0(oz5Var222, "50_50_b", new ColorDrawable(ord.v0(null, ord.ch, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    vn5 vn5Var2222 = this.q0;
                    vn5Var2222.h = this.x.a;
                    vn5Var2222.c(z3);
                    if (om5Var.getVisibility() == 0) {
                    }
                    xg2 xg2Var10222 = this.x;
                    boolean z17222 = xg2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = xg2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (pl5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (pl5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long F13 = vh7.F1(this.x.a.peer);
                if (dm3.D(F13)) {
                    str2 = zfe.r(kq7.w1(k5.a(i2).a).b2(Long.valueOf(F13)));
                } else {
                    TLRPC.Chat O02 = kq7.w1(k5.a(i2).a).O0(Long.valueOf(-F13));
                    str2 = O02 != null ? O02.title : str;
                }
                i5bVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        xg2Var = this.x;
        xg2Var2 = wg2Var.z;
        i5b i5bVar2 = this.P;
        if (xg2Var != xg2Var2) {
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
        vn5 vn5Var = this.q0;
        if (vn5Var == null) {
            return;
        }
        if (vn5Var.k) {
            v02 = ord.v0(null, ord.bh, false);
        } else {
            if (!vn5Var.e) {
                v0 = ord.v0(null, ord.Zg, false);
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
                ofFloat.addUpdateListener(new tl5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new cz0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = ord.v0(null, ord.Zg, false);
        }
        i = v02;
        v0 = i;
        if (this.F0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - an.M(6.0f);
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
        wl5 wl5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = pl5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = an.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        tj9 tj9Var = this.a0;
        i5b i5bVar = this.P;
        if (z3) {
            i5bVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            tj9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            i5bVar.animate().cancel();
            i5bVar.setScaleX(1.0f);
            i5bVar.setScaleY(1.0f);
            tj9Var.animate().cancel();
            tj9Var.setScaleX(1.0f);
            tj9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (pl5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - an.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - an.M(4.0f), TLObject.FLAG_30));
            } else if (pl5.t5) {
                super.onMeasure(g19.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - an.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.z0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (an.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.L) {
            this.z0 = 1.0f;
            int i4 = 6;
            if ((!pl5.u5 || this.e == null) && !pl5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - an.M(344.0f);
            } else if (pl5.u5) {
                M = an.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (an.M(14.0f) << 1)) + (pl5.t5 ? -an.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                wl5Var = this.e;
                if (wl5Var == null) {
                    f = wl5Var.getItemHeight() - an.M(4.0f);
                    M2 = an.M(4.0f);
                } else {
                    if (pl5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (pl5.t5 ? 3 : 2);
                    }
                    M2 = an.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.b0.getVisibility() != 0 ? f3 - an.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.M / i4) * size;
            wl5Var = this.e;
            if (wl5Var == null) {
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
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, an.M(120.0f), 0, gr2.p(-16777216, e38.E1), Shader.TileMode.CLAMP));
        }
        i5bVar.setPivotX(0.0f);
        i5bVar.setPivotY(i5bVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        om5 om5Var = this.e0;
        om5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        om5Var.r = f;
        om5Var.s = (f - om5Var.n) / 200.0f;
    }

    public void setPrimaryView(wl5 wl5Var) {
        if (this.c != wl5Var) {
            this.c = wl5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(ul5 ul5Var) {
        if (this.d != ul5Var) {
            this.d = ul5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(wl5 wl5Var) {
        if (this.e != wl5Var) {
            this.e = wl5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
