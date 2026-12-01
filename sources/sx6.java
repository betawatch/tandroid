// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sx6 implements Comparator {
    public static final sx6 b = new sx6(0);
    public static final sx6 c = new sx6(1);
    public static final sx6 d = new sx6(2);
    public static final /* synthetic */ sx6 e = new sx6(3);
    public static final /* synthetic */ sx6 f = new sx6(12);
    public static final /* synthetic */ sx6 h = new sx6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ sx6(byte b2) {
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
                return ((nz6) obj).d.compareToIgnoreCase(((nz6) obj2).d);
            case 1:
                return ((nz6) obj).d.compareToIgnoreCase(((nz6) obj2).d);
            case 2:
                return ((nz6) obj).d.compareToIgnoreCase(((nz6) obj2).d);
            case 3:
                ((ded) obj2).getClass();
                ((ded) obj).getClass();
                return 0;
            case 4:
                return ((cn2) obj2).b() - ((cn2) obj).b();
            case 5:
                sp3 sp3Var = (sp3) obj;
                sp3 sp3Var2 = (sp3) obj2;
                int i = sp3Var.a - sp3Var2.a;
                return i == 0 ? sp3Var.b - sp3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof eq3 ? ((eq3) runnable2).a : 1) - (runnable instanceof eq3 ? ((eq3) runnable).a : 1);
            case 7:
                qw4 qw4Var = (qw4) obj;
                qw4 qw4Var2 = (qw4) obj2;
                RecyclerView recyclerView = qw4Var.d;
                if ((recyclerView == null) == (qw4Var2.d == null)) {
                    boolean z = qw4Var.a;
                    if (z == qw4Var2.a) {
                        int i2 = qw4Var2.b - qw4Var.b;
                        if (i2 == 0 && (i2 = qw4Var.c - qw4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((f5b) obj).d - ((f5b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((dnc) obj).b - ((dnc) obj2).b;
            case 11:
                enc encVar = (enc) ((View) obj).getLayoutParams();
                enc encVar2 = (enc) ((View) obj2).getLayoutParams();
                boolean z2 = encVar.a;
                return z2 != encVar2.a ? z2 ? 1 : -1 : encVar.e - encVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                ha4 ha4Var = (ha4) obj2;
                ha4 ha4Var2 = (ha4) obj;
                return !ha4Var2.a.equals(ha4Var.a) ? ha4Var2.a.compareTo(ha4Var.a) : Long.compare(ha4Var2.b(), ha4Var.b());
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
