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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ bj1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                f31.u(context, oo6.M0(2131752443, null));
                break;
            case 1:
                fqd.H(context, false);
                break;
            case 2:
                new xp5(context).show();
                break;
            case 3:
                um5.k(context);
                break;
            case 4:
                f31.u(context, oo6.M0(2131744419, null));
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
                (Build.VERSION.SDK_INT >= 28 ? ab9.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new bj1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new bj1(context, (byte) 8));
                break;
            case 8:
                vmf.b(context, new oc(b2), vmf.a, false);
                break;
            case 9:
                f31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                f31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                f31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                f31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                f31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                f31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new xp5(context).show();
                break;
            case 16:
                f31.u(context, oo6.M0(2131744419, null));
                break;
            case 17:
                f31.u(context, oo6.M0(2131744419, null));
                break;
            case 18:
                f31.u(context, oo6.M0(2131747299, null));
                break;
            case 19:
                f31.u(context, oo6.M0(2131744472, null));
                break;
            case 20:
                f31.u(context, oo6.M0(2131744419, null));
                break;
            case 21:
                f31.u(context, oo6.M0(2131744497, null));
                break;
            case 22:
                Activity X2 = an.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, ih6.h1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = an.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, ih6.h1(9)));
                    break;
                }
                break;
            case 24:
                new xp5(context).show();
                break;
            case 25:
                f31.w(context, oo6.M0(2131743645, null), false);
                break;
            case 26:
                f31.w(context, oo6.M0(2131743645, null), false);
                break;
            case 27:
                new dwe(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new wd((byte) 10));
                break;
            case 28:
                f31.u(context, oo6.M0(2131742289, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ bj1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
