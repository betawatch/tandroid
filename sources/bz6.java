// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bz6 implements Comparator {
    public static final bz6 b = new bz6(0);
    public static final bz6 c = new bz6(1);
    public static final bz6 d = new bz6(2);
    public static final /* synthetic */ bz6 e = new bz6(3);
    public static final /* synthetic */ bz6 f = new bz6(12);
    public static final /* synthetic */ bz6 h = new bz6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ bz6(byte b2) {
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
                return ((x07) obj).d.compareToIgnoreCase(((x07) obj2).d);
            case 1:
                return ((x07) obj).d.compareToIgnoreCase(((x07) obj2).d);
            case 2:
                return ((x07) obj).d.compareToIgnoreCase(((x07) obj2).d);
            case 3:
                ((ygd) obj2).getClass();
                ((ygd) obj).getClass();
                return 0;
            case 4:
                return ((un2) obj2).b() - ((un2) obj).b();
            case 5:
                sq3 sq3Var = (sq3) obj;
                sq3 sq3Var2 = (sq3) obj2;
                int i = sq3Var.a - sq3Var2.a;
                return i == 0 ? sq3Var.b - sq3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof er3 ? ((er3) runnable2).a : 1) - (runnable instanceof er3 ? ((er3) runnable).a : 1);
            case 7:
                zx4 zx4Var = (zx4) obj;
                zx4 zx4Var2 = (zx4) obj2;
                RecyclerView recyclerView = zx4Var.d;
                if ((recyclerView == null) == (zx4Var2.d == null)) {
                    boolean z = zx4Var.a;
                    if (z == zx4Var2.a) {
                        int i2 = zx4Var2.b - zx4Var.b;
                        if (i2 == 0 && (i2 = zx4Var.c - zx4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((w7b) obj).d - ((w7b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((ypc) obj).b - ((ypc) obj2).b;
            case 11:
                zpc zpcVar = (zpc) ((View) obj).getLayoutParams();
                zpc zpcVar2 = (zpc) ((View) obj2).getLayoutParams();
                boolean z2 = zpcVar.a;
                return z2 != zpcVar2.a ? z2 ? 1 : -1 : zpcVar.e - zpcVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                eb4 eb4Var = (eb4) obj2;
                eb4 eb4Var2 = (eb4) obj;
                return !eb4Var2.a.equals(eb4Var.a) ? eb4Var2.a.compareTo(eb4Var.a) : Long.compare(eb4Var2.b(), eb4Var.b());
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
