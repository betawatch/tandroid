// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tz6(Object obj, int i, long j, int i2, byte b) {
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
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                mediaController.A1 = null;
                if (mediaController.B1) {
                    MediaController.h0(true);
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    mediaController.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = hwa.p();
                    mediaController.h1.user_id = ztc.h(i).e();
                    mediaController.h1.mime_type = "audio/ogg";
                    hwa.x();
                    try {
                        mediaController.z1 = new l40(a.b, kj4.A(1), new a07(mediaController));
                        a50 a50Var = mediaController.z1.b;
                        a50Var.getClass();
                        a50.s();
                        if (a50Var.G != 1 || !a50Var.g()) {
                            throw new IllegalStateException("Unable to start AudioRecorderV2");
                        }
                        a50Var.h.b("start requested");
                        a50Var.d();
                        a50Var.u(2);
                        a50Var.w(0L, -1L, null);
                        if (g31.a) {
                            pj4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        pj4.e("AudioRecorderV2 failed", e);
                        v18.f(mediaController.j1).k(v18.o2, Integer.valueOf(mediaController.i1));
                        mediaController.s(false);
                        return;
                    }
                }
                return;
            default:
                sr7 sr7Var = (sr7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = sr7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    sr7Var.b.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    sr7Var.p(e2, true);
                    return;
                }
        }
    }
}
