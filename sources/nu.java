// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu implements rmc {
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

    @Override // rmc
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
