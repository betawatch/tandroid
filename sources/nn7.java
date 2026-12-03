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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class nn7 extends View implements ptb {
    public float E;
    public final um F;
    public final um G;
    public final stb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final un e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final u51 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public nn7(Context context, stb stbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        un unVar = new un(false, false, false);
        this.e = unVar;
        this.r = new u51(this);
        this.s = -1;
        k63 k63Var = k63.h;
        this.F = new um(this, 0L, 320L, k63Var);
        this.G = new um(this, 0L, 320L, k63Var);
        unVar.setCallback(this);
        unVar.u(-1);
        unVar.b = 17;
        unVar.w(pl.M(16.0f));
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.N = pl.q.x;
        unVar.n(0.65f, 480L, k63Var);
        unVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = stbVar;
        paint2.setColor(wtb.v0(wtb.Fi, stbVar));
        imageReceiver.q0(pl.M(6.0f));
        d5f.a(this);
    }

    public final void a(int i, int i2, final wdb wdbVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = wdbVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = wdbVar.O0.getPath();
            Utilities.g.b(new Runnable(this) { // from class: kn7
                public final /* synthetic */ nn7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    wdb wdbVar2 = wdbVar;
                    final nn7 nn7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(wdbVar2.O0.getPath(), options);
                            wdb.B(options, pl.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(wdbVar2.O0.getPath(), options);
                            pl.e3(new Runnable() { // from class: ln7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    nn7 nn7Var2 = nn7Var;
                                    switch (b6) {
                                        case 0:
                                            nn7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            nn7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(wdbVar2.L.getPath(), options2);
                            wdb.B(options2, pl.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(wdbVar2.L.getPath(), options2);
                            pl.e3(new Runnable() { // from class: ln7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    nn7 nn7Var2 = nn7Var;
                                    switch (b6) {
                                        case 0:
                                            nn7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            nn7Var2.b.f0(bitmap);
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
        if (!wdbVar.K) {
            File file2 = wdbVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = wdbVar.L.getPath();
            Utilities.g.b(new Runnable(this) { // from class: kn7
                public final /* synthetic */ nn7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    wdb wdbVar2 = wdbVar;
                    final nn7 nn7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(wdbVar2.O0.getPath(), options);
                            wdb.B(options, pl.M(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(wdbVar2.O0.getPath(), options);
                            pl.e3(new Runnable() { // from class: ln7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    nn7 nn7Var2 = nn7Var;
                                    switch (b6) {
                                        case 0:
                                            nn7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            nn7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(wdbVar2.L.getPath(), options2);
                            wdb.B(options2, pl.M(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(wdbVar2.L.getPath(), options2);
                            pl.e3(new Runnable() { // from class: ln7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    nn7 nn7Var2 = nn7Var;
                                    switch (b6) {
                                        case 0:
                                            nn7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            nn7Var2.b.f0(bitmap);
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
        Bitmap bitmap = wdbVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = wdbVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, wdbVar.N)) {
                return;
            }
            String str2 = wdbVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(wdbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(pl.M(94.0f), pl.M(112.0f)), null);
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
        float M = pl.M(2.0f);
        float M2 = pl.M(4.0f);
        float M3 = pl.M(94.0f);
        float M4 = pl.M(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        float M5 = pl.M(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(M5);
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = pl.P;
            rectF.set(pl.M(2.0f), pl.M(4.0f), pl.M(96.0f), pl.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
        }
        this.x = (getWidth() - pl.M(17.163f)) - pl.M(3.0f);
        this.y = pl.M(3.0f) + pl.M(17.833f);
        this.E = pl.M(12.833f);
        float d2 = this.G.d(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (d2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (d2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.E, paint2);
        }
        paint.setAlpha(es7.d4);
        canvas.drawCircle(this.x, this.y, this.E - pl.M(1.0f), paint);
        if (d2 > 0.0f) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            un unVar = this.e;
            unVar.o(f - f2, f3, f + f2, f3);
            unVar.C = (int) (d2 * 255.0f);
            unVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) pl.M(14.0f)) && motionEvent.getX() <= this.x + ((float) pl.M(14.0f)) && motionEvent.getY() >= this.y - ((float) pl.M(14.0f)) && motionEvent.getY() <= this.y + ((float) pl.M(14.0f));
        int action = motionEvent.getAction();
        u51 u51Var = this.r;
        if (action == 0) {
            u51Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (u51Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            u51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            u51Var.c(false);
        }
        return u51Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.d.setColor(wtb.v0(wtb.Fi, this.a));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
