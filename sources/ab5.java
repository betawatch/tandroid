// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ab5 extends FrameLayout implements bwb {
    public static final /* synthetic */ int h = 0;
    public final zm a;
    public final lj b;
    public final FrameLayout.LayoutParams c;
    public final ewb d;
    public int e;
    public boolean f;

    public ab5(int i, ewb ewbVar, Context context) {
        super(context);
        this.e = 32;
        this.d = ewbVar;
        hxb.h(jwb.e7, ewbVar, this);
        zm zmVar = new zm(getContext());
        this.a = zmVar;
        boolean z = true;
        zmVar.setTextSize(1, 14.0f);
        zmVar.setTypeface(am.o());
        int i2 = jwb.f7;
        hxb.X(zmVar, i2, ewbVar);
        zmVar.setGravity((jh6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(zmVar, b1f.d(-1, -1.0f, (jh6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        lj ljVar = new lj(getContext(), z, z, z, (byte) 2);
        this.b = ljVar;
        ljVar.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        ljVar.b(0.9f, 420L, r63.h);
        ljVar.setTextSize(am.M(14.0f));
        hxb.U(ljVar, i2, ewbVar);
        ljVar.setGravity(jh6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = b1f.d(-2, -1.0f, (jh6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ljVar, d);
        WeakHashMap weakHashMap = qpc.a;
        new epc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        lj ljVar = this.b;
        ljVar.c(charSequence, true, true);
        ljVar.setOnClickListener(onClickListener);
        ljVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        lj ljVar = this.b;
        ljVar.c(charSequence2, false, true);
        ljVar.setOnClickListener(onClickListener);
        ljVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(this.e), TLObject.FLAG_30));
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
        lj ljVar = this.b;
        ljVar.c(charSequence, true, true);
        ljVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = am.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = am.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        lj ljVar = this.b;
        ljVar.setVisibility(8);
        ljVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        zm zmVar = this.a;
        ewb ewbVar = this.d;
        hxb.X(zmVar, i, ewbVar);
        hxb.U(this.b, i, ewbVar);
    }

    @Override // bwb
    public final void updateColors() {
        boolean z = this.f;
        ewb ewbVar = this.d;
        setBackgroundColor(z ? 0 : jwb.w0(jwb.e7, ewbVar));
        int i = jwb.f7;
        this.a.setTextColor(jwb.w0(i, ewbVar));
        this.b.setTextColor(jwb.w0(i, ewbVar));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public ab5(Context context, ewb ewbVar) {
        this(16, ewbVar, context);
    }
}
