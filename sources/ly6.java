// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ly6 implements Comparator {
    public static final ly6 b = new ly6(0);
    public static final ly6 c = new ly6(1);
    public static final ly6 d = new ly6(2);
    public static final /* synthetic */ ly6 e = new ly6(3);
    public static final /* synthetic */ ly6 f = new ly6(12);
    public static final /* synthetic */ ly6 h = new ly6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ ly6(byte b2) {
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
                return ((g07) obj).d.compareToIgnoreCase(((g07) obj2).d);
            case 1:
                return ((g07) obj).d.compareToIgnoreCase(((g07) obj2).d);
            case 2:
                return ((g07) obj).d.compareToIgnoreCase(((g07) obj2).d);
            case 3:
                ((dfd) obj2).getClass();
                ((dfd) obj).getClass();
                return 0;
            case 4:
                return ((rn2) obj2).b() - ((rn2) obj).b();
            case 5:
                nq3 nq3Var = (nq3) obj;
                nq3 nq3Var2 = (nq3) obj2;
                int i = nq3Var.a - nq3Var2.a;
                return i == 0 ? nq3Var.b - nq3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof zq3 ? ((zq3) runnable2).a : 1) - (runnable instanceof zq3 ? ((zq3) runnable).a : 1);
            case 7:
                lx4 lx4Var = (lx4) obj;
                lx4 lx4Var2 = (lx4) obj2;
                RecyclerView recyclerView = lx4Var.d;
                if ((recyclerView == null) == (lx4Var2.d == null)) {
                    boolean z = lx4Var.a;
                    if (z == lx4Var2.a) {
                        int i2 = lx4Var2.b - lx4Var.b;
                        if (i2 == 0 && (i2 = lx4Var.c - lx4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((z5b) obj).d - ((z5b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((coc) obj).b - ((coc) obj2).b;
            case 11:
                doc docVar = (doc) ((View) obj).getLayoutParams();
                doc docVar2 = (doc) ((View) obj2).getLayoutParams();
                boolean z2 = docVar.a;
                return z2 != docVar2.a ? z2 ? 1 : -1 : docVar.e - docVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                bb4 bb4Var = (bb4) obj2;
                bb4 bb4Var2 = (bb4) obj;
                return !bb4Var2.a.equals(bb4Var.a) ? bb4Var2.a.compareTo(bb4Var.a) : Long.compare(bb4Var2.b(), bb4Var.b());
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
