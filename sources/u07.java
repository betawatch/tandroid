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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u07 implements Comparator {
    public static final u07 b = new u07((byte) 0);
    public static final u07 c = new u07((byte) 1);
    public static final u07 d = new u07((byte) 2);
    public static final /* synthetic */ u07 e = new u07((byte) 3);
    public static final /* synthetic */ u07 f = new u07((byte) 14);
    public static final /* synthetic */ u07 h = new u07((byte) 15);
    public final /* synthetic */ byte a;

    public u07(u98 u98Var) {
        this.a = (byte) 10;
    }

    public static String b(TLObject tLObject) {
        if (!(tLObject instanceof qzc)) {
            return tLObject instanceof tub ? ((tub) tLObject).title : "";
        }
        qzc qzcVar = (qzc) tLObject;
        return hx2.m(0, qzcVar.first_name, qzcVar.last_name);
    }

    public final int a(gnc gncVar) {
        if (gncVar instanceof hnc) {
            return 0;
        }
        if (gncVar instanceof lnc) {
            return 1;
        }
        if (gncVar instanceof mnc) {
            return 2;
        }
        if (gncVar instanceof nnc) {
            return 3;
        }
        if (gncVar instanceof onc) {
            return 4;
        }
        if (gncVar instanceof pnc) {
            return 5;
        }
        if (gncVar instanceof jnc) {
            return 6;
        }
        if (gncVar instanceof knc) {
            return 7;
        }
        if (gncVar instanceof inc) {
            return u98.p1(((inc) gncVar).field);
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
                return ((o27) obj).d.compareToIgnoreCase(((o27) obj2).d);
            case 1:
                return ((o27) obj).d.compareToIgnoreCase(((o27) obj2).d);
            case 2:
                return ((o27) obj).d.compareToIgnoreCase(((o27) obj2).d);
            case 3:
                ((g6g) obj2).getClass();
                ((g6g) obj).getClass();
                return 0;
            case 4:
                return ((tn2) obj2).b() - ((tn2) obj).b();
            case 5:
                zr3 zr3Var = (zr3) obj;
                zr3 zr3Var2 = (zr3) obj2;
                int i = zr3Var.a - zr3Var2.a;
                return i == 0 ? zr3Var.b - zr3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof ms3 ? ((ms3) runnable2).a : 1) - (runnable instanceof ms3 ? ((ms3) runnable).a : 1);
            case 7:
                tz4 tz4Var = (tz4) obj;
                tz4 tz4Var2 = (tz4) obj2;
                RecyclerView recyclerView = tz4Var.d;
                if ((recyclerView == null) == (tz4Var2.d == null)) {
                    boolean z = tz4Var.a;
                    if (z == tz4Var2.a) {
                        int i2 = tz4Var2.b - tz4Var.b;
                        if (i2 == 0 && (i2 = tz4Var.c - tz4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return b((TLObject) obj).compareTo(b((TLObject) obj2));
            case 9:
                return ((m8b) obj).d - ((m8b) obj2).d;
            case 10:
                int a = a((gnc) obj);
                int a2 = a((gnc) obj2);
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
                return ((zef) obj).b - ((zef) obj2).b;
            case 13:
                aff affVar = (aff) ((View) obj).getLayoutParams();
                aff affVar2 = (aff) ((View) obj2).getLayoutParams();
                boolean z2 = affVar.a;
                return z2 != affVar2.a ? z2 ? 1 : -1 : affVar.e - affVar2.e;
            case 14:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 15:
                sc4 sc4Var = (sc4) obj2;
                sc4 sc4Var2 = (sc4) obj;
                return !sc4Var2.a.equals(sc4Var.a) ? sc4Var2.a.compareTo(sc4Var.a) : Long.compare(sc4Var2.b(), sc4Var.b());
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

    public /* synthetic */ u07(byte b2) {
        this.a = b2;
    }
}
