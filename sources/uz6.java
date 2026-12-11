// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uz6 implements Comparator {
    public static final uz6 b = new uz6(0);
    public static final uz6 c = new uz6(1);
    public static final uz6 d = new uz6(2);
    public static final /* synthetic */ uz6 e = new uz6(3);
    public static final /* synthetic */ uz6 f = new uz6(12);
    public static final /* synthetic */ uz6 h = new uz6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ uz6(byte b2) {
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
                return ((p17) obj).d.compareToIgnoreCase(((p17) obj2).d);
            case 1:
                return ((p17) obj).d.compareToIgnoreCase(((p17) obj2).d);
            case 2:
                return ((p17) obj).d.compareToIgnoreCase(((p17) obj2).d);
            case 3:
                ((jhd) obj2).getClass();
                ((jhd) obj).getClass();
                return 0;
            case 4:
                return ((zn2) obj2).b() - ((zn2) obj).b();
            case 5:
                uq3 uq3Var = (uq3) obj;
                uq3 uq3Var2 = (uq3) obj2;
                int i = uq3Var.a - uq3Var2.a;
                return i == 0 ? uq3Var.b - uq3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof gr3 ? ((gr3) runnable2).a : 1) - (runnable instanceof gr3 ? ((gr3) runnable).a : 1);
            case 7:
                by4 by4Var = (by4) obj;
                by4 by4Var2 = (by4) obj2;
                RecyclerView recyclerView = by4Var.d;
                if ((recyclerView == null) == (by4Var2.d == null)) {
                    boolean z = by4Var.a;
                    if (z == by4Var2.a) {
                        int i2 = by4Var2.b - by4Var.b;
                        if (i2 == 0 && (i2 = by4Var.c - by4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((n8b) obj).d - ((n8b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((iqc) obj).b - ((iqc) obj2).b;
            case 11:
                jqc jqcVar = (jqc) ((View) obj).getLayoutParams();
                jqc jqcVar2 = (jqc) ((View) obj2).getLayoutParams();
                boolean z2 = jqcVar.a;
                return z2 != jqcVar2.a ? z2 ? 1 : -1 : jqcVar.e - jqcVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                hb4 hb4Var = (hb4) obj2;
                hb4 hb4Var2 = (hb4) obj;
                return !hb4Var2.a.equals(hb4Var.a) ? hb4Var2.a.compareTo(hb4Var.a) : Long.compare(hb4Var2.b(), hb4Var.b());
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
