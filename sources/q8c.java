// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b9c b;

    public /* synthetic */ q8c(b9c b9cVar, byte b) {
        this.a = b;
        this.b = b9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b9c b9cVar = this.b;
        switch (b) {
            case 0:
                sv7 f = sv7.f(b9cVar.currentAccount);
                int i = mj7.w5;
                f.k(2, 512);
                break;
            default:
                b9cVar.a.b();
                b9cVar.b.b();
                b9cVar.d.clear();
                SharedPreferences.Editor edit = b9cVar.getUserConfig().j().edit();
                for (String str : b9cVar.getUserConfig().j().getAll().keySet()) {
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
