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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class m3d extends e {
    public final String[] a;
    public final int[] b;
    public final jnc c;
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

    public m3d(ArrayList arrayList, jnc jncVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            ih6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = jncVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = ah4.g(i2, i2, 1, arrayList2)) {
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
            z2 &= !((t3d) obj).getWord().isEmpty();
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
        bva bvaVar = new bva(context, null);
        bvaVar.setDelegate(new gx0(this, (byte) 3));
        hxb.h(jwb.d6, this.resourceProvider, bvaVar);
        this.fragmentView = bvaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, am.M(96.0f), 0, 0);
        bvaVar.addView(this.e, b1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(am.M(36.0f), 0, am.M(36.0f), am.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = jwb.G6;
        hxb.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = jwb.i6;
        hxb.R(imageView3, jwb.f0(jwb.w0(i2, this.resourceProvider), 3, -1), null, hxb.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: l3d
            public final /* synthetic */ m3d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                m3d m3dVar = this.b;
                switch (b3) {
                    case 0:
                        m3dVar.finishFragment();
                        break;
                    default:
                        int[] iArr = m3dVar.b;
                        ArrayList arrayList = m3dVar.d;
                        if (!m3dVar.y && arrayList.size() == iArr.length) {
                            boolean z = o21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((t3d) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                t3d t3dVar = (t3d) arrayList.get(i4);
                                boolean equalsIgnoreCase = m3dVar.a[iArr[i4]].equalsIgnoreCase(t3dVar.getWord());
                                if (!equalsIgnoreCase && t3dVar.w) {
                                    am.E3(t3dVar);
                                }
                                t3dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                m3dVar.y = true;
                                m3dVar.a0();
                                am.w1(m3dVar.fragmentView);
                                jnc jncVar = m3dVar.c;
                                if (jncVar != null) {
                                    jncVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        bvaVar.addView(this.f, b1f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setAspectFit(true);
        lf0Var.getImageReceiver().d = am.u0();
        rx6.d0(am.u0()).f2(lf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        lf0Var.getImageReceiver().N(1);
        linearLayout.addView(lf0Var, b1f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(1);
        zr8.x(textView, i, this.resourceProvider, null, 2131742496);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        hxb.X(m, jwb.z6, this.resourceProvider);
        int[] iArr = this.b;
        gp9.r(null, null, 2131742495, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, b1f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, b1f.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((t3d) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            t3d t3dVar = new t3d(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                t3dVar.setText((String) arrayList.get(i4));
            }
            t3dVar.setOnTextChangedListener(new j2d(this, (byte) 1));
            t3dVar.setOnNextListener(new o1c(this, i4, t3dVar, (byte) 7));
            linearLayout2.addView(t3dVar, b1f.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(t3dVar);
            i4++;
        }
        linearLayout.addView(new View(context), b1f.l(1.0f, -1, 0));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.h = l61Var;
        l61Var.f();
        this.h.setText(jh6.M0(2131742724, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: l3d
            public final /* synthetic */ m3d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                m3d m3dVar = this.b;
                switch (b3) {
                    case 0:
                        m3dVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = m3dVar.b;
                        ArrayList arrayList3 = m3dVar.d;
                        if (!m3dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = o21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((t3d) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                t3d t3dVar2 = (t3d) arrayList3.get(i42);
                                boolean equalsIgnoreCase = m3dVar.a[iArr2[i42]].equalsIgnoreCase(t3dVar2.getWord());
                                if (!equalsIgnoreCase && t3dVar2.w) {
                                    am.E3(t3dVar2);
                                }
                                t3dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                m3dVar.y = true;
                                m3dVar.a0();
                                am.w1(m3dVar.fragmentView);
                                jnc jncVar = m3dVar.c;
                                if (jncVar != null) {
                                    jncVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, b1f.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, am.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = am.M(4.0f) + i;
            layoutParams.topMargin = am.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
