// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class jp8 {
    public static int a(k97 k97Var) {
        if (k97Var.D == 17) {
            TLRPC.Message message = k97Var.k;
            int i = k97Var.K1;
            TLRPC.MessageMedia o1 = k97.o1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(o1) : null);
            if (tL_messageMediaPoll != null) {
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                int i2 = poll.closed ? 8 : 0;
                if (poll.subscribers_only) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-(messageFwdHeader != null ? ai3.n(messageFwdHeader.from_id) : k97.B0(k97Var.k))));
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
                return !tL_messageMediaPoll.poll.countries_iso2.contains(qh7.s1(i).n4.b0.f) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, k97 k97Var) {
        if (k97Var.D == 17) {
            TLRPC.Message message = k97Var.k;
            int i2 = k97Var.K1;
            TLRPC.MessageMedia o1 = k97.o1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(o1) : null);
            if (tL_messageMediaPoll != null) {
                if (v1e.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = fg6.i0(2131750474, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return ul.U2(fg6.a0(null, null, z ? 2131746792 : 2131746789, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return ul.U2(fg6.a0(null, null, z ? 2131746791 : 2131746788, stringBuffer, f10.g(1, arrayList)));
                }
                if (v1e.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    return ul.U2(fg6.a0(null, null, 2131746793, ai3.t(qh7.s1(i2).M0(Long.valueOf(-(messageFwdHeader != null ? ai3.n(messageFwdHeader.from_id) : k97.B0(k97Var.k)))))));
                }
                if (v1e.a(i, 2)) {
                    return ul.U2(fg6.M0(2131746790, null));
                }
            }
        }
        return null;
    }
}
