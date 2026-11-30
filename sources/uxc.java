// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class uxc extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public d51 e;
    public Runnable f;
    public boolean h;

    public uxc() {
        super(null);
        this.a = new ArrayList();
    }

    public final void Y() {
        ArrayList arrayList = this.a;
        if (arrayList.size() == 12 || arrayList.size() == 24) {
            gzc gzcVar = new gzc(arrayList, new zoc(this, (byte) 17));
            gzcVar.setCurrentAccount(this.currentAccount);
            presentFragment(gzcVar);
        }
    }

    public final void Z() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(nxc.i0(0, size, this.resourceProvider, context, arrayList), rwe.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), rwe.o(10, 0));
            this.d.addView(nxc.i0(size, arrayList.size(), this.resourceProvider, context, arrayList), rwe.p(0, -2, 1.0f, 48));
            d51 d51Var = this.e;
            if (d51Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                d51Var.setEnabled(z);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        vsb.h(xrb.d6, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, hl.M(96.0f), 0, 0);
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(36.0f), 0, hl.M(36.0f), hl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i = xrb.G6;
        vsb.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.c;
        int i2 = xrb.i6;
        vsb.R(imageView3, xrb.f0(xrb.v0(i2, this.resourceProvider), 3, -1), null, vsb.M(i2), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: txc
            public final /* synthetic */ uxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                uxc uxcVar = this.b;
                switch (b3) {
                    case 0:
                        uxcVar.finishFragment();
                        break;
                    default:
                        uxcVar.Y();
                        break;
                }
            }
        });
        frameLayout.addView(this.c, rwe.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setAspectFit(true);
        de0Var.getImageReceiver().d = hl.u0();
        qu6.d0(hl.u0()).f2(de0Var, "RestrictedEmoji", "📝", "100_100");
        de0Var.getImageReceiver().N(1);
        linearLayout.addView(de0Var, rwe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        vsb.X(textView, i, this.resourceProvider);
        textView.setText(xd6.M0(this.h ? 2131742789 : 2131742712, null));
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        vsb.X(m, xrb.z6, this.resourceProvider);
        m.setText(xd6.M0(this.h ? 2131742788 : 2131742711, null));
        linearLayout.addView(m, rwe.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, rwe.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), rwe.l(1.0f, -1, 0));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.e = d51Var;
        d51Var.f();
        this.e.setText(xd6.M0(2131742797, null));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: txc
            public final /* synthetic */ uxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                uxc uxcVar = this.b;
                switch (b3) {
                    case 0:
                        uxcVar.finishFragment();
                        break;
                    default:
                        uxcVar.Y();
                        break;
                }
            }
        });
        linearLayout.addView(this.e, rwe.t(-1, 48, 1, 0, 24, 0, 0));
        Z();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.setPadding(i, hl.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = hl.M(4.0f) + i;
            layoutParams.topMargin = hl.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
