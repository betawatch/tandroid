// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class b7i {
    public static int a(n57 n57Var) {
        if (n57Var.D == 17) {
            a9c a9cVar = n57Var.k;
            int i = n57Var.K1;
            fec s1 = n57.s1(a9cVar);
            bfc bfcVar = (bfc) (bfc.class.isInstance(s1) ? (fec) bfc.class.cast(s1) : null);
            if (bfcVar != null) {
                aoc aocVar = bfcVar.poll;
                int i2 = aocVar.closed ? 8 : 0;
                if (aocVar.subscribers_only) {
                    cec cecVar = a9cVar.fwd_from;
                    jlb O0 = rd7.w1(i).O0(Long.valueOf(-(cecVar != null ? pth.n(cecVar.from_id) : n57.E0(n57Var.k))));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        cec cecVar2 = a9cVar.fwd_from;
                        if ((cecVar2 != null ? cecVar2.date : a9cVar.date) - O0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = bfcVar.poll.countries_iso2;
                if (arrayList == null || arrayList.isEmpty()) {
                    return i2;
                }
                return !bfcVar.poll.countries_iso2.contains((String) rd7.w1(i).r4.g0.g) ? i2 | 4 : i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, n57 n57Var) {
        if (n57Var.D == 17) {
            a9c a9cVar = n57Var.k;
            int i2 = n57Var.K1;
            fec s1 = n57.s1(a9cVar);
            bfc bfcVar = (bfc) (bfc.class.isInstance(s1) ? (fec) bfc.class.cast(s1) : null);
            if (bfcVar != null) {
                if (h3h.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(bfcVar.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = bfcVar.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String str = arrayList2.get(i3);
                        i3++;
                        String str2 = str;
                        String i0 = md6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = bfcVar.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        return pm.X2(md6.a0(null, null, z ? 2131746648 : 2131746645, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i4 = 0; i4 < arrayList.size() - 1; i4++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i4));
                    }
                    return pm.X2(md6.a0(null, null, z ? 2131746647 : 2131746644, stringBuffer, b50.g(1, arrayList)));
                }
                if (h3h.a(i, 1)) {
                    cec cecVar = a9cVar.fwd_from;
                    return pm.X2(md6.a0(null, null, 2131746649, pth.t(rd7.w1(i2).O0(Long.valueOf(-(cecVar != null ? pth.n(cecVar.from_id) : n57.E0(n57Var.k)))))));
                }
                if (h3h.a(i, 2)) {
                    return pm.X2(md6.M0(2131746646, null));
                }
            }
        }
        return null;
    }
}
