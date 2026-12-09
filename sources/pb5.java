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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class pb5 implements xx7, hr5, py4, sn4, vd, uv2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ pb5(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ BlendMode e(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ void i() {
        throw new AssertionError();
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void k(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void o() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // hr5
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 2:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // uv2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // xx7
    public final String d(int i) {
        switch (this.a) {
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // py4
    public final Object h(Object obj) {
        switch (this.a) {
            case 13:
                int M = bm.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(bm.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(nwb.x0(null, nwb.d6, false));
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
                String str = LaunchActivity.C1;
                return new cp6();
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 20:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // sn4
    public final boolean run() {
        String str = LaunchActivity.C1;
        return bna.r.length() > 0 && !bna.z;
    }
}
