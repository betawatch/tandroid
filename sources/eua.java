// default package

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class eua {
    public static void a(int i, long j, pw0 pw0Var) {
        TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
        TLRPC.UserFull c2 = wp7.w1(i).c2(j);
        if (c2 == null) {
            wp7.w1(i).k3(b2, 0, true, new e91((Object) pw0Var, i, (Object) b2, (byte) 5));
        } else {
            b(i, b2, c2, pw0Var);
        }
    }

    public static void b(final int i, final TLRPC.User user, final TLRPC.UserFull userFull, final pw0 pw0Var) {
        if (userFull.bot_can_manage_emoji_status) {
            pw0Var.a(Boolean.FALSE, "allowed");
            return;
        }
        Context X = an.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        final Context context = X;
        TLRPC.User f = aee.h(i).f();
        final boolean[] zArr = new boolean[1];
        final boolean[] zArr2 = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, context);
        dua duaVar = new dua(f);
        int i2 = fqd.F5;
        int v0 = fqd.v0(null, i2, false);
        df dfVar = alertDialog$Builder.a;
        dfVar.f0 = duaVar;
        dfVar.g0 = v0;
        dfVar.h0 = -1;
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.a.X = an.X2(oo6.a0(null, null, 2131753043, nee.r(user), nee.r(user)));
        alertDialog$Builder.j(oo6.M0(2131753045, null), new ve() { // from class: zta
            @Override // ve
            public final void o(df dfVar2, int i3) {
                int i4 = i;
                boolean p = aee.h(i4).p();
                boolean[] zArr3 = zArr2;
                boolean[] zArr4 = zArr;
                pw0 pw0Var2 = pw0Var;
                if (!p) {
                    new w09((e) new bua(null), 12, false).show();
                    if (zArr3[0] || zArr4[0]) {
                        return;
                    }
                    zArr4[0] = true;
                    pw0Var2.a(Boolean.TRUE, "cancelled");
                    return;
                }
                zArr3[0] = true;
                TLRPC.User user2 = user;
                eua.e(context, i4, user2.id);
                mwc mwcVar = new mwc();
                mwcVar.bot = wp7.w1(i4).u1(user2);
                mwcVar.enabled = true;
                ConnectionsManager.getInstance(i4).sendRequest(mwcVar, new l39(zArr4, pw0Var2, userFull));
            }
        });
        alertDialog$Builder.g(oo6.M0(2131753044, null), null);
        df dfVar2 = alertDialog$Builder.a;
        dfVar2.show();
        dfVar2.setOnDismissListener(new d53(zArr2, zArr, context, i, user, pw0Var));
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
        return cz6.x("requested_", j, activity.getSharedPreferences("botemojistatus_" + i, 0), false);
    }

    public static void e(Context context, int i, long j) {
        if (context == null) {
            return;
        }
        context.getSharedPreferences("botemojistatus_" + i, 0).edit().putBoolean("requested_" + j, true).apply();
    }

    public static void f(final int i, final TLRPC.User user, long j, final int i2, final pw0 pw0Var) {
        TLRPC.Document e = pn.e(i, j);
        if (e != null) {
            g(i, user, e, i2, new xta(pw0Var, e, (byte) 1));
        } else {
            pn.g(i).b(j, new mn() { // from class: yta
                @Override // mn
                public final void a(TLRPC.Document document) {
                    an.h3(new z11(i, user, document, i2, pw0Var));
                }
            });
        }
    }

    public static void g(int i, TLRPC.User user, TLRPC.Document document, int i2, ege egeVar) {
        SpannableStringBuilder X2;
        if (document instanceof TLRPC.TL_documentEmpty) {
            egeVar.a("SUGGESTED_EMOJI_INVALID");
            return;
        }
        Context X = an.X(LaunchActivity.N1);
        if (X == null) {
            X = a.b;
        }
        ConnectionsManager.getInstance(i).getCurrentTime();
        TLRPC.User f = aee.h(i).f();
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
                sb.append(oo6.G(i3, "BotEmojiStatusSetRequestForDay", new Object[0]));
            }
            if (i4 > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(oo6.G(i4, "BotEmojiStatusSetRequestForHour", new Object[0]));
            }
            if (round > 0) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(oo6.G(round, "BotEmojiStatusSetRequestForMinute", new Object[0]));
            }
            X2 = an.X2(oo6.a0(null, null, 2131753040, nee.r(user), sb));
        } else {
            X2 = an.X2(oo6.a0(null, null, 2131753041, nee.r(user)));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, X);
        dua duaVar = new dua(f, document);
        int i5 = fqd.F5;
        int v0 = fqd.v0(null, i5, false);
        df dfVar = alertDialog$Builder.a;
        dfVar.f0 = duaVar;
        dfVar.g0 = v0;
        dfVar.h0 = -1;
        alertDialog$Builder.m(i5, null);
        alertDialog$Builder.a.X = X2;
        alertDialog$Builder.j(oo6.M0(2131753046, null), new mp0(i, zArr2, document, i2, zArr, egeVar));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        df dfVar2 = alertDialog$Builder.a;
        dfVar2.show();
        dfVar2.setOnDismissListener(new xg(zArr2, zArr, egeVar, (byte) 7));
    }
}
