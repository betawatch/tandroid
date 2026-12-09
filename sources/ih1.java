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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ih1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ ih1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                v11.u(context, kh6.M0(2131752474, null));
                break;
            case 1:
                nwb.J(context, false);
                break;
            case 2:
                new kj5(context).show();
                break;
            case 3:
                fg5.k(context);
                break;
            case 4:
                v11.u(context, kh6.M0(2131744556, null));
                break;
            case 5:
                Activity X = bm.X(context);
                if (X == null) {
                    X = LaunchActivity.H1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? y29.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new ih1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new ih1(context, (byte) 8));
                break;
            case 8:
                hqd.b(context, new tc(b2), hqd.a, false);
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
                new kj5(context).show();
                break;
            case 16:
                v11.u(context, kh6.M0(2131744556, null));
                break;
            case 17:
                v11.u(context, kh6.M0(2131744556, null));
                break;
            case 18:
                v11.u(context, kh6.M0(2131747400, null));
                break;
            case 19:
                v11.u(context, kh6.M0(2131744609, null));
                break;
            case 20:
                v11.u(context, kh6.M0(2131744556, null));
                break;
            case 21:
                v11.u(context, kh6.M0(2131744634, null));
                break;
            case 22:
                Activity X2 = bm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, fa6.g1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = bm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, fa6.g1(9)));
                    break;
                }
                break;
            case 24:
                new kj5(context).show();
                break;
            case 25:
                v11.w(context, kh6.M0(2131743782, null), false);
                break;
            case 26:
                v11.w(context, kh6.M0(2131743782, null), false);
                break;
            case 27:
                new qzc(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new vc((byte) 10));
                break;
            case 28:
                v11.u(context, kh6.M0(2131742434, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ ih1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
