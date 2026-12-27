// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d77 implements Comparator {
    public static final d77 b = new d77(0);
    public static final d77 c = new d77(1);
    public static final d77 d = new d77(2);
    public static final /* synthetic */ d77 e = new d77(3);
    public static final /* synthetic */ d77 f = new d77(12);
    public static final /* synthetic */ d77 h = new d77(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ d77(byte b2) {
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
                return ((x87) obj).d.compareToIgnoreCase(((x87) obj2).d);
            case 1:
                return ((x87) obj).d.compareToIgnoreCase(((x87) obj2).d);
            case 2:
                return ((x87) obj).d.compareToIgnoreCase(((x87) obj2).d);
            case 3:
                ((jef) obj2).getClass();
                ((jef) obj).getClass();
                return 0;
            case 4:
                return ((hq2) obj2).b() - ((hq2) obj).b();
            case 5:
                zu3 zu3Var = (zu3) obj;
                zu3 zu3Var2 = (zu3) obj2;
                int i = zu3Var.a - zu3Var2.a;
                return i == 0 ? zu3Var.b - zu3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof mv3 ? ((mv3) runnable2).a : 1) - (runnable instanceof mv3 ? ((mv3) runnable).a : 1);
            case 7:
                t35 t35Var = (t35) obj;
                t35 t35Var2 = (t35) obj2;
                RecyclerView recyclerView = t35Var.d;
                if ((recyclerView == null) == (t35Var2.d == null)) {
                    boolean z = t35Var.a;
                    if (z == t35Var2.a) {
                        int i2 = t35Var2.b - t35Var.b;
                        if (i2 == 0 && (i2 = t35Var.c - t35Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((rib) obj).d - ((rib) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((wme) obj).b - ((wme) obj2).b;
            case 11:
                xme xmeVar = (xme) ((View) obj).getLayoutParams();
                xme xmeVar2 = (xme) ((View) obj2).getLayoutParams();
                boolean z2 = xmeVar.a;
                return z2 != xmeVar2.a ? z2 ? 1 : -1 : xmeVar.e - xmeVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                hg4 hg4Var = (hg4) obj2;
                hg4 hg4Var2 = (hg4) obj;
                return !hg4Var2.a.equals(hg4Var.a) ? hg4Var2.a.compareTo(hg4Var.a) : Long.compare(hg4Var2.b(), hg4Var.b());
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
