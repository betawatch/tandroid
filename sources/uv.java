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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class uv extends View implements yrb {
    public final sm5 a;
    public final px b;
    public nw c;
    public nw d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public lx n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public uv(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.s = ol.M(18.0f);
        this.w = ol.M(10.0f);
        this.a = sm5Var;
        this.b = pxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(ol.M(6.0f));
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.h(this);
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
            canvas.translate(this.s, ol.M(10.0f));
            nw nwVar = this.c;
            sm5 sm5Var = this.a;
            int i2 = 0;
            if (nwVar != null) {
                o.s(sm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(sm5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                px pxVar = this.b;
                float M = (pxVar == null || !pxVar.H) ? ol.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (pxVar != null && pxVar.H) {
                    i2 = ol.M(17.0f);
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
        nw nwVar = this.c;
        px pxVar = this.b;
        sm5 sm5Var = this.a;
        if (nwVar != null && (g2 = o.g(sm5Var, pxVar, nwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null && (g = o.g(sm5Var, pxVar, nwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) pf6.M0(2131754853, null));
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
        lx lxVar = this.n;
        this.e = lxVar.b != lxVar.a.articles.size() - 1;
        lx lxVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = lxVar2.a.articles.get(lxVar2.b);
        int M = ol.M(mka.U0 - 16);
        long j = pagerelatedarticle.photo_id;
        px pxVar = this.b;
        TLRPC.Photo e = j != 0 ? pxVar != null ? ox.e(pxVar.F, j) : ox.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (e != null) {
            this.f = true;
            TLRPC.PhotoSize x = qe4.x(e.sizes, ol.Z0(false), false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(e.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(dr5.i(x, e), "64_64", dr5.i(x2, e), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = ol.M(60.0f);
        int M3 = size - ol.M(36.0f);
        if (this.f) {
            float M4 = ol.M(44.0f);
            imageReceiver.i0((size - r5) - ol.M(8.0f), ol.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.N0 + ol.M(6.0f)));
        }
        int M5 = ol.M(18.0f);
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
        nw nwVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (nwVar != null) {
            int lineCount = nwVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = dn9.w(f, this.c.d.getHeight(), M);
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
            nw nwVar2 = this.c;
            nwVar2.s = i8;
            nwVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = pf6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = pf6.a0(null, null, 2131754025, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? pf6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = pf6.a0(null, null, 2131754041, objArr2);
        }
        nw n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((pxVar == null || !pxVar.H) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : g6b.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = dn9.w(f, M, height);
            }
            M5 = height;
            nw nwVar3 = this.d;
            nwVar3.s = i8;
            nwVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
