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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ rh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                f21.u(context, fj6.M0(2131752443, null));
                break;
            case 1:
                yle.H(context, false);
                break;
            case 2:
                new vp2(context).show();
                break;
            case 3:
                th5.k(context);
                break;
            case 4:
                f21.u(context, fj6.M0(2131744386, null));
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
                (Build.VERSION.SDK_INT >= 28 ? w49.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new rh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new rh1(context, (byte) 8));
                break;
            case 8:
                lig.b(context, new lc(b2), lig.a, false);
                break;
            case 9:
                f21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                f21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                f21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                f21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                f21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                f21.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new vp2(context).show();
                break;
            case 16:
                f21.u(context, fj6.M0(2131744386, null));
                break;
            case 17:
                f21.u(context, fj6.M0(2131744386, null));
                break;
            case 18:
                f21.u(context, fj6.M0(2131747266, null));
                break;
            case 19:
                f21.u(context, fj6.M0(2131744439, null));
                break;
            case 20:
                f21.u(context, fj6.M0(2131744386, null));
                break;
            case 21:
                f21.u(context, fj6.M0(2131744464, null));
                break;
            case 22:
                Activity X2 = nm.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, kb6.h1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = nm.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, kb6.h1(9)));
                    break;
                }
                break;
            case 24:
                new vp2(context).show();
                break;
            case 25:
                f21.w(context, fj6.M0(2131743611, null), false);
                break;
            case 26:
                f21.w(context, fj6.M0(2131743611, null), false);
                break;
            case 27:
                new yrf(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new sd((byte) 10));
                break;
            case 28:
                f21.u(context, fj6.M0(2131742254, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ rh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
