// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tlgen.TLMethod_agent_getModels;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fd extends hc {
    public final bd H;
    public String I;
    public final ArrayList J;
    public String K;
    public String L;
    public boolean M;
    public boolean N;
    public int O;
    public String P;
    public final ArrayList Q;
    public String R;
    public boolean S;
    public final ArrayList T;
    public final b1 U;
    public final ArrayList V;
    public final qc y;

    public fd(int i, View view, rq2 rq2Var, h8c h8cVar) {
        super(i, view, rq2Var, h8cVar);
        this.J = new ArrayList();
        this.K = "";
        this.O = -1;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.U = new b1(this, (byte) 8);
        this.V = new ArrayList();
        this.y = qc.c(i);
        bd bdVar = new bd(this, view.getContext());
        this.H = bdVar;
        this.f.a(bdVar, mgf.o(j38.m4, -2));
    }

    public static TL_agent.agentModel e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((TL_agent.agentModel) arrayList.get(i)).id, str)) {
                return (TL_agent.agentModel) arrayList.get(i);
            }
        }
        return null;
    }

    @Override // zf7
    public final int getMenuAnchorTint() {
        int i = yc.h;
        return l8c.q1(0.06f, l8c.u0(l8c.Fe, this.d));
    }

    @Override // zf7
    public final int getMenuDimAlpha() {
        return 51;
    }

    public final void n(boolean z) {
        String str;
        bd bdVar = this.H;
        byte b = 0;
        if (z) {
            cn.r(this.U);
            if (this.O >= 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
                this.O = -1;
            }
            ArrayList arrayList = this.J;
            arrayList.clear();
            this.L = null;
            this.M = false;
            this.N = false;
            if (TextUtils.isEmpty(this.K)) {
                ArrayList arrayList2 = this.Q;
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    this.L = this.R;
                    this.M = this.S;
                    bdVar.c();
                    return;
                }
            }
        }
        if (this.N || this.M || (str = this.I) == null) {
            return;
        }
        this.N = true;
        String str2 = this.K;
        String str3 = this.L;
        ej2 ej2Var = new ej2((Object) this, (Object) str2, (byte) 2);
        qc qcVar = this.y;
        qcVar.getClass();
        TLMethod_agent_getModels tLMethod_agent_getModels = new TLMethod_agent_getModels();
        tLMethod_agent_getModels.provider = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        tLMethod_agent_getModels.query = str2;
        tLMethod_agent_getModels.offset = TextUtils.isEmpty(str3) ? null : str3;
        tLMethod_agent_getModels.limit = 20;
        this.O = ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_getModels, new oc(b), ej2Var);
        bdVar.c();
    }
}
