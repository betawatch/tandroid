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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hb5 extends FrameLayout implements oc5 {
    public hb7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final dd2 G;
    public int G0;
    public final ha5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final qoa M;
    public int N;
    public final fx0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final m49 U;
    public final ImageView V;
    public boolean W;
    public final db5 a;
    public float a0;
    public boolean b;
    public final gb5 b0;
    public oa5 c;
    public ValueAnimator c0;
    public ma5 d;
    public boolean d0;
    public oa5 e;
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
    public pc5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final l43 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ed2 x;
    public ImageView x0;
    public final kc5 y;
    public boolean y0;
    public final Rect z0;

    public hb5(kc5 kc5Var, dd2 dd2Var, ha5 ha5Var) {
        super(kc5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = dd2Var;
        int i = ha5Var.a;
        this.L = i;
        l43 l43Var = new l43(kc5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = l43Var;
        l43Var.a(true, false);
        float f = -gl.M(4.0f);
        float M = gl.M(6.0f);
        float M2 = gl.M(6.0f);
        l43Var.i = f;
        l43Var.j = M;
        l43Var.k = M2;
        l43Var.invalidateSelf();
        float O = gl.O(3.4f);
        l43Var.c.setStrokeWidth(O);
        l43Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = kc5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(gl.o());
        textPaint2.setTextSize(gl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = sc6.M0(2131742868, null);
        String M02 = sc6.M0(2131742865, null);
        int M3 = gl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(sc6.a0("VoipVideoNotAvailable", null, 2131742870, sc6.G(ce7.s1(i).l4.U0.f(), "Participants", new Object[0])), textPaint, gl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = sc6.M0(2131742866, null);
        db5 db5Var = new db5(this, kc5Var.getContext(), dd2Var, kc5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, ha5Var, M0, textPaint.measureText(M0));
        this.a = db5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        zoc zocVar = db5Var.d;
        zocVar.setScalingType(scalingType);
        this.y = kc5Var;
        this.H = ha5Var;
        zocVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new eb5(this));
        TextureView textureView = db5Var.e;
        if (textureView != null) {
            zocVar.setBackgroundRenderer(textureView);
            if (!zocVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        zocVar.setAlpha(0.0f);
        addView(db5Var);
        gb5 gb5Var = new gb5(this, getContext());
        this.b0 = gb5Var;
        addView(gb5Var);
        qoa qoaVar = new qoa(kc5Var.getContext());
        this.M = qoaVar;
        qoaVar.setTextSize(13);
        qoaVar.setTextColor(en2.o(-1, ep7.F3));
        qoaVar.setTypeface(gl.o());
        qoaVar.setFullTextMaxLines(1);
        qoaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(kc5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(qoaVar, que.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, que.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setColor(pqb.w0(null, pqb.hh, false));
        frameLayout.setClipChildren(false);
        m49 m49Var = new m49(kc5Var.getContext());
        this.U = m49Var;
        addView(m49Var, que.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(kc5Var.getContext());
        this.V = imageView;
        addView(imageView, que.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        imageView.setImageDrawable(kc5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = gl.M(19.0f);
        int o = en2.o(-1, 100);
        hf0 i0 = pqb.i0(M4, M4, M4, M4, 0, o, o);
        fx0 fx0Var = new fx0((byte) 3, kc5Var.getContext(), this);
        this.O = fx0Var;
        fx0Var.setText(sc6.M0(2131742864, null));
        fx0Var.setTextSize(1, 15.0f);
        fx0Var.setTypeface(gl.o());
        fx0Var.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
        fx0Var.setTextColor(-1);
        fx0Var.setBackground(i0);
        fx0Var.setGravity(17);
        fx0Var.setOnClickListener(new vh3(this, (byte) 28));
        addView(fx0Var, que.e(-2, 38, 51));
    }

    public static hb5 c(ArrayList arrayList, d85 d85Var, oa5 oa5Var, ma5 ma5Var, oa5 oa5Var2, ed2 ed2Var, dd2 dd2Var, ha5 ha5Var) {
        hb5 hb5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                hb5Var = null;
                break;
            }
            if (ed2Var.equals(((hb5) arrayList.get(i)).x)) {
                hb5Var = (hb5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (hb5Var == null) {
            hb5Var = new hb5(d85Var, dd2Var, ha5Var);
        }
        if (oa5Var != null) {
            hb5Var.setPrimaryView(oa5Var);
        }
        if (ma5Var != null) {
            hb5Var.setSecondaryView(ma5Var);
        }
        if (oa5Var2 != null) {
            hb5Var.setTabletGridView(oa5Var2);
        }
        return hb5Var;
    }

    @Override // oc5
    public final void a() {
        invalidate();
        k(true);
        gb5 gb5Var = this.b0;
        if (gb5Var.getVisibility() == 0) {
            gb5Var.a(true);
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
                ed2 ed2Var = this.x;
                sharedInstance.removeRemoteSink(ed2Var.a, ed2Var.b);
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
            ed2 ed2Var = this.x;
            boolean z = ed2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ed2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = y57.B1(this.x.a.peer);
                ed2 ed2Var2 = this.x;
                boolean z2 = ed2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ed2Var2.b) {
                    imageReceiver.g0(new pi7(-14602694, -13935795, -14395293, -14203560, true, false));
                    return;
                }
                int i = this.L;
                if (B1 > 0) {
                    TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(B1));
                    io5 l = io5.l(i, 1, X1);
                    int c = X1 != null ? rb0.c(X1.id) : en2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, c, -16777216), en2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-B1));
                io5 a = io5.a(1, M0);
                int c2 = M0 != null ? rb0.c(M0.id) : en2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, c2, -16777216), en2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        kc5 kc5Var = this.y;
        db5 db5Var = this.a;
        if (z) {
            float y = (db5Var.getY() + db5Var.getMeasuredHeight()) - db5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            m49 m49Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - kc5Var.n);
                m49Var.setAlpha(1.0f - kc5Var.n);
            } else if (this.b || this.r) {
                if (!ha5.u5 && !ha5.v5) {
                    measuredHeight = uv6.B(1.0f, kc5Var.a0, gl.M(90.0f) * kc5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                m49Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - kc5Var.c);
                m49Var.setAlpha(1.0f - kc5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                m49Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            qoa qoaVar = this.M;
            if (z3 || this.r) {
                qoaVar.setFullAlpha(kc5Var.c);
            } else {
                qoaVar.setFullAlpha(0.0f);
            }
            m49Var.setTranslationX(frameLayout.getX());
            m49Var.setTranslationY(measuredHeight - gl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((db5Var.getMeasuredWidth() - (db5Var.P * 2.0f)) - gl.M(32.0f));
                imageView.setTranslationY(measuredHeight - gl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - kc5Var.c, 1.0f - kc5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : gl.M(6.0f) * kc5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            pc5 pc5Var = this.n0;
            if (pc5Var != null) {
                boolean z4 = pc5Var.e;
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
            float f5 = (1.0f - kc5Var.n) * (1.0f - kc5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / gl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(db5Var.getX() + db5Var.P, db5Var.getY() + db5Var.O, (db5Var.getX() + db5Var.getMeasuredWidth()) - db5Var.P, (db5Var.getY() + db5Var.getMeasuredHeight()) - db5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = db5Var.b;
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
        pc5 pc5Var = this.n0;
        if (pc5Var != null) {
            this.H.l4.add(pc5Var);
            this.n0.b();
            pc5 pc5Var2 = this.n0;
            pc5Var2.c = null;
            pc5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        b15 b15Var = new b15((Object) this, (byte) 7);
        qpb qpbVar = this.a.d.c;
        synchronized (qpbVar.c) {
            byte b = 1;
            try {
                d1 d1Var = qpbVar.d;
                if (d1Var != null) {
                    d1Var.post(new fmc(qpbVar, b15Var, b));
                }
            } catch (Exception e) {
                yc4.g(e, true);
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
        long B1 = y57.B1(this.x.a.peer);
        boolean D = fg3.D(B1);
        int i = pdc.t0;
        return D ? cec.r(ce7.s1(k5.a(i).a).X1(Long.valueOf(B1))) : ce7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public oa5 getPrimaryView() {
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
        oa5 oa5Var = this.c;
        if (oa5Var != null) {
            oa5Var.invalidate();
            ha5 ha5Var = this.H;
            if (ha5Var.M4 == this.c) {
                ha5Var.b.invalidate();
            }
        }
        ma5 ma5Var = this.d;
        if (ma5Var != null) {
            ma5Var.invalidate();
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
        pc5 pc5Var;
        boolean z2;
        boolean z3;
        ed2 ed2Var;
        ed2 ed2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ed2 ed2Var3;
        boolean z7;
        zoc zocVar;
        boolean E;
        gb5 gb5Var;
        long B1;
        io5 a;
        io5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        ed2 ed2Var4;
        oa5 oa5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((oa5Var = this.c) != null || this.d != null || this.e != null)) {
            if (oa5Var != null) {
                this.x = oa5Var.getParticipant();
            } else {
                oa5 oa5Var2 = this.e;
                if (oa5Var2 != null) {
                    this.x = oa5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        m49 m49Var = this.U;
        dd2 dd2Var = this.G;
        kc5 kc5Var = this.y;
        db5 db5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (ha5.w5 || (ed2Var4 = this.x) == null || (this.d == null && (!dd2.E(ed2Var4.a, ed2Var4.b, dd2Var) || (!dd2Var.x && this.x != dd2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = kha.o() <= 0;
                    if (db5Var.c0 == null && z11) {
                        if (z12) {
                            kc5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new qw((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (kc5Var.s) {
                            hb7 hb7Var = this.A0;
                            if (hb7Var != null) {
                                gl.r(hb7Var);
                                this.A0 = null;
                            }
                            hb7 hb7Var2 = new hb7((Object) this, z12, (Object) this, (byte) 23);
                            this.A0 = hb7Var2;
                            gl.d3(hb7Var2);
                        } else {
                            if (z12) {
                                kc5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            kc5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        ed2 ed2Var5 = this.x;
                        sharedInstance.removeRemoteSink(ed2Var5.a, ed2Var5.b);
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
            oa5 oa5Var3 = this.c;
            if (oa5Var3 != null || this.d != null || this.e != null || this.b) {
                if (oa5Var3 != null) {
                    this.x = oa5Var3.getParticipant();
                } else {
                    ma5 ma5Var = this.d;
                    if (ma5Var != null) {
                        this.x = ma5Var.getVideoParticipant();
                    } else {
                        oa5 oa5Var4 = this.e;
                        if (oa5Var4 != null) {
                            this.x = oa5Var4.getParticipant();
                        }
                    }
                }
                ed2 ed2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = ed2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((dd2Var.x || ed2Var6 == dd2Var.z) && dd2.E(groupCallParticipant, ed2Var6.b, dd2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    ed2 ed2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(ed2Var7.a, ed2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        ed2 ed2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(ed2Var8.a, ed2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                ha5 ha5Var = this.H;
                if (ha5Var.l4.size() > 0) {
                    pc5Var = (pc5) me4.l(1, ha5Var.l4);
                    this.n0 = pc5Var;
                } else {
                    pc5Var = new pc5();
                    this.n0 = pc5Var;
                }
                pc5Var.g = this;
                pc5Var.c = m49Var;
                pc5Var.c(false);
                k(false);
                hb7 hb7Var3 = this.A0;
                if (hb7Var3 != null) {
                    gl.r(hb7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    kc5Var.addView(this, que.e(46, 46, 51));
                    kc5Var.I.add(this);
                    long B12 = y57.B1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = kc5Var.x;
                    longSparseIntArray.put(B12, longSparseIntArray.get(B12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (db5Var.c0 != null || this.d == null || this.c != null || db5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new fb5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                ed2Var = this.x;
                ed2Var2 = dd2Var.z;
                qoa qoaVar = this.M;
                if (ed2Var != ed2Var2) {
                    if (qoaVar.getVisibility() != 4) {
                        qoaVar.setVisibility(4);
                        m49Var.setVisibility(4);
                    }
                } else if (qoaVar.getVisibility() != 0) {
                    qoaVar.setVisibility(0);
                    m49Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = ha5.v5 && (!kc5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        ma5 ma5Var2 = this.d;
                        if (ma5Var2 == null || this.c != null || kc5Var.b) {
                            if (!this.h) {
                                if (ma5Var2 == null || this.c != null) {
                                    oa5 oa5Var5 = this.e;
                                    if (oa5Var5 == null || !z14) {
                                        oa5 oa5Var6 = this.c;
                                        if ((oa5Var6 == null || ma5Var2 != null) && this.n) {
                                            if (oa5Var6 != null) {
                                                i = gl.M(80.0f);
                                            }
                                        } else if (oa5Var6 != null) {
                                            f = oa5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = gl.M(46.0f);
                                        }
                                    } else {
                                        float f2 = oa5Var5.a;
                                        z6 = oa5Var5.b.e.size();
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
                                            db5Var.requestLayout();
                                        } else {
                                            db5Var.a();
                                            this.s = true;
                                        }
                                        gl.d3(new lm4(this, (byte) 29));
                                        kc5Var.requestLayout();
                                        invalidate();
                                    }
                                    ed2Var3 = this.x;
                                    if (ed2Var3.a.self || ed2Var3.b || VoIPService.getSharedInstance() == null) {
                                        zoc zocVar2 = db5Var.d;
                                        zoc zocVar3 = db5Var.d;
                                        zocVar2.setMirror(false);
                                        zocVar3.setRotateTextureWithScreen(true);
                                        zocVar3.setUseCameraRotation(false);
                                    } else {
                                        zoc zocVar4 = db5Var.d;
                                        zoc zocVar5 = db5Var.d;
                                        zocVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        zocVar5.setRotateTextureWithScreen(true);
                                        zocVar5.setUseCameraRotation(true);
                                    }
                                    z7 = db5Var.a;
                                    zocVar = db5Var.d;
                                    if (!z7) {
                                        ((WindowManager) db5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        zocVar.setMaxTextureSize(0);
                                    } else {
                                        zocVar.setMaxTextureSize(720);
                                    }
                                    ed2 ed2Var9 = this.x;
                                    E = dd2.E(ed2Var9.a, ed2Var9.b, dd2Var);
                                    gb5Var = this.b0;
                                    if (E || !(dd2Var.x || this.x == dd2Var.z)) {
                                        ImageReceiver imageReceiver = gb5Var.a;
                                        rb0 rb0Var = gb5Var.c;
                                        imageReceiver.d = i2;
                                        B1 = y57.B1(this.x.a.peer);
                                        if (fg3.D(B1)) {
                                            TLRPC.Chat M0 = ce7.s1(k5.a(pdc.t0).a).M0(Long.valueOf(-B1));
                                            rb0Var.p(M0);
                                            a = io5.a(0, M0);
                                            a2 = io5.a(1, M0);
                                            chat = M0;
                                        } else {
                                            TLRPC.User X1 = ce7.s1(k5.a(i2).a).X1(Long.valueOf(B1));
                                            rb0Var.q(X1);
                                            a = io5.l(i2, 0, X1);
                                            a2 = io5.l(i2, 1, X1);
                                            chat = X1;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        io5 io5Var = a;
                                        gb5Var.a.d0(io5Var, null, (a2 != null || (y = ho5.z().y(a2.f)) == null) ? rb0Var : y, null, chat2, 0);
                                        gb5Var.b.d0(io5Var, "50_50_b", new ColorDrawable(pqb.w0(null, pqb.kh, false)), null, chat2, 0);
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
                                            gb5Var.setVisibility(z16 ? 8 : 0);
                                            gb5Var.setAlpha(this.a0);
                                            db5Var.invalidate();
                                        } else {
                                            if (!z16 && gb5Var.getVisibility() != 0) {
                                                gb5Var.setVisibility(0);
                                                gb5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.W ? 0.0f : 1.0f);
                                            this.c0 = ofFloat;
                                            ofFloat.addUpdateListener(new cb5(this, b2));
                                            this.c0.addListener(new fb5(this, b));
                                            this.c0.start();
                                        }
                                        if (this.W) {
                                            gb5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(zocVar, this.x.b);
                                    }
                                    pc5 pc5Var2 = this.n0;
                                    pc5Var2.h = this.x.a;
                                    pc5Var2.c(z3);
                                    if (gb5Var.getVisibility() == 0) {
                                        gb5Var.a(true);
                                    }
                                    ed2 ed2Var10 = this.x;
                                    boolean z17 = ed2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = ed2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.s0 != z9) {
                                        this.s0 = z9;
                                        zocVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        db5Var.invalidate();
                                    }
                                    if (ha5.w5 && this.W) {
                                        if (!zocVar.c.P) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(zocVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            ed2 ed2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(ed2Var11.a, ed2Var11.b, zocVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            ed2 ed2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(ed2Var12.a, ed2Var12.b, zocVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                ed2 ed2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(ed2Var13.a, ed2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                ed2 ed2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(ed2Var14.a, ed2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (ha5.w5 && zocVar.c.P) {
                                            f();
                                            qpb qpbVar = zocVar.c;
                                            qpbVar.a = false;
                                            qpbVar.P = false;
                                            zocVar.setAlpha(0.0f);
                                            db5Var.e.setAlpha(0.0f);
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
                                    gl.d3(new lm4(this, (byte) 29));
                                    kc5Var.requestLayout();
                                    invalidate();
                                }
                                ed2Var3 = this.x;
                                if (ed2Var3.a.self) {
                                }
                                zoc zocVar22 = db5Var.d;
                                zoc zocVar32 = db5Var.d;
                                zocVar22.setMirror(false);
                                zocVar32.setRotateTextureWithScreen(true);
                                zocVar32.setUseCameraRotation(false);
                                z7 = db5Var.a;
                                zocVar = db5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                ed2 ed2Var92 = this.x;
                                E = dd2.E(ed2Var92.a, ed2Var92.b, dd2Var);
                                gb5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = gb5Var.a;
                                rb0 rb0Var2 = gb5Var.c;
                                imageReceiver2.d = i2;
                                B1 = y57.B1(this.x.a.peer);
                                if (fg3.D(B1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                io5 io5Var2 = a;
                                gb5Var.a.d0(io5Var2, null, (a2 != null || (y = ho5.z().y(a2.f)) == null) ? rb0Var2 : y, null, chat22, 0);
                                gb5Var.b.d0(io5Var2, "50_50_b", new ColorDrawable(pqb.w0(null, pqb.kh, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(zocVar, this.x.b);
                                }
                                pc5 pc5Var22 = this.n0;
                                pc5Var22.h = this.x.a;
                                pc5Var22.c(z3);
                                if (gb5Var.getVisibility() == 0) {
                                }
                                ed2 ed2Var102 = this.x;
                                boolean z172 = ed2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = ed2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z9) {
                                }
                                if (ha5.w5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (ha5.w5) {
                                    f();
                                    qpb qpbVar2 = zocVar.c;
                                    qpbVar2.a = false;
                                    qpbVar2.P = false;
                                    zocVar.setAlpha(0.0f);
                                    db5Var.e.setAlpha(0.0f);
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
                        ed2Var3 = this.x;
                        if (ed2Var3.a.self) {
                        }
                        zoc zocVar222 = db5Var.d;
                        zoc zocVar322 = db5Var.d;
                        zocVar222.setMirror(false);
                        zocVar322.setRotateTextureWithScreen(true);
                        zocVar322.setUseCameraRotation(false);
                        z7 = db5Var.a;
                        zocVar = db5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        ed2 ed2Var922 = this.x;
                        E = dd2.E(ed2Var922.a, ed2Var922.b, dd2Var);
                        gb5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = gb5Var.a;
                        rb0 rb0Var22 = gb5Var.c;
                        imageReceiver22.d = i2;
                        B1 = y57.B1(this.x.a.peer);
                        if (fg3.D(B1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        io5 io5Var22 = a;
                        gb5Var.a.d0(io5Var22, null, (a2 != null || (y = ho5.z().y(a2.f)) == null) ? rb0Var22 : y, null, chat222, 0);
                        gb5Var.b.d0(io5Var22, "50_50_b", new ColorDrawable(pqb.w0(null, pqb.kh, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        pc5 pc5Var222 = this.n0;
                        pc5Var222.h = this.x.a;
                        pc5Var222.c(z3);
                        if (gb5Var.getVisibility() == 0) {
                        }
                        ed2 ed2Var1022 = this.x;
                        boolean z1722 = ed2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = ed2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z9) {
                        }
                        if (ha5.w5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (ha5.w5) {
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
                    ed2Var3 = this.x;
                    if (ed2Var3.a.self) {
                    }
                    zoc zocVar2222 = db5Var.d;
                    zoc zocVar3222 = db5Var.d;
                    zocVar2222.setMirror(false);
                    zocVar3222.setRotateTextureWithScreen(true);
                    zocVar3222.setUseCameraRotation(false);
                    z7 = db5Var.a;
                    zocVar = db5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    ed2 ed2Var9222 = this.x;
                    E = dd2.E(ed2Var9222.a, ed2Var9222.b, dd2Var);
                    gb5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = gb5Var.a;
                    rb0 rb0Var222 = gb5Var.c;
                    imageReceiver222.d = i2;
                    B1 = y57.B1(this.x.a.peer);
                    if (fg3.D(B1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    io5 io5Var222 = a;
                    gb5Var.a.d0(io5Var222, null, (a2 != null || (y = ho5.z().y(a2.f)) == null) ? rb0Var222 : y, null, chat2222, 0);
                    gb5Var.b.d0(io5Var222, "50_50_b", new ColorDrawable(pqb.w0(null, pqb.kh, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    pc5 pc5Var2222 = this.n0;
                    pc5Var2222.h = this.x.a;
                    pc5Var2222.c(z3);
                    if (gb5Var.getVisibility() == 0) {
                    }
                    ed2 ed2Var10222 = this.x;
                    boolean z17222 = ed2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = ed2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z9) {
                    }
                    if (ha5.w5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (ha5.w5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long B13 = y57.B1(this.x.a.peer);
                if (fg3.D(B13)) {
                    str2 = cec.r(ce7.s1(k5.a(i2).a).X1(Long.valueOf(B13)));
                } else {
                    TLRPC.Chat M02 = ce7.s1(k5.a(i2).a).M0(Long.valueOf(-B13));
                    str2 = M02 != null ? M02.title : str;
                }
                qoaVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        ed2Var = this.x;
        ed2Var2 = dd2Var.z;
        qoa qoaVar2 = this.M;
        if (ed2Var != ed2Var2) {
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
        pc5 pc5Var = this.n0;
        if (pc5Var == null) {
            return;
        }
        if (pc5Var.k) {
            w02 = pqb.w0(null, pqb.jh, false);
        } else {
            if (!pc5Var.e) {
                w0 = pqb.w0(null, pqb.hh, false);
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
                ofFloat.addUpdateListener(new la5(this, i2, i, i3, w0, (byte) 1));
                this.E0.addListener(new mw0(this, i, w0, (byte) 2));
                this.E0.start();
                return;
            }
            w02 = pqb.w0(null, pqb.hh, false);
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
        oa5 oa5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = ha5.u5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = gl.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        m49 m49Var = this.U;
        qoa qoaVar = this.M;
        if (z3) {
            qoaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            m49Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            qoaVar.animate().cancel();
            qoaVar.setScaleX(1.0f);
            qoaVar.setScaleY(1.0f);
            m49Var.animate().cancel();
            m49Var.setScaleX(1.0f);
            m49Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (ha5.v5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - gl.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - gl.M(4.0f), TLObject.FLAG_30));
            } else if (ha5.u5) {
                super.onMeasure(km8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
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
            if ((!ha5.v5 || this.e == null) && !ha5.u5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - gl.M(344.0f);
            } else if (ha5.v5) {
                M = gl.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (gl.M(14.0f) << 1)) + (ha5.u5 ? -gl.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                oa5Var = this.e;
                if (oa5Var == null) {
                    f = oa5Var.getItemHeight() - gl.M(4.0f);
                    M2 = gl.M(4.0f);
                } else {
                    if (ha5.v5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (ha5.u5 ? 3 : 2);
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
            oa5Var = this.e;
            if (oa5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(120.0f), 0, en2.o(-16777216, ep7.E1), Shader.TileMode.CLAMP));
        }
        qoaVar.setPivotX(0.0f);
        qoaVar.setPivotY(qoaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        gb5 gb5Var = this.b0;
        gb5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        gb5Var.r = f;
        gb5Var.s = (f - gb5Var.n) / 200.0f;
    }

    public void setPrimaryView(oa5 oa5Var) {
        if (this.c != oa5Var) {
            this.c = oa5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(ma5 ma5Var) {
        if (this.d != ma5Var) {
            this.d = ma5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(oa5 oa5Var) {
        if (this.e != oa5Var) {
            this.e = oa5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
