// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class t5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e6c b;

    public /* synthetic */ t5c(e6c e6cVar, byte b) {
        this.a = b;
        this.b = e6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e6c e6cVar = this.b;
        switch (b) {
            case 0:
                rt7 f = rt7.f(e6cVar.currentAccount);
                int i = kh7.u5;
                f.k(2, 512);
                break;
            default:
                e6cVar.a.b();
                e6cVar.b.b();
                e6cVar.d.clear();
                SharedPreferences.Editor edit = e6cVar.getUserConfig().j().edit();
                for (String str : e6cVar.getUserConfig().j().getAll().keySet()) {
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
