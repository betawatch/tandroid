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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class lg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ lg1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                y01.u(context, ve6.M0(2131752473, null));
                break;
            case 1:
                ctb.J(context, false);
                break;
            case 2:
                new xg5(context).show();
                break;
            case 3:
                sd5.k(context);
                break;
            case 4:
                y01.u(context, ve6.M0(2131744615, null));
                break;
            case 5:
                Activity X = gl.X(context);
                if (X == null) {
                    X = LaunchActivity.H1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? gz8.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new lg1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new lg1(context, (byte) 8));
                break;
            case 8:
                tmd.b(context, new hc(b2), tmd.a, false);
                break;
            case 9:
                y01.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                y01.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                y01.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                y01.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                y01.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                y01.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new xg5(context).show();
                break;
            case 16:
                y01.u(context, ve6.M0(2131744615, null));
                break;
            case 17:
                y01.u(context, ve6.M0(2131744615, null));
                break;
            case 18:
                y01.u(context, ve6.M0(2131747453, null));
                break;
            case 19:
                y01.u(context, ve6.M0(2131744668, null));
                break;
            case 20:
                y01.u(context, ve6.M0(2131744615, null));
                break;
            case 21:
                y01.u(context, ve6.M0(2131744693, null));
                break;
            case 22:
                Activity X2 = gl.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, p76.g1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = gl.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, p76.g1(9)));
                    break;
                }
                break;
            case 24:
                new xg5(context).show();
                break;
            case 25:
                y01.w(context, ve6.M0(2131743841, null), false);
                break;
            case 26:
                y01.w(context, ve6.M0(2131743841, null), false);
                break;
            case 27:
                new ewc(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new jc((byte) 10));
                break;
            case 28:
                y01.u(context, ve6.M0(2131742493, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ lg1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
