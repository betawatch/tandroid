// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f7a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7a b;

    public /* synthetic */ f7a(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 0:
                if (j7aVar.Z == null) {
                    j7aVar.dismiss();
                    break;
                }
                break;
            default:
                j7aVar.dismiss();
                break;
        }
    }
}
