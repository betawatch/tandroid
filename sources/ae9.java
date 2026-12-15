// default package

import android.graphics.Paint;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class ae9 {
    public static void a(TLRPC.TL_availableReaction tL_availableReaction, LinkedHashMap linkedHashMap, ArrayList arrayList, SpannableStringBuilder spannableStringBuilder, pa2 pa2Var, Paint.FontMetricsInt fontMetricsInt) {
        TLRPC.Document document = tL_availableReaction.activate_animation;
        long j = document.id;
        bn e = e(document, Long.valueOf(j), fontMetricsInt);
        linkedHashMap.put(Long.valueOf(j), e);
        arrayList.add(Long.valueOf(j));
        SpannableString spannableString = new SpannableString(tL_availableReaction.reaction);
        spannableString.setSpan(e, 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        if (pa2Var != null) {
            pa2Var.x(Long.valueOf(j), false);
        }
    }

    public static void b(TLRPC.Reaction reaction, TLRPC.Reaction reaction2, TL_stories.StoryViews storyViews) {
        if (storyViews != null) {
            int i = 0;
            boolean z = false;
            while (i < storyViews.reactions.size()) {
                TLRPC.ReactionCount reactionCount = storyViews.reactions.get(i);
                if (reaction != null && d(reactionCount.reaction, reaction)) {
                    int i2 = reactionCount.count - 1;
                    reactionCount.count = i2;
                    if (i2 <= 0) {
                        storyViews.reactions.remove(i);
                        i--;
                        i++;
                    }
                }
                if (reaction2 != null && d(reactionCount.reaction, reaction2)) {
                    reactionCount.count++;
                    z = true;
                }
                i++;
            }
            if (z) {
                return;
            }
            TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
            tL_reactionCount.count = 1;
            tL_reactionCount.reaction = reaction2;
            storyViews.reactions.add(tL_reactionCount);
        }
    }

    public static boolean c(TLRPC.Reaction reaction, xd9 xd9Var) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && xd9Var.g == 0 && TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, xd9Var.f)) {
            return true;
        }
        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
            return false;
        }
        long j = xd9Var.g;
        return j != 0 && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == j;
    }

    public static boolean d(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        if ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji) && TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
            return true;
        }
        return (reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id;
    }

    public static bn e(TLRPC.Document document, Long l, Paint.FontMetricsInt fontMetricsInt) {
        bn bnVar;
        if (document != null) {
            bnVar = new bn(document.id, 1.0f, fontMetricsInt);
            bnVar.document = document;
        } else {
            bnVar = new bn(l.longValue(), 1.0f, fontMetricsInt);
        }
        bnVar.cacheType = qm.f();
        return bnVar;
    }

    public static void f(long j, int i, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        e Q = LaunchActivity.Q();
        if (Q == null || tL_premium_boostsStatus == null) {
            return;
        }
        bb6 bb6Var = new bb6(21, dlc.t0, Q.getResourceProvider(), Q.getContext(), Q);
        bb6Var.I2 = i;
        bb6Var.l1(tL_premium_boostsStatus, true);
        bb6Var.n1(j);
        bb6Var.H2 = new zd9(Q, j);
        bb6Var.show();
    }
}
