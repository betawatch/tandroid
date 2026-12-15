// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ej4 extends na {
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

    public static ej4 b(int i, String str, boolean z) {
        ej4 ej4Var = new ej4(4, false);
        ej4Var.k = i;
        ej4Var.d = str;
        ej4Var.l = z;
        return ej4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ej4 c(int i, String str, String str2, boolean z) {
        ej4 ej4Var = new ej4(1, false);
        ej4Var.g = z;
        ej4Var.d = str;
        ej4Var.i = str2;
        ej4Var.j = i;
        return ej4Var;
    }

    public static ej4 d(String str) {
        ej4 ej4Var = new ej4(TextUtils.isEmpty(str) ? 3 : 6, false);
        ej4Var.d = str;
        return ej4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || ej4.class != obj.getClass()) {
                return false;
            }
            ej4 ej4Var = (ej4) obj;
            int i = this.a;
            if (i != ej4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, ej4Var.d) || !TextUtils.equals(this.e, ej4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, ej4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != ej4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != ej4Var.h || !TextUtils.equals(this.i, ej4Var.i) || this.j != ej4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = ej4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = ej4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != ej4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
