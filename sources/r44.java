// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r44 implements View.OnClickListener {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ i75 b;
    public final /* synthetic */ g6 c;

    public r44(g6 g6Var, boolean[] zArr, i75 i75Var) {
        this.c = g6Var;
        this.a = zArr;
        this.b = i75Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        u44 u44Var = (u44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ze[] zeVarArr = {new ze(3, null, u44Var.J.getContext())};
        jyd jydVar = new jyd();
        t54 t54Var = u44Var.J;
        String str = u44Var.x;
        if (str == null) {
            str = t54Var.a1[0];
        }
        jydVar.lang_code = str;
        nm.i3(new ll7((Object) this, (Object) zeVarArr, ConnectionsManager.getInstance(t54Var.g1).sendRequest(jydVar, new dp0((Object) this, (Object) zeVarArr, (Object) this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
