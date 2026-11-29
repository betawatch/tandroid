// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ji2 extends pcc {
    public final eec e;
    public final long f;
    public final cec h;
    public String n;
    public moa r;
    public boolean s = false;

    public ji2(eec eecVar, long j, cec cecVar) {
        this.e = eecVar;
        this.f = j;
        this.h = cecVar;
        ii2 ii2Var = new ii2(this, (byte) 0);
        if (eecVar.b) {
            ii2Var.run();
        } else {
            eecVar.e.add(ii2Var);
        }
    }

    @Override // pcc
    public final void Z(ArrayList arrayList, ncc nccVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            ebc c = ebc.c(1, R.drawable.msg_archive_hide, nd6.M0(2131751168, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(ebc.C(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            bq1.o(2131751167, null, arrayList);
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !de2.n0(chat)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String I3 = hm.I3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String I32 = hm.I3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !mk9.t(" ", lowerCase, lowerCase2) && !I32.startsWith(I3) && !I32.contains(" ".concat(I3))) {
                    }
                }
                long j2 = chat.id;
                ebc ebcVar = new ebc(11);
                ebcVar.x = true;
                ebcVar.y = -j2;
                ebcVar.L(j == j2);
                arrayList.add(ebcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            ebc c2 = ebc.c(2, R.drawable.msg_channel_create, nd6.M0(2131751165, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(ebc.C(null));
        moa moaVar = this.r;
        if (moaVar != null) {
            moaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // pcc
    public final CharSequence a0() {
        return nd6.M0(2131751164, null);
    }

    @Override // pcc
    public final void b0(ebc ebcVar, View view) {
        int i = ebcVar.d;
        cec cecVar = this.h;
        if (i == 1) {
            cecVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (ebcVar.a == 12) {
                finishFragment();
                cecVar.a(getMessagesController().N0(Long.valueOf(-ebcVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences f1 = ye7.f1();
        boolean z = f21.a;
        presentFragment(new u8(0));
        f1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // pcc
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override // pcc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        loa v = this.simpleActionBar.v();
        getResourceProvider();
        moa a = v.a(0, R.drawable.outline_header_search);
        a.N();
        a.C0 = new q20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.r.setContentDescription(nd6.M0(2131745532, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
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
            eec eecVar = this.e;
            eecVar.b = false;
            eecVar.e.add(new ii2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
