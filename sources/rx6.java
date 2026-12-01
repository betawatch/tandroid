// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rx6 implements Comparator {
    public static final rx6 b = new rx6(0);
    public static final rx6 c = new rx6(1);
    public static final rx6 d = new rx6(2);
    public static final /* synthetic */ rx6 e = new rx6(3);
    public static final /* synthetic */ rx6 f = new rx6(12);
    public static final /* synthetic */ rx6 h = new rx6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ rx6(byte b2) {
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
                return ((mz6) obj).d.compareToIgnoreCase(((mz6) obj2).d);
            case 1:
                return ((mz6) obj).d.compareToIgnoreCase(((mz6) obj2).d);
            case 2:
                return ((mz6) obj).d.compareToIgnoreCase(((mz6) obj2).d);
            case 3:
                ((eed) obj2).getClass();
                ((eed) obj).getClass();
                return 0;
            case 4:
                return ((cn2) obj2).b() - ((cn2) obj).b();
            case 5:
                rp3 rp3Var = (rp3) obj;
                rp3 rp3Var2 = (rp3) obj2;
                int i = rp3Var.a - rp3Var2.a;
                return i == 0 ? rp3Var.b - rp3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof dq3 ? ((dq3) runnable2).a : 1) - (runnable instanceof dq3 ? ((dq3) runnable).a : 1);
            case 7:
                pw4 pw4Var = (pw4) obj;
                pw4 pw4Var2 = (pw4) obj2;
                RecyclerView recyclerView = pw4Var.d;
                if ((recyclerView == null) == (pw4Var2.d == null)) {
                    boolean z = pw4Var.a;
                    if (z == pw4Var2.a) {
                        int i2 = pw4Var2.b - pw4Var.b;
                        if (i2 == 0 && (i2 = pw4Var.c - pw4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((g5b) obj).d - ((g5b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((hnc) obj).b - ((hnc) obj2).b;
            case 11:
                inc incVar = (inc) ((View) obj).getLayoutParams();
                inc incVar2 = (inc) ((View) obj2).getLayoutParams();
                boolean z2 = incVar.a;
                return z2 != incVar2.a ? z2 ? 1 : -1 : incVar.e - incVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                ga4 ga4Var = (ga4) obj2;
                ga4 ga4Var2 = (ga4) obj;
                return !ga4Var2.a.equals(ga4Var.a) ? ga4Var2.a.compareTo(ga4Var.a) : Long.compare(ga4Var2.b(), ga4Var.b());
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
