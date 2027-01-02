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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nb extends FrameLayout implements xue {
    public final vf0 a;
    public final nka b;
    public final nka c;
    public final md0 d;
    public final ImageView e;
    public jlb f;
    public boolean h;
    public final int n;
    public final cg2 r;
    public int s;

    public nb(Context context, View.OnClickListener onClickListener, boolean z, int i) {
        super(context);
        this.n = yhf.w0;
        this.d = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(24.0f));
        boolean z2 = md6.a0;
        addView(vf0Var, f2i.d(48, 48.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 12, 6.0f, z2 ? i + 12 : 0.0f, 6.0f));
        if (z) {
            cg2 cg2Var = new cg2(21, null, context);
            this.r = cg2Var;
            cg2Var.b(-1, eve.X5, eve.e7);
            cg2Var.setDrawUnchecked(false);
            cg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = md6.a0;
            addView(cg2Var, f2i.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i + 42, 32.0f, z3 ? i + 42 : 0.0f, 0.0f));
        }
        nka nkaVar = new nka(context);
        this.b = nkaVar;
        fwe.W(nkaVar, eve.A6, null);
        nkaVar.setTextSize(17);
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z4 = md6.a0;
        addView(nkaVar, f2i.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 62 : i + 73, 9.5f, z4 ? i + 73 : 62, 0.0f));
        nka nkaVar2 = new nka(context);
        this.c = nkaVar2;
        nkaVar2.setTextSize(14);
        int i2 = eve.s6;
        fwe.W(nkaVar2, i2, null);
        nkaVar2.setLinkTextColor(eve.v0(null, eve.D6, false));
        nkaVar2.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z5 = md6.a0;
        addView(nkaVar2, f2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 62 : i + 73, 32.5f, z5 ? i + 73 : 62, 6.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_panel_clear);
        imageView.setOnClickListener(onClickListener);
        int i3 = eve.c6;
        km9 d0 = eve.d0(eve.v0(null, i3, false), 1, -1);
        bwe M = fwe.M(i3);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M, null);
        fwe.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z6 = md6.a0;
        addView(imageView, f2i.d(48, 48.0f, (z6 ? 3 : 5) | 48, z6 ? 7.0f : 0.0f, 6.0f, z6 ? 0.0f : 7.0f, 0.0f));
    }

    public final void a(boolean z, jlb jlbVar) {
        String k = b50.k(new StringBuilder(), rd7.w1(this.n).S2, "/");
        this.f = jlbVar;
        md0 md0Var = this.d;
        md0Var.o(jlbVar);
        this.b.l(jlbVar.title, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k + lc2.K(false, jlbVar));
        spannableStringBuilder.setSpan(new dff("", (ute) null), k.length(), spannableStringBuilder.length(), 33);
        this.c.l(spannableStringBuilder, false);
        this.a.h(jlbVar, md0Var);
        this.h = z;
    }

    public jlb getCurrentChannel() {
        return this.f;
    }

    public ImageView getDeleteButton() {
        return this.e;
    }

    public nka getNameTextView() {
        return this.b;
    }

    public nka getStatusTextView() {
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

    @Override // xue
    public final void updateColors() {
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int[] iArr = eve.j8;
                if (i >= iArr.length) {
                    break;
                }
                i2 = (i2 * 31) + eve.v0(null, iArr[i], false);
                i++;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        if (i2 != this.s) {
            this.s = i2;
            jlb jlbVar = this.f;
            if (jlbVar != null) {
                this.d.o(jlbVar);
                this.a.invalidate();
            }
        }
        nka nkaVar = this.c;
        if (nkaVar != null) {
            nkaVar.setLinkTextColor(eve.v0(null, eve.D6, false));
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
