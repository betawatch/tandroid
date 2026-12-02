// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot implements nhc {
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

    @Override // nhc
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
