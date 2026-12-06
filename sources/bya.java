// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bya implements ug3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public bya(char c) {
        this.a = c;
    }

    @Override // ug3
    public final void a(isb isbVar, isb isbVar2, int i) {
        ug3 ug3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                ug3Var = (ug3) linkedList.getFirst();
                break;
            } else {
                ug3Var = (ug3) it.next();
                if (ug3Var.c() <= i) {
                    break;
                }
            }
        }
        ug3Var.a(isbVar, isbVar2, i);
    }

    @Override // ug3
    public final char b() {
        return this.a;
    }

    @Override // ug3
    public final int c() {
        return this.b;
    }

    @Override // ug3
    public final int d(tg3 tg3Var, tg3 tg3Var2) {
        ug3 ug3Var;
        int i = tg3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                ug3Var = (ug3) linkedList.getFirst();
                break;
            }
            ug3Var = (ug3) it.next();
            if (ug3Var.c() <= i) {
                break;
            }
        }
        return ug3Var.d(tg3Var, tg3Var2);
    }

    @Override // ug3
    public final char e() {
        return this.a;
    }

    public final void f(ug3 ug3Var) {
        int c = ug3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((ug3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(ug3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(ug3Var);
        this.b = c;
    }
}
