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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oo2 extends qy0 {
    public static final /* synthetic */ int p1 = 0;
    public final mi2 h1;
    public final ImageView i1;
    public final fo2 j1;
    private Path k1;
    public int l1;
    public pv2 m1;
    public jy n1;
    public boolean o1;

    public oo2(Context context, nvb nvbVar) {
        super(1, nvbVar, context, true);
        this.k1 = new Path();
        G(-14342875);
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.q0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, ul.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.i1 = imageView;
        imageView.setImageResource(R.drawable.picker);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(svb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new xc1((Object) this, (Object) context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.ic_ab_done);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(svb.f0(1090519039, 1, -1));
        imageView2.setOnClickListener(new x91(this, (byte) 16));
        fo2 fo2Var = new fo2(this, context);
        this.j1 = fo2Var;
        fo2Var.c = 1.0f;
        fo2Var.a();
        fo2Var.invalidate();
        mi2 mi2Var = new mi2(context, (byte) 2);
        mi2Var.setOrientation(1);
        ko2 ko2Var = new ko2(this, context);
        mi2Var.b = ko2Var;
        ko2Var.a(this.l1);
        mi2Var.c = new jo2(this, context);
        mi2Var.d = new no2(this, context);
        go2 go2Var = new go2(context, this.H0);
        go2Var.setAdapter(new ho2(mi2Var, (byte) 0));
        mi2Var.addView(go2Var, n0f.l(1.0f, -1, 0));
        mi2Var.addView(fo2Var, n0f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, n0f.o(28, 28));
        linearLayout2.addView(go2Var.k(8, false), n0f.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, n0f.o(28, 28));
        mi2Var.addView(linearLayout2, n0f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.h1 = mi2Var;
        linearLayout.addView(mi2Var, n0f.o(-1, 0));
        eo2 eo2Var = new eo2(this, context, linearLayout);
        eo2Var.addView(linearLayout);
        this.N = eo2Var;
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        pv2 pv2Var = this.m1;
        if (pv2Var != null) {
            pv2Var.accept(Integer.valueOf(this.l1));
        }
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        jy jyVar = this.n1;
        boolean z = false;
        switch (jyVar.a) {
            case 6:
                if (((Bitmap) jyVar.c) != null) {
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
        mi2 mi2Var = this.h1;
        if (i2 != 5 && (findFocus = mi2Var.findFocus()) != null) {
            findFocus.clearFocus();
            ul.v1(findFocus);
        }
        if (i2 != 3) {
            ((ko2) mi2Var.b).a(i);
        }
        if (i2 != 0) {
            jo2 jo2Var = (jo2) mi2Var.c;
            boolean z = i2 != 1;
            jo2Var.n.l1 = i;
            float[] fArr = jo2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                jo2Var.d = f - (f2 <= 0.5f ? 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f) : ez6.B(1.0f, f2, 0.22f, 1.0f));
                jo2Var.e = fArr[0] / 360.0f;
            }
            jo2Var.invalidate();
        }
        if (i2 != 1) {
            fo2 fo2Var = this.j1;
            fo2Var.c = Color.alpha(i) / 255.0f;
            fo2Var.a();
            fo2Var.invalidate();
        }
        no2 no2Var = (no2) mi2Var.d;
        no2Var.e = true;
        no2Var.a.b();
        no2Var.b.b();
        no2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = no2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(no2Var.f.l1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        no2Var.e = false;
    }
}
