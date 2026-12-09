// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class src implements lsf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public src() {
        this.a = -1L;
        this.f = new rrc(this);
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
                ((qrc) obj).b();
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
            qrc qrcVar = (qrc) obj;
            long j = this.a;
            if (j >= 0) {
                qrcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) qrcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((urc) this.e) != null) {
                qrcVar.d((rrc) this.f);
            }
            View view2 = (View) qrcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // lsf
    public final oy zza() {
        r0f r0fVar = (r0f) this.c;
        long j = this.a;
        ijf ijfVar = (ijf) this.d;
        boolean z = this.b;
        wv5 wv5Var = (wv5) this.e;
        otf otfVar = (otf) this.f;
        byte b = 21;
        boolean z2 = false;
        ao2 ao2Var = new ao2(b, z2);
        z0e z0eVar = new z0e((byte) 10);
        z0eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        z0eVar.c = ijfVar;
        z0eVar.d = Boolean.valueOf(z);
        ao2Var.b = new xhf(z0eVar);
        r0f.x.getClass();
        Bitmap bitmap = wv5Var.a;
        o5f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        vec vecVar = new vec(b, z2);
        vecVar.b = jhf.b;
        vecVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ao2Var.c = new mhf(vecVar);
        ao2Var.d = r0fVar.e.a();
        if (otfVar != null) {
            ArrayList arrayList = otfVar.d;
            jnd jndVar = znd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            oef.a(length, array);
            ao2Var.f = znd.m(length, array);
            ArrayList arrayList2 = otfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    mtf mtfVar = (mtf) obj;
                    uga ugaVar = new uga(b, z2);
                    ugaVar.b = Integer.valueOf(mtfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ugaVar.c = Integer.valueOf(mtfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ugaVar.d = Integer.valueOf(mtfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ugaVar.e = Integer.valueOf(mtfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    gqf gqfVar = new gqf(ugaVar);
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
                    objArr[i] = gqfVar;
                    i = i3;
                }
                ao2Var.e = znd.m(i, objArr);
            }
        }
        rg4 rg4Var = new rg4();
        rg4Var.c = rif.b;
        rg4Var.f = new epf(ao2Var);
        return new oy(rg4Var, 0);
    }

    public /* synthetic */ src(r0f r0fVar, long j, ijf ijfVar, boolean z, wv5 wv5Var, otf otfVar) {
        this.c = r0fVar;
        this.a = j;
        this.d = ijfVar;
        this.b = z;
        this.e = wv5Var;
        this.f = otfVar;
    }
}
