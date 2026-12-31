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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class bs0 extends LinearLayout implements ls5, kf9 {
    public final wue a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public yr0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final lf9 y;

    public bs0(Context context, wue wueVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new lf9(this, t43.h, 320L);
        this.a = wueVar;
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

    @Override // ls5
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
        pm.z3(this.r, ave.u0(ave.tf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size()) {
                invalidate();
                return;
            } else {
                ((zr0) arrayList.get(i)).a();
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float T0 = pm.T0(this.s);
        if (T0 > 0.0f) {
            int q1 = ave.q1(T0, ave.u0(ave.tf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != q1) {
                gradientDrawable.setColors(new int[]{q1, ave.q1(0.66f, q1), en2.p(q1, 0)});
                this.x = q1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    @Override // kf9
    public final void g(lf9 lf9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            float c = ja6Var.c();
            Object obj = ja6Var.a;
            float V1 = pm.V1(0.7f, 1.0f, c);
            ((as0) obj).setAlpha(c);
            ((as0) obj).setScaleX(V1);
            ((as0) obj).setScaleY(V1);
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
        return dd8.x(4.0f, this.c.rows.size() - 1, pm.M(16.0f) + (pm.M(this.h) * tL_replyKeyboardMarkup.rows.size()));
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
                    une.c(th);
                    return;
                }
            }
            this.c = tL_replyKeyboardMarkup;
            ArrayList arrayList = this.n;
            arrayList.clear();
            ScrollView scrollView = this.r;
            float scrollY = scrollView.getScrollY();
            lf9 lf9Var = this.y;
            Iterator it = lf9Var.iterator();
            while (it.hasNext()) {
                as0 as0Var = (as0) ((ja6) it.next()).a;
                as0Var.setTranslationY(as0Var.getTranslationY() - scrollY);
            }
            int i = 0;
            scrollView.scrollTo(0, 0);
            if (tL_replyKeyboardMarkup == null || this.c.rows.isEmpty()) {
                lf9Var.a.m(null, true);
                return;
            }
            as0 as0Var2 = new as0(getContext());
            as0Var2.setOrientation(1);
            float f = 0.0f;
            as0Var2.setAlpha(0.0f);
            this.b.addView(as0Var2);
            boolean z = tL_replyKeyboardMarkup.resize;
            this.f = !z;
            float f2 = 4.0f;
            this.h = z ? 44 : (int) Math.max(44.0f, (((this.e - pm.M(16.0f)) - (pm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / pm.p);
            int i2 = 0;
            while (i2 < tL_replyKeyboardMarkup.rows.size()) {
                g9c g9cVar = tL_replyKeyboardMarkup.rows.get(i2);
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(i);
                as0Var2.addView(linearLayout, g2i.k(8.0f, i2 == 0 ? 8.0f : f2, 8.0f, i2 == tL_replyKeyboardMarkup.rows.size() - 1 ? 8.0f : f, -1, this.h));
                float size = 1.0f / g9cVar.buttons.size();
                int i3 = i;
                while (i3 < g9cVar.buttons.size()) {
                    zr0 zr0Var = new zr0(this, getContext(), g9cVar.buttons.get(i3));
                    boolean z2 = i3 == 0;
                    boolean z3 = i2 == 0;
                    boolean z4 = i3 == g9cVar.buttons.size() - 1;
                    boolean z5 = i2 == tL_replyKeyboardMarkup.rows.size() - 1;
                    zr0Var.d = z2;
                    zr0Var.e = z3;
                    zr0Var.f = z4;
                    zr0Var.h = z5;
                    zr0Var.a();
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    frameLayout.addView(zr0Var, g2i.c(-1.0f, -1));
                    linearLayout.addView(frameLayout, g2i.m(size, 0, -1, 0, i3 != g9cVar.buttons.size() - 1 ? 4 : 0, 0));
                    zr0Var.setOnClickListener(new j1(this, (byte) 20));
                    u8i.b(zr0Var, 0.02f, 1.5f);
                    arrayList.add(zr0Var);
                    zr0Var.a();
                    i3++;
                }
                i2++;
                i = 0;
                f = 0.0f;
                f2 = 4.0f;
            }
            lf9Var.c(as0Var2, true);
        }
    }

    public void setDelegate(yr0 yr0Var) {
        this.d = yr0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        this.e = i;
        if (!this.f || (tL_replyKeyboardMarkup = this.c) == null || tL_replyKeyboardMarkup.rows.isEmpty()) {
            return;
        }
        int max = !this.f ? 44 : (int) Math.max(44.0f, (((this.e - pm.M(16.0f)) - (pm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / pm.p);
        this.h = max;
        int M = pm.M(max);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            int childCount = ((as0) ja6Var.a).getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ((as0) ja6Var.a).getChildAt(i2);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (layoutParams.height != M) {
                    layoutParams.height = M;
                    childAt.setLayoutParams(layoutParams);
                }
            }
        }
    }

    @Override // kf9
    public final void a() {
    }

    @Override // ls5
    public final void c(float f) {
    }
}
