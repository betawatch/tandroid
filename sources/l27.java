// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l27 extends LinearLayout {
    public final vf0 a;
    public final k27 b;
    public final TextView c;
    public final md0 d;
    public final ave e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public l27(Context context, ave aveVar) {
        super(context);
        this.h = false;
        this.e = aveVar;
        setOrientation(0);
        md0 md0Var = new md0((ave) null);
        this.d = md0Var;
        md0Var.s(pm.M(18.0f));
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(14.0f));
        addView(vf0Var, f2i.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        k27 k27Var = new k27(context, (byte) 0);
        this.b = k27Var;
        fwe.X(k27Var, eve.A6, aveVar);
        k27Var.setTextSize(1, 15.0f);
        k27Var.setSingleLine(true);
        k27Var.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        k27Var.setEllipsize(truncateAt);
        addView(k27Var, f2i.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        fwe.X(textView, eve.u6, aveVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, f2i.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof en) {
                ((en) drawable).o(this);
            }
            this.f = null;
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = this.f;
        if (drawable != null) {
            int M = pm.M(drawable instanceof en ? 24.0f : 20.0f);
            int M2 = pm.M(this.f instanceof en ? -2.0f : 0.0f);
            Drawable drawable2 = this.f;
            k27 k27Var = this.b;
            drawable2.setBounds(k27Var.getLeft() + M2, ((k27Var.getBottom() + k27Var.getTop()) - M) / 2, k27Var.getLeft() + M2 + M, ((k27Var.getBottom() + k27Var.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof en) {
                ((en) drawable3).p(System.currentTimeMillis());
            }
            this.f.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        Drawable drawable = this.f;
        if (drawable instanceof en) {
            ((en) drawable).b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof en) {
            ((en) drawable).o(this);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(pm.M(52.0f), getHeight() - 1, getWidth() - pm.M(8.0f), getHeight() - 1, eve.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), TLObject.FLAG_30));
    }

    public void setChat(jlb jlbVar) {
        a();
        k27 k27Var = this.b;
        TextView textView = this.c;
        vf0 vf0Var = this.a;
        if (jlbVar == null) {
            k27Var.setText("");
            textView.setText("");
            vf0Var.setImageDrawable(null);
            return;
        }
        md0 md0Var = this.d;
        md0Var.o(jlbVar);
        cob cobVar = jlbVar.photo;
        if (cobVar == null || cobVar.photo_small == null) {
            vf0Var.setImageDrawable(md0Var);
        } else {
            vf0Var.h(jlbVar, md0Var);
        }
        k27Var.setText(jlbVar.title);
        String K = lc2.K(false, jlbVar);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        vf0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(qt6 qt6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = qt6Var.a;
        if (str == null || !str.startsWith("animated_")) {
            this.f = lw3.g(qt6Var.a);
        } else {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof en) {
                    ((en) drawable).o(this);
                    this.f = null;
                }
                en m = en.m(yhf.w0, Long.parseLong(qt6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = lw3.g(qt6Var.a);
            }
        }
        Drawable drawable2 = this.f;
        k27 k27Var = this.b;
        if (drawable2 != null) {
            k27Var.setPadding(pm.M(22.0f), 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(":  ");
            sb.append(qt6Var.b);
            k27Var.setText(sb);
            return;
        }
        k27Var.setPadding(0, 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(qt6Var.a);
        sb2.append(":  ");
        sb2.append(qt6Var.b);
        k27Var.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        k27 k27Var = this.b;
        if (z) {
            fwe.q(k27Var);
            fwe.q(textView);
            k27Var.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = eve.A6;
        ave aveVar = this.e;
        fwe.X(k27Var, i, aveVar);
        fwe.X(textView, eve.u6, aveVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(w8d w8dVar) {
        a();
        k27 k27Var = this.b;
        TextView textView = this.c;
        vf0 vf0Var = this.a;
        if (w8dVar == null) {
            k27Var.setText("");
            textView.setText("");
            vf0Var.setImageDrawable(null);
            return;
        }
        md0 md0Var = this.d;
        md0Var.p(w8dVar);
        u9d u9dVar = w8dVar.photo;
        if (u9dVar == null || u9dVar.photo_small == null) {
            vf0Var.setImageDrawable(md0Var);
        } else {
            vf0Var.h(w8dVar, md0Var);
        }
        k27Var.setText(hif.r(w8dVar));
        if (hif.p(w8dVar) != null) {
            textView.setText("@" + hif.p(w8dVar));
        } else {
            textView.setText("");
        }
        vf0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
