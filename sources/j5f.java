// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class j5f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t5f b;

    public /* synthetic */ j5f(t5f t5fVar, byte b) {
        this.a = b;
        this.b = t5fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t5f t5fVar = this.b;
        switch (b) {
            case 0:
                jq7 f = jq7.f(t5fVar.currentAccount);
                int i = rd7.A5;
                f.k(2, 512);
                break;
            default:
                t5fVar.a.b();
                t5fVar.b.b();
                t5fVar.d.clear();
                SharedPreferences.Editor edit = t5fVar.getUserConfig().j().edit();
                for (String str : t5fVar.getUserConfig().j().getAll().keySet()) {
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
