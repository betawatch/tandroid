// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class aj2 extends dic {
    public final sjc e;
    public final long f;
    public final pjc h;
    public String n;
    public eua r;
    public boolean s = false;

    public aj2(sjc sjcVar, long j, pjc pjcVar) {
        this.e = sjcVar;
        this.f = j;
        this.h = pjcVar;
        zi2 zi2Var = new zi2(this, (byte) 0);
        if (sjcVar.b) {
            zi2Var.run();
        } else {
            sjcVar.e.add(zi2Var);
        }
    }

    @Override // dic
    public final void Z(ArrayList arrayList, bic bicVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            sgc c = sgc.c(1, R.drawable.msg_archive_hide, kh6.M0(2131751193, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(sgc.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(sgc.v(kh6.M0(2131751192, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !we2.n0(chat)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String L32 = bm.L3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !op9.t(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                    }
                }
                long j2 = chat.id;
                sgc sgcVar = new sgc(11);
                sgcVar.x = true;
                sgcVar.y = -j2;
                sgcVar.M(j == j2);
                arrayList.add(sgcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            sgc c2 = sgc.c(2, R.drawable.msg_channel_create, kh6.M0(2131751190, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(sgc.D(null));
        eua euaVar = this.r;
        if (euaVar != null) {
            euaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // dic
    public final CharSequence a0() {
        return kh6.M0(2131751189, null);
    }

    @Override // dic
    public final void b0(sgc sgcVar, View view) {
        int i = sgcVar.d;
        pjc pjcVar = this.h;
        if (i == 1) {
            pjcVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (sgcVar.a == 12) {
                finishFragment();
                pjcVar.a(getMessagesController().M0(Long.valueOf(-sgcVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = xi7.e1();
        boolean z = o21.a;
        presentFragment(new w8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // dic
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override // dic, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        dua E = this.simpleActionBar.E();
        getResourceProvider();
        eua a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new z20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.r.setContentDescription(kh6.M0(2131745500, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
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
            sjc sjcVar = this.e;
            sjcVar.b = false;
            sjcVar.e.add(new zi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
