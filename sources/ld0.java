// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ld0 extends FrameLayout {
    public final o1 H;
    public en a;
    public en b;
    public vf0 c;
    public vf0 d;
    public k45 e;
    public k45 f;
    public final TextView h;
    public final vtb n;
    public final int r;
    public int s;
    public int w;
    public float x;
    public boolean y;

    public ld0(Context context) {
        super(context);
        int i = yhf.w0;
        this.r = i;
        this.s = 0;
        this.w = 0;
        this.x = 1.0f;
        this.H = new o1((o52) this, (byte) 8);
        vtb a = a(i);
        this.n = a;
        this.c = new vf0(context);
        this.d = new vf0(context);
        addView(this.c, f2i.e(50, 50, 1));
        addView(this.d, f2i.e(50, 50, 1));
        if (!a.document_id.isEmpty()) {
            en enVar = new en(4, i, a.document_id.get(0).longValue());
            this.a = enVar;
            this.c.setAnimatedEmojiDrawable(enVar);
            b();
        }
        int[] iArr = kd0.i0[this.s];
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        k45 k45Var = new k45();
        this.e = k45Var;
        k45Var.d(i2, i3, i4, i5);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 12.0f);
        fwe.X(textView, eve.D7, null);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(md6.M0(2131743148, null));
        addView(textView, f2i.d(-1, 28.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
    }

    public static vtb a(int i) {
        vtb vtbVar = ut6.e0(i).Q1;
        if (vtbVar != null && !vtbVar.document_id.isEmpty()) {
            return vtbVar;
        }
        ArrayList u0 = ut6.e0(i).u0(5);
        vtb vtbVar2 = new vtb();
        if (u0.isEmpty()) {
            ArrayList arrayList = ut6.e0(i).w0[1];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                vzc vzcVar = (vzc) arrayList.get(i2);
                dsb dsbVar = vzcVar.cover;
                if (dsbVar != null) {
                    vtbVar2.document_id.add(Long.valueOf(dsbVar.id));
                } else if (vzcVar instanceof xzc) {
                    xzc xzcVar = (xzc) vzcVar;
                    if (!xzcVar.documents.isEmpty()) {
                        vtbVar2.document_id.add(Long.valueOf(xzcVar.documents.get(0).id));
                    }
                }
            }
        } else {
            for (int i3 = 0; i3 < u0.size(); i3++) {
                jpd jpdVar = (jpd) u0.get(i3);
                if (!jpdVar.documents.isEmpty()) {
                    vtbVar2.document_id.add(Long.valueOf(jpdVar.documents.get(Math.abs(((int) Utilities.c.nextLong()) % jpdVar.documents.size())).id));
                }
            }
        }
        return vtbVar2;
    }

    public final void b() {
        if (this.y) {
            return;
        }
        int i = this.w + 1;
        vtb vtbVar = this.n;
        if (i > vtbVar.document_id.size() - 1) {
            this.y = true;
            return;
        }
        en enVar = new en(4, this.r, vtbVar.document_id.get(i).longValue());
        this.b = enVar;
        enVar.m = true;
        enVar.t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k45 k45Var = this.e;
        if (k45Var != null) {
            k45Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        k45 k45Var2 = this.f;
        if (k45Var2 != null) {
            k45Var2.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        float f = this.x;
        if (f == 1.0f) {
            this.e.c.setAlpha(jq7.d4);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.e.c);
            this.c.setAlpha(1.0f);
            this.c.setScaleX(1.0f);
            this.c.setScaleY(1.0f);
            this.d.setAlpha(0.0f);
        } else {
            float interpolation = q33.f.getInterpolation(f);
            this.e.c.setAlpha(jq7.d4);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.e.c);
            this.f.c.setAlpha((int) (255.0f * interpolation));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.f.c);
            this.x += 0.064f;
            float f2 = 1.0f - interpolation;
            this.c.setAlpha(f2);
            this.c.setScaleX(f2);
            this.c.setScaleY(f2);
            this.c.setPivotY(0.0f);
            this.d.setAlpha(interpolation);
            this.d.setScaleX(interpolation);
            this.d.setScaleY(interpolation);
            this.d.setPivotY(r1.getMeasuredHeight());
            if (this.x > 1.0f) {
                this.x = 1.0f;
                this.e = this.f;
                vf0 vf0Var = this.c;
                this.c = this.d;
                this.d = vf0Var;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public en getAnimatedEmoji() {
        return this.a;
    }

    public fd0 getBackgroundGradient() {
        fd0 fd0Var = new fd0();
        int[] iArr = kd0.i0[this.s];
        fd0Var.c = iArr[0];
        fd0Var.d = iArr[1];
        fd0Var.e = iArr[2];
        fd0Var.f = iArr[3];
        return fd0Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm.i3(this.H, 1000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.H);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int top = (int) (this.h.getTop() * 0.7f);
        int i3 = (int) ((r3 - top) * 0.7f);
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        this.c.getLayoutParams().height = top;
        layoutParams.width = top;
        ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
        this.d.getLayoutParams().height = top;
        layoutParams2.width = top;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).topMargin = i3;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = i3;
    }
}
