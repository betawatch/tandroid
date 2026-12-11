// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oi4 extends ma {
    public View.OnClickListener c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public long h;
    public String i;
    public short j;
    public int k;
    public boolean l;
    public TL_chatlists.TL_exportedChatlistInvite m;

    public static oi4 b(int i, String str, boolean z) {
        oi4 oi4Var = new oi4(4, false);
        oi4Var.k = i;
        oi4Var.d = str;
        oi4Var.l = z;
        return oi4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static oi4 c(int i, String str, String str2, boolean z) {
        oi4 oi4Var = new oi4(1, false);
        oi4Var.g = z;
        oi4Var.d = str;
        oi4Var.i = str2;
        oi4Var.j = i;
        return oi4Var;
    }

    public static oi4 d(String str) {
        oi4 oi4Var = new oi4(TextUtils.isEmpty(str) ? 3 : 6, false);
        oi4Var.d = str;
        return oi4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || oi4.class != obj.getClass()) {
                return false;
            }
            oi4 oi4Var = (oi4) obj;
            int i = this.a;
            if (i != oi4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, oi4Var.d) || !TextUtils.equals(this.e, oi4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, oi4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != oi4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != oi4Var.h || !TextUtils.equals(this.i, oi4Var.i) || this.j != oi4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = oi4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = oi4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != oi4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
