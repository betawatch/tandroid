// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a8a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8a b;

    public /* synthetic */ a8a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                e8aVar.V1.clear();
                e8aVar.P1.d.b(true);
                e8aVar.d1(true, false);
                break;
            default:
                e8aVar.Y0(false);
                break;
        }
    }
}
