// default package

import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb implements vbf {
    public final /* synthetic */ byte a;

    public /* synthetic */ tb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (f21.h(r4) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (f21.h(r4) != false) goto L46;
     */
    @Override // vbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return String.format(Locale.US, "%.1f%%", Float.valueOf(((Integer) obj).intValue() / 10.0f));
            case 1:
                return fj6.G(((Integer) obj).intValue(), "Hours", new Object[0]);
            case 2:
                return fj6.G(((Integer) obj).intValue(), "Minutes", new Object[0]);
            case 3:
                dc7 dc7Var = (dc7) obj;
                return Boolean.valueOf((dc7Var == null || dc7Var.V0() == null) ? false : true);
            case 4:
                dc7 dc7Var2 = (dc7) obj;
                return Boolean.valueOf((dc7Var2 == null || dc7Var2.Q0() == null) ? false : true);
            case 5:
                ree reeVar = new ree();
                reeVar.password = (n5c) obj;
                return reeVar;
            case 6:
                pee peeVar = new pee();
                peeVar.password = (n5c) obj;
                return peeVar;
            case 7:
                afe afeVar = new afe();
                afeVar.wallet = new gcc();
                afeVar.password = (n5c) obj;
                return afeVar;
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
                i63 i63Var = t99.D0;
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
                return Boolean.valueOf(((view instanceof fje) || (view instanceof tma) || (view instanceof bm4) || (view instanceof kd5) || (view instanceof gn2) || Objects.equals(view.getTag(), -33024)) ? false : true);
            case 11:
                return TLRPC.TL_textWithEntities.TLJsonDeserialize((TLJsonParser) obj);
            case 12:
                return TLRPC.MessageEntity.TLJsonDeserialize((TLJsonParser) obj);
            case 13:
                return Boolean.valueOf(f8f.K(((Integer) obj).intValue()));
            case 14:
                return Boolean.valueOf(wrf.F0(wrf.y1((String) obj)));
            default:
                return Boolean.valueOf(pvf.t0((String) obj) != null);
        }
    }
}
