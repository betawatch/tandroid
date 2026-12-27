// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class l0f extends mce implements m28 {
    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != q28.i4 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        ug5 ug5Var = c.F(this.currentAccount).g;
        if (!ug5Var.d.isEmpty()) {
            arrayList.add(zae.v(oo6.M0(2131742650, null)));
        }
        ArrayList arrayList2 = ug5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = j0f.b;
            zae M = zae.M(j0f.class);
            M.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(M);
        }
        arrayList.add(zae.E(oo6.M0(2131742598, null)));
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131742599, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        TLRPC.WebDocument webDocument;
        Object obj = zaeVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            bqd resourceProvider = getResourceProvider();
            jye jyeVar = new jye(this, tonconnectsession, (byte) 3);
            LinearLayout m = jl4.m(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(R.drawable.ic_ab_close);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = fqd.c6;
            f3a d0 = fqd.d0(fqd.u0(i, resourceProvider), 1, -1);
            drd M = hrd.M(i);
            imageView.setBackground(d0);
            hrd.j(imageView, d0, null, M, resourceProvider);
            int i2 = fqd.A6;
            hrd.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            y4h.a(imageView);
            frameLayout.addView(imageView, hyg.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            vg0 vg0Var = new vg0(parentActivity);
            vg0Var.setRoundRadius(an.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                vg0Var.q(mz5.p(b3f.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(vg0Var, hyg.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            m.addView(frameLayout, hyg.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(an.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            textView.setText(tonconnectmanifest2 != null ? tonconnectmanifest2.name : oo6.M0(2131742601, null));
            hrd.X(textView, i2, resourceProvider);
            m.addView(textView, hyg.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            String L0 = an.L0(tonconnectmanifest3 != null ? tonconnectmanifest3.url : null, false);
            if (!TextUtils.isEmpty(L0)) {
                TextView textView2 = new TextView(parentActivity);
                g09.w(textView2, 1, 14.0f);
                hrd.X(textView2, fqd.xi, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) L0);
                textView2.setText(spannableStringBuilder);
                m.addView(textView2, hyg.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(oo6.M0(2131742600, null));
            hrd.X(textView3, i2, resourceProvider);
            m.addView(textView3, hyg.t(-2, -2, 49, 36, 16, 36, 28));
            y71 y71Var = new y71(resourceProvider, parentActivity, true);
            y71Var.setRoundRadius(24);
            y71Var.setText(oo6.M0(2131742573, null));
            int i3 = fqd.k7;
            y71Var.setColor(fqd.u0(i3, resourceProvider));
            if (y71Var.getBackground() != null) {
                Drawable background = y71Var.getBackground();
                drd M2 = hrd.M(i3);
                y71Var.setBackground(background);
                hrd.j(y71Var, background, M2, null, resourceProvider);
            }
            m.addView(y71Var, hyg.t(-1, 44, 1, 16, 0, 16, 16));
            xy7 xy7Var = new xy7(parentActivity, m, resourceProvider);
            xy7Var.show();
            imageView.setOnClickListener(new zf5(xy7Var, (byte) 1));
            y71Var.setOnClickListener(new wh(y71Var, jyeVar, xy7Var, resourceProvider, (byte) 22));
        }
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    public final void l0(TL_wallet.tonConnectSession tonconnectsession, ege egeVar) {
        ug5 ug5Var = c.F(this.currentAccount).g;
        ug5Var.getClass();
        an.h3(new in4(ug5Var, tonconnectsession, egeVar, (byte) 14));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.i4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
