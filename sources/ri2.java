// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ri2 extends nfc {
    public final chc e;
    public final long f;
    public final ahc h;
    public String n;
    public ira r;
    public boolean s = false;

    public ri2(chc chcVar, long j, ahc ahcVar) {
        this.e = chcVar;
        this.f = j;
        this.h = ahcVar;
        qi2 qi2Var = new qi2(this, (byte) 0);
        if (chcVar.b) {
            qi2Var.run();
        } else {
            chcVar.e.add(qi2Var);
        }
    }

    @Override // nfc
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            cec c = cec.c(1, R.drawable.msg_archive_hide, pf6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(cec.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            cq1.o(2131751191, null, arrayList);
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !ne2.n0(chat)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String J3 = ol.J3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String J32 = ol.J3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !dn9.t(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                    }
                }
                long j2 = chat.id;
                cec cecVar = new cec(11);
                cecVar.x = true;
                cecVar.y = -j2;
                cecVar.M(j == j2);
                arrayList.add(cecVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            cec c2 = cec.c(2, R.drawable.msg_channel_create, pf6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(cec.D(null));
        ira iraVar = this.r;
        if (iraVar != null) {
            iraVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // nfc
    public final CharSequence a0() {
        return pf6.M0(2131751188, null);
    }

    @Override // nfc
    public final void b0(cec cecVar, View view) {
        int i = cecVar.d;
        ahc ahcVar = this.h;
        if (i == 1) {
            ahcVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (cecVar.a == 12) {
                finishFragment();
                ahcVar.a(getMessagesController().M0(Long.valueOf(-cecVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = zg7.e1();
        boolean z = d21.a;
        presentFragment(new u8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // nfc
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override // nfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        hra E = this.simpleActionBar.E();
        getResourceProvider();
        ira a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new o20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        this.r.setContentDescription(pf6.M0(2131745551, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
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
            chc chcVar = this.e;
            chcVar.b = false;
            chcVar.e.add(new qi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
