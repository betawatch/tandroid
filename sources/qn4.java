// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qn4 extends na {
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

    public static qn4 b(int i, String str, boolean z) {
        qn4 qn4Var = new qn4(4, false);
        qn4Var.k = i;
        qn4Var.d = str;
        qn4Var.l = z;
        return qn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static qn4 c(int i, String str, String str2, boolean z) {
        qn4 qn4Var = new qn4(1, false);
        qn4Var.g = z;
        qn4Var.d = str;
        qn4Var.i = str2;
        qn4Var.j = i;
        return qn4Var;
    }

    public static qn4 d(String str) {
        qn4 qn4Var = new qn4(TextUtils.isEmpty(str) ? 3 : 6, false);
        qn4Var.d = str;
        return qn4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || qn4.class != obj.getClass()) {
                return false;
            }
            qn4 qn4Var = (qn4) obj;
            int i = this.a;
            if (i != qn4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, qn4Var.d) || !TextUtils.equals(this.e, qn4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, qn4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != qn4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != qn4Var.h || !TextUtils.equals(this.i, qn4Var.i) || this.j != qn4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = qn4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = qn4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != qn4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
