// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class id5 extends FrameLayout implements tie {
    public static final /* synthetic */ int h = 0;
    public final mn a;
    public final ck b;
    public final FrameLayout.LayoutParams c;
    public final wie d;
    public int e;
    public boolean f;

    public id5(int i, wie wieVar, Context context) {
        super(context);
        this.e = 32;
        this.d = wieVar;
        cke.h(aje.Y6, wieVar, this);
        mn mnVar = new mn(getContext());
        this.a = mnVar;
        boolean z = true;
        mnVar.setTextSize(1, 14.0f);
        mnVar.setTypeface(nm.o());
        int i2 = aje.Z6;
        cke.X(mnVar, i2, wieVar);
        mnVar.setGravity((ki6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(mnVar, nqh.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        ck ckVar = new ck(getContext(), z, z, z, (byte) 2);
        this.b = ckVar;
        ckVar.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        ckVar.b(0.9f, 420L, h63.h);
        ckVar.setTextSize(nm.M(14.0f));
        cke.U(ckVar, i2, wieVar);
        ckVar.setGravity(ki6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = nqh.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ckVar, d);
        WeakHashMap weakHashMap = fef.a;
        new tdf(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        ck ckVar = this.b;
        ckVar.c(charSequence, true, true);
        ckVar.setOnClickListener(onClickListener);
        ckVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        ck ckVar = this.b;
        ckVar.c(charSequence2, false, true);
        ckVar.setOnClickListener(onClickListener);
        ckVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.e), TLObject.FLAG_30));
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
        ck ckVar = this.b;
        ckVar.c(charSequence, true, true);
        ckVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = nm.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = nm.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        ck ckVar = this.b;
        ckVar.setVisibility(8);
        ckVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        mn mnVar = this.a;
        wie wieVar = this.d;
        cke.X(mnVar, i, wieVar);
        cke.U(this.b, i, wieVar);
    }

    @Override // tie
    public final void updateColors() {
        boolean z = this.f;
        wie wieVar = this.d;
        setBackgroundColor(z ? 0 : aje.u0(aje.Y6, wieVar));
        int i = aje.Z6;
        this.a.setTextColor(aje.u0(i, wieVar));
        this.b.setTextColor(aje.u0(i, wieVar));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public id5(Context context, wie wieVar) {
        this(16, wieVar, context);
    }
}
