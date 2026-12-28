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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class po2 extends dz0 {
    public static final /* synthetic */ int s1 = 0;
    public final mi2 k1;
    public final ImageView l1;
    public final go2 m1;
    private Path n1;
    public int o1;
    public ov2 p1;
    public cz q1;
    public boolean r1;

    public po2(Context context, wie wieVar) {
        super(1, wieVar, context, true);
        this.n1 = new Path();
        E(-14342875);
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.t0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, nm.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setImageResource(R.drawable.picker);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(aje.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new gd1((Object) this, (Object) context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.ic_ab_done);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(aje.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new o81(this, (byte) 18));
        go2 go2Var = new go2(this, context);
        this.m1 = go2Var;
        go2Var.c = 1.0f;
        go2Var.a();
        go2Var.invalidate();
        mi2 mi2Var = new mi2(context, (byte) 2);
        mi2Var.setOrientation(1);
        lo2 lo2Var = new lo2(this, context);
        mi2Var.b = lo2Var;
        lo2Var.a(this.o1);
        mi2Var.c = new ko2(this, context);
        mi2Var.d = new oo2(this, context);
        ho2 ho2Var = new ho2(context, this.K0);
        ho2Var.setAdapter(new io2(mi2Var, (byte) 0));
        mi2Var.addView(ho2Var, nqh.l(1.0f, -1, 0));
        mi2Var.addView(go2Var, nqh.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, nqh.o(28, 28));
        linearLayout2.addView(ho2Var.l(8, false), nqh.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, nqh.o(28, 28));
        mi2Var.addView(linearLayout2, nqh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = mi2Var;
        linearLayout.addView(mi2Var, nqh.o(-1, 0));
        fo2 fo2Var = new fo2(this, context, linearLayout);
        fo2Var.addView(linearLayout);
        this.Q = fo2Var;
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
        mi2 mi2Var = this.k1;
        if (i2 != 5 && (findFocus = mi2Var.findFocus()) != null) {
            findFocus.clearFocus();
            nm.x1(findFocus);
        }
        if (i2 != 3) {
            ((lo2) mi2Var.b).a(i);
        }
        if (i2 != 0) {
            ko2 ko2Var = (ko2) mi2Var.c;
            boolean z = i2 != 1;
            ko2Var.n.o1 = i;
            float[] fArr = ko2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                ko2Var.d = f - (f2 <= 0.5f ? 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f) : g59.d(1.0f, f2, 0.22f, 1.0f));
                ko2Var.e = fArr[0] / 360.0f;
            }
            ko2Var.invalidate();
        }
        if (i2 != 1) {
            go2 go2Var = this.m1;
            go2Var.c = Color.alpha(i) / 255.0f;
            go2Var.a();
            go2Var.invalidate();
        }
        oo2 oo2Var = (oo2) mi2Var.d;
        oo2Var.e = true;
        oo2Var.a.b();
        oo2Var.b.b();
        oo2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = oo2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(oo2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        oo2Var.e = false;
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        ov2 ov2Var = this.p1;
        if (ov2Var != null) {
            ov2Var.accept(Integer.valueOf(this.o1));
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        cz czVar = this.q1;
        boolean z = false;
        switch (czVar.a) {
            case 6:
                if (((Bitmap) czVar.c) != null) {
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
