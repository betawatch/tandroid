// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class k3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3c b;

    public /* synthetic */ k3c(v3c v3cVar, byte b) {
        this.a = b;
        this.b = v3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v3c v3cVar = this.b;
        switch (b) {
            case 0:
                nr7 f = nr7.f(v3cVar.currentAccount);
                int i = fg7.s5;
                f.k(2, 512);
                break;
            default:
                v3cVar.a.b();
                v3cVar.b.b();
                v3cVar.d.clear();
                SharedPreferences.Editor edit = v3cVar.getUserConfig().j().edit();
                for (String str : v3cVar.getUserConfig().j().getAll().keySet()) {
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
