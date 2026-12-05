// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ix3 implements DialogInterface.OnShowListener {
    public final /* synthetic */ nx3 a;

    public ix3(nx3 nx3Var) {
        this.a = nx3Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        nx3 nx3Var = this.a;
        o6d o6dVar = nx3Var.i1;
        if (nx3Var.C0() && o6dVar.f()) {
            o6dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
