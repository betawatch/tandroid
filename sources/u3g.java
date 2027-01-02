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
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u3g extends e {
    public final String[] a;
    public final int[] b;
    public final fpf c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public e61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public u3g(ArrayList arrayList, fpf fpfVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            ld6.l("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = fpfVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = tm6.i(i2, i2, 1, arrayList2)) {
        }
        Collections.shuffle(arrayList2);
        while (true) {
            int[] iArr = this.b;
            if (i >= iArr.length) {
                Arrays.sort(iArr);
                return;
            } else {
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        gla glaVar = new gla(context, null);
        glaVar.setDelegate(new zw0(this, (byte) 3));
        fwe.h(eve.X5, this.resourceProvider, glaVar);
        this.fragmentView = glaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, pm.M(96.0f), 0, 0);
        glaVar.addView(this.e, f2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = eve.A6;
        fwe.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = eve.c6;
        fwe.R(imageView3, eve.d0(eve.u0(i2, this.resourceProvider), 3, -1), null, fwe.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: t3g
            public final /* synthetic */ u3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                u3g u3gVar = this.b;
                switch (b3) {
                    case 0:
                        u3gVar.finishFragment();
                        break;
                    default:
                        int[] iArr = u3gVar.b;
                        ArrayList arrayList = u3gVar.d;
                        if (!u3gVar.y && arrayList.size() == iArr.length) {
                            boolean z = i21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((a4g) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                a4g a4gVar = (a4g) arrayList.get(i4);
                                boolean equalsIgnoreCase = u3gVar.a[iArr[i4]].equalsIgnoreCase(a4gVar.getWord());
                                if (!equalsIgnoreCase && a4gVar.w) {
                                    pm.G3(a4gVar);
                                }
                                a4gVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                u3gVar.y = true;
                                u3gVar.e0();
                                pm.x1(u3gVar.fragmentView);
                                fpf fpfVar = u3gVar.c;
                                if (fpfVar != null) {
                                    fpfVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        glaVar.addView(this.f, f2i.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        vf0Var.setAspectFit(true);
        vf0Var.getImageReceiver().d = pm.u0();
        ut6.e0(pm.u0()).g2(vf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        vf0Var.getImageReceiver().M(1);
        linearLayout.addView(vf0Var, f2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        qm8.y(textView, i, this.resourceProvider, null, 2131742266);
        TextView i3 = dja.i(linearLayout, textView, f2i.t(-1, -2, 1, 32, 0, 32, 10), context);
        i3.setTextSize(1, 14.0f);
        i3.setGravity(1);
        fwe.X(i3, eve.t6, this.resourceProvider);
        int[] iArr = this.b;
        s98.p(null, null, 2131742265, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, i3);
        linearLayout.addView(i3, f2i.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, f2i.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((a4g) obj).getWord());
        }
        arrayList2.clear();
        int i5 = 0;
        while (i5 < iArr.length) {
            a4g a4gVar = new a4g(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                a4gVar.setText((String) arrayList.get(i5));
            }
            a4gVar.setOnTextChangedListener(new fpf(this, (byte) 27));
            a4gVar.setOnNextListener(new m0f(this, i5, a4gVar, (byte) 10));
            linearLayout2.addView(a4gVar, f2i.t(-1, 50, 1, 0, i5 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(a4gVar);
            i5++;
        }
        linearLayout.addView(new View(context), f2i.l(1.0f, -1, 0));
        e61 e61Var = new e61(this.resourceProvider, context, true);
        this.h = e61Var;
        e61Var.f();
        this.h.setText(md6.M0(2131742498, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: t3g
            public final /* synthetic */ u3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                u3g u3gVar = this.b;
                switch (b3) {
                    case 0:
                        u3gVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = u3gVar.b;
                        ArrayList arrayList3 = u3gVar.d;
                        if (!u3gVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = i21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((a4g) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                a4g a4gVar2 = (a4g) arrayList3.get(i42);
                                boolean equalsIgnoreCase = u3gVar.a[iArr2[i42]].equalsIgnoreCase(a4gVar2.getWord());
                                if (!equalsIgnoreCase && a4gVar2.w) {
                                    pm.G3(a4gVar2);
                                }
                                a4gVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                u3gVar.y = true;
                                u3gVar.e0();
                                pm.x1(u3gVar.fragmentView);
                                fpf fpfVar = u3gVar.c;
                                if (fpfVar != null) {
                                    fpfVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, f2i.t(-1, 48, 1, 0, 24, 0, 0));
        e0();
        return this.fragmentView;
    }

    public final void e0() {
        if (this.h == null) {
            return;
        }
        ArrayList arrayList = this.d;
        boolean z = false;
        boolean z2 = arrayList.size() == this.b.length;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z2 &= !((a4g) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        e61 e61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        e61Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.r = i;
        this.s = i2;
        this.w = i3;
        this.x = i4;
        ScrollView scrollView = this.e;
        if (scrollView != null) {
            scrollView.setPadding(i, pm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = pm.M(4.0f) + i;
            layoutParams.topMargin = pm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
