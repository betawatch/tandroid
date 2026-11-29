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
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1 b;

    public /* synthetic */ b(b1 b1Var, byte b) {
        this.a = b;
        this.b = b1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LinearLayout linearLayout;
        byte b = this.a;
        b1 b1Var = this.b;
        switch (b) {
            case 0:
                b1Var.dismiss();
                break;
            case 1:
                iv3 iv3Var = b1Var.x2;
                hm.t1(iv3Var.d);
                b1Var.F2 = iv3Var.getText().toString();
                b1Var.v1();
                b1Var.u1(true);
                b1Var.m1();
                break;
            case 2:
                if (b1Var.f2 != null) {
                    TL_iv.RichMessage g1 = b1Var.g1();
                    if (g1 != null) {
                        b1Var.f2.a(g1);
                    }
                } else if (b1Var.e2 != null && b1Var.h1() != null) {
                    b1Var.e2.a(b1Var.h1());
                }
                b1Var.dismiss();
                break;
            case 3:
                b1Var.dismiss();
                break;
            case 4:
                b1Var.R2 = false;
                b1Var.T0();
                b1Var.Q2.O(true);
                b1Var.E0();
                break;
            case 5:
                final b1 b1Var2 = this.b;
                bw5 G = bw5.G(b1Var2.c, b1Var2.J0, view);
                G.d0 = hm.L(450.0f);
                G.t = false;
                G.e0 = true;
                G.s = (short) 51;
                G.u = false;
                G.v = true;
                ScrollView scrollView = new ScrollView(b1Var2.getContext());
                scrollView.setVerticalScrollBarEnabled(false);
                LinearLayout linearLayout2 = new LinearLayout(b1Var2.getContext());
                linearLayout2.setOrientation(1);
                scrollView.addView(linearLayout2);
                int min = Math.min(hm.L(468.0f), hm.L(48.0f) + (hm.q.y / 2));
                G.X = true;
                int v0 = brb.v0(brb.E8, b1Var2.J0);
                int v02 = brb.v0(brb.F8, b1Var2.J0);
                LinearLayout linearLayout3 = new LinearLayout(b1Var2.getContext());
                linearLayout3.setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(b1Var2.getContext());
                ImageView imageView = new ImageView(b1Var2.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageResource(R.drawable.msg_search);
                int p1 = brb.p1(0.45f, v0);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
                frameLayout.addView(imageView, dve.d(18, 18.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(b1Var2.getContext());
                editTextBoldCursor.setTextSize(1, 16.0f);
                editTextBoldCursor.setTextColor(v0);
                editTextBoldCursor.setHintText(nd6.M0(2131745532, null));
                editTextBoldCursor.setHintColor(brb.p1(0.45f, v0));
                editTextBoldCursor.setCursorColor(brb.v0(brb.Fi, b1Var2.J0));
                editTextBoldCursor.setCursorSize(hm.L(18.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(0, 0, 0, 0);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(524289);
                editTextBoldCursor.setImeOptions(268435459);
                editTextBoldCursor.setGravity(19);
                editTextBoldCursor.setOnEditorActionListener(new j(editTextBoldCursor, (byte) 0));
                frameLayout.addView(editTextBoldCursor, dve.d(-1, -1.0f, op7.D1, 42.0f, 0.0f, 40.0f, 0.0f));
                ImageView imageView2 = new ImageView(b1Var2.getContext());
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.setImageResource(R.drawable.ic_close_white);
                imageView2.setColorFilter(new PorterDuffColorFilter(brb.p1(0.75f, v02), mode));
                imageView2.setBackground(brb.f0(brb.p1(0.12f, v0), 1, -1));
                imageView2.setContentDescription(nd6.M0(2131752032, null));
                imageView2.setVisibility(8);
                imageView2.setOnClickListener(new k(editTextBoldCursor, (byte) 0));
                frameLayout.addView(imageView2, dve.d(36, 36.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                linearLayout3.addView(frameLayout, dve.o(-1, 48));
                View view2 = new View(b1Var2.getContext());
                view2.setBackgroundColor(brb.p1(0.1f, v0));
                linearLayout3.addView(view2, new LinearLayout.LayoutParams(-1, Math.max(1, hm.L(0.66f))));
                linearLayout3.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                TextView textView = new TextView(b1Var2.getContext());
                textView.setTextSize(1, 15.0f);
                textView.setTextColor(brb.p1(0.5f, v0));
                textView.setGravity(17);
                textView.setText(nd6.M0(2131747866, null));
                textView.setVisibility(8);
                linearLayout2.addView(textView, dve.o(-1, 96));
                G.q(linearLayout3, new LinearLayout.LayoutParams(hm.L(196.0f), min));
                G.p = new l(editTextBoldCursor, (byte) 0);
                G.n(false);
                a1 a1Var = new a1(b1Var2.getContext(), b1Var2.a, 1, true, b1Var2.J0);
                a1Var.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
                a1Var.setRoundRadius(12);
                String M0 = nd6.M0(2131754952, null);
                m mVar = new m(b1Var2, a1Var, (byte) 0);
                x0 x0Var = a1Var.c;
                int childCount = x0Var.getChildCount();
                z0 z0Var = new z0(a1Var.a, a1Var.b, a1Var.getContext());
                z0Var.c = a1Var.e;
                z0Var.updateColors();
                z0Var.a("❌", M0, null);
                z0Var.setOnClickListener(new w0(mVar, childCount, (byte) 1));
                x0Var.addView(z0Var, dve.p(x0Var.getOrientation() == 0 ? 0 : -1, x0Var.getOrientation() == 1 ? 0 : -1, 1.0f, op7.D1));
                ArrayList arrayList = b1Var2.r2.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    a1Var.b((TL_aicompose.AiComposeTone) obj, new m(b1Var2, a1Var, (byte) 1));
                }
                TL_aicompose.AiComposeTone aiComposeTone = b1Var2.p2;
                if (aiComposeTone != null) {
                    a1Var.d(aiComposeTone, false);
                } else {
                    a1Var.c(0, false);
                }
                G.q(a1Var, new LinearLayout.LayoutParams(hm.L(84.0f), min));
                ViewParent parent = linearLayout3.getParent();
                while (parent != null && !(parent instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
                    parent = parent.getParent();
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) parent;
                ViewParent parent2 = a1Var.getParent();
                while (parent2 != null && !(parent2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
                    parent2 = parent2.getParent();
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) parent2;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = (hm.L(8.0f) - actionBarPopupWindow$ActionBarPopupWindowLayout.getPadding().right) - actionBarPopupWindow$ActionBarPopupWindowLayout2.getPadding().left;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setLayoutParams(layoutParams);
                }
                ArrayList n = b8c.n(null);
                ArrayList m = b8c.m();
                int childCount2 = linearLayout2.getChildCount();
                if (TextUtils.isEmpty(b1Var2.n2)) {
                    linearLayout = linearLayout2;
                } else {
                    linearLayout = linearLayout2;
                    b1Var2.Z0(G, linearLayout, true, s6c.F0(s6c.K0(b1Var2.n2, null, null)), null);
                }
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = n.get(i2);
                    i2++;
                    final u7c u7cVar = (u7c) obj2;
                    if (!TextUtils.equals(u7cVar.a, b1Var2.n2)) {
                        final byte b2 = 0;
                        b1Var2.Z0(G, linearLayout, false, u7cVar.b, new Runnable() { // from class: n
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                u7c u7cVar2 = u7cVar;
                                b1 b1Var3 = b1Var2;
                                switch (b3) {
                                    case 0:
                                        b1Var3.b1();
                                        b1Var3.n2 = u7cVar2.a;
                                        b1Var3.m1();
                                        break;
                                    default:
                                        b1Var3.b1();
                                        b1Var3.n2 = u7cVar2.a;
                                        b1Var3.m1();
                                        break;
                                }
                            }
                        });
                    }
                }
                View j8Var = new j8(b1Var2.getContext(), b1Var2.J0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, dve.o(-1, 8));
                int childCount3 = linearLayout.getChildCount();
                int size3 = m.size();
                int i3 = 0;
                final b1 b1Var3 = b1Var2;
                bw5 bw5Var = G;
                while (i3 < size3) {
                    int i4 = i3 + 1;
                    final u7c u7cVar2 = (u7c) m.get(i3);
                    boolean equals = TextUtils.equals(u7cVar2.a, b1Var3.n2);
                    String str = u7cVar2.b;
                    int i5 = size3;
                    final byte b3 = 1;
                    Runnable runnable = new Runnable() { // from class: n
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            u7c u7cVar22 = u7cVar2;
                            b1 b1Var32 = b1Var3;
                            switch (b32) {
                                case 0:
                                    b1Var32.b1();
                                    b1Var32.n2 = u7cVar22.a;
                                    b1Var32.m1();
                                    break;
                                default:
                                    b1Var32.b1();
                                    b1Var32.n2 = u7cVar22.a;
                                    b1Var32.m1();
                                    break;
                            }
                        }
                    };
                    LinearLayout linearLayout4 = linearLayout;
                    b1 b1Var4 = b1Var3;
                    bw5 bw5Var2 = bw5Var;
                    b1Var4.Z0(bw5Var2, linearLayout4, equals, str, runnable);
                    linearLayout = linearLayout4;
                    bw5Var = bw5Var2;
                    size3 = i5;
                    b1Var3 = b1Var4;
                    i3 = i4;
                }
                editTextBoldCursor.addTextChangedListener(new a0(imageView2, childCount2, childCount3, linearLayout, m, textView, scrollView));
                bw5Var.a0();
                break;
            case 6:
                b1Var.q2 = !b1Var.q2;
                b1Var.m1();
                if (view instanceof LinearLayout) {
                    LinearLayout linearLayout5 = (LinearLayout) view;
                    if (linearLayout5.getChildAt(0) instanceof vh2) {
                        ((vh2) linearLayout5.getChildAt(0)).a(b1Var.q2, true);
                        break;
                    }
                }
                break;
            case 7:
                if (!b1Var.X2) {
                    hm.g(b1Var.h1());
                    break;
                }
                break;
            case 8:
                if (gd.b(b1Var.a, b1Var.g2) != null) {
                    gd.e(b1Var.a, b1Var.g2, null);
                } else {
                    fd c1 = b1Var.c1();
                    if (c1 == null) {
                        hm.A3(4.0f, b1Var.S2, null);
                        break;
                    } else {
                        gd.e(b1Var.a, b1Var.g2, c1);
                    }
                }
                b1Var.t1();
                ix1 ix1Var = b1Var.T2;
                if (ix1Var != null) {
                    ix1Var.run();
                    break;
                }
                break;
            case 9:
                b1Var.dismiss();
                break;
            default:
                b1Var.n1(0, 0, true);
                b1Var.dismiss();
                break;
        }
    }
}
