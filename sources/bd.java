// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bd extends ec {
    public final xc E;
    public String F;
    public final ArrayList G;
    public String H;
    public String I;
    public boolean J;
    public boolean K;
    public int L;
    public String M;
    public final ArrayList N;
    public String O;
    public boolean P;
    public final ArrayList Q;
    public final c1 R;
    public final ArrayList S;
    public final nc y;

    public bd(int i, View view, hn2 hn2Var, wqb wqbVar) {
        super(i, view, hn2Var, wqbVar);
        this.G = new ArrayList();
        this.H = "";
        this.L = -1;
        this.N = new ArrayList();
        this.Q = new ArrayList();
        this.R = new c1(this, (byte) 8);
        this.S = new ArrayList();
        this.y = nc.c(i);
        xc xcVar = new xc(this, view.getContext());
        this.E = xcVar;
        this.f.a(xcVar, dve.o(op7.m4, -2));
    }

    public static TL_agent.agentModel f(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((TL_agent.agentModel) arrayList.get(i)).id, str)) {
                return (TL_agent.agentModel) arrayList.get(i);
            }
        }
        return null;
    }

    @Override // m47
    public final int getMenuAnchorTint() {
        int i = uc.h;
        return brb.p1(0.06f, brb.v0(brb.Le, this.d));
    }

    @Override // m47
    public final int getMenuDimAlpha() {
        return 51;
    }

    public final void k(boolean z) {
        String str;
        xc xcVar = this.E;
        byte b = 0;
        if (z) {
            hm.r(this.R);
            if (this.L >= 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.L, true);
                this.L = -1;
            }
            ArrayList arrayList = this.G;
            arrayList.clear();
            this.I = null;
            this.J = false;
            this.K = false;
            if (TextUtils.isEmpty(this.H)) {
                ArrayList arrayList2 = this.N;
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    this.I = this.O;
                    this.J = this.P;
                    xcVar.c();
                    return;
                }
            }
        }
        if (this.K || this.J || (str = this.F) == null) {
            return;
        }
        this.K = true;
        String str2 = this.H;
        String str3 = this.I;
        wf2 wf2Var = new wf2((Object) this, (Object) str2, (byte) 2);
        nc ncVar = this.y;
        ncVar.getClass();
        TL_agent.getModels getmodels = new TL_agent.getModels();
        getmodels.provider = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        getmodels.query = str2;
        getmodels.offset = TextUtils.isEmpty(str3) ? null : str3;
        getmodels.limit = 20;
        this.L = ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(getmodels, new lc(b), wf2Var);
        xcVar.c();
    }
}
