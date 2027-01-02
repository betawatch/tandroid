// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hci {
    public static boolean a(qxb qxbVar, qxb qxbVar2) {
        if (qxbVar == null) {
            if (qxbVar2 == null) {
                return true;
            }
        } else if (qxbVar2 != null) {
            if (qxbVar instanceof rxb) {
                return (qxbVar2 instanceof rxb) && TextUtils.equals(((rxb) qxbVar).tone, ((rxb) qxbVar2).tone);
            }
            if (!(qxbVar instanceof sxb)) {
                return qxbVar instanceof uxb ? (qxbVar2 instanceof uxb) && TextUtils.equals(((uxb) qxbVar).slug, ((uxb) qxbVar2).slug) : (qxbVar instanceof txb) && (qxbVar2 instanceof txb) && TextUtils.equals(((txb) qxbVar).custom_prompt, ((txb) qxbVar2).custom_prompt);
            }
            if (qxbVar2 instanceof sxb) {
                sxb sxbVar = (sxb) qxbVar;
                sxb sxbVar2 = (sxb) qxbVar2;
                if (sxbVar.id == sxbVar2.id && sxbVar.access_hash == sxbVar2.access_hash) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static qxb b(afb afbVar) {
        if (afbVar instanceof cfb) {
            sxb sxbVar = new sxb();
            cfb cfbVar = (cfb) afbVar;
            sxbVar.id = cfbVar.id;
            sxbVar.access_hash = cfbVar.access_hash;
            return sxbVar;
        }
        if (!(afbVar instanceof dfb)) {
            return null;
        }
        rxb rxbVar = new rxb();
        rxbVar.tone = ((dfb) afbVar).tone;
        return rxbVar;
    }
}
