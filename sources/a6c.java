// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class a6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6c b;

    public /* synthetic */ a6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                yt7 f = yt7.f(l6cVar.currentAccount);
                int i = qh7.w5;
                f.k(2, 512);
                break;
            default:
                l6cVar.a.b();
                l6cVar.b.b();
                l6cVar.d.clear();
                SharedPreferences.Editor edit = l6cVar.getUserConfig().j().edit();
                for (String str : l6cVar.getUserConfig().j().getAll().keySet()) {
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
