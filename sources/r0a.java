// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r0a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v0a b;

    public /* synthetic */ r0a(v0a v0aVar, byte b) {
        this.a = b;
        this.b = v0aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v0a v0aVar = this.b;
        switch (b) {
            case 0:
                if (v0aVar.Z == null) {
                    v0aVar.dismiss();
                    break;
                }
                break;
            default:
                v0aVar.dismiss();
                break;
        }
    }
}
