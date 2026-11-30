// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt implements yec {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ vt d;

    public /* synthetic */ pt(o oVar, String str, boolean[] zArr, vt vtVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = vtVar;
    }

    @Override // yec
    public final Object run() {
        String str = this.b;
        if (!n01.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        vt vtVar = this.d;
        if (vtVar != null) {
            vtVar.c = new ef2(oVar, vtVar, (byte) 25);
        } else {
            sw swVar = oVar.L;
            if (swVar != null) {
                swVar.a(true);
            }
        }
        n01.t(oVar.M, Uri.parse(str), true, true, false, vtVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
