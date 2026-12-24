// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class tga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ tga(pia piaVar, String str, List list, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                piaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
