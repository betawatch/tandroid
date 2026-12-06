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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                opd.b(context, new sc((byte) 1), new pm4(this), true);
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
                    pm4 pm4Var = new pm4(this);
                    try {
                        opd.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        pm4Var.h(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        pm4Var.h(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                pm4 pm4Var2 = new pm4(this);
                if (Build.VERSION.SDK_INT < 24) {
                    pm4Var2.h(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    pm4Var2.h(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            pm4 pm4Var3 = new pm4(this);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                pm4Var3.h(16, null);
                return;
            }
            if (i1e.a(Build.VERSION.SDK_INT >= 24 ? oi0.h(context) : context.getCodeCacheDir())) {
                pm4Var3.h(14, null);
            } else {
                pm4Var3.h(15, null);
            }
        }
    }
}
