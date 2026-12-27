// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lpe implements jqh {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public lpe() {
        this.a = -1L;
        this.f = new kpe(this);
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
                ((jpe) obj).b();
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
            jpe jpeVar = (jpe) obj;
            long j = this.a;
            if (j >= 0) {
                jpeVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) jpeVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((npe) this.e) != null) {
                jpeVar.d((kpe) this.f);
            }
            View view2 = (View) jpeVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // jqh
    public final rz zza() {
        pyg pygVar = (pyg) this.c;
        long j = this.a;
        ghh ghhVar = (ghh) this.d;
        boolean z = this.b;
        p26 p26Var = (p26) this.e;
        mrh mrhVar = (mrh) this.f;
        boolean z2 = false;
        jq2 jq2Var = new jq2((byte) 23, z2);
        nof nofVar = new nof((byte) 16);
        nofVar.b = Long.valueOf(j & Long.MAX_VALUE);
        nofVar.c = ghhVar;
        nofVar.d = Boolean.valueOf(z);
        jq2Var.b = new ufh(nofVar);
        pyg.x.getClass();
        Bitmap bitmap = p26Var.a;
        g4h.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        l8b l8bVar = new l8b((byte) 26, z2);
        l8bVar.b = gfh.b;
        l8bVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        jq2Var.c = new jfh(l8bVar);
        jq2Var.d = pygVar.e.a();
        if (mrhVar != null) {
            ArrayList arrayList = mrhVar.d;
            llf llfVar = bmf.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            fdh.a(length, array);
            jq2Var.f = bmf.m(length, array);
            ArrayList arrayList2 = mrhVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    krh krhVar = (krh) obj;
                    t5f t5fVar = new t5f((byte) 22, z2);
                    t5fVar.b = Integer.valueOf(krhVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    t5fVar.c = Integer.valueOf(krhVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    t5fVar.d = Integer.valueOf(krhVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    t5fVar.e = Integer.valueOf(krhVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    doh dohVar = new doh(t5fVar);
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
                    objArr[i] = dohVar;
                    i = i3;
                }
                jq2Var.e = bmf.m(i, objArr);
            }
        }
        r1e r1eVar = new r1e((byte) 4);
        r1eVar.d = pgh.b;
        r1eVar.g = new bnh(jq2Var);
        return new rz(r1eVar, 0);
    }

    public /* synthetic */ lpe(pyg pygVar, long j, ghh ghhVar, boolean z, p26 p26Var, mrh mrhVar) {
        this.c = pygVar;
        this.a = j;
        this.d = ghhVar;
        this.b = z;
        this.e = p26Var;
        this.f = mrhVar;
    }
}
