// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class e17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e17(Object obj, int i, long j, int i2, byte b) {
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
                    tL_document.id = yxa.p();
                    mediaController.h1.user_id = hwc.h(i).e();
                    mediaController.h1.mime_type = "audio/ogg";
                    yxa.z();
                    try {
                        mediaController.z1 = new m50(a.b, ok4.B(1), new l17(mediaController));
                        a60 a60Var = mediaController.z1.b;
                        a60Var.getClass();
                        a60.s();
                        if (a60Var.G != 1 || !a60Var.g()) {
                            throw new IllegalStateException("Unable to start AudioRecorderV2");
                        }
                        a60Var.h.b("start requested");
                        a60Var.d();
                        a60Var.u(2);
                        a60Var.w(0L, -1L, null);
                        if (g41.a) {
                            tk4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        tk4.e("AudioRecorderV2 failed", e);
                        j38.f(mediaController.j1).k(j38.o2, Integer.valueOf(mediaController.i1));
                        mediaController.s(false);
                        return;
                    }
                }
                return;
            case 1:
                et7 et7Var = (et7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = et7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    et7Var.b.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    et7Var.p(e2, true);
                    return;
                }
            default:
                ((ycc) this.e).e(this.b, this.d, this.c);
                return;
        }
    }
}
