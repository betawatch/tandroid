// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m51 {
    public cib a;

    public final boolean equals(Object obj) {
        cib cibVar = this.a;
        if (this == obj) {
            return true;
        }
        if (obj != null && m51.class == obj.getClass()) {
            cib cibVar2 = ((m51) obj).a;
            if (cibVar.views == cibVar2.views && TextUtils.equals(cibVar.link, cibVar2.link) && TextUtils.equals(cibVar.title, cibVar2.title) && TextUtils.equals(cibVar.message, cibVar2.message) && ut6.N(cibVar.entities, cibVar2.entities)) {
                return true;
            }
        }
        return false;
    }
}
