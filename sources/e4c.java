// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class e4c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4c b;

    public /* synthetic */ e4c(p4c p4cVar, byte b) {
        this.a = b;
        this.b = p4cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p4c p4cVar = this.b;
        switch (b) {
            case 0:
                ds7 f = ds7.f(p4cVar.currentAccount);
                int i = yg7.s5;
                f.k(2, 512);
                break;
            default:
                p4cVar.a.b();
                p4cVar.b.b();
                p4cVar.d.clear();
                SharedPreferences.Editor edit = p4cVar.getUserConfig().j().edit();
                for (String str : p4cVar.getUserConfig().j().getAll().keySet()) {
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
