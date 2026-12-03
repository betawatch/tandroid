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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class gn2 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new gn2());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        hn2 hn2Var = (hn2) view;
        boolean z2 = false;
        hn2Var.setGrid(cecVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) cecVar.H;
        TextView textView = hn2Var.d;
        TextView textView2 = hn2Var.c;
        bf0 bf0Var = hn2Var.b;
        er5 er5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(qf6.M0(2131742811, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new fn2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = hn2.b(nftitem, "Model");
        String b3 = hn2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(qf6.V(null, null, 2131742809, b2, b3));
        }
        er5 c = hn2.c(nftitem, !hn2Var.f);
        int v0 = wtb.v0(wtb.y6, hn2Var.a);
        Drawable mutate = hn2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable b0 = wtb.b0(pl.M(hn2Var.f ? 11.0f : 8.0f), wtb.p1(0.1f, v0));
        qo2 qo2Var = new qo2(b0, mutate);
        hn2Var.h = mutate;
        hn2Var.n = b0;
        hn2Var.r = v0;
        if (c == null) {
            bf0Var.setImageDrawable(qo2Var);
        } else if (hn2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                er5Var = hn2.c(nftitem, true);
            }
            bf0Var.a.Z(c, "160_160", er5Var, "100_100", qo2Var, 0L, null, nftitem, 0);
            bf0Var.f();
        } else {
            bf0Var.n(c, "46_46", qo2Var, nftitem);
        }
        if (z && !hn2Var.f) {
            z2 = true;
        }
        hn2Var.e = z2;
        hn2Var.updateColors();
        hn2Var.invalidate();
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
        return new hn2(context, stbVar);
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
