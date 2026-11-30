// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class i8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ i8a(eaa eaaVar, String str, List list, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                eaaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
