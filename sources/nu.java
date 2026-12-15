// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu implements imc {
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

    @Override // imc
    public final Object run() {
        String str = this.b;
        if (!v11.g(Uri.parse(str), false, this.c)) {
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
        v11.t(oVar.M, Uri.parse(str), true, true, false, suVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
