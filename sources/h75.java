// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h75 extends FrameLayout implements tqb {
    public static final /* synthetic */ int h = 0;
    public final gn a;
    public final sj b;
    public final FrameLayout.LayoutParams c;
    public final wqb d;
    public int e;
    public boolean f;

    public h75(int i, wqb wqbVar, Context context) {
        super(context);
        this.e = 32;
        this.d = wqbVar;
        asb.h(brb.e7, wqbVar, this);
        gn gnVar = new gn(getContext());
        this.a = gnVar;
        boolean z = true;
        gnVar.setTextSize(1, 14.0f);
        gnVar.setTypeface(hm.o());
        int i2 = brb.f7;
        asb.X(gnVar, i2, wqbVar);
        gnVar.setGravity((nd6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(gnVar, dve.d(-1, -1.0f, (nd6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        sj sjVar = new sj(getContext(), z, z, z, (byte) 2);
        this.b = sjVar;
        sjVar.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        sjVar.b(0.9f, 420L, r53.h);
        sjVar.setTextSize(hm.L(14.0f));
        asb.U(sjVar, i2, wqbVar);
        sjVar.setGravity(nd6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(sjVar, d);
        WeakHashMap weakHashMap = lkc.a;
        new zjc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        sj sjVar = this.b;
        sjVar.c(charSequence, true, true);
        sjVar.setOnClickListener(onClickListener);
        sjVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        sj sjVar = this.b;
        sjVar.c(charSequence2, false, true);
        sjVar.setOnClickListener(onClickListener);
        sjVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(this.e), TLObject.FLAG_30));
    }

    public void setLayerHeight(int i) {
        this.e = i;
        requestLayout();
    }

    public void setNoBackground(boolean z) {
        this.f = z;
        updateColors();
    }

    public void setRightText(CharSequence charSequence) {
        sj sjVar = this.b;
        sjVar.c(charSequence, true, true);
        sjVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int L = hm.L(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = L;
        layoutParams.rightMargin = hm.L(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        sj sjVar = this.b;
        sjVar.setVisibility(8);
        sjVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        gn gnVar = this.a;
        wqb wqbVar = this.d;
        asb.X(gnVar, i, wqbVar);
        asb.U(this.b, i, wqbVar);
    }

    @Override // tqb
    public final void updateColors() {
        boolean z = this.f;
        wqb wqbVar = this.d;
        setBackgroundColor(z ? 0 : brb.v0(brb.e7, wqbVar));
        int i = brb.f7;
        this.a.setTextColor(brb.v0(i, wqbVar));
        this.b.setTextColor(brb.v0(i, wqbVar));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public h75(Context context, wqb wqbVar) {
        this(16, wqbVar, context);
    }
}
