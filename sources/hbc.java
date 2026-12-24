// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class hbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sbc b;

    public /* synthetic */ hbc(sbc sbcVar, byte b) {
        this.a = b;
        this.b = sbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sbc sbcVar = this.b;
        switch (b) {
            case 0:
                xw7 f = xw7.f(sbcVar.currentAccount);
                int i = pk7.w5;
                f.k(2, 512);
                break;
            default:
                sbcVar.a.b();
                sbcVar.b.b();
                sbcVar.d.clear();
                SharedPreferences.Editor edit = sbcVar.getUserConfig().j().edit();
                for (String str : sbcVar.getUserConfig().j().getAll().keySet()) {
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
