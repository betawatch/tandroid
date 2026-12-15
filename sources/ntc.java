// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ntc implements kuf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public ntc() {
        this.a = -1L;
        this.f = new mtc(this);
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
                ((ltc) obj).b();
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
            ltc ltcVar = (ltc) obj;
            long j = this.a;
            if (j >= 0) {
                ltcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) ltcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((ptc) this.e) != null) {
                ltcVar.d((mtc) this.f);
            }
            View view2 = (View) ltcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // kuf
    public final oy zza() {
        p2f p2fVar = (p2f) this.c;
        long j = this.a;
        glf glfVar = (glf) this.d;
        boolean z = this.b;
        vw5 vw5Var = (vw5) this.e;
        nvf nvfVar = (nvf) this.f;
        byte b = 21;
        boolean z2 = false;
        mo2 mo2Var = new mo2(b, z2);
        dyd dydVar = new dyd((byte) 12);
        dydVar.b = Long.valueOf(j & Long.MAX_VALUE);
        dydVar.c = glfVar;
        dydVar.d = Boolean.valueOf(z);
        mo2Var.b = new vjf(dydVar);
        p2f.x.getClass();
        Bitmap bitmap = vw5Var.a;
        n7f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        ugc ugcVar = new ugc(b, z2);
        ugcVar.b = hjf.b;
        ugcVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        mo2Var.c = new kjf(ugcVar);
        mo2Var.d = p2fVar.e.a();
        if (nvfVar != null) {
            ArrayList arrayList = nvfVar.d;
            ipd ipdVar = ypd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            ngf.a(length, array);
            mo2Var.f = ypd.m(length, array);
            ArrayList arrayList2 = nvfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    lvf lvfVar = (lvf) obj;
                    cia ciaVar = new cia(b, z2);
                    ciaVar.b = Integer.valueOf(lvfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ciaVar.c = Integer.valueOf(lvfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ciaVar.d = Integer.valueOf(lvfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ciaVar.e = Integer.valueOf(lvfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    fsf fsfVar = new fsf(ciaVar);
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
                    objArr[i] = fsfVar;
                    i = i3;
                }
                mo2Var.e = ypd.m(i, objArr);
            }
        }
        hh4 hh4Var = new hh4();
        hh4Var.c = pkf.b;
        hh4Var.f = new drf(mo2Var);
        return new oy(hh4Var, 0);
    }

    public /* synthetic */ ntc(p2f p2fVar, long j, glf glfVar, boolean z, vw5 vw5Var, nvf nvfVar) {
        this.c = p2fVar;
        this.a = j;
        this.d = glfVar;
        this.b = z;
        this.e = vw5Var;
        this.f = nvfVar;
    }
}
