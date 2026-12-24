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
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nad extends ai9 {
    public c5d E;
    public final /* synthetic */ WallpapersListActivity F;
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

    public nad(WallpapersListActivity wallpapersListActivity, Context context) {
        this.F = wallpapersListActivity;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f != 2;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = j47.o(this.n, " ", str, new StringBuilder("#color"));
        }
        c5d c5dVar = this.E;
        if (c5dVar != null) {
            bm.r(c5dVar);
            this.E = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.e;
        ArrayList arrayList = this.d;
        WallpapersListActivity wallpapersListActivity = this.F;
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
            wallpapersListActivity.L.c();
        } else {
            wallpapersListActivity.L.b();
            if (z) {
                arrayList.clear();
                hashMap.clear();
                this.f = true;
                F(str, "", true);
                this.h = str;
                f();
            } else {
                c5d c5dVar2 = new c5d(this, str, (byte) 11);
                this.E = c5dVar2;
                bm.h3(c5dVar2, 500L);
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
        WallpapersListActivity wallpapersListActivity = this.F;
        if (i10 != 0) {
            i9 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i9).cancelRequest(this.s, true);
            this.s = 0;
        }
        this.y = str;
        i = ((e) wallpapersListActivity).currentAccount;
        pk7 u1 = pk7.u1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject e2 = u1.e2(pk7.u1(i2).s3);
        if (!(e2 instanceof TLRPC.User)) {
            if (!z || this.x) {
                return;
            }
            this.x = true;
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            i7 = ((e) wallpapersListActivity).currentAccount;
            tLMethod_contacts_resolveUsername.username = pk7.u1(i7).s3;
            i8 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i8).sendRequest(tLMethod_contacts_resolveUsername, new mca(this, (byte) 27));
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.query = o40.j("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tLMethod_messages_getInlineBotResults.bot = pk7.u1(i3).s1((TLRPC.User) e2);
        tLMethod_messages_getInlineBotResults.offset = str2;
        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_getInlineBotResults, new h32(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override // gi9
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.F.O);
    }

    @Override // gi9
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            return i == 0 ? 2 : 1;
        }
        return 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((ec5) view).setText(wi6.M0(2131745405, null));
                return;
            }
            return;
        }
        m9d m9dVar = (m9d) view;
        WallpapersListActivity wallpapersListActivity = this.F;
        int i3 = i * wallpapersListActivity.O;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.O);
        byte b = wallpapersListActivity.O;
        m9dVar.d(b, i3 == 0, i3 / b == ceil - 1);
        for (int i4 = 0; i4 < wallpapersListActivity.O; i4++) {
            int i5 = i3 + i4;
            m9dVar.e(i5 < arrayList.size() ? arrayList.get(i5) : null, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v5, types: [ec5] */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, bi9, f1c] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        s32 s32Var;
        byte b = 2;
        byte b2 = 1;
        Context context = this.c;
        if (i != 0) {
            s32Var = null;
            if (i == 1) {
                ?? f1cVar = new f1c(context, 0 == true ? 1 : 0, (byte) 14);
                f1cVar.setItemAnimator(null);
                f1cVar.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 20);
                f1cVar.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
                f1cVar.setClipToPadding(false);
                ysVar.i1(0);
                f1cVar.setLayoutManager(ysVar);
                f1cVar.setAdapter(new sy0(this, (byte) 12));
                f1cVar.setOnItemClickListener(new dad(this, b2));
                s32Var = f1cVar;
            } else if (i == 2) {
                s32Var = new ec5(context, null);
            }
        } else {
            s32Var = new s32(this, context, b);
            s32Var.setTag(-33024);
        }
        if (i == 1) {
            s32Var.setLayoutParams(new oi9(-1, bm.M(60.0f)));
        } else {
            s32Var.setLayoutParams(new oi9(-1, -2));
        }
        return new lh9(s32Var);
    }
}
