// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c94 extends FrameLayout implements fq7, xue {
    public boolean H;
    public Long I;
    public boolean J;
    public Drawable K;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final vf0 e;
    public final nx8 f;
    public final TextView h;
    public final xm8 n;
    public AnimatorSet r;
    public vzc s;
    public boolean w;
    public boolean x;
    public boolean y;

    public c94(Context context, ave aveVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = eve.I.o();
        this.b = yhf.w0;
        TextView textView = new TextView(context);
        this.c = textView;
        fwe.X(textView, eve.A6, null);
        qm8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(md6.a0 ? 5 : 3);
        boolean z = md6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, f2i.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        fwe.X(textView2, eve.t6, null);
        qm8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(md6.a0 ? 5 : 3);
        boolean z2 = md6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, f2i.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        this.e = vf0Var;
        vf0Var.setAspectFit(true);
        vf0Var.setLayerNum(1);
        boolean z3 = md6.a0;
        addView(vf0Var, f2i.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        nx8 nx8Var = new nx8(context);
        this.f = nx8Var;
        nx8Var.setText(md6.M0(2131754479, null));
        fwe.X(nx8Var, eve.Bi, null);
        addView(nx8Var, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        vd4.x(textView3, eve.Ai, null, 1, 14.0f);
        textView3.setText(md6.M0(2131744238, null));
        addView(textView3, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        xm8 xm8Var = new xm8(pm.M(4.0f), aveVar, context, false);
        this.n = xm8Var;
        xm8Var.setIcon(R.raw.unlock_icon);
        xm8Var.b(md6.M0(2131743227, null), new t20(this, b), false);
        xm8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xm8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pm.M(1.0f);
            marginLayoutParams.topMargin = pm.M(1.0f);
            int M = pm.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) xm8Var.getTextView().getLayoutParams()).leftMargin = pm.M(3.0f);
            xm8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
        updateColors();
    }

    public final void a(vzc vzcVar, boolean z, boolean z2, boolean z3) {
        dsb dsbVar;
        dsb dsbVar2;
        vzc vzcVar2;
        uzc uzcVar;
        ArrayList<dsb> arrayList;
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.r = null;
        }
        this.y = z;
        this.s = vzcVar;
        setWillNotDraw(!z);
        String str = this.s.set.title;
        TextView textView = this.c;
        textView.setText(str);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        uzc uzcVar2 = vzcVar.set;
        this.d.setText(md6.G(uzcVar2.count, uzcVar2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
        boolean z4 = vzcVar instanceof a0d;
        int i = this.b;
        if (!z4 || (uzcVar = vzcVar.set) == null) {
            dsbVar = vzcVar.cover;
            if (dsbVar == null) {
                if (vzcVar.covers.isEmpty()) {
                    if (vzcVar instanceof xzc) {
                        xzc xzcVar = (xzc) vzcVar;
                        if (!xzcVar.documents.isEmpty()) {
                            ArrayList<dsb> arrayList2 = xzcVar.documents;
                            dsbVar = arrayList2.get(0);
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                if (arrayList2.get(i2).id == vzcVar.set.thumb_document_id) {
                                    dsbVar2 = arrayList2.get(i2);
                                    dsbVar = dsbVar2;
                                    break;
                                }
                            }
                        }
                    }
                    dsbVar = null;
                } else {
                    dsbVar = vzcVar.covers.get(0);
                    if (vzcVar.set != null) {
                        for (int i3 = 0; i3 < vzcVar.covers.size(); i3++) {
                            if (vzcVar.covers.get(i3).id == vzcVar.set.thumb_document_id) {
                                dsbVar2 = vzcVar.covers.get(i3);
                                dsbVar = dsbVar2;
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.I = Long.valueOf(uzcVar.id);
            if (!this.H) {
                jq7.f(i).b(this, jq7.D0);
                this.H = true;
            }
            jpd n0 = ut6.e0(i).n0(ut6.c0(vzcVar.set), Integer.valueOf(vzcVar.set.hash), false, false, null);
            if (n0 != null && (arrayList = n0.documents) != null && !arrayList.isEmpty()) {
                dsbVar = n0.documents.get(0);
                int i4 = 0;
                while (true) {
                    if (i4 >= n0.documents.size()) {
                        break;
                    }
                    if (n0.documents.get(i4).id == vzcVar.set.thumb_document_id) {
                        dsbVar = n0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            dsbVar = null;
        }
        vf0 vf0Var = this.e;
        if (dsbVar != null) {
            if (n57.p(dsbVar)) {
                TLObject y = sc4.y(vzcVar.set.thumbs, 90, false, null, false);
                if (y == null) {
                    y = dsbVar;
                }
                aeb f = iuh.f(vzcVar.set.thumbs, eve.U6, 1.0f, false);
                boolean z5 = y instanceof dsb;
                vo5 c = z5 ? vo5.c(sc4.y(dsbVar.thumbs, 90, false, null, false), dsbVar) : vo5.k((qnc) y, dsbVar, vzcVar.set.thumb_version);
                if (z5 && (n57.W2(dsbVar, true) || n57.b5(dsbVar))) {
                    if (f != null) {
                        vf0Var.q(vo5.b(dsbVar), "50_50", f, vzcVar);
                    } else {
                        vf0Var.j(vo5.b(dsbVar), "50_50", c, null, 0, vzcVar);
                    }
                } else if (c == null || c.p != 1) {
                    vf0Var.n(c, "50_50", "webp", f, vzcVar);
                } else {
                    vf0Var.n(c, "50_50", "tgs", f, vzcVar);
                }
            } else {
                qnc y2 = sc4.y(dsbVar.thumbs, 90, false, null, false);
                if (y2 != null) {
                    vf0Var.n(vo5.c(y2, dsbVar), "50_50", "webp", null, vzcVar);
                } else {
                    vf0Var.n(vo5.b(dsbVar), "50_50", "webp", null, vzcVar);
                }
            }
            vzcVar2 = vzcVar;
        } else {
            vzcVar2 = vzcVar;
            vf0Var.n(null, null, "webp", null, vzcVar2);
        }
        nx8 nx8Var = this.f;
        nx8Var.setVisibility(0);
        this.J = z2;
        this.w = z2 || ut6.e0(i).E0(vzcVar2.set.id, true);
        boolean z6 = !yhf.h(i).p() && n57.h4(vzcVar2);
        this.x = z6;
        xm8 xm8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                xm8Var.setVisibility(0);
                textView2.setVisibility(0);
                nx8Var.setVisibility(0);
            } else {
                xm8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    nx8Var.setVisibility(0);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            float[] fArr = {(!this.w || this.x) ? 0.0f : 1.0f};
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr);
            float[] fArr2 = {(!this.w || this.x) ? 0.0f : 1.0f};
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr2);
            float[] fArr3 = {(!this.w || this.x) ? 0.0f : 1.0f};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(nx8Var, (Property<nx8, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(nx8Var, (Property<nx8, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(xm8Var, (Property<xm8, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(xm8Var, (Property<xm8, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(xm8Var, (Property<xm8, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new ve2(this, (byte) 24));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            xm8Var.setVisibility(0);
            xm8Var.setAlpha(1.0f);
            xm8Var.setScaleX(1.0f);
            xm8Var.setScaleY(1.0f);
            nx8Var.setVisibility(4);
            nx8Var.setAlpha(0.0f);
            nx8Var.setScaleX(0.0f);
            nx8Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        xm8Var.setVisibility(8);
        xm8Var.setAlpha(0.0f);
        xm8Var.setScaleX(0.0f);
        xm8Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            nx8Var.setVisibility(4);
            nx8Var.setAlpha(0.0f);
            nx8Var.setScaleX(0.0f);
            nx8Var.setScaleY(0.0f);
            return;
        }
        nx8Var.setVisibility(0);
        nx8Var.setAlpha(1.0f);
        nx8Var.setScaleX(1.0f);
        nx8Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.wi));
        hashSet.add(Integer.valueOf(eve.xi));
        hashSet.add(Integer.valueOf(eve.X6));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            Long l = this.I;
            if (l == null || l.longValue() != longValue) {
                return;
            }
            this.I = null;
            a0d a0dVar = new a0d();
            a0dVar.set = ((jpd) objArr[1]).set;
            a(a0dVar, this.y, this.J, true);
        }
    }

    public vf0 getImageView() {
        return this.e;
    }

    public vzc getStickerSet() {
        return this.s;
    }

    public TextView getTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.H) {
            jq7.f(this.b).n(this, jq7.D0);
            this.H = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(71.0f), getHeight() - 1, getWidth() - (md6.a0 ? pm.M(71.0f) : 0), getHeight() - 1, eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.y ? 1 : 0), TLObject.FLAG_30));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = qm8.h(measuredWidth, measuredWidth2, 2, pm.M(14.0f));
        } else {
            layoutParams.rightMargin = pm.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // xue
    public final void updateColors() {
        nx8 nx8Var = this.f;
        if (nx8Var != null) {
            nx8Var.setProgressColor(eve.v0(null, eve.wi, false));
            try {
                Drawable background = nx8Var.getBackground();
                if (background != null && background == this.K && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int v0 = eve.v0(null, eve.xi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == v0 && this.a == eve.I.o()) {
                            return;
                        }
                        this.a = eve.I.o();
                        shapeDrawable.getPaint().setColor(v0);
                        rippleDrawable.setColor(ColorStateList.valueOf(wue.b(v0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
            int v02 = eve.v0(null, eve.xi, false);
            eve.v0(null, eve.zi, false);
            nx8Var.setBackground(wue.e(v02, 14.0f));
            this.K = nx8Var.getBackground();
        }
    }
}
