// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ite implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tte b;

    public /* synthetic */ ite(tte tteVar, byte b) {
        this.a = b;
        this.b = tteVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tte tteVar = this.b;
        switch (b) {
            case 0:
                yv7 f = yv7.f(tteVar.currentAccount);
                int i = gj7.A5;
                f.k(2, 512);
                break;
            default:
                tteVar.a.b();
                tteVar.b.b();
                tteVar.d.clear();
                SharedPreferences.Editor edit = tteVar.getUserConfig().j().edit();
                for (String str : tteVar.getUserConfig().j().getAll().keySet()) {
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
