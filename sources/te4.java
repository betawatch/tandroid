// default package

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class te4 extends Thread {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te4(rpa rpaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = rpaVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(qia.e0)) {
                    ArrayList d1 = hl.d1();
                    int size = d1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) d1.get(i);
                            if (file.getAbsolutePath().startsWith(qia.e0)) {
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
                ed4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                hl.d3(new xw3((Object) this, (byte) 19));
                break;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        qja.k(e);
                    }
                } while (((rpa) this.b).j());
        }
    }

    public te4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
