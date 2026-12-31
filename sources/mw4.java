// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class mw4 extends qb9 {
    public boolean d;
    public String f;
    public String h;
    public s8d n;
    public boolean r;
    public final /* synthetic */ nw4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final lj4 w = new lj4(this, (byte) 16);

    public mw4(nw4 nw4Var) {
        this.x = nw4Var;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        gg7 w1 = gg7.w1(i);
        String str = w1.v3;
        if (this.n == null) {
            TLObject g2 = w1.g2(str);
            if (g2 instanceof s8d) {
                this.n = (s8d) g2;
            }
        }
        if (this.n == null) {
            if (this.r) {
                return;
            }
            n5e n5eVar = new n5e();
            n5eVar.username = str;
            this.e = ConnectionsManager.getInstance(i).sendRequest(n5eVar, new sy3(this, w1, (byte) 8));
            return;
        }
        sae saeVar = new sae();
        saeVar.bot = w1.u1(this.n);
        String str2 = this.f;
        if (str2 == null) {
            str2 = "";
        }
        saeVar.query = str2;
        saeVar.peer = new p4c();
        String str3 = this.h;
        String str4 = str3 != null ? str3 : "";
        saeVar.offset = str4;
        this.e = ConnectionsManager.getInstance(i).sendRequest(saeVar, new x91(this, TextUtils.isEmpty(str4), (byte) 4));
    }

    public abstract void F(boolean z);

    @Override // vb9
    public final int b() {
        return this.c.size();
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        wf0 wf0Var = (wf0) rc9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            wf0Var.n(tq5.c((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            wf0Var.n(tq5.j(le4.y(photo.sizes, ws7.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof pmb)) {
                wf0Var.c();
                return;
            }
            pmb pmbVar = (pmb) tLObject;
            ocd ocdVar = pmbVar.thumb;
            if (ocdVar != null) {
                wf0Var.n(tq5.g(ocdVar.url), "200_200", colorDrawable, pmbVar);
            } else {
                wf0Var.c();
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        return new bb9(new lw4(this.x.getContext(), (byte) 0));
    }
}
