// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ fw8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                profileActivity.n3(true);
                break;
            case 1:
                profileActivity.n3(true);
                break;
            default:
                vt8 vt8Var = profileActivity.O;
                if (vt8Var != null) {
                    vt8Var.f1(14);
                    profileActivity.n3(false);
                    break;
                }
                break;
        }
    }
}
