// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
