// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gm2 extends ny0 {
    public static final /* synthetic */ int s1 = 0;
    public final fg2 k1;
    public final ImageView l1;
    public final xl2 m1;
    private Path n1;
    public int o1;
    public dt2 p1;
    public xy q1;
    public boolean r1;

    public gm2(Context context, ave aveVar) {
        super(1, aveVar, context, true);
        this.n1 = new Path();
        E(-14342875);
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.t0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pm.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setImageResource(R.drawable.picker);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(eve.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new mc1((Object) this, (Object) context, (byte) 21));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.ic_ab_done);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(eve.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new x71(this, (byte) 18));
        xl2 xl2Var = new xl2(this, context);
        this.m1 = xl2Var;
        xl2Var.c = 1.0f;
        xl2Var.a();
        xl2Var.invalidate();
        fg2 fg2Var = new fg2(context, (byte) 2);
        fg2Var.setOrientation(1);
        cm2 cm2Var = new cm2(this, context);
        fg2Var.b = cm2Var;
        cm2Var.a(this.o1);
        fg2Var.c = new bm2(this, context);
        fg2Var.d = new fm2(this, context);
        yl2 yl2Var = new yl2(context, this.K0);
        yl2Var.setAdapter(new zl2(fg2Var, (byte) 0));
        fg2Var.addView(yl2Var, f2i.l(1.0f, -1, 0));
        fg2Var.addView(xl2Var, f2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, f2i.o(28, 28));
        linearLayout2.addView(yl2Var.m(8, false), f2i.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, f2i.o(28, 28));
        fg2Var.addView(linearLayout2, f2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = fg2Var;
        linearLayout.addView(fg2Var, f2i.o(-1, 0));
        wl2 wl2Var = new wl2(this, context, linearLayout);
        wl2Var.addView(linearLayout);
        this.Q = wl2Var;
    }

    public final void A0(int i, int i2) {
        View findFocus;
        if (!this.r1) {
            if (i2 != 2) {
                return;
            } else {
                this.r1 = true;
            }
        }
        fg2 fg2Var = this.k1;
        if (i2 != 5 && (findFocus = fg2Var.findFocus()) != null) {
            findFocus.clearFocus();
            pm.x1(findFocus);
        }
        if (i2 != 3) {
            ((cm2) fg2Var.b).a(i);
        }
        if (i2 != 0) {
            bm2 bm2Var = (bm2) fg2Var.c;
            boolean z = i2 != 1;
            bm2Var.n.o1 = i;
            float[] fArr = bm2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                bm2Var.d = f - (f2 <= 0.5f ? 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f) : s98.t(1.0f, f2, 0.22f, 1.0f));
                bm2Var.e = fArr[0] / 360.0f;
            }
            bm2Var.invalidate();
        }
        if (i2 != 1) {
            xl2 xl2Var = this.m1;
            xl2Var.c = Color.alpha(i) / 255.0f;
            xl2Var.a();
            xl2Var.invalidate();
        }
        fm2 fm2Var = (fm2) fg2Var.d;
        fm2Var.e = true;
        fm2Var.a.b();
        fm2Var.b.b();
        fm2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = fm2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(fm2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        fm2Var.e = false;
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        dt2 dt2Var = this.p1;
        if (dt2Var != null) {
            dt2Var.accept(Integer.valueOf(this.o1));
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        xy xyVar = this.q1;
        boolean z = false;
        switch (xyVar.a) {
            case 8:
                if (((Bitmap) xyVar.c) != null) {
                    z = true;
                    break;
                }
                break;
        }
        if (!z) {
            this.l1.setVisibility(8);
        }
        super.show();
    }
}
