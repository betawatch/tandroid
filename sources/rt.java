// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rt extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final vf0 d;
    public final nx8 e;
    public final nx8 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public vzc s;
    public qt w;
    public boolean x;

    public rt(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            nx8 nx8Var = new nx8(context);
            this.f = nx8Var;
            this.n = nx8Var;
            nx8Var.setText(md6.M0(2131754479, null));
            fwe.X(nx8Var, eve.Bi, null);
            nx8Var.setProgressColor(eve.v0(null, eve.wi, false));
            int i = eve.xi;
            int v0 = eve.v0(null, i, false);
            eve.v0(null, eve.zi, false);
            nx8Var.setBackground(wue.e(v0, 14.0f));
            Drawable background = nx8Var.getBackground();
            bwe M = fwe.M(i);
            nx8Var.setBackground(background);
            fwe.j(nx8Var, background, M, null, null);
            addView(nx8Var, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = pm.M(60.0f);
            nx8 nx8Var2 = new nx8(context);
            this.e = nx8Var2;
            nx8Var2.setAllCaps(false);
            nx8Var2.setMinWidth(M2);
            nx8Var2.setMinimumWidth(M2);
            nx8Var2.setTextSize(1, 14.0f);
            int i2 = eve.Ai;
            fwe.X(nx8Var2, i2, null);
            nx8Var2.setText(md6.M0(2131744238, null));
            km9 H0 = eve.H0(pm.M(3.0f), eve.v0(null, i2, false));
            bwe g = fwe.g(i2, 25);
            nx8Var2.setBackground(H0);
            fwe.j(nx8Var2, H0, null, g, null);
            nx8Var2.setTypeface(pm.o());
            cfi.a(nx8Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            nx8Var2.setOutlineProvider(null);
            addView(nx8Var2, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 12);
            nx8Var.setOnClickListener(j1Var);
            nx8Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        fwe.X(textView, eve.A6, null);
        qm8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(f2i.y());
        addView(textView, f2i.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        fwe.X(textView2, eve.t6, null);
        qm8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(f2i.y());
        addView(textView2, f2i.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        this.d = vf0Var;
        vf0Var.setAspectFit(true);
        vf0Var.setLayerNum(1);
        addView(vf0Var, f2i.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        qt qtVar;
        int i;
        if (!this.a || this.x == z) {
            return;
        }
        this.x = z;
        c(z2);
        if (!z3 || (qtVar = this.w) == null) {
            return;
        }
        n nVar = (n) qtVar;
        tt ttVar = (tt) ((st) nVar.b).e;
        vzc vzcVar = (vzc) nVar.c;
        xj6 xj6Var = ttVar.a;
        if (z) {
            a(false, false, false);
            if (xj6Var.h(vzcVar.set.id) >= 0) {
                return;
            }
            nx8 nx8Var = this.f;
            if (nx8Var != null) {
                nx8Var.a(true, true);
            }
            xj6Var.k(vzcVar.set.id, vzcVar);
        }
        i = ((e) ttVar).currentAccount;
        ut6.e0(i).j2(ttVar.getParentActivity(), vzcVar, z ? 2 : 1, ttVar, false, false);
    }

    public final void b(vzc vzcVar, boolean z) {
        dsb dsbVar;
        this.h = z;
        this.s = vzcVar;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        uzc uzcVar = vzcVar.set;
        boolean z2 = uzcVar.emojis;
        int i = uzcVar.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(md6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(md6.G(i, "Stickers", new Object[0]));
        }
        if (vzcVar instanceof xzc) {
            ArrayList<dsb> arrayList = ((xzc) vzcVar).documents;
            if (arrayList == null) {
                return;
            }
            long j = vzcVar.set.thumb_document_id;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    dsbVar = null;
                    break;
                }
                dsbVar = arrayList.get(i2);
                if (dsbVar != null && dsbVar.id == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (dsbVar == null && !arrayList.isEmpty()) {
                dsbVar = arrayList.get(0);
            }
        } else {
            dsbVar = vzcVar.cover;
            if (dsbVar == null) {
                dsbVar = !vzcVar.covers.isEmpty() ? vzcVar.covers.get(0) : null;
            }
        }
        vf0 vf0Var = this.d;
        if (dsbVar == null) {
            vf0Var.n(null, null, "webp", null, vzcVar);
            return;
        }
        TLObject y = sc4.y(vzcVar.set.thumbs, 90, false, null, false);
        if (y == null) {
            y = dsbVar;
        }
        aeb f = iuh.f(vzcVar.set.thumbs, eve.U6, 1.0f, false);
        boolean z3 = y instanceof dsb;
        vo5 c = z3 ? vo5.c(sc4.y(dsbVar.thumbs, 90, false, null, false), dsbVar) : vo5.k((qnc) y, dsbVar, vzcVar.set.thumb_version);
        if (z3 && (n57.W2(dsbVar, true) || n57.b5(dsbVar))) {
            if (f != null) {
                vf0Var.q(vo5.b(dsbVar), "50_50", f, vzcVar);
                return;
            } else {
                vf0Var.j(vo5.b(dsbVar), "50_50", c, null, 0, vzcVar);
                return;
            }
        }
        if (c == null || c.p != 1) {
            vf0Var.n(c, "50_50", "webp", f, vzcVar);
        } else {
            vf0Var.n(c, "50_50", "tgs", f, vzcVar);
        }
    }

    public final void c(boolean z) {
        if (this.a) {
            AnimatorSet animatorSet = this.r;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            boolean z2 = this.x;
            float f = 0.0f;
            float f2 = 1.0f;
            if (!z2) {
                f2 = 0.0f;
                f = 1.0f;
            }
            nx8 nx8Var = this.f;
            nx8 nx8Var2 = this.e;
            if (!z) {
                nx8Var2.setVisibility(z2 ? 0 : 4);
                nx8Var2.setAlpha(f2);
                nx8Var2.setScaleX(f2);
                nx8Var2.setScaleY(f2);
                nx8Var.setVisibility(this.x ? 4 : 0);
                nx8Var.setAlpha(f);
                nx8Var.setScaleX(f);
                nx8Var.setScaleY(f);
                return;
            }
            this.n = z2 ? nx8Var2 : nx8Var;
            nx8Var.setVisibility(0);
            nx8Var2.setVisibility(0);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nx8Var2, (Property<nx8, Float>) property, f2);
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nx8Var2, (Property<nx8, Float>) property2, f2);
            float[] fArr = {f2};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(nx8Var2, (Property<nx8, Float>) property3, fArr), ObjectAnimator.ofFloat(nx8Var, (Property<nx8, Float>) property, f), ObjectAnimator.ofFloat(nx8Var, (Property<nx8, Float>) property2, f), ObjectAnimator.ofFloat(nx8Var, (Property<nx8, Float>) property3, f));
            this.r.addListener(new g0(this, (byte) 12));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
        }
    }

    public vzc getStickersSet() {
        return this.s;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.x;
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (this.a && view == this.b) {
            i2 += Math.max(this.f.getMeasuredWidth(), this.e.getMeasuredWidth());
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.h ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(qt qtVar) {
        this.w = qtVar;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
