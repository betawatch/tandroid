// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i0b {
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
    public final io9 t = new io9();

    public final boolean a(hh7 hh7Var, int i, boolean z, boolean z2) {
        SparseArray[] sparseArrayArr = this.b;
        SparseArray sparseArray = sparseArrayArr[i];
        int i1 = hh7Var.i1();
        String str = hh7Var.Y;
        if (sparseArray.indexOfKey(i1) >= 0) {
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
            arrayList.add(0, hh7Var);
            arrayList3.add(0, hh7Var);
        } else {
            arrayList.add(hh7Var);
            arrayList3.add(hh7Var);
        }
        sparseArrayArr[i].put(hh7Var.i1(), hh7Var);
        int[] iArr = this.j;
        if (z2) {
            iArr[i] = Math.max(hh7Var.i1(), iArr[i]);
            this.k = Math.min(hh7Var.i1(), this.k);
        } else if (hh7Var.i1() > 0) {
            iArr[i] = Math.min(hh7Var.i1(), iArr[i]);
            this.k = Math.max(hh7Var.i1(), this.k);
        }
        if (!this.r && hh7.X4(hh7Var.k)) {
            this.r = true;
        }
        if (!this.s && hh7.d4(hh7Var.k)) {
            this.s = true;
        }
        return true;
    }

    public final hh7 b(int i, int i2) {
        SparseArray[] sparseArrayArr = this.b;
        hh7 hh7Var = (hh7) sparseArrayArr[i2].get(i);
        if (hh7Var == null) {
            return null;
        }
        String str = hh7Var.Y;
        HashMap hashMap = this.d;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            return null;
        }
        arrayList.remove(hh7Var);
        this.a.remove(hh7Var);
        sparseArrayArr[i2].remove(hh7Var.i1());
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
        return hh7Var;
    }

    public final int c() {
        int[] iArr = this.f;
        return iArr[0] + iArr[1];
    }

    public final void d(int i, int i2, int i3) {
        SparseArray[] sparseArrayArr = this.b;
        hh7 hh7Var = (hh7) sparseArrayArr[i].get(i2);
        if (hh7Var != null) {
            sparseArrayArr[i].remove(i2);
            sparseArrayArr[i].put(i3, hh7Var);
            hh7Var.k.id = i3;
            int[] iArr = this.j;
            iArr[i] = Math.min(i3, iArr[i]);
        }
    }
}
