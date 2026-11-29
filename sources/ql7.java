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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ql7 extends View implements tqb {
    public float E;
    public final mn F;
    public final mn G;
    public final wqb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final io e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final v51 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public ql7(Context context, wqb wqbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        this.r = new v51(this);
        this.s = -1;
        r53 r53Var = r53.h;
        this.F = new mn(this, 0L, 320L, r53Var);
        this.G = new mn(this, 0L, 320L, r53Var);
        ioVar.setCallback(this);
        ioVar.u(-1);
        ioVar.b = 17;
        ioVar.w(hm.L(16.0f));
        ioVar.x(hm.n1("fonts/num.otf"));
        ioVar.N = hm.q.x;
        ioVar.n(0.65f, 480L, r53Var);
        ioVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = wqbVar;
        paint2.setColor(brb.v0(brb.Fi, wqbVar));
        imageReceiver.q0(hm.L(6.0f));
        s1f.a(this);
    }

    public final void a(int i, int i2, final zab zabVar) {
        String str;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        final byte b = 1;
        final byte b2 = 0;
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = zabVar.O0;
        if (file != null) {
            if (TextUtils.equals(this.w, file.getPath())) {
                return;
            }
            this.w = zabVar.O0.getPath();
            Utilities.g.c(new Runnable(this) { // from class: nl7
                public final /* synthetic */ ql7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    zab zabVar2 = zabVar;
                    final ql7 ql7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(zabVar2.O0.getPath(), options);
                            zab.B(options, hm.L(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(zabVar2.O0.getPath(), options);
                            hm.c3(new Runnable() { // from class: ol7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    ql7 ql7Var2 = ql7Var;
                                    switch (b6) {
                                        case 0:
                                            ql7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            ql7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(zabVar2.L.getPath(), options2);
                            zab.B(options2, hm.L(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(zabVar2.L.getPath(), options2);
                            hm.c3(new Runnable() { // from class: ol7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    ql7 ql7Var2 = ql7Var;
                                    switch (b6) {
                                        case 0:
                                            ql7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            ql7Var2.b.f0(bitmap);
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
        if (!zabVar.K) {
            File file2 = zabVar.L;
            if (file2 == null || TextUtils.equals(this.w, file2.getPath())) {
                return;
            }
            this.w = zabVar.L.getPath();
            Utilities.g.c(new Runnable(this) { // from class: nl7
                public final /* synthetic */ ql7 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    zab zabVar2 = zabVar;
                    final ql7 ql7Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(zabVar2.O0.getPath(), options);
                            zab.B(options, hm.L(94.0f));
                            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options.inDither = true;
                            options.inJustDecodeBounds = false;
                            final Bitmap decodeFile = BitmapFactory.decodeFile(zabVar2.O0.getPath(), options);
                            hm.c3(new Runnable() { // from class: ol7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    Bitmap bitmap = decodeFile;
                                    ql7 ql7Var2 = ql7Var;
                                    switch (b6) {
                                        case 0:
                                            ql7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            ql7Var2.b.f0(bitmap);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(zabVar2.L.getPath(), options2);
                            zab.B(options2, hm.L(94.0f));
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            options2.inDither = true;
                            options2.inJustDecodeBounds = false;
                            final Bitmap decodeFile2 = BitmapFactory.decodeFile(zabVar2.L.getPath(), options2);
                            hm.c3(new Runnable() { // from class: ol7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    Bitmap bitmap = decodeFile2;
                                    ql7 ql7Var2 = ql7Var;
                                    switch (b6) {
                                        case 0:
                                            ql7Var2.b.f0(bitmap);
                                            break;
                                        default:
                                            ql7Var2.b.f0(bitmap);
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
        Bitmap bitmap = zabVar.M0;
        if (bitmap == null) {
            bitmap = null;
        }
        if (bitmap == null && (str = zabVar.N) != null && str.startsWith("vthumb://")) {
            if (TextUtils.equals(this.w, zabVar.N)) {
                return;
            }
            String str2 = zabVar.N;
            this.w = str2;
            long parseLong = Long.parseLong(str2.substring(9));
            if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                try {
                    bitmap = getContext().getContentResolver().loadThumbnail(zabVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong), new Size(hm.L(94.0f), hm.L(112.0f)), null);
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
        float L = hm.L(2.0f);
        float L2 = hm.L(4.0f);
        float L3 = hm.L(94.0f);
        float L4 = hm.L(112.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(L, L2, L3, L4);
        imageReceiver.h(canvas, null);
        float L5 = hm.L(1.5f);
        Paint paint = this.c;
        paint.setStrokeWidth(L5);
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = hm.P;
            rectF.set(hm.L(2.0f), hm.L(4.0f), hm.L(96.0f), hm.L(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
        }
        this.x = (getWidth() - hm.L(17.163f)) - hm.L(3.0f);
        this.y = hm.L(3.0f) + hm.L(17.833f);
        this.E = hm.L(12.833f);
        float d2 = this.G.d(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        if (d2 > 0.0f) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (d2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.E, paint2);
        }
        paint.setAlpha(op7.d4);
        canvas.drawCircle(this.x, this.y, this.E - hm.L(1.0f), paint);
        if (d2 > 0.0f) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            io ioVar = this.e;
            ioVar.o(f - f2, f3, f + f2, f3);
            ioVar.C = (int) (d2 * 255.0f);
            ioVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(98.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(120.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean z = motionEvent.getX() >= this.x - ((float) hm.L(14.0f)) && motionEvent.getX() <= this.x + ((float) hm.L(14.0f)) && motionEvent.getY() >= this.y - ((float) hm.L(14.0f)) && motionEvent.getY() <= this.y + ((float) hm.L(14.0f));
        int action = motionEvent.getAction();
        v51 v51Var = this.r;
        if (action == 0) {
            v51Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (v51Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            v51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            v51Var.c(false);
        }
        return v51Var.i || super.onTouchEvent(motionEvent);
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        this.e.t(i < 0 ? "" : Integer.toString(i + 1), true, true);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.d.setColor(brb.v0(brb.Fi, this.a));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e || super.verifyDrawable(drawable);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
