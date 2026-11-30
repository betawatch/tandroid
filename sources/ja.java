// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ja extends lne {
    public final /* synthetic */ byte a = 0;
    public ArrayList b;
    public ArrayList c;

    public ja(ArrayList arrayList, ArrayList arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    @Override // lne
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

    @Override // lne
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
                i4c i4cVar = (i4c) this.b.get(i);
                i4c i4cVar2 = (i4c) this.c.get(i2);
                return i4cVar.a == i4cVar2.a && Objects.equals(i4cVar.b, i4cVar2.b);
        }
    }

    @Override // lne
    public final int c() {
        switch (this.a) {
        }
        return this.c.size();
    }

    @Override // lne
    public final int d() {
        switch (this.a) {
        }
        return this.b.size();
    }

    public /* synthetic */ ja() {
    }
}
