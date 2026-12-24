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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fq2 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new fq2());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        gq2 gq2Var = (gq2) view;
        boolean z2 = false;
        gq2Var.setGrid(htcVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) htcVar.H;
        TextView textView = gq2Var.d;
        TextView textView2 = gq2Var.c;
        yg0 yg0Var = gq2Var.b;
        xz5 xz5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(xo6.M0(2131742616, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new eq2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = gq2.b(nftitem, "Model");
        String b3 = gq2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(xo6.V(null, null, 2131742614, b2, b3));
        }
        xz5 c = gq2.c(nftitem, !gq2Var.f);
        int u0 = l8c.u0(l8c.s6, gq2Var.a);
        Drawable mutate = gq2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Z = l8c.Z(cn.M(gq2Var.f ? 11.0f : 8.0f), l8c.q1(0.1f, u0));
        sr2 sr2Var = new sr2(Z, mutate);
        gq2Var.h = mutate;
        gq2Var.n = Z;
        gq2Var.r = u0;
        if (c == null) {
            yg0Var.setImageDrawable(sr2Var);
        } else if (gq2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                xz5Var = gq2.c(nftitem, true);
            }
            yg0Var.a.Y(c, "160_160", xz5Var, "100_100", sr2Var, 0L, null, nftitem, 0);
            yg0Var.f();
        } else {
            yg0Var.m(c, "46_46", sr2Var, nftitem);
        }
        if (z && !gq2Var.f) {
            z2 = true;
        }
        gq2Var.e = z2;
        gq2Var.updateColors();
        gq2Var.invalidate();
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        if (!e(htcVar, htcVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) htcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) htcVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && Objects.equals(nftitem.extra, nftitem2.extra);
        }
        return true;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new gq2(context, h8cVar);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) htcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) htcVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // gtc
    public final boolean f() {
        return true;
    }
}
