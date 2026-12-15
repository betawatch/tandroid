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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class t5d extends e {
    public final String[] a;
    public final int[] b;
    public final i2d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public o61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public t5d(ArrayList arrayList, i2d i2dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            ji6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = i2dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = jo4.g(i2, i2, 1, arrayList2)) {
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

    public final void a0() {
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
            z2 &= !((a6d) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        o61 o61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        o61Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        pwa pwaVar = new pwa(context, null);
        pwaVar.setDelegate(new gx0(this, (byte) 3));
        izb.h(gyb.X5, this.resourceProvider, pwaVar);
        this.fragmentView = pwaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, bm.M(96.0f), 0, 0);
        pwaVar.addView(this.e, l3f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = gyb.A6;
        izb.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = gyb.c6;
        izb.R(imageView3, gyb.c0(gyb.u0(i2, this.resourceProvider), 3, -1), null, izb.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: s5d
            public final /* synthetic */ t5d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                t5d t5dVar = this.b;
                switch (b3) {
                    case 0:
                        t5dVar.finishFragment();
                        break;
                    default:
                        int[] iArr = t5dVar.b;
                        ArrayList arrayList = t5dVar.d;
                        if (!t5dVar.y && arrayList.size() == iArr.length) {
                            boolean z = o21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((a6d) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                a6d a6dVar = (a6d) arrayList.get(i4);
                                boolean equalsIgnoreCase = t5dVar.a[iArr[i4]].equalsIgnoreCase(a6dVar.getWord());
                                if (!equalsIgnoreCase && a6dVar.w) {
                                    bm.E3(a6dVar);
                                }
                                a6dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                t5dVar.y = true;
                                t5dVar.a0();
                                bm.w1(t5dVar.fragmentView);
                                i2d i2dVar = t5dVar.c;
                                if (i2dVar != null) {
                                    i2dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        pwaVar.addView(this.f, l3f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        sy6.d0(bm.u0()).f2(mf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        mf0Var.getImageReceiver().N(1);
        linearLayout.addView(mf0Var, l3f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        ft8.y(textView, i, this.resourceProvider, null, 2131742476);
        TextView m = ft8.m(linearLayout, textView, l3f.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        izb.X(m, gyb.t6, this.resourceProvider);
        int[] iArr = this.b;
        ss9.q(null, null, 2131742475, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, l3f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, l3f.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((a6d) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            a6d a6dVar = new a6d(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                a6dVar.setText((String) arrayList.get(i4));
            }
            a6dVar.setOnTextChangedListener(new i2d(this, (byte) 5));
            a6dVar.setOnNextListener(new o2c(this, i4, a6dVar, (byte) 8));
            linearLayout2.addView(a6dVar, l3f.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(a6dVar);
            i4++;
        }
        linearLayout.addView(new View(context), l3f.l(1.0f, -1, 0));
        o61 o61Var = new o61(this.resourceProvider, context, true);
        this.h = o61Var;
        o61Var.f();
        this.h.setText(ki6.M0(2131742707, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: s5d
            public final /* synthetic */ t5d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                t5d t5dVar = this.b;
                switch (b3) {
                    case 0:
                        t5dVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = t5dVar.b;
                        ArrayList arrayList3 = t5dVar.d;
                        if (!t5dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = o21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((a6d) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                a6d a6dVar2 = (a6d) arrayList3.get(i42);
                                boolean equalsIgnoreCase = t5dVar.a[iArr2[i42]].equalsIgnoreCase(a6dVar2.getWord());
                                if (!equalsIgnoreCase && a6dVar2.w) {
                                    bm.E3(a6dVar2);
                                }
                                a6dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                t5dVar.y = true;
                                t5dVar.a0();
                                bm.w1(t5dVar.fragmentView);
                                i2d i2dVar = t5dVar.c;
                                if (i2dVar != null) {
                                    i2dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, l3f.t(-1, 48, 1, 0, 24, 0, 0));
        a0();
        return this.fragmentView;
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
            scrollView.setPadding(i, bm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = bm.M(4.0f) + i;
            layoutParams.topMargin = bm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
