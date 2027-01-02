// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gc4 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ gc4(sc4 sc4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = sc4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sc4 sc4Var = (sc4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                le4 le4Var = z ? (le4) sc4Var.n.get(str) : (le4) sc4Var.h.get(str);
                if (le4Var != null) {
                    Utilities.d.b(new j50((Object) le4Var, (Object) f, j2, j, (byte) 3));
                    break;
                } else if (j2 != 0) {
                    sc4Var.y.put(str, Long.valueOf(j2));
                    break;
                }
                break;
            default:
                o3b o3bVar = (o3b) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                nmc nmcVar = (nmc) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                o3bVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    nmcVar = o3bVar.x(j4);
                }
                if (nmcVar != null) {
                    byte b = 0;
                    if (tLObject instanceof ntd) {
                        ntd ntdVar = (ntd) tLObject;
                        for (int i = 0; i < ntdVar.stories.size(); i++) {
                            for (int i2 = 0; i2 < nmcVar.stories.size(); i2++) {
                                if (nmcVar.stories.get(i2).id == ntdVar.stories.get(i).id) {
                                    nmcVar.stories.set(i2, ntdVar.stories.get(i));
                                    o3bVar.Y(j4, ntdVar.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            z3b z3bVar = o3bVar.k;
                            z3bVar.b.a.b(new y3b(z3bVar, nmcVar, b));
                        }
                    }
                    jq7.f(o3bVar.a).k(jq7.E5, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gc4(o3b o3bVar, long j, boolean z, nmc nmcVar, long j2, TLObject tLObject) {
        this.e = o3bVar;
        this.b = j;
        this.c = z;
        this.f = nmcVar;
        this.d = j2;
        this.h = tLObject;
    }
}
