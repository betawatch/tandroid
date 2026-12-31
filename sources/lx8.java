// default package

import j$.time.LocalDate;
import j$.time.Period;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lx8 {
    public final int a;
    public boolean b;
    public nx8 c;
    public final boolean[] g;
    public boolean i;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList j = new ArrayList();

    public lx8(int i, int i2) {
        boolean[] zArr = new boolean[2];
        this.g = zArr;
        this.a = i2;
        if (i2 <= 0) {
            zArr[0] = true;
        } else {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            String valueOf = String.valueOf(i2);
            for (int i3 = 0; i3 < valueOf.length(); i3++) {
                int charAt = valueOf.charAt(i3) - '0';
                if (charAt >= 0 && charAt <= 9) {
                    arrayList.add(Integer.valueOf(charAt));
                    hashSet.add(Integer.valueOf(charAt));
                }
            }
            c7c c7cVar = new c7c();
            String[] strArr = ox8.s;
            c7cVar.short_name = "FestiveFontEmoji";
            cw6.e0(i).n0(c7cVar, 0, false, false, new av6((Object) this, (Object) hashSet, (Object) arrayList, (byte) 8));
        }
        String str = ox8.s[Utilities.b.nextInt(3)];
        c7c c7cVar2 = new c7c();
        c7cVar2.short_name = "EmojiAnimations";
        cw6.e0(i).n0(c7cVar2, 0, false, false, new i75((Object) this, (Object) str, (byte) 26));
    }

    public static lx8 c(int i, t8d t8dVar, lx8 lx8Var) {
        elb elbVar;
        if (!a3i.e(2) || !gl0.e(t8dVar)) {
            if (lx8Var == null) {
                return null;
            }
            lx8Var.b(false);
            return null;
        }
        int years = (t8dVar == null || (elbVar = t8dVar.birthday) == null || (elbVar.flags & 1) == 0) ? 0 : Period.between(LocalDate.of(elbVar.year, elbVar.month, elbVar.day), LocalDate.now()).getYears();
        if (lx8Var != null) {
            if (lx8Var.a == years) {
                return lx8Var;
            }
            lx8Var.b(false);
        }
        return new lx8(i, years);
    }

    public final void a() {
        if (this.b || this.f.size() < this.e.size()) {
            return;
        }
        boolean[] zArr = this.g;
        int i = 0;
        if (zArr[0] && zArr[1]) {
            this.b = true;
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
            arrayList.clear();
        }
    }

    public final void b(boolean z) {
        if (!z && !this.j.isEmpty()) {
            this.i = true;
            return;
        }
        this.h.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((nx8) arrayList.get(i)).J();
                i++;
            }
        }
    }
}
