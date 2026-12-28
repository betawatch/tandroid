// default package

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ki4 extends Thread {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki4(bua buaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = buaVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(fna.c0)) {
                    ArrayList g1 = nm.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) g1.get(i);
                            if (file.getAbsolutePath().startsWith(fna.c0)) {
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
                tg4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                nm.h3(new wy3((Object) this, (byte) 27));
                break;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        t6a.q(e);
                    }
                } while (((bua) this.b).j());
        }
    }

    public ki4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
