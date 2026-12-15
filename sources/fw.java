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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fw extends View implements gwb {
    public final hp5 a;
    public final ay b;
    public yw c;
    public yw d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public wx n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public fw(Activity activity, hp5 hp5Var, ay ayVar) {
        super(activity);
        this.s = bm.M(18.0f);
        this.w = bm.M(10.0f);
        this.a = hp5Var;
        this.b = ayVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(bm.M(6.0f));
    }

    @Override // gwb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.h(this);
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
            canvas.translate(this.s, bm.M(10.0f));
            yw ywVar = this.c;
            hp5 hp5Var = this.a;
            int i2 = 0;
            if (ywVar != null) {
                o.s(hp5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(hp5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                ay ayVar = this.b;
                float M = (ayVar == null || !ayVar.H) ? bm.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (ayVar != null && ayVar.H) {
                    i2 = bm.M(17.0f);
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
        yw ywVar = this.c;
        ay ayVar = this.b;
        hp5 hp5Var = this.a;
        if (ywVar != null && (g2 = o.g(hp5Var, ayVar, ywVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null && (g = o.g(hp5Var, ayVar, ywVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) ii6.M0(2131754853, null));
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
        wx wxVar = this.n;
        this.e = wxVar.b != wxVar.a.articles.size() - 1;
        wx wxVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = wxVar2.a.articles.get(wxVar2.b);
        int M = bm.M(hoa.V0 - 16);
        long j = pagerelatedarticle.photo_id;
        ay ayVar = this.b;
        TLRPC.Photo e = j != 0 ? ayVar != null ? zx.e(ayVar.F, j) : zx.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (e != null) {
            this.f = true;
            TLRPC.PhotoSize x = xf4.x(e.sizes, bm.a1(false), false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(e.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(tt5.i(x, e), "64_64", tt5.i(x2, e), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = bm.M(60.0f);
        int M3 = size - bm.M(36.0f);
        if (this.f) {
            float M4 = bm.M(44.0f);
            imageReceiver.i0((size - r5) - bm.M(8.0f), bm.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.N0 + bm.M(6.0f)));
        }
        int M5 = bm.M(18.0f);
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
        yw ywVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (ywVar != null) {
            int lineCount = ywVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = qs9.v(f, this.c.d.getHeight(), M);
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
            yw ywVar2 = this.c;
            ywVar2.s = i8;
            ywVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = ii6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = ii6.a0(null, null, 2131754025, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? ii6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = ii6.a0(null, null, 2131754041, objArr2);
        }
        yw n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((ayVar == null || !ayVar.H) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : lab.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = qs9.v(f, M, height);
            }
            M5 = height;
            yw ywVar3 = this.d;
            ywVar3.s = i8;
            ywVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
