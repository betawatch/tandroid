// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class h95 extends FrameLayout implements ptb {
    public static final /* synthetic */ int h = 0;
    public final nm a;
    public final zi b;
    public final FrameLayout.LayoutParams c;
    public final stb d;
    public int e;
    public boolean f;

    public h95(int i, stb stbVar, Context context) {
        super(context);
        this.e = 32;
        this.d = stbVar;
        vub.h(xtb.e7, stbVar, this);
        nm nmVar = new nm(getContext());
        this.a = nmVar;
        boolean z = true;
        nmVar.setTextSize(1, 14.0f);
        nmVar.setTypeface(ol.o());
        int i2 = xtb.f7;
        vub.X(nmVar, i2, stbVar);
        nmVar.setGravity((pf6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(nmVar, tye.d(-1, -1.0f, (pf6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        zi ziVar = new zi(getContext(), z, z, z, (byte) 2);
        this.b = ziVar;
        ziVar.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        ziVar.b(0.9f, 420L, j63.h);
        ziVar.setTextSize(ol.M(14.0f));
        vub.U(ziVar, i2, stbVar);
        ziVar.setGravity(pf6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = tye.d(-2, -1.0f, (pf6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ziVar, d);
        WeakHashMap weakHashMap = knc.a;
        new ymc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        zi ziVar = this.b;
        ziVar.c(charSequence, true, true);
        ziVar.setOnClickListener(onClickListener);
        ziVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        zi ziVar = this.b;
        ziVar.c(charSequence2, false, true);
        ziVar.setOnClickListener(onClickListener);
        ziVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(this.e), TLObject.FLAG_30));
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
        zi ziVar = this.b;
        ziVar.c(charSequence, true, true);
        ziVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = ol.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = ol.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        zi ziVar = this.b;
        ziVar.setVisibility(8);
        ziVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        nm nmVar = this.a;
        stb stbVar = this.d;
        vub.X(nmVar, i, stbVar);
        vub.U(this.b, i, stbVar);
    }

    @Override // ptb
    public final void updateColors() {
        boolean z = this.f;
        stb stbVar = this.d;
        setBackgroundColor(z ? 0 : xtb.v0(xtb.e7, stbVar));
        int i = xtb.f7;
        this.a.setTextColor(xtb.v0(i, stbVar));
        this.b.setTextColor(xtb.v0(i, stbVar));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public h95(Context context, stb stbVar) {
        this(16, stbVar, context);
    }
}
