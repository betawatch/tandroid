// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a5a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5a b;

    public /* synthetic */ a5a(e5a e5aVar, byte b) {
        this.a = b;
        this.b = e5aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e5a e5aVar = this.b;
        switch (b) {
            case 0:
                e5aVar.Z1.clear();
                e5aVar.T1.d.b(true);
                e5aVar.j1(true, false);
                break;
            default:
                e5aVar.e1(false);
                break;
        }
    }
}
