// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nka implements nt7 {
    public final /* synthetic */ TLRPC.Dialog a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ fla d;

    public nka(fla flaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = flaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fla flaVar = this.d;
        td9 td9Var = flaVar.v1;
        dla dlaVar = flaVar.C1;
        a aVar = flaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = dlaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && kh7.s1(flaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null;
            dlaVar.f = kh7.s1(flaVar.a).j4.l(-dialog.id);
            dlaVar.d = bjc.w(kh7.s1(flaVar.a).X1(Long.valueOf(dialog.id)));
            dlaVar.e = bjc.x(kh7.s1(flaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                dlaVar.f();
            }
            if (dlaVar.f != null) {
                rt7.f(flaVar.a).n(this, rt7.v5);
            }
            if (z) {
                td9Var.setVisibility(0);
                td9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (bjc.w(kh7.s1(flaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(uh3.t(kh7.s1(flaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(ag6.M0(2131745341, null));
                } else if (ne2.o0(flaVar.a, dialog.id)) {
                    int i3 = flaVar.a;
                    aVar.setTitle(tr4.j(i3, kh7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(ag6.M0(2131745341, null));
                } else {
                    aVar.setTitle(kh7.s1(flaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(ag6.M0(2131745321, null));
                }
                flaVar.D2 = flaVar.C2;
                axa axaVar = flaVar.s2;
                if (axaVar != null) {
                    axaVar.d();
                }
                int[] iArr = new int[2];
                axa axaVar2 = new axa(new zn4(0.0f));
                bxa bxaVar = new bxa(1000.0f);
                bw1 bw1Var = flaVar.W1;
                bxaVar.b((bw1Var == null || !bw1Var.b) ? 800.0f : 10.0f);
                bxaVar.a(1.0f);
                axaVar2.m = bxaVar;
                flaVar.s2 = axaVar2;
                axaVar2.b(new yja(this, this.c, iArr, (byte) 1));
                flaVar.s2.a(new gx0(this, (byte) 12));
                flaVar.s2.h();
                if (atomicReference.get() != null) {
                    pl.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
