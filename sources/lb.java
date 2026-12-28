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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lb extends FrameLayout implements tie {
    public final cg0 a;
    public final hua b;
    public final hua c;
    public final sd0 d;
    public final ImageView e;
    public tub f;
    public boolean h;
    public final int n;
    public final ji2 r;
    public int s;

    public lb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = b6f.w0;
        this.d = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z2 = ki6.a0;
        addView(cg0Var, nqh.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            ji2 ji2Var = new ji2(21, null, context);
            this.r = ji2Var;
            ji2Var.b(-1, aje.X5, aje.e7);
            ji2Var.setDrawUnchecked(false);
            ji2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ki6.a0;
            addView(ji2Var, nqh.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        hua huaVar = new hua(context);
        this.b = huaVar;
        cke.W(huaVar, aje.A6, null);
        huaVar.setTextSize(17);
        huaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z4 = ki6.a0;
        addView(huaVar, nqh.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        hua huaVar2 = new hua(context);
        this.c = huaVar2;
        huaVar2.setTextSize(14);
        int i2 = aje.s6;
        cke.W(huaVar2, i2, null);
        huaVar2.setLinkTextColor(aje.v0(null, aje.D6, false));
        huaVar2.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z5 = ki6.a0;
        addView(huaVar2, nqh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.v0(null, i3, false), 1, -1);
        yje M = cke.M(i3);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, null);
        cke.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = ki6.a0;
        addView(imageView, nqh.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(tub tubVar, boolean z) {
        String k = h50.k(new StringBuilder(), gj7.w1(this.n).S2, "/");
        this.f = tubVar;
        sd0 sd0Var = this.d;
        sd0Var.o(tubVar);
        this.b.l(tubVar.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + pe2.K(tubVar, false));
        spannableStringBuilder.setSpan(new h3f("", (she) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(tubVar, sd0Var);
        this.h = z;
    }

    public tub getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public hua getNameTextView() {
        return this.b;
    }

    public hua getStatusTextView() {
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

    @Override // tie
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = aje.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + aje.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            tub tubVar = this.f;
            if (tubVar != null) {
                this.d.o(tubVar);
                this.a.invalidate();
            }
        }
        hua huaVar = this.c;
        if (huaVar != null) {
            huaVar.setLinkTextColor(aje.v0(null, aje.D6, false));
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
