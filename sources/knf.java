// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class knf extends Drawable {
    public final boolean a;
    private final Path b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    private final Path f;
    private final Path g;
    private final Path h;
    public float i;
    public float j;
    public float k;
    public float l;
    public long m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public int s;
    public boolean t;
    public boolean u;
    public final t9f v;

    /* JADX WARN: Multi-variable type inference failed */
    public knf(int i) {
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        this.f = new Path();
        this.g = new Path();
        this.h = new Path();
        this.i = -1.0f;
        this.s = jq7.d4;
        this.v = new t9f(this, (byte) 22);
        this.a = i;
        this.b = o6i.d(i == 0 ? "M45.4737521,9.28176851 L40.2252899,30.8671911 C40.1658663,31.1115837 40.3509794,31.3471003 40.6024926,31.3471003 L51.90594,31.3471003 C53.3889558,31.3471003 54.2274528,33.0484141 53.3240959,34.2245443 L30.9003754,63.4192218 C29.7132715,64.9647779 27.2611789,63.7661365 27.7515644,61.8800078 L33.5374274,39.626325 C33.6013547,39.3804471 33.4157776,39.1404511 33.1617252,39.1404511 L20.9048376,39.1404511 C19.5943764,39.1404511 18.8602556,37.6301795 19.6698034,36.5996743 L42.3300068,7.75461142 C43.5175657,6.24292112 45.9279399,7.41382392 45.4737521,9.28176851 Z" : "M11.4374365,30.1557504 C11.5687474,30.2580007 11.6868787,30.376132 11.789129,30.5074429 L18.4340347,39.0409007 C18.7757434,39.4797266 18.6970143,40.1124748 18.2581885,40.4541835 C18.0813421,40.5918917 17.863609,40.6666667 17.6394702,40.6666667 L12.451313,40.6667476 C14.3847151,51.9977357 24.0659438,60.6 35.7,60.6 C43.5299106,60.6 50.7133835,56.6792151 55.1004913,50.2267733 C55.8457597,49.1306523 57.3385008,48.8462301 58.4346218,49.5914985 C59.5307428,50.3367669 59.815165,51.829508 59.0698966,52.925629 C53.8017196,60.673924 45.1428312,65.4 35.7,65.4 C21.3969157,65.4 9.57731528,54.6461588 7.59308245,40.6666721 L2.76052982,40.6666667 C2.20435273,40.6666667 1.75348212,40.2157961 1.75348212,39.659619 C1.75348212,39.4354802 1.82825705,39.2177471 1.9659653,39.0409007 L8.61087097,30.5074429 C9.2942883,29.6297912 10.5597848,29.4723331 11.4374365,30.1557504 Z M35.7,7.6 C49.6601094,7.6 61.2544102,17.84429 63.6473127,31.3333499 L68.4394702,31.3333333 C68.663609,31.3333333 68.8813421,31.4081083 69.0581885,31.5458165 C69.4970143,31.8875252 69.5757434,32.5202734 69.2340347,32.9590993 L62.589129,41.4925571 C62.4868787,41.623868 62.3687474,41.7419993 62.2374365,41.8442496 C61.3597848,42.5276669 60.0942883,42.3702088 59.410871,41.4925571 L52.7659653,32.9590993 C52.6282571,32.7822529 52.5534821,32.5645198 52.5534821,32.340381 C52.5534821,31.7842039 53.0043527,31.3333333 53.5605298,31.3333333 L58.7564773,31.3329408 C56.439605,20.4998271 46.9891863,12.4 35.7,12.4 C27.6678961,12.4 20.3220453,16.5276385 15.9789856,23.2570259 C15.2602279,24.3707106 13.7747398,24.6908621 12.6610551,23.9721044 C11.5473704,23.2533467 11.2272189,21.7678586 11.9459766,20.6541739 C17.1605215,12.5744571 26.0134333,7.6 35.7,7.6 Z");
        paint.setColor(-1);
        paint2.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(4.4f);
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(10.4f);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        if (this.l == f && (z2 || this.j == f)) {
            return;
        }
        this.k = z2 ? this.j : f;
        this.l = f;
        long uptimeMillis = SystemClock.uptimeMillis();
        this.m = uptimeMillis;
        if (z2) {
            this.r = uptimeMillis;
        } else {
            this.j = f;
        }
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0189 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x018a  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        boolean z;
        boolean z2;
        Canvas canvas2 = canvas;
        long uptimeMillis = SystemClock.uptimeMillis();
        float f = 1.0f;
        if (this.j != this.l) {
            float min = Math.min(1.0f, (uptimeMillis - this.m) / 260.0f);
            float f2 = this.k;
            this.j = (q33.h.getInterpolation(min) * (this.l - f2)) + f2;
            if (min >= 1.0f) {
                this.j = this.l;
            }
            z = true;
        } else {
            z = false;
        }
        if (this.n != this.p) {
            float min2 = Math.min(1.0f, (uptimeMillis - this.q) / 420.0f);
            float f3 = this.o;
            this.n = (q33.k.getInterpolation(min2) * (this.p - f3)) + f3;
            if (min2 >= 1.0f) {
                this.n = this.p;
            }
            z = true;
        }
        if (this.r != 0) {
            float f4 = (uptimeMillis - r5) / 300.0f;
            if (f4 < 1.0f) {
                f = 1.0f + (((float) Math.sin(f4 * 3.141592653589793d)) * 0.12f);
                z2 = true;
                float exactCenterX = getBounds().exactCenterX();
                float exactCenterY = getBounds().exactCenterY();
                float O = pm.O(22.0f) / 72.0f;
                canvas2.save();
                canvas2.translate(exactCenterX, exactCenterY);
                float f5 = O * f;
                canvas2.scale(f5, f5);
                canvas2.rotate(this.n);
                canvas2.translate(-36.0f, -36.0f);
                int i = this.s;
                Paint paint = this.c;
                paint.setAlpha(i);
                if (!this.a) {
                    float f6 = this.j;
                    Paint paint2 = this.e;
                    Paint paint3 = this.d;
                    if (f6 >= 0.2f) {
                        float f7 = (38.5f * f6) + 17.0f;
                        float f8 = (39.4f * f6) + 15.5f;
                        if (this.i != f6) {
                            this.i = f6;
                            this.f.rewind();
                            this.f.moveTo(17.0f, 15.5f);
                            this.f.lineTo(f7, f8);
                            paint2.getFillPath(this.f, this.g);
                            this.h.set(this.b);
                            this.h.op(this.g, Path.Op.DIFFERENCE);
                        }
                        canvas2.drawPath(this.h, paint);
                        paint3.setAlpha(this.s);
                        canvas2.drawLine(17.0f, 15.5f, f7, f8, paint3);
                        canvas2 = canvas;
                    } else if (f6 > 0.001f) {
                        int saveLayer = canvas.saveLayer(0.0f, 0.0f, 72.0f, 72.0f, null);
                        canvas.drawPath(this.b, paint);
                        float f9 = this.j;
                        float f10 = (38.5f * f9) + 17.0f;
                        float f11 = (39.4f * f9) + 15.5f;
                        paint2.setAlpha((int) ((f9 * 255.0f) / 0.2f));
                        canvas.drawLine(17.0f, 15.5f, f10, f11, paint2);
                        paint3.setAlpha((int) ((this.s * this.j) / 0.2f));
                        canvas2 = canvas;
                        canvas2.drawLine(17.0f, 15.5f, f10, f11, paint3);
                        canvas2.restoreToCount(saveLayer);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.restore();
                    this.u = z2;
                    t9f t9fVar = this.v;
                    unscheduleSelf(t9fVar);
                    if (z2) {
                        if (this.t) {
                            scheduleSelf(t9fVar, uptimeMillis + 50);
                            return;
                        } else {
                            invalidateSelf();
                            return;
                        }
                    }
                    return;
                }
                canvas2.drawPath(this.b, paint);
                canvas2.restore();
                this.u = z2;
                t9f t9fVar2 = this.v;
                unscheduleSelf(t9fVar2);
                if (z2) {
                }
            } else {
                this.r = 0L;
            }
        }
        z2 = z;
        float exactCenterX2 = getBounds().exactCenterX();
        float exactCenterY2 = getBounds().exactCenterY();
        float O2 = pm.O(22.0f) / 72.0f;
        canvas2.save();
        canvas2.translate(exactCenterX2, exactCenterY2);
        float f52 = O2 * f;
        canvas2.scale(f52, f52);
        canvas2.rotate(this.n);
        canvas2.translate(-36.0f, -36.0f);
        int i2 = this.s;
        Paint paint4 = this.c;
        paint4.setAlpha(i2);
        if (!this.a) {
        }
        canvas2.drawPath(this.b, paint4);
        canvas2.restore();
        this.u = z2;
        t9f t9fVar22 = this.v;
        unscheduleSelf(t9fVar22);
        if (z2) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pm.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pm.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.s = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.d.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
