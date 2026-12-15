// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t07 implements Comparator {
    public static final t07 b = new t07(0);
    public static final t07 c = new t07(1);
    public static final t07 d = new t07(2);
    public static final /* synthetic */ t07 e = new t07(3);
    public static final /* synthetic */ t07 f = new t07(12);
    public static final /* synthetic */ t07 h = new t07(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ t07(byte b2) {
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
                return ((n27) obj).d.compareToIgnoreCase(((n27) obj2).d);
            case 1:
                return ((n27) obj).d.compareToIgnoreCase(((n27) obj2).d);
            case 2:
                return ((n27) obj).d.compareToIgnoreCase(((n27) obj2).d);
            case 3:
                ((ojd) obj2).getClass();
                ((ojd) obj).getClass();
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
                sy4 sy4Var = (sy4) obj;
                sy4 sy4Var2 = (sy4) obj2;
                RecyclerView recyclerView = sy4Var.d;
                if ((recyclerView == null) == (sy4Var2.d == null)) {
                    boolean z = sy4Var.a;
                    if (z == sy4Var2.a) {
                        int i2 = sy4Var2.b - sy4Var.b;
                        if (i2 == 0 && (i2 = sy4Var.c - sy4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((eab) obj).d - ((eab) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((lsc) obj).b - ((lsc) obj2).b;
            case 11:
                msc mscVar = (msc) ((View) obj).getLayoutParams();
                msc mscVar2 = (msc) ((View) obj2).getLayoutParams();
                boolean z2 = mscVar.a;
                return z2 != mscVar2.a ? z2 ? 1 : -1 : mscVar.e - mscVar2.e;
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
