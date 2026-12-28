// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ht5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ht5(int i, String str, boolean z) {
        this.c = i;
        this.b = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                yv7.f(i).k(yv7.X1, str, Boolean.valueOf(z));
                break;
            default:
                cyf cyfVar = (cyf) fyf.a.get(str);
                if (cyfVar != null && cyfVar.v != null) {
                    if (!fyf.g.contains(cyfVar)) {
                        cyfVar.M = i;
                        cyfVar.N = z;
                        ArrayList arrayList = fyf.f;
                        arrayList.remove(cyfVar);
                        arrayList.add(cyfVar);
                        fyf.o();
                        break;
                    } else {
                        cyfVar.M = i;
                        cyfVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ht5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
