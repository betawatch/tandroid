// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class hd6 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new hd6());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((id6) view).set((nd6) cecVar.H);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        id6 id6Var = new id6(i, context, false);
        id6Var.setLayoutParams(new bd9(-2, -2));
        return id6Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.H == cecVar2.H;
    }
}
