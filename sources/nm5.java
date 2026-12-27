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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nm5 extends FrameLayout implements sn5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public an7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final vg2 J;
    public int J0;
    public final nl5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final j4b P;
    public int Q;
    public final vz0 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final jm5 a;
    public final ti9 a0;
    public boolean b;
    public final ImageView b0;
    public ul5 c;
    public boolean c0;
    public sl5 d;
    public float d0;
    public ul5 e;
    public final mm5 e0;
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
    public tn5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public wg2 x;
    public final u83 x0;
    public final on5 y;
    public final Drawable y0;
    public float z0;

    public nm5(on5 on5Var, vg2 vg2Var, nl5 nl5Var) {
        super(on5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = vg2Var;
        int i = nl5Var.a;
        this.O = i;
        u83 u83Var = new u83(on5Var.getContext(), R.drawable.calls_video);
        this.x0 = u83Var;
        u83Var.a(true, false);
        float f = -an.M(4.0f);
        float M = an.M(6.0f);
        float M2 = an.M(6.0f);
        u83Var.i = f;
        u83Var.j = M;
        u83Var.k = M2;
        u83Var.invalidateSelf();
        float O = an.O(3.4f);
        u83Var.c.setStrokeWidth(O);
        u83Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = on5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(an.o());
        textPaint2.setTextSize(an.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = oo6.M0(2131742669, null);
        String M02 = oo6.M0(2131742666, null);
        int M3 = an.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(oo6.a0("VoipVideoNotAvailable", null, 2131742671, oo6.G(wp7.w1(i).r4.c1.f(), "Participants", new Object[0])), textPaint, an.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = oo6.M0(2131742667, null);
        jm5 jm5Var = new jm5(this, on5Var.getContext(), vg2Var, on5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, nl5Var, M0, textPaint.measureText(M0));
        this.a = jm5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        hre hreVar = jm5Var.d;
        hreVar.setScalingType(scalingType);
        this.y = on5Var;
        this.K = nl5Var;
        hreVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new km5(this));
        TextureView textureView = jm5Var.e;
        if (textureView != null) {
            hreVar.setBackgroundRenderer(textureView);
            if (!hreVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        hreVar.setAlpha(0.0f);
        addView(jm5Var);
        mm5 mm5Var = new mm5(this, getContext());
        this.e0 = mm5Var;
        addView(mm5Var);
        j4b j4bVar = new j4b(on5Var.getContext());
        this.P = j4bVar;
        j4bVar.setTextSize(13);
        j4bVar.setTextColor(fr2.p(-1, q28.F3));
        j4bVar.setTypeface(an.o());
        j4bVar.setFullTextMaxLines(1);
        j4bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(on5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(j4bVar, hyg.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, hyg.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setColor(fqd.v0(null, fqd.Zg, false));
        frameLayout.setClipChildren(false);
        ti9 ti9Var = new ti9(on5Var.getContext());
        this.a0 = ti9Var;
        addView(ti9Var, hyg.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(on5Var.getContext());
        this.b0 = imageView;
        addView(imageView, hyg.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        imageView.setImageDrawable(on5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = an.M(19.0f);
        int p = fr2.p(-1, 100);
        f3a h0 = fqd.h0(M4, M4, M4, M4, 0, p, p);
        vz0 vz0Var = new vz0((byte) 4, on5Var.getContext(), this);
        this.R = vz0Var;
        vz0Var.setText(oo6.M0(2131742665, null));
        vz0Var.setTextSize(1, 15.0f);
        vz0Var.setTypeface(an.o());
        vz0Var.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
        vz0Var.setTextColor(-1);
        vz0Var.setBackground(h0);
        vz0Var.setGravity(17);
        vz0Var.setOnClickListener(new s75(this, (byte) 3));
        addView(vz0Var, hyg.e(-2, 38, 51));
    }

    public static nm5 c(ArrayList arrayList, ij5 ij5Var, ul5 ul5Var, sl5 sl5Var, ul5 ul5Var2, wg2 wg2Var, vg2 vg2Var, nl5 nl5Var) {
        nm5 nm5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                nm5Var = null;
                break;
            }
            if (wg2Var.equals(((nm5) arrayList.get(i)).x)) {
                nm5Var = (nm5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (nm5Var == null) {
            nm5Var = new nm5(ij5Var, vg2Var, nl5Var);
        }
        if (ul5Var != null) {
            nm5Var.setPrimaryView(ul5Var);
        }
        if (sl5Var != null) {
            nm5Var.setSecondaryView(sl5Var);
        }
        if (ul5Var2 != null) {
            nm5Var.setTabletGridView(ul5Var2);
        }
        return nm5Var;
    }

    @Override // sn5
    public final void a() {
        invalidate();
        k(true);
        mm5 mm5Var = this.e0;
        if (mm5Var.getVisibility() == 0) {
            mm5Var.a(true);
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
                wg2 wg2Var = this.x;
                sharedInstance.removeRemoteSink(wg2Var.a, wg2Var.b);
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
            wg2 wg2Var = this.x;
            boolean z = wg2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = wg2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long F1 = hh7.F1(this.x.a.peer);
                wg2 wg2Var2 = this.x;
                boolean z2 = wg2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && wg2Var2.b) {
                    imageReceiver.f0(new lu7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (F1 > 0) {
                    TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(F1));
                    mz5 l = mz5.l(i, 1, b2);
                    int c = b2 != null ? je0.c(b2.id) : fr2.f(0.2f, -16777216, -1);
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fr2.f(0.2f, c, -16777216), fr2.f(0.4f, c, -16777216)}), null, b2, 0);
                    return;
                }
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-F1));
                mz5 a = mz5.a(1, O0);
                int c2 = O0 != null ? je0.c(O0.id) : fr2.f(0.2f, -16777216, -1);
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fr2.f(0.2f, c2, -16777216), fr2.f(0.4f, c2, -16777216)}), null, O0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        on5 on5Var = this.y;
        jm5 jm5Var = this.a;
        if (z) {
            float y = (jm5Var.getY() + jm5Var.getMeasuredHeight()) - jm5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            ti9 ti9Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - on5Var.n);
                ti9Var.setAlpha(1.0f - on5Var.n);
            } else if (this.b || this.r) {
                if (!nl5.t5 && !nl5.u5) {
                    measuredHeight = dd9.d(1.0f, on5Var.d0, an.M(90.0f) * on5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                ti9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - on5Var.c);
                ti9Var.setAlpha(1.0f - on5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                ti9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            j4b j4bVar = this.P;
            if (z3 || this.r) {
                j4bVar.setFullAlpha(on5Var.c);
            } else {
                j4bVar.setFullAlpha(0.0f);
            }
            ti9Var.setTranslationX(frameLayout.getX());
            ti9Var.setTranslationY(measuredHeight - an.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((jm5Var.getMeasuredWidth() - (jm5Var.S * 2.0f)) - an.M(32.0f));
                imageView.setTranslationY(measuredHeight - an.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - on5Var.c, 1.0f - on5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : an.M(6.0f) * on5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            tn5 tn5Var = this.q0;
            if (tn5Var != null) {
                boolean z4 = tn5Var.e;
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
            float f5 = (1.0f - on5Var.n) * (1.0f - on5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / an.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = an.P;
                rectF.set(jm5Var.getX() + jm5Var.S, jm5Var.getY() + jm5Var.R, (jm5Var.getX() + jm5Var.getMeasuredWidth()) - jm5Var.S, (jm5Var.getY() + jm5Var.getMeasuredHeight()) - jm5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = jm5Var.b;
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
        tn5 tn5Var = this.q0;
        if (tn5Var != null) {
            this.K.k4.add(tn5Var);
            this.q0.b();
            tn5 tn5Var2 = this.q0;
            tn5Var2.c = null;
            tn5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        s55 s55Var = new s55((Object) this, (byte) 11);
        hpd hpdVar = this.a.d.c;
        synchronized (hpdVar.c) {
            try {
                c1 c1Var = hpdVar.d;
                if (c1Var != null) {
                    c1Var.post(new hfe((Object) hpdVar, (Object) s55Var, (byte) 23));
                }
            } catch (Exception e) {
                lk4.g(e, true);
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
        long F1 = hh7.F1(this.x.a.peer);
        boolean D = cm3.D(F1);
        int i = aee.w0;
        return D ? nee.r(wp7.w1(k5.a(i).a).b2(Long.valueOf(F1))) : wp7.w1(k5.a(i).a).O0(Long.valueOf(-F1)).title;
    }

    public ul5 getPrimaryView() {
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
        ul5 ul5Var = this.c;
        if (ul5Var != null) {
            ul5Var.invalidate();
            nl5 nl5Var = this.K;
            if (nl5Var.L4 == this.c) {
                nl5Var.b.invalidate();
            }
        }
        sl5 sl5Var = this.d;
        if (sl5Var != null) {
            sl5Var.invalidate();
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
        tn5 tn5Var;
        boolean z2;
        boolean z3;
        wg2 wg2Var;
        wg2 wg2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        wg2 wg2Var3;
        boolean z7;
        hre hreVar;
        boolean E;
        mm5 mm5Var;
        long F1;
        mz5 a;
        mz5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        wg2 wg2Var4;
        ul5 ul5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((ul5Var = this.c) != null || this.d != null || this.e != null)) {
            if (ul5Var != null) {
                this.x = ul5Var.getParticipant();
            } else {
                ul5 ul5Var2 = this.e;
                if (ul5Var2 != null) {
                    this.x = ul5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        ti9 ti9Var = this.a0;
        vg2 vg2Var = this.J;
        on5 on5Var = this.y;
        jm5 jm5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (nl5.v5 || (wg2Var4 = this.x) == null || (this.d == null && (!vg2.E(wg2Var4.a, wg2Var4.b, vg2Var) || (!vg2Var.x && this.x != vg2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = pwa.o() <= 0;
                    if (jm5Var.f0 == null && z11) {
                        if (z12) {
                            on5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new oy((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (on5Var.s) {
                            an7 an7Var = this.D0;
                            if (an7Var != null) {
                                an.r(an7Var);
                                this.D0 = null;
                            }
                            an7 an7Var2 = new an7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = an7Var2;
                            an.h3(an7Var2);
                        } else {
                            if (z12) {
                                on5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            on5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        wg2 wg2Var5 = this.x;
                        sharedInstance.removeRemoteSink(wg2Var5.a, wg2Var5.b);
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
            ul5 ul5Var3 = this.c;
            if (ul5Var3 != null || this.d != null || this.e != null || this.b) {
                if (ul5Var3 != null) {
                    this.x = ul5Var3.getParticipant();
                } else {
                    sl5 sl5Var = this.d;
                    if (sl5Var != null) {
                        this.x = sl5Var.getVideoParticipant();
                    } else {
                        ul5 ul5Var4 = this.e;
                        if (ul5Var4 != null) {
                            this.x = ul5Var4.getParticipant();
                        }
                    }
                }
                wg2 wg2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = wg2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((vg2Var.x || wg2Var6 == vg2Var.z) && vg2.E(groupCallParticipant, wg2Var6.b, vg2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    wg2 wg2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(wg2Var7.a, wg2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        wg2 wg2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(wg2Var8.a, wg2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                nl5 nl5Var = this.K;
                if (nl5Var.k4.size() > 0) {
                    tn5Var = (tn5) jl4.n(1, nl5Var.k4);
                    this.q0 = tn5Var;
                } else {
                    tn5Var = new tn5();
                    this.q0 = tn5Var;
                }
                tn5Var.g = this;
                tn5Var.c = ti9Var;
                tn5Var.c(false);
                k(false);
                an7 an7Var3 = this.D0;
                if (an7Var3 != null) {
                    an.r(an7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    on5Var.addView(this, hyg.e(46, 46, 51));
                    on5Var.L.add(this);
                    long F12 = hh7.F1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = on5Var.x;
                    longSparseIntArray.put(F12, longSparseIntArray.get(F12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (jm5Var.f0 != null || this.d == null || this.c != null || jm5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new lm5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                wg2Var = this.x;
                wg2Var2 = vg2Var.z;
                j4b j4bVar = this.P;
                if (wg2Var != wg2Var2) {
                    if (j4bVar.getVisibility() != 4) {
                        j4bVar.setVisibility(4);
                        ti9Var.setVisibility(4);
                    }
                } else if (j4bVar.getVisibility() != 0) {
                    j4bVar.setVisibility(0);
                    ti9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = nl5.u5 && (!on5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        sl5 sl5Var2 = this.d;
                        if (sl5Var2 == null || this.c != null || on5Var.b) {
                            if (!this.h) {
                                if (sl5Var2 == null || this.c != null) {
                                    ul5 ul5Var5 = this.e;
                                    if (ul5Var5 == null || !z14) {
                                        ul5 ul5Var6 = this.c;
                                        if ((ul5Var6 == null || sl5Var2 != null) && this.n) {
                                            if (ul5Var6 != null) {
                                                i = an.M(80.0f);
                                            }
                                        } else if (ul5Var6 != null) {
                                            f = ul5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = an.M(46.0f);
                                        }
                                    } else {
                                        float f2 = ul5Var5.a;
                                        z6 = ul5Var5.b.e.size();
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
                                            jm5Var.requestLayout();
                                        } else {
                                            jm5Var.a();
                                            this.s = true;
                                        }
                                        an.h3(new kb5(this, (byte) 13));
                                        on5Var.requestLayout();
                                        invalidate();
                                    }
                                    wg2Var3 = this.x;
                                    if (wg2Var3.a.self || wg2Var3.b || VoIPService.getSharedInstance() == null) {
                                        hre hreVar2 = jm5Var.d;
                                        hre hreVar3 = jm5Var.d;
                                        hreVar2.setMirror(false);
                                        hreVar3.setRotateTextureWithScreen(true);
                                        hreVar3.setUseCameraRotation(false);
                                    } else {
                                        hre hreVar4 = jm5Var.d;
                                        hre hreVar5 = jm5Var.d;
                                        hreVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        hreVar5.setRotateTextureWithScreen(true);
                                        hreVar5.setUseCameraRotation(true);
                                    }
                                    z7 = jm5Var.a;
                                    hreVar = jm5Var.d;
                                    if (!z7) {
                                        ((WindowManager) jm5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        hreVar.setMaxTextureSize(0);
                                    } else {
                                        hreVar.setMaxTextureSize(720);
                                    }
                                    wg2 wg2Var9 = this.x;
                                    E = vg2.E(wg2Var9.a, wg2Var9.b, vg2Var);
                                    mm5Var = this.e0;
                                    if (E || !(vg2Var.x || this.x == vg2Var.z)) {
                                        ImageReceiver imageReceiver = mm5Var.a;
                                        je0 je0Var = mm5Var.c;
                                        imageReceiver.d = i2;
                                        F1 = hh7.F1(this.x.a.peer);
                                        if (cm3.D(F1)) {
                                            TLRPC.Chat O0 = wp7.w1(k5.a(aee.w0).a).O0(Long.valueOf(-F1));
                                            je0Var.p(O0);
                                            a = mz5.a(0, O0);
                                            a2 = mz5.a(1, O0);
                                            chat = O0;
                                        } else {
                                            TLRPC.User b22 = wp7.w1(k5.a(i2).a).b2(Long.valueOf(F1));
                                            je0Var.q(b22);
                                            a = mz5.l(i2, 0, b22);
                                            a2 = mz5.l(i2, 1, b22);
                                            chat = b22;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        mz5 mz5Var = a;
                                        mm5Var.a.c0(mz5Var, null, (a2 != null || (y = lz5.z().y(a2.f)) == null) ? je0Var : y, null, chat2, 0);
                                        mm5Var.b.c0(mz5Var, "50_50_b", new ColorDrawable(fqd.v0(null, fqd.ch, false)), null, chat2, 0);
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
                                            mm5Var.setVisibility(z16 ? 8 : 0);
                                            mm5Var.setAlpha(this.d0);
                                            jm5Var.invalidate();
                                        } else {
                                            if (!z16 && mm5Var.getVisibility() != 0) {
                                                mm5Var.setVisibility(0);
                                                mm5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new im5(this, b2));
                                            this.f0.addListener(new lm5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            mm5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(hreVar, this.x.b);
                                    }
                                    tn5 tn5Var2 = this.q0;
                                    tn5Var2.h = this.x.a;
                                    tn5Var2.c(z3);
                                    if (mm5Var.getVisibility() == 0) {
                                        mm5Var.a(true);
                                    }
                                    wg2 wg2Var10 = this.x;
                                    boolean z17 = wg2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = wg2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        hreVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        jm5Var.invalidate();
                                    }
                                    if (nl5.v5 && this.c0) {
                                        if (!hreVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(hreVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            wg2 wg2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(wg2Var11.a, wg2Var11.b, hreVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            wg2 wg2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(wg2Var12.a, wg2Var12.b, hreVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                wg2 wg2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(wg2Var13.a, wg2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                wg2 wg2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(wg2Var14.a, wg2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (nl5.v5 && hreVar.c.S) {
                                            f();
                                            hpd hpdVar = hreVar.c;
                                            hpdVar.a = false;
                                            hpdVar.S = false;
                                            hreVar.setAlpha(0.0f);
                                            jm5Var.e.setAlpha(0.0f);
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
                                    an.h3(new kb5(this, (byte) 13));
                                    on5Var.requestLayout();
                                    invalidate();
                                }
                                wg2Var3 = this.x;
                                if (wg2Var3.a.self) {
                                }
                                hre hreVar22 = jm5Var.d;
                                hre hreVar32 = jm5Var.d;
                                hreVar22.setMirror(false);
                                hreVar32.setRotateTextureWithScreen(true);
                                hreVar32.setUseCameraRotation(false);
                                z7 = jm5Var.a;
                                hreVar = jm5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                wg2 wg2Var92 = this.x;
                                E = vg2.E(wg2Var92.a, wg2Var92.b, vg2Var);
                                mm5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = mm5Var.a;
                                je0 je0Var2 = mm5Var.c;
                                imageReceiver2.d = i2;
                                F1 = hh7.F1(this.x.a.peer);
                                if (cm3.D(F1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                mz5 mz5Var2 = a;
                                mm5Var.a.c0(mz5Var2, null, (a2 != null || (y = lz5.z().y(a2.f)) == null) ? je0Var2 : y, null, chat22, 0);
                                mm5Var.b.c0(mz5Var2, "50_50_b", new ColorDrawable(fqd.v0(null, fqd.ch, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(hreVar, this.x.b);
                                }
                                tn5 tn5Var22 = this.q0;
                                tn5Var22.h = this.x.a;
                                tn5Var22.c(z3);
                                if (mm5Var.getVisibility() == 0) {
                                }
                                wg2 wg2Var102 = this.x;
                                boolean z172 = wg2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = wg2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (nl5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (nl5.v5) {
                                    f();
                                    hpd hpdVar2 = hreVar.c;
                                    hpdVar2.a = false;
                                    hpdVar2.S = false;
                                    hreVar.setAlpha(0.0f);
                                    jm5Var.e.setAlpha(0.0f);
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
                        wg2Var3 = this.x;
                        if (wg2Var3.a.self) {
                        }
                        hre hreVar222 = jm5Var.d;
                        hre hreVar322 = jm5Var.d;
                        hreVar222.setMirror(false);
                        hreVar322.setRotateTextureWithScreen(true);
                        hreVar322.setUseCameraRotation(false);
                        z7 = jm5Var.a;
                        hreVar = jm5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        wg2 wg2Var922 = this.x;
                        E = vg2.E(wg2Var922.a, wg2Var922.b, vg2Var);
                        mm5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = mm5Var.a;
                        je0 je0Var22 = mm5Var.c;
                        imageReceiver22.d = i2;
                        F1 = hh7.F1(this.x.a.peer);
                        if (cm3.D(F1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        mz5 mz5Var22 = a;
                        mm5Var.a.c0(mz5Var22, null, (a2 != null || (y = lz5.z().y(a2.f)) == null) ? je0Var22 : y, null, chat222, 0);
                        mm5Var.b.c0(mz5Var22, "50_50_b", new ColorDrawable(fqd.v0(null, fqd.ch, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        tn5 tn5Var222 = this.q0;
                        tn5Var222.h = this.x.a;
                        tn5Var222.c(z3);
                        if (mm5Var.getVisibility() == 0) {
                        }
                        wg2 wg2Var1022 = this.x;
                        boolean z1722 = wg2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = wg2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (nl5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (nl5.v5) {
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
                    wg2Var3 = this.x;
                    if (wg2Var3.a.self) {
                    }
                    hre hreVar2222 = jm5Var.d;
                    hre hreVar3222 = jm5Var.d;
                    hreVar2222.setMirror(false);
                    hreVar3222.setRotateTextureWithScreen(true);
                    hreVar3222.setUseCameraRotation(false);
                    z7 = jm5Var.a;
                    hreVar = jm5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    wg2 wg2Var9222 = this.x;
                    E = vg2.E(wg2Var9222.a, wg2Var9222.b, vg2Var);
                    mm5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = mm5Var.a;
                    je0 je0Var222 = mm5Var.c;
                    imageReceiver222.d = i2;
                    F1 = hh7.F1(this.x.a.peer);
                    if (cm3.D(F1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    mz5 mz5Var222 = a;
                    mm5Var.a.c0(mz5Var222, null, (a2 != null || (y = lz5.z().y(a2.f)) == null) ? je0Var222 : y, null, chat2222, 0);
                    mm5Var.b.c0(mz5Var222, "50_50_b", new ColorDrawable(fqd.v0(null, fqd.ch, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    tn5 tn5Var2222 = this.q0;
                    tn5Var2222.h = this.x.a;
                    tn5Var2222.c(z3);
                    if (mm5Var.getVisibility() == 0) {
                    }
                    wg2 wg2Var10222 = this.x;
                    boolean z17222 = wg2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = wg2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (nl5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (nl5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long F13 = hh7.F1(this.x.a.peer);
                if (cm3.D(F13)) {
                    str2 = nee.r(wp7.w1(k5.a(i2).a).b2(Long.valueOf(F13)));
                } else {
                    TLRPC.Chat O02 = wp7.w1(k5.a(i2).a).O0(Long.valueOf(-F13));
                    str2 = O02 != null ? O02.title : str;
                }
                j4bVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        wg2Var = this.x;
        wg2Var2 = vg2Var.z;
        j4b j4bVar2 = this.P;
        if (wg2Var != wg2Var2) {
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
        tn5 tn5Var = this.q0;
        if (tn5Var == null) {
            return;
        }
        if (tn5Var.k) {
            v02 = fqd.v0(null, fqd.bh, false);
        } else {
            if (!tn5Var.e) {
                v0 = fqd.v0(null, fqd.Zg, false);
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
                ofFloat.addUpdateListener(new rl5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new cz0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = fqd.v0(null, fqd.Zg, false);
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
        ul5 ul5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = nl5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = an.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        ti9 ti9Var = this.a0;
        j4b j4bVar = this.P;
        if (z3) {
            j4bVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            ti9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            j4bVar.animate().cancel();
            j4bVar.setScaleX(1.0f);
            j4bVar.setScaleY(1.0f);
            ti9Var.animate().cancel();
            ti9Var.setScaleX(1.0f);
            ti9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (nl5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - an.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - an.M(4.0f), TLObject.FLAG_30));
            } else if (nl5.t5) {
                super.onMeasure(g09.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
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
            if ((!nl5.u5 || this.e == null) && !nl5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - an.M(344.0f);
            } else if (nl5.u5) {
                M = an.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (an.M(14.0f) << 1)) + (nl5.t5 ? -an.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                ul5Var = this.e;
                if (ul5Var == null) {
                    f = ul5Var.getItemHeight() - an.M(4.0f);
                    M2 = an.M(4.0f);
                } else {
                    if (nl5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (nl5.t5 ? 3 : 2);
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
            ul5Var = this.e;
            if (ul5Var == null) {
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
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, an.M(120.0f), 0, fr2.p(-16777216, q28.E1), Shader.TileMode.CLAMP));
        }
        j4bVar.setPivotX(0.0f);
        j4bVar.setPivotY(j4bVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        mm5 mm5Var = this.e0;
        mm5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        mm5Var.r = f;
        mm5Var.s = (f - mm5Var.n) / 200.0f;
    }

    public void setPrimaryView(ul5 ul5Var) {
        if (this.c != ul5Var) {
            this.c = ul5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(sl5 sl5Var) {
        if (this.d != sl5Var) {
            this.d = sl5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(ul5 ul5Var) {
        if (this.e != ul5Var) {
            this.e = ul5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
