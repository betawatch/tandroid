// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b12 {
    public int a = 1;
    public int b;
    public int c;
    public int d;
    public int e;

    public static void a(qrc qrcVar, int i, b12 b12Var) {
        if (qrcVar != null) {
            b12Var.a = gqg.l(qrcVar).length() + b12Var.a;
            int d = d(qrcVar) + i;
            if (d > b12Var.c) {
                b12Var.c = d;
            }
        }
    }

    public static void c(oic oicVar, int i, b12 b12Var) {
        int i2;
        if (oicVar != null) {
            if (i > b12Var.c) {
                b12Var.c = i;
            }
            a(oicVar.text, i, b12Var);
            if (oicVar instanceof vic) {
                a(((vic) oicVar).caption_text, i, b12Var);
                return;
            }
            if (oicVar instanceof ekc) {
                a(((ekc) oicVar).caption_text, i, b12Var);
                return;
            }
            int i3 = 0;
            if (oicVar instanceof wic) {
                wic wicVar = (wic) oicVar;
                a(wicVar.caption_text, i, b12Var);
                b12Var.b = wicVar.blocks.size() + b12Var.b;
                while (i3 < wicVar.blocks.size()) {
                    c(wicVar.blocks.get(i3), i + 1, b12Var);
                    i3++;
                }
                return;
            }
            if (oicVar instanceof ejc) {
                ejc ejcVar = (ejc) oicVar;
                a(ejcVar.title, i, b12Var);
                b12Var.b = ejcVar.blocks.size() + b12Var.b;
                while (i3 < ejcVar.blocks.size()) {
                    c(ejcVar.blocks.get(i3), i + 1, b12Var);
                    i3++;
                }
                return;
            }
            if (oicVar instanceof vjc) {
                vjc vjcVar = (vjc) oicVar;
                b12Var.b = vjcVar.items.size() + b12Var.b;
                for (int i4 = 0; i4 < vjcVar.items.size(); i4++) {
                    skc skcVar = vjcVar.items.get(i4);
                    int i5 = i + 1;
                    if (skcVar instanceof vkc) {
                        a(((vkc) skcVar).text, i5, b12Var);
                    } else if (skcVar instanceof tkc) {
                        ArrayList<oic> arrayList = ((tkc) skcVar).blocks;
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            c(arrayList.get(i6), i5, b12Var);
                        }
                    }
                }
                return;
            }
            if (oicVar instanceof yjc) {
                yjc yjcVar = (yjc) oicVar;
                b12Var.b = yjcVar.items.size() + b12Var.b;
                for (int i7 = 0; i7 < yjcVar.items.size(); i7++) {
                    xkc xkcVar = yjcVar.items.get(i7);
                    int i8 = i + 1;
                    if (xkcVar instanceof alc) {
                        a(((alc) xkcVar).text, i8, b12Var);
                    } else if (xkcVar instanceof ykc) {
                        ArrayList<oic> arrayList2 = ((ykc) xkcVar).blocks;
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            c(arrayList2.get(i9), i8, b12Var);
                        }
                    }
                }
                return;
            }
            if (oicVar instanceof kkc) {
                kkc kkcVar = (kkc) oicVar;
                a(kkcVar.title, i, b12Var);
                ArrayList<elc> arrayList3 = kkcVar.rows;
                if (arrayList3 != null) {
                    b12Var.b = arrayList3.size() + b12Var.b;
                    for (int i10 = 0; i10 < kkcVar.rows.size(); i10++) {
                        elc elcVar = kkcVar.rows.get(i10);
                        if (elcVar.cells != null) {
                            i2 = 0;
                            for (int i11 = 0; i11 < elcVar.cells.size(); i11++) {
                                dlc dlcVar = elcVar.cells.get(i11);
                                i2 += lqe.m(dlcVar);
                                a(dlcVar.text, i + 1, b12Var);
                            }
                        } else {
                            i2 = 0;
                        }
                        if (i2 > b12Var.e) {
                            b12Var.e = i2;
                        }
                    }
                    return;
                }
                return;
            }
            if (oicVar instanceof zic) {
                ArrayList<qkc> arrayList4 = ((zic) oicVar).buttons;
                if (arrayList4 != null) {
                    int size = arrayList4.size();
                    while (i3 < size) {
                        qkc qkcVar = arrayList4.get(i3);
                        i3++;
                        qkc qkcVar2 = qkcVar;
                        if (qkcVar2 != null) {
                            a(qkcVar2.text, i + 1, b12Var);
                        }
                    }
                    return;
                }
                return;
            }
            if (oicVar instanceof bjc) {
                rkc rkcVar = oicVar.caption;
                if (rkcVar != null) {
                    a(rkcVar.text, i, b12Var);
                    a(rkcVar.credit, i, b12Var);
                }
                ArrayList<oic> arrayList5 = ((bjc) oicVar).items;
                while (i3 < arrayList5.size()) {
                    c(arrayList5.get(i3), i + 1, b12Var);
                    i3++;
                }
                return;
            }
            if (oicVar instanceof gkc) {
                rkc rkcVar2 = oicVar.caption;
                if (rkcVar2 != null) {
                    a(rkcVar2.text, i, b12Var);
                    a(rkcVar2.credit, i, b12Var);
                }
                ArrayList<oic> arrayList6 = ((gkc) oicVar).items;
                while (i3 < arrayList6.size()) {
                    c(arrayList6.get(i3), i + 1, b12Var);
                    i3++;
                }
                return;
            }
            if (oicVar instanceof xjc) {
                String str = ((xjc) oicVar).source;
                if (str != null) {
                    b12Var.a = str.length() + b12Var.a;
                    return;
                }
                return;
            }
            rkc rkcVar3 = oicVar.caption;
            if (rkcVar3 == null) {
                return;
            }
            a(rkcVar3.text, i, b12Var);
            a(rkcVar3.credit, i, b12Var);
        }
    }

    public static int d(qrc qrcVar) {
        int i = 0;
        if (qrcVar == null || (qrcVar instanceof fsc) || (qrcVar instanceof psc) || (qrcVar instanceof bsc)) {
            return 0;
        }
        if (!(qrcVar instanceof asc)) {
            return d(qrcVar.text) + 1;
        }
        ArrayList<qrc> arrayList = ((asc) qrcVar).texts;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            qrc qrcVar2 = arrayList.get(i2);
            i2++;
            i = Math.max(i, d(qrcVar2));
        }
        return i;
    }

    public final boolean b() {
        int i = this.a;
        int i2 = 2;
        if ((i & 7) != 0) {
            int i3 = this.d;
            int i4 = this.b;
            if (((i3 > i4 ? 1 : i3 == i4 ? 2 : 4) & i) == 0) {
                return false;
            }
        }
        if ((i & jq7.w1) != 0) {
            int i5 = this.d;
            int i6 = this.c;
            if ((((i5 > i6 ? 1 : i5 == i6 ? 2 : 4) << 4) & i) == 0) {
                return false;
            }
        }
        if ((i & 1792) != 0) {
            int i7 = this.e;
            int i8 = this.b;
            if ((((i7 > i8 ? 1 : i7 == i8 ? 2 : 4) << 8) & i) == 0) {
                return false;
            }
        }
        if ((i & 28672) != 0) {
            int i9 = this.e;
            int i10 = this.c;
            if (i9 > i10) {
                i2 = 1;
            } else if (i9 != i10) {
                i2 = 4;
            }
            if ((i & (i2 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }

    public final void e(int i, int i2, int i3, int i4) {
        int max = Math.max(1, i3);
        int max2 = Math.max(0, i4);
        int max3 = Math.max(i2, max2);
        int max4 = Math.max(0, i - (max3 << 1));
        int i5 = (max - 1) * max2;
        int max5 = Math.max(0, (max4 - i5) / max);
        int max6 = Math.max(0, (max4 - (max5 * max)) - i5);
        int i6 = max6 / 2;
        this.a = max;
        this.b = max2;
        this.c = max5;
        this.d = max3 + i6;
        this.e = ((max6 - i6) + max3) - max2;
    }
}
