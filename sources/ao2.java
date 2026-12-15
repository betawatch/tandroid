// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ao2 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new ao2());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        bo2 bo2Var = (bo2) view;
        boolean z2 = false;
        bo2Var.setGrid(gicVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) gicVar.H;
        TextView textView = bo2Var.d;
        TextView textView2 = bo2Var.c;
        mf0 mf0Var = bo2Var.b;
        st5 st5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(hi6.M0(2131742729, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new zn2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = bo2.b(nftitem, "Model");
        String b3 = bo2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(hi6.V(null, null, 2131742727, b2, b3));
        }
        st5 c = bo2.c(nftitem, !bo2Var.f);
        int u0 = cyb.u0(cyb.s6, bo2Var.a);
        Drawable mutate = bo2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Y = cyb.Y(bm.M(bo2Var.f ? 11.0f : 8.0f), cyb.p1(0.1f, u0));
        lp2 lp2Var = new lp2(Y, mutate);
        bo2Var.h = mutate;
        bo2Var.n = Y;
        bo2Var.r = u0;
        if (c == null) {
            mf0Var.setImageDrawable(lp2Var);
        } else if (bo2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                st5Var = bo2.c(nftitem, true);
            }
            mf0Var.a.Z(c, "160_160", st5Var, "100_100", lp2Var, 0L, null, nftitem, 0);
            mf0Var.f();
        } else {
            mf0Var.n(c, "46_46", lp2Var, nftitem);
        }
        if (z && !bo2Var.f) {
            z2 = true;
        }
        bo2Var.e = z2;
        bo2Var.updateColors();
        bo2Var.invalidate();
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        if (!e(gicVar, gicVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) gicVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) gicVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && Objects.equals(nftitem.extra, nftitem2.extra);
        }
        return true;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new bo2(context, yxbVar);
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) gicVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) gicVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // fic
    public final boolean f() {
        return true;
    }
}
