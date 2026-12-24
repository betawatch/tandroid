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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class px4 {
    public static final /* synthetic */ int a = 0;

    public static void a(yx1 yx1Var, dt7 dt7Var) {
        TLRPC.TL_forumTopic g;
        if (dt7Var.b == 0 || (g = yx1Var.getMessagesController().m4.g(-dt7Var.a, dt7Var.b)) == null) {
            return;
        }
        if (dt7Var.a > 0) {
            if (uwc.w(yx1Var.getMessagesController().a2(Long.valueOf(dt7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new fi7(yx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                yx1Var.Yb(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                yx1Var.getMessagesController().c5(-dt7Var.a, dt7Var.b);
                return;
            }
            return;
        }
        TLRPC.Chat N0 = yx1Var.getMessagesController().N0(Long.valueOf(-dt7Var.a));
        if (N0 == null) {
            return;
        }
        if (!hh2.p0(N0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new fi7(yx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
            yx1Var.Yb(arrayList2, N0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
        } else if (hh2.A(hwc.w0, N0, 24)) {
            int i = g.read_inbox_max_id;
            int i2 = g.read_outbox_max_id;
            yx1Var.E4 = i;
            yx1Var.F4 = i2;
            yx1Var.G4 = Math.max(1, i);
            yx1Var.w4 = km3.n(g.from_id);
            yx1Var.vd();
            yx1Var.Nd(false);
            yx1Var.bd(false);
        }
        yx1Var.getMessagesController().c5(-dt7Var.a, dt7Var.b);
    }

    public static void b(fi7 fi7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = fi7Var.k;
        int i = fi7Var.K1;
        if (fi7.E0(message) > 0 || (g = pq7.v1(i).m4.g(-fi7.E0(fi7Var.k), fi7.i2(i, fi7Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = fi7Var.j2[0];
        if (drawable instanceof mx4) {
            ((mx4) drawable).b(g.icon_color);
        }
    }

    public static ox4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        ox4 ox4Var = new ox4();
        ox4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        ox4Var.b = f;
        ox4Var.a(i);
        return ox4Var;
    }

    public static sr2 d(int i, String str) {
        mx4 mx4Var = new mx4(i);
        xf6 xf6Var = new xf6(1, null);
        String trim = str.trim();
        xf6Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        sr2 sr2Var = new sr2(mx4Var, xf6Var, 0, 0);
        sr2Var.x = true;
        return sr2Var;
    }

    public static sr2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != fi7.i2(((fi7) arrayList.get(i)).K1, ((fi7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static yx1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic g;
        if (eVar == null || tL_forumTopic == null) {
            return null;
        }
        TLRPC.Chat N0 = eVar.getMessagesController().N0(Long.valueOf(j));
        bundle.putLong("chat_id", j);
        if (i != 0) {
            bundle.putInt("message_id", i);
        } else if (tL_forumTopic.read_inbox_max_id == 0) {
            bundle.putInt("message_id", tL_forumTopic.id);
        }
        bundle.putInt("unread_count", tL_forumTopic.unread_count);
        bundle.putBoolean("historyPreloaded", false);
        yx1 yx1Var = new yx1(bundle);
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
        arrayList.add(new fi7(eVar.getCurrentAccount(), message, false, false));
        yx1Var.Yb(arrayList, N0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            yx1Var.j8 = i;
        }
        return yx1Var;
    }

    public static String h(int i, long j) {
        return i(i, pq7.v1(i).N0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (hh2.p0(chat)) {
            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(chat.linked_monoforum_id));
            if (N0 != null) {
                String str = N0.title;
                return z ? str : xo6.a0(null, null, 2131747977, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            return z ? str2 : xo6.a0(null, null, 2131747977, str2);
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
                ox4 c = c(a.b, 1.0f, textPaint == null ? l8c.v0(null, l8c.ld, false) : textPaint.getColor(), false);
                c.setBounds(0, 0, textPaint == null ? cn.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? cn.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = c;
                }
                spannableStringBuilder.setSpan(new ImageSpan(c, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            co coVar = new co(tL_forumTopic.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(coVar, 0, 1, 33);
            coVar.top = true;
            coVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            sr2 e = e(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof xf6) {
                ((xf6) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                pr2 pr2Var = new pr2(0, e);
                pr2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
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

    public static boolean k(fi7 fi7Var) {
        return fi7Var != null && (fi7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate);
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
                long n = km3.n(tL_monoForumDialog.peer);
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
        yx1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, le0 le0Var, yg0 yg0Var) {
        TLRPC.Chat N0 = hh2.p0(chat) ? pq7.v1(i).N0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (N0 != null) {
            chat = N0;
        }
        le0Var.p(chat);
        yg0Var.g(N0, le0Var);
    }

    public static void o(int i, TLRPC.Chat chat, le0 le0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat N0 = hh2.p0(chat) ? pq7.v1(i).N0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (N0 != null) {
            chat = N0;
        }
        le0Var.p(chat);
        imageReceiver.T(N0, le0Var, null);
    }

    public static void p(yg0 yg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, h8c h8cVar) {
        if (tL_forumTopic == null || yg0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            yg0Var.setAnimatedEmojiDrawable(null);
            Context context = yg0Var.getContext();
            int i = l8c.p8;
            ox4 c = c(context, 0.75f, l8c.u0(i, h8cVar), z2);
            yg0Var.setImageDrawable(c);
            if (c != null) {
                n9c.x(yg0Var, c, i, h8cVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (tL_forumTopic.icon_emoji_id == 0) {
            yg0Var.setAnimatedEmojiDrawable(null);
            yg0Var.setImageDrawable(e(tL_forumTopic));
            return;
        }
        yg0Var.setImageDrawable(null);
        rn rnVar = yg0Var.e;
        if (rnVar == null || tL_forumTopic.icon_emoji_id != rnVar.h()) {
            rn rnVar2 = new rn(z2 ? 11 : 10, hwc.w0, tL_forumTopic.icon_emoji_id);
            rnVar2.setColorFilter(z ? new PorterDuffColorFilter(l8c.v0(null, l8c.u8, false), PorterDuff.Mode.SRC_IN) : l8c.m0(h8cVar));
            yg0Var.setAnimatedEmojiDrawable(rnVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof yx1) {
            yx1 yx1Var = (yx1) lastFragment;
            if ((-yx1Var.a()) == j && yx1Var.getMessagesController().N0(Long.valueOf(j)).forum && yx1Var.getParentLayout() != null) {
                if (((ActionBarLayout) yx1Var.getParentLayout()).i()) {
                    cn.h3(new bs1(yx1Var, (byte) 10), 500L);
                } else {
                    qkc.U0(yx1Var);
                }
            }
        }
        if (lastFragment instanceof qkc) {
            qkc qkcVar = (qkc) lastFragment;
            long j2 = qkcVar.a;
            if ((-(-j2)) != j || qkcVar.getMessagesController().N0(Long.valueOf(j)).forum) {
                return;
            }
            if (qkcVar.getParentLayout() != null && ((ActionBarLayout) qkcVar.getParentLayout()).i()) {
                cn.h3(new nx4(qkcVar, (byte) 0), 500L);
                return;
            }
            qkcVar.L = true;
            yx1 yx1Var2 = new yx1(yz6.i(j2, "chat_id"));
            yx1Var2.Ra = true;
            qkcVar.presentFragment(yx1Var2);
        }
    }
}
