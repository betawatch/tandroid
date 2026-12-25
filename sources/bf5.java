// default package

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf5 implements ff5, df5, ef5, p58, by5, j45, et4, we, ly2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bf5(byte b) {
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

    public static /* synthetic */ void k(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void n() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // ef5
    public final long a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        switch (this.a) {
            case 2:
                return 0L;
            default:
                return -(walletstakingprepared.value - 1000000000);
        }
    }

    @Override // ly2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // p58
    public final String c(int i) {
        switch (this.a) {
        }
        return String.format("%02d", Integer.valueOf(i));
    }

    @Override // by5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 7:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // j45
    public final Object l(Object obj) {
        switch (this.a) {
            case 18:
                int M = cn.M(150.0f);
                Bitmap createBitmap = Bitmap.createBitmap(cn.M(200.0f), M, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(d7c.v0(null, d7c.X5, false));
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                canvas.drawCircle(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, M / 2.0f, paint);
                return createBitmap;
            case 19:
                Paint paint2 = new Paint(1);
                paint2.setColor(-14509328);
                int M2 = cn.M(150.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(M2, M2, Bitmap.Config.ARGB_8888);
                float f = M2 / 2.0f;
                new Canvas(createBitmap2).drawCircle(f, f, f, paint2);
                return createBitmap2;
            default:
                String str = LaunchActivity.I1;
                return new pw6();
        }
    }

    @Override // df5
    public final TL_wallet.WalletStakingAction run() {
        switch (this.a) {
            case 1:
                return new TL_wallet.walletStakingActionWithdrawPending();
            default:
                return new TL_wallet.walletStakingActionDeposit();
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 25:
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                break;
        }
    }

    @Override // ff5
    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long j = walletstakingprepared.value;
        if (j <= 0 || j > 1500000000) {
            return "WALLET_STAKING_PREPARED_MISMATCH";
        }
        return null;
    }

    @Override // et4
    public final boolean run() {
        String str = LaunchActivity.I1;
        return xwa.q.length() > 0 && !xwa.y;
    }
}
