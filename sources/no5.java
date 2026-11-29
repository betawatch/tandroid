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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class no5 implements fw4, ol4, fe, tu2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ no5(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ BlendMode c(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ void f() {
        throw new AssertionError();
    }

    public static /* synthetic */ void g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void i(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void n() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // tu2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // fw4
    public final Object j(Object obj) {
        switch (this.a) {
            case 8:
                int L = hm.L(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(hm.L(200.0f), L, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(brb.w0(null, brb.d6, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, L / 2.0f, paint);
                return createBitmap;
            case 9:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int L2 = hm.L(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(L2, L2, Bitmap.Config.ARGB_8888);
                float f = L2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.C1;
                return new fl6();
        }
    }

    @Override // ol4
    public final boolean run() {
        String str = LaunchActivity.C1;
        return rha.r.length() > 0 && !rha.z;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 15:
                ieVar.dismiss();
                break;
            default:
                ieVar.dismiss();
                break;
        }
    }
}
