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
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class mt0 extends LinearLayout implements n16, nr9 {
    public final z6c a;
    public final FrameLayout b;
    public TLRPC.TL_replyKeyboardMarkup c;
    public jt0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final or9 y;

    public mt0(Context context, z6c z6cVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new or9(this, k93.h, 320L);
        this.a = z6cVar;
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

    @Override // n16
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
        cn.y3(this.r, d7c.u0(d7c.tf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size()) {
                invalidate();
                return;
            } else {
                ((kt0) arrayList.get(i)).a();
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float T0 = cn.T0(this.s);
        if (T0 > 0.0f) {
            int q1 = d7c.q1(T0, d7c.u0(d7c.tf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != q1) {
                gradientDrawable.setColors(new int[]{q1, d7c.q1(0.66f, q1), mr2.p(q1, 0)});
                this.x = q1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    @Override // nr9
    public final void e(or9 or9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ck6 ck6Var = (ck6) it.next();
            float c = ck6Var.c();
            Object obj = ck6Var.a;
            float V1 = cn.V1(0.7f, 1.0f, c);
            ((lt0) obj).setAlpha(c);
            ((lt0) obj).setScaleX(V1);
            ((lt0) obj).setScaleY(V1);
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
        return hd9.x(4.0f, this.c.rows.size() - 1, cn.M(16.0f) + (cn.M(this.h) * tL_replyKeyboardMarkup.rows.size()));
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
                    qac.k(th);
                    return;
                }
            }
            this.c = tL_replyKeyboardMarkup;
            ArrayList arrayList = this.n;
            arrayList.clear();
            ScrollView scrollView = this.r;
            float scrollY = scrollView.getScrollY();
            or9 or9Var = this.y;
            Iterator it = or9Var.iterator();
            while (it.hasNext()) {
                lt0 lt0Var = (lt0) ((ck6) it.next()).a;
                lt0Var.setTranslationY(lt0Var.getTranslationY() - scrollY);
            }
            int i = 0;
            scrollView.scrollTo(0, 0);
            if (tL_replyKeyboardMarkup == null || this.c.rows.isEmpty()) {
                or9Var.a.m(null, true);
                return;
            }
            lt0 lt0Var2 = new lt0(getContext());
            lt0Var2.setOrientation(1);
            float f = 0.0f;
            lt0Var2.setAlpha(0.0f);
            this.b.addView(lt0Var2);
            boolean z = tL_replyKeyboardMarkup.resize;
            this.f = !z;
            float f2 = 4.0f;
            this.h = z ? 44 : (int) Math.max(44.0f, (((this.e - cn.M(16.0f)) - (cn.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / cn.p);
            int i2 = 0;
            while (i2 < tL_replyKeyboardMarkup.rows.size()) {
                TL_keyboard.KeyboardButtonRow keyboardButtonRow = tL_replyKeyboardMarkup.rows.get(i2);
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(i);
                lt0Var2.addView(linearLayout, eff.k(8.0f, i2 == 0 ? 8.0f : f2, 8.0f, i2 == tL_replyKeyboardMarkup.rows.size() - 1 ? 8.0f : f, -1, this.h));
                float size = 1.0f / keyboardButtonRow.buttons.size();
                int i3 = i;
                while (i3 < keyboardButtonRow.buttons.size()) {
                    kt0 kt0Var = new kt0(this, getContext(), keyboardButtonRow.buttons.get(i3));
                    boolean z2 = i3 == 0;
                    boolean z3 = i2 == 0;
                    boolean z4 = i3 == keyboardButtonRow.buttons.size() - 1;
                    boolean z5 = i2 == tL_replyKeyboardMarkup.rows.size() - 1;
                    kt0Var.d = z2;
                    kt0Var.e = z3;
                    kt0Var.f = z4;
                    kt0Var.h = z5;
                    kt0Var.a();
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    frameLayout.addView(kt0Var, eff.c(-1.0f, -1));
                    linearLayout.addView(frameLayout, eff.m(size, 0, -1, 0, i3 != keyboardButtonRow.buttons.size() - 1 ? 4 : 0, 0));
                    kt0Var.setOnClickListener(new j1(this, (byte) 20));
                    slf.b(kt0Var, 0.02f, 1.5f);
                    arrayList.add(kt0Var);
                    kt0Var.a();
                    i3++;
                }
                i2++;
                i = 0;
                f = 0.0f;
                f2 = 4.0f;
            }
            or9Var.c(lt0Var2, true);
        }
    }

    public void setDelegate(jt0 jt0Var) {
        this.d = jt0Var;
    }

    public void setPanelHeight(int i) {
        TLRPC.TL_replyKeyboardMarkup tL_replyKeyboardMarkup;
        this.e = i;
        if (!this.f || (tL_replyKeyboardMarkup = this.c) == null || tL_replyKeyboardMarkup.rows.isEmpty()) {
            return;
        }
        int max = !this.f ? 44 : (int) Math.max(44.0f, (((this.e - cn.M(16.0f)) - (cn.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / cn.p);
        this.h = max;
        int M = cn.M(max);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ck6 ck6Var = (ck6) it.next();
            int childCount = ((lt0) ck6Var.a).getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ((lt0) ck6Var.a).getChildAt(i2);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (layoutParams.height != M) {
                    layoutParams.height = M;
                    childAt.setLayoutParams(layoutParams);
                }
            }
        }
    }

    @Override // nr9
    public final void c() {
    }

    @Override // n16
    public final void b(float f) {
    }
}
