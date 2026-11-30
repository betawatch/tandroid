// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p2c b;

    public /* synthetic */ e2c(p2c p2cVar, byte b) {
        this.a = b;
        this.b = p2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p2c p2cVar = this.b;
        switch (b) {
            case 0:
                lq7 f = lq7.f(p2cVar.currentAccount);
                int i = ef7.s5;
                f.k(2, 512);
                break;
            default:
                p2cVar.a.b();
                p2cVar.b.b();
                p2cVar.d.clear();
                SharedPreferences.Editor edit = p2cVar.getUserConfig().j().edit();
                for (String str : p2cVar.getUserConfig().j().getAll().keySet()) {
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
