// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ kr3(ngc ngcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(arrayList);
                break;
            default:
                if (ngcVar != null) {
                    ngcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
