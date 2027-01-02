// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class tbd extends TLObject {
    public final boolean equals(Object obj) {
        if (!(obj instanceof tbd)) {
            return false;
        }
        tbd tbdVar = (tbd) obj;
        if (getClass() != tbdVar.getClass()) {
            return false;
        }
        if (this instanceof vbd) {
            vbd vbdVar = (vbd) this;
            vbd vbdVar2 = (vbd) tbdVar;
            if (TLObject.hasFlag(vbdVar.flags, 1) != TLObject.hasFlag(vbdVar2.flags, 1) || vbdVar.old_price != vbdVar2.old_price || vbdVar.new_price != vbdVar2.new_price) {
                return false;
            }
        } else if (this instanceof zbd) {
            zbd zbdVar = (zbd) this;
            zbd zbdVar2 = (zbd) tbdVar;
            if (!TextUtils.equals(zbdVar.offer_address, zbdVar2.offer_address) || !TextUtils.equals(zbdVar.counterparty_address, zbdVar2.counterparty_address) || zbdVar.price != zbdVar2.price || zbdVar.amount != zbdVar2.amount || zbdVar.service_fee != zbdVar2.service_fee || zbdVar.expires_at != zbdVar2.expires_at) {
                return false;
            }
        } else if (this instanceof xbd) {
            xbd xbdVar = (xbd) this;
            xbd xbdVar2 = (xbd) tbdVar;
            if (xbdVar.buyer != xbdVar2.buyer || !TextUtils.equals(xbdVar.offer_address, xbdVar2.offer_address) || !TextUtils.equals(xbdVar.counterparty_address, xbdVar2.counterparty_address) || xbdVar.price != xbdVar2.price || xbdVar.service_fee != xbdVar2.service_fee) {
                return false;
            }
        } else if (this instanceof ybd) {
            ybd ybdVar = (ybd) this;
            ybd ybdVar2 = (ybd) tbdVar;
            if (ybdVar.flags != ybdVar2.flags || !TextUtils.equals(ybdVar.offer_address, ybdVar2.offer_address) || !TextUtils.equals(ybdVar.counterparty_address, ybdVar2.counterparty_address) || ybdVar.price != ybdVar2.price || ybdVar.refund_amount != ybdVar2.refund_amount || ybdVar.fine != ybdVar2.fine) {
                return false;
            }
        } else if (this instanceof acd) {
            acd acdVar = (acd) this;
            acd acdVar2 = (acd) tbdVar;
            if (!TextUtils.equals(acdVar.offer_address, acdVar2.offer_address) || !TextUtils.equals(acdVar.counterparty_address, acdVar2.counterparty_address) || acdVar.price != acdVar2.price || acdVar.refund_amount != acdVar2.refund_amount) {
                return false;
            }
        } else if (this instanceof bcd) {
            bcd bcdVar = (bcd) this;
            bcd bcdVar2 = (bcd) tbdVar;
            if (!TextUtils.equals(bcdVar.offer_address, bcdVar2.offer_address) || !TextUtils.equals(bcdVar.counterparty_address, bcdVar2.counterparty_address) || bcdVar.price != bcdVar2.price || bcdVar.refund_amount != bcdVar2.refund_amount) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (this instanceof vbd) {
            vbd vbdVar = (vbd) this;
            return Objects.hash(vbd.class, Boolean.valueOf(TLObject.hasFlag(vbdVar.flags, 1)), Long.valueOf(vbdVar.old_price), Long.valueOf(vbdVar.new_price));
        }
        if (this instanceof zbd) {
            zbd zbdVar = (zbd) this;
            return Objects.hash(zbd.class, zbdVar.offer_address, zbdVar.counterparty_address, Long.valueOf(zbdVar.price), Long.valueOf(zbdVar.amount), Long.valueOf(zbdVar.service_fee), Integer.valueOf(zbdVar.expires_at));
        }
        if (this instanceof xbd) {
            xbd xbdVar = (xbd) this;
            return Objects.hash(xbd.class, Boolean.valueOf(xbdVar.buyer), xbdVar.offer_address, xbdVar.counterparty_address, Long.valueOf(xbdVar.price), Long.valueOf(xbdVar.service_fee));
        }
        if (this instanceof ybd) {
            ybd ybdVar = (ybd) this;
            return Objects.hash(ybd.class, ybdVar.offer_address, ybdVar.counterparty_address, Long.valueOf(ybdVar.price), Long.valueOf(ybdVar.refund_amount), Long.valueOf(ybdVar.fine));
        }
        if (this instanceof acd) {
            acd acdVar = (acd) this;
            return Objects.hash(acd.class, acdVar.offer_address, acdVar.counterparty_address, Long.valueOf(acdVar.price), Long.valueOf(acdVar.refund_amount));
        }
        if (!(this instanceof bcd)) {
            return getClass().hashCode();
        }
        bcd bcdVar = (bcd) this;
        return Objects.hash(bcd.class, bcdVar.offer_address, bcdVar.counterparty_address, Long.valueOf(bcdVar.price), Long.valueOf(bcdVar.refund_amount));
    }
}
