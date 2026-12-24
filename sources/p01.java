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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p01 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p01(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b5, code lost:
    
        if (r14.b != 0) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r12v43, types: [int] */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v65 */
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
                ArrayList arrayList = ((d11) obj3).H;
                return Integer.compare(((a11) arrayList.get(((Integer) obj).intValue())).b, ((a11) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                s02 s02Var = (s02) obj3;
                return Integer.compare(s02Var.d((ac7) obj), s02Var.d((ac7) obj2));
            case 2:
                List list = (List) obj3;
                px4 px4Var = (px4) obj;
                px4 px4Var2 = (px4) obj2;
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (px4Var.b == 0) {
                    break;
                } else if (px4Var2.b == 0) {
                    return 1;
                }
                int indexOf = list.indexOf(px4Var);
                int indexOf2 = list.indexOf(px4Var2);
                if (indexOf > indexOf2) {
                    return 1;
                }
                if (indexOf >= indexOf2) {
                    return 0;
                }
                return -1;
            case 3:
                String[] strArr = (String[]) obj3;
                String str = (String) obj;
                String str2 = (String) obj2;
                np3[] np3VarArr = DictationAsr.a;
                int i2 = 0;
                while (true) {
                    if (i2 >= strArr.length) {
                        i2 = strArr.length;
                    } else if (!strArr[i2].equalsIgnoreCase(str)) {
                        i2++;
                    }
                }
                while (true) {
                    if (r3 >= strArr.length) {
                        r3 = strArr.length;
                    } else if (!strArr[r3].equalsIgnoreCase(str2)) {
                        r3++;
                    }
                }
                return Integer.compare(i2, r3);
            case 4:
                ArrayList arrayList2 = ((b34) obj3).H0.e1;
                int indexOf3 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 5:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((fc4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((fc4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 6:
                ru6 ru6Var = (ru6) obj3;
                a = ru6Var.a(obj2);
                a2 = ru6Var.a(obj);
                break;
            case 7:
                int[] iArr = (int[]) obj3;
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                int i3 = iArr[num.intValue()] < 0 ? Integer.MAX_VALUE : iArr[num.intValue()];
                if (iArr[num2.intValue()] >= 0) {
                    i = iArr[num2.intValue()];
                }
                return i3 != i ? Integer.compare(i3, i) : Integer.compare(num.intValue(), num2.intValue());
            case 8:
                float[] fArr = ((h5b) obj3).r;
                return Float.compare(fArr[((Integer) obj).intValue()], fArr[((Integer) obj2).intValue()]);
            case 9:
                StickersActivity stickersActivity = (StickersActivity) obj3;
                int indexOf5 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf6 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf5 < 0 || indexOf6 < 0) {
                    return 0;
                }
                return indexOf5 - indexOf6;
            case 10:
                yhb yhbVar = (yhb) obj3;
                int i4 = yhbVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = qi3.n(peerStories.peer);
                long n2 = qi3.n(peerStories2.peer);
                boolean L = yhbVar.L(n);
                boolean L2 = yhbVar.L(n2);
                boolean K = yhbVar.K(n);
                boolean K2 = yhbVar.K(n2);
                boolean G = yhbVar.G(n);
                boolean G2 = yhbVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = moc.C(n);
                boolean C2 = moc.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                TLRPC.User Z1 = pk7.u1(i4).Z1(Long.valueOf(n));
                ?? r12 = Z1 == null ? 0 : Z1.premium;
                TLRPC.User Z12 = pk7.u1(i4).Z1(Long.valueOf(n2));
                ?? r0 = Z12 == null ? 0 : Z12.premium;
                if (r12 == r0) {
                    return (peerStories2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) o40.h(1, peerStories2.stories)).date) - (peerStories.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) o40.h(1, peerStories.stories)).date);
                }
                return r0 - r12;
            case 11:
                pvb pvbVar = (pvb) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b2 = pvbVar.b(pagetablecell);
                int b3 = pvbVar.b(pagetablecell2);
                return b2 != b3 ? Integer.compare(b2, b3) : Integer.compare(pvbVar.a(pagetablecell), pvbVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((vyb) obj2);
                a2 = spannableStringBuilder.getSpanStart((vyb) obj);
                break;
        }
        return a - a2;
    }
}
