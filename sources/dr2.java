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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dr2 extends d01 {
    public static final /* synthetic */ int s1 = 0;
    public final yk2 k1;
    public final ImageView l1;
    public final uq2 m1;
    private Path n1;
    public int o1;
    public fy2 p1;
    public rz q1;
    public boolean r1;

    public dr2(Context context, bqd bqdVar) {
        super(1, bqdVar, context, true);
        this.n1 = new Path();
        E(-14342875);
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.t0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-14342875, PorterDuff.Mode.MULTIPLY));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, an.M(16.0f), 0, 0);
        ImageView imageView = new ImageView(context);
        this.l1 = imageView;
        imageView.setImageResource(R.drawable.picker);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setBackground(fqd.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new oe1((Object) this, (Object) context, (byte) 22));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.ic_ab_done);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(fqd.d0(1090519039, 1, -1));
        imageView2.setOnClickListener(new s91(this, (byte) 18));
        uq2 uq2Var = new uq2(this, context);
        this.m1 = uq2Var;
        uq2Var.c = 1.0f;
        uq2Var.a();
        uq2Var.invalidate();
        yk2 yk2Var = new yk2(context, (byte) 2);
        yk2Var.setOrientation(1);
        zq2 zq2Var = new zq2(this, context);
        yk2Var.b = zq2Var;
        zq2Var.a(this.o1);
        yk2Var.c = new yq2(this, context);
        yk2Var.d = new cr2(this, context);
        vq2 vq2Var = new vq2(context, this.K0);
        vq2Var.setAdapter(new wq2(yk2Var, (byte) 0));
        yk2Var.addView(vq2Var, hyg.l(1.0f, -1, 0));
        yk2Var.addView(uq2Var, hyg.k(12.0f, 0.0f, 12.0f, 0.0f, -1, 48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(imageView, hyg.o(28, 28));
        linearLayout2.addView(vq2Var.k(8, false), hyg.q(-1, 40, 1.0f, 16, 12, 0, 12, 0));
        linearLayout2.addView(imageView2, hyg.o(28, 28));
        yk2Var.addView(linearLayout2, hyg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, 48));
        this.k1 = yk2Var;
        linearLayout.addView(yk2Var, hyg.o(-1, 0));
        tq2 tq2Var = new tq2(this, context, linearLayout);
        tq2Var.addView(linearLayout);
        this.Q = tq2Var;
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
        yk2 yk2Var = this.k1;
        if (i2 != 5 && (findFocus = yk2Var.findFocus()) != null) {
            findFocus.clearFocus();
            an.x1(findFocus);
        }
        if (i2 != 3) {
            ((zq2) yk2Var.b).a(i);
        }
        if (i2 != 0) {
            yq2 yq2Var = (yq2) yk2Var.c;
            boolean z = i2 != 1;
            yq2Var.n.o1 = i;
            float[] fArr = yq2Var.h;
            Color.colorToHSV(i, fArr);
            if (z) {
                float f = (fArr[1] * 0.5f) + 1.0f;
                float f2 = fArr[2];
                yq2Var.d = f - (f2 <= 0.5f ? 1.0f - (((1.0f - f2) * 0.22000003f) + 0.78f) : dd9.d(1.0f, f2, 0.22f, 1.0f));
                yq2Var.e = fArr[0] / 360.0f;
            }
            yq2Var.invalidate();
        }
        if (i2 != 1) {
            uq2 uq2Var = this.m1;
            uq2Var.c = Color.alpha(i) / 255.0f;
            uq2Var.a();
            uq2Var.invalidate();
        }
        cr2 cr2Var = (cr2) yk2Var.d;
        cr2Var.e = true;
        cr2Var.a.b();
        cr2Var.b.b();
        cr2Var.c.b();
        EditTextBoldCursor editTextBoldCursor = cr2Var.d;
        if (!editTextBoldCursor.isFocused()) {
            int selectionStart = editTextBoldCursor.getSelectionStart();
            int selectionEnd = editTextBoldCursor.getSelectionEnd();
            StringBuilder sb = new StringBuilder(Integer.toHexString(cr2Var.f.o1));
            while (sb.length() < 8) {
                sb.insert(0, "0");
            }
            editTextBoldCursor.setText(sb.toString().toUpperCase().substring(2));
            editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        }
        cr2Var.e = false;
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        fy2 fy2Var = this.p1;
        if (fy2Var != null) {
            fy2Var.accept(Integer.valueOf(this.o1));
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        rz rzVar = this.q1;
        boolean z = false;
        switch (rzVar.a) {
            case 6:
                if (((Bitmap) rzVar.c) != null) {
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
