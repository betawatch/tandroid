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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kd5 extends FrameLayout implements qe5 {
    public kd7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final yd2 G;
    public int G0;
    public final jc5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final era M;
    public int N;
    public final qx0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final w69 U;
    public final ImageView V;
    public boolean W;
    public final gd5 a;
    public float a0;
    public boolean b;
    public final jd5 b0;
    public qc5 c;
    public ValueAnimator c0;
    public oc5 d;
    public boolean d0;
    public qc5 e;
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
    public re5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final i53 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public zd2 x;
    public ImageView x0;
    public final me5 y;
    public boolean y0;
    public final Rect z0;

    public kd5(me5 me5Var, yd2 yd2Var, jc5 jc5Var) {
        super(me5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = yd2Var;
        int i = jc5Var.a;
        this.L = i;
        i53 i53Var = new i53(me5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = i53Var;
        i53Var.a(true, false);
        float f = -gl.M(4.0f);
        float M = gl.M(6.0f);
        float M2 = gl.M(6.0f);
        i53Var.i = f;
        i53Var.j = M;
        i53Var.k = M2;
        i53Var.invalidateSelf();
        float O = gl.O(3.4f);
        i53Var.c.setStrokeWidth(O);
        i53Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = me5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(gl.o());
        textPaint2.setTextSize(gl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = ue6.M0(2131742866, null);
        String M02 = ue6.M0(2131742863, null);
        int M3 = gl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(ue6.a0("VoipVideoNotAvailable", null, 2131742868, ue6.G(fg7.s1(i).l4.V0.f(), "Participants", new Object[0])), textPaint, gl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = ue6.M0(2131742864, null);
        gd5 gd5Var = new gd5(this, me5Var.getContext(), yd2Var, me5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, jc5Var, M0, textPaint.measureText(M0));
        this.a = gd5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        orc orcVar = gd5Var.d;
        orcVar.setScalingType(scalingType);
        this.y = me5Var;
        this.H = jc5Var;
        orcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new hd5(this));
        TextureView textureView = gd5Var.e;
        if (textureView != null) {
            orcVar.setBackgroundRenderer(textureView);
            if (!orcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        orcVar.setAlpha(0.0f);
        addView(gd5Var);
        jd5 jd5Var = new jd5(this, getContext());
        this.b0 = jd5Var;
        addView(jd5Var);
        era eraVar = new era(me5Var.getContext());
        this.M = eraVar;
        eraVar.setTextSize(13);
        eraVar.setTextColor(yn2.o(-1, 229));
        eraVar.setTypeface(gl.o());
        eraVar.setFullTextMaxLines(1);
        eraVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(me5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(eraVar, vxe.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, vxe.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setColor(etb.w0(null, etb.hh, false));
        frameLayout.setClipChildren(false);
        w69 w69Var = new w69(me5Var.getContext());
        this.U = w69Var;
        addView(w69Var, vxe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(me5Var.getContext());
        this.V = imageView;
        addView(imageView, vxe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        imageView.setImageDrawable(me5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = gl.M(19.0f);
        int o = yn2.o(-1, 100);
        rf0 i0 = etb.i0(M4, M4, M4, M4, 0, o, o);
        qx0 qx0Var = new qx0((byte) 4, me5Var.getContext(), this);
        this.O = qx0Var;
        qx0Var.setText(ue6.M0(2131742862, null));
        qx0Var.setTextSize(1, 15.0f);
        qx0Var.setTypeface(gl.o());
        qx0Var.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
        qx0Var.setTextColor(-1);
        qx0Var.setBackground(i0);
        qx0Var.setGravity(17);
        qx0Var.setOnClickListener(new ri3(this, (byte) 28));
        addView(qx0Var, vxe.e(-2, 38, 51));
    }

    public static kd5 c(ArrayList arrayList, ea5 ea5Var, qc5 qc5Var, oc5 oc5Var, qc5 qc5Var2, zd2 zd2Var, yd2 yd2Var, jc5 jc5Var) {
        kd5 kd5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                kd5Var = null;
                break;
            }
            if (zd2Var.equals(((kd5) arrayList.get(i)).x)) {
                kd5Var = (kd5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (kd5Var == null) {
            kd5Var = new kd5(ea5Var, yd2Var, jc5Var);
        }
        if (qc5Var != null) {
            kd5Var.setPrimaryView(qc5Var);
        }
        if (oc5Var != null) {
            kd5Var.setSecondaryView(oc5Var);
        }
        if (qc5Var2 != null) {
            kd5Var.setTabletGridView(qc5Var2);
        }
        return kd5Var;
    }

    @Override // qe5
    public final void a() {
        invalidate();
        k(true);
        jd5 jd5Var = this.b0;
        if (jd5Var.getVisibility() == 0) {
            jd5Var.a(true);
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
                zd2 zd2Var = this.x;
                sharedInstance.removeRemoteSink(zd2Var.a, zd2Var.b);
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
            zd2 zd2Var = this.x;
            boolean z = zd2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = zd2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = z77.B1(this.x.a.peer);
                zd2 zd2Var2 = this.x;
                boolean z2 = zd2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && zd2Var2.b) {
                    imageReceiver.g0(new tk7(-14602694, -13935795, -14395293, -14203560, true, false));
                    return;
                }
                int i = this.L;
                if (B1 > 0) {
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(B1));
                    iq5 l = iq5.l(i, 1, X1);
                    int c = X1 != null ? bc0.c(X1.id) : yn2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.f(0.2f, c, -16777216), yn2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-B1));
                iq5 a = iq5.a(1, M0);
                int c2 = M0 != null ? bc0.c(M0.id) : yn2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.f(0.2f, c2, -16777216), yn2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        me5 me5Var = this.y;
        gd5 gd5Var = this.a;
        if (z) {
            float y = (gd5Var.getY() + gd5Var.getMeasuredHeight()) - gd5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            w69 w69Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - me5Var.n);
                w69Var.setAlpha(1.0f - me5Var.n);
            } else if (this.b || this.r) {
                if (!jc5.q5 && !jc5.r5) {
                    measuredHeight = rw6.B(1.0f, me5Var.a0, gl.M(90.0f) * me5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                w69Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - me5Var.c);
                w69Var.setAlpha(1.0f - me5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                w69Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            era eraVar = this.M;
            if (z3 || this.r) {
                eraVar.setFullAlpha(me5Var.c);
            } else {
                eraVar.setFullAlpha(0.0f);
            }
            w69Var.setTranslationX(frameLayout.getX());
            w69Var.setTranslationY(measuredHeight - gl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((gd5Var.getMeasuredWidth() - (gd5Var.P * 2.0f)) - gl.M(32.0f));
                imageView.setTranslationY(measuredHeight - gl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - me5Var.c, 1.0f - me5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : gl.M(6.0f) * me5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            re5 re5Var = this.n0;
            if (re5Var != null) {
                boolean z4 = re5Var.e;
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
            float f5 = (1.0f - me5Var.n) * (1.0f - me5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / gl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(gd5Var.getX() + gd5Var.P, gd5Var.getY() + gd5Var.O, (gd5Var.getX() + gd5Var.getMeasuredWidth()) - gd5Var.P, (gd5Var.getY() + gd5Var.getMeasuredHeight()) - gd5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = gd5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / gl.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.p0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        re5 re5Var = this.n0;
        if (re5Var != null) {
            this.H.h4.add(re5Var);
            this.n0.b();
            re5 re5Var2 = this.n0;
            re5Var2.c = null;
            re5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        t25 t25Var = new t25((Object) this, (byte) 7);
        fsb fsbVar = this.a.d.c;
        synchronized (fsbVar.c) {
            try {
                d1 d1Var = fsbVar.d;
                if (d1Var != null) {
                    d1Var.post(new olc(fsbVar, t25Var, (byte) 3));
                }
            } catch (Exception e) {
                zd4.g(e, true);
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
        long B1 = z77.B1(this.x.a.peer);
        boolean D = bh3.D(B1);
        int i = dgc.t0;
        return D ? rgc.r(fg7.s1(k5.a(i).a).X1(Long.valueOf(B1))) : fg7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public qc5 getPrimaryView() {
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
        qc5 qc5Var = this.c;
        if (qc5Var != null) {
            qc5Var.invalidate();
            jc5 jc5Var = this.H;
            if (jc5Var.I4 == this.c) {
                jc5Var.b.invalidate();
            }
        }
        oc5 oc5Var = this.d;
        if (oc5Var != null) {
            oc5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:324:0x01ba, code lost:
    
        if (r1 != false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
    
        if (r25.x != r6.z) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        re5 re5Var;
        boolean z2;
        boolean z3;
        zd2 zd2Var;
        zd2 zd2Var2;
        boolean z4;
        int M;
        boolean z5;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        zd2 zd2Var3;
        boolean z6;
        orc orcVar;
        boolean E;
        jd5 jd5Var;
        long B1;
        iq5 a;
        iq5 a2;
        TLRPC.Chat chat;
        boolean z7;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z8;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        byte b;
        boolean z9;
        boolean z10;
        ValueAnimator valueAnimator2;
        zd2 zd2Var4;
        qc5 qc5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((qc5Var = this.c) != null || this.d != null || this.e != null)) {
            if (qc5Var != null) {
                this.x = qc5Var.getParticipant();
            } else {
                qc5 qc5Var2 = this.e;
                if (qc5Var2 != null) {
                    this.x = qc5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z11 = this.w;
        w69 w69Var = this.U;
        yd2 yd2Var = this.G;
        me5 me5Var = this.y;
        String str = null;
        float f = 1.0f;
        gd5 gd5Var = this.a;
        byte b2 = 1;
        byte b3 = 0;
        if (z11) {
            if (!this.b) {
                boolean z12 = VoIPService.getSharedInstance() == null;
                if (!jc5.s5 && (zd2Var4 = this.x) != null) {
                    z9 = z12;
                    if (this.d == null) {
                        if (yd2.E(zd2Var4.a, zd2Var4.b, yd2Var)) {
                            z9 = z12;
                            if (!yd2Var.x) {
                                z9 = z12;
                            }
                        }
                    }
                    if (!z9 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                        this.w = false;
                        f();
                        z10 = wja.o() > 0;
                        if (gd5Var.c0 == null || !z9) {
                            if (me5Var.s) {
                                if (z10) {
                                    me5Var.removeView(this);
                                }
                                setVisibility(8);
                            } else {
                                kd7 kd7Var = this.A0;
                                if (kd7Var != null) {
                                    gl.r(kd7Var);
                                    this.A0 = null;
                                }
                                kd7 kd7Var2 = new kd7((Object) this, z10, (Object) this, (byte) 23);
                                this.A0 = kd7Var2;
                                gl.d3(kd7Var2);
                            }
                            if (z10) {
                                me5Var.e(this);
                                e();
                            }
                        } else {
                            if (z10) {
                                me5Var.e(this);
                            }
                            animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new pw((Object) this, (Object) this, z10, (byte) 5)).setDuration(150L).start();
                        }
                        if (this.x.a.self) {
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                zd2 zd2Var5 = this.x;
                                sharedInstance.removeRemoteSink(zd2Var5.a, zd2Var5.b);
                            }
                        } else if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                        invalidate();
                        valueAnimator2 = this.c0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.removeAllListeners();
                            this.c0.cancel();
                        }
                    }
                }
                z9 = true;
                if (!z9) {
                }
                this.w = false;
                f();
                if (wja.o() > 0) {
                }
                if (gd5Var.c0 == null) {
                }
                if (me5Var.s) {
                }
                if (z10) {
                }
                if (this.x.a.self) {
                }
                invalidate();
                valueAnimator2 = this.c0;
                if (valueAnimator2 != null) {
                }
            }
        } else {
            if (VoIPService.getSharedInstance() == null) {
                return;
            }
            qc5 qc5Var3 = this.c;
            if (qc5Var3 != null || this.d != null || this.e != null || this.b) {
                if (qc5Var3 != null) {
                    this.x = qc5Var3.getParticipant();
                } else {
                    oc5 oc5Var = this.d;
                    if (oc5Var != null) {
                        this.x = oc5Var.getVideoParticipant();
                    } else {
                        qc5 qc5Var4 = this.e;
                        if (qc5Var4 != null) {
                            this.x = qc5Var4.getParticipant();
                        }
                    }
                }
                zd2 zd2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = zd2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((yd2Var.x || zd2Var6 == yd2Var.z) && yd2.E(groupCallParticipant, zd2Var6.b, yd2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    zd2 zd2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(zd2Var7.a, zd2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        zd2 zd2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(zd2Var8.a, zd2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                jc5 jc5Var = this.H;
                if (jc5Var.h4.size() > 0) {
                    re5Var = (re5) nf4.m(1, jc5Var.h4);
                    this.n0 = re5Var;
                } else {
                    re5Var = new re5();
                    this.n0 = re5Var;
                }
                re5Var.g = this;
                re5Var.c = w69Var;
                re5Var.c(false);
                k(false);
                kd7 kd7Var3 = this.A0;
                if (kd7Var3 != null) {
                    gl.r(kd7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    me5Var.addView(this, vxe.e(46, 46, 51));
                    me5Var.I.add(this);
                    long B12 = z77.B1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = me5Var.x;
                    longSparseIntArray.put(B12, longSparseIntArray.get(B12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (gd5Var.c0 != null || this.d == null || this.c != null || gd5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new id5(this, b3)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                zd2Var = this.x;
                zd2Var2 = yd2Var.z;
                byte b4 = 4;
                era eraVar = this.M;
                if (zd2Var != zd2Var2) {
                    if (eraVar.getVisibility() != 4) {
                        eraVar.setVisibility(4);
                        w69Var.setVisibility(4);
                    }
                } else if (eraVar.getVisibility() != 0) {
                    eraVar.setVisibility(0);
                    w69Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    boolean z14 = jc5.r5 && (!me5Var.b || (this.d == null && this.c == null));
                    if (this.b) {
                        z5 = false;
                        i = 0;
                    } else {
                        oc5 oc5Var2 = this.d;
                        if (oc5Var2 == null || this.c != null || me5Var.b) {
                            if (this.h) {
                                z5 = false;
                                i = 0;
                                M = -1;
                                f = 1.0f;
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                if (M != 0 && (marginLayoutParams.height != M || z2 || this.I != z5 || ((z5 && this.J != f) || i != 0))) {
                                    marginLayoutParams.height = M;
                                    if (z5) {
                                        M = -1;
                                    }
                                    marginLayoutParams.width = M;
                                    this.I = z5;
                                    this.J = f;
                                    this.R = true;
                                    if (z3) {
                                        gd5Var.requestLayout();
                                    } else {
                                        gd5Var.a();
                                        this.s = true;
                                    }
                                    gl.d3(new tb5(this, b4));
                                    me5Var.requestLayout();
                                    invalidate();
                                }
                                zd2Var3 = this.x;
                                if (zd2Var3.a.self || zd2Var3.b || VoIPService.getSharedInstance() == null) {
                                    orc orcVar2 = gd5Var.d;
                                    orc orcVar3 = gd5Var.d;
                                    orcVar2.setMirror(false);
                                    orcVar3.setRotateTextureWithScreen(true);
                                    orcVar3.setUseCameraRotation(false);
                                } else {
                                    orc orcVar4 = gd5Var.d;
                                    orc orcVar5 = gd5Var.d;
                                    orcVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                    orcVar5.setRotateTextureWithScreen(true);
                                    orcVar5.setUseCameraRotation(true);
                                }
                                z6 = gd5Var.a;
                                orcVar = gd5Var.d;
                                if (!z6) {
                                    ((WindowManager) gd5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                }
                                if (this.x.a.self) {
                                    orcVar.setMaxTextureSize(0);
                                } else {
                                    orcVar.setMaxTextureSize(720);
                                }
                                zd2 zd2Var9 = this.x;
                                E = yd2.E(zd2Var9.a, zd2Var9.b, yd2Var);
                                jd5Var = this.b0;
                                if (E || !(yd2Var.x || this.x == yd2Var.z)) {
                                    ImageReceiver imageReceiver = jd5Var.a;
                                    bc0 bc0Var = jd5Var.c;
                                    imageReceiver.d = i2;
                                    B1 = z77.B1(this.x.a.peer);
                                    if (bh3.D(B1)) {
                                        TLRPC.Chat M0 = fg7.s1(k5.a(dgc.t0).a).M0(Long.valueOf(-B1));
                                        bc0Var.p(M0);
                                        a = iq5.a(0, M0);
                                        a2 = iq5.a(1, M0);
                                        chat = M0;
                                    } else {
                                        TLRPC.User X1 = fg7.s1(k5.a(i2).a).X1(Long.valueOf(B1));
                                        bc0Var.q(X1);
                                        a = iq5.l(i2, 0, X1);
                                        a2 = iq5.l(i2, 1, X1);
                                        chat = X1;
                                    }
                                    TLRPC.Chat chat2 = chat;
                                    iq5 iq5Var = a;
                                    jd5Var.a.d0(iq5Var, null, (a2 != null || (y = hq5.z().y(a2.f)) == null) ? bc0Var : y, null, chat2, 0);
                                    jd5Var.b.d0(iq5Var, "50_50_b", new ColorDrawable(etb.w0(null, etb.kh, false)), null, chat2, 0);
                                    z7 = false;
                                } else {
                                    z7 = true;
                                }
                                boolean z15 = (z3 || this.d == null || this.b || z7) ? false : true;
                                if (z7 != this.W && !z15) {
                                    this.W = z7;
                                    valueAnimator = this.c0;
                                    if (valueAnimator != null) {
                                        valueAnimator.removeAllListeners();
                                        this.c0.cancel();
                                    }
                                    boolean z16 = this.W;
                                    if (z3) {
                                        this.a0 = z16 ? 0.0f : 1.0f;
                                        jd5Var.setVisibility(z16 ? 8 : 0);
                                        jd5Var.setAlpha(this.a0);
                                        gd5Var.invalidate();
                                    } else {
                                        if (z16 || jd5Var.getVisibility() == 0) {
                                            b = 0;
                                        } else {
                                            b = 0;
                                            jd5Var.setVisibility(0);
                                            jd5Var.setAlpha(0.0f);
                                        }
                                        float f2 = this.a0;
                                        float f3 = this.W ? 0.0f : 1.0f;
                                        float[] fArr = new float[2];
                                        fArr[b] = f2;
                                        fArr[1] = f3;
                                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                                        this.c0 = ofFloat;
                                        ofFloat.addUpdateListener(new ed5(this, b));
                                        this.c0.addListener(new id5(this, b2));
                                        this.c0.start();
                                    }
                                    if (this.W) {
                                        jd5Var.a(false);
                                    }
                                }
                                if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().setLocalSink(orcVar, this.x.b);
                                }
                                re5 re5Var2 = this.n0;
                                re5Var2.h = this.x.a;
                                re5Var2.c(z3);
                                if (jd5Var.getVisibility() == 0) {
                                    jd5Var.a(true);
                                }
                                zd2 zd2Var10 = this.x;
                                boolean z17 = zd2Var10.b;
                                TLRPC.GroupCallParticipant groupCallParticipant2 = zd2Var10.a;
                                z8 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                if (this.s0 != z8) {
                                    this.s0 = z8;
                                    orcVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                    gd5Var.invalidate();
                                }
                                if (jc5.s5 && this.W) {
                                    if (!orcVar.c.P) {
                                        d();
                                    }
                                    if (this.x.a.self) {
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService.getSharedInstance().setLocalSink(orcVar, this.x.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                        zd2 zd2Var11 = this.x;
                                        str = null;
                                        sharedInstance4.addRemoteSink(zd2Var11.a, zd2Var11.b, orcVar, null);
                                        VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                        zd2 zd2Var12 = this.x;
                                        sharedInstance5.addRemoteSink(zd2Var12.a, zd2Var12.b, orcVar, null);
                                    }
                                    str = null;
                                } else {
                                    if (this.x.a.self) {
                                        str = null;
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                            zd2 zd2Var13 = this.x;
                                            sharedInstance6.removeRemoteSink(zd2Var13.a, zd2Var13.b);
                                            VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                            zd2 zd2Var14 = this.x;
                                            sharedInstance7.removeRemoteSink(zd2Var14.a, zd2Var14.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        str = null;
                                        VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                    } else {
                                        str = null;
                                    }
                                    if (jc5.s5 && orcVar.c.P) {
                                        f();
                                        fsb fsbVar = orcVar.c;
                                        fsbVar.a = false;
                                        fsbVar.P = false;
                                        orcVar.setAlpha(0.0f);
                                        gd5Var.e.setAlpha(0.0f);
                                    }
                                }
                                k(true);
                            } else {
                                if (oc5Var2 == null || this.c != null) {
                                    qc5 qc5Var5 = this.e;
                                    if (qc5Var5 == null || !z14) {
                                        qc5 qc5Var6 = this.c;
                                        if ((qc5Var6 == null || oc5Var2 != null) && this.n) {
                                            if (qc5Var6 != null) {
                                                M = gl.M(80.0f);
                                            }
                                        } else if (qc5Var6 != null) {
                                            f = qc5Var6.a;
                                            z5 = true;
                                            i = 0;
                                        } else {
                                            M = gl.M(46.0f);
                                        }
                                    } else {
                                        float f4 = qc5Var5.a;
                                        i = qc5Var5.b.e.size();
                                        z5 = true;
                                        f = f4;
                                    }
                                } else {
                                    M = gl.M(80.0f);
                                }
                                z5 = false;
                                i = z5 ? 1 : 0;
                                f = 1.0f;
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                if (M != 0) {
                                    marginLayoutParams.height = M;
                                    if (z5) {
                                    }
                                    marginLayoutParams.width = M;
                                    this.I = z5;
                                    this.J = f;
                                    this.R = true;
                                    if (z3) {
                                    }
                                    gl.d3(new tb5(this, b4));
                                    me5Var.requestLayout();
                                    invalidate();
                                }
                                zd2Var3 = this.x;
                                if (zd2Var3.a.self) {
                                }
                                orc orcVar22 = gd5Var.d;
                                orc orcVar32 = gd5Var.d;
                                orcVar22.setMirror(false);
                                orcVar32.setRotateTextureWithScreen(true);
                                orcVar32.setUseCameraRotation(false);
                                z6 = gd5Var.a;
                                orcVar = gd5Var.d;
                                if (!z6) {
                                }
                                if (this.x.a.self) {
                                }
                                zd2 zd2Var92 = this.x;
                                E = yd2.E(zd2Var92.a, zd2Var92.b, yd2Var);
                                jd5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = jd5Var.a;
                                bc0 bc0Var2 = jd5Var.c;
                                imageReceiver2.d = i2;
                                B1 = z77.B1(this.x.a.peer);
                                if (bh3.D(B1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                iq5 iq5Var2 = a;
                                jd5Var.a.d0(iq5Var2, null, (a2 != null || (y = hq5.z().y(a2.f)) == null) ? bc0Var2 : y, null, chat22, 0);
                                jd5Var.b.d0(iq5Var2, "50_50_b", new ColorDrawable(etb.w0(null, etb.kh, false)), null, chat22, 0);
                                z7 = false;
                                if (z3) {
                                }
                                if (z7 != this.W) {
                                    this.W = z7;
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
                                    VoIPService.getSharedInstance().setLocalSink(orcVar, this.x.b);
                                }
                                re5 re5Var22 = this.n0;
                                re5Var22.h = this.x.a;
                                re5Var22.c(z3);
                                if (jd5Var.getVisibility() == 0) {
                                }
                                zd2 zd2Var102 = this.x;
                                boolean z172 = zd2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = zd2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z8) {
                                }
                                if (jc5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (jc5.s5) {
                                    f();
                                    fsb fsbVar2 = orcVar.c;
                                    fsbVar2.a = false;
                                    fsbVar2.P = false;
                                    orcVar.setAlpha(0.0f);
                                    gd5Var.e.setAlpha(0.0f);
                                }
                                k(true);
                            }
                        }
                        M = 0;
                        z5 = false;
                        i = z5 ? 1 : 0;
                        f = 1.0f;
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                        if (M != 0) {
                        }
                        zd2Var3 = this.x;
                        if (zd2Var3.a.self) {
                        }
                        orc orcVar222 = gd5Var.d;
                        orc orcVar322 = gd5Var.d;
                        orcVar222.setMirror(false);
                        orcVar322.setRotateTextureWithScreen(true);
                        orcVar322.setUseCameraRotation(false);
                        z6 = gd5Var.a;
                        orcVar = gd5Var.d;
                        if (!z6) {
                        }
                        if (this.x.a.self) {
                        }
                        zd2 zd2Var922 = this.x;
                        E = yd2.E(zd2Var922.a, zd2Var922.b, yd2Var);
                        jd5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = jd5Var.a;
                        bc0 bc0Var22 = jd5Var.c;
                        imageReceiver22.d = i2;
                        B1 = z77.B1(this.x.a.peer);
                        if (bh3.D(B1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        iq5 iq5Var22 = a;
                        jd5Var.a.d0(iq5Var22, null, (a2 != null || (y = hq5.z().y(a2.f)) == null) ? bc0Var22 : y, null, chat222, 0);
                        jd5Var.b.d0(iq5Var22, "50_50_b", new ColorDrawable(etb.w0(null, etb.kh, false)), null, chat222, 0);
                        z7 = false;
                        if (z3) {
                        }
                        if (z7 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        re5 re5Var222 = this.n0;
                        re5Var222.h = this.x.a;
                        re5Var222.c(z3);
                        if (jd5Var.getVisibility() == 0) {
                        }
                        zd2 zd2Var1022 = this.x;
                        boolean z1722 = zd2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = zd2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z8) {
                        }
                        if (jc5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (jc5.s5) {
                        }
                        k(true);
                    }
                    M = -1;
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                    if (M != 0) {
                    }
                    zd2Var3 = this.x;
                    if (zd2Var3.a.self) {
                    }
                    orc orcVar2222 = gd5Var.d;
                    orc orcVar3222 = gd5Var.d;
                    orcVar2222.setMirror(false);
                    orcVar3222.setRotateTextureWithScreen(true);
                    orcVar3222.setUseCameraRotation(false);
                    z6 = gd5Var.a;
                    orcVar = gd5Var.d;
                    if (!z6) {
                    }
                    if (this.x.a.self) {
                    }
                    zd2 zd2Var9222 = this.x;
                    E = yd2.E(zd2Var9222.a, zd2Var9222.b, yd2Var);
                    jd5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = jd5Var.a;
                    bc0 bc0Var222 = jd5Var.c;
                    imageReceiver222.d = i2;
                    B1 = z77.B1(this.x.a.peer);
                    if (bh3.D(B1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    iq5 iq5Var222 = a;
                    jd5Var.a.d0(iq5Var222, null, (a2 != null || (y = hq5.z().y(a2.f)) == null) ? bc0Var222 : y, null, chat2222, 0);
                    jd5Var.b.d0(iq5Var222, "50_50_b", new ColorDrawable(etb.w0(null, etb.kh, false)), null, chat2222, 0);
                    z7 = false;
                    if (z3) {
                    }
                    if (z7 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    re5 re5Var2222 = this.n0;
                    re5Var2222.h = this.x.a;
                    re5Var2222.c(z3);
                    if (jd5Var.getVisibility() == 0) {
                    }
                    zd2 zd2Var10222 = this.x;
                    boolean z17222 = zd2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = zd2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z8) {
                    }
                    if (jc5.s5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (jc5.s5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long B13 = z77.B1(this.x.a.peer);
                if (bh3.D(B13)) {
                    str = rgc.r(fg7.s1(k5.a(i2).a).X1(Long.valueOf(B13)));
                } else {
                    TLRPC.Chat M02 = fg7.s1(k5.a(i2).a).M0(Long.valueOf(-B13));
                    if (M02 != null) {
                        str = M02.title;
                    }
                }
                eraVar.l(str, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        zd2Var = this.x;
        zd2Var2 = yd2Var.z;
        byte b42 = 4;
        era eraVar2 = this.M;
        if (zd2Var != zd2Var2) {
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
        int w0;
        int i;
        int w02;
        re5 re5Var = this.n0;
        if (re5Var == null) {
            return;
        }
        if (re5Var.k) {
            w02 = etb.w0(null, etb.jh, false);
        } else {
            if (!re5Var.e) {
                w0 = etb.w0(null, etb.hh, false);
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
                    this.D0 = w0;
                    this.T.setColor(w0);
                    return;
                }
                int i2 = this.B0;
                int i3 = this.D0;
                this.C0 = i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.E0 = ofFloat;
                ofFloat.addUpdateListener(new nc5(this, i2, i, i3, w0, (byte) 1));
                this.E0.addListener(new xw0(this, i, w0, (byte) 2));
                this.E0.start();
                return;
            }
            w02 = etb.w0(null, etb.hh, false);
        }
        i = w02;
        w0 = i;
        if (this.C0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - gl.M(6.0f);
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
        this.l0.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.K();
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
        qc5 qc5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = jc5.q5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = gl.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        w69 w69Var = this.U;
        era eraVar = this.M;
        if (z3) {
            eraVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            w69Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            eraVar.animate().cancel();
            eraVar.setScaleX(1.0f);
            eraVar.setScaleY(1.0f);
            w69Var.animate().cancel();
            w69Var.setScaleX(1.0f);
            w69Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (jc5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - gl.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - gl.M(4.0f), TLObject.FLAG_30));
            } else if (jc5.q5) {
                super.onMeasure(zo8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - gl.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (gl.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!jc5.r5 || this.e == null) && !jc5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - gl.M(344.0f);
            } else if (jc5.r5) {
                M = gl.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (gl.M(14.0f) << 1)) + (jc5.q5 ? -gl.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                qc5Var = this.e;
                if (qc5Var == null) {
                    f = qc5Var.getItemHeight() - gl.M(4.0f);
                    M2 = gl.M(4.0f);
                } else {
                    if (jc5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (jc5.q5 ? 3 : 2);
                    }
                    M2 = gl.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.V.getVisibility() != 0 ? f3 - gl.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.J / i4) * size;
            qc5Var = this.e;
            if (qc5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(120.0f), 0, yn2.o(-16777216, or7.E1), Shader.TileMode.CLAMP));
        }
        eraVar.setPivotX(0.0f);
        eraVar.setPivotY(eraVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        jd5 jd5Var = this.b0;
        jd5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        jd5Var.r = f;
        jd5Var.s = (f - jd5Var.n) / 200.0f;
    }

    public void setPrimaryView(qc5 qc5Var) {
        if (this.c != qc5Var) {
            this.c = qc5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(oc5 oc5Var) {
        if (this.d != oc5Var) {
            this.d = oc5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(qc5 qc5Var) {
        if (this.e != qc5Var) {
            this.e = qc5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
