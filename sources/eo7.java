// default package

import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class eo7 extends View implements kvb {
    public float E;
    public final zm F;
    public final zm G;
    public final nvb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final zn e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final z51 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public eo7(Context context, nvb nvbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        zn znVar = new zn(false, false, false);
        this.e = znVar;
        this.r = new z51(this);
        this.s = -1;
        n63 n63Var = n63.h;
        this.F = new zm(this, 0L, 320L, n63Var);
        this.G = new zm(this, 0L, 320L, n63Var);
        znVar.setCallback(this);
        znVar.u(-1);
        znVar.b = 17;
        znVar.w(ul.M(16.0f));
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.N = ul.q.x;
        znVar.n(0.65f, 480L, n63Var);
        znVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = nvbVar;
        paint2.setColor(svb.w0(svb.Di, nvbVar));
        imageReceiver.q0(ul.M(6.0f));
        b7f.a(this);
    }

    public final void a(int i, int i2, final ufb ufbVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = ufbVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = ufbVar.O0.getPath();
            Utilities.g.b(new Runnable(this) { // from class: bo7
                public final /* synthetic */ eo7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    ufb ufbVar2 = ufbVar;
                    final eo7 eo7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(ufbVar2.O0.getPath(), options);
                            ufb.B(options, ul.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(ufbVar2.O0.getPath(), options);
                            ul.e3(new Runnable() { // from class: co7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    eo7 eo7Var2 = eo7Var;
                                    switch (b6) {
                                        case 0:
                                            eo7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            eo7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(ufbVar2.L.getPath(), options2);
                            ufb.B(options2, ul.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(ufbVar2.L.getPath(), options2);
                            ul.e3(new Runnable() { // from class: co7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    eo7 eo7Var2 = eo7Var;
                                    switch (b6) {
                                        case 0:
                                            eo7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            eo7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            return;
        }
        if (!ufbVar.K) {
            File file2 = ufbVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = ufbVar.L.getPath();
            Utilities.g.b(new Runnable(this) { // from class: bo7
                public final /* synthetic */ eo7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    ufb ufbVar2 = ufbVar;
                    final eo7 eo7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(ufbVar2.O0.getPath(), options);
                            ufb.B(options, ul.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(ufbVar2.O0.getPath(), options);
                            ul.e3(new Runnable() { // from class: co7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    eo7 eo7Var2 = eo7Var;
                                    switch (b6) {
                                        case 0:
                                            eo7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            eo7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(ufbVar2.L.getPath(), options2);
                            ufb.B(options2, ul.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(ufbVar2.L.getPath(), options2);
                            ul.e3(new Runnable() { // from class: co7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    eo7 eo7Var2 = eo7Var;
                                    switch (b6) {
                                        case 0:
                                            eo7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            eo7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
            return;
        }
        Bitmap bitmap = ufbVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = ufbVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, ufbVar.N)) {
                return;
            }
            String str2 = ufbVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(ufbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(ul.M(94.0f), ul.M(112.0f)), null);
                } catch (Exception unused) {
                }
            }
        }
        this.b.f0(bitmap);
    }

    public final void b(boolean z, boolean z2) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (!z2) {
            this.F.a(z);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float M = ul.M(2.0f);
        float M2 = ul.M(4.0f);
        float M3 = ul.M(94.0f);
        float M4 = ul.M(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        float M5 = ul.M(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(M5);
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = ul.P;
            rectF.set(ul.M(2.0f), ul.M(4.0f), ul.M(96.0f), ul.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), paint);
        }
        this.x = (getWidth() - ul.M(17.163f)) - ul.M(3.0f);
        this.y = ul.M(3.0f) + ul.M(17.833f);
        this.E = ul.M(12.833f);
        float d2 = this.G.d(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (d2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (d2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.E, paint2);
        }
        paint.setAlpha(yt7.d4);
        canvas.drawCircle(this.x, this.y, this.E - ul.M(1.0f), paint);
        if (d2 > 0.0f) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            zn znVar = this.e;
            znVar.o(f - f2, f3, f + f2, f3);
            znVar.C = (int) (d2 * 255.0f);
            znVar.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) ul.M(14.0f)) && motionEvent.getX() <= this.x + ((float) ul.M(14.0f)) && motionEvent.getY() >= this.y - ((float) ul.M(14.0f)) && motionEvent.getY() <= this.y + ((float) ul.M(14.0f));
        int action = motionEvent.getAction();
        z51 z51Var = this.r;
        if (action == 0) {
            z51Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (z51Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            z51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            z51Var.c(false);
        }
        return z51Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.d.setColor(svb.w0(svb.Di, this.a));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
