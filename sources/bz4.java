// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class bz4 extends jf9 {
    public boolean d;
    public String f;
    public String h;
    public qzc n;
    public boolean r;
    public final /* synthetic */ cz4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final zk4 w = new zk4(this, (byte) 19);

    public bz4(cz4 cz4Var) {
        this.x = cz4Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        gj7 w1 = gj7.w1(i);
        String str = w1.v3;
        if (this.n == null) {
            TLObject g2 = w1.g2(str);
            if (g2 instanceof qzc) {
                this.n = (qzc) g2;
            }
        }
        if (this.n == null) {
            if (this.r) {
                return;
            }
            qtd qtdVar = new qtd();
            qtdVar.username = str;
            this.e = ConnectionsManager.getInstance(i).sendRequest(qtdVar, new i04(this, w1, (byte) 8));
            return;
        }
        wyd wydVar = new wyd();
        wydVar.bot = w1.u1(this.n);
        String str2 = this.f;
        if (str2 == null) {
            str2 = "";
        }
        wydVar.query = str2;
        wydVar.peer = new x5c();
        String str3 = this.h;
        String str4 = str3 != null ? str3 : "";
        wydVar.offset = str4;
        this.e = ConnectionsManager.getInstance(i).sendRequest(wydVar, new ka1(this, TextUtils.isEmpty(str4), (byte) 4));
    }

    public abstract void F(boolean z);

    @Override // of9
    public final int b() {
        return this.c.size();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        cg0 cg0Var = (cg0) kg9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            cg0Var.m(yt5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            cg0Var.m(yt5.i(og4.y(photo.sizes, yv7.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof frb)) {
                cg0Var.c();
                return;
            }
            frb frbVar = (frb) tLObject;
            f2d f2dVar = frbVar.thumb;
            if (f2dVar != null) {
                cg0Var.m(yt5.g(f2dVar.url), "200_200", colorDrawable, frbVar);
            } else {
                cg0Var.c();
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        return new ue9(new az4(this.x.getContext(), (byte) 0));
    }
}
