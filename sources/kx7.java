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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class kx7 extends View implements e8c {
    public float H;
    public final io I;
    public final io J;
    public final h8c a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final jp e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final v71 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public kx7(Context context, h8c h8cVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        jp jpVar = new jp(false, false, false);
        this.e = jpVar;
        this.r = new v71(this);
        this.s = -1;
        m93 m93Var = m93.h;
        this.I = new io(this, 0L, 320L, m93Var);
        this.J = new io(this, 0L, 320L, m93Var);
        jpVar.setCallback(this);
        jpVar.u(-1);
        jpVar.b = 17;
        jpVar.w(cn.M(16.0f));
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.N = cn.q.x;
        jpVar.n(0.65f, 480L, m93Var);
        jpVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = h8cVar;
        paint2.setColor(l8c.u0(l8c.xi, h8cVar));
        imageReceiver.p0(cn.M(6.0f));
        anf.a(this);
    }

    public final void a(int i, int i2, final bsb bsbVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = bsbVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = bsbVar.O0.getPath();
            Utilities.g.b(new Runnable(this) { // from class: hx7
                public final /* synthetic */ kx7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    bsb bsbVar2 = bsbVar;
                    final kx7 kx7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(bsbVar2.O0.getPath(), options);
                            bsb.B(options, cn.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(bsbVar2.O0.getPath(), options);
                            cn.g3(new Runnable() { // from class: ix7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    kx7 kx7Var2 = kx7Var;
                                    switch (b6) {
                                        case 0:
                                            kx7Var2.b.e0(bitmap);
                                            break;
                                        default:
                                            kx7Var2.b.e0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(bsbVar2.L.getPath(), options2);
                            bsb.B(options2, cn.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(bsbVar2.L.getPath(), options2);
                            cn.g3(new Runnable() { // from class: ix7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    kx7 kx7Var2 = kx7Var;
                                    switch (b6) {
                                        case 0:
                                            kx7Var2.b.e0(bitmap);
                                            break;
                                        default:
                                            kx7Var2.b.e0(bitmap);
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
        if (!bsbVar.K) {
            File file2 = bsbVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = bsbVar.L.getPath();
            Utilities.g.b(new Runnable(this) { // from class: hx7
                public final /* synthetic */ kx7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    bsb bsbVar2 = bsbVar;
                    final kx7 kx7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(bsbVar2.O0.getPath(), options);
                            bsb.B(options, cn.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(bsbVar2.O0.getPath(), options);
                            cn.g3(new Runnable() { // from class: ix7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    kx7 kx7Var2 = kx7Var;
                                    switch (b6) {
                                        case 0:
                                            kx7Var2.b.e0(bitmap);
                                            break;
                                        default:
                                            kx7Var2.b.e0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(bsbVar2.L.getPath(), options2);
                            bsb.B(options2, cn.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(bsbVar2.L.getPath(), options2);
                            cn.g3(new Runnable() { // from class: ix7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    kx7 kx7Var2 = kx7Var;
                                    switch (b6) {
                                        case 0:
                                            kx7Var2.b.e0(bitmap);
                                            break;
                                        default:
                                            kx7Var2.b.e0(bitmap);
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
        Bitmap bitmap = bsbVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = bsbVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, bsbVar.N)) {
                return;
            }
            String str2 = bsbVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(bsbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(cn.M(94.0f), cn.M(112.0f)), null);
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
        float M = cn.M(2.0f);
        float M2 = cn.M(4.0f);
        float M3 = cn.M(94.0f);
        float M4 = cn.M(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        float M5 = cn.M(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(M5);
        float e = this.I.e(this.f);
        if (e > 0.0f) {
            RectF rectF = cn.P;
            rectF.set(cn.M(2.0f), cn.M(4.0f), cn.M(96.0f), cn.M(116.0f));
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
        }
        this.x = (getWidth() - cn.M(17.163f)) - cn.M(3.0f);
        this.y = cn.M(3.0f) + cn.M(17.833f);
        this.H = cn.M(12.833f);
        float e2 = this.J.e(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (e2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.H, paint2);
        }
        paint.setAlpha(j38.d4);
        canvas.drawCircle(this.x, this.y, this.H - cn.M(1.0f), paint);
        if (e2 > 0.0f) {
            float f = this.x;
            float f2 = this.H;
            float f3 = this.y;
            jp jpVar = this.e;
            jpVar.o(f - f2, f3, f + f2, f3);
            jpVar.C = (int) (e2 * 255.0f);
            jpVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) cn.M(14.0f)) && motionEvent.getX() <= this.x + ((float) cn.M(14.0f)) && motionEvent.getY() >= this.y - ((float) cn.M(14.0f)) && motionEvent.getY() <= this.y + ((float) cn.M(14.0f));
        int action = motionEvent.getAction();
        v71 v71Var = this.r;
        if (action == 0) {
            v71Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (v71Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            v71Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            v71Var.c(false);
        }
        return v71Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.d.setColor(l8c.u0(l8c.xi, this.a));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
