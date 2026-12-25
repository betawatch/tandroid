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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                t3e.b(context, new oc((byte) 1), new ap8(this, (byte) 7), true);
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
                    ap8 ap8Var = new ap8(this, (byte) 7);
                    try {
                        t3e.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        ap8Var.g(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        ap8Var.g(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                ap8 ap8Var2 = new ap8(this, (byte) 7);
                if (Build.VERSION.SDK_INT < 24) {
                    ap8Var2.g(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    ap8Var2.g(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            ap8 ap8Var3 = new ap8(this, (byte) 7);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                ap8Var3.g(16, null);
                return;
            }
            if (dge.a(Build.VERSION.SDK_INT >= 24 ? gk0.h(context) : context.getCodeCacheDir())) {
                ap8Var3.g(14, null);
            } else {
                ap8Var3.g(15, null);
            }
        }
    }
}
