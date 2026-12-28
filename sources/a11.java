// default package

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a11 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a11(Object obj, byte b) {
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
                ArrayList arrayList = ((o11) obj3).H;
                return Integer.compare(((l11) arrayList.get(((Integer) obj).intValue())).b, ((l11) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                w02 w02Var = (w02) obj3;
                return Integer.compare(w02Var.d((ra7) obj), w02Var.d((ra7) obj2));
            case 2:
                List list = (List) obj3;
                ly4 ly4Var = (ly4) obj;
                ly4 ly4Var2 = (ly4) obj2;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (ly4Var.b != 0) {
                    break;
                } else if (ly4Var2.b != 0) {
                    return -1;
                }
                int indexOf = list.indexOf(ly4Var);
                int indexOf2 = list.indexOf(ly4Var2);
                if (indexOf <= indexOf2) {
                    return indexOf >= indexOf2 ? 0 : -1;
                }
                return 1;
            case 3:
                String[] strArr = (String[]) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                xp3[] xp3VarArr = DictationAsr.a;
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
                ArrayList arrayList2 = ((o34) obj3).K0.h1;
                int indexOf3 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 5:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((zc4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((zc4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 6:
                b25 b25Var = (b25) obj3;
                y15 y15Var = (y15) obj;
                y15 y15Var2 = (y15) obj2;
                double d = y15Var.i;
                int i3 = d >= 0.0d ? 1 : 0;
                double d2 = y15Var2.i;
                return i3 != (d2 >= 0.0d ? 1 : 0) ? i3 == 0 ? 1 : -1 : i3 == 0 ? Integer.compare(y15Var.j, y15Var2.j) : b25Var.v1 ? Double.compare(d2, d) : Double.compare(d, d2);
            case 7:
                qt6 qt6Var = (qt6) obj3;
                a = qt6Var.a(obj2);
                a2 = qt6Var.a(obj);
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
                float[] fArr = ((v1b) obj3).r;
                return Float.compare(fArr[((Integer) obj).intValue()], fArr[((Integer) obj2).intValue()]);
            case 10:
                StickersActivity stickersActivity = (StickersActivity) obj3;
                int indexOf5 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf6 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf5 < 0 || indexOf6 < 0) {
                    return 0;
                }
                return indexOf5 - indexOf6;
            case 11:
                deb debVar = (deb) obj3;
                int i5 = debVar.a;
                nic nicVar = (nic) obj;
                nic nicVar2 = (nic) obj2;
                long n = fj3.n(nicVar.peer);
                long n2 = fj3.n(nicVar2.peer);
                boolean L = debVar.L(n);
                boolean L2 = debVar.L(n2);
                boolean K = debVar.K(n);
                boolean K2 = debVar.K(n2);
                boolean G = debVar.G(n);
                boolean G2 = debVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = n6f.C(n);
                boolean C2 = n6f.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                qzc b2 = gj7.w1(i5).b2(Long.valueOf(n));
                ?? r12 = b2 == null ? 0 : b2.premium;
                qzc b22 = gj7.w1(i5).b2(Long.valueOf(n2));
                ?? r0 = b22 == null ? 0 : b22.premium;
                if (r12 == r0) {
                    return (nicVar2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) h50.g(1, nicVar2.stories)).date) - (nicVar.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) h50.g(1, nicVar.stories)).date);
                }
                return r0 - r12;
            case 12:
                hee heeVar = (hee) obj3;
                qhc qhcVar = (qhc) obj;
                qhc qhcVar2 = (qhc) obj2;
                int b3 = heeVar.b(qhcVar);
                int b4 = heeVar.b(qhcVar2);
                return b3 != b4 ? Integer.compare(b3, b4) : Integer.compare(heeVar.a(qhcVar), heeVar.a(qhcVar2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((hhe) obj2);
                a2 = spannableStringBuilder.getSpanStart((hhe) obj);
                break;
        }
        return a - a2;
    }
}
