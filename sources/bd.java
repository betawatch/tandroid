// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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

    public bd(int i, View view, un2 un2Var, wie wieVar) {
        super(i, view, un2Var, wieVar);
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
        this.f.a(xcVar, nqh.o(yv7.m4, -2));
    }

    public static x4d e(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((x4d) arrayList.get(i)).id, str)) {
                return (x4d) arrayList.get(i);
            }
        }
        return null;
    }

    @Override // s87
    public final int getMenuAnchorTint() {
        int i = uc.h;
        return aje.q1(0.06f, aje.u0(aje.Fe, this.d));
    }

    @Override // s87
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
        jg2 jg2Var = new jg2((Object) this, (Object) str2, (byte) 2);
        nc ncVar = this.y;
        ncVar.getClass();
        wnd wndVar = new wnd();
        wndVar.provider = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        wndVar.query = str2;
        wndVar.offset = TextUtils.isEmpty(str3) ? null : str3;
        wndVar.limit = 20;
        this.O = ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(wndVar, new lc(b), jg2Var);
        xcVar.c();
    }
}
