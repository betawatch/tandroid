// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gwa implements pg3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public gwa(char c) {
        this.a = c;
    }

    @Override // pg3
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        pg3 pg3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                pg3Var = (pg3) linkedList.getFirst();
                break;
            } else {
                pg3Var = (pg3) it.next();
                if (pg3Var.c() <= i) {
                    break;
                }
            }
        }
        pg3Var.a(oqbVar, oqbVar2, i);
    }

    @Override // pg3
    public final char b() {
        return this.a;
    }

    @Override // pg3
    public final int c() {
        return this.b;
    }

    @Override // pg3
    public final int d(og3 og3Var, og3 og3Var2) {
        pg3 pg3Var;
        int i = og3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                pg3Var = (pg3) linkedList.getFirst();
                break;
            }
            pg3Var = (pg3) it.next();
            if (pg3Var.c() <= i) {
                break;
            }
        }
        return pg3Var.d(og3Var, og3Var2);
    }

    @Override // pg3
    public final char e() {
        return this.a;
    }

    public final void f(pg3 pg3Var) {
        int c = pg3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((pg3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(pg3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(pg3Var);
        this.b = c;
    }
}
