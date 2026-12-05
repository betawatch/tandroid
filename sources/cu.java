// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu implements xjc {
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

    @Override // xjc
    public final Object run() {
        String str = this.b;
        if (!l11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        iu iuVar = this.d;
        if (iuVar != null) {
            iuVar.c = new lg2(oVar, iuVar, (byte) 25);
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
