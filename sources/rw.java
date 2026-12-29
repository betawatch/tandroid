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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rw extends View implements xje {
    public final mp5 a;
    public final my b;
    public kx c;
    public kx d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public iy n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public rw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.s = nm.M(18.0f);
        this.w = nm.M(10.0f);
        this.a = mp5Var;
        this.b = myVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.o0(nm.M(6.0f));
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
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
            canvas.translate(this.s, nm.M(10.0f));
            kx kxVar = this.c;
            mp5 mp5Var = this.a;
            int i2 = 0;
            if (kxVar != null) {
                l.s(mp5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                l.s(mp5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                my myVar = this.b;
                float M = (myVar == null || !myVar.K) ? nm.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (myVar != null && myVar.K) {
                    i2 = nm.M(17.0f);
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
        kx kxVar = this.c;
        my myVar = this.b;
        mp5 mp5Var = this.a;
        if (kxVar != null && (g2 = l.g(mp5Var, myVar, kxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null && (g = l.g(mp5Var, myVar, kxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) fj6.M0(2131754853, null));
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
        iy iyVar = this.n;
        this.e = iyVar.b != iyVar.a.articles.size() - 1;
        iy iyVar2 = this.n;
        hkc hkcVar = iyVar2.a.articles.get(iyVar2.b);
        int M = nm.M(apa.V0 - 16);
        long j = hkcVar.photo_id;
        my myVar = this.b;
        TLRPC.Photo f2 = j != 0 ? myVar != null ? ly.f(myVar.I, j) : ly.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (f2 != null) {
            this.f = true;
            TLRPC.PhotoSize y = pg4.y(f2.sizes, nm.b1(false), false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(f2.sizes, 80, true, null, false);
            if (y == y2) {
                y2 = null;
            }
            imageReceiver2.X(au5.i(y, f2), "64_64", au5.i(y2, f2), "64_64_b", null, y.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = nm.M(60.0f);
        int M3 = size - nm.M(36.0f);
        if (this.f) {
            float M4 = nm.M(44.0f);
            imageReceiver.g0((size - r5) - nm.M(8.0f), nm.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.Q0 + nm.M(6.0f)));
        }
        int M5 = nm.M(18.0f);
        String str = hkcVar.title;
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
        kx kxVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (kxVar != null) {
            int lineCount = kxVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = y69.v(f, this.c.d.getHeight(), M);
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
            kx kxVar2 = this.c;
            kxVar2.s = i8;
            kxVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (hkcVar.published_date != 0 && !TextUtils.isEmpty(hkcVar.author)) {
            String format2 = fj6.D0().h0().format(hkcVar.published_date * 1000);
            String str2 = hkcVar.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = fj6.a0(null, null, 2131753993, objArr);
        } else if (TextUtils.isEmpty(hkcVar.author)) {
            format = hkcVar.published_date != 0 ? fj6.D0().h0().format(hkcVar.published_date * 1000) : !TextUtils.isEmpty(hkcVar.description) ? hkcVar.description : hkcVar.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = hkcVar.author;
            format = fj6.a0(null, null, 2131754009, objArr2);
        }
        kx n = l.n(this.a, this, format, null, i4, this.x + i9, this.n, ((myVar == null || !myVar.K) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : mab.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = y69.v(f, M, height);
            }
            M5 = height;
            kx kxVar3 = this.d;
            kxVar3.s = i8;
            kxVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
