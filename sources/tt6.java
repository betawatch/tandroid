// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class tt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tt6(Object obj, int i, long j, int i2, byte b) {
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
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                mediaController.x1 = null;
                if (mediaController.y1) {
                    MediaController.h0(true);
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    mediaController.e1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = TLObject.FLAG_31;
                    tL_document.id = doa.p();
                    mediaController.e1.user_id = wkc.h(i).e();
                    mediaController.e1.mime_type = "audio/ogg";
                    doa.x();
                    try {
                        mediaController.w1 = new b40(a.b, uf4.A(1), new au6(mediaController));
                        q40 q40Var = mediaController.w1.b;
                        q40Var.getClass();
                        q40.s();
                        if (q40Var.G != 1 || !q40Var.g()) {
                            throw new IllegalStateException("Unable to start AudioRecorderV2");
                        }
                        q40Var.h.b("start requested");
                        q40Var.d();
                        q40Var.u(2);
                        q40Var.w(0L, -1L, null);
                        if (o21.a) {
                            zf4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        zf4.e("AudioRecorderV2 failed", e);
                        ov7.f(mediaController.g1).k(ov7.o2, Integer.valueOf(mediaController.f1));
                        mediaController.t(false);
                        return;
                    }
                }
                return;
            default:
                wl7 wl7Var = (wl7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = wl7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    wl7Var.b.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    wl7Var.p(e2, true);
                    return;
                }
        }
    }
}
