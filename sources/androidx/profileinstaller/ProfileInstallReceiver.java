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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                hqd.b(context, new tc((byte) 1), new cv4(this), true);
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
                    cv4 cv4Var = new cv4(this);
                    try {
                        hqd.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        cv4Var.h(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        cv4Var.h(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                cv4 cv4Var2 = new cv4(this);
                if (Build.VERSION.SDK_INT < 24) {
                    cv4Var2.h(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    cv4Var2.h(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            cv4 cv4Var3 = new cv4(this);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                cv4Var3.h(16, null);
                return;
            }
            if (b2e.a(Build.VERSION.SDK_INT >= 24 ? ti0.h(context) : context.getCodeCacheDir())) {
                cv4Var3.h(14, null);
            } else {
                cv4Var3.h(15, null);
            }
        }
    }
}
