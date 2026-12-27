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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lg4 extends FrameLayout implements a38, hrd {
    public boolean H;
    public Long I;
    public boolean J;
    public Drawable K;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final vg0 e;
    public final id9 f;
    public final TextView h;
    public final n19 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public lg4(Context context, krd krdVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = ord.I.o();
        this.b = mfe.w0;
        TextView textView = new TextView(context);
        this.c = textView;
        qsd.X(textView, ord.A6, null);
        g19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(qo6.a0 ? 5 : 3);
        boolean z = qo6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, tzg.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        qsd.X(textView2, ord.t6, null);
        g19.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(qo6.a0 ? 5 : 3);
        boolean z2 = qo6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, tzg.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setLayerNum(1);
        boolean z3 = qo6.a0;
        addView(vg0Var, tzg.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        id9 id9Var = new id9(context);
        this.f = id9Var;
        id9Var.setText(qo6.M0(2131754479, null));
        qsd.X(id9Var, ord.Bi, null);
        addView(id9Var, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        kl4.w(textView3, ord.Ai, null, 1, 14.0f);
        textView3.setText(qo6.M0(2131744308, null));
        addView(textView3, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        n19 n19Var = new n19(an.M(4.0f), krdVar, context, false);
        this.n = n19Var;
        n19Var.setIcon(R.raw.unlock_icon);
        n19Var.b(qo6.M0(2131743325, null), new o30(this, b), false);
        n19Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n19Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = an.M(1.0f);
            marginLayoutParams.topMargin = an.M(1.0f);
            int M = an.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) n19Var.getTextView().getLayoutParams()).leftMargin = an.M(3.0f);
            n19Var.getChildAt(0).setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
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
        this.d.setText(qo6.G(stickerSet2.count, stickerSet2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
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
                e38.f(i).b(this, e38.D0);
                this.H = true;
            }
            TLRPC.TL_messages_stickerSet n0 = q57.e0(i).n0(q57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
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
        vg0 vg0Var = this.e;
        if (document != null) {
            if (vh7.p(document)) {
                TLObject y = hk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (y == null) {
                    y = document;
                }
                j0c d = bw3.d(stickerSetCovered.set.thumbs, ord.U6, 1.0f, false);
                boolean z5 = y instanceof TLRPC.Document;
                oz5 c = z5 ? oz5.c(hk4.y(document.thumbs, 90, false, null, false), document) : oz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
                if (z5 && (vh7.U2(document, true) || vh7.Z4(document))) {
                    if (d != null) {
                        vg0Var.q(oz5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        vg0Var.j(oz5.b(document), "50_50", c, null, 0, stickerSetCovered);
                    }
                } else if (c == null || c.p != 1) {
                    vg0Var.o(c, "50_50", "webp", d, stickerSetCovered);
                } else {
                    vg0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize y2 = hk4.y(document.thumbs, 90, false, null, false);
                if (y2 != null) {
                    vg0Var.o(oz5.c(y2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    vg0Var.o(oz5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            vg0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        id9 id9Var = this.f;
        id9Var.setVisibility(0);
        this.J = z2;
        this.w = z2 || q57.e0(i).E0(stickerSetCovered2.set.id, true);
        boolean z6 = !mfe.h(i).p() && vh7.f4(stickerSetCovered2);
        this.x = z6;
        n19 n19Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                n19Var.setVisibility(0);
                textView2.setVisibility(0);
                id9Var.setVisibility(0);
            } else {
                n19Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    id9Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(id9Var, (Property<id9, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(id9Var, (Property<id9, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(n19Var, (Property<n19, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(n19Var, (Property<n19, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(n19Var, (Property<n19, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new jg4(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            n19Var.setVisibility(0);
            n19Var.setAlpha(1.0f);
            n19Var.setScaleX(1.0f);
            n19Var.setScaleY(1.0f);
            id9Var.setVisibility(4);
            id9Var.setAlpha(0.0f);
            id9Var.setScaleX(0.0f);
            id9Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        n19Var.setVisibility(8);
        n19Var.setAlpha(0.0f);
        n19Var.setScaleX(0.0f);
        n19Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            id9Var.setVisibility(4);
            id9Var.setAlpha(0.0f);
            id9Var.setScaleX(0.0f);
            id9Var.setScaleY(0.0f);
            return;
        }
        id9Var.setVisibility(0);
        id9Var.setAlpha(1.0f);
        id9Var.setScaleX(1.0f);
        id9Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.wi));
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.X6));
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.D0) {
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

    public vg0 getImageView() {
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
            e38.f(this.b).n(this, e38.D0);
            this.H = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(71.0f), getHeight() - 1, getWidth() - (qo6.a0 ? an.M(71.0f) : 0), getHeight() - 1, ord.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.y ? 1 : 0), TLObject.FLAG_30));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = g19.h(measuredWidth, measuredWidth2, 2, an.M(14.0f));
        } else {
            layoutParams.rightMargin = an.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // hrd
    public final void updateColors() {
        id9 id9Var = this.f;
        if (id9Var != null) {
            id9Var.setProgressColor(ord.v0(null, ord.wi, false));
            try {
                Drawable background = id9Var.getBackground();
                if (background != null && background == this.K && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int v0 = ord.v0(null, ord.xi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == v0 && this.a == ord.I.o()) {
                            return;
                        }
                        this.a = ord.I.o();
                        shapeDrawable.getPaint().setColor(v0);
                        rippleDrawable.setColor(ColorStateList.valueOf(grd.b(v0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            int v02 = ord.v0(null, ord.xi, false);
            ord.v0(null, ord.zi, false);
            id9Var.setBackground(grd.e(v02, 14.0f));
            this.K = id9Var.getBackground();
        }
    }
}
