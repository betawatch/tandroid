// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class nj5 extends hhc {
    public final int Q;
    public final ArrayList R;
    public boolean S;
    public jdb T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public boolean Y;
    public int Z;
    public String a0;
    public String b0;
    public int c0;
    public ta5 d0;
    public final boolean[] e0;

    public nj5(ce9 ce9Var, Activity activity, int i) {
        super(ce9Var, activity, i, 0, false, null, null);
        this.R = new ArrayList();
        this.W = 0;
        this.X = -1;
        this.e0 = new boolean[1];
        this.w = new ox4((Object) this, (byte) 12);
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
        jdb jdbVar = this.T;
        if (jdbVar != null && jdbVar.I != 0) {
            ConnectionsManager.getInstance(jdbVar.c).cancelRequest(jdbVar.I, true);
            jdbVar.I = 0;
        }
        this.S = false;
        if (this.X >= 0) {
            ConnectionsManager.getInstance(this.Q).cancelRequest(this.X, true);
            this.X = -1;
        }
        ul.r(this.d0);
        this.W++;
        this.V = false;
    }

    public final void X() {
        ce9 ce9Var;
        if (TextUtils.isEmpty(this.a0) || this.Y || this.V || (ce9Var = this.d) == null) {
            return;
        }
        for (int i = 0; i < ce9Var.getChildCount(); i++) {
            if (ce9Var.getChildAt(i) instanceof wn4) {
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
        ta5 ta5Var = new ta5(this, i, Y, (byte) 2);
        this.d0 = ta5Var;
        ul.f3(ta5Var, 300L);
    }
}
