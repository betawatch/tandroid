// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hv extends View implements frb {
    public final xl5 a;
    public final cx b;
    public aw c;
    public aw d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public yw n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public hv(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.s = gl.M(18.0f);
        this.w = gl.M(10.0f);
        this.a = xl5Var;
        this.b = cxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(gl.M(6.0f));
    }

    @Override // frb
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            arrayList.add(awVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            awVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            awVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        if (this.n != null) {
            if (this.f) {
                this.h.h(canvas, null);
            }
            canvas.save();
            canvas.translate(this.s, gl.M(10.0f));
            aw awVar = this.c;
            xl5 xl5Var = this.a;
            int i2 = 0;
            if (awVar != null) {
                o.s(xl5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(xl5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                cx cxVar = this.b;
                float M = (cxVar == null || !cxVar.H) ? gl.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (cxVar != null && cxVar.H) {
                    i2 = gl.M(17.0f);
                }
                canvas.drawLine(M, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, o.t1);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        aw awVar = this.c;
        cx cxVar = this.b;
        xl5 xl5Var = this.a;
        if (awVar != null && (g2 = o.g(xl5Var, cxVar, awVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        aw awVar2 = this.d;
        if (awVar2 != null && (g = o.g(xl5Var, cxVar, awVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) ue6.M0(2131754853, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ImageReceiver imageReceiver;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        String format;
        int size = View.MeasureSpec.getSize(i);
        yw ywVar = this.n;
        this.e = ywVar.b != ywVar.a.articles.size() - 1;
        yw ywVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = ywVar2.a.articles.get(ywVar2.b);
        int M = gl.M(wja.V0 - 16);
        long j = pagerelatedarticle.photo_id;
        cx cxVar = this.b;
        TLRPC.Photo e = j != 0 ? cxVar != null ? bx.e(cxVar.F, j) : bx.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (e != null) {
            this.f = true;
            TLRPC.PhotoSize x = ud4.x(e.sizes, gl.Z0(false), false, null, false);
            TLRPC.PhotoSize x2 = ud4.x(e.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(iq5.i(x, e), "64_64", iq5.i(x2, e), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = gl.M(60.0f);
        int M3 = size - gl.M(36.0f);
        if (this.f) {
            float M4 = gl.M(44.0f);
            imageReceiver.i0((size - r5) - gl.M(8.0f), gl.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.N0 + gl.M(6.0f)));
        }
        int M5 = gl.M(18.0f);
        String str = pagerelatedarticle.title;
        if (str != null) {
            i4 = M3;
            i5 = 1;
            i3 = M2;
            f = 6.0f;
            this.c = o.n(this.a, this, str, null, i4, this.w, this.n, Layout.Alignment.ALIGN_NORMAL, 3, this.b);
        } else {
            i3 = M2;
            i4 = M3;
            i5 = 1;
            f = 6.0f;
        }
        aw awVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (awVar != null) {
            int lineCount = awVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = nm9.v(f, this.c.d.getHeight(), M);
            M5 = this.c.d.getHeight() + M5;
            int i10 = 0;
            while (true) {
                if (i10 >= lineCount) {
                    i7 = 0;
                    break;
                } else {
                    if (this.c.d.getLineLeft(i10) != 0.0f) {
                        i7 = i5;
                        break;
                    }
                    i10++;
                }
            }
            aw awVar2 = this.c;
            awVar2.s = i8;
            awVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = ue6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = ue6.a0(null, null, 2131754025, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? ue6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = ue6.a0(null, null, 2131754041, objArr2);
        }
        aw n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((cxVar == null || !cxVar.H) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : n5b.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = nm9.v(f, M, height);
            }
            M5 = height;
            aw awVar3 = this.d;
            awVar3.s = i8;
            awVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
