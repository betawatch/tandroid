// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class ql5 extends vjc {
    public final int Q;
    public final ArrayList R;
    public boolean S;
    public sfb T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public boolean Y;
    public int Z;
    public String a0;
    public String b0;
    public int c0;
    public yc5 d0;
    public final boolean[] e0;

    public ql5(gg9 gg9Var, Activity activity, int i) {
        super(gg9Var, activity, i, 0, false, null, null);
        this.R = new ArrayList();
        this.W = 0;
        this.X = -1;
        this.e0 = new boolean[1];
        this.w = new jy4((Object) this, (byte) 12);
        this.Q = i;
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
        sfb sfbVar = this.T;
        if (sfbVar != null && sfbVar.I != 0) {
            ConnectionsManager.getInstance(sfbVar.c).cancelRequest(sfbVar.I, true);
            sfbVar.I = 0;
        }
        this.S = false;
        if (this.X >= 0) {
            ConnectionsManager.getInstance(this.Q).cancelRequest(this.X, true);
            this.X = -1;
        }
        bm.r(this.d0);
        this.W++;
        this.V = false;
    }

    public final void X() {
        gg9 gg9Var;
        if (TextUtils.isEmpty(this.a0) || this.Y || this.V || (gg9Var = this.d) == null) {
            return;
        }
        for (int i = 0; i < gg9Var.getChildCount(); i++) {
            if (gg9Var.getChildAt(i) instanceof ro4) {
                Z(this.a0);
                return;
            }
        }
    }

    public final void Z(String str) {
        this.a0 = str;
        String Y = Y(str, this.e0);
        if (!TextUtils.equals(this.b0, Y)) {
            this.R.clear();
            this.Y = false;
            this.Z = 0;
            W();
        } else if (this.V) {
            return;
        }
        int i = this.W + 1;
        this.W = i;
        if (Y == null) {
            return;
        }
        this.V = true;
        O(true);
        yc5 yc5Var = new yc5(this, i, Y, (byte) 2);
        this.d0 = yc5Var;
        bm.g3(yc5Var, 300L);
    }
}
