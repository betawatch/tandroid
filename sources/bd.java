// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bd extends fc {
    public final xc H;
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
    public final nc y;

    public bd(int i, View view, vn2 vn2Var, ule uleVar) {
        super(i, view, vn2Var, uleVar);
        this.J = new ArrayList();
        this.K = "";
        this.O = -1;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.U = new b1(this, (byte) 8);
        this.V = new ArrayList();
        this.y = nc.c(i);
        xc xcVar = new xc(this, view.getContext());
        this.H = xcVar;
        this.f.a(xcVar, euh.o(ex7.m4, -2));
    }

    public static r7d e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((r7d) arrayList.get(i)).id, str)) {
                return (r7d) arrayList.get(i);
            }
        }
        return null;
    }

    @Override // y97
    public final int getMenuAnchorTint() {
        int i = uc.h;
        return yle.q1(0.06f, yle.u0(yle.Fe, this.d));
    }

    @Override // y97
    public final int getMenuDimAlpha() {
        return 51;
    }

    public final void o(boolean z) {
        String str;
        xc xcVar = this.H;
        byte b = 0;
        if (z) {
            nm.r(this.U);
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
                    xcVar.c();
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
        kg2 kg2Var = new kg2((Object) this, (Object) str2, (byte) 2);
        nc ncVar = this.y;
        ncVar.getClass();
        rqd rqdVar = new rqd();
        rqdVar.provider = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        rqdVar.query = str2;
        rqdVar.offset = TextUtils.isEmpty(str3) ? null : str3;
        rqdVar.limit = 20;
        this.O = ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(rqdVar, new lc(b), kg2Var);
        xcVar.c();
    }
}
