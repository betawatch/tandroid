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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                tnd.b(context, new qc((byte) 1), new ap3(this, (byte) 27), true);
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
                    ap3 ap3Var = new ap3(this, (byte) 27);
                    try {
                        tnd.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        ap3Var.i(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        ap3Var.i(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                ap3 ap3Var2 = new ap3(this, (byte) 27);
                if (Build.VERSION.SDK_INT < 24) {
                    ap3Var2.i(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    ap3Var2.i(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            ap3 ap3Var3 = new ap3(this, (byte) 27);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                ap3Var3.i(16, null);
                return;
            }
            if (nzd.a(Build.VERSION.SDK_INT >= 24 ? ji0.h(context) : context.getCodeCacheDir())) {
                ap3Var3.i(14, null);
            } else {
                ap3Var3.i(15, null);
            }
        }
    }
}
