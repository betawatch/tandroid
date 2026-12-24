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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                a5e.b(context, new oc((byte) 1), new zp8(this, (byte) 7), true);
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
                    zp8 zp8Var = new zp8(this, (byte) 7);
                    try {
                        a5e.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        zp8Var.g(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        zp8Var.g(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                zp8 zp8Var2 = new zp8(this, (byte) 7);
                if (Build.VERSION.SDK_INT < 24) {
                    zp8Var2.g(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    zp8Var2.g(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            zp8 zp8Var3 = new zp8(this, (byte) 7);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                zp8Var3.g(16, null);
                return;
            }
            if (ihe.a(Build.VERSION.SDK_INT >= 24 ? gk0.h(context) : context.getCodeCacheDir())) {
                zp8Var3.g(14, null);
            } else {
                zp8Var3.g(15, null);
            }
        }
    }
}
