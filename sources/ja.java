// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                h6c h6cVar = (h6c) this.b.get(i);
                h6c h6cVar2 = (h6c) this.c.get(i2);
                return h6cVar.a == h6cVar2.a && Objects.equals(h6cVar.b, h6cVar2.b);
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
