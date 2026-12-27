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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u1f extends on9 {
    public pse H;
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

    public u1f(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f != 2;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = cz6.p(this.n, " ", str, new StringBuilder("#color"));
        }
        pse pseVar = this.H;
        if (pseVar != null) {
            an.r(pseVar);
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
                pse pseVar2 = new pse(this, str, (byte) 24);
                this.H = pseVar2;
                an.i3(pseVar2, 500L);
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
        wp7 w1 = wp7.w1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject g2 = w1.g2(wp7.w1(i2).v3);
        if (!(g2 instanceof TLRPC.User)) {
            if (!z || this.x) {
                return;
            }
            this.x = true;
            f0d f0dVar = new f0d();
            i7 = ((e) wallpapersListActivity).currentAccount;
            f0dVar.username = wp7.w1(i7).v3;
            i8 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i8).sendRequest(f0dVar, new sia(this, (byte) 26));
            return;
        }
        n5d n5dVar = new n5d();
        n5dVar.query = w50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        n5dVar.bot = wp7.w1(i3).u1((TLRPC.User) g2);
        n5dVar.offset = str2;
        n5dVar.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(n5dVar, new f52(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override // un9
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.I.R);
    }

    @Override // un9
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            return i == 0 ? 2 : 1;
        }
        return 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((kh5) view).setText(oo6.M0(2131745377, null));
                return;
            }
            return;
        }
        u0f u0fVar = (u0f) view;
        WallpapersListActivity wallpapersListActivity = this.I;
        int i3 = i * wallpapersListActivity.R;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.R);
        byte b = wallpapersListActivity.R;
        u0fVar.d(b, i3 == 0, i3 / b == ceil - 1);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            u0fVar.e(i5 < arrayList.size() ? arrayList.get(i5) : null, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, pn9, vqd] */
    /* JADX WARN: Type inference failed for: r6v5, types: [kh5] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        p52 p52Var;
        byte b = 2;
        Context context = this.c;
        if (i != 0) {
            p52Var = null;
            if (i == 1) {
                ?? vqdVar = new vqd(context, 0 == true ? 1 : 0, (byte) 14);
                vqdVar.setItemAnimator(null);
                vqdVar.setLayoutAnimation(null);
                yt ytVar = new yt((byte) 20);
                vqdVar.setPadding(an.M(7.0f), 0, an.M(7.0f), 0);
                vqdVar.setClipToPadding(false);
                ytVar.i1(0);
                vqdVar.setLayoutManager(ytVar);
                vqdVar.setAdapter(new zc(this, (byte) 15));
                vqdVar.setOnItemClickListener(new y9e(this, b));
                p52Var = vqdVar;
            } else if (i == 2) {
                p52Var = new kh5(context, null);
            }
        } else {
            p52Var = new p52(this, context, b);
            p52Var.setTag(-33024);
        }
        if (i == 1) {
            p52Var.setLayoutParams(new co9(-1, an.M(60.0f)));
        } else {
            p52Var.setLayoutParams(new co9(-1, -2));
        }
        return new zm9(p52Var);
    }
}
