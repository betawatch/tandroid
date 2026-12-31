// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class m9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ m9a(hba hbaVar, String str, List list, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                hbaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
