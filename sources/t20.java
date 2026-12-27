// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t20 {
    public final a50 c;
    public boolean e;
    public boolean f;
    public boolean h;
    public int i;
    public final ArrayList a = new ArrayList();
    public final if3 b = new if3();
    public b50 d = b50.e;
    public ByteBuffer g = f50.a;

    public t20(tfh tfhVar, up9 up9Var) {
        this.c = new a50(up9Var);
    }

    public final ByteBuffer a() {
        boolean z;
        boolean z2;
        if3 if3Var = this.b;
        boolean z3 = false;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    if3Var.d(this.d);
                    this.e = true;
                } catch (e50 e) {
                    throw pe4.b(e, "Error while configuring mixer");
                }
            }
            this.f = true;
            ListIterator listIterator = this.a.listIterator();
            while (listIterator.hasNext()) {
                s20 s20Var = (s20) listIterator.next();
                if (s20Var.b == -1) {
                    v20 v20Var = s20Var.a;
                    if (v20Var.m) {
                        listIterator.remove();
                        this.i--;
                    } else {
                        try {
                            v20Var.j();
                            long j = v20Var.e.get();
                            if (j == -9223372036854775807L) {
                                this.f = false;
                            } else if (j == Long.MIN_VALUE) {
                                s20Var.b = TLObject.FLAG_31;
                                this.i--;
                            } else {
                                s20Var.b = if3Var.a(v20Var.a, j);
                            }
                        } catch (e50 e2) {
                            throw pe4.b(e2, "Unhandled format while adding source " + s20Var.b);
                        }
                    }
                }
            }
            z = this.f;
        }
        if (!z) {
            return f50.a;
        }
        if (!this.b.f()) {
            ListIterator listIterator2 = this.a.listIterator();
            while (listIterator2.hasNext()) {
                s20 s20Var2 = (s20) listIterator2.next();
                int i = s20Var2.b;
                if3 if3Var2 = this.b;
                if3Var2.c();
                boolean z4 = if3Var2.a.indexOfKey(i) >= 0;
                v20 v20Var2 = s20Var2.a;
                if (!z4) {
                    z2 = v20Var2.m;
                } else if (v20Var2.o()) {
                    if3 if3Var3 = this.b;
                    if3Var3.c();
                    long j2 = if3Var3.j;
                    SparseArray sparseArray = if3Var3.a;
                    String str = ufe.a;
                    v2h.p("Source not found.", sparseArray.indexOfKey(i) >= 0);
                    if3Var3.j = Math.max(j2, ((hf3) sparseArray.get(i)).a);
                    if3Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = ie3.a;
                    synchronized (ie3.class) {
                    }
                    if (!if3Var3.k && if3Var3.f()) {
                        ie3.c();
                        if3Var3.k = true;
                    }
                    s20Var2.b = TLObject.FLAG_31;
                    this.i--;
                    z2 = v20Var2.m;
                } else {
                    z2 = false;
                }
                if (z2) {
                    listIterator2.remove();
                }
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                s20 s20Var3 = (s20) obj;
                int i3 = s20Var3.b;
                try {
                    this.b.g(i3, s20Var3.a.j());
                } catch (e50 e3) {
                    throw pe4.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
                }
            }
        }
        if (!this.g.hasRemaining()) {
            this.g = this.b.e();
        }
        ByteBuffer byteBuffer = this.g;
        if (this.c.f()) {
            if (!this.g.hasRemaining() && this.i == 0 && this.b.f()) {
                z3 = true;
            }
            a50 a50Var = this.c;
            if (z3) {
                a50Var.h();
            } else {
                a50Var.i(this.g);
            }
            byteBuffer = this.c.d();
        }
        byteBuffer.position();
        byteBuffer.remaining();
        ie3.b();
        if (b() && !this.h) {
            ie3.c();
            this.h = true;
        }
        return byteBuffer;
    }

    public final boolean b() {
        boolean z = !this.g.hasRemaining() && this.i == 0 && this.b.f();
        a50 a50Var = this.c;
        if (a50Var.f()) {
            z = a50Var.e();
        }
        if (z && !this.h) {
            ie3.c();
            this.h = true;
        }
        return z;
    }

    public final v20 c(k14 k14Var, bx4 bx4Var) {
        v2h.f(bx4Var.Q != -1);
        try {
            v20 v20Var = new v20(this.d, k14Var, bx4Var);
            if (Objects.equals(this.d, b50.e)) {
                b50 b50Var = v20Var.a;
                this.d = b50Var;
                this.c.a(b50Var);
                a50 a50Var = this.c;
                c50 c50Var = new c50((byte) 0);
                c50Var.a = 0L;
                a50Var.b(c50Var.a());
                LinkedHashMap linkedHashMap = ie3.a;
                synchronized (ie3.class) {
                }
            }
            this.a.add(new s20(v20Var));
            this.i++;
            ie3.b();
            return v20Var;
        } catch (e50 e) {
            throw pe4.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        r20 r20Var = new r20((byte) 0);
        Iterator it = arrayList.iterator();
        it.getClass();
        e76 e76Var = new e76(it, r20Var);
        while (e76Var.hasNext()) {
            v20 v20Var = ((s20) e76Var.next()).a;
            v2h.q(!v20Var.m);
            v20Var.g.j();
            v20Var.h.j();
            v20Var.d.clear();
            v20Var.b.clear();
            v20Var.c.clear();
            v20Var.m = true;
            LinkedHashMap linkedHashMap = ie3.a;
            synchronized (ie3.class) {
            }
        }
        this.a.clear();
        if3 if3Var = this.b;
        if3Var.a.clear();
        if3Var.b = 0;
        b50 b50Var = b50.e;
        if3Var.c = b50Var;
        if3Var.d = -1;
        if3Var.e = new gf3[0];
        if3Var.f = -9223372036854775807L;
        if3Var.g = -1L;
        if3Var.h = 0L;
        if3Var.i = Long.MAX_VALUE;
        if3Var.j = 0L;
        if3Var.k = false;
        ie3.c();
        this.c.j();
        this.i = 0;
        this.g = f50.a;
        this.d = b50Var;
        this.h = false;
        ie3.c();
    }
}
