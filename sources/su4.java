// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class su4 extends z79 {
    public boolean d;
    public String f;
    public String h;
    public w8d n;
    public boolean r;
    public final /* synthetic */ tu4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final sh4 w = new sh4(this, (byte) 16);

    public su4(tu4 tu4Var) {
        this.x = tu4Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        rd7 w1 = rd7.w1(i);
        String str = w1.v3;
        if (this.n == null) {
            TLObject g2 = w1.g2(str);
            if (g2 instanceof w8d) {
                this.n = (w8d) g2;
            }
        }
        if (this.n == null) {
            if (this.r) {
                return;
            }
            s5e s5eVar = new s5e();
            s5eVar.username = str;
            this.e = ConnectionsManager.getInstance(i).sendRequest(s5eVar, new fx3(this, w1, (byte) 8));
            return;
        }
        xae xaeVar = new xae();
        xaeVar.bot = w1.u1(this.n);
        String str2 = this.f;
        if (str2 == null) {
            str2 = "";
        }
        xaeVar.query = str2;
        xaeVar.peer = new z2c();
        String str3 = this.h;
        String str4 = str3 != null ? str3 : "";
        xaeVar.offset = str4;
        this.e = ConnectionsManager.getInstance(i).sendRequest(xaeVar, new r91(this, TextUtils.isEmpty(str4), (byte) 4));
    }

    public abstract void F(boolean z);

    @Override // d89
    public final int b() {
        return this.c.size();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        vf0 vf0Var = (vf0) z89Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof dsb;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            vf0Var.m(vo5.b((dsb) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            vf0Var.m(vo5.h(sc4.y(photo.sizes, jq7.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof ghb)) {
                vf0Var.c();
                return;
            }
            ghb ghbVar = (ghb) tLObject;
            scd scdVar = ghbVar.thumb;
            if (scdVar != null) {
                vf0Var.m(vo5.g(scdVar.url), "200_200", colorDrawable, ghbVar);
            } else {
                vf0Var.c();
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        return new k79(new ru4(this.x.getContext(), (byte) 0));
    }
}
