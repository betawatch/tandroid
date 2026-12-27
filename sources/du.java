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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class du extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final vg0 d;
    public final ic9 e;
    public final ic9 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public cu w;
    public boolean x;

    public du(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            ic9 ic9Var = new ic9(context);
            this.f = ic9Var;
            this.n = ic9Var;
            ic9Var.setText(oo6.M0(2131754479, null));
            hrd.X(ic9Var, fqd.Bi, null);
            ic9Var.setProgressColor(fqd.v0(null, fqd.wi, false));
            int i = fqd.xi;
            int v0 = fqd.v0(null, i, false);
            fqd.v0(null, fqd.zi, false);
            ic9Var.setBackground(xpd.e(v0, 14.0f));
            Drawable background = ic9Var.getBackground();
            drd M = hrd.M(i);
            ic9Var.setBackground(background);
            hrd.j(ic9Var, background, M, null, null);
            addView(ic9Var, hyg.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = an.M(60.0f);
            ic9 ic9Var2 = new ic9(context);
            this.e = ic9Var2;
            ic9Var2.setAllCaps(false);
            ic9Var2.setMinWidth(M2);
            ic9Var2.setMinimumWidth(M2);
            ic9Var2.setTextSize(1, 14.0f);
            int i2 = fqd.Ai;
            hrd.X(ic9Var2, i2, null);
            ic9Var2.setText(oo6.M0(2131744308, null));
            f3a H0 = fqd.H0(an.M(3.0f), fqd.v0(null, i2, false));
            drd g = hrd.g(i2, 25);
            ic9Var2.setBackground(H0);
            hrd.j(ic9Var2, H0, null, g, null);
            ic9Var2.setTypeface(an.o());
            i9h.a(ic9Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            ic9Var2.setOutlineProvider(null);
            addView(ic9Var2, hyg.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 12);
            ic9Var.setOnClickListener(j1Var);
            ic9Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        hrd.X(textView, fqd.A6, null);
        g09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(hyg.y());
        addView(textView, hyg.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        hrd.X(textView2, fqd.t6, null);
        g09.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(hyg.y());
        addView(textView2, hyg.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setLayerNum(1);
        addView(vg0Var, hyg.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        cu cuVar;
        int i;
        if (!this.a || this.x == z) {
            return;
        }
        this.x = z;
        c(z2);
        if (!z3 || (cuVar = this.w) == null) {
            return;
        }
        n nVar = (n) cuVar;
        gu guVar = ((fu) nVar.b).d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) nVar.c;
        dv6 dv6Var = guVar.a;
        if (z) {
            a(false, false, false);
            if (dv6Var.h(stickerSetCovered.set.id) >= 0) {
                return;
            }
            ic9 ic9Var = this.f;
            if (ic9Var != null) {
                ic9Var.a(true, true);
            }
            dv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
        }
        i = ((e) guVar).currentAccount;
        c57.e0(i).j2(guVar.getParentActivity(), stickerSetCovered, z ? 2 : 1, guVar, false, false);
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
            textView.setText(oo6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(oo6.G(i, "Stickers", new Object[0]));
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
        vg0 vg0Var = this.d;
        if (document == null) {
            vg0Var.o(null, null, "webp", null, stickerSetCovered);
            return;
        }
        TLObject y = gk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
        if (y == null) {
            y = document;
        }
        czb d = aw3.d(stickerSetCovered.set.thumbs, fqd.U6, 1.0f, false);
        boolean z3 = y instanceof TLRPC.Document;
        mz5 c = z3 ? mz5.c(gk4.y(document.thumbs, 90, false, null, false), document) : mz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
        if (z3 && (hh7.U2(document, true) || hh7.Z4(document))) {
            if (d != null) {
                vg0Var.q(mz5.b(document), "50_50", d, stickerSetCovered);
                return;
            } else {
                vg0Var.j(mz5.b(document), "50_50", c, null, 0, stickerSetCovered);
                return;
            }
        }
        if (c == null || c.p != 1) {
            vg0Var.o(c, "50_50", "webp", d, stickerSetCovered);
        } else {
            vg0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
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
            ic9 ic9Var = this.f;
            ic9 ic9Var2 = this.e;
            if (!z) {
                ic9Var2.setVisibility(z2 ? 0 : 4);
                ic9Var2.setAlpha(f2);
                ic9Var2.setScaleX(f2);
                ic9Var2.setScaleY(f2);
                ic9Var.setVisibility(this.x ? 4 : 0);
                ic9Var.setAlpha(f);
                ic9Var.setScaleX(f);
                ic9Var.setScaleY(f);
                return;
            }
            this.n = z2 ? ic9Var2 : ic9Var;
            ic9Var.setVisibility(0);
            ic9Var2.setVisibility(0);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ic9Var2, (Property<ic9, Float>) property, f2);
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ic9Var2, (Property<ic9, Float>) property2, f2);
            float[] fArr = {f2};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ic9Var2, (Property<ic9, Float>) property3, fArr), ObjectAnimator.ofFloat(ic9Var, (Property<ic9, Float>) property, f), ObjectAnimator.ofFloat(ic9Var, (Property<ic9, Float>) property2, f), ObjectAnimator.ofFloat(ic9Var, (Property<ic9, Float>) property3, f));
            this.r.addListener(new g0(this, (byte) 12));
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.h ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(cu cuVar) {
        this.w = cuVar;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
