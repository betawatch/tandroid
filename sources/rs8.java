// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class rs8 {
    public static int a(dc7 dc7Var) {
        if (dc7Var.D == 17) {
            TLRPC.Message message = dc7Var.k;
            int i = dc7Var.K1;
            TLRPC.MessageMedia s1 = dc7.s1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(s1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(s1) : null);
            if (tL_messageMediaPoll != null) {
                gmc gmcVar = tL_messageMediaPoll.poll;
                int i2 = gmcVar.closed ? 8 : 0;
                if (gmcVar.subscribers_only) {
                    zhc zhcVar = message.fwd_from;
                    bxb O0 = mk7.w1(i).O0(Long.valueOf(-(zhcVar != null ? gj3.n(zhcVar.from_id) : dc7.E0(dc7Var.k))));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        zhc zhcVar2 = message.fwd_from;
                        if ((zhcVar2 != null ? zhcVar2.date : message.date) - O0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList == null || arrayList.isEmpty()) {
                    return i2;
                }
                return !tL_messageMediaPoll.poll.countries_iso2.contains((String) mk7.w1(i).r4.g0.g) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, dc7 dc7Var) {
        if (dc7Var.D == 17) {
            TLRPC.Message message = dc7Var.k;
            int i2 = dc7Var.K1;
            TLRPC.MessageMedia s1 = dc7.s1(message);
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) (TLRPC.TL_messageMediaPoll.class.isInstance(s1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(s1) : null);
            if (tL_messageMediaPoll != null) {
                if (uvg.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = fj6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return nm.X2(fj6.a0(null, null, z ? 2131746648 : 2131746645, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return nm.X2(fj6.a0(null, null, z ? 2131746647 : 2131746644, stringBuffer, h50.g(1, arrayList)));
                }
                if (uvg.a(i, 1)) {
                    zhc zhcVar = message.fwd_from;
                    return nm.X2(fj6.a0(null, null, 2131746649, gj3.t(mk7.w1(i2).O0(Long.valueOf(-(zhcVar != null ? gj3.n(zhcVar.from_id) : dc7.E0(dc7Var.k)))))));
                }
                if (uvg.a(i, 2)) {
                    return nm.X2(fj6.M0(2131746646, null));
                }
            }
        }
        return null;
    }
}
