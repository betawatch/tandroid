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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sx4 extends ny0 {
    public static final /* synthetic */ int U1 = 0;
    public final e61 A1;
    public final View B1;
    public final int C1;
    public final int D1;
    public final fr4 E1;
    public final HashMap F1;
    public we5 G1;
    public int H1;
    public int I1;
    public ValueAnimator J1;
    public final ke K1;
    public final LinearLayout L1;
    public final h66 M1;
    public final GradientDrawable N1;
    public int O1;
    public float P1;
    public boolean Q1;
    public boolean R1;
    public ValueAnimator S1;
    public boolean T1;
    public final byte k1;
    public final ArrayList l1;
    public final ArrayList m1;
    public final HashSet n1;
    public int o1;
    public String p1;
    public final pv q1;
    public final xc r1;
    public final TextView s1;
    public final TextView t1;
    public String u1;
    public boolean v1;
    public int w1;
    public final int x1;
    public final int y1;
    public final int z1;

    /* JADX WARN: Multi-variable type inference failed */
    public sx4(Activity activity, int i, String str, String str2, HashSet hashSet, final xjf xjfVar, ave aveVar) {
        super(1, aveVar, (Context) activity, true);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.n1 = hashSet2;
        this.o1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.u1 = "";
        this.v1 = false;
        this.w1 = 0;
        int M = pm.M(72.0f);
        this.C1 = M;
        this.D1 = pm.M(99.0f);
        this.F1 = new HashMap();
        this.O1 = pm.M(72.0f);
        this.k1 = i;
        hashSet2.addAll(hashSet);
        int u0 = eve.u0(eve.A6, aveVar);
        this.x1 = u0;
        int i2 = eve.s6;
        int u02 = eve.u0(i2, aveVar);
        this.y1 = u02;
        int u03 = eve.u0(eve.X5, aveVar);
        this.z1 = u03;
        this.w0 = false;
        this.x0 = false;
        this.R0 = true;
        E(u03);
        ke keVar = new ke((byte) 24, activity, this);
        this.K1 = keVar;
        LinearLayout n = vd4.n(activity, 1);
        this.L1 = n;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = eve.b5;
        this.N1 = new GradientDrawable(orientation, new int[]{eve.u0(i3, this.K0), eve.u0(i3, this.K0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, f2i.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.s1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        textView2.setText(md6.M0(2131745646, null));
        int M2 = pm.M(14.0f);
        int q1 = eve.q1(0.06f, u0);
        int q12 = eve.q1(0.12f, u0);
        textView2.setBackground(eve.h0(M2, M2, M2, M2, q1, q12, q12));
        bai.a(textView2);
        final byte b = 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: hx4
            public final /* synthetic */ sx4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                xjf xjfVar2 = xjfVar;
                sx4 sx4Var = this.b;
                switch (b2) {
                    case 0:
                        sx4Var.T1 = false;
                        sx4Var.n1.clear();
                        sx4Var.C0();
                        xjfVar2.a(new HashSet());
                        sx4Var.dismiss();
                        break;
                    default:
                        xjfVar2.a(new HashSet(sx4Var.n1));
                        sx4Var.dismiss();
                        break;
                }
            }
        });
        frameLayout.addView(textView2, f2i.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        n.addView(frameLayout, f2i.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(eve.Z(pm.M(20.0f), eve.q1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(eve.u0(i2, aveVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, f2i.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(eve.u0(i2, aveVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(eve.u0(eve.xi, aveVar));
        editTextBoldCursor.setCursorSize(pm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new jx4(this, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, f2i.d(-1, -1.0f, jq7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        n.addView(frameLayout2, f2i.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        pv pvVar = new pv(this, activity, aveVar, (byte) 23);
        this.q1 = pvVar;
        h66 h66Var = new h66();
        this.M1 = h66Var;
        pvVar.setLayoutManager(h66Var);
        pvVar.setClipToPadding(false);
        pvVar.setOverScrollMode(2);
        pvVar.setPadding(0, B0() + M, 0, pm.M(76.0f));
        xc xcVar = new xc(this, (byte) 13);
        this.r1 = xcVar;
        pvVar.setAdapter(xcVar);
        pvVar.setItemAnimator(new kx4(this));
        pvVar.l(new un2(this, (byte) 16));
        pvVar.setOnItemClickListener(new ah4(this, (byte) 4));
        keVar.addView(pvVar, f2i.c(-1.0f, -1));
        keVar.addView(n, f2i.e(-1, -2, 48));
        n.setTranslationY(this.O1);
        if (i == 0) {
            fr4 fr4Var = new fr4(activity, this.a);
            this.E1 = fr4Var;
            fr4Var.setOverScrollMode(2);
            fr4Var.setVerticalFadingEdgeEnabled(true);
            fr4Var.setFadingEdgeLength(pm.M(12.0f));
            fr4Var.setDelegate(new ix4((Object) this, (byte) 0));
            fr4Var.setTranslationY(pm.M(96.0f) + this.O1);
            keVar.addView(fr4Var, f2i.d(-1, 144.0f, 48, 1.0f, 0.0f, 1.0f, 0.0f));
        }
        TextView textView3 = new TextView(activity);
        this.t1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(md6.M0(2131747703, null));
        textView3.setVisibility(8);
        keVar.addView(textView3, f2i.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.O1);
        View view = new View(activity);
        this.B1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        keVar.addView(view, f2i.e(-1, 84, 80));
        final byte b2 = 1;
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        this.A1 = e61Var;
        e61Var.i(md6.M0(2131749600, null), false, true);
        e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: hx4
            public final /* synthetic */ sx4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                xjf xjfVar2 = xjfVar;
                sx4 sx4Var = this.b;
                switch (b22) {
                    case 0:
                        sx4Var.T1 = false;
                        sx4Var.n1.clear();
                        sx4Var.C0();
                        xjfVar2.a(new HashSet());
                        sx4Var.dismiss();
                        break;
                    default:
                        xjfVar2.a(new HashSet(sx4Var.n1));
                        sx4Var.dismiss();
                        break;
                }
            }
        });
        keVar.addView(e61Var, f2i.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        keVar.setTag(R.id.bulletin_delegate_tag, new oz(e61Var, (byte) 11));
        this.Q = keVar;
        F0(false);
    }

    public final void A0() {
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
            px4 px4Var = (px4) obj;
            if (TextUtils.isEmpty(this.u1) || ((str = px4Var.b) != null && str.toLowerCase().contains(this.u1))) {
                arrayList.add(px4Var);
            }
        }
        if (this.k1 == 0 && (i = this.w1) != 0) {
            this.v1 = i == 1;
            Collections.sort(arrayList, new l01(this, (byte) 6));
        }
        this.t1.setVisibility((!arrayList.isEmpty() || arrayList2.isEmpty()) ? 8 : 0);
        this.r1.f();
    }

    public final int B0() {
        return this.D1 + this.H1;
    }

    public final void C0() {
        pv pvVar;
        F0(true);
        H0();
        int i = 0;
        while (true) {
            pvVar = this.q1;
            if (i >= pvVar.getChildCount()) {
                break;
            }
            View childAt = pvVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if ((childAt instanceof qx4) && U > 0) {
                int i2 = U - 1;
                ArrayList arrayList = this.m1;
                if (i2 < arrayList.size()) {
                    lx4 lx4Var = ((qx4) childAt).a;
                    Long valueOf = Long.valueOf(((px4) arrayList.get(i2)).a);
                    HashSet hashSet = this.n1;
                    lx4Var.a(hashSet.contains(valueOf) || (this.k1 == 0 && hashSet.isEmpty() && !this.T1), true);
                }
            }
            i++;
        }
        for (int i3 = 0; i3 < pvVar.getChildCount(); i3++) {
            View childAt2 = pvVar.getChildAt(i3);
            if (childAt2 instanceof rx4) {
                ((rx4) childAt2).a.a(z0(), true);
            }
        }
    }

    public final void D0(ArrayList arrayList) {
        ArrayList arrayList2 = this.l1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((px4) arrayList2.get(i)).j = i;
        }
        A0();
        H0();
        fr4 fr4Var = this.E1;
        if (fr4Var == null || this.q1.isLaidOut()) {
            return;
        }
        fr4Var.measure(qm8.g(2.0f, pm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(144.0f), TLObject.FLAG_30));
    }

    public final void E0(int i) {
        int U;
        int top;
        int i2 = i - this.H1;
        if (i2 == 0) {
            return;
        }
        int B0 = B0() + this.O1;
        this.H1 = i;
        int B02 = B0() + this.C1;
        pv pvVar = this.q1;
        View childAt = pvVar.getChildAt(0);
        if (childAt == null) {
            top = 0;
            U = -1;
        } else {
            U = RecyclerView.U(childAt);
            top = childAt.getTop();
        }
        pvVar.setPadding(0, B02, 0, pvVar.getPaddingBottom());
        if (U != -1) {
            int i3 = U == 0 ? B0 - top : 1073741823;
            if (i3 > 0) {
                i2 = Math.min(0, i3 + i2);
            }
            this.M1.g1(U, (top + i2) - B02);
        }
        for (int i4 = 0; i4 < pvVar.getChildCount(); i4++) {
            if (pvVar.getChildAt(i4) instanceof ox4) {
                pvVar.getChildAt(i4).forceLayout();
            }
        }
        this.t1.setTranslationY(this.O1 + this.H1);
        this.K1.invalidate();
    }

    public final void F0(boolean z) {
        boolean isEmpty = this.n1.isEmpty();
        TextView textView = this.s1;
        textView.setEnabled(!isEmpty);
        textView.animate().cancel();
        if (z) {
            textView.animate().alpha(isEmpty ? 0.0f : 1.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(q33.h).start();
            return;
        }
        textView.setAlpha(isEmpty ? 0.0f : 1.0f);
        textView.setScaleX(!isEmpty ? 1.0f : 0.6f);
        textView.setScaleY(isEmpty ? 0.6f : 1.0f);
    }

    public final void G0() {
        int i;
        View view;
        int i2;
        pv pvVar = this.q1;
        int childCount = pvVar.getChildCount();
        int i3 = this.C1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = pvVar.getChildAt(i5);
                if (RecyclerView.U(view) == 0) {
                    break;
                } else {
                    i5++;
                }
            }
            if (view != null) {
                i4 = Math.max(0, Math.min(i3, view.getTop() - B0()));
                i2 = pvVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float A = tm6.A(i4 - i3, pm.M(14.0f), 1.0f, 0.0f);
        if (i == this.O1 && A == this.P1) {
            return;
        }
        this.O1 = i;
        this.P1 = A;
        this.L1.setTranslationY(i);
        this.t1.setTranslationY(this.H1 + i);
        fr4 fr4Var = this.E1;
        if (fr4Var != null) {
            fr4Var.setTranslationY(pm.M(96.0f) + i);
        }
        this.K1.invalidate();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    public final void H0() {
        fr4 fr4Var = this.E1;
        if (fr4Var != null) {
            HashSet hashSet = this.n1;
            boolean isEmpty = hashSet.isEmpty();
            HashMap hashMap = this.F1;
            if (isEmpty) {
                if (hashMap.isEmpty()) {
                    return;
                }
                hashMap.clear();
                this.G1 = null;
                fr4Var.b();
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
                    we5 we5Var = (we5) hashMap.remove(l);
                    if (this.G1 == we5Var) {
                        this.G1 = null;
                    }
                    fr4Var.c(we5Var);
                }
            }
            ArrayList arrayList2 = this.l1;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                px4 px4Var = (px4) obj2;
                if (px4Var.d != null && hashSet.contains(Long.valueOf(px4Var.a)) && !hashMap.containsKey(Long.valueOf(px4Var.a))) {
                    we5 we5Var2 = new we5(getContext(), px4Var.d, null, false, this.K0);
                    we5Var2.setOnClickListener(new af3(this, (byte) 27));
                    hashMap.put(Long.valueOf(px4Var.a), we5Var2);
                    fr4Var.a(we5Var2);
                }
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        ke keVar = this.K1;
        if (keVar != null) {
            keVar.setTag(R.id.bulletin_delegate_tag, null);
        }
        super.dismiss();
    }

    @Override // ny0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(new xh5(this, (byte) 3));
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final boolean z0() {
        HashSet hashSet = this.n1;
        byte b = this.k1;
        if (b == 0) {
            return b == 0 && hashSet.isEmpty() && !this.T1;
        }
        ArrayList arrayList = this.m1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!hashSet.contains(Long.valueOf(((px4) obj).a))) {
                }
            }
            return true;
        }
        return false;
    }
}
