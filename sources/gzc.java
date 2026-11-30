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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gzc extends e {
    public final String[] a;
    public final int[] b;
    public final zoc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public d51 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public gzc(ArrayList arrayList, zoc zocVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            wd6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = zocVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = se4.g(i2, i2, 1, arrayList2)) {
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

    public final void Y() {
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
            z2 &= !((mzc) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        d51 d51Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        d51Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        rqa rqaVar = new rqa(context, null);
        rqaVar.setDelegate(new yv0(this, (byte) 3));
        vsb.h(xrb.d6, this.resourceProvider, rqaVar);
        this.fragmentView = rqaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, hl.M(96.0f), 0, 0);
        rqaVar.addView(this.e, rwe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(36.0f), 0, hl.M(36.0f), hl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = xrb.G6;
        vsb.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = xrb.i6;
        vsb.R(imageView3, xrb.f0(xrb.v0(i2, this.resourceProvider), 3, -1), null, vsb.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: fzc
            public final /* synthetic */ gzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                gzc gzcVar = this.b;
                switch (b3) {
                    case 0:
                        gzcVar.finishFragment();
                        break;
                    default:
                        int[] iArr = gzcVar.b;
                        ArrayList arrayList = gzcVar.d;
                        if (!gzcVar.y && arrayList.size() == iArr.length) {
                            boolean z = g11.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((mzc) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                mzc mzcVar = (mzc) arrayList.get(i4);
                                boolean equalsIgnoreCase = gzcVar.a[iArr[i4]].equalsIgnoreCase(mzcVar.getWord());
                                if (!equalsIgnoreCase && mzcVar.w) {
                                    hl.C3(mzcVar);
                                }
                                mzcVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                gzcVar.y = true;
                                gzcVar.Y();
                                hl.u1(gzcVar.fragmentView);
                                zoc zocVar = gzcVar.c;
                                if (zocVar != null) {
                                    zocVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        rqaVar.addView(this.f, rwe.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setAspectFit(true);
        de0Var.getImageReceiver().d = hl.u0();
        qu6.d0(hl.u0()).f2(de0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        de0Var.getImageReceiver().N(1);
        linearLayout.addView(de0Var, rwe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        tn8.x(textView, i, this.resourceProvider, null, 2131742569);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        vsb.X(m, xrb.z6, this.resourceProvider);
        int[] iArr = this.b;
        jl9.q(null, null, 2131742568, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, rwe.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, rwe.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((mzc) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            mzc mzcVar = new mzc(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                mzcVar.setText((String) arrayList.get(i4));
            }
            mzcVar.setOnTextChangedListener(new zoc(this, (byte) 19));
            mzcVar.setOnNextListener(new rtc((Object) this, i4, (Object) mzcVar, (byte) 4));
            linearLayout2.addView(mzcVar, rwe.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(mzcVar);
            i4++;
        }
        linearLayout.addView(new View(context), rwe.l(1.0f, -1, 0));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.h = d51Var;
        d51Var.f();
        this.h.setText(xd6.M0(2131742797, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: fzc
            public final /* synthetic */ gzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                gzc gzcVar = this.b;
                switch (b3) {
                    case 0:
                        gzcVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = gzcVar.b;
                        ArrayList arrayList3 = gzcVar.d;
                        if (!gzcVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = g11.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((mzc) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                mzc mzcVar2 = (mzc) arrayList3.get(i42);
                                boolean equalsIgnoreCase = gzcVar.a[iArr2[i42]].equalsIgnoreCase(mzcVar2.getWord());
                                if (!equalsIgnoreCase && mzcVar2.w) {
                                    hl.C3(mzcVar2);
                                }
                                mzcVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                gzcVar.y = true;
                                gzcVar.Y();
                                hl.u1(gzcVar.fragmentView);
                                zoc zocVar = gzcVar.c;
                                if (zocVar != null) {
                                    zocVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, rwe.t(-1, 48, 1, 0, 24, 0, 0));
        Y();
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
            scrollView.setPadding(i, hl.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = hl.M(4.0f) + i;
            layoutParams.topMargin = hl.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
