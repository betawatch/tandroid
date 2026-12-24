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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                m31.u(context, xo6.M0(2131752443, null));
                break;
            case 1:
                l8c.H(context, false);
                break;
            case 2:
                new iq5(context).show();
                break;
            case 3:
                fn5.k(context);
                break;
            case 4:
                m31.u(context, xo6.M0(2131744416, null));
                break;
            case 5:
                Activity X = cn.X(context);
                if (X == null) {
                    X = LaunchActivity.O1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? dc9.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new bj1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new bj1(context, (byte) 8));
                break;
            case 8:
                a5e.b(context, new oc(b2), a5e.a, false);
                break;
            case 9:
                m31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                m31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                m31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                m31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                m31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                m31.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new iq5(context).show();
                break;
            case 16:
                m31.u(context, xo6.M0(2131744416, null));
                break;
            case 17:
                m31.u(context, xo6.M0(2131744416, null));
                break;
            case 18:
                m31.u(context, xo6.M0(2131747296, null));
                break;
            case 19:
                m31.u(context, xo6.M0(2131744469, null));
                break;
            case 20:
                m31.u(context, xo6.M0(2131744416, null));
                break;
            case 21:
                m31.u(context, xo6.M0(2131744494, null));
                break;
            case 22:
                Activity X2 = cn.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).u0(new PremiumPreviewFragment(0, rh6.h1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = cn.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).u0(new PremiumPreviewFragment(0, rh6.h1(9)));
                    break;
                }
                break;
            case 24:
                new iq5(context).show();
                break;
            case 25:
                m31.w(context, xo6.M0(2131743642, null), false);
                break;
            case 26:
                m31.w(context, xo6.M0(2131743642, null), false);
                break;
            case 27:
                new ked(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new wd((byte) 10));
                break;
            case 28:
                m31.u(context, xo6.M0(2131742286, null));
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
