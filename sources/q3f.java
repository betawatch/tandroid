// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3f implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z71 b;

    public /* synthetic */ q3f(z71 z71Var, byte b) {
        this.a = b;
        this.b = z71Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        z71 z71Var = this.b;
        switch (b) {
            case 0:
                mk4.d("wear-auth: /answer send failed: " + exc.getMessage());
                z71Var.setLoading(false);
                break;
            default:
                mk4.d("wear-auth: /token send failed: " + exc.getMessage());
                z71Var.setLoading(false);
                break;
        }
    }
}
