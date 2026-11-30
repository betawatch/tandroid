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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class bb6 extends FrameLayout implements RendererCommon.RendererEvents, ap7 {
    public long E;
    public c30 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final pj3 b;
    public rpb c;
    public TextureView d;
    public ib6 e;
    public b81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final de0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public bb6(Context context, int i) {
        super(context);
        this.a = i;
        de0 de0Var = new de0(context);
        this.s = de0Var;
        de0Var.setAlpha(0.75f);
        addView(de0Var, que.e(-1, -1, ep7.D1));
        pj3 pj3Var = new pj3(context);
        this.b = pj3Var;
        pj3Var.setAlpha(0.0f);
        pj3Var.setVisibility(8);
        addView(pj3Var, que.e(-1, -1, ep7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                b81 b81Var = new b81(getContext());
                this.f = b81Var;
                addView(b81Var, indexOfChild, que.e(-1, -1, ep7.D1));
                ib6 ib6Var = new ib6(getContext(), new hk4((Object) this, (byte) 12));
                this.e = ib6Var;
                addView(ib6Var, indexOfChild + 1, que.e(-1, -1, ep7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, que.e(-1, -1, ep7.D1));
            rpb rpbVar = new rpb(getContext());
            this.c = rpbVar;
            rpbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, que.e(-1, -1, ep7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        ib6 ib6Var2 = this.e;
        if (ib6Var2 != null) {
            ib6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        rpb rpbVar2 = this.c;
        if (rpbVar2 == null) {
            rpbVar2 = null;
        }
        if (rpbVar2 != null) {
            rpbVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(ab6 ab6Var) {
        if (ab6Var instanceof us9) {
            setStreamMode(true);
            ((us9) ab6Var).L(this.e);
        } else if (ab6Var instanceof ns9) {
            setStreamMode(false);
            ((ns9) ab6Var).L(getSink());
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
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            rpbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        pj3 pj3Var = this.b;
        pj3Var.setVisibility(0);
        d51 d51Var = (d51) pj3Var.d;
        pj3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(t43.h).setDuration(320L).withEndAction(new odc((byte) 23, this, z)).start();
        d51Var.setVisibility((!z || runnable == null) ? 8 : 0);
        d51Var.setOnClickListener(runnable == null ? null : new ol3(runnable, (byte) 5));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ab6 ab6Var;
        ya6 ya6Var;
        if (i == ep7.G2) {
            long longValue = ((Long) objArr[0]).longValue();
            c30 c30Var = this.F;
            if (c30Var == null || (ab6Var = (ab6) c30Var.b) == null || ab6Var.j() != longValue) {
                return;
            }
            boolean p = ((ab6) this.F.b).p();
            if (((ab6) this.F.b).b()) {
                ab6 ab6Var2 = (ab6) this.F.b;
                Objects.requireNonNull(ab6Var2);
                ya6Var = new ya6(ab6Var2, (byte) 9);
            } else {
                ya6Var = null;
            }
            d(ya6Var, p);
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
    public final void e(long j, c30 c30Var) {
        int i;
        ya6 ya6Var;
        ab6 ab6Var;
        ab6 ab6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (c30Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(tc4.A(4), km8.n(j2, "live", ".jpg"));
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
                        yc4.g(e, true);
                    }
                    if (this.E != j) {
                        de0 de0Var = this.s;
                        if (j == 0) {
                            de0Var.b();
                        } else {
                            String absolutePath = new File(tc4.A(i), km8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
                                io5 l = io5.l(this.a, 1, X1);
                                int c = X1 != null ? rb0.c(X1.id) : en2.f(0.2f, -16777216, -1);
                                de0Var.getImageReceiver().Y(io5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, c, -16777216), en2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j));
                                io5 a = io5.a(1, M0);
                                int c2 = M0 != null ? rb0.c(M0.id) : en2.f(0.2f, -16777216, -1);
                                de0Var.getImageReceiver().Y(io5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.f(0.2f, c2, -16777216), en2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = c30Var;
                    if (this.y && c30Var != null && !c30Var.a) {
                        c30Var.a = true;
                        c30Var.m();
                    }
                    boolean z = c30Var == null && (ab6Var2 = (ab6) c30Var.b) != null && ab6Var2.p();
                    if (c30Var == null && (ab6Var = (ab6) c30Var.b) != null && ab6Var.b()) {
                        ab6 ab6Var3 = (ab6) c30Var.b;
                        Objects.requireNonNull(ab6Var3);
                        ya6Var = new ya6(ab6Var3, (byte) 9);
                    } else {
                        ya6Var = null;
                    }
                    d(ya6Var, z);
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
        ya6Var = null;
        d(ya6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                km8.t(textureView.animate().alpha(z ? 1.0f : 0.0f), t43.h, 320L);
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
            rpb rpbVar = this.c;
            if (rpbVar == null) {
                rpbVar = null;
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
            b(rpbVar, measuredWidth, measuredHeight);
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
            addView(view, que.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            return rpbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            return rpbVar;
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
        ep7.f(this.a).b(this, ep7.G2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            rpbVar.e();
        }
        ep7.f(this.a).n(this, ep7.G2);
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
            rpb rpbVar = this.c;
            if (rpbVar == null) {
                rpbVar = null;
            }
            rpbVar.layout(0, 0, rpbVar.getMeasuredWidth(), rpbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            ib6 ib6Var = this.e;
            ib6Var.layout(0, 0, ib6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        rpb rpbVar = this.c;
        if (rpbVar != null) {
            rpbVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        rpb rpbVar2 = this.c;
        if (rpbVar2 == null) {
            rpbVar2 = null;
        }
        this.d.getLayoutParams().width = rpbVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = rpbVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        rpb rpbVar3 = this.c;
        if (rpbVar3 != null) {
            rpbVar3.f();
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
        ep7 f = ep7.f(this.a);
        int i2 = ep7.G2;
        f.n(this, i2);
        this.a = i;
        ep7.f(i).b(this, i2);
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
