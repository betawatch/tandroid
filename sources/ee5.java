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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ee5 extends FrameLayout implements kf5 {
    public ce7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final le2 G;
    public int G0;
    public final dd5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final tra M;
    public int N;
    public final cy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final n79 U;
    public final ImageView V;
    public boolean W;
    public final ae5 a;
    public float a0;
    public boolean b;
    public final de5 b0;
    public kd5 c;
    public ValueAnimator c0;
    public id5 d;
    public boolean d0;
    public kd5 e;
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
    public lf5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final b63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public me2 x;
    public ImageView x0;
    public final gf5 y;
    public boolean y0;
    public final Rect z0;

    public ee5(gf5 gf5Var, le2 le2Var, dd5 dd5Var) {
        super(gf5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = le2Var;
        int i = dd5Var.a;
        this.L = i;
        b63 b63Var = new b63(gf5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = b63Var;
        b63Var.a(true, false);
        float f = -ol.M(4.0f);
        float M = ol.M(6.0f);
        float M2 = ol.M(6.0f);
        b63Var.i = f;
        b63Var.j = M;
        b63Var.k = M2;
        b63Var.invalidateSelf();
        float O = ol.O(3.4f);
        b63Var.c.setStrokeWidth(O);
        b63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = gf5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(ol.o());
        textPaint2.setTextSize(ol.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = of6.M0(2131742862, null);
        String M02 = of6.M0(2131742859, null);
        int M3 = ol.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(of6.a0("VoipVideoNotAvailable", null, 2131742864, of6.G(yg7.s1(i).l4.W0.f(), "Participants", new Object[0])), textPaint, ol.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = of6.M0(2131742860, null);
        ae5 ae5Var = new ae5(this, gf5Var.getContext(), le2Var, gf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, dd5Var, M0, textPaint.measureText(M0));
        this.a = ae5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        isc iscVar = ae5Var.d;
        iscVar.setScalingType(scalingType);
        this.y = gf5Var;
        this.H = dd5Var;
        iscVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new be5(this));
        TextureView textureView = ae5Var.e;
        if (textureView != null) {
            iscVar.setBackgroundRenderer(textureView);
            if (!iscVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        iscVar.setAlpha(0.0f);
        addView(ae5Var);
        de5 de5Var = new de5(this, getContext());
        this.b0 = de5Var;
        addView(de5Var);
        tra traVar = new tra(gf5Var.getContext());
        this.M = traVar;
        traVar.setTextSize(13);
        traVar.setTextColor(lo2.o(-1, 229));
        traVar.setTypeface(ol.o());
        traVar.setFullTextMaxLines(1);
        traVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(gf5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(traVar, sye.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, sye.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(2.0f));
        paint.setColor(wtb.w0(null, wtb.hh, false));
        frameLayout.setClipChildren(false);
        n79 n79Var = new n79(gf5Var.getContext());
        this.U = n79Var;
        addView(n79Var, sye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(gf5Var.getContext());
        this.V = imageView;
        addView(imageView, sye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        imageView.setImageDrawable(gf5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = ol.M(19.0f);
        int o = lo2.o(-1, 100);
        eg0 i0 = wtb.i0(M4, M4, M4, M4, 0, o, o);
        cy0 cy0Var = new cy0((byte) 4, gf5Var.getContext(), this);
        this.O = cy0Var;
        cy0Var.setText(of6.M0(2131742858, null));
        cy0Var.setTextSize(1, 15.0f);
        cy0Var.setTypeface(ol.o());
        cy0Var.setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
        cy0Var.setTextColor(-1);
        cy0Var.setBackground(i0);
        cy0Var.setGravity(17);
        cy0Var.setOnClickListener(new kj3(this, (byte) 28));
        addView(cy0Var, sye.e(-2, 38, 51));
    }

    public static ee5 c(ArrayList arrayList, ya5 ya5Var, kd5 kd5Var, id5 id5Var, kd5 kd5Var2, me2 me2Var, le2 le2Var, dd5 dd5Var) {
        ee5 ee5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                ee5Var = null;
                break;
            }
            if (me2Var.equals(((ee5) arrayList.get(i)).x)) {
                ee5Var = (ee5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (ee5Var == null) {
            ee5Var = new ee5(ya5Var, le2Var, dd5Var);
        }
        if (kd5Var != null) {
            ee5Var.setPrimaryView(kd5Var);
        }
        if (id5Var != null) {
            ee5Var.setSecondaryView(id5Var);
        }
        if (kd5Var2 != null) {
            ee5Var.setTabletGridView(kd5Var2);
        }
        return ee5Var;
    }

    @Override // kf5
    public final void a() {
        invalidate();
        k(true);
        de5 de5Var = this.b0;
        if (de5Var.getVisibility() == 0) {
            de5Var.a(true);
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
                me2 me2Var = this.x;
                sharedInstance.removeRemoteSink(me2Var.a, me2Var.b);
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
            me2 me2Var = this.x;
            boolean z = me2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = me2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = s87.B1(this.x.a.peer);
                me2 me2Var2 = this.x;
                boolean z2 = me2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && me2Var2.b) {
                    imageReceiver.g0(new ml7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.L;
                if (B1 > 0) {
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(B1));
                    cr5 l = cr5.l(i, 1, X1);
                    int c = X1 != null ? oc0.c(X1.id) : lo2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lo2.f(0.2f, c, -16777216), lo2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-B1));
                cr5 a = cr5.a(1, M0);
                int c2 = M0 != null ? oc0.c(M0.id) : lo2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lo2.f(0.2f, c2, -16777216), lo2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        gf5 gf5Var = this.y;
        ae5 ae5Var = this.a;
        if (z) {
            float y = (ae5Var.getY() + ae5Var.getMeasuredHeight()) - ae5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            n79 n79Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - gf5Var.n);
                n79Var.setAlpha(1.0f - gf5Var.n);
            } else if (this.b || this.r) {
                if (!dd5.q5 && !dd5.r5) {
                    measuredHeight = my6.B(1.0f, gf5Var.a0, ol.M(90.0f) * gf5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                n79Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - gf5Var.c);
                n79Var.setAlpha(1.0f - gf5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                n79Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            tra traVar = this.M;
            if (z3 || this.r) {
                traVar.setFullAlpha(gf5Var.c);
            } else {
                traVar.setFullAlpha(0.0f);
            }
            n79Var.setTranslationX(frameLayout.getX());
            n79Var.setTranslationY(measuredHeight - ol.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((ae5Var.getMeasuredWidth() - (ae5Var.P * 2.0f)) - ol.M(32.0f));
                imageView.setTranslationY(measuredHeight - ol.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - gf5Var.c, 1.0f - gf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : ol.M(6.0f) * gf5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            lf5 lf5Var = this.n0;
            if (lf5Var != null) {
                boolean z4 = lf5Var.e;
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
            float f5 = (1.0f - gf5Var.n) * (1.0f - gf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ol.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = ol.P;
                rectF.set(ae5Var.getX() + ae5Var.P, ae5Var.getY() + ae5Var.O, (ae5Var.getX() + ae5Var.getMeasuredWidth()) - ae5Var.P, (ae5Var.getY() + ae5Var.getMeasuredHeight()) - ae5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = ae5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ol.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.p0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        lf5 lf5Var = this.n0;
        if (lf5Var != null) {
            this.H.h4.add(lf5Var);
            this.n0.b();
            lf5 lf5Var2 = this.n0;
            lf5Var2.c = null;
            lf5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        n35 n35Var = new n35((Object) this, (byte) 7);
        xsb xsbVar = this.a.d.c;
        synchronized (xsbVar.c) {
            try {
                d1 d1Var = xsbVar.d;
                if (d1Var != null) {
                    d1Var.post(new imc(xsbVar, n35Var, (byte) 3));
                }
            } catch (Exception e) {
                ue4.g(e, true);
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
        long B1 = s87.B1(this.x.a.peer);
        boolean D = uh3.D(B1);
        int i = xgc.t0;
        return D ? lhc.r(yg7.s1(k5.a(i).a).X1(Long.valueOf(B1))) : yg7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public kd5 getPrimaryView() {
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
        kd5 kd5Var = this.c;
        if (kd5Var != null) {
            kd5Var.invalidate();
            dd5 dd5Var = this.H;
            if (dd5Var.I4 == this.c) {
                dd5Var.b.invalidate();
            }
        }
        id5 id5Var = this.d;
        if (id5Var != null) {
            id5Var.invalidate();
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
        lf5 lf5Var;
        boolean z2;
        boolean z3;
        me2 me2Var;
        me2 me2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        me2 me2Var3;
        boolean z7;
        isc iscVar;
        boolean E;
        de5 de5Var;
        long B1;
        cr5 a;
        cr5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        me2 me2Var4;
        kd5 kd5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((kd5Var = this.c) != null || this.d != null || this.e != null)) {
            if (kd5Var != null) {
                this.x = kd5Var.getParticipant();
            } else {
                kd5 kd5Var2 = this.e;
                if (kd5Var2 != null) {
                    this.x = kd5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        n79 n79Var = this.U;
        le2 le2Var = this.G;
        gf5 gf5Var = this.y;
        ae5 ae5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (dd5.s5 || (me2Var4 = this.x) == null || (this.d == null && (!le2.E(me2Var4.a, me2Var4.b, le2Var) || (!le2Var.x && this.x != le2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = lka.o() <= 0;
                    if (ae5Var.c0 == null && z11) {
                        if (z12) {
                            gf5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new cx((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (gf5Var.s) {
                            ce7 ce7Var = this.A0;
                            if (ce7Var != null) {
                                ol.r(ce7Var);
                                this.A0 = null;
                            }
                            ce7 ce7Var2 = new ce7((Object) this, z12, (Object) this, (byte) 23);
                            this.A0 = ce7Var2;
                            ol.d3(ce7Var2);
                        } else {
                            if (z12) {
                                gf5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            gf5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        me2 me2Var5 = this.x;
                        sharedInstance.removeRemoteSink(me2Var5.a, me2Var5.b);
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
            kd5 kd5Var3 = this.c;
            if (kd5Var3 != null || this.d != null || this.e != null || this.b) {
                if (kd5Var3 != null) {
                    this.x = kd5Var3.getParticipant();
                } else {
                    id5 id5Var = this.d;
                    if (id5Var != null) {
                        this.x = id5Var.getVideoParticipant();
                    } else {
                        kd5 kd5Var4 = this.e;
                        if (kd5Var4 != null) {
                            this.x = kd5Var4.getParticipant();
                        }
                    }
                }
                me2 me2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = me2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((le2Var.x || me2Var6 == le2Var.z) && le2.E(groupCallParticipant, me2Var6.b, le2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    me2 me2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(me2Var7.a, me2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        me2 me2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(me2Var8.a, me2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                dd5 dd5Var = this.H;
                if (dd5Var.h4.size() > 0) {
                    lf5Var = (lf5) ig4.l(1, dd5Var.h4);
                    this.n0 = lf5Var;
                } else {
                    lf5Var = new lf5();
                    this.n0 = lf5Var;
                }
                lf5Var.g = this;
                lf5Var.c = n79Var;
                lf5Var.c(false);
                k(false);
                ce7 ce7Var3 = this.A0;
                if (ce7Var3 != null) {
                    ol.r(ce7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    gf5Var.addView(this, sye.e(46, 46, 51));
                    gf5Var.I.add(this);
                    long B12 = s87.B1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = gf5Var.x;
                    longSparseIntArray.put(B12, longSparseIntArray.get(B12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (ae5Var.c0 != null || this.d == null || this.c != null || ae5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new ce5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                me2Var = this.x;
                me2Var2 = le2Var.z;
                tra traVar = this.M;
                if (me2Var != me2Var2) {
                    if (traVar.getVisibility() != 4) {
                        traVar.setVisibility(4);
                        n79Var.setVisibility(4);
                    }
                } else if (traVar.getVisibility() != 0) {
                    traVar.setVisibility(0);
                    n79Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = dd5.r5 && (!gf5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        id5 id5Var2 = this.d;
                        if (id5Var2 == null || this.c != null || gf5Var.b) {
                            if (!this.h) {
                                if (id5Var2 == null || this.c != null) {
                                    kd5 kd5Var5 = this.e;
                                    if (kd5Var5 == null || !z14) {
                                        kd5 kd5Var6 = this.c;
                                        if ((kd5Var6 == null || id5Var2 != null) && this.n) {
                                            if (kd5Var6 != null) {
                                                i = ol.M(80.0f);
                                            }
                                        } else if (kd5Var6 != null) {
                                            f = kd5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = ol.M(46.0f);
                                        }
                                    } else {
                                        float f2 = kd5Var5.a;
                                        z6 = kd5Var5.b.e.size();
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
                                            ae5Var.requestLayout();
                                        } else {
                                            ae5Var.a();
                                            this.s = true;
                                        }
                                        ol.d3(new qc5(this, (byte) 3));
                                        gf5Var.requestLayout();
                                        invalidate();
                                    }
                                    me2Var3 = this.x;
                                    if (me2Var3.a.self || me2Var3.b || VoIPService.getSharedInstance() == null) {
                                        isc iscVar2 = ae5Var.d;
                                        isc iscVar3 = ae5Var.d;
                                        iscVar2.setMirror(false);
                                        iscVar3.setRotateTextureWithScreen(true);
                                        iscVar3.setUseCameraRotation(false);
                                    } else {
                                        isc iscVar4 = ae5Var.d;
                                        isc iscVar5 = ae5Var.d;
                                        iscVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        iscVar5.setRotateTextureWithScreen(true);
                                        iscVar5.setUseCameraRotation(true);
                                    }
                                    z7 = ae5Var.a;
                                    iscVar = ae5Var.d;
                                    if (!z7) {
                                        ((WindowManager) ae5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        iscVar.setMaxTextureSize(0);
                                    } else {
                                        iscVar.setMaxTextureSize(720);
                                    }
                                    me2 me2Var9 = this.x;
                                    E = le2.E(me2Var9.a, me2Var9.b, le2Var);
                                    de5Var = this.b0;
                                    if (E || !(le2Var.x || this.x == le2Var.z)) {
                                        ImageReceiver imageReceiver = de5Var.a;
                                        oc0 oc0Var = de5Var.c;
                                        imageReceiver.d = i2;
                                        B1 = s87.B1(this.x.a.peer);
                                        if (uh3.D(B1)) {
                                            TLRPC.Chat M0 = yg7.s1(k5.a(xgc.t0).a).M0(Long.valueOf(-B1));
                                            oc0Var.p(M0);
                                            a = cr5.a(0, M0);
                                            a2 = cr5.a(1, M0);
                                            chat = M0;
                                        } else {
                                            TLRPC.User X1 = yg7.s1(k5.a(i2).a).X1(Long.valueOf(B1));
                                            oc0Var.q(X1);
                                            a = cr5.l(i2, 0, X1);
                                            a2 = cr5.l(i2, 1, X1);
                                            chat = X1;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        cr5 cr5Var = a;
                                        de5Var.a.d0(cr5Var, null, (a2 != null || (y = br5.z().y(a2.f)) == null) ? oc0Var : y, null, chat2, 0);
                                        de5Var.b.d0(cr5Var, "50_50_b", new ColorDrawable(wtb.w0(null, wtb.kh, false)), null, chat2, 0);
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
                                            de5Var.setVisibility(z16 ? 8 : 0);
                                            de5Var.setAlpha(this.a0);
                                            ae5Var.invalidate();
                                        } else {
                                            if (!z16 && de5Var.getVisibility() != 0) {
                                                de5Var.setVisibility(0);
                                                de5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.W ? 0.0f : 1.0f);
                                            this.c0 = ofFloat;
                                            ofFloat.addUpdateListener(new yd5(this, b2));
                                            this.c0.addListener(new ce5(this, b));
                                            this.c0.start();
                                        }
                                        if (this.W) {
                                            de5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(iscVar, this.x.b);
                                    }
                                    lf5 lf5Var2 = this.n0;
                                    lf5Var2.h = this.x.a;
                                    lf5Var2.c(z3);
                                    if (de5Var.getVisibility() == 0) {
                                        de5Var.a(true);
                                    }
                                    me2 me2Var10 = this.x;
                                    boolean z17 = me2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = me2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.s0 != z9) {
                                        this.s0 = z9;
                                        iscVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        ae5Var.invalidate();
                                    }
                                    if (dd5.s5 && this.W) {
                                        if (!iscVar.c.P) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(iscVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            me2 me2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(me2Var11.a, me2Var11.b, iscVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            me2 me2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(me2Var12.a, me2Var12.b, iscVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                me2 me2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(me2Var13.a, me2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                me2 me2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(me2Var14.a, me2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (dd5.s5 && iscVar.c.P) {
                                            f();
                                            xsb xsbVar = iscVar.c;
                                            xsbVar.a = false;
                                            xsbVar.P = false;
                                            iscVar.setAlpha(0.0f);
                                            ae5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = ol.M(80.0f);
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
                                    ol.d3(new qc5(this, (byte) 3));
                                    gf5Var.requestLayout();
                                    invalidate();
                                }
                                me2Var3 = this.x;
                                if (me2Var3.a.self) {
                                }
                                isc iscVar22 = ae5Var.d;
                                isc iscVar32 = ae5Var.d;
                                iscVar22.setMirror(false);
                                iscVar32.setRotateTextureWithScreen(true);
                                iscVar32.setUseCameraRotation(false);
                                z7 = ae5Var.a;
                                iscVar = ae5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                me2 me2Var92 = this.x;
                                E = le2.E(me2Var92.a, me2Var92.b, le2Var);
                                de5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = de5Var.a;
                                oc0 oc0Var2 = de5Var.c;
                                imageReceiver2.d = i2;
                                B1 = s87.B1(this.x.a.peer);
                                if (uh3.D(B1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                cr5 cr5Var2 = a;
                                de5Var.a.d0(cr5Var2, null, (a2 != null || (y = br5.z().y(a2.f)) == null) ? oc0Var2 : y, null, chat22, 0);
                                de5Var.b.d0(cr5Var2, "50_50_b", new ColorDrawable(wtb.w0(null, wtb.kh, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(iscVar, this.x.b);
                                }
                                lf5 lf5Var22 = this.n0;
                                lf5Var22.h = this.x.a;
                                lf5Var22.c(z3);
                                if (de5Var.getVisibility() == 0) {
                                }
                                me2 me2Var102 = this.x;
                                boolean z172 = me2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = me2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z9) {
                                }
                                if (dd5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (dd5.s5) {
                                    f();
                                    xsb xsbVar2 = iscVar.c;
                                    xsbVar2.a = false;
                                    xsbVar2.P = false;
                                    iscVar.setAlpha(0.0f);
                                    ae5Var.e.setAlpha(0.0f);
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
                        me2Var3 = this.x;
                        if (me2Var3.a.self) {
                        }
                        isc iscVar222 = ae5Var.d;
                        isc iscVar322 = ae5Var.d;
                        iscVar222.setMirror(false);
                        iscVar322.setRotateTextureWithScreen(true);
                        iscVar322.setUseCameraRotation(false);
                        z7 = ae5Var.a;
                        iscVar = ae5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        me2 me2Var922 = this.x;
                        E = le2.E(me2Var922.a, me2Var922.b, le2Var);
                        de5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = de5Var.a;
                        oc0 oc0Var22 = de5Var.c;
                        imageReceiver22.d = i2;
                        B1 = s87.B1(this.x.a.peer);
                        if (uh3.D(B1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        cr5 cr5Var22 = a;
                        de5Var.a.d0(cr5Var22, null, (a2 != null || (y = br5.z().y(a2.f)) == null) ? oc0Var22 : y, null, chat222, 0);
                        de5Var.b.d0(cr5Var22, "50_50_b", new ColorDrawable(wtb.w0(null, wtb.kh, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        lf5 lf5Var222 = this.n0;
                        lf5Var222.h = this.x.a;
                        lf5Var222.c(z3);
                        if (de5Var.getVisibility() == 0) {
                        }
                        me2 me2Var1022 = this.x;
                        boolean z1722 = me2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = me2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z9) {
                        }
                        if (dd5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (dd5.s5) {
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
                    me2Var3 = this.x;
                    if (me2Var3.a.self) {
                    }
                    isc iscVar2222 = ae5Var.d;
                    isc iscVar3222 = ae5Var.d;
                    iscVar2222.setMirror(false);
                    iscVar3222.setRotateTextureWithScreen(true);
                    iscVar3222.setUseCameraRotation(false);
                    z7 = ae5Var.a;
                    iscVar = ae5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    me2 me2Var9222 = this.x;
                    E = le2.E(me2Var9222.a, me2Var9222.b, le2Var);
                    de5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = de5Var.a;
                    oc0 oc0Var222 = de5Var.c;
                    imageReceiver222.d = i2;
                    B1 = s87.B1(this.x.a.peer);
                    if (uh3.D(B1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    cr5 cr5Var222 = a;
                    de5Var.a.d0(cr5Var222, null, (a2 != null || (y = br5.z().y(a2.f)) == null) ? oc0Var222 : y, null, chat2222, 0);
                    de5Var.b.d0(cr5Var222, "50_50_b", new ColorDrawable(wtb.w0(null, wtb.kh, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    lf5 lf5Var2222 = this.n0;
                    lf5Var2222.h = this.x.a;
                    lf5Var2222.c(z3);
                    if (de5Var.getVisibility() == 0) {
                    }
                    me2 me2Var10222 = this.x;
                    boolean z17222 = me2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = me2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z9) {
                    }
                    if (dd5.s5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (dd5.s5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long B13 = s87.B1(this.x.a.peer);
                if (uh3.D(B13)) {
                    str2 = lhc.r(yg7.s1(k5.a(i2).a).X1(Long.valueOf(B13)));
                } else {
                    TLRPC.Chat M02 = yg7.s1(k5.a(i2).a).M0(Long.valueOf(-B13));
                    str2 = M02 != null ? M02.title : str;
                }
                traVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        me2Var = this.x;
        me2Var2 = le2Var.z;
        tra traVar2 = this.M;
        if (me2Var != me2Var2) {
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
        lf5 lf5Var = this.n0;
        if (lf5Var == null) {
            return;
        }
        if (lf5Var.k) {
            w02 = wtb.w0(null, wtb.jh, false);
        } else {
            if (!lf5Var.e) {
                w0 = wtb.w0(null, wtb.hh, false);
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
                ofFloat.addUpdateListener(new hd5(this, i2, i, i3, w0, (byte) 1));
                this.E0.addListener(new jx0(this, i, w0, (byte) 2));
                this.E0.start();
                return;
            }
            w02 = wtb.w0(null, wtb.hh, false);
        }
        i = w02;
        w0 = i;
        if (this.C0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - ol.M(6.0f);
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
        kd5 kd5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = dd5.q5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = ol.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        n79 n79Var = this.U;
        tra traVar = this.M;
        if (z3) {
            traVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            n79Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            traVar.animate().cancel();
            traVar.setScaleX(1.0f);
            traVar.setScaleY(1.0f);
            n79Var.animate().cancel();
            n79Var.setScaleX(1.0f);
            n79Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (dd5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - ol.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - ol.M(4.0f), TLObject.FLAG_30));
            } else if (dd5.q5) {
                super.onMeasure(np8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - ol.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (ol.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!dd5.r5 || this.e == null) && !dd5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - ol.M(344.0f);
            } else if (dd5.r5) {
                M = ol.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (ol.M(14.0f) << 1)) + (dd5.q5 ? -ol.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                kd5Var = this.e;
                if (kd5Var == null) {
                    f = kd5Var.getItemHeight() - ol.M(4.0f);
                    M2 = ol.M(4.0f);
                } else {
                    if (dd5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (dd5.q5 ? 3 : 2);
                    }
                    M2 = ol.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.V.getVisibility() != 0 ? f3 - ol.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.J / i4) * size;
            kd5Var = this.e;
            if (kd5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(120.0f), 0, lo2.o(-16777216, ds7.E1), Shader.TileMode.CLAMP));
        }
        traVar.setPivotX(0.0f);
        traVar.setPivotY(traVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        de5 de5Var = this.b0;
        de5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        de5Var.r = f;
        de5Var.s = (f - de5Var.n) / 200.0f;
    }

    public void setPrimaryView(kd5 kd5Var) {
        if (this.c != kd5Var) {
            this.c = kd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(id5 id5Var) {
        if (this.d != id5Var) {
            this.d = id5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(kd5 kd5Var) {
        if (this.e != kd5Var) {
            this.e = kd5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
