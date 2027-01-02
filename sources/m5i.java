// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class m5i {
    public static void a(uv5 uv5Var, LinearLayout linearLayout, ave aveVar, String str, String str2, boolean z, HashSet hashSet, String str3, yo7 yo7Var) {
        int i = eve.y8;
        c8 c8Var = new c8(0, aveVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(pm.M(16.0f), 0, pm.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = eve.A6;
        c8Var.d(eve.u0(i2, aveVar), eve.u0(i2, aveVar));
        c8Var.setSelectorColor(eve.q1(0.12f, eve.u0(i, aveVar)));
        d6a d6aVar = new d6a(str, str3, z, hashSet, c8Var, aveVar);
        d6aVar.run();
        if (z) {
            c8Var.setOnClickListener(new xh((Object) str, (Object) str3, (Object) hashSet, (Object) d6aVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new m63(uv5Var, TextUtils.equals(str, str3), yo7Var, str));
        }
        linearLayout.addView(c8Var, f2i.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, yo7 yo7Var, xjf xjfVar) {
        int i;
        float f;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        ave resourceProvider = eVar.getResourceProvider();
        byte b = 1;
        boolean z = hashSet != null;
        uv5 K = uv5.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = pm.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = qm8.C(6.0f, view.getHeight() + iArr[1], rect.bottom - pm.M(8.0f));
        } else {
            i = 0;
        }
        boolean z2 = z && i >= pm.M(192.0f) + (pm.M(48.0f) + 1);
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - pm.M(12.0f), Math.max(pm.M(220.0f) + pm.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - r9, pm.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - r9, pm.M(8.0f) + (-pm.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = pm.M(1.0f);
            K.d0(-pm.M(16.0f), pm.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-pm.M(2.0f), M, -pm.M(3.0f), M);
            K.Z(eve.Z(pm.M(10.0f), eve.u0(eve.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = s98.j(context, 1);
        int u0 = eve.u0(eve.y8, resourceProvider);
        eve.u0(eve.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        int q1 = eve.q1(0.6f, eve.u0(eve.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(q1, mode);
        frameLayout.addView(imageView, f2i.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i2 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(md6.M0(2131745365, null));
        editTextBoldCursor.setHintColor(eve.u0(eve.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(eve.u0(eve.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(pm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, b));
        frameLayout.addView(editTextBoldCursor, f2i.d(-1, -1.0f, jq7.D1, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setColorFilter(q1, mode);
        imageView2.setBackground(eve.d0(eve.q1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(md6.M0(2131752022, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, f2i.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, f2i.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(eve.u0(eve.X6, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        gj3 gj3Var = new gj3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        gj3Var.addView(linearLayout);
        j.addView(gj3Var, f2i.l(1.0f, -1, 0));
        wr6 wr6Var = new wr6(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, yo7Var, (byte) 5);
        wr6Var.run();
        editTextBoldCursor.addTextChangedListener(new em2(imageView2, wr6Var, gj3Var));
        K.p = new uc7(editTextBoldCursor, z, xjfVar, hashSet);
        int M2 = pm.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(pm.M(144.0f), Math.min(M2, (rect2.bottom - pm.M(f)) - (pm.M(6.0f) + (pm.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(pm.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new lo7(j, new int[]{TLObject.FLAG_31, 0}, M2, Math.min(M2, pm.M(216.0f) + pm.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
