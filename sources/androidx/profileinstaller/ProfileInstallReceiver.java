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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                jof.b(context, new oc((byte) 1), new qs8(this, (byte) 4), true);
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
                    qs8 qs8Var = new qs8(this, (byte) 4);
                    try {
                        jof.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        qs8Var.a(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        qs8Var.a(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                qs8 qs8Var2 = new qs8(this, (byte) 4);
                if (Build.VERSION.SDK_INT < 24) {
                    qs8Var2.a(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    qs8Var2.a(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            qs8 qs8Var3 = new qs8(this, (byte) 4);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                qs8Var3.a(16, null);
                return;
            }
            if (s0g.a(Build.VERSION.SDK_INT >= 24 ? dk0.h(context) : context.getCodeCacheDir())) {
                qs8Var3.a(14, null);
            } else {
                qs8Var3.a(15, null);
            }
        }
    }
}
