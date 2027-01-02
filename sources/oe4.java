// default package

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oe4 extends Thread {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe4(hka hkaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = hkaVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(yda.c0)) {
                    ArrayList g1 = pm.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) g1.get(i);
                            if (file.getAbsolutePath().startsWith(yda.c0)) {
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
                xc4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                pm.h3(new mw3((Object) this, (byte) 24));
                break;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        d7a.q(e);
                    }
                } while (((hka) this.b).j());
        }
    }

    public oe4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
