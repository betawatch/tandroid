// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bw5 extends ugf {
    public int b;
    public Object c;
    public final /* synthetic */ byte d;
    public final Iterator e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bw5(jq5 jq5Var, jq5 jq5Var2) {
        this();
        this.d = (byte) 1;
        this.f = jq5Var2;
        this.e = jq5Var.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        d7i.q(this.b != 4);
        int F = qm8.F(this.b);
        if (F == 0) {
            return true;
        }
        if (F != 2) {
            this.b = 4;
            byte b = this.d;
            Object obj = null;
            Object obj2 = this.f;
            Iterator it = this.e;
            switch (b) {
                case 0:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((xl8) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                case 1:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((jq5) obj2).contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (!((yka) obj2).d.equals(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.b = 3;
                    break;
            }
            this.c = obj;
            if (this.b != 3) {
                this.b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            g65.o();
            return null;
        }
        this.b = 2;
        Object obj = this.c;
        this.c = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bw5(Iterator it, xl8 xl8Var) {
        this();
        this.d = (byte) 0;
        this.e = it;
        this.f = xl8Var;
    }

    public bw5() {
        super((byte) 0);
        this.b = 2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bw5(jq5 jq5Var, yka ykaVar) {
        this();
        this.d = (byte) 2;
        this.f = ykaVar;
        this.e = jq5Var.iterator();
    }
}
