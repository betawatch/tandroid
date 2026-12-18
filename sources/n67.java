// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n67 implements Comparator {
    public static final n67 b = new n67(0);
    public static final n67 c = new n67(1);
    public static final n67 d = new n67(2);
    public static final /* synthetic */ n67 e = new n67(3);
    public static final /* synthetic */ n67 f = new n67(12);
    public static final /* synthetic */ n67 h = new n67(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ n67(byte b2) {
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
                return ((h87) obj).d.compareToIgnoreCase(((h87) obj2).d);
            case 1:
                return ((h87) obj).d.compareToIgnoreCase(((h87) obj2).d);
            case 2:
                return ((h87) obj).d.compareToIgnoreCase(((h87) obj2).d);
            case 3:
                ((eud) obj2).getClass();
                ((eud) obj).getClass();
                return 0;
            case 4:
                return ((op2) obj2).b() - ((op2) obj).b();
            case 5:
                zt3 zt3Var = (zt3) obj;
                zt3 zt3Var2 = (zt3) obj2;
                int i = zt3Var.a - zt3Var2.a;
                return i == 0 ? zt3Var.b - zt3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof mu3 ? ((mu3) runnable2).a : 1) - (runnable instanceof mu3 ? ((mu3) runnable).a : 1);
            case 7:
                v25 v25Var = (v25) obj;
                v25 v25Var2 = (v25) obj2;
                RecyclerView recyclerView = v25Var.d;
                if ((recyclerView == null) == (v25Var2.d == null)) {
                    boolean z = v25Var.a;
                    if (z == v25Var2.a) {
                        int i2 = v25Var2.b - v25Var.b;
                        if (i2 == 0 && (i2 = v25Var.c - v25Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((zhb) obj).d - ((zhb) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((v2d) obj).b - ((v2d) obj2).b;
            case 11:
                w2d w2dVar = (w2d) ((View) obj).getLayoutParams();
                w2d w2dVar2 = (w2d) ((View) obj2).getLayoutParams();
                boolean z2 = w2dVar.a;
                return z2 != w2dVar2.a ? z2 ? 1 : -1 : w2dVar.e - w2dVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                lf4 lf4Var = (lf4) obj2;
                lf4 lf4Var2 = (lf4) obj;
                return !lf4Var2.a.equals(lf4Var.a) ? lf4Var2.a.compareTo(lf4Var.a) : Long.compare(lf4Var2.b(), lf4Var.b());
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
