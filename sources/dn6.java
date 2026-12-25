// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dn6 extends FrameLayout implements RendererCommon.RendererEvents, r28 {
    public long H;
    public u50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final qp3 b;
    public g6c c;
    public TextureView d;
    public jn6 e;
    public cb1 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final yg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public dn6(Context context, int i) {
        super(context);
        this.a = i;
        yg0 yg0Var = new yg0(context);
        this.s = yg0Var;
        yg0Var.setAlpha(0.75f);
        addView(yg0Var, eff.e(-1, -1, v28.D1));
        qp3 qp3Var = new qp3(context);
        this.b = qp3Var;
        qp3Var.setAlpha(0.0f);
        qp3Var.setVisibility(8);
        addView(qp3Var, eff.e(-1, -1, v28.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                cb1 cb1Var = new cb1(getContext());
                this.f = cb1Var;
                addView(cb1Var, indexOfChild, eff.e(-1, -1, v28.D1));
                jn6 jn6Var = new jn6(getContext(), new sp4((Object) this, (byte) 15));
                this.e = jn6Var;
                addView(jn6Var, indexOfChild + 1, eff.e(-1, -1, v28.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, eff.e(-1, -1, v28.D1));
            g6c g6cVar = new g6c(getContext());
            this.c = g6cVar;
            g6cVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, eff.e(-1, -1, v28.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        jn6 jn6Var2 = this.e;
        if (jn6Var2 != null) {
            jn6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        g6c g6cVar2 = this.c;
        if (g6cVar2 == null) {
            g6cVar2 = null;
        }
        if (g6cVar2 != null) {
            g6cVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(cn6 cn6Var) {
        if (cn6Var instanceof l7a) {
            setStreamMode(true);
            ((l7a) cn6Var).L(this.e);
        } else if (cn6Var instanceof e7a) {
            setStreamMode(false);
            ((e7a) cn6Var).L(getSink());
        }
    }

    public final void b(View view, int i, int i2) {
        float measuredWidth = view.getMeasuredWidth();
        float f = i;
        float measuredHeight = view.getMeasuredHeight();
        float f2 = i2;
        float max = Math.max(measuredWidth / f, measuredHeight / f2);
        view.setScaleX(max);
        view.setScaleY(max);
        view.setTranslationX((f - (measuredWidth * max)) / 2.0f);
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.K / 2.0f));
    }

    public final void c() {
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            g6cVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        qp3 qp3Var = this.b;
        qp3Var.setVisibility(0);
        d81 d81Var = (d81) qp3Var.d;
        qp3Var.animate().alpha(this.L ? 1.0f : 0.0f).setInterpolator(k93.h).setDuration(320L).withEndAction(new xuc((byte) 23, this, z)).start();
        d81Var.setVisibility((!z || runnable == null) ? 8 : 0);
        d81Var.setOnClickListener(runnable == null ? null : new or3(runnable, (byte) 7));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cn6 cn6Var;
        an6 an6Var;
        if (i == v28.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            u50 u50Var = this.I;
            if (u50Var == null || (cn6Var = (cn6) u50Var.b) == null || cn6Var.j() != longValue) {
                return;
            }
            boolean p = ((cn6) this.I.b).p();
            if (((cn6) this.I.b).b()) {
                cn6 cn6Var2 = (cn6) this.I.b;
                Objects.requireNonNull(cn6Var2);
                an6Var = new an6(cn6Var2, (byte) 9);
            } else {
                an6Var = null;
            }
            d(an6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!cn.n0) {
            super.draw(canvas);
            return;
        }
        if (this.r) {
            if (this.f != null) {
                canvas.save();
                canvas.translate(this.f.getX(), this.f.getY());
                this.f.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        TextureView textureView = this.d;
        if (textureView == null || (bitmap = textureView.getBitmap()) == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.d.getX(), this.d.getY());
        canvas.scale((this.d.getScaleX() * this.d.getWidth()) / bitmap.getWidth(), (this.d.getScaleY() * this.d.getHeight()) / bitmap.getHeight());
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!cn.n0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
            return super.drawChild(canvas, view, j);
        }
        TextureView textureView = (TextureView) view;
        Bitmap bitmap = textureView.getBitmap();
        if (bitmap == null) {
            return true;
        }
        canvas.save();
        canvas.translate(textureView.getX(), textureView.getY());
        canvas.scale((textureView.getScaleX() * textureView.getWidth()) / bitmap.getWidth(), (textureView.getScaleY() * textureView.getHeight()) / bitmap.getHeight());
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j, u50 u50Var) {
        int i;
        an6 an6Var;
        cn6 cn6Var;
        cn6 cn6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (u50Var == null) {
            long j2 = this.H;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(mk4.B(4), k09.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = cn.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * cn.M(100.0f));
                    } else {
                        i = 4;
                        M = cn.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * cn.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, cn.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    if (this.H != j) {
                        yg0 yg0Var = this.s;
                        if (j == 0) {
                            yg0Var.c();
                        } else {
                            String absolutePath = new File(mk4.B(i), k09.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(j));
                                tz5 l = tz5.l(this.a, 1, b2);
                                int c = b2 != null ? le0.c(b2.id) : mr2.f(0.2f, -16777216, -1);
                                yg0Var.getImageReceiver().X(tz5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mr2.f(0.2f, c, -16777216), mr2.f(0.4f, c, -16777216)}), 0L, null, b2, 0);
                            } else {
                                TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-j));
                                tz5 a = tz5.a(1, O0);
                                int c2 = O0 != null ? le0.c(O0.id) : mr2.f(0.2f, -16777216, -1);
                                yg0Var.getImageReceiver().X(tz5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mr2.f(0.2f, c2, -16777216), mr2.f(0.4f, c2, -16777216)}), 0L, null, O0, 0);
                            }
                        }
                    }
                    this.H = j;
                    this.I = u50Var;
                    if (this.y && u50Var != null && !u50Var.a) {
                        u50Var.a = true;
                        u50Var.m();
                    }
                    boolean z = u50Var == null && (cn6Var2 = (cn6) u50Var.b) != null && cn6Var2.p();
                    if (u50Var == null && (cn6Var = (cn6) u50Var.b) != null && cn6Var.b()) {
                        cn6 cn6Var3 = (cn6) u50Var.b;
                        Objects.requireNonNull(cn6Var3);
                        an6Var = new an6(cn6Var3, (byte) 9);
                    } else {
                        an6Var = null;
                    }
                    d(an6Var, z);
                }
            }
        }
        i = 4;
        if (this.H != j) {
        }
        this.H = j;
        this.I = u50Var;
        if (this.y) {
            u50Var.a = true;
            u50Var.m();
        }
        if (u50Var == null) {
        }
        if (u50Var == null) {
        }
        an6Var = null;
        d(an6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                k09.u(textureView.animate().alpha(z ? 1.0f : 0.0f), k93.h, 320L);
            } else {
                textureView.animate().cancel();
                textureView.setAlpha(z ? 1.0f : 0.0f);
            }
        }
    }

    public final void g() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (!isAttachedToWindow() || measuredWidth <= 0 || measuredHeight <= 0) {
            return;
        }
        if (this.r) {
            if (this.e != null) {
                this.f.setTranslationY((-this.K) / 2.0f);
                b(this.e, measuredWidth, measuredHeight);
                return;
            }
            return;
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            g6c g6cVar = this.c;
            if (g6cVar == null) {
                g6cVar = null;
            }
            int measuredWidth2 = textureView.getMeasuredWidth();
            int measuredHeight2 = this.d.getMeasuredHeight();
            this.d.setPivotX(0.0f);
            this.d.setPivotY(0.0f);
            float f = measuredWidth;
            float f2 = measuredWidth2;
            float f3 = measuredHeight;
            float f4 = measuredHeight2;
            float max = Math.max(f / f2, f3 / f4);
            this.d.setScaleX(max);
            this.d.setScaleY(max);
            this.d.setTranslationX((f - (f2 * max)) / 2.0f);
            this.d.setTranslationY(y50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
            b(g6cVar, measuredWidth, measuredHeight);
        }
    }

    public Bitmap getBitmap() {
        TextureView videoTextureView = getVideoTextureView();
        if (videoTextureView != null) {
            return videoTextureView.getBitmap();
        }
        return null;
    }

    public View getPlaceholderView() {
        if (this.w == null) {
            View view = new View(getContext());
            this.w = view;
            addView(view, eff.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            return g6cVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            return g6cVar;
        }
        return null;
    }

    public TextureView getVideoTextureView() {
        return this.r ? this.e : this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        v28.f(this.a).b(this, v28.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            g6cVar.e();
        }
        v28.f(this.a).n(this, v28.H2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            u50 u50Var = this.I;
            if (u50Var != null && !u50Var.a) {
                u50Var.a = true;
                u50Var.m();
            }
            this.y = true;
        }
        f(true, true);
        Runnable runnable = this.x;
        if (runnable != null) {
            runnable.run();
            this.x = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.s.layout(0, 0, i5, i6);
        this.b.layout(0, 0, i5, i6);
        View view = this.w;
        if (view != null) {
            view.layout(0, 0, i5, i6);
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            textureView.layout(0, 0, textureView.getMeasuredWidth(), this.d.getMeasuredHeight());
            g6c g6cVar = this.c;
            if (g6cVar == null) {
                g6cVar = null;
            }
            g6cVar.layout(0, 0, g6cVar.getMeasuredWidth(), g6cVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            jn6 jn6Var = this.e;
            jn6Var.layout(0, 0, jn6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.r || this.d == null) {
            super.onMeasure(i, i2);
            return;
        }
        this.J = true;
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        g6c g6cVar = this.c;
        if (g6cVar != null) {
            g6cVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.J = false;
        super.onMeasure(i, i2);
        g6c g6cVar2 = this.c;
        if (g6cVar2 == null) {
            g6cVar2 = null;
        }
        this.d.getLayoutParams().width = g6cVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = g6cVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        g6c g6cVar3 = this.c;
        if (g6cVar3 != null) {
            g6cVar3.f();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.J) {
            return;
        }
        super.requestLayout();
    }

    public void setAccount(int i) {
        if (this.a == i) {
            return;
        }
        if (!isAttachedToWindow()) {
            this.a = i;
            return;
        }
        v28 f = v28.f(this.a);
        int i2 = v28.H2;
        f.n(this, i2);
        this.a = i;
        v28.f(i).b(this, i2);
    }

    public void setKeyboardOffset(float f) {
        this.K = f;
        g();
    }

    public void setOnFirstFrameCallback(Runnable runnable) {
        this.x = runnable;
    }

    public void setSecure(boolean z) {
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
