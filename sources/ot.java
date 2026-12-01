// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot implements khc {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ ut d;

    public /* synthetic */ ot(o oVar, String str, boolean[] zArr, ut utVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = utVar;
    }

    @Override // khc
    public final Object run() {
        String str = this.b;
        if (!y01.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        ut utVar = this.d;
        if (utVar != null) {
            utVar.c = new yf2(oVar, utVar, (byte) 25);
        } else {
            rw rwVar = oVar.L;
            if (rwVar != null) {
                rwVar.a(true);
            }
        }
        y01.t(oVar.M, Uri.parse(str), true, true, false, utVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
