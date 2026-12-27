// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class j2e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2e b;

    public /* synthetic */ j2e(u2e u2eVar, byte b) {
        this.a = b;
        this.b = u2eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u2e u2eVar = this.b;
        switch (b) {
            case 0:
                e38 f = e38.f(u2eVar.currentAccount);
                int i = kq7.A5;
                f.k(2, 512);
                break;
            default:
                u2eVar.a.b();
                u2eVar.b.b();
                u2eVar.d.clear();
                SharedPreferences.Editor edit = u2eVar.getUserConfig().j().edit();
                for (String str : u2eVar.getUserConfig().j().getAll().keySet()) {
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
