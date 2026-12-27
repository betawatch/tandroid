// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv implements wfe {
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

    @Override // wfe
    public final Object run() {
        String str = this.b;
        if (!f31.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        sv svVar = this.d;
        if (svVar != null) {
            svVar.c = new zi2(oVar, svVar, (byte) 27);
        } else {
            qy qyVar = oVar.O;
            if (qyVar != null) {
                qyVar.a(true);
            }
        }
        f31.t(oVar.P, Uri.parse(str), true, true, false, svVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
