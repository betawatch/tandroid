// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mv6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable h;

    public /* synthetic */ mv6(cw6 cw6Var, boolean z, dpd dpdVar, int i, String str, boolean z2) {
        this.e = cw6Var;
        this.c = z;
        this.f = dpdVar;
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
                cw6 cw6Var = (cw6) obj2;
                dpd dpdVar = (dpd) obj;
                String str = (String) serializable;
                boolean z = this.c;
                int i = this.b;
                if (z) {
                    if (dpdVar == null || Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                        pm.i3(new bv6(cw6Var, str, this.d, (byte) 1), (dpdVar != null || z) ? 0L : 1000L);
                        if (dpdVar == null) {
                        }
                    }
                }
                if (dpdVar == null) {
                    if (!z) {
                        cw6Var.K1(str, null, i);
                        break;
                    }
                } else {
                    if (!z) {
                        cw6Var.K1(str, dpdVar, i);
                    }
                    pm.h3(new dk6(cw6Var, str, dpdVar, (byte) 14));
                    break;
                }
                break;
            case 1:
                ((d57) obj2).U((CharSequence) obj, this.b, (ArrayList) serializable, this.c, this.d);
                break;
            default:
                pm.h3(new ocb(ave.o1((vue) obj2, (String) serializable, this.b, this.c, (TLRPC.Document) obj, this.d), (byte) 19));
                break;
        }
    }

    public /* synthetic */ mv6(d57 d57Var, CharSequence charSequence, int i, ArrayList arrayList, boolean z, boolean z2) {
        this.e = d57Var;
        this.f = charSequence;
        this.b = i;
        this.h = arrayList;
        this.c = z;
        this.d = z2;
    }

    public /* synthetic */ mv6(vue vueVar, String str, int i, boolean z, TLRPC.Document document, boolean z2) {
        this.e = vueVar;
        this.h = str;
        this.b = i;
        this.c = z;
        this.f = document;
        this.d = z2;
    }
}
