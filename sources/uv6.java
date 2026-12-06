// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class uv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ uv6(vw6 vw6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = vw6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        vw6 vw6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new uv6(vw6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                vw6Var.b(str, arrayList);
                break;
            default:
                vw6Var.b(str, arrayList);
                break;
        }
    }
}
