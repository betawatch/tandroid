// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j77 implements Comparator {
    public static final j77 b = new j77(0);
    public static final j77 c = new j77(1);
    public static final j77 d = new j77(2);
    public static final /* synthetic */ j77 e = new j77(3);
    public static final /* synthetic */ j77 f = new j77(12);
    public static final /* synthetic */ j77 h = new j77(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ j77(byte b2) {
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
                return ((e97) obj).d.compareToIgnoreCase(((e97) obj2).d);
            case 1:
                return ((e97) obj).d.compareToIgnoreCase(((e97) obj2).d);
            case 2:
                return ((e97) obj).d.compareToIgnoreCase(((e97) obj2).d);
            case 3:
                ((ivd) obj2).getClass();
                ((ivd) obj).getClass();
                return 0;
            case 4:
                return ((oq2) obj2).b() - ((oq2) obj).b();
            case 5:
                ev3 ev3Var = (ev3) obj;
                ev3 ev3Var2 = (ev3) obj2;
                int i = ev3Var.a - ev3Var2.a;
                return i == 0 ? ev3Var.b - ev3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof rv3 ? ((rv3) runnable2).a : 1) - (runnable instanceof rv3 ? ((rv3) runnable).a : 1);
            case 7:
                x35 x35Var = (x35) obj;
                x35 x35Var2 = (x35) obj2;
                RecyclerView recyclerView = x35Var.d;
                if ((recyclerView == null) == (x35Var2.d == null)) {
                    boolean z = x35Var.a;
                    if (z == x35Var2.a) {
                        int i2 = x35Var2.b - x35Var.b;
                        if (i2 == 0 && (i2 = x35Var.c - x35Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((yib) obj).d - ((yib) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((u3d) obj).b - ((u3d) obj2).b;
            case 11:
                v3d v3dVar = (v3d) ((View) obj).getLayoutParams();
                v3d v3dVar2 = (v3d) ((View) obj2).getLayoutParams();
                boolean z2 = v3dVar.a;
                return z2 != v3dVar2.a ? z2 ? 1 : -1 : v3dVar.e - v3dVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                ng4 ng4Var = (ng4) obj2;
                ng4 ng4Var2 = (ng4) obj;
                return !ng4Var2.a.equals(ng4Var.a) ? ng4Var2.a.compareTo(ng4Var.a) : Long.compare(ng4Var2.b(), ng4Var.b());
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
