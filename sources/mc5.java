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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mc5 extends FrameLayout implements sd5 {
    public jc7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final ed2 G;
    public int G0;
    public final lb5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final xpa M;
    public int N;
    public final fx0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final s59 U;
    public final ImageView V;
    public boolean W;
    public final ic5 a;
    public float a0;
    public boolean b;
    public final lc5 b0;
    public sb5 c;
    public ValueAnimator c0;
    public qb5 d;
    public boolean d0;
    public sb5 e;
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
    public td5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final n43 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public fd2 x;
    public ImageView x0;
    public final od5 y;
    public boolean y0;
    public final Rect z0;

    public mc5(od5 od5Var, ed2 ed2Var, lb5 lb5Var) {
        super(od5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = ed2Var;
        int i = lb5Var.a;
        this.L = i;
        n43 n43Var = new n43(od5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = n43Var;
        n43Var.a(true, false);
        float f = -hl.M(4.0f);
        float M = hl.M(6.0f);
        float M2 = hl.M(6.0f);
        n43Var.i = f;
        n43Var.j = M;
        n43Var.k = M2;
        n43Var.invalidateSelf();
        float O = hl.O(3.4f);
        n43Var.c.setStrokeWidth(O);
        n43Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = od5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(hl.o());
        textPaint.setTextSize(hl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(hl.o());
        textPaint2.setTextSize(hl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = xd6.M0(2131742868, null);
        String M02 = xd6.M0(2131742865, null);
        int M3 = hl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(xd6.a0("VoipVideoNotAvailable", null, 2131742870, xd6.G(ef7.s1(i).l4.V0.f(), "Participants", new Object[0])), textPaint, hl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = xd6.M0(2131742866, null);
        ic5 ic5Var = new ic5(this, od5Var.getContext(), ed2Var, od5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, lb5Var, M0, textPaint.measureText(M0));
        this.a = ic5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jqc jqcVar = ic5Var.d;
        jqcVar.setScalingType(scalingType);
        this.y = od5Var;
        this.H = lb5Var;
        jqcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new jc5(this));
        TextureView textureView = ic5Var.e;
        if (textureView != null) {
            jqcVar.setBackgroundRenderer(textureView);
            if (!jqcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        jqcVar.setAlpha(0.0f);
        addView(ic5Var);
        lc5 lc5Var = new lc5(this, getContext());
        this.b0 = lc5Var;
        addView(lc5Var);
        xpa xpaVar = new xpa(od5Var.getContext());
        this.M = xpaVar;
        xpaVar.setTextSize(13);
        xpaVar.setTextColor(fn2.o(-1, 229));
        xpaVar.setTypeface(hl.o());
        xpaVar.setFullTextMaxLines(1);
        xpaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(od5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(xpaVar, rwe.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, rwe.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(2.0f));
        paint.setColor(xrb.w0(null, xrb.hh, false));
        frameLayout.setClipChildren(false);
        s59 s59Var = new s59(od5Var.getContext());
        this.U = s59Var;
        addView(s59Var, rwe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(od5Var.getContext());
        this.V = imageView;
        addView(imageView, rwe.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        imageView.setImageDrawable(od5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = hl.M(19.0f);
        int o = fn2.o(-1, 100);
        hf0 i0 = xrb.i0(M4, M4, M4, M4, 0, o, o);
        fx0 fx0Var = new fx0((byte) 3, od5Var.getContext(), this);
        this.O = fx0Var;
        fx0Var.setText(xd6.M0(2131742864, null));
        fx0Var.setTextSize(1, 15.0f);
        fx0Var.setTypeface(hl.o());
        fx0Var.setPadding(hl.M(21.0f), 0, hl.M(21.0f), 0);
        fx0Var.setTextColor(-1);
        fx0Var.setBackground(i0);
        fx0Var.setGravity(17);
        fx0Var.setOnClickListener(new yh3(this, (byte) 28));
        addView(fx0Var, rwe.e(-2, 38, 51));
    }

    public static mc5 c(ArrayList arrayList, h95 h95Var, sb5 sb5Var, qb5 qb5Var, sb5 sb5Var2, fd2 fd2Var, ed2 ed2Var, lb5 lb5Var) {
        mc5 mc5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                mc5Var = null;
                break;
            }
            if (fd2Var.equals(((mc5) arrayList.get(i)).x)) {
                mc5Var = (mc5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (mc5Var == null) {
            mc5Var = new mc5(h95Var, ed2Var, lb5Var);
        }
        if (sb5Var != null) {
            mc5Var.setPrimaryView(sb5Var);
        }
        if (qb5Var != null) {
            mc5Var.setSecondaryView(qb5Var);
        }
        if (sb5Var2 != null) {
            mc5Var.setTabletGridView(sb5Var2);
        }
        return mc5Var;
    }

    @Override // sd5
    public final void a() {
        invalidate();
        k(true);
        lc5 lc5Var = this.b0;
        if (lc5Var.getVisibility() == 0) {
            lc5Var.a(true);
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
                fd2 fd2Var = this.x;
                sharedInstance.removeRemoteSink(fd2Var.a, fd2Var.b);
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
            fd2 fd2Var = this.x;
            boolean z = fd2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = fd2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long B1 = a77.B1(this.x.a.peer);
                fd2 fd2Var2 = this.x;
                boolean z2 = fd2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && fd2Var2.b) {
                    imageReceiver.g0(new sj7(-14602694, -13935795, -14395293, -14203560, true, false));
                    return;
                }
                int i = this.L;
                if (B1 > 0) {
                    TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(B1));
                    mp5 l = mp5.l(i, 1, X1);
                    int c = X1 != null ? rb0.c(X1.id) : fn2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fn2.f(0.2f, c, -16777216), fn2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-B1));
                mp5 a = mp5.a(1, M0);
                int c2 = M0 != null ? rb0.c(M0.id) : fn2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fn2.f(0.2f, c2, -16777216), fn2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        od5 od5Var = this.y;
        ic5 ic5Var = this.a;
        if (z) {
            float y = (ic5Var.getY() + ic5Var.getMeasuredHeight()) - ic5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            s59 s59Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - od5Var.n);
                s59Var.setAlpha(1.0f - od5Var.n);
            } else if (this.b || this.r) {
                if (!lb5.u5 && !lb5.v5) {
                    measuredHeight = uv6.B(1.0f, od5Var.a0, hl.M(90.0f) * od5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                s59Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - od5Var.c);
                s59Var.setAlpha(1.0f - od5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                s59Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            xpa xpaVar = this.M;
            if (z3 || this.r) {
                xpaVar.setFullAlpha(od5Var.c);
            } else {
                xpaVar.setFullAlpha(0.0f);
            }
            s59Var.setTranslationX(frameLayout.getX());
            s59Var.setTranslationY(measuredHeight - hl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((ic5Var.getMeasuredWidth() - (ic5Var.P * 2.0f)) - hl.M(32.0f));
                imageView.setTranslationY(measuredHeight - hl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - od5Var.c, 1.0f - od5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : hl.M(6.0f) * od5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            td5 td5Var = this.n0;
            if (td5Var != null) {
                boolean z4 = td5Var.e;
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
            float f5 = (1.0f - od5Var.n) * (1.0f - od5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / hl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = hl.P;
                rectF.set(ic5Var.getX() + ic5Var.P, ic5Var.getY() + ic5Var.O, (ic5Var.getX() + ic5Var.getMeasuredWidth()) - ic5Var.P, (ic5Var.getY() + ic5Var.getMeasuredHeight()) - ic5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = ic5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / hl.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.p0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        td5 td5Var = this.n0;
        if (td5Var != null) {
            this.H.l4.add(td5Var);
            this.n0.b();
            td5 td5Var2 = this.n0;
            td5Var2.c = null;
            td5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        n25 n25Var = new n25((Object) this, (byte) 6);
        yqb yqbVar = this.a.d.c;
        synchronized (yqbVar.c) {
            try {
                d1 d1Var = yqbVar.d;
                if (d1Var != null) {
                    d1Var.post(new nnc(yqbVar, n25Var, (byte) 2));
                }
            } catch (Exception e) {
                ed4.g(e, true);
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
        long B1 = a77.B1(this.x.a.peer);
        boolean D = ig3.D(B1);
        int i = wec.t0;
        return D ? jfc.r(ef7.s1(k5.a(i).a).X1(Long.valueOf(B1))) : ef7.s1(k5.a(i).a).M0(Long.valueOf(-B1)).title;
    }

    public sb5 getPrimaryView() {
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
        sb5 sb5Var = this.c;
        if (sb5Var != null) {
            sb5Var.invalidate();
            lb5 lb5Var = this.H;
            if (lb5Var.M4 == this.c) {
                lb5Var.b.invalidate();
            }
        }
        qb5 qb5Var = this.d;
        if (qb5Var != null) {
            qb5Var.invalidate();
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
    /* JADX WARN: Removed duplicated region for block: B:129:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x049a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /* JADX WARN: Type inference failed for: r4v19, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        td5 td5Var;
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
        jqc jqcVar;
        boolean E;
        lc5 lc5Var;
        long B1;
        mp5 a;
        mp5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        fd2 fd2Var4;
        sb5 sb5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((sb5Var = this.c) != null || this.d != null || this.e != null)) {
            if (sb5Var != null) {
                this.x = sb5Var.getParticipant();
            } else {
                sb5 sb5Var2 = this.e;
                if (sb5Var2 != null) {
                    this.x = sb5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        s59 s59Var = this.U;
        ed2 ed2Var = this.G;
        od5 od5Var = this.y;
        ic5 ic5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (lb5.w5 || (fd2Var4 = this.x) == null || (this.d == null && (!ed2.E(fd2Var4.a, fd2Var4.b, ed2Var) || (!ed2Var.x && this.x != ed2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = qia.o() <= 0;
                    if (ic5Var.c0 == null && z11) {
                        if (z12) {
                            od5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new qw((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (od5Var.s) {
                            jc7 jc7Var = this.A0;
                            if (jc7Var != null) {
                                hl.r(jc7Var);
                                this.A0 = null;
                            }
                            jc7 jc7Var2 = new jc7((Object) this, z12, (Object) this, (byte) 23);
                            this.A0 = jc7Var2;
                            hl.d3(jc7Var2);
                        } else {
                            if (z12) {
                                od5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            od5Var.e(this);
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
            sb5 sb5Var3 = this.c;
            if (sb5Var3 != null || this.d != null || this.e != null || this.b) {
                if (sb5Var3 != null) {
                    this.x = sb5Var3.getParticipant();
                } else {
                    qb5 qb5Var = this.d;
                    if (qb5Var != null) {
                        this.x = qb5Var.getVideoParticipant();
                    } else {
                        sb5 sb5Var4 = this.e;
                        if (sb5Var4 != null) {
                            this.x = sb5Var4.getParticipant();
                        }
                    }
                }
                fd2 fd2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = fd2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((ed2Var.x || fd2Var6 == ed2Var.z) && ed2.E(groupCallParticipant, fd2Var6.b, ed2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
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
                lb5 lb5Var = this.H;
                if (lb5Var.l4.size() > 0) {
                    td5Var = (td5) se4.m(1, lb5Var.l4);
                    this.n0 = td5Var;
                } else {
                    td5Var = new td5();
                    this.n0 = td5Var;
                }
                td5Var.g = this;
                td5Var.c = s59Var;
                td5Var.c(false);
                k(false);
                jc7 jc7Var3 = this.A0;
                if (jc7Var3 != null) {
                    hl.r(jc7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    od5Var.addView(this, rwe.e(46, 46, 51));
                    od5Var.I.add(this);
                    long B12 = a77.B1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = od5Var.x;
                    longSparseIntArray.put(B12, longSparseIntArray.get(B12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (ic5Var.c0 != null || this.d == null || this.c != null || ic5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new kc5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                fd2Var = this.x;
                fd2Var2 = ed2Var.z;
                xpa xpaVar = this.M;
                if (fd2Var != fd2Var2) {
                    if (xpaVar.getVisibility() != 4) {
                        xpaVar.setVisibility(4);
                        s59Var.setVisibility(4);
                    }
                } else if (xpaVar.getVisibility() != 0) {
                    xpaVar.setVisibility(0);
                    s59Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = lb5.v5 && (!od5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        qb5 qb5Var2 = this.d;
                        if (qb5Var2 == null || this.c != null || od5Var.b) {
                            if (!this.h) {
                                if (qb5Var2 == null || this.c != null) {
                                    sb5 sb5Var5 = this.e;
                                    if (sb5Var5 == null || !z14) {
                                        sb5 sb5Var6 = this.c;
                                        if ((sb5Var6 == null || qb5Var2 != null) && this.n) {
                                            if (sb5Var6 != null) {
                                                i = hl.M(80.0f);
                                            }
                                        } else if (sb5Var6 != null) {
                                            f = sb5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = hl.M(46.0f);
                                        }
                                    } else {
                                        float f2 = sb5Var5.a;
                                        z6 = sb5Var5.b.e.size();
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
                                            ic5Var.requestLayout();
                                        } else {
                                            ic5Var.a();
                                            this.s = true;
                                        }
                                        hl.d3(new ub5(this, b));
                                        od5Var.requestLayout();
                                        invalidate();
                                    }
                                    fd2Var3 = this.x;
                                    if (fd2Var3.a.self || fd2Var3.b || VoIPService.getSharedInstance() == null) {
                                        jqc jqcVar2 = ic5Var.d;
                                        jqc jqcVar3 = ic5Var.d;
                                        jqcVar2.setMirror(false);
                                        jqcVar3.setRotateTextureWithScreen(true);
                                        jqcVar3.setUseCameraRotation(false);
                                    } else {
                                        jqc jqcVar4 = ic5Var.d;
                                        jqc jqcVar5 = ic5Var.d;
                                        jqcVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        jqcVar5.setRotateTextureWithScreen(true);
                                        jqcVar5.setUseCameraRotation(true);
                                    }
                                    z7 = ic5Var.a;
                                    jqcVar = ic5Var.d;
                                    if (!z7) {
                                        ((WindowManager) ic5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        jqcVar.setMaxTextureSize(0);
                                    } else {
                                        jqcVar.setMaxTextureSize(720);
                                    }
                                    fd2 fd2Var9 = this.x;
                                    E = ed2.E(fd2Var9.a, fd2Var9.b, ed2Var);
                                    lc5Var = this.b0;
                                    if (E || !(ed2Var.x || this.x == ed2Var.z)) {
                                        ImageReceiver imageReceiver = lc5Var.a;
                                        rb0 rb0Var = lc5Var.c;
                                        imageReceiver.d = i2;
                                        B1 = a77.B1(this.x.a.peer);
                                        if (ig3.D(B1)) {
                                            TLRPC.Chat M0 = ef7.s1(k5.a(wec.t0).a).M0(Long.valueOf(-B1));
                                            rb0Var.p(M0);
                                            a = mp5.a(0, M0);
                                            a2 = mp5.a(1, M0);
                                            chat = M0;
                                        } else {
                                            TLRPC.User X1 = ef7.s1(k5.a(i2).a).X1(Long.valueOf(B1));
                                            rb0Var.q(X1);
                                            a = mp5.l(i2, 0, X1);
                                            a2 = mp5.l(i2, 1, X1);
                                            chat = X1;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        mp5 mp5Var = a;
                                        lc5Var.a.d0(mp5Var, null, (a2 != null || (y = lp5.z().y(a2.f)) == null) ? rb0Var : y, null, chat2, 0);
                                        lc5Var.b.d0(mp5Var, "50_50_b", new ColorDrawable(xrb.w0(null, xrb.kh, false)), null, chat2, 0);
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
                                            lc5Var.setVisibility(z16 ? 8 : 0);
                                            lc5Var.setAlpha(this.a0);
                                            ic5Var.invalidate();
                                        } else {
                                            if (!z16 && lc5Var.getVisibility() != 0) {
                                                lc5Var.setVisibility(0);
                                                lc5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.W ? 0.0f : 1.0f);
                                            this.c0 = ofFloat;
                                            ofFloat.addUpdateListener(new hc5(this, b2));
                                            this.c0.addListener(new kc5(this, b));
                                            this.c0.start();
                                        }
                                        if (this.W) {
                                            lc5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(jqcVar, this.x.b);
                                    }
                                    td5 td5Var2 = this.n0;
                                    td5Var2.h = this.x.a;
                                    td5Var2.c(z3);
                                    if (lc5Var.getVisibility() == 0) {
                                        lc5Var.a(true);
                                    }
                                    fd2 fd2Var10 = this.x;
                                    boolean z17 = fd2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = fd2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.s0 != z9) {
                                        this.s0 = z9;
                                        jqcVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        ic5Var.invalidate();
                                    }
                                    if (lb5.w5 && this.W) {
                                        if (!jqcVar.c.P) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(jqcVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            fd2 fd2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(fd2Var11.a, fd2Var11.b, jqcVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            fd2 fd2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(fd2Var12.a, fd2Var12.b, jqcVar, null);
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
                                        if (lb5.w5 && jqcVar.c.P) {
                                            f();
                                            yqb yqbVar = jqcVar.c;
                                            yqbVar.a = false;
                                            yqbVar.P = false;
                                            jqcVar.setAlpha(0.0f);
                                            ic5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = hl.M(80.0f);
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
                                    hl.d3(new ub5(this, b));
                                    od5Var.requestLayout();
                                    invalidate();
                                }
                                fd2Var3 = this.x;
                                if (fd2Var3.a.self) {
                                }
                                jqc jqcVar22 = ic5Var.d;
                                jqc jqcVar32 = ic5Var.d;
                                jqcVar22.setMirror(false);
                                jqcVar32.setRotateTextureWithScreen(true);
                                jqcVar32.setUseCameraRotation(false);
                                z7 = ic5Var.a;
                                jqcVar = ic5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                fd2 fd2Var92 = this.x;
                                E = ed2.E(fd2Var92.a, fd2Var92.b, ed2Var);
                                lc5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = lc5Var.a;
                                rb0 rb0Var2 = lc5Var.c;
                                imageReceiver2.d = i2;
                                B1 = a77.B1(this.x.a.peer);
                                if (ig3.D(B1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                mp5 mp5Var2 = a;
                                lc5Var.a.d0(mp5Var2, null, (a2 != null || (y = lp5.z().y(a2.f)) == null) ? rb0Var2 : y, null, chat22, 0);
                                lc5Var.b.d0(mp5Var2, "50_50_b", new ColorDrawable(xrb.w0(null, xrb.kh, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(jqcVar, this.x.b);
                                }
                                td5 td5Var22 = this.n0;
                                td5Var22.h = this.x.a;
                                td5Var22.c(z3);
                                if (lc5Var.getVisibility() == 0) {
                                }
                                fd2 fd2Var102 = this.x;
                                boolean z172 = fd2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = fd2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z9) {
                                }
                                if (lb5.w5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (lb5.w5) {
                                    f();
                                    yqb yqbVar2 = jqcVar.c;
                                    yqbVar2.a = false;
                                    yqbVar2.P = false;
                                    jqcVar.setAlpha(0.0f);
                                    ic5Var.e.setAlpha(0.0f);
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
                        jqc jqcVar222 = ic5Var.d;
                        jqc jqcVar322 = ic5Var.d;
                        jqcVar222.setMirror(false);
                        jqcVar322.setRotateTextureWithScreen(true);
                        jqcVar322.setUseCameraRotation(false);
                        z7 = ic5Var.a;
                        jqcVar = ic5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        fd2 fd2Var922 = this.x;
                        E = ed2.E(fd2Var922.a, fd2Var922.b, ed2Var);
                        lc5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = lc5Var.a;
                        rb0 rb0Var22 = lc5Var.c;
                        imageReceiver22.d = i2;
                        B1 = a77.B1(this.x.a.peer);
                        if (ig3.D(B1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        mp5 mp5Var22 = a;
                        lc5Var.a.d0(mp5Var22, null, (a2 != null || (y = lp5.z().y(a2.f)) == null) ? rb0Var22 : y, null, chat222, 0);
                        lc5Var.b.d0(mp5Var22, "50_50_b", new ColorDrawable(xrb.w0(null, xrb.kh, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        td5 td5Var222 = this.n0;
                        td5Var222.h = this.x.a;
                        td5Var222.c(z3);
                        if (lc5Var.getVisibility() == 0) {
                        }
                        fd2 fd2Var1022 = this.x;
                        boolean z1722 = fd2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = fd2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z9) {
                        }
                        if (lb5.w5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (lb5.w5) {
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
                    jqc jqcVar2222 = ic5Var.d;
                    jqc jqcVar3222 = ic5Var.d;
                    jqcVar2222.setMirror(false);
                    jqcVar3222.setRotateTextureWithScreen(true);
                    jqcVar3222.setUseCameraRotation(false);
                    z7 = ic5Var.a;
                    jqcVar = ic5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    fd2 fd2Var9222 = this.x;
                    E = ed2.E(fd2Var9222.a, fd2Var9222.b, ed2Var);
                    lc5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = lc5Var.a;
                    rb0 rb0Var222 = lc5Var.c;
                    imageReceiver222.d = i2;
                    B1 = a77.B1(this.x.a.peer);
                    if (ig3.D(B1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    mp5 mp5Var222 = a;
                    lc5Var.a.d0(mp5Var222, null, (a2 != null || (y = lp5.z().y(a2.f)) == null) ? rb0Var222 : y, null, chat2222, 0);
                    lc5Var.b.d0(mp5Var222, "50_50_b", new ColorDrawable(xrb.w0(null, xrb.kh, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    td5 td5Var2222 = this.n0;
                    td5Var2222.h = this.x.a;
                    td5Var2222.c(z3);
                    if (lc5Var.getVisibility() == 0) {
                    }
                    fd2 fd2Var10222 = this.x;
                    boolean z17222 = fd2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = fd2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z9) {
                    }
                    if (lb5.w5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (lb5.w5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long B13 = a77.B1(this.x.a.peer);
                if (ig3.D(B13)) {
                    str2 = jfc.r(ef7.s1(k5.a(i2).a).X1(Long.valueOf(B13)));
                } else {
                    TLRPC.Chat M02 = ef7.s1(k5.a(i2).a).M0(Long.valueOf(-B13));
                    str2 = M02 != null ? M02.title : str;
                }
                xpaVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        fd2Var = this.x;
        fd2Var2 = ed2Var.z;
        xpa xpaVar2 = this.M;
        if (fd2Var != fd2Var2) {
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
        td5 td5Var = this.n0;
        if (td5Var == null) {
            return;
        }
        if (td5Var.k) {
            w02 = xrb.w0(null, xrb.jh, false);
        } else {
            if (!td5Var.e) {
                w0 = xrb.w0(null, xrb.hh, false);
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
                ofFloat.addUpdateListener(new pb5(this, i2, i, i3, w0, (byte) 1));
                this.E0.addListener(new mw0(this, i, w0, (byte) 2));
                this.E0.start();
                return;
            }
            w02 = xrb.w0(null, xrb.hh, false);
        }
        i = w02;
        w0 = i;
        if (this.C0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - hl.M(6.0f);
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
        sb5 sb5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = lb5.u5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = hl.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        s59 s59Var = this.U;
        xpa xpaVar = this.M;
        if (z3) {
            xpaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            s59Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            xpaVar.animate().cancel();
            xpaVar.setScaleX(1.0f);
            xpaVar.setScaleY(1.0f);
            s59Var.animate().cancel();
            s59Var.setScaleX(1.0f);
            s59Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (lb5.v5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - hl.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - hl.M(4.0f), TLObject.FLAG_30));
            } else if (lb5.u5) {
                super.onMeasure(tn8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - hl.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (hl.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!lb5.v5 || this.e == null) && !lb5.u5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - hl.M(344.0f);
            } else if (lb5.v5) {
                M = hl.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (hl.M(14.0f) << 1)) + (lb5.u5 ? -hl.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                sb5Var = this.e;
                if (sb5Var == null) {
                    f = sb5Var.getItemHeight() - hl.M(4.0f);
                    M2 = hl.M(4.0f);
                } else {
                    if (lb5.v5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (lb5.u5 ? 3 : 2);
                    }
                    M2 = hl.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.V.getVisibility() != 0 ? f3 - hl.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.J / i4) * size;
            sb5Var = this.e;
            if (sb5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(120.0f), 0, fn2.o(-16777216, lq7.E1), Shader.TileMode.CLAMP));
        }
        xpaVar.setPivotX(0.0f);
        xpaVar.setPivotY(xpaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        lc5 lc5Var = this.b0;
        lc5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        lc5Var.r = f;
        lc5Var.s = (f - lc5Var.n) / 200.0f;
    }

    public void setPrimaryView(sb5 sb5Var) {
        if (this.c != sb5Var) {
            this.c = sb5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(qb5 qb5Var) {
        if (this.d != qb5Var) {
            this.d = qb5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(sb5 sb5Var) {
        if (this.e != sb5Var) {
            this.e = sb5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
