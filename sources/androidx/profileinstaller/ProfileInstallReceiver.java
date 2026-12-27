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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                vmf.b(context, new oc((byte) 1), new qr8(this, (byte) 4), true);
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
                    qr8 qr8Var = new qr8(this, (byte) 4);
                    try {
                        vmf.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        qr8Var.a(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        qr8Var.a(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                qr8 qr8Var2 = new qr8(this, (byte) 4);
                if (Build.VERSION.SDK_INT < 24) {
                    qr8Var2.a(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    qr8Var2.a(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            qr8 qr8Var3 = new qr8(this, (byte) 4);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                qr8Var3.a(16, null);
                return;
            }
            if (gzf.a(Build.VERSION.SDK_INT >= 24 ? dk0.h(context) : context.getCodeCacheDir())) {
                qr8Var3.a(14, null);
            } else {
                qr8Var3.a(15, null);
            }
        }
    }
}
