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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class tf6 extends FrameLayout implements RendererCommon.RendererEvents, zu7 {
    public long E;
    public k40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final nl3 b;
    public pvb c;
    public TextureView d;
    public zf6 e;
    public k91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final lf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public tf6(Context context, int i) {
        super(context);
        this.a = i;
        lf0 lf0Var = new lf0(context);
        this.s = lf0Var;
        lf0Var.setAlpha(0.75f);
        addView(lf0Var, k1f.e(-1, -1, dv7.D1));
        nl3 nl3Var = new nl3(context);
        this.b = nl3Var;
        nl3Var.setAlpha(0.0f);
        nl3Var.setVisibility(8);
        addView(nl3Var, k1f.e(-1, -1, dv7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                k91 k91Var = new k91(getContext());
                this.f = k91Var;
                addView(k91Var, indexOfChild, k1f.e(-1, -1, dv7.D1));
                zf6 zf6Var = new zf6(getContext(), new wr3((Object) this, (byte) 15));
                this.e = zf6Var;
                addView(zf6Var, indexOfChild + 1, k1f.e(-1, -1, dv7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, k1f.e(-1, -1, dv7.D1));
            pvb pvbVar = new pvb(getContext());
            this.c = pvbVar;
            pvbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, k1f.e(-1, -1, dv7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        zf6 zf6Var2 = this.e;
        if (zf6Var2 != null) {
            zf6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        pvb pvbVar2 = this.c;
        if (pvbVar2 == null) {
            pvbVar2 = null;
        }
        if (pvbVar2 != null) {
            pvbVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(sf6 sf6Var) {
        if (sf6Var instanceof jy9) {
            setStreamMode(true);
            ((jy9) sf6Var).L(this.e);
        } else if (sf6Var instanceof cy9) {
            setStreamMode(false);
            ((cy9) sf6Var).L(getSink());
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
        pvb pvbVar = this.c;
        if (pvbVar != null) {
            pvbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        nl3 nl3Var = this.b;
        nl3Var.setVisibility(0);
        l61 l61Var = (l61) nl3Var.d;
        nl3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(t63.h).setDuration(320L).withEndAction(new mjc((byte) 23, this, z)).start();
        l61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        l61Var.setOnClickListener(runnable == null ? null : new ln3(runnable, (byte) 6));
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sf6 sf6Var;
        qf6 qf6Var;
        if (i == dv7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            k40 k40Var = this.F;
            if (k40Var == null || (sf6Var = (sf6) k40Var.b) == null || sf6Var.j() != longValue) {
                return;
            }
            boolean p = ((sf6) this.F.b).p();
            if (((sf6) this.F.b).b()) {
                sf6 sf6Var2 = (sf6) this.F.b;
                Objects.requireNonNull(sf6Var2);
                qf6Var = new qf6(sf6Var2, (byte) 9);
            } else {
                qf6Var = null;
            }
            d(qf6Var, p);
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
        qf6 qf6Var;
        sf6 sf6Var;
        sf6 sf6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (k40Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(hf4.A(4), js8.n(j2, "live", ".jpg"));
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
                        mf4.g(e, true);
                    }
                    if (this.E != j) {
                        lf0 lf0Var = this.s;
                        if (j == 0) {
                            lf0Var.c();
                        } else {
                            String absolutePath = new File(hf4.A(i), js8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
                                ws5 l = ws5.l(this.a, 1, X1);
                                int c = X1 != null ? zc0.c(X1.id) : vo2.f(0.2f, -16777216, -1);
                                lf0Var.getImageReceiver().Y(ws5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.f(0.2f, c, -16777216), vo2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j));
                                ws5 a = ws5.a(1, M0);
                                int c2 = M0 != null ? zc0.c(M0.id) : vo2.f(0.2f, -16777216, -1);
                                lf0Var.getImageReceiver().Y(ws5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.f(0.2f, c2, -16777216), vo2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = k40Var;
                    if (this.y && k40Var != null && !k40Var.a) {
                        k40Var.a = true;
                        k40Var.m();
                    }
                    boolean z = k40Var == null && (sf6Var2 = (sf6) k40Var.b) != null && sf6Var2.p();
                    if (k40Var == null && (sf6Var = (sf6) k40Var.b) != null && sf6Var.b()) {
                        sf6 sf6Var3 = (sf6) k40Var.b;
                        Objects.requireNonNull(sf6Var3);
                        qf6Var = new qf6(sf6Var3, (byte) 9);
                    } else {
                        qf6Var = null;
                    }
                    d(qf6Var, z);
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
        qf6Var = null;
        d(qf6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                js8.t(textureView.animate().alpha(z ? 1.0f : 0.0f), t63.h, 320L);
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
            pvb pvbVar = this.c;
            if (pvbVar == null) {
                pvbVar = null;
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
            this.d.setTranslationY(k10.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
            b(pvbVar, measuredWidth, measuredHeight);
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
            addView(view, k1f.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        pvb pvbVar = this.c;
        if (pvbVar != null) {
            return pvbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        pvb pvbVar = this.c;
        if (pvbVar != null) {
            return pvbVar;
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
        dv7.f(this.a).b(this, dv7.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        pvb pvbVar = this.c;
        if (pvbVar != null) {
            pvbVar.e();
        }
        dv7.f(this.a).n(this, dv7.H2);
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
            pvb pvbVar = this.c;
            if (pvbVar == null) {
                pvbVar = null;
            }
            pvbVar.layout(0, 0, pvbVar.getMeasuredWidth(), pvbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            zf6 zf6Var = this.e;
            zf6Var.layout(0, 0, zf6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        pvb pvbVar = this.c;
        if (pvbVar != null) {
            pvbVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        pvb pvbVar2 = this.c;
        if (pvbVar2 == null) {
            pvbVar2 = null;
        }
        this.d.getLayoutParams().width = pvbVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = pvbVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        pvb pvbVar3 = this.c;
        if (pvbVar3 != null) {
            pvbVar3.f();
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
        dv7 f = dv7.f(this.a);
        int i2 = dv7.H2;
        f.n(this, i2);
        this.a = i;
        dv7.f(i).b(this, i2);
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
