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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ld5 extends FrameLayout implements re5 {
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
    public final dra M;
    public int N;
    public final qx0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final u69 U;
    public final ImageView V;
    public boolean W;
    public final hd5 a;
    public float a0;
    public boolean b;
    public final kd5 b0;
    public rc5 c;
    public ValueAnimator c0;
    public pc5 d;
    public boolean d0;
    public rc5 e;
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
    public se5 n0;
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
    public final ne5 y;
    public boolean y0;
    public final Rect z0;

    public ld5(ne5 ne5Var, yd2 yd2Var, jc5 jc5Var) {
        super(ne5Var.getContext());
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
        i53 i53Var = new i53(ne5Var.getContext(), R.drawable.calls_video, -1);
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
        this.v0 = ne5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(gl.o());
        textPaint2.setTextSize(gl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = ve6.M0(2131742868, null);
        String M02 = ve6.M0(2131742865, null);
        int M3 = gl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(ve6.a0("VoipVideoNotAvailable", null, 2131742870, ve6.G(fg7.s1(i).l4.V0.f(), "Participants", new Object[0])), textPaint, gl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = ve6.M0(2131742866, null);
        hd5 hd5Var = new hd5(this, ne5Var.getContext(), yd2Var, ne5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, jc5Var, M0, textPaint.measureText(M0));
        this.a = hd5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        mrc mrcVar = hd5Var.d;
        mrcVar.setScalingType(scalingType);
        this.y = ne5Var;
        this.H = jc5Var;
        mrcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new id5(this));
        TextureView textureView = hd5Var.e;
        if (textureView != null) {
            mrcVar.setBackgroundRenderer(textureView);
            if (!mrcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        mrcVar.setAlpha(0.0f);
        addView(hd5Var);
        kd5 kd5Var = new kd5(this, getContext());
        this.b0 = kd5Var;
        addView(kd5Var);
        dra draVar = new dra(ne5Var.getContext());
        this.M = draVar;
        draVar.setTextSize(13);
        draVar.setTextColor(yn2.o(-1, 229));
        draVar.setTypeface(gl.o());
        draVar.setFullTextMaxLines(1);
        draVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(ne5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(draVar, uxe.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, uxe.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setColor(ctb.w0(null, ctb.hh, false));
        frameLayout.setClipChildren(false);
        u69 u69Var = new u69(ne5Var.getContext());
        this.U = u69Var;
        addView(u69Var, uxe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(ne5Var.getContext());
        this.V = imageView;
        addView(imageView, uxe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        imageView.setImageDrawable(ne5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = gl.M(19.0f);
        int o = yn2.o(-1, 100);
        rf0 i0 = ctb.i0(M4, M4, M4, M4, 0, o, o);
        qx0 qx0Var = new qx0((byte) 4, ne5Var.getContext(), this);
        this.O = qx0Var;
        qx0Var.setText(ve6.M0(2131742864, null));
        qx0Var.setTextSize(1, 15.0f);
        qx0Var.setTypeface(gl.o());
        qx0Var.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
        qx0Var.setTextColor(-1);
        qx0Var.setBackground(i0);
        qx0Var.setGravity(17);
        qx0Var.setOnClickListener(new ri3(this, (byte) 28));
        addView(qx0Var, uxe.e(-2, 38, 51));
    }

    public static ld5 c(ArrayList arrayList, fa5 fa5Var, rc5 rc5Var, pc5 pc5Var, rc5 rc5Var2, zd2 zd2Var, yd2 yd2Var, jc5 jc5Var) {
        ld5 ld5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                ld5Var = null;
                break;
            }
            if (zd2Var.equals(((ld5) arrayList.get(i)).x)) {
                ld5Var = (ld5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (ld5Var == null) {
            ld5Var = new ld5(fa5Var, yd2Var, jc5Var);
        }
        if (rc5Var != null) {
            ld5Var.setPrimaryView(rc5Var);
        }
        if (pc5Var != null) {
            ld5Var.setSecondaryView(pc5Var);
        }
        if (rc5Var2 != null) {
            ld5Var.setTabletGridView(rc5Var2);
        }
        return ld5Var;
    }

    @Override // re5
    public final void a() {
        invalidate();
        k(true);
        kd5 kd5Var = this.b0;
        if (kd5Var.getVisibility() == 0) {
            kd5Var.a(true);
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
                long B1 = a87.B1(this.x.a.peer);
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
                    jq5 l = jq5.l(i, 1, X1);
                    int c = X1 != null ? bc0.c(X1.id) : yn2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.f(0.2f, c, -16777216), yn2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-B1));
                jq5 a = jq5.a(1, M0);
                int c2 = M0 != null ? bc0.c(M0.id) : yn2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.f(0.2f, c2, -16777216), yn2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        ne5 ne5Var = this.y;
        hd5 hd5Var = this.a;
        if (z) {
            float y = (hd5Var.getY() + hd5Var.getMeasuredHeight()) - hd5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            u69 u69Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - ne5Var.n);
                u69Var.setAlpha(1.0f - ne5Var.n);
            } else if (this.b || this.r) {
                if (!jc5.q5 && !jc5.r5) {
                    measuredHeight = sw6.B(1.0f, ne5Var.a0, gl.M(90.0f) * ne5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                u69Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - ne5Var.c);
                u69Var.setAlpha(1.0f - ne5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                u69Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            dra draVar = this.M;
            if (z3 || this.r) {
                draVar.setFullAlpha(ne5Var.c);
            } else {
                draVar.setFullAlpha(0.0f);
            }
            u69Var.setTranslationX(frameLayout.getX());
            u69Var.setTranslationY(measuredHeight - gl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((hd5Var.getMeasuredWidth() - (hd5Var.P * 2.0f)) - gl.M(32.0f));
                imageView.setTranslationY(measuredHeight - gl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - ne5Var.c, 1.0f - ne5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : gl.M(6.0f) * ne5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            se5 se5Var = this.n0;
            if (se5Var != null) {
                boolean z4 = se5Var.e;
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
            float f5 = (1.0f - ne5Var.n) * (1.0f - ne5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / gl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(hd5Var.getX() + hd5Var.P, hd5Var.getY() + hd5Var.O, (hd5Var.getX() + hd5Var.getMeasuredWidth()) - hd5Var.P, (hd5Var.getY() + hd5Var.getMeasuredHeight()) - hd5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = hd5Var.b;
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
        se5 se5Var = this.n0;
        if (se5Var != null) {
            this.H.h4.add(se5Var);
            this.n0.b();
            se5 se5Var2 = this.n0;
            se5Var2.c = null;
            se5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        u25 u25Var = new u25((Object) this, (byte) 7);
        dsb dsbVar = this.a.d.c;
        synchronized (dsbVar.c) {
            try {
                d1 d1Var = dsbVar.d;
                if (d1Var != null) {
                    d1Var.post(new roc(dsbVar, u25Var, (byte) 2));
                }
            } catch (Exception e) {
                ae4.g(e, true);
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
        long B1 = a87.B1(this.x.a.peer);
        boolean D = bh3.D(B1);
        int i = bgc.t0;
        return D ? ogc.r(fg7.s1(k5.a(i).a).X1(Long.valueOf(B1))) : fg7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public rc5 getPrimaryView() {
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
        rc5 rc5Var = this.c;
        if (rc5Var != null) {
            rc5Var.invalidate();
            jc5 jc5Var = this.H;
            if (jc5Var.I4 == this.c) {
                jc5Var.b.invalidate();
            }
        }
        pc5 pc5Var = this.d;
        if (pc5Var != null) {
            pc5Var.invalidate();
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
        se5 se5Var;
        boolean z2;
        boolean z3;
        zd2 zd2Var;
        zd2 zd2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        zd2 zd2Var3;
        boolean z7;
        mrc mrcVar;
        boolean E;
        kd5 kd5Var;
        long B1;
        jq5 a;
        jq5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        zd2 zd2Var4;
        rc5 rc5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((rc5Var = this.c) != null || this.d != null || this.e != null)) {
            if (rc5Var != null) {
                this.x = rc5Var.getParticipant();
            } else {
                rc5 rc5Var2 = this.e;
                if (rc5Var2 != null) {
                    this.x = rc5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        u69 u69Var = this.U;
        yd2 yd2Var = this.G;
        ne5 ne5Var = this.y;
        hd5 hd5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (jc5.s5 || (zd2Var4 = this.x) == null || (this.d == null && (!yd2.E(zd2Var4.a, zd2Var4.b, yd2Var) || (!yd2Var.x && this.x != yd2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = vja.o() <= 0;
                    if (hd5Var.c0 == null && z11) {
                        if (z12) {
                            ne5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new pw((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (ne5Var.s) {
                            kd7 kd7Var = this.A0;
                            if (kd7Var != null) {
                                gl.r(kd7Var);
                                this.A0 = null;
                            }
                            kd7 kd7Var2 = new kd7((Object) this, z12, (Object) this, (byte) 23);
                            this.A0 = kd7Var2;
                            gl.d3(kd7Var2);
                        } else {
                            if (z12) {
                                ne5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            ne5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        zd2 zd2Var5 = this.x;
                        sharedInstance.removeRemoteSink(zd2Var5.a, zd2Var5.b);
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
            rc5 rc5Var3 = this.c;
            if (rc5Var3 != null || this.d != null || this.e != null || this.b) {
                if (rc5Var3 != null) {
                    this.x = rc5Var3.getParticipant();
                } else {
                    pc5 pc5Var = this.d;
                    if (pc5Var != null) {
                        this.x = pc5Var.getVideoParticipant();
                    } else {
                        rc5 rc5Var4 = this.e;
                        if (rc5Var4 != null) {
                            this.x = rc5Var4.getParticipant();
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
                    se5Var = (se5) of4.m(1, jc5Var.h4);
                    this.n0 = se5Var;
                } else {
                    se5Var = new se5();
                    this.n0 = se5Var;
                }
                se5Var.g = this;
                se5Var.c = u69Var;
                se5Var.c(false);
                k(false);
                kd7 kd7Var3 = this.A0;
                if (kd7Var3 != null) {
                    gl.r(kd7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    ne5Var.addView(this, uxe.e(46, 46, 51));
                    ne5Var.I.add(this);
                    long B12 = a87.B1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = ne5Var.x;
                    longSparseIntArray.put(B12, longSparseIntArray.get(B12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (hd5Var.c0 != null || this.d == null || this.c != null || hd5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new jd5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                zd2Var = this.x;
                zd2Var2 = yd2Var.z;
                dra draVar = this.M;
                if (zd2Var != zd2Var2) {
                    if (draVar.getVisibility() != 4) {
                        draVar.setVisibility(4);
                        u69Var.setVisibility(4);
                    }
                } else if (draVar.getVisibility() != 0) {
                    draVar.setVisibility(0);
                    u69Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = jc5.r5 && (!ne5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        pc5 pc5Var2 = this.d;
                        if (pc5Var2 == null || this.c != null || ne5Var.b) {
                            if (!this.h) {
                                if (pc5Var2 == null || this.c != null) {
                                    rc5 rc5Var5 = this.e;
                                    if (rc5Var5 == null || !z14) {
                                        rc5 rc5Var6 = this.c;
                                        if ((rc5Var6 == null || pc5Var2 != null) && this.n) {
                                            if (rc5Var6 != null) {
                                                i = gl.M(80.0f);
                                            }
                                        } else if (rc5Var6 != null) {
                                            f = rc5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = gl.M(46.0f);
                                        }
                                    } else {
                                        float f2 = rc5Var5.a;
                                        z6 = rc5Var5.b.e.size();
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
                                            hd5Var.requestLayout();
                                        } else {
                                            hd5Var.a();
                                            this.s = true;
                                        }
                                        gl.d3(new kc5(this, (byte) 2));
                                        ne5Var.requestLayout();
                                        invalidate();
                                    }
                                    zd2Var3 = this.x;
                                    if (zd2Var3.a.self || zd2Var3.b || VoIPService.getSharedInstance() == null) {
                                        mrc mrcVar2 = hd5Var.d;
                                        mrc mrcVar3 = hd5Var.d;
                                        mrcVar2.setMirror(false);
                                        mrcVar3.setRotateTextureWithScreen(true);
                                        mrcVar3.setUseCameraRotation(false);
                                    } else {
                                        mrc mrcVar4 = hd5Var.d;
                                        mrc mrcVar5 = hd5Var.d;
                                        mrcVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        mrcVar5.setRotateTextureWithScreen(true);
                                        mrcVar5.setUseCameraRotation(true);
                                    }
                                    z7 = hd5Var.a;
                                    mrcVar = hd5Var.d;
                                    if (!z7) {
                                        ((WindowManager) hd5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        mrcVar.setMaxTextureSize(0);
                                    } else {
                                        mrcVar.setMaxTextureSize(720);
                                    }
                                    zd2 zd2Var9 = this.x;
                                    E = yd2.E(zd2Var9.a, zd2Var9.b, yd2Var);
                                    kd5Var = this.b0;
                                    if (E || !(yd2Var.x || this.x == yd2Var.z)) {
                                        ImageReceiver imageReceiver = kd5Var.a;
                                        bc0 bc0Var = kd5Var.c;
                                        imageReceiver.d = i2;
                                        B1 = a87.B1(this.x.a.peer);
                                        if (bh3.D(B1)) {
                                            TLRPC.Chat M0 = fg7.s1(k5.a(bgc.t0).a).M0(Long.valueOf(-B1));
                                            bc0Var.p(M0);
                                            a = jq5.a(0, M0);
                                            a2 = jq5.a(1, M0);
                                            chat = M0;
                                        } else {
                                            TLRPC.User X1 = fg7.s1(k5.a(i2).a).X1(Long.valueOf(B1));
                                            bc0Var.q(X1);
                                            a = jq5.l(i2, 0, X1);
                                            a2 = jq5.l(i2, 1, X1);
                                            chat = X1;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        jq5 jq5Var = a;
                                        kd5Var.a.d0(jq5Var, null, (a2 != null || (y = iq5.z().y(a2.f)) == null) ? bc0Var : y, null, chat2, 0);
                                        kd5Var.b.d0(jq5Var, "50_50_b", new ColorDrawable(ctb.w0(null, ctb.kh, false)), null, chat2, 0);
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
                                            kd5Var.setVisibility(z16 ? 8 : 0);
                                            kd5Var.setAlpha(this.a0);
                                            hd5Var.invalidate();
                                        } else {
                                            if (!z16 && kd5Var.getVisibility() != 0) {
                                                kd5Var.setVisibility(0);
                                                kd5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.W ? 0.0f : 1.0f);
                                            this.c0 = ofFloat;
                                            ofFloat.addUpdateListener(new fd5(this, b2));
                                            this.c0.addListener(new jd5(this, b));
                                            this.c0.start();
                                        }
                                        if (this.W) {
                                            kd5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(mrcVar, this.x.b);
                                    }
                                    se5 se5Var2 = this.n0;
                                    se5Var2.h = this.x.a;
                                    se5Var2.c(z3);
                                    if (kd5Var.getVisibility() == 0) {
                                        kd5Var.a(true);
                                    }
                                    zd2 zd2Var10 = this.x;
                                    boolean z17 = zd2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = zd2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.s0 != z9) {
                                        this.s0 = z9;
                                        mrcVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        hd5Var.invalidate();
                                    }
                                    if (jc5.s5 && this.W) {
                                        if (!mrcVar.c.P) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(mrcVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            zd2 zd2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(zd2Var11.a, zd2Var11.b, mrcVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            zd2 zd2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(zd2Var12.a, zd2Var12.b, mrcVar, null);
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
                                        if (jc5.s5 && mrcVar.c.P) {
                                            f();
                                            dsb dsbVar = mrcVar.c;
                                            dsbVar.a = false;
                                            dsbVar.P = false;
                                            mrcVar.setAlpha(0.0f);
                                            hd5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = gl.M(80.0f);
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
                                    gl.d3(new kc5(this, (byte) 2));
                                    ne5Var.requestLayout();
                                    invalidate();
                                }
                                zd2Var3 = this.x;
                                if (zd2Var3.a.self) {
                                }
                                mrc mrcVar22 = hd5Var.d;
                                mrc mrcVar32 = hd5Var.d;
                                mrcVar22.setMirror(false);
                                mrcVar32.setRotateTextureWithScreen(true);
                                mrcVar32.setUseCameraRotation(false);
                                z7 = hd5Var.a;
                                mrcVar = hd5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                zd2 zd2Var92 = this.x;
                                E = yd2.E(zd2Var92.a, zd2Var92.b, yd2Var);
                                kd5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = kd5Var.a;
                                bc0 bc0Var2 = kd5Var.c;
                                imageReceiver2.d = i2;
                                B1 = a87.B1(this.x.a.peer);
                                if (bh3.D(B1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                jq5 jq5Var2 = a;
                                kd5Var.a.d0(jq5Var2, null, (a2 != null || (y = iq5.z().y(a2.f)) == null) ? bc0Var2 : y, null, chat22, 0);
                                kd5Var.b.d0(jq5Var2, "50_50_b", new ColorDrawable(ctb.w0(null, ctb.kh, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(mrcVar, this.x.b);
                                }
                                se5 se5Var22 = this.n0;
                                se5Var22.h = this.x.a;
                                se5Var22.c(z3);
                                if (kd5Var.getVisibility() == 0) {
                                }
                                zd2 zd2Var102 = this.x;
                                boolean z172 = zd2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = zd2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z9) {
                                }
                                if (jc5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (jc5.s5) {
                                    f();
                                    dsb dsbVar2 = mrcVar.c;
                                    dsbVar2.a = false;
                                    dsbVar2.P = false;
                                    mrcVar.setAlpha(0.0f);
                                    hd5Var.e.setAlpha(0.0f);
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
                        zd2Var3 = this.x;
                        if (zd2Var3.a.self) {
                        }
                        mrc mrcVar222 = hd5Var.d;
                        mrc mrcVar322 = hd5Var.d;
                        mrcVar222.setMirror(false);
                        mrcVar322.setRotateTextureWithScreen(true);
                        mrcVar322.setUseCameraRotation(false);
                        z7 = hd5Var.a;
                        mrcVar = hd5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        zd2 zd2Var922 = this.x;
                        E = yd2.E(zd2Var922.a, zd2Var922.b, yd2Var);
                        kd5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = kd5Var.a;
                        bc0 bc0Var22 = kd5Var.c;
                        imageReceiver22.d = i2;
                        B1 = a87.B1(this.x.a.peer);
                        if (bh3.D(B1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        jq5 jq5Var22 = a;
                        kd5Var.a.d0(jq5Var22, null, (a2 != null || (y = iq5.z().y(a2.f)) == null) ? bc0Var22 : y, null, chat222, 0);
                        kd5Var.b.d0(jq5Var22, "50_50_b", new ColorDrawable(ctb.w0(null, ctb.kh, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        se5 se5Var222 = this.n0;
                        se5Var222.h = this.x.a;
                        se5Var222.c(z3);
                        if (kd5Var.getVisibility() == 0) {
                        }
                        zd2 zd2Var1022 = this.x;
                        boolean z1722 = zd2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = zd2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z9) {
                        }
                        if (jc5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (jc5.s5) {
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
                    zd2Var3 = this.x;
                    if (zd2Var3.a.self) {
                    }
                    mrc mrcVar2222 = hd5Var.d;
                    mrc mrcVar3222 = hd5Var.d;
                    mrcVar2222.setMirror(false);
                    mrcVar3222.setRotateTextureWithScreen(true);
                    mrcVar3222.setUseCameraRotation(false);
                    z7 = hd5Var.a;
                    mrcVar = hd5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    zd2 zd2Var9222 = this.x;
                    E = yd2.E(zd2Var9222.a, zd2Var9222.b, yd2Var);
                    kd5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = kd5Var.a;
                    bc0 bc0Var222 = kd5Var.c;
                    imageReceiver222.d = i2;
                    B1 = a87.B1(this.x.a.peer);
                    if (bh3.D(B1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    jq5 jq5Var222 = a;
                    kd5Var.a.d0(jq5Var222, null, (a2 != null || (y = iq5.z().y(a2.f)) == null) ? bc0Var222 : y, null, chat2222, 0);
                    kd5Var.b.d0(jq5Var222, "50_50_b", new ColorDrawable(ctb.w0(null, ctb.kh, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    se5 se5Var2222 = this.n0;
                    se5Var2222.h = this.x.a;
                    se5Var2222.c(z3);
                    if (kd5Var.getVisibility() == 0) {
                    }
                    zd2 zd2Var10222 = this.x;
                    boolean z17222 = zd2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = zd2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z9) {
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
                long B13 = a87.B1(this.x.a.peer);
                if (bh3.D(B13)) {
                    str2 = ogc.r(fg7.s1(k5.a(i2).a).X1(Long.valueOf(B13)));
                } else {
                    TLRPC.Chat M02 = fg7.s1(k5.a(i2).a).M0(Long.valueOf(-B13));
                    str2 = M02 != null ? M02.title : str;
                }
                draVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        zd2Var = this.x;
        zd2Var2 = yd2Var.z;
        dra draVar2 = this.M;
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
        se5 se5Var = this.n0;
        if (se5Var == null) {
            return;
        }
        if (se5Var.k) {
            w02 = ctb.w0(null, ctb.jh, false);
        } else {
            if (!se5Var.e) {
                w0 = ctb.w0(null, ctb.hh, false);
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
                ofFloat.addUpdateListener(new oc5(this, i2, i, i3, w0, (byte) 1));
                this.E0.addListener(new xw0(this, i, w0, (byte) 2));
                this.E0.start();
                return;
            }
            w02 = ctb.w0(null, ctb.hh, false);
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
        rc5 rc5Var;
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
        u69 u69Var = this.U;
        dra draVar = this.M;
        if (z3) {
            draVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            u69Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            draVar.animate().cancel();
            draVar.setScaleX(1.0f);
            draVar.setScaleY(1.0f);
            u69Var.animate().cancel();
            u69Var.setScaleX(1.0f);
            u69Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (jc5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - gl.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - gl.M(4.0f), TLObject.FLAG_30));
            } else if (jc5.q5) {
                super.onMeasure(yo8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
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
                rc5Var = this.e;
                if (rc5Var == null) {
                    f = rc5Var.getItemHeight() - gl.M(4.0f);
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
            rc5Var = this.e;
            if (rc5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(120.0f), 0, yn2.o(-16777216, nr7.E1), Shader.TileMode.CLAMP));
        }
        draVar.setPivotX(0.0f);
        draVar.setPivotY(draVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        kd5 kd5Var = this.b0;
        kd5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        kd5Var.r = f;
        kd5Var.s = (f - kd5Var.n) / 200.0f;
    }

    public void setPrimaryView(rc5 rc5Var) {
        if (this.c != rc5Var) {
            this.c = rc5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(pc5 pc5Var) {
        if (this.d != pc5Var) {
            this.d = pc5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(rc5 rc5Var) {
        if (this.e != rc5Var) {
            this.e = rc5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
