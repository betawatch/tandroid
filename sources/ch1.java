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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ch1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ ch1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                j4h.u(context, rf6.M0(2131752443, null));
                break;
            case 1:
                ave.H(context, false);
                break;
            case 2:
                new ho2(context).show();
                break;
            case 3:
                we5.k(context);
                break;
            case 4:
                j4h.u(context, rf6.M0(2131744384, null));
                break;
            case 5:
                Activity X = pm.X(context);
                if (X == null) {
                    X = LaunchActivity.N1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? qz8.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new ch1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new ch1(context, (byte) 8));
                break;
            case 8:
                cqg.b(context, new mc(b2), cqg.a, false);
                break;
            case 9:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                j4h.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new ho2(context).show();
                break;
            case 16:
                j4h.u(context, rf6.M0(2131744384, null));
                break;
            case 17:
                j4h.u(context, rf6.M0(2131747266, null));
                break;
            case 18:
                j4h.u(context, rf6.M0(2131744384, null));
                break;
            case 19:
                j4h.u(context, rf6.M0(2131744437, null));
                break;
            case 20:
                j4h.u(context, rf6.M0(2131744384, null));
                break;
            case 21:
                j4h.u(context, rf6.M0(2131744462, null));
                break;
            case 22:
                Activity X2 = pm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, z76.h1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = pm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, z76.h1(9)));
                    break;
                }
                break;
            case 24:
                new ho2(context).show();
                break;
            case 25:
                j4h.w(context, rf6.M0(2131743609, null), false);
                break;
            case 26:
                j4h.w(context, rf6.M0(2131743609, null), false);
                break;
            case 27:
                new yzf(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new ud((byte) 10));
                break;
            case 28:
                j4h.u(context, rf6.M0(2131742252, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ ch1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
