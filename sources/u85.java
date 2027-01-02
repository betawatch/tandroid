// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u85 extends FrameLayout implements xue {
    public static final /* synthetic */ int h = 0;
    public final on a;
    public final ek b;
    public final FrameLayout.LayoutParams c;
    public final ave d;
    public int e;
    public boolean f;

    public u85(int i, ave aveVar, Context context) {
        super(context);
        this.e = 32;
        this.d = aveVar;
        fwe.h(eve.Y6, aveVar, this);
        on onVar = new on(getContext());
        this.a = onVar;
        boolean z = true;
        onVar.setTextSize(1, 14.0f);
        onVar.setTypeface(pm.o());
        int i2 = eve.Z6;
        fwe.X(onVar, i2, aveVar);
        onVar.setGravity((md6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(onVar, f2i.d(-1, -1.0f, (md6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        ek ekVar = new ek(getContext(), z, z, z, (byte) 2);
        this.b = ekVar;
        ekVar.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        ekVar.b(0.9f, 420L, q33.h);
        ekVar.setTextSize(pm.M(14.0f));
        fwe.U(ekVar, i2, aveVar);
        ekVar.setGravity(md6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = f2i.d(-2, -1.0f, (md6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ekVar, d);
        WeakHashMap weakHashMap = eqf.a;
        new spf(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        ek ekVar = this.b;
        ekVar.c(charSequence, true, true);
        ekVar.setOnClickListener(onClickListener);
        ekVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        ek ekVar = this.b;
        ekVar.c(charSequence2, false, true);
        ekVar.setOnClickListener(onClickListener);
        ekVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.e), TLObject.FLAG_30));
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
        ek ekVar = this.b;
        ekVar.c(charSequence, true, true);
        ekVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = pm.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = pm.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        ek ekVar = this.b;
        ekVar.setVisibility(8);
        ekVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        on onVar = this.a;
        ave aveVar = this.d;
        fwe.X(onVar, i, aveVar);
        fwe.U(this.b, i, aveVar);
    }

    @Override // xue
    public final void updateColors() {
        boolean z = this.f;
        ave aveVar = this.d;
        setBackgroundColor(z ? 0 : eve.u0(eve.Y6, aveVar));
        int i = eve.Z6;
        this.a.setTextColor(eve.u0(i, aveVar));
        this.b.setTextColor(eve.u0(i, aveVar));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public u85(Context context, ave aveVar) {
        this(16, aveVar, context);
    }
}
