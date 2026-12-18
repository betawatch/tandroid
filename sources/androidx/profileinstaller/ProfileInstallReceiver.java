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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                m2e.b(context, new tc((byte) 1), new hn4(this, (byte) 29), true);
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
                    hn4 hn4Var = new hn4(this, (byte) 29);
                    try {
                        m2e.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        hn4Var.n(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        hn4Var.n(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                hn4 hn4Var2 = new hn4(this, (byte) 29);
                if (Build.VERSION.SDK_INT < 24) {
                    hn4Var2.n(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    hn4Var2.n(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            hn4 hn4Var3 = new hn4(this, (byte) 29);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                hn4Var3.n(16, null);
                return;
            }
            if (see.a(Build.VERSION.SDK_INT >= 24 ? gj0.h(context) : context.getCodeCacheDir())) {
                hn4Var3.n(14, null);
            } else {
                hn4Var3.n(15, null);
            }
        }
    }
}
