// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    public fd(int i, View view, iq2 iq2Var, bqd bqdVar) {
        super(i, view, iq2Var, bqdVar);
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
        this.f.a(bdVar, hyg.o(q28.m4, -2));
    }

    public static tgc e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((tgc) arrayList.get(i)).id, str)) {
                return (tgc) arrayList.get(i);
            }
        }
        return null;
    }

    @Override // cf7
    public final int getMenuAnchorTint() {
        int i = yc.h;
        return fqd.q1(0.06f, fqd.u0(fqd.Fe, this.d));
    }

    @Override // cf7
    public final int getMenuDimAlpha() {
        return 51;
    }

    public final void o(boolean z) {
        String str;
        bd bdVar = this.H;
        byte b = 0;
        if (z) {
            an.r(this.U);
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
        ui2 ui2Var = new ui2((Object) this, (Object) str2, (byte) 2);
        qc qcVar = this.y;
        qcVar.getClass();
        juc jucVar = new juc();
        jucVar.provider = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        jucVar.query = str2;
        jucVar.offset = TextUtils.isEmpty(str3) ? null : str3;
        jucVar.limit = 20;
        this.O = ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(jucVar, new oc(b), ui2Var);
        bdVar.c();
    }
}
