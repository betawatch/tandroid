// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qo9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new qo9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ro9 ro9Var = (ro9) view;
        ro9Var.set((TL_iv.RichMessage) fdcVar.H);
        ro9Var.setTranslationLoading(fdcVar.e);
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d && fdcVar.H == fdcVar2.H && fdcVar.e == fdcVar2.e;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        ro9 ro9Var = new ro9(i, ysbVar, context);
        ro9Var.setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        return ro9Var;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return fdcVar.d == fdcVar2.d;
    }
}
