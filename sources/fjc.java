// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class fjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjc b;

    public /* synthetic */ fjc(qjc qjcVar, byte b) {
        this.a = b;
        this.b = qjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qjc qjcVar = this.b;
        switch (b) {
            case 0:
                j38 f = j38.f(qjcVar.currentAccount);
                int i = pq7.A5;
                f.k(2, 512);
                break;
            default:
                qjcVar.a.b();
                qjcVar.b.b();
                qjcVar.d.clear();
                SharedPreferences.Editor edit = qjcVar.getUserConfig().j().edit();
                for (String str : qjcVar.getUserConfig().j().getAll().keySet()) {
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
