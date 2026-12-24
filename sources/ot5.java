// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ot5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ot5(int i, String str, boolean z) {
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
                xw7.f(i).k(xw7.X1, str, Boolean.valueOf(z));
                break;
            default:
                wed wedVar = (wed) zed.a.get(str);
                if (wedVar != null && wedVar.v != null) {
                    if (!zed.g.contains(wedVar)) {
                        wedVar.M = i;
                        wedVar.N = z;
                        ArrayList arrayList = zed.f;
                        arrayList.remove(wedVar);
                        arrayList.add(wedVar);
                        zed.o();
                        break;
                    } else {
                        wedVar.M = i;
                        wedVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ot5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
