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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class k0d extends e {
    public final String[] a;
    public final int[] b;
    public final lpc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public o51 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public k0d(ArrayList arrayList, lpc lpcVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            te6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = lpcVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = nf4.g(i2, i2, 1, arrayList2)) {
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
            z2 &= !((q0d) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        o51 o51Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        o51Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        wra wraVar = new wra(context, null);
        wraVar.setDelegate(new jw0(this, (byte) 3));
        cub.h(etb.d6, this.resourceProvider, wraVar);
        this.fragmentView = wraVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, gl.M(96.0f), 0, 0);
        wraVar.addView(this.e, vxe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = etb.G6;
        cub.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = etb.i6;
        cub.R(imageView3, etb.f0(etb.v0(i2, this.resourceProvider), 3, -1), null, cub.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: j0d
            public final /* synthetic */ k0d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                k0d k0dVar = this.b;
                switch (b3) {
                    case 0:
                        k0dVar.finishFragment();
                        break;
                    default:
                        int[] iArr = k0dVar.b;
                        ArrayList arrayList = k0dVar.d;
                        if (!k0dVar.y && arrayList.size() == iArr.length) {
                            boolean z = r11.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((q0d) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                q0d q0dVar = (q0d) arrayList.get(i4);
                                boolean equalsIgnoreCase = k0dVar.a[iArr[i4]].equalsIgnoreCase(q0dVar.getWord());
                                if (!equalsIgnoreCase && q0dVar.w) {
                                    gl.C3(q0dVar);
                                }
                                q0dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                k0dVar.y = true;
                                k0dVar.Z();
                                gl.u1(k0dVar.fragmentView);
                                lpc lpcVar = k0dVar.c;
                                if (lpcVar != null) {
                                    lpcVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        wraVar.addView(this.f, vxe.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.setAspectFit(true);
        ne0Var.getImageReceiver().d = gl.u0();
        nv6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        ne0Var.getImageReceiver().N(1);
        linearLayout.addView(ne0Var, vxe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        zo8.x(textView, i, this.resourceProvider, null, 2131742564);
        TextView m = zo8.m(linearLayout, textView, vxe.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        cub.X(m, etb.z6, this.resourceProvider);
        int[] iArr = this.b;
        nm9.q(null, null, 2131742563, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, vxe.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, vxe.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((q0d) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            q0d q0dVar = new q0d(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                q0dVar.setText((String) arrayList.get(i4));
            }
            q0dVar.setOnTextChangedListener(new lpc(this, (byte) 23));
            q0dVar.setOnNextListener(new ogc(this, i4, q0dVar, (byte) 5));
            linearLayout2.addView(q0dVar, vxe.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(q0dVar);
            i4++;
        }
        linearLayout.addView(new View(context), vxe.l(1.0f, -1, 0));
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.h = o51Var;
        o51Var.f();
        this.h.setText(ue6.M0(2131742792, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: j0d
            public final /* synthetic */ k0d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                k0d k0dVar = this.b;
                switch (b3) {
                    case 0:
                        k0dVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = k0dVar.b;
                        ArrayList arrayList3 = k0dVar.d;
                        if (!k0dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = r11.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((q0d) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                q0d q0dVar2 = (q0d) arrayList3.get(i42);
                                boolean equalsIgnoreCase = k0dVar.a[iArr2[i42]].equalsIgnoreCase(q0dVar2.getWord());
                                if (!equalsIgnoreCase && q0dVar2.w) {
                                    gl.C3(q0dVar2);
                                }
                                q0dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                k0dVar.y = true;
                                k0dVar.Z();
                                gl.u1(k0dVar.fragmentView);
                                lpc lpcVar = k0dVar.c;
                                if (lpcVar != null) {
                                    lpcVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, vxe.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, gl.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = gl.M(4.0f) + i;
            layoutParams.topMargin = gl.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
