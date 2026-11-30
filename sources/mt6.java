// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ mt6(nu6 nu6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = nu6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        nu6 nu6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new mt6(nu6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                nu6Var.b(str, arrayList);
                break;
            default:
                nu6Var.b(str, arrayList);
                break;
        }
    }
}
