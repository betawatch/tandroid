// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu implements qvc {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ uu d;

    public /* synthetic */ pu(o oVar, String str, boolean[] zArr, uu uuVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = uuVar;
    }

    @Override // qvc
    public final Object run() {
        String str = this.b;
        if (!l21.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        uu uuVar = this.d;
        if (uuVar != null) {
            uuVar.c = new fi2(oVar, uuVar, (byte) 26);
        } else {
            rx rxVar = oVar.O;
            if (rxVar != null) {
                rxVar.a(true);
            }
        }
        l21.t(oVar.P, Uri.parse(str), true, true, false, uuVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
