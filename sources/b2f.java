// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b2f implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y71 b;

    public /* synthetic */ b2f(y71 y71Var, byte b) {
        this.a = b;
        this.b = y71Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        y71 y71Var = this.b;
        switch (b) {
            case 0:
                lk4.d("wear-auth: /answer send failed: " + exc.getMessage());
                y71Var.setLoading(false);
                break;
            default:
                lk4.d("wear-auth: /token send failed: " + exc.getMessage());
                y71Var.setLoading(false);
                break;
        }
    }
}
