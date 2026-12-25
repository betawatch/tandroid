// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rva implements r28 {
    public final /* synthetic */ TLRPC.Dialog a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ jwa d;

    public rva(jwa jwaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = jwaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jwa jwaVar = this.d;
        un9 un9Var = jwaVar.y1;
        hwa hwaVar = jwaVar.F1;
        a aVar = jwaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = hwaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && cq7.w1(jwaVar.a).m4.m(-dialog.id) != null) || atomicReference.get() == null;
            hwaVar.f = cq7.w1(jwaVar.a).m4.m(-dialog.id);
            hwaVar.d = lvc.w(cq7.w1(jwaVar.a).b2(Long.valueOf(dialog.id)));
            hwaVar.e = lvc.x(cq7.w1(jwaVar.a).b2(Long.valueOf(dialog.id)));
            if (z) {
                hwaVar.f();
            }
            if (hwaVar.f != null) {
                v28.f(jwaVar.a).n(this, v28.z5);
            }
            if (z) {
                un9Var.setVisibility(0);
                un9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (lvc.w(cq7.w1(jwaVar.a).b2(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(im3.t(cq7.w1(jwaVar.a).b2(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(uo6.M0(2131745225, null));
                } else if (fh2.o0(jwaVar.a, dialog.id)) {
                    int i3 = jwaVar.a;
                    aVar.setTitle(nx4.i(i3, cq7.w1(i3).O0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(uo6.M0(2131745225, null));
                } else {
                    aVar.setTitle(cq7.w1(jwaVar.a).O0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(uo6.M0(2131745205, null));
                }
                jwaVar.G2 = jwaVar.F2;
                h8b h8bVar = jwaVar.v2;
                if (h8bVar != null) {
                    h8bVar.d();
                }
                int[] iArr = new int[2];
                h8b h8bVar2 = new h8b(new rt4(0.0f));
                i8b i8bVar = new i8b(1000.0f);
                wx1 wx1Var = jwaVar.Z1;
                i8bVar.b((wx1Var == null || !wx1Var.b) ? 800.0f : 10.0f);
                i8bVar.a(1.0f);
                h8bVar2.m = i8bVar;
                jwaVar.v2 = h8bVar2;
                h8bVar2.b(new cva(this, this.c, iArr, (byte) 1));
                jwaVar.v2.a(new cz0(this, (byte) 12));
                jwaVar.v2.h();
                if (atomicReference.get() != null) {
                    cn.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
