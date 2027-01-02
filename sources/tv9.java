// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class tv9 extends FrameLayout implements xue {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final yc d;
    public final ave e;

    public tv9(Context context, float f, ave aveVar) {
        super(context);
        this.e = aveVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(eve.Z(pm.M(18.0f), eve.u0(eve.I5, aveVar)));
        addView(view, f2i.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        fwe.s(imageView, eve.K5, aveVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, f2i.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 4);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = pm.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, f2i.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        byte b = 22;
        imageView2.setOnClickListener(new cl8(this, b));
        yc ycVar = new yc(this, context);
        this.d = ycVar;
        ycVar.setTextSize(1, 16.0f);
        fwe.D(ycVar, eve.J5, aveVar);
        fwe.X(ycVar, eve.L5, aveVar);
        ycVar.setBackgroundDrawable(null);
        ycVar.setPadding(0, 0, 0, 0);
        ycVar.setMaxLines(1);
        ycVar.setLines(1);
        ycVar.setSingleLine(true);
        ycVar.setGravity(f2i.y() | 16);
        ycVar.setImeOptions(268435459);
        fwe.l(ycVar, 30, eve.vi, aveVar);
        ycVar.setCursorSize(pm.M(20.0f));
        ycVar.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(ycVar, f2i.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        ycVar.addTextChangedListener(new jx4(this, b));
        ycVar.setOnEditorActionListener(new u6(this, (byte) 24));
    }

    public abstract void a(String str);

    public dj2 getProgressDrawable() {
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

    @Override // xue
    public final void updateColors() {
        View view = this.a;
        if (view != null) {
            try {
                eve.B1(eve.u0(eve.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
