// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class og5 extends FrameLayout implements c6c {
    public static final /* synthetic */ int h = 0;
    public final bn a;
    public final nj b;
    public final FrameLayout.LayoutParams c;
    public final f6c d;
    public int e;
    public boolean f;

    public og5(int i, f6c f6cVar, Context context) {
        super(context);
        this.e = 32;
        this.d = f6cVar;
        m7c.h(j6c.Y6, f6cVar, this);
        bn bnVar = new bn(getContext());
        this.a = bnVar;
        boolean z = true;
        bnVar.setTextSize(1, 14.0f);
        bnVar.setTypeface(cm.o());
        int i2 = j6c.Z6;
        m7c.X(bnVar, i2, f6cVar);
        bnVar.setGravity((on6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(bnVar, zdf.d(-1, -1.0f, (on6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        nj njVar = new nj(getContext(), z, z, z, (byte) 2);
        this.b = njVar;
        njVar.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        njVar.b(0.9f, 420L, i83.h);
        njVar.setTextSize(cm.M(14.0f));
        m7c.U(njVar, i2, f6cVar);
        njVar.setGravity(on6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = zdf.d(-2, -1.0f, (on6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(njVar, d);
        WeakHashMap weakHashMap = c2d.a;
        new q1d(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        nj njVar = this.b;
        njVar.c(charSequence, true, true);
        njVar.setOnClickListener(onClickListener);
        njVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        nj njVar = this.b;
        njVar.c(charSequence2, false, true);
        njVar.setOnClickListener(onClickListener);
        njVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(this.e), TLObject.FLAG_30));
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
        nj njVar = this.b;
        njVar.c(charSequence, true, true);
        njVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = cm.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = cm.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        nj njVar = this.b;
        njVar.setVisibility(8);
        njVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        bn bnVar = this.a;
        f6c f6cVar = this.d;
        m7c.X(bnVar, i, f6cVar);
        m7c.U(this.b, i, f6cVar);
    }

    @Override // c6c
    public final void updateColors() {
        boolean z = this.f;
        f6c f6cVar = this.d;
        setBackgroundColor(z ? 0 : j6c.u0(j6c.Y6, f6cVar));
        int i = j6c.Z6;
        this.a.setTextColor(j6c.u0(i, f6cVar));
        this.b.setTextColor(j6c.u0(i, f6cVar));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public og5(Context context, f6c f6cVar) {
        this(16, f6cVar, context);
    }
}
