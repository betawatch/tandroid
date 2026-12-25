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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qg4 extends FrameLayout implements r28, w6c {
    public boolean H;
    public Long I;
    public boolean J;
    public Drawable K;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final yg0 e;
    public final mc9 f;
    public final TextView h;
    public final r09 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public qg4(Context context, z6c z6cVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = d7c.I.o();
        this.b = yuc.w0;
        TextView textView = new TextView(context);
        this.c = textView;
        f8c.X(textView, d7c.A6, null);
        k09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(uo6.a0 ? 5 : 3);
        boolean z = uo6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, eff.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        f8c.X(textView2, d7c.t6, null);
        k09.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(uo6.a0 ? 5 : 3);
        boolean z2 = uo6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, eff.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setLayerNum(1);
        boolean z3 = uo6.a0;
        addView(yg0Var, eff.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        mc9 mc9Var = new mc9(context);
        this.f = mc9Var;
        mc9Var.setText(uo6.M0(2131754479, null));
        f8c.X(mc9Var, d7c.Bi, null);
        addView(mc9Var, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        pl4.w(textView3, d7c.Ai, null, 1, 14.0f);
        textView3.setText(uo6.M0(2131744308, null));
        addView(textView3, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        r09 r09Var = new r09(cn.M(4.0f), z6cVar, context, false);
        this.n = r09Var;
        r09Var.setIcon(R.raw.unlock_icon);
        r09Var.b(uo6.M0(2131743325, null), new q30(this, b), false);
        r09Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r09Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = cn.M(1.0f);
            marginLayoutParams.topMargin = cn.M(1.0f);
            int M = cn.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) r09Var.getTextView().getLayoutParams()).leftMargin = cn.M(3.0f);
            r09Var.getChildAt(0).setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
        updateColors();
    }

    public final void a(TLRPC.StickerSetCovered stickerSetCovered, boolean z, boolean z2, boolean z3) {
        TLRPC.Document document;
        TLRPC.Document document2;
        TLRPC.StickerSetCovered stickerSetCovered2;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.r = null;
        }
        this.y = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        String str = this.s.set.title;
        TextView textView = this.c;
        textView.setText(str);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
        this.d.setText(uo6.G(stickerSet2.count, stickerSet2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
        boolean z4 = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        int i = this.b;
        if (!z4 || (stickerSet = stickerSetCovered.set) == null) {
            document = stickerSetCovered.cover;
            if (document == null) {
                if (stickerSetCovered.covers.isEmpty()) {
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                        if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                            ArrayList<TLRPC.Document> arrayList2 = tL_stickerSetFullCovered.documents;
                            document = arrayList2.get(0);
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                if (arrayList2.get(i2).id == stickerSetCovered.set.thumb_document_id) {
                                    document2 = arrayList2.get(i2);
                                    document = document2;
                                    break;
                                }
                            }
                        }
                    }
                    document = null;
                } else {
                    document = stickerSetCovered.covers.get(0);
                    if (stickerSetCovered.set != null) {
                        for (int i3 = 0; i3 < stickerSetCovered.covers.size(); i3++) {
                            if (stickerSetCovered.covers.get(i3).id == stickerSetCovered.set.thumb_document_id) {
                                document2 = stickerSetCovered.covers.get(i3);
                                document = document2;
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.I = Long.valueOf(stickerSet.id);
            if (!this.H) {
                v28.f(i).b(this, v28.D0);
                this.H = true;
            }
            TLRPC.TL_messages_stickerSet n0 = i57.e0(i).n0(i57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
            if (n0 != null && (arrayList = n0.documents) != null && !arrayList.isEmpty()) {
                document = n0.documents.get(0);
                int i4 = 0;
                while (true) {
                    if (i4 >= n0.documents.size()) {
                        break;
                    }
                    if (n0.documents.get(i4).id == stickerSetCovered.set.thumb_document_id) {
                        document = n0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            document = null;
        }
        yg0 yg0Var = this.e;
        if (document != null) {
            if (qh7.p(document)) {
                TLObject y = mk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (y == null) {
                    y = document;
                }
                jzb d = fw3.d(stickerSetCovered.set.thumbs, d7c.U6, 1.0f, false);
                boolean z5 = y instanceof TLRPC.Document;
                tz5 c = z5 ? tz5.c(mk4.y(document.thumbs, 90, false, null, false), document) : tz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
                if (z5 && (qh7.U2(document, true) || qh7.Z4(document))) {
                    if (d != null) {
                        yg0Var.q(tz5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        yg0Var.j(tz5.b(document), "50_50", c, null, 0, stickerSetCovered);
                    }
                } else if (c == null || c.p != 1) {
                    yg0Var.o(c, "50_50", "webp", d, stickerSetCovered);
                } else {
                    yg0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize y2 = mk4.y(document.thumbs, 90, false, null, false);
                if (y2 != null) {
                    yg0Var.o(tz5.c(y2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    yg0Var.o(tz5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            yg0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        mc9 mc9Var = this.f;
        mc9Var.setVisibility(0);
        this.J = z2;
        this.w = z2 || i57.e0(i).E0(stickerSetCovered2.set.id, true);
        boolean z6 = !yuc.h(i).p() && qh7.f4(stickerSetCovered2);
        this.x = z6;
        r09 r09Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                r09Var.setVisibility(0);
                textView2.setVisibility(0);
                mc9Var.setVisibility(0);
            } else {
                r09Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    mc9Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(mc9Var, (Property<mc9, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(r09Var, (Property<r09, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(r09Var, (Property<r09, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(r09Var, (Property<r09, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new og4(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            r09Var.setVisibility(0);
            r09Var.setAlpha(1.0f);
            r09Var.setScaleX(1.0f);
            r09Var.setScaleY(1.0f);
            mc9Var.setVisibility(4);
            mc9Var.setAlpha(0.0f);
            mc9Var.setScaleX(0.0f);
            mc9Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        r09Var.setVisibility(8);
        r09Var.setAlpha(0.0f);
        r09Var.setScaleX(0.0f);
        r09Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            mc9Var.setVisibility(4);
            mc9Var.setAlpha(0.0f);
            mc9Var.setScaleX(0.0f);
            mc9Var.setScaleY(0.0f);
            return;
        }
        mc9Var.setVisibility(0);
        mc9Var.setAlpha(1.0f);
        mc9Var.setScaleX(1.0f);
        mc9Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.wi));
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.X6));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            Long l = this.I;
            if (l == null || l.longValue() != longValue) {
                return;
            }
            this.I = null;
            TLRPC.TL_stickerSetNoCovered tL_stickerSetNoCovered = new TLRPC.TL_stickerSetNoCovered();
            tL_stickerSetNoCovered.set = ((TLRPC.TL_messages_stickerSet) objArr[1]).set;
            a(tL_stickerSetNoCovered, this.y, this.J, true);
        }
    }

    public yg0 getImageView() {
        return this.e;
    }

    public TLRPC.StickerSetCovered getStickerSet() {
        return this.s;
    }

    public TextView getTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.H) {
            v28.f(this.b).n(this, v28.D0);
            this.H = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(71.0f), getHeight() - 1, getWidth() - (uo6.a0 ? cn.M(71.0f) : 0), getHeight() - 1, d7c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.y ? 1 : 0), TLObject.FLAG_30));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = k09.h(measuredWidth, measuredWidth2, 2, cn.M(14.0f));
        } else {
            layoutParams.rightMargin = cn.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // w6c
    public final void updateColors() {
        mc9 mc9Var = this.f;
        if (mc9Var != null) {
            mc9Var.setProgressColor(d7c.v0(null, d7c.wi, false));
            try {
                Drawable background = mc9Var.getBackground();
                if (background != null && background == this.K && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int v0 = d7c.v0(null, d7c.xi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == v0 && this.a == d7c.I.o()) {
                            return;
                        }
                        this.a = d7c.I.o();
                        shapeDrawable.getPaint().setColor(v0);
                        rippleDrawable.setColor(ColorStateList.valueOf(v6c.b(v0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            int v02 = d7c.v0(null, d7c.xi, false);
            d7c.v0(null, d7c.zi, false);
            mc9Var.setBackground(v6c.e(v02, 14.0f));
            this.K = mc9Var.getBackground();
        }
    }
}
