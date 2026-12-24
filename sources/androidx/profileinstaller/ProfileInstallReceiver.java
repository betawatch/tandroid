package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import java.io.File;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                hvd.b(context, new tc((byte) 1), new k59(this, (byte) 0), true);
                return;
            }
            if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                    if (!"WRITE_SKIP_FILE".equals(string)) {
                        if ("DELETE_SKIP_FILE".equals(string)) {
                            new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                            Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
                            setResultCode(11);
                            return;
                        }
                        return;
                    }
                    k59 k59Var = new k59(this, (byte) 0);
                    try {
                        hvd.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        k59Var.e(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        k59Var.e(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                k59 k59Var2 = new k59(this, (byte) 0);
                if (Build.VERSION.SDK_INT < 24) {
                    k59Var2.e(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    k59Var2.e(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            k59 k59Var3 = new k59(this, (byte) 0);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                k59Var3.e(16, null);
                return;
            }
            if (f7e.a(Build.VERSION.SDK_INT >= 24 ? ui0.h(context) : context.getCodeCacheDir())) {
                k59Var3.e(14, null);
            } else {
                k59Var3.e(15, null);
            }
        }
    }
}
