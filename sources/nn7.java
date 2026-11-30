// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn7 b;

    public /* synthetic */ nn7(zn7 zn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                zn7Var.finishPreviewFragment();
                break;
            default:
                zn7Var.J0();
                break;
        }
    }
}
