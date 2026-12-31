// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i5g extends qb9 {
    public d5g H;
    public final /* synthetic */ WallpapersListActivity I;
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public boolean f = true;
    public String h;
    public String n;
    public String r;
    public int s;
    public int w;
    public boolean x;
    public String y;

    public i5g(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.f != 2;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = zo6.q(this.n, " ", str, new StringBuilder("#color"));
        }
        d5g d5gVar = this.H;
        if (d5gVar != null) {
            pm.r(d5gVar);
            this.H = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.e;
        ArrayList arrayList = this.d;
        byte b = 1;
        WallpapersListActivity wallpapersListActivity = this.I;
        if (isEmpty) {
            arrayList.clear();
            hashMap.clear();
            this.f = true;
            this.h = null;
            if (this.s != 0) {
                i = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i).cancelRequest(this.s, true);
                this.s = 0;
            }
            wallpapersListActivity.O.c();
        } else {
            wallpapersListActivity.O.b();
            if (z) {
                arrayList.clear();
                hashMap.clear();
                this.f = true;
                F(str, "", true);
                this.h = str;
                f();
            } else {
                d5g d5gVar2 = new d5g(this, str, b);
                this.H = d5gVar2;
                pm.i3(d5gVar2, 500L);
            }
        }
        f();
    }

    public final void F(String str, String str2, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = this.s;
        WallpapersListActivity wallpapersListActivity = this.I;
        if (i10 != 0) {
            i9 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i9).cancelRequest(this.s, true);
            this.s = 0;
        }
        this.y = str;
        i = ((e) wallpapersListActivity).currentAccount;
        gg7 w1 = gg7.w1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject g2 = w1.g2(gg7.w1(i2).v3);
        if (!(g2 instanceof s8d)) {
            if (!z || this.x) {
                return;
            }
            this.x = true;
            n5e n5eVar = new n5e();
            i7 = ((e) wallpapersListActivity).currentAccount;
            n5eVar.username = gg7.w1(i7).v3;
            i8 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i8).sendRequest(n5eVar, new oka(this, (byte) 25));
            return;
        }
        sae saeVar = new sae();
        saeVar.query = c50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        saeVar.bot = gg7.w1(i3).u1((s8d) g2);
        saeVar.offset = str2;
        saeVar.peer = new p4c();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(saeVar, new f22(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override // vb9
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.I.R);
    }

    @Override // vb9
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            return i == 0 ? 2 : 1;
        }
        return 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((qa5) view).setText(rf6.M0(2131745344, null));
                return;
            }
            return;
        }
        i4g i4gVar = (i4g) view;
        WallpapersListActivity wallpapersListActivity = this.I;
        int i3 = i * wallpapersListActivity.R;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.R);
        byte b = wallpapersListActivity.R;
        i4gVar.d(b, i3 == 0, i3 / b == ceil - 1);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            i4gVar.e(i5 < arrayList.size() ? arrayList.get(i5) : null, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, pve, rb9] */
    /* JADX WARN: Type inference failed for: r6v5, types: [qa5] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        p22 p22Var;
        byte b = 2;
        Context context = this.c;
        if (i != 0) {
            p22Var = null;
            if (i == 1) {
                ?? pveVar = new pve(context, 0 == true ? 1 : 0, (byte) 14);
                pveVar.setItemAnimator(null);
                pveVar.setLayoutAnimation(null);
                nt ntVar = new nt((byte) 20);
                pveVar.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
                pveVar.setClipToPadding(false);
                ntVar.i1(0);
                pveVar.setLayoutManager(ntVar);
                pveVar.setAdapter(new xc(this, (byte) 24));
                pveVar.setOnItemClickListener(new bef(this, b));
                p22Var = pveVar;
            } else if (i == 2) {
                p22Var = new qa5(context, null);
            }
        } else {
            p22Var = new p22(this, context, b);
            p22Var.setTag(-33024);
        }
        if (i == 1) {
            p22Var.setLayoutParams(new dc9(-1, pm.M(60.0f)));
        } else {
            p22Var.setLayoutParams(new dc9(-1, -2));
        }
        return new bb9(p22Var);
    }
}
