// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k7a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o7a b;

    public /* synthetic */ k7a(o7a o7aVar, byte b) {
        this.a = b;
        this.b = o7aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o7a o7aVar = this.b;
        switch (b) {
            case 0:
                o7aVar.V1.clear();
                o7aVar.P1.d.b(true);
                o7aVar.d1(true, false);
                break;
            default:
                o7aVar.Y0(false);
                break;
        }
    }
}
