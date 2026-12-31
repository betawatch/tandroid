// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements en8, dl3 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pn1(wu1 wu1Var, boolean z, z77 z77Var, int i) {
        this.c = wu1Var;
        this.a = z;
        this.d = z77Var;
        this.b = i;
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    @Override // en8
    public final void a(mfc mfcVar) {
        int i;
        wu1 wu1Var = (wu1) this.c;
        z77 z77Var = (z77) this.d;
        if (!this.a) {
            if (mfcVar instanceof kgc) {
                mfc mfcVar2 = z77Var.k.media;
                if (mfcVar2 instanceof kgc) {
                    ((kgc) mfcVar).completions = ((kgc) mfcVar2).completions;
                }
            }
            z77Var.k.media = mfcVar;
            wu1Var.getSendMessagesHelper().s(z77Var, null, null, null, null, null, null, null, false, false, null);
            return;
        }
        l7e l7eVar = new l7e();
        l7eVar.list = new ArrayList<>();
        l7eVar.peer = wu1Var.getMessagesController().n1(z77.E0(z77Var.k));
        l7eVar.msg_id = z77Var.j1();
        if (mfcVar instanceof kgc) {
            kgc kgcVar = (kgc) mfcVar;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = this.b;
                if (i2 >= i) {
                    break;
                }
                i3 = Math.max(i3, kgcVar.todo.list.get(i2).id);
                i2++;
            }
            while (i < kgcVar.todo.list.size()) {
                p1d p1dVar = kgcVar.todo.list.get(i);
                if (p1dVar.id <= i3) {
                    p1dVar.id = i3 + 1;
                }
                l7eVar.list.add(p1dVar);
                i3 = Math.max(i3, p1dVar.id);
                i++;
            }
            mfc mfcVar3 = z77Var.k.media;
            if (mfcVar3 instanceof kgc) {
                kgcVar.completions = ((kgc) mfcVar3).completions;
            }
        }
        z77Var.k.media = mfcVar;
        wu1Var.getConnectionsManager().sendRequest(l7eVar, null);
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.I1;
        long j = ((vi7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (nth.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (nth.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!gg7.w1(i3).C(bundle, jl3Var, null, null)) {
            return true;
        }
        ws7.f(i3).k(ws7.s, new Object[0]);
        cw6.e0(i3).W1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        fo5 O = launchActivity.O();
        ((ActionBarLayout) O).U(new wu1(bundle), true, false);
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public /* synthetic */ pn1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
