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
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tg6 extends FrameLayout implements RendererCommon.RendererEvents, uv7 {
    public long H;
    public d50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final lm3 b;
    public die c;
    public TextureView d;
    public zg6 e;
    public t91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final cg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public tg6(Context context, int i) {
        super(context);
        this.a = i;
        cg0 cg0Var = new cg0(context);
        this.s = cg0Var;
        cg0Var.setAlpha(0.75f);
        addView(cg0Var, nqh.e(-1, -1, yv7.D1));
        lm3 lm3Var = new lm3(context);
        this.b = lm3Var;
        lm3Var.setAlpha(0.0f);
        lm3Var.setVisibility(8);
        addView(lm3Var, nqh.e(-1, -1, yv7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                t91 t91Var = new t91(getContext());
                this.f = t91Var;
                addView(t91Var, indexOfChild, nqh.e(-1, -1, yv7.D1));
                zg6 zg6Var = new zg6(getContext(), new mk4(this));
                this.e = zg6Var;
                addView(zg6Var, indexOfChild + 1, nqh.e(-1, -1, yv7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, nqh.e(-1, -1, yv7.D1));
            die dieVar = new die(getContext());
            this.c = dieVar;
            dieVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, nqh.e(-1, -1, yv7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        zg6 zg6Var2 = this.e;
        if (zg6Var2 != null) {
            zg6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        die dieVar2 = this.c;
        if (dieVar2 == null) {
            dieVar2 = null;
        }
        if (dieVar2 != null) {
            dieVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(sg6 sg6Var) {
        if (sg6Var instanceof ty9) {
            setStreamMode(true);
            ((ty9) sg6Var).L(this.e);
        } else if (sg6Var instanceof ny9) {
            setStreamMode(false);
            ((ny9) sg6Var).L(getSink());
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
        die dieVar = this.c;
        if (dieVar != null) {
            dieVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        lm3 lm3Var = this.b;
        lm3Var.setVisibility(0);
        v61 v61Var = (v61) lm3Var.d;
        lm3Var.animate().alpha(this.L ? 1.0f : 0.0f).setInterpolator(h63.h).setDuration(320L).withEndAction(new a6f(this, z, (byte) 23)).start();
        v61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        v61Var.setOnClickListener(runnable == null ? null : new jo3(runnable, (byte) 7));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sg6 sg6Var;
        qg6 qg6Var;
        if (i == yv7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            d50 d50Var = this.I;
            if (d50Var == null || (sg6Var = (sg6) d50Var.b) == null || sg6Var.j() != longValue) {
                return;
            }
            boolean p = ((sg6) this.I.b).p();
            if (((sg6) this.I.b).b()) {
                sg6 sg6Var2 = (sg6) this.I.b;
                Objects.requireNonNull(sg6Var2);
                qg6Var = new qg6(sg6Var2, (byte) 9);
            } else {
                qg6Var = null;
            }
            d(qg6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!nm.n0) {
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
        if (!nm.n0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, d50 d50Var) {
        int i;
        qg6 qg6Var;
        sg6 sg6Var;
        sg6 sg6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (d50Var == null) {
            long j2 = this.H;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(og4.B(4), vs8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = nm.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * nm.M(100.0f));
                    } else {
                        i = 4;
                        M = nm.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * nm.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, nm.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                    if (this.H != j) {
                        cg0 cg0Var = this.s;
                        if (j == 0) {
                            cg0Var.c();
                        } else {
                            String absolutePath = new File(og4.B(i), vs8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
                                yt5 l = yt5.l(this.a, 1, b2);
                                int c = b2 != null ? sd0.c(b2.id) : ro2.f(0.2f, -16777216, -1);
                                cg0Var.getImageReceiver().W(yt5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ro2.f(0.2f, c, -16777216), ro2.f(0.4f, c, -16777216)}), 0L, null, b2, 0);
                            } else {
                                tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
                                yt5 a = yt5.a(1, O0);
                                int c2 = O0 != null ? sd0.c(O0.id) : ro2.f(0.2f, -16777216, -1);
                                cg0Var.getImageReceiver().W(yt5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ro2.f(0.2f, c2, -16777216), ro2.f(0.4f, c2, -16777216)}), 0L, null, O0, 0);
                            }
                        }
                    }
                    this.H = j;
                    this.I = d50Var;
                    if (this.y && d50Var != null && !d50Var.a) {
                        d50Var.a = true;
                        d50Var.m();
                    }
                    boolean z = d50Var == null && (sg6Var2 = (sg6) d50Var.b) != null && sg6Var2.p();
                    if (d50Var == null && (sg6Var = (sg6) d50Var.b) != null && sg6Var.b()) {
                        sg6 sg6Var3 = (sg6) d50Var.b;
                        Objects.requireNonNull(sg6Var3);
                        qg6Var = new qg6(sg6Var3, (byte) 9);
                    } else {
                        qg6Var = null;
                    }
                    d(qg6Var, z);
                }
            }
        }
        i = 4;
        if (this.H != j) {
        }
        this.H = j;
        this.I = d50Var;
        if (this.y) {
            d50Var.a = true;
            d50Var.m();
        }
        if (d50Var == null) {
        }
        if (d50Var == null) {
        }
        qg6Var = null;
        d(qg6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                vs8.u(textureView.animate().alpha(z ? 1.0f : 0.0f), h63.h, 320L);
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
            die dieVar = this.c;
            if (dieVar == null) {
                dieVar = null;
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
            this.d.setTranslationY(h50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
            b(dieVar, measuredWidth, measuredHeight);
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
            addView(view, nqh.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        die dieVar = this.c;
        if (dieVar != null) {
            return dieVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        die dieVar = this.c;
        if (dieVar != null) {
            return dieVar;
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
        yv7.f(this.a).b(this, yv7.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        die dieVar = this.c;
        if (dieVar != null) {
            dieVar.e();
        }
        yv7.f(this.a).n(this, yv7.H2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            d50 d50Var = this.I;
            if (d50Var != null && !d50Var.a) {
                d50Var.a = true;
                d50Var.m();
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
            die dieVar = this.c;
            if (dieVar == null) {
                dieVar = null;
            }
            dieVar.layout(0, 0, dieVar.getMeasuredWidth(), dieVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            zg6 zg6Var = this.e;
            zg6Var.layout(0, 0, zg6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        die dieVar = this.c;
        if (dieVar != null) {
            dieVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.J = false;
        super.onMeasure(i, i2);
        die dieVar2 = this.c;
        if (dieVar2 == null) {
            dieVar2 = null;
        }
        this.d.getLayoutParams().width = dieVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = dieVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        die dieVar3 = this.c;
        if (dieVar3 != null) {
            dieVar3.f();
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
        yv7 f = yv7.f(this.a);
        int i2 = yv7.H2;
        f.n(this, i2);
        this.a = i;
        yv7.f(i).b(this, i2);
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
