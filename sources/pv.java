// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv implements cyc {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ uv d;

    public /* synthetic */ pv(o oVar, String str, boolean[] zArr, uv uvVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = uvVar;
    }

    @Override // cyc
    public final Object run() {
        String str = this.b;
        if (!m31.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        uv uvVar = this.d;
        if (uvVar != null) {
            uvVar.c = new jj2(oVar, uvVar, (byte) 27);
        } else {
            sy syVar = oVar.O;
            if (syVar != null) {
                syVar.a(true);
            }
        }
        m31.t(oVar.P, Uri.parse(str), true, true, false, uvVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
