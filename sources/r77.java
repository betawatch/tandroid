// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r77 implements Comparator {
    public static final r77 b = new r77(0);
    public static final r77 c = new r77(1);
    public static final r77 d = new r77(2);
    public static final /* synthetic */ r77 e = new r77(3);
    public static final /* synthetic */ r77 f = new r77(12);
    public static final /* synthetic */ r77 h = new r77(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ r77(byte b2) {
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
                return ((l97) obj).d.compareToIgnoreCase(((l97) obj2).d);
            case 1:
                return ((l97) obj).d.compareToIgnoreCase(((l97) obj2).d);
            case 2:
                return ((l97) obj).d.compareToIgnoreCase(((l97) obj2).d);
            case 3:
                ((yff) obj2).getClass();
                ((yff) obj).getClass();
                return 0;
            case 4:
                return ((iq2) obj2).b() - ((iq2) obj).b();
            case 5:
                av3 av3Var = (av3) obj;
                av3 av3Var2 = (av3) obj2;
                int i = av3Var.a - av3Var2.a;
                return i == 0 ? av3Var.b - av3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof nv3 ? ((nv3) runnable2).a : 1) - (runnable instanceof nv3 ? ((nv3) runnable).a : 1);
            case 7:
                u35 u35Var = (u35) obj;
                u35 u35Var2 = (u35) obj2;
                RecyclerView recyclerView = u35Var.d;
                if ((recyclerView == null) == (u35Var2.d == null)) {
                    boolean z = u35Var.a;
                    if (z == u35Var2.a) {
                        int i2 = u35Var2.b - u35Var.b;
                        if (i2 == 0 && (i2 = u35Var.c - u35Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((qjb) obj).d - ((qjb) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((loe) obj).b - ((loe) obj2).b;
            case 11:
                moe moeVar = (moe) ((View) obj).getLayoutParams();
                moe moeVar2 = (moe) ((View) obj2).getLayoutParams();
                boolean z2 = moeVar.a;
                return z2 != moeVar2.a ? z2 ? 1 : -1 : moeVar.e - moeVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                ig4 ig4Var = (ig4) obj2;
                ig4 ig4Var2 = (ig4) obj;
                return !ig4Var2.a.equals(ig4Var.a) ? ig4Var2.a.compareTo(ig4Var.a) : Long.compare(ig4Var2.b(), ig4Var.b());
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
