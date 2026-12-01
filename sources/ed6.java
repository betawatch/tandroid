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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ed6 extends FrameLayout implements RendererCommon.RendererEvents, jr7 {
    public long E;
    public m30 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final kk3 b;
    public esb c;
    public TextureView d;
    public kd6 e;
    public m81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final ne0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public ed6(Context context, int i) {
        super(context);
        this.a = i;
        ne0 ne0Var = new ne0(context);
        this.s = ne0Var;
        ne0Var.setAlpha(0.75f);
        addView(ne0Var, uxe.e(-1, -1, nr7.D1));
        kk3 kk3Var = new kk3(context);
        this.b = kk3Var;
        kk3Var.setAlpha(0.0f);
        kk3Var.setVisibility(8);
        addView(kk3Var, uxe.e(-1, -1, nr7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                m81 m81Var = new m81(getContext());
                this.f = m81Var;
                addView(m81Var, indexOfChild, uxe.e(-1, -1, nr7.D1));
                kd6 kd6Var = new kd6(getContext(), new uh4((Object) this, (byte) 14));
                this.e = kd6Var;
                addView(kd6Var, indexOfChild + 1, uxe.e(-1, -1, nr7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, uxe.e(-1, -1, nr7.D1));
            esb esbVar = new esb(getContext());
            this.c = esbVar;
            esbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, uxe.e(-1, -1, nr7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        kd6 kd6Var2 = this.e;
        if (kd6Var2 != null) {
            kd6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        esb esbVar2 = this.c;
        if (esbVar2 == null) {
            esbVar2 = null;
        }
        if (esbVar2 != null) {
            esbVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(dd6 dd6Var) {
        if (dd6Var instanceof dv9) {
            setStreamMode(true);
            ((dv9) dd6Var).L(this.e);
        } else if (dd6Var instanceof wu9) {
            setStreamMode(false);
            ((wu9) dd6Var).L(getSink());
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
        esb esbVar = this.c;
        if (esbVar != null) {
            esbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        kk3 kk3Var = this.b;
        kk3Var.setVisibility(0);
        o51 o51Var = (o51) kk3Var.d;
        kk3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(q53.h).setDuration(320L).withEndAction(new agc((byte) 23, this, z)).start();
        o51Var.setVisibility((!z || runnable == null) ? 8 : 0);
        o51Var.setOnClickListener(runnable == null ? null : new im3(runnable, (byte) 5));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dd6 dd6Var;
        bd6 bd6Var;
        if (i == nr7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            m30 m30Var = this.F;
            if (m30Var == null || (dd6Var = (dd6) m30Var.b) == null || dd6Var.j() != longValue) {
                return;
            }
            boolean p = ((dd6) this.F.b).p();
            if (((dd6) this.F.b).b()) {
                dd6 dd6Var2 = (dd6) this.F.b;
                Objects.requireNonNull(dd6Var2);
                bd6Var = new bd6(dd6Var2, (byte) 9);
            } else {
                bd6Var = null;
            }
            d(bd6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!gl.m0) {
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
        if (!gl.m0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, m30 m30Var) {
        int i;
        bd6 bd6Var;
        dd6 dd6Var;
        dd6 dd6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (m30Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(vd4.A(4), yo8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = gl.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * gl.M(100.0f));
                    } else {
                        i = 4;
                        M = gl.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * gl.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, gl.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                    if (this.E != j) {
                        ne0 ne0Var = this.s;
                        if (j == 0) {
                            ne0Var.b();
                        } else {
                            String absolutePath = new File(vd4.A(i), yo8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
                                jq5 l = jq5.l(this.a, 1, X1);
                                int c = X1 != null ? bc0.c(X1.id) : yn2.f(0.2f, -16777216, -1);
                                ne0Var.getImageReceiver().Y(jq5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.f(0.2f, c, -16777216), yn2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
                                jq5 a = jq5.a(1, M0);
                                int c2 = M0 != null ? bc0.c(M0.id) : yn2.f(0.2f, -16777216, -1);
                                ne0Var.getImageReceiver().Y(jq5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{yn2.f(0.2f, c2, -16777216), yn2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = m30Var;
                    if (this.y && m30Var != null && !m30Var.a) {
                        m30Var.a = true;
                        m30Var.m();
                    }
                    boolean z = m30Var == null && (dd6Var2 = (dd6) m30Var.b) != null && dd6Var2.p();
                    if (m30Var == null && (dd6Var = (dd6) m30Var.b) != null && dd6Var.b()) {
                        dd6 dd6Var3 = (dd6) m30Var.b;
                        Objects.requireNonNull(dd6Var3);
                        bd6Var = new bd6(dd6Var3, (byte) 9);
                    } else {
                        bd6Var = null;
                    }
                    d(bd6Var, z);
                }
            }
        }
        i = 4;
        if (this.E != j) {
        }
        this.E = j;
        this.F = m30Var;
        if (this.y) {
            m30Var.a = true;
            m30Var.m();
        }
        if (m30Var == null) {
        }
        if (m30Var == null) {
        }
        bd6Var = null;
        d(bd6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                yo8.t(textureView.animate().alpha(z ? 1.0f : 0.0f), q53.h, 320L);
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
            esb esbVar = this.c;
            if (esbVar == null) {
                esbVar = null;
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
            this.d.setTranslationY(m00.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
            b(esbVar, measuredWidth, measuredHeight);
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
            addView(view, uxe.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        esb esbVar = this.c;
        if (esbVar != null) {
            return esbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        esb esbVar = this.c;
        if (esbVar != null) {
            return esbVar;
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
        nr7.f(this.a).b(this, nr7.F2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        esb esbVar = this.c;
        if (esbVar != null) {
            esbVar.e();
        }
        nr7.f(this.a).n(this, nr7.F2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            m30 m30Var = this.F;
            if (m30Var != null && !m30Var.a) {
                m30Var.a = true;
                m30Var.m();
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
            esb esbVar = this.c;
            if (esbVar == null) {
                esbVar = null;
            }
            esbVar.layout(0, 0, esbVar.getMeasuredWidth(), esbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            kd6 kd6Var = this.e;
            kd6Var.layout(0, 0, kd6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        esb esbVar = this.c;
        if (esbVar != null) {
            esbVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        esb esbVar2 = this.c;
        if (esbVar2 == null) {
            esbVar2 = null;
        }
        this.d.getLayoutParams().width = esbVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = esbVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        esb esbVar3 = this.c;
        if (esbVar3 != null) {
            esbVar3.f();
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
        nr7 f = nr7.f(this.a);
        int i2 = nr7.F2;
        f.n(this, i2);
        this.a = i;
        nr7.f(i).b(this, i2);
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
