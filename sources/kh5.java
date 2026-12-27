// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kh5 extends FrameLayout implements ypd {
    public static final /* synthetic */ int h = 0;
    public final zn a;
    public final mk b;
    public final FrameLayout.LayoutParams c;
    public final bqd d;
    public int e;
    public boolean f;

    public kh5(int i, bqd bqdVar, Context context) {
        super(context);
        this.e = 32;
        this.d = bqdVar;
        hrd.h(fqd.Y6, bqdVar, this);
        zn znVar = new zn(getContext());
        this.a = znVar;
        boolean z = true;
        znVar.setTextSize(1, 14.0f);
        znVar.setTypeface(an.o());
        int i2 = fqd.Z6;
        hrd.X(znVar, i2, bqdVar);
        znVar.setGravity((oo6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(znVar, hyg.d(-1, -1.0f, (oo6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        mk mkVar = new mk(getContext(), z, z, z, (byte) 2);
        this.b = mkVar;
        mkVar.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        mkVar.b(0.9f, 420L, c93.h);
        mkVar.setTextSize(an.M(14.0f));
        hrd.U(mkVar, i2, bqdVar);
        mkVar.setGravity(oo6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = hyg.d(-2, -1.0f, (oo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(mkVar, d);
        WeakHashMap weakHashMap = dme.a;
        new rle(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        mk mkVar = this.b;
        mkVar.c(charSequence, true, true);
        mkVar.setOnClickListener(onClickListener);
        mkVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        mk mkVar = this.b;
        mkVar.c(charSequence2, false, true);
        mkVar.setOnClickListener(onClickListener);
        mkVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.e), TLObject.FLAG_30));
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
        mk mkVar = this.b;
        mkVar.c(charSequence, true, true);
        mkVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = an.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = an.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        mk mkVar = this.b;
        mkVar.setVisibility(8);
        mkVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        zn znVar = this.a;
        bqd bqdVar = this.d;
        hrd.X(znVar, i, bqdVar);
        hrd.U(this.b, i, bqdVar);
    }

    @Override // ypd
    public final void updateColors() {
        boolean z = this.f;
        bqd bqdVar = this.d;
        setBackgroundColor(z ? 0 : fqd.u0(fqd.Y6, bqdVar));
        int i = fqd.Z6;
        this.a.setTextColor(fqd.u0(i, bqdVar));
        this.b.setTextColor(fqd.u0(i, bqdVar));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public kh5(Context context, bqd bqdVar) {
        this(16, bqdVar, context);
    }
}
