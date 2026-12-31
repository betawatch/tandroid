// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class my3 extends qb9 {
    public String e;
    public s8d f;
    public String h;
    public boolean n;
    public final /* synthetic */ oy3 s;
    public final xx3 c = new xx3((Object) this, (byte) 2);
    public int d = -1;
    public boolean r = false;

    public my3(oy3 oy3Var) {
        this.s = oy3Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        oy3 oy3Var = this.s;
        ArrayList arrayList = oy3Var.n;
        ArrayList arrayList2 = oy3Var.h;
        if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            i2 -= arrayList2.size();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2--;
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i2);
    }

    public final void F() {
        oy3 oy3Var = this.s;
        fz3 fz3Var = oy3Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        oy3Var.d.c(true);
        if (this.d >= 0) {
            int i = fz3.B1;
            ConnectionsManager.getInstance(fz3Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = fz3.B1;
            TLObject g2 = gg7.w1(fz3Var.a).g2(gg7.w1(fz3Var.a).u3);
            if (g2 instanceof s8d) {
                this.f = (s8d) g2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            n5e n5eVar = new n5e();
            int i3 = fz3.B1;
            n5eVar.username = gg7.w1(fz3Var.a).u3;
            this.d = ConnectionsManager.getInstance(fz3Var.a).sendRequest(n5eVar, new hg(this, (byte) 22));
            return;
        }
        sae saeVar = new sae();
        int i4 = fz3.B1;
        saeVar.bot = gg7.w1(fz3Var.a).u1(this.f);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        saeVar.query = str;
        boolean isEmpty = TextUtils.isEmpty(this.h);
        String str2 = this.h;
        saeVar.offset = str2 != null ? str2 : "";
        saeVar.peer = new p4c();
        String str3 = "gif_search_" + saeVar.query + "_" + saeVar.offset;
        wi7.c0(fz3Var.a).P(str3, new tj1(this, isEmpty, saeVar, str3));
    }

    public final void G(String str) {
        oy3 oy3Var = this.s;
        yy3 yy3Var = oy3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                fz3 fz3Var = oy3Var.r;
                int i = fz3.B1;
                ConnectionsManager.getInstance(fz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        xx3 xx3Var = this.c;
        pm.r(xx3Var);
        if (TextUtils.isEmpty(str)) {
            oy3Var.n.clear();
            yy3Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            yy3Var.c(true);
            pm.i3(xx3Var, 1500L);
        }
    }

    public final void H(boolean z) {
        oy3 oy3Var = this.s;
        ArrayList arrayList = oy3Var.h;
        arrayList.clear();
        fz3 fz3Var = oy3Var.r;
        int i = fz3.B1;
        arrayList.addAll(new ArrayList(cw6.e0(fz3Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override // vb9
    public final int b() {
        oy3 oy3Var = this.s;
        ArrayList arrayList = oy3Var.n;
        ArrayList arrayList2 = oy3Var.h;
        int i = 0;
        int size = ((arrayList2.isEmpty() || !TextUtils.isEmpty(this.e)) ? 0 : arrayList2.size()) + 1;
        if (!arrayList.isEmpty()) {
            if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
                i = 1;
            }
            i += arrayList.size();
        }
        return size + i;
    }

    @Override // vb9
    public final int d(int i) {
        oy3 oy3Var = this.s;
        ArrayList arrayList = oy3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (oy3Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new dc9(-1, (int) this.s.r.q1));
            return;
        }
        if (i2 == 2) {
            dx2 dx2Var = (dx2) view;
            Object E = E(i);
            if (!(E instanceof TLRPC.Document)) {
                if (E instanceof pmb) {
                    dx2Var.e((pmb) E, this.f, true, false, false, true);
                }
            } else {
                TLRPC.Document document = (TLRPC.Document) E;
                dx2Var.getClass();
                dx2Var.d(0, "gif" + document, document);
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        oy3 oy3Var = this.s;
        if (i == 0) {
            view = new View(oy3Var.getContext());
        } else if (i == 1) {
            Context context = oy3Var.getContext();
            fz3 fz3Var = oy3Var.r;
            int i2 = fz3.B1;
            n6b n6bVar = new n6b(context, false, false, fz3Var.K0, false);
            n6bVar.a(0, rf6.M0(2131750757, null));
            dc9 dc9Var = new dc9(-1, -2);
            ((ViewGroup.MarginLayoutParams) dc9Var).topMargin = pm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) dc9Var).bottomMargin = pm.M(5.5f);
            n6bVar.setLayoutParams(dc9Var);
            view = n6bVar;
        } else {
            dx2 dx2Var = new dx2(oy3Var.getContext());
            dx2Var.getPhotoImage().k0(7);
            if (dx2Var.h0 == null) {
                a61 a61Var = new a61(dx2Var, 1.0f, 3.0f);
                a61Var.e = (byte) 120;
                dx2Var.h0 = a61Var;
            }
            dx2Var.setIsKeyboard(true);
            dx2Var.setCanPreviewGif(true);
            view = dx2Var;
        }
        return new bb9(view);
    }
}
