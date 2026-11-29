// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class exa {
    public final oxa a;
    public jxa b;
    public jxa c;
    public jxa d;
    public axa h;
    public axa i;
    public axa j;
    public axa k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public eua r;
    public eua s;
    public float t;
    public boolean u;
    public boolean v;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public float n = 0.0f;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;

    public exa(oxa oxaVar) {
        this.a = oxaVar;
        oxaVar.c.addOnAttachStateChangeListener(new xd(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        axa axaVar = this.h;
        if (axaVar != null) {
            axaVar.a();
        }
        axa axaVar2 = this.i;
        if (axaVar2 != null) {
            axaVar2.a();
        }
        axa axaVar3 = this.j;
        if (axaVar3 != null) {
            axaVar3.a();
        }
        axa axaVar4 = this.k;
        if (axaVar4 != null) {
            axaVar4.a();
        }
        c();
    }

    public final void b() {
        if (!this.o || this.v) {
            return;
        }
        this.v = true;
        hm.c3(new ywa(this, (byte) 1));
    }

    public final void c() {
        if (this.o) {
            return;
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cxa) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
