// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ jh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.a = (byte) 6;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Context context = this.b;
        switch (b) {
            case 0:
                v11.u(context, ii6.M0(2131752475, null));
                break;
            case 1:
                eyb.G(context, false);
                break;
            case 2:
                new hk5(context).show();
                break;
            case 3:
                dh5.k(context);
                break;
            case 4:
                v11.u(context, ii6.M0(2131744526, null));
                break;
            case 5:
                Activity X = bm.X(context);
                if (X == null) {
                    X = LaunchActivity.I1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? u39.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new jh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new jh1(context, (byte) 8));
                break;
            case 8:
                esd.b(context, new tc(b2), esd.a, false);
                break;
            case 9:
                v11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                v11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                v11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                v11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                v11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                v11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new hk5(context).show();
                break;
            case 16:
                v11.u(context, ii6.M0(2131744526, null));
                break;
            case 17:
                v11.u(context, ii6.M0(2131744526, null));
                break;
            case 18:
                v11.u(context, ii6.M0(2131747376, null));
                break;
            case 19:
                v11.u(context, ii6.M0(2131744579, null));
                break;
            case 20:
                v11.u(context, ii6.M0(2131744526, null));
                break;
            case 21:
                v11.u(context, ii6.M0(2131744604, null));
                break;
            case 22:
                Activity X2 = bm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, cb6.g1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = bm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, cb6.g1(9)));
                    break;
                }
                break;
            case 24:
                new hk5(context).show();
                break;
            case 25:
                v11.w(context, ii6.M0(2131743752, null), false);
                break;
            case 26:
                v11.w(context, ii6.M0(2131743752, null), false);
                break;
            case 27:
                new m1d(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new vc((byte) 10));
                break;
            case 28:
                v11.u(context, ii6.M0(2131742400, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ jh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
