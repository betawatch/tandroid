// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class h8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8c b;

    public /* synthetic */ h8c(s8c s8cVar, byte b) {
        this.a = b;
        this.b = s8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                ov7 f = ov7.f(s8cVar.currentAccount);
                int i = ij7.w5;
                f.k(2, 512);
                break;
            default:
                s8cVar.a.b();
                s8cVar.b.b();
                s8cVar.d.clear();
                SharedPreferences.Editor edit = s8cVar.getUserConfig().j().edit();
                for (String str : s8cVar.getUserConfig().j().getAll().keySet()) {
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
