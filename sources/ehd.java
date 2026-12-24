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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ehd extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public f81 e;
    public Runnable f;
    public boolean h;

    public ehd() {
        super(null);
        this.a = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        n9c.h(l8c.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, cn.M(96.0f), 0, 0);
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i = l8c.A6;
        n9c.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.c;
        int i2 = l8c.c6;
        n9c.R(imageView3, l8c.d0(l8c.u0(i2, this.resourceProvider), 3, -1), null, n9c.M(i2), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: dhd
            public final /* synthetic */ ehd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ehd ehdVar = this.b;
                switch (b3) {
                    case 0:
                        ehdVar.finishFragment();
                        break;
                    default:
                        ehdVar.g0();
                        break;
                }
            }
        });
        frameLayout.addView(this.c, mgf.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setAspectFit(true);
        yg0Var.getImageReceiver().d = cn.u0();
        x57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        yg0Var.getImageReceiver().M(1);
        linearLayout.addView(yg0Var, mgf.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        n9c.X(textView, i, this.resourceProvider);
        textView.setText(xo6.M0(this.h ? 2131742586 : 2131742509, null));
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        n9c.X(l, l8c.t6, this.resourceProvider);
        l.setText(xo6.M0(this.h ? 2131742585 : 2131742508, null));
        linearLayout.addView(l, mgf.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, mgf.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), mgf.l(1.0f, -1, 0));
        f81 f81Var = new f81(this.resourceProvider, context, true);
        this.e = f81Var;
        f81Var.f();
        this.e.setText(xo6.M0(2131742594, null));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: dhd
            public final /* synthetic */ ehd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ehd ehdVar = this.b;
                switch (b3) {
                    case 0:
                        ehdVar.finishFragment();
                        break;
                    default:
                        ehdVar.g0();
                        break;
                }
            }
        });
        linearLayout.addView(this.e, mgf.t(-1, 48, 1, 0, 24, 0, 0));
        h0();
        return this.fragmentView;
    }

    public final void g0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() == 12 || arrayList.size() == 24) {
            pid pidVar = new pid(arrayList, new g8d(this, (byte) 16));
            pidVar.setCurrentAccount(this.currentAccount);
            presentFragment(pidVar);
        }
    }

    public final void h0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(wgd.q0(0, size, this.resourceProvider, context, arrayList), mgf.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), mgf.o(10, 0));
            this.d.addView(wgd.q0(size, arrayList.size(), this.resourceProvider, context, arrayList), mgf.p(0, -2, 1.0f, 48));
            f81 f81Var = this.e;
            if (f81Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                f81Var.setEnabled(z);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.setPadding(i, cn.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = cn.M(4.0f) + i;
            layoutParams.topMargin = cn.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
