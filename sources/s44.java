// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s44 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ j75 b;
    public final /* synthetic */ g6 c;

    public s44(g6 g6Var, boolean[] zArr, j75 j75Var) {
        this.c = g6Var;
        this.a = zArr;
        this.b = j75Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v44 v44Var = (v44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ze[] zeVarArr = {new ze(3, null, v44Var.J.getContext())};
        e1e e1eVar = new e1e();
        u54 u54Var = v44Var.J;
        String str = v44Var.x;
        if (str == null) {
            str = u54Var.a1[0];
        }
        e1eVar.lang_code = str;
        nm.i3(new qm7((Object) this, (Object) zeVarArr, ConnectionsManager.getInstance(u54Var.g1).sendRequest(e1eVar, new dp0((Object) this, (Object) zeVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
