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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class cj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ cj1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                g31.u(context, qo6.M0(2131752443, null));
                break;
            case 1:
                ord.H(context, false);
                break;
            case 2:
                new zp5(context).show();
                break;
            case 3:
                wm5.k(context);
                break;
            case 4:
                g31.u(context, qo6.M0(2131744419, null));
                break;
            case 5:
                Activity X = an.X(context);
                if (X == null) {
                    X = LaunchActivity.N1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? zb9.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new cj1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new cj1(context, (byte) 8));
                break;
            case 8:
                jof.b(context, new oc(b2), jof.a, false);
                break;
            case 9:
                g31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                g31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                g31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                g31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                g31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                g31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new zp5(context).show();
                break;
            case 16:
                g31.u(context, qo6.M0(2131744419, null));
                break;
            case 17:
                g31.u(context, qo6.M0(2131744419, null));
                break;
            case 18:
                g31.u(context, qo6.M0(2131747299, null));
                break;
            case 19:
                g31.u(context, qo6.M0(2131744472, null));
                break;
            case 20:
                g31.u(context, qo6.M0(2131744419, null));
                break;
            case 21:
                g31.u(context, qo6.M0(2131744497, null));
                break;
            case 22:
                Activity X2 = an.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, kh6.h1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = an.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, kh6.h1(9)));
                    break;
                }
                break;
            case 24:
                new zp5(context).show();
                break;
            case 25:
                g31.w(context, qo6.M0(2131743645, null), false);
                break;
            case 26:
                g31.w(context, qo6.M0(2131743645, null), false);
                break;
            case 27:
                new rxe(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new wd((byte) 10));
                break;
            case 28:
                g31.u(context, qo6.M0(2131742289, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ cj1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
