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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                cqg.b(context, new mc((byte) 1), new je8(this, (byte) 5), true);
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
                    je8 je8Var = new je8(this, (byte) 5);
                    try {
                        cqg.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        je8Var.r(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        je8Var.r(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                je8 je8Var2 = new je8(this, (byte) 5);
                if (Build.VERSION.SDK_INT < 24) {
                    je8Var2.r(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    je8Var2.r(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            je8 je8Var3 = new je8(this, (byte) 5);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                je8Var3.r(16, null);
                return;
            }
            if (b3h.a(Build.VERSION.SDK_INT >= 24 ? ej0.h(context) : context.getCodeCacheDir())) {
                je8Var3.r(14, null);
            } else {
                je8Var3.r(15, null);
            }
        }
    }
}
