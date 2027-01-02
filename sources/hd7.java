// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hd7 {
    public boolean b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int a = 0;
    public final int[] g = new int[6];
    public final int[] h = new int[6];

    public static hd7 a(xtb xtbVar) {
        if (!(xtbVar instanceof ztb)) {
            return null;
        }
        ztb ztbVar = (ztb) xtbVar;
        hd7 hd7Var = new hd7();
        hd7Var.c = -1;
        hd7Var.d = true;
        int i = ztbVar.edge_color | (-16777216);
        int[] iArr = hd7Var.g;
        iArr[0] = i;
        int i2 = ztbVar.center_color | (-16777216);
        iArr[1] = i2;
        iArr[2] = i;
        iArr[3] = i2;
        int i3 = ztbVar.text_color | (-16777216);
        iArr[4] = i3;
        iArr[5] = i3;
        System.arraycopy(iArr, 0, hd7Var.h, 0, 6);
        hd7Var.a = ztbVar.pattern_color | (-16777216);
        return hd7Var;
    }

    public static hd7 b(dkd dkdVar) {
        if (dkdVar == null) {
            return null;
        }
        hd7 hd7Var = new hd7();
        hd7Var.c = dkdVar.color_id;
        hd7Var.d = dkdVar.hidden;
        int i = dkdVar.flags;
        if ((i & 8) != 0) {
            hd7Var.e = dkdVar.channel_min_level;
        }
        if ((i & 16) != 0) {
            hd7Var.f = dkdVar.group_min_level;
        }
        System.arraycopy(p(dkdVar.colors), 0, hd7Var.g, 0, 6);
        System.arraycopy(p(dkdVar.dark_colors), 0, hd7Var.h, 0, 6);
        return hd7Var;
    }

    public static int[] p(ekd ekdVar) {
        ArrayList<Integer> arrayList;
        int[] iArr = new int[6];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        if (ekdVar instanceof gkd) {
            arrayList = ((gkd) ekdVar).colors;
        } else if (ekdVar instanceof fkd) {
            fkd fkdVar = (fkd) ekdVar;
            ArrayList<Integer> arrayList2 = fkdVar.palette_colors;
            ArrayList<Integer> arrayList3 = fkdVar.bg_colors;
            ArrayList<Integer> arrayList4 = fkdVar.story_colors;
            ArrayList<Integer> arrayList5 = new ArrayList<>();
            if (arrayList2 != null) {
                for (int i = 0; i < Math.min(2, arrayList2.size()); i++) {
                    arrayList5.add(arrayList2.get(i));
                }
            }
            if (arrayList3 != null) {
                for (int i2 = 0; i2 < Math.min(2, arrayList3.size()); i2++) {
                    arrayList5.add(arrayList3.get(i2));
                }
            }
            if (arrayList4 != null) {
                for (int i3 = 0; i3 < Math.min(2, arrayList4.size()); i3++) {
                    arrayList5.add(arrayList4.get(i3));
                }
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                Arrays.fill(iArr, arrayList.get(0).intValue() | (-16777216));
            }
            for (int i4 = 0; i4 < Math.min(6, arrayList.size()); i4++) {
                iArr[i4] = arrayList.get(i4).intValue() | (-16777216);
            }
        }
        return iArr;
    }

    public final int c(boolean z) {
        return o(z) ? j(z) : h(z);
    }

    public final int d(boolean z) {
        if (o(z)) {
            return (z ? this.h : this.g)[3];
        }
        return h(z);
    }

    public final int e(int i, ave aveVar) {
        int i2;
        if (i < 0 || i > 5) {
            return 0;
        }
        if (!this.b || (i2 = this.c) < 0 || i2 >= 7) {
            return (aveVar != null ? aveVar.a() : eve.I.o() ? this.h : this.g)[i];
        }
        return eve.u0(eve.l8[i2], aveVar);
    }

    public final int f() {
        return (eve.I.o() ? this.h : this.g)[0];
    }

    public final int g() {
        return (eve.I.o() ? this.h : this.g)[1];
    }

    public final int h(boolean z) {
        return (z ? this.h : this.g)[1];
    }

    public final int i() {
        return (eve.I.o() ? this.h : this.g)[2];
    }

    public final int j(boolean z) {
        return (z ? this.h : this.g)[2];
    }

    public final int k() {
        return (eve.I.o() ? this.h : this.g)[4];
    }

    public final int l(boolean z) {
        return z ? this.f : this.e;
    }

    public final int m(boolean z) {
        if (o(z)) {
            return (z ? this.h : this.g)[4];
        }
        return j(z);
    }

    public final int n(boolean z) {
        boolean o = o(z);
        int[] iArr = this.g;
        int[] iArr2 = this.h;
        if (o) {
            if (z) {
                iArr = iArr2;
            }
            return iArr[5];
        }
        if (z) {
            iArr = iArr2;
        }
        return iArr[3];
    }

    public final boolean o(boolean z) {
        int[] iArr = this.g;
        int[] iArr2 = this.h;
        int i = (z ? iArr2 : iArr)[5];
        if (z) {
            iArr = iArr2;
        }
        return i != iArr[0];
    }
}
