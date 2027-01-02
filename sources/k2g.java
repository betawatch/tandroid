// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class k2g extends FrameLayout {
    public final ave a;
    public final FrameLayout b;
    public final md0 c;
    public final vf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final j2g h;
    public final ImageView n;
    public w8d r;
    public String s;

    public k2g(ave aveVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new md0((ave) null);
        this.a = aveVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, f2i.c(-1.0f, -1));
        int i = eve.U6;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(i, aveVar);
        int i2 = eve.c6;
        km9 X = eve.X(u0, eve.s(u02, eve.u0(i2, aveVar)), pm.M(32.0f), pm.M(32.0f));
        bwe M = fwe.M(i);
        bwe p = fwe.p(i, i2);
        frameLayout.setBackground(X);
        fwe.j(frameLayout, X, M, p, aveVar);
        bai.b(this, 0.02f, 1.2f);
        vf0 vf0Var = new vf0(context);
        this.d = vf0Var;
        vf0Var.setRoundRadius(pm.M(18.0f));
        frameLayout.addView(vf0Var, f2i.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, eve.A6, aveVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pm.o());
        frameLayout.addView(textView, f2i.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        j2g j2gVar = new j2g(this, context);
        this.h = j2gVar;
        frameLayout.addView(j2gVar, f2i.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg2_help);
        fwe.s(imageView, eve.x6, aveVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new xh((Object) this, (Object) aveVar, (Object) runnable, (Object) runnable2, (byte) 22));
    }

    public final void a(w8d w8dVar, String str) {
        w8d w8dVar2 = this.r;
        boolean z = (w8dVar2 == null ? 0L : w8dVar2.id) != (w8dVar != null ? w8dVar.id : 0L);
        this.r = w8dVar;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        w8d w8dVar3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        j2g j2gVar = this.h;
        vf0 vf0Var = this.d;
        if (w8dVar3 != null) {
            setClickable(true);
            setVisibility(0);
            w8d w8dVar4 = this.r;
            md0 md0Var = this.c;
            md0Var.p(w8dVar4);
            vf0Var.h(this.r, md0Var);
            textView.setText(hif.r(this.r));
            if (TextUtils.isEmpty(str)) {
                j2gVar.c(null, z);
                imageView.setVisibility(8);
                return;
            } else {
                j2gVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(8);
            j2gVar.c(null, true);
            return;
        }
        setClickable(false);
        setVisibility(0);
        if (this.e == null) {
            ShapeDrawable I = eve.I(pm.M(34.0f), -1);
            this.e = I;
            fwe.x(vf0Var, I, eve.xi, this.a, PorterDuff.Mode.SRC_IN);
        }
        vf0Var.setImageDrawable(new mm2(this.e, getContext().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
        textView.setText(md6.M0(2131742442, null));
        j2gVar.c(str, z);
        imageView.setVisibility(8);
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float measuredHeight = getMeasuredHeight();
        FrameLayout frameLayout = this.b;
        int round = Math.round((measuredHeight - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int ceil = ((int) Math.ceil(r5.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
