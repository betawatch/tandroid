// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class il2 extends mce {
    public final eee e;
    public final long f;
    public final cee h;
    public String n;
    public v3b r;
    public boolean s = false;

    public il2(eee eeeVar, long j, cee ceeVar) {
        this.e = eeeVar;
        this.f = j;
        this.h = ceeVar;
        hl2 hl2Var = new hl2(this, (byte) 0);
        if (eeeVar.b) {
            hl2Var.run();
        } else {
            eeeVar.e.add(hl2Var);
        }
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        u3b E = this.simpleActionBar.E();
        getResourceProvider();
        v3b a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        this.r.setContentDescription(oo6.M0(2131745398, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            zae c = zae.c(1, R.drawable.msg_archive_hide, oo6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(zae.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(zae.v(oo6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !xg2.n0(chat)) {
                i++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = an.N3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String N32 = an.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !dd9.s(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = chat.id;
                zae zaeVar = new zae(11);
                zaeVar.x = true;
                zaeVar.y = -j2;
                zaeVar.N(j == j2);
                arrayList.add(zaeVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i == 0) {
            zae c2 = zae.c(2, R.drawable.msg_channel_create, oo6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(zae.E(null));
        v3b v3bVar = this.r;
        if (v3bVar != null) {
            v3bVar.setVisibility(i > 5 ? 0 : 8);
        }
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131751154, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        int i = zaeVar.d;
        cee ceeVar = this.h;
        if (i == 1) {
            ceeVar.a(null);
            finishFragment();
            return;
        }
        if (i != 2) {
            if (zaeVar.a == 12) {
                finishFragment();
                ceeVar.a(getMessagesController().O0(Long.valueOf(-zaeVar.y)));
                return;
            }
            return;
        }
        this.s = true;
        SharedPreferences g1 = wp7.g1();
        boolean z = z31.a;
        presentFragment(new x8(0));
        g1.edit().putBoolean("channel_intro", true).apply();
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.s) {
            eee eeeVar = this.e;
            eeeVar.b = false;
            eeeVar.e.add(new hl2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
