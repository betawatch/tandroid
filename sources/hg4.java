// default package

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hg4 extends Thread {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg4(epa epaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = epaVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(oia.c0)) {
                    ArrayList g1 = pm.g1();
                    int size = g1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) g1.get(i);
                            if (file.getAbsolutePath().startsWith(oia.c0)) {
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
                qe4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                pm.h3(new xx3((Object) this, (byte) 24));
                break;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        qba.p(e);
                    }
                } while (((epa) this.b).j());
        }
    }

    public hg4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
