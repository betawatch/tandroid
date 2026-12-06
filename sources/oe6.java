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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class oe6 extends FrameLayout implements RendererCommon.RendererEvents, ut7 {
    public long E;
    public f40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final jl3 b;
    public tub c;
    public TextureView d;
    public ue6 e;
    public e91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final gf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public oe6(Context context, int i) {
        super(context);
        this.a = i;
        gf0 gf0Var = new gf0(context);
        this.s = gf0Var;
        gf0Var.setAlpha(0.75f);
        addView(gf0Var, n0f.e(-1, -1, yt7.D1));
        jl3 jl3Var = new jl3(context);
        this.b = jl3Var;
        jl3Var.setAlpha(0.0f);
        jl3Var.setVisibility(8);
        addView(jl3Var, n0f.e(-1, -1, yt7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                e91 e91Var = new e91(getContext());
                this.f = e91Var;
                addView(e91Var, indexOfChild, n0f.e(-1, -1, yt7.D1));
                ue6 ue6Var = new ue6(getContext(), new kt4((Object) this, (byte) 10));
                this.e = ue6Var;
                addView(ue6Var, indexOfChild + 1, n0f.e(-1, -1, yt7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, n0f.e(-1, -1, yt7.D1));
            tub tubVar = new tub(getContext());
            this.c = tubVar;
            tubVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, n0f.e(-1, -1, yt7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        ue6 ue6Var2 = this.e;
        if (ue6Var2 != null) {
            ue6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        tub tubVar2 = this.c;
        if (tubVar2 == null) {
            tubVar2 = null;
        }
        if (tubVar2 != null) {
            tubVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(ne6 ne6Var) {
        if (ne6Var instanceof nx9) {
            setStreamMode(true);
            ((nx9) ne6Var).L(this.e);
        } else if (ne6Var instanceof fx9) {
            setStreamMode(false);
            ((fx9) ne6Var).L(getSink());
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
        tub tubVar = this.c;
        if (tubVar != null) {
            tubVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        jl3 jl3Var = this.b;
        jl3Var.setVisibility(0);
        g61 g61Var = (g61) jl3Var.d;
        jl3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(n63.h).setDuration(320L).withEndAction(new tic((byte) 23, this, z)).start();
        g61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        g61Var.setOnClickListener(runnable == null ? null : new hn3(runnable, (byte) 6));
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ne6 ne6Var;
        le6 le6Var;
        if (i == yt7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            f40 f40Var = this.F;
            if (f40Var == null || (ne6Var = (ne6) f40Var.b) == null || ne6Var.j() != longValue) {
                return;
            }
            boolean p = ((ne6) this.F.b).p();
            if (((ne6) this.F.b).b()) {
                ne6 ne6Var2 = (ne6) this.F.b;
                Objects.requireNonNull(ne6Var2);
                le6Var = new le6(ne6Var2, (byte) 9);
            } else {
                le6Var = null;
            }
            d(le6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!ul.n0) {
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
        if (!ul.n0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, f40 f40Var) {
        int i;
        le6 le6Var;
        ne6 ne6Var;
        ne6 ne6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (f40Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(df4.A(4), er8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = ul.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * ul.M(100.0f));
                    } else {
                        i = 4;
                        M = ul.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * ul.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, ul.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                    if (this.E != j) {
                        gf0 gf0Var = this.s;
                        if (j == 0) {
                            gf0Var.c();
                        } else {
                            String absolutePath = new File(df4.A(i), er8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
                                sr5 l = sr5.l(this.a, 1, X1);
                                int c = X1 != null ? uc0.c(X1.id) : qo2.f(0.2f, -16777216, -1);
                                gf0Var.getImageReceiver().Y(sr5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{qo2.f(0.2f, c, -16777216), qo2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j));
                                sr5 a = sr5.a(1, M0);
                                int c2 = M0 != null ? uc0.c(M0.id) : qo2.f(0.2f, -16777216, -1);
                                gf0Var.getImageReceiver().Y(sr5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{qo2.f(0.2f, c2, -16777216), qo2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = f40Var;
                    if (this.y && f40Var != null && !f40Var.a) {
                        f40Var.a = true;
                        f40Var.m();
                    }
                    boolean z = f40Var == null && (ne6Var2 = (ne6) f40Var.b) != null && ne6Var2.p();
                    if (f40Var == null && (ne6Var = (ne6) f40Var.b) != null && ne6Var.b()) {
                        ne6 ne6Var3 = (ne6) f40Var.b;
                        Objects.requireNonNull(ne6Var3);
                        le6Var = new le6(ne6Var3, (byte) 9);
                    } else {
                        le6Var = null;
                    }
                    d(le6Var, z);
                }
            }
        }
        i = 4;
        if (this.E != j) {
        }
        this.E = j;
        this.F = f40Var;
        if (this.y) {
            f40Var.a = true;
            f40Var.m();
        }
        if (f40Var == null) {
        }
        if (f40Var == null) {
        }
        le6Var = null;
        d(le6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                er8.t(textureView.animate().alpha(z ? 1.0f : 0.0f), n63.h, 320L);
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
            tub tubVar = this.c;
            if (tubVar == null) {
                tubVar = null;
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
            this.d.setTranslationY(f10.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
            b(tubVar, measuredWidth, measuredHeight);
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
            addView(view, n0f.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        tub tubVar = this.c;
        if (tubVar != null) {
            return tubVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        tub tubVar = this.c;
        if (tubVar != null) {
            return tubVar;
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
        yt7.f(this.a).b(this, yt7.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        tub tubVar = this.c;
        if (tubVar != null) {
            tubVar.e();
        }
        yt7.f(this.a).n(this, yt7.H2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            f40 f40Var = this.F;
            if (f40Var != null && !f40Var.a) {
                f40Var.a = true;
                f40Var.m();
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
            tub tubVar = this.c;
            if (tubVar == null) {
                tubVar = null;
            }
            tubVar.layout(0, 0, tubVar.getMeasuredWidth(), tubVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            ue6 ue6Var = this.e;
            ue6Var.layout(0, 0, ue6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        tub tubVar = this.c;
        if (tubVar != null) {
            tubVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        tub tubVar2 = this.c;
        if (tubVar2 == null) {
            tubVar2 = null;
        }
        this.d.getLayoutParams().width = tubVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = tubVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        tub tubVar3 = this.c;
        if (tubVar3 != null) {
            tubVar3.f();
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
        yt7 f = yt7.f(this.a);
        int i2 = yt7.H2;
        f.n(this, i2);
        this.a = i;
        yt7.f(i).b(this, i2);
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
