// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s07 implements Comparator {
    public static final s07 b = new s07(0);
    public static final s07 c = new s07(1);
    public static final s07 d = new s07(2);
    public static final /* synthetic */ s07 e = new s07(3);
    public static final /* synthetic */ s07 f = new s07(12);
    public static final /* synthetic */ s07 h = new s07(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ s07(byte b2) {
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
                return ((m27) obj).d.compareToIgnoreCase(((m27) obj2).d);
            case 1:
                return ((m27) obj).d.compareToIgnoreCase(((m27) obj2).d);
            case 2:
                return ((m27) obj).d.compareToIgnoreCase(((m27) obj2).d);
            case 3:
                ((mjd) obj2).getClass();
                ((mjd) obj).getClass();
                return 0;
            case 4:
                return ((lo2) obj2).b() - ((lo2) obj).b();
            case 5:
                kr3 kr3Var = (kr3) obj;
                kr3 kr3Var2 = (kr3) obj2;
                int i = kr3Var.a - kr3Var2.a;
                return i == 0 ? kr3Var.b - kr3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof wr3 ? ((wr3) runnable2).a : 1) - (runnable instanceof wr3 ? ((wr3) runnable).a : 1);
            case 7:
                ry4 ry4Var = (ry4) obj;
                ry4 ry4Var2 = (ry4) obj2;
                RecyclerView recyclerView = ry4Var.d;
                if ((recyclerView == null) == (ry4Var2.d == null)) {
                    boolean z = ry4Var.a;
                    if (z == ry4Var2.a) {
                        int i2 = ry4Var2.b - ry4Var.b;
                        if (i2 == 0 && (i2 = ry4Var.c - ry4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((dab) obj).d - ((dab) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((jsc) obj).b - ((jsc) obj2).b;
            case 11:
                ksc kscVar = (ksc) ((View) obj).getLayoutParams();
                ksc kscVar2 = (ksc) ((View) obj2).getLayoutParams();
                boolean z2 = kscVar.a;
                return z2 != kscVar2.a ? z2 ? 1 : -1 : kscVar.e - kscVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                xb4 xb4Var = (xb4) obj2;
                xb4 xb4Var2 = (xb4) obj;
                return !xb4Var2.a.equals(xb4Var.a) ? xb4Var2.a.compareTo(xb4Var.a) : Long.compare(xb4Var2.b(), xb4Var.b());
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
