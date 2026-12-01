// default package

import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class taa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oca b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ taa(oca ocaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                ocaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
