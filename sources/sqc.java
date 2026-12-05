// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sqc implements mrf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public sqc() {
        this.a = -1L;
        this.f = new rqc(this);
        this.c = new ArrayList();
    }

    public final void a() {
        if (this.b) {
            ArrayList arrayList = (ArrayList) this.c;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qqc) obj).b();
            }
            this.b = false;
        }
    }

    public final void b() {
        View view;
        if (this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qqc qqcVar = (qqc) obj;
            long j = this.a;
            if (j >= 0) {
                qqcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) qqcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((uqc) this.e) != null) {
                qqcVar.d((rqc) this.f);
            }
            View view2 = (View) qqcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // mrf
    public final ey zza() {
        tze tzeVar = (tze) this.c;
        long j = this.a;
        jif jifVar = (jif) this.d;
        boolean z = this.b;
        lu5 lu5Var = (lu5) this.e;
        psf psfVar = (psf) this.f;
        boolean z2 = false;
        rn2 rn2Var = new rn2((byte) 21, z2);
        c0e c0eVar = new c0e((byte) 10);
        c0eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        c0eVar.c = jifVar;
        c0eVar.d = Boolean.valueOf(z);
        rn2Var.b = new ygf(c0eVar);
        tze.x.getClass();
        Bitmap bitmap = lu5Var.a;
        n4f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        dkb dkbVar = new dkb((byte) 23, z2);
        dkbVar.b = kgf.b;
        dkbVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        rn2Var.c = new ngf(dkbVar);
        rn2Var.d = tzeVar.e.a();
        if (psfVar != null) {
            ArrayList arrayList = psfVar.d;
            lmd lmdVar = bnd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            ndf.a(length, array);
            rn2Var.f = bnd.m(length, array);
            ArrayList arrayList2 = psfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    nsf nsfVar = (nsf) obj;
                    s6d s6dVar = new s6d((byte) 20, z2);
                    s6dVar.b = Integer.valueOf(nsfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    s6dVar.c = Integer.valueOf(nsfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    s6dVar.d = Integer.valueOf(nsfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    s6dVar.e = Integer.valueOf(nsfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    hpf hpfVar = new hpf(s6dVar);
                    int i3 = i + 1;
                    int length2 = objArr.length;
                    if (length2 < i3) {
                        int i4 = length2 + (length2 >> 1) + 1;
                        if (i4 < i3) {
                            i4 = Integer.highestOneBit(i) << 1;
                        }
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                        objArr = Arrays.copyOf(objArr, i4);
                    }
                    objArr[i] = hpfVar;
                    i = i3;
                }
                rn2Var.e = bnd.m(i, objArr);
            }
        }
        jg4 jg4Var = new jg4();
        jg4Var.c = shf.b;
        jg4Var.f = new fof(rn2Var);
        return new ey(jg4Var, 0);
    }

    public /* synthetic */ sqc(tze tzeVar, long j, jif jifVar, boolean z, lu5 lu5Var, psf psfVar) {
        this.c = tzeVar;
        this.a = j;
        this.d = jifVar;
        this.b = z;
        this.e = lu5Var;
        this.f = psfVar;
    }
}
