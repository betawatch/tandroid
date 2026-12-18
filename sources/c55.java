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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c55 extends jz0 {
    public static final Object Q1 = new Object();
    public final int A1;
    public final int B1;
    public final int C1;
    public final f71 D1;
    public final View E1;
    public final int F1;
    public final int G1;
    public final ld H1;
    public final LinearLayout I1;
    public final ug6 J1;
    public final GradientDrawable K1;
    public int L1;
    public float M1;
    public boolean N1;
    public boolean O1;
    public ValueAnimator P1;
    public final byte k1;
    public final ArrayList l1;
    public final ArrayList m1;
    public final HashSet n1;
    public tq1 o1;
    public boolean p1;
    public int q1;
    public String r1;
    public final HashSet s1;
    public final ev t1;
    public final kz0 u1;
    public final TextView v1;
    public final TextView w1;
    public String x1;
    public boolean y1;
    public int z1;

    /* JADX WARN: Multi-variable type inference failed */
    public c55(Activity activity, int i, String str, String str2, HashSet hashSet, final yvc yvcVar, f6c f6cVar) {
        super(1, f6cVar, (Context) activity, true);
        this.l1 = new ArrayList();
        this.m1 = new ArrayList();
        HashSet hashSet2 = new HashSet();
        this.n1 = hashSet2;
        this.q1 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.s1 = new HashSet();
        this.x1 = "";
        this.y1 = false;
        this.z1 = 0;
        int M = cm.M(72.0f);
        this.F1 = M;
        int M2 = cm.M(99.0f);
        this.G1 = M2;
        this.L1 = cm.M(72.0f);
        this.k1 = i;
        hashSet2.addAll(hashSet);
        int u0 = j6c.u0(j6c.A6, f6cVar);
        this.A1 = u0;
        int i2 = j6c.s6;
        int u02 = j6c.u0(i2, f6cVar);
        this.B1 = u02;
        int u03 = j6c.u0(j6c.X5, f6cVar);
        this.C1 = u03;
        this.w0 = false;
        this.x0 = false;
        this.R0 = true;
        E(u03);
        ld ldVar = new ld((byte) 23, activity, this);
        this.H1 = ldVar;
        LinearLayout m = nk4.m(activity, 1);
        this.I1 = m;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = j6c.b5;
        this.K1 = new GradientDrawable(orientation, new int[]{j6c.u0(i3, this.K0), j6c.u0(i3, this.K0) & 16777215});
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setTextColor(u0);
        textView.setText(str);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.v1 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setTextColor(u0);
        textView2.setGravity(17);
        textView2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        textView2.setText(on6.M0(2131745721, null));
        int M3 = cm.M(14.0f);
        int p1 = j6c.p1(0.06f, u0);
        int p12 = j6c.p1(0.12f, u0);
        textView2.setBackground(j6c.g0(M3, M3, M3, M3, p1, p12, p12));
        nkf.a(textView2);
        final byte b = 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: q45
            public final /* synthetic */ c55 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                yvc yvcVar2 = yvcVar;
                c55 c55Var = this.b;
                switch (b2) {
                    case 0:
                        c55Var.n1.clear();
                        c55Var.C0();
                        yvcVar2.a(new HashSet());
                        c55Var.dismiss();
                        break;
                    default:
                        yvcVar2.a(new HashSet(c55Var.n1));
                        c55Var.dismiss();
                        break;
                }
            }
        });
        frameLayout.addView(textView2, zdf.d(-2, 28.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        m.addView(frameLayout, zdf.o(-1, 56));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(j6c.Y(cm.M(20.0f), j6c.p1(0.06f, u0)));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(j6c.u0(i2, f6cVar), PorterDuff.Mode.SRC_IN));
        frameLayout2.addView(imageView, zdf.d(24, 24.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 14.0f);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintTextColor(j6c.u0(i2, f6cVar));
        editTextBoldCursor.setHint(str2);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorColor(j6c.u0(j6c.xi, f6cVar));
        editTextBoldCursor.setCursorSize(cm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 24));
        frameLayout2.addView(editTextBoldCursor, zdf.d(-1, -1.0f, v18.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        m.addView(frameLayout2, zdf.k(14.0f, 0.0f, 14.0f, 3.0f, -1, 40));
        ev evVar = new ev(this, activity, f6cVar, (byte) 23);
        this.t1 = evVar;
        ug6 ug6Var = new ug6();
        this.J1 = ug6Var;
        evVar.setLayoutManager(ug6Var);
        evVar.setClipToPadding(false);
        evVar.setOverScrollMode(2);
        evVar.setPadding(0, M + M2, 0, cm.M(76.0f));
        kz0 kz0Var = new kz0(this, (byte) 4);
        this.u1 = kz0Var;
        evVar.setAdapter(kz0Var);
        evVar.setItemAnimator(new t45(this));
        evVar.l(new gs2(this, (byte) 14));
        evVar.setOnItemClickListener(new qo4(this, (byte) 3));
        ldVar.addView(evVar, zdf.c(-1.0f, -1));
        ldVar.addView(m, zdf.e(-1, -2, 48));
        m.setTranslationY(this.L1);
        TextView textView3 = new TextView(activity);
        this.w1 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(u02);
        textView3.setGravity(17);
        textView3.setText(on6.M0(2131747777, null));
        textView3.setVisibility(8);
        ldVar.addView(textView3, zdf.d(-1, -2.0f, 48, 24.0f, 180.0f, 24.0f, 0.0f));
        textView3.setTranslationY(this.L1);
        View view = new View(activity);
        this.E1 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{u03 & 16777215, u03, u03}));
        ldVar.addView(view, zdf.e(-1, 84, 80));
        final byte b2 = 1;
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        this.D1 = f71Var;
        f71Var.i(on6.M0(2131749647, null), false, true);
        f71Var.setOnClickListener(new View.OnClickListener(this) { // from class: q45
            public final /* synthetic */ c55 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                yvc yvcVar2 = yvcVar;
                c55 c55Var = this.b;
                switch (b22) {
                    case 0:
                        c55Var.n1.clear();
                        c55Var.C0();
                        yvcVar2.a(new HashSet());
                        c55Var.dismiss();
                        break;
                    default:
                        yvcVar2.a(new HashSet(c55Var.n1));
                        c55Var.dismiss();
                        break;
                }
            }
        });
        ldVar.addView(f71Var, zdf.d(-1, 48.0f, 80, 14.0f, 0.0f, 14.0f, 14.0f));
        ldVar.setTag(R.id.bulletin_delegate_tag, new iz(f71Var, (byte) 10));
        this.Q = ldVar;
        E0(false);
    }

    public final void A0() {
        int i;
        String str;
        ArrayList arrayList = this.m1;
        arrayList.clear();
        ArrayList arrayList2 = this.l1;
        int size = arrayList2.size();
        final byte b = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            y45 y45Var = (y45) obj;
            if (TextUtils.isEmpty(this.x1) || ((str = y45Var.b) != null && str.toLowerCase().contains(this.x1))) {
                arrayList.add(y45Var);
            }
        }
        final byte b2 = 1;
        if (B0() && (i = this.z1) != 0) {
            this.y1 = i == 1;
            Collections.sort(arrayList, new Comparator(this) { // from class: r45
                public final /* synthetic */ c55 b;

                {
                    this.b = this;
                }

                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    byte b3 = b;
                    c55 c55Var = this.b;
                    y45 y45Var2 = (y45) obj2;
                    y45 y45Var3 = (y45) obj3;
                    switch (b3) {
                        case 0:
                            double d = y45Var2.h;
                            boolean z = d >= 0.0d;
                            double d2 = y45Var3.h;
                            return z != (d2 >= 0.0d) ? z ? -1 : 1 : !z ? Integer.compare(y45Var2.i, y45Var3.i) : c55Var.y1 ? Double.compare(d2, d) : Double.compare(d, d2);
                        default:
                            HashSet hashSet = c55Var.n1;
                            return Boolean.compare(hashSet.contains(Long.valueOf(y45Var3.a)), hashSet.contains(Long.valueOf(y45Var2.a)));
                    }
                }
            });
        }
        Collections.sort(arrayList, new Comparator(this) { // from class: r45
            public final /* synthetic */ c55 b;

            {
                this.b = this;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                byte b3 = b2;
                c55 c55Var = this.b;
                y45 y45Var2 = (y45) obj2;
                y45 y45Var3 = (y45) obj3;
                switch (b3) {
                    case 0:
                        double d = y45Var2.h;
                        boolean z = d >= 0.0d;
                        double d2 = y45Var3.h;
                        return z != (d2 >= 0.0d) ? z ? -1 : 1 : !z ? Integer.compare(y45Var2.i, y45Var3.i) : c55Var.y1 ? Double.compare(d2, d) : Double.compare(d, d2);
                    default:
                        HashSet hashSet = c55Var.n1;
                        return Boolean.compare(hashSet.contains(Long.valueOf(y45Var3.a)), hashSet.contains(Long.valueOf(y45Var2.a)));
                }
            }
        });
    }

    public final boolean B0() {
        byte b = this.k1;
        return b == 0 || b == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0() {
        E0(true);
        this.p1 = true;
        F0();
        s45 s45Var = new s45(this, 0 == true ? 1 : 0);
        ev evVar = this.t1;
        evVar.post(s45Var);
        for (int i = 0; i < evVar.getChildCount(); i++) {
            View childAt = evVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if ((childAt instanceof z45) && U > 0) {
                int i2 = U - 1;
                ArrayList arrayList = this.m1;
                if (i2 < arrayList.size()) {
                    ((z45) childAt).a.a(this.n1.contains(Long.valueOf(((y45) arrayList.get(i2)).a)), true);
                }
            }
        }
        for (int i3 = 0; i3 < evVar.getChildCount(); i3++) {
            View childAt2 = evVar.getChildAt(i3);
            if (childAt2 instanceof a55) {
                ((a55) childAt2).a.a(x0(), true);
            }
        }
    }

    public final void D0(ArrayList arrayList) {
        ArrayList arrayList2 = this.l1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((y45) arrayList2.get(i)).i = i;
        }
        y0();
    }

    public final void E0(boolean z) {
        boolean isEmpty = this.n1.isEmpty();
        TextView textView = this.v1;
        textView.setEnabled(!isEmpty);
        textView.animate().cancel();
        if (z) {
            textView.animate().alpha(isEmpty ? 0.0f : 1.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(i83.h).start();
            return;
        }
        textView.setAlpha(isEmpty ? 0.0f : 1.0f);
        textView.setScaleX(!isEmpty ? 1.0f : 0.6f);
        textView.setScaleY(isEmpty ? 0.6f : 1.0f);
    }

    public final void F0() {
        ArrayList arrayList = this.m1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Long.valueOf(((y45) obj).a));
        }
        A0();
        if (arrayList2.isEmpty() != arrayList.isEmpty()) {
            this.u1.f();
        } else {
            h18.a(new c82(this, arrayList2, (byte) 3), true).b(new ah3(this));
        }
    }

    public final void G0() {
        int i;
        View view;
        int i2;
        ev evVar = this.t1;
        int childCount = evVar.getChildCount();
        int i3 = this.F1;
        int i4 = 0;
        if (childCount > 0) {
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    view = null;
                    break;
                }
                view = evVar.getChildAt(i5);
                if (RecyclerView.U(view) == 0) {
                    break;
                } else {
                    i5++;
                }
            }
            if (view != null) {
                i4 = Math.max(0, Math.min(i3, view.getTop() - this.G1));
                i2 = evVar.getPaddingTop() - view.getTop();
            } else {
                i2 = 1073741823;
            }
            int i6 = i4;
            i4 = i2;
            i = i6;
        } else {
            i = i3;
        }
        float x = ny6.x(i4 - i3, cm.M(14.0f), 1.0f, 0.0f);
        if (i == this.L1 && x == this.M1) {
            return;
        }
        this.L1 = i;
        this.M1 = x;
        float f = i;
        this.I1.setTranslationY(f);
        this.w1.setTranslationY(f);
        this.H1.invalidate();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        ld ldVar = this.H1;
        if (ldVar != null) {
            ldVar.setTag(R.id.bulletin_delegate_tag, null);
        }
        super.dismiss();
    }

    @Override // jz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(new or5(this, (byte) 3));
    }

    public final boolean x0() {
        ArrayList arrayList = this.m1;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!this.n1.contains(Long.valueOf(((y45) obj).a))) {
                return false;
            }
        }
        return true;
    }

    public final void y0() {
        A0();
        this.w1.setVisibility((!this.m1.isEmpty() || this.l1.isEmpty()) ? 8 : 0);
        this.u1.f();
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }
}
