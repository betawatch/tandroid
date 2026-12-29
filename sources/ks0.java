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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ks0 extends LinearLayout implements vv5, vk9 {
    public final ule a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public hs0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final wk9 y;

    public ks0(Context context, ule uleVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new wk9(this, i63.h, 320L);
        this.a = uleVar;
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

    @Override // vv5
    public final void a(int i) {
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
        nm.z3(this.r, yle.u0(yle.tf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size()) {
                invalidate();
                return;
            } else {
                ((is0) arrayList.get(i)).a();
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float T0 = nm.T0(this.s);
        if (T0 > 0.0f) {
            int q1 = yle.q1(T0, yle.u0(yle.tf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != q1) {
                gradientDrawable.setColors(new int[]{q1, yle.q1(0.66f, q1), so2.p(q1, 0)});
                this.x = q1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    @Override // vk9
    public final void g(wk9 wk9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            xd6 xd6Var = (xd6) it.next();
            float c = xd6Var.c();
            Object obj = xd6Var.a;
            float V1 = nm.V1(0.7f, 1.0f, c);
            ((js0) obj).setAlpha(c);
            ((js0) obj).setScaleX(V1);
            ((js0) obj).setScaleY(V1);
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
        return y69.x(4.0f, this.c.rows.size() - 1, nm.M(16.0f) + (nm.M(this.h) * tL_replyKeyboardMarkup.rows.size()));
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
                    cze.i(th);
                    return;
                }
            }
            this.c = tL_replyKeyboardMarkup;
            ArrayList arrayList = this.n;
            arrayList.clear();
            ScrollView scrollView = this.r;
            float scrollY = scrollView.getScrollY();
            wk9 wk9Var = this.y;
            Iterator it = wk9Var.iterator();
            while (it.hasNext()) {
                js0 js0Var = (js0) ((xd6) it.next()).a;
                js0Var.setTranslationY(js0Var.getTranslationY() - scrollY);
            }
            int i = 0;
            scrollView.scrollTo(0, 0);
            if (tL_replyKeyboardMarkup == null || this.c.rows.isEmpty()) {
                wk9Var.a.m(null, true);
                return;
            }
            js0 js0Var2 = new js0(getContext());
            js0Var2.setOrientation(1);
            float f = 0.0f;
            js0Var2.setAlpha(0.0f);
            this.b.addView(js0Var2);
            boolean z = tL_replyKeyboardMarkup.resize;
            this.f = !z;
            float f2 = 4.0f;
            this.h = z ? 44 : (int) Math.max(44.0f, (((this.e - nm.M(16.0f)) - (nm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / nm.p);
            int i2 = 0;
            while (i2 < tL_replyKeyboardMarkup.rows.size()) {
                bdc bdcVar = tL_replyKeyboardMarkup.rows.get(i2);
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(i);
                js0Var2.addView(linearLayout, euh.k(8.0f, i2 == 0 ? 8.0f : f2, 8.0f, i2 == tL_replyKeyboardMarkup.rows.size() - 1 ? 8.0f : f, -1, this.h));
                float size = 1.0f / bdcVar.buttons.size();
                int i3 = i;
                while (i3 < bdcVar.buttons.size()) {
                    is0 is0Var = new is0(this, getContext(), bdcVar.buttons.get(i3));
                    boolean z2 = i3 == 0;
                    boolean z3 = i2 == 0;
                    boolean z4 = i3 == bdcVar.buttons.size() - 1;
                    boolean z5 = i2 == tL_replyKeyboardMarkup.rows.size() - 1;
                    is0Var.d = z2;
                    is0Var.e = z3;
                    is0Var.f = z4;
                    is0Var.h = z5;
                    is0Var.a();
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    frameLayout.addView(is0Var, euh.c(-1.0f, -1));
                    linearLayout.addView(frameLayout, euh.m(size, 0, -1, 0, i3 != bdcVar.buttons.size() - 1 ? 4 : 0, 0));
                    is0Var.setOnClickListener(new j1(this, (byte) 20));
                    u0i.b(is0Var, 0.02f, 1.5f);
                    arrayList.add(is0Var);
                    is0Var.a();
                    i3++;
                }
                i2++;
                i = 0;
                f = 0.0f;
                f2 = 4.0f;
            }
            wk9Var.c(js0Var2, true);
        }
    }

    public void setDelegate(hs0 hs0Var) {
        this.d = hs0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        this.e = i;
        if (!this.f || (tL_replyKeyboardMarkup = this.c) == null || tL_replyKeyboardMarkup.rows.isEmpty()) {
            return;
        }
        int max = !this.f ? 44 : (int) Math.max(44.0f, (((this.e - nm.M(16.0f)) - (nm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / nm.p);
        this.h = max;
        int M = nm.M(max);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            xd6 xd6Var = (xd6) it.next();
            int childCount = ((js0) xd6Var.a).getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ((js0) xd6Var.a).getChildAt(i2);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (layoutParams.height != M) {
                    layoutParams.height = M;
                    childAt.setLayoutParams(layoutParams);
                }
            }
        }
    }

    @Override // vk9
    public final void b() {
    }

    @Override // vv5
    public final void c(float f) {
    }
}
