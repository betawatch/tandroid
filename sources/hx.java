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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hx extends View implements e5c {
    public final ev5 a;
    public final dz b;
    public ay c;
    public ay d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public zy n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public hx(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.s = cn.M(18.0f);
        this.w = cn.M(10.0f);
        this.a = ev5Var;
        this.b = dzVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.p0(cn.M(6.0f));
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.h(this);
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
            canvas.translate(this.s, cn.M(10.0f));
            ay ayVar = this.c;
            ev5 ev5Var = this.a;
            int i2 = 0;
            if (ayVar != null) {
                o.s(ev5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(ev5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                dz dzVar = this.b;
                float M = (dzVar == null || !dzVar.K) ? cn.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (dzVar != null && dzVar.K) {
                    i2 = cn.M(17.0f);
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
        ay ayVar = this.c;
        dz dzVar = this.b;
        ev5 ev5Var = this.a;
        if (ayVar != null && (g2 = o.g(ev5Var, dzVar, ayVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null && (g = o.g(ev5Var, dzVar, ayVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) uo6.M0(2131754853, null));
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
        zy zyVar = this.n;
        this.e = zyVar.b != zyVar.a.articles.size() - 1;
        zy zyVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = zyVar2.a.articles.get(zyVar2.b);
        int M = cn.M(xwa.V0 - 16);
        long j = pagerelatedarticle.photo_id;
        dz dzVar = this.b;
        TLRPC.Photo e = j != 0 ? dzVar != null ? cz.e(dzVar.I, j) : cz.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (e != null) {
            this.f = true;
            TLRPC.PhotoSize y = mk4.y(e.sizes, cn.b1(false), false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(e.sizes, 80, true, null, false);
            if (y == y2) {
                y2 = null;
            }
            imageReceiver2.Y(tz5.i(y, e), "64_64", tz5.i(y2, e), "64_64_b", null, y.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = cn.M(60.0f);
        int M3 = size - cn.M(36.0f);
        if (this.f) {
            float M4 = cn.M(44.0f);
            imageReceiver.h0((size - r5) - cn.M(8.0f), cn.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.Q0 + cn.M(6.0f)));
        }
        int M5 = cn.M(18.0f);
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
        ay ayVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (ayVar != null) {
            int lineCount = ayVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = hd9.v(f, this.c.d.getHeight(), M);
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
            ay ayVar2 = this.c;
            ayVar2.s = i8;
            ayVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = uo6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = uo6.a0(null, null, 2131753993, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? uo6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = uo6.a0(null, null, 2131754009, objArr2);
        }
        ay n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((dzVar == null || !dzVar.K) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : fjb.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = hd9.v(f, M, height);
            }
            M5 = height;
            ay ayVar3 = this.d;
            ayVar3.s = i8;
            ayVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
