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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ qh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                e21.u(context, ki6.M0(2131752443, null));
                break;
            case 1:
                aje.H(context, false);
                break;
            case 2:
                new up2(context).show();
                break;
            case 3:
                rh5.k(context);
                break;
            case 4:
                e21.u(context, ki6.M0(2131744419, null));
                break;
            case 5:
                Activity X = nm.X(context);
                if (X == null) {
                    X = LaunchActivity.N1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? e39.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new qh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new qh1(context, (byte) 8));
                break;
            case 8:
                seg.b(context, new lc(b2), seg.a, false);
                break;
            case 9:
                e21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                e21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                e21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                e21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                e21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                e21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new up2(context).show();
                break;
            case 16:
                e21.u(context, ki6.M0(2131744419, null));
                break;
            case 17:
                e21.u(context, ki6.M0(2131744419, null));
                break;
            case 18:
                e21.u(context, ki6.M0(2131747299, null));
                break;
            case 19:
                e21.u(context, ki6.M0(2131744472, null));
                break;
            case 20:
                e21.u(context, ki6.M0(2131744419, null));
                break;
            case 21:
                e21.u(context, ki6.M0(2131744497, null));
                break;
            case 22:
                Activity X2 = nm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, gb6.h1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = nm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, gb6.h1(9)));
                    break;
                }
                break;
            case 24:
                new up2(context).show();
                break;
            case 25:
                e21.w(context, ki6.M0(2131743645, null), false);
                break;
            case 26:
                e21.w(context, ki6.M0(2131743645, null), false);
                break;
            case 27:
                new eof(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new sd((byte) 10));
                break;
            case 28:
                e21.u(context, ki6.M0(2131742289, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ qh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
