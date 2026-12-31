// default package

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q01 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q01(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01f2, code lost:
    
        if (r14.b != 0) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r12v46, types: [int] */
    /* JADX WARN: Type inference failed for: r12v57 */
    /* JADX WARN: Type inference failed for: r12v68 */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int a;
        int a2;
        byte b = this.a;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((e11) obj3).H;
                return Integer.compare(((b11) arrayList.get(((Integer) obj).intValue())).b, ((b11) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                tz1 tz1Var = (tz1) obj3;
                return Integer.compare(tz1Var.d((u77) obj), tz1Var.d((u77) obj2));
            case 2:
                List list = (List) obj3;
                wv4 wv4Var = (wv4) obj;
                wv4 wv4Var2 = (wv4) obj2;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (wv4Var.b != 0) {
                    break;
                } else if (wv4Var2.b != 0) {
                    return -1;
                }
                int indexOf = list.indexOf(wv4Var);
                int indexOf2 = list.indexOf(wv4Var2);
                if (indexOf <= indexOf2) {
                    return indexOf >= indexOf2 ? 0 : -1;
                }
                return 1;
            case 3:
                String[] strArr = (String[]) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                io3[] io3VarArr = DictationAsr.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= strArr.length) {
                        i2 = strArr.length;
                    } else if (!strArr[i2].equalsIgnoreCase(str)) {
                        i2++;
                    }
                }
                while (true) {
                    if (r4 >= strArr.length) {
                        r4 = strArr.length;
                    } else if (!strArr[r4].equalsIgnoreCase(str2)) {
                        r4++;
                    }
                }
                return Integer.compare(i2, r4);
            case 4:
                ArrayList arrayList2 = ((v14) obj3).K0.h1;
                int indexOf3 = arrayList2.indexOf((dpd) obj);
                int indexOf4 = arrayList2.indexOf((dpd) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 5:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((za4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((za4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 6:
                nz4 nz4Var = (nz4) obj3;
                kz4 kz4Var = (kz4) obj;
                kz4 kz4Var2 = (kz4) obj2;
                double d = kz4Var.i;
                int i3 = d >= 0.0d ? 1 : 0;
                double d2 = kz4Var2.i;
                return i3 != (d2 >= 0.0d ? 1 : 0) ? i3 == 0 ? 1 : -1 : i3 == 0 ? Integer.compare(kz4Var.j, kz4Var2.j) : nz4Var.v1 ? Double.compare(d2, d) : Double.compare(d, d2);
            case 7:
                ar6 ar6Var = (ar6) obj3;
                a = ar6Var.a(obj2);
                a2 = ar6Var.a(obj);
                break;
            case 8:
                int[] iArr = (int[]) obj3;
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                int i4 = iArr[num.intValue()] < 0 ? Integer.MAX_VALUE : iArr[num.intValue()];
                if (iArr[num2.intValue()] >= 0) {
                    i = iArr[num2.intValue()];
                }
                return i4 != i ? Integer.compare(i4, i) : Integer.compare(num.intValue(), num2.intValue());
            case 9:
                float[] fArr = ((uwa) obj3).r;
                return Float.compare(fArr[((Integer) obj).intValue()], fArr[((Integer) obj2).intValue()]);
            case 10:
                StickersActivity stickersActivity = (StickersActivity) obj3;
                int indexOf5 = stickersActivity.d.indexOf((dpd) obj);
                int indexOf6 = stickersActivity.d.indexOf((dpd) obj2);
                if (indexOf5 < 0 || indexOf6 < 0) {
                    return 0;
                }
                return indexOf5 - indexOf6;
            case 11:
                t8b t8bVar = (t8b) obj3;
                int i5 = t8bVar.a;
                qnc qncVar = (qnc) obj;
                qnc qncVar2 = (qnc) obj2;
                long n = nth.n(qncVar.peer);
                long n2 = nth.n(qncVar2.peer);
                boolean L = t8bVar.L(n);
                boolean L2 = t8bVar.L(n2);
                boolean K = t8bVar.K(n);
                boolean K2 = t8bVar.K(n2);
                boolean G = t8bVar.G(n);
                boolean G2 = t8bVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = iif.C(n);
                boolean C2 = iif.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                s8d b2 = gg7.w1(i5).b2(Long.valueOf(n));
                ?? r12 = b2 == null ? 0 : b2.premium;
                s8d b22 = gg7.w1(i5).b2(Long.valueOf(n2));
                ?? r0 = b22 == null ? 0 : b22.premium;
                if (r12 == r0) {
                    return (qncVar2.stories.isEmpty() ? 0 : ((e0d) c50.g(1, qncVar2.stories)).date) - (qncVar.stories.isEmpty() ? 0 : ((e0d) c50.g(1, qncVar.stories)).date);
                }
                return r0 - r12;
            case 12:
                gqe gqeVar = (gqe) obj3;
                kmc kmcVar = (kmc) obj;
                kmc kmcVar2 = (kmc) obj2;
                int b3 = gqeVar.b(kmcVar);
                int b4 = gqeVar.b(kmcVar2);
                return b3 != b4 ? Integer.compare(b3, b4) : Integer.compare(gqeVar.a(kmcVar), gqeVar.a(kmcVar2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((fte) obj2);
                a2 = spannableStringBuilder.getSpanStart((fte) obj);
                break;
        }
        return a - a2;
    }
}
