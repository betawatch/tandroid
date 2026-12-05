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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class je6 extends FrameLayout implements RendererCommon.RendererEvents, nt7 {
    public long E;
    public a40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final dl3 b;
    public mub c;
    public TextureView d;
    public pe6 e;
    public z81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final bf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public je6(Context context, int i) {
        super(context);
        this.a = i;
        bf0 bf0Var = new bf0(context);
        this.s = bf0Var;
        bf0Var.setAlpha(0.75f);
        addView(bf0Var, j0f.e(-1, -1, rt7.D1));
        dl3 dl3Var = new dl3(context);
        this.b = dl3Var;
        dl3Var.setAlpha(0.0f);
        dl3Var.setVisibility(8);
        addView(dl3Var, j0f.e(-1, -1, rt7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                z81 z81Var = new z81(getContext());
                this.f = z81Var;
                addView(z81Var, indexOfChild, j0f.e(-1, -1, rt7.D1));
                pe6 pe6Var = new pe6(getContext(), new yi4((Object) this, (byte) 14));
                this.e = pe6Var;
                addView(pe6Var, indexOfChild + 1, j0f.e(-1, -1, rt7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, j0f.e(-1, -1, rt7.D1));
            mub mubVar = new mub(getContext());
            this.c = mubVar;
            mubVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, j0f.e(-1, -1, rt7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        pe6 pe6Var2 = this.e;
        if (pe6Var2 != null) {
            pe6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        mub mubVar2 = this.c;
        if (mubVar2 == null) {
            mubVar2 = null;
        }
        if (mubVar2 != null) {
            mubVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(ie6 ie6Var) {
        if (ie6Var instanceof cx9) {
            setStreamMode(true);
            ((cx9) ie6Var).L(this.e);
        } else if (ie6Var instanceof uw9) {
            setStreamMode(false);
            ((uw9) ie6Var).L(getSink());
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
        mub mubVar = this.c;
        if (mubVar != null) {
            mubVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        dl3 dl3Var = this.b;
        dl3Var.setVisibility(0);
        b61 b61Var = (b61) dl3Var.d;
        dl3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(j63.h).setDuration(320L).withEndAction(new mic((byte) 23, this, z)).start();
        b61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        b61Var.setOnClickListener(runnable == null ? null : new bn3(runnable, (byte) 6));
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ie6 ie6Var;
        ge6 ge6Var;
        if (i == rt7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            a40 a40Var = this.F;
            if (a40Var == null || (ie6Var = (ie6) a40Var.b) == null || ie6Var.j() != longValue) {
                return;
            }
            boolean p = ((ie6) this.F.b).p();
            if (((ie6) this.F.b).b()) {
                ie6 ie6Var2 = (ie6) this.F.b;
                Objects.requireNonNull(ie6Var2);
                ge6Var = new ge6(ie6Var2, (byte) 9);
            } else {
                ge6Var = null;
            }
            d(ge6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!pl.n0) {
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
        if (!pl.n0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, a40 a40Var) {
        int i;
        ge6 ge6Var;
        ie6 ie6Var;
        ie6 ie6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (a40Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(ze4.A(4), xq8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = pl.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * pl.M(100.0f));
                    } else {
                        i = 4;
                        M = pl.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * pl.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, pl.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    if (this.E != j) {
                        bf0 bf0Var = this.s;
                        if (j == 0) {
                            bf0Var.b();
                        } else {
                            String absolutePath = new File(ze4.A(i), xq8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(j));
                                lr5 l = lr5.l(this.a, 1, X1);
                                int c = X1 != null ? pc0.c(X1.id) : mo2.f(0.2f, -16777216, -1);
                                bf0Var.getImageReceiver().Y(lr5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, c, -16777216), mo2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-j));
                                lr5 a = lr5.a(1, M0);
                                int c2 = M0 != null ? pc0.c(M0.id) : mo2.f(0.2f, -16777216, -1);
                                bf0Var.getImageReceiver().Y(lr5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.f(0.2f, c2, -16777216), mo2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = a40Var;
                    if (this.y && a40Var != null && !a40Var.a) {
                        a40Var.a = true;
                        a40Var.m();
                    }
                    boolean z = a40Var == null && (ie6Var2 = (ie6) a40Var.b) != null && ie6Var2.p();
                    if (a40Var == null && (ie6Var = (ie6) a40Var.b) != null && ie6Var.b()) {
                        ie6 ie6Var3 = (ie6) a40Var.b;
                        Objects.requireNonNull(ie6Var3);
                        ge6Var = new ge6(ie6Var3, (byte) 9);
                    } else {
                        ge6Var = null;
                    }
                    d(ge6Var, z);
                }
            }
        }
        i = 4;
        if (this.E != j) {
        }
        this.E = j;
        this.F = a40Var;
        if (this.y) {
            a40Var.a = true;
            a40Var.m();
        }
        if (a40Var == null) {
        }
        if (a40Var == null) {
        }
        ge6Var = null;
        d(ge6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                xq8.t(textureView.animate().alpha(z ? 1.0f : 0.0f), j63.h, 320L);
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
            mub mubVar = this.c;
            if (mubVar == null) {
                mubVar = null;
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
            this.d.setTranslationY(a10.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
            b(mubVar, measuredWidth, measuredHeight);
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
            addView(view, j0f.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        mub mubVar = this.c;
        if (mubVar != null) {
            return mubVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        mub mubVar = this.c;
        if (mubVar != null) {
            return mubVar;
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
        rt7.f(this.a).b(this, rt7.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        mub mubVar = this.c;
        if (mubVar != null) {
            mubVar.e();
        }
        rt7.f(this.a).n(this, rt7.H2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            a40 a40Var = this.F;
            if (a40Var != null && !a40Var.a) {
                a40Var.a = true;
                a40Var.m();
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
            mub mubVar = this.c;
            if (mubVar == null) {
                mubVar = null;
            }
            mubVar.layout(0, 0, mubVar.getMeasuredWidth(), mubVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            pe6 pe6Var = this.e;
            pe6Var.layout(0, 0, pe6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        mub mubVar = this.c;
        if (mubVar != null) {
            mubVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        mub mubVar2 = this.c;
        if (mubVar2 == null) {
            mubVar2 = null;
        }
        this.d.getLayoutParams().width = mubVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = mubVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        mub mubVar3 = this.c;
        if (mubVar3 != null) {
            mubVar3.f();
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
        rt7 f = rt7.f(this.a);
        int i2 = rt7.H2;
        f.n(this, i2);
        this.a = i;
        rt7.f(i).b(this, i2);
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
