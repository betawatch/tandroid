// default package

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t8b implements vk3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public t8b(char c) {
        this.a = c;
    }

    @Override // vk3
    public final void a(wmd wmdVar, wmd wmdVar2, int i) {
        vk3 vk3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                vk3Var = (vk3) linkedList.getFirst();
                break;
            } else {
                vk3Var = (vk3) it.next();
                if (vk3Var.c() <= i) {
                    break;
                }
            }
        }
        vk3Var.a(wmdVar, wmdVar2, i);
    }

    @Override // vk3
    public final char b() {
        return this.a;
    }

    @Override // vk3
    public final int c() {
        return this.b;
    }

    @Override // vk3
    public final int d(uk3 uk3Var, uk3 uk3Var2) {
        vk3 vk3Var;
        int i = uk3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                vk3Var = (vk3) linkedList.getFirst();
                break;
            }
            vk3Var = (vk3) it.next();
            if (vk3Var.c() <= i) {
                break;
            }
        }
        return vk3Var.d(uk3Var, uk3Var2);
    }

    @Override // vk3
    public final char e() {
        return this.a;
    }

    public final void f(vk3 vk3Var) {
        int c = vk3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((vk3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(vk3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(vk3Var);
        this.b = c;
    }
}
