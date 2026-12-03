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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class lr4 {
    public static final /* synthetic */ int a = 0;

    public static void a(cw1 cw1Var, oj7 oj7Var) {
        TLRPC.TL_forumTopic f;
        if (oj7Var.b == 0 || (f = cw1Var.getMessagesController().j4.f(-oj7Var.a, oj7Var.b)) == null) {
            return;
        }
        if (oj7Var.a > 0) {
            if (mhc.w(cw1Var.getMessagesController().X1(Long.valueOf(oj7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new u87(cw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                cw1Var.Ob(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                cw1Var.getMessagesController().Y4(-oj7Var.a, oj7Var.b);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = cw1Var.getMessagesController().M0(Long.valueOf(-oj7Var.a));
        if (M0 == null) {
            return;
        }
        if (!oe2.p0(M0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new u87(cw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
            cw1Var.Ob(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
        } else if (oe2.A(ygc.t0, M0, 24)) {
            int i = f.read_inbox_max_id;
            int i2 = f.read_outbox_max_id;
            cw1Var.A4 = i;
            cw1Var.B4 = i2;
            cw1Var.C4 = Math.max(1, i);
            cw1Var.s4 = vh3.n(f.from_id);
            cw1Var.hd();
            cw1Var.zd(false);
            cw1Var.Oc(false);
        }
        cw1Var.getMessagesController().Y4(-oj7Var.a, oj7Var.b);
    }

    public static void b(u87 u87Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = u87Var.k;
        int i = u87Var.K1;
        if (u87.B0(message) > 0 || (f = ah7.s1(i).j4.f(-u87.B0(u87Var.k), u87.c2(i, u87Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = u87Var.i2[0];
        if (drawable instanceof ir4) {
            ((ir4) drawable).b(f.icon_color);
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, u87 u87Var) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = u87Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return pl.I2(qf6.M0(2131743640, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long a1 = u87Var.a1();
                boolean D = vh3.D(a1);
                int i = u87Var.K1;
                if (D) {
                    user = ah7.s1(i).X1(Long.valueOf(a1));
                    M0 = null;
                } else {
                    M0 = ah7.s1(i).M0(Long.valueOf(-a1));
                    user = null;
                }
                String m = user != null ? jx2.m(0, user.first_name, user.last_name) : M0 != null ? M0.title : null;
                int i2 = tL_messageActionTopicEdit.flags;
                if ((i2 & 8) != 0) {
                    return pl.I2(qf6.M0(tL_messageActionTopicEdit.hidden ? 2131743658 : 2131743644, null), m, "%s");
                }
                if ((i2 & 4) != 0) {
                    return pl.I2(pl.I2(qf6.M0(tL_messageActionTopicEdit.closed ? 2131743641 : 2131743636, null), k(tL_forumTopic, null, null), "%2$s"), m, "%1$s");
                }
                int i3 = i2 & 1;
                int i4 = i2 & 2;
                if (i3 != 0) {
                    if (i4 == 0) {
                        return pl.I2(pl.I2(qf6.M0(2131743638, null), tL_messageActionTopicEdit.title, "%2$s"), m, "%1$s");
                    }
                    TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                    tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                    tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                    return pl.I2(pl.I2(qf6.M0(2131743637, null), k(tL_forumTopic2, null, null), "%2$s"), m, "%1$s");
                }
                if (i4 != 0) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                    tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                    tL_forumTopic3.title = "";
                    return pl.I2(pl.I2(qf6.M0(2131743639, null), k(tL_forumTopic3, null, null), "%2$s"), m, "%1$s");
                }
            }
        }
        return null;
    }

    public static kr4 d(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        kr4 kr4Var = new kr4();
        kr4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        kr4Var.b = f;
        kr4Var.a(i);
        return kr4Var;
    }

    public static qo2 e(int i, String str) {
        ir4 ir4Var = new ir4(i);
        q66 q66Var = new q66(1, null);
        String trim = str.trim();
        q66Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        qo2 qo2Var = new qo2(ir4Var, q66Var, 0, 0);
        qo2Var.x = true;
        return qo2Var;
    }

    public static qo2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != u87.c2(((u87) arrayList.get(i)).K1, ((u87) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static cw1 h(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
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
        cw1 cw1Var = new cw1(bundle);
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
        arrayList.add(new u87(eVar.getCurrentAccount(), message, false, false));
        cw1Var.Ob(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            cw1Var.e8 = i;
        }
        return cw1Var;
    }

    public static String i(int i, long j) {
        return j(i, ah7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (oe2.p0(chat)) {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                return z ? str : qf6.a0(null, null, 2131748089, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            return z ? str2 : qf6.a0(null, null, 2131748089, str2);
        }
        if (chat != null) {
            return chat.title;
        }
        return null;
    }

    public static CharSequence k(TLRPC.ForumTopic forumTopic, TextPaint textPaint, Drawable[] drawableArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!(forumTopic instanceof TLRPC.TL_forumTopic)) {
            return "DELETED";
        }
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) forumTopic;
        if (tL_forumTopic.id == 1) {
            try {
                kr4 d = d(a.b, 1.0f, textPaint == null ? wtb.w0(null, wtb.rd, false) : textPaint.getColor(), false);
                d.setBounds(0, 0, textPaint == null ? pl.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? pl.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = d;
                }
                spannableStringBuilder.setSpan(new ImageSpan(d, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            pm pmVar = new pm(tL_forumTopic.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(pmVar, 0, 1, 33);
            pmVar.top = true;
            pmVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            qo2 f = f(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = f.a;
            }
            f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
            Drawable drawable = f.b;
            if (drawable instanceof q66) {
                ((q66) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                no2 no2Var = new no2(0, f);
                no2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            } else {
                spannableStringBuilder.setSpan(new ImageSpan(f), 0, 1, 33);
            }
        }
        if (!TextUtils.isEmpty(tL_forumTopic.title)) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        return spannableStringBuilder;
    }

    public static boolean l(u87 u87Var) {
        return u87Var != null && (u87Var.k.action instanceof TLRPC.TL_messageActionTopicCreate);
    }

    public static ArrayList m(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.savedDialog saveddialog = (TLRPC.savedDialog) obj;
            if (saveddialog instanceof TLRPC.TL_monoForumDialog) {
                TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) saveddialog;
                long n = vh3.n(tL_monoForumDialog.peer);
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

    public static void n(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        cw1 h = h(eVar, j, tL_forumTopic, i, new Bundle());
        if (h != null) {
            eVar.presentFragment(h);
        }
    }

    public static void o(int i, TLRPC.Chat chat, pc0 pc0Var, bf0 bf0Var) {
        TLRPC.Chat M0 = oe2.p0(chat) ? ah7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (M0 != null) {
            chat = M0;
        }
        pc0Var.p(chat);
        bf0Var.g(M0, pc0Var);
    }

    public static void p(int i, TLRPC.Chat chat, pc0 pc0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat M0 = oe2.p0(chat) ? ah7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (M0 != null) {
            chat = M0;
        }
        pc0Var.p(chat);
        imageReceiver.U(M0, pc0Var, null);
    }

    public static void q(bf0 bf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, stb stbVar) {
        if (tL_forumTopic == null || bf0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            bf0Var.setAnimatedEmojiDrawable(null);
            Context context = bf0Var.getContext();
            int i = wtb.v8;
            kr4 d = d(context, 0.75f, wtb.v0(i, stbVar), z2);
            bf0Var.setImageDrawable(d);
            if (d != null) {
                uub.x(bf0Var, d, i, stbVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (tL_forumTopic.icon_emoji_id == 0) {
            bf0Var.setAnimatedEmojiDrawable(null);
            bf0Var.setImageDrawable(f(tL_forumTopic));
            return;
        }
        bf0Var.setImageDrawable(null);
        em emVar = bf0Var.e;
        if (emVar == null || tL_forumTopic.icon_emoji_id != emVar.h()) {
            em emVar2 = new em(z2 ? 11 : 10, ygc.t0, tL_forumTopic.icon_emoji_id);
            emVar2.setColorFilter(z ? new PorterDuffColorFilter(wtb.w0(null, wtb.A8, false), PorterDuff.Mode.SRC_IN) : wtb.n0(stbVar));
            bf0Var.setAnimatedEmojiDrawable(emVar2);
        }
    }

    public static void r(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof cw1) {
            cw1 cw1Var = (cw1) lastFragment;
            if ((-cw1Var.a()) == j && cw1Var.getMessagesController().M0(Long.valueOf(j)).forum && cw1Var.getParentLayout() != null) {
                if (((ActionBarLayout) cw1Var.getParentLayout()).h()) {
                    pl.f3(new bq1(cw1Var, (byte) 8), 500L);
                } else {
                    r5c.M0(cw1Var);
                }
            }
        }
        if (lastFragment instanceof r5c) {
            r5c r5cVar = (r5c) lastFragment;
            long j2 = r5cVar.a;
            if ((-(-j2)) != j || r5cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                return;
            }
            if (r5cVar.getParentLayout() != null && ((ActionBarLayout) r5cVar.getParentLayout()).h()) {
                pl.f3(new jr4(r5cVar, (byte) 0), 500L);
                return;
            }
            r5cVar.I = true;
            cw1 cw1Var2 = new cw1(x07.k(j2, "chat_id"));
            cw1Var2.Ia = true;
            r5cVar.presentFragment(cw1Var2);
        }
    }
}
