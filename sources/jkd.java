// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jkd implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f81 b;

    public /* synthetic */ jkd(f81 f81Var, byte b) {
        this.a = b;
        this.b = f81Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        f81 f81Var = this.b;
        switch (b) {
            case 0:
                tk4.d("wear-auth: /answer send failed: " + exc.getMessage());
                f81Var.setLoading(false);
                break;
            default:
                tk4.d("wear-auth: /token send failed: " + exc.getMessage());
                f81Var.setLoading(false);
                break;
        }
    }
}
