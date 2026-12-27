// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv implements ihe {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ sv d;

    public /* synthetic */ nv(o oVar, String str, boolean[] zArr, sv svVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = svVar;
    }

    @Override // ihe
    public final Object run() {
        String str = this.b;
        if (!g31.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        sv svVar = this.d;
        if (svVar != null) {
            svVar.c = new aj2(oVar, svVar, (byte) 27);
        } else {
            qy qyVar = oVar.O;
            if (qyVar != null) {
                qyVar.a(true);
            }
        }
        g31.t(oVar.P, Uri.parse(str), true, true, false, svVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
