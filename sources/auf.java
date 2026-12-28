// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class auf implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v61 b;

    public /* synthetic */ auf(v61 v61Var, byte b) {
        this.a = b;
        this.b = v61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        v61 v61Var = this.b;
        switch (b) {
            case 0:
                tg4.d("wear-auth: /answer send failed: " + exc.getMessage());
                v61Var.setLoading(false);
                break;
            default:
                tg4.d("wear-auth: /token send failed: " + exc.getMessage());
                v61Var.setLoading(false);
                break;
        }
    }
}
