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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class nx4 {
    public static final /* synthetic */ int a = 0;

    public static void a(wx1 wx1Var, ps7 ps7Var) {
        TLRPC.TL_forumTopic g;
        if (ps7Var.b == 0 || (g = wx1Var.getMessagesController().m4.g(-ps7Var.a, ps7Var.b)) == null) {
            return;
        }
        if (ps7Var.a > 0) {
            if (lvc.w(wx1Var.getMessagesController().b2(Long.valueOf(ps7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new qh7(wx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                wx1Var.Zb(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                wx1Var.getMessagesController().d5(-ps7Var.a, ps7Var.b);
                return;
            }
            return;
        }
        TLRPC.Chat O0 = wx1Var.getMessagesController().O0(Long.valueOf(-ps7Var.a));
        if (O0 == null) {
            return;
        }
        if (!fh2.p0(O0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new qh7(wx1Var.getCurrentAccount(), g.topicStartMessage, false, false));
            wx1Var.Zb(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
        } else if (fh2.A(yuc.w0, O0, 24)) {
            int i = g.read_inbox_max_id;
            int i2 = g.read_outbox_max_id;
            wx1Var.E4 = i;
            wx1Var.F4 = i2;
            wx1Var.G4 = Math.max(1, i);
            wx1Var.w4 = im3.n(g.from_id);
            wx1Var.wd();
            wx1Var.Od(false);
            wx1Var.cd(false);
        }
        wx1Var.getMessagesController().d5(-ps7Var.a, ps7Var.b);
    }

    public static void b(qh7 qh7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = qh7Var.k;
        int i = qh7Var.K1;
        if (qh7.E0(message) > 0 || (g = cq7.w1(i).m4.g(-qh7.E0(qh7Var.k), qh7.i2(i, qh7Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = qh7Var.j2[0];
        if (drawable instanceof kx4) {
            ((kx4) drawable).b(g.icon_color);
        }
    }

    public static mx4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        mx4 mx4Var = new mx4();
        mx4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        mx4Var.b = f;
        mx4Var.a(i);
        return mx4Var;
    }

    public static qr2 d(int i, String str) {
        kx4 kx4Var = new kx4(i);
        uf6 uf6Var = new uf6(1, null);
        String trim = str.trim();
        uf6Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        qr2 qr2Var = new qr2(kx4Var, uf6Var, 0, 0);
        qr2Var.x = true;
        return qr2Var;
    }

    public static qr2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != qh7.i2(((qh7) arrayList.get(i)).K1, ((qh7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static wx1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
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
        wx1 wx1Var = new wx1(bundle);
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
        arrayList.add(new qh7(eVar.getCurrentAccount(), message, false, false));
        wx1Var.Zb(arrayList, O0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            wx1Var.j8 = i;
        }
        return wx1Var;
    }

    public static String h(int i, long j) {
        return i(i, cq7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (fh2.p0(chat)) {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                return z ? str : uo6.a0(null, null, 2131747980, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            return z ? str2 : uo6.a0(null, null, 2131747980, str2);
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
                mx4 c = c(a.b, 1.0f, textPaint == null ? d7c.v0(null, d7c.ld, false) : textPaint.getColor(), false);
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
            qr2 e = e(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof uf6) {
                ((uf6) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                nr2 nr2Var = new nr2(0, e);
                nr2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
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

    public static boolean k(qh7 qh7Var) {
        return qh7Var != null && (qh7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate);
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
                long n = im3.n(tL_monoForumDialog.peer);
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
        wx1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, le0 le0Var, yg0 yg0Var) {
        TLRPC.Chat O0 = fh2.p0(chat) ? cq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (O0 != null) {
            chat = O0;
        }
        le0Var.p(chat);
        yg0Var.g(O0, le0Var);
    }

    public static void o(int i, TLRPC.Chat chat, le0 le0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat O0 = fh2.p0(chat) ? cq7.w1(i).O0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (O0 != null) {
            chat = O0;
        }
        le0Var.p(chat);
        imageReceiver.T(O0, le0Var, null);
    }

    public static void p(yg0 yg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, z6c z6cVar) {
        if (tL_forumTopic == null || yg0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            yg0Var.setAnimatedEmojiDrawable(null);
            Context context = yg0Var.getContext();
            int i = d7c.p8;
            mx4 c = c(context, 0.75f, d7c.u0(i, z6cVar), z2);
            yg0Var.setImageDrawable(c);
            if (c != null) {
                f8c.x(yg0Var, c, i, z6cVar, PorterDuff.Mode.MULTIPLY);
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
            rn rnVar2 = new rn(z2 ? 11 : 10, yuc.w0, tL_forumTopic.icon_emoji_id);
            rnVar2.setColorFilter(z ? new PorterDuffColorFilter(d7c.v0(null, d7c.u8, false), PorterDuff.Mode.SRC_IN) : d7c.m0(z6cVar));
            yg0Var.setAnimatedEmojiDrawable(rnVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof wx1) {
            wx1 wx1Var = (wx1) lastFragment;
            if ((-wx1Var.a()) == j && wx1Var.getMessagesController().O0(Long.valueOf(j)).forum && wx1Var.getParentLayout() != null) {
                if (((ActionBarLayout) wx1Var.getParentLayout()).i()) {
                    cn.h3(new zr1(wx1Var, (byte) 10), 500L);
                } else {
                    gjc.U0(wx1Var);
                }
            }
        }
        if (lastFragment instanceof gjc) {
            gjc gjcVar = (gjc) lastFragment;
            long j2 = gjcVar.a;
            if ((-(-j2)) != j || gjcVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                return;
            }
            if (gjcVar.getParentLayout() != null && ((ActionBarLayout) gjcVar.getParentLayout()).i()) {
                cn.h3(new lx4(gjcVar, (byte) 0), 500L);
                return;
            }
            gjcVar.L = true;
            wx1 wx1Var2 = new wx1(jz6.j(j2, "chat_id"));
            wx1Var2.Ra = true;
            gjcVar.presentFragment(wx1Var2);
        }
    }
}
