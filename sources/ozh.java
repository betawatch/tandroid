// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ozh {
    public static boolean a(r1c r1cVar, r1c r1cVar2) {
        if (r1cVar == null) {
            if (r1cVar2 == null) {
                return true;
            }
        } else if (r1cVar2 != null) {
            if (r1cVar instanceof s1c) {
                return (r1cVar2 instanceof s1c) && TextUtils.equals(((s1c) r1cVar).tone, ((s1c) r1cVar2).tone);
            }
            if (!(r1cVar instanceof t1c)) {
                return r1cVar instanceof v1c ? (r1cVar2 instanceof v1c) && TextUtils.equals(((v1c) r1cVar).slug, ((v1c) r1cVar2).slug) : (r1cVar instanceof u1c) && (r1cVar2 instanceof u1c) && TextUtils.equals(((u1c) r1cVar).custom_prompt, ((u1c) r1cVar2).custom_prompt);
            }
            if (r1cVar2 instanceof t1c) {
                t1c t1cVar = (t1c) r1cVar;
                t1c t1cVar2 = (t1c) r1cVar2;
                if (t1cVar.id == t1cVar2.id && t1cVar.access_hash == t1cVar2.access_hash) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static r1c b(lpb lpbVar) {
        if (lpbVar instanceof npb) {
            t1c t1cVar = new t1c();
            npb npbVar = (npb) lpbVar;
            t1cVar.id = npbVar.id;
            t1cVar.access_hash = npbVar.access_hash;
            return t1cVar;
        }
        if (!(lpbVar instanceof opb)) {
            return null;
        }
        s1c s1cVar = new s1c();
        s1cVar.tone = ((opb) lpbVar).tone;
        return s1cVar;
    }
}
