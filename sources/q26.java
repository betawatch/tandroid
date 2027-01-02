// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q26 implements bg7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dk3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ bf h;

    public /* synthetic */ q26(LaunchActivity launchActivity, int i, dk3 dk3Var, boolean z, ArrayList arrayList, Uri uri, bf bfVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = dk3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = bfVar;
    }

    @Override // bg7
    public final void run(long j) {
        bf bfVar = this.h;
        String str = LaunchActivity.I1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = sr2.m("scrollToTopOnResume", true);
            if (!pm.S1()) {
                jq7.f(this.b).k(jq7.s, new Object[0]);
            }
            if (pth.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            ku1 ku1Var = new ku1(m);
            ku1Var.X9 = true;
            hm5 O = launchActivity.O();
            dk3 dk3Var = this.c;
            ((ActionBarLayout) O).U(ku1Var, dk3Var != null || this.d, dk3Var == null);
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
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
