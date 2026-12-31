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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements tue {
    public final wf0 a;
    public final kpa b;
    public final kpa c;
    public final nd0 d;
    public final ImageView e;
    public iqb f;
    public boolean h;
    public final int n;
    public final xg2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = zhf.w0;
        this.d = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(24.0f));
        boolean z2 = rf6.a0;
        addView(wf0Var, g2i.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            xg2 xg2Var = new xg2(21, null, context);
            this.r = xg2Var;
            xg2Var.b(-1, ave.X5, ave.e7);
            xg2Var.setDrawUnchecked(false);
            xg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = rf6.a0;
            addView(xg2Var, g2i.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        bwe.W(kpaVar, ave.A6, null);
        kpaVar.setTextSize(17);
        kpaVar.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z4 = rf6.a0;
        addView(kpaVar, g2i.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.c = kpaVar2;
        kpaVar2.setTextSize(14);
        int i2 = ave.s6;
        bwe.W(kpaVar2, i2, null);
        kpaVar2.setLinkTextColor(ave.v0(null, ave.D6, false));
        kpaVar2.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z5 = rf6.a0;
        addView(kpaVar2, g2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i3, false), 1, -1);
        xve M = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        bwe.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = rf6.a0;
        addView(imageView, g2i.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(boolean z, iqb iqbVar) {
        String k = c50.k(new StringBuilder(), gg7.w1(this.n).S2, "/");
        this.f = iqbVar;
        nd0 nd0Var = this.d;
        nd0Var.o(iqbVar);
        this.b.l(iqbVar.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + gd2.K(false, iqbVar));
        spannableStringBuilder.setSpan(new eff("", (qte) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.g(iqbVar, nd0Var);
        this.h = z;
    }

    public iqb getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public kpa getNameTextView() {
        return this.b;
    }

    public kpa getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M((this.h ? 12 : 0) + 60), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = ave.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + ave.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            iqb iqbVar = this.f;
            if (iqbVar != null) {
                this.d.o(iqbVar);
                this.a.invalidate();
            }
        }
        kpa kpaVar = this.c;
        if (kpaVar != null) {
            kpaVar.setLinkTextColor(ave.v0(null, ave.D6, false));
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
