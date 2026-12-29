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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class lt4 {
    public static final /* synthetic */ int a = 0;

    public static void a(yv1 yv1Var, bn7 bn7Var) {
        TLRPC.TL_forumTopic g;
        if (bn7Var.b == 0 || (g = yv1Var.getMessagesController().m4.g(-bn7Var.a, bn7Var.b)) == null) {
            return;
        }
        if (bn7Var.a > 0) {
            if (faf.w(yv1Var.getMessagesController().b2(Long.valueOf(bn7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new dc7(yv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                yv1Var.cc(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                yv1Var.getMessagesController().c5(-bn7Var.a, bn7Var.b);
                return;
            }
            return;
        }
        bxb O0 = yv1Var.getMessagesController().O0(Long.valueOf(-bn7Var.a));
        if (O0 == null) {
            return;
        }
        if (!qe2.p0(O0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new dc7(yv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
            yv1Var.cc(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
        } else if (qe2.A(t9f.w0, O0, 24)) {
            int i = g.read_inbox_max_id;
            int i2 = g.read_outbox_max_id;
            yv1Var.E4 = i;
            yv1Var.F4 = i2;
            yv1Var.G4 = Math.max(1, i);
            yv1Var.w4 = gj3.n(g.from_id);
            yv1Var.Cd();
            yv1Var.Ud(false);
            yv1Var.hd(false);
        }
        yv1Var.getMessagesController().c5(-bn7Var.a, bn7Var.b);
    }

    public static void b(dc7 dc7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = dc7Var.k;
        int i = dc7Var.K1;
        if (dc7.E0(message) > 0 || (g = mk7.w1(i).m4.g(-dc7.E0(dc7Var.k), dc7.j2(i, dc7Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = dc7Var.j2[0];
        if (drawable instanceof it4) {
            ((it4) drawable).b(g.icon_color);
        }
    }

    public static kt4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        kt4 kt4Var = new kt4();
        kt4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        kt4Var.b = f;
        kt4Var.a(i);
        return kt4Var;
    }

    public static wo2 d(int i, String str) {
        it4 it4Var = new it4(i);
        r96 r96Var = new r96(1, null);
        String trim = str.trim();
        r96Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        wo2 wo2Var = new wo2(it4Var, r96Var, 0, 0);
        wo2Var.x = true;
        return wo2Var;
    }

    public static wo2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != dc7.j2(((dc7) arrayList.get(i)).K1, ((dc7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static yv1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic g;
        if (eVar == null || tL_forumTopic == null) {
            return null;
        }
        bxb O0 = eVar.getMessagesController().O0(Long.valueOf(j));
        bundle.putLong("chat_id", j);
        if (i != 0) {
            bundle.putInt("message_id", i);
        } else if (tL_forumTopic.read_inbox_max_id == 0) {
            bundle.putInt("message_id", tL_forumTopic.id);
        }
        bundle.putInt("unread_count", tL_forumTopic.unread_count);
        bundle.putBoolean("historyPreloaded", false);
        yv1 yv1Var = new yv1(bundle);
        TLRPC.Message message = tL_forumTopic.topicStartMessage;
        if (message != null || (g = eVar.getMessagesController().m4.g(j, tL_forumTopic.id)) == null) {
            tL_forumTopic2 = tL_forumTopic;
        } else {
            message = g.topicStartMessage;
            tL_forumTopic2 = g;
        }
        if (message == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dc7(eVar.getCurrentAccount(), message, false, false));
        yv1Var.cc(arrayList, O0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            yv1Var.k8 = i;
        }
        return yv1Var;
    }

    public static String h(int i, long j) {
        return i(i, mk7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, bxb bxbVar, boolean z) {
        if (qe2.p0(bxbVar)) {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(bxbVar.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                return z ? str : fj6.a0(null, null, 2131747947, str);
            }
        } else if (bxbVar != null && bxbVar.linked_monoforum_id != 0) {
            String str2 = bxbVar.title;
            return z ? str2 : fj6.a0(null, null, 2131747947, str2);
        }
        if (bxbVar != null) {
            return bxbVar.title;
        }
        return null;
    }

    public static CharSequence j(TLRPC.ForumTopic forumTopic, TextPaint textPaint, Drawable[] drawableArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!(forumTopic instanceof TLRPC.TL_forumTopic)) {
            return "DELETED";
        }
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) forumTopic;
        if (tL_forumTopic.id == 1) {
            try {
                kt4 c = c(a.b, 1.0f, textPaint == null ? yle.v0(null, yle.ld, false) : textPaint.getColor(), false);
                c.setBounds(0, 0, textPaint == null ? nm.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? nm.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = c;
                }
                spannableStringBuilder.setSpan(new ImageSpan(c, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            nn nnVar = new nn(tL_forumTopic.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(nnVar, 0, 1, 33);
            nnVar.top = true;
            nnVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            wo2 e = e(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof r96) {
                ((r96) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                to2 to2Var = new to2(0, e);
                to2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
            } else {
                spannableStringBuilder.setSpan(new ImageSpan(e), 0, 1, 33);
            }
        }
        if (!TextUtils.isEmpty(tL_forumTopic.title)) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        return spannableStringBuilder;
    }

    public static boolean k(dc7 dc7Var) {
        return dc7Var != null && (dc7Var.k.action instanceof qhc);
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            roc rocVar = (roc) obj;
            if (rocVar instanceof soc) {
                soc socVar = (soc) rocVar;
                long n = gj3.n(socVar.peer);
                TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                tL_forumTopic.id = (int) ((n >>> 32) ^ n);
                tL_forumTopic.title = Long.toString(n);
                tL_forumTopic.top_message = socVar.top_message;
                tL_forumTopic.read_inbox_max_id = socVar.read_inbox_max_id;
                tL_forumTopic.read_outbox_max_id = socVar.read_outbox_max_id;
                tL_forumTopic.unread_reactions_count = socVar.unread_reactions_count;
                tL_forumTopic.unread_count = socVar.unread_count;
                tL_forumTopic.draft = socVar.draft;
                tL_forumTopic.notify_settings = new alc();
                tL_forumTopic.from_id = socVar.peer;
                tL_forumTopic.nopaid_messages_exception = socVar.nopaid_messages_exception;
                arrayList2.add(tL_forumTopic);
            }
        }
        return arrayList2;
    }

    public static void m(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        yv1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, bxb bxbVar, sd0 sd0Var, cg0 cg0Var) {
        bxb O0 = qe2.p0(bxbVar) ? mk7.w1(i).O0(Long.valueOf(bxbVar.linked_monoforum_id)) : null;
        if (O0 != null) {
            bxbVar = O0;
        }
        sd0Var.o(bxbVar);
        cg0Var.g(O0, sd0Var);
    }

    public static void o(int i, bxb bxbVar, sd0 sd0Var, ImageReceiver imageReceiver) {
        bxb O0 = qe2.p0(bxbVar) ? mk7.w1(i).O0(Long.valueOf(bxbVar.linked_monoforum_id)) : null;
        if (O0 != null) {
            bxbVar = O0;
        }
        sd0Var.o(bxbVar);
        imageReceiver.S(O0, sd0Var, null);
    }

    public static void p(cg0 cg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, ule uleVar) {
        if (tL_forumTopic == null || cg0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            cg0Var.setAnimatedEmojiDrawable(null);
            Context context = cg0Var.getContext();
            int i = yle.p8;
            kt4 c = c(context, 0.75f, yle.u0(i, uleVar), z2);
            cg0Var.setImageDrawable(c);
            if (c != null) {
                ane.x(cg0Var, c, i, uleVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (tL_forumTopic.icon_emoji_id == 0) {
            cg0Var.setAnimatedEmojiDrawable(null);
            cg0Var.setImageDrawable(e(tL_forumTopic));
            return;
        }
        cg0Var.setImageDrawable(null);
        cn cnVar = cg0Var.e;
        if (cnVar == null || tL_forumTopic.icon_emoji_id != cnVar.h()) {
            cn cnVar2 = new cn(z2 ? 11 : 10, t9f.w0, tL_forumTopic.icon_emoji_id);
            cnVar2.setColorFilter(z ? new PorterDuffColorFilter(yle.v0(null, yle.u8, false), PorterDuff.Mode.SRC_IN) : yle.m0(uleVar));
            cg0Var.setAnimatedEmojiDrawable(cnVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof yv1) {
            yv1 yv1Var = (yv1) lastFragment;
            if ((-yv1Var.a()) == j && yv1Var.getMessagesController().O0(Long.valueOf(j)).forum && yv1Var.getParentLayout() != null) {
                if (((ActionBarLayout) yv1Var.getParentLayout()).i()) {
                    nm.i3(new mq1(yv1Var, (byte) 10), 500L);
                } else {
                    xxe.U0(yv1Var);
                }
            }
        }
        if (lastFragment instanceof xxe) {
            xxe xxeVar = (xxe) lastFragment;
            long j2 = xxeVar.a;
            if ((-(-j2)) != j || xxeVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                return;
            }
            if (xxeVar.getParentLayout() != null && ((ActionBarLayout) xxeVar.getParentLayout()).i()) {
                nm.i3(new jt4(xxeVar, (byte) 0), 500L);
                return;
            }
            xxeVar.L = true;
            yv1 yv1Var2 = new yv1(zt6.k(j2, "chat_id"));
            yv1Var2.Sa = true;
            xxeVar.presentFragment(yv1Var2);
        }
    }
}
