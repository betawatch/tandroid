// default package

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ sa(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int lambda$initCamera$0;
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                return (int) (((db) obj2).c - ((db) obj).c);
            case 1:
                return (int) (((db) obj2).c - ((db) obj).c);
            case 2:
                dl dlVar = (dl) obj;
                dl dlVar2 = (dl) obj2;
                int i5 = dlVar.b;
                int i6 = dlVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = dlVar.c) < (i2 = dlVar2.c)) {
                        return 1;
                    }
                    if (i <= i2) {
                        return 0;
                    }
                }
                return -1;
            case 3:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 4:
                long j = ((c70) obj2).e;
                long j2 = ((c70) obj).e;
                if (j > j2) {
                    return -1;
                }
                return j < j2 ? 1 : 0;
            case 5:
                return ((od0) obj2).b - ((od0) obj).b;
            case 6:
                return ((od0) obj2).b - ((od0) obj).b;
            case 7:
                return Integer.compare(((jq4) obj2).k, ((jq4) obj).k);
            case 8:
                hh0 hh0Var = (hh0) obj;
                hh0 hh0Var2 = (hh0) obj2;
                int compare = Integer.compare(hh0Var.c, hh0Var2.c);
                return compare == 0 ? hh0Var.b.compareTo(hh0Var2.b) : compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((g01) obj2).b, ((g01) obj).b);
            case 11:
                return Long.compare(((k61) obj).c, ((k61) obj2).c);
            case 12:
                long j3 = ((f71) obj2).c;
                long j4 = ((f71) obj).c;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 13:
                return Long.compare(((h71) obj2).g, ((h71) obj).g);
            case 14:
                long j5 = ((o71) obj2).c;
                long j6 = ((o71) obj).c;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 15:
                return Integer.compare(((x91) obj2).b, ((x91) obj).b);
            case 16:
                return Integer.compare(((x91) obj).c, ((x91) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((le1) obj2).b, ((le1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((z77) obj).e1() - ((z77) obj2).e1();
            case 21:
                return ((z77) obj2).e1() - ((z77) obj).e1();
            case 22:
                return ((z77) obj2).e1() - ((z77) obj).e1();
            case 23:
                return ((zc9) obj2).a.getTop() - ((zc9) obj).a.getTop();
            case 24:
                xc2 xc2Var = (xc2) obj;
                xc2 xc2Var2 = (xc2) obj2;
                float f = xc2Var.e;
                float f2 = xc2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = xc2Var.d) > (i4 = xc2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return gl.A(((TL_update.TL_updateGroupCallParticipants) obj).version, ((TL_update.TL_updateGroupCallParticipants) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int k0 = eh2.k0(tLObject);
                int k02 = eh2.k0(tLObject2);
                if (k0 > k02) {
                    return 1;
                }
                if (k0 < k02) {
                    return -1;
                }
                if ((tLObject instanceof TLRPC.ChannelParticipant) && (tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return (int) (z77.B1(((TLRPC.ChannelParticipant) tLObject).peer) - z77.B1(((TLRPC.ChannelParticipant) tLObject2).peer));
                }
                return 0;
            case 27:
                int k03 = eh2.k0((TLObject) obj);
                int k04 = eh2.k0((TLObject) obj2);
                if (k03 > k04) {
                    return 1;
                }
                return k03 < k04 ? -1 : 0;
            case 28:
                long j7 = ((TLRPC.TL_contact) obj).user_id;
                long j8 = ((TLRPC.TL_contact) obj2).user_id;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            default:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    }
}
