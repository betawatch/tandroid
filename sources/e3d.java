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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class e3d extends jhc implements ut7 {
    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        h95 h95Var = c.D(this.currentAccount).g;
        if (!h95Var.d.isEmpty()) {
            arrayList.add(yfc.v(fg6.M0(2131742799, null)));
        }
        ArrayList arrayList2 = h95Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = c3d.b;
            yfc L = yfc.L(c3d.class);
            L.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(L);
        }
        arrayList.add(yfc.D(fg6.M0(2131742748, null)));
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131742749, null);
    }

    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        TLRPC.WebDocument webDocument;
        Object obj = yfcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            nvb resourceProvider = getResourceProvider();
            iy9 iy9Var = new iy9(this, tonconnectsession, (byte) 25);
            LinearLayout l = gu2.l(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(R.drawable.ic_ab_close);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = svb.i6;
            kg0 f0 = svb.f0(svb.w0(i, resourceProvider), 1, -1);
            mwb M = qwb.M(i);
            imageView.setBackground(f0);
            qwb.j(imageView, f0, null, M, resourceProvider);
            int i2 = svb.G6;
            qwb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            b7f.a(imageView);
            frameLayout.addView(imageView, n0f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            gf0 gf0Var = new gf0(parentActivity);
            gf0Var.setRoundRadius(ul.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                gf0Var.q(sr5.p(x5d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(gf0Var, n0f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            l.addView(frameLayout, n0f.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(ul.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            textView.setText(tonconnectmanifest2 != null ? tonconnectmanifest2.name : fg6.M0(2131742751, null));
            qwb.X(textView, i2, resourceProvider);
            l.addView(textView, n0f.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            String K0 = ul.K0(tonconnectmanifest3 != null ? tonconnectmanifest3.url : null, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                er8.v(textView2, 1, 14.0f);
                qwb.X(textView2, svb.Di, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                l.addView(textView2, n0f.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(fg6.M0(2131742750, null));
            qwb.X(textView3, i2, resourceProvider);
            l.addView(textView3, n0f.t(-2, -2, 49, 36, 16, 36, 28));
            g61 g61Var = new g61(resourceProvider, parentActivity, true);
            g61Var.setRoundRadius(24);
            g61Var.setText(fg6.M0(2131742723, null));
            int i3 = svb.q7;
            g61Var.setColor(svb.w0(i3, resourceProvider));
            if (g61Var.getBackground() != null) {
                Drawable background = g61Var.getBackground();
                mwb M2 = qwb.M(i3);
                g61Var.setBackground(background);
                qwb.j(g61Var, background, M2, null, resourceProvider);
            }
            l.addView(g61Var, n0f.t(-1, 44, 1, 16, 0, 16, 16));
            dq7 dq7Var = new dq7(parentActivity, l, resourceProvider);
            dq7Var.show();
            imageView.setOnClickListener(new l85(dq7Var, (byte) 1));
            g61Var.setOnClickListener(new qg(g61Var, iy9Var, dq7Var, resourceProvider, (byte) 22));
        }
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(TL_wallet.tonConnectSession tonconnectsession, mkc mkcVar) {
        h95 h95Var = c.D(this.currentAccount).g;
        h95Var.getClass();
        ul.e3(new ei4((Object) h95Var, (Object) tonconnectsession, (Object) mkcVar, (byte) 14));
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        if (i != yt7.e4 || (yaVar = this.a) == null) {
            return;
        }
        yaVar.h3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.e4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.e4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
