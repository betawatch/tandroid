// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class m3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3c b;

    public /* synthetic */ m3c(x3c x3cVar, byte b) {
        this.a = b;
        this.b = x3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x3c x3cVar = this.b;
        switch (b) {
            case 0:
                or7 f = or7.f(x3cVar.currentAccount);
                int i = fg7.s5;
                f.k(2, 512);
                break;
            default:
                x3cVar.a.b();
                x3cVar.b.b();
                x3cVar.d.clear();
                SharedPreferences.Editor edit = x3cVar.getUserConfig().j().edit();
                for (String str : x3cVar.getUserConfig().j().getAll().keySet()) {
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
