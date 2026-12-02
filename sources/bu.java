// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu implements iic {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ hu d;

    public /* synthetic */ bu(o oVar, String str, boolean[] zArr, hu huVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = huVar;
    }

    @Override // iic
    public final Object run() {
        String str = this.b;
        if (!k11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        hu huVar = this.d;
        if (huVar != null) {
            huVar.c = new lg2(oVar, huVar, (byte) 25);
        } else {
            ex exVar = oVar.L;
            if (exVar != null) {
                exVar.a(true);
            }
        }
        k11.t(oVar.M, Uri.parse(str), true, true, false, huVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
