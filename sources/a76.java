// default package

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a76 extends FrameLayout {
    public TextView a;

    public void setCellHeight(int i) {
        setLayoutParams(new ViewGroup.LayoutParams(pl.M(54.0f), i));
    }

    public void setLetter(String str) {
        this.a.setText(str.toUpperCase());
    }

    public void setLetterProgress(float f) {
        TextView textView = this.a;
        textView.setAlpha(f);
        float f2 = (0.4f * f) + 0.6f;
        textView.setScaleX(f2);
        textView.setScaleY(f2);
        textView.setTranslationX((1.0f - f) * (-pl.M(10.0f)));
    }

    public void setLetterTextSize(float f) {
        this.a.setTextSize(1, f);
    }
}
