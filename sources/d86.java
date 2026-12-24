// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d86 implements ym7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ om3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ de h;

    public /* synthetic */ d86(LaunchActivity launchActivity, int i, om3 om3Var, boolean z, ArrayList arrayList, Uri uri, de deVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = om3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = deVar;
    }

    @Override // ym7
    public final void run(long j) {
        de deVar = this.h;
        String str = LaunchActivity.G1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle j2 = xu2.j("scrollToTopOnResume", true);
            if (!bm.S1()) {
                xw7.f(this.b).k(xw7.s, new Object[0]);
            }
            if (qi3.D(j)) {
                j2.putLong("user_id", j);
            } else {
                j2.putLong("chat_id", -j);
            }
            zv1 zv1Var = new zv1(j2);
            zv1Var.S9 = true;
            tr5 O = launchActivity.O();
            om3 om3Var = this.c;
            ((ActionBarLayout) O).T(zv1Var, om3Var != null || this.d, om3Var == null);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.X = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.k0(true);
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
