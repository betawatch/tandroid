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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hw extends View implements j4c {
    public final bu5 a;
    public final dy b;
    public ax c;
    public ax d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public yx n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public hw(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.s = cm.M(18.0f);
        this.w = cm.M(10.0f);
        this.a = bu5Var;
        this.b = dyVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.p0(cm.M(6.0f));
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.h(this);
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
            canvas.translate(this.s, cm.M(10.0f));
            ax axVar = this.c;
            bu5 bu5Var = this.a;
            int i2 = 0;
            if (axVar != null) {
                o.s(bu5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(bu5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                dy dyVar = this.b;
                float M = (dyVar == null || !dyVar.K) ? cm.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (dyVar != null && dyVar.K) {
                    i2 = cm.M(17.0f);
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
        ax axVar = this.c;
        dy dyVar = this.b;
        bu5 bu5Var = this.a;
        if (axVar != null && (g2 = o.g(bu5Var, dyVar, axVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ax axVar2 = this.d;
        if (axVar2 != null && (g = o.g(bu5Var, dyVar, axVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) on6.M0(2131754853, null));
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
        yx yxVar = this.n;
        this.e = yxVar.b != yxVar.a.articles.size() - 1;
        yx yxVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = yxVar2.a.articles.get(yxVar2.b);
        int M = cm.M(hwa.V0 - 16);
        long j = pagerelatedarticle.photo_id;
        dy dyVar = this.b;
        TLRPC.Photo e = j != 0 ? dyVar != null ? cy.e(dyVar.I, j) : cy.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (e != null) {
            this.f = true;
            TLRPC.PhotoSize x = kj4.x(e.sizes, cm.a1(false), false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(e.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Y(qy5.i(x, e), "64_64", qy5.i(x2, e), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = cm.M(60.0f);
        int M3 = size - cm.M(36.0f);
        if (this.f) {
            float M4 = cm.M(44.0f);
            imageReceiver.h0((size - r5) - cm.M(8.0f), cm.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.Q0 + cm.M(6.0f)));
        }
        int M5 = cm.M(18.0f);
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
        ax axVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (axVar != null) {
            int lineCount = axVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = le9.w(f, this.c.d.getHeight(), M);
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
            ax axVar2 = this.c;
            axVar2.s = i8;
            axVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = on6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = on6.a0(null, null, 2131754025, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? on6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = on6.a0(null, null, 2131754041, objArr2);
        }
        ax n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((dyVar == null || !dyVar.K) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : gib.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = le9.w(f, M, height);
            }
            M5 = height;
            ax axVar3 = this.d;
            axVar3.s = i8;
            axVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
