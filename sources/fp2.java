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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fp2 extends vy0 {
    public static final /* synthetic */ int p1 = 0;
    public final cj2 h1;
    public final ImageView i1;
    public final wo2 j1;
    private Path k1;
    public int l1;
    public fw2 m1;
    public oy n1;
    public boolean o1;

    public fp2(Context context, ayb aybVar) {
        super(1, aybVar, context, true);
        this.k1 = new Path();
        H(-14342875);
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.q0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, bm.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setImageResource(R.drawable.picker);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(eyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new fd1((Object) this, (Object) context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.ic_ab_done);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(eyb.c0(1090519039, 1, -1));
        imageView2.setOnClickListener(new x81(this, (byte) 17));
        wo2 wo2Var = new wo2(this, context);
        this.j1 = wo2Var;
        wo2Var.c = 1.0f;
        wo2Var.a();
        wo2Var.invalidate();
        cj2 cj2Var = new cj2(context, (byte) 2);
        cj2Var.setOrientation(1);
        bp2 bp2Var = new bp2(this, context);
        cj2Var.b = bp2Var;
        bp2Var.a(this.l1);
        cj2Var.c = new ap2(this, context);
        cj2Var.d = new ep2(this, context);
        xo2 xo2Var = new xo2(context, this.H0);
        xo2Var.setAdapter(new yo2(cj2Var, (byte) 0));
        cj2Var.addView(xo2Var, j3f.l(1.0f, -1, 0));
        cj2Var.addView(wo2Var, j3f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, j3f.o(28, 28));
        linearLayout2.addView(xo2Var.l(8, false), j3f.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, j3f.o(28, 28));
        cj2Var.addView(linearLayout2, j3f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.h1 = cj2Var;
        linearLayout.addView(cj2Var, j3f.o(-1, 0));
        vo2 vo2Var = new vo2(this, context, linearLayout);
        vo2Var.addView(linearLayout);
        this.N = vo2Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        fw2 fw2Var = this.m1;
        if (fw2Var != null) {
            fw2Var.accept(Integer.valueOf(this.l1));
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        oy oyVar = this.n1;
        boolean z = false;
        switch (oyVar.a) {
            case 6:
                if (((Bitmap) oyVar.c) != null) {
                    z = true;
                    break;
                }
                break;
        }
        if (!z) {
            this.i1.setVisibility(8);
        }
        super.show();
    }

    public final void z0(int i, int i2) {
        View findFocus;
        if (!this.o1) {
            if (i2 != 2) {
                return;
            } else {
                this.o1 = true;
            }
        }
        cj2 cj2Var = this.h1;
        if (i2 != 5 && (findFocus = cj2Var.findFocus()) != null) {
            findFocus.clearFocus();
            bm.w1(findFocus);
        }
        if (i2 != 3) {
            ((bp2) cj2Var.b).a(i);
        }
        if (i2 != 0) {
            ap2 ap2Var = (ap2) cj2Var.c;
            boolean z = i2 != 1;
            ap2Var.n.l1 = i;
            float[] fArr = ap2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                ap2Var.d = f - (f2 <= 0.5f ? 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f) : e37.z(1.0f, f2, 0.22f, 1.0f));
                ap2Var.e = fArr[0] / 360.0f;
            }
            ap2Var.invalidate();
        }
        if (i2 != 1) {
            wo2 wo2Var = this.j1;
            wo2Var.c = Color.alpha(i) / 255.0f;
            wo2Var.a();
            wo2Var.invalidate();
        }
        ep2 ep2Var = (ep2) cj2Var.d;
        ep2Var.e = true;
        ep2Var.a.b();
        ep2Var.b.b();
        ep2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = ep2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(ep2Var.f.l1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        ep2Var.e = false;
    }
}
