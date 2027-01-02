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
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pw extends View implements ete {
    public final ik5 a;
    public final hy b;
    public gx c;
    public gx d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public dy n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public pw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.s = pm.M(18.0f);
        this.w = pm.M(10.0f);
        this.a = ik5Var;
        this.b = hyVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.o0(pm.M(6.0f));
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.f(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.f(this);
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
            canvas.translate(this.s, pm.M(10.0f));
            gx gxVar = this.c;
            ik5 ik5Var = this.a;
            int i2 = 0;
            if (gxVar != null) {
                l.s(ik5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                l.s(ik5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                hy hyVar = this.b;
                float M = (hyVar == null || !hyVar.K) ? pm.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (hyVar != null && hyVar.K) {
                    i2 = pm.M(17.0f);
                }
                canvas.drawLine(M, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, l.w1);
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
        gx gxVar = this.c;
        hy hyVar = this.b;
        ik5 ik5Var = this.a;
        if (gxVar != null && (g2 = l.g(ik5Var, hyVar, gxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null && (g = l.g(ik5Var, hyVar, gxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) md6.M0(2131754853, null));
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
        dy dyVar = this.n;
        this.e = dyVar.b != dyVar.a.articles.size() - 1;
        dy dyVar2 = this.n;
        clc clcVar = dyVar2.a.articles.get(dyVar2.b);
        int M = pm.M(yda.V0 - 16);
        long j = clcVar.photo_id;
        hy hyVar = this.b;
        TLRPC.Photo f2 = j != 0 ? hyVar != null ? gy.f(hyVar.I, j) : gy.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (f2 != null) {
            this.f = true;
            qnc y = sc4.y(f2.sizes, pm.b1(false), false, null, false);
            qnc y2 = sc4.y(f2.sizes, 80, true, null, false);
            if (y == y2) {
                y2 = null;
            }
            imageReceiver2.X(vo5.h(y, f2), "64_64", vo5.h(y2, f2), "64_64_b", null, y.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = pm.M(60.0f);
        int M3 = size - pm.M(36.0f);
        if (this.f) {
            float M4 = pm.M(44.0f);
            imageReceiver.g0((size - r5) - pm.M(8.0f), pm.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.Q0 + pm.M(6.0f)));
        }
        int M5 = pm.M(18.0f);
        String str = clcVar.title;
        if (str != null) {
            i4 = M3;
            i5 = 1;
            i3 = M2;
            f = 6.0f;
            this.c = l.n(this.a, this, str, null, i4, this.w, this.n, Layout.Alignment.ALIGN_NORMAL, 3, this.b);
        } else {
            i3 = M2;
            i4 = M3;
            i5 = 1;
            f = 6.0f;
        }
        gx gxVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (gxVar != null) {
            int lineCount = gxVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = s98.u(f, this.c.d.getHeight(), M);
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
            gx gxVar2 = this.c;
            gxVar2.s = i8;
            gxVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (clcVar.published_date != 0 && !TextUtils.isEmpty(clcVar.author)) {
            String format2 = md6.D0().h0().format(clcVar.published_date * 1000);
            String str2 = clcVar.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = md6.a0(null, null, 2131753993, objArr);
        } else if (TextUtils.isEmpty(clcVar.author)) {
            format = clcVar.published_date != 0 ? md6.D0().h0().format(clcVar.published_date * 1000) : !TextUtils.isEmpty(clcVar.description) ? clcVar.description : clcVar.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = clcVar.author;
            format = md6.a0(null, null, 2131754009, objArr2);
        }
        gx n = l.n(this.a, this, format, null, i4, this.x + i9, this.n, ((hyVar == null || !hyVar.K) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : pya.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = s98.u(f, M, height);
            }
            M5 = height;
            gx gxVar3 = this.d;
            gxVar3.s = i8;
            gxVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
