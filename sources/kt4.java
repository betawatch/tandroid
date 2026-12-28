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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class kt4 {
    public static final /* synthetic */ int a = 0;

    public static void a(yv1 yv1Var, wl7 wl7Var) {
        TLRPC.TL_forumTopic g;
        if (wl7Var.b == 0 || (g = yv1Var.getMessagesController().m4.g(-wl7Var.a, wl7Var.b)) == null) {
            return;
        }
        if (wl7Var.a > 0) {
            if (n6f.w(yv1Var.getMessagesController().b2(Long.valueOf(wl7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new xa7(yv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                yv1Var.cc(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                yv1Var.getMessagesController().e5(-wl7Var.a, wl7Var.b);
                return;
            }
            return;
        }
        tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(-wl7Var.a));
        if (O0 == null) {
            return;
        }
        if (!pe2.p0(O0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new xa7(yv1Var.getCurrentAccount(), g.topicStartMessage, false, false));
            yv1Var.cc(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
        } else if (pe2.A(b6f.w0, O0, 24)) {
            int i = g.read_inbox_max_id;
            int i2 = g.read_outbox_max_id;
            yv1Var.E4 = i;
            yv1Var.F4 = i2;
            yv1Var.G4 = Math.max(1, i);
            yv1Var.w4 = fj3.n(g.from_id);
            yv1Var.Ad();
            yv1Var.Sd(false);
            yv1Var.fd(false);
        }
        yv1Var.getMessagesController().e5(-wl7Var.a, wl7Var.b);
    }

    public static void b(xa7 xa7Var) {
        TLRPC.TL_forumTopic g;
        TLRPC.Message message = xa7Var.k;
        int i = xa7Var.K1;
        if (xa7.E0(message) > 0 || (g = gj7.w1(i).m4.g(-xa7.E0(xa7Var.k), xa7.j2(i, xa7Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = xa7Var.j2[0];
        if (drawable instanceof ht4) {
            ((ht4) drawable).b(g.icon_color);
        }
    }

    public static jt4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        jt4 jt4Var = new jt4();
        jt4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        jt4Var.b = f;
        jt4Var.a(i);
        return jt4Var;
    }

    public static vo2 d(int i, String str) {
        ht4 ht4Var = new ht4(i);
        n96 n96Var = new n96(1, null);
        String trim = str.trim();
        n96Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        vo2 vo2Var = new vo2(ht4Var, n96Var, 0, 0);
        vo2Var.x = true;
        return vo2Var;
    }

    public static vo2 e(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return d(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != xa7.j2(((xa7) arrayList.get(i)).K1, ((xa7) arrayList.get(i)).k, true, false)) {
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
        tub O0 = eVar.getMessagesController().O0(Long.valueOf(j));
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
        arrayList.add(new xa7(eVar.getCurrentAccount(), message, false, false));
        yv1Var.cc(arrayList, O0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            yv1Var.k8 = i;
        }
        return yv1Var;
    }

    public static String h(int i, long j) {
        return i(i, gj7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, tub tubVar, boolean z) {
        if (pe2.p0(tubVar)) {
            tub O0 = gj7.w1(i).O0(Long.valueOf(tubVar.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                return z ? str : ki6.a0(null, null, 2131747980, str);
            }
        } else if (tubVar != null && tubVar.linked_monoforum_id != 0) {
            String str2 = tubVar.title;
            return z ? str2 : ki6.a0(null, null, 2131747980, str2);
        }
        if (tubVar != null) {
            return tubVar.title;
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
                jt4 c = c(a.b, 1.0f, textPaint == null ? aje.v0(null, aje.ld, false) : textPaint.getColor(), false);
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
            vo2 e = e(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof n96) {
                ((n96) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                so2 so2Var = new so2(0, e);
                so2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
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

    public static boolean k(xa7 xa7Var) {
        return xa7Var != null && (xa7Var.k.action instanceof yec);
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zlc zlcVar = (zlc) obj;
            if (zlcVar instanceof amc) {
                amc amcVar = (amc) zlcVar;
                long n = fj3.n(amcVar.peer);
                TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                tL_forumTopic.id = (int) ((n >>> 32) ^ n);
                tL_forumTopic.title = Long.toString(n);
                tL_forumTopic.top_message = amcVar.top_message;
                tL_forumTopic.read_inbox_max_id = amcVar.read_inbox_max_id;
                tL_forumTopic.read_outbox_max_id = amcVar.read_outbox_max_id;
                tL_forumTopic.unread_reactions_count = amcVar.unread_reactions_count;
                tL_forumTopic.unread_count = amcVar.unread_count;
                tL_forumTopic.draft = amcVar.draft;
                tL_forumTopic.notify_settings = new iic();
                tL_forumTopic.from_id = amcVar.peer;
                tL_forumTopic.nopaid_messages_exception = amcVar.nopaid_messages_exception;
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

    public static void n(int i, tub tubVar, sd0 sd0Var, cg0 cg0Var) {
        tub O0 = pe2.p0(tubVar) ? gj7.w1(i).O0(Long.valueOf(tubVar.linked_monoforum_id)) : null;
        if (O0 != null) {
            tubVar = O0;
        }
        sd0Var.o(tubVar);
        cg0Var.g(O0, sd0Var);
    }

    public static void o(int i, tub tubVar, sd0 sd0Var, ImageReceiver imageReceiver) {
        tub O0 = pe2.p0(tubVar) ? gj7.w1(i).O0(Long.valueOf(tubVar.linked_monoforum_id)) : null;
        if (O0 != null) {
            tubVar = O0;
        }
        sd0Var.o(tubVar);
        imageReceiver.S(O0, sd0Var, null);
    }

    public static void p(cg0 cg0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, wie wieVar) {
        if (tL_forumTopic == null || cg0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            cg0Var.setAnimatedEmojiDrawable(null);
            Context context = cg0Var.getContext();
            int i = aje.p8;
            jt4 c = c(context, 0.75f, aje.u0(i, wieVar), z2);
            cg0Var.setImageDrawable(c);
            if (c != null) {
                cke.x(cg0Var, c, i, wieVar, PorterDuff.Mode.MULTIPLY);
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
            cn cnVar2 = new cn(z2 ? 11 : 10, b6f.w0, tL_forumTopic.icon_emoji_id);
            cnVar2.setColorFilter(z ? new PorterDuffColorFilter(aje.v0(null, aje.u8, false), PorterDuff.Mode.SRC_IN) : aje.m0(wieVar));
            cg0Var.setAnimatedEmojiDrawable(cnVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof yv1) {
            yv1 yv1Var = (yv1) lastFragment;
            if ((-yv1Var.a()) == j && yv1Var.getMessagesController().O0(Long.valueOf(j)).forum && yv1Var.getParentLayout() != null) {
                if (((ActionBarLayout) yv1Var.getParentLayout()).i()) {
                    nm.i3(new kq1(yv1Var, (byte) 10), 500L);
                } else {
                    uue.U0(yv1Var);
                }
            }
        }
        if (lastFragment instanceof uue) {
            uue uueVar = (uue) lastFragment;
            long j2 = uueVar.a;
            if ((-(-j2)) != j || uueVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                return;
            }
            if (uueVar.getParentLayout() != null && ((ActionBarLayout) uueVar.getParentLayout()).i()) {
                nm.i3(new it4(uueVar, (byte) 0), 500L);
                return;
            }
            uueVar.L = true;
            yv1 yv1Var2 = new yv1(ss6.k(j2, "chat_id"));
            yv1Var2.Sa = true;
            uueVar.presentFragment(yv1Var2);
        }
    }
}
