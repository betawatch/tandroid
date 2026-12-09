// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ula implements zu7 {
    public final /* synthetic */ TLRPC.Dialog a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ nma d;

    public ula(nma nmaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = nmaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nma nmaVar = this.d;
        hf9 hf9Var = nmaVar.v1;
        lma lmaVar = nmaVar.C1;
        a aVar = nmaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = lmaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && xi7.s1(nmaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null;
            lmaVar.f = xi7.s1(nmaVar.a).j4.l(-dialog.id);
            lmaVar.d = bkc.w(xi7.s1(nmaVar.a).X1(Long.valueOf(dialog.id)));
            lmaVar.e = bkc.x(xi7.s1(nmaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                lmaVar.f();
            }
            if (lmaVar.f != null) {
                dv7.f(nmaVar.a).n(this, dv7.v5);
            }
            if (z) {
                hf9Var.setVisibility(0);
                hf9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (bkc.w(xi7.s1(nmaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(gi3.t(xi7.s1(nmaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(kh6.M0(2131745333, null));
                } else if (we2.o0(nmaVar.a, dialog.id)) {
                    int i3 = nmaVar.a;
                    aVar.setTitle(bs4.j(i3, xi7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(kh6.M0(2131745333, null));
                } else {
                    aVar.setTitle(xi7.s1(nmaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(kh6.M0(2131745313, null));
                }
                nmaVar.D2 = nmaVar.C2;
                fya fyaVar = nmaVar.s2;
                if (fyaVar != null) {
                    fyaVar.d();
                }
                int[] iArr = new int[2];
                fya fyaVar2 = new fya(new fo4(0.0f));
                gya gyaVar = new gya(1000.0f);
                kw1 kw1Var = nmaVar.W1;
                gyaVar.b((kw1Var == null || !kw1Var.b) ? 800.0f : 10.0f);
                gyaVar.a(1.0f);
                fyaVar2.m = gyaVar;
                nmaVar.s2 = fyaVar2;
                fyaVar2.b(new fla(this, this.c, iArr, (byte) 1));
                nmaVar.s2.a(new qx0(this, (byte) 12));
                nmaVar.s2.h();
                if (atomicReference.get() != null) {
                    bm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
