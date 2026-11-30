// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nf5 extends qa9 {
    public final Context c;
    public final /* synthetic */ pf5 d;

    public nf5(pf5 pf5Var, Context context) {
        this.d = pf5Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 0;
    }

    @Override // xa9
    public final int b() {
        return this.d.H;
    }

    @Override // xa9
    public final int d(int i) {
        pf5 pf5Var = this.d;
        if ((i >= pf5Var.F && i < pf5Var.G) || i == pf5Var.K) {
            return 0;
        }
        if (i == pf5Var.E || i == pf5Var.I) {
            return 4;
        }
        if (i == pf5Var.y || i == pf5Var.L) {
            return 1;
        }
        return i == pf5Var.J ? 5 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        pf5 pf5Var = this.d;
        boolean z = pf5Var.O;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 == 0) {
            l7b l7bVar = (l7b) view;
            if (i == pf5Var.K) {
                l7bVar.b(false, false);
                l7bVar.d(pf5Var.r, false, false);
                l7bVar.setDeleteAction(new uc5(this, (byte) 6));
                return;
            }
            i2 = ((e) pf5Var).currentAccount;
            ArrayList t0 = qu6.d0(i2).t0(pf5Var.d0());
            int i4 = i - pf5Var.F;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i4);
            l7bVar.d((TLRPC.TL_messages_stickerSet) t0.get(i4), i4 != t0.size() - 1, false);
            l7bVar.setDeleteAction(null);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pf5Var.r;
            l7bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : pf5Var.c0(pf5Var.w) != null ? pf5Var.c0(pf5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != pf5Var.y) {
                if (i == pf5Var.L) {
                    ((fpb) view).setText(xd6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = xd6.M0(z ? 2131752086 : 2131752071, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((fpb) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new vi(this, r4 ? (byte) 1 : (byte) 0), indexOf, indexOf + 9, 18);
                ((fpb) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                ed4.g(e, true);
                ((fpb) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == pf5Var.I) {
                ((oh5) view).setText(xd6.M0(2131754427, null));
                return;
            } else {
                ((oh5) view).setText(xd6.M0(z ? 2131752087 : 2131752072, null));
                return;
            }
        }
        if (i3 == 5) {
            mf5 mf5Var = (mf5) view;
            boolean z2 = pf5Var.K > 0;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = pf5Var.r;
            mf5Var.b = z2;
            lu3 lu3Var = mf5Var.a;
            TextWatcher textWatcher = mf5Var.f;
            lu3Var.removeTextChangedListener(textWatcher);
            if (tL_messages_stickerSet3 == null) {
                lu3Var.setText("");
            } else {
                String str = tL_messages_stickerSet3.set.short_name;
                lu3Var.setText(str);
                lu3Var.setSelection(str.length());
            }
            lu3Var.addTextChangedListener(textWatcher);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View l7bVar;
        Context context = this.c;
        if (i == 0) {
            l7bVar = new l7b(context, 3);
            vsb.h(xrb.d6, null, l7bVar);
        } else if (i == 1) {
            l7bVar = new fpb(context);
        } else if (i != 5) {
            l7bVar = new oh5(context);
            vsb.h(xrb.d6, null, l7bVar);
        } else {
            pf5 pf5Var = this.d;
            mf5 mf5Var = new mf5(pf5Var, context);
            pf5Var.P = mf5Var;
            l7bVar = mf5Var;
        }
        l7bVar.setLayoutParams(new gb9(-1, -2));
        return new ba9(l7bVar);
    }
}
