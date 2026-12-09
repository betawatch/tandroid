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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lb4 extends FrameLayout implements zu7, fwb {
    public boolean E;
    public Long F;
    public boolean G;
    public Drawable H;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final lf0 e;
    public final f49 f;
    public final TextView h;
    public final ps8 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public lb4(Context context, iwb iwbVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = nwb.I.o();
        this.b = njc.t0;
        TextView textView = new TextView(context);
        this.c = textView;
        lxb.X(textView, nwb.G6, null);
        js8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(kh6.a0 ? 5 : 3);
        boolean z = kh6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, k1f.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        lxb.X(textView2, nwb.z6, null);
        js8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(kh6.a0 ? 5 : 3);
        boolean z2 = kh6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, k1f.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setAspectFit(true);
        lf0Var.setLayerNum(1);
        boolean z3 = kh6.a0;
        addView(lf0Var, k1f.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        f49 f49Var = new f49(context);
        this.f = f49Var;
        f49Var.setText(kh6.M0(2131754479, null));
        lxb.X(f49Var, nwb.Hi, null);
        addView(f49Var, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        bh4.w(textView3, nwb.Gi, null, 1, 14.0f);
        textView3.setText(kh6.M0(2131744445, null));
        addView(textView3, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        ps8 ps8Var = new ps8(bm.M(4.0f), iwbVar, context, false);
        this.n = ps8Var;
        ps8Var.setIcon(R.raw.unlock_icon);
        ps8Var.b(kh6.M0(2131743464, null), new g20(this, b), false);
        ps8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ps8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = bm.M(1.0f);
            marginLayoutParams.topMargin = bm.M(1.0f);
            int M = bm.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) ps8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
            ps8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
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
        this.d.setText(kh6.G(stickerSet2.count, stickerSet2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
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
                dv7.f(i).b(this, dv7.D0);
                this.E = true;
            }
            TLRPC.TL_messages_stickerSet m0 = dy6.d0(i).m0(dy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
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
        lf0 lf0Var = this.e;
        if (document != null) {
            if (pa7.p(document)) {
                TLObject x = hf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (x == null) {
                    x = document;
                }
                tob d = vr3.d(stickerSetCovered.set.thumbs, nwb.a7, 1.0f, false);
                boolean z5 = x instanceof TLRPC.Document;
                ws5 c = z5 ? ws5.c(hf4.x(document.thumbs, 90, false, null, false), document) : ws5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
                if (z5 && (pa7.L2(document, true) || pa7.N4(document))) {
                    if (d != null) {
                        lf0Var.q(ws5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        lf0Var.j(ws5.b(document), "50_50", c, null, 0, stickerSetCovered);
                    }
                } else if (c == null || c.p != 1) {
                    lf0Var.o(c, "50_50", "webp", d, stickerSetCovered);
                } else {
                    lf0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize x2 = hf4.x(document.thumbs, 90, false, null, false);
                if (x2 != null) {
                    lf0Var.o(ws5.c(x2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    lf0Var.o(ws5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            lf0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        f49 f49Var = this.f;
        f49Var.setVisibility(0);
        this.G = z2;
        this.w = z2 || dy6.d0(i).D0(stickerSetCovered2.set.id, true);
        boolean z6 = !njc.h(i).p() && pa7.U3(stickerSetCovered2);
        this.x = z6;
        ps8 ps8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                ps8Var.setVisibility(0);
                textView2.setVisibility(0);
                f49Var.setVisibility(0);
            } else {
                ps8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    f49Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(f49Var, (Property<f49, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(f49Var, (Property<f49, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(ps8Var, (Property<ps8, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(ps8Var, (Property<ps8, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(ps8Var, (Property<ps8, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new jb4(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            ps8Var.setVisibility(0);
            ps8Var.setAlpha(1.0f);
            ps8Var.setScaleX(1.0f);
            ps8Var.setScaleY(1.0f);
            f49Var.setVisibility(4);
            f49Var.setAlpha(0.0f);
            f49Var.setScaleX(0.0f);
            f49Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        ps8Var.setVisibility(8);
        ps8Var.setAlpha(0.0f);
        ps8Var.setScaleX(0.0f);
        ps8Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            f49Var.setVisibility(4);
            f49Var.setAlpha(0.0f);
            f49Var.setScaleX(0.0f);
            f49Var.setScaleY(0.0f);
            return;
        }
        f49Var.setVisibility(0);
        f49Var.setAlpha(1.0f);
        f49Var.setScaleX(1.0f);
        f49Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Ci));
        hashSet.add(Integer.valueOf(nwb.Di));
        hashSet.add(Integer.valueOf(nwb.d7));
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.D0) {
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

    public lf0 getImageView() {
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
            dv7.f(this.b).n(this, dv7.D0);
            this.E = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(71.0f), getHeight() - 1, getWidth() - (kh6.a0 ? bm.M(71.0f) : 0), getHeight() - 1, nwb.j0);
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
            layoutParams.rightMargin = js8.g(measuredWidth, measuredWidth2, 2, bm.M(14.0f));
        } else {
            layoutParams.rightMargin = bm.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // fwb
    public final void updateColors() {
        f49 f49Var = this.f;
        if (f49Var != null) {
            f49Var.setProgressColor(nwb.x0(null, nwb.Ci, false));
            try {
                Drawable background = f49Var.getBackground();
                if (background != null && background == this.H && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int x0 = nwb.x0(null, nwb.Di, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == x0 && this.a == nwb.I.o()) {
                            return;
                        }
                        this.a = nwb.I.o();
                        shapeDrawable.getPaint().setColor(x0);
                        rippleDrawable.setColor(ColorStateList.valueOf(ewb.b(x0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
            int x02 = nwb.x0(null, nwb.Di, false);
            nwb.x0(null, nwb.Fi, false);
            f49Var.setBackground(ewb.e(x02, 14.0f));
            this.H = f49Var.getBackground();
        }
    }
}
