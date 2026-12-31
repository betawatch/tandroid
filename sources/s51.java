// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s51 {
    public lnb a;

    public final boolean equals(Object obj) {
        lnb lnbVar = this.a;
        if (this == obj) {
            return true;
        }
        if (obj != null && s51.class == obj.getClass()) {
            lnb lnbVar2 = ((s51) obj).a;
            if (lnbVar.views == lnbVar2.views && TextUtils.equals(lnbVar.link, lnbVar2.link) && TextUtils.equals(lnbVar.title, lnbVar2.title) && TextUtils.equals(lnbVar.message, lnbVar2.message) && cw6.N(lnbVar.entities, lnbVar2.entities)) {
                return true;
            }
        }
        return false;
    }
}
