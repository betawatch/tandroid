// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class bda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vea b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ bda(vea veaVar, String str, List list, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                veaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
