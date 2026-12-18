// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v3d implements q4g {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public v3d() {
        this.a = -1L;
        this.f = new u3d(this);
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
                ((t3d) obj).b();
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
            t3d t3dVar = (t3d) obj;
            long j = this.a;
            if (j >= 0) {
                t3dVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) t3dVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((x3d) this.e) != null) {
                t3dVar.d((u3d) this.f);
            }
            View view2 = (View) t3dVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // q4g
    public final ty zza() {
        wcf wcfVar = (wcf) this.c;
        long j = this.a;
        nvf nvfVar = (nvf) this.d;
        boolean z = this.b;
        q16 q16Var = (q16) this.e;
        t5g t5gVar = (t5g) this.f;
        boolean z2 = false;
        pp2 pp2Var = new pp2((byte) 23, z2);
        r2e r2eVar = new r2e((byte) 16);
        r2eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        r2eVar.c = nvfVar;
        r2eVar.d = Boolean.valueOf(z);
        pp2Var.b = new buf(r2eVar);
        wcf.x.getClass();
        Bitmap bitmap = q16Var.a;
        mif.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        iga igaVar = new iga((byte) 29, z2);
        igaVar.b = ntf.b;
        igaVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        pp2Var.c = new qtf(igaVar);
        pp2Var.d = wcfVar.e.a();
        if (t5gVar != null) {
            ArrayList arrayList = t5gVar.d;
            qzd qzdVar = g0e.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            hrf.a(length, array);
            pp2Var.f = g0e.m(length, array);
            ArrayList arrayList2 = t5gVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    r5g r5gVar = (r5g) obj;
                    zpa zpaVar = new zpa((byte) 22, z2);
                    zpaVar.b = Integer.valueOf(r5gVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zpaVar.c = Integer.valueOf(r5gVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zpaVar.d = Integer.valueOf(r5gVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zpaVar.e = Integer.valueOf(r5gVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    l2g l2gVar = new l2g(zpaVar);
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
                    objArr[i] = l2gVar;
                    i = i3;
                }
                pp2Var.e = g0e.m(i, objArr);
            }
        }
        wk4 wk4Var = new wk4();
        wk4Var.c = wuf.b;
        wk4Var.f = new j1g(pp2Var);
        return new ty(wk4Var, 0);
    }

    public /* synthetic */ v3d(wcf wcfVar, long j, nvf nvfVar, boolean z, q16 q16Var, t5g t5gVar) {
        this.c = wcfVar;
        this.a = j;
        this.d = nvfVar;
        this.b = z;
        this.e = q16Var;
        this.f = t5gVar;
    }
}
