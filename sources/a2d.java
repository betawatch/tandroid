// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a2d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o51 b;

    public /* synthetic */ a2d(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                zd4.d("wear-auth: /answer send failed: " + exc.getMessage());
                o51Var.setLoading(false);
                break;
            default:
                zd4.d("wear-auth: /token send failed: " + exc.getMessage());
                o51Var.setLoading(false);
                break;
        }
    }
}
