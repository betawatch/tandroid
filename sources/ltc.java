// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ltc implements iuf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public ltc() {
        this.a = -1L;
        this.f = new ktc(this);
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
                ((jtc) obj).b();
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
            jtc jtcVar = (jtc) obj;
            long j = this.a;
            if (j >= 0) {
                jtcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) jtcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((ntc) this.e) != null) {
                jtcVar.d((ktc) this.f);
            }
            View view2 = (View) jtcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // iuf
    public final oy zza() {
        n2f n2fVar = (n2f) this.c;
        long j = this.a;
        elf elfVar = (elf) this.d;
        boolean z = this.b;
        tw5 tw5Var = (tw5) this.e;
        lvf lvfVar = (lvf) this.f;
        byte b = 21;
        boolean z2 = false;
        mo2 mo2Var = new mo2(b, z2);
        byd bydVar = new byd((byte) 12);
        bydVar.b = Long.valueOf(j & Long.MAX_VALUE);
        bydVar.c = elfVar;
        bydVar.d = Boolean.valueOf(z);
        mo2Var.b = new tjf(bydVar);
        n2f.x.getClass();
        Bitmap bitmap = tw5Var.a;
        l7f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        sgc sgcVar = new sgc(b, z2);
        sgcVar.b = fjf.b;
        sgcVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        mo2Var.c = new ijf(sgcVar);
        mo2Var.d = n2fVar.e.a();
        if (lvfVar != null) {
            ArrayList arrayList = lvfVar.d;
            gpd gpdVar = wpd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            lgf.a(length, array);
            mo2Var.f = wpd.m(length, array);
            ArrayList arrayList2 = lvfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    jvf jvfVar = (jvf) obj;
                    aia aiaVar = new aia(b, z2);
                    aiaVar.b = Integer.valueOf(jvfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    aiaVar.c = Integer.valueOf(jvfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    aiaVar.d = Integer.valueOf(jvfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    aiaVar.e = Integer.valueOf(jvfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    dsf dsfVar = new dsf(aiaVar);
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
                    objArr[i] = dsfVar;
                    i = i3;
                }
                mo2Var.e = wpd.m(i, objArr);
            }
        }
        hh4 hh4Var = new hh4();
        hh4Var.c = nkf.b;
        hh4Var.f = new brf(mo2Var);
        return new oy(hh4Var, 0);
    }

    public /* synthetic */ ltc(n2f n2fVar, long j, elf elfVar, boolean z, tw5 tw5Var, lvf lvfVar) {
        this.c = n2fVar;
        this.a = j;
        this.d = elfVar;
        this.b = z;
        this.e = tw5Var;
        this.f = lvfVar;
    }
}
