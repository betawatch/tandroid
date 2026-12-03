// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fwa implements og3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public fwa(char c) {
        this.a = c;
    }

    @Override // og3
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        og3 og3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                og3Var = (og3) linkedList.getFirst();
                break;
            } else {
                og3Var = (og3) it.next();
                if (og3Var.c() <= i) {
                    break;
                }
            }
        }
        og3Var.a(oqbVar, oqbVar2, i);
    }

    @Override // og3
    public final char b() {
        return this.a;
    }

    @Override // og3
    public final int c() {
        return this.b;
    }

    @Override // og3
    public final int d(ng3 ng3Var, ng3 ng3Var2) {
        og3 og3Var;
        int i = ng3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                og3Var = (og3) linkedList.getFirst();
                break;
            }
            og3Var = (og3) it.next();
            if (og3Var.c() <= i) {
                break;
            }
        }
        return og3Var.d(ng3Var, ng3Var2);
    }

    @Override // og3
    public final char e() {
        return this.a;
    }

    public final void f(og3 og3Var) {
        int c = og3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((og3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(og3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(og3Var);
        this.b = c;
    }
}
