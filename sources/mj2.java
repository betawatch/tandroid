// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mj2 extends mjc {
    public final blc e;
    public final long f;
    public final ykc h;
    public String n;
    public fva r;
    public boolean s = false;

    public mj2(blc blcVar, long j, ykc ykcVar) {
        this.e = blcVar;
        this.f = j;
        this.h = ykcVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (blcVar.b) {
            lj2Var.run();
        } else {
            blcVar.e.add(lj2Var);
        }
    }

    @Override // mjc
    public final void a0(ArrayList arrayList, kjc kjcVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            zhc c = zhc.c(1, R.drawable.msg_archive_hide, fi6.M0(2131751194, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(zhc.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(zhc.v(fi6.M0(2131751193, null)));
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
                    if (!lowerCase2.startsWith(lowerCase) && !ms9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                zhc zhcVar = new zhc(11);
                zhcVar.x = true;
                zhcVar.y = -j2;
                zhcVar.N(j == j2);
                arrayList.add(zhcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            zhc c2 = zhc.c(2, R.drawable.msg_channel_create, fi6.M0(2131751191, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(zhc.E(null));
        fva fvaVar = this.r;
        if (fvaVar != null) {
            fvaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // mjc
    public final CharSequence b0() {
        return fi6.M0(2131751190, null);
    }

    @Override // mjc
    public final void c0(zhc zhcVar, View view) {
        int i = zhcVar.d;
        ykc ykcVar = this.h;
        if (i == 1) {
            ykcVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (zhcVar.a == 12) {
                finishFragment();
                ykcVar.a(getMessagesController().M0(Long.valueOf(-zhcVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = ij7.e1();
        boolean z = o21.a;
        presentFragment(new x8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // mjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        eva D = this.simpleActionBar.D();
        getResourceProvider();
        fva a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        this.r.setContentDescription(fi6.M0(2131745476, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // mjc
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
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
            blc blcVar = this.e;
            blcVar.b = false;
            blcVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
