// default package

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kg4 extends Thread {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg4(ora oraVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = oraVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FilesMigrationService filesMigrationService = (FilesMigrationService) this.b;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (!TextUtils.isEmpty(mka.d0)) {
                    ArrayList e1 = pl.e1();
                    int size = e1.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            File file = (File) e1.get(i);
                            if (file.getAbsolutePath().startsWith(mka.d0)) {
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
                ve4.b("move time = " + (System.currentTimeMillis() - currentTimeMillis));
                a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("migration_to_scoped_storage_finished", true).apply();
                pl.e3(new yx3((Object) this, (byte) 21));
                break;
            default:
                do {
                    try {
                    } catch (InterruptedException e) {
                        cqa.k(e);
                    }
                } while (((ora) this.b).j());
        }
    }

    public kg4(FilesMigrationService filesMigrationService) {
        this.b = filesMigrationService;
    }
}
