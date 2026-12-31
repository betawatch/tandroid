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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class cn7 extends View implements tue {
    public float H;
    public final un I;
    public final un J;
    public final wue a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final wo e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final a61 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public cn7(Context context, wue wueVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        wo woVar = new wo(false, false, false);
        this.e = woVar;
        this.r = new a61(this);
        this.s = -1;
        t43 t43Var = t43.h;
        this.I = new un(this, 0L, 320L, t43Var);
        this.J = new un(this, 0L, 320L, t43Var);
        woVar.setCallback(this);
        woVar.u(-1);
        woVar.b = 17;
        woVar.w(pm.M(16.0f));
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.N = pm.q.x;
        woVar.n(0.65f, 480L, t43Var);
        woVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = wueVar;
        paint2.setColor(ave.u0(ave.xi, wueVar));
        imageReceiver.o0(pm.M(6.0f));
        u8i.a(this);
    }

    public final void a(int i, int i2, final bbb bbbVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = bbbVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = bbbVar.O0.getPath();
            Utilities.g.b(new Runnable(this) { // from class: zm7
                public final /* synthetic */ cn7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    bbb bbbVar2 = bbbVar;
                    final cn7 cn7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(bbbVar2.O0.getPath(), options);
                            bbb.B(options, pm.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(bbbVar2.O0.getPath(), options);
                            pm.h3(new Runnable() { // from class: an7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    cn7 cn7Var2 = cn7Var;
                                    switch (b6) {
                                        case 0:
                                            cn7Var2.b.d0(bitmap);
                                            break;
                                        default:
                                            cn7Var2.b.d0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(bbbVar2.L.getPath(), options2);
                            bbb.B(options2, pm.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(bbbVar2.L.getPath(), options2);
                            pm.h3(new Runnable() { // from class: an7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    cn7 cn7Var2 = cn7Var;
                                    switch (b6) {
                                        case 0:
                                            cn7Var2.b.d0(bitmap);
                                            break;
                                        default:
                                            cn7Var2.b.d0(bitmap);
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
        if (!bbbVar.K) {
            File file2 = bbbVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = bbbVar.L.getPath();
            Utilities.g.b(new Runnable(this) { // from class: zm7
                public final /* synthetic */ cn7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    bbb bbbVar2 = bbbVar;
                    final cn7 cn7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(bbbVar2.O0.getPath(), options);
                            bbb.B(options, pm.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(bbbVar2.O0.getPath(), options);
                            pm.h3(new Runnable() { // from class: an7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    cn7 cn7Var2 = cn7Var;
                                    switch (b6) {
                                        case 0:
                                            cn7Var2.b.d0(bitmap);
                                            break;
                                        default:
                                            cn7Var2.b.d0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(bbbVar2.L.getPath(), options2);
                            bbb.B(options2, pm.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(bbbVar2.L.getPath(), options2);
                            pm.h3(new Runnable() { // from class: an7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    cn7 cn7Var2 = cn7Var;
                                    switch (b6) {
                                        case 0:
                                            cn7Var2.b.d0(bitmap);
                                            break;
                                        default:
                                            cn7Var2.b.d0(bitmap);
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
        Bitmap bitmap = bbbVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = bbbVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, bbbVar.N)) {
                return;
            }
            String str2 = bbbVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(bbbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(pm.M(94.0f), pm.M(112.0f)), null);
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
        float M = pm.M(2.0f);
        float M2 = pm.M(4.0f);
        float M3 = pm.M(94.0f);
        float M4 = pm.M(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        float M5 = pm.M(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(M5);
        float e = this.I.e(this.f);
        if (e > 0.0f) {
            RectF rectF = pm.P;
            rectF.set(pm.M(2.0f), pm.M(4.0f), pm.M(96.0f), pm.M(116.0f));
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
        }
        this.x = (getWidth() - pm.M(17.163f)) - pm.M(3.0f);
        this.y = pm.M(3.0f) + pm.M(17.833f);
        this.H = pm.M(12.833f);
        float e2 = this.J.e(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (e2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.H, paint2);
        }
        paint.setAlpha(ws7.d4);
        canvas.drawCircle(this.x, this.y, this.H - pm.M(1.0f), paint);
        if (e2 > 0.0f) {
            float f = this.x;
            float f2 = this.H;
            float f3 = this.y;
            wo woVar = this.e;
            woVar.o(f - f2, f3, f + f2, f3);
            woVar.C = (int) (e2 * 255.0f);
            woVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) pm.M(14.0f)) && motionEvent.getX() <= this.x + ((float) pm.M(14.0f)) && motionEvent.getY() >= this.y - ((float) pm.M(14.0f)) && motionEvent.getY() <= this.y + ((float) pm.M(14.0f));
        int action = motionEvent.getAction();
        a61 a61Var = this.r;
        if (action == 0) {
            a61Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (a61Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            a61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            a61Var.c(false);
        }
        return a61Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.d.setColor(ave.u0(ave.xi, this.a));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
