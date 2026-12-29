// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ak4 extends la {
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

    public static ak4 b(int i, String str, boolean z) {
        ak4 ak4Var = new ak4(4, false);
        ak4Var.k = i;
        ak4Var.d = str;
        ak4Var.l = z;
        return ak4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ak4 c(int i, String str, String str2, boolean z) {
        ak4 ak4Var = new ak4(1, false);
        ak4Var.g = z;
        ak4Var.d = str;
        ak4Var.i = str2;
        ak4Var.j = i;
        return ak4Var;
    }

    public static ak4 d(String str) {
        ak4 ak4Var = new ak4(TextUtils.isEmpty(str) ? 3 : 6, false);
        ak4Var.d = str;
        return ak4Var;
    }

    public final boolean equals(Object obj) {
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2;
        if (this != obj) {
            if (obj == null || ak4.class != obj.getClass()) {
                return false;
            }
            ak4 ak4Var = (ak4) obj;
            int i = this.a;
            if (i != ak4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, ak4Var.d) || !TextUtils.equals(this.e, ak4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, ak4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != ak4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != ak4Var.h || !TextUtils.equals(this.i, ak4Var.i) || this.j != ak4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (tL_exportedChatlistInvite = this.m) != (tL_exportedChatlistInvite2 = ak4Var.m)) {
                    if (!TextUtils.equals(tL_exportedChatlistInvite.url, tL_exportedChatlistInvite2.url)) {
                        return false;
                    }
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite3 = this.m;
                    boolean z = tL_exportedChatlistInvite3.revoked;
                    TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite4 = ak4Var.m;
                    if (z != tL_exportedChatlistInvite4.revoked || !TextUtils.equals(tL_exportedChatlistInvite3.title, tL_exportedChatlistInvite4.title) || this.m.peers.size() != ak4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
