// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bw2 implements wch {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public bw2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (wch) this.c;
                if (obj == qh7.f) {
                    obj = tm6.p("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return tm6.p("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // wch
    public final Object zza() {
        wch wchVar = (wch) this.c;
        qh7 qh7Var = qh7.f;
        if (wchVar != qh7Var) {
            synchronized (this) {
                if (((wch) this.c) != qh7Var) {
                    Object zza = ((wch) this.c).zza();
                    this.b = zza;
                    this.c = qh7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ bw2(byte b) {
        this.a = b;
    }
}
