// default package

import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb implements e8f {
    public final /* synthetic */ byte a;

    public /* synthetic */ tb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (e21.h(r4) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (e21.h(r4) != false) goto L46;
     */
    @Override // e8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return String.format(Locale.US, "%.1f%%", Float.valueOf(((Integer) obj).intValue() / 10.0f));
            case 1:
                return ki6.G(((Integer) obj).intValue(), "Hours", new Object[0]);
            case 2:
                return ki6.G(((Integer) obj).intValue(), "Minutes", new Object[0]);
            case 3:
                xa7 xa7Var = (xa7) obj;
                return Boolean.valueOf((xa7Var == null || xa7Var.V0() == null) ? false : true);
            case 4:
                xa7 xa7Var2 = (xa7) obj;
                return Boolean.valueOf((xa7Var2 == null || xa7Var2.Q0() == null) ? false : true);
            case 5:
                ube ubeVar = new ube();
                ubeVar.password = (w2c) obj;
                return ubeVar;
            case 6:
                sbe sbeVar = new sbe();
                sbeVar.password = (w2c) obj;
                return sbeVar;
            case 7:
                ece eceVar = new ece();
                eceVar.wallet = new p9c();
                eceVar.password = (w2c) obj;
                return eceVar;
            case 8:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    if (!str.startsWith("tg:")) {
                        break;
                    }
                    return Boolean.valueOf(r1);
                }
                r1 = false;
                return Boolean.valueOf(r1);
            case 9:
                String str2 = (String) obj;
                h63 h63Var = y79.D0;
                if (!TextUtils.isEmpty(str2)) {
                    if (!str2.startsWith("tg:")) {
                        break;
                    }
                    return Boolean.valueOf(r1);
                }
                r1 = false;
                return Boolean.valueOf(r1);
            case 10:
                View view = (View) obj;
                return Boolean.valueOf(((view instanceof jge) || (view instanceof yka) || (view instanceof am4) || (view instanceof id5) || (view instanceof fn2) || Objects.equals(view.getTag(), -33024)) ? false : true);
            case 11:
                return TLRPC.TL_textWithEntities.TLJsonDeserialize((TLJsonParser) obj);
            case 12:
                return TLRPC.MessageEntity.TLJsonDeserialize((TLJsonParser) obj);
            case 13:
                return Boolean.valueOf(o4f.K(((Integer) obj).intValue()));
            case 14:
                return Boolean.valueOf(cof.F0(cof.y1((String) obj)));
            default:
                return Boolean.valueOf(wrf.t0((String) obj) != null);
        }
    }
}
