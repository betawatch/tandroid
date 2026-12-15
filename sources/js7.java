// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt7 b;

    public /* synthetic */ js7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.g1();
                break;
            default:
                mt7Var.finishPreviewFragment();
                break;
        }
    }
}
