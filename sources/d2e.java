// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d2e extends qne implements mp4 {
    public final FrameLayout c0;
    public final pn9 d0;
    public final vh6 e0;
    public final c2e f0;
    public vvd g0;
    public String h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public boolean r0;
    public boolean s0;
    public final ilb t0;
    public final um9 u0;
    public boolean v0;
    public final wp0 w0;
    public final zk8 x0;
    public final ArrayList y0;
    public final /* synthetic */ h2e z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2e(h2e h2eVar, Context context) {
        super(context, null);
        this.z0 = h2eVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new zk8(this, (byte) 29);
        pn9 pn9Var = new pn9(context, null);
        this.d0 = pn9Var;
        c2e c2eVar = new c2e(this);
        this.f0 = c2eVar;
        pn9Var.setAdapter(c2eVar);
        vh6 vh6Var = new vh6();
        this.e0 = vh6Var;
        pn9Var.setLayoutManager(vh6Var);
        pn9Var.setOnItemClickListener(new if9(this, (byte) 27));
        pn9Var.setOnScrollListener(new obb(this, (byte) 9));
        ht4 ht4Var = new ht4(context, null);
        ht4Var.setViewType(7);
        ht4Var.x = false;
        ht4Var.setUseHeaderOffset(true);
        ilb ilbVar = new ilb(context, ht4Var, 1, null);
        this.t0 = ilbVar;
        ilbVar.d.setText(oo6.M0(2131747736, null));
        ilbVar.e.setVisibility(8);
        ilbVar.setVisibility(8);
        ilbVar.addView(ht4Var, 0);
        ilbVar.setAnimateLayoutChange(true);
        pn9Var.setEmptyView(ilbVar);
        pn9Var.a2 = true;
        pn9Var.b2 = false;
        frameLayout.addView(ilbVar);
        frameLayout.addView(pn9Var);
        N();
        um9 um9Var = new um9(pn9Var, true);
        this.u0 = um9Var;
        pn9Var.setItemsEnterAnimator(um9Var);
        wp0 wp0Var = new wp0(this);
        this.w0 = wp0Var;
        setAdapter(wp0Var);
    }

    public final void L(String str) {
        int i;
        if (this.v0) {
            return;
        }
        f9d f9dVar = new f9d();
        h2e h2eVar = this.z0;
        f9dVar.peer = h2eVar.getMessagesController().n1(-h2eVar.a);
        f9dVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        byte b = 20;
        f9dVar.limit = 20;
        f9dVar.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            f9dVar.offset_id = ((hh7) w50.g(1, arrayList)).i1();
        }
        this.v0 = true;
        i = ((e) h2eVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(f9dVar, new z2b(this, str, b));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        h2e h2eVar = this.z0;
        int i2 = 0;
        if (view != frameLayout) {
            if (view instanceof np4) {
                np4 np4Var = (np4) view;
                np4Var.c.b(0, false);
                np4Var.h(-h2eVar.a, 0L, 0L, 0L, fq4.n3[((b2e) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
                return;
            }
            if (view instanceof zca) {
                zca zcaVar = (zca) view;
                zcaVar.a.b(0, false);
                zcaVar.O = str;
                zcaVar.d(false);
                return;
            }
            return;
        }
        vvd vvdVar = this.g0;
        if (vvdVar != null) {
            an.r(vvdVar);
            this.g0 = null;
        }
        this.v0 = false;
        this.s0 = false;
        ArrayList arrayList = this.i0;
        arrayList.clear();
        this.j0.clear();
        N();
        if (!TextUtils.isEmpty(str)) {
            N();
            this.r0 = true;
            this.t0.e(true, true);
            vvd vvdVar2 = new vvd((Object) this, (Object) str, (byte) 4);
            this.g0 = vvdVar2;
            an.i3(vvdVar2, 200L);
            return;
        }
        this.r0 = false;
        arrayList.clear();
        while (true) {
            ArrayList arrayList2 = h2eVar.b;
            if (i2 >= arrayList2.size()) {
                N();
                return;
            }
            if (((a2e) arrayList2.get(i2)).c != null) {
                arrayList.add(((a2e) arrayList2.get(i2)).c);
                ((a2e) arrayList2.get(i2)).c.searchQuery = null;
            }
            i2++;
        }
    }

    public final void N() {
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.q0 = 0;
        ArrayList arrayList = this.i0;
        if (!arrayList.isEmpty()) {
            int i = this.q0;
            int i2 = i + 1;
            this.q0 = i2;
            this.k0 = i;
            this.l0 = i2;
            int size = arrayList.size() + i2;
            this.q0 = size;
            this.m0 = size;
        }
        ArrayList arrayList2 = this.j0;
        if (!arrayList2.isEmpty()) {
            int i3 = this.q0;
            int i4 = i3 + 1;
            this.q0 = i4;
            this.n0 = i3;
            this.o0 = i4;
            int size2 = arrayList2.size() + i4;
            this.q0 = size2;
            this.p0 = size2;
        }
        this.f0.f();
    }

    @Override // mp4
    public final boolean b(fp4 fp4Var) {
        if (fp4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            hh7 hh7Var = (hh7) arrayList.get(i);
            if (hh7Var != null && hh7Var.i1() == fp4Var.b && hh7.E0(hh7Var.k) == fp4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override // mp4
    public final void c() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        aVar.W(null, null);
    }

    @Override // mp4
    public final void l(hh7 hh7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(hh7Var)) {
            arrayList.add(hh7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.C();
        }
    }

    @Override // mp4
    public final void p(hh7 hh7Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = hh7.E0(hh7Var.k);
        boolean B = cm3.B(E0);
        h2e h2eVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (cm3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            i = ((e) h2eVar).currentAccount;
            TLRPC.Chat O0 = wp7.w1(k5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", hh7Var.i1());
        h2eVar.presentFragment(new qx1(bundle));
    }

    @Override // mp4
    public final boolean z() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.D();
    }
}
