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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pt extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final cg0 d;
    public final l49 e;
    public final l49 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public rrc s;
    public ot w;
    public boolean x;

    public pt(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            l49 l49Var = new l49(context);
            this.f = l49Var;
            this.n = l49Var;
            l49Var.setText(ki6.M0(2131754479, null));
            cke.X(l49Var, aje.Bi, null);
            l49Var.setProgressColor(aje.v0(null, aje.wi, false));
            int i = aje.xi;
            int v0 = aje.v0(null, i, false);
            aje.v0(null, aje.zi, false);
            l49Var.setBackground(sie.e(v0, 14.0f));
            Drawable background = l49Var.getBackground();
            yje M = cke.M(i);
            l49Var.setBackground(background);
            cke.j(l49Var, background, M, null, null);
            addView(l49Var, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = nm.M(60.0f);
            l49 l49Var2 = new l49(context);
            this.e = l49Var2;
            l49Var2.setAllCaps(false);
            l49Var2.setMinWidth(M2);
            l49Var2.setMinimumWidth(M2);
            l49Var2.setTextSize(1, 14.0f);
            int i2 = aje.Ai;
            cke.X(l49Var2, i2, null);
            l49Var2.setText(ki6.M0(2131744308, null));
            wu9 H0 = aje.H0(nm.M(3.0f), aje.v0(null, i2, false));
            yje g = cke.g(i2, 25);
            l49Var2.setBackground(H0);
            cke.j(l49Var2, H0, null, g, null);
            l49Var2.setTypeface(nm.o());
            t1i.a(l49Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            l49Var2.setOutlineProvider(null);
            addView(l49Var2, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 12);
            l49Var.setOnClickListener(j1Var);
            l49Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        cke.X(textView, aje.A6, null);
        vs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(nqh.y());
        addView(textView, nqh.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        cke.X(textView2, aje.t6, null);
        vs8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(nqh.y());
        addView(textView2, nqh.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setAspectFit(true);
        cg0Var.setLayerNum(1);
        addView(cg0Var, nqh.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        ot otVar;
        int i;
        if (!this.a || this.x == z) {
            return;
        }
        this.x = z;
        c(z2);
        if (!z3 || (otVar = this.w) == null) {
            return;
        }
        n nVar = (n) otVar;
        st stVar = ((rt) nVar.b).d;
        rrc rrcVar = (rrc) nVar.c;
        xo6 xo6Var = stVar.a;
        if (z) {
            a(false, false, false);
            if (xo6Var.h(rrcVar.set.id) >= 0) {
                return;
            }
            l49 l49Var = this.f;
            if (l49Var != null) {
                l49Var.a(true, true);
            }
            xo6Var.k(rrcVar.set.id, rrcVar);
        }
        i = ((e) stVar).currentAccount;
        sy6.e0(i).j2(stVar.getParentActivity(), rrcVar, z ? 2 : 1, stVar, false, false);
    }

    public final void b(rrc rrcVar, boolean z) {
        TLRPC.Document document;
        this.h = z;
        this.s = rrcVar;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = rrcVar.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(ki6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(ki6.G(i, "Stickers", new Object[0]));
        }
        if (rrcVar instanceof trc) {
            ArrayList<TLRPC.Document> arrayList = ((trc) rrcVar).documents;
            if (arrayList == null) {
                return;
            }
            long j = rrcVar.set.thumb_document_id;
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
            document = rrcVar.cover;
            if (document == null) {
                document = !rrcVar.covers.isEmpty() ? rrcVar.covers.get(0) : null;
            }
        }
        cg0 cg0Var = this.d;
        if (document == null) {
            cg0Var.o(null, null, "webp", null, rrcVar);
            return;
        }
        TLObject y = og4.y(rrcVar.set.thumbs, 90, false, null, false);
        if (y == null) {
            y = document;
        }
        lob d = at3.d(rrcVar.set.thumbs, aje.U6, 1.0f, false);
        boolean z3 = y instanceof TLRPC.Document;
        yt5 c = z3 ? yt5.c(og4.y(document.thumbs, 90, false, null, false), document) : yt5.k((TLRPC.PhotoSize) y, document, rrcVar.set.thumb_version);
        if (z3 && (xa7.V2(document, true) || xa7.a5(document))) {
            if (d != null) {
                cg0Var.q(yt5.b(document), "50_50", d, rrcVar);
                return;
            } else {
                cg0Var.i(yt5.b(document), "50_50", c, null, 0, rrcVar);
                return;
            }
        }
        if (c == null || c.p != 1) {
            cg0Var.o(c, "50_50", "webp", d, rrcVar);
        } else {
            cg0Var.o(c, "50_50", "tgs", d, rrcVar);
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
            l49 l49Var = this.f;
            l49 l49Var2 = this.e;
            if (!z) {
                l49Var2.setVisibility(z2 ? 0 : 4);
                l49Var2.setAlpha(f2);
                l49Var2.setScaleX(f2);
                l49Var2.setScaleY(f2);
                l49Var.setVisibility(this.x ? 4 : 0);
                l49Var.setAlpha(f);
                l49Var.setScaleX(f);
                l49Var.setScaleY(f);
                return;
            }
            this.n = z2 ? l49Var2 : l49Var;
            l49Var.setVisibility(0);
            l49Var2.setVisibility(0);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(l49Var2, (Property<l49, Float>) property, f2);
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(l49Var2, (Property<l49, Float>) property2, f2);
            float[] fArr = {f2};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(l49Var2, (Property<l49, Float>) property3, fArr), ObjectAnimator.ofFloat(l49Var, (Property<l49, Float>) property, f), ObjectAnimator.ofFloat(l49Var, (Property<l49, Float>) property2, f), ObjectAnimator.ofFloat(l49Var, (Property<l49, Float>) property3, f));
            this.r.addListener(new g0(this, (byte) 12));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
        }
    }

    public rrc getStickersSet() {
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, aje.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.h ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(ot otVar) {
        this.w = otVar;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
