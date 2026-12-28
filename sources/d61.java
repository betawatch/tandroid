// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d61 {
    public wrb a;

    public final boolean equals(Object obj) {
        wrb wrbVar = this.a;
        if (this == obj) {
            return true;
        }
        if (obj != null && d61.class == obj.getClass()) {
            wrb wrbVar2 = ((d61) obj).a;
            if (wrbVar.views == wrbVar2.views && TextUtils.equals(wrbVar.link, wrbVar2.link) && TextUtils.equals(wrbVar.title, wrbVar2.title) && TextUtils.equals(wrbVar.message, wrbVar2.message) && sy6.N(wrbVar.entities, wrbVar2.entities)) {
                return true;
            }
        }
        return false;
    }
}
