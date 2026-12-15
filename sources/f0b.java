// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f0b implements kh3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public f0b(char c) {
        this.a = c;
    }

    @Override // kh3
    public final void a(uub uubVar, uub uubVar2, int i) {
        kh3 kh3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                kh3Var = (kh3) linkedList.getFirst();
                break;
            } else {
                kh3Var = (kh3) it.next();
                if (kh3Var.c() <= i) {
                    break;
                }
            }
        }
        kh3Var.a(uubVar, uubVar2, i);
    }

    @Override // kh3
    public final char b() {
        return this.a;
    }

    @Override // kh3
    public final int c() {
        return this.b;
    }

    @Override // kh3
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        kh3 kh3Var;
        int i = jh3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                kh3Var = (kh3) linkedList.getFirst();
                break;
            }
            kh3Var = (kh3) it.next();
            if (kh3Var.c() <= i) {
                break;
            }
        }
        return kh3Var.d(jh3Var, jh3Var2);
    }

    @Override // kh3
    public final char e() {
        return this.a;
    }

    public final void f(kh3 kh3Var) {
        int c = kh3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((kh3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(kh3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(kh3Var);
        this.b = c;
    }
}
