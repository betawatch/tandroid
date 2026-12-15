// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sj5 extends zf9 {
    public final Context c;
    public final /* synthetic */ uj5 d;

    public sj5(uj5 uj5Var, Context context) {
        this.d = uj5Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 0;
    }

    @Override // fg9
    public final int b() {
        return this.d.H;
    }

    @Override // fg9
    public final int d(int i) {
        uj5 uj5Var = this.d;
        if ((i >= uj5Var.F && i < uj5Var.G) || i == uj5Var.K) {
            return 0;
        }
        if (i == uj5Var.E || i == uj5Var.I) {
            return 4;
        }
        if (i == uj5Var.y || i == uj5Var.L) {
            return 1;
        }
        return i == uj5Var.J ? 5 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        uj5 uj5Var = this.d;
        boolean z = uj5Var.O;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 == 0) {
            kdb kdbVar = (kdb) view;
            if (i == uj5Var.K) {
                kdbVar.b(false, false);
                kdbVar.d(uj5Var.r, false, false);
                kdbVar.setDeleteAction(new og5(this, (byte) 9));
                return;
            }
            i2 = ((e) uj5Var).currentAccount;
            ArrayList t0 = my6.d0(i2).t0(uj5Var.f0());
            int i4 = i - uj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            kdbVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            kdbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = uj5Var.r;
            kdbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : uj5Var.e0(uj5Var.w) != null ? uj5Var.e0(uj5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != uj5Var.y) {
                if (i == uj5Var.L) {
                    ((fvb) view).setText(fi6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = fi6.M0(z ? 2131752088 : 2131752073, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((fvb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new pj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((fvb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                ((fvb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == uj5Var.I) {
                ((tl5) view).setText(fi6.M0(2131754427, null));
                return;
            } else {
                ((tl5) view).setText(fi6.M0(z ? 2131752089 : 2131752074, null));
                return;
            }
        }
        if (i3 == 5) {
            rj5 rj5Var = (rj5) view;
            boolean z2 = uj5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = uj5Var.r;
            rj5Var.b = z2;
            vw3 vw3Var = rj5Var.a;
            TextWatcher textWatcher = rj5Var.f;
            vw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                vw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                vw3Var.setText(str);
                vw3Var.setSelection(str.length());
            }
            vw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View kdbVar;
        Context context = this.c;
        if (i == 0) {
            kdbVar = new kdb(context, 3);
            xyb.h(vxb.X5, null, kdbVar);
        } else if (i == 1) {
            kdbVar = new fvb(context);
        } else if (i != 5) {
            kdbVar = new tl5(context);
            xyb.h(vxb.X5, null, kdbVar);
        } else {
            uj5 uj5Var = this.d;
            rj5 rj5Var = new rj5(uj5Var, context);
            uj5Var.P = rj5Var;
            kdbVar = rj5Var;
        }
        kdbVar.setLayoutParams(new ng9(-1, -2));
        return new kf9(kdbVar);
    }
}
