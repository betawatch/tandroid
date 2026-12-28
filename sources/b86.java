// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b86 implements rl7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ zm3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ ze h;

    public /* synthetic */ b86(LaunchActivity launchActivity, int i, zm3 zm3Var, boolean z, ArrayList arrayList, Uri uri, ze zeVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = zm3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = zeVar;
    }

    @Override // rl7
    public final void run(long j) {
        ze zeVar = this.h;
        String str = LaunchActivity.I1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = du2.m("scrollToTopOnResume", true);
            if (!nm.S1()) {
                yv7.f(this.b).k(yv7.s, new Object[0]);
            }
            if (fj3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            yv1 yv1Var = new yv1(m);
            yv1Var.X9 = true;
            jr5 O = launchActivity.O();
            zm3 zm3Var = this.c;
            ((ActionBarLayout) O).U(yv1Var, zm3Var != null || this.d, zm3Var == null);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.a0 = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.k0(true);
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
