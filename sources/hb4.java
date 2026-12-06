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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hb4 extends FrameLayout implements ut7, kvb {
    public boolean E;
    public Long F;
    public boolean G;
    public Drawable H;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final gf0 e;
    public final u29 f;
    public final TextView h;
    public final kr8 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public hb4(Context context, nvb nvbVar) {
        super(context);
        int i;
        float f;
        int i2;
        float f2;
        this.a = svb.I.o();
        this.b = uic.t0;
        TextView textView = new TextView(context);
        this.c = textView;
        qwb.X(textView, svb.G6, null);
        er8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        byte b = 5;
        textView.setGravity(fg6.a0 ? 5 : 3);
        boolean z = fg6.a0;
        if (z) {
            i = 5;
            f = 22.0f;
        } else {
            i = 3;
            f = 71.0f;
        }
        addView(textView, n0f.d(-2, -2.0f, i, f, 10.0f, z ? 71.0f : 22.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        qwb.X(textView2, svb.z6, null);
        er8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(fg6.a0 ? 5 : 3);
        boolean z2 = fg6.a0;
        if (z2) {
            f2 = 100.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f2 = 71.0f;
        }
        addView(textView2, n0f.d(-2, -2.0f, i2, f2, 35.0f, z2 ? 71.0f : 100.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        gf0Var.setAspectFit(true);
        gf0Var.setLayerNum(1);
        boolean z3 = fg6.a0;
        addView(gf0Var, n0f.d(48, 48.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 12.0f, 8.0f, z3 ? 12.0f : 0.0f, 0.0f));
        u29 u29Var = new u29(context);
        this.f = u29Var;
        u29Var.setText(fg6.M0(2131754479, null));
        qwb.X(u29Var, svb.Hi, null);
        addView(u29Var, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        xg4.w(textView3, svb.Gi, null, 1, 14.0f);
        textView3.setText(fg6.M0(2131744454, null));
        addView(textView3, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        kr8 kr8Var = new kr8(ul.M(4.0f), nvbVar, context, false);
        this.n = kr8Var;
        kr8Var.setIcon(R.raw.unlock_icon);
        kr8Var.b(fg6.M0(2131743473, null), new b20(this, b), false);
        kr8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kr8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = ul.M(1.0f);
            marginLayoutParams.topMargin = ul.M(1.0f);
            int M = ul.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) kr8Var.getTextView().getLayoutParams()).leftMargin = ul.M(3.0f);
            kr8Var.getChildAt(0).setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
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
        this.d.setText(fg6.G(stickerSet2.count, stickerSet2.emojis ? "EmojiCount" : "Stickers", new Object[0]));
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
                yt7.f(i).b(this, yt7.D0);
                this.E = true;
            }
            TLRPC.TL_messages_stickerSet m0 = yw6.d0(i).m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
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
        gf0 gf0Var = this.e;
        if (document != null) {
            if (k97.p(document)) {
                TLObject x = df4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (x == null) {
                    x = document;
                }
                xnb d = sr3.d(stickerSetCovered.set.thumbs, svb.a7, 1.0f, false);
                boolean z5 = x instanceof TLRPC.Document;
                sr5 c = z5 ? sr5.c(df4.x(document.thumbs, 90, false, null, false), document) : sr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
                if (z5 && (k97.L2(document, true) || k97.N4(document))) {
                    if (d != null) {
                        gf0Var.q(sr5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        gf0Var.j(sr5.b(document), "50_50", c, null, 0, stickerSetCovered);
                    }
                } else if (c == null || c.p != 1) {
                    gf0Var.o(c, "50_50", "webp", d, stickerSetCovered);
                } else {
                    gf0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize x2 = df4.x(document.thumbs, 90, false, null, false);
                if (x2 != null) {
                    gf0Var.o(sr5.c(x2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    gf0Var.o(sr5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            gf0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        u29 u29Var = this.f;
        u29Var.setVisibility(0);
        this.G = z2;
        this.w = z2 || yw6.d0(i).D0(stickerSetCovered2.set.id, true);
        boolean z6 = !uic.h(i).p() && k97.U3(stickerSetCovered2);
        this.x = z6;
        kr8 kr8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z6) {
                kr8Var.setVisibility(0);
                textView2.setVisibility(0);
                u29Var.setVisibility(0);
            } else {
                kr8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    u29Var.setVisibility(0);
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
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr3), ObjectAnimator.ofFloat(u29Var, (Property<u29, Float>) property, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(u29Var, (Property<u29, Float>) property2, (this.w || this.x) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(kr8Var, (Property<kr8, Float>) property3, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(kr8Var, (Property<kr8, Float>) property2, !this.x ? 0.0f : 1.0f), ObjectAnimator.ofFloat(kr8Var, (Property<kr8, Float>) property3, !this.x ? 0.0f : 1.0f));
            this.r.addListener(new fb4(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
            return;
        }
        if (z6) {
            kr8Var.setVisibility(0);
            kr8Var.setAlpha(1.0f);
            kr8Var.setScaleX(1.0f);
            kr8Var.setScaleY(1.0f);
            u29Var.setVisibility(4);
            u29Var.setAlpha(0.0f);
            u29Var.setScaleX(0.0f);
            u29Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            return;
        }
        kr8Var.setVisibility(8);
        kr8Var.setAlpha(0.0f);
        kr8Var.setScaleX(0.0f);
        kr8Var.setScaleY(0.0f);
        if (this.w) {
            textView2.setVisibility(0);
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            u29Var.setVisibility(4);
            u29Var.setAlpha(0.0f);
            u29Var.setScaleX(0.0f);
            u29Var.setScaleY(0.0f);
            return;
        }
        u29Var.setVisibility(0);
        u29Var.setAlpha(1.0f);
        u29Var.setScaleX(1.0f);
        u29Var.setScaleY(1.0f);
        textView2.setVisibility(4);
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.0f);
        textView2.setScaleY(0.0f);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Ci));
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.d7));
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.D0) {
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

    public gf0 getImageView() {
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
            yt7.f(this.b).n(this, yt7.D0);
            this.E = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(71.0f), getHeight() - 1, getWidth() - (fg6.a0 ? ul.M(71.0f) : 0), getHeight() - 1, svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(64.0f) + (this.y ? 1 : 0), TLObject.FLAG_30));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = er8.g(measuredWidth, measuredWidth2, 2, ul.M(14.0f));
        } else {
            layoutParams.rightMargin = ul.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override // kvb
    public final void updateColors() {
        u29 u29Var = this.f;
        if (u29Var != null) {
            u29Var.setProgressColor(svb.x0(null, svb.Ci, false));
            try {
                Drawable background = u29Var.getBackground();
                if (background != null && background == this.H && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int x0 = svb.x0(null, svb.Di, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == x0 && this.a == svb.I.o()) {
                            return;
                        }
                        this.a = svb.I.o();
                        shapeDrawable.getPaint().setColor(x0);
                        rippleDrawable.setColor(ColorStateList.valueOf(jvb.b(x0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            int x02 = svb.x0(null, svb.Di, false);
            svb.x0(null, svb.Fi, false);
            u29Var.setBackground(jvb.e(x02, 14.0f));
            this.H = u29Var.getBackground();
        }
    }
}
