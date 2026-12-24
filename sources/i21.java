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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i21 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i21(Object obj, byte b) {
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
                ArrayList arrayList = ((w21) obj3).H;
                return Integer.compare(((t21) arrayList.get(((Integer) obj).intValue())).b, ((t21) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                y22 y22Var = (y22) obj3;
                return Integer.compare(y22Var.d((ai7) obj), y22Var.d((ai7) obj2));
            case 2:
                List list = (List) obj3;
                r25 r25Var = (r25) obj;
                r25 r25Var2 = (r25) obj2;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (r25Var.b == 0) {
                    break;
                } else if (r25Var2.b == 0) {
                    return 1;
                }
                int indexOf = list.indexOf(r25Var);
                int indexOf2 = list.indexOf(r25Var2);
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
                ft3[] ft3VarArr = DictationAsr.a;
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
                ArrayList arrayList2 = ((d74) obj3).K0.h1;
                int indexOf3 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 5:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((zg4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((zg4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 6:
                w07 w07Var = (w07) obj3;
                a = w07Var.a(obj2);
                a2 = w07Var.a(obj);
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
                float[] fArr = ((fdb) obj3).r;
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
                upb upbVar = (upb) obj3;
                int i4 = upbVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = km3.n(peerStories.peer);
                long n2 = km3.n(peerStories2.peer);
                boolean L = upbVar.L(n);
                boolean L2 = upbVar.L(n2);
                boolean K = upbVar.K(n);
                boolean K2 = upbVar.K(n2);
                boolean G = upbVar.G(n);
                boolean G2 = upbVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = uwc.C(n);
                boolean C2 = uwc.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                TLRPC.User a22 = pq7.v1(i4).a2(Long.valueOf(n));
                ?? r12 = a22 == null ? 0 : a22.premium;
                TLRPC.User a23 = pq7.v1(i4).a2(Long.valueOf(n2));
                ?? r0 = a23 == null ? 0 : a23.premium;
                if (r12 == r0) {
                    return (peerStories2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) y50.g(1, peerStories2.stories)).date) - (peerStories.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) y50.g(1, peerStories.stories)).date);
                }
                return r0 - r12;
            case 11:
                l3c l3cVar = (l3c) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b2 = l3cVar.b(pagetablecell);
                int b3 = l3cVar.b(pagetablecell2);
                return b2 != b3 ? Integer.compare(b2, b3) : Integer.compare(l3cVar.a(pagetablecell), l3cVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((r6c) obj2);
                a2 = spannableStringBuilder.getSpanStart((r6c) obj);
                break;
        }
        return a - a2;
    }
}
