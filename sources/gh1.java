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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class gh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ gh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                s11.u(context, wi6.M0(2131752475, null));
                break;
            case 1:
                p0c.H(context, false);
                break;
            case 2:
                new uk5(context).show();
                break;
            case 3:
                qh5.k(context);
                break;
            case 4:
                s11.u(context, wi6.M0(2131744447, null));
                break;
            case 5:
                Activity X = bm.X(context);
                if (X == null) {
                    X = LaunchActivity.L1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? n59.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new gh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new gh1(context, (byte) 8));
                break;
            case 8:
                hvd.b(context, new tc(b2), hvd.a, false);
                break;
            case 9:
                s11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                s11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                s11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                s11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                s11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                s11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new uk5(context).show();
                break;
            case 16:
                s11.u(context, wi6.M0(2131744447, null));
                break;
            case 17:
                s11.u(context, wi6.M0(2131744447, null));
                break;
            case 18:
                s11.u(context, wi6.M0(2131747327, null));
                break;
            case 19:
                s11.u(context, wi6.M0(2131744500, null));
                break;
            case 20:
                s11.u(context, wi6.M0(2131744447, null));
                break;
            case 21:
                s11.u(context, wi6.M0(2131744525, null));
                break;
            case 22:
                Activity X2 = bm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, qb6.h1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = bm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, qb6.h1(9)));
                    break;
                }
                break;
            case 24:
                new uk5(context).show();
                break;
            case 25:
                s11.w(context, wi6.M0(2131743673, null), false);
                break;
            case 26:
                s11.w(context, wi6.M0(2131743673, null), false);
                break;
            case 27:
                new u4d(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new vc((byte) 10));
                break;
            case 28:
                s11.u(context, wi6.M0(2131742317, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ gh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
