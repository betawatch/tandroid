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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a1 extends FrameLayout {
    public final int a;
    public final ayb b;
    public final x0 c;
    public final FrameLayout d;
    public int e;
    public boolean f;
    public int h;
    public final gn n;
    public int r;
    public final gn s;
    public r w;

    public a1(Context context, int i, int i2, boolean z, ayb aybVar) {
        super(context);
        this.r = -1;
        this.a = i;
        this.b = aybVar;
        x0 x0Var = new x0(this, context, aybVar);
        this.c = x0Var;
        x0Var.setOrientation(i2);
        f73 f73Var = f73.h;
        this.n = new gn(x0Var, 0L, 320L, f73Var);
        this.s = new gn(x0Var, 0L, 320L, f73Var);
        if (!z) {
            this.d = null;
            addView(x0Var, j3f.e(-1, -1, sv7.D1));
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
        addView(this.d, j3f.e(-1, -1, sv7.D1));
    }

    public final void a(int i, String str, zmc zmcVar) {
        x0 x0Var = this.c;
        int childCount = x0Var.getChildCount();
        z0 z0Var = new z0(this.a, this.b, getContext());
        z0Var.c = this.e;
        z0Var.updateColors();
        z0Var.f = false;
        z0Var.h.setImageResource(i);
        z0Var.n.setText(str);
        z0Var.setOnClickListener(new w0(zmcVar, childCount, (byte) 0));
        x0Var.addView(z0Var, j3f.p(x0Var.getOrientation() == 0 ? 0 : -1, x0Var.getOrientation() != 1 ? (byte) -1 : (byte) 0, 1.0f, sv7.D1));
    }

    public final void b(TL_aicompose.AiComposeTone aiComposeTone, zmc zmcVar) {
        z0 z0Var = new z0(this.a, this.b, getContext());
        z0Var.e = aiComposeTone;
        z0Var.c = this.e;
        z0Var.updateColors();
        TextView textView = z0Var.n;
        mf0 mf0Var = z0Var.h;
        if (aiComposeTone == null) {
            z0Var.d = false;
            z0Var.updateColors();
            String M0 = ii6.M0(2131754972, null);
            z0Var.f = false;
            mf0Var.setImageResource(R.drawable.tone_create);
            textView.setText(M0);
        } else if (aiComposeTone instanceof u0) {
            z0Var.d = false;
            z0Var.updateColors();
            String M02 = ii6.M0(2131754970, null);
            z0Var.f = false;
            mf0Var.setImageResource(R.drawable.iv_prompt);
            textView.setText(M02);
        } else {
            z0Var.a(null, aiComposeTone.title, Long.valueOf(aiComposeTone.emoji_id));
        }
        z0Var.setOnClickListener(new t(zmcVar, aiComposeTone, (byte) 2));
        z0Var.setOnLongClickListener(new v0(this, z0Var, r2));
        x0 x0Var = this.c;
        x0Var.addView(z0Var, j3f.p(x0Var.getOrientation() == 0 ? 0 : -1, x0Var.getOrientation() != 1 ? (byte) -1 : (byte) 0, 1.0f, sv7.D1));
    }

    public final void c(int i, boolean z) {
        int i2 = this.h;
        if (i2 == i) {
            return;
        }
        this.h = i;
        gn gnVar = this.n;
        gn gnVar2 = this.s;
        if (i >= 0) {
            if (i2 < 0 && gnVar2.c < 0.01f) {
                gnVar.e(true, i);
            }
            this.r = i;
        }
        if (!z) {
            int i3 = this.h;
            if (i3 < 0) {
                i3 = this.r;
            }
            gnVar.e(true, i3);
            gnVar2.e(true, this.h >= 0 ? 1.0f : 0.0f);
        }
        x0 x0Var = this.c;
        if (i >= 0 && i < x0Var.getChildCount()) {
            View childAt = x0Var.getChildAt(i);
            if (childAt instanceof z0) {
                mf0 mf0Var = ((z0) childAt).h;
                if (mf0Var.getAnimatedEmojiDrawable() != null) {
                    hm hmVar = mf0Var.getAnimatedEmojiDrawable().k;
                    if (hmVar != null) {
                        hmVar.w0(false);
                    }
                } else {
                    mf0Var.getImageReceiver().w0(false);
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
            Paint T0 = eyb.T0(this.b);
            if (T0 == null) {
                T0 = eyb.h0;
            }
            canvas.drawRect(bm.M(10.0f), getHeight() - 1, getWidth() - bm.M(10.0f), getHeight(), T0);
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
