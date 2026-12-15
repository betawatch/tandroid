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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class os4 {
    public static final /* synthetic */ int a = 0;

    public static void a(gw1 gw1Var, yl7 yl7Var) {
        TLRPC.TL_forumTopic f;
        if (yl7Var.b == 0 || (f = gw1Var.getMessagesController().j4.f(-yl7Var.a, yl7Var.b)) == null) {
            return;
        }
        if (yl7Var.a > 0) {
            if (rlc.w(gw1Var.getMessagesController().X1(Long.valueOf(yl7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ab7(gw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                gw1Var.Nb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                gw1Var.getMessagesController().Y4(-yl7Var.a, yl7Var.b);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-yl7Var.a));
        if (M0 == null) {
            return;
        }
        if (!bf2.p0(M0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new ab7(gw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
            gw1Var.Nb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
        } else if (bf2.A(dlc.t0, M0, 24)) {
            int i = f.read_inbox_max_id;
            int i2 = f.read_outbox_max_id;
            gw1Var.A4 = i;
            gw1Var.B4 = i2;
            gw1Var.C4 = Math.max(1, i);
            gw1Var.s4 = si3.n(f.from_id);
            gw1Var.id();
            gw1Var.Ad(false);
            gw1Var.Oc(false);
        }
        gw1Var.getMessagesController().Y4(-yl7Var.a, yl7Var.b);
    }

    public static void b(ab7 ab7Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = ab7Var.k;
        int i = ab7Var.K1;
        if (ab7.B0(message) > 0 || (f = lj7.s1(i).j4.f(-ab7.B0(ab7Var.k), ab7.c2(i, ab7Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = ab7Var.i2[0];
        if (drawable instanceof ls4) {
            ((ls4) drawable).b(f.icon_color);
        }
    }

    public static ns4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        ns4 ns4Var = new ns4();
        ns4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        ns4Var.b = f;
        ns4Var.a(i);
        return ns4Var;
    }

    public static lp2 d(int i, String str) {
        ls4 ls4Var = new ls4(i);
        h96 h96Var = new h96(1, null);
        String trim = str.trim();
        h96Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        lp2 lp2Var = new lp2(ls4Var, h96Var, 0, 0);
        lp2Var.x = true;
        return lp2Var;
    }

    public static lp2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != ab7.c2(((ab7) arrayList.get(i)).K1, ((ab7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static gw1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic f;
        if (eVar == null || tL_forumTopic == null) {
            return null;
        }
        TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(j));
        bundle.putLong("chat_id", j);
        if (i != 0) {
            bundle.putInt("message_id", i);
        } else if (tL_forumTopic.read_inbox_max_id == 0) {
            bundle.putInt("message_id", tL_forumTopic.id);
        }
        bundle.putInt("unread_count", tL_forumTopic.unread_count);
        bundle.putBoolean("historyPreloaded", false);
        gw1 gw1Var = new gw1(bundle);
        TLRPC.Message message = tL_forumTopic.topicStartMessage;
        if (message != null || (f = eVar.getMessagesController().j4.f(j, tL_forumTopic.id)) == null) {
            tL_forumTopic2 = tL_forumTopic;
        } else {
            message = f.topicStartMessage;
            tL_forumTopic2 = f;
        }
        if (message == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ab7(eVar.getCurrentAccount(), message, false, false));
        gw1Var.Nb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            gw1Var.e8 = i;
        }
        return gw1Var;
    }

    public static String h(int i, long j) {
        return i(i, lj7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (bf2.p0(chat)) {
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                return z ? str : hi6.a0(null, null, 2131748057, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            return z ? str2 : hi6.a0(null, null, 2131748057, str2);
        }
        if (chat != null) {
            return chat.title;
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
                ns4 c = c(a.b, 1.0f, textPaint == null ? cyb.v0(null, cyb.ld, false) : textPaint.getColor(), false);
                c.setBounds(0, 0, textPaint == null ? bm.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? bm.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = c;
                }
                spannableStringBuilder.setSpan(new ImageSpan(c, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            bn bnVar = new bn(tL_forumTopic.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(bnVar, 0, 1, 33);
            bnVar.top = true;
            bnVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            lp2 e = e(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof h96) {
                ((h96) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                ip2 ip2Var = new ip2(0, e);
                ip2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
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

    public static boolean k(ab7 ab7Var) {
        return ab7Var != null && (ab7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate);
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.savedDialog saveddialog = (TLRPC.savedDialog) obj;
            if (saveddialog instanceof TLRPC.TL_monoForumDialog) {
                TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) saveddialog;
                long n = si3.n(tL_monoForumDialog.peer);
                TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                tL_forumTopic.id = (int) ((n >>> 32) ^ n);
                tL_forumTopic.title = Long.toString(n);
                tL_forumTopic.top_message = tL_monoForumDialog.top_message;
                tL_forumTopic.read_inbox_max_id = tL_monoForumDialog.read_inbox_max_id;
                tL_forumTopic.read_outbox_max_id = tL_monoForumDialog.read_outbox_max_id;
                tL_forumTopic.unread_reactions_count = tL_monoForumDialog.unread_reactions_count;
                tL_forumTopic.unread_count = tL_monoForumDialog.unread_count;
                tL_forumTopic.draft = tL_monoForumDialog.draft;
                tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                tL_forumTopic.from_id = tL_monoForumDialog.peer;
                tL_forumTopic.nopaid_messages_exception = tL_monoForumDialog.nopaid_messages_exception;
                arrayList2.add(tL_forumTopic);
            }
        }
        return arrayList2;
    }

    public static void m(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        gw1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, ad0 ad0Var, mf0 mf0Var) {
        TLRPC.Chat M0 = bf2.p0(chat) ? lj7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (M0 != null) {
            chat = M0;
        }
        ad0Var.p(chat);
        mf0Var.g(M0, ad0Var);
    }

    public static void o(int i, TLRPC.Chat chat, ad0 ad0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat M0 = bf2.p0(chat) ? lj7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (M0 != null) {
            chat = M0;
        }
        ad0Var.p(chat);
        imageReceiver.U(M0, ad0Var, null);
    }

    public static void p(mf0 mf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, yxb yxbVar) {
        if (tL_forumTopic == null || mf0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            mf0Var.setAnimatedEmojiDrawable(null);
            Context context = mf0Var.getContext();
            int i = cyb.p8;
            ns4 c = c(context, 0.75f, cyb.u0(i, yxbVar), z2);
            mf0Var.setImageDrawable(c);
            if (c != null) {
                ezb.x(mf0Var, c, i, yxbVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (tL_forumTopic.icon_emoji_id == 0) {
            mf0Var.setAnimatedEmojiDrawable(null);
            mf0Var.setImageDrawable(e(tL_forumTopic));
            return;
        }
        mf0Var.setImageDrawable(null);
        qm qmVar = mf0Var.e;
        if (qmVar == null || tL_forumTopic.icon_emoji_id != qmVar.h()) {
            qm qmVar2 = new qm(z2 ? 11 : 10, dlc.t0, tL_forumTopic.icon_emoji_id);
            qmVar2.setColorFilter(z ? new PorterDuffColorFilter(cyb.v0(null, cyb.u8, false), PorterDuff.Mode.SRC_IN) : cyb.l0(yxbVar));
            mf0Var.setAnimatedEmojiDrawable(qmVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof gw1) {
            gw1 gw1Var = (gw1) lastFragment;
            if ((-gw1Var.a()) == j && gw1Var.getMessagesController().M0(Long.valueOf(j)).forum && gw1Var.getParentLayout() != null) {
                if (((ActionBarLayout) gw1Var.getParentLayout()).h()) {
                    bm.g3(new iq1(gw1Var, (byte) 9), 500L);
                } else {
                    z9c.N0(gw1Var);
                }
            }
        }
        if (lastFragment instanceof z9c) {
            z9c z9cVar = (z9c) lastFragment;
            long j2 = z9cVar.a;
            if ((-(-j2)) != j || z9cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                return;
            }
            if (z9cVar.getParentLayout() != null && ((ActionBarLayout) z9cVar.getParentLayout()).h()) {
                bm.g3(new ms4(z9cVar, (byte) 0), 500L);
                return;
            }
            z9cVar.I = true;
            gw1 gw1Var2 = new gw1(d37.k(j2, "chat_id"));
            gw1Var2.La = true;
            z9cVar.presentFragment(gw1Var2);
        }
    }
}
