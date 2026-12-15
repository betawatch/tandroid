// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v07 implements Comparator {
    public static final v07 b = new v07(0);
    public static final v07 c = new v07(1);
    public static final v07 d = new v07(2);
    public static final /* synthetic */ v07 e = new v07(3);
    public static final /* synthetic */ v07 f = new v07(12);
    public static final /* synthetic */ v07 h = new v07(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ v07(byte b2) {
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
                return ((p27) obj).d.compareToIgnoreCase(((p27) obj2).d);
            case 1:
                return ((p27) obj).d.compareToIgnoreCase(((p27) obj2).d);
            case 2:
                return ((p27) obj).d.compareToIgnoreCase(((p27) obj2).d);
            case 3:
                ((qjd) obj2).getClass();
                ((qjd) obj).getClass();
                return 0;
            case 4:
                return ((lo2) obj2).b() - ((lo2) obj).b();
            case 5:
                lr3 lr3Var = (lr3) obj;
                lr3 lr3Var2 = (lr3) obj2;
                int i = lr3Var.a - lr3Var2.a;
                return i == 0 ? lr3Var.b - lr3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof xr3 ? ((xr3) runnable2).a : 1) - (runnable instanceof xr3 ? ((xr3) runnable).a : 1);
            case 7:
                uy4 uy4Var = (uy4) obj;
                uy4 uy4Var2 = (uy4) obj2;
                RecyclerView recyclerView = uy4Var.d;
                if ((recyclerView == null) == (uy4Var2.d == null)) {
                    boolean z = uy4Var.a;
                    if (z == uy4Var2.a) {
                        int i2 = uy4Var2.b - uy4Var.b;
                        if (i2 == 0 && (i2 = uy4Var.c - uy4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((gab) obj).d - ((gab) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((nsc) obj).b - ((nsc) obj2).b;
            case 11:
                osc oscVar = (osc) ((View) obj).getLayoutParams();
                osc oscVar2 = (osc) ((View) obj2).getLayoutParams();
                boolean z2 = oscVar.a;
                return z2 != oscVar2.a ? z2 ? 1 : -1 : oscVar.e - oscVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                yb4 yb4Var = (yb4) obj2;
                yb4 yb4Var2 = (yb4) obj;
                return !yb4Var2.a.equals(yb4Var.a) ? yb4Var2.a.compareTo(yb4Var.a) : Long.compare(yb4Var2.b(), yb4Var.b());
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
