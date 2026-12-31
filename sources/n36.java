// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n36 implements dl3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ s8d c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;

    public /* synthetic */ n36(LaunchActivity launchActivity, s8d s8dVar, String str, int i) {
        this.b = launchActivity;
        this.c = s8dVar;
        this.d = str;
        this.e = i;
    }

    @Override // dl3
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        s8d s8dVar = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                long j = ((vi7) arrayList.get(0)).a;
                b3c b3cVar = new b3c();
                z1c z1cVar = new z1c();
                b3cVar.id = z1cVar;
                z1cVar.short_name = str;
                z1cVar.bot_id = gg7.w1(i3).u1(s8dVar);
                hba.B(i3).o0(gg7.w1(i3).n1(j), b3cVar, 0L, 0L);
                Bundle m = os2.m("scrollToTopOnResume", true);
                if (nth.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (nth.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (gg7.w1(i3).C(m, jl3Var, null, null)) {
                    ws7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new wu1(m), true, false);
                    break;
                }
                break;
            default:
                String str3 = LaunchActivity.I1;
                long j2 = ((vi7) arrayList.get(0)).a;
                Bundle m2 = os2.m("scrollToTopOnResume", true);
                if (nth.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (nth.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                m2.putString("attach_bot", iif.p(s8dVar));
                if (str != null) {
                    m2.putString("attach_bot_start_command", str);
                }
                if (gg7.w1(i3).C(m2, jl3Var, null, null)) {
                    ws7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new wu1(m2), true, false);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ n36(LaunchActivity launchActivity, String str, int i, s8d s8dVar) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = s8dVar;
    }
}
