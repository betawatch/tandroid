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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class f1d extends e {
    public final String[] a;
    public final int[] b;
    public final iqc c;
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

    public f1d(ArrayList arrayList, iqc iqcVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            of6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = iqcVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = jg4.g(i2, i2, 1, arrayList2)) {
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
            z2 &= !((l1d) obj).getWord().isEmpty();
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
        psa psaVar = new psa(context, null);
        psaVar.setDelegate(new vw0(this, (byte) 3));
        vub.h(xtb.d6, this.resourceProvider, psaVar);
        this.fragmentView = psaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, ol.M(96.0f), 0, 0);
        psaVar.addView(this.e, tye.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(36.0f), 0, ol.M(36.0f), ol.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = xtb.G6;
        vub.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = xtb.i6;
        vub.R(imageView3, xtb.f0(xtb.v0(i2, this.resourceProvider), 3, -1), null, vub.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: e1d
            public final /* synthetic */ f1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                f1d f1dVar = this.b;
                switch (b3) {
                    case 0:
                        f1dVar.finishFragment();
                        break;
                    default:
                        int[] iArr = f1dVar.b;
                        ArrayList arrayList = f1dVar.d;
                        if (!f1dVar.y && arrayList.size() == iArr.length) {
                            boolean z = d21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((l1d) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                l1d l1dVar = (l1d) arrayList.get(i4);
                                boolean equalsIgnoreCase = f1dVar.a[iArr[i4]].equalsIgnoreCase(l1dVar.getWord());
                                if (!equalsIgnoreCase && l1dVar.w) {
                                    ol.C3(l1dVar);
                                }
                                l1dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                f1dVar.y = true;
                                f1dVar.Z();
                                ol.u1(f1dVar.fragmentView);
                                iqc iqcVar = f1dVar.c;
                                if (iqcVar != null) {
                                    iqcVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        psaVar.addView(this.f, tye.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        af0 af0Var = new af0(context);
        af0Var.setAspectFit(true);
        af0Var.getImageReceiver().d = ol.u0();
        hw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        af0Var.getImageReceiver().N(1);
        linearLayout.addView(af0Var, tye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        op8.x(textView, i, this.resourceProvider, null, 2131742563);
        TextView m = op8.m(linearLayout, textView, tye.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        vub.X(m, xtb.z6, this.resourceProvider);
        int[] iArr = this.b;
        dn9.r(null, null, 2131742562, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, tye.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, tye.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((l1d) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            l1d l1dVar = new l1d(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                l1dVar.setText((String) arrayList.get(i4));
            }
            l1dVar.setOnTextChangedListener(new iqc(this, (byte) 21));
            l1dVar.setOnNextListener(new jhc(this, i4, l1dVar, (byte) 5));
            linearLayout2.addView(l1dVar, tye.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(l1dVar);
            i4++;
        }
        linearLayout.addView(new View(context), tye.l(1.0f, -1, 0));
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.h = a61Var;
        a61Var.f();
        this.h.setText(pf6.M0(2131742791, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: e1d
            public final /* synthetic */ f1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                f1d f1dVar = this.b;
                switch (b3) {
                    case 0:
                        f1dVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = f1dVar.b;
                        ArrayList arrayList3 = f1dVar.d;
                        if (!f1dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = d21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((l1d) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                l1d l1dVar2 = (l1d) arrayList3.get(i42);
                                boolean equalsIgnoreCase = f1dVar.a[iArr2[i42]].equalsIgnoreCase(l1dVar2.getWord());
                                if (!equalsIgnoreCase && l1dVar2.w) {
                                    ol.C3(l1dVar2);
                                }
                                l1dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                f1dVar.y = true;
                                f1dVar.Z();
                                ol.u1(f1dVar.fragmentView);
                                iqc iqcVar = f1dVar.c;
                                if (iqcVar != null) {
                                    iqcVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, tye.t(-1, 48, 1, 0, 24, 0, 0));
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
