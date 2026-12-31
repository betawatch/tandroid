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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ey6 implements Comparator {
    public static final ey6 b = new ey6((byte) 0);
    public static final ey6 c = new ey6((byte) 1);
    public static final ey6 d = new ey6((byte) 2);
    public static final /* synthetic */ ey6 e = new ey6((byte) 3);
    public static final /* synthetic */ ey6 f = new ey6((byte) 14);
    public static final /* synthetic */ ey6 h = new ey6((byte) 15);
    public final /* synthetic */ byte a;

    public ey6(x68 x68Var) {
        this.a = (byte) 10;
    }

    public static String b(TLObject tLObject) {
        if (!(tLObject instanceof s8d)) {
            return tLObject instanceof iqb ? ((iqb) tLObject).title : "";
        }
        s8d s8dVar = (s8d) tLObject;
        return uv2.m(0, s8dVar.first_name, s8dVar.last_name);
    }

    public final int a(huc hucVar) {
        if (hucVar instanceof iuc) {
            return 0;
        }
        if (hucVar instanceof muc) {
            return 1;
        }
        if (hucVar instanceof nuc) {
            return 2;
        }
        if (hucVar instanceof ouc) {
            return 3;
        }
        if (hucVar instanceof puc) {
            return 4;
        }
        if (hucVar instanceof quc) {
            return 5;
        }
        if (hucVar instanceof kuc) {
            return 6;
        }
        if (hucVar instanceof luc) {
            return 7;
        }
        if (hucVar instanceof juc) {
            return x68.p1(((juc) hucVar).field);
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
                return ((xz6) obj).d.compareToIgnoreCase(((xz6) obj2).d);
            case 1:
                return ((xz6) obj).d.compareToIgnoreCase(((xz6) obj2).d);
            case 2:
                return ((xz6) obj).d.compareToIgnoreCase(((xz6) obj2).d);
            case 3:
                ((phg) obj2).getClass();
                ((phg) obj).getClass();
                return 0;
            case 4:
                return ((gm2) obj2).b() - ((gm2) obj).b();
            case 5:
                kq3 kq3Var = (kq3) obj;
                kq3 kq3Var2 = (kq3) obj2;
                int i = kq3Var.a - kq3Var2.a;
                return i == 0 ? kq3Var.b - kq3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof xq3 ? ((xq3) runnable2).a : 1) - (runnable instanceof xq3 ? ((xq3) runnable).a : 1);
            case 7:
                ex4 ex4Var = (ex4) obj;
                ex4 ex4Var2 = (ex4) obj2;
                RecyclerView recyclerView = ex4Var.d;
                if ((recyclerView == null) == (ex4Var2.d == null)) {
                    boolean z = ex4Var.a;
                    if (z == ex4Var2.a) {
                        int i2 = ex4Var2.b - ex4Var.b;
                        if (i2 == 0 && (i2 = ex4Var.c - ex4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return b((TLObject) obj).compareTo(b((TLObject) obj2));
            case 9:
                return ((h3b) obj).d - ((h3b) obj2).d;
            case 10:
                int a = a((huc) obj);
                int a2 = a((huc) obj2);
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
                return ((arf) obj).b - ((arf) obj2).b;
            case 13:
                brf brfVar = (brf) ((View) obj).getLayoutParams();
                brf brfVar2 = (brf) ((View) obj2).getLayoutParams();
                boolean z2 = brfVar.a;
                return z2 != brfVar2.a ? z2 ? 1 : -1 : brfVar.e - brfVar2.e;
            case 14:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 15:
                sa4 sa4Var = (sa4) obj2;
                sa4 sa4Var2 = (sa4) obj;
                return !sa4Var2.a.equals(sa4Var.a) ? sa4Var2.a.compareTo(sa4Var.a) : Long.compare(sa4Var2.b(), sa4Var.b());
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

    public /* synthetic */ ey6(byte b2) {
        this.a = b2;
    }
}
