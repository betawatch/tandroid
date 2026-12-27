// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class bda extends FrameLayout implements ypd {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final ad d;
    public final bqd e;

    public bda(Context context, float f, bqd bqdVar) {
        super(context);
        this.e = bqdVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(fqd.Z(an.M(18.0f), fqd.u0(fqd.I5, bqdVar)));
        addView(view, hyg.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        hrd.s(imageView, fqd.K5, bqdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, hyg.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 4);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = an.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, hyg.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new py8(this, (byte) 22));
        ad adVar = new ad(this, context);
        this.d = adVar;
        adVar.setTextSize(1, 16.0f);
        hrd.D(adVar, fqd.J5, bqdVar);
        hrd.X(adVar, fqd.L5, bqdVar);
        adVar.setBackgroundDrawable(null);
        adVar.setPadding(0, 0, 0, 0);
        adVar.setMaxLines(1);
        adVar.setLines(1);
        adVar.setSingleLine(true);
        adVar.setGravity(hyg.y() | 16);
        adVar.setImeOptions(268435459);
        hrd.l(adVar, 30, fqd.vi, bqdVar);
        adVar.setCursorSize(an.M(20.0f));
        adVar.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(adVar, hyg.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        adVar.addTextChangedListener(new gs6(this, (byte) 12));
        adVar.setOnEditorActionListener(new t6(this, (byte) 24));
    }

    public abstract void a(String str);

    public zn2 getProgressDrawable() {
        return this.c;
    }

    public View getSearchBackground() {
        return this.a;
    }

    public EditTextBoldCursor getSearchEditText() {
        return this.d;
    }

    public void setHint(String str) {
        this.d.setHint(str);
    }

    @Override // ypd
    public final void updateColors() {
        View view = this.a;
        if (view != null) {
            try {
                fqd.B1(fqd.u0(fqd.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
