// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class h1c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1c b;

    public /* synthetic */ h1c(s1c s1cVar, byte b) {
        this.a = b;
        this.b = s1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s1c s1cVar = this.b;
        switch (b) {
            case 0:
                op7 f = op7.f(s1cVar.currentAccount);
                int i = ye7.t5;
                f.k(2, 512);
                break;
            default:
                s1cVar.a.b();
                s1cVar.b.b();
                s1cVar.d.clear();
                SharedPreferences.Editor edit = s1cVar.getUserConfig().j().edit();
                for (String str : s1cVar.getUserConfig().j().getAll().keySet()) {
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
