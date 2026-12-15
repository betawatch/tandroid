// default package

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rh4 extends Thread {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh4(qva qvaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = qvaVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(hoa.d0)) {
                    ArrayList f1 = bm.f1();
                    int size = f1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) f1.get(i);
                            if (file.getAbsolutePath().startsWith(hoa.d0)) {
                                externalStorageDirectory = file;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                File file2 = new File(a.b.getExternalFilesDir(null), "Telegram");
                File file3 = new File(externalStorageDirectory, "Telegram");
                filesMigrationService.a = FilesMigrationService.b(file3);
                long currentTimeMillis = System.currentTimeMillis();
                if (file3.canRead() && file3.canWrite()) {
                    filesMigrationService.c(file3, file2);
                }
                cg4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                bm.f3(new wy3((Object) this, (byte) 22));
                break;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        kja.l(e);
                    }
                } while (((qva) this.b).j());
        }
    }

    public rh4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
