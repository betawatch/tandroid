// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class m85 extends FrameLayout implements xsb {
    public static final /* synthetic */ int h = 0;
    public final fm a;
    public final ri b;
    public final FrameLayout.LayoutParams c;
    public final atb d;
    public int e;
    public boolean f;

    public m85(int i, atb atbVar, Context context) {
        super(context);
        this.e = 32;
        this.d = atbVar;
        cub.h(etb.e7, atbVar, this);
        fm fmVar = new fm(getContext());
        this.a = fmVar;
        boolean z = true;
        fmVar.setTextSize(1, 14.0f);
        fmVar.setTypeface(gl.o());
        int i2 = etb.f7;
        cub.X(fmVar, i2, atbVar);
        fmVar.setGravity((ue6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(fmVar, vxe.d(-1, -1.0f, (ue6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        ri riVar = new ri(getContext(), z, z, z, (byte) 2);
        this.b = riVar;
        riVar.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        riVar.b(0.9f, 420L, q53.h);
        riVar.setTextSize(gl.M(14.0f));
        cub.U(riVar, i2, atbVar);
        riVar.setGravity(ue6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = vxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(riVar, d);
        WeakHashMap weakHashMap = pmc.a;
        new dmc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        ri riVar = this.b;
        riVar.c(charSequence, true, true);
        riVar.setOnClickListener(onClickListener);
        riVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        ri riVar = this.b;
        riVar.c(charSequence2, false, true);
        riVar.setOnClickListener(onClickListener);
        riVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.e), TLObject.FLAG_30));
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
        ri riVar = this.b;
        riVar.c(charSequence, true, true);
        riVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = gl.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = gl.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        ri riVar = this.b;
        riVar.setVisibility(8);
        riVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        fm fmVar = this.a;
        atb atbVar = this.d;
        cub.X(fmVar, i, atbVar);
        cub.U(this.b, i, atbVar);
    }

    @Override // xsb
    public final void updateColors() {
        boolean z = this.f;
        atb atbVar = this.d;
        setBackgroundColor(z ? 0 : etb.v0(etb.e7, atbVar));
        int i = etb.f7;
        this.a.setTextColor(etb.v0(i, atbVar));
        this.b.setTextColor(etb.v0(i, atbVar));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public m85(Context context, atb atbVar) {
        this(16, atbVar, context);
    }
}
