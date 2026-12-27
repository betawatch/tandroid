// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cog extends xpg {
    public final yvf a;
    public final int b;

    public cog(yvf yvfVar) {
        yvfVar.getClass();
        this.a = yvfVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            yvf yvfVar2 = this.a;
            if (i >= yvfVar2.s) {
                break;
            }
            int a = ((xpg) yvfVar2.get(i)).a();
            if (i2 < a) {
                i2 = a;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.b = i3;
        if (i3 > 8) {
            throw new ep2("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // xpg
    public final int a() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        yvf yvfVar = this.a;
        int i = yvfVar.s;
        xpg xpgVar = (xpg) obj;
        int zza = xpgVar.zza();
        int c = xpg.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - xpgVar.zza();
        }
        yvf yvfVar2 = ((cog) xpgVar).a;
        int i2 = yvfVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((xpg) yvfVar.get(i3)).compareTo((xpg) yvfVar2.get(i3));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cog.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cog) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpg.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        yvf yvfVar = this.a;
        if (yvfVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = yvfVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((xpg) yvfVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(bef.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(bef.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            ns7.j(e);
            return null;
        }
    }
}
