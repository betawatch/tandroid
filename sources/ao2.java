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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ao2 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ao2());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        bo2 bo2Var = (bo2) view;
        boolean z2 = false;
        bo2Var.setGrid(zhcVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zhcVar.H;
        TextView textView = bo2Var.d;
        TextView textView2 = bo2Var.c;
        mf0 mf0Var = bo2Var.b;
        qt5 qt5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(fi6.M0(2131742729, null));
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
            textView.setText(fi6.V(null, null, 2131742727, b2, b3));
        }
        qt5 c = bo2.c(nftitem, !bo2Var.f);
        int u0 = vxb.u0(vxb.s6, bo2Var.a);
        Drawable mutate = bo2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Y = vxb.Y(bm.M(bo2Var.f ? 11.0f : 8.0f), vxb.p1(0.1f, u0));
        lp2 lp2Var = new lp2(Y, mutate);
        bo2Var.h = mutate;
        bo2Var.n = Y;
        bo2Var.r = u0;
        if (c == null) {
            mf0Var.setImageDrawable(lp2Var);
        } else if (bo2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                qt5Var = bo2.c(nftitem, true);
            }
            mf0Var.a.Z(c, "160_160", qt5Var, "100_100", lp2Var, 0L, null, nftitem, 0);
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

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (!e(zhcVar, zhcVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zhcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) zhcVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && Objects.equals(nftitem.extra, nftitem2.extra);
        }
        return true;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new bo2(context, rxbVar);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zhcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) zhcVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // yhc
    public final boolean f() {
        return true;
    }
}
