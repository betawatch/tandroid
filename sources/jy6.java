// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jy6 implements Comparator {
    public static final jy6 b = new jy6(0);
    public static final jy6 c = new jy6(1);
    public static final jy6 d = new jy6(2);
    public static final /* synthetic */ jy6 e = new jy6(3);
    public static final /* synthetic */ jy6 f = new jy6(12);
    public static final /* synthetic */ jy6 h = new jy6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ jy6(byte b2) {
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
                return ((f07) obj).d.compareToIgnoreCase(((f07) obj2).d);
            case 1:
                return ((f07) obj).d.compareToIgnoreCase(((f07) obj2).d);
            case 2:
                return ((f07) obj).d.compareToIgnoreCase(((f07) obj2).d);
            case 3:
                ((dfd) obj2).getClass();
                ((dfd) obj).getClass();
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
                jx4 jx4Var = (jx4) obj;
                jx4 jx4Var2 = (jx4) obj2;
                RecyclerView recyclerView = jx4Var.d;
                if ((recyclerView == null) == (jx4Var2.d == null)) {
                    boolean z = jx4Var.a;
                    if (z == jx4Var2.a) {
                        int i2 = jx4Var2.b - jx4Var.b;
                        if (i2 == 0 && (i2 = jx4Var.c - jx4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((y5b) obj).d - ((y5b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((boc) obj).b - ((boc) obj2).b;
            case 11:
                coc cocVar = (coc) ((View) obj).getLayoutParams();
                coc cocVar2 = (coc) ((View) obj2).getLayoutParams();
                boolean z2 = cocVar.a;
                return z2 != cocVar2.a ? z2 ? 1 : -1 : cocVar.e - cocVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                ab4 ab4Var = (ab4) obj2;
                ab4 ab4Var2 = (ab4) obj;
                return !ab4Var2.a.equals(ab4Var.a) ? ab4Var2.a.compareTo(ab4Var.a) : Long.compare(ab4Var2.b(), ab4Var.b());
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
