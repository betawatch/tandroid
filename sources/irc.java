// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class irc implements dsf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public irc() {
        this.a = -1L;
        this.f = new hrc(this);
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
                ((grc) obj).b();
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
            grc grcVar = (grc) obj;
            long j = this.a;
            if (j >= 0) {
                grcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) grcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((krc) this.e) != null) {
                grcVar.d((hrc) this.f);
            }
            View view2 = (View) grcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // dsf
    public final ny zza() {
        i0f i0fVar = (i0f) this.c;
        long j = this.a;
        ajf ajfVar = (ajf) this.d;
        boolean z = this.b;
        vv5 vv5Var = (vv5) this.e;
        gtf gtfVar = (gtf) this.f;
        byte b = 21;
        boolean z2 = false;
        ao2 ao2Var = new ao2(b, z2);
        r0e r0eVar = new r0e((byte) 11);
        r0eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        r0eVar.c = ajfVar;
        r0eVar.d = Boolean.valueOf(z);
        ao2Var.b = new phf(r0eVar);
        i0f.x.getClass();
        Bitmap bitmap = vv5Var.a;
        f5f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        qec qecVar = new qec(b, z2);
        qecVar.b = bhf.b;
        qecVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ao2Var.c = new ehf(qecVar);
        ao2Var.d = i0fVar.e.a();
        if (gtfVar != null) {
            ArrayList arrayList = gtfVar.d;
            cnd cndVar = snd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            gef.a(length, array);
            ao2Var.f = snd.m(length, array);
            ArrayList arrayList2 = gtfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    etf etfVar = (etf) obj;
                    mga mgaVar = new mga(b, z2);
                    mgaVar.b = Integer.valueOf(etfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    mgaVar.c = Integer.valueOf(etfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    mgaVar.d = Integer.valueOf(etfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    mgaVar.e = Integer.valueOf(etfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ypf ypfVar = new ypf(mgaVar);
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
                    objArr[i] = ypfVar;
                    i = i3;
                }
                ao2Var.e = snd.m(i, objArr);
            }
        }
        qg4 qg4Var = new qg4();
        qg4Var.c = jif.b;
        qg4Var.f = new wof(ao2Var);
        return new ny(qg4Var, 0);
    }

    public /* synthetic */ irc(i0f i0fVar, long j, ajf ajfVar, boolean z, vv5 vv5Var, gtf gtfVar) {
        this.c = i0fVar;
        this.a = j;
        this.d = ajfVar;
        this.b = z;
        this.e = vv5Var;
        this.f = gtfVar;
    }
}
