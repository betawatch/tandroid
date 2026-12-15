// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d7a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7a b;

    public /* synthetic */ d7a(h7a h7aVar, byte b) {
        this.a = b;
        this.b = h7aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h7a h7aVar = this.b;
        switch (b) {
            case 0:
                if (h7aVar.Z == null) {
                    h7aVar.dismiss();
                    break;
                }
                break;
            default:
                h7aVar.dismiss();
                break;
        }
    }
}
