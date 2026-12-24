// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class at8 {
    public static int a(fc7 fc7Var) {
        if (fc7Var.D == 17) {
            TLRPC.Message message = fc7Var.k;
            int i = fc7Var.K1;
            TLRPC.MessageMedia r1 = fc7.r1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1) : null);
            if (tL_messageMediaPoll != null) {
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                int i2 = poll.closed ? 8 : 0;
                if (poll.subscribers_only) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-(messageFwdHeader != null ? qi3.n(messageFwdHeader.from_id) : fc7.E0(fc7Var.k))));
                    if (M0 != null) {
                        if (M0.left || M0.kicked) {
                            i2 |= 1;
                        }
                        TLRPC.MessageFwdHeader messageFwdHeader2 = message.fwd_from;
                        if ((messageFwdHeader2 != null ? messageFwdHeader2.date : message.date) - M0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList == null || arrayList.isEmpty()) {
                    return i2;
                }
                return !tL_messageMediaPoll.poll.countries_iso2.contains(pk7.u1(i).n4.g0.f) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, fc7 fc7Var) {
        if (fc7Var.D == 17) {
            TLRPC.Message message = fc7Var.k;
            int i2 = fc7Var.K1;
            TLRPC.MessageMedia r1 = fc7.r1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1) : null);
            if (tL_messageMediaPoll != null) {
                if (q7e.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = wi6.i0(2131750472, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return bm.W2(wi6.a0(null, null, z ? 2131746709 : 2131746706, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return bm.W2(wi6.a0(null, null, z ? 2131746708 : 2131746705, stringBuffer, o40.h(1, arrayList)));
                }
                if (q7e.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    return bm.W2(wi6.a0(null, null, 2131746710, qi3.t(pk7.u1(i2).M0(Long.valueOf(-(messageFwdHeader != null ? qi3.n(messageFwdHeader.from_id) : fc7.E0(fc7Var.k)))))));
                }
                if (q7e.a(i, 2)) {
                    return bm.W2(wi6.M0(2131746707, null));
                }
            }
        }
        return null;
    }
}
