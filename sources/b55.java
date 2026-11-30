// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b55 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um7 b;

    public /* synthetic */ b55(um7 um7Var, byte b) {
        this.a = b;
        this.b = um7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        um7 um7Var = this.b;
        switch (b) {
            case 0:
                um7Var.dismiss();
                break;
            default:
                um7Var.dismiss();
                break;
        }
    }
}
