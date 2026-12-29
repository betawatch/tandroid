// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b27 implements Comparator {
    public static final b27 b = new b27((byte) 0);
    public static final b27 c = new b27((byte) 1);
    public static final b27 d = new b27((byte) 2);
    public static final /* synthetic */ b27 e = new b27((byte) 3);
    public static final /* synthetic */ b27 f = new b27((byte) 14);
    public static final /* synthetic */ b27 h = new b27((byte) 15);
    public final /* synthetic */ byte a;

    public b27(mb8 mb8Var) {
        this.a = (byte) 10;
    }

    public static String b(TLObject tLObject) {
        if (!(tLObject instanceof k2d)) {
            return tLObject instanceof bxb ? ((bxb) tLObject).title : "";
        }
        k2d k2dVar = (k2d) tLObject;
        return jx2.m(0, k2dVar.first_name, k2dVar.last_name);
    }

    public final int a(ypc ypcVar) {
        if (ypcVar instanceof zpc) {
            return 0;
        }
        if (ypcVar instanceof dqc) {
            return 1;
        }
        if (ypcVar instanceof eqc) {
            return 2;
        }
        if (ypcVar instanceof fqc) {
            return 3;
        }
        if (ypcVar instanceof gqc) {
            return 4;
        }
        if (ypcVar instanceof hqc) {
            return 5;
        }
        if (ypcVar instanceof bqc) {
            return 6;
        }
        if (ypcVar instanceof cqc) {
            return 7;
        }
        if (ypcVar instanceof aqc) {
            return mb8.p1(((aqc) ypcVar).field);
        }
        return 100;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00eb, code lost:
    
        if (r5 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f4, code lost:
    
        if (r5 != false) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((v37) obj).d.compareToIgnoreCase(((v37) obj2).d);
            case 1:
                return ((v37) obj).d.compareToIgnoreCase(((v37) obj2).d);
            case 2:
                return ((v37) obj).d.compareToIgnoreCase(((v37) obj2).d);
            case 3:
                ((aag) obj2).getClass();
                ((aag) obj).getClass();
                return 0;
            case 4:
                return ((un2) obj2).b() - ((un2) obj).b();
            case 5:
                as3 as3Var = (as3) obj;
                as3 as3Var2 = (as3) obj2;
                int i = as3Var.a - as3Var2.a;
                return i == 0 ? as3Var.b - as3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof ns3 ? ((ns3) runnable2).a : 1) - (runnable instanceof ns3 ? ((ns3) runnable).a : 1);
            case 7:
                uz4 uz4Var = (uz4) obj;
                uz4 uz4Var2 = (uz4) obj2;
                RecyclerView recyclerView = uz4Var.d;
                if ((recyclerView == null) == (uz4Var2.d == null)) {
                    boolean z = uz4Var.a;
                    if (z == uz4Var2.a) {
                        int i2 = uz4Var2.b - uz4Var.b;
                        if (i2 == 0 && (i2 = uz4Var.c - uz4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return b((TLObject) obj).compareTo(b((TLObject) obj2));
            case 9:
                return ((fab) obj).d - ((fab) obj2).d;
            case 10:
                int a = a((ypc) obj);
                int a2 = a((ypc) obj2);
                if (a < a2) {
                    return -1;
                }
                return a > a2 ? 1 : 0;
            case 11:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 12:
                return ((wif) obj).b - ((wif) obj2).b;
            case 13:
                xif xifVar = (xif) ((View) obj).getLayoutParams();
                xif xifVar2 = (xif) ((View) obj2).getLayoutParams();
                boolean z2 = xifVar.a;
                return z2 != xifVar2.a ? z2 ? 1 : -1 : xifVar.e - xifVar2.e;
            case 14:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 15:
                tc4 tc4Var = (tc4) obj2;
                tc4 tc4Var2 = (tc4) obj;
                return !tc4Var2.a.equals(tc4Var.a) ? tc4Var2.a.compareTo(tc4Var.a) : Long.compare(tc4Var2.b(), tc4Var.b());
            case 16:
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

    public /* synthetic */ b27(byte b2) {
        this.a = b2;
    }
}
