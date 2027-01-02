// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class dt6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;

    public /* synthetic */ dt6(ut6 ut6Var, boolean z, jpd jpdVar, int i, String str, boolean z2) {
        this.e = ut6Var;
        this.c = z;
        this.f = jpdVar;
        this.b = i;
        this.h = str;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Serializable serializable = this.h;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ut6 ut6Var = (ut6) obj2;
                jpd jpdVar = (jpd) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    if (jpdVar == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        pm.i3(new ss6(ut6Var, str, this.d, (byte) 1), (jpdVar != null || z) ? 0L : 1000L);
                        if (jpdVar == null) {
                        }
                    }
                }
                if (jpdVar == null) {
                    if (!z) {
                        ut6Var.K1(str, null, i);
                        break;
                    }
                } else {
                    if (!z) {
                        ut6Var.K1(str, jpdVar, i);
                    }
                    pm.h3(new yh6(ut6Var, str, jpdVar, (byte) 14));
                    break;
                }
                break;
            case 1:
                ((u27) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                break;
            default:
                pm.h3(new x7b(eve.o1((zue) obj2, (String) serializable, this.b, this.c, (dsb) obj, this.d), (byte) 18));
                break;
        }
    }

    public /* synthetic */ dt6(u27 u27Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = u27Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public /* synthetic */ dt6(zue zueVar, String str, int i, boolean z, dsb dsbVar, boolean z2) {
        this.e = zueVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = dsbVar;
        this.d = z2;
    }
}
