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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pid extends e {
    public final String[] a;
    public final int[] b;
    public final g8d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public f81 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public pid(ArrayList arrayList, g8d g8dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            wo6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = g8dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = yz6.e(i2, i2, 1, arrayList2)) {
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
        i6b i6bVar = new i6b(context, null);
        i6bVar.setDelegate(new ty0(this, (byte) 3));
        n9c.h(l8c.X5, this.resourceProvider, i6bVar);
        this.fragmentView = i6bVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, cn.M(96.0f), 0, 0);
        i6bVar.addView(this.e, mgf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = l8c.A6;
        n9c.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = l8c.c6;
        n9c.R(imageView3, l8c.d0(l8c.u0(i2, this.resourceProvider), 3, -1), null, n9c.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: oid
            public final /* synthetic */ pid b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pid pidVar = this.b;
                switch (b3) {
                    case 0:
                        pidVar.finishFragment();
                        break;
                    default:
                        int[] iArr = pidVar.b;
                        ArrayList arrayList = pidVar.d;
                        if (!pidVar.y && arrayList.size() == iArr.length) {
                            boolean z = g41.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((wid) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                wid widVar = (wid) arrayList.get(i4);
                                boolean equalsIgnoreCase = pidVar.a[iArr[i4]].equalsIgnoreCase(widVar.getWord());
                                if (!equalsIgnoreCase && widVar.w) {
                                    cn.F3(widVar);
                                }
                                widVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                pidVar.y = true;
                                pidVar.g0();
                                cn.x1(pidVar.fragmentView);
                                g8d g8dVar = pidVar.c;
                                if (g8dVar != null) {
                                    g8dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        i6bVar.addView(this.f, mgf.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setAspectFit(true);
        yg0Var.getImageReceiver().d = cn.u0();
        x57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        yg0Var.getImageReceiver().M(1);
        linearLayout.addView(yg0Var, mgf.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        j19.y(textView, i, this.resourceProvider, null, 2131742362);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        n9c.X(l, l8c.t6, this.resourceProvider);
        int[] iArr = this.b;
        dg9.r(null, null, 2131742361, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, l);
        linearLayout.addView(l, mgf.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, mgf.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((wid) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            wid widVar = new wid(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                widVar.setText((String) arrayList.get(i4));
            }
            widVar.setOnTextChangedListener(new g8d(this, (byte) 19));
            widVar.setOnNextListener(new fec(this, i4, widVar, (byte) 9));
            linearLayout2.addView(widVar, mgf.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(widVar);
            i4++;
        }
        linearLayout.addView(new View(context), mgf.l(1.0f, -1, 0));
        f81 f81Var = new f81(this.resourceProvider, context, true);
        this.h = f81Var;
        f81Var.f();
        this.h.setText(xo6.M0(2131742594, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: oid
            public final /* synthetic */ pid b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                pid pidVar = this.b;
                switch (b3) {
                    case 0:
                        pidVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = pidVar.b;
                        ArrayList arrayList3 = pidVar.d;
                        if (!pidVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = g41.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((wid) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                wid widVar2 = (wid) arrayList3.get(i42);
                                boolean equalsIgnoreCase = pidVar.a[iArr2[i42]].equalsIgnoreCase(widVar2.getWord());
                                if (!equalsIgnoreCase && widVar2.w) {
                                    cn.F3(widVar2);
                                }
                                widVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                pidVar.y = true;
                                pidVar.g0();
                                cn.x1(pidVar.fragmentView);
                                g8d g8dVar = pidVar.c;
                                if (g8dVar != null) {
                                    g8dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, mgf.t(-1, 48, 1, 0, 24, 0, 0));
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
            z2 &= !((wid) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        f81 f81Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        f81Var.setEnabled(z);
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
            scrollView.setPadding(i, cn.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = cn.M(4.0f) + i;
            layoutParams.topMargin = cn.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
