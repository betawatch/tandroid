// default package

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b21 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b21(Object obj, byte b) {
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
                ArrayList arrayList = ((p21) obj3).H;
                return Integer.compare(((m21) arrayList.get(((Integer) obj).intValue())).b, ((m21) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                q22 q22Var = (q22) obj3;
                return Integer.compare(q22Var.d((ch7) obj), q22Var.d((ch7) obj2));
            case 2:
                List list = (List) obj3;
                k25 k25Var = (k25) obj;
                k25 k25Var2 = (k25) obj2;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (k25Var.b != 0) {
                    break;
                } else if (k25Var2.b != 0) {
                    return -1;
                }
                int indexOf = list.indexOf(k25Var);
                int indexOf2 = list.indexOf(k25Var2);
                if (indexOf <= indexOf2) {
                    return indexOf >= indexOf2 ? 0 : -1;
                }
                return 1;
            case 3:
                String[] strArr = (String[]) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                xs3[] xs3VarArr = DictationAsr.a;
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
                ArrayList arrayList2 = ((w64) obj3).K0.h1;
                int indexOf3 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 5:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((rg4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((rg4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 6:
                c65 c65Var = (c65) obj3;
                y55 y55Var = (y55) obj;
                y55 y55Var2 = (y55) obj2;
                double d = y55Var.i;
                int i3 = d >= 0.0d ? 1 : 0;
                double d2 = y55Var2.i;
                return i3 != (d2 >= 0.0d ? 1 : 0) ? i3 == 0 ? 1 : -1 : i3 == 0 ? Integer.compare(y55Var.j, y55Var2.j) : c65Var.v1 ? Double.compare(d2, d) : Double.compare(d, d2);
            case 7:
                a07 a07Var = (a07) obj3;
                a = a07Var.a(obj2);
                a2 = a07Var.a(obj);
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
                float[] fArr = ((acb) obj3).r;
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
                nob nobVar = (nob) obj3;
                int i5 = nobVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = cm3.n(peerStories.peer);
                long n2 = cm3.n(peerStories2.peer);
                boolean L = nobVar.L(n);
                boolean L2 = nobVar.L(n2);
                boolean K = nobVar.K(n);
                boolean K2 = nobVar.K(n2);
                boolean G = nobVar.G(n);
                boolean G2 = nobVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = nee.C(n);
                boolean C2 = nee.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                TLRPC.User b2 = wp7.w1(i5).b2(Long.valueOf(n));
                ?? r12 = b2 == null ? 0 : b2.premium;
                TLRPC.User b22 = wp7.w1(i5).b2(Long.valueOf(n2));
                ?? r0 = b22 == null ? 0 : b22.premium;
                if (r12 == r0) {
                    return (peerStories2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) w50.g(1, peerStories2.stories)).date) - (peerStories.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) w50.g(1, peerStories.stories)).date);
                }
                return r0 - r12;
            case 12:
                hld hldVar = (hld) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b3 = hldVar.b(pagetablecell);
                int b4 = hldVar.b(pagetablecell2);
                return b3 != b4 ? Integer.compare(b3, b4) : Integer.compare(hldVar.a(pagetablecell), hldVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((mod) obj2);
                a2 = spannableStringBuilder.getSpanStart((mod) obj);
                break;
        }
        return a - a2;
    }
}
