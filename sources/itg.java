// default package

import android.os.SystemClock;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class itg implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i66 b;
    public final /* synthetic */ bch c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ itg(i66 i66Var, bch bchVar, String str, boolean z, byte b) {
        this.a = b;
        this.b = i66Var;
        this.c = bchVar;
        this.d = str;
        this.e = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z;
        byte b = this.a;
        String str = this.d;
        bch bchVar = this.c;
        switch (b) {
            case 0:
                i66 i66Var = this.b;
                boolean z2 = this.e;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    ArrayList v = bchVar.v(str.substring(0, Math.min(str.length(), ex7.d3)));
                    Object[] objArr = new Object[4];
                    int size = v.size();
                    int i = 0;
                    int i2 = 0;
                    while (i < size) {
                        Object obj = v.get(i);
                        i++;
                        IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
                        ul9 ul9Var = new ul9((byte) 25, false);
                        ul9Var.c = identifiedLanguage.a;
                        ul9Var.b = Float.valueOf(identifiedLanguage.b);
                        zrh zrhVar = new zrh(ul9Var);
                        int i3 = i2 + 1;
                        int length = objArr.length;
                        if (length < i3) {
                            int i4 = length + (length >> 1) + 1;
                            if (i4 < i3) {
                                i4 = Integer.highestOneBit(i2) << 1;
                            }
                            if (i4 < 0) {
                                i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            objArr = Arrays.copyOf(objArr, i4);
                        }
                        objArr[i2] = zrhVar;
                        i2 = i3;
                    }
                    q8b q8bVar = new q8b((byte) 23);
                    q8bVar.b = dli.m(i2, objArr);
                    z = z2;
                    try {
                        i66Var.f(elapsedRealtime, z, new sth(q8bVar), null, wmh.b);
                        return v;
                    } catch (RuntimeException e) {
                        e = e;
                        i66Var.f(elapsedRealtime, z, null, null, wmh.c);
                        throw e;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    z = z2;
                }
            default:
                i66 i66Var2 = this.b;
                boolean z3 = this.e;
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                try {
                    String u = bchVar.u(str.substring(0, Math.min(str.length(), ex7.d3)));
                    tjg tjgVar = new tjg();
                    ul9 ul9Var2 = new ul9((byte) 25, false);
                    ul9Var2.c = u;
                    tjgVar.a = new zrh(ul9Var2);
                    i66Var2.f(elapsedRealtime2, z3, null, new cth(tjgVar), wmh.b);
                    return u;
                } catch (RuntimeException e3) {
                    i66Var2.f(elapsedRealtime2, z3, null, null, wmh.c);
                    throw e3;
                }
        }
    }
}
