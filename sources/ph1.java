// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ph1 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public vsd h;
    public int i = 0;
    public long j;
    public jlb k;
    public boolean l;
    public boolean m;

    public final void a(vsd vsdVar) {
        this.h = vsdVar;
        this.i = 0;
        this.g = 0;
        this.d = false;
        this.a = false;
        this.e = false;
        this.c = 0L;
        if (vsdVar.my_boosts.isEmpty()) {
            this.b = true;
        }
        ArrayList<vhc> arrayList = vsdVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            vhc vhcVar = arrayList.get(i);
            i++;
            if (this.j == pth.n(vhcVar.peer)) {
                this.i++;
            }
        }
        if (this.i > 0) {
            this.d = true;
        }
        ArrayList<vhc> arrayList2 = vsdVar.my_boosts;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            vhc vhcVar2 = arrayList2.get(i2);
            i2++;
            vhc vhcVar3 = vhcVar2;
            if (vhcVar3.peer == null) {
                this.g = vhcVar3.slot;
                break;
            }
        }
        if (this.g == 0) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList<vhc> arrayList4 = vsdVar.my_boosts;
            int size3 = arrayList4.size();
            int i3 = 0;
            while (i3 < size3) {
                vhc vhcVar4 = arrayList4.get(i3);
                i3++;
                vhc vhcVar5 = vhcVar4;
                ylc ylcVar = vhcVar5.peer;
                if (ylcVar != null && pth.n(ylcVar) != (-this.k.id)) {
                    arrayList3.add(vhcVar5);
                }
            }
            if (arrayList3.size() == 1 && ((vhc) arrayList3.get(0)).cooldown_until_date == 0) {
                vhc vhcVar6 = (vhc) arrayList3.get(0);
                this.c = pth.n(vhcVar6.peer);
                this.g = vhcVar6.slot;
                this.a = true;
            } else if (arrayList3.size() >= 1) {
                this.e = true;
                if (!cp0.k()) {
                    vhc vhcVar7 = (vhc) arrayList3.get(0);
                    this.c = pth.n(vhcVar7.peer);
                    this.g = vhcVar7.slot;
                }
                this.a = true;
            } else {
                this.a = false;
            }
        } else {
            this.a = true;
        }
        if (this.m) {
            this.a = false;
        }
    }
}
