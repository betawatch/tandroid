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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class eh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ eh1(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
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
                q11.u(context, fg6.M0(2131752474, null));
                break;
            case 1:
                svb.J(context, false);
                break;
            case 2:
                new gi5(context).show();
                break;
            case 3:
                af5.k(context);
                break;
            case 4:
                q11.u(context, fg6.M0(2131744565, null));
                break;
            case 5:
                Activity X = ul.X(context);
                if (X == null) {
                    X = LaunchActivity.H1;
                }
                if (X != null && !X.isFinishing()) {
                    X.moveTaskToBack(true);
                    break;
                }
                break;
            case 6:
                (Build.VERSION.SDK_INT >= 28 ? p19.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new eh1(context, (byte) 7), new Random().nextInt(1000) + 5000);
                break;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new eh1(context, (byte) 8));
                break;
            case 8:
                opd.b(context, new sc(b2), opd.a, false);
                break;
            case 9:
                q11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 10:
                q11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 11:
                q11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 12:
                q11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 13:
                q11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 14:
                q11.u(context, "https://promote.telegram.org/guidelines");
                break;
            case 15:
                new gi5(context).show();
                break;
            case 16:
                q11.u(context, fg6.M0(2131744565, null));
                break;
            case 17:
                q11.u(context, fg6.M0(2131744565, null));
                break;
            case 18:
                q11.u(context, fg6.M0(2131747409, null));
                break;
            case 19:
                q11.u(context, fg6.M0(2131744618, null));
                break;
            case 20:
                q11.u(context, fg6.M0(2131744565, null));
                break;
            case 21:
                q11.u(context, fg6.M0(2131744643, null));
                break;
            case 22:
                Activity X2 = ul.X(context);
                if (X2 instanceof LaunchActivity) {
                    ((LaunchActivity) X2).t0(new PremiumPreviewFragment(0, z86.g1(10)));
                    break;
                }
                break;
            case 23:
                Activity X3 = ul.X(context);
                if (X3 instanceof LaunchActivity) {
                    ((LaunchActivity) X3).t0(new PremiumPreviewFragment(0, z86.g1(9)));
                    break;
                }
                break;
            case 24:
                new gi5(context).show();
                break;
            case 25:
                q11.w(context, fg6.M0(2131743791, null), false);
                break;
            case 26:
                q11.w(context, fg6.M0(2131743791, null), false);
                break;
            case 27:
                new yyc(context.getApplicationContext(), R.drawable.wallet_card_qr, 46, new uc((byte) 10));
                break;
            case 28:
                q11.u(context, fg6.M0(2131742443, null));
                break;
            default:
                z.d(context);
                break;
        }
    }

    public /* synthetic */ eh1(Context context, byte b) {
        this.a = b;
        this.b = context;
    }
}
