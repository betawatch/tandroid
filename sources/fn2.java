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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class fn2 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new fn2());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        gn2 gn2Var = (gn2) view;
        boolean z2 = false;
        gn2Var.setGrid(cecVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cecVar.H;
        TextView textView = gn2Var.d;
        TextView textView2 = gn2Var.c;
        af0 af0Var = gn2Var.b;
        dr5 dr5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(pf6.M0(2131742813, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new en2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = gn2.b(nftitem, "Model");
        String b3 = gn2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(pf6.V(null, null, 2131742811, b2, b3));
        }
        dr5 c = gn2.c(nftitem, !gn2Var.f);
        int v0 = xtb.v0(xtb.y6, gn2Var.a);
        Drawable mutate = gn2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable b0 = xtb.b0(ol.M(gn2Var.f ? 11.0f : 8.0f), xtb.p1(0.1f, v0));
        po2 po2Var = new po2(b0, mutate);
        gn2Var.h = mutate;
        gn2Var.n = b0;
        gn2Var.r = v0;
        if (c == null) {
            af0Var.setImageDrawable(po2Var);
        } else if (gn2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                dr5Var = gn2.c(nftitem, true);
            }
            af0Var.a.Z(c, "160_160", dr5Var, "100_100", po2Var, 0L, null, nftitem, 0);
            af0Var.f();
        } else {
            af0Var.n(c, "46_46", po2Var, nftitem);
        }
        if (z && !gn2Var.f) {
            z2 = true;
        }
        gn2Var.e = z2;
        gn2Var.updateColors();
        gn2Var.invalidate();
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        if (!e(cecVar, cecVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cecVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) cecVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && Objects.equals(nftitem.extra, nftitem2.extra);
        }
        return true;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new gn2(context, stbVar);
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cecVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) cecVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // bec
    public final boolean f() {
        return true;
    }
}
