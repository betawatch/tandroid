// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cj4 extends na {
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

    public static cj4 b(int i, String str, boolean z) {
        cj4 cj4Var = new cj4(4, false);
        cj4Var.k = i;
        cj4Var.d = str;
        cj4Var.l = z;
        return cj4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static cj4 c(int i, String str, String str2, boolean z) {
        cj4 cj4Var = new cj4(1, false);
        cj4Var.g = z;
        cj4Var.d = str;
        cj4Var.i = str2;
        cj4Var.j = i;
        return cj4Var;
    }

    public static cj4 d(String str) {
        cj4 cj4Var = new cj4(TextUtils.isEmpty(str) ? 3 : 6, false);
        cj4Var.d = str;
        return cj4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || cj4.class != obj.getClass()) {
                return false;
            }
            cj4 cj4Var = (cj4) obj;
            int i = this.a;
            if (i != cj4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, cj4Var.d) || !TextUtils.equals(this.e, cj4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, cj4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != cj4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != cj4Var.h || !TextUtils.equals(this.i, cj4Var.i) || this.j != cj4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = cj4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = cj4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != cj4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
