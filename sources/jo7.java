// default package

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jo7 extends lgf {
    public String H;
    public zja I;
    public boolean J;
    public boolean K;
    public final yo7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public ht6 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public jo7(yo7 yo7Var) {
        this.e = yo7Var;
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        zja a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new m30(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        r0();
        this.a.l(new d67(this, (byte) 4));
        return this.fragmentView;
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        if (this.h != 0 || !TextUtils.isEmpty(this.H)) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                zu4 zu4Var = new zu4((Object) this, (byte) 23);
                int i2 = io7.b;
                zef M = zef.M(io7.class);
                M.y = longValue;
                M.H = zu4Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                zef e = zef.e(-1, md6.M0(2131747703, null));
                e.g = false;
                arrayList.add(e);
            }
            if (!this.s && this.w) {
                arrayList.add(zef.q(-2, 6));
            }
        } else if (!this.K && this.w) {
            zef e2 = zef.e(-1, md6.M0(2131747820, null));
            e2.g = false;
            arrayList.add(e2);
        }
        arrayList.add(zef.E(md6.M0(2131747819, null)));
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131747821, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        long j = zefVar.y;
        if (j != 0) {
            m0(j);
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str, TLObject tLObject, boolean z) {
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.equals(str, TextUtils.isEmpty(this.H) ? null : this.H)) {
            if (!(tLObject instanceof cjd)) {
                this.s = true;
                return;
            }
            cjd cjdVar = (cjd) tLObject;
            getMessagesController().o4(cjdVar.users, false);
            getMessagesController().h4(cjdVar.chats, false);
            ArrayList arrayList = this.f;
            if (z) {
                arrayList.clear();
            }
            ArrayList<bjd> arrayList2 = cjdVar.items;
            int size = arrayList2.size();
            while (i < size) {
                bjd bjdVar = arrayList2.get(i);
                i++;
                ylc ylcVar = bjdVar.peer;
                long j = ylcVar == null ? 0L : -pth.n(ylcVar);
                if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            String str2 = cjdVar.next_offset;
            this.n = str2;
            boolean isEmpty = TextUtils.isEmpty(str2);
            this.s = isEmpty;
            this.w = true;
            if (str == null) {
                this.h = cjdVar.count;
                if (z && isEmpty) {
                    ArrayList arrayList3 = vo7.e(this.currentAccount).g;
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

    public final void k0(int i, long j, bvb bvbVar) {
        if (bvbVar == null) {
            return;
        }
        ArrayList arrayList = vo7.e(this.currentAccount).g;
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
                yo7 yo7Var = this.e;
                if (yo7Var != null) {
                    cp7 cp7Var = yo7Var.b;
                    cp7Var.f = true;
                    cp7Var.L = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                r0();
                d41.b0(this).f0(bvbVar, false);
                return;
            }
        }
        d41.c0(bvbVar);
    }

    public final void l0(boolean z) {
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
        h6e h6eVar = new h6e();
        h6eVar.query = str;
        String str2 = this.n;
        String str3 = str2 != null ? str2 : "";
        h6eVar.offset = str3;
        h6eVar.limit = 50;
        this.x = getConnectionsManager().sendRequest(h6eVar, new oj1((Object) this, (Object) str, TextUtils.isEmpty(str3), (byte) 11));
    }

    public final void m0(long j) {
        Bundle i = s98.i(j, "chat_id");
        if (getMessagesController().C(i, this, null, null)) {
            presentFragment(new ku1(i));
        }
    }

    public final void n0(String str) {
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.H)) {
            return;
        }
        this.H = str;
        ht6 ht6Var = this.y;
        if (ht6Var != null) {
            pm.r(ht6Var);
        }
        ht6 ht6Var2 = new ht6(this, (byte) 25);
        this.y = ht6Var2;
        pm.i3(ht6Var2, str == null ? 0L : 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jlb S;
        ArrayList arrayList = new ArrayList(vo7.e(this.currentAccount).g);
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
                getMessagesController().f4(true, S);
            }
        }
        l0(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ht6 ht6Var = this.y;
        if (ht6Var != null) {
            pm.r(ht6Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    public final void p0(long j) {
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.K = true;
            }
            vo7.m(this.currentAccount, j, new ho7(this, j, indexOf, (byte) 0), false);
            yo7 yo7Var = this.e;
            if (yo7Var != null) {
                int i = this.h;
                cp7 cp7Var = yo7Var.b;
                cp7Var.f = true;
                cp7Var.L = i;
            }
            this.a.j3.O(true);
            r0();
            jlb O0 = getMessagesController().O0(Long.valueOf(j));
            e eVar = null;
            SpannableStringBuilder X2 = O0 == null ? null : pm.X2(md6.a0(null, null, 2131747807, O0.title));
            if (this.h != 0) {
                if (X2 != null) {
                    d41.b0(this).Q(R.raw.news_thumb_up, 36, X2).j();
                }
            } else {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                pm.i3(new ka7(this, eVar, X2, (byte) 19), 300L);
            }
        }
    }

    public final void r0() {
        zja zjaVar = this.I;
        if (zjaVar == null || this.J) {
            return;
        }
        zjaVar.setVisibility(this.h >= 7 ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
