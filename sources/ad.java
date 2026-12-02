// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ad extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public ad(Context context, atb atbVar) {
        super(context);
        int i = etb.I5;
        Drawable f0 = etb.f0(etb.v0(i, atbVar), 2, -1);
        ytb M = cub.M(i);
        setBackground(f0);
        cub.j(this, f0, null, M, atbVar);
        setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.J5, atbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, vxe.e(-2, 40, (ue6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        cub.X(textView, etb.j5, atbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, vxe.e(-2, -2, (ue6.a0 ? 5 : 3) | 16));
    }

    public final void a(int i, CharSequence charSequence) {
        TextView textView = this.a;
        textView.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0) {
            imageView.setVisibility(4);
            textView.setPadding(0, 0, 0, 0);
        } else {
            imageView.setImageResource(i);
            imageView.setVisibility(0);
            textView.setPadding(ue6.a0 ? 0 : gl.M(56.0f), 0, ue6.a0 ? gl.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
