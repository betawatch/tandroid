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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gn6 extends FrameLayout implements RendererCommon.RendererEvents, f38 {
    public long H;
    public u50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final sp3 b;
    public n7c c;
    public TextureView d;
    public mn6 e;
    public eb1 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final yg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public gn6(Context context, int i) {
        super(context);
        this.a = i;
        yg0 yg0Var = new yg0(context);
        this.s = yg0Var;
        yg0Var.setAlpha(0.75f);
        addView(yg0Var, mgf.e(-1, -1, j38.D1));
        sp3 sp3Var = new sp3(context);
        this.b = sp3Var;
        sp3Var.setAlpha(0.0f);
        sp3Var.setVisibility(8);
        addView(sp3Var, mgf.e(-1, -1, j38.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                eb1 eb1Var = new eb1(getContext());
                this.f = eb1Var;
                addView(eb1Var, indexOfChild, mgf.e(-1, -1, j38.D1));
                mn6 mn6Var = new mn6(getContext(), new up4((Object) this, (byte) 15));
                this.e = mn6Var;
                addView(mn6Var, indexOfChild + 1, mgf.e(-1, -1, j38.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, mgf.e(-1, -1, j38.D1));
            n7c n7cVar = new n7c(getContext());
            this.c = n7cVar;
            n7cVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, mgf.e(-1, -1, j38.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        mn6 mn6Var2 = this.e;
        if (mn6Var2 != null) {
            mn6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        n7c n7cVar2 = this.c;
        if (n7cVar2 == null) {
            n7cVar2 = null;
        }
        if (n7cVar2 != null) {
            n7cVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(fn6 fn6Var) {
        if (fn6Var instanceof l8a) {
            setStreamMode(true);
            ((l8a) fn6Var).L(this.e);
        } else if (fn6Var instanceof e8a) {
            setStreamMode(false);
            ((e8a) fn6Var).L(getSink());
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
        n7c n7cVar = this.c;
        if (n7cVar != null) {
            n7cVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        sp3 sp3Var = this.b;
        sp3Var.setVisibility(0);
        f81 f81Var = (f81) sp3Var.d;
        sp3Var.animate().alpha(this.L ? 1.0f : 0.0f).setInterpolator(m93.h).setDuration(320L).withEndAction(new gwc((byte) 23, this, z)).start();
        f81Var.setVisibility((!z || runnable == null) ? 8 : 0);
        f81Var.setOnClickListener(runnable == null ? null : new qr3(runnable, (byte) 7));
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fn6 fn6Var;
        dn6 dn6Var;
        if (i == j38.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            u50 u50Var = this.I;
            if (u50Var == null || (fn6Var = (fn6) u50Var.b) == null || fn6Var.j() != longValue) {
                return;
            }
            boolean p = ((fn6) this.I.b).p();
            if (((fn6) this.I.b).b()) {
                fn6 fn6Var2 = (fn6) this.I.b;
                Objects.requireNonNull(fn6Var2);
                dn6Var = new dn6(fn6Var2, (byte) 9);
            } else {
                dn6Var = null;
            }
            d(dn6Var, p);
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
        dn6 dn6Var;
        fn6 fn6Var;
        fn6 fn6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (u50Var == null) {
            long j2 = this.H;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(ok4.B(4), j19.n(j2, "live", ".jpg"));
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
                        tk4.g(e, true);
                    }
                    if (this.H != j) {
                        yg0 yg0Var = this.s;
                        if (j == 0) {
                            yg0Var.c();
                        } else {
                            String absolutePath = new File(ok4.B(i), j19.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(j));
                                xz5 l = xz5.l(this.a, 1, a2);
                                int c = a2 != null ? le0.c(a2.id) : or2.f(0.2f, -16777216, -1);
                                yg0Var.getImageReceiver().X(xz5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{or2.f(0.2f, c, -16777216), or2.f(0.4f, c, -16777216)}), 0L, null, a2, 0);
                            } else {
                                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j));
                                xz5 a = xz5.a(1, N0);
                                int c2 = N0 != null ? le0.c(N0.id) : or2.f(0.2f, -16777216, -1);
                                yg0Var.getImageReceiver().X(xz5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{or2.f(0.2f, c2, -16777216), or2.f(0.4f, c2, -16777216)}), 0L, null, N0, 0);
                            }
                        }
                    }
                    this.H = j;
                    this.I = u50Var;
                    if (this.y && u50Var != null && !u50Var.a) {
                        u50Var.a = true;
                        u50Var.m();
                    }
                    boolean z = u50Var == null && (fn6Var2 = (fn6) u50Var.b) != null && fn6Var2.p();
                    if (u50Var == null && (fn6Var = (fn6) u50Var.b) != null && fn6Var.b()) {
                        fn6 fn6Var3 = (fn6) u50Var.b;
                        Objects.requireNonNull(fn6Var3);
                        dn6Var = new dn6(fn6Var3, (byte) 9);
                    } else {
                        dn6Var = null;
                    }
                    d(dn6Var, z);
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
        dn6Var = null;
        d(dn6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                j19.u(textureView.animate().alpha(z ? 1.0f : 0.0f), m93.h, 320L);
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
            n7c n7cVar = this.c;
            if (n7cVar == null) {
                n7cVar = null;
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
            b(n7cVar, measuredWidth, measuredHeight);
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
            addView(view, mgf.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        n7c n7cVar = this.c;
        if (n7cVar != null) {
            return n7cVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        n7c n7cVar = this.c;
        if (n7cVar != null) {
            return n7cVar;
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
        j38.f(this.a).b(this, j38.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        n7c n7cVar = this.c;
        if (n7cVar != null) {
            n7cVar.e();
        }
        j38.f(this.a).n(this, j38.H2);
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
            n7c n7cVar = this.c;
            if (n7cVar == null) {
                n7cVar = null;
            }
            n7cVar.layout(0, 0, n7cVar.getMeasuredWidth(), n7cVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            mn6 mn6Var = this.e;
            mn6Var.layout(0, 0, mn6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        n7c n7cVar = this.c;
        if (n7cVar != null) {
            n7cVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.J = false;
        super.onMeasure(i, i2);
        n7c n7cVar2 = this.c;
        if (n7cVar2 == null) {
            n7cVar2 = null;
        }
        this.d.getLayoutParams().width = n7cVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = n7cVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        n7c n7cVar3 = this.c;
        if (n7cVar3 != null) {
            n7cVar3.f();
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
        j38 f = j38.f(this.a);
        int i2 = j38.H2;
        f.n(this, i2);
        this.a = i;
        j38.f(i).b(this, i2);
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
