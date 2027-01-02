// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cp6(Object obj, int i, long j, int i2, byte b) {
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
                    rsb rsbVar = new rsb();
                    mediaController.h1 = rsbVar;
                    rsbVar.file_reference = new byte[0];
                    rsbVar.dc_id = TLObject.FLAG_31;
                    rsbVar.id = yda.p();
                    mediaController.h1.user_id = yhf.h(i).e();
                    mediaController.h1.mime_type = "audio/ogg";
                    yda.z();
                    try {
                        mediaController.z1 = new p40(a.b, sc4.B(1), new ya3((Object) mediaController, (byte) 26));
                        d50 d50Var = mediaController.z1.b;
                        d50Var.getClass();
                        d50.s();
                        if (d50Var.G != 1 || !d50Var.g()) {
                            throw new IllegalStateException("Unable to start AudioRecorderV2");
                        }
                        d50Var.h.b("start requested");
                        d50Var.d();
                        d50Var.u(2);
                        d50Var.w(0L, -1L, null);
                        if (i21.a) {
                            xc4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        xc4.e("AudioRecorderV2 failed", e);
                        jq7.f(mediaController.j1).k(jq7.o2, Integer.valueOf(mediaController.i1));
                        mediaController.s(false);
                        return;
                    }
                }
                return;
            case 1:
                hg7 hg7Var = (hg7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    hg7Var.b.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    hg7Var.p(e2, true);
                    return;
                }
            default:
                ((fze) this.e).e(this.b, this.d, this.c);
                return;
        }
    }
}
