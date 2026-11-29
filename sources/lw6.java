// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lw6 implements Comparator {
    public static final lw6 b = new lw6(0);
    public static final lw6 c = new lw6(1);
    public static final lw6 d = new lw6(2);
    public static final /* synthetic */ lw6 e = new lw6(3);
    public static final /* synthetic */ lw6 f = new lw6(12);
    public static final /* synthetic */ lw6 h = new lw6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ lw6(byte b2) {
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
                return ((gy6) obj).d.compareToIgnoreCase(((gy6) obj2).d);
            case 1:
                return ((gy6) obj).d.compareToIgnoreCase(((gy6) obj2).d);
            case 2:
                return ((gy6) obj).d.compareToIgnoreCase(((gy6) obj2).d);
            case 3:
                ((vbd) obj2).getClass();
                ((vbd) obj).getClass();
                return 0;
            case 4:
                return ((gn2) obj2).b() - ((gn2) obj).b();
            case 5:
                sp3 sp3Var = (sp3) obj;
                sp3 sp3Var2 = (sp3) obj2;
                int i = sp3Var.a - sp3Var2.a;
                return i == 0 ? sp3Var.b - sp3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof eq3 ? ((eq3) runnable2).a : 1) - (runnable instanceof eq3 ? ((eq3) runnable).a : 1);
            case 7:
                tv4 tv4Var = (tv4) obj;
                tv4 tv4Var2 = (tv4) obj2;
                RecyclerView recyclerView = tv4Var.d;
                if ((recyclerView == null) == (tv4Var2.d == null)) {
                    boolean z = tv4Var.a;
                    if (z == tv4Var2.a) {
                        int i2 = tv4Var2.b - tv4Var.b;
                        if (i2 == 0 && (i2 = tv4Var.c - tv4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((b3b) obj).d - ((b3b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((dlc) obj).b - ((dlc) obj2).b;
            case 11:
                elc elcVar = (elc) ((View) obj).getLayoutParams();
                elc elcVar2 = (elc) ((View) obj2).getLayoutParams();
                boolean z2 = elcVar.a;
                return z2 != elcVar2.a ? z2 ? 1 : -1 : elcVar.e - elcVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                da4 da4Var = (da4) obj2;
                da4 da4Var2 = (da4) obj;
                return !da4Var2.a.equals(da4Var.a) ? da4Var2.a.compareTo(da4Var.a) : Long.compare(da4Var2.b(), da4Var.b());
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
