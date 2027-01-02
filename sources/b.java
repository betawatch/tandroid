// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1 b;

    public /* synthetic */ b(a1 a1Var, byte b) {
        this.a = b;
        this.b = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LinearLayout linearLayout;
        byte b = this.a;
        a1 a1Var = this.b;
        switch (b) {
            case 0:
                a1Var.dismiss();
                break;
            case 1:
                qu3 qu3Var = a1Var.w2;
                pm.x1(qu3Var.d);
                a1Var.E2 = qu3Var.getText().toString();
                a1Var.q1();
                a1Var.p1(true);
                a1Var.h1();
                break;
            case 2:
                if (a1Var.e2 != null) {
                    prc b1 = a1Var.b1();
                    if (b1 != null) {
                        a1Var.e2.a(b1);
                    }
                } else if (a1Var.d2 != null && a1Var.c1() != null) {
                    a1Var.d2.a(a1Var.c1());
                }
                a1Var.dismiss();
                break;
            case 3:
                a1Var.dismiss();
                break;
            case 4:
                a1Var.Q2 = false;
                a1Var.O0();
                a1Var.P2.O(true);
                a1Var.z0();
                break;
            case 5:
                final a1 a1Var2 = this.b;
                uv5 I = uv5.I(a1Var2.c, a1Var2.K0, view);
                I.p0 = pm.M(450.0f);
                I.t = false;
                I.q0 = true;
                I.s = (short) 51;
                I.u = false;
                I.v = true;
                ScrollView scrollView = new ScrollView(a1Var2.getContext());
                scrollView.setVerticalScrollBarEnabled(false);
                LinearLayout linearLayout2 = new LinearLayout(a1Var2.getContext());
                linearLayout2.setOrientation(1);
                scrollView.addView(linearLayout2);
                int min = Math.min(pm.M(468.0f), pm.M(48.0f) + (pm.q.y / 2));
                I.i0 = true;
                int u0 = eve.u0(eve.y8, a1Var2.K0);
                int u02 = eve.u0(eve.z8, a1Var2.K0);
                LinearLayout linearLayout3 = new LinearLayout(a1Var2.getContext());
                linearLayout3.setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(a1Var2.getContext());
                ImageView imageView = new ImageView(a1Var2.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageResource(R.drawable.msg_search);
                int q1 = eve.q1(0.45f, u0);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
                frameLayout.addView(imageView, f2i.d(18, 18.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(a1Var2.getContext());
                editTextBoldCursor.setTextSize(1, 16.0f);
                editTextBoldCursor.setTextColor(u0);
                editTextBoldCursor.setHintText(md6.M0(2131745365, null));
                editTextBoldCursor.setHintColor(eve.q1(0.45f, u0));
                editTextBoldCursor.setCursorColor(eve.u0(eve.xi, a1Var2.K0));
                editTextBoldCursor.setCursorSize(pm.M(18.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(0, 0, 0, 0);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(524289);
                editTextBoldCursor.setImeOptions(268435459);
                editTextBoldCursor.setGravity(19);
                editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, (byte) 0));
                frameLayout.addView(editTextBoldCursor, f2i.d(-1, -1.0f, jq7.D1, 42.0f, 0.0f, 40.0f, 0.0f));
                ImageView imageView2 = new ImageView(a1Var2.getContext());
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.setImageResource(R.drawable.ic_close_white);
                imageView2.setColorFilter(new PorterDuffColorFilter(eve.q1(0.75f, u02), mode));
                imageView2.setBackground(eve.d0(eve.q1(0.12f, u0), 1, -1));
                imageView2.setContentDescription(md6.M0(2131752022, null));
                imageView2.setVisibility(8);
                imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 0));
                frameLayout.addView(imageView2, f2i.d(36, 36.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                linearLayout3.addView(frameLayout, f2i.o(-1, 48));
                View view2 = new View(a1Var2.getContext());
                view2.setBackgroundColor(eve.q1(0.1f, u0));
                linearLayout3.addView(view2, new LinearLayout.LayoutParams(-1, Math.max(1, pm.M(0.66f))));
                linearLayout3.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                TextView textView = new TextView(a1Var2.getContext());
                textView.setTextSize(1, 15.0f);
                textView.setTextColor(eve.q1(0.5f, u0));
                textView.setGravity(17);
                textView.setText(md6.M0(2131747703, null));
                textView.setVisibility(8);
                linearLayout2.addView(textView, f2i.o(-1, 96));
                I.r(linearLayout3, new LinearLayout.LayoutParams(pm.M(196.0f), min));
                I.p = new k(editTextBoldCursor, (byte) 0);
                I.o(false);
                z0 z0Var = new z0(a1Var2.a, 1, a1Var2.K0, a1Var2.getContext(), true);
                z0Var.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
                z0Var.setRoundRadius(12);
                String M0 = md6.M0(2131754952, null);
                l lVar = new l(a1Var2, z0Var, (byte) 0);
                w0 w0Var = z0Var.c;
                int childCount = w0Var.getChildCount();
                y0 y0Var = new y0(z0Var.a, z0Var.b, z0Var.getContext());
                y0Var.c = z0Var.e;
                y0Var.updateColors();
                y0Var.a("❌", M0, null);
                y0Var.setOnClickListener(new v0(lVar, childCount, (byte) 1));
                w0Var.addView(y0Var, f2i.p(w0Var.getOrientation() == 0 ? 0 : -1, w0Var.getOrientation() == 1 ? 0 : -1, 1.0f, jq7.D1));
                ArrayList arrayList = a1Var2.q2.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    z0Var.b((afb) obj, new l(a1Var2, z0Var, (byte) 1));
                }
                afb afbVar = a1Var2.o2;
                if (afbVar != null) {
                    z0Var.d(afbVar, false);
                } else {
                    z0Var.c(0, false);
                }
                I.r(z0Var, new LinearLayout.LayoutParams(pm.M(84.0f), min));
                ViewParent parent = linearLayout3.getParent();
                while (parent != null && !(parent instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
                    parent = parent.getParent();
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) parent;
                ViewParent parent2 = z0Var.getParent();
                while (parent2 != null && !(parent2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
                    parent2 = parent2.getParent();
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) parent2;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = (pm.M(8.0f) - actionBarPopupWindow$ActionBarPopupWindowLayout.getPadding().right) - actionBarPopupWindow$ActionBarPopupWindowLayout2.getPadding().left;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setLayoutParams(layoutParams);
                }
                ArrayList q = fcf.q(null);
                ArrayList p = fcf.p();
                int childCount2 = linearLayout2.getChildCount();
                if (TextUtils.isEmpty(a1Var2.m2)) {
                    linearLayout = linearLayout2;
                } else {
                    linearLayout = linearLayout2;
                    a1Var2.U0(I, linearLayout, true, qaf.B0(qaf.H0(a1Var2.m2, null, null)), null);
                }
                int size2 = q.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = q.get(i2);
                    i2++;
                    final ybf ybfVar = (ybf) obj2;
                    if (!TextUtils.equals(ybfVar.a, a1Var2.m2)) {
                        final byte b2 = 0;
                        a1Var2.U0(I, linearLayout, false, ybfVar.b, new Runnable() { // from class: m
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                ybf ybfVar2 = ybfVar;
                                a1 a1Var3 = a1Var2;
                                switch (b3) {
                                    case 0:
                                        a1Var3.W0();
                                        a1Var3.m2 = ybfVar2.a;
                                        a1Var3.h1();
                                        break;
                                    default:
                                        a1Var3.W0();
                                        a1Var3.m2 = ybfVar2.a;
                                        a1Var3.h1();
                                        break;
                                }
                            }
                        });
                    }
                }
                View l8Var = new l8(a1Var2.getContext(), a1Var2.K0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, f2i.o(-1, 8));
                int childCount3 = linearLayout.getChildCount();
                int size3 = p.size();
                int i3 = 0;
                final a1 a1Var3 = a1Var2;
                uv5 uv5Var = I;
                while (i3 < size3) {
                    int i4 = i3 + 1;
                    final ybf ybfVar2 = (ybf) p.get(i3);
                    boolean equals = TextUtils.equals(ybfVar2.a, a1Var3.m2);
                    String str = ybfVar2.b;
                    int i5 = size3;
                    final byte b3 = 1;
                    Runnable runnable = new Runnable() { // from class: m
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            ybf ybfVar22 = ybfVar2;
                            a1 a1Var32 = a1Var3;
                            switch (b32) {
                                case 0:
                                    a1Var32.W0();
                                    a1Var32.m2 = ybfVar22.a;
                                    a1Var32.h1();
                                    break;
                                default:
                                    a1Var32.W0();
                                    a1Var32.m2 = ybfVar22.a;
                                    a1Var32.h1();
                                    break;
                            }
                        }
                    };
                    LinearLayout linearLayout4 = linearLayout;
                    a1 a1Var4 = a1Var3;
                    uv5 uv5Var2 = uv5Var;
                    a1Var4.U0(uv5Var2, linearLayout4, equals, str, runnable);
                    linearLayout = linearLayout4;
                    uv5Var = uv5Var2;
                    size3 = i5;
                    a1Var3 = a1Var4;
                    i3 = i4;
                }
                editTextBoldCursor.addTextChangedListener(new z(imageView2, childCount2, childCount3, linearLayout, p, textView, scrollView));
                uv5Var.c0();
                break;
            case 6:
                a1Var.p2 = !a1Var.p2;
                a1Var.h1();
                if (view instanceof LinearLayout) {
                    LinearLayout linearLayout5 = (LinearLayout) view;
                    if (linearLayout5.getChildAt(0) instanceof cg2) {
                        ((cg2) linearLayout5.getChildAt(0)).a(a1Var.p2, true);
                        break;
                    }
                }
                break;
            case 7:
                if (!a1Var.W2) {
                    pm.g(a1Var.c1());
                    break;
                }
                break;
            case 8:
                if (qd.b(a1Var.a, a1Var.f2) != null) {
                    qd.e(a1Var.a, a1Var.f2, null);
                } else {
                    pd X0 = a1Var.X0();
                    if (X0 == null) {
                        pm.F3(4.0f, a1Var.R2, null);
                        break;
                    } else {
                        qd.e(a1Var.a, a1Var.f2, X0);
                    }
                }
                a1Var.o1();
                tv1 tv1Var = a1Var.S2;
                if (tv1Var != null) {
                    tv1Var.run();
                    break;
                }
                break;
            case 9:
                a1Var.dismiss();
                break;
            default:
                a1Var.i1(0, 0, true);
                a1Var.dismiss();
                break;
        }
    }
}
