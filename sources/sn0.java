// default package

import android.os.Bundle;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;

    public /* synthetic */ sn0(int i, long j, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        int i = this.b;
        switch (b) {
            case 0:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ku1.qa(i, j));
                    break;
                }
                break;
            case 1:
                u6a.B(i).q0(s6a.f("/privacy", this.c, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
            case 2:
                try {
                    SQLitePreparedStatement executeFast = hg7.c0(i).b.executeFast("REPLACE INTO search_recent VALUES(?, ?)");
                    executeFast.requery();
                    executeFast.bindLong(1, j);
                    executeFast.bindInteger(2, (int) (System.currentTimeMillis() / 1000));
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    if (j < 0) {
                        long j2 = -j;
                        if (!lc2.V(rd7.w1(i).O0(Long.valueOf(j2)))) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", j2);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
                            nf2 nf2Var = new nf2(bundle);
                            nf2Var.J0(rd7.w1(i).P0(j2));
                            T2.presentFragment(nf2Var);
                            break;
                        } else {
                            T2.presentFragment(new ql8(j2));
                            break;
                        }
                    } else {
                        T2.presentFragment(new PrivacyControlActivity(10, false));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sn0(long j, int i, byte b) {
        this.a = b;
        this.c = j;
        this.b = i;
    }
}
