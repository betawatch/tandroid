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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l01 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l01(Object obj, byte b) {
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
                ArrayList arrayList = ((z01) obj3).H;
                return Integer.compare(((w01) arrayList.get(((Integer) obj).intValue())).b, ((w01) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                gz1 gz1Var = (gz1) obj3;
                return Integer.compare(gz1Var.d((i57) obj), gz1Var.d((i57) obj2));
            case 2:
                List list = (List) obj3;
                cu4 cu4Var = (cu4) obj;
                cu4 cu4Var2 = (cu4) obj2;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (cu4Var.b != 0) {
                    break;
                } else if (cu4Var2.b != 0) {
                    return -1;
                }
                int indexOf = list.indexOf(cu4Var);
                int indexOf2 = list.indexOf(cu4Var2);
                if (indexOf <= indexOf2) {
                    return indexOf >= indexOf2 ? 0 : -1;
                }
                return 1;
            case 3:
                String[] strArr = (String[]) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                ym3[] ym3VarArr = DictationAsr.a;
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
                ArrayList arrayList2 = ((f04) obj3).K0.h1;
                int indexOf3 = arrayList2.indexOf((jpd) obj);
                int indexOf4 = arrayList2.indexOf((jpd) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 5:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((h94) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((h94) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 6:
                sx4 sx4Var = (sx4) obj3;
                px4 px4Var = (px4) obj;
                px4 px4Var2 = (px4) obj2;
                double d = px4Var.i;
                int i3 = d >= 0.0d ? 1 : 0;
                double d2 = px4Var2.i;
                return i3 != (d2 >= 0.0d ? 1 : 0) ? i3 == 0 ? 1 : -1 : i3 == 0 ? Integer.compare(px4Var.j, px4Var2.j) : sx4Var.v1 ? Double.compare(d2, d) : Double.compare(d, d2);
            case 7:
                uo6 uo6Var = (uo6) obj3;
                a = uo6Var.a(obj2);
                a2 = uo6Var.a(obj);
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
                float[] fArr = ((xra) obj3).r;
                return Float.compare(fArr[((Integer) obj).intValue()], fArr[((Integer) obj2).intValue()]);
            case 10:
                StickersActivity stickersActivity = (StickersActivity) obj3;
                int indexOf5 = stickersActivity.d.indexOf((jpd) obj);
                int indexOf6 = stickersActivity.d.indexOf((jpd) obj2);
                if (indexOf5 < 0 || indexOf6 < 0) {
                    return 0;
                }
                return indexOf5 - indexOf6;
            case 11:
                o3b o3bVar = (o3b) obj3;
                int i5 = o3bVar.a;
                nmc nmcVar = (nmc) obj;
                nmc nmcVar2 = (nmc) obj2;
                long n = pth.n(nmcVar.peer);
                long n2 = pth.n(nmcVar2.peer);
                boolean L = o3bVar.L(n);
                boolean L2 = o3bVar.L(n2);
                boolean K = o3bVar.K(n);
                boolean K2 = o3bVar.K(n2);
                boolean G = o3bVar.G(n);
                boolean G2 = o3bVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = hif.C(n);
                boolean C2 = hif.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                w8d b2 = rd7.w1(i5).b2(Long.valueOf(n));
                ?? r12 = b2 == null ? 0 : b2.premium;
                w8d b22 = rd7.w1(i5).b2(Long.valueOf(n2));
                ?? r0 = b22 == null ? 0 : b22.premium;
                if (r12 == r0) {
                    return (nmcVar2.stories.isEmpty() ? 0 : ((i0d) b50.g(1, nmcVar2.stories)).date) - (nmcVar.stories.isEmpty() ? 0 : ((i0d) b50.g(1, nmcVar.stories)).date);
                }
                return r0 - r12;
            case 12:
                lqe lqeVar = (lqe) obj3;
                dlc dlcVar = (dlc) obj;
                dlc dlcVar2 = (dlc) obj2;
                int b3 = lqeVar.b(dlcVar);
                int b4 = lqeVar.b(dlcVar2);
                return b3 != b4 ? Integer.compare(b3, b4) : Integer.compare(lqeVar.a(dlcVar), lqeVar.a(dlcVar2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((jte) obj2);
                a2 = spannableStringBuilder.getSpanStart((jte) obj);
                break;
        }
        return a - a2;
    }
}
