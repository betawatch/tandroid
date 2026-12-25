// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sp5 extends tn9 {
    public final Context c;
    public final /* synthetic */ up5 d;

    public sp5(up5 up5Var, Context context) {
        this.d = up5Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 0;
    }

    @Override // zn9
    public final int b() {
        return this.d.K;
    }

    @Override // zn9
    public final int d(int i) {
        up5 up5Var = this.d;
        if ((i >= up5Var.I && i < up5Var.J) || i == up5Var.N) {
            return 0;
        }
        if (i == up5Var.H || i == up5Var.L) {
            return 4;
        }
        if (i == up5Var.y || i == up5Var.O) {
            return 1;
        }
        return i == up5Var.M ? 5 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2;
        up5 up5Var = this.d;
        boolean z = up5Var.R;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 == 0) {
            hmb hmbVar = (hmb) view;
            if (i == up5Var.N) {
                hmbVar.b(false, false);
                hmbVar.d(up5Var.r, false, false);
                hmbVar.setDeleteAction(new w75(this, (byte) 12));
                return;
            }
            i2 = ((e) up5Var).currentAccount;
            ArrayList u0 = i57.e0(i2).u0(up5Var.l0());
            int i4 = i - up5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i4);
            hmbVar.d((TLRPC.TL_messages_stickerSet) u0.get(i4), i4 != u0.size() - 1, false);
            hmbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = up5Var.r;
            hmbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : up5Var.k0(up5Var.w) != null ? up5Var.k0(up5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != up5Var.y) {
                if (i == up5Var.O) {
                    ((m4c) view).setText(uo6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = uo6.M0(z ? 2131752052 : 2131752037, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((m4c) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new qk(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((m4c) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                ((m4c) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == up5Var.L) {
                ((tr5) view).setText(uo6.M0(2131754427, null));
                return;
            } else {
                ((tr5) view).setText(uo6.M0(z ? 2131752053 : 2131752038, null));
                return;
            }
        }
        if (i3 == 5) {
            rp5 rp5Var = (rp5) view;
            boolean z2 = up5Var.N > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = up5Var.r;
            rp5Var.b = z2;
            r04 r04Var = rp5Var.a;
            TextWatcher textWatcher = rp5Var.f;
            r04Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                r04Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                r04Var.setText(str);
                r04Var.setSelection(str.length());
            }
            r04Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View hmbVar;
        Context context = this.c;
        if (i == 0) {
            hmbVar = new hmb(context, 3);
            f8c.h(d7c.X5, null, hmbVar);
        } else if (i == 1) {
            hmbVar = new m4c(context);
        } else if (i != 5) {
            hmbVar = new tr5(context);
            f8c.h(d7c.X5, null, hmbVar);
        } else {
            up5 up5Var = this.d;
            rp5 rp5Var = new rp5(up5Var, context);
            up5Var.S = rp5Var;
            hmbVar = rp5Var;
        }
        hmbVar.setLayoutParams(new ho9(-1, -2));
        return new en9(hmbVar);
    }
}
