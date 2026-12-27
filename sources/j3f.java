// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j3f extends no9 {
    public lse H;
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

    public j3f(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f != 2;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = qz6.p(this.n, " ", str, new StringBuilder("#color"));
        }
        lse lseVar = this.H;
        if (lseVar != null) {
            an.r(lseVar);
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
                lse lseVar2 = new lse(this, str, (byte) 27);
                this.H = lseVar2;
                an.i3(lseVar2, 500L);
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
        kq7 w1 = kq7.w1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject g2 = w1.g2(kq7.w1(i2).v3);
        if (!(g2 instanceof TLRPC.User)) {
            if (!z || this.x) {
                return;
            }
            this.x = true;
            n1d n1dVar = new n1d();
            i7 = ((e) wallpapersListActivity).currentAccount;
            n1dVar.username = kq7.w1(i7).v3;
            i8 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i8).sendRequest(n1dVar, new sja(this, (byte) 26));
            return;
        }
        v6d v6dVar = new v6d();
        v6dVar.query = w50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        v6dVar.bot = kq7.w1(i3).u1((TLRPC.User) g2);
        v6dVar.offset = str2;
        v6dVar.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(v6dVar, new g52(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override // to9
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.I.R);
    }

    @Override // to9
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            return i == 0 ? 2 : 1;
        }
        return 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((mh5) view).setText(qo6.M0(2131745377, null));
                return;
            }
            return;
        }
        j2f j2fVar = (j2f) view;
        WallpapersListActivity wallpapersListActivity = this.I;
        int i3 = i * wallpapersListActivity.R;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.R);
        byte b = wallpapersListActivity.R;
        j2fVar.d(b, i3 == 0, i3 / b == ceil - 1);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            j2fVar.e(i5 < arrayList.size() ? arrayList.get(i5) : null, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, esd, oo9] */
    /* JADX WARN: Type inference failed for: r6v5, types: [mh5] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        q52 q52Var;
        byte b = 2;
        Context context = this.c;
        if (i != 0) {
            q52Var = null;
            if (i == 1) {
                ?? esdVar = new esd(context, 0 == true ? 1 : 0, (byte) 14);
                esdVar.setItemAnimator(null);
                esdVar.setLayoutAnimation(null);
                yt ytVar = new yt((byte) 20);
                esdVar.setPadding(an.M(7.0f), 0, an.M(7.0f), 0);
                esdVar.setClipToPadding(false);
                ytVar.i1(0);
                esdVar.setLayoutManager(ytVar);
                esdVar.setAdapter(new zc(this, (byte) 15));
                esdVar.setOnItemClickListener(new kbe(this, b));
                q52Var = esdVar;
            } else if (i == 2) {
                q52Var = new mh5(context, null);
            }
        } else {
            q52Var = new q52(this, context, b);
            q52Var.setTag(-33024);
        }
        if (i == 1) {
            q52Var.setLayoutParams(new bp9(-1, an.M(60.0f)));
        } else {
            q52Var.setLayoutParams(new bp9(-1, -2));
        }
        return new yn9(q52Var);
    }
}
