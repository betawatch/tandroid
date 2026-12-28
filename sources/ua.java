// default package

import java.io.File;
import java.util.Comparator;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.Size;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ua(byte b) {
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
                return (int) (((fb) obj2).c - ((fb) obj).c);
            case 1:
                return (int) (((fb) obj2).c - ((fb) obj).c);
            case 2:
                km kmVar = (km) obj;
                km kmVar2 = (km) obj2;
                int i5 = kmVar.b;
                int i6 = kmVar2.b;
                if (i5 >= i6) {
                    if (i5 > i6 || (i = kmVar.c) < (i2 = kmVar2.c)) {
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
                long j = ((u80) obj2).e;
                long j2 = ((u80) obj).e;
                if (j > j2) {
                    return -1;
                }
                return j < j2 ? 1 : 0;
            case 5:
                return ((df0) obj2).b - ((df0) obj).b;
            case 6:
                return ((df0) obj2).b - ((df0) obj).b;
            case 7:
                return Integer.compare(((dt4) obj2).k, ((dt4) obj).k);
            case 8:
                wi0 wi0Var = (wi0) obj;
                wi0 wi0Var2 = (wi0) obj2;
                int compare = Integer.compare(wi0Var.c, wi0Var2.c);
                return compare == 0 ? wi0Var.b.compareTo(wi0Var2.b) : compare;
            case 9:
                return ((String) obj).compareTo((String) obj2);
            case 10:
                return Integer.compare(((l11) obj2).b, ((l11) obj).b);
            case 11:
                return Long.compare(((r71) obj).c, ((r71) obj2).c);
            case 12:
                long j3 = ((l81) obj2).c;
                long j4 = ((l81) obj).c;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 13:
                return Long.compare(((n81) obj2).g, ((n81) obj).g);
            case 14:
                long j5 = ((v81) obj2).c;
                long j6 = ((v81) obj).c;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 15:
                return Integer.compare(((ab1) obj2).b, ((ab1) obj).b);
            case 16:
                return Integer.compare(((ab1) obj).c, ((ab1) obj2).c);
            case 17:
                lambda$initCamera$0 = CameraController.lambda$initCamera$0((Size) obj, (Size) obj2);
                return lambda$initCamera$0;
            case 18:
                return Integer.compare(((mf1) obj2).b, ((mf1) obj).b);
            case 19:
                return ((Integer) obj2).compareTo((Integer) obj);
            case 20:
                return ((xa7) obj).j1() - ((xa7) obj2).j1();
            case 21:
                return ((xa7) obj2).j1() - ((xa7) obj).j1();
            case 22:
                return ((xa7) obj2).j1() - ((xa7) obj).j1();
            case 23:
                return ((kg9) obj2).a.getTop() - ((kg9) obj).a.getTop();
            case 24:
                md2 md2Var = (md2) obj;
                md2 md2Var2 = (md2) obj2;
                float f = md2Var.e;
                float f2 = md2Var2.e;
                if (f <= f2) {
                    if (f < f2 || (i3 = md2Var.d) > (i4 = md2Var2.d)) {
                        return 1;
                    }
                    if (i3 >= i4) {
                        return 0;
                    }
                }
                return -1;
            case 25:
                return nm.A(((mvc) obj).version, ((mvc) obj2).version);
            case 26:
                TLObject tLObject = (TLObject) obj;
                TLObject tLObject2 = (TLObject) obj2;
                int s0 = uh2.s0(tLObject);
                int s02 = uh2.s0(tLObject2);
                if (s0 > s02) {
                    return 1;
                }
                if (s0 < s02) {
                    return -1;
                }
                if ((tLObject instanceof TLRPC.ChannelParticipant) && (tLObject2 instanceof TLRPC.ChannelParticipant)) {
                    return (int) (xa7.G1(((TLRPC.ChannelParticipant) tLObject).peer) - xa7.G1(((TLRPC.ChannelParticipant) tLObject2).peer));
                }
                return 0;
            case 27:
                int s03 = uh2.s0((TLObject) obj);
                int s04 = uh2.s0((TLObject) obj2);
                if (s03 > s04) {
                    return 1;
                }
                return s03 < s04 ? -1 : 0;
            case 28:
                long j7 = ((rxb) obj).user_id;
                long j8 = ((rxb) obj2).user_id;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            default:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    }
}
