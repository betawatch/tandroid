// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class aka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fka b;

    public /* synthetic */ aka(fka fkaVar, byte b) {
        this.a = b;
        this.b = fkaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                fkaVar.Y1.clear();
                fkaVar.S1.d.b(true);
                fkaVar.e1(true, false);
                break;
            default:
                fkaVar.Z0(false);
                break;
        }
    }
}
