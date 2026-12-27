// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lp5 extends on9 {
    public final Context c;
    public final /* synthetic */ np5 d;

    public lp5(np5 np5Var, Context context) {
        this.d = np5Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
    }

    @Override // un9
    public final int b() {
        return this.d.K;
    }

    @Override // un9
    public final int d(int i) {
        np5 np5Var = this.d;
        if ((i >= np5Var.I && i < np5Var.J) || i == np5Var.N) {
            return 0;
        }
        if (i == np5Var.H || i == np5Var.L) {
            return 4;
        }
        if (i == np5Var.y || i == np5Var.O) {
            return 1;
        }
        return i == np5Var.M ? 5 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        np5 np5Var = this.d;
        boolean z = np5Var.R;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        if (i3 == 0) {
            amb ambVar = (amb) view;
            if (i == np5Var.N) {
                ambVar.b(false, false);
                ambVar.d(np5Var.r, false, false);
                ambVar.setDeleteAction(new s75(this, (byte) 12));
                return;
            }
            i2 = ((e) np5Var).currentAccount;
            ArrayList u0 = c57.e0(i2).u0(np5Var.m0());
            int i4 = i - np5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) u0.get(i4);
            ambVar.d((TLRPC.TL_messages_stickerSet) u0.get(i4), i4 != u0.size() - 1, false);
            ambVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = np5Var.r;
            ambVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : np5Var.l0(np5Var.w) != null ? np5Var.l0(np5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != np5Var.y) {
                if (i == np5Var.O) {
                    ((ond) view).setText(oo6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = oo6.M0(z ? 2131752052 : 2131752037, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((ond) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new pk(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((ond) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                ((ond) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == np5Var.L) {
                ((mr5) view).setText(oo6.M0(2131754427, null));
                return;
            } else {
                ((mr5) view).setText(oo6.M0(z ? 2131752053 : 2131752038, null));
                return;
            }
        }
        if (i3 == 5) {
            kp5 kp5Var = (kp5) view;
            boolean z2 = np5Var.N > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = np5Var.r;
            kp5Var.b = z2;
            n04 n04Var = kp5Var.a;
            TextWatcher textWatcher = kp5Var.f;
            n04Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                n04Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                n04Var.setText(str);
                n04Var.setSelection(str.length());
            }
            n04Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View ambVar;
        Context context = this.c;
        if (i == 0) {
            ambVar = new amb(context, 3);
            hrd.h(fqd.X5, null, ambVar);
        } else if (i == 1) {
            ambVar = new ond(context);
        } else if (i != 5) {
            ambVar = new mr5(context);
            hrd.h(fqd.X5, null, ambVar);
        } else {
            np5 np5Var = this.d;
            kp5 kp5Var = new kp5(np5Var, context);
            np5Var.S = kp5Var;
            ambVar = kp5Var;
        }
        ambVar.setLayoutParams(new co9(-1, -2));
        return new zm9(ambVar);
    }
}
