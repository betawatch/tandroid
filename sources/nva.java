// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nva implements vf3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public nva(char c) {
        this.a = c;
    }

    @Override // vf3
    public final void a(vpb vpbVar, vpb vpbVar2, int i) {
        vf3 vf3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                vf3Var = (vf3) linkedList.getFirst();
                break;
            } else {
                vf3Var = (vf3) it.next();
                if (vf3Var.c() <= i) {
                    break;
                }
            }
        }
        vf3Var.a(vpbVar, vpbVar2, i);
    }

    @Override // vf3
    public final char b() {
        return this.a;
    }

    @Override // vf3
    public final int c() {
        return this.b;
    }

    @Override // vf3
    public final int d(uf3 uf3Var, uf3 uf3Var2) {
        vf3 vf3Var;
        int i = uf3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                vf3Var = (vf3) linkedList.getFirst();
                break;
            }
            vf3Var = (vf3) it.next();
            if (vf3Var.c() <= i) {
                break;
            }
        }
        return vf3Var.d(uf3Var, uf3Var2);
    }

    @Override // vf3
    public final char e() {
        return this.a;
    }

    public final void f(vf3 vf3Var) {
        int c = vf3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((vf3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(vf3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(vf3Var);
        this.b = c;
    }
}
