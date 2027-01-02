// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ur6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ur6(ut6 ut6Var, long j, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ut6 ut6Var = this.b;
        long j = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                xj6 xj6Var = ut6Var.C1;
                ArrayList arrayList = (ArrayList) xj6Var.f(j);
                if (arrayList != null) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        a9c a9cVar = (a9c) arrayList.get(i3);
                        int i4 = ut6Var.currentAccount;
                        gg7 a = gg7.a(j, n57.j2(i4, a9cVar, lc2.b0(i4, j), false));
                        ut6Var.D1.remove(a);
                        ut6Var.getNotificationCenter().k(72, null, a);
                    }
                }
                xj6Var.l(j);
                break;
            case 1:
                ut6Var.t1.l(j);
                break;
            case 2:
                ut6 ut6Var2 = this.b;
                ArrayList[] arrayListArr = ut6Var2.y0;
                arrayListArr[0].remove(Long.valueOf(j));
                ut6Var2.z0[0].remove(Long.valueOf(j));
                long[] jArr = ut6Var2.t0;
                ArrayList[] arrayListArr2 = ut6Var2.w0;
                jArr[0] = ut6Var2.r(arrayListArr2[0], false);
                ut6Var2.getNotificationCenter().k(65, new Object[0]);
                ut6Var2.L1(false, arrayListArr2[0], arrayListArr[0], ut6Var2.u0[0], jArr[0], ut6Var2.v0);
                break;
            default:
                final long j2 = this.c;
                final ut6 ut6Var3 = this.b;
                ut6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = ut6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i2 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i2 > 0 && ut6Var3.getUserConfig().H != 0) {
                        d = i - ut6Var3.getUserConfig().H;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                final double d2 = d;
                pm.h3(new Runnable() { // from class: sr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ut6 ut6Var4;
                        long j3;
                        z1d z1dVar;
                        int i5 = 0;
                        while (true) {
                            ut6Var4 = ut6.this;
                            int size = ut6Var4.m1.size();
                            j3 = j2;
                            if (i5 >= size) {
                                z1dVar = null;
                                break;
                            }
                            z1dVar = (z1d) ut6Var4.m1.get(i5);
                            if (z1dVar.peer.user_id == j3) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        if (z1dVar == null) {
                            z1dVar = new z1d();
                            umc umcVar = new umc();
                            z1dVar.peer = umcVar;
                            umcVar.user_id = j3;
                            ut6Var4.m1.add(z1dVar);
                        }
                        z1dVar.rating = Math.exp(d2 / ut6Var4.getMessagesController().X2) + z1dVar.rating;
                        Collections.sort(ut6Var4.m1, new ia6((byte) 12));
                        ut6Var4.getMessagesStorage().a.b(new ms6(ut6Var4, j3, 0, z1dVar.rating));
                        ut6Var4.getNotificationCenter().k(jq7.U0, new Object[0]);
                    }
                });
                break;
        }
    }
}
