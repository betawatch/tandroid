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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ge5 extends FrameLayout implements mf5 {
    public ie7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final me2 G;
    public int G0;
    public final fd5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final ura M;
    public int N;
    public final dy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final o79 U;
    public final ImageView V;
    public boolean W;
    public final ce5 a;
    public float a0;
    public boolean b;
    public final fe5 b0;
    public md5 c;
    public ValueAnimator c0;
    public kd5 d;
    public boolean d0;
    public md5 e;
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
    public nf5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final c63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ne2 x;
    public ImageView x0;
    public final if5 y;
    public boolean y0;
    public final Rect z0;

    public ge5(if5 if5Var, me2 me2Var, fd5 fd5Var) {
        super(if5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = me2Var;
        int i = fd5Var.a;
        this.L = i;
        c63 c63Var = new c63(if5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = c63Var;
        c63Var.a(true, false);
        float f = -pl.M(4.0f);
        float M = pl.M(6.0f);
        float M2 = pl.M(6.0f);
        c63Var.i = f;
        c63Var.j = M;
        c63Var.k = M2;
        c63Var.invalidateSelf();
        float O = pl.O(3.4f);
        c63Var.c.setStrokeWidth(O);
        c63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = if5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(pl.o());
        textPaint2.setTextSize(pl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = qf6.M0(2131742859, null);
        String M02 = qf6.M0(2131742856, null);
        int M3 = pl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(qf6.a0("VoipVideoNotAvailable", null, 2131742861, qf6.G(ah7.s1(i).n4.W0.f(), "Participants", new Object[0])), textPaint, pl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = qf6.M0(2131742857, null);
        ce5 ce5Var = new ce5(this, if5Var.getContext(), me2Var, if5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, fd5Var, M0, textPaint.measureText(M0));
        this.a = ce5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jsc jscVar = ce5Var.d;
        jscVar.setScalingType(scalingType);
        this.y = if5Var;
        this.H = fd5Var;
        jscVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new de5(this));
        TextureView textureView = ce5Var.e;
        if (textureView != null) {
            jscVar.setBackgroundRenderer(textureView);
            if (!jscVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        jscVar.setAlpha(0.0f);
        addView(ce5Var);
        fe5 fe5Var = new fe5(this, getContext());
        this.b0 = fe5Var;
        addView(fe5Var);
        ura uraVar = new ura(if5Var.getContext());
        this.M = uraVar;
        uraVar.setTextSize(13);
        uraVar.setTextColor(mo2.o(-1, 229));
        uraVar.setTypeface(pl.o());
        uraVar.setFullTextMaxLines(1);
        uraVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(if5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(uraVar, sye.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, sye.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setColor(wtb.w0(null, wtb.hh, false));
        frameLayout.setClipChildren(false);
        o79 o79Var = new o79(if5Var.getContext());
        this.U = o79Var;
        addView(o79Var, sye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(if5Var.getContext());
        this.V = imageView;
        addView(imageView, sye.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        imageView.setImageDrawable(if5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = pl.M(19.0f);
        int o = mo2.o(-1, 100);
        fg0 i0 = wtb.i0(M4, M4, M4, M4, 0, o, o);
        dy0 dy0Var = new dy0((byte) 4, if5Var.getContext(), this);
        this.O = dy0Var;
        dy0Var.setText(qf6.M0(2131742855, null));
        dy0Var.setTextSize(1, 15.0f);
        dy0Var.setTypeface(pl.o());
        dy0Var.setPadding(pl.M(21.0f), 0, pl.M(21.0f), 0);
        dy0Var.setTextColor(-1);
        dy0Var.setBackground(i0);
        dy0Var.setGravity(17);
        dy0Var.setOnClickListener(new lj3(this, (byte) 28));
        addView(dy0Var, sye.e(-2, 38, 51));
    }

    public static ge5 c(ArrayList arrayList, ab5 ab5Var, md5 md5Var, kd5 kd5Var, md5 md5Var2, ne2 ne2Var, me2 me2Var, fd5 fd5Var) {
        ge5 ge5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                ge5Var = null;
                break;
            }
            if (ne2Var.equals(((ge5) arrayList.get(i)).x)) {
                ge5Var = (ge5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (ge5Var == null) {
            ge5Var = new ge5(ab5Var, me2Var, fd5Var);
        }
        if (md5Var != null) {
            ge5Var.setPrimaryView(md5Var);
        }
        if (kd5Var != null) {
            ge5Var.setSecondaryView(kd5Var);
        }
        if (md5Var2 != null) {
            ge5Var.setTabletGridView(md5Var2);
        }
        return ge5Var;
    }

    @Override // mf5
    public final void a() {
        invalidate();
        k(true);
        fe5 fe5Var = this.b0;
        if (fe5Var.getVisibility() == 0) {
            fe5Var.a(true);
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
                ne2 ne2Var = this.x;
                sharedInstance.removeRemoteSink(ne2Var.a, ne2Var.b);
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
            ne2 ne2Var = this.x;
            boolean z = ne2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ne2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long C1 = u87.C1(this.x.a.peer);
                ne2 ne2Var2 = this.x;
                boolean z2 = ne2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ne2Var2.b) {
                    imageReceiver.g0(new nl7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.L;
                if (C1 > 0) {
                    TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(C1));
                    er5 l = er5.l(i, 1, X1);
                    int c = X1 != null ? pc0.c(X1.id) : mo2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, c, -16777216), mo2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-C1));
                er5 a = er5.a(1, M0);
                int c2 = M0 != null ? pc0.c(M0.id) : mo2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, c2, -16777216), mo2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        if5 if5Var = this.y;
        ce5 ce5Var = this.a;
        if (z) {
            float y = (ce5Var.getY() + ce5Var.getMeasuredHeight()) - ce5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            o79 o79Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - if5Var.n);
                o79Var.setAlpha(1.0f - if5Var.n);
            } else if (this.b || this.r) {
                if (!fd5.q5 && !fd5.r5) {
                    measuredHeight = x07.z(1.0f, if5Var.a0, pl.M(90.0f) * if5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                o79Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - if5Var.c);
                o79Var.setAlpha(1.0f - if5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                o79Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            ura uraVar = this.M;
            if (z3 || this.r) {
                uraVar.setFullAlpha(if5Var.c);
            } else {
                uraVar.setFullAlpha(0.0f);
            }
            o79Var.setTranslationX(frameLayout.getX());
            o79Var.setTranslationY(measuredHeight - pl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((ce5Var.getMeasuredWidth() - (ce5Var.P * 2.0f)) - pl.M(32.0f));
                imageView.setTranslationY(measuredHeight - pl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - if5Var.c, 1.0f - if5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : pl.M(6.0f) * if5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            nf5 nf5Var = this.n0;
            if (nf5Var != null) {
                boolean z4 = nf5Var.e;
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
            float f5 = (1.0f - if5Var.n) * (1.0f - if5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / pl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = pl.P;
                rectF.set(ce5Var.getX() + ce5Var.P, ce5Var.getY() + ce5Var.O, (ce5Var.getX() + ce5Var.getMeasuredWidth()) - ce5Var.P, (ce5Var.getY() + ce5Var.getMeasuredHeight()) - ce5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = ce5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / pl.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.p0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        nf5 nf5Var = this.n0;
        if (nf5Var != null) {
            this.H.h4.add(nf5Var);
            this.n0.b();
            nf5 nf5Var2 = this.n0;
            nf5Var2.c = null;
            nf5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        p35 p35Var = new p35((Object) this, (byte) 7);
        ysb ysbVar = this.a.d.c;
        synchronized (ysbVar.c) {
            try {
                d1 d1Var = ysbVar.d;
                if (d1Var != null) {
                    d1Var.post(new jmc(ysbVar, p35Var, (byte) 3));
                }
            } catch (Exception e) {
                ve4.g(e, true);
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
        long C1 = u87.C1(this.x.a.peer);
        boolean D = vh3.D(C1);
        int i = ygc.t0;
        return D ? mhc.r(ah7.s1(k5.a(i).a).X1(Long.valueOf(C1))) : ah7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public md5 getPrimaryView() {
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
        md5 md5Var = this.c;
        if (md5Var != null) {
            md5Var.invalidate();
            fd5 fd5Var = this.H;
            if (fd5Var.I4 == this.c) {
                fd5Var.b.invalidate();
            }
        }
        kd5 kd5Var = this.d;
        if (kd5Var != null) {
            kd5Var.invalidate();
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
        nf5 nf5Var;
        boolean z2;
        boolean z3;
        ne2 ne2Var;
        ne2 ne2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ne2 ne2Var3;
        boolean z7;
        jsc jscVar;
        boolean E;
        fe5 fe5Var;
        long C1;
        er5 a;
        er5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        ne2 ne2Var4;
        md5 md5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((md5Var = this.c) != null || this.d != null || this.e != null)) {
            if (md5Var != null) {
                this.x = md5Var.getParticipant();
            } else {
                md5 md5Var2 = this.e;
                if (md5Var2 != null) {
                    this.x = md5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        o79 o79Var = this.U;
        me2 me2Var = this.G;
        if5 if5Var = this.y;
        ce5 ce5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (fd5.s5 || (ne2Var4 = this.x) == null || (this.d == null && (!me2.E(ne2Var4.a, ne2Var4.b, me2Var) || (!me2Var.x && this.x != me2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = mka.o() <= 0;
                    if (ce5Var.c0 == null && z11) {
                        if (z12) {
                            if5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new dx((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (if5Var.s) {
                            ie7 ie7Var = this.A0;
                            if (ie7Var != null) {
                                pl.r(ie7Var);
                                this.A0 = null;
                            }
                            ie7 ie7Var2 = new ie7((Object) this, z12, (Object) this, (byte) 23);
                            this.A0 = ie7Var2;
                            pl.e3(ie7Var2);
                        } else {
                            if (z12) {
                                if5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            if5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        ne2 ne2Var5 = this.x;
                        sharedInstance.removeRemoteSink(ne2Var5.a, ne2Var5.b);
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
            md5 md5Var3 = this.c;
            if (md5Var3 != null || this.d != null || this.e != null || this.b) {
                if (md5Var3 != null) {
                    this.x = md5Var3.getParticipant();
                } else {
                    kd5 kd5Var = this.d;
                    if (kd5Var != null) {
                        this.x = kd5Var.getVideoParticipant();
                    } else {
                        md5 md5Var4 = this.e;
                        if (md5Var4 != null) {
                            this.x = md5Var4.getParticipant();
                        }
                    }
                }
                ne2 ne2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = ne2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((me2Var.x || ne2Var6 == me2Var.z) && me2.E(groupCallParticipant, ne2Var6.b, me2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    ne2 ne2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(ne2Var7.a, ne2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        ne2 ne2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(ne2Var8.a, ne2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                fd5 fd5Var = this.H;
                if (fd5Var.h4.size() > 0) {
                    nf5Var = (nf5) en4.l(1, fd5Var.h4);
                    this.n0 = nf5Var;
                } else {
                    nf5Var = new nf5();
                    this.n0 = nf5Var;
                }
                nf5Var.g = this;
                nf5Var.c = o79Var;
                nf5Var.c(false);
                k(false);
                ie7 ie7Var3 = this.A0;
                if (ie7Var3 != null) {
                    pl.r(ie7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    if5Var.addView(this, sye.e(46, 46, 51));
                    if5Var.I.add(this);
                    long C12 = u87.C1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = if5Var.x;
                    longSparseIntArray.put(C12, longSparseIntArray.get(C12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (ce5Var.c0 != null || this.d == null || this.c != null || ce5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new ee5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                ne2Var = this.x;
                ne2Var2 = me2Var.z;
                ura uraVar = this.M;
                if (ne2Var != ne2Var2) {
                    if (uraVar.getVisibility() != 4) {
                        uraVar.setVisibility(4);
                        o79Var.setVisibility(4);
                    }
                } else if (uraVar.getVisibility() != 0) {
                    uraVar.setVisibility(0);
                    o79Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = fd5.r5 && (!if5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        kd5 kd5Var2 = this.d;
                        if (kd5Var2 == null || this.c != null || if5Var.b) {
                            if (!this.h) {
                                if (kd5Var2 == null || this.c != null) {
                                    md5 md5Var5 = this.e;
                                    if (md5Var5 == null || !z14) {
                                        md5 md5Var6 = this.c;
                                        if ((md5Var6 == null || kd5Var2 != null) && this.n) {
                                            if (md5Var6 != null) {
                                                i = pl.M(80.0f);
                                            }
                                        } else if (md5Var6 != null) {
                                            f = md5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = pl.M(46.0f);
                                        }
                                    } else {
                                        float f2 = md5Var5.a;
                                        z6 = md5Var5.b.e.size();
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
                                            ce5Var.requestLayout();
                                        } else {
                                            ce5Var.a();
                                            this.s = true;
                                        }
                                        pl.e3(new sc5(this, (byte) 3));
                                        if5Var.requestLayout();
                                        invalidate();
                                    }
                                    ne2Var3 = this.x;
                                    if (ne2Var3.a.self || ne2Var3.b || VoIPService.getSharedInstance() == null) {
                                        jsc jscVar2 = ce5Var.d;
                                        jsc jscVar3 = ce5Var.d;
                                        jscVar2.setMirror(false);
                                        jscVar3.setRotateTextureWithScreen(true);
                                        jscVar3.setUseCameraRotation(false);
                                    } else {
                                        jsc jscVar4 = ce5Var.d;
                                        jsc jscVar5 = ce5Var.d;
                                        jscVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        jscVar5.setRotateTextureWithScreen(true);
                                        jscVar5.setUseCameraRotation(true);
                                    }
                                    z7 = ce5Var.a;
                                    jscVar = ce5Var.d;
                                    if (!z7) {
                                        ((WindowManager) ce5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        jscVar.setMaxTextureSize(0);
                                    } else {
                                        jscVar.setMaxTextureSize(720);
                                    }
                                    ne2 ne2Var9 = this.x;
                                    E = me2.E(ne2Var9.a, ne2Var9.b, me2Var);
                                    fe5Var = this.b0;
                                    if (E || !(me2Var.x || this.x == me2Var.z)) {
                                        ImageReceiver imageReceiver = fe5Var.a;
                                        pc0 pc0Var = fe5Var.c;
                                        imageReceiver.d = i2;
                                        C1 = u87.C1(this.x.a.peer);
                                        if (vh3.D(C1)) {
                                            TLRPC.Chat M0 = ah7.s1(k5.a(ygc.t0).a).M0(Long.valueOf(-C1));
                                            pc0Var.p(M0);
                                            a = er5.a(0, M0);
                                            a2 = er5.a(1, M0);
                                            chat = M0;
                                        } else {
                                            TLRPC.User X1 = ah7.s1(k5.a(i2).a).X1(Long.valueOf(C1));
                                            pc0Var.q(X1);
                                            a = er5.l(i2, 0, X1);
                                            a2 = er5.l(i2, 1, X1);
                                            chat = X1;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        er5 er5Var = a;
                                        fe5Var.a.d0(er5Var, null, (a2 != null || (y = dr5.z().y(a2.f)) == null) ? pc0Var : y, null, chat2, 0);
                                        fe5Var.b.d0(er5Var, "50_50_b", new ColorDrawable(wtb.w0(null, wtb.kh, false)), null, chat2, 0);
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
                                            fe5Var.setVisibility(z16 ? 8 : 0);
                                            fe5Var.setAlpha(this.a0);
                                            ce5Var.invalidate();
                                        } else {
                                            if (!z16 && fe5Var.getVisibility() != 0) {
                                                fe5Var.setVisibility(0);
                                                fe5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.W ? 0.0f : 1.0f);
                                            this.c0 = ofFloat;
                                            ofFloat.addUpdateListener(new ae5(this, b2));
                                            this.c0.addListener(new ee5(this, b));
                                            this.c0.start();
                                        }
                                        if (this.W) {
                                            fe5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(jscVar, this.x.b);
                                    }
                                    nf5 nf5Var2 = this.n0;
                                    nf5Var2.h = this.x.a;
                                    nf5Var2.c(z3);
                                    if (fe5Var.getVisibility() == 0) {
                                        fe5Var.a(true);
                                    }
                                    ne2 ne2Var10 = this.x;
                                    boolean z17 = ne2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = ne2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.s0 != z9) {
                                        this.s0 = z9;
                                        jscVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        ce5Var.invalidate();
                                    }
                                    if (fd5.s5 && this.W) {
                                        if (!jscVar.c.P) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(jscVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            ne2 ne2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(ne2Var11.a, ne2Var11.b, jscVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            ne2 ne2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(ne2Var12.a, ne2Var12.b, jscVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                ne2 ne2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(ne2Var13.a, ne2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                ne2 ne2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(ne2Var14.a, ne2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (fd5.s5 && jscVar.c.P) {
                                            f();
                                            ysb ysbVar = jscVar.c;
                                            ysbVar.a = false;
                                            ysbVar.P = false;
                                            jscVar.setAlpha(0.0f);
                                            ce5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = pl.M(80.0f);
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
                                    pl.e3(new sc5(this, (byte) 3));
                                    if5Var.requestLayout();
                                    invalidate();
                                }
                                ne2Var3 = this.x;
                                if (ne2Var3.a.self) {
                                }
                                jsc jscVar22 = ce5Var.d;
                                jsc jscVar32 = ce5Var.d;
                                jscVar22.setMirror(false);
                                jscVar32.setRotateTextureWithScreen(true);
                                jscVar32.setUseCameraRotation(false);
                                z7 = ce5Var.a;
                                jscVar = ce5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                ne2 ne2Var92 = this.x;
                                E = me2.E(ne2Var92.a, ne2Var92.b, me2Var);
                                fe5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = fe5Var.a;
                                pc0 pc0Var2 = fe5Var.c;
                                imageReceiver2.d = i2;
                                C1 = u87.C1(this.x.a.peer);
                                if (vh3.D(C1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                er5 er5Var2 = a;
                                fe5Var.a.d0(er5Var2, null, (a2 != null || (y = dr5.z().y(a2.f)) == null) ? pc0Var2 : y, null, chat22, 0);
                                fe5Var.b.d0(er5Var2, "50_50_b", new ColorDrawable(wtb.w0(null, wtb.kh, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(jscVar, this.x.b);
                                }
                                nf5 nf5Var22 = this.n0;
                                nf5Var22.h = this.x.a;
                                nf5Var22.c(z3);
                                if (fe5Var.getVisibility() == 0) {
                                }
                                ne2 ne2Var102 = this.x;
                                boolean z172 = ne2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = ne2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z9) {
                                }
                                if (fd5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (fd5.s5) {
                                    f();
                                    ysb ysbVar2 = jscVar.c;
                                    ysbVar2.a = false;
                                    ysbVar2.P = false;
                                    jscVar.setAlpha(0.0f);
                                    ce5Var.e.setAlpha(0.0f);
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
                        ne2Var3 = this.x;
                        if (ne2Var3.a.self) {
                        }
                        jsc jscVar222 = ce5Var.d;
                        jsc jscVar322 = ce5Var.d;
                        jscVar222.setMirror(false);
                        jscVar322.setRotateTextureWithScreen(true);
                        jscVar322.setUseCameraRotation(false);
                        z7 = ce5Var.a;
                        jscVar = ce5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        ne2 ne2Var922 = this.x;
                        E = me2.E(ne2Var922.a, ne2Var922.b, me2Var);
                        fe5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = fe5Var.a;
                        pc0 pc0Var22 = fe5Var.c;
                        imageReceiver22.d = i2;
                        C1 = u87.C1(this.x.a.peer);
                        if (vh3.D(C1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        er5 er5Var22 = a;
                        fe5Var.a.d0(er5Var22, null, (a2 != null || (y = dr5.z().y(a2.f)) == null) ? pc0Var22 : y, null, chat222, 0);
                        fe5Var.b.d0(er5Var22, "50_50_b", new ColorDrawable(wtb.w0(null, wtb.kh, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        nf5 nf5Var222 = this.n0;
                        nf5Var222.h = this.x.a;
                        nf5Var222.c(z3);
                        if (fe5Var.getVisibility() == 0) {
                        }
                        ne2 ne2Var1022 = this.x;
                        boolean z1722 = ne2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = ne2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z9) {
                        }
                        if (fd5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (fd5.s5) {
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
                    ne2Var3 = this.x;
                    if (ne2Var3.a.self) {
                    }
                    jsc jscVar2222 = ce5Var.d;
                    jsc jscVar3222 = ce5Var.d;
                    jscVar2222.setMirror(false);
                    jscVar3222.setRotateTextureWithScreen(true);
                    jscVar3222.setUseCameraRotation(false);
                    z7 = ce5Var.a;
                    jscVar = ce5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    ne2 ne2Var9222 = this.x;
                    E = me2.E(ne2Var9222.a, ne2Var9222.b, me2Var);
                    fe5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = fe5Var.a;
                    pc0 pc0Var222 = fe5Var.c;
                    imageReceiver222.d = i2;
                    C1 = u87.C1(this.x.a.peer);
                    if (vh3.D(C1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    er5 er5Var222 = a;
                    fe5Var.a.d0(er5Var222, null, (a2 != null || (y = dr5.z().y(a2.f)) == null) ? pc0Var222 : y, null, chat2222, 0);
                    fe5Var.b.d0(er5Var222, "50_50_b", new ColorDrawable(wtb.w0(null, wtb.kh, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    nf5 nf5Var2222 = this.n0;
                    nf5Var2222.h = this.x.a;
                    nf5Var2222.c(z3);
                    if (fe5Var.getVisibility() == 0) {
                    }
                    ne2 ne2Var10222 = this.x;
                    boolean z17222 = ne2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = ne2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z9) {
                    }
                    if (fd5.s5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (fd5.s5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long C13 = u87.C1(this.x.a.peer);
                if (vh3.D(C13)) {
                    str2 = mhc.r(ah7.s1(k5.a(i2).a).X1(Long.valueOf(C13)));
                } else {
                    TLRPC.Chat M02 = ah7.s1(k5.a(i2).a).M0(Long.valueOf(-C13));
                    str2 = M02 != null ? M02.title : str;
                }
                uraVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        ne2Var = this.x;
        ne2Var2 = me2Var.z;
        ura uraVar2 = this.M;
        if (ne2Var != ne2Var2) {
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
        nf5 nf5Var = this.n0;
        if (nf5Var == null) {
            return;
        }
        if (nf5Var.k) {
            w02 = wtb.w0(null, wtb.jh, false);
        } else {
            if (!nf5Var.e) {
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
                ofFloat.addUpdateListener(new jd5(this, i2, i, i3, w0, (byte) 1));
                this.E0.addListener(new kx0(this, i, w0, (byte) 2));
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
        int measuredWidth = this.y.getMeasuredWidth() - pl.M(6.0f);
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
        md5 md5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = fd5.q5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = pl.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        o79 o79Var = this.U;
        ura uraVar = this.M;
        if (z3) {
            uraVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            o79Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            uraVar.animate().cancel();
            uraVar.setScaleX(1.0f);
            uraVar.setScaleY(1.0f);
            o79Var.animate().cancel();
            o79Var.setScaleX(1.0f);
            o79Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (fd5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - pl.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - pl.M(4.0f), TLObject.FLAG_30));
            } else if (fd5.q5) {
                super.onMeasure(op8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - pl.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (pl.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!fd5.r5 || this.e == null) && !fd5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - pl.M(344.0f);
            } else if (fd5.r5) {
                M = pl.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (pl.M(14.0f) << 1)) + (fd5.q5 ? -pl.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                md5Var = this.e;
                if (md5Var == null) {
                    f = md5Var.getItemHeight() - pl.M(4.0f);
                    M2 = pl.M(4.0f);
                } else {
                    if (fd5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (fd5.q5 ? 3 : 2);
                    }
                    M2 = pl.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.V.getVisibility() != 0 ? f3 - pl.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.J / i4) * size;
            md5Var = this.e;
            if (md5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(120.0f), 0, mo2.o(-16777216, es7.E1), Shader.TileMode.CLAMP));
        }
        uraVar.setPivotX(0.0f);
        uraVar.setPivotY(uraVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        fe5 fe5Var = this.b0;
        fe5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        fe5Var.r = f;
        fe5Var.s = (f - fe5Var.n) / 200.0f;
    }

    public void setPrimaryView(md5 md5Var) {
        if (this.c != md5Var) {
            this.c = md5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(kd5 kd5Var) {
        if (this.d != kd5Var) {
            this.d = kd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(md5 md5Var) {
        if (this.e != md5Var) {
            this.e = md5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
