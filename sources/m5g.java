// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5g implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e61 b;

    public /* synthetic */ m5g(e61 e61Var, byte b) {
        this.a = b;
        this.b = e61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        e61 e61Var = this.b;
        switch (b) {
            case 0:
                xc4.d("wear-auth: /answer send failed: " + exc.getMessage());
                e61Var.setLoading(false);
                break;
            default:
                xc4.d("wear-auth: /token send failed: " + exc.getMessage());
                e61Var.setLoading(false);
                break;
        }
    }
}
