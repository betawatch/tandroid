// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class oq8 {
    public static int a(pa7 pa7Var) {
        if (pa7Var.D == 17) {
            TLRPC.Message message = pa7Var.k;
            int i = pa7Var.K1;
            TLRPC.MessageMedia o1 = pa7.o1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(o1) : null);
            if (tL_messageMediaPoll != null) {
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                int i2 = poll.closed ? 8 : 0;
                if (poll.subscribers_only) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-(messageFwdHeader != null ? gi3.n(messageFwdHeader.from_id) : pa7.B0(pa7Var.k))));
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
                return !tL_messageMediaPoll.poll.countries_iso2.contains(xi7.s1(i).n4.b0.f) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, pa7 pa7Var) {
        if (pa7Var.D == 17) {
            TLRPC.Message message = pa7Var.k;
            int i2 = pa7Var.K1;
            TLRPC.MessageMedia o1 = pa7.o1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(o1) : null);
            if (tL_messageMediaPoll != null) {
                if (o2e.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = kh6.i0(2131750474, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return bm.V2(kh6.a0(null, null, z ? 2131746783 : 2131746780, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return bm.V2(kh6.a0(null, null, z ? 2131746782 : 2131746779, stringBuffer, k10.g(1, arrayList)));
                }
                if (o2e.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    return bm.V2(kh6.a0(null, null, 2131746784, gi3.t(xi7.s1(i2).M0(Long.valueOf(-(messageFwdHeader != null ? gi3.n(messageFwdHeader.from_id) : pa7.B0(pa7Var.k)))))));
                }
                if (o2e.a(i, 2)) {
                    return bm.V2(kh6.M0(2131746781, null));
                }
            }
        }
        return null;
    }
}
