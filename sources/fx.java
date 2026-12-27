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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fx extends View implements god {
    public final xu5 a;
    public final bz b;
    public yx c;
    public yx d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public xy n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public fx(Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.s = an.M(18.0f);
        this.w = an.M(10.0f);
        this.a = xu5Var;
        this.b = bzVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.p0(an.M(6.0f));
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        if (this.n != null) {
            if (this.f) {
                this.h.g(canvas);
            }
            canvas.save();
            canvas.translate(this.s, an.M(10.0f));
            yx yxVar = this.c;
            xu5 xu5Var = this.a;
            int i2 = 0;
            if (yxVar != null) {
                o.s(xu5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(xu5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                bz bzVar = this.b;
                float M = (bzVar == null || !bzVar.K) ? an.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (bzVar != null && bzVar.K) {
                    i2 = an.M(17.0f);
                }
                canvas.drawLine(M, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, o.w1);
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
        yx yxVar = this.c;
        bz bzVar = this.b;
        xu5 xu5Var = this.a;
        if (yxVar != null && (g2 = o.g(xu5Var, bzVar, yxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null && (g = o.g(xu5Var, bzVar, yxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) oo6.M0(2131754853, null));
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
        xy xyVar = this.n;
        this.e = xyVar.b != xyVar.a.articles.size() - 1;
        xy xyVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = xyVar2.a.articles.get(xyVar2.b);
        int M = an.M(pwa.V0 - 16);
        long j = pagerelatedarticle.photo_id;
        bz bzVar = this.b;
        TLRPC.Photo f2 = j != 0 ? bzVar != null ? az.f(bzVar.I, j) : az.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (f2 != null) {
            this.f = true;
            TLRPC.PhotoSize y = gk4.y(f2.sizes, an.b1(false), false, null, false);
            TLRPC.PhotoSize y2 = gk4.y(f2.sizes, 80, true, null, false);
            if (y == y2) {
                y2 = null;
            }
            imageReceiver2.Y(mz5.i(y, f2), "64_64", mz5.i(y2, f2), "64_64_b", null, y.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = an.M(60.0f);
        int M3 = size - an.M(36.0f);
        if (this.f) {
            float M4 = an.M(44.0f);
            imageReceiver.h0((size - r5) - an.M(8.0f), an.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.Q0 + an.M(6.0f)));
        }
        int M5 = an.M(18.0f);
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
        yx yxVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (yxVar != null) {
            int lineCount = yxVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = dd9.v(f, this.c.d.getHeight(), M);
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
            yx yxVar2 = this.c;
            yxVar2.s = i8;
            yxVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = oo6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = oo6.a0(null, null, 2131753993, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? oo6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = oo6.a0(null, null, 2131754009, objArr2);
        }
        yx n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((bzVar == null || !bzVar.K) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : yib.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = dd9.v(f, M, height);
            }
            M5 = height;
            yx yxVar3 = this.d;
            yxVar3.s = i8;
            yxVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
