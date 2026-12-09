// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lhc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final hhc f = new hhc(this, 0);

    public lhc(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.d = true;
        ml7.a0(i).a.b(new hhc(this, (byte) 2));
    }

    public final void a() {
        this.b.clear();
        d();
        dv7.f(this.a).k(dv7.g3, new Object[0]);
        e();
    }

    public final void b(TL_update.TL_updateNewAuthorization tL_updateNewAuthorization) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            khc khcVar = (khc) arrayList.get(i);
            if (khcVar != null && !khcVar.a && khcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new khc(this, tL_updateNewAuthorization));
        }
        dv7.f(this.a).k(dv7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                arrayList.add(new khc(this, tL_updateNewBotConnection));
                dv7.f(this.a).k(dv7.g3, new Object[0]);
                e();
                d();
                return;
            }
            khc khcVar = (khc) arrayList.get(i);
            if (khcVar != null && khcVar.a && khcVar.c == tL_updateNewBotConnection.bot_id) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final void d() {
        if (this.g) {
            return;
        }
        byte b = 1;
        if (this.d) {
            this.e = true;
        } else {
            this.g = true;
            ml7.a0(this.a).a.b(new hhc(this, b));
        }
    }

    public final void e() {
        hhc hhcVar = this.f;
        bm.r(hhcVar);
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        long j = Long.MAX_VALUE;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j = Math.min(j, ((khc) obj).a());
        }
        if (j == Long.MAX_VALUE) {
            return;
        }
        bm.g3(hhcVar, Math.max(0L, j * 1000));
    }

    public final void f(boolean z, ArrayList arrayList, glc glcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        glc[] glcVarArr = new glc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            glcVarArr[i] = new x42(zArr, i, z, (khc) arrayList2.get(i));
        }
        Utilities.B(new vg7((Object) this, (Object) zArr, (Object) arrayList2, z, (Object) glcVar, (byte) 24), glcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((khc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((khc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (hashSet.isEmpty()) {
                return;
            }
            d();
            dv7.f(this.a).k(dv7.g3, new Object[0]);
            e();
        }
    }
}
