// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fh5 extends lc9 {
    public final Context c;
    public final /* synthetic */ hh5 d;

    public fh5(hh5 hh5Var, Context context) {
        this.d = hh5Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 0;
    }

    @Override // sc9
    public final int b() {
        return this.d.H;
    }

    @Override // sc9
    public final int d(int i) {
        hh5 hh5Var = this.d;
        if ((i >= hh5Var.F && i < hh5Var.G) || i == hh5Var.K) {
            return 0;
        }
        if (i == hh5Var.E || i == hh5Var.I) {
            return 4;
        }
        if (i == hh5Var.y || i == hh5Var.L) {
            return 1;
        }
        return i == hh5Var.J ? 5 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        hh5 hh5Var = this.d;
        boolean z = hh5Var.O;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 == 0) {
            k9b k9bVar = (k9b) view;
            if (i == hh5Var.K) {
                k9bVar.b(false, false);
                k9bVar.d(hh5Var.r, false, false);
                k9bVar.setDeleteAction(new ne5(this, (byte) 6));
                return;
            }
            i2 = ((e) hh5Var).currentAccount;
            ArrayList t0 = hw6.d0(i2).t0(hh5Var.e0());
            int i4 = i - hh5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            k9bVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            k9bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = hh5Var.r;
            k9bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : hh5Var.d0(hh5Var.w) != null ? hh5Var.d0(hh5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != hh5Var.y) {
                if (i == hh5Var.L) {
                    ((grb) view).setText(pf6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = pf6.M0(z ? 2131752086 : 2131752071, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((grb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new cj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((grb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                ((grb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == hh5Var.I) {
                ((gj5) view).setText(pf6.M0(2131754427, null));
                return;
            } else {
                ((gj5) view).setText(pf6.M0(z ? 2131752087 : 2131752072, null));
                return;
            }
        }
        if (i3 == 5) {
            eh5 eh5Var = (eh5) view;
            boolean z2 = hh5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = hh5Var.r;
            eh5Var.b = z2;
            zv3 zv3Var = eh5Var.a;
            TextWatcher textWatcher = eh5Var.f;
            zv3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                zv3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                zv3Var.setText(str);
                zv3Var.setSelection(str.length());
            }
            zv3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View k9bVar;
        Context context = this.c;
        if (i == 0) {
            k9bVar = new k9b(context, 3);
            vub.h(xtb.d6, null, k9bVar);
        } else if (i == 1) {
            k9bVar = new grb(context);
        } else if (i != 5) {
            k9bVar = new gj5(context);
            vub.h(xtb.d6, null, k9bVar);
        } else {
            hh5 hh5Var = this.d;
            eh5 eh5Var = new eh5(hh5Var, context);
            hh5Var.P = eh5Var;
            k9bVar = eh5Var;
        }
        k9bVar.setLayoutParams(new bd9(-1, -2));
        return new wb9(k9bVar);
    }
}
