// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i2a extends FrameLayout {
    public final ave a;
    public final TextView b;

    public i2a(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        fwe.h(eve.Y6, aveVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        sr2.s(textView, 1, 14.0f);
        fwe.X(textView, eve.Z6, aveVar);
        textView.setGravity((md6.a0 ? 5 : 3) | 16);
        addView(textView, f2i.d(-1, -1.0f, (md6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        fwe.X(this.b, i, this.a);
    }
}
