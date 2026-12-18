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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class bgd extends e {
    public final String[] a;
    public final int[] b;
    public final m6d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public f71 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public bgd(ArrayList arrayList, m6d m6dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            nn6.k("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = m6dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = ny6.e(i2, i2, 1, arrayList2)) {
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
        l4b l4bVar = new l4b(context, null);
        l4bVar.setDelegate(new ux0(this, (byte) 3));
        m7c.h(j6c.X5, this.resourceProvider, l4bVar);
        this.fragmentView = l4bVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, cm.M(96.0f), 0, 0);
        l4bVar.addView(this.e, zdf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(36.0f), 0, cm.M(36.0f), cm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = j6c.A6;
        m7c.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = j6c.c6;
        m7c.R(imageView3, j6c.c0(j6c.u0(i2, this.resourceProvider), 3, -1), null, m7c.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: agd
            public final /* synthetic */ bgd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                bgd bgdVar = this.b;
                switch (b3) {
                    case 0:
                        bgdVar.finishFragment();
                        break;
                    default:
                        int[] iArr = bgdVar.b;
                        ArrayList arrayList = bgdVar.d;
                        if (!bgdVar.y && arrayList.size() == iArr.length) {
                            boolean z = g31.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((igd) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                igd igdVar = (igd) arrayList.get(i4);
                                boolean equalsIgnoreCase = bgdVar.a[iArr[i4]].equalsIgnoreCase(igdVar.getWord());
                                if (!equalsIgnoreCase && igdVar.w) {
                                    cm.E3(igdVar);
                                }
                                igdVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                bgdVar.y = true;
                                bgdVar.g0();
                                cm.w1(bgdVar.fragmentView);
                                m6d m6dVar = bgdVar.c;
                                if (m6dVar != null) {
                                    m6dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        l4bVar.addView(this.f, zdf.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setAspectFit(true);
        xf0Var.getImageReceiver().d = cm.u0();
        l47.d0(cm.u0()).f2(xf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        xf0Var.getImageReceiver().M(1);
        linearLayout.addView(xf0Var, zdf.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        wz8.y(textView, i, this.resourceProvider, null, 2131742438);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        m7c.X(m, j6c.t6, this.resourceProvider);
        int[] iArr = this.b;
        le9.r(null, null, 2131742437, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, zdf.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, zdf.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((igd) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            igd igdVar = new igd(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                igdVar.setText((String) arrayList.get(i4));
            }
            igdVar.setOnTextChangedListener(new m6d(this, (byte) 16));
            igdVar.setOnNextListener(new xac(this, i4, igdVar, (byte) 9));
            linearLayout2.addView(igdVar, zdf.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(igdVar);
            i4++;
        }
        linearLayout.addView(new View(context), zdf.l(1.0f, -1, 0));
        f71 f71Var = new f71(this.resourceProvider, context, true);
        this.h = f71Var;
        f71Var.f();
        this.h.setText(on6.M0(2131742670, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: agd
            public final /* synthetic */ bgd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                bgd bgdVar = this.b;
                switch (b3) {
                    case 0:
                        bgdVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = bgdVar.b;
                        ArrayList arrayList3 = bgdVar.d;
                        if (!bgdVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = g31.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((igd) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                igd igdVar2 = (igd) arrayList3.get(i42);
                                boolean equalsIgnoreCase = bgdVar.a[iArr2[i42]].equalsIgnoreCase(igdVar2.getWord());
                                if (!equalsIgnoreCase && igdVar2.w) {
                                    cm.E3(igdVar2);
                                }
                                igdVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                bgdVar.y = true;
                                bgdVar.g0();
                                cm.w1(bgdVar.fragmentView);
                                m6d m6dVar = bgdVar.c;
                                if (m6dVar != null) {
                                    m6dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, zdf.t(-1, 48, 1, 0, 24, 0, 0));
        g0();
        return this.fragmentView;
    }

    public final void g0() {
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
            z2 &= !((igd) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        f71 f71Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        f71Var.setEnabled(z);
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
            scrollView.setPadding(i, cm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = cm.M(4.0f) + i;
            layoutParams.topMargin = cm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
