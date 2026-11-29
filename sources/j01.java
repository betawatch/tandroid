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
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j01 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j01(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0189, code lost:
    
        if (r14.b != 0) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r12v41, types: [int] */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v63 */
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
                ArrayList arrayList = ((x01) obj3).H;
                return Integer.compare(((u01) arrayList.get(((Integer) obj).intValue())).b, ((u01) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                r02 r02Var = (r02) obj3;
                return Integer.compare(r02Var.d((n67) obj), r02Var.d((n67) obj2));
            case 2:
                List list = (List) obj3;
                lu4 lu4Var = (lu4) obj;
                lu4 lu4Var2 = (lu4) obj2;
                boolean z = ChatAttachAlertPhotoLayout.x1;
                if (lu4Var.b == 0) {
                    break;
                } else if (lu4Var2.b == 0) {
                    return 1;
                }
                int indexOf = list.indexOf(lu4Var);
                int indexOf2 = list.indexOf(lu4Var2);
                if (indexOf > indexOf2) {
                    return 1;
                }
                if (indexOf >= indexOf2) {
                    return 0;
                }
                return -1;
            case 3:
                ArrayList arrayList2 = ((g14) obj3).H0.e1;
                int indexOf3 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 4:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((na4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((na4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 5:
                uo6 uo6Var = (uo6) obj3;
                a = uo6Var.a(obj2);
                a2 = uo6Var.a(obj);
                break;
            case 6:
                int[] iArr = (int[]) obj3;
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                int i2 = iArr[num.intValue()] < 0 ? Integer.MAX_VALUE : iArr[num.intValue()];
                if (iArr[num2.intValue()] >= 0) {
                    i = iArr[num2.intValue()];
                }
                return i2 != i ? Integer.compare(i2, i) : Integer.compare(num.intValue(), num2.intValue());
            case 7:
                float[] fArr = ((lwa) obj3).r;
                return Float.compare(fArr[((Integer) obj).intValue()], fArr[((Integer) obj2).intValue()]);
            case 8:
                StickersActivity stickersActivity = (StickersActivity) obj3;
                int indexOf5 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf6 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf5 < 0 || indexOf6 < 0) {
                    return 0;
                }
                return indexOf5 - indexOf6;
            case 9:
                z8b z8bVar = (z8b) obj3;
                int i3 = z8bVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = fh3.n(peerStories.peer);
                long n2 = fh3.n(peerStories2.peer);
                boolean L = z8bVar.L(n);
                boolean L2 = z8bVar.L(n2);
                boolean K = z8bVar.K(n);
                boolean K2 = z8bVar.K(n2);
                boolean G = z8bVar.G(n);
                boolean G2 = z8bVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = nec.C(n);
                boolean C2 = nec.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(n));
                ?? r12 = Y1 == null ? 0 : Y1.premium;
                TLRPC.User Y12 = ye7.t1(i3).Y1(Long.valueOf(n2));
                ?? r0 = Y12 == null ? 0 : Y12.premium;
                if (r12 == r0) {
                    return (peerStories2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) b10.g(1, peerStories2.stories)).date) - (peerStories.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) b10.g(1, peerStories.stories)).date);
                }
                return r0 - r12;
            case 10:
                amb ambVar = (amb) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b2 = ambVar.b(pagetablecell);
                int b3 = ambVar.b(pagetablecell2);
                return b2 != b3 ? Integer.compare(b2, b3) : Integer.compare(ambVar.a(pagetablecell), ambVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((hpb) obj2);
                a2 = spannableStringBuilder.getSpanStart((hpb) obj);
                break;
        }
        return a - a2;
    }
}
