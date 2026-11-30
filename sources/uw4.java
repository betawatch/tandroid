// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww4 b;

    public /* synthetic */ uw4(ww4 ww4Var, byte b) {
        this.a = b;
        this.b = ww4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                ww4Var.c(null);
                break;
            default:
                ww4Var.d();
                break;
        }
    }
}
