// default package

import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qla {
    public static final et9 g = new et9((byte) 12);
    public static final et9 h = new et9((byte) 13);
    public int d;
    public int e;
    public int f;
    public final pla[] b = new pla[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        pla plaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        pla[] plaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            plaVar = plaVarArr[i4];
        } else {
            plaVar = new pla();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        plaVar.a = i5;
        plaVar.b = i;
        plaVar.c = f;
        arrayList.add(plaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            pla plaVar2 = (pla) arrayList.get(0);
            int i8 = plaVar2.b;
            if (i8 <= i7) {
                this.e -= i8;
                arrayList.remove(0);
                int i9 = this.f;
                if (i9 < 5) {
                    this.f = i9 + 1;
                    plaVarArr[i9] = plaVar2;
                }
            } else {
                plaVar2.b = i8 - i7;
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
            pla plaVar = (pla) arrayList.get(i3);
            i2 += plaVar.b;
            if (i2 >= f) {
                return plaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((pla) b50.g(1, arrayList)).c;
    }
}
