// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class oz8 {
    public static int a(fi7 fi7Var) {
        if (fi7Var.D == 17) {
            TLRPC.Message message = fi7Var.k;
            int i = fi7Var.K1;
            TLRPC.MessageMedia r1 = fi7.r1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1) : null);
            if (tL_messageMediaPoll != null) {
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                int i2 = poll.closed ? 8 : 0;
                if (poll.subscribers_only) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-(messageFwdHeader != null ? km3.n(messageFwdHeader.from_id) : fi7.E0(fi7Var.k))));
                    if (N0 != null) {
                        if (N0.left || N0.kicked) {
                            i2 |= 1;
                        }
                        TLRPC.MessageFwdHeader messageFwdHeader2 = message.fwd_from;
                        if ((messageFwdHeader2 != null ? messageFwdHeader2.date : message.date) - N0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList == null || arrayList.isEmpty()) {
                    return i2;
                }
                return !tL_messageMediaPoll.poll.countries_iso2.contains(pq7.v1(i).r4.g0.f) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, fi7 fi7Var) {
        if (fi7Var.D == 17) {
            TLRPC.Message message = fi7Var.k;
            int i2 = fi7Var.K1;
            TLRPC.MessageMedia r1 = fi7.r1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1) : null);
            if (tL_messageMediaPoll != null) {
                if (the.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = xo6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return cn.W2(xo6.a0(null, null, z ? 2131746678 : 2131746675, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return cn.W2(xo6.a0(null, null, z ? 2131746677 : 2131746674, stringBuffer, y50.g(1, arrayList)));
                }
                if (the.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    return cn.W2(xo6.a0(null, null, 2131746679, km3.t(pq7.v1(i2).N0(Long.valueOf(-(messageFwdHeader != null ? km3.n(messageFwdHeader.from_id) : fi7.E0(fi7Var.k)))))));
                }
                if (the.a(i, 2)) {
                    return cn.W2(xo6.M0(2131746676, null));
                }
            }
        }
        return null;
    }
}
