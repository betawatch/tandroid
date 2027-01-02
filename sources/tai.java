// default package

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class tai {
    public static void a(int i, long j, av0 av0Var) {
        w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
        x8d c2 = rd7.w1(i).c2(j);
        if (c2 == null) {
            rd7.w1(i).i3(b2, 0, true, new j71(av0Var, i, b2, (byte) 5));
        } else {
            b(i, b2, c2, av0Var);
        }
    }

    public static void b(final int i, final w8d w8dVar, final x8d x8dVar, final av0 av0Var) {
        if (x8dVar.bot_can_manage_emoji_status) {
            av0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = pm.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        w8d f = yhf.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        qba qbaVar = new qba(f);
        int i2 = eve.F5;
        int v0 = eve.v0(null, i2, false);
        bf bfVar = alertDialog$Builder.a;
        bfVar.f0 = qbaVar;
        bfVar.g0 = v0;
        bfVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.X = pm.X2(md6.a0(null, null, 2131753043, hif.r(w8dVar), hif.r(w8dVar)));
        alertDialog$Builder.j(md6.M0(2131753045, null), new te() { // from class: nba
            @Override // te
            public final void r(bf bfVar2, int i3) {
                int i4 = i;
                boolean p = yhf.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                av0 av0Var2 = av0Var;
                if (!p) {
                    new gn8((e) new oba(null, (byte) 1), 12, false).show();
                    if (zArr3[0] || zArr4[0]) {
                        return;
                    }
                    zArr4[0] = true;
                    av0Var2.a(Boolean.TRUE, "cancelled");
                    return;
                }
                zArr3[0] = true;
                w8d w8dVar2 = w8dVar;
                tai.e(context, i4, w8dVar2.id);
                z1e z1eVar = new z1e();
                z1eVar.bot = rd7.w1(i4).u1(w8dVar2);
                z1eVar.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(z1eVar, new k58(zArr4, av0Var2, x8dVar, (byte) 17));
            }
        });
        alertDialog$Builder.g(md6.M0(2131753044, null), null);
        bf bfVar2 = alertDialog$Builder.a;
        bfVar2.show();
        bfVar2.setOnDismissListener(new vz2(zArr2, zArr, context, i, w8dVar, av0Var));
    }

    public static void c() {
        Context context = a.b;
        if (context != null) {
            for (int i = 0; i < 4; i++) {
                context.getSharedPreferences("botemojistatus_" + i, 0).edit().clear().apply();
            }
        }
    }

    public static boolean d(Activity activity, int i, long j) {
        if (activity == null) {
            return false;
        }
        return tm6.z("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        context.getSharedPreferences("botemojistatus_" + i, 0).edit().putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final w8d w8dVar, long j, final int i2, final av0 av0Var) {
        dsb e = en.e(i, j);
        if (e != null) {
            g(i, w8dVar, e, i2, new lba(av0Var, e, (byte) 1));
        } else {
            en.g(i).b(j, new bn() { // from class: mba
                @Override // bn
                public final void a(dsb dsbVar) {
                    pm.h3(new j01(i, w8dVar, dsbVar, i2, av0Var));
                }
            });
        }
    }

    public static void g(int i, w8d w8dVar, dsb dsbVar, int i2, xjf xjfVar) {
        SpannableStringBuilder X2;
        if (dsbVar instanceof ssb) {
            xjfVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = pm.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        w8d f = yhf.h(i).f();
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        if (i2 > 0) {
            int i3 = i2 / 86400;
            int i4 = (i2 - (86400 * i3)) / 3600;
            int round = Math.round((r9 - (i4 * 3600)) / 60.0f);
            StringBuilder sb = new StringBuilder();
            if (i3 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(md6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i4 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(md6.G(i4, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(md6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            X2 = pm.X2(md6.a0(null, null, 2131753040, hif.r(w8dVar), sb));
        } else {
            X2 = pm.X2(md6.a0(null, null, 2131753041, hif.r(w8dVar)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        qba qbaVar = new qba(f, dsbVar);
        int i5 = eve.F5;
        int v0 = eve.v0(null, i5, false);
        bf bfVar = alertDialog$Builder.a;
        bfVar.f0 = qbaVar;
        bfVar.g0 = v0;
        bfVar.h0 = -1;
        alertDialog$Builder.m(i5, null);
        alertDialog$Builder.a.X = X2;
        alertDialog$Builder.j(md6.M0(2131753046, null), new ho0(i, zArr2, dsbVar, i2, zArr, xjfVar));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        bf bfVar2 = alertDialog$Builder.a;
        bfVar2.show();
        bfVar2.setOnDismissListener(new yg(zArr2, zArr, xjfVar, (byte) 7));
    }
}
