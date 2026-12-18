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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class lw4 {
    public static final /* synthetic */ int a = 0;

    public static void a(zw1 zw1Var, rr7 rr7Var) {
        TLRPC.TL_forumTopic f;
        if (rr7Var.b == 0 || (f = zw1Var.getMessagesController().m4.f(-rr7Var.a, rr7Var.b)) == null) {
            return;
        }
        if (rr7Var.a > 0) {
            if (muc.w(zw1Var.getMessagesController().X1(Long.valueOf(rr7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ug7(zw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                zw1Var.Vb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                zw1Var.getMessagesController().Y4(-rr7Var.a, rr7Var.b);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = zw1Var.getMessagesController().M0(Long.valueOf(-rr7Var.a));
        if (M0 == null) {
            return;
        }
        if (!dg2.p0(M0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new ug7(zw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
            zw1Var.Vb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
        } else if (dg2.A(ztc.w0, M0, 24)) {
            int i = f.read_inbox_max_id;
            int i2 = f.read_outbox_max_id;
            zw1Var.D4 = i;
            zw1Var.E4 = i2;
            zw1Var.F4 = Math.max(1, i);
            zw1Var.v4 = gl3.n(f.from_id);
            zw1Var.pd();
            zw1Var.Hd(false);
            zw1Var.Vc(false);
        }
        zw1Var.getMessagesController().Y4(-rr7Var.a, rr7Var.b);
    }

    public static void b(ug7 ug7Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = ug7Var.k;
        int i = ug7Var.K1;
        if (ug7.B0(message) > 0 || (f = ep7.s1(i).m4.f(-ug7.B0(ug7Var.k), ug7.e2(i, ug7Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = ug7Var.i2[0];
        if (drawable instanceof iw4) {
            ((iw4) drawable).b(f.icon_color);
        }
    }

    public static kw4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        kw4 kw4Var = new kw4();
        kw4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        kw4Var.b = f;
        kw4Var.a(i);
        return kw4Var;
    }

    public static pq2 d(int i, String str) {
        iw4 iw4Var = new iw4(i);
        oe6 oe6Var = new oe6(1, null);
        String trim = str.trim();
        oe6Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        pq2 pq2Var = new pq2(iw4Var, oe6Var, 0, 0);
        pq2Var.x = true;
        return pq2Var;
    }

    public static pq2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != ug7.e2(((ug7) arrayList.get(i)).K1, ((ug7) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static zw1 g(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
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
        zw1 zw1Var = new zw1(bundle);
        TLRPC.Message message = tL_forumTopic.topicStartMessage;
        if (message != null || (f = eVar.getMessagesController().m4.f(j, tL_forumTopic.id)) == null) {
            tL_forumTopic2 = tL_forumTopic;
        } else {
            message = f.topicStartMessage;
            tL_forumTopic2 = f;
        }
        if (message == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ug7(eVar.getCurrentAccount(), message, false, false));
        zw1Var.Vb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            zw1Var.h8 = i;
        }
        return zw1Var;
    }

    public static String h(int i, long j) {
        return i(i, ep7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String i(int i, TLRPC.Chat chat, boolean z) {
        if (dg2.p0(chat)) {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                return z ? str : on6.a0(null, null, 2131748021, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            return z ? str2 : on6.a0(null, null, 2131748021, str2);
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
                kw4 c = c(a.b, 1.0f, textPaint == null ? j6c.v0(null, j6c.ld, false) : textPaint.getColor(), false);
                c.setBounds(0, 0, textPaint == null ? cm.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? cm.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = c;
                }
                spannableStringBuilder.setSpan(new ImageSpan(c, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            cn cnVar = new cn(tL_forumTopic.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(cnVar, 0, 1, 33);
            cnVar.top = true;
            cnVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            pq2 e = e(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof oe6) {
                ((oe6) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                mq2 mq2Var = new mq2(0, e);
                mq2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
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

    public static boolean k(ug7 ug7Var) {
        return ug7Var != null && (ug7Var.k.action instanceof TLRPC.TL_messageActionTopicCreate);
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
                long n = gl3.n(tL_monoForumDialog.peer);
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
        zw1 g = g(eVar, j, tL_forumTopic, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, TLRPC.Chat chat, ld0 ld0Var, xf0 xf0Var) {
        TLRPC.Chat M0 = dg2.p0(chat) ? ep7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (M0 != null) {
            chat = M0;
        }
        ld0Var.p(chat);
        xf0Var.g(M0, ld0Var);
    }

    public static void o(int i, TLRPC.Chat chat, ld0 ld0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat M0 = dg2.p0(chat) ? ep7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (M0 != null) {
            chat = M0;
        }
        ld0Var.p(chat);
        imageReceiver.T(M0, ld0Var, null);
    }

    public static void p(xf0 xf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, f6c f6cVar) {
        if (tL_forumTopic == null || xf0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            xf0Var.setAnimatedEmojiDrawable(null);
            Context context = xf0Var.getContext();
            int i = j6c.p8;
            kw4 c = c(context, 0.75f, j6c.u0(i, f6cVar), z2);
            xf0Var.setImageDrawable(c);
            if (c != null) {
                m7c.x(xf0Var, c, i, f6cVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (tL_forumTopic.icon_emoji_id == 0) {
            xf0Var.setAnimatedEmojiDrawable(null);
            xf0Var.setImageDrawable(e(tL_forumTopic));
            return;
        }
        xf0Var.setImageDrawable(null);
        rm rmVar = xf0Var.e;
        if (rmVar == null || tL_forumTopic.icon_emoji_id != rmVar.h()) {
            rm rmVar2 = new rm(z2 ? 11 : 10, ztc.w0, tL_forumTopic.icon_emoji_id);
            rmVar2.setColorFilter(z ? new PorterDuffColorFilter(j6c.v0(null, j6c.u8, false), PorterDuff.Mode.SRC_IN) : j6c.l0(f6cVar));
            xf0Var.setAnimatedEmojiDrawable(rmVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof zw1) {
            zw1 zw1Var = (zw1) lastFragment;
            if ((-zw1Var.a()) == j && zw1Var.getMessagesController().M0(Long.valueOf(j)).forum && zw1Var.getParentLayout() != null) {
                if (((ActionBarLayout) zw1Var.getParentLayout()).h()) {
                    cm.g3(new er1(zw1Var, (byte) 9), 500L);
                } else {
                    lic.U0(zw1Var);
                }
            }
        }
        if (lastFragment instanceof lic) {
            lic licVar = (lic) lastFragment;
            long j2 = licVar.a;
            if ((-(-j2)) != j || licVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                return;
            }
            if (licVar.getParentLayout() != null && ((ActionBarLayout) licVar.getParentLayout()).h()) {
                cm.g3(new jw4(licVar, (byte) 0), 500L);
                return;
            }
            licVar.L = true;
            zw1 zw1Var2 = new zw1(ny6.i(j2, "chat_id"));
            zw1Var2.Pa = true;
            licVar.presentFragment(zw1Var2);
        }
    }
}
