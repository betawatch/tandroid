// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ax3 extends p74 {
    public final /* synthetic */ byte X = 0;
    public final ala Y;
    public final /* synthetic */ FrameLayout Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax3(bx3 bx3Var) {
        super(100, true);
        this.Z = bx3Var;
        this.Y = new ala();
        this.O = new rv(this, (byte) 5);
    }

    @Override // p74
    public final ala B1(int i) {
        dsb dsbVar;
        ArrayList<esb> arrayList;
        qnc y;
        int i2;
        int i3;
        ArrayList<esb> arrayList2;
        dsb dsbVar2;
        byte b = this.X;
        FrameLayout frameLayout = this.Z;
        dsb dsbVar3 = null;
        r3 = null;
        ArrayList<esb> arrayList3 = null;
        switch (b) {
            case 0:
                ala alaVar = this.Y;
                alaVar.c = false;
                Object E = ((bx3) frameLayout).c.E(i);
                if (E instanceof ghb) {
                    ghb ghbVar = (ghb) E;
                    dsbVar = ghbVar.document;
                    if (dsbVar != null) {
                        arrayList = dsbVar.attributes;
                    } else {
                        scd scdVar = ghbVar.content;
                        if (scdVar != null) {
                            arrayList = scdVar.attributes;
                        } else {
                            scd scdVar2 = ghbVar.thumb;
                            arrayList = scdVar2 != null ? scdVar2.attributes : null;
                        }
                    }
                } else {
                    if (!(E instanceof dsb)) {
                        alaVar.c = true;
                        return alaVar;
                    }
                    dsbVar = (dsb) E;
                    arrayList = dsbVar.attributes;
                }
                alaVar.b = 100.0f;
                alaVar.a = 100.0f;
                alaVar.c = false;
                if (dsbVar != null && (y = sc4.y(dsbVar.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                    alaVar.a = i2;
                    alaVar.b = i3;
                }
                if (arrayList != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        esb esbVar = arrayList.get(i4);
                        if ((esbVar instanceof lsb) || (esbVar instanceof psb)) {
                            alaVar.a = esbVar.w;
                            alaVar.b = esbVar.h;
                        }
                    }
                }
                return alaVar;
            default:
                d24 d24Var = (d24) frameLayout;
                m14 m14Var = d24Var.n0;
                d89 adapter = d24Var.l0.getAdapter();
                m14 m14Var2 = d24Var.r0;
                if (adapter != m14Var2) {
                    if (m14Var.y.isEmpty()) {
                        arrayList2 = null;
                        return D1(dsbVar3, arrayList2);
                    }
                    ghb ghbVar2 = (ghb) m14Var.y.get(i);
                    dsbVar2 = ghbVar2.document;
                    if (dsbVar2 != null) {
                        arrayList3 = dsbVar2.attributes;
                    } else {
                        scd scdVar3 = ghbVar2.content;
                        if (scdVar3 != null) {
                            arrayList3 = scdVar3.attributes;
                        } else {
                            scd scdVar4 = ghbVar2.thumb;
                            if (scdVar4 != null) {
                                arrayList3 = scdVar4.attributes;
                            }
                        }
                    }
                    arrayList2 = arrayList3;
                    dsbVar3 = dsbVar2;
                    return D1(dsbVar3, arrayList2);
                }
                int i5 = m14Var2.L;
                if (i <= i5) {
                    if (i == i5) {
                        return null;
                    }
                    dsbVar3 = (dsb) d24Var.m1.get(i);
                    arrayList2 = dsbVar3.attributes;
                    return D1(dsbVar3, arrayList2);
                }
                ghb ghbVar3 = (ghb) m14Var2.y.get((i - i5) - 1);
                dsbVar2 = ghbVar3.document;
                if (dsbVar2 != null) {
                    arrayList3 = dsbVar2.attributes;
                } else {
                    scd scdVar5 = ghbVar3.content;
                    if (scdVar5 != null) {
                        arrayList3 = scdVar5.attributes;
                    } else {
                        scd scdVar6 = ghbVar3.thumb;
                        if (scdVar6 != null) {
                            arrayList3 = scdVar6.attributes;
                        }
                    }
                }
                arrayList2 = arrayList3;
                dsbVar3 = dsbVar2;
                return D1(dsbVar3, arrayList2);
        }
    }

    public final ala D1(dsb dsbVar, List list) {
        qnc y;
        int i;
        int i2;
        ala alaVar = this.Y;
        alaVar.b = 100.0f;
        alaVar.a = 100.0f;
        if (dsbVar != null && (y = sc4.y(dsbVar.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            alaVar.a = i;
            alaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                esb esbVar = (esb) list.get(i3);
                if ((esbVar instanceof lsb) || (esbVar instanceof psb)) {
                    alaVar.a = esbVar.w;
                    alaVar.b = esbVar.h;
                    break;
                }
            }
        }
        return alaVar;
    }

    @Override // k89
    public final int z() {
        switch (this.X) {
            case 0:
                return A();
            default:
                d24 d24Var = (d24) this.Z;
                d89 adapter = d24Var.l0.getAdapter();
                m14 m14Var = d24Var.n0;
                if (adapter == m14Var && m14Var.y.isEmpty()) {
                    return 0;
                }
                return A() - 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax3(d24 d24Var) {
        super(100, true);
        this.Z = d24Var;
        this.Y = new ala();
        this.O = new rv(this, (byte) 8);
    }
}
