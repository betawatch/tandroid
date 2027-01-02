// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sw9 extends jgf {
    public final int T;
    public final ArrayList U;
    public boolean V;
    public b3b W;
    public boolean X;
    public boolean Y;
    public int Z;
    public int a0;
    public boolean b0;
    public int c0;
    public String d0;
    public String e0;
    public int f0;
    public x65 g0;
    public final boolean[] h0;
    public final /* synthetic */ mj3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw9(mj3 mj3Var, a89 a89Var, Activity activity, int i) {
        super(a89Var, activity, i, 0, false, null, null);
        this.i0 = mj3Var;
        this.U = new ArrayList();
        this.Z = 0;
        this.a0 = -1;
        this.h0 = new boolean[1];
        this.w = new zu4((Object) this, (byte) 12);
        this.T = i;
    }

    public static String Y(String str, boolean[] zArr) {
        if (zArr != null) {
            zArr[0] = false;
        }
        if (str == null || str.isEmpty()) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() <= 1) {
            return null;
        }
        if ((trim.charAt(0) != '#' && trim.charAt(0) != '$') || trim.indexOf(64) >= 0) {
            return null;
        }
        if (zArr != null) {
            zArr[0] = trim.charAt(0) == '$';
        }
        return trim.substring(1);
    }

    @Override // jgf
    public final void O(boolean z) {
        super.O(z);
        ow9 ow9Var = this.i0.y0;
        ow9Var.e(false, z);
        ow9Var.d.setText(md6.M0(2131747703, null));
        ow9Var.e.setVisibility(8);
    }

    public final void W() {
        b3b b3bVar = this.W;
        if (b3bVar != null && b3bVar.I != 0) {
            ConnectionsManager.getInstance(b3bVar.c).cancelRequest(b3bVar.I, true);
            b3bVar.I = 0;
        }
        this.V = false;
        if (this.a0 >= 0) {
            ConnectionsManager.getInstance(this.T).cancelRequest(this.a0, true);
            this.a0 = -1;
        }
        pm.r(this.g0);
        this.Z++;
        this.Y = false;
    }

    public final void X() {
        a89 a89Var;
        if (TextUtils.isEmpty(this.d0) || this.b0 || this.Y || (a89Var = this.d) == null) {
            return;
        }
        for (int i = 0; i < a89Var.getChildCount(); i++) {
            if (a89Var.getChildAt(i) instanceof fl4) {
                Z(this.d0);
                return;
            }
        }
    }

    public final void Z(String str) {
        this.d0 = str;
        String Y = Y(str, this.h0);
        if (!TextUtils.equals(this.e0, Y)) {
            this.U.clear();
            this.b0 = false;
            this.c0 = 0;
            W();
        } else if (this.Y) {
            return;
        }
        int i = this.Z + 1;
        this.Z = i;
        if (Y == null) {
            return;
        }
        this.Y = true;
        O(true);
        x65 x65Var = new x65((Object) this, i, (Object) Y, (byte) 3);
        this.g0 = x65Var;
        pm.i3(x65Var, 300L);
    }
}
