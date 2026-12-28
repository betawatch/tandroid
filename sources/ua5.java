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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ua5 implements xa5, sy7, hs5, f05, bp4, re, nv2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ua5(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ BlendMode f(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ void i() {
        throw new AssertionError();
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void l(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void n() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // xa5
    public final String a(hjd hjdVar) {
        long j = hjdVar.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }

    @Override // nv2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // sy7
    public final String b(int i) {
        switch (this.a) {
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // hs5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 7:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // f05
    public final Object k(Object obj) {
        switch (this.a) {
            case 18:
                int M = nm.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(nm.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(aje.v0(null, aje.X5, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 19:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = nm.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.I1;
                return new dq6();
        }
    }

    @Override // bp4
    public final boolean run() {
        String str = LaunchActivity.I1;
        return fna.q.length() > 0 && !fna.y;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 25:
                zeVar.dismiss();
                break;
            default:
                zeVar.dismiss();
                break;
        }
    }
}
