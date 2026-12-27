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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ix4 {
    public static final /* synthetic */ int a = 0;

    public static void a(qx1 qx1Var, ls7 ls7Var) {
        TLRPC.TL_forumTopic g;
        if (ls7Var.b == 0 || (g = qx1Var.getMessagesController().m4.g(-ls7Var.a, ls7Var.b)) == null) {
            return;
        }
        if (ls7Var.a > 0) {
            if (nee.w(qx1Var.getMessagesController().b2(Long.valueOf(ls7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new hh7(qx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                qx1Var.cc(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                qx1Var.getMessagesController().e5(-ls7Var.a, ls7Var.b);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = qx1Var.getMessagesController().O0(Long.valueOf(-ls7Var.a));
        if (O0 == null) {
            return;
        }
        if (!xg2.p0(O0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new hh7(qx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
            qx1Var.cc(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
        } else if (xg2.A(aee.w0, O0, 24)) {
            int i = g.read_inbox_max_id;
            int i2 = g.read_outbox_max_id;
            qx1Var.E4 = i;
            qx1Var.F4 = i2;
            qx1Var.G4 = Math.max(1, i);
            qx1Var.w4 = cm3.n(g.from_id);
            qx1Var.Ad();
            qx1Var.Sd(false);
            qx1Var.fd(false);
        }
        qx1Var.getMessagesController().e5(-ls7Var.a, ls7Var.b);
    }

    public static void b(hh7 hh7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = hh7Var.k;
        int i = hh7Var.K1;
        if (hh7.E0(message) > 0 || (g = wp7.w1(i).m4.g(-hh7.E0(hh7Var.k), hh7.i2(i, hh7Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = hh7Var.j2[0];
        if (drawable instanceof fx4) {
            ((fx4) drawable).b(g.icon_color);
        }
    }

    public static hx4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        hx4 hx4Var = new hx4();
        hx4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        hx4Var.b = f;
        hx4Var.a(i);
        return hx4Var;
    }

    public static jr2 d(int i, String str) {
        fx4 fx4Var = new fx4(i);
        nf6 nf6Var = new nf6(1, null);
        String trim = str.trim();
        nf6Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        jr2 jr2Var = new jr2(fx4Var, nf6Var, 0, 0);
        jr2Var.x = true;
        return jr2Var;
    }

    public static jr2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != hh7.i2(((hh7) arrayList.get(i)).K1, ((hh7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static qx1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic g;
        if (eVar == null || tL_forumTopic == null) {
            return null;
        }
        TLRPC.Chat O0 = eVar.getMessagesController().O0(Long.valueOf(j));
        bundle.putLong("chat_id", j);
        if (i != 0) {
            bundle.putInt("message_id", i);
        } else if (tL_forumTopic.read_inbox_max_id == 0) {
            bundle.putInt("message_id", tL_forumTopic.id);
        }
        bundle.putInt("unread_count", tL_forumTopic.unread_count);
        bundle.putBoolean("historyPreloaded", false);
        qx1 qx1Var = new qx1(bundle);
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
        arrayList.add(new hh7(eVar.getCurrentAccount(), message, false, false));
        qx1Var.cc(arrayList, O0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            qx1Var.k8 = i;
        }
        return qx1Var;
    }

    public static String h(int i, long j) {
        return i(i, wp7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (xg2.p0(chat)) {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                return z ? str : oo6.a0(null, null, 2131747980, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            return z ? str2 : oo6.a0(null, null, 2131747980, str2);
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
                hx4 c = c(a.b, 1.0f, textPaint == null ? fqd.v0(null, fqd.ld, false) : textPaint.getColor(), false);
                c.setBounds(0, 0, textPaint == null ? an.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? an.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = c;
                }
                spannableStringBuilder.setSpan(new ImageSpan(c, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            ao aoVar = new ao(tL_forumTopic.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(aoVar, 0, 1, 33);
            aoVar.top = true;
            aoVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            jr2 e = e(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof nf6) {
                ((nf6) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                gr2 gr2Var = new gr2(0, e);
                gr2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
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

    public static boolean k(hh7 hh7Var) {
        return hh7Var != null && (hh7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate);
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
                long n = cm3.n(tL_monoForumDialog.peer);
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
        qx1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, je0 je0Var, vg0 vg0Var) {
        TLRPC.Chat O0 = xg2.p0(chat) ? wp7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (O0 != null) {
            chat = O0;
        }
        je0Var.p(chat);
        vg0Var.g(O0, je0Var);
    }

    public static void o(int i, TLRPC.Chat chat, je0 je0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat O0 = xg2.p0(chat) ? wp7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (O0 != null) {
            chat = O0;
        }
        je0Var.p(chat);
        imageReceiver.T(O0, je0Var, null);
    }

    public static void p(vg0 vg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, bqd bqdVar) {
        if (tL_forumTopic == null || vg0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            vg0Var.setAnimatedEmojiDrawable(null);
            Context context = vg0Var.getContext();
            int i = fqd.p8;
            hx4 c = c(context, 0.75f, fqd.u0(i, bqdVar), z2);
            vg0Var.setImageDrawable(c);
            if (c != null) {
                hrd.x(vg0Var, c, i, bqdVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (tL_forumTopic.icon_emoji_id == 0) {
            vg0Var.setAnimatedEmojiDrawable(null);
            vg0Var.setImageDrawable(e(tL_forumTopic));
            return;
        }
        vg0Var.setImageDrawable(null);
        pn pnVar = vg0Var.e;
        if (pnVar == null || tL_forumTopic.icon_emoji_id != pnVar.h()) {
            pn pnVar2 = new pn(z2 ? 11 : 10, aee.w0, tL_forumTopic.icon_emoji_id);
            pnVar2.setColorFilter(z ? new PorterDuffColorFilter(fqd.v0(null, fqd.u8, false), PorterDuff.Mode.SRC_IN) : fqd.m0(bqdVar));
            vg0Var.setAnimatedEmojiDrawable(pnVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof qx1) {
            qx1 qx1Var = (qx1) lastFragment;
            if ((-qx1Var.a()) == j && qx1Var.getMessagesController().O0(Long.valueOf(j)).forum && qx1Var.getParentLayout() != null) {
                if (((ActionBarLayout) qx1Var.getParentLayout()).i()) {
                    an.i3(new ur1(qx1Var, (byte) 10), 500L);
                } else {
                    h2e.U0(qx1Var);
                }
            }
        }
        if (lastFragment instanceof h2e) {
            h2e h2eVar = (h2e) lastFragment;
            long j2 = h2eVar.a;
            if ((-(-j2)) != j || h2eVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                return;
            }
            if (h2eVar.getParentLayout() != null && ((ActionBarLayout) h2eVar.getParentLayout()).i()) {
                an.i3(new gx4(h2eVar, (byte) 0), 500L);
                return;
            }
            h2eVar.L = true;
            qx1 qx1Var2 = new qx1(cz6.j(j2, "chat_id"));
            qx1Var2.Sa = true;
            h2eVar.presentFragment(qx1Var2);
        }
    }
}
