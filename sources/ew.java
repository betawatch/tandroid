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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ew extends View implements kub {
    public final jo5 a;
    public final zx b;
    public xw c;
    public xw d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public vx n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public ew(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.s = am.M(18.0f);
        this.w = am.M(10.0f);
        this.a = jo5Var;
        this.b = zxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(am.M(6.0f));
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.h(this);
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
            canvas.translate(this.s, am.M(10.0f));
            xw xwVar = this.c;
            jo5 jo5Var = this.a;
            int i2 = 0;
            if (xwVar != null) {
                o.s(jo5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(jo5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                zx zxVar = this.b;
                float M = (zxVar == null || !zxVar.H) ? am.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (zxVar != null && zxVar.H) {
                    i2 = am.M(17.0f);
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
        xw xwVar = this.c;
        zx zxVar = this.b;
        jo5 jo5Var = this.a;
        if (xwVar != null && (g2 = o.g(jo5Var, zxVar, xwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null && (g = o.g(jo5Var, zxVar, xwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) jh6.M0(2131754853, null));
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
        vx vxVar = this.n;
        this.e = vxVar.b != vxVar.a.articles.size() - 1;
        vx vxVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = vxVar2.a.articles.get(vxVar2.b);
        int M = am.M(uma.U0 - 16);
        long j = pagerelatedarticle.photo_id;
        zx zxVar = this.b;
        TLRPC.Photo e = j != 0 ? zxVar != null ? yx.e(zxVar.F, j) : yx.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (e != null) {
            this.f = true;
            TLRPC.PhotoSize x = gf4.x(e.sizes, am.a1(false), false, null, false);
            TLRPC.PhotoSize x2 = gf4.x(e.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(vs5.i(x, e), "64_64", vs5.i(x2, e), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = am.M(60.0f);
        int M3 = size - am.M(36.0f);
        if (this.f) {
            float M4 = am.M(44.0f);
            imageReceiver.i0((size - r5) - am.M(8.0f), am.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.N0 + am.M(6.0f)));
        }
        int M5 = am.M(18.0f);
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
        xw xwVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (xwVar != null) {
            int lineCount = xwVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = gp9.w(f, this.c.d.getHeight(), M);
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
            xw xwVar2 = this.c;
            xwVar2.s = i8;
            xwVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = jh6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = jh6.a0(null, null, 2131754025, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? jh6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = jh6.a0(null, null, 2131754041, objArr2);
        }
        xw n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((zxVar == null || !zxVar.H) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = gp9.w(f, M, height);
            }
            M5 = height;
            xw xwVar3 = this.d;
            xwVar3.s = i8;
            xwVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
