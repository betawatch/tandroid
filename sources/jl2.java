// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jl2 extends yde {
    public final qfe e;
    public final long f;
    public final ofe h;
    public String n;
    public u4b r;
    public boolean s = false;

    public jl2(qfe qfeVar, long j, ofe ofeVar) {
        this.e = qfeVar;
        this.f = j;
        this.h = ofeVar;
        il2 il2Var = new il2(this, (byte) 0);
        if (qfeVar.b) {
            il2Var.run();
        } else {
            qfeVar.e.add(il2Var);
        }
    }

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        t4b E = this.simpleActionBar.E();
        getResourceProvider();
        u4b a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.r.setContentDescription(qo6.M0(2131745398, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            lce c = lce.c(1, R.drawable.msg_archive_hide, qo6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(lce.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(lce.v(qo6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !yg2.n0(chat)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = an.N3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String N32 = an.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !de9.s(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = chat.id;
                lce lceVar = new lce(11);
                lceVar.x = true;
                lceVar.y = -j2;
                lceVar.N(j == j2);
                arrayList.add(lceVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            lce c2 = lce.c(2, R.drawable.msg_channel_create, qo6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(lce.E(null));
        u4b u4bVar = this.r;
        if (u4bVar != null) {
            u4bVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(2131751154, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yde
    public final void j0(lce lceVar, View view) {
        int i = lceVar.d;
        ofe ofeVar = this.h;
        if (i == 1) {
            ofeVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (lceVar.a == 12) {
                finishFragment();
                ofeVar.a(getMessagesController().O0(Long.valueOf(-lceVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences g1 = kq7.g1();
        boolean z = a41.a;
        presentFragment(new x8(0));
        g1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.s) {
            qfe qfeVar = this.e;
            qfeVar.b = false;
            qfeVar.e.add(new il2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
