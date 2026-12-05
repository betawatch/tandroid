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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ne5 extends FrameLayout implements tf5 {
    public re7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final le2 G;
    public int G0;
    public final nd5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final gta M;
    public int N;
    public final dy0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final x89 U;
    public final ImageView V;
    public boolean W;
    public final je5 a;
    public float a0;
    public boolean b;
    public final me5 b0;
    public ud5 c;
    public ValueAnimator c0;
    public sd5 d;
    public boolean d0;
    public ud5 e;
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
    public uf5 n0;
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
    public final pf5 y;
    public boolean y0;
    public final Rect z0;

    public ne5(pf5 pf5Var, le2 le2Var, nd5 nd5Var) {
        super(pf5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = le2Var;
        int i = nd5Var.a;
        this.L = i;
        b63 b63Var = new b63(pf5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = b63Var;
        b63Var.a(true, false);
        float f = -pl.M(4.0f);
        float M = pl.M(6.0f);
        float M2 = pl.M(6.0f);
        b63Var.i = f;
        b63Var.j = M;
        b63Var.k = M2;
        b63Var.invalidateSelf();
        float O = pl.O(3.4f);
        b63Var.c.setStrokeWidth(O);
        b63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = pf5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(pl.o());
        textPaint2.setTextSize(pl.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = ag6.M0(2131742817, null);
        String M02 = ag6.M0(2131742814, null);
        int M3 = pl.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(ag6.a0("VoipVideoNotAvailable", null, 2131742819, ag6.G(kh7.s1(i).n4.X0.f(), "Participants", new Object[0])), textPaint, pl.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = ag6.M0(2131742815, null);
        je5 je5Var = new je5(this, pf5Var.getContext(), le2Var, pf5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, nd5Var, M0, textPaint.measureText(M0));
        this.a = je5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ytc ytcVar = je5Var.d;
        ytcVar.setScalingType(scalingType);
        this.y = pf5Var;
        this.H = nd5Var;
        ytcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ke5(this));
        TextureView textureView = je5Var.e;
        if (textureView != null) {
            ytcVar.setBackgroundRenderer(textureView);
            if (!ytcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        ytcVar.setAlpha(0.0f);
        addView(je5Var);
        me5 me5Var = new me5(this, getContext());
        this.b0 = me5Var;
        addView(me5Var);
        gta gtaVar = new gta(pf5Var.getContext());
        this.M = gtaVar;
        gtaVar.setTextSize(13);
        gtaVar.setTextColor(mo2.o(-1, rt7.F3));
        gtaVar.setTypeface(pl.o());
        gtaVar.setFullTextMaxLines(1);
        gtaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(pf5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(gtaVar, j0f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, j0f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setColor(lvb.w0(null, lvb.hh, false));
        frameLayout.setClipChildren(false);
        x89 x89Var = new x89(pf5Var.getContext());
        this.U = x89Var;
        addView(x89Var, j0f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(pf5Var.getContext());
        this.V = imageView;
        addView(imageView, j0f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        imageView.setImageDrawable(pf5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = pl.M(19.0f);
        int o = mo2.o(-1, 100);
        fg0 i0 = lvb.i0(M4, M4, M4, M4, 0, o, o);
        dy0 dy0Var = new dy0((byte) 4, pf5Var.getContext(), this);
        this.O = dy0Var;
        dy0Var.setText(ag6.M0(2131742813, null));
        dy0Var.setTextSize(1, 15.0f);
        dy0Var.setTypeface(pl.o());
        dy0Var.setPadding(pl.M(21.0f), 0, pl.M(21.0f), 0);
        dy0Var.setTextColor(-1);
        dy0Var.setBackground(i0);
        dy0Var.setGravity(17);
        dy0Var.setOnClickListener(new kj3(this, (byte) 28));
        addView(dy0Var, j0f.e(-2, 38, 51));
    }

    public static ne5 c(ArrayList arrayList, ib5 ib5Var, ud5 ud5Var, sd5 sd5Var, ud5 ud5Var2, me2 me2Var, le2 le2Var, nd5 nd5Var) {
        ne5 ne5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                ne5Var = null;
                break;
            }
            if (me2Var.equals(((ne5) arrayList.get(i)).x)) {
                ne5Var = (ne5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (ne5Var == null) {
            ne5Var = new ne5(ib5Var, le2Var, nd5Var);
        }
        if (ud5Var != null) {
            ne5Var.setPrimaryView(ud5Var);
        }
        if (sd5Var != null) {
            ne5Var.setSecondaryView(sd5Var);
        }
        if (ud5Var2 != null) {
            ne5Var.setTabletGridView(ud5Var2);
        }
        return ne5Var;
    }

    @Override // tf5
    public final void a() {
        invalidate();
        k(true);
        me5 me5Var = this.b0;
        if (me5Var.getVisibility() == 0) {
            me5Var.a(true);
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
                long C1 = e97.C1(this.x.a.peer);
                me2 me2Var2 = this.x;
                boolean z2 = me2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && me2Var2.b) {
                    imageReceiver.g0(new yl7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.L;
                if (C1 > 0) {
                    TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(C1));
                    lr5 l = lr5.l(i, 1, X1);
                    int c = X1 != null ? pc0.c(X1.id) : mo2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, c, -16777216), mo2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-C1));
                lr5 a = lr5.a(1, M0);
                int c2 = M0 != null ? pc0.c(M0.id) : mo2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, c2, -16777216), mo2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        pf5 pf5Var = this.y;
        je5 je5Var = this.a;
        if (z) {
            float y = (je5Var.getY() + je5Var.getMeasuredHeight()) - je5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            x89 x89Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - pf5Var.n);
                x89Var.setAlpha(1.0f - pf5Var.n);
            } else if (this.b || this.r) {
                if (!nd5.q5 && !nd5.r5) {
                    measuredHeight = wx6.B(1.0f, pf5Var.a0, pl.M(90.0f) * pf5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                x89Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - pf5Var.c);
                x89Var.setAlpha(1.0f - pf5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                x89Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            gta gtaVar = this.M;
            if (z3 || this.r) {
                gtaVar.setFullAlpha(pf5Var.c);
            } else {
                gtaVar.setFullAlpha(0.0f);
            }
            x89Var.setTranslationX(frameLayout.getX());
            x89Var.setTranslationY(measuredHeight - pl.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((je5Var.getMeasuredWidth() - (je5Var.P * 2.0f)) - pl.M(32.0f));
                imageView.setTranslationY(measuredHeight - pl.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - pf5Var.c, 1.0f - pf5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : pl.M(6.0f) * pf5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            uf5 uf5Var = this.n0;
            if (uf5Var != null) {
                boolean z4 = uf5Var.e;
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
            float f5 = (1.0f - pf5Var.n) * (1.0f - pf5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / pl.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = pl.P;
                rectF.set(je5Var.getX() + je5Var.P, je5Var.getY() + je5Var.O, (je5Var.getX() + je5Var.getMeasuredWidth()) - je5Var.P, (je5Var.getY() + je5Var.getMeasuredHeight()) - je5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = je5Var.b;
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
        uf5 uf5Var = this.n0;
        if (uf5Var != null) {
            this.H.h4.add(uf5Var);
            this.n0.b();
            uf5 uf5Var2 = this.n0;
            uf5Var2.c = null;
            uf5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        x35 x35Var = new x35((Object) this, (byte) 7);
        lub lubVar = this.a.d.c;
        synchronized (lubVar.c) {
            try {
                d1 d1Var = lubVar.d;
                if (d1Var != null) {
                    d1Var.post(new umc(lubVar, x35Var, (byte) 14));
                }
            } catch (Exception e) {
                ef4.g(e, true);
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
        long C1 = e97.C1(this.x.a.peer);
        boolean D = uh3.D(C1);
        int i = nic.t0;
        return D ? bjc.r(kh7.s1(k5.a(i).a).X1(Long.valueOf(C1))) : kh7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public ud5 getPrimaryView() {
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
        ud5 ud5Var = this.c;
        if (ud5Var != null) {
            ud5Var.invalidate();
            nd5 nd5Var = this.H;
            if (nd5Var.I4 == this.c) {
                nd5Var.b.invalidate();
            }
        }
        sd5 sd5Var = this.d;
        if (sd5Var != null) {
            sd5Var.invalidate();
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
        uf5 uf5Var;
        boolean z2;
        boolean z3;
        me2 me2Var;
        me2 me2Var2;
        boolean z4;
        int M;
        boolean z5;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        me2 me2Var3;
        boolean z6;
        ytc ytcVar;
        boolean E;
        me5 me5Var;
        long C1;
        lr5 a;
        lr5 a2;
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
        me2 me2Var4;
        ud5 ud5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((ud5Var = this.c) != null || this.d != null || this.e != null)) {
            if (ud5Var != null) {
                this.x = ud5Var.getParticipant();
            } else {
                ud5 ud5Var2 = this.e;
                if (ud5Var2 != null) {
                    this.x = ud5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z11 = this.w;
        x89 x89Var = this.U;
        le2 le2Var = this.G;
        pf5 pf5Var = this.y;
        String str = null;
        float f = 1.0f;
        je5 je5Var = this.a;
        byte b2 = 1;
        byte b3 = 0;
        if (z11) {
            if (!this.b) {
                boolean z12 = VoIPService.getSharedInstance() == null;
                if (!nd5.s5 && (me2Var4 = this.x) != null) {
                    z9 = z12;
                    if (this.d == null) {
                        if (le2.E(me2Var4.a, me2Var4.b, le2Var)) {
                            z9 = z12;
                            if (!le2Var.x) {
                                z9 = z12;
                            }
                        }
                    }
                    if (!z9 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                        this.w = false;
                        f();
                        z10 = tla.o() > 0;
                        if (je5Var.c0 == null || !z9) {
                            if (pf5Var.s) {
                                if (z10) {
                                    pf5Var.removeView(this);
                                }
                                setVisibility(8);
                            } else {
                                re7 re7Var = this.A0;
                                if (re7Var != null) {
                                    pl.r(re7Var);
                                    this.A0 = null;
                                }
                                re7 re7Var2 = new re7((Object) this, z10, (Object) this, (byte) 23);
                                this.A0 = re7Var2;
                                pl.e3(re7Var2);
                            }
                            if (z10) {
                                pf5Var.e(this);
                                e();
                            }
                        } else {
                            if (z10) {
                                pf5Var.e(this);
                            }
                            animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new dx((Object) this, (Object) this, z10, (byte) 5)).setDuration(150L).start();
                        }
                        if (this.x.a.self) {
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                me2 me2Var5 = this.x;
                                sharedInstance.removeRemoteSink(me2Var5.a, me2Var5.b);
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
                if (tla.o() > 0) {
                }
                if (je5Var.c0 == null) {
                }
                if (pf5Var.s) {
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
            ud5 ud5Var3 = this.c;
            if (ud5Var3 != null || this.d != null || this.e != null || this.b) {
                if (ud5Var3 != null) {
                    this.x = ud5Var3.getParticipant();
                } else {
                    sd5 sd5Var = this.d;
                    if (sd5Var != null) {
                        this.x = sd5Var.getVideoParticipant();
                    } else {
                        ud5 ud5Var4 = this.e;
                        if (ud5Var4 != null) {
                            this.x = ud5Var4.getParticipant();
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
                nd5 nd5Var = this.H;
                if (nd5Var.h4.size() > 0) {
                    uf5Var = (uf5) tg4.m(1, nd5Var.h4);
                    this.n0 = uf5Var;
                } else {
                    uf5Var = new uf5();
                    this.n0 = uf5Var;
                }
                uf5Var.g = this;
                uf5Var.c = x89Var;
                uf5Var.c(false);
                k(false);
                re7 re7Var3 = this.A0;
                if (re7Var3 != null) {
                    pl.r(re7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    pf5Var.addView(this, j0f.e(46, 46, 51));
                    pf5Var.I.add(this);
                    long C12 = e97.C1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = pf5Var.x;
                    longSparseIntArray.put(C12, longSparseIntArray.get(C12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (je5Var.c0 != null || this.d == null || this.c != null || je5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new le5(this, b3)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                me2Var = this.x;
                me2Var2 = le2Var.z;
                byte b4 = 4;
                gta gtaVar = this.M;
                if (me2Var != me2Var2) {
                    if (gtaVar.getVisibility() != 4) {
                        gtaVar.setVisibility(4);
                        x89Var.setVisibility(4);
                    }
                } else if (gtaVar.getVisibility() != 0) {
                    gtaVar.setVisibility(0);
                    x89Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    boolean z14 = nd5.r5 && (!pf5Var.b || (this.d == null && this.c == null));
                    if (this.b) {
                        z5 = false;
                        i = 0;
                    } else {
                        sd5 sd5Var2 = this.d;
                        if (sd5Var2 == null || this.c != null || pf5Var.b) {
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
                                        je5Var.requestLayout();
                                    } else {
                                        je5Var.a();
                                        this.s = true;
                                    }
                                    pl.e3(new xc5(this, b4));
                                    pf5Var.requestLayout();
                                    invalidate();
                                }
                                me2Var3 = this.x;
                                if (me2Var3.a.self || me2Var3.b || VoIPService.getSharedInstance() == null) {
                                    ytc ytcVar2 = je5Var.d;
                                    ytc ytcVar3 = je5Var.d;
                                    ytcVar2.setMirror(false);
                                    ytcVar3.setRotateTextureWithScreen(true);
                                    ytcVar3.setUseCameraRotation(false);
                                } else {
                                    ytc ytcVar4 = je5Var.d;
                                    ytc ytcVar5 = je5Var.d;
                                    ytcVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                    ytcVar5.setRotateTextureWithScreen(true);
                                    ytcVar5.setUseCameraRotation(true);
                                }
                                z6 = je5Var.a;
                                ytcVar = je5Var.d;
                                if (!z6) {
                                    ((WindowManager) je5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                }
                                if (this.x.a.self) {
                                    ytcVar.setMaxTextureSize(0);
                                } else {
                                    ytcVar.setMaxTextureSize(720);
                                }
                                me2 me2Var9 = this.x;
                                E = le2.E(me2Var9.a, me2Var9.b, le2Var);
                                me5Var = this.b0;
                                if (E || !(le2Var.x || this.x == le2Var.z)) {
                                    ImageReceiver imageReceiver = me5Var.a;
                                    pc0 pc0Var = me5Var.c;
                                    imageReceiver.d = i2;
                                    C1 = e97.C1(this.x.a.peer);
                                    if (uh3.D(C1)) {
                                        TLRPC.Chat M0 = kh7.s1(k5.a(nic.t0).a).M0(Long.valueOf(-C1));
                                        pc0Var.p(M0);
                                        a = lr5.a(0, M0);
                                        a2 = lr5.a(1, M0);
                                        chat = M0;
                                    } else {
                                        TLRPC.User X1 = kh7.s1(k5.a(i2).a).X1(Long.valueOf(C1));
                                        pc0Var.q(X1);
                                        a = lr5.l(i2, 0, X1);
                                        a2 = lr5.l(i2, 1, X1);
                                        chat = X1;
                                    }
                                    TLRPC.Chat chat2 = chat;
                                    lr5 lr5Var = a;
                                    me5Var.a.d0(lr5Var, null, (a2 != null || (y = kr5.z().y(a2.f)) == null) ? pc0Var : y, null, chat2, 0);
                                    me5Var.b.d0(lr5Var, "50_50_b", new ColorDrawable(lvb.w0(null, lvb.kh, false)), null, chat2, 0);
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
                                        me5Var.setVisibility(z16 ? 8 : 0);
                                        me5Var.setAlpha(this.a0);
                                        je5Var.invalidate();
                                    } else {
                                        if (z16 || me5Var.getVisibility() == 0) {
                                            b = 0;
                                        } else {
                                            b = 0;
                                            me5Var.setVisibility(0);
                                            me5Var.setAlpha(0.0f);
                                        }
                                        float f2 = this.a0;
                                        float f3 = this.W ? 0.0f : 1.0f;
                                        float[] fArr = new float[2];
                                        fArr[b] = f2;
                                        fArr[1] = f3;
                                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                                        this.c0 = ofFloat;
                                        ofFloat.addUpdateListener(new ie5(this, b));
                                        this.c0.addListener(new le5(this, b2));
                                        this.c0.start();
                                    }
                                    if (this.W) {
                                        me5Var.a(false);
                                    }
                                }
                                if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().setLocalSink(ytcVar, this.x.b);
                                }
                                uf5 uf5Var2 = this.n0;
                                uf5Var2.h = this.x.a;
                                uf5Var2.c(z3);
                                if (me5Var.getVisibility() == 0) {
                                    me5Var.a(true);
                                }
                                me2 me2Var10 = this.x;
                                boolean z17 = me2Var10.b;
                                TLRPC.GroupCallParticipant groupCallParticipant2 = me2Var10.a;
                                z8 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                if (this.s0 != z8) {
                                    this.s0 = z8;
                                    ytcVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                    je5Var.invalidate();
                                }
                                if (nd5.s5 && this.W) {
                                    if (!ytcVar.c.P) {
                                        d();
                                    }
                                    if (this.x.a.self) {
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService.getSharedInstance().setLocalSink(ytcVar, this.x.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                        me2 me2Var11 = this.x;
                                        str = null;
                                        sharedInstance4.addRemoteSink(me2Var11.a, me2Var11.b, ytcVar, null);
                                        VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                        me2 me2Var12 = this.x;
                                        sharedInstance5.addRemoteSink(me2Var12.a, me2Var12.b, ytcVar, null);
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
                                    if (nd5.s5 && ytcVar.c.P) {
                                        f();
                                        lub lubVar = ytcVar.c;
                                        lubVar.a = false;
                                        lubVar.P = false;
                                        ytcVar.setAlpha(0.0f);
                                        je5Var.e.setAlpha(0.0f);
                                    }
                                }
                                k(true);
                            } else {
                                if (sd5Var2 == null || this.c != null) {
                                    ud5 ud5Var5 = this.e;
                                    if (ud5Var5 == null || !z14) {
                                        ud5 ud5Var6 = this.c;
                                        if ((ud5Var6 == null || sd5Var2 != null) && this.n) {
                                            if (ud5Var6 != null) {
                                                M = pl.M(80.0f);
                                            }
                                        } else if (ud5Var6 != null) {
                                            f = ud5Var6.a;
                                            z5 = true;
                                            i = 0;
                                        } else {
                                            M = pl.M(46.0f);
                                        }
                                    } else {
                                        float f4 = ud5Var5.a;
                                        i = ud5Var5.b.e.size();
                                        z5 = true;
                                        f = f4;
                                    }
                                } else {
                                    M = pl.M(80.0f);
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
                                    pl.e3(new xc5(this, b4));
                                    pf5Var.requestLayout();
                                    invalidate();
                                }
                                me2Var3 = this.x;
                                if (me2Var3.a.self) {
                                }
                                ytc ytcVar22 = je5Var.d;
                                ytc ytcVar32 = je5Var.d;
                                ytcVar22.setMirror(false);
                                ytcVar32.setRotateTextureWithScreen(true);
                                ytcVar32.setUseCameraRotation(false);
                                z6 = je5Var.a;
                                ytcVar = je5Var.d;
                                if (!z6) {
                                }
                                if (this.x.a.self) {
                                }
                                me2 me2Var92 = this.x;
                                E = le2.E(me2Var92.a, me2Var92.b, le2Var);
                                me5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = me5Var.a;
                                pc0 pc0Var2 = me5Var.c;
                                imageReceiver2.d = i2;
                                C1 = e97.C1(this.x.a.peer);
                                if (uh3.D(C1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                lr5 lr5Var2 = a;
                                me5Var.a.d0(lr5Var2, null, (a2 != null || (y = kr5.z().y(a2.f)) == null) ? pc0Var2 : y, null, chat22, 0);
                                me5Var.b.d0(lr5Var2, "50_50_b", new ColorDrawable(lvb.w0(null, lvb.kh, false)), null, chat22, 0);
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
                                    VoIPService.getSharedInstance().setLocalSink(ytcVar, this.x.b);
                                }
                                uf5 uf5Var22 = this.n0;
                                uf5Var22.h = this.x.a;
                                uf5Var22.c(z3);
                                if (me5Var.getVisibility() == 0) {
                                }
                                me2 me2Var102 = this.x;
                                boolean z172 = me2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = me2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z8) {
                                }
                                if (nd5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (nd5.s5) {
                                    f();
                                    lub lubVar2 = ytcVar.c;
                                    lubVar2.a = false;
                                    lubVar2.P = false;
                                    ytcVar.setAlpha(0.0f);
                                    je5Var.e.setAlpha(0.0f);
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
                        me2Var3 = this.x;
                        if (me2Var3.a.self) {
                        }
                        ytc ytcVar222 = je5Var.d;
                        ytc ytcVar322 = je5Var.d;
                        ytcVar222.setMirror(false);
                        ytcVar322.setRotateTextureWithScreen(true);
                        ytcVar322.setUseCameraRotation(false);
                        z6 = je5Var.a;
                        ytcVar = je5Var.d;
                        if (!z6) {
                        }
                        if (this.x.a.self) {
                        }
                        me2 me2Var922 = this.x;
                        E = le2.E(me2Var922.a, me2Var922.b, le2Var);
                        me5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = me5Var.a;
                        pc0 pc0Var22 = me5Var.c;
                        imageReceiver22.d = i2;
                        C1 = e97.C1(this.x.a.peer);
                        if (uh3.D(C1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        lr5 lr5Var22 = a;
                        me5Var.a.d0(lr5Var22, null, (a2 != null || (y = kr5.z().y(a2.f)) == null) ? pc0Var22 : y, null, chat222, 0);
                        me5Var.b.d0(lr5Var22, "50_50_b", new ColorDrawable(lvb.w0(null, lvb.kh, false)), null, chat222, 0);
                        z7 = false;
                        if (z3) {
                        }
                        if (z7 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        uf5 uf5Var222 = this.n0;
                        uf5Var222.h = this.x.a;
                        uf5Var222.c(z3);
                        if (me5Var.getVisibility() == 0) {
                        }
                        me2 me2Var1022 = this.x;
                        boolean z1722 = me2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = me2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z8) {
                        }
                        if (nd5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (nd5.s5) {
                        }
                        k(true);
                    }
                    M = -1;
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                    if (M != 0) {
                    }
                    me2Var3 = this.x;
                    if (me2Var3.a.self) {
                    }
                    ytc ytcVar2222 = je5Var.d;
                    ytc ytcVar3222 = je5Var.d;
                    ytcVar2222.setMirror(false);
                    ytcVar3222.setRotateTextureWithScreen(true);
                    ytcVar3222.setUseCameraRotation(false);
                    z6 = je5Var.a;
                    ytcVar = je5Var.d;
                    if (!z6) {
                    }
                    if (this.x.a.self) {
                    }
                    me2 me2Var9222 = this.x;
                    E = le2.E(me2Var9222.a, me2Var9222.b, le2Var);
                    me5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = me5Var.a;
                    pc0 pc0Var222 = me5Var.c;
                    imageReceiver222.d = i2;
                    C1 = e97.C1(this.x.a.peer);
                    if (uh3.D(C1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    lr5 lr5Var222 = a;
                    me5Var.a.d0(lr5Var222, null, (a2 != null || (y = kr5.z().y(a2.f)) == null) ? pc0Var222 : y, null, chat2222, 0);
                    me5Var.b.d0(lr5Var222, "50_50_b", new ColorDrawable(lvb.w0(null, lvb.kh, false)), null, chat2222, 0);
                    z7 = false;
                    if (z3) {
                    }
                    if (z7 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    uf5 uf5Var2222 = this.n0;
                    uf5Var2222.h = this.x.a;
                    uf5Var2222.c(z3);
                    if (me5Var.getVisibility() == 0) {
                    }
                    me2 me2Var10222 = this.x;
                    boolean z17222 = me2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = me2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z8) {
                    }
                    if (nd5.s5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (nd5.s5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long C13 = e97.C1(this.x.a.peer);
                if (uh3.D(C13)) {
                    str = bjc.r(kh7.s1(k5.a(i2).a).X1(Long.valueOf(C13)));
                } else {
                    TLRPC.Chat M02 = kh7.s1(k5.a(i2).a).M0(Long.valueOf(-C13));
                    if (M02 != null) {
                        str = M02.title;
                    }
                }
                gtaVar.l(str, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        me2Var = this.x;
        me2Var2 = le2Var.z;
        byte b42 = 4;
        gta gtaVar2 = this.M;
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
        uf5 uf5Var = this.n0;
        if (uf5Var == null) {
            return;
        }
        if (uf5Var.k) {
            w02 = lvb.w0(null, lvb.jh, false);
        } else {
            if (!uf5Var.e) {
                w0 = lvb.w0(null, lvb.hh, false);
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
                ofFloat.addUpdateListener(new rd5(this, i2, i, i3, w0, (byte) 1));
                this.E0.addListener(new kx0(this, i, w0, (byte) 2));
                this.E0.start();
                return;
            }
            w02 = lvb.w0(null, lvb.hh, false);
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
        ud5 ud5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = nd5.q5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = pl.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        x89 x89Var = this.U;
        gta gtaVar = this.M;
        if (z3) {
            gtaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            x89Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            gtaVar.animate().cancel();
            gtaVar.setScaleX(1.0f);
            gtaVar.setScaleY(1.0f);
            x89Var.animate().cancel();
            x89Var.setScaleX(1.0f);
            x89Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (nd5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - pl.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - pl.M(4.0f), TLObject.FLAG_30));
            } else if (nd5.q5) {
                super.onMeasure(xq8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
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
            if ((!nd5.r5 || this.e == null) && !nd5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - pl.M(344.0f);
            } else if (nd5.r5) {
                M = pl.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (pl.M(14.0f) << 1)) + (nd5.q5 ? -pl.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                ud5Var = this.e;
                if (ud5Var == null) {
                    f = ud5Var.getItemHeight() - pl.M(4.0f);
                    M2 = pl.M(4.0f);
                } else {
                    if (nd5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (nd5.q5 ? 3 : 2);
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
            ud5Var = this.e;
            if (ud5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(120.0f), 0, mo2.o(-16777216, rt7.E1), Shader.TileMode.CLAMP));
        }
        gtaVar.setPivotX(0.0f);
        gtaVar.setPivotY(gtaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        me5 me5Var = this.b0;
        me5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        me5Var.r = f;
        me5Var.s = (f - me5Var.n) / 200.0f;
    }

    public void setPrimaryView(ud5 ud5Var) {
        if (this.c != ud5Var) {
            this.c = ud5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(sd5 sd5Var) {
        if (this.d != sd5Var) {
            this.d = sd5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(ud5 ud5Var) {
        if (this.e != ud5Var) {
            this.e = ud5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
