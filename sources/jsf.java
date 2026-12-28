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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jsf extends e {
    public final String[] a;
    public final int[] b;
    public final ehf c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public v61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public jsf(ArrayList arrayList, ehf ehfVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            ji6.l("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = ehfVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = ss6.g(i2, i2, 1, arrayList2)) {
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
        zua zuaVar = new zua(context, null);
        zuaVar.setDelegate(new ox0(this, (byte) 3));
        cke.h(aje.X5, this.resourceProvider, zuaVar);
        this.fragmentView = zuaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, nm.M(96.0f), 0, 0);
        zuaVar.addView(this.e, nqh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = aje.A6;
        cke.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = aje.c6;
        cke.R(imageView3, aje.d0(aje.u0(i2, this.resourceProvider), 3, -1), null, cke.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: isf
            public final /* synthetic */ jsf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                jsf jsfVar = this.b;
                switch (b3) {
                    case 0:
                        jsfVar.finishFragment();
                        break;
                    default:
                        int[] iArr = jsfVar.b;
                        ArrayList arrayList = jsfVar.d;
                        if (!jsfVar.y && arrayList.size() == iArr.length) {
                            boolean z = y21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((psf) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                psf psfVar = (psf) arrayList.get(i4);
                                boolean equalsIgnoreCase = jsfVar.a[iArr[i4]].equalsIgnoreCase(psfVar.getWord());
                                if (!equalsIgnoreCase && psfVar.w) {
                                    nm.G3(psfVar);
                                }
                                psfVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                jsfVar.y = true;
                                jsfVar.h0();
                                nm.x1(jsfVar.fragmentView);
                                ehf ehfVar = jsfVar.c;
                                if (ehfVar != null) {
                                    ehfVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        zuaVar.addView(this.f, nqh.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setAspectFit(true);
        cg0Var.getImageReceiver().d = nm.u0();
        sy6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        cg0Var.getImageReceiver().M(1);
        linearLayout.addView(cg0Var, nqh.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        vs8.y(textView, i, this.resourceProvider, null, 2131742365);
        TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        cke.X(l, aje.t6, this.resourceProvider);
        int[] iArr = this.b;
        g59.q(null, null, 2131742364, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, l);
        linearLayout.addView(l, nqh.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, nqh.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((psf) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            psf psfVar = new psf(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                psfVar.setText((String) arrayList.get(i4));
            }
            psfVar.setOnTextChangedListener(new ehf(this, (byte) 23));
            psfVar.setOnNextListener(new ame(this, i4, psfVar, (byte) 11));
            linearLayout2.addView(psfVar, nqh.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(psfVar);
            i4++;
        }
        linearLayout.addView(new View(context), nqh.l(1.0f, -1, 0));
        v61 v61Var = new v61(this.resourceProvider, context, true);
        this.h = v61Var;
        v61Var.f();
        this.h.setText(ki6.M0(2131742597, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: isf
            public final /* synthetic */ jsf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                jsf jsfVar = this.b;
                switch (b3) {
                    case 0:
                        jsfVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = jsfVar.b;
                        ArrayList arrayList3 = jsfVar.d;
                        if (!jsfVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = y21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((psf) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                psf psfVar2 = (psf) arrayList3.get(i42);
                                boolean equalsIgnoreCase = jsfVar.a[iArr2[i42]].equalsIgnoreCase(psfVar2.getWord());
                                if (!equalsIgnoreCase && psfVar2.w) {
                                    nm.G3(psfVar2);
                                }
                                psfVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                jsfVar.y = true;
                                jsfVar.h0();
                                nm.x1(jsfVar.fragmentView);
                                ehf ehfVar = jsfVar.c;
                                if (ehfVar != null) {
                                    ehfVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, nqh.t(-1, 48, 1, 0, 24, 0, 0));
        h0();
        return this.fragmentView;
    }

    public final void h0() {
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
            z2 &= !((psf) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        v61 v61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        v61Var.setEnabled(z);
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
            scrollView.setPadding(i, nm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = nm.M(4.0f) + i;
            layoutParams.topMargin = nm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
