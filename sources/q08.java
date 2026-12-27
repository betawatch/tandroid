// default package

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q08 extends mce {
    public String H;
    public v3b I;
    public boolean J;
    public boolean K;
    public final e18 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public o47 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public q08(e18 e18Var) {
        this.e = e18Var;
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        v3b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        r0();
        this.a.l(new nj7(this, (byte) 2));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        if (this.h != 0 || !TextUtils.isEmpty(this.H)) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                i35 i35Var = new i35((Object) this, (byte) 23);
                int i2 = p08.b;
                zae M = zae.M(p08.class);
                M.y = longValue;
                M.H = i35Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                zae e = zae.e(-1, oo6.M0(2131747736, null));
                e.g = false;
                arrayList.add(e);
            }
            if (!this.s && this.w) {
                arrayList.add(zae.q(-2, 6));
            }
        } else if (!this.K && this.w) {
            zae e2 = zae.e(-1, oo6.M0(2131747853, null));
            e2.g = false;
            arrayList.add(e2);
        }
        arrayList.add(zae.E(oo6.M0(2131747852, null)));
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131747854, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        long j = zaeVar.y;
        if (j != 0) {
            o0(j);
        }
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    public final void l0(String str, TLObject tLObject, boolean z) {
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.equals(str, TextUtils.isEmpty(this.H) ? null : this.H)) {
            if (!(tLObject instanceof pic)) {
                this.s = true;
                return;
            }
            pic picVar = (pic) tLObject;
            getMessagesController().q4(picVar.users, false);
            getMessagesController().j4(picVar.chats, false);
            ArrayList arrayList = this.f;
            if (z) {
                arrayList.clear();
            }
            ArrayList<oic> arrayList2 = picVar.items;
            int size = arrayList2.size();
            while (i < size) {
                oic oicVar = arrayList2.get(i);
                i++;
                TLRPC.Peer peer = oicVar.peer;
                long j = peer == null ? 0L : -cm3.n(peer);
                if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            String str2 = picVar.next_offset;
            this.n = str2;
            boolean isEmpty = TextUtils.isEmpty(str2);
            this.s = isEmpty;
            this.w = true;
            if (str == null) {
                this.h = picVar.count;
                if (z && isEmpty) {
                    ArrayList arrayList3 = b18.e(this.currentAccount).g;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
            r0();
        }
    }

    public final void m0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = b18.e(this.currentAccount).g;
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        if (!isFinishing()) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = this.f;
            if (!arrayList2.contains(valueOf)) {
                this.K = false;
                arrayList2.add(Math.min(i, arrayList2.size()), Long.valueOf(j));
                int i2 = this.h + 1;
                this.h = i2;
                e18 e18Var = this.e;
                if (e18Var != null) {
                    i18 i18Var = e18Var.b;
                    i18Var.f = true;
                    i18Var.L = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                r0();
                w51.b0(this).g0(tL_error, false);
                return;
            }
        }
        w51.e0(tL_error);
    }

    public final void n0(boolean z) {
        if (z) {
            if (this.x != 0) {
                getConnectionsManager().cancelRequest(this.x, true);
            }
            this.x = 0;
            this.r = false;
            this.n = "";
            this.s = false;
        }
        if (this.r || this.s) {
            return;
        }
        this.r = true;
        String str = TextUtils.isEmpty(this.H) ? null : this.H;
        u0d u0dVar = new u0d();
        u0dVar.query = str;
        String str2 = this.n;
        String str3 = str2 != null ? str2 : "";
        u0dVar.offset = str3;
        u0dVar.limit = 50;
        this.x = getConnectionsManager().sendRequest(u0dVar, new vl1((Object) this, (Object) str, TextUtils.isEmpty(str3), (byte) 11));
    }

    public final void o0(long j) {
        Bundle j2 = cz6.j(j, "chat_id");
        if (getMessagesController().C(j2, this, null, null)) {
            presentFragment(new qx1(j2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        TLRPC.Chat R;
        ArrayList arrayList = new ArrayList(b18.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().O0(l) == null && (R = getMessagesStorage().R(l.longValue())) != null) {
                getMessagesController().h4(R, true);
            }
        }
        n0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        o47 o47Var = this.y;
        if (o47Var != null) {
            an.r(o47Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    public final void p0(String str) {
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.H)) {
            return;
        }
        this.H = str;
        o47 o47Var = this.y;
        if (o47Var != null) {
            an.r(o47Var);
        }
        o47 o47Var2 = new o47(this, (byte) 25);
        this.y = o47Var2;
        an.i3(o47Var2, str == null ? 0L : 300L);
    }

    public final void q0(long j) {
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.K = true;
            }
            b18.m(this.currentAccount, j, new o08(this, j, indexOf, (byte) 0), false);
            e18 e18Var = this.e;
            if (e18Var != null) {
                int i = this.h;
                i18 i18Var = e18Var.b;
                i18Var.f = true;
                i18Var.L = i;
            }
            this.a.j3.O(true);
            r0();
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j));
            e eVar = null;
            SpannableStringBuilder X2 = O0 == null ? null : an.X2(oo6.a0(null, null, 2131747840, O0.title));
            if (this.h != 0) {
                if (X2 != null) {
                    w51.b0(this).Q(R.raw.news_thumb_up, 36, X2).j();
                }
            } else {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                an.i3(new cn7(this, eVar, X2, (byte) 18), 300L);
            }
        }
    }

    public final void r0() {
        v3b v3bVar = this.I;
        if (v3bVar == null || this.J) {
            return;
        }
        v3bVar.setVisibility(this.h >= 7 ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
