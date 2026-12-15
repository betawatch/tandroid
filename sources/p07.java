// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p07 implements Comparator {
    public static final p07 b = new p07(0);
    public static final p07 c = new p07(1);
    public static final p07 d = new p07(2);
    public static final /* synthetic */ p07 e = new p07(3);
    public static final /* synthetic */ p07 f = new p07(12);
    public static final /* synthetic */ p07 h = new p07(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ p07(byte b2) {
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
                return ((j27) obj).d.compareToIgnoreCase(((j27) obj2).d);
            case 1:
                return ((j27) obj).d.compareToIgnoreCase(((j27) obj2).d);
            case 2:
                return ((j27) obj).d.compareToIgnoreCase(((j27) obj2).d);
            case 3:
                ((djd) obj2).getClass();
                ((djd) obj).getClass();
                return 0;
            case 4:
                return ((lo2) obj2).b() - ((lo2) obj).b();
            case 5:
                ir3 ir3Var = (ir3) obj;
                ir3 ir3Var2 = (ir3) obj2;
                int i = ir3Var.a - ir3Var2.a;
                return i == 0 ? ir3Var.b - ir3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof ur3 ? ((ur3) runnable2).a : 1) - (runnable instanceof ur3 ? ((ur3) runnable).a : 1);
            case 7:
                py4 py4Var = (py4) obj;
                py4 py4Var2 = (py4) obj2;
                RecyclerView recyclerView = py4Var.d;
                if ((recyclerView == null) == (py4Var2.d == null)) {
                    boolean z = py4Var.a;
                    if (z == py4Var2.a) {
                        int i2 = py4Var2.b - py4Var.b;
                        if (i2 == 0 && (i2 = py4Var.c - py4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((aab) obj).d - ((aab) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((bsc) obj).b - ((bsc) obj2).b;
            case 11:
                csc cscVar = (csc) ((View) obj).getLayoutParams();
                csc cscVar2 = (csc) ((View) obj2).getLayoutParams();
                boolean z2 = cscVar.a;
                return z2 != cscVar2.a ? z2 ? 1 : -1 : cscVar.e - cscVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                vb4 vb4Var = (vb4) obj2;
                vb4 vb4Var2 = (vb4) obj;
                return !vb4Var2.a.equals(vb4Var.a) ? vb4Var2.a.compareTo(vb4Var.a) : Long.compare(vb4Var2.b(), vb4Var.b());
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
