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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s01 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s01(Object obj, byte b) {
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
                ArrayList arrayList = ((g11) obj3).H;
                return Integer.compare(((d11) arrayList.get(((Integer) obj).intValue())).b, ((d11) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                c12 c12Var = (c12) obj3;
                return Integer.compare(c12Var.d((ka7) obj), c12Var.d((ka7) obj2));
            case 2:
                List list = (List) obj3;
                uw4 uw4Var = (uw4) obj;
                uw4 uw4Var2 = (uw4) obj2;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (uw4Var.b != 0) {
                    break;
                } else if (uw4Var2.b != 0) {
                    return -1;
                }
                int indexOf = list.indexOf(uw4Var);
                int indexOf2 = list.indexOf(uw4Var2);
                if (indexOf <= indexOf2) {
                    return indexOf >= indexOf2 ? 0 : -1;
                }
                return 1;
            case 3:
                String[] strArr = (String[]) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                vo3[] vo3VarArr = DictationAsr.a;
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
                ArrayList arrayList2 = ((n24) obj3).H0.e1;
                int indexOf3 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 5:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((sb4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((sb4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 6:
                g05 g05Var = (g05) obj3;
                c05 c05Var = (c05) obj;
                c05 c05Var2 = (c05) obj2;
                double d = c05Var.h;
                int i3 = d >= 0.0d ? 1 : 0;
                double d2 = c05Var2.h;
                return i3 != (d2 >= 0.0d ? 1 : 0) ? i3 == 0 ? 1 : -1 : i3 == 0 ? Integer.compare(c05Var.i, c05Var2.i) : g05Var.u1 ? Double.compare(d2, d) : Double.compare(d, d2);
            case 7:
                rs6 rs6Var = (rs6) obj3;
                a = rs6Var.a(obj2);
                a2 = rs6Var.a(obj);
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
                float[] fArr = ((a2b) obj3).r;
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
                reb rebVar = (reb) obj3;
                int i5 = rebVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = gi3.n(peerStories.peer);
                long n2 = gi3.n(peerStories2.peer);
                boolean L = rebVar.L(n);
                boolean L2 = rebVar.L(n2);
                boolean K = rebVar.K(n);
                boolean K2 = rebVar.K(n2);
                boolean G = rebVar.G(n);
                boolean G2 = rebVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = bkc.C(n);
                boolean C2 = bkc.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(n));
                ?? r12 = X1 == null ? 0 : X1.premium;
                TLRPC.User X12 = xi7.s1(i5).X1(Long.valueOf(n2));
                ?? r0 = X12 == null ? 0 : X12.premium;
                if (r12 == r0) {
                    return (peerStories2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) k10.g(1, peerStories2.stories)).date) - (peerStories.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) k10.g(1, peerStories.stories)).date);
                }
                return r0 - r12;
            case 12:
                orb orbVar = (orb) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b2 = orbVar.b(pagetablecell);
                int b3 = orbVar.b(pagetablecell2);
                return b2 != b3 ? Integer.compare(b2, b3) : Integer.compare(orbVar.a(pagetablecell), orbVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((uub) obj2);
                a2 = spannableStringBuilder.getSpanStart((uub) obj);
                break;
        }
        return a - a2;
    }
}
