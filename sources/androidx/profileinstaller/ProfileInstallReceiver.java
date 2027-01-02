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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                vpg.b(context, new mc((byte) 1), new vm7(this, (byte) 9), true);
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
                    vm7 vm7Var = new vm7(this, (byte) 9);
                    try {
                        vpg.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        vm7Var.h(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        vm7Var.h(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                vm7 vm7Var2 = new vm7(this, (byte) 9);
                if (Build.VERSION.SDK_INT < 24) {
                    vm7Var2.h(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    vm7Var2.h(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            vm7 vm7Var3 = new vm7(this, (byte) 9);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                vm7Var3.h(16, null);
                return;
            }
            if (u2h.a(Build.VERSION.SDK_INT >= 24 ? dj0.m(context) : context.getCodeCacheDir())) {
                vm7Var3.h(14, null);
            } else {
                vm7Var3.h(15, null);
            }
        }
    }
}
