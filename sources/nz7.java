// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nz7 {
    public final byte a;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public long i;
    public final int j;
    public boolean k;
    public final String l;
    public final int m;

    /* JADX WARN: Multi-variable type inference failed */
    public nz7(int i, int i2, boolean z, int i3, long j, long j2, long j3, long j4, int i4, String str, int i5) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.j = i4;
        this.l = TextUtils.isEmpty(str) ? null : str;
        this.m = i5;
    }

    public static String a(pbd pbdVar) {
        if (pbdVar instanceof vbd) {
            return ((vbd) pbdVar).counterparty_address;
        }
        if (pbdVar instanceof tbd) {
            return ((tbd) pbdVar).counterparty_address;
        }
        if (pbdVar instanceof ubd) {
            return ((ubd) pbdVar).counterparty_address;
        }
        if (pbdVar instanceof wbd) {
            return ((wbd) pbdVar).counterparty_address;
        }
        if (pbdVar instanceof xbd) {
            return ((xbd) pbdVar).counterparty_address;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nz7 c(TL_wallet.walletTransaction wallettransaction) {
        int i;
        long j;
        wud wudVar;
        if (wallettransaction == null) {
            return null;
        }
        dcd dcdVar = wallettransaction.peer;
        if (!(dcdVar instanceof gcd)) {
            return null;
        }
        pbd pbdVar = ((gcd) dcdVar).action;
        if (pbdVar instanceof qbd) {
            long j2 = wallettransaction.amount;
            int i2 = (j2 > 0 || (j2 == 0 && !wallettransaction.incoming)) ? 1 : 0;
            long abs = Math.abs(j2);
            if (i2 != 0 && wallettransaction.amount > 0 && (wudVar = wallettransaction.nft) != null) {
                fwc fwcVar = wudVar.gift;
                if (fwcVar instanceof nxc) {
                    i = mz7.h((nxc) fwcVar);
                    if (i > 0 || i >= 10000) {
                        j = 0;
                    } else {
                        abs = new BigDecimal(wallettransaction.amount).multiply(BigDecimal.valueOf(10000L)).divide(BigDecimal.valueOf(10000 - i), 0, RoundingMode.HALF_UP).longValue();
                        j = abs - wallettransaction.amount;
                    }
                    return new nz7(i2, R.drawable.wallet_transaction_swap, true, i2 == 0 ? wallettransaction.amount > 0 ? 0 : -1 : 1, wallettransaction.amount, abs, j, 0L, 0, null, i2 == 0 ? 2131749403 : 2131749395);
                }
            }
            i = -1;
            if (i > 0) {
            }
            j = 0;
            return new nz7(i2, R.drawable.wallet_transaction_swap, true, i2 == 0 ? wallettransaction.amount > 0 ? 0 : -1 : 1, wallettransaction.amount, abs, j, 0L, 0, null, i2 == 0 ? 2131749403 : 2131749395);
        }
        if (pbdVar instanceof rbd) {
            rbd rbdVar = (rbd) pbdVar;
            boolean hasFlag = TLObject.hasFlag(rbdVar.flags, 1);
            long j3 = wallettransaction.amount;
            if (!hasFlag) {
                return new nz7(3, R.drawable.wallet_transaction_out, false, -1, j3, rbdVar.new_price, 0L, 0L, 0, null, 0);
            }
            nz7 nz7Var = new nz7(9, R.drawable.wallet_transaction_reprice, true, 0, j3, rbdVar.new_price, 0L, 0L, 0, null, 0);
            nz7Var.i = rbdVar.old_price;
            return nz7Var;
        }
        if (pbdVar instanceof sbd) {
            return new nz7(4, R.drawable.wallet_transaction_in, true, 1, wallettransaction.amount, 0L, 0L, 0L, 0, null, 0);
        }
        if (pbdVar instanceof vbd) {
            vbd vbdVar = (vbd) pbdVar;
            long j4 = wallettransaction.amount;
            return new nz7(5, R.drawable.wallet_transaction_out, false, 0, -(j4 != 0 ? Math.abs(j4) : vbdVar.amount), vbdVar.price, vbdVar.service_fee, 0L, vbdVar.expires_at, vbdVar.counterparty_address, 2131742425);
        }
        if (pbdVar instanceof tbd) {
            tbd tbdVar = (tbd) pbdVar;
            boolean z = tbdVar.buyer;
            long j5 = wallettransaction.amount;
            if (z) {
                return new nz7(0, R.drawable.wallet_transaction_swap, true, 1, -(j5 != 0 ? Math.abs(j5) : tbdVar.price + tbdVar.service_fee), tbdVar.price, tbdVar.service_fee, 0L, 0, tbdVar.counterparty_address, 2131749395);
            }
            return new nz7(2, R.drawable.wallet_transaction_swap, true, 0, j5 != 0 ? Math.abs(j5) : tbdVar.price, tbdVar.price, tbdVar.service_fee, 0L, 0, tbdVar.counterparty_address, 2131749403);
        }
        if (pbdVar instanceof ubd) {
            ubd ubdVar = (ubd) pbdVar;
            nz7 d = d(6, wallettransaction, ubdVar.refund_amount, ubdVar.price, ubdVar.fine, ubdVar.counterparty_address);
            d.k = (ubdVar.flags & 4) != 0;
            return d;
        }
        if (pbdVar instanceof wbd) {
            wbd wbdVar = (wbd) pbdVar;
            return d(7, wallettransaction, wbdVar.refund_amount, wbdVar.price, 0L, wbdVar.counterparty_address);
        }
        if (!(pbdVar instanceof xbd)) {
            return null;
        }
        xbd xbdVar = (xbd) pbdVar;
        return d(8, wallettransaction, xbdVar.refund_amount, xbdVar.price, 0L, xbdVar.counterparty_address);
    }

    public static nz7 d(int i, TL_wallet.walletTransaction wallettransaction, long j, long j2, long j3, String str) {
        long j4 = wallettransaction.amount;
        return new nz7(i, R.drawable.wallet_transaction_in, true, 0, j4 != 0 ? Math.abs(j4) : j, j2, 0L, j3, 0, str, 2131742425);
    }

    public static SpannableStringBuilder f(int i, long j) {
        return n2b.j1(true, rf6.a0(null, null, i, "⭐️ " + c.u(j, false)), 0.7f, null);
    }

    public final CharSequence b() {
        byte b = this.a;
        long j = this.e;
        long j2 = this.f;
        switch (b) {
            case 0:
                if (j2 == 0) {
                    j2 = Math.abs(j);
                }
                return f(2131742466, j2);
            case 1:
                if (j != 0) {
                    j2 = Math.abs(j);
                }
                return f(2131742455, j2);
            case 2:
                return f(2131742465, Math.abs(j));
            case 3:
                return j2 != 0 ? f(2131742459, j2) : rf6.M0(2131742460, null);
            case 4:
                return rf6.M0(2131742458, null);
            case 5:
                return rf6.M0(2131742461, null);
            case 6:
                return rf6.M0(2131742464, null);
            case 7:
                return rf6.M0(2131742463, null);
            case 8:
                return rf6.M0(2131742462, null);
            case 9:
                return f(2131742457, j2);
            default:
                return "";
        }
    }

    public final String e() {
        switch (this.a) {
            case 0:
                return rf6.M0(2131742452, null);
            case 1:
                return rf6.M0(2131742449, null);
            case 2:
                return rf6.M0(2131742454, null);
            case 3:
                return rf6.M0(2131742451, null);
            case 4:
                return rf6.M0(2131742450, null);
            case 5:
                return rf6.M0(2131742461, null);
            case 6:
                return rf6.M0(2131742464, null);
            case 7:
                return rf6.M0(2131742463, null);
            case 8:
                return rf6.M0(2131742462, null);
            case 9:
                return rf6.M0(2131742453, null);
            default:
                return "";
        }
    }
}
