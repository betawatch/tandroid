// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class u6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7c b;

    public /* synthetic */ u6c(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                dv7 f = dv7.f(f7cVar.currentAccount);
                int i = xi7.w5;
                f.k(2, 512);
                break;
            default:
                f7cVar.a.b();
                f7cVar.b.b();
                f7cVar.d.clear();
                SharedPreferences.Editor edit = f7cVar.getUserConfig().j().edit();
                for (String str : f7cVar.getUserConfig().j().getAll().keySet()) {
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
