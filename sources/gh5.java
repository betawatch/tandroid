// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gh5 extends lc9 {
    public final Context c;
    public final /* synthetic */ ih5 d;

    public gh5(ih5 ih5Var, Context context) {
        this.d = ih5Var;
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
        ih5 ih5Var = this.d;
        if ((i >= ih5Var.F && i < ih5Var.G) || i == ih5Var.K) {
            return 0;
        }
        if (i == ih5Var.E || i == ih5Var.I) {
            return 4;
        }
        if (i == ih5Var.y || i == ih5Var.L) {
            return 1;
        }
        return i == ih5Var.J ? 5 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        ih5 ih5Var = this.d;
        boolean z = ih5Var.O;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 == 0) {
            k9b k9bVar = (k9b) view;
            if (i == ih5Var.K) {
                k9bVar.b(false, false);
                k9bVar.d(ih5Var.r, false, false);
                k9bVar.setDeleteAction(new oe5(this, (byte) 6));
                return;
            }
            i2 = ((e) ih5Var).currentAccount;
            ArrayList t0 = iw6.d0(i2).t0(ih5Var.e0());
            int i4 = i - ih5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            k9bVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            k9bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ih5Var.r;
            k9bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ih5Var.d0(ih5Var.w) != null ? ih5Var.d0(ih5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != ih5Var.y) {
                if (i == ih5Var.L) {
                    ((grb) view).setText(qf6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = qf6.M0(z ? 2131752086 : 2131752071, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((grb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new dj(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((grb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                ((grb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == ih5Var.I) {
                ((hj5) view).setText(qf6.M0(2131754427, null));
                return;
            } else {
                ((hj5) view).setText(qf6.M0(z ? 2131752087 : 2131752072, null));
                return;
            }
        }
        if (i3 == 5) {
            fh5 fh5Var = (fh5) view;
            boolean z2 = ih5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = ih5Var.r;
            fh5Var.b = z2;
            aw3 aw3Var = fh5Var.a;
            TextWatcher textWatcher = fh5Var.f;
            aw3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                aw3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                aw3Var.setText(str);
                aw3Var.setSelection(str.length());
            }
            aw3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View k9bVar;
        Context context = this.c;
        if (i == 0) {
            k9bVar = new k9b(context, 3);
            uub.h(wtb.d6, null, k9bVar);
        } else if (i == 1) {
            k9bVar = new grb(context);
        } else if (i != 5) {
            k9bVar = new hj5(context);
            uub.h(wtb.d6, null, k9bVar);
        } else {
            ih5 ih5Var = this.d;
            fh5 fh5Var = new fh5(ih5Var, context);
            ih5Var.P = fh5Var;
            k9bVar = fh5Var;
        }
        k9bVar.setLayoutParams(new bd9(-1, -2));
        return new wb9(k9bVar);
    }
}
