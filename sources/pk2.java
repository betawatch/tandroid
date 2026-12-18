// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pk2 extends msc {
    public final duc e;
    public final long f;
    public final buc h;
    public String n;
    public g3b r;
    public boolean s = false;

    public pk2(duc ducVar, long j, buc bucVar) {
        this.e = ducVar;
        this.f = j;
        this.h = bucVar;
        ok2 ok2Var = new ok2(this, (byte) 0);
        if (ducVar.b) {
            ok2Var.run();
        } else {
            ducVar.e.add(ok2Var);
        }
    }

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        f3b C = this.simpleActionBar.C();
        getResourceProvider();
        g3b a = C.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new i30(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.r.setContentDescription(on6.M0(2131745440, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            zqc c = zqc.c(1, R.drawable.msg_archive_hide, on6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(zqc.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(zqc.v(on6.M0(2131751193, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !dg2.n0(chat)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String L3 = cm.L3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String L32 = cm.L3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !le9.t(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                zqc zqcVar = new zqc(11);
                zqcVar.x = true;
                zqcVar.y = -j2;
                zqcVar.N(j == j2);
                arrayList.add(zqcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            zqc c2 = zqc.c(2, R.drawable.msg_channel_create, on6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(zqc.E(null));
        g3b g3bVar = this.r;
        if (g3bVar != null) {
            g3bVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // msc
    public final CharSequence h0() {
        return on6.M0(2131751190, null);
    }

    @Override // msc
    public final void i0(zqc zqcVar, View view) {
        int i = zqcVar.d;
        buc bucVar = this.h;
        if (i == 1) {
            bucVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (zqcVar.a == 12) {
                finishFragment();
                bucVar.a(getMessagesController().M0(Long.valueOf(-zqcVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = ep7.e1();
        boolean z = g31.a;
        presentFragment(new x8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // msc
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.s) {
            duc ducVar = this.e;
            ducVar.b = false;
            ducVar.e.add(new ok2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
