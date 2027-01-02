// default package

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mr0 extends ih0 {
    public static volatile mr0[] b = new mr0[4];
    public final LongSparseLongArray a;

    public mr0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static mr0 b(int i) {
        mr0 mr0Var;
        mr0 mr0Var2 = b[i];
        if (mr0Var2 != null) {
            return mr0Var2;
        }
        synchronized (hr0.class) {
            mr0Var = b[i];
            if (mr0Var == null) {
                mr0[] mr0VarArr = b;
                mr0 mr0Var3 = new mr0(i);
                mr0VarArr[i] = mr0Var3;
                mr0Var = mr0Var3;
            }
        }
        return mr0Var;
    }

    public final void a(long j, long j2, l7c l7cVar) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(jq7.Z5, new lr0(j, l7cVar));
        HashSet hashSet = xx0.e1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                xx0 xx0Var = (xx0) it.next();
                g8g g8gVar = xx0Var.A0;
                if (g8gVar != null && g8gVar.g == 5) {
                    long j3 = g8gVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = g8gVar.q;
                        if ((tLObject instanceof rdd) && ((rdd) tLObject).query_id == j2) {
                            xx0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e R;
        if (LaunchActivity.N1 == null || (R = LaunchActivity.R()) == null) {
            return;
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(j2));
        if (!z) {
            if (xai.b(this.currentAccount, j2) || getMessagesController().Y3.contains(Long.valueOf(j2))) {
                c(j, j2, j3, true);
                return;
            } else {
                sk.m(R, b2, new kr0(this, j, j2, j3), new ud((byte) 10));
                return;
            }
        }
        this.a.put(j3, j2);
        e R2 = LaunchActivity.R();
        g8g b3 = g8g.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b3.d = j3;
        xx0 xx0Var = new xx0(LaunchActivity.N1, null);
        xx0Var.B(false);
        xx0Var.F0 = true;
        xx0Var.p0 = LaunchActivity.N1;
        xx0Var.x(R2, b3);
        xx0Var.show();
    }
}
