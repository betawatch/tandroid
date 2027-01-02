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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d5g extends z79 {
    public i2g H;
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

    public d5g(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f != 2;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = tm6.r(this.n, " ", str, new StringBuilder("#color"));
        }
        i2g i2gVar = this.H;
        if (i2gVar != null) {
            pm.r(i2gVar);
            this.H = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.e;
        ArrayList arrayList = this.d;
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
                i2g i2gVar2 = new i2g(this, str, (byte) 3);
                this.H = i2gVar2;
                pm.i3(i2gVar2, 500L);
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
        rd7 w1 = rd7.w1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject g2 = w1.g2(rd7.w1(i2).v3);
        if (!(g2 instanceof w8d)) {
            if (!z || this.x) {
                return;
            }
            this.x = true;
            s5e s5eVar = new s5e();
            i7 = ((e) wallpapersListActivity).currentAccount;
            s5eVar.username = rd7.w1(i7).v3;
            i8 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i8).sendRequest(s5eVar, new xfa(this, (byte) 25));
            return;
        }
        xae xaeVar = new xae();
        xaeVar.query = b50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        xaeVar.bot = rd7.w1(i3).u1((w8d) g2);
        xaeVar.offset = str2;
        xaeVar.peer = new z2c();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(xaeVar, new s12(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override // d89
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.I.R);
    }

    @Override // d89
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            return i == 0 ? 2 : 1;
        }
        return 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((u85) view).setText(md6.M0(2131745344, null));
                return;
            }
            return;
        }
        f4g f4gVar = (f4g) view;
        WallpapersListActivity wallpapersListActivity = this.I;
        int i3 = i * wallpapersListActivity.R;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.R);
        byte b = wallpapersListActivity.R;
        f4gVar.d(b, i3 == 0, i3 / b == ceil - 1);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            f4gVar.e(i5 < arrayList.size() ? arrayList.get(i5) : null, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [a89, android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, tve] */
    /* JADX WARN: Type inference failed for: r6v5, types: [u85] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        c22 c22Var;
        byte b = 2;
        Context context = this.c;
        if (i != 0) {
            c22Var = null;
            if (i == 1) {
                ?? tveVar = new tve(context, 0 == true ? 1 : 0, (byte) 14);
                tveVar.setItemAnimator(null);
                tveVar.setLayoutAnimation(null);
                nt ntVar = new nt((byte) 20);
                tveVar.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
                tveVar.setClipToPadding(false);
                ntVar.i1(0);
                tveVar.setLayoutManager(ntVar);
                tveVar.setAdapter(new xc(this, (byte) 28));
                tveVar.setOnItemClickListener(new aef(this, b));
                c22Var = tveVar;
            } else if (i == 2) {
                c22Var = new u85(context, null);
            }
        } else {
            c22Var = new c22(this, context, b);
            c22Var.setTag(-33024);
        }
        if (i == 1) {
            c22Var.setLayoutParams(new l89(-1, pm.M(60.0f)));
        } else {
            c22Var.setLayoutParams(new l89(-1, -2));
        }
        return new k79(c22Var);
    }
}
