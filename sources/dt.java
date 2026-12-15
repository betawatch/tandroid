// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dt extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final mf0 d;
    public final w49 e;
    public final w49 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public ct w;
    public boolean x;

    public dt(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            w49 w49Var = new w49(context);
            this.f = w49Var;
            this.n = w49Var;
            w49Var.setText(fi6.M0(2131754479, null));
            xyb.X(w49Var, vxb.Bi, null);
            w49Var.setProgressColor(vxb.v0(null, vxb.wi, false));
            int i = vxb.xi;
            int v0 = vxb.v0(null, i, false);
            vxb.v0(null, vxb.zi, false);
            w49Var.setBackground(nxb.e(v0, 14.0f));
            Drawable background = w49Var.getBackground();
            tyb M = xyb.M(i);
            w49Var.setBackground(background);
            xyb.j(w49Var, background, M, null, null);
            addView(w49Var, x2f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = bm.M(60.0f);
            w49 w49Var2 = new w49(context);
            this.e = w49Var2;
            w49Var2.setAllCaps(false);
            w49Var2.setMinWidth(M2);
            w49Var2.setMinimumWidth(M2);
            w49Var2.setTextSize(1, 14.0f);
            int i2 = vxb.Ai;
            xyb.X(w49Var2, i2, null);
            w49Var2.setText(fi6.M0(2131744415, null));
            tv9 G0 = vxb.G0(bm.M(3.0f), vxb.v0(null, i2, false));
            tyb g = xyb.g(i2, 25);
            w49Var2.setBackground(G0);
            xyb.j(w49Var2, G0, null, g, null);
            w49Var2.setTypeface(bm.o());
            mdf.a(w49Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            w49Var2.setOutlineProvider(null);
            addView(w49Var2, x2f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 11);
            w49Var.setOnClickListener(k1Var);
            w49Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        xyb.X(textView, vxb.A6, null);
        zs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(x2f.y());
        addView(textView, x2f.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        xyb.X(textView2, vxb.t6, null);
        zs8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(x2f.y());
        addView(textView2, x2f.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setAspectFit(true);
        mf0Var.setLayerNum(1);
        addView(mf0Var, x2f.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        ct ctVar;
        int i;
        if (!this.a || this.x == z) {
            return;
        }
        this.x = z;
        c(z2);
        if (!z3 || (ctVar = this.w) == null) {
            return;
        }
        o oVar = (o) ctVar;
        gt gtVar = ((ft) oVar.b).d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
        ro6 ro6Var = gtVar.a;
        if (z) {
            a(false, false, false);
            if (ro6Var.h(stickerSetCovered.set.id) >= 0) {
                return;
            }
            w49 w49Var = this.f;
            if (w49Var != null) {
                w49Var.a(true, true);
            }
            ro6Var.k(stickerSetCovered.set.id, stickerSetCovered);
        }
        i = ((e) gtVar).currentAccount;
        my6.d0(i).i2(gtVar.getParentActivity(), stickerSetCovered, z ? 2 : 1, gtVar, false, false);
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(fi6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(fi6.G(i, "Stickers", new Object[0]));
        }
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            ArrayList<TLRPC.Document> arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
            if (arrayList == null) {
                return;
            }
            long j = stickerSetCovered.set.thumb_document_id;
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    document = null;
                    break;
                }
                document = arrayList.get(i2);
                if (document != null && document.id == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (document == null && !arrayList.isEmpty()) {
                document = arrayList.get(0);
            }
        } else {
            document = stickerSetCovered.cover;
            if (document == null) {
                document = !stickerSetCovered.covers.isEmpty() ? stickerSetCovered.covers.get(0) : null;
            }
        }
        mf0 mf0Var = this.d;
        if (document == null) {
            mf0Var.o(null, null, "webp", null, stickerSetCovered);
            return;
        }
        TLObject x = uf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
        if (x == null) {
            x = document;
        }
        aqb d = is3.d(stickerSetCovered.set.thumbs, vxb.U6, 1.0f, false);
        boolean z3 = x instanceof TLRPC.Document;
        qt5 c = z3 ? qt5.c(uf4.x(document.thumbs, 90, false, null, false), document) : qt5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
        if (z3 && (xa7.M2(document, true) || xa7.P4(document))) {
            if (d != null) {
                mf0Var.q(qt5.b(document), "50_50", d, stickerSetCovered);
                return;
            } else {
                mf0Var.j(qt5.b(document), "50_50", c, null, 0, stickerSetCovered);
                return;
            }
        }
        if (c == null || c.p != 1) {
            mf0Var.o(c, "50_50", "webp", d, stickerSetCovered);
        } else {
            mf0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
        }
    }

    public final void c(boolean z) {
        if (this.a) {
            AnimatorSet animatorSet = this.r;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            boolean z2 = this.x;
            float f = 0.0f;
            float f2 = 1.0f;
            if (!z2) {
                f2 = 0.0f;
                f = 1.0f;
            }
            w49 w49Var = this.f;
            w49 w49Var2 = this.e;
            if (!z) {
                w49Var2.setVisibility(z2 ? 0 : 4);
                w49Var2.setAlpha(f2);
                w49Var2.setScaleX(f2);
                w49Var2.setScaleY(f2);
                w49Var.setVisibility(this.x ? 4 : 0);
                w49Var.setAlpha(f);
                w49Var.setScaleX(f);
                w49Var.setScaleY(f);
                return;
            }
            this.n = z2 ? w49Var2 : w49Var;
            w49Var.setVisibility(0);
            w49Var2.setVisibility(0);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w49Var2, (Property<w49, Float>) property, f2);
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(w49Var2, (Property<w49, Float>) property2, f2);
            float[] fArr = {f2};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(w49Var2, (Property<w49, Float>) property3, fArr), ObjectAnimator.ofFloat(w49Var, (Property<w49, Float>) property, f), ObjectAnimator.ofFloat(w49Var, (Property<w49, Float>) property2, f), ObjectAnimator.ofFloat(w49Var, (Property<w49, Float>) property3, f));
            this.r.addListener(new h0(this, (byte) 10));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
        }
    }

    public TLRPC.StickerSetCovered getStickersSet() {
        return this.s;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.x;
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (this.a && view == this.b) {
            i2 += Math.max(this.f.getMeasuredWidth(), this.e.getMeasuredWidth());
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, vxb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.h ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(ct ctVar) {
        this.w = ctVar;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
