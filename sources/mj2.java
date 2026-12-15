// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mj2 extends tjc {
    public final ilc e;
    public final long f;
    public final flc h;
    public String n;
    public iva r;
    public boolean s = false;

    public mj2(ilc ilcVar, long j, flc flcVar) {
        this.e = ilcVar;
        this.f = j;
        this.h = flcVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (ilcVar.b) {
            lj2Var.run();
        } else {
            ilcVar.e.add(lj2Var);
        }
    }

    @Override // tjc
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            gic c = gic.c(1, R.drawable.msg_archive_hide, hi6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(gic.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(gic.v(hi6.M0(2131751193, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !bf2.n0(chat)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String L32 = bm.L3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !ps9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                gic gicVar = new gic(11);
                gicVar.x = true;
                gicVar.y = -j2;
                gicVar.N(j == j2);
                arrayList.add(gicVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            gic c2 = gic.c(2, R.drawable.msg_channel_create, hi6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(gic.E(null));
        iva ivaVar = this.r;
        if (ivaVar != null) {
            ivaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // tjc
    public final CharSequence b0() {
        return hi6.M0(2131751190, null);
    }

    @Override // tjc
    public final void c0(gic gicVar, View view) {
        int i = gicVar.d;
        flc flcVar = this.h;
        if (i == 1) {
            flcVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (gicVar.a == 12) {
                finishFragment();
                flcVar.a(getMessagesController().M0(Long.valueOf(-gicVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = lj7.e1();
        boolean z = o21.a;
        presentFragment(new x8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // tjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        hva D = this.simpleActionBar.D();
        getResourceProvider();
        iva a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        this.r.setContentDescription(hi6.M0(2131745476, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // tjc
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.s) {
            ilc ilcVar = this.e;
            ilcVar.b = false;
            ilcVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
