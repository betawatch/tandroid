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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class mn7 extends View implements otb {
    public float E;
    public final tm F;
    public final tm G;
    public final rtb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final tn e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final t51 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public mn7(Context context, rtb rtbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        tn tnVar = new tn(false, false, false);
        this.e = tnVar;
        this.r = new t51(this);
        this.s = -1;
        j63 j63Var = j63.h;
        this.F = new tm(this, 0L, 320L, j63Var);
        this.G = new tm(this, 0L, 320L, j63Var);
        tnVar.setCallback(this);
        tnVar.u(-1);
        tnVar.b = 17;
        tnVar.w(ol.M(16.0f));
        tnVar.x(ol.o1("fonts/num.otf"));
        tnVar.N = ol.q.x;
        tnVar.n(0.65f, 480L, j63Var);
        tnVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = rtbVar;
        paint2.setColor(wtb.v0(wtb.Fi, rtbVar));
        imageReceiver.q0(ol.M(6.0f));
        d5f.a(this);
    }

    public final void a(int i, int i2, final vdb vdbVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = vdbVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = vdbVar.O0.getPath();
            Utilities.g.c(new Runnable(this) { // from class: jn7
                public final /* synthetic */ mn7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    vdb vdbVar2 = vdbVar;
                    final mn7 mn7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(vdbVar2.O0.getPath(), options);
                            vdb.B(options, ol.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(vdbVar2.O0.getPath(), options);
                            ol.d3(new Runnable() { // from class: kn7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    mn7 mn7Var2 = mn7Var;
                                    switch (b6) {
                                        case 0:
                                            mn7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            mn7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(vdbVar2.L.getPath(), options2);
                            vdb.B(options2, ol.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(vdbVar2.L.getPath(), options2);
                            ol.d3(new Runnable() { // from class: kn7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    mn7 mn7Var2 = mn7Var;
                                    switch (b6) {
                                        case 0:
                                            mn7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            mn7Var2.b.f0(bitmap);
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
        if (!vdbVar.K) {
            File file2 = vdbVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = vdbVar.L.getPath();
            Utilities.g.c(new Runnable(this) { // from class: jn7
                public final /* synthetic */ mn7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    vdb vdbVar2 = vdbVar;
                    final mn7 mn7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(vdbVar2.O0.getPath(), options);
                            vdb.B(options, ol.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(vdbVar2.O0.getPath(), options);
                            ol.d3(new Runnable() { // from class: kn7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    mn7 mn7Var2 = mn7Var;
                                    switch (b6) {
                                        case 0:
                                            mn7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            mn7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(vdbVar2.L.getPath(), options2);
                            vdb.B(options2, ol.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(vdbVar2.L.getPath(), options2);
                            ol.d3(new Runnable() { // from class: kn7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    mn7 mn7Var2 = mn7Var;
                                    switch (b6) {
                                        case 0:
                                            mn7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            mn7Var2.b.f0(bitmap);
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
        Bitmap bitmap = vdbVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = vdbVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, vdbVar.N)) {
                return;
            }
            String str2 = vdbVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(vdbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(ol.M(94.0f), ol.M(112.0f)), null);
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
        float M = ol.M(2.0f);
        float M2 = ol.M(4.0f);
        float M3 = ol.M(94.0f);
        float M4 = ol.M(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        float M5 = ol.M(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(M5);
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = ol.P;
            rectF.set(ol.M(2.0f), ol.M(4.0f), ol.M(96.0f), ol.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
        }
        this.x = (getWidth() - ol.M(17.163f)) - ol.M(3.0f);
        this.y = ol.M(3.0f) + ol.M(17.833f);
        this.E = ol.M(12.833f);
        float d2 = this.G.d(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (d2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (d2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.E, paint2);
        }
        paint.setAlpha(ds7.d4);
        canvas.drawCircle(this.x, this.y, this.E - ol.M(1.0f), paint);
        if (d2 > 0.0f) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            tn tnVar = this.e;
            tnVar.o(f - f2, f3, f + f2, f3);
            tnVar.C = (int) (d2 * 255.0f);
            tnVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) ol.M(14.0f)) && motionEvent.getX() <= this.x + ((float) ol.M(14.0f)) && motionEvent.getY() >= this.y - ((float) ol.M(14.0f)) && motionEvent.getY() <= this.y + ((float) ol.M(14.0f));
        int action = motionEvent.getAction();
        t51 t51Var = this.r;
        if (action == 0) {
            t51Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (t51Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            t51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            t51Var.c(false);
        }
        return t51Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.d.setColor(wtb.v0(wtb.Fi, this.a));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
