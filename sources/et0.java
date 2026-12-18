// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class et0 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new et0());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ft0 ft0Var = (ft0) view;
        tnc tncVar = (tnc) zqcVar.H;
        ft0Var.a.setText(tncVar.b);
        ft0Var.b.setText(tncVar.c);
        if (ft0Var.c != z) {
            ft0Var.invalidate();
        }
        ft0Var.c = z;
        ft0Var.setWillNotDraw(!z);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ft0(context);
    }
}
