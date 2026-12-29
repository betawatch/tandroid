// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class e3i {
    public static boolean a(i4c i4cVar, i4c i4cVar2) {
        if (i4cVar == null) {
            if (i4cVar2 == null) {
                return true;
            }
        } else if (i4cVar2 != null) {
            if (i4cVar instanceof j4c) {
                return (i4cVar2 instanceof j4c) && TextUtils.equals(((j4c) i4cVar).tone, ((j4c) i4cVar2).tone);
            }
            if (!(i4cVar instanceof k4c)) {
                return i4cVar instanceof m4c ? (i4cVar2 instanceof m4c) && TextUtils.equals(((m4c) i4cVar).slug, ((m4c) i4cVar2).slug) : (i4cVar instanceof l4c) && (i4cVar2 instanceof l4c) && TextUtils.equals(((l4c) i4cVar).custom_prompt, ((l4c) i4cVar2).custom_prompt);
            }
            if (i4cVar2 instanceof k4c) {
                k4c k4cVar = (k4c) i4cVar;
                k4c k4cVar2 = (k4c) i4cVar2;
                if (k4cVar.id == k4cVar2.id && k4cVar.access_hash == k4cVar2.access_hash) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static i4c b(srb srbVar) {
        if (srbVar instanceof urb) {
            k4c k4cVar = new k4c();
            urb urbVar = (urb) srbVar;
            k4cVar.id = urbVar.id;
            k4cVar.access_hash = urbVar.access_hash;
            return k4cVar;
        }
        if (!(srbVar instanceof vrb)) {
            return null;
        }
        j4c j4cVar = new j4c();
        j4cVar.tone = ((vrb) srbVar).tone;
        return j4cVar;
    }
}
