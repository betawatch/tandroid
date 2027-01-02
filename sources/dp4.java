// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class dp4 {
    public static final /* synthetic */ int a = 0;

    public static void a(ku1 ku1Var, gg7 gg7Var) {
        xvb g;
        if (gg7Var.b == 0 || (g = ku1Var.getMessagesController().m4.g(-gg7Var.a, gg7Var.b)) == null) {
            return;
        }
        if (gg7Var.a > 0) {
            if (hif.w(ku1Var.getMessagesController().b2(Long.valueOf(gg7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new n57(ku1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                ku1Var.cc(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                ku1Var.getMessagesController().c5(-gg7Var.a, gg7Var.b);
                return;
            }
            return;
        }
        jlb O0 = ku1Var.getMessagesController().O0(Long.valueOf(-gg7Var.a));
        if (O0 == null) {
            return;
        }
        if (!lc2.p0(O0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new n57(ku1Var.getCurrentAccount(), g.topicStartMessage, false, false));
            ku1Var.cc(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
        } else if (lc2.A(yhf.w0, O0, 24)) {
            int i = g.read_inbox_max_id;
            int i2 = g.read_outbox_max_id;
            ku1Var.E4 = i;
            ku1Var.F4 = i2;
            ku1Var.G4 = Math.max(1, i);
            ku1Var.w4 = pth.n(g.from_id);
            ku1Var.Cd();
            ku1Var.Ud(false);
            ku1Var.hd(false);
        }
        ku1Var.getMessagesController().c5(-gg7Var.a, gg7Var.b);
    }

    public static void b(n57 n57Var) {
        xvb g;
        a9c a9cVar = n57Var.k;
        int i = n57Var.K1;
        if (n57.E0(a9cVar) > 0 || (g = rd7.w1(i).m4.g(-n57.E0(n57Var.k), n57.j2(i, n57Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = n57Var.j2[0];
        if (drawable instanceof ap4) {
            ((ap4) drawable).b(g.icon_color);
        }
    }

    public static cp4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        cp4 cp4Var = new cp4();
        cp4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        cp4Var.b = f;
        cp4Var.a(i);
        return cp4Var;
    }

    public static mm2 d(int i, String str) {
        ap4 ap4Var = new ap4(i);
        b46 b46Var = new b46(1, null);
        String trim = str.trim();
        b46Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        mm2 mm2Var = new mm2(ap4Var, b46Var, 0, 0);
        mm2Var.x = true;
        return mm2Var;
    }

    public static mm2 e(xvb xvbVar) {
        if (xvbVar == null) {
            return null;
        }
        return d(xvbVar.icon_color, xvbVar.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != n57.j2(((n57) arrayList.get(i)).K1, ((n57) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static ku1 g(e eVar, long j, xvb xvbVar, int i, Bundle bundle) {
        xvb xvbVar2;
        xvb g;
        if (eVar == null || xvbVar == null) {
            return null;
        }
        jlb O0 = eVar.getMessagesController().O0(Long.valueOf(j));
        bundle.putLong("chat_id", j);
        if (i != 0) {
            bundle.putInt("message_id", i);
        } else if (xvbVar.read_inbox_max_id == 0) {
            bundle.putInt("message_id", xvbVar.id);
        }
        bundle.putInt("unread_count", xvbVar.unread_count);
        bundle.putBoolean("historyPreloaded", false);
        ku1 ku1Var = new ku1(bundle);
        a9c a9cVar = xvbVar.topicStartMessage;
        if (a9cVar != null || (g = eVar.getMessagesController().m4.g(j, xvbVar.id)) == null) {
            xvbVar2 = xvbVar;
        } else {
            a9cVar = g.topicStartMessage;
            xvbVar2 = g;
        }
        if (a9cVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new n57(eVar.getCurrentAccount(), a9cVar, false, false));
        ku1Var.cc(arrayList, O0, xvbVar2.id, xvbVar2.read_inbox_max_id, xvbVar2.read_outbox_max_id, xvbVar2);
        if (i != 0) {
            ku1Var.k8 = i;
        }
        return ku1Var;
    }

    public static String h(int i, long j) {
        return i(i, rd7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, jlb jlbVar, boolean z) {
        if (lc2.p0(jlbVar)) {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(jlbVar.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                return z ? str : md6.a0(null, null, 2131747947, str);
            }
        } else if (jlbVar != null && jlbVar.linked_monoforum_id != 0) {
            String str2 = jlbVar.title;
            return z ? str2 : md6.a0(null, null, 2131747947, str2);
        }
        if (jlbVar != null) {
            return jlbVar.title;
        }
        return null;
    }

    public static CharSequence j(xvb xvbVar, TextPaint textPaint, Drawable[] drawableArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (xvbVar == null) {
            return "DELETED";
        }
        if (xvbVar.id == 1) {
            try {
                cp4 c = c(a.b, 1.0f, textPaint == null ? eve.v0(null, eve.ld, false) : textPaint.getColor(), false);
                c.setBounds(0, 0, textPaint == null ? pm.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? pm.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = c;
                }
                spannableStringBuilder.setSpan(new ImageSpan(c, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (xvbVar.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            pn pnVar = new pn(xvbVar.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(pnVar, 0, 1, 33);
            pnVar.top = true;
            pnVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            mm2 e = e(xvbVar);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof b46) {
                ((b46) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                jm2 jm2Var = new jm2(0, e);
                jm2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
            } else {
                spannableStringBuilder.setSpan(new ImageSpan(e), 0, 1, 33);
            }
        }
        if (!TextUtils.isEmpty(xvbVar.title)) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) xvbVar.title);
        }
        return spannableStringBuilder;
    }

    public static boolean k(n57 n57Var) {
        return n57Var != null && (n57Var.k.action instanceof qcc);
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xsc xscVar = (xsc) obj;
            if (xscVar instanceof ysc) {
                ysc yscVar = (ysc) xscVar;
                long n = pth.n(yscVar.peer);
                yvb yvbVar = new yvb();
                yvbVar.id = (int) ((n >>> 32) ^ n);
                yvbVar.title = Long.toString(n);
                yvbVar.top_message = yscVar.top_message;
                yvbVar.read_inbox_max_id = yscVar.read_inbox_max_id;
                yvbVar.read_outbox_max_id = yscVar.read_outbox_max_id;
                yvbVar.unread_reactions_count = yscVar.unread_reactions_count;
                yvbVar.unread_count = yscVar.unread_count;
                yvbVar.draft = yscVar.draft;
                yvbVar.notify_settings = new imc();
                yvbVar.from_id = yscVar.peer;
                yvbVar.nopaid_messages_exception = yscVar.nopaid_messages_exception;
                arrayList2.add(yvbVar);
            }
        }
        return arrayList2;
    }

    public static void m(e eVar, long j, xvb xvbVar, int i) {
        ku1 g = g(eVar, j, xvbVar, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, jlb jlbVar, md0 md0Var, vf0 vf0Var) {
        jlb O0 = lc2.p0(jlbVar) ? rd7.w1(i).O0(Long.valueOf(jlbVar.linked_monoforum_id)) : null;
        if (O0 != null) {
            jlbVar = O0;
        }
        md0Var.o(jlbVar);
        vf0Var.h(O0, md0Var);
    }

    public static void o(int i, jlb jlbVar, md0 md0Var, ImageReceiver imageReceiver) {
        jlb O0 = lc2.p0(jlbVar) ? rd7.w1(i).O0(Long.valueOf(jlbVar.linked_monoforum_id)) : null;
        if (O0 != null) {
            jlbVar = O0;
        }
        md0Var.o(jlbVar);
        imageReceiver.S(O0, md0Var, null);
    }

    public static void p(vf0 vf0Var, xvb xvbVar, boolean z, boolean z2, ave aveVar) {
        if (xvbVar == null || vf0Var == null) {
            return;
        }
        if (xvbVar.id == 1) {
            vf0Var.setAnimatedEmojiDrawable(null);
            Context context = vf0Var.getContext();
            int i = eve.p8;
            cp4 c = c(context, 0.75f, eve.u0(i, aveVar), z2);
            vf0Var.setImageDrawable(c);
            if (c != null) {
                fwe.x(vf0Var, c, i, aveVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (xvbVar.icon_emoji_id == 0) {
            vf0Var.setAnimatedEmojiDrawable(null);
            vf0Var.setImageDrawable(e(xvbVar));
            return;
        }
        vf0Var.setImageDrawable(null);
        en enVar = vf0Var.e;
        if (enVar == null || xvbVar.icon_emoji_id != enVar.h()) {
            en enVar2 = new en(z2 ? 11 : 10, yhf.w0, xvbVar.icon_emoji_id);
            enVar2.setColorFilter(z ? new PorterDuffColorFilter(eve.v0(null, eve.u8, false), PorterDuff.Mode.SRC_IN) : eve.m0(aveVar));
            vf0Var.setAnimatedEmojiDrawable(enVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof ku1) {
            ku1 ku1Var = (ku1) lastFragment;
            if ((-ku1Var.a()) == j && ku1Var.getMessagesController().O0(Long.valueOf(j)).forum && ku1Var.getParentLayout() != null) {
                if (((ActionBarLayout) ku1Var.getParentLayout()).i()) {
                    pm.i3(new mp1(ku1Var, (byte) 10), 500L);
                } else {
                    n6f.U0(ku1Var);
                }
            }
        }
        if (lastFragment instanceof n6f) {
            n6f n6fVar = (n6f) lastFragment;
            long j2 = n6fVar.a;
            if ((-(-j2)) != j || n6fVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                return;
            }
            if (n6fVar.getParentLayout() != null && ((ActionBarLayout) n6fVar.getParentLayout()).i()) {
                pm.i3(new bp4(n6fVar, (byte) 0), 500L);
                return;
            }
            n6fVar.L = true;
            ku1 ku1Var2 = new ku1(s98.i(j2, "chat_id"));
            ku1Var2.Sa = true;
            n6fVar.presentFragment(ku1Var2);
        }
    }
}
