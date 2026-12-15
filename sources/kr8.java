// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class kr8 {
    public static int a(db7 db7Var) {
        if (db7Var.D == 17) {
            TLRPC.Message message = db7Var.k;
            int i = db7Var.K1;
            TLRPC.MessageMedia o1 = db7.o1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(o1) : null);
            if (tL_messageMediaPoll != null) {
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                int i2 = poll.closed ? 8 : 0;
                if (poll.subscribers_only) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-(messageFwdHeader != null ? si3.n(messageFwdHeader.from_id) : db7.B0(db7Var.k))));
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
                return !tL_messageMediaPoll.poll.countries_iso2.contains(oj7.s1(i).n4.b0.f) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, db7 db7Var) {
        if (db7Var.D == 17) {
            TLRPC.Message message = db7Var.k;
            int i2 = db7Var.K1;
            TLRPC.MessageMedia o1 = db7.o1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(o1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(o1) : null);
            if (tL_messageMediaPoll != null) {
                if (n4e.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = ki6.i0(2131750475, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return bm.V2(ki6.a0(null, null, z ? 2131746759 : 2131746756, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return bm.V2(ki6.a0(null, null, z ? 2131746758 : 2131746755, stringBuffer, o40.h(1, arrayList)));
                }
                if (n4e.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    return bm.V2(ki6.a0(null, null, 2131746760, si3.t(oj7.s1(i2).M0(Long.valueOf(-(messageFwdHeader != null ? si3.n(messageFwdHeader.from_id) : db7.B0(db7Var.k)))))));
                }
                if (n4e.a(i, 2)) {
                    return bm.V2(ki6.M0(2131746757, null));
                }
            }
        }
        return null;
    }
}
