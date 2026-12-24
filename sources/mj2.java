// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mj2 extends lmc {
    public final doc e;
    public final long f;
    public final boc h;
    public String n;
    public kxa r;
    public boolean s = false;

    public mj2(doc docVar, long j, boc bocVar) {
        this.e = docVar;
        this.f = j;
        this.h = bocVar;
        lj2 lj2Var = new lj2(this, (byte) 0);
        if (docVar.b) {
            lj2Var.run();
        } else {
            docVar.e.add(lj2Var);
        }
    }

    @Override // lmc
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            ykc c = ykc.c(1, R.drawable.msg_archive_hide, wi6.M0(2131751191, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(ykc.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(ykc.v(wi6.M0(2131751190, null)));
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
                    String M3 = bm.M3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String M32 = bm.M3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !nu9.t(" ", lowerCase, lowerCase2) && !M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                    }
                }
                long j2 = chat.id;
                ykc ykcVar = new ykc(11);
                ykcVar.x = true;
                ykcVar.y = -j2;
                ykcVar.N(j == j2);
                arrayList.add(ykcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            ykc c2 = ykc.c(2, R.drawable.msg_channel_create, wi6.M0(2131751188, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(ykc.E(null));
        kxa kxaVar = this.r;
        if (kxaVar != null) {
            kxaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // lmc
    public final CharSequence a0() {
        return wi6.M0(2131751187, null);
    }

    @Override // lmc
    public final void b0(ykc ykcVar, View view) {
        int i = ykcVar.d;
        boc bocVar = this.h;
        if (i == 1) {
            bocVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (ykcVar.a == 12) {
                finishFragment();
                bocVar.a(getMessagesController().M0(Long.valueOf(-ykcVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = pk7.e1();
        boolean z = l21.a;
        presentFragment(new x8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // lmc
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override // lmc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        jxa D = this.simpleActionBar.D();
        getResourceProvider();
        kxa a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new y20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.r.setContentDescription(wi6.M0(2131745426, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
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
            doc docVar = this.e;
            docVar.b = false;
            docVar.e.add(new lj2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
