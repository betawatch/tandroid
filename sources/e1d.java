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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class e1d extends e {
    public final String[] a;
    public final int[] b;
    public final hqc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public a61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public e1d(ArrayList arrayList, hqc hqcVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            nf6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = hqcVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = ig4.g(i2, i2, 1, arrayList2)) {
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

    public final void Z() {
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
            z2 &= !((k1d) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        a61 a61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        a61Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        osa osaVar = new osa(context, null);
        osaVar.setDelegate(new vw0(this, (byte) 3));
        uub.h(wtb.d6, this.resourceProvider, osaVar);
        this.fragmentView = osaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, ol.M(96.0f), 0, 0);
        osaVar.addView(this.e, sye.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(36.0f), 0, ol.M(36.0f), ol.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = wtb.G6;
        uub.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = wtb.i6;
        uub.R(imageView3, wtb.f0(wtb.v0(i2, this.resourceProvider), 3, -1), null, uub.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: d1d
            public final /* synthetic */ e1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                e1d e1dVar = this.b;
                switch (b3) {
                    case 0:
                        e1dVar.finishFragment();
                        break;
                    default:
                        int[] iArr = e1dVar.b;
                        ArrayList arrayList = e1dVar.d;
                        if (!e1dVar.y && arrayList.size() == iArr.length) {
                            boolean z = d21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((k1d) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                k1d k1dVar = (k1d) arrayList.get(i4);
                                boolean equalsIgnoreCase = e1dVar.a[iArr[i4]].equalsIgnoreCase(k1dVar.getWord());
                                if (!equalsIgnoreCase && k1dVar.w) {
                                    ol.C3(k1dVar);
                                }
                                k1dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                e1dVar.y = true;
                                e1dVar.Z();
                                ol.u1(e1dVar.fragmentView);
                                hqc hqcVar = e1dVar.c;
                                if (hqcVar != null) {
                                    hqcVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        osaVar.addView(this.f, sye.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        af0 af0Var = new af0(context);
        af0Var.setAspectFit(true);
        af0Var.getImageReceiver().d = ol.u0();
        gw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        af0Var.getImageReceiver().N(1);
        linearLayout.addView(af0Var, sye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        np8.x(textView, i, this.resourceProvider, null, 2131742563);
        TextView m = np8.m(linearLayout, textView, sye.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        uub.X(m, wtb.z6, this.resourceProvider);
        int[] iArr = this.b;
        cn9.r(null, null, 2131742562, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, sye.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, sye.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((k1d) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            k1d k1dVar = new k1d(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                k1dVar.setText((String) arrayList.get(i4));
            }
            k1dVar.setOnTextChangedListener(new hqc(this, (byte) 21));
            k1dVar.setOnNextListener(new ihc(this, i4, k1dVar, (byte) 5));
            linearLayout2.addView(k1dVar, sye.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(k1dVar);
            i4++;
        }
        linearLayout.addView(new View(context), sye.l(1.0f, -1, 0));
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.h = a61Var;
        a61Var.f();
        this.h.setText(of6.M0(2131742791, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: d1d
            public final /* synthetic */ e1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                e1d e1dVar = this.b;
                switch (b3) {
                    case 0:
                        e1dVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = e1dVar.b;
                        ArrayList arrayList3 = e1dVar.d;
                        if (!e1dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = d21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((k1d) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                k1d k1dVar2 = (k1d) arrayList3.get(i42);
                                boolean equalsIgnoreCase = e1dVar.a[iArr2[i42]].equalsIgnoreCase(k1dVar2.getWord());
                                if (!equalsIgnoreCase && k1dVar2.w) {
                                    ol.C3(k1dVar2);
                                }
                                k1dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                e1dVar.y = true;
                                e1dVar.Z();
                                ol.u1(e1dVar.fragmentView);
                                hqc hqcVar = e1dVar.c;
                                if (hqcVar != null) {
                                    hqcVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, sye.t(-1, 48, 1, 0, 24, 0, 0));
        Z();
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
            scrollView.setPadding(i, ol.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = ol.M(4.0f) + i;
            layoutParams.topMargin = ol.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
