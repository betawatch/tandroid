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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ua4 extends FrameLayout implements ss7, tue {
    public boolean H;
    public Long I;
    public boolean J;
    public Drawable K;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final wf0 e;
    public final w09 f;
    public final TextView h;
    public final xp8 n;
    public AnimatorSet r;
    public szc s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ua4(Context context, wue wueVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = ave.I.o();
        this.b = zhf.w0;
        TextView textView = new TextView(context);
        this.c = textView;
        bwe.X(textView, ave.A6, null);
        qp8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(rf6.a0 ? 5 : 3);
        boolean z = rf6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, g2i.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        bwe.X(textView2, ave.t6, null);
        qp8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(rf6.a0 ? 5 : 3);
        boolean z2 = rf6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, g2i.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        wf0Var.setAspectFit(true);
        wf0Var.setLayerNum(1);
        boolean z3 = rf6.a0;
        addView(wf0Var, g2i.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        w09 w09Var = new w09(context);
        this.f = w09Var;
        w09Var.setText(rf6.M0(2131754479, null));
        bwe.X(w09Var, ave.Bi, null);
        addView(w09Var, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        of4.x(textView3, ave.Ai, null, 1, 14.0f);
        textView3.setText(rf6.M0(2131744273, null));
        addView(textView3, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        xp8 xp8Var = new xp8(pm.M(4.0f), wueVar, context, false);
        this.n = xp8Var;
        xp8Var.setIcon(R.raw.unlock_icon);
        xp8Var.b(rf6.M0(2131743289, null), new u20(this, b), false);
        xp8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xp8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pm.M(1.0f);
            marginLayoutParams.topMargin = pm.M(1.0f);
            int M = pm.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) xp8Var.getTextView().getLayoutParams()).leftMargin = pm.M(3.0f);
            xp8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
        updateColors();
    }

    public final void a(szc szcVar, boolean z, boolean z2, boolean z3) {
        TLRPC.Document document;
        TLRPC.Document document2;
        szc szcVar2;
        rzc rzcVar;
        ArrayList<TLRPC.Document> arrayList;
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.r = null;
        }
        this.y = z;
        this.s = szcVar;
        setWillNotDraw(!z);
        String str = this.s.set.title;
        TextView textView = this.c;
        textView.setText(str);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        rzc rzcVar2 = szcVar.set;
        this.d.setText(rf6.G(rzcVar2.count, rzcVar2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
        boolean z4 = szcVar instanceof xzc;
        int i = this.b;
        if (!z4 || (rzcVar = szcVar.set) == null) {
            document = szcVar.cover;
            if (document == null) {
                if (szcVar.covers.isEmpty()) {
                    if (szcVar instanceof uzc) {
                        uzc uzcVar = (uzc) szcVar;
                        if (!uzcVar.documents.isEmpty()) {
                            ArrayList<TLRPC.Document> arrayList2 = uzcVar.documents;
                            document = arrayList2.get(0);
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                if (arrayList2.get(i2).id == szcVar.set.thumb_document_id) {
                                    document2 = arrayList2.get(i2);
                                    document = document2;
                                    break;
                                }
                            }
                        }
                    }
                    document = null;
                } else {
                    document = szcVar.covers.get(0);
                    if (szcVar.set != null) {
                        for (int i3 = 0; i3 < szcVar.covers.size(); i3++) {
                            if (szcVar.covers.get(i3).id == szcVar.set.thumb_document_id) {
                                document2 = szcVar.covers.get(i3);
                                document = document2;
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.I = Long.valueOf(rzcVar.id);
            if (!this.H) {
                ws7.f(i).b(this, ws7.D0);
                this.H = true;
            }
            dpd n0 = cw6.e0(i).n0(cw6.c0(szcVar.set), Integer.valueOf(szcVar.set.hash), false, false, null);
            if (n0 != null && (arrayList = n0.documents) != null && !arrayList.isEmpty()) {
                document = n0.documents.get(0);
                int i4 = 0;
                while (true) {
                    if (i4 >= n0.documents.size()) {
                        break;
                    }
                    if (n0.documents.get(i4).id == szcVar.set.thumb_document_id) {
                        document = n0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            document = null;
        }
        wf0 wf0Var = this.e;
        if (document != null) {
            if (z77.p(document)) {
                TLObject y = le4.y(szcVar.set.thumbs, 90, false, null, false);
                if (y == null) {
                    y = document;
                }
                ijb d = lr3.d(szcVar.set.thumbs, ave.U6, 1.0f, false);
                boolean z5 = y instanceof TLRPC.Document;
                tq5 d2 = z5 ? tq5.d(le4.y(document.thumbs, 90, false, null, false), document) : tq5.k((TLRPC.PhotoSize) y, document, szcVar.set.thumb_version);
                if (z5 && (z77.W2(document, true) || z77.b5(document))) {
                    if (d != null) {
                        wf0Var.q(tq5.c(document), "50_50", d, szcVar);
                    } else {
                        wf0Var.j(tq5.c(document), "50_50", d2, null, 0, szcVar);
                    }
                } else if (d2 == null || d2.p != 1) {
                    wf0Var.o(d2, "50_50", "webp", d, szcVar);
                } else {
                    wf0Var.o(d2, "50_50", "tgs", d, szcVar);
                }
            } else {
                TLRPC.PhotoSize y2 = le4.y(document.thumbs, 90, false, null, false);
                if (y2 != null) {
                    wf0Var.o(tq5.d(y2, document), "50_50", "webp", null, szcVar);
                } else {
                    wf0Var.o(tq5.c(document), "50_50", "webp", null, szcVar);
                }
            }
            szcVar2 = szcVar;
        } else {
            szcVar2 = szcVar;
            wf0Var.o(null, null, "webp", null, szcVar2);
        }
        w09 w09Var = this.f;
        w09Var.setVisibility(0);
        this.J = z2;
        this.w = z2 || cw6.e0(i).E0(szcVar2.set.id, true);
        boolean z6 = !zhf.h(i).p() && z77.h4(szcVar2);
        this.x = z6;
        xp8 xp8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                xp8Var.setVisibility(0);
                textView2.setVisibility(0);
                w09Var.setVisibility(0);
            } else {
                xp8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    w09Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(w09Var, (Property<w09, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(w09Var, (Property<w09, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(xp8Var, (Property<xp8, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(xp8Var, (Property<xp8, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(xp8Var, (Property<xp8, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new qf2(this, (byte) 24));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            xp8Var.setVisibility(0);
            xp8Var.setAlpha(1.0f);
            xp8Var.setScaleX(1.0f);
            xp8Var.setScaleY(1.0f);
            w09Var.setVisibility(4);
            w09Var.setAlpha(0.0f);
            w09Var.setScaleX(0.0f);
            w09Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        xp8Var.setVisibility(8);
        xp8Var.setAlpha(0.0f);
        xp8Var.setScaleX(0.0f);
        xp8Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            w09Var.setVisibility(4);
            w09Var.setAlpha(0.0f);
            w09Var.setScaleX(0.0f);
            w09Var.setScaleY(0.0f);
            return;
        }
        w09Var.setVisibility(0);
        w09Var.setAlpha(1.0f);
        w09Var.setScaleX(1.0f);
        w09Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.wi));
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.X6));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            Long l = this.I;
            if (l == null || l.longValue() != longValue) {
                return;
            }
            this.I = null;
            xzc xzcVar = new xzc();
            xzcVar.set = ((dpd) objArr[1]).set;
            a(xzcVar, this.y, this.J, true);
        }
    }

    public wf0 getImageView() {
        return this.e;
    }

    public szc getStickerSet() {
        return this.s;
    }

    public TextView getTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.H) {
            ws7.f(this.b).n(this, ws7.D0);
            this.H = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(71.0f), getHeight() - 1, getWidth() - (rf6.a0 ? pm.M(71.0f) : 0), getHeight() - 1, ave.h0);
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
            layoutParams.rightMargin = qp8.h(measuredWidth, measuredWidth2, 2, pm.M(14.0f));
        } else {
            layoutParams.rightMargin = pm.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // tue
    public final void updateColors() {
        w09 w09Var = this.f;
        if (w09Var != null) {
            w09Var.setProgressColor(ave.v0(null, ave.wi, false));
            try {
                Drawable background = w09Var.getBackground();
                if (background != null && background == this.K && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int v0 = ave.v0(null, ave.xi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == v0 && this.a == ave.I.o()) {
                            return;
                        }
                        this.a = ave.I.o();
                        shapeDrawable.getPaint().setColor(v0);
                        rippleDrawable.setColor(ColorStateList.valueOf(sue.b(v0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            int v02 = ave.v0(null, ave.xi, false);
            ave.v0(null, ave.zi, false);
            w09Var.setBackground(sue.e(v02, 14.0f));
            this.K = w09Var.getBackground();
        }
    }
}
