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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class g65 implements j65, i65, ct7, en5, wv4, wk4, te, ct2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g65(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ BlendMode f(Object obj) {
        return (BlendMode) obj;
    }

    public static /* synthetic */ void i() {
        throw new AssertionError();
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void l(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void o() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // j65
    public final String a(ivd ivdVar) {
        long j = ivdVar.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }

    @Override // ct2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // ct7
    public final String c(int i) {
        switch (this.a) {
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // en5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 6:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // wv4
    public final Object j(Object obj) {
        switch (this.a) {
            case 17:
                int M = pm.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(pm.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(eve.v0(null, eve.X5, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 18:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = pm.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.I1;
                return new dl6();
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        switch (this.a) {
            case 24:
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // wk4
    public final boolean run() {
        String str = LaunchActivity.I1;
        return yda.q.length() > 0 && !yda.y;
    }

    @Override // i65
    public final long a(ivd ivdVar) {
        return 0L;
    }
}
