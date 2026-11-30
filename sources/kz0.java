// default package

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kz0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r11v39, types: [int] */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v61 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int a;
        int a2;
        byte b = this.a;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((yz0) obj3).H;
                return Integer.compare(((vz0) arrayList.get(((Integer) obj).intValue())).b, ((vz0) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                vz1 vz1Var = (vz1) obj3;
                return Integer.compare(vz1Var.d((t57) obj), vz1Var.d((t57) obj2));
            case 2:
                ArrayList arrayList2 = ((k04) obj3).H0.e1;
                int indexOf = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf2 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return 0;
                }
                return indexOf - indexOf2;
            case 3:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((t94) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((t94) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 4:
                ao6 ao6Var = (ao6) obj3;
                a = ao6Var.a(obj2);
                a2 = ao6Var.a(obj);
                break;
            case 5:
                int[] iArr = (int[]) obj3;
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                int i2 = iArr[num.intValue()] < 0 ? Integer.MAX_VALUE : iArr[num.intValue()];
                if (iArr[num2.intValue()] >= 0) {
                    i = iArr[num2.intValue()];
                }
                return i2 != i ? Integer.compare(i2, i) : Integer.compare(num.intValue(), num2.intValue());
            case 6:
                float[] fArr = ((dwa) obj3).r;
                return Float.compare(fArr[((Integer) obj).intValue()], fArr[((Integer) obj2).intValue()]);
            case 7:
                StickersActivity stickersActivity = (StickersActivity) obj3;
                int indexOf3 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 8:
                s8b s8bVar = (s8b) obj3;
                int i3 = s8bVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = fg3.n(peerStories.peer);
                long n2 = fg3.n(peerStories2.peer);
                boolean L = s8bVar.L(n);
                boolean L2 = s8bVar.L(n2);
                boolean K = s8bVar.K(n);
                boolean K2 = s8bVar.K(n2);
                boolean G = s8bVar.G(n);
                boolean G2 = s8bVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = cec.C(n);
                boolean C2 = cec.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(n));
                ?? r11 = X1 == null ? 0 : X1.premium;
                TLRPC.User X12 = ce7.s1(i3).X1(Long.valueOf(n2));
                ?? r0 = X12 == null ? 0 : X12.premium;
                if (r11 == r0) {
                    return (peerStories2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) b00.g(1, peerStories2.stories)).date) - (peerStories.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) b00.g(1, peerStories.stories)).date);
                }
                return r0 - r11;
            case 9:
                plb plbVar = (plb) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b2 = plbVar.b(pagetablecell);
                int b3 = plbVar.b(pagetablecell2);
                return b2 != b3 ? Integer.compare(b2, b3) : Integer.compare(plbVar.a(pagetablecell), plbVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((vob) obj2);
                a2 = spannableStringBuilder.getSpanStart((vob) obj);
                break;
        }
        return a - a2;
    }
}
