// default package

import android.net.Uri;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu implements pkc {
    public final /* synthetic */ o a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ ru d;

    public /* synthetic */ mu(o oVar, String str, boolean[] zArr, ru ruVar) {
        this.a = oVar;
        this.b = str;
        this.c = zArr;
        this.d = ruVar;
    }

    @Override // pkc
    public final Object run() {
        String str = this.b;
        if (!v11.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        o oVar = this.a;
        ru ruVar = this.d;
        if (ruVar != null) {
            ruVar.c = new tg2(oVar, ruVar, (byte) 26);
        } else {
            ox oxVar = oVar.L;
            if (oxVar != null) {
                oxVar.a(true);
            }
        }
        v11.t(oVar.M, Uri.parse(str), true, true, false, ruVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
