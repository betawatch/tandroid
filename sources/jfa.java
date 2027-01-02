// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jfa implements te5, hga {
    public final /* synthetic */ yga a;

    public /* synthetic */ jfa(yga ygaVar) {
        this.a = ygaVar;
    }

    @Override // hga
    public final void P() {
        this.a.h.a(-1);
    }

    @Override // hga
    public final c8 V(String str) {
        zja zjaVar = this.a.h;
        return zjaVar.d(0, 0, null, str, true, true, zjaVar.q0);
    }

    @Override // te5
    public final void d(ue5 ue5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        ue5Var.presentFragment(new ku1(bundle), true);
        yfa yfaVar = this.a.I;
        e eVar = yfaVar.r.k1;
        if (yfaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(yfaVar.n, true);
            yfaVar.n = 0;
        }
        yfaVar.d.clear();
        yfaVar.e = false;
        yfaVar.h = false;
        yfaVar.E(0L);
        w8d b2 = eVar.getMessagesController().b2(Long.valueOf(yfaVar.F()));
        if (b2 != null) {
            eVar.getMessagesController().i3(b2, eVar.getClassGuid(), true, null);
        }
    }

    @Override // hga
    public final c8 i0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        yga ygaVar = this.a;
        c8 e = ygaVar.h.e(0, i, str);
        if (z) {
            int i2 = eve.j7;
            e.d(ygaVar.e0(i2), ygaVar.e0(i2));
        }
        e.setOnClickListener(new sv2(this, z2, runnable));
        return e;
    }
}
