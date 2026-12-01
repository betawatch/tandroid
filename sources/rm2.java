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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class rm2 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new rm2());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        sm2 sm2Var = (sm2) view;
        boolean z2 = false;
        sm2Var.setGrid(fdcVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) fdcVar.H;
        TextView textView = sm2Var.d;
        TextView textView2 = sm2Var.c;
        ne0 ne0Var = sm2Var.b;
        jq5 jq5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(ve6.M0(2131742819, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new qm2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = sm2.b(nftitem, "Model");
        String b3 = sm2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(ve6.V(null, null, 2131742817, b2, b3));
        }
        jq5 c = sm2.c(nftitem, !sm2Var.f);
        int v0 = ctb.v0(ctb.y6, sm2Var.a);
        Drawable mutate = sm2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable b0 = ctb.b0(gl.M(sm2Var.f ? 11.0f : 8.0f), ctb.p1(0.1f, v0));
        co2 co2Var = new co2(b0, mutate);
        sm2Var.h = mutate;
        sm2Var.n = b0;
        sm2Var.r = v0;
        if (c == null) {
            ne0Var.setImageDrawable(co2Var);
        } else if (sm2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                jq5Var = sm2.c(nftitem, true);
            }
            ne0Var.a.Z(c, "160_160", jq5Var, "100_100", co2Var, 0L, null, nftitem, 0);
            ne0Var.f();
        } else {
            ne0Var.n(c, "46_46", co2Var, nftitem);
        }
        if (z && !sm2Var.f) {
            z2 = true;
        }
        sm2Var.e = z2;
        sm2Var.updateColors();
        sm2Var.invalidate();
    }

    @Override // edc
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (!e(fdcVar, fdcVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) fdcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) fdcVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && Objects.equals(nftitem.extra, nftitem2.extra);
        }
        return true;
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new sm2(context, ysbVar);
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) fdcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) fdcVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // edc
    public final boolean f() {
        return true;
    }
}
