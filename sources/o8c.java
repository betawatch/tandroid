// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class o8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8c b;

    public /* synthetic */ o8c(z8c z8cVar, byte b) {
        this.a = b;
        this.b = z8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                rv7 f = rv7.f(z8cVar.currentAccount);
                int i = lj7.w5;
                f.k(2, 512);
                break;
            default:
                z8cVar.a.b();
                z8cVar.b.b();
                z8cVar.d.clear();
                SharedPreferences.Editor edit = z8cVar.getUserConfig().j().edit();
                for (String str : z8cVar.getUserConfig().j().getAll().keySet()) {
                    if (str.startsWith("topics_load_offset_message_id_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_load_offset_date_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_load_offset_topic_id_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_end_reached_")) {
                        edit.remove(str);
                    }
                }
                edit.apply();
                break;
        }
    }
}
