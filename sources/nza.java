// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ nza(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                dv8 dv8Var = profileActivity.R;
                if (dv8Var != null) {
                    dv8Var.m1(14);
                    profileActivity.H3(false);
                    break;
                }
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                profileActivity.presentFragment(new yf1(null));
                break;
        }
    }
}
