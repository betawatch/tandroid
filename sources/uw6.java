// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uw6 implements Comparator {
    public static final uw6 b = new uw6(0);
    public static final uw6 c = new uw6(1);
    public static final uw6 d = new uw6(2);
    public static final /* synthetic */ uw6 e = new uw6(3);
    public static final /* synthetic */ uw6 f = new uw6(12);
    public static final /* synthetic */ uw6 h = new uw6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ uw6(byte b2) {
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
                return ((oy6) obj).d.compareToIgnoreCase(((oy6) obj2).d);
            case 1:
                return ((oy6) obj).d.compareToIgnoreCase(((oy6) obj2).d);
            case 2:
                return ((oy6) obj).d.compareToIgnoreCase(((oy6) obj2).d);
            case 3:
                ((bdd) obj2).getClass();
                ((bdd) obj).getClass();
                return 0;
            case 4:
                return ((jm2) obj2).b() - ((jm2) obj).b();
            case 5:
                yo3 yo3Var = (yo3) obj;
                yo3 yo3Var2 = (yo3) obj2;
                int i = yo3Var.a - yo3Var2.a;
                return i == 0 ? yo3Var.b - yo3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof kp3 ? ((kp3) runnable2).a : 1) - (runnable instanceof kp3 ? ((kp3) runnable).a : 1);
            case 7:
                tv4 tv4Var = (tv4) obj;
                tv4 tv4Var2 = (tv4) obj2;
                RecyclerView recyclerView = tv4Var.d;
                if ((recyclerView == null) == (tv4Var2.d == null)) {
                    boolean z = tv4Var.a;
                    if (z == tv4Var2.a) {
                        int i2 = tv4Var2.b - tv4Var.b;
                        if (i2 == 0 && (i2 = tv4Var.c - tv4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((b4b) obj).d - ((b4b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((amc) obj).b - ((amc) obj2).b;
            case 11:
                bmc bmcVar = (bmc) ((View) obj).getLayoutParams();
                bmc bmcVar2 = (bmc) ((View) obj2).getLayoutParams();
                boolean z2 = bmcVar.a;
                return z2 != bmcVar2.a ? z2 ? 1 : -1 : bmcVar.e - bmcVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                l94 l94Var = (l94) obj2;
                l94 l94Var2 = (l94) obj;
                return !l94Var2.a.equals(l94Var.a) ? l94Var2.a.compareTo(l94Var.a) : Long.compare(l94Var2.b(), l94Var.b());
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
