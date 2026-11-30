// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class op6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ op6(Object obj, int i, long j, int i2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MediaController mediaController = (MediaController) this.e;
                int i = this.b;
                long j = this.c;
                int i2 = this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                mediaController.H1 = null;
                if (mediaController.I1) {
                    MediaController.l0(true);
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    mediaController.g1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = qia.p();
                    mediaController.g1.user_id = wec.h(i).e();
                    mediaController.g1.mime_type = "audio/ogg";
                    qia.x();
                    try {
                        u20 u20Var = new u20(a.b, zc4.A(1), new aq6(mediaController));
                        mediaController.G1 = u20Var;
                        if (!u20Var.c()) {
                            throw new IllegalStateException("Unable to start AudioRecorderV2");
                        }
                        if (g11.a) {
                            ed4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ed4.e("AudioRecorderV2 failed", e);
                        lq7.f(mediaController.i1).k(lq7.m2, Integer.valueOf(mediaController.h1));
                        mediaController.u(false);
                        return;
                    }
                }
                return;
            default:
                uh7 uh7Var = (uh7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = uh7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    uh7Var.b.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    uh7Var.p(e2, true);
                    return;
                }
        }
    }
}
