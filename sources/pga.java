// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pga {
    public boolean g;
    public boolean h;
    public int k;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public boolean r;
    public boolean s;
    public final ArrayList a = new ArrayList();
    public final SparseArray[] b = {new SparseArray(), new SparseArray()};
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final int[] f = {0, 0};
    public final boolean[] i = {false, true};
    public final int[] j = {0, 0};
    public boolean l = true;
    public byte q = 0;
    public final r89 t = new r89();

    public final boolean a(n57 n57Var, int i, boolean z, boolean z2) {
        SparseArray[] sparseArrayArr = this.b;
        SparseArray sparseArray = sparseArrayArr[i];
        int j1 = n57Var.j1();
        String str = n57Var.Y;
        if (sparseArray.indexOfKey(j1) >= 0) {
            return false;
        }
        HashMap hashMap = this.d;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
            ArrayList arrayList2 = this.c;
            if (z) {
                arrayList2.add(0, str);
            } else {
                arrayList2.add(str);
            }
        }
        ArrayList arrayList3 = this.a;
        if (z) {
            arrayList.add(0, n57Var);
            arrayList3.add(0, n57Var);
        } else {
            arrayList.add(n57Var);
            arrayList3.add(n57Var);
        }
        sparseArrayArr[i].put(n57Var.j1(), n57Var);
        int[] iArr = this.j;
        if (z2) {
            iArr[i] = Math.max(n57Var.j1(), iArr[i]);
            this.k = Math.min(n57Var.j1(), this.k);
        } else if (n57Var.j1() > 0) {
            iArr[i] = Math.min(n57Var.j1(), iArr[i]);
            this.k = Math.max(n57Var.j1(), this.k);
        }
        if (!this.r && n57.Z4(n57Var.k)) {
            this.r = true;
        }
        if (!this.s && n57.f4(n57Var.k)) {
            this.s = true;
        }
        return true;
    }

    public final n57 b(int i, int i2) {
        SparseArray[] sparseArrayArr = this.b;
        n57 n57Var = (n57) sparseArrayArr[i2].get(i);
        if (n57Var == null) {
            return null;
        }
        String str = n57Var.Y;
        HashMap hashMap = this.d;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            return null;
        }
        arrayList.remove(n57Var);
        this.a.remove(n57Var);
        sparseArrayArr[i2].remove(n57Var.j1());
        if (arrayList.isEmpty()) {
            hashMap.remove(str);
            this.c.remove(str);
        }
        int[] iArr = this.f;
        int i3 = iArr[i2] - 1;
        iArr[i2] = i3;
        if (i3 < 0) {
            iArr[i2] = 0;
        }
        return n57Var;
    }

    public final int c() {
        int[] iArr = this.f;
        return iArr[0] + iArr[1];
    }

    public final void d(int i, int i2, int i3) {
        SparseArray[] sparseArrayArr = this.b;
        n57 n57Var = (n57) sparseArrayArr[i].get(i2);
        if (n57Var != null) {
            sparseArrayArr[i].remove(i2);
            sparseArrayArr[i].put(i3, n57Var);
            n57Var.k.id = i3;
            int[] iArr = this.j;
            iArr[i] = Math.min(i3, iArr[i]);
        }
    }
}
