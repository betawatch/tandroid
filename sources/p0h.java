// default package

import android.os.SystemClock;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class p0h implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u06 b;
    public final /* synthetic */ ijh c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ p0h(u06 u06Var, ijh ijhVar, String str, boolean z, byte b) {
        this.a = b;
        this.b = u06Var;
        this.c = ijhVar;
        this.d = str;
        this.e = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z;
        ArrayList w;
        abb abbVar;
        byte b = this.a;
        int i = 0;
        String str = this.d;
        ijh ijhVar = this.c;
        switch (b) {
            case 0:
                u06 u06Var = this.b;
                boolean z2 = this.e;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    w = ijhVar.w(str.substring(0, Math.min(str.length(), jq7.d3)));
                    Object[] objArr = new Object[4];
                    int size = w.size();
                    int i2 = 0;
                    while (i < size) {
                        Object obj = w.get(i);
                        i++;
                        IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
                        slg slgVar = new slg();
                        slgVar.b = identifiedLanguage.a;
                        slgVar.a = Float.valueOf(identifiedLanguage.b);
                        gzh gzhVar = new gzh(slgVar);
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
                        objArr[i2] = gzhVar;
                        i2 = i3;
                    }
                    abbVar = new abb((byte) 21);
                    abbVar.b = hsi.m(i2, objArr);
                    z = z2;
                } catch (RuntimeException e) {
                    e = e;
                    z = z2;
                }
                try {
                    u06Var.f(elapsedRealtime, z, new z0i(abbVar), null, duh.b);
                    return w;
                } catch (RuntimeException e2) {
                    e = e2;
                    u06Var.f(elapsedRealtime, z, null, null, duh.c);
                    throw e;
                }
            default:
                u06 u06Var2 = this.b;
                boolean z3 = this.e;
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                try {
                    String v = ijhVar.v(str.substring(0, Math.min(str.length(), jq7.d3)));
                    pcb pcbVar = new pcb((byte) 17);
                    slg slgVar2 = new slg();
                    slgVar2.b = v;
                    pcbVar.b = new gzh(slgVar2);
                    u06Var2.f(elapsedRealtime2, z3, null, new j0i(pcbVar), duh.b);
                    return v;
                } catch (RuntimeException e3) {
                    u06Var2.f(elapsedRealtime2, z3, null, null, duh.c);
                    throw e3;
                }
        }
    }
}
