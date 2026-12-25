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
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g65 extends h01 {
    public static final Object W1 = new Object();
    public final int A1;
    public final int B1;
    public final d81 C1;
    public final View D1;
    public final int E1;
    public final int F1;
    public final qz4 G1;
    public final HashMap H1;
    public hp5 I1;
    public int J1;
    public int K1;
    public ValueAnimator L1;
    public final me M1;
    public final LinearLayout N1;
    public final bi6 O1;
    public final GradientDrawable P1;
    public int Q1;
    public float R1;
    public boolean S1;
    public boolean T1;
    public ValueAnimator U1;
    public boolean V1;
    public final byte k1;
    public final ArrayList l1;
    public final ArrayList m1;
    public final HashSet n1;
    public pr1 o1;
    public int p1;
    public String q1;
    public final HashSet r1;
    public final ew s1;
    public final i01 t1;
    public final TextView u1;
    public final TextView v1;
    public String w1;
    public boolean x1;
    public int y1;
    public final int z1;

    /* JADX WARN: Multi-variable type inference failed */
    public g65(Activity activity, int i, String str, String str2, HashSet hashSet, final cxc cxcVar, z6c z6cVar) {
        super(1, z6cVar, (Context) activity, true);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.n1 = hashSet2;
        this.p1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.r1 = new HashSet();
        this.w1 = "";
        this.x1 = false;
        this.y1 = 0;
        int M = cn.M(72.0f);
        this.E1 = M;
        this.F1 = cn.M(99.0f);
        this.H1 = new HashMap();
        this.Q1 = cn.M(72.0f);
        this.k1 = i;
        hashSet2.addAll(hashSet);
        int u0 = d7c.u0(d7c.A6, z6cVar);
        this.z1 = u0;
        int i2 = d7c.s6;
        int u02 = d7c.u0(i2, z6cVar);
        this.A1 = u02;
        int u03 = d7c.u0(d7c.X5, z6cVar);
        this.B1 = u03;
        this.w0 = false;
        this.x0 = false;
        this.R0 = true;
        F(u03);
        me meVar = new me((byte) 23, (Context) activity, (Object) this);
        this.M1 = meVar;
        LinearLayout m = pl4.m(activity, 1);
        this.N1 = m;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = d7c.b5;
        this.P1 = new GradientDrawable(orientation, new int[]{d7c.u0(i3, this.K0), d7c.u0(i3, this.K0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        textView2.setText(uo6.M0(2131745679, null));
        int M2 = cn.M(14.0f);
        int q1 = d7c.q1(0.06f, u0);
        int q12 = d7c.q1(0.12f, u0);
        textView2.setBackground(d7c.h0(M2, M2, M2, M2, q1, q12, q12));
        slf.a(textView2);
        final byte b = 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: v55
            public final /* synthetic */ g65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                cxc cxcVar2 = cxcVar;
                g65 g65Var = this.b;
                switch (b2) {
                    case 0:
                        g65Var.V1 = false;
                        g65Var.n1.clear();
                        g65Var.E0();
                        cxcVar2.a(new HashSet());
                        g65Var.dismiss();
                        break;
                    default:
                        cxcVar2.a(new HashSet(g65Var.n1));
                        g65Var.dismiss();
                        break;
                }
            }
        });
        frameLayout.addView(textView2, eff.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        m.addView(frameLayout, eff.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(d7c.Z(cn.M(20.0f), d7c.q1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(d7c.u0(i2, z6cVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, eff.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(d7c.u0(i2, z6cVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(d7c.u0(d7c.xi, z6cVar));
        editTextBoldCursor.setCursorSize(cn.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        frameLayout2.addView(editTextBoldCursor, eff.d(-1, -1.0f, v28.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        m.addView(frameLayout2, eff.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        ew ewVar = new ew(this, activity, z6cVar, (byte) 23);
        this.s1 = ewVar;
        bi6 bi6Var = new bi6();
        this.O1 = bi6Var;
        ewVar.setLayoutManager(bi6Var);
        ewVar.setClipToPadding(false);
        ewVar.setOverScrollMode(2);
        ewVar.setPadding(0, D0() + M, 0, cn.M(76.0f));
        byte b2 = 4;
        i01 i01Var = new i01(this, b2);
        this.t1 = i01Var;
        ewVar.setAdapter(i01Var);
        ewVar.setItemAnimator(new x55(this));
        ewVar.l(new zs2(this, (byte) 15));
        ewVar.setOnItemClickListener(new cp4(this, b2));
        meVar.addView(ewVar, eff.c(-1.0f, -1));
        meVar.addView(m, eff.e(-1, -2, 48));
        m.setTranslationY(this.Q1);
        if (i == 0) {
            qz4 qz4Var = new qz4(activity, this.a);
            this.G1 = qz4Var;
            qz4Var.setOverScrollMode(2);
            qz4Var.setVerticalFadingEdgeEnabled(true);
            qz4Var.setFadingEdgeLength(cn.M(12.0f));
            qz4Var.setDelegate(new w55((Object) this, (byte) 0));
            qz4Var.setTranslationY(cn.M(96.0f) + this.Q1);
            meVar.addView(qz4Var, eff.d(-1, 144.0f, 48, 1.0f, 0.0f, 1.0f, 0.0f));
        }
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(uo6.M0(2131747736, null));
        textView3.setVisibility(8);
        meVar.addView(textView3, eff.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.Q1);
        View view = new View(activity);
        this.D1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        meVar.addView(view, eff.e(-1, 84, 80));
        final byte b3 = 1;
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        this.C1 = d81Var;
        d81Var.i(uo6.M0(2131749600, null), false, true);
        d81Var.setOnClickListener(new View.OnClickListener(this) { // from class: v55
            public final /* synthetic */ g65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                cxc cxcVar2 = cxcVar;
                g65 g65Var = this.b;
                switch (b22) {
                    case 0:
                        g65Var.V1 = false;
                        g65Var.n1.clear();
                        g65Var.E0();
                        cxcVar2.a(new HashSet());
                        g65Var.dismiss();
                        break;
                    default:
                        cxcVar2.a(new HashSet(g65Var.n1));
                        g65Var.dismiss();
                        break;
                }
            }
        });
        meVar.addView(d81Var, eff.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        meVar.setTag(R.id.bulletin_delegate_tag, new k00(d81Var, (byte) 11));
        this.Q = meVar;
        H0(false);
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    public final void A0() {
        B0();
        this.v1.setVisibility((!this.m1.isEmpty() || this.l1.isEmpty()) ? 8 : 0);
        this.t1.f();
    }

    public final void B0() {
        int i;
        String str;
        ArrayList arrayList = this.m1;
        arrayList.clear();
        ArrayList arrayList2 = this.l1;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            c65 c65Var = (c65) obj;
            if (TextUtils.isEmpty(this.w1) || ((str = c65Var.b) != null && str.toLowerCase().contains(this.w1))) {
                arrayList.add(c65Var);
            }
        }
        if (!C0() || (i = this.y1) == 0) {
            return;
        }
        this.x1 = i == 1;
        Collections.sort(arrayList, new g21(this, (byte) 6));
    }

    public final boolean C0() {
        byte b = this.k1;
        return b == 0 || b == 1;
    }

    public final int D0() {
        return this.F1 + this.J1;
    }

    public final void E0() {
        ew ewVar;
        H0(true);
        J0();
        int i = 0;
        while (true) {
            ewVar = this.s1;
            if (i >= ewVar.getChildCount()) {
                break;
            }
            View childAt = ewVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if ((childAt instanceof d65) && U > 0) {
                int i2 = U - 1;
                ArrayList arrayList = this.m1;
                if (i2 < arrayList.size()) {
                    y55 y55Var = ((d65) childAt).a;
                    Long valueOf = Long.valueOf(((c65) arrayList.get(i2)).a);
                    HashSet hashSet = this.n1;
                    y55Var.a(hashSet.contains(valueOf) || (this.k1 == 0 && hashSet.isEmpty() && !this.V1), true);
                }
            }
            i++;
        }
        for (int i3 = 0; i3 < ewVar.getChildCount(); i3++) {
            View childAt2 = ewVar.getChildAt(i3);
            if (childAt2 instanceof e65) {
                ((e65) childAt2).a.a(z0(), true);
            }
        }
    }

    public final void F0(ArrayList arrayList) {
        ArrayList arrayList2 = this.l1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((c65) arrayList2.get(i)).j = i;
        }
        A0();
        J0();
        qz4 qz4Var = this.G1;
        if (qz4Var == null || this.s1.isLaidOut()) {
            return;
        }
        qz4Var.measure(k09.g(2.0f, cn.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(144.0f), TLObject.FLAG_30));
    }

    public final void G0(int i) {
        int U;
        int top;
        int i2 = i - this.J1;
        if (i2 == 0) {
            return;
        }
        int D0 = D0() + this.Q1;
        this.J1 = i;
        int D02 = D0() + this.E1;
        ew ewVar = this.s1;
        View childAt = ewVar.getChildAt(0);
        if (childAt == null) {
            top = 0;
            U = -1;
        } else {
            U = RecyclerView.U(childAt);
            top = childAt.getTop();
        }
        ewVar.setPadding(0, D02, 0, ewVar.getPaddingBottom());
        if (U != -1) {
            int i3 = U == 0 ? D0 - top : 1073741823;
            if (i3 > 0) {
                i2 = Math.min(0, i3 + i2);
            }
            this.O1.g1(U, (top + i2) - D02);
        }
        for (int i4 = 0; i4 < ewVar.getChildCount(); i4++) {
            if (ewVar.getChildAt(i4) instanceof b65) {
                ewVar.getChildAt(i4).forceLayout();
            }
        }
        this.v1.setTranslationY(this.Q1 + this.J1);
        this.M1.invalidate();
    }

    public final void H0(boolean z) {
        boolean isEmpty = this.n1.isEmpty();
        TextView textView = this.u1;
        textView.setEnabled(!isEmpty);
        textView.animate().cancel();
        if (z) {
            textView.animate().alpha(isEmpty ? 0.0f : 1.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(k93.h).start();
            return;
        }
        textView.setAlpha(isEmpty ? 0.0f : 1.0f);
        textView.setScaleX(!isEmpty ? 1.0f : 0.6f);
        textView.setScaleY(isEmpty ? 0.6f : 1.0f);
    }

    public final void I0() {
        int i;
        View view;
        int i2;
        ew ewVar = this.s1;
        int childCount = ewVar.getChildCount();
        int i3 = this.E1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = ewVar.getChildAt(i5);
                if (RecyclerView.U(view) == 0) {
                    break;
                } else {
                    i5++;
                }
            }
            if (view != null) {
                i4 = Math.max(0, Math.min(i3, view.getTop() - D0()));
                i2 = ewVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float y = jz6.y(i4 - i3, cn.M(14.0f), 1.0f, 0.0f);
        if (i == this.Q1 && y == this.R1) {
            return;
        }
        this.Q1 = i;
        this.R1 = y;
        this.N1.setTranslationY(i);
        this.v1.setTranslationY(this.J1 + i);
        qz4 qz4Var = this.G1;
        if (qz4Var != null) {
            qz4Var.setTranslationY(cn.M(96.0f) + i);
        }
        this.M1.invalidate();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    public final void J0() {
        qz4 qz4Var = this.G1;
        if (qz4Var != null) {
            HashSet hashSet = this.n1;
            boolean isEmpty = hashSet.isEmpty();
            HashMap hashMap = this.H1;
            if (isEmpty) {
                if (hashMap.isEmpty()) {
                    return;
                }
                hashMap.clear();
                this.I1 = null;
                qz4Var.b();
                return;
            }
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Long l = (Long) obj;
                if (!hashSet.contains(l)) {
                    hp5 hp5Var = (hp5) hashMap.remove(l);
                    if (this.I1 == hp5Var) {
                        this.I1 = null;
                    }
                    qz4Var.c(hp5Var);
                }
            }
            ArrayList arrayList2 = this.l1;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                c65 c65Var = (c65) obj2;
                if (c65Var.d != null && hashSet.contains(Long.valueOf(c65Var.a)) && !hashMap.containsKey(Long.valueOf(c65Var.a))) {
                    hp5 hp5Var2 = new hp5(getContext(), c65Var.d, null, false, this.K0);
                    hp5Var2.setOnClickListener(new vk3(this, (byte) 27));
                    hashMap.put(Long.valueOf(c65Var.a), hp5Var2);
                    qz4Var.a(hp5Var2);
                }
            }
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        me meVar = this.M1;
        if (meVar != null) {
            meVar.setTag(R.id.bulletin_delegate_tag, null);
        }
        super.dismiss();
    }

    @Override // h01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(new rs5(this, (byte) 3));
    }

    public final boolean z0() {
        HashSet hashSet = this.n1;
        byte b = this.k1;
        if (b == 0) {
            return b == 0 && hashSet.isEmpty() && !this.V1;
        }
        ArrayList arrayList = this.m1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!hashSet.contains(Long.valueOf(((c65) obj).a))) {
                }
            }
            return true;
        }
        return false;
    }
}
