// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bl4 extends ImageView implements cl4 {
    @Override // cl4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(im2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
