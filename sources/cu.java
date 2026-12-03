// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu implements iic {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ iu d;

    public /* synthetic */ cu(o oVar, String str, boolean[] zArr, iu iuVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = iuVar;
    }

    @Override // iic
    public final Object run() {
        String str = this.b;
        if (!l11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        iu iuVar = this.d;
        if (iuVar != null) {
            iuVar.c = new mg2(oVar, iuVar, (byte) 25);
        } else {
            fx fxVar = oVar.L;
            if (fxVar != null) {
                fxVar.a(true);
            }
        }
        l11.t(oVar.M, Uri.parse(str), true, true, false, iuVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
