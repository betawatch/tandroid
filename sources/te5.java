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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class te5 extends FrameLayout implements zf5 {
    public we7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final qe2 G;
    public int G0;
    public final td5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final tta M;
    public int N;
    public final iy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final g99 U;
    public final ImageView V;
    public boolean W;
    public final pe5 a;
    public float a0;
    public boolean b;
    public final se5 b0;
    public ae5 c;
    public ValueAnimator c0;
    public yd5 d;
    public boolean d0;
    public ae5 e;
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
    public ag5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final f63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public re2 x;
    public ImageView x0;
    public final vf5 y;
    public boolean y0;
    public final Rect z0;

    public te5(vf5 vf5Var, qe2 qe2Var, td5 td5Var) {
        super(vf5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = qe2Var;
        int i = td5Var.a;
        this.L = i;
        f63 f63Var = new f63(vf5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = f63Var;
        f63Var.a(true, false);
        float f = -ul.M(4.0f);
        float M = ul.M(6.0f);
        float M2 = ul.M(6.0f);
        f63Var.i = f;
        f63Var.j = M;
        f63Var.k = M2;
        f63Var.invalidateSelf();
        float O = ul.O(3.4f);
        f63Var.c.setStrokeWidth(O);
        f63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = vf5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(ul.o());
        textPaint.setTextSize(ul.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(ul.o());
        textPaint2.setTextSize(ul.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = fg6.M0(2131742818, null);
        String M02 = fg6.M0(2131742815, null);
        int M3 = ul.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(fg6.a0("VoipVideoNotAvailable", null, 2131742820, fg6.G(qh7.s1(i).n4.X0.f(), "Participants", new Object[0])), textPaint, ul.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = fg6.M0(2131742816, null);
        pe5 pe5Var = new pe5(this, vf5Var.getContext(), qe2Var, vf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, td5Var, M0, textPaint.measureText(M0));
        this.a = pe5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        fuc fucVar = pe5Var.d;
        fucVar.setScalingType(scalingType);
        this.y = vf5Var;
        this.H = td5Var;
        fucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new qe5(this));
        TextureView textureView = pe5Var.e;
        if (textureView != null) {
            fucVar.setBackgroundRenderer(textureView);
            if (!fucVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        fucVar.setAlpha(0.0f);
        addView(pe5Var);
        se5 se5Var = new se5(this, getContext());
        this.b0 = se5Var;
        addView(se5Var);
        tta ttaVar = new tta(vf5Var.getContext());
        this.M = ttaVar;
        ttaVar.setTextSize(13);
        ttaVar.setTextColor(qo2.o(-1, yt7.F3));
        ttaVar.setTypeface(ul.o());
        ttaVar.setFullTextMaxLines(1);
        ttaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(vf5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(ttaVar, n0f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, n0f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(2.0f));
        paint.setColor(svb.x0(null, svb.fh, false));
        frameLayout.setClipChildren(false);
        g99 g99Var = new g99(vf5Var.getContext());
        this.U = g99Var;
        addView(g99Var, n0f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(vf5Var.getContext());
        this.V = imageView;
        addView(imageView, n0f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        imageView.setImageDrawable(vf5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = ul.M(19.0f);
        int o = qo2.o(-1, 100);
        kg0 i0 = svb.i0(M4, M4, M4, M4, 0, o, o);
        iy0 iy0Var = new iy0((byte) 4, vf5Var.getContext(), this);
        this.O = iy0Var;
        iy0Var.setText(fg6.M0(2131742814, null));
        iy0Var.setTextSize(1, 15.0f);
        iy0Var.setTypeface(ul.o());
        iy0Var.setPadding(ul.M(21.0f), 0, ul.M(21.0f), 0);
        iy0Var.setTextColor(-1);
        iy0Var.setBackground(i0);
        iy0Var.setGravity(17);
        iy0Var.setOnClickListener(new qj3(this, (byte) 28));
        addView(iy0Var, n0f.e(-2, 38, 51));
    }

    public static te5 c(ArrayList arrayList, ob5 ob5Var, ae5 ae5Var, yd5 yd5Var, ae5 ae5Var2, re2 re2Var, qe2 qe2Var, td5 td5Var) {
        te5 te5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                te5Var = null;
                break;
            }
            if (re2Var.equals(((te5) arrayList.get(i)).x)) {
                te5Var = (te5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (te5Var == null) {
            te5Var = new te5(ob5Var, qe2Var, td5Var);
        }
        if (ae5Var != null) {
            te5Var.setPrimaryView(ae5Var);
        }
        if (yd5Var != null) {
            te5Var.setSecondaryView(yd5Var);
        }
        if (ae5Var2 != null) {
            te5Var.setTabletGridView(ae5Var2);
        }
        return te5Var;
    }

    @Override // zf5
    public final void a() {
        invalidate();
        k(true);
        se5 se5Var = this.b0;
        if (se5Var.getVisibility() == 0) {
            se5Var.a(true);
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
                re2 re2Var = this.x;
                sharedInstance.removeRemoteSink(re2Var.a, re2Var.b);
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
            re2 re2Var = this.x;
            boolean z = re2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = re2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long C1 = k97.C1(this.x.a.peer);
                re2 re2Var2 = this.x;
                boolean z2 = re2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && re2Var2.b) {
                    imageReceiver.g0(new em7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.L;
                if (C1 > 0) {
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(C1));
                    sr5 l = sr5.l(i, 1, X1);
                    int c = X1 != null ? uc0.c(X1.id) : qo2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{qo2.f(0.2f, c, -16777216), qo2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-C1));
                sr5 a = sr5.a(1, M0);
                int c2 = M0 != null ? uc0.c(M0.id) : qo2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{qo2.f(0.2f, c2, -16777216), qo2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        vf5 vf5Var = this.y;
        pe5 pe5Var = this.a;
        if (z) {
            float y = (pe5Var.getY() + pe5Var.getMeasuredHeight()) - pe5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            g99 g99Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - vf5Var.n);
                g99Var.setAlpha(1.0f - vf5Var.n);
            } else if (this.b || this.r) {
                if (!td5.q5 && !td5.r5) {
                    measuredHeight = ez6.B(1.0f, vf5Var.a0, ul.M(90.0f) * vf5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                g99Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - vf5Var.c);
                g99Var.setAlpha(1.0f - vf5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                g99Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            tta ttaVar = this.M;
            if (z3 || this.r) {
                ttaVar.setFullAlpha(vf5Var.c);
            } else {
                ttaVar.setFullAlpha(0.0f);
            }
            g99Var.setTranslationX(frameLayout.getX());
            g99Var.setTranslationY(measuredHeight - ul.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((pe5Var.getMeasuredWidth() - (pe5Var.P * 2.0f)) - ul.M(32.0f));
                imageView.setTranslationY(measuredHeight - ul.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - vf5Var.c, 1.0f - vf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : ul.M(6.0f) * vf5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            ag5 ag5Var = this.n0;
            if (ag5Var != null) {
                boolean z4 = ag5Var.e;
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
            float f5 = (1.0f - vf5Var.n) * (1.0f - vf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ul.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = ul.P;
                rectF.set(pe5Var.getX() + pe5Var.P, pe5Var.getY() + pe5Var.O, (pe5Var.getX() + pe5Var.getMeasuredWidth()) - pe5Var.P, (pe5Var.getY() + pe5Var.getMeasuredHeight()) - pe5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = pe5Var.b;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / ul.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.p0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        ag5 ag5Var = this.n0;
        if (ag5Var != null) {
            this.H.h4.add(ag5Var);
            this.n0.b();
            ag5 ag5Var2 = this.n0;
            ag5Var2.c = null;
            ag5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        d45 d45Var = new d45((Object) this, (byte) 7);
        sub subVar = this.a.d.c;
        synchronized (subVar.c) {
            try {
                d1 d1Var = subVar.d;
                if (d1Var != null) {
                    d1Var.post(new bnc(subVar, d45Var, (byte) 14));
                }
            } catch (Exception e) {
                if4.g(e, true);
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
        long C1 = k97.C1(this.x.a.peer);
        boolean D = ai3.D(C1);
        int i = uic.t0;
        return D ? ijc.r(qh7.s1(k5.a(i).a).X1(Long.valueOf(C1))) : qh7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public ae5 getPrimaryView() {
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
        ae5 ae5Var = this.c;
        if (ae5Var != null) {
            ae5Var.invalidate();
            td5 td5Var = this.H;
            if (td5Var.I4 == this.c) {
                td5Var.b.invalidate();
            }
        }
        yd5 yd5Var = this.d;
        if (yd5Var != null) {
            yd5Var.invalidate();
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
        ag5 ag5Var;
        boolean z2;
        boolean z3;
        re2 re2Var;
        re2 re2Var2;
        boolean z4;
        int M;
        boolean z5;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        re2 re2Var3;
        boolean z6;
        fuc fucVar;
        boolean E;
        se5 se5Var;
        long C1;
        sr5 a;
        sr5 a2;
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
        re2 re2Var4;
        ae5 ae5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((ae5Var = this.c) != null || this.d != null || this.e != null)) {
            if (ae5Var != null) {
                this.x = ae5Var.getParticipant();
            } else {
                ae5 ae5Var2 = this.e;
                if (ae5Var2 != null) {
                    this.x = ae5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z11 = this.w;
        g99 g99Var = this.U;
        qe2 qe2Var = this.G;
        vf5 vf5Var = this.y;
        String str = null;
        float f = 1.0f;
        pe5 pe5Var = this.a;
        byte b2 = 1;
        byte b3 = 0;
        if (z11) {
            if (!this.b) {
                boolean z12 = VoIPService.getSharedInstance() == null;
                if (!td5.s5 && (re2Var4 = this.x) != null) {
                    z9 = z12;
                    if (this.d == null) {
                        if (qe2.E(re2Var4.a, re2Var4.b, qe2Var)) {
                            z9 = z12;
                            if (!qe2Var.x) {
                                z9 = z12;
                            }
                        }
                    }
                    if (!z9 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                        this.w = false;
                        f();
                        z10 = fma.o() > 0;
                        if (pe5Var.c0 == null || !z9) {
                            if (vf5Var.s) {
                                if (z10) {
                                    vf5Var.removeView(this);
                                }
                                setVisibility(8);
                            } else {
                                we7 we7Var = this.A0;
                                if (we7Var != null) {
                                    ul.r(we7Var);
                                    this.A0 = null;
                                }
                                we7 we7Var2 = new we7((Object) this, z10, (Object) this, (byte) 23);
                                this.A0 = we7Var2;
                                ul.e3(we7Var2);
                            }
                            if (z10) {
                                vf5Var.e(this);
                                e();
                            }
                        } else {
                            if (z10) {
                                vf5Var.e(this);
                            }
                            animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ix((Object) this, (Object) this, z10, (byte) 5)).setDuration(150L).start();
                        }
                        if (this.x.a.self) {
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                re2 re2Var5 = this.x;
                                sharedInstance.removeRemoteSink(re2Var5.a, re2Var5.b);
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
                if (fma.o() > 0) {
                }
                if (pe5Var.c0 == null) {
                }
                if (vf5Var.s) {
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
            ae5 ae5Var3 = this.c;
            if (ae5Var3 != null || this.d != null || this.e != null || this.b) {
                if (ae5Var3 != null) {
                    this.x = ae5Var3.getParticipant();
                } else {
                    yd5 yd5Var = this.d;
                    if (yd5Var != null) {
                        this.x = yd5Var.getVideoParticipant();
                    } else {
                        ae5 ae5Var4 = this.e;
                        if (ae5Var4 != null) {
                            this.x = ae5Var4.getParticipant();
                        }
                    }
                }
                re2 re2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = re2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((qe2Var.x || re2Var6 == qe2Var.z) && qe2.E(groupCallParticipant, re2Var6.b, qe2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    re2 re2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(re2Var7.a, re2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        re2 re2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(re2Var8.a, re2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                td5 td5Var = this.H;
                if (td5Var.h4.size() > 0) {
                    ag5Var = (ag5) xg4.l(1, td5Var.h4);
                    this.n0 = ag5Var;
                } else {
                    ag5Var = new ag5();
                    this.n0 = ag5Var;
                }
                ag5Var.g = this;
                ag5Var.c = g99Var;
                ag5Var.c(false);
                k(false);
                we7 we7Var3 = this.A0;
                if (we7Var3 != null) {
                    ul.r(we7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    vf5Var.addView(this, n0f.e(46, 46, 51));
                    vf5Var.I.add(this);
                    long C12 = k97.C1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = vf5Var.x;
                    longSparseIntArray.put(C12, longSparseIntArray.get(C12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (pe5Var.c0 != null || this.d == null || this.c != null || pe5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new re5(this, b3)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                re2Var = this.x;
                re2Var2 = qe2Var.z;
                byte b4 = 4;
                tta ttaVar = this.M;
                if (re2Var != re2Var2) {
                    if (ttaVar.getVisibility() != 4) {
                        ttaVar.setVisibility(4);
                        g99Var.setVisibility(4);
                    }
                } else if (ttaVar.getVisibility() != 0) {
                    ttaVar.setVisibility(0);
                    g99Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    boolean z14 = td5.r5 && (!vf5Var.b || (this.d == null && this.c == null));
                    if (this.b) {
                        z5 = false;
                        i = 0;
                    } else {
                        yd5 yd5Var2 = this.d;
                        if (yd5Var2 == null || this.c != null || vf5Var.b) {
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
                                        pe5Var.requestLayout();
                                    } else {
                                        pe5Var.a();
                                        this.s = true;
                                    }
                                    ul.e3(new dd5(this, b4));
                                    vf5Var.requestLayout();
                                    invalidate();
                                }
                                re2Var3 = this.x;
                                if (re2Var3.a.self || re2Var3.b || VoIPService.getSharedInstance() == null) {
                                    fuc fucVar2 = pe5Var.d;
                                    fuc fucVar3 = pe5Var.d;
                                    fucVar2.setMirror(false);
                                    fucVar3.setRotateTextureWithScreen(true);
                                    fucVar3.setUseCameraRotation(false);
                                } else {
                                    fuc fucVar4 = pe5Var.d;
                                    fuc fucVar5 = pe5Var.d;
                                    fucVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                    fucVar5.setRotateTextureWithScreen(true);
                                    fucVar5.setUseCameraRotation(true);
                                }
                                z6 = pe5Var.a;
                                fucVar = pe5Var.d;
                                if (!z6) {
                                    ((WindowManager) pe5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                }
                                if (this.x.a.self) {
                                    fucVar.setMaxTextureSize(0);
                                } else {
                                    fucVar.setMaxTextureSize(720);
                                }
                                re2 re2Var9 = this.x;
                                E = qe2.E(re2Var9.a, re2Var9.b, qe2Var);
                                se5Var = this.b0;
                                if (E || !(qe2Var.x || this.x == qe2Var.z)) {
                                    ImageReceiver imageReceiver = se5Var.a;
                                    uc0 uc0Var = se5Var.c;
                                    imageReceiver.d = i2;
                                    C1 = k97.C1(this.x.a.peer);
                                    if (ai3.D(C1)) {
                                        TLRPC.Chat M0 = qh7.s1(k5.a(uic.t0).a).M0(Long.valueOf(-C1));
                                        uc0Var.p(M0);
                                        a = sr5.a(0, M0);
                                        a2 = sr5.a(1, M0);
                                        chat = M0;
                                    } else {
                                        TLRPC.User X1 = qh7.s1(k5.a(i2).a).X1(Long.valueOf(C1));
                                        uc0Var.q(X1);
                                        a = sr5.l(i2, 0, X1);
                                        a2 = sr5.l(i2, 1, X1);
                                        chat = X1;
                                    }
                                    TLRPC.Chat chat2 = chat;
                                    sr5 sr5Var = a;
                                    se5Var.a.d0(sr5Var, null, (a2 != null || (y = rr5.z().y(a2.f)) == null) ? uc0Var : y, null, chat2, 0);
                                    se5Var.b.d0(sr5Var, "50_50_b", new ColorDrawable(svb.x0(null, svb.ih, false)), null, chat2, 0);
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
                                        se5Var.setVisibility(z16 ? 8 : 0);
                                        se5Var.setAlpha(this.a0);
                                        pe5Var.invalidate();
                                    } else {
                                        if (z16 || se5Var.getVisibility() == 0) {
                                            b = 0;
                                        } else {
                                            b = 0;
                                            se5Var.setVisibility(0);
                                            se5Var.setAlpha(0.0f);
                                        }
                                        float f2 = this.a0;
                                        float f3 = this.W ? 0.0f : 1.0f;
                                        float[] fArr = new float[2];
                                        fArr[b] = f2;
                                        fArr[1] = f3;
                                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                                        this.c0 = ofFloat;
                                        ofFloat.addUpdateListener(new oe5(this, b));
                                        this.c0.addListener(new re5(this, b2));
                                        this.c0.start();
                                    }
                                    if (this.W) {
                                        se5Var.a(false);
                                    }
                                }
                                if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().setLocalSink(fucVar, this.x.b);
                                }
                                ag5 ag5Var2 = this.n0;
                                ag5Var2.h = this.x.a;
                                ag5Var2.c(z3);
                                if (se5Var.getVisibility() == 0) {
                                    se5Var.a(true);
                                }
                                re2 re2Var10 = this.x;
                                boolean z17 = re2Var10.b;
                                TLRPC.GroupCallParticipant groupCallParticipant2 = re2Var10.a;
                                z8 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                if (this.s0 != z8) {
                                    this.s0 = z8;
                                    fucVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                    pe5Var.invalidate();
                                }
                                if (td5.s5 && this.W) {
                                    if (!fucVar.c.P) {
                                        d();
                                    }
                                    if (this.x.a.self) {
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService.getSharedInstance().setLocalSink(fucVar, this.x.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                        re2 re2Var11 = this.x;
                                        str = null;
                                        sharedInstance4.addRemoteSink(re2Var11.a, re2Var11.b, fucVar, null);
                                        VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                        re2 re2Var12 = this.x;
                                        sharedInstance5.addRemoteSink(re2Var12.a, re2Var12.b, fucVar, null);
                                    }
                                    str = null;
                                } else {
                                    if (this.x.a.self) {
                                        str = null;
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                            re2 re2Var13 = this.x;
                                            sharedInstance6.removeRemoteSink(re2Var13.a, re2Var13.b);
                                            VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                            re2 re2Var14 = this.x;
                                            sharedInstance7.removeRemoteSink(re2Var14.a, re2Var14.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        str = null;
                                        VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                    } else {
                                        str = null;
                                    }
                                    if (td5.s5 && fucVar.c.P) {
                                        f();
                                        sub subVar = fucVar.c;
                                        subVar.a = false;
                                        subVar.P = false;
                                        fucVar.setAlpha(0.0f);
                                        pe5Var.e.setAlpha(0.0f);
                                    }
                                }
                                k(true);
                            } else {
                                if (yd5Var2 == null || this.c != null) {
                                    ae5 ae5Var5 = this.e;
                                    if (ae5Var5 == null || !z14) {
                                        ae5 ae5Var6 = this.c;
                                        if ((ae5Var6 == null || yd5Var2 != null) && this.n) {
                                            if (ae5Var6 != null) {
                                                M = ul.M(80.0f);
                                            }
                                        } else if (ae5Var6 != null) {
                                            f = ae5Var6.a;
                                            z5 = true;
                                            i = 0;
                                        } else {
                                            M = ul.M(46.0f);
                                        }
                                    } else {
                                        float f4 = ae5Var5.a;
                                        i = ae5Var5.b.e.size();
                                        z5 = true;
                                        f = f4;
                                    }
                                } else {
                                    M = ul.M(80.0f);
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
                                    ul.e3(new dd5(this, b4));
                                    vf5Var.requestLayout();
                                    invalidate();
                                }
                                re2Var3 = this.x;
                                if (re2Var3.a.self) {
                                }
                                fuc fucVar22 = pe5Var.d;
                                fuc fucVar32 = pe5Var.d;
                                fucVar22.setMirror(false);
                                fucVar32.setRotateTextureWithScreen(true);
                                fucVar32.setUseCameraRotation(false);
                                z6 = pe5Var.a;
                                fucVar = pe5Var.d;
                                if (!z6) {
                                }
                                if (this.x.a.self) {
                                }
                                re2 re2Var92 = this.x;
                                E = qe2.E(re2Var92.a, re2Var92.b, qe2Var);
                                se5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = se5Var.a;
                                uc0 uc0Var2 = se5Var.c;
                                imageReceiver2.d = i2;
                                C1 = k97.C1(this.x.a.peer);
                                if (ai3.D(C1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                sr5 sr5Var2 = a;
                                se5Var.a.d0(sr5Var2, null, (a2 != null || (y = rr5.z().y(a2.f)) == null) ? uc0Var2 : y, null, chat22, 0);
                                se5Var.b.d0(sr5Var2, "50_50_b", new ColorDrawable(svb.x0(null, svb.ih, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(fucVar, this.x.b);
                                }
                                ag5 ag5Var22 = this.n0;
                                ag5Var22.h = this.x.a;
                                ag5Var22.c(z3);
                                if (se5Var.getVisibility() == 0) {
                                }
                                re2 re2Var102 = this.x;
                                boolean z172 = re2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = re2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z8) {
                                }
                                if (td5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (td5.s5) {
                                    f();
                                    sub subVar2 = fucVar.c;
                                    subVar2.a = false;
                                    subVar2.P = false;
                                    fucVar.setAlpha(0.0f);
                                    pe5Var.e.setAlpha(0.0f);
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
                        re2Var3 = this.x;
                        if (re2Var3.a.self) {
                        }
                        fuc fucVar222 = pe5Var.d;
                        fuc fucVar322 = pe5Var.d;
                        fucVar222.setMirror(false);
                        fucVar322.setRotateTextureWithScreen(true);
                        fucVar322.setUseCameraRotation(false);
                        z6 = pe5Var.a;
                        fucVar = pe5Var.d;
                        if (!z6) {
                        }
                        if (this.x.a.self) {
                        }
                        re2 re2Var922 = this.x;
                        E = qe2.E(re2Var922.a, re2Var922.b, qe2Var);
                        se5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = se5Var.a;
                        uc0 uc0Var22 = se5Var.c;
                        imageReceiver22.d = i2;
                        C1 = k97.C1(this.x.a.peer);
                        if (ai3.D(C1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        sr5 sr5Var22 = a;
                        se5Var.a.d0(sr5Var22, null, (a2 != null || (y = rr5.z().y(a2.f)) == null) ? uc0Var22 : y, null, chat222, 0);
                        se5Var.b.d0(sr5Var22, "50_50_b", new ColorDrawable(svb.x0(null, svb.ih, false)), null, chat222, 0);
                        z7 = false;
                        if (z3) {
                        }
                        if (z7 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        ag5 ag5Var222 = this.n0;
                        ag5Var222.h = this.x.a;
                        ag5Var222.c(z3);
                        if (se5Var.getVisibility() == 0) {
                        }
                        re2 re2Var1022 = this.x;
                        boolean z1722 = re2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = re2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z8) {
                        }
                        if (td5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (td5.s5) {
                        }
                        k(true);
                    }
                    M = -1;
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                    if (M != 0) {
                    }
                    re2Var3 = this.x;
                    if (re2Var3.a.self) {
                    }
                    fuc fucVar2222 = pe5Var.d;
                    fuc fucVar3222 = pe5Var.d;
                    fucVar2222.setMirror(false);
                    fucVar3222.setRotateTextureWithScreen(true);
                    fucVar3222.setUseCameraRotation(false);
                    z6 = pe5Var.a;
                    fucVar = pe5Var.d;
                    if (!z6) {
                    }
                    if (this.x.a.self) {
                    }
                    re2 re2Var9222 = this.x;
                    E = qe2.E(re2Var9222.a, re2Var9222.b, qe2Var);
                    se5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = se5Var.a;
                    uc0 uc0Var222 = se5Var.c;
                    imageReceiver222.d = i2;
                    C1 = k97.C1(this.x.a.peer);
                    if (ai3.D(C1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    sr5 sr5Var222 = a;
                    se5Var.a.d0(sr5Var222, null, (a2 != null || (y = rr5.z().y(a2.f)) == null) ? uc0Var222 : y, null, chat2222, 0);
                    se5Var.b.d0(sr5Var222, "50_50_b", new ColorDrawable(svb.x0(null, svb.ih, false)), null, chat2222, 0);
                    z7 = false;
                    if (z3) {
                    }
                    if (z7 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    ag5 ag5Var2222 = this.n0;
                    ag5Var2222.h = this.x.a;
                    ag5Var2222.c(z3);
                    if (se5Var.getVisibility() == 0) {
                    }
                    re2 re2Var10222 = this.x;
                    boolean z17222 = re2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = re2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z8) {
                    }
                    if (td5.s5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (td5.s5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long C13 = k97.C1(this.x.a.peer);
                if (ai3.D(C13)) {
                    str = ijc.r(qh7.s1(k5.a(i2).a).X1(Long.valueOf(C13)));
                } else {
                    TLRPC.Chat M02 = qh7.s1(k5.a(i2).a).M0(Long.valueOf(-C13));
                    if (M02 != null) {
                        str = M02.title;
                    }
                }
                ttaVar.l(str, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        re2Var = this.x;
        re2Var2 = qe2Var.z;
        byte b42 = 4;
        tta ttaVar2 = this.M;
        if (re2Var != re2Var2) {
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
        int x0;
        int i;
        int x02;
        ag5 ag5Var = this.n0;
        if (ag5Var == null) {
            return;
        }
        if (ag5Var.k) {
            x02 = svb.x0(null, svb.hh, false);
        } else {
            if (!ag5Var.e) {
                x0 = svb.x0(null, svb.fh, false);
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
                    this.D0 = x0;
                    this.T.setColor(x0);
                    return;
                }
                int i2 = this.B0;
                int i3 = this.D0;
                this.C0 = i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.E0 = ofFloat;
                ofFloat.addUpdateListener(new xd5(this, i2, i, i3, x0, (byte) 1));
                this.E0.addListener(new px0(this, i, x0, (byte) 2));
                this.E0.start();
                return;
            }
            x02 = svb.x0(null, svb.fh, false);
        }
        i = x02;
        x0 = i;
        if (this.C0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - ul.M(6.0f);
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
        ae5 ae5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = td5.q5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = ul.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        g99 g99Var = this.U;
        tta ttaVar = this.M;
        if (z3) {
            ttaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            g99Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            ttaVar.animate().cancel();
            ttaVar.setScaleX(1.0f);
            ttaVar.setScaleY(1.0f);
            g99Var.animate().cancel();
            g99Var.setScaleX(1.0f);
            g99Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (td5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - ul.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - ul.M(4.0f), TLObject.FLAG_30));
            } else if (td5.q5) {
                super.onMeasure(er8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - ul.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (ul.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!td5.r5 || this.e == null) && !td5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - ul.M(344.0f);
            } else if (td5.r5) {
                M = ul.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (ul.M(14.0f) << 1)) + (td5.q5 ? -ul.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                ae5Var = this.e;
                if (ae5Var == null) {
                    f = ae5Var.getItemHeight() - ul.M(4.0f);
                    M2 = ul.M(4.0f);
                } else {
                    if (td5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (td5.q5 ? 3 : 2);
                    }
                    M2 = ul.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.V.getVisibility() != 0 ? f3 - ul.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.J / i4) * size;
            ae5Var = this.e;
            if (ae5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(120.0f), 0, qo2.o(-16777216, yt7.E1), Shader.TileMode.CLAMP));
        }
        ttaVar.setPivotX(0.0f);
        ttaVar.setPivotY(ttaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        se5 se5Var = this.b0;
        se5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        se5Var.r = f;
        se5Var.s = (f - se5Var.n) / 200.0f;
    }

    public void setPrimaryView(ae5 ae5Var) {
        if (this.c != ae5Var) {
            this.c = ae5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(yd5 yd5Var) {
        if (this.d != yd5Var) {
            this.d = yd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(ae5 ae5Var) {
        if (this.e != ae5Var) {
            this.e = ae5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
