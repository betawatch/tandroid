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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gc6 extends FrameLayout implements RendererCommon.RendererEvents, hq7 {
    public long E;
    public c30 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final rj3 b;
    public zqb c;
    public TextureView d;
    public mc6 e;
    public b81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final de0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public gc6(Context context, int i) {
        super(context);
        this.a = i;
        de0 de0Var = new de0(context);
        this.s = de0Var;
        de0Var.setAlpha(0.75f);
        addView(de0Var, rwe.e(-1, -1, lq7.D1));
        rj3 rj3Var = new rj3(context);
        this.b = rj3Var;
        rj3Var.setAlpha(0.0f);
        rj3Var.setVisibility(8);
        addView(rj3Var, rwe.e(-1, -1, lq7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                b81 b81Var = new b81(getContext());
                this.f = b81Var;
                addView(b81Var, indexOfChild, rwe.e(-1, -1, lq7.D1));
                mc6 mc6Var = new mc6(getContext(), new bj4((Object) this, (byte) 12));
                this.e = mc6Var;
                addView(mc6Var, indexOfChild + 1, rwe.e(-1, -1, lq7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, rwe.e(-1, -1, lq7.D1));
            zqb zqbVar = new zqb(getContext());
            this.c = zqbVar;
            zqbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, rwe.e(-1, -1, lq7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        mc6 mc6Var2 = this.e;
        if (mc6Var2 != null) {
            mc6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        zqb zqbVar2 = this.c;
        if (zqbVar2 == null) {
            zqbVar2 = null;
        }
        if (zqbVar2 != null) {
            zqbVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(fc6 fc6Var) {
        if (fc6Var instanceof bu9) {
            setStreamMode(true);
            ((bu9) fc6Var).L(this.e);
        } else if (fc6Var instanceof ut9) {
            setStreamMode(false);
            ((ut9) fc6Var).L(getSink());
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
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.H / 2.0f));
    }

    public final void c() {
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            zqbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        rj3 rj3Var = this.b;
        rj3Var.setVisibility(0);
        d51 d51Var = (d51) rj3Var.d;
        rj3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(v43.h).setDuration(320L).withEndAction(new vec((byte) 23, this, z)).start();
        d51Var.setVisibility((!z || runnable == null) ? 8 : 0);
        d51Var.setOnClickListener(runnable == null ? null : new ql3(runnable, (byte) 5));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fc6 fc6Var;
        dc6 dc6Var;
        if (i == lq7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            c30 c30Var = this.F;
            if (c30Var == null || (fc6Var = (fc6) c30Var.b) == null || fc6Var.j() != longValue) {
                return;
            }
            boolean p = ((fc6) this.F.b).p();
            if (((fc6) this.F.b).b()) {
                fc6 fc6Var2 = (fc6) this.F.b;
                Objects.requireNonNull(fc6Var2);
                dc6Var = new dc6(fc6Var2, (byte) 9);
            } else {
                dc6Var = null;
            }
            d(dc6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!hl.m0) {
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
        if (!hl.m0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, c30 c30Var) {
        int i;
        dc6 dc6Var;
        fc6 fc6Var;
        fc6 fc6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (c30Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(zc4.A(4), tn8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = hl.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * hl.M(100.0f));
                    } else {
                        i = 4;
                        M = hl.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * hl.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, hl.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                    if (this.E != j) {
                        de0 de0Var = this.s;
                        if (j == 0) {
                            de0Var.b();
                        } else {
                            String absolutePath = new File(zc4.A(i), tn8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
                                mp5 l = mp5.l(this.a, 1, X1);
                                int c = X1 != null ? rb0.c(X1.id) : fn2.f(0.2f, -16777216, -1);
                                de0Var.getImageReceiver().Y(mp5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fn2.f(0.2f, c, -16777216), fn2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-j));
                                mp5 a = mp5.a(1, M0);
                                int c2 = M0 != null ? rb0.c(M0.id) : fn2.f(0.2f, -16777216, -1);
                                de0Var.getImageReceiver().Y(mp5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fn2.f(0.2f, c2, -16777216), fn2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = c30Var;
                    if (this.y && c30Var != null && !c30Var.a) {
                        c30Var.a = true;
                        c30Var.m();
                    }
                    boolean z = c30Var == null && (fc6Var2 = (fc6) c30Var.b) != null && fc6Var2.p();
                    if (c30Var == null && (fc6Var = (fc6) c30Var.b) != null && fc6Var.b()) {
                        fc6 fc6Var3 = (fc6) c30Var.b;
                        Objects.requireNonNull(fc6Var3);
                        dc6Var = new dc6(fc6Var3, (byte) 9);
                    } else {
                        dc6Var = null;
                    }
                    d(dc6Var, z);
                }
            }
        }
        i = 4;
        if (this.E != j) {
        }
        this.E = j;
        this.F = c30Var;
        if (this.y) {
            c30Var.a = true;
            c30Var.m();
        }
        if (c30Var == null) {
        }
        if (c30Var == null) {
        }
        dc6Var = null;
        d(dc6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                tn8.t(textureView.animate().alpha(z ? 1.0f : 0.0f), v43.h, 320L);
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
                this.f.setTranslationY((-this.H) / 2.0f);
                b(this.e, measuredWidth, measuredHeight);
                return;
            }
            return;
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            zqb zqbVar = this.c;
            if (zqbVar == null) {
                zqbVar = null;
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
            this.d.setTranslationY(b00.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
            b(zqbVar, measuredWidth, measuredHeight);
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
            addView(view, rwe.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            return zqbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            return zqbVar;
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
        lq7.f(this.a).b(this, lq7.F2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            zqbVar.e();
        }
        lq7.f(this.a).n(this, lq7.F2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            c30 c30Var = this.F;
            if (c30Var != null && !c30Var.a) {
                c30Var.a = true;
                c30Var.m();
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
            zqb zqbVar = this.c;
            if (zqbVar == null) {
                zqbVar = null;
            }
            zqbVar.layout(0, 0, zqbVar.getMeasuredWidth(), zqbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            mc6 mc6Var = this.e;
            mc6Var.layout(0, 0, mc6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.r || this.d == null) {
            super.onMeasure(i, i2);
            return;
        }
        this.G = true;
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        zqb zqbVar = this.c;
        if (zqbVar != null) {
            zqbVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        zqb zqbVar2 = this.c;
        if (zqbVar2 == null) {
            zqbVar2 = null;
        }
        this.d.getLayoutParams().width = zqbVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = zqbVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        zqb zqbVar3 = this.c;
        if (zqbVar3 != null) {
            zqbVar3.f();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.G) {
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
        lq7 f = lq7.f(this.a);
        int i2 = lq7.F2;
        f.n(this, i2);
        this.a = i;
        lq7.f(i).b(this, i2);
    }

    public void setKeyboardOffset(float f) {
        this.H = f;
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
