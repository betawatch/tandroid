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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pxf extends bh9 {
    public jxf H;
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

    public pxf(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f != 2;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = zt6.q(this.n, " ", str, new StringBuilder("#color"));
        }
        jxf jxfVar = this.H;
        if (jxfVar != null) {
            nm.r(jxfVar);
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
                jxf jxfVar2 = new jxf(this, str, b);
                this.H = jxfVar2;
                nm.i3(jxfVar2, 500L);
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
        mk7 w1 = mk7.w1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject g2 = w1.g2(mk7.w1(i2).v3);
        if (!(g2 instanceof k2d)) {
            if (!z || this.x) {
                return;
            }
            this.x = true;
            lwd lwdVar = new lwd();
            i7 = ((e) wallpapersListActivity).currentAccount;
            lwdVar.username = mk7.w1(i7).v3;
            i8 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i8).sendRequest(lwdVar, new dra(this, (byte) 25));
            return;
        }
        r1e r1eVar = new r1e();
        r1eVar.query = h50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        r1eVar.bot = mk7.w1(i3).u1((k2d) g2);
        r1eVar.offset = str2;
        r1eVar.peer = new o8c();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(r1eVar, new j32(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override // gh9
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.I.R);
    }

    @Override // gh9
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            return i == 0 ? 2 : 1;
        }
        return 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((kd5) view).setText(fj6.M0(2131745344, null));
                return;
            }
            return;
        }
        owf owfVar = (owf) view;
        WallpapersListActivity wallpapersListActivity = this.I;
        int i3 = i * wallpapersListActivity.R;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.R);
        byte b = wallpapersListActivity.R;
        owfVar.d(b, i3 == 0, i3 / b == ceil - 1);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            owfVar.e(i5 < arrayList.size() ? arrayList.get(i5) : null, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, ch9, ome] */
    /* JADX WARN: Type inference failed for: r6v5, types: [kd5] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        t32 t32Var;
        byte b = 2;
        Context context = this.c;
        if (i != 0) {
            t32Var = null;
            if (i == 1) {
                ?? omeVar = new ome(context, 0 == true ? 1 : 0, (byte) 14);
                omeVar.setItemAnimator(null);
                omeVar.setLayoutAnimation(null);
                lt ltVar = new lt((byte) 20);
                omeVar.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
                omeVar.setClipToPadding(false);
                ltVar.i1(0);
                omeVar.setLayoutManager(ltVar);
                omeVar.setAdapter(new vc(this, (byte) 21));
                omeVar.setOnItemClickListener(new v5f(this, b));
                t32Var = omeVar;
            } else if (i == 2) {
                t32Var = new kd5(context, null);
            }
        } else {
            t32Var = new t32(this, context, b);
            t32Var.setTag(-33024);
        }
        if (i == 1) {
            t32Var.setLayoutParams(new oh9(-1, nm.M(60.0f)));
        } else {
            t32Var.setLayoutParams(new oh9(-1, -2));
        }
        return new mg9(t32Var);
    }
}
