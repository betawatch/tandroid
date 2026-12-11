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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s01 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s01(Object obj, byte b) {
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
                ArrayList arrayList = ((g11) obj3).H;
                return Integer.compare(((d11) arrayList.get(((Integer) obj).intValue())).b, ((d11) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                z02 z02Var = (z02) obj3;
                return Integer.compare(z02Var.d((x97) obj), z02Var.d((x97) obj2));
            case 2:
                List list = (List) obj3;
                sw4 sw4Var = (sw4) obj;
                sw4 sw4Var2 = (sw4) obj2;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (sw4Var.b == 0) {
                    break;
                } else if (sw4Var2.b == 0) {
                    return 1;
                }
                int indexOf = list.indexOf(sw4Var);
                int indexOf2 = list.indexOf(sw4Var2);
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
                uo3[] uo3VarArr = DictationAsr.a;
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
                ArrayList arrayList2 = ((l24) obj3).H0.e1;
                int indexOf3 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 5:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((rb4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((rb4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 6:
                qs6 qs6Var = (qs6) obj3;
                a = qs6Var.a(obj2);
                a2 = qs6Var.a(obj);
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
                float[] fArr = ((v1b) obj3).r;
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
                meb mebVar = (meb) obj3;
                int i4 = mebVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = fi3.n(peerStories.peer);
                long n2 = fi3.n(peerStories2.peer);
                boolean L = mebVar.L(n);
                boolean L2 = mebVar.L(n2);
                boolean K = mebVar.K(n);
                boolean K2 = mebVar.K(n2);
                boolean G = mebVar.G(n);
                boolean G2 = mebVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = rjc.C(n);
                boolean C2 = rjc.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                TLRPC.User X1 = li7.s1(i4).X1(Long.valueOf(n));
                ?? r12 = X1 == null ? 0 : X1.premium;
                TLRPC.User X12 = li7.s1(i4).X1(Long.valueOf(n2));
                ?? r0 = X12 == null ? 0 : X12.premium;
                if (r12 == r0) {
                    return (peerStories2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) j10.g(1, peerStories2.stories)).date) - (peerStories.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) j10.g(1, peerStories.stories)).date);
                }
                return r0 - r12;
            case 11:
                krb krbVar = (krb) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b2 = krbVar.b(pagetablecell);
                int b3 = krbVar.b(pagetablecell2);
                return b2 != b3 ? Integer.compare(b2, b3) : Integer.compare(krbVar.a(pagetablecell), krbVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((qub) obj2);
                a2 = spannableStringBuilder.getSpanStart((qub) obj);
                break;
        }
        return a - a2;
    }
}
