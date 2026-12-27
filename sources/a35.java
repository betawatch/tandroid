// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class a35 extends on9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final /* synthetic */ b35 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final ap4 w = new ap4(this, (byte) 17);

    public a35(b35 b35Var) {
        this.x = b35Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        wp7 w1 = wp7.w1(i);
        String str = w1.v3;
        if (this.n == null) {
            TLObject g2 = w1.g2(str);
            if (g2 instanceof TLRPC.User) {
                this.n = (TLRPC.User) g2;
            }
        }
        if (this.n == null) {
            if (this.r) {
                return;
            }
            f0d f0dVar = new f0d();
            f0dVar.username = str;
            this.e = ConnectionsManager.getInstance(i).sendRequest(f0dVar, new k34(this, w1, (byte) 8));
            return;
        }
        n5d n5dVar = new n5d();
        n5dVar.bot = w1.u1(this.n);
        String str2 = this.f;
        if (str2 == null) {
            str2 = "";
        }
        n5dVar.query = str2;
        n5dVar.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = this.h;
        String str4 = str3 != null ? str3 : "";
        n5dVar.offset = str4;
        this.e = ConnectionsManager.getInstance(i).sendRequest(n5dVar, new ob1((byte) 4, this, TextUtils.isEmpty(str4)));
    }

    public abstract void F(boolean z);

    @Override // un9
    public final int b() {
        return this.c.size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        vg0 vg0Var = (vg0) qo9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            vg0Var.m(mz5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            vg0Var.m(mz5.i(gk4.y(photo.sizes, q28.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof TLRPC.BotInlineResult)) {
                vg0Var.c();
                return;
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                vg0Var.m(mz5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                vg0Var.c();
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        return new zm9(new z25(this.x.getContext(), (byte) 0));
    }
}
