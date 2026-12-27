// default package

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cm4 extends Thread {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm4(d4b d4bVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = d4bVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(pwa.c0)) {
                    ArrayList g1 = an.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) g1.get(i);
                            if (file.getAbsolutePath().startsWith(pwa.c0)) {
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
                lk4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                an.h3(new f24((Object) this, (byte) 25));
                break;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        pfa.r(e);
                    }
                } while (((d4b) this.b).j());
        }
    }

    public cm4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
