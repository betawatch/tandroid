// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv implements uwc {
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

    @Override // uwc
    public final Object run() {
        String str = this.b;
        if (!k31.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        uv uvVar = this.d;
        if (uvVar != null) {
            uvVar.c = new hj2(oVar, uvVar, (byte) 27);
        } else {
            sy syVar = oVar.O;
            if (syVar != null) {
                syVar.a(true);
            }
        }
        k31.t(oVar.P, Uri.parse(str), true, true, false, uvVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
