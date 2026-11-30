// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ng1 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new ng1());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        og1 og1Var = (og1) view;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        og1Var.setText(charSequence);
        og1Var.r.setText(charSequence2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new og1(context, trbVar);
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
