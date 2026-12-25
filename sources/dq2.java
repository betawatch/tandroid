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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dq2 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new dq2());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        eq2 eq2Var = (eq2) view;
        boolean z2 = false;
        eq2Var.setGrid(yrcVar.v == 1);
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yrcVar.H;
        TextView textView = eq2Var.d;
        TextView textView2 = eq2Var.c;
        yg0 yg0Var = eq2Var.b;
        tz5 tz5Var = null;
        if (TextUtils.isEmpty(nftitem.name)) {
            textView2.setText(uo6.M0(2131742619, null));
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nftitem.name);
            int indexOf = nftitem.name.indexOf(35);
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new cq2(), indexOf, spannableStringBuilder.length(), 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        String b2 = eq2.b(nftitem, "Model");
        String b3 = eq2.b(nftitem, "Backdrop");
        if (TextUtils.isEmpty(b2) || TextUtils.isEmpty(b3)) {
            textView.setText(nftitem.description);
        } else {
            textView.setText(uo6.V(null, null, 2131742617, b2, b3));
        }
        tz5 c = eq2.c(nftitem, !eq2Var.f);
        int u0 = d7c.u0(d7c.s6, eq2Var.a);
        Drawable mutate = eq2Var.getContext().getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        ShapeDrawable Z = d7c.Z(cn.M(eq2Var.f ? 11.0f : 8.0f), d7c.q1(0.1f, u0));
        qr2 qr2Var = new qr2(Z, mutate);
        eq2Var.h = mutate;
        eq2Var.n = Z;
        eq2Var.r = u0;
        if (c == null) {
            yg0Var.setImageDrawable(qr2Var);
        } else if (eq2Var.f) {
            if (nftitem.image_small != null && nftitem.image != null) {
                tz5Var = eq2.c(nftitem, true);
            }
            yg0Var.a.Y(c, "160_160", tz5Var, "100_100", qr2Var, 0L, null, nftitem, 0);
            yg0Var.f();
        } else {
            yg0Var.m(c, "46_46", qr2Var, nftitem);
        }
        if (z && !eq2Var.f) {
            z2 = true;
        }
        eq2Var.e = z2;
        eq2Var.updateColors();
        eq2Var.invalidate();
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (!e(yrcVar, yrcVar2)) {
            return false;
        }
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yrcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) yrcVar2.H;
        if (nftitem != nftitem2) {
            return nftitem != null && nftitem2 != null && Objects.equals(nftitem.name, nftitem2.name) && Objects.equals(nftitem.image, nftitem2.image) && Objects.equals(nftitem.image_small, nftitem2.image_small) && Objects.equals(nftitem.description, nftitem2.description) && Objects.equals(nftitem.attributes, nftitem2.attributes) && Objects.equals(nftitem.extra, nftitem2.extra);
        }
        return true;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new eq2(context, z6cVar);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) yrcVar.H;
        TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) yrcVar2.H;
        return (nftitem == null || nftitem2 == null) ? nftitem == nftitem2 : TextUtils.equals(nftitem.address, nftitem2.address);
    }

    @Override // xrc
    public final boolean f() {
        return true;
    }
}
