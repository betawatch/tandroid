// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ky6 implements Comparator {
    public static final ky6 b = new ky6(0);
    public static final ky6 c = new ky6(1);
    public static final ky6 d = new ky6(2);
    public static final /* synthetic */ ky6 e = new ky6(3);
    public static final /* synthetic */ ky6 f = new ky6(12);
    public static final /* synthetic */ ky6 h = new ky6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ ky6(byte b2) {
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
                return ((g07) obj).d.compareToIgnoreCase(((g07) obj2).d);
            case 1:
                return ((g07) obj).d.compareToIgnoreCase(((g07) obj2).d);
            case 2:
                return ((g07) obj).d.compareToIgnoreCase(((g07) obj2).d);
            case 3:
                ((efd) obj2).getClass();
                ((efd) obj).getClass();
                return 0;
            case 4:
                return ((qn2) obj2).b() - ((qn2) obj).b();
            case 5:
                mq3 mq3Var = (mq3) obj;
                mq3 mq3Var2 = (mq3) obj2;
                int i = mq3Var.a - mq3Var2.a;
                return i == 0 ? mq3Var.b - mq3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof yq3 ? ((yq3) runnable2).a : 1) - (runnable instanceof yq3 ? ((yq3) runnable).a : 1);
            case 7:
                kx4 kx4Var = (kx4) obj;
                kx4 kx4Var2 = (kx4) obj2;
                RecyclerView recyclerView = kx4Var.d;
                if ((recyclerView == null) == (kx4Var2.d == null)) {
                    boolean z = kx4Var.a;
                    if (z == kx4Var2.a) {
                        int i2 = kx4Var2.b - kx4Var.b;
                        if (i2 == 0 && (i2 = kx4Var.c - kx4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((z5b) obj).d - ((z5b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((coc) obj).b - ((coc) obj2).b;
            case 11:
                doc docVar = (doc) ((View) obj).getLayoutParams();
                doc docVar2 = (doc) ((View) obj2).getLayoutParams();
                boolean z2 = docVar.a;
                return z2 != docVar2.a ? z2 ? 1 : -1 : docVar.e - docVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                bb4 bb4Var = (bb4) obj2;
                bb4 bb4Var2 = (bb4) obj;
                return !bb4Var2.a.equals(bb4Var.a) ? bb4Var2.a.compareTo(bb4Var.a) : Long.compare(bb4Var2.b(), bb4Var.b());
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
