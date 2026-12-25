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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tid extends tn9 {
    public l9d H;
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

    public tid(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f != 2;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = jz6.p(this.n, " ", str, new StringBuilder("#color"));
        }
        l9d l9dVar = this.H;
        if (l9dVar != null) {
            cn.r(l9dVar);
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
                l9d l9dVar2 = new l9d(this, str, (byte) 25);
                this.H = l9dVar2;
                cn.h3(l9dVar2, 500L);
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
        cq7 w1 = cq7.w1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject g2 = w1.g2(cq7.w1(i2).v3);
        if (!(g2 instanceof TLRPC.User)) {
            if (!z || this.x) {
                return;
            }
            this.x = true;
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            i7 = ((e) wallpapersListActivity).currentAccount;
            tLMethod_contacts_resolveUsername.username = cq7.w1(i7).v3;
            i8 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i8).sendRequest(tLMethod_contacts_resolveUsername, new aja(this, (byte) 26));
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.query = y50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tLMethod_messages_getInlineBotResults.bot = cq7.w1(i3).u1((TLRPC.User) g2);
        tLMethod_messages_getInlineBotResults.offset = str2;
        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_getInlineBotResults, new l52(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override // zn9
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.I.R);
    }

    @Override // zn9
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            return i == 0 ? 2 : 1;
        }
        return 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((rh5) view).setText(uo6.M0(2131745377, null));
                return;
            }
            return;
        }
        shd shdVar = (shd) view;
        WallpapersListActivity wallpapersListActivity = this.I;
        int i3 = i * wallpapersListActivity.R;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.R);
        byte b = wallpapersListActivity.R;
        shdVar.d(b, i3 == 0, i3 / b == ceil - 1);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            shdVar.e(i5 < arrayList.size() ? arrayList.get(i5) : null, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, t7c, un9] */
    /* JADX WARN: Type inference failed for: r6v5, types: [rh5] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        v52 v52Var;
        byte b = 2;
        Context context = this.c;
        if (i != 0) {
            v52Var = null;
            if (i == 1) {
                ?? t7cVar = new t7c(context, 0 == true ? 1 : 0, (byte) 14);
                t7cVar.setItemAnimator(null);
                t7cVar.setLayoutAnimation(null);
                au auVar = new au((byte) 20);
                t7cVar.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
                t7cVar.setClipToPadding(false);
                auVar.i1(0);
                t7cVar.setLayoutManager(auVar);
                t7cVar.setAdapter(new i01(this, (byte) 12));
                t7cVar.setOnItemClickListener(new xqc(this, b));
                v52Var = t7cVar;
            } else if (i == 2) {
                v52Var = new rh5(context, null);
            }
        } else {
            v52Var = new v52(this, context, b);
            v52Var.setTag(-33024);
        }
        if (i == 1) {
            v52Var.setLayoutParams(new ho9(-1, cn.M(60.0f)));
        } else {
            v52Var.setLayoutParams(new ho9(-1, -2));
        }
        return new en9(v52Var);
    }
}
