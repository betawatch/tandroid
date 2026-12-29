// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class lwe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wwe b;

    public /* synthetic */ lwe(wwe wweVar, byte b) {
        this.a = b;
        this.b = wweVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wwe wweVar = this.b;
        switch (b) {
            case 0:
                ex7 f = ex7.f(wweVar.currentAccount);
                int i = mk7.A5;
                f.k(2, 512);
                break;
            default:
                wweVar.a.b();
                wweVar.b.b();
                wweVar.d.clear();
                SharedPreferences.Editor edit = wweVar.getUserConfig().j().edit();
                for (String str : wweVar.getUserConfig().j().getAll().keySet()) {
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
