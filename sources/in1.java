// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class in1 implements fk8, xj3 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ in1(ku1 ku1Var, boolean z, n57 n57Var, int i) {
        this.c = ku1Var;
        this.a = z;
        this.d = n57Var;
        this.b = i;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // fk8
    public final void a(fec fecVar) {
        int i;
        ku1 ku1Var = (ku1) this.c;
        n57 n57Var = (n57) this.d;
        if (!this.a) {
            if (fecVar instanceof efc) {
                fec fecVar2 = n57Var.k.media;
                if (fecVar2 instanceof efc) {
                    ((efc) fecVar).completions = ((efc) fecVar2).completions;
                }
            }
            n57Var.k.media = fecVar;
            ku1Var.getSendMessagesHelper().s(n57Var, null, null, null, null, null, null, null, false, false, null);
            return;
        }
        q7e q7eVar = new q7e();
        q7eVar.list = new ArrayList<>();
        q7eVar.peer = ku1Var.getMessagesController().n1(n57.E0(n57Var.k));
        q7eVar.msg_id = n57Var.j1();
        if (fecVar instanceof efc) {
            efc efcVar = (efc) fecVar;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = this.b;
                if (i2 >= i) {
                    break;
                }
                i3 = Math.max(i3, efcVar.todo.list.get(i2).id);
                i2++;
            }
            while (i < efcVar.todo.list.size()) {
                t1d t1dVar = efcVar.todo.list.get(i);
                if (t1dVar.id <= i3) {
                    t1dVar.id = i3 + 1;
                }
                q7eVar.list.add(t1dVar);
                i3 = Math.max(i3, t1dVar.id);
                i++;
            }
            fec fecVar3 = n57Var.k.media;
            if (fecVar3 instanceof efc) {
                efcVar.completions = ((efc) fecVar3).completions;
            }
        }
        n57Var.k.media = fecVar;
        ku1Var.getConnectionsManager().sendRequest(q7eVar, null);
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.I1;
        long j = ((gg7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (pth.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (pth.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!rd7.w1(i3).C(bundle, dk3Var, null, null)) {
            return true;
        }
        jq7.f(i3).k(jq7.s, new Object[0]);
        ut6.e0(i3).W1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        hm5 O = launchActivity.O();
        ((ActionBarLayout) O).U(new ku1(bundle), true, false);
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    public /* synthetic */ in1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
