// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k6f extends srf implements nh4 {
    public final FrameLayout c0;
    public final a89 d0;
    public final h66 e0;
    public final xc f0;
    public qwe g0;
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
    public final r0b t0;
    public final f79 u0;
    public boolean v0;
    public final qo0 w0;
    public final cla x0;
    public final ArrayList y0;
    public final /* synthetic */ n6f z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6f(n6f n6fVar, Context context) {
        super(context, null);
        this.z0 = n6fVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new cla(this, (byte) 9);
        a89 a89Var = new a89(context, null);
        this.d0 = a89Var;
        xc xcVar = new xc(this, (byte) 26);
        this.f0 = xcVar;
        a89Var.setAdapter(xcVar);
        h66 h66Var = new h66();
        this.e0 = h66Var;
        a89Var.setLayoutManager(h66Var);
        a89Var.setOnItemClickListener(new k09(this, (byte) 27));
        a89Var.setOnScrollListener(new uha(this, (byte) 14));
        fl4 fl4Var = new fl4(context, null);
        fl4Var.setViewType(7);
        fl4Var.x = false;
        fl4Var.setUseHeaderOffset(true);
        r0b r0bVar = new r0b(context, fl4Var, 1, null);
        this.t0 = r0bVar;
        r0bVar.d.setText(md6.M0(2131747703, null));
        r0bVar.e.setVisibility(8);
        r0bVar.setVisibility(8);
        r0bVar.addView(fl4Var, 0);
        r0bVar.setAnimateLayoutChange(true);
        a89Var.setEmptyView(r0bVar);
        a89Var.a2 = true;
        a89Var.b2 = false;
        frameLayout.addView(r0bVar);
        frameLayout.addView(a89Var);
        N();
        f79 f79Var = new f79(a89Var, true);
        this.u0 = f79Var;
        a89Var.setItemsEnterAnimator(f79Var);
        qo0 qo0Var = new qo0(this);
        this.w0 = qo0Var;
        setAdapter(qo0Var);
    }

    public final void L(String str) {
        int i;
        if (this.v0) {
            return;
        }
        ree reeVar = new ree();
        n6f n6fVar = this.z0;
        reeVar.peer = n6fVar.getMessagesController().n1(-n6fVar.a);
        reeVar.filter = new jhc((byte) 2);
        reeVar.limit = 20;
        reeVar.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            reeVar.offset_id = ((n57) b50.g(1, arrayList)).j1();
        }
        this.v0 = true;
        i = ((e) n6fVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(reeVar, new fja(this, str, (byte) 21));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        n6f n6fVar = this.z0;
        int i2 = 0;
        if (view != frameLayout) {
            if (view instanceof oh4) {
                oh4 oh4Var = (oh4) view;
                oh4Var.c.b(0, false);
                oh4Var.h(-n6fVar.a, 0L, 0L, 0L, gi4.n3[((j6f) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
                return;
            }
            if (view instanceof rv9) {
                rv9 rv9Var = (rv9) view;
                rv9Var.a.b(0, false);
                rv9Var.O = str;
                rv9Var.d(false);
                return;
            }
            return;
        }
        qwe qweVar = this.g0;
        if (qweVar != null) {
            pm.r(qweVar);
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
            qwe qweVar2 = new qwe((Object) this, (Object) str, (byte) 9);
            this.g0 = qweVar2;
            pm.i3(qweVar2, 200L);
            return;
        }
        this.r0 = false;
        arrayList.clear();
        while (true) {
            ArrayList arrayList2 = n6fVar.b;
            if (i2 >= arrayList2.size()) {
                N();
                return;
            }
            if (((i6f) arrayList2.get(i2)).c != null) {
                arrayList.add(((i6f) arrayList2.get(i2)).c);
                ((i6f) arrayList2.get(i2)).c.searchQuery = null;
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

    @Override // nh4
    public final boolean a(jh4 jh4Var) {
        if (jh4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            n57 n57Var = (n57) arrayList.get(i);
            if (n57Var != null && n57Var.j1() == jh4Var.b && n57.E0(n57Var.k) == jh4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override // nh4
    public final void f() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        aVar.W(null, null);
    }

    @Override // nh4
    public final void h(n57 n57Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(n57Var)) {
            arrayList.add(n57Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.C();
        }
    }

    @Override // nh4
    public final void l(n57 n57Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = n57.E0(n57Var.k);
        boolean B = pth.B(E0);
        n6f n6fVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (pth.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            i = ((e) n6fVar).currentAccount;
            jlb O0 = rd7.w1(l5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", n57Var.j1());
        n6fVar.presentFragment(new ku1(bundle));
    }

    @Override // nh4
    public final boolean r() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.D();
    }
}
