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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class jn2 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new jn2());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        kn2 kn2Var = (kn2) view;
        boolean z2 = false;
        kn2Var.setGrid(yfcVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yfcVar.H;
        TextView textView = kn2Var.d;
        TextView textView2 = kn2Var.c;
        gf0 gf0Var = kn2Var.b;
        sr5 sr5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(fg6.M0(2131742769, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new in2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = kn2.b(nftitem, "Model");
        String b3 = kn2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(fg6.V(null, null, 2131742767, b2, b3));
        }
        sr5 c = kn2.c(nftitem, !kn2Var.f);
        int w0 = svb.w0(svb.y6, kn2Var.a);
        Drawable mutate = kn2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable b0 = svb.b0(ul.M(kn2Var.f ? 11.0f : 8.0f), svb.r1(0.1f, w0));
        uo2 uo2Var = new uo2(b0, mutate);
        kn2Var.h = mutate;
        kn2Var.n = b0;
        kn2Var.r = w0;
        if (c == null) {
            gf0Var.setImageDrawable(uo2Var);
        } else if (kn2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                sr5Var = kn2.c(nftitem, true);
            }
            gf0Var.a.Z(c, "160_160", sr5Var, "100_100", uo2Var, 0L, null, nftitem, 0);
            gf0Var.f();
        } else {
            gf0Var.n(c, "46_46", uo2Var, nftitem);
        }
        if (z && !kn2Var.f) {
            z2 = true;
        }
        kn2Var.e = z2;
        kn2Var.updateColors();
        kn2Var.invalidate();
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (!e(yfcVar, yfcVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yfcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) yfcVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && Objects.equals(nftitem.extra, nftitem2.extra);
        }
        return true;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new kn2(context, nvbVar);
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yfcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) yfcVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // xfc
    public final boolean f() {
        return true;
    }
}
