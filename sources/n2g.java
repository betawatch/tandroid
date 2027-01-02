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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n2g extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public e61 e;
    public Runnable f;
    public boolean h;

    public n2g() {
        super(null);
        this.a = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        fwe.h(eve.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, pm.M(96.0f), 0, 0);
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i = eve.A6;
        fwe.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.c;
        int i2 = eve.c6;
        fwe.R(imageView3, eve.d0(eve.u0(i2, this.resourceProvider), 3, -1), null, fwe.M(i2), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: m2g
            public final /* synthetic */ n2g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                n2g n2gVar = this.b;
                switch (b3) {
                    case 0:
                        n2gVar.finishFragment();
                        break;
                    default:
                        n2gVar.e0();
                        break;
                }
            }
        });
        frameLayout.addView(this.c, f2i.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        vf0Var.setAspectFit(true);
        vf0Var.getImageReceiver().d = pm.u0();
        ut6.e0(pm.u0()).g2(vf0Var, "RestrictedEmoji", "📝", "100_100");
        vf0Var.getImageReceiver().M(1);
        linearLayout.addView(vf0Var, f2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        fwe.X(textView, i, this.resourceProvider);
        textView.setText(md6.M0(this.h ? 2131742490 : 2131742413, null));
        TextView i3 = dja.i(linearLayout, textView, f2i.t(-1, -2, 1, 32, 0, 32, 10), context);
        i3.setTextSize(1, 14.0f);
        i3.setGravity(1);
        fwe.X(i3, eve.t6, this.resourceProvider);
        i3.setText(md6.M0(this.h ? 2131742489 : 2131742412, null));
        linearLayout.addView(i3, f2i.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, f2i.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), f2i.l(1.0f, -1, 0));
        e61 e61Var = new e61(this.resourceProvider, context, true);
        this.e = e61Var;
        e61Var.f();
        this.e.setText(md6.M0(2131742498, null));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: m2g
            public final /* synthetic */ n2g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                n2g n2gVar = this.b;
                switch (b3) {
                    case 0:
                        n2gVar.finishFragment();
                        break;
                    default:
                        n2gVar.e0();
                        break;
                }
            }
        });
        linearLayout.addView(this.e, f2i.t(-1, 48, 1, 0, 24, 0, 0));
        g0();
        return this.fragmentView;
    }

    public final void e0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() == 12 || arrayList.size() == 24) {
            u3g u3gVar = new u3g(arrayList, new fpf(this, (byte) 24));
            u3gVar.setCurrentAccount(this.currentAccount);
            presentFragment(u3gVar);
        }
    }

    public final void g0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(f2g.r0(0, size, this.resourceProvider, context, arrayList), f2i.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), f2i.o(10, 0));
            this.d.addView(f2g.r0(size, arrayList.size(), this.resourceProvider, context, arrayList), f2i.p(0, -2, 1.0f, 48));
            e61 e61Var = this.e;
            if (e61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                e61Var.setEnabled(z);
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
            scrollView.setPadding(i, pm.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = pm.M(4.0f) + i;
            layoutParams.topMargin = pm.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
