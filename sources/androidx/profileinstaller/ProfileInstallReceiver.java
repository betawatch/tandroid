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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                seg.b(context, new lc((byte) 1), new ph8(this, (byte) 4), true);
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
                    ph8 ph8Var = new ph8(this, (byte) 4);
                    try {
                        seg.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        ph8Var.f(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        ph8Var.f(7, e);
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                ph8 ph8Var2 = new ph8(this, (byte) 4);
                if (Build.VERSION.SDK_INT < 24) {
                    ph8Var2.f(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    ph8Var2.f(12, null);
                    return;
                }
            }
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            ph8 ph8Var3 = new ph8(this, (byte) 4);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                ph8Var3.f(16, null);
                return;
            }
            if (lrg.a(Build.VERSION.SDK_INT >= 24 ? kj0.h(context) : context.getCodeCacheDir())) {
                ph8Var3.f(14, null);
            } else {
                ph8Var3.f(15, null);
            }
        }
    }
}
