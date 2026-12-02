// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ip9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new ip9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        jp9 jp9Var = (jp9) view;
        jp9Var.set((TL_iv.RichMessage) cecVar.H);
        jp9Var.setTranslationLoading(cecVar.e);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d && cecVar.H == cecVar2.H && cecVar.e == cecVar2.e;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        jp9 jp9Var = new jp9(i, stbVar, context);
        jp9Var.setPadding(ol.M(20.0f), 0, ol.M(20.0f), ol.M(16.0f));
        return jp9Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }
}
