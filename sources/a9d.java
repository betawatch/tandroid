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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class a9d extends e {
    public final String[] a;
    public final int[] b;
    public final j6d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public l61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public a9d(ArrayList arrayList, j6d j6dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            vi6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = j6dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = ho4.g(i2, i2, 1, arrayList2)) {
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
            z2 &= !((h9d) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        l61 l61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        l61Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        oya oyaVar = new oya(context, null);
        oyaVar.setDelegate(new cx0(this, (byte) 3));
        r1c.h(p0c.X5, this.resourceProvider, oyaVar);
        this.fragmentView = oyaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, bm.M(96.0f), 0, 0);
        oyaVar.addView(this.e, n6f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = p0c.A6;
        r1c.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = p0c.c6;
        r1c.R(imageView3, p0c.d0(p0c.u0(i2, this.resourceProvider), 3, -1), null, r1c.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: z8d
            public final /* synthetic */ a9d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                a9d a9dVar = this.b;
                switch (b3) {
                    case 0:
                        a9dVar.finishFragment();
                        break;
                    default:
                        int[] iArr = a9dVar.b;
                        ArrayList arrayList = a9dVar.d;
                        if (!a9dVar.y && arrayList.size() == iArr.length) {
                            boolean z = l21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((h9d) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                h9d h9dVar = (h9d) arrayList.get(i4);
                                boolean equalsIgnoreCase = a9dVar.a[iArr[i4]].equalsIgnoreCase(h9dVar.getWord());
                                if (!equalsIgnoreCase && h9dVar.w) {
                                    bm.F3(h9dVar);
                                }
                                h9dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                a9dVar.y = true;
                                a9dVar.Z();
                                bm.x1(a9dVar.fragmentView);
                                j6d j6dVar = a9dVar.c;
                                if (j6dVar != null) {
                                    j6dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        oyaVar.addView(this.f, n6f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.setAspectFit(true);
        mf0Var.getImageReceiver().d = bm.u0();
        uz6.e0(bm.u0()).g2(mf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        mf0Var.getImageReceiver().M(1);
        linearLayout.addView(mf0Var, n6f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        vu8.y(textView, i, this.resourceProvider, null, 2131742393);
        TextView j = nu9.j(linearLayout, textView, n6f.t(-1, -2, 1, 32, 0, 32, 10), context);
        j.setTextSize(1, 14.0f);
        j.setGravity(1);
        r1c.X(j, p0c.t6, this.resourceProvider);
        int[] iArr = this.b;
        nu9.r(null, null, 2131742392, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, j);
        linearLayout.addView(j, n6f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, n6f.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((h9d) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            h9d h9dVar = new h9d(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                h9dVar.setText((String) arrayList.get(i4));
            }
            h9dVar.setOnTextChangedListener(new j6d(this, (byte) 5));
            h9dVar.setOnNextListener(new h6c(this, i4, h9dVar, (byte) 8));
            linearLayout2.addView(h9dVar, n6f.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(h9dVar);
            i4++;
        }
        linearLayout.addView(new View(context), n6f.l(1.0f, -1, 0));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.h = l61Var;
        l61Var.f();
        this.h.setText(wi6.M0(2131742625, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: z8d
            public final /* synthetic */ a9d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                a9d a9dVar = this.b;
                switch (b3) {
                    case 0:
                        a9dVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = a9dVar.b;
                        ArrayList arrayList3 = a9dVar.d;
                        if (!a9dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = l21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((h9d) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                h9d h9dVar2 = (h9d) arrayList3.get(i42);
                                boolean equalsIgnoreCase = a9dVar.a[iArr2[i42]].equalsIgnoreCase(h9dVar2.getWord());
                                if (!equalsIgnoreCase && h9dVar2.w) {
                                    bm.F3(h9dVar2);
                                }
                                h9dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                a9dVar.y = true;
                                a9dVar.Z();
                                bm.x1(a9dVar.fragmentView);
                                j6d j6dVar = a9dVar.c;
                                if (j6dVar != null) {
                                    j6dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, n6f.t(-1, 48, 1, 0, 24, 0, 0));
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
