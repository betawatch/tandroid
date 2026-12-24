// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class joa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ joa(eqa eqaVar, String str, List list, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                eqaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
