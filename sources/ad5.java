// default package

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ad5 implements qz7, rs5, kz4, fo4, vd, cw2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ad5(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ BlendMode e(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ void h() {
        throw new AssertionError();
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void j(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void n() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // rs5
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 2:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // cw2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // qz7
    public final String c(int i) {
        switch (this.a) {
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // kz4
    public final Object k(Object obj) {
        switch (this.a) {
            case 13:
                int M = bm.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(bm.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(p0c.v0(null, p0c.X5, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 14:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = bm.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.G1;
                return new qq6();
        }
    }

    @Override // fo4
    public final boolean run() {
        String str = LaunchActivity.G1;
        return hqa.q.length() > 0 && !hqa.y;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 20:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }
}
