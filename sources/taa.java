// default package

import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
