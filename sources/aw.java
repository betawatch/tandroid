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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class aw extends View implements stb {
    public final gn5 a;
    public final vx b;
    public tw c;
    public tw d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public rx n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public aw(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.s = ul.M(18.0f);
        this.w = ul.M(10.0f);
        this.a = gn5Var;
        this.b = vxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(ul.M(6.0f));
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.h(this);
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
            canvas.translate(this.s, ul.M(10.0f));
            tw twVar = this.c;
            gn5 gn5Var = this.a;
            int i2 = 0;
            if (twVar != null) {
                o.s(gn5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(gn5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                vx vxVar = this.b;
                float M = (vxVar == null || !vxVar.H) ? ul.M(17.0f) : 0.0f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (vxVar != null && vxVar.H) {
                    i2 = ul.M(17.0f);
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
        tw twVar = this.c;
        vx vxVar = this.b;
        gn5 gn5Var = this.a;
        if (twVar != null && (g2 = o.g(gn5Var, vxVar, twVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        tw twVar2 = this.d;
        if (twVar2 != null && (g = o.g(gn5Var, vxVar, twVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) fg6.M0(2131754853, null));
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
        rx rxVar = this.n;
        this.e = rxVar.b != rxVar.a.articles.size() - 1;
        rx rxVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = rxVar2.a.articles.get(rxVar2.b);
        int M = ul.M(fma.U0 - 16);
        long j = pagerelatedarticle.photo_id;
        vx vxVar = this.b;
        TLRPC.Photo e = j != 0 ? vxVar != null ? ux.e(vxVar.F, j) : ux.d(j, this.r) : null;
        ImageReceiver imageReceiver2 = this.h;
        if (e != null) {
            this.f = true;
            TLRPC.PhotoSize x = df4.x(e.sizes, ul.Z0(false), false, null, false);
            TLRPC.PhotoSize x2 = df4.x(e.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(sr5.i(x, e), "64_64", sr5.i(x2, e), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M2 = ul.M(60.0f);
        int M3 = size - ul.M(36.0f);
        if (this.f) {
            float M4 = ul.M(44.0f);
            imageReceiver.i0((size - r5) - ul.M(8.0f), ul.M(8.0f), M4, M4);
            M3 = (int) (M3 - (imageReceiver.N0 + ul.M(6.0f)));
        }
        int M5 = ul.M(18.0f);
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
        tw twVar = this.c;
        int i8 = this.s;
        int i9 = this.w;
        if (twVar != null) {
            int lineCount = twVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = to9.w(f, this.c.d.getHeight(), M);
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
            tw twVar2 = this.c;
            twVar2.s = i8;
            twVar2.w = i9;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i11 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format2 = fg6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str2 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format2;
            objArr[i5] = str2;
            format = fg6.a0(null, null, 2131754025, objArr);
        } else if (TextUtils.isEmpty(pagerelatedarticle.author)) {
            format = pagerelatedarticle.published_date != 0 ? fg6.D0().h0().format(pagerelatedarticle.published_date * 1000) : !TextUtils.isEmpty(pagerelatedarticle.description) ? pagerelatedarticle.description : pagerelatedarticle.url;
        } else {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            format = fg6.a0(null, null, 2131754041, objArr2);
        }
        tw n = o.n(this.a, this, format, null, i4, this.x + i9, this.n, ((vxVar == null || !vxVar.H) && i7 == 0) ? Layout.Alignment.ALIGN_NORMAL : d8b.a(), i11, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M5;
            if (this.c != null) {
                height = to9.w(f, M, height);
            }
            M5 = height;
            tw twVar3 = this.d;
            twVar3.s = i8;
            twVar3.w = i9 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M5) + (this.e ? 1 : 0));
    }
}
