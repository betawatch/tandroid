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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class di1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ di1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                l21.u(context, on6.M0(2131752475, null));
                break;
            case 1:
                j6c.G(context, false);
                break;
            case 2:
                new pd4(context).show();
                break;
            case 3:
                yl5.k(context);
                break;
            case 4:
                l21.u(context, on6.M0(2131744490, null));
                break;
            case 5:
                Activity X = cm.X(context);
                if (X == null) {
                    X = LaunchActivity.L1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? oa9.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new di1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new di1(context, (byte) 8));
                break;
            case 8:
                m2e.b(context, new tc(b2), m2e.a, false);
                break;
            case 9:
                l21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                l21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                l21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                l21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                l21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                l21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new pd4(context).show();
                break;
            case 16:
                l21.u(context, on6.M0(2131744490, null));
                break;
            case 17:
                l21.u(context, on6.M0(2131744490, null));
                break;
            case 18:
                l21.u(context, on6.M0(2131747340, null));
                break;
            case 19:
                l21.u(context, on6.M0(2131744543, null));
                break;
            case 20:
                l21.u(context, on6.M0(2131744490, null));
                break;
            case 21:
                l21.u(context, on6.M0(2131744568, null));
                break;
            case 22:
                Activity X2 = cm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, ig6.g1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = cm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, ig6.g1(9)));
                    break;
                }
                break;
            case 24:
                new pd4(context).show();
                break;
            case 25:
                l21.w(context, on6.M0(2131743716, null), false);
                break;
            case 26:
                l21.w(context, on6.M0(2131743716, null), false);
                break;
            case 27:
                new xbd(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new vc((byte) 10));
                break;
            case 28:
                l21.u(context, on6.M0(2131742362, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ di1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
