// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mj2 extends vjc {
    public final klc e;
    public final long f;
    public final ilc h;
    public String n;
    public jva r;
    public boolean s = false;

    public mj2(klc klcVar, long j, ilc ilcVar) {
        this.e = klcVar;
        this.f = j;
        this.h = ilcVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (klcVar.b) {
            lj2Var.run();
        } else {
            klcVar.e.add(lj2Var);
        }
    }

    @Override // vjc
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            iic c = iic.c(1, R.drawable.msg_archive_hide, ii6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(iic.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(iic.v(ii6.M0(2131751193, null)));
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
                    if (!lowerCase2.startsWith(lowerCase) && !qs9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                iic iicVar = new iic(11);
                iicVar.x = true;
                iicVar.y = -j2;
                iicVar.N(j == j2);
                arrayList.add(iicVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            iic c2 = iic.c(2, R.drawable.msg_channel_create, ii6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(iic.E(null));
        jva jvaVar = this.r;
        if (jvaVar != null) {
            jvaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // vjc
    public final CharSequence b0() {
        return ii6.M0(2131751190, null);
    }

    @Override // vjc
    public final void c0(iic iicVar, View view) {
        int i = iicVar.d;
        ilc ilcVar = this.h;
        if (i == 1) {
            ilcVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (iicVar.a == 12) {
                finishFragment();
                ilcVar.a(getMessagesController().M0(Long.valueOf(-iicVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = mj7.e1();
        boolean z = o21.a;
        presentFragment(new x8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // vjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        iva D = this.simpleActionBar.D();
        getResourceProvider();
        jva a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        this.r.setContentDescription(ii6.M0(2131745476, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // vjc
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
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
            klc klcVar = this.e;
            klcVar.b = false;
            klcVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
