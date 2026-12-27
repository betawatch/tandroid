// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class grb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lrb b;

    public /* synthetic */ grb(lrb lrbVar, byte b) {
        this.a = b;
        this.b = lrbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lrb lrbVar = this.b;
        switch (b) {
            case 0:
                lrbVar.V0();
                break;
            default:
                lrbVar.Y0();
                break;
        }
    }
}
