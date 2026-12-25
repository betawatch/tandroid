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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class um5 extends FrameLayout implements zn5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public jn7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final dh2 J;
    public int J0;
    public final ul5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final q4b P;
    public int Q;
    public final zz0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final qm5 a;
    public final yi9 a0;
    public boolean b;
    public final ImageView b0;
    public bm5 c;
    public boolean c0;
    public zl5 d;
    public float d0;
    public bm5 e;
    public final tm5 e0;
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
    public ao5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public eh2 x;
    public final c93 x0;
    public final vn5 y;
    public final Drawable y0;
    public float z0;

    public um5(vn5 vn5Var, dh2 dh2Var, ul5 ul5Var) {
        super(vn5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = dh2Var;
        int i = ul5Var.a;
        this.O = i;
        c93 c93Var = new c93(vn5Var.getContext(), R.drawable.calls_video);
        this.x0 = c93Var;
        c93Var.a(true, false);
        float f = -cn.M(4.0f);
        float M = cn.M(6.0f);
        float M2 = cn.M(6.0f);
        c93Var.i = f;
        c93Var.j = M;
        c93Var.k = M2;
        c93Var.invalidateSelf();
        float O = cn.O(3.4f);
        c93Var.c.setStrokeWidth(O);
        c93Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = vn5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(cn.o());
        textPaint2.setTextSize(cn.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = uo6.M0(2131742669, null);
        String M02 = uo6.M0(2131742666, null);
        int M3 = cn.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(uo6.a0("VoipVideoNotAvailable", null, 2131742671, uo6.G(cq7.w1(i).r4.b1.f(), "Participants", new Object[0])), textPaint, cn.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = uo6.M0(2131742667, null);
        qm5 qm5Var = new qm5(this, vn5Var.getContext(), dh2Var, vn5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, ul5Var, M0, textPaint.measureText(M0));
        this.a = qm5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        d8d d8dVar = qm5Var.d;
        d8dVar.setScalingType(scalingType);
        this.y = vn5Var;
        this.K = ul5Var;
        d8dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new rm5(this));
        TextureView textureView = qm5Var.e;
        if (textureView != null) {
            d8dVar.setBackgroundRenderer(textureView);
            if (!d8dVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        d8dVar.setAlpha(0.0f);
        addView(qm5Var);
        tm5 tm5Var = new tm5(this, getContext());
        this.e0 = tm5Var;
        addView(tm5Var);
        q4b q4bVar = new q4b(vn5Var.getContext());
        this.P = q4bVar;
        q4bVar.setTextSize(13);
        q4bVar.setTextColor(mr2.p(-1, v28.F3));
        q4bVar.setTypeface(cn.o());
        q4bVar.setFullTextMaxLines(1);
        q4bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(vn5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(q4bVar, eff.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, eff.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setColor(d7c.v0(null, d7c.Zg, false));
        frameLayout.setClipChildren(false);
        yi9 yi9Var = new yi9(vn5Var.getContext());
        this.a0 = yi9Var;
        addView(yi9Var, eff.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(vn5Var.getContext());
        this.b0 = imageView;
        addView(imageView, eff.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        imageView.setImageDrawable(vn5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = cn.M(19.0f);
        int p = mr2.p(-1, 100);
        k3a h0 = d7c.h0(M4, M4, M4, M4, 0, p, p);
        zz0 zz0Var = new zz0((byte) 4, vn5Var.getContext(), this);
        this.R = zz0Var;
        zz0Var.setText(uo6.M0(2131742665, null));
        zz0Var.setTextSize(1, 15.0f);
        zz0Var.setTypeface(cn.o());
        zz0Var.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
        zz0Var.setTextColor(-1);
        zz0Var.setBackground(h0);
        zz0Var.setGravity(17);
        zz0Var.setOnClickListener(new w75(this, (byte) 3));
        addView(zz0Var, eff.e(-2, 38, 51));
    }

    public static um5 c(ArrayList arrayList, pj5 pj5Var, bm5 bm5Var, zl5 zl5Var, bm5 bm5Var2, eh2 eh2Var, dh2 dh2Var, ul5 ul5Var) {
        um5 um5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                um5Var = null;
                break;
            }
            if (eh2Var.equals(((um5) arrayList.get(i)).x)) {
                um5Var = (um5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (um5Var == null) {
            um5Var = new um5(pj5Var, dh2Var, ul5Var);
        }
        if (bm5Var != null) {
            um5Var.setPrimaryView(bm5Var);
        }
        if (zl5Var != null) {
            um5Var.setSecondaryView(zl5Var);
        }
        if (bm5Var2 != null) {
            um5Var.setTabletGridView(bm5Var2);
        }
        return um5Var;
    }

    @Override // zn5
    public final void a() {
        invalidate();
        k(true);
        tm5 tm5Var = this.e0;
        if (tm5Var.getVisibility() == 0) {
            tm5Var.a(true);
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
                eh2 eh2Var = this.x;
                sharedInstance.removeRemoteSink(eh2Var.a, eh2Var.b);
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
            eh2 eh2Var = this.x;
            boolean z = eh2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = eh2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long F1 = qh7.F1(this.x.a.peer);
                eh2 eh2Var2 = this.x;
                boolean z2 = eh2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && eh2Var2.b) {
                    imageReceiver.f0(new pu7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (F1 > 0) {
                    TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(F1));
                    tz5 l = tz5.l(i, 1, b2);
                    int c = b2 != null ? le0.c(b2.id) : mr2.f(0.2f, -16777216, -1);
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mr2.f(0.2f, c, -16777216), mr2.f(0.4f, c, -16777216)}), null, b2, 0);
                    return;
                }
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-F1));
                tz5 a = tz5.a(1, O0);
                int c2 = O0 != null ? le0.c(O0.id) : mr2.f(0.2f, -16777216, -1);
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mr2.f(0.2f, c2, -16777216), mr2.f(0.4f, c2, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        vn5 vn5Var = this.y;
        qm5 qm5Var = this.a;
        if (z) {
            float y = (qm5Var.getY() + qm5Var.getMeasuredHeight()) - qm5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            yi9 yi9Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - vn5Var.n);
                yi9Var.setAlpha(1.0f - vn5Var.n);
            } else if (this.b || this.r) {
                if (!ul5.t5 && !ul5.u5) {
                    measuredHeight = hd9.d(1.0f, vn5Var.d0, cn.M(90.0f) * vn5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                yi9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - vn5Var.c);
                yi9Var.setAlpha(1.0f - vn5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                yi9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            q4b q4bVar = this.P;
            if (z3 || this.r) {
                q4bVar.setFullAlpha(vn5Var.c);
            } else {
                q4bVar.setFullAlpha(0.0f);
            }
            yi9Var.setTranslationX(frameLayout.getX());
            yi9Var.setTranslationY(measuredHeight - cn.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((qm5Var.getMeasuredWidth() - (qm5Var.S * 2.0f)) - cn.M(32.0f));
                imageView.setTranslationY(measuredHeight - cn.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - vn5Var.c, 1.0f - vn5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : cn.M(6.0f) * vn5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            ao5 ao5Var = this.q0;
            if (ao5Var != null) {
                boolean z4 = ao5Var.e;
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
            float f5 = (1.0f - vn5Var.n) * (1.0f - vn5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cn.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = cn.P;
                rectF.set(qm5Var.getX() + qm5Var.S, qm5Var.getY() + qm5Var.R, (qm5Var.getX() + qm5Var.getMeasuredWidth()) - qm5Var.S, (qm5Var.getY() + qm5Var.getMeasuredHeight()) - qm5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = qm5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cn.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.s0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        ao5 ao5Var = this.q0;
        if (ao5Var != null) {
            this.K.k4.add(ao5Var);
            this.q0.b();
            ao5 ao5Var2 = this.q0;
            ao5Var2.c = null;
            ao5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        w55 w55Var = new w55((Object) this, (byte) 11);
        f6c f6cVar = this.a.d.c;
        synchronized (f6cVar.c) {
            try {
                c1 c1Var = f6cVar.d;
                if (c1Var != null) {
                    c1Var.post(new yvc(f6cVar, w55Var, (byte) 24));
                }
            } catch (Exception e) {
                rk4.g(e, true);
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
        long F1 = qh7.F1(this.x.a.peer);
        boolean D = im3.D(F1);
        int i = yuc.w0;
        return D ? lvc.r(cq7.w1(k5.a(i).a).b2(Long.valueOf(F1))) : cq7.w1(k5.a(i).a).O0(Long.valueOf(-F1)).title;
    }

    public bm5 getPrimaryView() {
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
        bm5 bm5Var = this.c;
        if (bm5Var != null) {
            bm5Var.invalidate();
            ul5 ul5Var = this.K;
            if (ul5Var.L4 == this.c) {
                ul5Var.b.invalidate();
            }
        }
        zl5 zl5Var = this.d;
        if (zl5Var != null) {
            zl5Var.invalidate();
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
        ao5 ao5Var;
        boolean z2;
        boolean z3;
        eh2 eh2Var;
        eh2 eh2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        eh2 eh2Var3;
        boolean z7;
        d8d d8dVar;
        boolean E;
        tm5 tm5Var;
        long F1;
        tz5 a;
        tz5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        eh2 eh2Var4;
        bm5 bm5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((bm5Var = this.c) != null || this.d != null || this.e != null)) {
            if (bm5Var != null) {
                this.x = bm5Var.getParticipant();
            } else {
                bm5 bm5Var2 = this.e;
                if (bm5Var2 != null) {
                    this.x = bm5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        yi9 yi9Var = this.a0;
        dh2 dh2Var = this.J;
        vn5 vn5Var = this.y;
        qm5 qm5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (ul5.v5 || (eh2Var4 = this.x) == null || (this.d == null && (!dh2.E(eh2Var4.a, eh2Var4.b, dh2Var) || (!dh2Var.x && this.x != dh2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = xwa.o() <= 0;
                    if (qm5Var.f0 == null && z11) {
                        if (z12) {
                            vn5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new qy((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (vn5Var.s) {
                            jn7 jn7Var = this.D0;
                            if (jn7Var != null) {
                                cn.r(jn7Var);
                                this.D0 = null;
                            }
                            jn7 jn7Var2 = new jn7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = jn7Var2;
                            cn.g3(jn7Var2);
                        } else {
                            if (z12) {
                                vn5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            vn5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        eh2 eh2Var5 = this.x;
                        sharedInstance.removeRemoteSink(eh2Var5.a, eh2Var5.b);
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
            bm5 bm5Var3 = this.c;
            if (bm5Var3 != null || this.d != null || this.e != null || this.b) {
                if (bm5Var3 != null) {
                    this.x = bm5Var3.getParticipant();
                } else {
                    zl5 zl5Var = this.d;
                    if (zl5Var != null) {
                        this.x = zl5Var.getVideoParticipant();
                    } else {
                        bm5 bm5Var4 = this.e;
                        if (bm5Var4 != null) {
                            this.x = bm5Var4.getParticipant();
                        }
                    }
                }
                eh2 eh2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = eh2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((dh2Var.x || eh2Var6 == dh2Var.z) && dh2.E(groupCallParticipant, eh2Var6.b, dh2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    eh2 eh2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(eh2Var7.a, eh2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        eh2 eh2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(eh2Var8.a, eh2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                ul5 ul5Var = this.K;
                if (ul5Var.k4.size() > 0) {
                    ao5Var = (ao5) pl4.n(1, ul5Var.k4);
                    this.q0 = ao5Var;
                } else {
                    ao5Var = new ao5();
                    this.q0 = ao5Var;
                }
                ao5Var.g = this;
                ao5Var.c = yi9Var;
                ao5Var.c(false);
                k(false);
                jn7 jn7Var3 = this.D0;
                if (jn7Var3 != null) {
                    cn.r(jn7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    vn5Var.addView(this, eff.e(46, 46, 51));
                    vn5Var.L.add(this);
                    long F12 = qh7.F1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = vn5Var.x;
                    longSparseIntArray.put(F12, longSparseIntArray.get(F12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (qm5Var.f0 != null || this.d == null || this.c != null || qm5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new sm5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                eh2Var = this.x;
                eh2Var2 = dh2Var.z;
                q4b q4bVar = this.P;
                if (eh2Var != eh2Var2) {
                    if (q4bVar.getVisibility() != 4) {
                        q4bVar.setVisibility(4);
                        yi9Var.setVisibility(4);
                    }
                } else if (q4bVar.getVisibility() != 0) {
                    q4bVar.setVisibility(0);
                    yi9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = ul5.u5 && (!vn5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        zl5 zl5Var2 = this.d;
                        if (zl5Var2 == null || this.c != null || vn5Var.b) {
                            if (!this.h) {
                                if (zl5Var2 == null || this.c != null) {
                                    bm5 bm5Var5 = this.e;
                                    if (bm5Var5 == null || !z14) {
                                        bm5 bm5Var6 = this.c;
                                        if ((bm5Var6 == null || zl5Var2 != null) && this.n) {
                                            if (bm5Var6 != null) {
                                                i = cn.M(80.0f);
                                            }
                                        } else if (bm5Var6 != null) {
                                            f = bm5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = cn.M(46.0f);
                                        }
                                    } else {
                                        float f2 = bm5Var5.a;
                                        z6 = bm5Var5.b.e.size();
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
                                            qm5Var.requestLayout();
                                        } else {
                                            qm5Var.a();
                                            this.s = true;
                                        }
                                        cn.g3(new w85(this, (byte) 15));
                                        vn5Var.requestLayout();
                                        invalidate();
                                    }
                                    eh2Var3 = this.x;
                                    if (eh2Var3.a.self || eh2Var3.b || VoIPService.getSharedInstance() == null) {
                                        d8d d8dVar2 = qm5Var.d;
                                        d8d d8dVar3 = qm5Var.d;
                                        d8dVar2.setMirror(false);
                                        d8dVar3.setRotateTextureWithScreen(true);
                                        d8dVar3.setUseCameraRotation(false);
                                    } else {
                                        d8d d8dVar4 = qm5Var.d;
                                        d8d d8dVar5 = qm5Var.d;
                                        d8dVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        d8dVar5.setRotateTextureWithScreen(true);
                                        d8dVar5.setUseCameraRotation(true);
                                    }
                                    z7 = qm5Var.a;
                                    d8dVar = qm5Var.d;
                                    if (!z7) {
                                        ((WindowManager) qm5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        d8dVar.setMaxTextureSize(0);
                                    } else {
                                        d8dVar.setMaxTextureSize(720);
                                    }
                                    eh2 eh2Var9 = this.x;
                                    E = dh2.E(eh2Var9.a, eh2Var9.b, dh2Var);
                                    tm5Var = this.e0;
                                    if (E || !(dh2Var.x || this.x == dh2Var.z)) {
                                        ImageReceiver imageReceiver = tm5Var.a;
                                        le0 le0Var = tm5Var.c;
                                        imageReceiver.d = i2;
                                        F1 = qh7.F1(this.x.a.peer);
                                        if (im3.D(F1)) {
                                            TLRPC.Chat O0 = cq7.w1(k5.a(yuc.w0).a).O0(Long.valueOf(-F1));
                                            le0Var.p(O0);
                                            a = tz5.a(0, O0);
                                            a2 = tz5.a(1, O0);
                                            chat = O0;
                                        } else {
                                            TLRPC.User b22 = cq7.w1(k5.a(i2).a).b2(Long.valueOf(F1));
                                            le0Var.q(b22);
                                            a = tz5.l(i2, 0, b22);
                                            a2 = tz5.l(i2, 1, b22);
                                            chat = b22;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        tz5 tz5Var = a;
                                        tm5Var.a.c0(tz5Var, null, (a2 != null || (y = sz5.z().y(a2.f)) == null) ? le0Var : y, null, chat2, 0);
                                        tm5Var.b.c0(tz5Var, "50_50_b", new ColorDrawable(d7c.v0(null, d7c.ch, false)), null, chat2, 0);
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
                                            tm5Var.setVisibility(z16 ? 8 : 0);
                                            tm5Var.setAlpha(this.d0);
                                            qm5Var.invalidate();
                                        } else {
                                            if (!z16 && tm5Var.getVisibility() != 0) {
                                                tm5Var.setVisibility(0);
                                                tm5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new pm5(this, b2));
                                            this.f0.addListener(new sm5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            tm5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(d8dVar, this.x.b);
                                    }
                                    ao5 ao5Var2 = this.q0;
                                    ao5Var2.h = this.x.a;
                                    ao5Var2.c(z3);
                                    if (tm5Var.getVisibility() == 0) {
                                        tm5Var.a(true);
                                    }
                                    eh2 eh2Var10 = this.x;
                                    boolean z17 = eh2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = eh2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        d8dVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        qm5Var.invalidate();
                                    }
                                    if (ul5.v5 && this.c0) {
                                        if (!d8dVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(d8dVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            eh2 eh2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(eh2Var11.a, eh2Var11.b, d8dVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            eh2 eh2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(eh2Var12.a, eh2Var12.b, d8dVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                eh2 eh2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(eh2Var13.a, eh2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                eh2 eh2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(eh2Var14.a, eh2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (ul5.v5 && d8dVar.c.S) {
                                            f();
                                            f6c f6cVar = d8dVar.c;
                                            f6cVar.a = false;
                                            f6cVar.S = false;
                                            d8dVar.setAlpha(0.0f);
                                            qm5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = cn.M(80.0f);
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
                                    cn.g3(new w85(this, (byte) 15));
                                    vn5Var.requestLayout();
                                    invalidate();
                                }
                                eh2Var3 = this.x;
                                if (eh2Var3.a.self) {
                                }
                                d8d d8dVar22 = qm5Var.d;
                                d8d d8dVar32 = qm5Var.d;
                                d8dVar22.setMirror(false);
                                d8dVar32.setRotateTextureWithScreen(true);
                                d8dVar32.setUseCameraRotation(false);
                                z7 = qm5Var.a;
                                d8dVar = qm5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                eh2 eh2Var92 = this.x;
                                E = dh2.E(eh2Var92.a, eh2Var92.b, dh2Var);
                                tm5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = tm5Var.a;
                                le0 le0Var2 = tm5Var.c;
                                imageReceiver2.d = i2;
                                F1 = qh7.F1(this.x.a.peer);
                                if (im3.D(F1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                tz5 tz5Var2 = a;
                                tm5Var.a.c0(tz5Var2, null, (a2 != null || (y = sz5.z().y(a2.f)) == null) ? le0Var2 : y, null, chat22, 0);
                                tm5Var.b.c0(tz5Var2, "50_50_b", new ColorDrawable(d7c.v0(null, d7c.ch, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(d8dVar, this.x.b);
                                }
                                ao5 ao5Var22 = this.q0;
                                ao5Var22.h = this.x.a;
                                ao5Var22.c(z3);
                                if (tm5Var.getVisibility() == 0) {
                                }
                                eh2 eh2Var102 = this.x;
                                boolean z172 = eh2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = eh2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (ul5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (ul5.v5) {
                                    f();
                                    f6c f6cVar2 = d8dVar.c;
                                    f6cVar2.a = false;
                                    f6cVar2.S = false;
                                    d8dVar.setAlpha(0.0f);
                                    qm5Var.e.setAlpha(0.0f);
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
                        eh2Var3 = this.x;
                        if (eh2Var3.a.self) {
                        }
                        d8d d8dVar222 = qm5Var.d;
                        d8d d8dVar322 = qm5Var.d;
                        d8dVar222.setMirror(false);
                        d8dVar322.setRotateTextureWithScreen(true);
                        d8dVar322.setUseCameraRotation(false);
                        z7 = qm5Var.a;
                        d8dVar = qm5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        eh2 eh2Var922 = this.x;
                        E = dh2.E(eh2Var922.a, eh2Var922.b, dh2Var);
                        tm5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = tm5Var.a;
                        le0 le0Var22 = tm5Var.c;
                        imageReceiver22.d = i2;
                        F1 = qh7.F1(this.x.a.peer);
                        if (im3.D(F1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        tz5 tz5Var22 = a;
                        tm5Var.a.c0(tz5Var22, null, (a2 != null || (y = sz5.z().y(a2.f)) == null) ? le0Var22 : y, null, chat222, 0);
                        tm5Var.b.c0(tz5Var22, "50_50_b", new ColorDrawable(d7c.v0(null, d7c.ch, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        ao5 ao5Var222 = this.q0;
                        ao5Var222.h = this.x.a;
                        ao5Var222.c(z3);
                        if (tm5Var.getVisibility() == 0) {
                        }
                        eh2 eh2Var1022 = this.x;
                        boolean z1722 = eh2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = eh2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (ul5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (ul5.v5) {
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
                    eh2Var3 = this.x;
                    if (eh2Var3.a.self) {
                    }
                    d8d d8dVar2222 = qm5Var.d;
                    d8d d8dVar3222 = qm5Var.d;
                    d8dVar2222.setMirror(false);
                    d8dVar3222.setRotateTextureWithScreen(true);
                    d8dVar3222.setUseCameraRotation(false);
                    z7 = qm5Var.a;
                    d8dVar = qm5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    eh2 eh2Var9222 = this.x;
                    E = dh2.E(eh2Var9222.a, eh2Var9222.b, dh2Var);
                    tm5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = tm5Var.a;
                    le0 le0Var222 = tm5Var.c;
                    imageReceiver222.d = i2;
                    F1 = qh7.F1(this.x.a.peer);
                    if (im3.D(F1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    tz5 tz5Var222 = a;
                    tm5Var.a.c0(tz5Var222, null, (a2 != null || (y = sz5.z().y(a2.f)) == null) ? le0Var222 : y, null, chat2222, 0);
                    tm5Var.b.c0(tz5Var222, "50_50_b", new ColorDrawable(d7c.v0(null, d7c.ch, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    ao5 ao5Var2222 = this.q0;
                    ao5Var2222.h = this.x.a;
                    ao5Var2222.c(z3);
                    if (tm5Var.getVisibility() == 0) {
                    }
                    eh2 eh2Var10222 = this.x;
                    boolean z17222 = eh2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = eh2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (ul5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (ul5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long F13 = qh7.F1(this.x.a.peer);
                if (im3.D(F13)) {
                    str2 = lvc.r(cq7.w1(k5.a(i2).a).b2(Long.valueOf(F13)));
                } else {
                    TLRPC.Chat O02 = cq7.w1(k5.a(i2).a).O0(Long.valueOf(-F13));
                    str2 = O02 != null ? O02.title : str;
                }
                q4bVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        eh2Var = this.x;
        eh2Var2 = dh2Var.z;
        q4b q4bVar2 = this.P;
        if (eh2Var != eh2Var2) {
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
        ao5 ao5Var = this.q0;
        if (ao5Var == null) {
            return;
        }
        if (ao5Var.k) {
            v02 = d7c.v0(null, d7c.bh, false);
        } else {
            if (!ao5Var.e) {
                v0 = d7c.v0(null, d7c.Zg, false);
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
                ofFloat.addUpdateListener(new yl5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new gz0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = d7c.v0(null, d7c.Zg, false);
        }
        i = v02;
        v0 = i;
        if (this.F0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - cn.M(6.0f);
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
        bm5 bm5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = ul5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = cn.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        yi9 yi9Var = this.a0;
        q4b q4bVar = this.P;
        if (z3) {
            q4bVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            yi9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            q4bVar.animate().cancel();
            q4bVar.setScaleX(1.0f);
            q4bVar.setScaleY(1.0f);
            yi9Var.animate().cancel();
            yi9Var.setScaleX(1.0f);
            yi9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (ul5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - cn.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - cn.M(4.0f), TLObject.FLAG_30));
            } else if (ul5.t5) {
                super.onMeasure(k09.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - cn.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.z0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (cn.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.L) {
            this.z0 = 1.0f;
            int i4 = 6;
            if ((!ul5.u5 || this.e == null) && !ul5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - cn.M(344.0f);
            } else if (ul5.u5) {
                M = cn.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (cn.M(14.0f) << 1)) + (ul5.t5 ? -cn.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                bm5Var = this.e;
                if (bm5Var == null) {
                    f = bm5Var.getItemHeight() - cn.M(4.0f);
                    M2 = cn.M(4.0f);
                } else {
                    if (ul5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (ul5.t5 ? 3 : 2);
                    }
                    M2 = cn.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.b0.getVisibility() != 0 ? f3 - cn.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.M / i4) * size;
            bm5Var = this.e;
            if (bm5Var == null) {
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
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(120.0f), 0, mr2.p(-16777216, v28.E1), Shader.TileMode.CLAMP));
        }
        q4bVar.setPivotX(0.0f);
        q4bVar.setPivotY(q4bVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        tm5 tm5Var = this.e0;
        tm5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        tm5Var.r = f;
        tm5Var.s = (f - tm5Var.n) / 200.0f;
    }

    public void setPrimaryView(bm5 bm5Var) {
        if (this.c != bm5Var) {
            this.c = bm5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(zl5 zl5Var) {
        if (this.d != zl5Var) {
            this.d = zl5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(bm5 bm5Var) {
        if (this.e != bm5Var) {
            this.e = bm5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
