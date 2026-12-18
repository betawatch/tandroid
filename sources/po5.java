// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class po5 extends an9 {
    public final Context c;
    public final /* synthetic */ ro5 d;

    public po5(ro5 ro5Var, Context context) {
        this.d = ro5Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 0;
    }

    @Override // gn9
    public final int b() {
        return this.d.K;
    }

    @Override // gn9
    public final int d(int i) {
        ro5 ro5Var = this.d;
        if ((i >= ro5Var.I && i < ro5Var.J) || i == ro5Var.N) {
            return 0;
        }
        if (i == ro5Var.H || i == ro5Var.L) {
            return 4;
        }
        if (i == ro5Var.y || i == ro5Var.O) {
            return 1;
        }
        return i == ro5Var.M ? 5 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        ro5 ro5Var = this.d;
        boolean z = ro5Var.R;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 == 0) {
            ilb ilbVar = (ilb) view;
            if (i == ro5Var.N) {
                ilbVar.b(false, false);
                ilbVar.d(ro5Var.r, false, false);
                ilbVar.setDeleteAction(new ck5(this, (byte) 10));
                return;
            }
            i2 = ((e) ro5Var).currentAccount;
            ArrayList t0 = l47.d0(i2).t0(ro5Var.l0());
            int i4 = i - ro5Var.I;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            ilbVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            ilbVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ro5Var.r;
            ilbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ro5Var.k0(ro5Var.w) != null ? ro5Var.k0(ro5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != ro5Var.y) {
                if (i == ro5Var.O) {
                    ((r3c) view).setText(on6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = on6.M0(z ? 2131752088 : 2131752073, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((r3c) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new qj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((r3c) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                ((r3c) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == ro5Var.L) {
                ((qq5) view).setText(on6.M0(2131754427, null));
                return;
            } else {
                ((qq5) view).setText(on6.M0(z ? 2131752089 : 2131752074, null));
                return;
            }
        }
        if (i3 == 5) {
            oo5 oo5Var = (oo5) view;
            boolean z2 = ro5Var.N > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = ro5Var.r;
            oo5Var.b = z2;
            lz3 lz3Var = oo5Var.a;
            TextWatcher textWatcher = oo5Var.f;
            lz3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                lz3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                lz3Var.setText(str);
                lz3Var.setSelection(str.length());
            }
            lz3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View ilbVar;
        Context context = this.c;
        if (i == 0) {
            ilbVar = new ilb(context, 3);
            m7c.h(j6c.X5, null, ilbVar);
        } else if (i == 1) {
            ilbVar = new r3c(context);
        } else if (i != 5) {
            ilbVar = new qq5(context);
            m7c.h(j6c.X5, null, ilbVar);
        } else {
            ro5 ro5Var = this.d;
            oo5 oo5Var = new oo5(ro5Var, context);
            ro5Var.S = oo5Var;
            ilbVar = oo5Var;
        }
        ilbVar.setLayoutParams(new on9(-1, -2));
        return new lm9(ilbVar);
    }
}
