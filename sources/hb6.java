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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class hb6 extends FrameLayout implements RendererCommon.RendererEvents, fq7 {
    public long H;
    public x40 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final qj3 b;
    public hue c;
    public TextureView d;
    public nb6 e;
    public c91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final vf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public hb6(Context context, int i) {
        super(context);
        this.a = i;
        vf0 vf0Var = new vf0(context);
        this.s = vf0Var;
        vf0Var.setAlpha(0.75f);
        addView(vf0Var, f2i.e(-1, -1, jq7.D1));
        qj3 qj3Var = new qj3(context);
        this.b = qj3Var;
        qj3Var.setAlpha(0.0f);
        qj3Var.setVisibility(8);
        addView(qj3Var, f2i.e(-1, -1, jq7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                c91 c91Var = new c91(getContext());
                this.f = c91Var;
                addView(c91Var, indexOfChild, f2i.e(-1, -1, jq7.D1));
                nb6 nb6Var = new nb6(getContext(), new se3((Object) this, (byte) 19));
                this.e = nb6Var;
                addView(nb6Var, indexOfChild + 1, f2i.e(-1, -1, jq7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, f2i.e(-1, -1, jq7.D1));
            hue hueVar = new hue(getContext());
            this.c = hueVar;
            hueVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, f2i.e(-1, -1, jq7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        nb6 nb6Var2 = this.e;
        if (nb6Var2 != null) {
            nb6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        hue hueVar2 = this.c;
        if (hueVar2 == null) {
            hueVar2 = null;
        }
        if (hueVar2 != null) {
            hueVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(gb6 gb6Var) {
        if (gb6Var instanceof fq9) {
            setStreamMode(true);
            ((fq9) gb6Var).L(this.e);
        } else if (gb6Var instanceof zp9) {
            setStreamMode(false);
            ((zp9) gb6Var).L(getSink());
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
        hue hueVar = this.c;
        if (hueVar != null) {
            hueVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        qj3 qj3Var = this.b;
        qj3Var.setVisibility(0);
        e61 e61Var = (e61) qj3Var.d;
        qj3Var.animate().alpha(this.L ? 1.0f : 0.0f).setInterpolator(q33.h).setDuration(320L).withEndAction(new xhf(this, z, (byte) 23)).start();
        e61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        e61Var.setOnClickListener(runnable == null ? null : new ll3(runnable, (byte) 7));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gb6 gb6Var;
        eb6 eb6Var;
        if (i == jq7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            x40 x40Var = this.I;
            if (x40Var == null || (gb6Var = (gb6) x40Var.b) == null || gb6Var.j() != longValue) {
                return;
            }
            boolean p = ((gb6) this.I.b).p();
            if (((gb6) this.I.b).b()) {
                gb6 gb6Var2 = (gb6) this.I.b;
                Objects.requireNonNull(gb6Var2);
                eb6Var = new eb6(gb6Var2, (byte) 9);
            } else {
                eb6Var = null;
            }
            d(eb6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!pm.n0) {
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
        if (!pm.n0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, x40 x40Var) {
        int i;
        eb6 eb6Var;
        gb6 gb6Var;
        gb6 gb6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (x40Var == null) {
            long j2 = this.H;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(sc4.B(4), qm8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = pm.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * pm.M(100.0f));
                    } else {
                        i = 4;
                        M = pm.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * pm.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, pm.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                    if (this.H != j) {
                        vf0 vf0Var = this.s;
                        if (j == 0) {
                            vf0Var.c();
                        } else {
                            String absolutePath = new File(sc4.B(i), qm8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                w8d b2 = rd7.w1(i2).b2(Long.valueOf(j));
                                vo5 l = vo5.l(this.a, 1, b2);
                                int c = b2 != null ? md0.c(b2.id) : im2.f(0.2f, -16777216, -1);
                                vf0Var.getImageReceiver().W(vo5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{im2.f(0.2f, c, -16777216), im2.f(0.4f, c, -16777216)}), 0L, null, b2, 0);
                            } else {
                                jlb O0 = rd7.w1(i2).O0(Long.valueOf(-j));
                                vo5 a = vo5.a(1, O0);
                                int c2 = O0 != null ? md0.c(O0.id) : im2.f(0.2f, -16777216, -1);
                                vf0Var.getImageReceiver().W(vo5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{im2.f(0.2f, c2, -16777216), im2.f(0.4f, c2, -16777216)}), 0L, null, O0, 0);
                            }
                        }
                    }
                    this.H = j;
                    this.I = x40Var;
                    if (this.y && x40Var != null && !x40Var.a) {
                        x40Var.a = true;
                        x40Var.m();
                    }
                    boolean z = x40Var == null && (gb6Var2 = (gb6) x40Var.b) != null && gb6Var2.p();
                    if (x40Var == null && (gb6Var = (gb6) x40Var.b) != null && gb6Var.b()) {
                        gb6 gb6Var3 = (gb6) x40Var.b;
                        Objects.requireNonNull(gb6Var3);
                        eb6Var = new eb6(gb6Var3, (byte) 9);
                    } else {
                        eb6Var = null;
                    }
                    d(eb6Var, z);
                }
            }
        }
        i = 4;
        if (this.H != j) {
        }
        this.H = j;
        this.I = x40Var;
        if (this.y) {
            x40Var.a = true;
            x40Var.m();
        }
        if (x40Var == null) {
        }
        if (x40Var == null) {
        }
        eb6Var = null;
        d(eb6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                qm8.u(textureView.animate().alpha(z ? 1.0f : 0.0f), q33.h, 320L);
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
            hue hueVar = this.c;
            if (hueVar == null) {
                hueVar = null;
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
            this.d.setTranslationY(b50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
            b(hueVar, measuredWidth, measuredHeight);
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
            addView(view, f2i.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        hue hueVar = this.c;
        if (hueVar != null) {
            return hueVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        hue hueVar = this.c;
        if (hueVar != null) {
            return hueVar;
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
        jq7.f(this.a).b(this, jq7.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        hue hueVar = this.c;
        if (hueVar != null) {
            hueVar.e();
        }
        jq7.f(this.a).n(this, jq7.H2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            x40 x40Var = this.I;
            if (x40Var != null && !x40Var.a) {
                x40Var.a = true;
                x40Var.m();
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
            hue hueVar = this.c;
            if (hueVar == null) {
                hueVar = null;
            }
            hueVar.layout(0, 0, hueVar.getMeasuredWidth(), hueVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            nb6 nb6Var = this.e;
            nb6Var.layout(0, 0, nb6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        hue hueVar = this.c;
        if (hueVar != null) {
            hueVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.J = false;
        super.onMeasure(i, i2);
        hue hueVar2 = this.c;
        if (hueVar2 == null) {
            hueVar2 = null;
        }
        this.d.getLayoutParams().width = hueVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = hueVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        hue hueVar3 = this.c;
        if (hueVar3 != null) {
            hueVar3.f();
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
        jq7 f = jq7.f(this.a);
        int i2 = jq7.H2;
        f.n(this, i2);
        this.a = i;
        jq7.f(i).b(this, i2);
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
