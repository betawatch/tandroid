// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q5g implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k61 b;

    public /* synthetic */ q5g(k61 k61Var, byte b) {
        this.a = b;
        this.b = k61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        k61 k61Var = this.b;
        switch (b) {
            case 0:
                qe4.d("wear-auth: /answer send failed: " + exc.getMessage());
                k61Var.setLoading(false);
                break;
            default:
                qe4.d("wear-auth: /token send failed: " + exc.getMessage());
                k61Var.setLoading(false);
                break;
        }
    }
}
