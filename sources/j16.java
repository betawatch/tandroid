// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j16 implements xj3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ w8d c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;

    public /* synthetic */ j16(LaunchActivity launchActivity, w8d w8dVar, String str, int i) {
        this.b = launchActivity;
        this.c = w8dVar;
        this.d = str;
        this.e = i;
    }

    @Override // xj3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        w8d w8dVar = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                long j = ((gg7) arrayList.get(0)).a;
                i1c i1cVar = new i1c();
                f0c f0cVar = new f0c();
                f0cVar.short_name = str;
                f0cVar.bot_id = rd7.w1(i3).u1(w8dVar);
                i1cVar.id = f0cVar;
                u6a.B(i3).o0(rd7.w1(i3).n1(j), i1cVar, 0L, 0L);
                Bundle m = sr2.m("scrollToTopOnResume", true);
                if (pth.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (pth.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (rd7.w1(i3).C(m, dk3Var, null, null)) {
                    jq7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new ku1(m), true, false);
                    break;
                }
                break;
            default:
                String str3 = LaunchActivity.I1;
                long j2 = ((gg7) arrayList.get(0)).a;
                Bundle m2 = sr2.m("scrollToTopOnResume", true);
                if (pth.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (pth.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                m2.putString("attach_bot", hif.p(w8dVar));
                if (str != null) {
                    m2.putString("attach_bot_start_command", str);
                }
                if (rd7.w1(i3).C(m2, dk3Var, null, null)) {
                    jq7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new ku1(m2), true, false);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ j16(LaunchActivity launchActivity, String str, int i, w8d w8dVar) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = w8dVar;
    }
}
