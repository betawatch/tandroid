// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ri2 extends chc {
    public final ric e;
    public final long f;
    public final pic h;
    public String n;
    public usa r;
    public boolean s = false;

    public ri2(ric ricVar, long j, pic picVar) {
        this.e = ricVar;
        this.f = j;
        this.h = picVar;
        qi2 qi2Var = new qi2(this, (byte) 0);
        if (ricVar.b) {
            qi2Var.run();
        } else {
            ricVar.e.add(qi2Var);
        }
    }

    @Override // chc
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            rfc c = rfc.c(1, R.drawable.msg_archive_hide, ag6.M0(2131751192, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(rfc.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            cq1.p(2131751191, null, arrayList);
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
                    String K3 = pl.K3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String K32 = pl.K3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !io9.s(" ", lowerCase, lowerCase2) && !K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                    }
                }
                long j2 = chat.id;
                rfc rfcVar = new rfc(11);
                rfcVar.x = true;
                rfcVar.y = -j2;
                rfcVar.M(j == j2);
                arrayList.add(rfcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            rfc c2 = rfc.c(2, R.drawable.msg_channel_create, ag6.M0(2131751189, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(rfc.D(null));
        usa usaVar = this.r;
        if (usaVar != null) {
            usaVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // chc
    public final CharSequence a0() {
        return ag6.M0(2131751188, null);
    }

    @Override // chc
    public final void b0(rfc rfcVar, View view) {
        int i = rfcVar.d;
        pic picVar = this.h;
        if (i == 1) {
            picVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (rfcVar.a == 12) {
                finishFragment();
                picVar.a(getMessagesController().M0(Long.valueOf(-rfcVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences e1 = kh7.e1();
        boolean z = e21.a;
        presentFragment(new v8(0));
        e1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // chc
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override // chc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        tsa D = this.simpleActionBar.D();
        getResourceProvider();
        usa a = D.a(0, R.drawable.outline_header_search);
        a.N();
        a.E0 = new p20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        this.r.setContentDescription(ag6.M0(2131745508, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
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
            ric ricVar = this.e;
            ricVar.b = false;
            ricVar.e.add(new qi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
