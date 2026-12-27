// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jva implements m28 {
    public final /* synthetic */ TLRPC.Dialog a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ bwa d;

    public jva(bwa bwaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = bwaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bwa bwaVar = this.d;
        pn9 pn9Var = bwaVar.y1;
        zva zvaVar = bwaVar.F1;
        a aVar = bwaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = zvaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && wp7.w1(bwaVar.a).m4.m(-dialog.id) != null) || atomicReference.get() == null;
            zvaVar.f = wp7.w1(bwaVar.a).m4.m(-dialog.id);
            zvaVar.d = nee.w(wp7.w1(bwaVar.a).b2(Long.valueOf(dialog.id)));
            zvaVar.e = nee.x(wp7.w1(bwaVar.a).b2(Long.valueOf(dialog.id)));
            if (z) {
                zvaVar.f();
            }
            if (zvaVar.f != null) {
                q28.f(bwaVar.a).n(this, q28.z5);
            }
            if (z) {
                pn9Var.setVisibility(0);
                pn9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (nee.w(wp7.w1(bwaVar.a).b2(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(cm3.t(wp7.w1(bwaVar.a).b2(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(oo6.M0(2131745225, null));
                } else if (xg2.o0(bwaVar.a, dialog.id)) {
                    int i3 = bwaVar.a;
                    aVar.setTitle(ix4.i(i3, wp7.w1(i3).O0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(oo6.M0(2131745225, null));
                } else {
                    aVar.setTitle(wp7.w1(bwaVar.a).O0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(oo6.M0(2131745205, null));
                }
                bwaVar.G2 = bwaVar.F2;
                a8b a8bVar = bwaVar.v2;
                if (a8bVar != null) {
                    a8bVar.d();
                }
                int[] iArr = new int[2];
                a8b a8bVar2 = new a8b(new lt4(0.0f));
                b8b b8bVar = new b8b(1000.0f);
                qx1 qx1Var = bwaVar.Z1;
                b8bVar.b((qx1Var == null || !qx1Var.b) ? 800.0f : 10.0f);
                b8bVar.a(1.0f);
                a8bVar2.m = b8bVar;
                bwaVar.v2 = a8bVar2;
                a8bVar2.b(new uua(this, this.c, iArr, (byte) 1));
                bwaVar.v2.a(new yy0(this, (byte) 12));
                bwaVar.v2.h();
                if (atomicReference.get() != null) {
                    an.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
