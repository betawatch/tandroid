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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jq2 extends jz0 {
    public static final /* synthetic */ int s1 = 0;
    public final fk2 k1;
    public final ImageView l1;
    public final aq2 m1;
    private Path n1;
    public int o1;
    public lx2 p1;
    public ty q1;
    public boolean r1;

    public jq2(Context context, f6c f6cVar) {
        super(1, f6cVar, context, true);
        this.n1 = new Path();
        E(-14342875);
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.t0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, cm.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setImageResource(R.drawable.picker);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(j6c.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new wd1((Object) this, (Object) context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.ic_ab_done);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(j6c.c0(1090519039, 1, -1));
        imageView2.setOnClickListener(new o91(this, (byte) 17));
        aq2 aq2Var = new aq2(this, context);
        this.m1 = aq2Var;
        aq2Var.c = 1.0f;
        aq2Var.a();
        aq2Var.invalidate();
        fk2 fk2Var = new fk2(context, (byte) 2);
        fk2Var.setOrientation(1);
        fq2 fq2Var = new fq2(this, context);
        fk2Var.b = fq2Var;
        fq2Var.a(this.o1);
        fk2Var.c = new eq2(this, context);
        fk2Var.d = new iq2(this, context);
        bq2 bq2Var = new bq2(context, this.K0);
        bq2Var.setAdapter(new cq2(fk2Var, (byte) 0));
        fk2Var.addView(bq2Var, zdf.l(1.0f, -1, 0));
        fk2Var.addView(aq2Var, zdf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, zdf.o(28, 28));
        linearLayout2.addView(bq2Var.n(8, false), zdf.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, zdf.o(28, 28));
        fk2Var.addView(linearLayout2, zdf.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = fk2Var;
        linearLayout.addView(fk2Var, zdf.o(-1, 0));
        zp2 zp2Var = new zp2(this, context, linearLayout);
        zp2Var.addView(linearLayout);
        this.Q = zp2Var;
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        lx2 lx2Var = this.p1;
        if (lx2Var != null) {
            lx2Var.accept(Integer.valueOf(this.o1));
        }
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        ty tyVar = this.q1;
        boolean z = false;
        switch (tyVar.a) {
            case 6:
                if (((Bitmap) tyVar.c) != null) {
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

    public final void y0(int i, int i2) {
        View findFocus;
        if (!this.r1) {
            if (i2 != 2) {
                return;
            } else {
                this.r1 = true;
            }
        }
        fk2 fk2Var = this.k1;
        if (i2 != 5 && (findFocus = fk2Var.findFocus()) != null) {
            findFocus.clearFocus();
            cm.w1(findFocus);
        }
        if (i2 != 3) {
            ((fq2) fk2Var.b).a(i);
        }
        if (i2 != 0) {
            eq2 eq2Var = (eq2) fk2Var.c;
            boolean z = i2 != 1;
            eq2Var.n.o1 = i;
            float[] fArr = eq2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                eq2Var.d = f - (f2 <= 0.5f ? 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f) : le9.e(1.0f, f2, 0.22f, 1.0f));
                eq2Var.e = fArr[0] / 360.0f;
            }
            eq2Var.invalidate();
        }
        if (i2 != 1) {
            aq2 aq2Var = this.m1;
            aq2Var.c = Color.alpha(i) / 255.0f;
            aq2Var.a();
            aq2Var.invalidate();
        }
        iq2 iq2Var = (iq2) fk2Var.d;
        iq2Var.e = true;
        iq2Var.a.b();
        iq2Var.b.b();
        iq2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = iq2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(iq2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        iq2Var.e = false;
    }
}
