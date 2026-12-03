// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a1 extends FrameLayout {
    public final int a;
    public final rtb b;
    public final x0 c;
    public final FrameLayout d;
    public int e;
    public boolean f;
    public int h;
    public final tm n;
    public int r;
    public final tm s;
    public r w;

    public a1(Context context, int i, int i2, boolean z, rtb rtbVar) {
        super(context);
        this.r = -1;
        this.a = i;
        this.b = rtbVar;
        x0 x0Var = new x0(this, context, rtbVar);
        this.c = x0Var;
        x0Var.setOrientation(i2);
        j63 j63Var = j63.h;
        this.n = new tm(x0Var, 0L, 320L, j63Var);
        this.s = new tm(x0Var, 0L, 320L, j63Var);
        if (!z) {
            this.d = null;
            addView(x0Var, sye.e(-1, -1, ds7.D1));
            return;
        }
        if (i2 == 0) {
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
            this.d = horizontalScrollView;
            horizontalScrollView.setFillViewport(true);
        } else {
            ScrollView scrollView = new ScrollView(context);
            this.d = scrollView;
            scrollView.setFillViewport(true);
        }
        this.d.addView(x0Var);
        addView(this.d, sye.e(-1, -1, ds7.D1));
    }

    public final void a(int i, String str, pic picVar) {
        x0 x0Var = this.c;
        int childCount = x0Var.getChildCount();
        z0 z0Var = new z0(this.a, this.b, getContext());
        z0Var.c = this.e;
        z0Var.updateColors();
        z0Var.f = false;
        z0Var.h.setImageResource(i);
        z0Var.n.setText(str);
        z0Var.setOnClickListener(new w0(picVar, childCount, (byte) 0));
        x0Var.addView(z0Var, sye.p(x0Var.getOrientation() == 0 ? 0 : -1, x0Var.getOrientation() != 1 ? (byte) -1 : (byte) 0, 1.0f, ds7.D1));
    }

    public final void b(TL_aicompose.AiComposeTone aiComposeTone, pic picVar) {
        z0 z0Var = new z0(this.a, this.b, getContext());
        z0Var.e = aiComposeTone;
        z0Var.c = this.e;
        z0Var.updateColors();
        TextView textView = z0Var.n;
        af0 af0Var = z0Var.h;
        if (aiComposeTone == null) {
            z0Var.d = false;
            z0Var.updateColors();
            String M0 = of6.M0(2131754972, null);
            z0Var.f = false;
            af0Var.setImageResource(R.drawable.tone_create);
            textView.setText(M0);
        } else if (aiComposeTone instanceof u0) {
            z0Var.d = false;
            z0Var.updateColors();
            String M02 = of6.M0(2131754970, null);
            z0Var.f = false;
            af0Var.setImageResource(R.drawable.iv_prompt);
            textView.setText(M02);
        } else {
            z0Var.a(null, aiComposeTone.title, Long.valueOf(aiComposeTone.emoji_id));
        }
        z0Var.setOnClickListener(new t(picVar, aiComposeTone, (byte) 2));
        z0Var.setOnLongClickListener(new v0(this, z0Var, r2));
        x0 x0Var = this.c;
        x0Var.addView(z0Var, sye.p(x0Var.getOrientation() == 0 ? 0 : -1, x0Var.getOrientation() != 1 ? (byte) -1 : (byte) 0, 1.0f, ds7.D1));
    }

    public final void c(int i, boolean z) {
        int i2 = this.h;
        if (i2 == i) {
            return;
        }
        this.h = i;
        tm tmVar = this.n;
        tm tmVar2 = this.s;
        if (i >= 0) {
            if (i2 < 0 && tmVar2.c < 0.01f) {
                tmVar.e(true, i);
            }
            this.r = i;
        }
        if (!z) {
            int i3 = this.h;
            if (i3 < 0) {
                i3 = this.r;
            }
            tmVar.e(true, i3);
            tmVar2.e(true, this.h >= 0 ? 1.0f : 0.0f);
        }
        x0 x0Var = this.c;
        if (i >= 0 && i < x0Var.getChildCount()) {
            View childAt = x0Var.getChildAt(i);
            if (childAt instanceof z0) {
                af0 af0Var = ((z0) childAt).h;
                if (af0Var.getAnimatedEmojiDrawable() != null) {
                    ul ulVar = af0Var.getAnimatedEmojiDrawable().k;
                    if (ulVar != null) {
                        ulVar.w0(false);
                    }
                } else {
                    af0Var.getImageReceiver().w0(false);
                }
            }
        }
        x0Var.invalidate();
    }

    public final void d(TL_aicompose.AiComposeTone aiComposeTone, boolean z) {
        TL_aicompose.AiComposeTone aiComposeTone2;
        int i = 0;
        while (true) {
            x0 x0Var = this.c;
            if (i >= x0Var.getChildCount()) {
                return;
            }
            View childAt = x0Var.getChildAt(i);
            if ((childAt instanceof z0) && (aiComposeTone2 = ((z0) childAt).e) != null && aiComposeTone2 == aiComposeTone) {
                c(i, z);
                return;
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            Paint U0 = wtb.U0("paintDivider", this.b);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(ol.M(10.0f), getHeight() - 1, getWidth() - ol.M(10.0f), getHeight(), U0);
        }
    }

    public int getSelectedTab() {
        return this.h;
    }

    public TL_aicompose.AiComposeTone getSelectedTone() {
        int i = this.h;
        if (i < 0) {
            return null;
        }
        x0 x0Var = this.c;
        if (i >= x0Var.getChildCount()) {
            return null;
        }
        View childAt = x0Var.getChildAt(this.h);
        if (childAt instanceof z0) {
            return ((z0) childAt).e;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDivider(boolean z) {
        this.f = z;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.c.setPadding(i, i2, i3, i4);
    }

    public void setRoundRadius(int i) {
        this.e = i;
    }
}
