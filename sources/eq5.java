// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eq5 extends ugf {
    public int b;
    public Object c;
    public final /* synthetic */ ugf d;

    public eq5(ugf ugfVar) {
        super((byte) 0);
        this.d = ugfVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            rt7 rt7Var = (rt7) this.d.next();
            this.c = rt7Var.a;
            i = rt7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
