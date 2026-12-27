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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class sw7 extends View implements ypd {
    public float H;
    public final go I;
    public final go J;
    public final bqd a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final hp e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final o71 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public sw7(Context context, bqd bqdVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        hp hpVar = new hp(false, false, false);
        this.e = hpVar;
        this.r = new o71(this);
        this.s = -1;
        c93 c93Var = c93.h;
        this.I = new go(this, 0L, 320L, c93Var);
        this.J = new go(this, 0L, 320L, c93Var);
        hpVar.setCallback(this);
        hpVar.u(-1);
        hpVar.b = 17;
        hpVar.w(an.M(16.0f));
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.N = an.q.x;
        hpVar.n(0.65f, 480L, c93Var);
        hpVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = bqdVar;
        paint2.setColor(fqd.u0(fqd.xi, bqdVar));
        imageReceiver.p0(an.M(6.0f));
        y4h.a(this);
    }

    public final void a(int i, int i2, final vqb vqbVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = vqbVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = vqbVar.O0.getPath();
            Utilities.g.b(new Runnable(this) { // from class: pw7
                public final /* synthetic */ sw7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    vqb vqbVar2 = vqbVar;
                    final sw7 sw7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(vqbVar2.O0.getPath(), options);
                            vqb.B(options, an.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(vqbVar2.O0.getPath(), options);
                            an.h3(new Runnable() { // from class: qw7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    sw7 sw7Var2 = sw7Var;
                                    switch (b6) {
                                        case 0:
                                            sw7Var2.b.e0(bitmap);
                                            break;
                                        default:
                                            sw7Var2.b.e0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(vqbVar2.L.getPath(), options2);
                            vqb.B(options2, an.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(vqbVar2.L.getPath(), options2);
                            an.h3(new Runnable() { // from class: qw7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    sw7 sw7Var2 = sw7Var;
                                    switch (b6) {
                                        case 0:
                                            sw7Var2.b.e0(bitmap);
                                            break;
                                        default:
                                            sw7Var2.b.e0(bitmap);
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
        if (!vqbVar.K) {
            File file2 = vqbVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = vqbVar.L.getPath();
            Utilities.g.b(new Runnable(this) { // from class: pw7
                public final /* synthetic */ sw7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    vqb vqbVar2 = vqbVar;
                    final sw7 sw7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(vqbVar2.O0.getPath(), options);
                            vqb.B(options, an.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(vqbVar2.O0.getPath(), options);
                            an.h3(new Runnable() { // from class: qw7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    sw7 sw7Var2 = sw7Var;
                                    switch (b6) {
                                        case 0:
                                            sw7Var2.b.e0(bitmap);
                                            break;
                                        default:
                                            sw7Var2.b.e0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(vqbVar2.L.getPath(), options2);
                            vqb.B(options2, an.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(vqbVar2.L.getPath(), options2);
                            an.h3(new Runnable() { // from class: qw7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    sw7 sw7Var2 = sw7Var;
                                    switch (b6) {
                                        case 0:
                                            sw7Var2.b.e0(bitmap);
                                            break;
                                        default:
                                            sw7Var2.b.e0(bitmap);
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
        Bitmap bitmap = vqbVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = vqbVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, vqbVar.N)) {
                return;
            }
            String str2 = vqbVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(vqbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(an.M(94.0f), an.M(112.0f)), null);
                } catch (Exception unused) {
                }
            }
        }
        this.b.e0(bitmap);
    }

    public final void b(boolean z, boolean z2) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (!z2) {
            this.I.a(z);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float M = an.M(2.0f);
        float M2 = an.M(4.0f);
        float M3 = an.M(94.0f);
        float M4 = an.M(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        float M5 = an.M(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(M5);
        float e = this.I.e(this.f);
        if (e > 0.0f) {
            RectF rectF = an.P;
            rectF.set(an.M(2.0f), an.M(4.0f), an.M(96.0f), an.M(116.0f));
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), paint);
        }
        this.x = (getWidth() - an.M(17.163f)) - an.M(3.0f);
        this.y = an.M(3.0f) + an.M(17.833f);
        this.H = an.M(12.833f);
        float e2 = this.J.e(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (e2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.H, paint2);
        }
        paint.setAlpha(q28.d4);
        canvas.drawCircle(this.x, this.y, this.H - an.M(1.0f), paint);
        if (e2 > 0.0f) {
            float f = this.x;
            float f2 = this.H;
            float f3 = this.y;
            hp hpVar = this.e;
            hpVar.o(f - f2, f3, f + f2, f3);
            hpVar.C = (int) (e2 * 255.0f);
            hpVar.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) an.M(14.0f)) && motionEvent.getX() <= this.x + ((float) an.M(14.0f)) && motionEvent.getY() >= this.y - ((float) an.M(14.0f)) && motionEvent.getY() <= this.y + ((float) an.M(14.0f));
        int action = motionEvent.getAction();
        o71 o71Var = this.r;
        if (action == 0) {
            o71Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (o71Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            o71Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            o71Var.c(false);
        }
        return o71Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.d.setColor(fqd.u0(fqd.xi, this.a));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
