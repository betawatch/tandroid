// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p75 extends FrameLayout implements qrb {
    public static final /* synthetic */ int h = 0;
    public final gm a;
    public final si b;
    public final FrameLayout.LayoutParams c;
    public final trb d;
    public int e;
    public boolean f;

    public p75(int i, trb trbVar, Context context) {
        super(context);
        this.e = 32;
        this.d = trbVar;
        vsb.h(xrb.e7, trbVar, this);
        gm gmVar = new gm(getContext());
        this.a = gmVar;
        boolean z = true;
        gmVar.setTextSize(1, 14.0f);
        gmVar.setTypeface(hl.o());
        int i2 = xrb.f7;
        vsb.X(gmVar, i2, trbVar);
        gmVar.setGravity((xd6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(gmVar, rwe.d(-1, -1.0f, (xd6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        si siVar = new si(getContext(), z, z, z, (byte) 2);
        this.b = siVar;
        siVar.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        siVar.b(0.9f, 420L, v43.h);
        siVar.setTextSize(hl.M(14.0f));
        vsb.U(siVar, i2, trbVar);
        siVar.setGravity(xd6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(siVar, d);
        WeakHashMap weakHashMap = hlc.a;
        new vkc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        si siVar = this.b;
        siVar.c(charSequence, true, true);
        siVar.setOnClickListener(onClickListener);
        siVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        si siVar = this.b;
        siVar.c(charSequence2, false, true);
        siVar.setOnClickListener(onClickListener);
        siVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(this.e), TLObject.FLAG_30));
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
        si siVar = this.b;
        siVar.c(charSequence, true, true);
        siVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = hl.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = hl.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        si siVar = this.b;
        siVar.setVisibility(8);
        siVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        gm gmVar = this.a;
        trb trbVar = this.d;
        vsb.X(gmVar, i, trbVar);
        vsb.U(this.b, i, trbVar);
    }

    @Override // qrb
    public final void updateColors() {
        boolean z = this.f;
        trb trbVar = this.d;
        setBackgroundColor(z ? 0 : xrb.v0(xrb.e7, trbVar));
        int i = xrb.f7;
        this.a.setTextColor(xrb.v0(i, trbVar));
        this.b.setTextColor(xrb.v0(i, trbVar));
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public p75(Context context, trb trbVar) {
        this(16, trbVar, context);
    }
}
