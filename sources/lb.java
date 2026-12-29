// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lb extends FrameLayout implements rle {
    public final cg0 a;
    public final bwa b;
    public final bwa c;
    public final sd0 d;
    public final ImageView e;
    public bxb f;
    public boolean h;
    public final int n;
    public final ki2 r;
    public int s;

    public lb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = t9f.w0;
        this.d = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z2 = fj6.a0;
        addView(cg0Var, euh.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            ki2 ki2Var = new ki2(21, null, context);
            this.r = ki2Var;
            ki2Var.b(-1, yle.X5, yle.e7);
            ki2Var.setDrawUnchecked(false);
            ki2Var.setDrawBackgroundAsArc(3);
            boolean z3 = fj6.a0;
            addView(ki2Var, euh.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setTextSize(17);
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z4 = fj6.a0;
        addView(bwaVar, euh.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        bwa bwaVar2 = new bwa(context);
        this.c = bwaVar2;
        bwaVar2.setTextSize(14);
        int i2 = yle.s6;
        ane.W(bwaVar2, i2, null);
        bwaVar2.setLinkTextColor(yle.v0(null, yle.D6, false));
        bwaVar2.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z5 = fj6.a0;
        addView(bwaVar2, euh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.v0(null, i3, false), 1, -1);
        wme M = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, null);
        ane.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = fj6.a0;
        addView(imageView, euh.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(bxb bxbVar, boolean z) {
        String k = h50.k(new StringBuilder(), mk7.w1(this.n).S2, "/");
        this.f = bxbVar;
        sd0 sd0Var = this.d;
        sd0Var.o(bxbVar);
        this.b.l(bxbVar.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + qe2.K(bxbVar, false));
        spannableStringBuilder.setSpan(new z6f("", (oke) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(bxbVar, sd0Var);
        this.h = z;
    }

    public bxb getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public bwa getNameTextView() {
        return this.b;
    }

    public bwa getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // rle
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = yle.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + yle.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            bxb bxbVar = this.f;
            if (bxbVar != null) {
                this.d.o(bxbVar);
                this.a.invalidate();
            }
        }
        bwa bwaVar = this.c;
        if (bwaVar != null) {
            bwaVar.setLinkTextColor(yle.v0(null, yle.D6, false));
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
