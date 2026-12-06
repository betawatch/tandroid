// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ lua c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r26(lua luaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = luaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        lua luaVar = this.c;
        switch (b) {
            case 0:
                i36 i36Var = (i36) luaVar;
                if (i36Var.A1 == ((w26) obj)) {
                    i36Var.A1 = null;
                }
                i36Var.k0(false);
                i36Var.y0(i);
                break;
            default:
                q38 q38Var = (q38) luaVar;
                q38Var.O1 = null;
                if (((boolean[]) obj)[0]) {
                    q38Var.s0(false);
                }
                q38Var.L0(i);
                break;
        }
    }
}
