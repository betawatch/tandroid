// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class it0 extends LinearLayout implements h16, ir9 {
    public final bqd a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public ft0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final jr9 y;

    public it0(Context context, bqd bqdVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new jr9(this, c93.h, 320L);
        this.a = bqdVar;
        setOrientation(1);
        ScrollView scrollView = new ScrollView(context);
        this.r = scrollView;
        scrollView.setClipToPadding(false);
        addView(scrollView);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        scrollView.addView(frameLayout);
        d();
    }

    @Override // h16
    public final void b(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ScrollView scrollView = this.r;
        if (scrollView.getPaddingBottom() != i) {
            scrollView.setPadding(0, 0, 0, i);
        }
        invalidate();
    }

    public final void d() {
        an.z3(this.r, fqd.u0(fqd.tf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size()) {
                invalidate();
                return;
            } else {
                ((gt0) arrayList.get(i)).a();
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float T0 = an.T0(this.s);
        if (T0 > 0.0f) {
            int q1 = fqd.q1(T0, fqd.u0(fqd.tf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != q1) {
                gradientDrawable.setColors(new int[]{q1, fqd.q1(0.66f, q1), fr2.p(q1, 0)});
                this.x = q1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    @Override // ir9
    public final void g(jr9 jr9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            wj6 wj6Var = (wj6) it.next();
            float c = wj6Var.c();
            Object obj = wj6Var.a;
            float V1 = an.V1(0.7f, 1.0f, c);
            ((ht0) obj).setAlpha(c);
            ((ht0) obj).setScaleX(V1);
            ((ht0) obj).setScaleY(V1);
        }
    }

    public int getKeyboardHeight() {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup = this.c;
        if (tL_replyKeyboardMarkup == null) {
            return 0;
        }
        if (this.f) {
            return this.e;
        }
        return dd9.x(4.0f, this.c.rows.size() - 1, an.M(16.0f) + (an.M(this.h) * tL_replyKeyboardMarkup.rows.size()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (r4 <= 0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r6.readByte(true) != r7.readByte(true)) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setButtons(TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup) {
        int objectSize;
        int objectSize2;
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup2 = this.c;
        if (tL_replyKeyboardMarkup != tL_replyKeyboardMarkup2) {
            if (tL_replyKeyboardMarkup != null && tL_replyKeyboardMarkup2 != null && (objectSize = tL_replyKeyboardMarkup.getObjectSize()) == (objectSize2 = tL_replyKeyboardMarkup2.getObjectSize())) {
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize);
                    tL_replyKeyboardMarkup.serializeToStream(nativeByteBuffer);
                    nativeByteBuffer.rewind();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(objectSize2);
                    tL_replyKeyboardMarkup2.serializeToStream(nativeByteBuffer2);
                    nativeByteBuffer2.rewind();
                    while (true) {
                        if (objectSize < 8) {
                            break;
                        } else if (nativeByteBuffer.readInt64(true) != nativeByteBuffer2.readInt64(true)) {
                            break;
                        } else {
                            objectSize -= 8;
                        }
                    }
                } catch (Throwable th) {
                    mvd.j(th);
                    return;
                }
            }
            this.c = tL_replyKeyboardMarkup;
            ArrayList arrayList = this.n;
            arrayList.clear();
            ScrollView scrollView = this.r;
            float scrollY = scrollView.getScrollY();
            jr9 jr9Var = this.y;
            Iterator it = jr9Var.iterator();
            while (it.hasNext()) {
                ht0 ht0Var = (ht0) ((wj6) it.next()).a;
                ht0Var.setTranslationY(ht0Var.getTranslationY() - scrollY);
            }
            int i = 0;
            scrollView.scrollTo(0, 0);
            if (tL_replyKeyboardMarkup == null || this.c.rows.isEmpty()) {
                jr9Var.a.m(null, true);
                return;
            }
            ht0 ht0Var2 = new ht0(getContext());
            ht0Var2.setOrientation(1);
            float f = 0.0f;
            ht0Var2.setAlpha(0.0f);
            this.b.addView(ht0Var2);
            boolean z = tL_replyKeyboardMarkup.resize;
            this.f = !z;
            float f2 = 4.0f;
            this.h = z ? 44 : (int) Math.max(44.0f, (((this.e - an.M(16.0f)) - (an.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / an.p);
            int i2 = 0;
            while (i2 < tL_replyKeyboardMarkup.rows.size()) {
                l4c l4cVar = tL_replyKeyboardMarkup.rows.get(i2);
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(i);
                ht0Var2.addView(linearLayout, hyg.k(8.0f, i2 == 0 ? 8.0f : f2, 8.0f, i2 == tL_replyKeyboardMarkup.rows.size() - 1 ? 8.0f : f, -1, this.h));
                float size = 1.0f / l4cVar.buttons.size();
                int i3 = i;
                while (i3 < l4cVar.buttons.size()) {
                    gt0 gt0Var = new gt0(this, getContext(), l4cVar.buttons.get(i3));
                    boolean z2 = i3 == 0;
                    boolean z3 = i2 == 0;
                    boolean z4 = i3 == l4cVar.buttons.size() - 1;
                    boolean z5 = i2 == tL_replyKeyboardMarkup.rows.size() - 1;
                    gt0Var.d = z2;
                    gt0Var.e = z3;
                    gt0Var.f = z4;
                    gt0Var.h = z5;
                    gt0Var.a();
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    frameLayout.addView(gt0Var, hyg.c(-1.0f, -1));
                    linearLayout.addView(frameLayout, hyg.m(size, 0, -1, 0, i3 != l4cVar.buttons.size() - 1 ? 4 : 0, 0));
                    gt0Var.setOnClickListener(new j1(this, (byte) 20));
                    y4h.b(gt0Var, 0.02f, 1.5f);
                    arrayList.add(gt0Var);
                    gt0Var.a();
                    i3++;
                }
                i2++;
                i = 0;
                f = 0.0f;
                f2 = 4.0f;
            }
            jr9Var.c(ht0Var2, true);
        }
    }

    public void setDelegate(ft0 ft0Var) {
        this.d = ft0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        this.e = i;
        if (!this.f || (tL_replyKeyboardMarkup = this.c) == null || tL_replyKeyboardMarkup.rows.isEmpty()) {
            return;
        }
        int max = !this.f ? 44 : (int) Math.max(44.0f, (((this.e - an.M(16.0f)) - (an.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / an.p);
        this.h = max;
        int M = an.M(max);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            wj6 wj6Var = (wj6) it.next();
            int childCount = ((ht0) wj6Var.a).getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ((ht0) wj6Var.a).getChildAt(i2);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (layoutParams.height != M) {
                    layoutParams.height = M;
                    childAt.setLayoutParams(layoutParams);
                }
            }
        }
    }

    @Override // ir9
    public final void a() {
    }

    @Override // h16
    public final void c(float f) {
    }
}
