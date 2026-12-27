// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g84 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ mgf b;
    public final /* synthetic */ h6 c;

    public g84(h6 h6Var, boolean[] zArr, mgf mgfVar) {
        this.c = h6Var;
        this.a = zArr;
        this.b = mgfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j84 j84Var = (j84) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        df[] dfVarArr = {new df(3, null, j84Var.J.getContext())};
        i6d i6dVar = new i6d();
        j94 j94Var = j84Var.J;
        String str = j84Var.x;
        if (str == null) {
            str = j94Var.a1[0];
        }
        i6dVar.lang_code = str;
        an.i3(new ps7((Object) this, (Object) dfVarArr, ConnectionsManager.getInstance(j94Var.g1).sendRequest(i6dVar, new aq0((Object) this, (Object) dfVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
