// default package

import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m5b {
    public static final sea g = new sea((byte) 8);
    public static final sea h = new sea((byte) 9);
    public int d;
    public int e;
    public int f;
    public final l5b[] b = new l5b[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        l5b l5bVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        l5b[] l5bVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            l5bVar = l5bVarArr[i4];
        } else {
            l5bVar = new l5b();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        l5bVar.a = i5;
        l5bVar.b = i;
        l5bVar.c = f;
        arrayList.add(l5bVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            l5b l5bVar2 = (l5b) arrayList.get(0);
            int i8 = l5bVar2.b;
            if (i8 <= i7) {
                this.e -= i8;
                arrayList.remove(0);
                int i9 = this.f;
                if (i9 < 5) {
                    this.f = i9 + 1;
                    l5bVarArr[i9] = l5bVar2;
                }
            } else {
                l5bVar2.b = i8 - i7;
                this.e -= i7;
            }
        }
    }

    public final float b() {
        int i = this.c;
        ArrayList arrayList = this.a;
        if (i != 0) {
            Collections.sort(arrayList, h);
            this.c = 0;
        }
        float f = 0.5f * this.e;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            l5b l5bVar = (l5b) arrayList.get(i3);
            i2 += l5bVar.b;
            if (i2 >= f) {
                return l5bVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((l5b) w50.g(1, arrayList)).c;
    }
}
