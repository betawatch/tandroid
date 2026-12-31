// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class roe {
    public static void a(mxc mxcVar) {
        mxcVar.can_upgrade = TLObject.hasFlag(mxcVar.flags, 8);
    }

    public static TLRPC.Document b(fwc fwcVar) {
        TLRPC.Document document = fwcVar.sticker;
        if (document != null) {
            return document;
        }
        ArrayList<hwc> arrayList = fwcVar.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            hwc hwcVar = arrayList.get(i);
            i++;
            hwc hwcVar2 = hwcVar;
            if (hwcVar2 instanceof vwc) {
                return ((vwc) hwcVar2).document;
            }
        }
        return null;
    }

    public static wk c(fwc fwcVar, xk xkVar) {
        ArrayList<xxc> arrayList = fwcVar.resell_amount;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                xxc xxcVar = arrayList.get(i);
                i++;
                xxc xxcVar2 = xxcVar;
                if ((xxcVar2 instanceof zxc ? xk.b : xk.a) == xkVar) {
                    return wk.m(xxcVar2);
                }
            }
        }
        return wk.j(0L, xkVar);
    }
}
