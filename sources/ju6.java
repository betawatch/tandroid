// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ju6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ ju6(kv6 kv6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = kv6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        kv6 kv6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ju6(kv6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                kv6Var.b(str, arrayList);
                break;
            default:
                kv6Var.b(str, arrayList);
                break;
        }
    }
}
