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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d85 implements gt7, wn5, fw4, ll4, fd, xt2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ d85(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ BlendMode e(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ void g() {
        throw new AssertionError();
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void i(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void m() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void n(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // xt2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // wn5
    public final boolean b(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 2:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // gt7
    public final String c(int i) {
        switch (this.a) {
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // fw4
    public final Object k(Object obj) {
        switch (this.a) {
            case 13:
                int M = hl.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(hl.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(xrb.w0(null, xrb.d6, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 14:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = hl.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.C1;
                return new ol6();
        }
    }

    @Override // ll4
    public final boolean run() {
        String str = LaunchActivity.C1;
        return qia.r.length() > 0 && !qia.z;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 20:
                idVar.dismiss();
                break;
            default:
                idVar.dismiss();
                break;
        }
    }
}
