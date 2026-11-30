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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o94 extends FrameLayout implements hq7, qrb {
    public boolean E;
    public Long F;
    public boolean G;
    public Drawable H;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final de0 e;
    public final jz8 f;
    public final TextView h;
    public final zn8 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public o94(Context context, trb trbVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = xrb.I.o();
        this.b = wec.t0;
        TextView textView = new TextView(context);
        this.c = textView;
        vsb.X(textView, xrb.G6, null);
        tn8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(xd6.a0 ? 5 : 3);
        boolean z = xd6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, rwe.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        vsb.X(textView2, xrb.z6, null);
        tn8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(xd6.a0 ? 5 : 3);
        boolean z2 = xd6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, rwe.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setLayerNum(1);
        boolean z3 = xd6.a0;
        addView(de0Var, rwe.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        jz8 jz8Var = new jz8(context);
        this.f = jz8Var;
        jz8Var.setText(xd6.M0(2131754479, null));
        vsb.X(jz8Var, xrb.Ji, null);
        addView(jz8Var, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        se4.x(textView3, xrb.Ii, null, 1, 14.0f);
        textView3.setText(xd6.M0(2131744504, null));
        addView(textView3, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        zn8 zn8Var = new zn8(hl.M(4.0f), trbVar, context, false);
        this.n = zn8Var;
        zn8Var.setIcon(R.raw.unlock_icon);
        zn8Var.b(xd6.M0(2131743523, null), new x00(this, b), false);
        zn8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zn8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = hl.M(1.0f);
            marginLayoutParams.topMargin = hl.M(1.0f);
            int M = hl.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) zn8Var.getTextView().getLayoutParams()).leftMargin = hl.M(3.0f);
            zn8Var.getChildAt(0).setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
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
        this.d.setText(xd6.G(stickerSet2.count, stickerSet2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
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
            this.F = Long.valueOf(stickerSet.id);
            if (!this.E) {
                lq7.f(i).b(this, lq7.B0);
                this.E = true;
            }
            TLRPC.TL_messages_stickerSet m0 = qu6.d0(i).m0(qu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
            if (m0 != null && (arrayList = m0.documents) != null && !arrayList.isEmpty()) {
                document = m0.documents.get(0);
                int i4 = 0;
                while (true) {
                    if (i4 >= m0.documents.size()) {
                        break;
                    }
                    if (m0.documents.get(i4).id == stickerSetCovered.set.thumb_document_id) {
                        document = m0.documents.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            document = null;
        }
        de0 de0Var = this.e;
        if (document != null) {
            if (a77.p(document)) {
                TLObject x = zc4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (x == null) {
                    x = document;
                }
                dkb d = yp3.d(stickerSetCovered.set.thumbs, xrb.a7, 1.0f, false);
                boolean z5 = x instanceof TLRPC.Document;
                mp5 c = z5 ? mp5.c(zc4.x(document.thumbs, 90, false, null, false), document) : mp5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
                if (z5 && (a77.K2(document, true) || a77.M4(document))) {
                    if (d != null) {
                        de0Var.q(mp5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        de0Var.j(mp5.b(document), "50_50", c, null, 0, stickerSetCovered);
                    }
                } else if (c == null || c.p != 1) {
                    de0Var.o(c, "50_50", "webp", d, stickerSetCovered);
                } else {
                    de0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize x2 = zc4.x(document.thumbs, 90, false, null, false);
                if (x2 != null) {
                    de0Var.o(mp5.c(x2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    de0Var.o(mp5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            de0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        jz8 jz8Var = this.f;
        jz8Var.setVisibility(0);
        this.G = z2;
        this.w = z2 || qu6.d0(i).D0(stickerSetCovered2.set.id, true);
        boolean z6 = !wec.h(i).p() && a77.T3(stickerSetCovered2);
        this.x = z6;
        zn8 zn8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                zn8Var.setVisibility(0);
                textView2.setVisibility(0);
                jz8Var.setVisibility(0);
            } else {
                zn8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    jz8Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(jz8Var, (Property<jz8, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(jz8Var, (Property<jz8, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(zn8Var, (Property<zn8, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(zn8Var, (Property<zn8, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(zn8Var, (Property<zn8, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new m94(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            zn8Var.setVisibility(0);
            zn8Var.setAlpha(1.0f);
            zn8Var.setScaleX(1.0f);
            zn8Var.setScaleY(1.0f);
            jz8Var.setVisibility(4);
            jz8Var.setAlpha(0.0f);
            jz8Var.setScaleX(0.0f);
            jz8Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        zn8Var.setVisibility(8);
        zn8Var.setAlpha(0.0f);
        zn8Var.setScaleX(0.0f);
        zn8Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            jz8Var.setVisibility(4);
            jz8Var.setAlpha(0.0f);
            jz8Var.setScaleX(0.0f);
            jz8Var.setScaleY(0.0f);
            return;
        }
        jz8Var.setVisibility(0);
        jz8Var.setAlpha(1.0f);
        jz8Var.setScaleX(1.0f);
        jz8Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Ei));
        hashSet.add(Integer.valueOf(xrb.Fi));
        hashSet.add(Integer.valueOf(xrb.d7));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.B0) {
            long longValue = ((Long) objArr[0]).longValue();
            Long l = this.F;
            if (l == null || l.longValue() != longValue) {
                return;
            }
            this.F = null;
            TLRPC.TL_stickerSetNoCovered tL_stickerSetNoCovered = new TLRPC.TL_stickerSetNoCovered();
            tL_stickerSetNoCovered.set = ((TLRPC.TL_messages_stickerSet) objArr[1]).set;
            a(tL_stickerSetNoCovered, this.y, this.G, true);
        }
    }

    public de0 getImageView() {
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
        if (this.E) {
            lq7.f(this.b).n(this, lq7.B0);
            this.E = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(71.0f), getHeight() - 1, getWidth() - (xd6.a0 ? hl.M(71.0f) : 0), getHeight() - 1, xrb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(64.0f) + (this.y ? 1 : 0), TLObject.FLAG_30));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = tn8.g(measuredWidth, measuredWidth2, 2, hl.M(14.0f));
        } else {
            layoutParams.rightMargin = hl.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // qrb
    public final void updateColors() {
        jz8 jz8Var = this.f;
        if (jz8Var != null) {
            jz8Var.setProgressColor(xrb.w0(null, xrb.Ei, false));
            try {
                Drawable background = jz8Var.getBackground();
                if (background != null && background == this.H && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int w0 = xrb.w0(null, xrb.Fi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == w0 && this.a == xrb.I.o()) {
                            return;
                        }
                        this.a = xrb.I.o();
                        shapeDrawable.getPaint().setColor(w0);
                        rippleDrawable.setColor(ColorStateList.valueOf(prb.b(w0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            int w02 = xrb.w0(null, xrb.Fi, false);
            xrb.w0(null, xrb.Hi, false);
            jz8Var.setBackground(prb.e(w02, 14.0f));
            this.H = jz8Var.getBackground();
        }
    }
}
