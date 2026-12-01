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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ds extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final ne0 d;
    public final m09 e;
    public final m09 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public cs w;
    public boolean x;

    public ds(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            m09 m09Var = new m09(context);
            this.f = m09Var;
            this.n = m09Var;
            m09Var.setText(ve6.M0(2131754479, null));
            aub.X(m09Var, ctb.Ji, null);
            m09Var.setProgressColor(ctb.w0(null, ctb.Ei, false));
            int i = ctb.Fi;
            int w0 = ctb.w0(null, i, false);
            ctb.w0(null, ctb.Hi, false);
            m09Var.setBackground(usb.e(w0, 14.0f));
            Drawable background = m09Var.getBackground();
            wtb M = aub.M(i);
            m09Var.setBackground(background);
            aub.j(m09Var, background, M, null, null);
            addView(m09Var, uxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = gl.M(60.0f);
            m09 m09Var2 = new m09(context);
            this.e = m09Var2;
            m09Var2.setAllCaps(false);
            m09Var2.setMinWidth(M2);
            m09Var2.setMinimumWidth(M2);
            m09Var2.setTextSize(1, 14.0f);
            int i2 = ctb.Ii;
            aub.X(m09Var2, i2, null);
            m09Var2.setText(ve6.M0(2131744504, null));
            rf0 H0 = ctb.H0(gl.M(3.0f), ctb.w0(null, i2, false));
            wtb g = aub.g(i2, 25);
            m09Var2.setBackground(H0);
            aub.j(m09Var2, H0, null, g, null);
            m09Var2.setTypeface(gl.o());
            i8f.a(m09Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            m09Var2.setOutlineProvider(null);
            addView(m09Var2, uxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 10);
            m09Var.setOnClickListener(k1Var);
            m09Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        aub.X(textView, ctb.G6, null);
        yo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(uxe.y());
        addView(textView, uxe.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        aub.X(textView2, ctb.z6, null);
        yo8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(uxe.y());
        addView(textView2, uxe.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setAspectFit(true);
        ne0Var.setLayerNum(1);
        addView(ne0Var, uxe.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        cs csVar;
        int i;
        if (!this.a || this.x == z) {
            return;
        }
        this.x = z;
        c(z2);
        if (!z3 || (csVar = this.w) == null) {
            return;
        }
        o oVar = (o) csVar;
        gs gsVar = ((fs) oVar.b).d;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
        gl6 gl6Var = gsVar.a;
        if (z) {
            a(false, false, false);
            if (gl6Var.h(stickerSetCovered.set.id) >= 0) {
                return;
            }
            m09 m09Var = this.f;
            if (m09Var != null) {
                m09Var.a(true, true);
            }
            gl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
        }
        i = ((e) gsVar).currentAccount;
        ov6.d0(i).i2(gsVar.getParentActivity(), stickerSetCovered, z ? 2 : 1, gsVar, false, false);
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
            textView.setText(ve6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(ve6.G(i, "Stickers", new Object[0]));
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
        ne0 ne0Var = this.d;
        if (document == null) {
            ne0Var.o(null, null, "webp", null, stickerSetCovered);
            return;
        }
        TLObject x = vd4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
        if (x == null) {
            x = document;
        }
        ilb d = sq3.d(stickerSetCovered.set.thumbs, ctb.a7, 1.0f, false);
        boolean z3 = x instanceof TLRPC.Document;
        jq5 c = z3 ? jq5.c(vd4.x(document.thumbs, 90, false, null, false), document) : jq5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
        if (z3 && (a87.K2(document, true) || a87.M4(document))) {
            if (d != null) {
                ne0Var.q(jq5.b(document), "50_50", d, stickerSetCovered);
                return;
            } else {
                ne0Var.j(jq5.b(document), "50_50", c, null, 0, stickerSetCovered);
                return;
            }
        }
        if (c == null || c.p != 1) {
            ne0Var.o(c, "50_50", "webp", d, stickerSetCovered);
        } else {
            ne0Var.o(c, "50_50", "tgs", d, stickerSetCovered);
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
            m09 m09Var = this.f;
            m09 m09Var2 = this.e;
            if (!z) {
                m09Var2.setVisibility(z2 ? 0 : 4);
                m09Var2.setAlpha(f2);
                m09Var2.setScaleX(f2);
                m09Var2.setScaleY(f2);
                m09Var.setVisibility(this.x ? 4 : 0);
                m09Var.setAlpha(f);
                m09Var.setScaleX(f);
                m09Var.setScaleY(f);
                return;
            }
            this.n = z2 ? m09Var2 : m09Var;
            m09Var.setVisibility(0);
            m09Var2.setVisibility(0);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m09Var2, (Property<m09, Float>) property, f2);
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(m09Var2, (Property<m09, Float>) property2, f2);
            float[] fArr = {f2};
            Property property3 = View.SCALE_Y;
            animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(m09Var2, (Property<m09, Float>) property3, fArr), ObjectAnimator.ofFloat(m09Var, (Property<m09, Float>) property, f), ObjectAnimator.ofFloat(m09Var, (Property<m09, Float>) property2, f), ObjectAnimator.ofFloat(m09Var, (Property<m09, Float>) property3, f));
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ctb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.h ? 1 : 0), TLObject.FLAG_30));
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(cs csVar) {
        this.w = csVar;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
