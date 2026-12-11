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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kb4 extends FrameLayout implements nu7, bwb {
    public boolean E;
    public Long F;
    public boolean G;
    public Drawable H;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final lf0 e;
    public final u39 f;
    public final TextView h;
    public final fs8 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public kb4(Context context, ewb ewbVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = jwb.I.o();
        this.b = djc.t0;
        TextView textView = new TextView(context);
        this.c = textView;
        hxb.X(textView, jwb.G6, null);
        zr8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(jh6.a0 ? 5 : 3);
        boolean z = jh6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, b1f.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        hxb.X(textView2, jwb.z6, null);
        zr8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(jh6.a0 ? 5 : 3);
        boolean z2 = jh6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, b1f.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setAspectFit(true);
        lf0Var.setLayerNum(1);
        boolean z3 = jh6.a0;
        addView(lf0Var, b1f.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        u39 u39Var = new u39(context);
        this.f = u39Var;
        u39Var.setText(jh6.M0(2131754479, null));
        hxb.X(u39Var, jwb.Hi, null);
        addView(u39Var, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        ah4.w(textView3, jwb.Gi, null, 1, 14.0f);
        textView3.setText(jh6.M0(2131744431, null));
        addView(textView3, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        fs8 fs8Var = new fs8(am.M(4.0f), ewbVar, context, false);
        this.n = fs8Var;
        fs8Var.setIcon(R.raw.unlock_icon);
        fs8Var.b(jh6.M0(2131743450, null), new f20(this, b), false);
        fs8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fs8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = am.M(1.0f);
            marginLayoutParams.topMargin = am.M(1.0f);
            int M = am.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) fs8Var.getTextView().getLayoutParams()).leftMargin = am.M(3.0f);
            fs8Var.getChildAt(0).setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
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
        this.d.setText(jh6.G(stickerSet2.count, stickerSet2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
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
                ru7.f(i).b(this, ru7.D0);
                this.E = true;
            }
            TLRPC.TL_messages_stickerSet m0 = rx6.d0(i).m0(rx6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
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
            if (ca7.p(document)) {
                TLObject x = gf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (x == null) {
                    x = document;
                }
                pob d = ur3.d(stickerSetCovered.set.thumbs, jwb.a7, 1.0f, false);
                boolean z5 = x instanceof TLRPC.Document;
                vs5 c = z5 ? vs5.c(gf4.x(document.thumbs, 90, false, null, false), document) : vs5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
                if (z5 && (ca7.L2(document, true) || ca7.N4(document))) {
                    if (d != null) {
                        lf0Var.q(vs5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        lf0Var.j(vs5.b(document), "50_50", c, null, 0, stickerSetCovered);
                    }
                } else if (c == null || c.p != 1) {
                    lf0Var.o(c, "50_50", "webp", d, stickerSetCovered);
                } else {
                    lf0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize x2 = gf4.x(document.thumbs, 90, false, null, false);
                if (x2 != null) {
                    lf0Var.o(vs5.c(x2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    lf0Var.o(vs5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            lf0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        u39 u39Var = this.f;
        u39Var.setVisibility(0);
        this.G = z2;
        this.w = z2 || rx6.d0(i).D0(stickerSetCovered2.set.id, true);
        boolean z6 = !djc.h(i).p() && ca7.U3(stickerSetCovered2);
        this.x = z6;
        fs8 fs8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                fs8Var.setVisibility(0);
                textView2.setVisibility(0);
                u39Var.setVisibility(0);
            } else {
                fs8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    u39Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(u39Var, (Property<u39, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(u39Var, (Property<u39, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(fs8Var, (Property<fs8, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(fs8Var, (Property<fs8, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(fs8Var, (Property<fs8, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new ib4(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            fs8Var.setVisibility(0);
            fs8Var.setAlpha(1.0f);
            fs8Var.setScaleX(1.0f);
            fs8Var.setScaleY(1.0f);
            u39Var.setVisibility(4);
            u39Var.setAlpha(0.0f);
            u39Var.setScaleX(0.0f);
            u39Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        fs8Var.setVisibility(8);
        fs8Var.setAlpha(0.0f);
        fs8Var.setScaleX(0.0f);
        fs8Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            u39Var.setVisibility(4);
            u39Var.setAlpha(0.0f);
            u39Var.setScaleX(0.0f);
            u39Var.setScaleY(0.0f);
            return;
        }
        u39Var.setVisibility(0);
        u39Var.setAlpha(1.0f);
        u39Var.setScaleX(1.0f);
        u39Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Ci));
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.d7));
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.D0) {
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
            ru7.f(this.b).n(this, ru7.D0);
            this.E = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(71.0f), getHeight() - 1, getWidth() - (jh6.a0 ? am.M(71.0f) : 0), getHeight() - 1, jwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + (this.y ? 1 : 0), TLObject.FLAG_30));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = zr8.g(measuredWidth, measuredWidth2, 2, am.M(14.0f));
        } else {
            layoutParams.rightMargin = am.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // bwb
    public final void updateColors() {
        u39 u39Var = this.f;
        if (u39Var != null) {
            u39Var.setProgressColor(jwb.x0(null, jwb.Ci, false));
            try {
                Drawable background = u39Var.getBackground();
                if (background != null && background == this.H && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int x0 = jwb.x0(null, jwb.Di, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == x0 && this.a == jwb.I.o()) {
                            return;
                        }
                        this.a = jwb.I.o();
                        shapeDrawable.getPaint().setColor(x0);
                        rippleDrawable.setColor(ColorStateList.valueOf(awb.b(x0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            int x02 = jwb.x0(null, jwb.Di, false);
            jwb.x0(null, jwb.Fi, false);
            u39Var.setBackground(awb.e(x02, 14.0f));
            this.H = u39Var.getBackground();
        }
    }
}
