// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class qs0 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new qs0());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        rs0 rs0Var = (rs0) view;
        sec secVar = (sec) zhcVar.H;
        rs0Var.a.setText(secVar.b);
        rs0Var.b.setText(secVar.c);
        if (rs0Var.c != z) {
            rs0Var.invalidate();
        }
        rs0Var.c = z;
        rs0Var.setWillNotDraw(!z);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new rs0(context);
    }
}
