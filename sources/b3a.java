// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b3a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f3a b;

    public /* synthetic */ b3a(f3a f3aVar, byte b) {
        this.a = b;
        this.b = f3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        f3a f3aVar = this.b;
        switch (b) {
            case 0:
                if (f3aVar.Z == null) {
                    f3aVar.dismiss();
                    break;
                }
                break;
            default:
                f3aVar.dismiss();
                break;
        }
    }
}
