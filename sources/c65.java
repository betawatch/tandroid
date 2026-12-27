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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c65 extends d01 {
    public static final /* synthetic */ int U1 = 0;
    public final y71 A1;
    public final View B1;
    public final int C1;
    public final int D1;
    public final lz4 E1;
    public final HashMap F1;
    public ap5 G1;
    public int H1;
    public int I1;
    public ValueAnimator J1;
    public final me K1;
    public final LinearLayout L1;
    public final vh6 M1;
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
    public final cw q1;
    public final zc r1;
    public final TextView s1;
    public final TextView t1;
    public String u1;
    public boolean v1;
    public int w1;
    public final int x1;
    public final int y1;
    public final int z1;

    /* JADX WARN: Multi-variable type inference failed */
    public c65(Activity activity, int i, String str, String str2, HashSet hashSet, final ege egeVar, bqd bqdVar) {
        super(1, bqdVar, (Context) activity, true);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.n1 = hashSet2;
        this.o1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.u1 = "";
        this.v1 = false;
        this.w1 = 0;
        int M = an.M(72.0f);
        this.C1 = M;
        this.D1 = an.M(99.0f);
        this.F1 = new HashMap();
        this.O1 = an.M(72.0f);
        this.k1 = i;
        hashSet2.addAll(hashSet);
        int u0 = fqd.u0(fqd.A6, bqdVar);
        this.x1 = u0;
        int i2 = fqd.s6;
        int u02 = fqd.u0(i2, bqdVar);
        this.y1 = u02;
        int u03 = fqd.u0(fqd.X5, bqdVar);
        this.z1 = u03;
        this.w0 = false;
        this.x0 = false;
        this.R0 = true;
        E(u03);
        me meVar = new me((byte) 23, activity, this);
        this.K1 = meVar;
        LinearLayout m = jl4.m(activity, 1);
        this.L1 = m;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = fqd.b5;
        this.N1 = new GradientDrawable(orientation, new int[]{fqd.u0(i3, this.K0), fqd.u0(i3, this.K0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, hyg.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.s1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        textView2.setText(oo6.M0(2131745679, null));
        int M2 = an.M(14.0f);
        int q1 = fqd.q1(0.06f, u0);
        int q12 = fqd.q1(0.12f, u0);
        textView2.setBackground(fqd.h0(M2, M2, M2, M2, q1, q12, q12));
        y4h.a(textView2);
        final byte b = 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: r55
            public final /* synthetic */ c65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ege egeVar2 = egeVar;
                c65 c65Var = this.b;
                switch (b2) {
                    case 0:
                        c65Var.T1 = false;
                        c65Var.n1.clear();
                        c65Var.C0();
                        egeVar2.a(new HashSet());
                        c65Var.dismiss();
                        break;
                    default:
                        egeVar2.a(new HashSet(c65Var.n1));
                        c65Var.dismiss();
                        break;
                }
            }
        });
        frameLayout.addView(textView2, hyg.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        m.addView(frameLayout, hyg.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(fqd.Z(an.M(20.0f), fqd.q1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(fqd.u0(i2, bqdVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, hyg.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(fqd.u0(i2, bqdVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(fqd.u0(fqd.xi, bqdVar));
        editTextBoldCursor.setCursorSize(an.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        frameLayout2.addView(editTextBoldCursor, hyg.d(-1, -1.0f, q28.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        m.addView(frameLayout2, hyg.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        cw cwVar = new cw(this, activity, bqdVar, (byte) 23);
        this.q1 = cwVar;
        vh6 vh6Var = new vh6();
        this.M1 = vh6Var;
        cwVar.setLayoutManager(vh6Var);
        cwVar.setClipToPadding(false);
        cwVar.setOverScrollMode(2);
        cwVar.setPadding(0, B0() + M, 0, an.M(76.0f));
        zc zcVar = new zc(this, (byte) 7);
        this.r1 = zcVar;
        cwVar.setAdapter(zcVar);
        cwVar.setItemAnimator(new t55(this));
        cwVar.l(new ss2(this, (byte) 15));
        cwVar.setOnItemClickListener(new to4(this, (byte) 4));
        meVar.addView(cwVar, hyg.c(-1.0f, -1));
        meVar.addView(m, hyg.e(-1, -2, 48));
        m.setTranslationY(this.O1);
        if (i == 0) {
            lz4 lz4Var = new lz4(activity, this.a);
            this.E1 = lz4Var;
            lz4Var.setOverScrollMode(2);
            lz4Var.setVerticalFadingEdgeEnabled(true);
            lz4Var.setFadingEdgeLength(an.M(12.0f));
            lz4Var.setDelegate(new s55((Object) this, (byte) 0));
            lz4Var.setTranslationY(an.M(96.0f) + this.O1);
            meVar.addView(lz4Var, hyg.d(-1, 144.0f, 48, 1.0f, 0.0f, 1.0f, 0.0f));
        }
        TextView textView3 = new TextView(activity);
        this.t1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(oo6.M0(2131747736, null));
        textView3.setVisibility(8);
        meVar.addView(textView3, hyg.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.O1);
        View view = new View(activity);
        this.B1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        meVar.addView(view, hyg.e(-1, 84, 80));
        final byte b2 = 1;
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        this.A1 = y71Var;
        y71Var.i(oo6.M0(2131749600, null), false, true);
        y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: r55
            public final /* synthetic */ c65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                ege egeVar2 = egeVar;
                c65 c65Var = this.b;
                switch (b22) {
                    case 0:
                        c65Var.T1 = false;
                        c65Var.n1.clear();
                        c65Var.C0();
                        egeVar2.a(new HashSet());
                        c65Var.dismiss();
                        break;
                    default:
                        egeVar2.a(new HashSet(c65Var.n1));
                        c65Var.dismiss();
                        break;
                }
            }
        });
        meVar.addView(y71Var, hyg.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        meVar.setTag(R.id.bulletin_delegate_tag, new i00(y71Var, (byte) 11));
        this.Q = meVar;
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
            y55 y55Var = (y55) obj;
            if (TextUtils.isEmpty(this.u1) || ((str = y55Var.b) != null && str.toLowerCase().contains(this.u1))) {
                arrayList.add(y55Var);
            }
        }
        if (this.k1 == 0 && (i = this.w1) != 0) {
            this.v1 = i == 1;
            Collections.sort(arrayList, new b21(this, (byte) 6));
        }
        this.t1.setVisibility((!arrayList.isEmpty() || arrayList2.isEmpty()) ? 8 : 0);
        this.r1.f();
    }

    public final int B0() {
        return this.D1 + this.H1;
    }

    public final void C0() {
        cw cwVar;
        F0(true);
        H0();
        int i = 0;
        while (true) {
            cwVar = this.q1;
            if (i >= cwVar.getChildCount()) {
                break;
            }
            View childAt = cwVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if ((childAt instanceof z55) && U > 0) {
                int i2 = U - 1;
                ArrayList arrayList = this.m1;
                if (i2 < arrayList.size()) {
                    u55 u55Var = ((z55) childAt).a;
                    Long valueOf = Long.valueOf(((y55) arrayList.get(i2)).a);
                    HashSet hashSet = this.n1;
                    u55Var.a(hashSet.contains(valueOf) || (this.k1 == 0 && hashSet.isEmpty() && !this.T1), true);
                }
            }
            i++;
        }
        for (int i3 = 0; i3 < cwVar.getChildCount(); i3++) {
            View childAt2 = cwVar.getChildAt(i3);
            if (childAt2 instanceof a65) {
                ((a65) childAt2).a.a(z0(), true);
            }
        }
    }

    public final void D0(ArrayList arrayList) {
        ArrayList arrayList2 = this.l1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((y55) arrayList2.get(i)).j = i;
        }
        A0();
        H0();
        lz4 lz4Var = this.E1;
        if (lz4Var == null || this.q1.isLaidOut()) {
            return;
        }
        lz4Var.measure(g09.g(2.0f, an.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(144.0f), TLObject.FLAG_30));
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
        cw cwVar = this.q1;
        View childAt = cwVar.getChildAt(0);
        if (childAt == null) {
            top = 0;
            U = -1;
        } else {
            U = RecyclerView.U(childAt);
            top = childAt.getTop();
        }
        cwVar.setPadding(0, B02, 0, cwVar.getPaddingBottom());
        if (U != -1) {
            int i3 = U == 0 ? B0 - top : 1073741823;
            if (i3 > 0) {
                i2 = Math.min(0, i3 + i2);
            }
            this.M1.g1(U, (top + i2) - B02);
        }
        for (int i4 = 0; i4 < cwVar.getChildCount(); i4++) {
            if (cwVar.getChildAt(i4) instanceof x55) {
                cwVar.getChildAt(i4).forceLayout();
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
            textView.animate().alpha(isEmpty ? 0.0f : 1.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(c93.h).start();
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
        cw cwVar = this.q1;
        int childCount = cwVar.getChildCount();
        int i3 = this.C1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = cwVar.getChildAt(i5);
                if (RecyclerView.U(view) == 0) {
                    break;
                } else {
                    i5++;
                }
            }
            if (view != null) {
                i4 = Math.max(0, Math.min(i3, view.getTop() - B0()));
                i2 = cwVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float y = cz6.y(i4 - i3, an.M(14.0f), 1.0f, 0.0f);
        if (i == this.O1 && y == this.P1) {
            return;
        }
        this.O1 = i;
        this.P1 = y;
        this.L1.setTranslationY(i);
        this.t1.setTranslationY(this.H1 + i);
        lz4 lz4Var = this.E1;
        if (lz4Var != null) {
            lz4Var.setTranslationY(an.M(96.0f) + i);
        }
        this.K1.invalidate();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    public final void H0() {
        lz4 lz4Var = this.E1;
        if (lz4Var != null) {
            HashSet hashSet = this.n1;
            boolean isEmpty = hashSet.isEmpty();
            HashMap hashMap = this.F1;
            if (isEmpty) {
                if (hashMap.isEmpty()) {
                    return;
                }
                hashMap.clear();
                this.G1 = null;
                lz4Var.b();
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
                    ap5 ap5Var = (ap5) hashMap.remove(l);
                    if (this.G1 == ap5Var) {
                        this.G1 = null;
                    }
                    lz4Var.c(ap5Var);
                }
            }
            ArrayList arrayList2 = this.l1;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                y55 y55Var = (y55) obj2;
                if (y55Var.d != null && hashSet.contains(Long.valueOf(y55Var.a)) && !hashMap.containsKey(Long.valueOf(y55Var.a))) {
                    ap5 ap5Var2 = new ap5(getContext(), y55Var.d, null, false, this.K0);
                    ap5Var2.setOnClickListener(new ok3(this, (byte) 27));
                    hashMap.put(Long.valueOf(y55Var.a), ap5Var2);
                    lz4Var.a(ap5Var2);
                }
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        me meVar = this.K1;
        if (meVar != null) {
            meVar.setTag(R.id.bulletin_delegate_tag, null);
        }
        super.dismiss();
    }

    @Override // d01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(new ks5(this, (byte) 3));
    }

    @Override // d01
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
                if (!hashSet.contains(Long.valueOf(((y55) obj).a))) {
                }
            }
            return true;
        }
        return false;
    }
}
