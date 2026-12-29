// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d8a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i8a b;

    public /* synthetic */ d8a(i8a i8aVar, byte b) {
        this.a = b;
        this.b = i8aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        i8a i8aVar = this.b;
        switch (b) {
            case 0:
                if (i8aVar.d0 == null) {
                    i8aVar.dismiss();
                    break;
                }
                break;
            default:
                i8aVar.dismiss();
                break;
        }
    }
}
