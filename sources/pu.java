// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu implements jfc {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ vu d;

    public /* synthetic */ pu(o oVar, String str, boolean[] zArr, vu vuVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = vuVar;
    }

    @Override // jfc
    public final Object run() {
        String str = this.b;
        if (!m11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        vu vuVar = this.d;
        if (vuVar != null) {
            vuVar.c = new bg2(oVar, vuVar, (byte) 26);
        } else {
            sx sxVar = oVar.L;
            if (sxVar != null) {
                sxVar.a(true);
            }
        }
        m11.t(oVar.M, Uri.parse(str), true, true, false, vuVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
