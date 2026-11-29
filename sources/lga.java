// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lga implements kp7 {
    public final /* synthetic */ TLRPC.Dialog a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ dha d;

    public lga(dha dhaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = dhaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dha dhaVar = this.d;
        u99 u99Var = dhaVar.z1;
        bha bhaVar = dhaVar.G1;
        a aVar = dhaVar.u2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = bhaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && ye7.t1(dhaVar.a).h4.l(-dialog.id) != null) || atomicReference.get() == null;
            bhaVar.f = ye7.t1(dhaVar.a).h4.l(-dialog.id);
            bhaVar.d = nec.w(ye7.t1(dhaVar.a).Y1(Long.valueOf(dialog.id)));
            bhaVar.e = nec.x(ye7.t1(dhaVar.a).Y1(Long.valueOf(dialog.id)));
            if (z) {
                bhaVar.f();
            }
            if (bhaVar.f != null) {
                op7.f(dhaVar.a).n(this, op7.t5);
            }
            if (z) {
                u99Var.setVisibility(0);
                u99Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (nec.w(ye7.t1(dhaVar.a).Y1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(fh3.t(ye7.t1(dhaVar.a).Y1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(nd6.M0(2131745365, null));
                } else if (de2.o0(dhaVar.a, dialog.id)) {
                    int i3 = dhaVar.a;
                    aVar.setTitle(up4.j(i3, ye7.t1(i3).N0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(nd6.M0(2131745365, null));
                } else {
                    aVar.setTitle(ye7.t1(dhaVar.a).N0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(nd6.M0(2131745345, null));
                }
                dhaVar.H2 = dhaVar.G2;
                qsa qsaVar = dhaVar.w2;
                if (qsaVar != null) {
                    qsaVar.d();
                }
                int[] iArr = new int[2];
                qsa qsaVar2 = new qsa(new bm4(0.0f));
                rsa rsaVar = new rsa(1000.0f);
                zv1 zv1Var = dhaVar.a2;
                rsaVar.b((zv1Var == null || !zv1Var.b) ? 800.0f : 10.0f);
                rsaVar.a(1.0f);
                qsaVar2.m = rsaVar;
                dhaVar.w2 = qsaVar2;
                qsaVar2.b(new wfa(this, this.c, iArr, (byte) 1));
                dhaVar.w2.a(new hx0(this, (byte) 11));
                dhaVar.w2.h();
                if (atomicReference.get() != null) {
                    hm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
