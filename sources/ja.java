// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ja extends rpe {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ja(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // rpe
    public final boolean a(int i, int i2) {
        switch (this.a) {
            case 0:
                ka kaVar = (ka) this.b.get(i);
                ka kaVar2 = (ka) this.c.get(i2);
                if (kaVar.a != kaVar2.a) {
                    return false;
                }
                return kaVar.a(kaVar2);
            default:
                return true;
        }
    }

    @Override // rpe
    public final boolean b(int i, int i2) {
        switch (this.a) {
            case 0:
                ka kaVar = (ka) this.b.get(i);
                ka kaVar2 = (ka) this.c.get(i2);
                if (kaVar.a == kaVar2.a) {
                    return kaVar.equals(kaVar2);
                }
                return false;
            default:
                i6c i6cVar = (i6c) this.b.get(i);
                i6c i6cVar2 = (i6c) this.c.get(i2);
                return i6cVar.a == i6cVar2.a && Objects.equals(i6cVar.b, i6cVar2.b);
        }
    }

    @Override // rpe
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // rpe
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ja() {
    }
}
