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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class rs extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final bf0 d;
    public final e19 e;
    public final e19 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public qs w;
    public boolean x;

    public rs(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            e19 e19Var = new e19(context);
            this.f = e19Var;
            this.n = e19Var;
            e19Var.setText(qf6.M0(2131754479, null));
            uub.X(e19Var, wtb.Ji, null);
            e19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
            int i = wtb.Fi;
            int w0 = wtb.w0(null, i, false);
            wtb.w0(null, wtb.Hi, false);
            e19Var.setBackground(otb.e(w0, 14.0f));
            Drawable background = e19Var.getBackground();
            qub M = uub.M(i);
            e19Var.setBackground(background);
            uub.j(e19Var, background, M, null, null);
            addView(e19Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = pl.M(60.0f);
            e19 e19Var2 = new e19(context);
            this.e = e19Var2;
            e19Var2.setAllCaps(false);
            e19Var2.setMinWidth(M2);
            e19Var2.setMinimumWidth(M2);
            e19Var2.setTextSize(1, 14.0f);
            int i2 = wtb.Ii;
            uub.X(e19Var2, i2, null);
            e19Var2.setText(qf6.M0(2131744496, null));
            fg0 H0 = wtb.H0(pl.M(3.0f), wtb.w0(null, i2, false));
            qub g = uub.g(i2, 25);
            e19Var2.setBackground(H0);
            uub.j(e19Var2, H0, null, g, null);
            e19Var2.setTypeface(pl.o());
            i9f.a(e19Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            e19Var2.setOutlineProvider(null);
            addView(e19Var2, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 10);
            e19Var.setOnClickListener(k1Var);
            e19Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        uub.X(textView, wtb.G6, null);
        op8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(sye.y());
        addView(textView, sye.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        uub.X(textView2, wtb.z6, null);
        op8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(sye.y());
        addView(textView2, sye.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.setAspectFit(true);
        bf0Var.setLayerNum(1);
        addView(bf0Var, sye.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        qs qsVar;
        int i;
        if (!this.a || this.x == z) {
            return;
        }
        this.x = z;
        c(z2);
        if (!z3 || (qsVar = this.w) == null) {
            return;
        }
        o oVar = (o) qsVar;
        us usVar = ((ts) oVar.b).d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
        bm6 bm6Var = usVar.a;
        if (z) {
            a(false, false, false);
            if (bm6Var.h(stickerSetCovered.set.id) >= 0) {
                return;
            }
            e19 e19Var = this.f;
            if (e19Var != null) {
                e19Var.a(true, true);
            }
            bm6Var.k(stickerSetCovered.set.id, stickerSetCovered);
        }
        i = ((e) usVar).currentAccount;
        iw6.d0(i).i2(usVar.getParentActivity(), stickerSetCovered, z ? 2 : 1, usVar, false, false);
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
            textView.setText(qf6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(qf6.G(i, "Stickers", new Object[0]));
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
        bf0 bf0Var = this.d;
        if (document == null) {
            bf0Var.o(null, null, "webp", null, stickerSetCovered);
            return;
        }
        TLObject x = qe4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
        if (x == null) {
            x = document;
        }
        cmb d = nr3.d(stickerSetCovered.set.thumbs, wtb.a7, 1.0f, false);
        boolean z3 = x instanceof TLRPC.Document;
        er5 c = z3 ? er5.c(qe4.x(document.thumbs, 90, false, null, false), document) : er5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
        if (z3 && (u87.L2(document, true) || u87.N4(document))) {
            if (d != null) {
                bf0Var.q(er5.b(document), "50_50", d, stickerSetCovered);
                return;
            } else {
                bf0Var.j(er5.b(document), "50_50", c, null, 0, stickerSetCovered);
                return;
            }
        }
        if (c == null || c.p != 1) {
            bf0Var.o(c, "50_50", "webp", d, stickerSetCovered);
        } else {
            bf0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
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
            e19 e19Var = this.f;
            e19 e19Var2 = this.e;
            if (!z) {
                e19Var2.setVisibility(z2 ? 0 : 4);
                e19Var2.setAlpha(f2);
                e19Var2.setScaleX(f2);
                e19Var2.setScaleY(f2);
                e19Var.setVisibility(this.x ? 4 : 0);
                e19Var.setAlpha(f);
                e19Var.setScaleX(f);
                e19Var.setScaleY(f);
                return;
            }
            this.n = z2 ? e19Var2 : e19Var;
            e19Var.setVisibility(0);
            e19Var2.setVisibility(0);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e19Var2, (Property<e19, Float>) property, f2);
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(e19Var2, (Property<e19, Float>) property2, f2);
            float[] fArr = {f2};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(e19Var2, (Property<e19, Float>) property3, fArr), ObjectAnimator.ofFloat(e19Var, (Property<e19, Float>) property, f), ObjectAnimator.ofFloat(e19Var, (Property<e19, Float>) property2, f), ObjectAnimator.ofFloat(e19Var, (Property<e19, Float>) property3, f));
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(64.0f) + (this.h ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(qs qsVar) {
        this.w = qsVar;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
