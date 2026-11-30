// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rv6 implements Comparator {
    public static final rv6 b = new rv6(0);
    public static final rv6 c = new rv6(1);
    public static final rv6 d = new rv6(2);
    public static final /* synthetic */ rv6 e = new rv6(3);
    public static final /* synthetic */ rv6 f = new rv6(12);
    public static final /* synthetic */ rv6 h = new rv6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ rv6(byte b2) {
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
                return ((nx6) obj).d.compareToIgnoreCase(((nx6) obj2).d);
            case 1:
                return ((nx6) obj).d.compareToIgnoreCase(((nx6) obj2).d);
            case 2:
                return ((nx6) obj).d.compareToIgnoreCase(((nx6) obj2).d);
            case 3:
                ((ibd) obj2).getClass();
                ((ibd) obj).getClass();
                return 0;
            case 4:
                return ((im2) obj2).b() - ((im2) obj).b();
            case 5:
                vo3 vo3Var = (vo3) obj;
                vo3 vo3Var2 = (vo3) obj2;
                int i = vo3Var.a - vo3Var2.a;
                return i == 0 ? vo3Var.b - vo3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof hp3 ? ((hp3) runnable2).a : 1) - (runnable instanceof hp3 ? ((hp3) runnable).a : 1);
            case 7:
                yu4 yu4Var = (yu4) obj;
                yu4 yu4Var2 = (yu4) obj2;
                RecyclerView recyclerView = yu4Var.d;
                if ((recyclerView == null) == (yu4Var2.d == null)) {
                    boolean z = yu4Var.a;
                    if (z == yu4Var2.a) {
                        int i2 = yu4Var2.b - yu4Var.b;
                        if (i2 == 0 && (i2 = yu4Var.c - yu4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((v2b) obj).d - ((v2b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((skc) obj).b - ((skc) obj2).b;
            case 11:
                tkc tkcVar = (tkc) ((View) obj).getLayoutParams();
                tkc tkcVar2 = (tkc) ((View) obj2).getLayoutParams();
                boolean z2 = tkcVar.a;
                return z2 != tkcVar2.a ? z2 ? 1 : -1 : tkcVar.e - tkcVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                j94 j94Var = (j94) obj2;
                j94 j94Var2 = (j94) obj;
                return !j94Var2.a.equals(j94Var.a) ? j94Var2.a.compareTo(j94Var.a) : Long.compare(j94Var2.b(), j94Var.b());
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
