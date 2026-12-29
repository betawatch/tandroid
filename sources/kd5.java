// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kd5 extends FrameLayout implements rle {
    public static final /* synthetic */ int h = 0;
    public final mn a;
    public final ck b;
    public final FrameLayout.LayoutParams c;
    public final ule d;
    public int e;
    public boolean f;

    public kd5(int i, ule uleVar, Context context) {
        super(context);
        this.e = 32;
        this.d = uleVar;
        ane.h(yle.Y6, uleVar, this);
        mn mnVar = new mn(getContext());
        this.a = mnVar;
        boolean z = true;
        mnVar.setTextSize(1, 14.0f);
        mnVar.setTypeface(nm.o());
        int i2 = yle.Z6;
        ane.X(mnVar, i2, uleVar);
        mnVar.setGravity((fj6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(mnVar, euh.d(-1, -1.0f, (fj6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        ck ckVar = new ck(getContext(), z, z, z, (byte) 2);
        this.b = ckVar;
        ckVar.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        ckVar.b(0.9f, 420L, i63.h);
        ckVar.setTextSize(nm.M(14.0f));
        ane.U(ckVar, i2, uleVar);
        ckVar.setGravity(fj6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = euh.d(-2, -1.0f, (fj6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ckVar, d);
        WeakHashMap weakHashMap = cif.a;
        new qhf(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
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
        ule uleVar = this.d;
        ane.X(mnVar, i, uleVar);
        ane.U(this.b, i, uleVar);
    }

    @Override // rle
    public final void updateColors() {
        boolean z = this.f;
        ule uleVar = this.d;
        setBackgroundColor(z ? 0 : yle.u0(yle.Y6, uleVar));
        int i = yle.Z6;
        this.a.setTextColor(yle.u0(i, uleVar));
        this.b.setTextColor(yle.u0(i, uleVar));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public kd5(Context context, ule uleVar) {
        this(16, uleVar, context);
    }
}
