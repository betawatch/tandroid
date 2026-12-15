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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class rg6 extends FrameLayout implements RendererCommon.RendererEvents, ov7 {
    public long E;
    public k40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final am3 b;
    public hxb c;
    public TextureView d;
    public xg6 e;
    public n91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final mf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public rg6(Context context, int i) {
        super(context);
        this.a = i;
        mf0 mf0Var = new mf0(context);
        this.s = mf0Var;
        mf0Var.setAlpha(0.75f);
        addView(mf0Var, j3f.e(-1, -1, sv7.D1));
        am3 am3Var = new am3(context);
        this.b = am3Var;
        am3Var.setAlpha(0.0f);
        am3Var.setVisibility(8);
        addView(am3Var, j3f.e(-1, -1, sv7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                n91 n91Var = new n91(getContext());
                this.f = n91Var;
                addView(n91Var, indexOfChild, j3f.e(-1, -1, sv7.D1));
                xg6 xg6Var = new xg6(getContext(), new xl4((Object) this, (byte) 14));
                this.e = xg6Var;
                addView(xg6Var, indexOfChild + 1, j3f.e(-1, -1, sv7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, j3f.e(-1, -1, sv7.D1));
            hxb hxbVar = new hxb(getContext());
            this.c = hxbVar;
            hxbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, j3f.e(-1, -1, sv7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        xg6 xg6Var2 = this.e;
        if (xg6Var2 != null) {
            xg6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        hxb hxbVar2 = this.c;
        if (hxbVar2 == null) {
            hxbVar2 = null;
        }
        if (hxbVar2 != null) {
            hxbVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(qg6 qg6Var) {
        if (qg6Var instanceof jz9) {
            setStreamMode(true);
            ((jz9) qg6Var).L(this.e);
        } else if (qg6Var instanceof cz9) {
            setStreamMode(false);
            ((cz9) qg6Var).L(getSink());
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
        hxb hxbVar = this.c;
        if (hxbVar != null) {
            hxbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        am3 am3Var = this.b;
        am3Var.setVisibility(0);
        o61 o61Var = (o61) am3Var.d;
        am3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(new elc((byte) 23, this, z)).start();
        o61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        o61Var.setOnClickListener(runnable == null ? null : new xn3(runnable, (byte) 6));
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qg6 qg6Var;
        og6 og6Var;
        if (i == sv7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            k40 k40Var = this.F;
            if (k40Var == null || (qg6Var = (qg6) k40Var.b) == null || qg6Var.j() != longValue) {
                return;
            }
            boolean p = ((qg6) this.F.b).p();
            if (((qg6) this.F.b).b()) {
                qg6 qg6Var2 = (qg6) this.F.b;
                Objects.requireNonNull(qg6Var2);
                og6Var = new og6(qg6Var2, (byte) 9);
            } else {
                og6Var = null;
            }
            d(og6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!bm.n0) {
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
        if (!bm.n0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, k40 k40Var) {
        int i;
        og6 og6Var;
        qg6 qg6Var;
        qg6 qg6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (k40Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(xf4.A(4), dt8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = bm.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * bm.M(100.0f));
                    } else {
                        i = 4;
                        M = bm.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * bm.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, bm.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                    if (this.E != j) {
                        mf0 mf0Var = this.s;
                        if (j == 0) {
                            mf0Var.c();
                        } else {
                            String absolutePath = new File(xf4.A(i), dt8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(j));
                                tt5 l = tt5.l(this.a, 1, X1);
                                int c = X1 != null ? ad0.c(X1.id) : hp2.f(0.2f, -16777216, -1);
                                mf0Var.getImageReceiver().Y(tt5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.f(0.2f, c, -16777216), hp2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-j));
                                tt5 a = tt5.a(1, M0);
                                int c2 = M0 != null ? ad0.c(M0.id) : hp2.f(0.2f, -16777216, -1);
                                mf0Var.getImageReceiver().Y(tt5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.f(0.2f, c2, -16777216), hp2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = k40Var;
                    if (this.y && k40Var != null && !k40Var.a) {
                        k40Var.a = true;
                        k40Var.m();
                    }
                    boolean z = k40Var == null && (qg6Var2 = (qg6) k40Var.b) != null && qg6Var2.p();
                    if (k40Var == null && (qg6Var = (qg6) k40Var.b) != null && qg6Var.b()) {
                        qg6 qg6Var3 = (qg6) k40Var.b;
                        Objects.requireNonNull(qg6Var3);
                        og6Var = new og6(qg6Var3, (byte) 9);
                    } else {
                        og6Var = null;
                    }
                    d(og6Var, z);
                }
            }
        }
        i = 4;
        if (this.E != j) {
        }
        this.E = j;
        this.F = k40Var;
        if (this.y) {
            k40Var.a = true;
            k40Var.m();
        }
        if (k40Var == null) {
        }
        if (k40Var == null) {
        }
        og6Var = null;
        d(og6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                dt8.u(textureView.animate().alpha(z ? 1.0f : 0.0f), f73.h, 320L);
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
            hxb hxbVar = this.c;
            if (hxbVar == null) {
                hxbVar = null;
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
            this.d.setTranslationY(o40.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
            b(hxbVar, measuredWidth, measuredHeight);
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
            addView(view, j3f.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        hxb hxbVar = this.c;
        if (hxbVar != null) {
            return hxbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        hxb hxbVar = this.c;
        if (hxbVar != null) {
            return hxbVar;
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
        sv7.f(this.a).b(this, sv7.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        hxb hxbVar = this.c;
        if (hxbVar != null) {
            hxbVar.e();
        }
        sv7.f(this.a).n(this, sv7.H2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            k40 k40Var = this.F;
            if (k40Var != null && !k40Var.a) {
                k40Var.a = true;
                k40Var.m();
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
            hxb hxbVar = this.c;
            if (hxbVar == null) {
                hxbVar = null;
            }
            hxbVar.layout(0, 0, hxbVar.getMeasuredWidth(), hxbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            xg6 xg6Var = this.e;
            xg6Var.layout(0, 0, xg6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        hxb hxbVar = this.c;
        if (hxbVar != null) {
            hxbVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        hxb hxbVar2 = this.c;
        if (hxbVar2 == null) {
            hxbVar2 = null;
        }
        this.d.getLayoutParams().width = hxbVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = hxbVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        hxb hxbVar3 = this.c;
        if (hxbVar3 != null) {
            hxbVar3.f();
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
        sv7 f = sv7.f(this.a);
        int i2 = sv7.H2;
        f.n(this, i2);
        this.a = i;
        sv7.f(i).b(this, i2);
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
