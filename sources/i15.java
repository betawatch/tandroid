// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class i15 extends ry0 {
    public static final Object N1 = new Object();
    public final l61 A1;
    public final View B1;
    public final int C1;
    public final int D1;
    public final kd E1;
    public final LinearLayout F1;
    public final cc6 G1;
    public final GradientDrawable H1;
    public int I1;
    public float J1;
    public boolean K1;
    public boolean L1;
    public ValueAnimator M1;
    public final byte h1;
    public final ArrayList i1;
    public final ArrayList j1;
    public final HashSet k1;
    public up1 l1;
    public boolean m1;
    public int n1;
    public String o1;
    public final HashSet p1;
    public final cv q1;
    public final sy0 r1;
    public final TextView s1;
    public final TextView t1;
    public String u1;
    public boolean v1;
    public int w1;
    public final int x1;
    public final int y1;
    public final int z1;

    /* JADX WARN: Multi-variable type inference failed */
    public i15(Activity activity, int i, String str, String str2, HashSet hashSet, final cqc cqcVar, k0c k0cVar) {
        super(1, k0cVar, (Context) activity, true);
        this.i1 = new ArrayList();
        this.j1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.k1 = hashSet2;
        this.n1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.p1 = new HashSet();
        this.u1 = "";
        this.v1 = false;
        this.w1 = 0;
        int M = bm.M(72.0f);
        this.C1 = M;
        int M2 = bm.M(99.0f);
        this.D1 = M2;
        this.I1 = bm.M(72.0f);
        this.h1 = i;
        hashSet2.addAll(hashSet);
        int u0 = p0c.u0(p0c.A6, k0cVar);
        this.x1 = u0;
        int i2 = p0c.s6;
        int u02 = p0c.u0(i2, k0cVar);
        this.y1 = u02;
        int u03 = p0c.u0(p0c.X5, k0cVar);
        this.z1 = u03;
        this.t0 = false;
        this.u0 = false;
        this.O0 = true;
        G(u03);
        kd kdVar = new kd((byte) 23, activity, this);
        this.E1 = kdVar;
        LinearLayout k = xu2.k(activity, 1);
        this.F1 = k;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = p0c.b5;
        this.H1 = new GradientDrawable(orientation, new int[]{p0c.u0(i3, this.H0), p0c.u0(i3, this.H0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, o6f.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.s1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        textView2.setText(wi6.M0(2131745707, null));
        int M3 = bm.M(14.0f);
        int p1 = p0c.p1(0.06f, u0);
        int p12 = p0c.p1(0.12f, u0);
        textView2.setBackground(p0c.h0(M3, M3, M3, M3, p1, p12, p12));
        cdf.a(textView2);
        final byte b = 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: w05
            public final /* synthetic */ i15 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                cqc cqcVar2 = cqcVar;
                i15 i15Var = this.b;
                switch (b2) {
                    case 0:
                        i15Var.k1.clear();
                        i15Var.D0();
                        cqcVar2.a(new HashSet());
                        i15Var.dismiss();
                        break;
                    default:
                        cqcVar2.a(new HashSet(i15Var.k1));
                        i15Var.dismiss();
                        break;
                }
            }
        });
        frameLayout.addView(textView2, o6f.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        k.addView(frameLayout, o6f.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(p0c.Z(bm.M(20.0f), p0c.p1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(p0c.u0(i2, k0cVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, o6f.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(p0c.u0(i2, k0cVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(p0c.u0(p0c.xi, k0cVar));
        editTextBoldCursor.setCursorSize(bm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 24));
        frameLayout2.addView(editTextBoldCursor, o6f.d(-1, -1.0f, xw7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        k.addView(frameLayout2, o6f.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        cv cvVar = new cv(this, activity, k0cVar, (byte) 23);
        this.q1 = cvVar;
        cc6 cc6Var = new cc6();
        this.G1 = cc6Var;
        cvVar.setLayoutManager(cc6Var);
        cvVar.setClipToPadding(false);
        cvVar.setOverScrollMode(2);
        cvVar.setPadding(0, M + M2, 0, bm.M(76.0f));
        sy0 sy0Var = new sy0(this, (byte) 4);
        this.r1 = sy0Var;
        cvVar.setAdapter(sy0Var);
        cvVar.setItemAnimator(new z05(this));
        cvVar.l(new zq2(this, (byte) 14));
        cvVar.setOnItemClickListener(new wk4(this, (byte) 3));
        kdVar.addView(cvVar, o6f.c(-1.0f, -1));
        kdVar.addView(k, o6f.e(-1, -2, 48));
        k.setTranslationY(this.I1);
        TextView textView3 = new TextView(activity);
        this.t1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(wi6.M0(2131747764, null));
        textView3.setVisibility(8);
        kdVar.addView(textView3, o6f.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.I1);
        View view = new View(activity);
        this.B1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        kdVar.addView(view, o6f.e(-1, 84, 80));
        final byte b2 = 1;
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        this.A1 = l61Var;
        l61Var.i(wi6.M0(2131749634, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: w05
            public final /* synthetic */ i15 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                cqc cqcVar2 = cqcVar;
                i15 i15Var = this.b;
                switch (b22) {
                    case 0:
                        i15Var.k1.clear();
                        i15Var.D0();
                        cqcVar2.a(new HashSet());
                        i15Var.dismiss();
                        break;
                    default:
                        cqcVar2.a(new HashSet(i15Var.k1));
                        i15Var.dismiss();
                        break;
                }
            }
        });
        kdVar.addView(l61Var, o6f.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        kdVar.setTag(R.id.bulletin_delegate_tag, new dz(l61Var, (byte) 11));
        this.N = kdVar;
        F0(false);
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final void A0() {
        B0();
        this.t1.setVisibility((!this.j1.isEmpty() || this.i1.isEmpty()) ? 8 : 0);
        this.r1.f();
    }

    public final void B0() {
        int i;
        String str;
        ArrayList arrayList = this.j1;
        arrayList.clear();
        ArrayList arrayList2 = this.i1;
        int size = arrayList2.size();
        final byte b = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            e15 e15Var = (e15) obj;
            if (TextUtils.isEmpty(this.u1) || ((str = e15Var.b) != null && str.toLowerCase().contains(this.u1))) {
                arrayList.add(e15Var);
            }
        }
        final byte b2 = 1;
        if (C0() && (i = this.w1) != 0) {
            this.v1 = i == 1;
            Collections.sort(arrayList, new Comparator(this) { // from class: x05
                public final /* synthetic */ i15 b;

                {
                    this.b = this;
                }

                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    byte b3 = b;
                    i15 i15Var = this.b;
                    e15 e15Var2 = (e15) obj2;
                    e15 e15Var3 = (e15) obj3;
                    switch (b3) {
                        case 0:
                            double d = e15Var2.h;
                            boolean z = d >= 0.0d;
                            double d2 = e15Var3.h;
                            return z != (d2 >= 0.0d) ? z ? -1 : 1 : !z ? Integer.compare(e15Var2.i, e15Var3.i) : i15Var.v1 ? Double.compare(d2, d) : Double.compare(d, d2);
                        default:
                            HashSet hashSet = i15Var.k1;
                            return Boolean.compare(hashSet.contains(Long.valueOf(e15Var3.a)), hashSet.contains(Long.valueOf(e15Var2.a)));
                    }
                }
            });
        }
        Collections.sort(arrayList, new Comparator(this) { // from class: x05
            public final /* synthetic */ i15 b;

            {
                this.b = this;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                byte b3 = b2;
                i15 i15Var = this.b;
                e15 e15Var2 = (e15) obj2;
                e15 e15Var3 = (e15) obj3;
                switch (b3) {
                    case 0:
                        double d = e15Var2.h;
                        boolean z = d >= 0.0d;
                        double d2 = e15Var3.h;
                        return z != (d2 >= 0.0d) ? z ? -1 : 1 : !z ? Integer.compare(e15Var2.i, e15Var3.i) : i15Var.v1 ? Double.compare(d2, d) : Double.compare(d, d2);
                    default:
                        HashSet hashSet = i15Var.k1;
                        return Boolean.compare(hashSet.contains(Long.valueOf(e15Var3.a)), hashSet.contains(Long.valueOf(e15Var2.a)));
                }
            }
        });
    }

    public final boolean C0() {
        byte b = this.h1;
        return b == 0 || b == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D0() {
        F0(true);
        this.m1 = true;
        G0();
        y05 y05Var = new y05(this, 0 == true ? 1 : 0);
        cv cvVar = this.q1;
        cvVar.post(y05Var);
        for (int i = 0; i < cvVar.getChildCount(); i++) {
            View childAt = cvVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if ((childAt instanceof f15) && U > 0) {
                int i2 = U - 1;
                ArrayList arrayList = this.j1;
                if (i2 < arrayList.size()) {
                    ((f15) childAt).a.a(this.k1.contains(Long.valueOf(((e15) arrayList.get(i2)).a)), true);
                }
            }
        }
        for (int i3 = 0; i3 < cvVar.getChildCount(); i3++) {
            View childAt2 = cvVar.getChildAt(i3);
            if (childAt2 instanceof g15) {
                ((g15) childAt2).a.a(z0(), true);
            }
        }
    }

    public final void E0(ArrayList arrayList) {
        ArrayList arrayList2 = this.i1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((e15) arrayList2.get(i)).i = i;
        }
        A0();
    }

    public final void F0(boolean z) {
        boolean isEmpty = this.k1.isEmpty();
        TextView textView = this.s1;
        textView.setEnabled(!isEmpty);
        textView.animate().cancel();
        if (z) {
            textView.animate().alpha(isEmpty ? 0.0f : 1.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(a73.h).start();
            return;
        }
        textView.setAlpha(isEmpty ? 0.0f : 1.0f);
        textView.setScaleX(!isEmpty ? 1.0f : 0.6f);
        textView.setScaleY(isEmpty ? 0.6f : 1.0f);
    }

    public final void G0() {
        ArrayList arrayList = this.j1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Long.valueOf(((e15) obj).a));
        }
        B0();
        if (arrayList2.isEmpty() != arrayList.isEmpty()) {
            this.r1.f();
        } else {
            kw7.a(new u62(this, arrayList2, (byte) 3), true).b(new zd3(this));
        }
    }

    public final void H0() {
        int i;
        View view;
        int i2;
        cv cvVar = this.q1;
        int childCount = cvVar.getChildCount();
        int i3 = this.C1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = cvVar.getChildAt(i5);
                if (RecyclerView.U(view) == 0) {
                    break;
                } else {
                    i5++;
                }
            }
            if (view != null) {
                i4 = Math.max(0, Math.min(i3, view.getTop() - this.D1));
                i2 = cvVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float d = j47.d(i4 - i3, bm.M(14.0f), 1.0f, 0.0f);
        if (i == this.I1 && d == this.J1) {
            return;
        }
        this.I1 = i;
        this.J1 = d;
        float f = i;
        this.F1.setTranslationY(f);
        this.t1.setTranslationY(f);
        this.E1.invalidate();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        kd kdVar = this.E1;
        if (kdVar != null) {
            kdVar.setTag(R.id.bulletin_delegate_tag, null);
        }
        super.dismiss();
    }

    @Override // ry0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(new hn5(this, (byte) 3));
    }

    public final boolean z0() {
        ArrayList arrayList = this.j1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!this.k1.contains(Long.valueOf(((e15) obj).a))) {
                return false;
            }
        }
        return true;
    }
}
