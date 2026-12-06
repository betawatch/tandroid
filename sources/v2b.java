// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class v2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y2b b;

    public /* synthetic */ v2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                y2bVar.invalidate();
                ul.e3(new v2b(y2bVar, (byte) 1));
                break;
            default:
                x2b x2bVar = y2bVar.e;
                if (x2bVar != null) {
                    y2bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((xv8) x2bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.p2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.q2(profileActivity.X6));
                    break;
                }
                break;
        }
    }
}
