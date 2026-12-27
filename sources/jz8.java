// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class jz8 {
    public static int a(vh7 vh7Var) {
        if (vh7Var.D == 17) {
            TLRPC.Message message = vh7Var.k;
            int i = vh7Var.K1;
            TLRPC.MessageMedia r1 = vh7.r1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1) : null);
            if (tL_messageMediaPoll != null) {
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                int i2 = poll.closed ? 8 : 0;
                if (poll.subscribers_only) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-(messageFwdHeader != null ? dm3.n(messageFwdHeader.from_id) : vh7.E0(vh7Var.k))));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        TLRPC.MessageFwdHeader messageFwdHeader2 = message.fwd_from;
                        if ((messageFwdHeader2 != null ? messageFwdHeader2.date : message.date) - O0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList == null || arrayList.isEmpty()) {
                    return i2;
                }
                return !tL_messageMediaPoll.poll.countries_iso2.contains(kq7.w1(i).r4.g0.f) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, vh7 vh7Var) {
        if (vh7Var.D == 17) {
            TLRPC.Message message = vh7Var.k;
            int i2 = vh7Var.K1;
            TLRPC.MessageMedia r1 = vh7.r1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1) : null);
            if (tL_messageMediaPoll != null) {
                if (e1g.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = qo6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return an.X2(qo6.a0(null, null, z ? 2131746681 : 2131746678, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return an.X2(qo6.a0(null, null, z ? 2131746680 : 2131746677, stringBuffer, w50.g(1, arrayList)));
                }
                if (e1g.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    return an.X2(qo6.a0(null, null, 2131746682, dm3.t(kq7.w1(i2).O0(Long.valueOf(-(messageFwdHeader != null ? dm3.n(messageFwdHeader.from_id) : vh7.E0(vh7Var.k)))))));
                }
                if (e1g.a(i, 2)) {
                    return an.X2(qo6.M0(2131746679, null));
                }
            }
        }
        return null;
    }
}
