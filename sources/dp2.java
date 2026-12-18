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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class dp2 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new dp2());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ep2 ep2Var = (ep2) view;
        boolean z2 = false;
        ep2Var.setGrid(zqcVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zqcVar.H;
        TextView textView = ep2Var.d;
        TextView textView2 = ep2Var.c;
        xf0 xf0Var = ep2Var.b;
        qy5 qy5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(on6.M0(2131742692, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new cp2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = ep2.b(nftitem, "Model");
        String b3 = ep2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(on6.V(null, null, 2131742690, b2, b3));
        }
        qy5 c = ep2.c(nftitem, !ep2Var.f);
        int u0 = j6c.u0(j6c.s6, ep2Var.a);
        Drawable mutate = ep2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Y = j6c.Y(cm.M(ep2Var.f ? 11.0f : 8.0f), j6c.p1(0.1f, u0));
        pq2 pq2Var = new pq2(Y, mutate);
        ep2Var.h = mutate;
        ep2Var.n = Y;
        ep2Var.r = u0;
        if (c == null) {
            xf0Var.setImageDrawable(pq2Var);
        } else if (ep2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                qy5Var = ep2.c(nftitem, true);
            }
            xf0Var.a.Y(c, "160_160", qy5Var, "100_100", pq2Var, 0L, null, nftitem, 0);
            xf0Var.f();
        } else {
            xf0Var.m(c, "46_46", pq2Var, nftitem);
        }
        if (z && !ep2Var.f) {
            z2 = true;
        }
        ep2Var.e = z2;
        ep2Var.updateColors();
        ep2Var.invalidate();
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (!e(zqcVar, zqcVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zqcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) zqcVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && Objects.equals(nftitem.extra, nftitem2.extra);
        }
        return true;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ep2(context, f6cVar);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) zqcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) zqcVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // yqc
    public final boolean f() {
        return true;
    }
}
