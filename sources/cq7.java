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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class cq7 extends View implements tie {
    public float H;
    public final sn I;
    public final sn J;
    public final wie a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final uo e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final l61 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public cq7(Context context, wie wieVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        uo uoVar = new uo(false, false, false);
        this.e = uoVar;
        this.r = new l61(this);
        this.s = -1;
        h63 h63Var = h63.h;
        this.I = new sn(this, 0L, 320L, h63Var);
        this.J = new sn(this, 0L, 320L, h63Var);
        uoVar.setCallback(this);
        uoVar.u(-1);
        uoVar.b = 17;
        uoVar.w(nm.M(16.0f));
        uoVar.x(nm.r1("fonts/num.otf"));
        uoVar.N = nm.q.x;
        uoVar.n(0.65f, 480L, h63Var);
        uoVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = wieVar;
        paint2.setColor(aje.u0(aje.xi, wieVar));
        imageReceiver.o0(nm.M(6.0f));
        cxh.a(this);
    }

    public final void a(int i, int i2, final kgb kgbVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = kgbVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = kgbVar.O0.getPath();
            Utilities.g.b(new Runnable(this) { // from class: zp7
                public final /* synthetic */ cq7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    kgb kgbVar2 = kgbVar;
                    final cq7 cq7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(kgbVar2.O0.getPath(), options);
                            kgb.B(options, nm.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(kgbVar2.O0.getPath(), options);
                            nm.h3(new Runnable() { // from class: aq7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    cq7 cq7Var2 = cq7Var;
                                    switch (b6) {
                                        case 0:
                                            cq7Var2.b.d0(bitmap);
                                            break;
                                        default:
                                            cq7Var2.b.d0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(kgbVar2.L.getPath(), options2);
                            kgb.B(options2, nm.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(kgbVar2.L.getPath(), options2);
                            nm.h3(new Runnable() { // from class: aq7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    cq7 cq7Var2 = cq7Var;
                                    switch (b6) {
                                        case 0:
                                            cq7Var2.b.d0(bitmap);
                                            break;
                                        default:
                                            cq7Var2.b.d0(bitmap);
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
        if (!kgbVar.K) {
            File file2 = kgbVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = kgbVar.L.getPath();
            Utilities.g.b(new Runnable(this) { // from class: zp7
                public final /* synthetic */ cq7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    kgb kgbVar2 = kgbVar;
                    final cq7 cq7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(kgbVar2.O0.getPath(), options);
                            kgb.B(options, nm.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(kgbVar2.O0.getPath(), options);
                            nm.h3(new Runnable() { // from class: aq7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    cq7 cq7Var2 = cq7Var;
                                    switch (b6) {
                                        case 0:
                                            cq7Var2.b.d0(bitmap);
                                            break;
                                        default:
                                            cq7Var2.b.d0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(kgbVar2.L.getPath(), options2);
                            kgb.B(options2, nm.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(kgbVar2.L.getPath(), options2);
                            nm.h3(new Runnable() { // from class: aq7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    cq7 cq7Var2 = cq7Var;
                                    switch (b6) {
                                        case 0:
                                            cq7Var2.b.d0(bitmap);
                                            break;
                                        default:
                                            cq7Var2.b.d0(bitmap);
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
        Bitmap bitmap = kgbVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = kgbVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, kgbVar.N)) {
                return;
            }
            String str2 = kgbVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(kgbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(nm.M(94.0f), nm.M(112.0f)), null);
                } catch (Exception unused) {
                }
            }
        }
        this.b.d0(bitmap);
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
        float M = nm.M(2.0f);
        float M2 = nm.M(4.0f);
        float M3 = nm.M(94.0f);
        float M4 = nm.M(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        float M5 = nm.M(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(M5);
        float e = this.I.e(this.f);
        if (e > 0.0f) {
            RectF rectF = nm.P;
            rectF.set(nm.M(2.0f), nm.M(4.0f), nm.M(96.0f), nm.M(116.0f));
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), paint);
        }
        this.x = (getWidth() - nm.M(17.163f)) - nm.M(3.0f);
        this.y = nm.M(3.0f) + nm.M(17.833f);
        this.H = nm.M(12.833f);
        float e2 = this.J.e(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (e2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.H, paint2);
        }
        paint.setAlpha(yv7.d4);
        canvas.drawCircle(this.x, this.y, this.H - nm.M(1.0f), paint);
        if (e2 > 0.0f) {
            float f = this.x;
            float f2 = this.H;
            float f3 = this.y;
            uo uoVar = this.e;
            uoVar.o(f - f2, f3, f + f2, f3);
            uoVar.C = (int) (e2 * 255.0f);
            uoVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) nm.M(14.0f)) && motionEvent.getX() <= this.x + ((float) nm.M(14.0f)) && motionEvent.getY() >= this.y - ((float) nm.M(14.0f)) && motionEvent.getY() <= this.y + ((float) nm.M(14.0f));
        int action = motionEvent.getAction();
        l61 l61Var = this.r;
        if (action == 0) {
            l61Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (l61Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            l61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            l61Var.c(false);
        }
        return l61Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.d.setColor(aje.u0(aje.xi, this.a));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
