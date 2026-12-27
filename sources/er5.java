// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class er5 extends kce {
    public final int T;
    public final ArrayList U;
    public boolean V;
    public bob W;
    public boolean X;
    public boolean Y;
    public int Z;
    public int a0;
    public boolean b0;
    public int c0;
    public String d0;
    public String e0;
    public int f0;
    public nf5 g0;
    public final boolean[] h0;

    public er5(pn9 pn9Var, Activity activity, int i) {
        super(pn9Var, activity, i, 0, false, null, null);
        this.U = new ArrayList();
        this.Z = 0;
        this.a0 = -1;
        this.h0 = new boolean[1];
        this.w = new i35((Object) this, (byte) 12);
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

    public final void W() {
        bob bobVar = this.W;
        if (bobVar != null && bobVar.I != 0) {
            ConnectionsManager.getInstance(bobVar.c).cancelRequest(bobVar.I, true);
            bobVar.I = 0;
        }
        this.V = false;
        if (this.a0 >= 0) {
            ConnectionsManager.getInstance(this.T).cancelRequest(this.a0, true);
            this.a0 = -1;
        }
        an.r(this.g0);
        this.Z++;
        this.Y = false;
    }

    public final void X() {
        pn9 pn9Var;
        if (TextUtils.isEmpty(this.d0) || this.b0 || this.Y || (pn9Var = this.d) == null) {
            return;
        }
        for (int i = 0; i < pn9Var.getChildCount(); i++) {
            if (pn9Var.getChildAt(i) instanceof ht4) {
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
        nf5 nf5Var = new nf5(this, i, Y, (byte) 3);
        this.g0 = nf5Var;
        an.i3(nf5Var, 300L);
    }
}
