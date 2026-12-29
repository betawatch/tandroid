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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dv7 extends i8f {
    public String H;
    public nva I;
    public boolean J;
    public boolean K;
    public final uv7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public yv6 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public dv7(uv7 uv7Var) {
        this.e = uv7Var;
    }

    @Override // i8f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        nva a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new s30(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        r0();
        this.a.l(new xd7(this, (byte) 3));
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // i8f
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        if (this.h != 0 || !TextUtils.isEmpty(this.H)) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                jz4 jz4Var = new jz4((Object) this, (byte) 23);
                int i2 = cv7.b;
                v6f M = v6f.M(cv7.class);
                M.y = longValue;
                M.H = jz4Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                v6f e = v6f.e(-1, fj6.M0(2131747703, null));
                e.g = false;
                arrayList.add(e);
            }
            if (!this.s && this.w) {
                arrayList.add(v6f.q(-2, 6));
            }
        } else if (!this.K && this.w) {
            v6f e2 = v6f.e(-1, fj6.M0(2131747820, null));
            e2.g = false;
            arrayList.add(e2);
        }
        arrayList.add(v6f.E(fj6.M0(2131747819, null)));
    }

    @Override // i8f
    public final CharSequence i0() {
        return fj6.M0(2131747821, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // i8f
    public final void j0(v6f v6fVar, View view) {
        long j = v6fVar.y;
        if (j != 0) {
            o0(j);
        }
    }

    @Override // i8f
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void l0(String str, TLObject tLObject, boolean z) {
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.equals(str, TextUtils.isEmpty(this.H) ? null : this.H)) {
            if (!(tLObject instanceof vad)) {
                this.s = true;
                return;
            }
            vad vadVar = (vad) tLObject;
            getMessagesController().o4(vadVar.users, false);
            getMessagesController().h4(vadVar.chats, false);
            ArrayList arrayList = this.f;
            if (z) {
                arrayList.clear();
            }
            ArrayList<uad> arrayList2 = vadVar.items;
            int size = arrayList2.size();
            while (i < size) {
                uad uadVar = arrayList2.get(i);
                i++;
                ukc ukcVar = uadVar.peer;
                long j = ukcVar == null ? 0L : -gj3.n(ukcVar);
                if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            String str2 = vadVar.next_offset;
            this.n = str2;
            boolean isEmpty = TextUtils.isEmpty(str2);
            this.s = isEmpty;
            this.w = true;
            if (str == null) {
                this.h = vadVar.count;
                if (z && isEmpty) {
                    ArrayList arrayList3 = rv7.e(this.currentAccount).g;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                }
            }
            xa xaVar = this.a;
            if (xaVar != null) {
                xaVar.j3.O(true);
            }
            r0();
        }
    }

    public final void m0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = rv7.e(this.currentAccount).g;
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
                uv7 uv7Var = this.e;
                if (uv7Var != null) {
                    yv7 yv7Var = uv7Var.b;
                    yv7Var.f = true;
                    yv7Var.L = i2;
                }
                xa xaVar = this.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
                r0();
                v41.b0(this).g0(tL_error, false);
                return;
            }
        }
        v41.e0(tL_error);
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
        axd axdVar = new axd();
        axdVar.query = str;
        String str2 = this.n;
        String str3 = str2 != null ? str2 : "";
        axdVar.offset = str3;
        axdVar.limit = 50;
        this.x = getConnectionsManager().sendRequest(axdVar, new mk1((Object) this, (Object) str, TextUtils.isEmpty(str3), (byte) 11));
    }

    public final void o0(long j) {
        Bundle k = zt6.k(j, "chat_id");
        if (getMessagesController().C(k, this, null, null)) {
            presentFragment(new yv1(k));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        bxb S;
        ArrayList arrayList = new ArrayList(rv7.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().O0(l) == null && (S = getMessagesStorage().S(l.longValue())) != null) {
                getMessagesController().f4(S, true);
            }
        }
        n0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        yv6 yv6Var = this.y;
        if (yv6Var != null) {
            nm.r(yv6Var);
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
        yv6 yv6Var = this.y;
        if (yv6Var != null) {
            nm.r(yv6Var);
        }
        yv6 yv6Var2 = new yv6(this, (byte) 29);
        this.y = yv6Var2;
        nm.i3(yv6Var2, str == null ? 0L : 300L);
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
            rv7.m(this.currentAccount, j, new bv7(this, j, indexOf, (byte) 0), false);
            uv7 uv7Var = this.e;
            if (uv7Var != null) {
                int i = this.h;
                yv7 yv7Var = uv7Var.b;
                yv7Var.f = true;
                yv7Var.L = i;
            }
            this.a.j3.O(true);
            r0();
            bxb O0 = getMessagesController().O0(Long.valueOf(j));
            e eVar = null;
            SpannableStringBuilder X2 = O0 == null ? null : nm.X2(fj6.a0(null, null, 2131747807, O0.title));
            if (this.h != 0) {
                if (X2 != null) {
                    v41.b0(this).Q(R.raw.news_thumb_up, 36, X2).j();
                }
            } else {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                nm.i3(new kh7(this, eVar, X2, (byte) 19), 300L);
            }
        }
    }

    public final void r0() {
        nva nvaVar = this.I;
        if (nvaVar == null || this.J) {
            return;
        }
        nvaVar.setVisibility(this.h >= 7 ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
