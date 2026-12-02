// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class es0 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new es0());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        fs0 fs0Var = (fs0) view;
        sac sacVar = (sac) cecVar.H;
        fs0Var.a.setText(sacVar.b);
        fs0Var.b.setText(sacVar.c);
        if (fs0Var.c != z) {
            fs0Var.invalidate();
        }
        fs0Var.c = z;
        fs0Var.setWillNotDraw(!z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new fs0(context);
    }
}
