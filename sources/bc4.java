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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bc4 extends FrameLayout implements qv7, zxb {
    public boolean E;
    public Long F;
    public boolean G;
    public Drawable H;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final mf0 e;
    public final c59 f;
    public final TextView h;
    public final lt8 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public bc4(Context context, cyb cybVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = gyb.I.o();
        this.b = ilc.t0;
        TextView textView = new TextView(context);
        this.c = textView;
        izb.X(textView, gyb.A6, null);
        ft8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(ki6.a0 ? 5 : 3);
        boolean z = ki6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, l3f.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        izb.X(textView2, gyb.t6, null);
        ft8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        boolean z2 = ki6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, l3f.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setAspectFit(true);
        mf0Var.setLayerNum(1);
        boolean z3 = ki6.a0;
        addView(mf0Var, l3f.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        c59 c59Var = new c59(context);
        this.f = c59Var;
        c59Var.setText(ki6.M0(2131754479, null));
        izb.X(c59Var, gyb.Bi, null);
        addView(c59Var, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        zu2.s(textView3, gyb.Ai, null, 1, 14.0f);
        textView3.setText(ki6.M0(2131744415, null));
        addView(textView3, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        lt8 lt8Var = new lt8(bm.M(4.0f), cybVar, context, false);
        this.n = lt8Var;
        lt8Var.setIcon(R.raw.unlock_icon);
        lt8Var.b(ki6.M0(2131743434, null), new f20(this, b), false);
        lt8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lt8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = bm.M(1.0f);
            marginLayoutParams.topMargin = bm.M(1.0f);
            int M = bm.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) lt8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
            lt8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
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
        this.d.setText(ki6.G(stickerSet2.count, stickerSet2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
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
                uv7.f(i).b(this, uv7.D0);
                this.E = true;
            }
            TLRPC.TL_messages_stickerSet m0 = sy6.d0(i).m0(sy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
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
        mf0 mf0Var = this.e;
        if (document != null) {
            if (db7.p(document)) {
                TLObject x = xf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (x == null) {
                    x = document;
                }
                nqb d = ls3.d(stickerSetCovered.set.thumbs, gyb.U6, 1.0f, false);
                boolean z5 = x instanceof TLRPC.Document;
                vt5 c = z5 ? vt5.c(xf4.x(document.thumbs, 90, false, null, false), document) : vt5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
                if (z5 && (db7.M2(document, true) || db7.P4(document))) {
                    if (d != null) {
                        mf0Var.q(vt5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        mf0Var.j(vt5.b(document), "50_50", c, null, 0, stickerSetCovered);
                    }
                } else if (c == null || c.p != 1) {
                    mf0Var.o(c, "50_50", "webp", d, stickerSetCovered);
                } else {
                    mf0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize x2 = xf4.x(document.thumbs, 90, false, null, false);
                if (x2 != null) {
                    mf0Var.o(vt5.c(x2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    mf0Var.o(vt5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            mf0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        c59 c59Var = this.f;
        c59Var.setVisibility(0);
        this.G = z2;
        this.w = z2 || sy6.d0(i).D0(stickerSetCovered2.set.id, true);
        boolean z6 = !ilc.h(i).p() && db7.V3(stickerSetCovered2);
        this.x = z6;
        lt8 lt8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                lt8Var.setVisibility(0);
                textView2.setVisibility(0);
                c59Var.setVisibility(0);
            } else {
                lt8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    c59Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(c59Var, (Property<c59, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(c59Var, (Property<c59, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(lt8Var, (Property<lt8, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(lt8Var, (Property<lt8, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(lt8Var, (Property<lt8, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new zb4(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            lt8Var.setVisibility(0);
            lt8Var.setAlpha(1.0f);
            lt8Var.setScaleX(1.0f);
            lt8Var.setScaleY(1.0f);
            c59Var.setVisibility(4);
            c59Var.setAlpha(0.0f);
            c59Var.setScaleX(0.0f);
            c59Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        lt8Var.setVisibility(8);
        lt8Var.setAlpha(0.0f);
        lt8Var.setScaleX(0.0f);
        lt8Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            c59Var.setVisibility(4);
            c59Var.setAlpha(0.0f);
            c59Var.setScaleX(0.0f);
            c59Var.setScaleY(0.0f);
            return;
        }
        c59Var.setVisibility(0);
        c59Var.setAlpha(1.0f);
        c59Var.setScaleX(1.0f);
        c59Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.wi));
        hashSet.add(Integer.valueOf(gyb.xi));
        hashSet.add(Integer.valueOf(gyb.X6));
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.D0) {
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

    public mf0 getImageView() {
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
            uv7.f(this.b).n(this, uv7.D0);
            this.E = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(ki6.a0 ? 0.0f : bm.M(71.0f), getHeight() - 1, getWidth() - (ki6.a0 ? bm.M(71.0f) : 0), getHeight() - 1, gyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.y ? 1 : 0), TLObject.FLAG_30));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = ft8.g(measuredWidth, measuredWidth2, 2, bm.M(14.0f));
        } else {
            layoutParams.rightMargin = bm.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // zxb
    public final void updateColors() {
        c59 c59Var = this.f;
        if (c59Var != null) {
            c59Var.setProgressColor(gyb.v0(null, gyb.wi, false));
            try {
                Drawable background = c59Var.getBackground();
                if (background != null && background == this.H && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int v0 = gyb.v0(null, gyb.xi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == v0 && this.a == gyb.I.o()) {
                            return;
                        }
                        this.a = gyb.I.o();
                        shapeDrawable.getPaint().setColor(v0);
                        rippleDrawable.setColor(ColorStateList.valueOf(yxb.b(v0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
            int v02 = gyb.v0(null, gyb.xi, false);
            gyb.v0(null, gyb.zi, false);
            c59Var.setBackground(yxb.e(v02, 14.0f));
            this.H = c59Var.getBackground();
        }
    }
}
