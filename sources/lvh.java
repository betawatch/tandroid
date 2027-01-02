// default package

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class lvh {
    public static yt6 a(p63 p63Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        v63 v63Var;
        wza wzaVar = new wza(p63Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        d7i.l(parse, "The uri must be set.");
        v63 v63Var2 = new v63(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        v63 v63Var3 = v63Var2;
        while (true) {
            try {
                t63 t63Var = new t63(wzaVar, v63Var3);
                try {
                    b = l61.b(t63Var);
                    v63Var = v63Var2;
                } catch (ak5 e) {
                    e = e;
                }
                try {
                    rb6 rb6Var = new rb6(-1L, v63Var, SystemClock.elapsedRealtime());
                    rb6Var.d = wzaVar.c;
                    rb6Var.e = wzaVar.d;
                    rb6Var.g = b.length;
                    sb6 sb6Var = new sb6(rb6Var);
                    nf3 nf3Var = new nf3((Object) b, (byte) 21);
                    nf3Var.c = sb6Var;
                    yt6 yt6Var = new yt6(nf3Var);
                    ojf.h(t63Var);
                    return yt6Var;
                } catch (ak5 e2) {
                    e = e2;
                    v63Var2 = v63Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 == null) {
                            throw e;
                        }
                        i++;
                        u63 a = v63Var3.a();
                        a.a = Uri.parse(str2);
                        v63Var3 = a.a();
                        ojf.h(t63Var);
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        ojf.h(t63Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    ojf.h(t63Var);
                    throw th32;
                }
                ojf.h(t63Var);
            } catch (Exception e3) {
                throw new zt6(v63Var2, wzaVar.c, wzaVar.a.getResponseHeaders(), wzaVar.b, e3);
            }
        }
    }

    public static boolean b(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean c(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
