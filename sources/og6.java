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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class og6 extends FrameLayout implements RendererCommon.RendererEvents, kv7 {
    public long E;
    public k40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final zl3 b;
    public ywb c;
    public TextureView d;
    public ug6 e;
    public n91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final mf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public og6(Context context, int i) {
        super(context);
        this.a = i;
        mf0 mf0Var = new mf0(context);
        this.s = mf0Var;
        mf0Var.setAlpha(0.75f);
        addView(mf0Var, x2f.e(-1, -1, ov7.D1));
        zl3 zl3Var = new zl3(context);
        this.b = zl3Var;
        zl3Var.setAlpha(0.0f);
        zl3Var.setVisibility(8);
        addView(zl3Var, x2f.e(-1, -1, ov7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                n91 n91Var = new n91(getContext());
                this.f = n91Var;
                addView(n91Var, indexOfChild, x2f.e(-1, -1, ov7.D1));
                ug6 ug6Var = new ug6(getContext(), new ul4((Object) this, (byte) 14));
                this.e = ug6Var;
                addView(ug6Var, indexOfChild + 1, x2f.e(-1, -1, ov7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, x2f.e(-1, -1, ov7.D1));
            ywb ywbVar = new ywb(getContext());
            this.c = ywbVar;
            ywbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, x2f.e(-1, -1, ov7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        ug6 ug6Var2 = this.e;
        if (ug6Var2 != null) {
            ug6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        ywb ywbVar2 = this.c;
        if (ywbVar2 == null) {
            ywbVar2 = null;
        }
        if (ywbVar2 != null) {
            ywbVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(ng6 ng6Var) {
        if (ng6Var instanceof fz9) {
            setStreamMode(true);
            ((fz9) ng6Var).L(this.e);
        } else if (ng6Var instanceof yy9) {
            setStreamMode(false);
            ((yy9) ng6Var).L(getSink());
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
        ywb ywbVar = this.c;
        if (ywbVar != null) {
            ywbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        zl3 zl3Var = this.b;
        zl3Var.setVisibility(0);
        o61 o61Var = (o61) zl3Var.d;
        zl3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(new vkc((byte) 23, this, z)).start();
        o61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        o61Var.setOnClickListener(runnable == null ? null : new xn3(runnable, (byte) 6));
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ng6 ng6Var;
        lg6 lg6Var;
        if (i == ov7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            k40 k40Var = this.F;
            if (k40Var == null || (ng6Var = (ng6) k40Var.b) == null || ng6Var.j() != longValue) {
                return;
            }
            boolean p = ((ng6) this.F.b).p();
            if (((ng6) this.F.b).b()) {
                ng6 ng6Var2 = (ng6) this.F.b;
                Objects.requireNonNull(ng6Var2);
                lg6Var = new lg6(ng6Var2, (byte) 9);
            } else {
                lg6Var = null;
            }
            d(lg6Var, p);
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
        lg6 lg6Var;
        ng6 ng6Var;
        ng6 ng6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (k40Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(uf4.A(4), zs8.n(j2, "live", ".jpg"));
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
                        zf4.g(e, true);
                    }
                    if (this.E != j) {
                        mf0 mf0Var = this.s;
                        if (j == 0) {
                            mf0Var.c();
                        } else {
                            String absolutePath = new File(uf4.A(i), zs8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(j));
                                qt5 l = qt5.l(this.a, 1, X1);
                                int c = X1 != null ? ad0.c(X1.id) : hp2.f(0.2f, -16777216, -1);
                                mf0Var.getImageReceiver().Y(qt5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.f(0.2f, c, -16777216), hp2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-j));
                                qt5 a = qt5.a(1, M0);
                                int c2 = M0 != null ? ad0.c(M0.id) : hp2.f(0.2f, -16777216, -1);
                                mf0Var.getImageReceiver().Y(qt5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.f(0.2f, c2, -16777216), hp2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = k40Var;
                    if (this.y && k40Var != null && !k40Var.a) {
                        k40Var.a = true;
                        k40Var.m();
                    }
                    boolean z = k40Var == null && (ng6Var2 = (ng6) k40Var.b) != null && ng6Var2.p();
                    if (k40Var == null && (ng6Var = (ng6) k40Var.b) != null && ng6Var.b()) {
                        ng6 ng6Var3 = (ng6) k40Var.b;
                        Objects.requireNonNull(ng6Var3);
                        lg6Var = new lg6(ng6Var3, (byte) 9);
                    } else {
                        lg6Var = null;
                    }
                    d(lg6Var, z);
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
        lg6Var = null;
        d(lg6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                zs8.u(textureView.animate().alpha(z ? 1.0f : 0.0f), f73.h, 320L);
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
            ywb ywbVar = this.c;
            if (ywbVar == null) {
                ywbVar = null;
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
            b(ywbVar, measuredWidth, measuredHeight);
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
            addView(view, x2f.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        ywb ywbVar = this.c;
        if (ywbVar != null) {
            return ywbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        ywb ywbVar = this.c;
        if (ywbVar != null) {
            return ywbVar;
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
        ov7.f(this.a).b(this, ov7.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        ywb ywbVar = this.c;
        if (ywbVar != null) {
            ywbVar.e();
        }
        ov7.f(this.a).n(this, ov7.H2);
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
            ywb ywbVar = this.c;
            if (ywbVar == null) {
                ywbVar = null;
            }
            ywbVar.layout(0, 0, ywbVar.getMeasuredWidth(), ywbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            ug6 ug6Var = this.e;
            ug6Var.layout(0, 0, ug6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        ywb ywbVar = this.c;
        if (ywbVar != null) {
            ywbVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        ywb ywbVar2 = this.c;
        if (ywbVar2 == null) {
            ywbVar2 = null;
        }
        this.d.getLayoutParams().width = ywbVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = ywbVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        ywb ywbVar3 = this.c;
        if (ywbVar3 != null) {
            ywbVar3.f();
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
        ov7 f = ov7.f(this.a);
        int i2 = ov7.H2;
        f.n(this, i2);
        this.a = i;
        ov7.f(i).b(this, i2);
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
