// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu implements ekc {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ nu d;

    public /* synthetic */ hu(o oVar, String str, boolean[] zArr, nu nuVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = nuVar;
    }

    @Override // ekc
    public final Object run() {
        String str = this.b;
        if (!q11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        nu nuVar = this.d;
        if (nuVar != null) {
            nuVar.c = new qg2(oVar, nuVar, (byte) 25);
        } else {
            kx kxVar = oVar.L;
            if (kxVar != null) {
                kxVar.a(true);
            }
        }
        q11.t(oVar.M, Uri.parse(str), true, true, false, nuVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
