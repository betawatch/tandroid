// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dj4 extends na {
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

    public static dj4 b(int i, String str, boolean z) {
        dj4 dj4Var = new dj4(4, false);
        dj4Var.k = i;
        dj4Var.d = str;
        dj4Var.l = z;
        return dj4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static dj4 c(int i, String str, String str2, boolean z) {
        dj4 dj4Var = new dj4(1, false);
        dj4Var.g = z;
        dj4Var.d = str;
        dj4Var.i = str2;
        dj4Var.j = i;
        return dj4Var;
    }

    public static dj4 d(String str) {
        dj4 dj4Var = new dj4(TextUtils.isEmpty(str) ? 3 : 6, false);
        dj4Var.d = str;
        return dj4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || dj4.class != obj.getClass()) {
                return false;
            }
            dj4 dj4Var = (dj4) obj;
            int i = this.a;
            if (i != dj4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, dj4Var.d) || !TextUtils.equals(this.e, dj4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, dj4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != dj4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != dj4Var.h || !TextUtils.equals(this.i, dj4Var.i) || this.j != dj4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = dj4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = dj4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != dj4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
