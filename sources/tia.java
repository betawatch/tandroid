// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tia extends FrameLayout implements tue {
    public boolean H;
    public final ArrayList I;
    public int J;
    public final ArrayList K;
    public final SparseArray L;
    public final ArrayList M;
    public final ArrayList N;
    public final Stack O;
    private Path P;
    public ssa Q;
    public int R;
    public final int S;
    public StaticLayout T;
    public int U;
    public StaticLayout V;
    public final AtomicReference W;
    public boolean a;
    public int a0;
    public zg0 b;
    public StaticLayout b0;
    public int c;
    public final AtomicReference c0;
    public o6a d;
    public int d0;
    public final x96 e;
    public StaticLayout e0;
    public boolean f;
    public z77 f0;
    public final TextPaint g0;
    public int h;
    public final TextPaint h0;
    public final TextPaint i0;
    public final TextPaint j0;
    public int k0;
    public StaticLayout l0;
    public int m0;
    public ba6 n;
    public StaticLayout n0;
    public ln o0;
    public final wue p0;
    public final boolean q0;
    public final ImageReceiver r;
    public boolean s;
    public final g66 w;
    public final xg2 x;
    public sia y;

    /* JADX WARN: Multi-variable type inference failed */
    public tia(int i, wue wueVar, Context context) {
        super(context);
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        this.e = new x96(this);
        this.I = new ArrayList();
        this.K = new ArrayList();
        this.L = new SparseArray();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new Stack();
        this.P = new Path();
        this.R = -1;
        this.S = pm.M(10.0f);
        this.U = pm.M(30.0f);
        this.W = new AtomicReference();
        this.a0 = pm.M(30.0f);
        this.c0 = new AtomicReference();
        this.d0 = pm.M(30.0f);
        this.m0 = pm.M(30.0f);
        this.p0 = wueVar;
        this.q0 = i;
        setFocusable(true);
        TextPaint textPaint = new TextPaint(1);
        this.g0 = textPaint;
        textPaint.setTypeface(pm.o());
        textPaint.setColor(ave.u0(ave.A6, wueVar));
        TextPaint textPaint2 = new TextPaint(1);
        this.h0 = textPaint2;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint2.setTextSize(pm.M(14.0f));
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        imageReceiver.o0(pm.M(8.0f));
        this.w = new g66(0, wueVar);
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.x = xg2Var;
        xg2Var.setVisibility(4);
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(2);
        boolean z = rf6.a0;
        addView(xg2Var, g2i.d(24, 24.0f, (z ? 5 : 3) | 48, z ? 0.0f : 44.0f, 44.0f, z ? 44.0f : 0.0f, 0.0f));
        if (i == 1) {
            TextPaint textPaint3 = new TextPaint(1);
            this.i0 = textPaint3;
            textPaint3.setTextSize(pm.M(13.0f));
        }
        TextPaint textPaint4 = new TextPaint(1);
        this.j0 = textPaint4;
        textPaint4.setTextSize(pm.M(13.0f));
    }

    public final void a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        String trim = str.trim();
        if (trim.startsWith("#")) {
            return;
        }
        if (pm.t(trim, "://") == -1 && trim.toString().toLowerCase().indexOf("http") != 0 && trim.toString().toLowerCase().indexOf("mailto") != 0) {
            trim = "http://".concat(trim);
        }
        this.I.add(SpannableString.valueOf(trim));
    }

    public final void b(wjc wjcVar) {
        if ((wjcVar instanceof ilc) || (wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc) || (wjcVar instanceof llc) || (wjcVar instanceof tkc) || (wjcVar instanceof dkc) || (wjcVar instanceof mlc)) {
            c(wjcVar.text);
        } else if (wjcVar instanceof lkc) {
            b(((lkc) wjcVar).cover);
        } else if (wjcVar instanceof ekc) {
            d(((ekc) wjcVar).blocks);
        }
    }

    public final void c(urc urcVar) {
        if (urcVar instanceof zsc) {
            a(urcVar.url);
            return;
        }
        if (urcVar instanceof yrc) {
            a(fp9.w(urcVar));
            return;
        }
        if (urcVar instanceof hsc) {
            a("mailto:" + ((hsc) urcVar).email);
            return;
        }
        if (urcVar instanceof wrc) {
            a("mailto:".concat(fp9.w(urcVar)));
            return;
        }
        if (urcVar instanceof dsc) {
            for (int i = 0; i < urcVar.texts.size(); i++) {
                c(urcVar.texts.get(i));
            }
            return;
        }
        if ((urcVar instanceof asc) || (urcVar instanceof msc) || (urcVar instanceof ysc) || (urcVar instanceof usc) || (urcVar instanceof jsc) || (urcVar instanceof vsc) || (urcVar instanceof wsc) || (urcVar instanceof nsc) || (urcVar instanceof vrc)) {
            c(urcVar.text);
        }
    }

    public final void d(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b((wjc) obj);
        }
    }

    public final void e() {
        this.e.e(true);
        this.h = -1;
        this.n = null;
        this.f = false;
        this.a = false;
        zg0 zg0Var = this.b;
        if (zg0Var != null) {
            removeCallbacks(zg0Var);
        }
        o6a o6aVar = this.d;
        if (o6aVar != null) {
            removeCallbacks(o6aVar);
        }
        invalidate();
    }

    public final void f(boolean z, boolean z2) {
        xg2 xg2Var = this.x;
        if (xg2Var.getVisibility() != 0) {
            xg2Var.setVisibility(0);
        }
        xg2Var.a(z, z2);
    }

    public final void g(int i, int i2, int i3) {
        int M = pm.M(rf6.a0 ? 8.0f : pm.C);
        e();
        this.Q.q = new ria(this, (byte) 0);
        int i4 = i - M;
        float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        int i5 = this.R;
        SparseArray sparseArray = this.L;
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        ArrayList arrayList3 = this.K;
        if (i5 == 0) {
            float f = 0.0f;
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                Layout layout = (Layout) arrayList3.get(i6);
                f += layout.getLineBottom(layout.getLineCount() - 1);
                Iterator it = ((List) sparseArray.get(i6)).iterator();
                while (it.hasNext()) {
                    ((ssa) it.next()).j(i4, ((i2 - this.J) - i3) + f, sqrt, false);
                }
            }
        } else if (i5 == 1) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                ((ssa) obj).j(i4, i2 - this.U, sqrt, false);
            }
        } else if (i5 == 2) {
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList2.get(i8);
                i8++;
                ((ssa) obj2).j(i4, i2 - this.a0, sqrt, false);
            }
        }
        for (int i9 = 0; i9 <= 2; i9++) {
            if (i9 != this.R) {
                if (i9 == 0) {
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        Layout layout2 = (Layout) arrayList3.get(i10);
                        layout2.getLineBottom(layout2.getLineCount() - 1);
                        Iterator it2 = ((List) sparseArray.get(i10)).iterator();
                        while (it2.hasNext()) {
                            ((ssa) it2.next()).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                        }
                    }
                } else if (i9 == 1) {
                    int size3 = arrayList.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj3 = arrayList.get(i11);
                        i11++;
                        ((ssa) obj3).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                    }
                } else if (i9 == 2) {
                    int size4 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj4 = arrayList2.get(i12);
                        i12++;
                        ((ssa) obj4).j(r12.getBounds().centerX(), r12.getBounds().centerY(), sqrt, false);
                    }
                }
            }
        }
        this.R = -1;
        this.Q = null;
    }

    public ImageReceiver getLinkImageView() {
        return this.r;
    }

    public z77 getMessage() {
        return this.f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s) {
            this.r.H();
        }
        this.o0 = pn.update(0, this, this.o0, this.n0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.s) {
            this.r.J();
        }
        pn.release(this, this.o0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        tia tiaVar;
        Canvas canvas2 = canvas;
        wue wueVar = this.p0;
        if (this.q0) {
            this.i0.setColor(ave.u0(ave.u6, wueVar));
        }
        StaticLayout staticLayout = this.l0;
        int i = this.S;
        if (staticLayout != null) {
            canvas2.save();
            canvas2.translate(pm.M(rf6.a0 ? 8.0f : pm.C) + (rf6.a0 ? 0 : this.k0), i);
            this.l0.draw(canvas2);
            canvas2.restore();
        }
        if (this.T != null) {
            canvas2.save();
            float M = pm.M(rf6.a0 ? 8.0f : pm.C);
            if (rf6.a0) {
                M += this.l0 == null ? 0.0f : pm.M(4.0f) + r3.getWidth();
            }
            canvas2.translate(M, i);
            this.T.draw(canvas2);
            canvas2.restore();
        }
        if (this.e0 != null) {
            this.j0.setColor(ave.u0(ave.A6, wueVar));
            canvas2.save();
            canvas2.translate(pm.M(rf6.a0 ? 8.0f : pm.C), this.d0);
            this.e0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.V;
        TextPaint textPaint = this.h0;
        if (staticLayout2 != null) {
            textPaint.setColor(ave.u0(ave.A6, wueVar));
            canvas2.save();
            canvas2.translate(pm.M(rf6.a0 ? 8.0f : pm.C), this.U);
            ssa.g(this, false, textPaint.getColor(), -pm.M(2.0f), this.W, 0, this.V, this.M, canvas2, false);
            canvas2.restore();
        }
        if (this.b0 != null) {
            textPaint.setColor(ave.u0(ave.A6, wueVar));
            canvas2.save();
            canvas2.translate(pm.M(rf6.a0 ? 8.0f : pm.C), this.a0);
            ssa.g(this, false, textPaint.getColor(), -pm.M(2.0f), this.c0, 0, this.b0, this.N, canvas2, false);
            tiaVar = this;
            canvas2.restore();
        } else {
            tiaVar = this;
        }
        ArrayList arrayList = tiaVar.K;
        if (!arrayList.isEmpty()) {
            textPaint.setColor(ave.u0(ave.D6, wueVar));
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                StaticLayout staticLayout3 = (StaticLayout) arrayList.get(i3);
                List list = (List) tiaVar.L.get(i3);
                if (staticLayout3.getLineCount() > 0) {
                    canvas2.save();
                    canvas2.translate(pm.M(rf6.a0 ? 8.0f : pm.C), tiaVar.J + i2);
                    tiaVar.P.rewind();
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Rect bounds = ((ssa) it.next()).getBounds();
                            tiaVar.P.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                        }
                    }
                    canvas2.save();
                    canvas2.clipPath(tiaVar.P, Region.Op.DIFFERENCE);
                    staticLayout3.draw(canvas2);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipPath(tiaVar.P);
                    tiaVar.P.rewind();
                    if (list != null && !list.isEmpty()) {
                        ((ssa) list.get(0)).e(tiaVar.P);
                    }
                    canvas2.clipPath(tiaVar.P);
                    staticLayout3.draw(canvas2);
                    canvas2.restore();
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((ssa) it2.next()).draw(canvas2);
                        }
                    }
                    canvas2.restore();
                    i2 += staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
                }
            }
            if (tiaVar.e.g(canvas2)) {
                tiaVar.invalidate();
            }
        }
        if (tiaVar.n0 != null) {
            canvas2.save();
            canvas2.translate(pm.M(rf6.a0 ? 8.0f : pm.C), tiaVar.m0);
            tiaVar.n0.draw(canvas2);
            pn.drawAnimatedEmojis(canvas, tiaVar.n0, tiaVar.o0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas2 = canvas;
            canvas2.restore();
        }
        tiaVar.w.draw(canvas2);
        if (tiaVar.s) {
            tiaVar.r.g(canvas2);
        }
        if (tiaVar.H) {
            if (rf6.a0) {
                canvas2.drawLine(0.0f, tiaVar.getMeasuredHeight() - 1, tiaVar.getMeasuredWidth() - pm.M(pm.C), tiaVar.getMeasuredHeight() - 1, ave.h0);
            } else {
                canvas.drawLine(pm.M(pm.C), tiaVar.getMeasuredHeight() - 1, tiaVar.getMeasuredWidth(), tiaVar.getMeasuredHeight() - 1, ave.h0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.V != null) {
            sb.append(", ");
            sb.append(this.V.getText());
        }
        if (this.b0 != null) {
            sb.append(", ");
            sb.append(this.b0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        if (this.x.a.q) {
            accessibilityNodeInfo.setChecked(true);
            accessibilityNodeInfo.setCheckable(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0120, code lost:
    
        if (r6.length() == 0) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x03cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v29, types: [android.text.Spannable, android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r7v65, types: [android.text.Spannable, android.text.SpannableStringBuilder] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        String str;
        String str2;
        String str3;
        z77 z77Var;
        float f;
        SpannableStringBuilder spannableStringBuilder;
        z77 z77Var2;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder2;
        TextPaint textPaint;
        int i3;
        String str4;
        int i4;
        z77 z77Var3;
        StaticLayout staticLayout;
        float f2;
        int M;
        float f3;
        int i5;
        int i6;
        StaticLayout staticLayout2;
        int i7;
        StaticLayout staticLayout3;
        float f4;
        StaticLayout staticLayout4;
        StaticLayout staticLayout5;
        int i8;
        SparseArray sparseArray;
        g66 g66Var;
        ArrayList arrayList;
        TextPaint textPaint2;
        int i9;
        boolean z3;
        SparseArray sparseArray2;
        int i10;
        g66 g66Var2;
        CharSequence ellipsize;
        StaticLayout staticLayout6;
        int i11;
        StaticLayout staticLayout7;
        boolean z4;
        StaticLayout staticLayout8;
        CharSequence z1;
        fac facVar;
        trc trcVar;
        int lastIndexOf;
        int i12;
        int i13;
        SpannableStringBuilder spannableStringBuilder3;
        boolean z5;
        String str5;
        int lastIndexOf2;
        String str6;
        String str7;
        String str8;
        int i14;
        SpannableString valueOf;
        int i15;
        int i16;
        ArrayList<fec> arrayList2;
        String str9;
        ArrayList arrayList3 = this.N;
        ArrayList arrayList4 = this.M;
        this.s = false;
        this.V = null;
        this.T = null;
        this.b0 = null;
        this.e0 = null;
        ArrayList arrayList5 = this.K;
        arrayList5.clear();
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        int size = (View.MeasureSpec.getSize(i) - pm.M(pm.C)) - pm.M(8.0f);
        z77 z77Var4 = this.f0;
        mfc mfcVar = z77Var4.k.media;
        boolean z6 = true;
        if (mfcVar instanceof ogc) {
            tcd tcdVar = mfcVar.webpage;
            if (tcdVar instanceof edd) {
                if (z77Var4.p0 == null && tcdVar.photo != null) {
                    z77Var4.s0(true);
                }
                boolean z7 = (tcdVar.photo == null || this.f0.p0 == null) ? false : true;
                str2 = tcdVar.title;
                if (str2 == null) {
                    str2 = tcdVar.site_name;
                }
                str3 = tcdVar.description;
                str = tcdVar.url;
                z = z7;
                z77Var = this.f0;
                if (z77Var != null || z77Var.k.entities.isEmpty()) {
                    f = 8.0f;
                    spannableStringBuilder = null;
                } else {
                    f = 8.0f;
                    int i17 = 0;
                    SpannableStringBuilder spannableStringBuilder4 = null;
                    while (i17 < this.f0.k.entities.size()) {
                        fec fecVar = this.f0.k.entities.get(i17);
                        if (fecVar.length <= 0 || (i13 = fecVar.offset) < 0 || i13 >= this.f0.k.message.length()) {
                            i12 = i17;
                        } else {
                            if (fecVar.offset + fecVar.length > this.f0.k.message.length()) {
                                fecVar.length = this.f0.k.message.length() - fecVar.offset;
                            }
                            if (i17 == 0 && str != null && (fecVar.offset != 0 || fecVar.length != this.f0.k.message.length())) {
                                if (this.f0.k.entities.size() != z6) {
                                    spannableStringBuilder4 = SpannableStringBuilder.valueOf(this.f0.k.message);
                                    cw6.g(this.f0, spannableStringBuilder4);
                                } else if (str3 == null) {
                                    spannableStringBuilder4 = SpannableStringBuilder.valueOf(this.f0.k.message);
                                    cw6.g(this.f0, spannableStringBuilder4);
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder5 = spannableStringBuilder4;
                            try {
                            } catch (Exception e) {
                                e = e;
                                i12 = i17;
                            }
                            if ((fecVar instanceof bfc) || (fecVar instanceof ffc)) {
                                if (fecVar instanceof ffc) {
                                    String str10 = this.f0.k.message;
                                    int i18 = fecVar.offset;
                                    str5 = str10.substring(i18, fecVar.length + i18);
                                } else {
                                    str5 = fecVar.url;
                                }
                                if (str2 == null || str2.length() == 0) {
                                    str2 = Uri.parse(str5.toString()).getHost();
                                    if (str2 == null) {
                                        str2 = str5.toString();
                                    }
                                    if (str2 != null && (lastIndexOf2 = str2.lastIndexOf(46)) >= 0) {
                                        String substring = str2.substring(0, lastIndexOf2);
                                        int lastIndexOf3 = substring.lastIndexOf(46);
                                        if (lastIndexOf3 >= 0) {
                                            substring = substring.substring(lastIndexOf3 + 1);
                                        }
                                        str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1);
                                    }
                                    if (fecVar.offset != 0 || fecVar.length != this.f0.k.message.length()) {
                                        ?? valueOf2 = SpannableStringBuilder.valueOf(this.f0.k.message);
                                        cw6.g(this.f0, valueOf2);
                                        str6 = valueOf2;
                                        str3 = str6;
                                    }
                                }
                                if (str5 != null) {
                                    try {
                                        if ((pm.t(str5, "://") != -1) || str5.toString().toLowerCase().indexOf("http") == 0 || str5.toString().toLowerCase().indexOf("mailto") == 0) {
                                            i14 = 0;
                                        } else {
                                            str5 = "http://" + ((Object) str5);
                                            i14 = 7;
                                        }
                                        valueOf = SpannableString.valueOf(str5);
                                        i15 = fecVar.offset;
                                        i16 = fecVar.length + i15;
                                        arrayList2 = this.f0.k.entities;
                                        i12 = i17;
                                    } catch (Exception e2) {
                                        e = e2;
                                        i12 = i17;
                                        str7 = str2;
                                        str8 = str3;
                                    }
                                    try {
                                        int size2 = arrayList2.size();
                                        str7 = str2;
                                        int i19 = 0;
                                        while (i19 < size2) {
                                            try {
                                                fec fecVar2 = arrayList2.get(i19);
                                                int i20 = i19 + 1;
                                                int i21 = size2;
                                                fec fecVar3 = fecVar2;
                                                int i22 = fecVar3.offset;
                                                int i23 = i14;
                                                int i24 = fecVar3.length + i22;
                                                if (!(fecVar3 instanceof zec) || i15 > i24 || i16 < i22) {
                                                    str8 = str3;
                                                    spannableStringBuilder3 = spannableStringBuilder5;
                                                } else {
                                                    qte qteVar = new qte();
                                                    str8 = str3;
                                                    try {
                                                        qteVar.a |= 256;
                                                        spannableStringBuilder3 = spannableStringBuilder5;
                                                        try {
                                                            valueOf.setSpan(new rte(qteVar, 0), Math.max(i15, i22), Math.min(i16, i24) + i23, 33);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            str2 = str7;
                                                            str3 = str8;
                                                            z5 = true;
                                                            qe4.g(e, z5);
                                                            spannableStringBuilder4 = spannableStringBuilder3;
                                                            i17 = i12 + 1;
                                                            z6 = true;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        spannableStringBuilder3 = spannableStringBuilder5;
                                                        str2 = str7;
                                                        str3 = str8;
                                                        z5 = true;
                                                        qe4.g(e, z5);
                                                        spannableStringBuilder4 = spannableStringBuilder3;
                                                        i17 = i12 + 1;
                                                        z6 = true;
                                                    }
                                                }
                                                i19 = i20;
                                                size2 = i21;
                                                i14 = i23;
                                                str3 = str8;
                                                spannableStringBuilder5 = spannableStringBuilder3;
                                            } catch (Exception e5) {
                                                e = e5;
                                                spannableStringBuilder3 = spannableStringBuilder5;
                                                str2 = str7;
                                                z5 = true;
                                                qe4.g(e, z5);
                                                spannableStringBuilder4 = spannableStringBuilder3;
                                                i17 = i12 + 1;
                                                z6 = true;
                                            }
                                        }
                                        str9 = str3;
                                        spannableStringBuilder3 = spannableStringBuilder5;
                                        arrayList6.add(valueOf);
                                    } catch (Exception e6) {
                                        e = e6;
                                        spannableStringBuilder3 = spannableStringBuilder5;
                                        z5 = true;
                                        qe4.g(e, z5);
                                        spannableStringBuilder4 = spannableStringBuilder3;
                                        i17 = i12 + 1;
                                        z6 = true;
                                    }
                                } else {
                                    i12 = i17;
                                    str7 = str2;
                                    str9 = str3;
                                    spannableStringBuilder3 = spannableStringBuilder5;
                                }
                                str2 = str7;
                                str3 = str9;
                                spannableStringBuilder4 = spannableStringBuilder3;
                            } else {
                                if (fecVar instanceof rec) {
                                    if (str2 != null) {
                                        try {
                                        } catch (Exception e7) {
                                            e = e7;
                                            i12 = i17;
                                            z5 = z6;
                                            spannableStringBuilder3 = spannableStringBuilder5;
                                            qe4.g(e, z5);
                                            spannableStringBuilder4 = spannableStringBuilder3;
                                            i17 = i12 + 1;
                                            z6 = true;
                                        }
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("mailto:");
                                    String str11 = this.f0.k.message;
                                    int i25 = fecVar.offset;
                                    sb.append(str11.substring(i25, fecVar.length + i25));
                                    str5 = sb.toString();
                                    String str12 = this.f0.k.message;
                                    int i26 = fecVar.offset;
                                    str2 = str12.substring(i26, fecVar.length + i26);
                                    if (fecVar.offset != 0 || fecVar.length != this.f0.k.message.length()) {
                                        ?? valueOf3 = SpannableStringBuilder.valueOf(this.f0.k.message);
                                        cw6.g(this.f0, valueOf3);
                                        str6 = valueOf3;
                                        str3 = str6;
                                    }
                                    if (str5 != null) {
                                    }
                                    str2 = str7;
                                    str3 = str9;
                                    spannableStringBuilder4 = spannableStringBuilder3;
                                }
                                str5 = null;
                                if (str5 != null) {
                                }
                                str2 = str7;
                                str3 = str9;
                                spannableStringBuilder4 = spannableStringBuilder3;
                            }
                        }
                        i17 = i12 + 1;
                        z6 = true;
                    }
                    spannableStringBuilder = spannableStringBuilder4;
                }
                if (str != null && arrayList6.isEmpty()) {
                    arrayList6.add(str);
                }
                z77Var2 = this.f0;
                if (z77Var2 != null && (facVar = z77Var2.k) != null && (trcVar = facVar.rich_message) != null) {
                    d(trcVar.blocks);
                    if (!arrayList6.isEmpty()) {
                        String charSequence = ((CharSequence) arrayList6.get(0)).toString();
                        if (str2 == null || str2.length() == 0) {
                            String host = Uri.parse(charSequence.toString()).getHost();
                            str2 = host == null ? charSequence.toString() : host;
                            if (str2 != null && (lastIndexOf = str2.lastIndexOf(46)) >= 0) {
                                String substring2 = str2.substring(0, lastIndexOf);
                                int lastIndexOf4 = substring2.lastIndexOf(46);
                                if (lastIndexOf4 >= 0) {
                                    substring2 = substring2.substring(lastIndexOf4 + 1);
                                }
                                str2 = substring2.substring(0, 1).toUpperCase() + substring2.substring(1);
                            }
                        }
                    }
                }
                z2 = this.q0;
                TextPaint textPaint3 = this.i0;
                if (!z2) {
                    spannableStringBuilder2 = spannableStringBuilder;
                    String e1 = rf6.e1(this.f0.k.date);
                    int ceil = (int) Math.ceil(textPaint3.measureText(e1));
                    textPaint = textPaint3;
                    this.l0 = hc2.Q1(e1, textPaint3, ceil, ceil, 0, 1);
                    this.k0 = (size - ceil) - pm.M(f);
                    i3 = pm.M(12.0f) + ceil;
                } else {
                    spannableStringBuilder2 = spannableStringBuilder;
                    textPaint = textPaint3;
                    i3 = 0;
                }
                g66 g66Var3 = this.w;
                if (str2 != null) {
                    try {
                        ?? z12 = pm.z1(str2, this.f0.b2, null);
                        int i27 = size - i3;
                        StaticLayout Q1 = hc2.Q1(z12 != 0 ? z12 : str2, this.g0, i27 - pm.M(4.0f), i27 - pm.M(4.0f), 0, 3);
                        this.T = Q1;
                        if (Q1.getLineCount() > 0) {
                            this.U = this.S + this.T.getLineBottom(r5.getLineCount() - 1) + pm.M(4.0f);
                        }
                    } catch (Exception e8) {
                        qe4.g(e8, true);
                    }
                    g66Var3.a(str2);
                }
                this.a0 = this.U;
                StaticLayout staticLayout9 = this.T;
                int max = Math.max(1, 4 - (staticLayout9 == null ? staticLayout9.getLineCount() : 0));
                if (!z2) {
                    spannableStringBuilder2 = null;
                    str4 = null;
                } else {
                    str4 = str3;
                }
                TextPaint textPaint4 = this.h0;
                Stack stack = this.O;
                float f5 = 5.0f;
                if (str4 != null) {
                    try {
                        StaticLayout Q12 = hc2.Q1(str4, textPaint4, size, size, 0, max);
                        this.V = Q12;
                        if (Q12.getLineCount() > 0) {
                            this.a0 = this.U + this.V.getLineBottom(r13.getLineCount() - 1) + pm.M(5.0f);
                        }
                        stack.addAll(arrayList4);
                        arrayList4.clear();
                        if (!this.f0.N0) {
                            ssa.c(this, this.V, stack, arrayList4);
                        }
                    } catch (Exception e9) {
                        qe4.g(e9, true);
                    }
                }
                if (spannableStringBuilder2 == null) {
                    try {
                        i4 = max;
                    } catch (Exception e10) {
                        e = e10;
                        i4 = max;
                    }
                    try {
                        this.b0 = hc2.Q1(spannableStringBuilder2, textPaint4, size, size, 0, max);
                        if (this.V != null) {
                            this.a0 += pm.M(10.0f);
                        }
                        stack.addAll(arrayList3);
                        arrayList3.clear();
                        if (!this.f0.N0) {
                            ssa.c(this, this.b0, stack, arrayList3);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        qe4.g(e, true);
                        z77Var3 = this.f0;
                        if (z77Var3 != null) {
                        }
                        staticLayout = this.e0;
                        if (staticLayout != null) {
                        }
                        if (!arrayList6.isEmpty()) {
                        }
                        g66 g66Var4 = g66Var3;
                        int i28 = size;
                        int M2 = pm.M(52.0f);
                        if (rf6.a0) {
                        }
                        g66Var4.setBounds(M, pm.M(11.0f), M + M2, pm.M(63.0f));
                        if (z) {
                        }
                        if (z2) {
                        }
                        staticLayout2 = this.T;
                        if (staticLayout2 != null) {
                        }
                        i7 = i6;
                        staticLayout3 = this.e0;
                        if (staticLayout3 != null) {
                        }
                        f4 = 5.0f;
                        staticLayout4 = this.V;
                        if (staticLayout4 != null) {
                        }
                        staticLayout5 = this.b0;
                        if (staticLayout5 != null) {
                        }
                        while (i8 < arrayList5.size()) {
                        }
                        int i29 = i7 + i6;
                        if (this.n0 != null) {
                        }
                        this.x.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
                        setMeasuredDimension(View.MeasureSpec.getSize(i), zo6.f(17.0f, i29, pm.M(76.0f)) + (this.H ? 1 : 0));
                    }
                } else {
                    i4 = max;
                }
                z77Var3 = this.f0;
                if (z77Var3 != null && !TextUtils.isEmpty(z77Var3.k.message) && (z1 = pm.z1(wx3.m(this.f0.k.message.replace("\n", " ").replaceAll(" +", " ").trim(), ave.i2.getFontMetricsInt(), false, null, 0), this.f0.b2, null)) != null) {
                    String str13 = (String) this.f0.b2.get(0);
                    TextPaint textPaint5 = this.j0;
                    this.e0 = new StaticLayout(TextUtils.ellipsize(pm.R(z1, str13, size, textPaint5), textPaint5, size, TextUtils.TruncateAt.END), textPaint5, pm.M(4.0f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                staticLayout = this.e0;
                if (staticLayout != null) {
                    int i30 = this.U;
                    this.d0 = i30;
                    int v = dd8.v(5.0f, staticLayout.getLineBottom(staticLayout.getLineCount() - 1), i30);
                    this.U = v;
                    this.a0 = v;
                }
                if (!arrayList6.isEmpty()) {
                    int i31 = 0;
                    while (true) {
                        sparseArray = this.L;
                        if (i31 >= sparseArray.size()) {
                            break;
                        }
                        stack.addAll((Collection) sparseArray.get(i31));
                        i31++;
                    }
                    sparseArray.clear();
                    int i32 = 0;
                    while (i32 < arrayList6.size()) {
                        try {
                            g66Var2 = g66Var3;
                        } catch (Exception e12) {
                            e = e12;
                            g66Var = g66Var3;
                            arrayList = arrayList6;
                            textPaint2 = textPaint4;
                            i9 = size;
                        }
                        try {
                            ellipsize = TextUtils.ellipsize(pm.O2(SpannableStringBuilder.valueOf((CharSequence) arrayList6.get(i32))), textPaint4, Math.min((int) Math.ceil(textPaint4.measureText(r0, 0, r0.length())), size), TextUtils.TruncateAt.MIDDLE);
                            i11 = size;
                            TextPaint textPaint6 = textPaint4;
                            try {
                                staticLayout6 = new StaticLayout(ellipsize, textPaint6, i11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                textPaint2 = textPaint6;
                                try {
                                    this.J = this.a0;
                                    staticLayout7 = this.b0;
                                } catch (Exception e13) {
                                    e = e13;
                                    i10 = i32;
                                    arrayList = arrayList6;
                                    i9 = i11;
                                    g66Var = g66Var2;
                                    z3 = true;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                i10 = i32;
                                arrayList = arrayList6;
                                i9 = i11;
                                g66Var = g66Var2;
                                sparseArray2 = sparseArray;
                                textPaint2 = textPaint6;
                                z3 = true;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            arrayList = arrayList6;
                            textPaint2 = textPaint4;
                            i9 = size;
                            g66Var = g66Var2;
                            z3 = true;
                            sparseArray2 = sparseArray;
                            i10 = i32;
                            qe4.g(e, z3);
                            i32 = i10 + 1;
                            sparseArray = sparseArray2;
                            g66Var3 = g66Var;
                            textPaint4 = textPaint2;
                            arrayList6 = arrayList;
                            size = i9;
                            f5 = 5.0f;
                        }
                        if (staticLayout7 != null) {
                            try {
                            } catch (Exception e16) {
                                e = e16;
                                z4 = true;
                                i10 = i32;
                                arrayList = arrayList6;
                                i9 = i11;
                                z3 = z4;
                                g66Var = g66Var2;
                                sparseArray2 = sparseArray;
                                qe4.g(e, z3);
                                i32 = i10 + 1;
                                sparseArray = sparseArray2;
                                g66Var3 = g66Var;
                                textPaint4 = textPaint2;
                                arrayList6 = arrayList;
                                size = i9;
                                f5 = 5.0f;
                            }
                            if (staticLayout7.getLineCount() != 0) {
                                z4 = true;
                                try {
                                    this.J = this.b0.getLineBottom(r3.getLineCount() - 1) + pm.M(f5) + this.J;
                                    if (this.f0.N0) {
                                        int i33 = i32;
                                        try {
                                            ArrayList arrayList7 = new ArrayList();
                                            if (ellipsize instanceof Spannable) {
                                                i10 = i33;
                                                arrayList = arrayList6;
                                                i9 = i11;
                                                z3 = z4;
                                                sparseArray2 = sparseArray;
                                                staticLayout8 = staticLayout6;
                                                g66Var = g66Var2;
                                                try {
                                                    ssa.a(this, staticLayout8, -1, -1, (Spannable) ellipsize, stack, arrayList7, null);
                                                } catch (Exception e17) {
                                                    e = e17;
                                                    qe4.g(e, z3);
                                                    i32 = i10 + 1;
                                                    sparseArray = sparseArray2;
                                                    g66Var3 = g66Var;
                                                    textPaint4 = textPaint2;
                                                    arrayList6 = arrayList;
                                                    size = i9;
                                                    f5 = 5.0f;
                                                }
                                            } else {
                                                i10 = i33;
                                                arrayList = arrayList6;
                                                i9 = i11;
                                                z3 = z4;
                                                sparseArray2 = sparseArray;
                                                staticLayout8 = staticLayout6;
                                                g66Var = g66Var2;
                                            }
                                            sparseArray2.put(i10, arrayList7);
                                        } catch (Exception e18) {
                                            e = e18;
                                            i10 = i33;
                                            arrayList = arrayList6;
                                            i9 = i11;
                                            z3 = z4;
                                            g66Var = g66Var2;
                                            sparseArray2 = sparseArray;
                                            qe4.g(e, z3);
                                            i32 = i10 + 1;
                                            sparseArray = sparseArray2;
                                            g66Var3 = g66Var;
                                            textPaint4 = textPaint2;
                                            arrayList6 = arrayList;
                                            size = i9;
                                            f5 = 5.0f;
                                        }
                                    } else {
                                        i10 = i32;
                                        arrayList = arrayList6;
                                        i9 = i11;
                                        z3 = z4;
                                        sparseArray2 = sparseArray;
                                        staticLayout8 = staticLayout6;
                                        g66Var = g66Var2;
                                    }
                                    arrayList5.add(staticLayout8);
                                } catch (Exception e19) {
                                    e = e19;
                                    i10 = i32;
                                    arrayList = arrayList6;
                                    i9 = i11;
                                    z3 = z4;
                                    g66Var = g66Var2;
                                    sparseArray2 = sparseArray;
                                    qe4.g(e, z3);
                                    i32 = i10 + 1;
                                    sparseArray = sparseArray2;
                                    g66Var3 = g66Var;
                                    textPaint4 = textPaint2;
                                    arrayList6 = arrayList;
                                    size = i9;
                                    f5 = 5.0f;
                                }
                                i32 = i10 + 1;
                                sparseArray = sparseArray2;
                                g66Var3 = g66Var;
                                textPaint4 = textPaint2;
                                arrayList6 = arrayList;
                                size = i9;
                                f5 = 5.0f;
                            }
                        }
                        z4 = true;
                        if (this.f0.N0) {
                        }
                        arrayList5.add(staticLayout8);
                        i32 = i10 + 1;
                        sparseArray = sparseArray2;
                        g66Var3 = g66Var;
                        textPaint4 = textPaint2;
                        arrayList6 = arrayList;
                        size = i9;
                        f5 = 5.0f;
                    }
                }
                g66 g66Var42 = g66Var3;
                int i282 = size;
                int M22 = pm.M(52.0f);
                if (rf6.a0) {
                    f2 = 10.0f;
                    M = zo6.A(10.0f, View.MeasureSpec.getSize(i), M22);
                } else {
                    f2 = 10.0f;
                    M = pm.M(10.0f);
                }
                g66Var42.setBounds(M, pm.M(11.0f), M + M22, pm.M(63.0f));
                if (z) {
                    TLRPC.PhotoSize y = le4.y(this.f0.p0, M22, true, null, false);
                    TLRPC.PhotoSize y2 = le4.y(this.f0.p0, 80, false, null, false);
                    TLRPC.PhotoSize photoSize = y2 == y ? null : y2;
                    if (y != null) {
                        y.size = -1;
                    }
                    if (photoSize != null) {
                        photoSize.size = -1;
                    }
                    float M3 = pm.M(11.0f);
                    float f6 = M22;
                    ImageReceiver imageReceiver = this.r;
                    imageReceiver.g0(M, M3, f6, f6);
                    le4.t(null, y);
                    Locale locale = Locale.US;
                    imageReceiver.X(tq5.f(y, this.f0.n0), of4.p(M22, M22, "_"), tq5.f(photoSize, this.f0.n0), M22 + "_" + M22 + "_b", null, 0L, null, this.f0, 0);
                    this.s = true;
                }
                if (z2) {
                    f3 = f2;
                    i5 = 1;
                    StaticLayout Q13 = hc2.Q1(hj4.c(this.f0, true, 2, textPaint), textPaint, i282, i282, 0, i4);
                    this.n0 = Q13;
                    i6 = 0;
                    this.o0 = pn.update(0, this, this.o0, Q13);
                } else {
                    f3 = f2;
                    i5 = 1;
                    i6 = 0;
                }
                staticLayout2 = this.T;
                if (staticLayout2 != null || staticLayout2.getLineCount() == 0) {
                    i7 = i6;
                } else {
                    StaticLayout staticLayout10 = this.T;
                    i7 = staticLayout10.getLineBottom(staticLayout10.getLineCount() - i5) + pm.M(4.0f);
                }
                staticLayout3 = this.e0;
                if (staticLayout3 != null || staticLayout3.getLineCount() == 0) {
                    f4 = 5.0f;
                } else {
                    StaticLayout staticLayout11 = this.e0;
                    f4 = 5.0f;
                    i7 = dd8.v(5.0f, staticLayout11.getLineBottom(staticLayout11.getLineCount() - i5), i7);
                }
                staticLayout4 = this.V;
                if (staticLayout4 != null && staticLayout4.getLineCount() != 0) {
                    StaticLayout staticLayout12 = this.V;
                    i7 = dd8.v(f4, staticLayout12.getLineBottom(staticLayout12.getLineCount() - i5), i7);
                }
                staticLayout5 = this.b0;
                if (staticLayout5 != null && staticLayout5.getLineCount() != 0) {
                    StaticLayout staticLayout13 = this.b0;
                    i7 = dd8.v(f4, staticLayout13.getLineBottom(staticLayout13.getLineCount() - i5), i7);
                    if (this.V != null) {
                        i7 += pm.M(f3);
                    }
                }
                for (i8 = i6; i8 < arrayList5.size(); i8++) {
                    StaticLayout staticLayout14 = (StaticLayout) arrayList5.get(i8);
                    if (staticLayout14.getLineCount() > 0) {
                        i6 = staticLayout14.getLineBottom(staticLayout14.getLineCount() - i5) + i6;
                    }
                }
                int i292 = i7 + i6;
                if (this.n0 != null) {
                    this.m0 = pm.M(f4) + this.J + i6;
                    StaticLayout staticLayout15 = this.n0;
                    i292 = dd8.v(f4, staticLayout15.getLineBottom(staticLayout15.getLineCount() - i5), i292);
                }
                this.x.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
                setMeasuredDimension(View.MeasureSpec.getSize(i), zo6.f(17.0f, i292, pm.M(76.0f)) + (this.H ? 1 : 0));
            }
        }
        z = false;
        str = null;
        str2 = null;
        str3 = null;
        z77Var = this.f0;
        if (z77Var != null) {
        }
        f = 8.0f;
        spannableStringBuilder = null;
        if (str != null) {
            arrayList6.add(str);
        }
        z77Var2 = this.f0;
        if (z77Var2 != null) {
            d(trcVar.blocks);
            if (!arrayList6.isEmpty()) {
            }
        }
        z2 = this.q0;
        TextPaint textPaint32 = this.i0;
        if (!z2) {
        }
        g66 g66Var32 = this.w;
        if (str2 != null) {
        }
        this.a0 = this.U;
        StaticLayout staticLayout92 = this.T;
        int max2 = Math.max(1, 4 - (staticLayout92 == null ? staticLayout92.getLineCount() : 0));
        if (!z2) {
        }
        TextPaint textPaint42 = this.h0;
        Stack stack2 = this.O;
        float f52 = 5.0f;
        if (str4 != null) {
        }
        if (spannableStringBuilder2 == null) {
        }
        z77Var3 = this.f0;
        if (z77Var3 != null) {
            String str132 = (String) this.f0.b2.get(0);
            TextPaint textPaint52 = this.j0;
            this.e0 = new StaticLayout(TextUtils.ellipsize(pm.R(z1, str132, size, textPaint52), textPaint52, size, TextUtils.TruncateAt.END), textPaint52, pm.M(4.0f) + size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        staticLayout = this.e0;
        if (staticLayout != null) {
        }
        if (!arrayList6.isEmpty()) {
        }
        g66 g66Var422 = g66Var32;
        int i2822 = size;
        int M222 = pm.M(52.0f);
        if (rf6.a0) {
        }
        g66Var422.setBounds(M, pm.M(11.0f), M + M222, pm.M(63.0f));
        if (z) {
        }
        if (z2) {
        }
        staticLayout2 = this.T;
        if (staticLayout2 != null) {
        }
        i7 = i6;
        staticLayout3 = this.e0;
        if (staticLayout3 != null) {
        }
        f4 = 5.0f;
        staticLayout4 = this.V;
        if (staticLayout4 != null) {
            StaticLayout staticLayout122 = this.V;
            i7 = dd8.v(f4, staticLayout122.getLineBottom(staticLayout122.getLineCount() - i5), i7);
        }
        staticLayout5 = this.b0;
        if (staticLayout5 != null) {
            StaticLayout staticLayout132 = this.b0;
            i7 = dd8.v(f4, staticLayout132.getLineBottom(staticLayout132.getLineCount() - i5), i7);
            if (this.V != null) {
            }
        }
        while (i8 < arrayList5.size()) {
        }
        int i2922 = i7 + i6;
        if (this.n0 != null) {
        }
        this.x.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
        setMeasuredDimension(View.MeasureSpec.getSize(i), zo6.f(17.0f, i2922, pm.M(76.0f)) + (this.H ? 1 : 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        sia siaVar;
        boolean z2;
        int i;
        int i2;
        int i3;
        String str;
        mfc mfcVar;
        if (this.f0 != null) {
            ArrayList arrayList = this.K;
            if (!arrayList.isEmpty() && (siaVar = this.y) != null && siaVar.c()) {
                if (motionEvent.getAction() != 0 && ((!this.f && this.Q == null) || motionEvent.getAction() != 1)) {
                    if (motionEvent.getAction() == 3) {
                        e();
                    }
                    z = false;
                    if (z) {
                        return true;
                    }
                }
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z = false;
                        break;
                    }
                    StaticLayout staticLayout = (StaticLayout) arrayList.get(i4);
                    if (staticLayout.getLineCount() > 0) {
                        int lineBottom = staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
                        int M = pm.M(rf6.a0 ? 8.0f : pm.C);
                        float f = x;
                        float f2 = M;
                        if (f < staticLayout.getLineLeft(0) + f2 || f > staticLayout.getLineWidth(0) + f2 || y < (i3 = this.J + i5) || y > i3 + lineBottom) {
                            i5 += lineBottom;
                        } else {
                            tcd tcdVar = null;
                            if (motionEvent.getAction() == 0) {
                                this.Q = null;
                                SparseArray sparseArray = this.L;
                                if (sparseArray.get(i4, null) != null) {
                                    Iterator it = ((List) sparseArray.get(i4)).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        ssa ssaVar = (ssa) it.next();
                                        if (ssaVar.getBounds().contains(x - M, (y - this.J) - i5)) {
                                            e();
                                            this.Q = ssaVar;
                                            this.R = 0;
                                            break;
                                        }
                                    }
                                }
                                if (this.Q == null && (this.h != i4 || this.n == null || !this.f)) {
                                    e();
                                    this.h = i4;
                                    ba6 ba6Var = new ba6(null, this.p0, x - M, (y - this.J) - i5, 0);
                                    this.n = ba6Var;
                                    q96 b = ba6Var.b();
                                    this.f = true;
                                    this.e.a(this.n, null);
                                    if (!this.a) {
                                        this.a = true;
                                        o6a o6aVar = this.d;
                                        if (o6aVar == null) {
                                            o6aVar = new o6a(this, (byte) 2);
                                            this.d = o6aVar;
                                        }
                                        postDelayed(o6aVar, ViewConfiguration.getTapTimeout());
                                    }
                                    try {
                                        b.e(staticLayout, 0, f2, this.J + i5);
                                        staticLayout.getSelectionPath(0, staticLayout.getText().length(), b);
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                }
                            } else if (this.f) {
                                try {
                                    if (this.h == 0 && (mfcVar = this.f0.k.media) != null) {
                                        tcdVar = mfcVar.webpage;
                                    }
                                    if (tcdVar == null || (str = tcdVar.embed_url) == null || str.length() == 0) {
                                        this.y.C(((CharSequence) this.I.get(this.h)).toString(), false);
                                    } else {
                                        this.y.l0(tcdVar, this.f0);
                                    }
                                } catch (Exception e2) {
                                    qe4.g(e2, true);
                                }
                                e();
                            } else if (this.Q != null) {
                                g(x, y, i5);
                            } else {
                                z2 = true;
                                z = false;
                            }
                            z = true;
                        }
                    }
                    i4++;
                }
                z2 = z;
                if (motionEvent.getAction() == 0) {
                    int M2 = pm.M(rf6.a0 ? 8.0f : pm.C);
                    StaticLayout staticLayout2 = this.V;
                    if (staticLayout2 != null && x >= M2 && x <= staticLayout2.getWidth() + M2 && y >= (i2 = this.U) && y <= this.V.getHeight() + i2) {
                        ArrayList arrayList2 = this.M;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                break;
                            }
                            Object obj = arrayList2.get(i6);
                            i6++;
                            ssa ssaVar2 = (ssa) obj;
                            if (ssaVar2.getBounds().contains(x - M2, y - this.U)) {
                                this.Q = ssaVar2;
                                this.R = 1;
                                z = true;
                                z2 = true;
                                break;
                            }
                        }
                    }
                    StaticLayout staticLayout3 = this.b0;
                    if (staticLayout3 != null && x >= M2 && x <= staticLayout3.getWidth() + M2 && y >= (i = this.a0) && y <= this.b0.getHeight() + i) {
                        ArrayList arrayList3 = this.N;
                        int size2 = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj2 = arrayList3.get(i7);
                            i7++;
                            ssa ssaVar3 = (ssa) obj2;
                            if (ssaVar3.getBounds().contains(x - M2, y - this.a0)) {
                                this.Q = ssaVar3;
                                this.R = 2;
                                z = true;
                                z2 = true;
                                break;
                            }
                        }
                    }
                    if (!z2) {
                        e();
                    }
                } else {
                    if (motionEvent.getAction() == 1 && this.Q != null) {
                        g(x, y, 0);
                        z = true;
                        z2 = true;
                        break;
                    }
                    if (!z2) {
                    }
                }
                return !z || super.onTouchEvent(motionEvent);
            }
        }
        e();
        z = false;
        if (z) {
        }
    }

    public void setDelegate(sia siaVar) {
        this.y = siaVar;
    }

    @Override // tue
    public final void updateColors() {
        try {
            TextPaint textPaint = this.g0;
            if (textPaint != null) {
                textPaint.setColor(ave.u0(ave.A6, this.p0));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
