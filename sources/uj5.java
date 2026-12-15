// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uj5 extends cg9 {
    public final Context c;
    public final /* synthetic */ wj5 d;

    public uj5(wj5 wj5Var, Context context) {
        this.d = wj5Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 0;
    }

    @Override // ig9
    public final int b() {
        return this.d.H;
    }

    @Override // ig9
    public final int d(int i) {
        wj5 wj5Var = this.d;
        if ((i >= wj5Var.F && i < wj5Var.G) || i == wj5Var.K) {
            return 0;
        }
        if (i == wj5Var.E || i == wj5Var.I) {
            return 4;
        }
        if (i == wj5Var.y || i == wj5Var.L) {
            return 1;
        }
        return i == wj5Var.J ? 5 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2;
        wj5 wj5Var = this.d;
        boolean z = wj5Var.O;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 == 0) {
            ndb ndbVar = (ndb) view;
            if (i == wj5Var.K) {
                ndbVar.b(false, false);
                ndbVar.d(wj5Var.r, false, false);
                ndbVar.setDeleteAction(new qg5(this, (byte) 9));
                return;
            }
            i2 = ((e) wj5Var).currentAccount;
            ArrayList t0 = py6.d0(i2).t0(wj5Var.f0());
            int i4 = i - wj5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            ndbVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            ndbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = wj5Var.r;
            ndbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : wj5Var.e0(wj5Var.w) != null ? wj5Var.e0(wj5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != wj5Var.y) {
                if (i == wj5Var.L) {
                    ((mvb) view).setText(hi6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = hi6.M0(z ? 2131752088 : 2131752073, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((mvb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new pj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((mvb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                bg4.g(e, true);
                ((mvb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == wj5Var.I) {
                ((vl5) view).setText(hi6.M0(2131754427, null));
                return;
            } else {
                ((vl5) view).setText(hi6.M0(z ? 2131752089 : 2131752074, null));
                return;
            }
        }
        if (i3 == 5) {
            tj5 tj5Var = (tj5) view;
            boolean z2 = wj5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = wj5Var.r;
            tj5Var.b = z2;
            xw3 xw3Var = tj5Var.a;
            TextWatcher textWatcher = tj5Var.f;
            xw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                xw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                xw3Var.setText(str);
                xw3Var.setSelection(str.length());
            }
            xw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View ndbVar;
        Context context = this.c;
        if (i == 0) {
            ndbVar = new ndb(context, 3);
            ezb.h(cyb.X5, null, ndbVar);
        } else if (i == 1) {
            ndbVar = new mvb(context);
        } else if (i != 5) {
            ndbVar = new vl5(context);
            ezb.h(cyb.X5, null, ndbVar);
        } else {
            wj5 wj5Var = this.d;
            tj5 tj5Var = new tj5(wj5Var, context);
            wj5Var.P = tj5Var;
            ndbVar = tj5Var;
        }
        ndbVar.setLayoutParams(new qg9(-1, -2));
        return new nf9(ndbVar);
    }
}
