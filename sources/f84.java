// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f84 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ xef b;
    public final /* synthetic */ h6 c;

    public f84(h6 h6Var, boolean[] zArr, xef xefVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = xefVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i84 i84Var = (i84) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        df[] dfVarArr = {new df(3, null, i84Var.J.getContext())};
        a5d a5dVar = new a5d();
        i94 i94Var = i84Var.J;
        String str = i84Var.x;
        if (str == null) {
            str = i94Var.a1[0];
        }
        a5dVar.lang_code = str;
        an.i3(new bs7((Object) this, (Object) dfVarArr, ConnectionsManager.getInstance(i94Var.g1).sendRequest(a5dVar, new aq0((Object) this, (Object) dfVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
