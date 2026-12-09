// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g07 implements Comparator {
    public static final g07 b = new g07(0);
    public static final g07 c = new g07(1);
    public static final g07 d = new g07(2);
    public static final /* synthetic */ g07 e = new g07(3);
    public static final /* synthetic */ g07 f = new g07(12);
    public static final /* synthetic */ g07 h = new g07(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ g07(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c6, code lost:
    
        if (r5 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cf, code lost:
    
        if (r5 != false) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((b27) obj).d.compareToIgnoreCase(((b27) obj2).d);
            case 1:
                return ((b27) obj).d.compareToIgnoreCase(((b27) obj2).d);
            case 2:
                return ((b27) obj).d.compareToIgnoreCase(((b27) obj2).d);
            case 3:
                ((rhd) obj2).getClass();
                ((rhd) obj).getClass();
                return 0;
            case 4:
                return ((zn2) obj2).b() - ((zn2) obj).b();
            case 5:
                vq3 vq3Var = (vq3) obj;
                vq3 vq3Var2 = (vq3) obj2;
                int i = vq3Var.a - vq3Var2.a;
                return i == 0 ? vq3Var.b - vq3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof hr3 ? ((hr3) runnable2).a : 1) - (runnable instanceof hr3 ? ((hr3) runnable).a : 1);
            case 7:
                dy4 dy4Var = (dy4) obj;
                dy4 dy4Var2 = (dy4) obj2;
                RecyclerView recyclerView = dy4Var.d;
                if ((recyclerView == null) == (dy4Var2.d == null)) {
                    boolean z = dy4Var.a;
                    if (z == dy4Var2.a) {
                        int i2 = dy4Var2.b - dy4Var.b;
                        if (i2 == 0 && (i2 = dy4Var.c - dy4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((s8b) obj).d - ((s8b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((sqc) obj).b - ((sqc) obj2).b;
            case 11:
                tqc tqcVar = (tqc) ((View) obj).getLayoutParams();
                tqc tqcVar2 = (tqc) ((View) obj2).getLayoutParams();
                boolean z2 = tqcVar.a;
                return z2 != tqcVar2.a ? z2 ? 1 : -1 : tqcVar.e - tqcVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                ib4 ib4Var = (ib4) obj2;
                ib4 ib4Var2 = (ib4) obj;
                return !ib4Var2.a.equals(ib4Var.a) ? ib4Var2.a.compareTo(ib4Var.a) : Long.compare(ib4Var2.b(), ib4Var.b());
            case 14:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            default:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                Objects.requireNonNull(entry);
                Objects.requireNonNull(entry2);
                Comparable comparable = (Comparable) entry.getKey();
                Comparable comparable2 = (Comparable) entry2.getKey();
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
        }
    }
}
