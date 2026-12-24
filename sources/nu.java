// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu implements upc {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ su d;

    public /* synthetic */ nu(o oVar, String str, boolean[] zArr, su suVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = suVar;
    }

    @Override // upc
    public final Object run() {
        String str = this.b;
        if (!s11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        su suVar = this.d;
        if (suVar != null) {
            suVar.c = new ch2(oVar, suVar, (byte) 26);
        } else {
            px pxVar = oVar.L;
            if (pxVar != null) {
                pxVar.a(true);
            }
        }
        s11.t(oVar.M, Uri.parse(str), true, true, false, suVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
