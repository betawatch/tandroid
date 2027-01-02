// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uca implements fq7 {
    public final /* synthetic */ krb a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ lda d;

    public uca(lda ldaVar, krb krbVar, AtomicReference atomicReference, View view) {
        this.d = ldaVar;
        this.a = krbVar;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lda ldaVar = this.d;
        a89 a89Var = ldaVar.y1;
        jda jdaVar = ldaVar.F1;
        a aVar = ldaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        krb krbVar = this.a;
        if (longValue == (-krbVar.id)) {
            ArrayList arrayList = jdaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && rd7.w1(ldaVar.a).m4.m(-krbVar.id) != null) || atomicReference.get() == null;
            jdaVar.f = rd7.w1(ldaVar.a).m4.m(-krbVar.id);
            jdaVar.d = hif.w(rd7.w1(ldaVar.a).b2(Long.valueOf(krbVar.id)));
            jdaVar.e = hif.x(rd7.w1(ldaVar.a).b2(Long.valueOf(krbVar.id)));
            if (z) {
                jdaVar.f();
            }
            if (jdaVar.f != null) {
                jq7.f(ldaVar.a).n(this, jq7.z5);
            }
            if (z) {
                a89Var.setVisibility(0);
                a89Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (hif.w(rd7.w1(ldaVar.a).b2(Long.valueOf(krbVar.id)))) {
                    aVar.setTitle(pth.t(rd7.w1(ldaVar.a).b2(Long.valueOf(krbVar.id))));
                    aVar.setSubtitle(md6.M0(2131745192, null));
                } else if (lc2.o0(ldaVar.a, krbVar.id)) {
                    int i3 = ldaVar.a;
                    aVar.setTitle(dp4.i(i3, rd7.w1(i3).O0(Long.valueOf(-krbVar.id)), false));
                    aVar.setSubtitle(md6.M0(2131745192, null));
                } else {
                    aVar.setTitle(rd7.w1(ldaVar.a).O0(Long.valueOf(-krbVar.id)).title);
                    aVar.setSubtitle(md6.M0(2131745172, null));
                }
                ldaVar.G2 = ldaVar.F2;
                eoa eoaVar = ldaVar.v2;
                if (eoaVar != null) {
                    eoaVar.d();
                }
                int[] iArr = new int[2];
                eoa eoaVar2 = new eoa(new jl4(0.0f));
                foa foaVar = new foa(1000.0f);
                ku1 ku1Var = ldaVar.Z1;
                foaVar.b((ku1Var == null || !ku1Var.b) ? 800.0f : 10.0f);
                foaVar.a(1.0f);
                eoaVar2.m = foaVar;
                ldaVar.v2 = eoaVar2;
                eoaVar2.b(new hca(this, this.c, iArr, (byte) 1));
                ldaVar.v2.a(new jx0(this, (byte) 12));
                ldaVar.v2.h();
                if (atomicReference.get() != null) {
                    pm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
