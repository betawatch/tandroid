// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gc5 implements tg9 {
    public final x20 a;
    public final fc5 b;
    public final float c;
    public float h;
    public float i;
    public int l;
    public int m;
    public byte e = 0;
    public int f = -1;
    public int g = -1;
    public final long[] j = new long[6];
    public final float[] k = new float[6];
    public final float d = bm.M(48.0f);

    public gc5(x20 x20Var, fc5 fc5Var) {
        this.a = x20Var;
        this.b = fc5Var;
        this.c = ViewConfiguration.get(x20Var.getContext()).getScaledTouchSlop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x00db, code lost:
    
        r6 = r6;
        r17 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00ff, code lost:
    
        if (r9 < r4.g) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v34, types: [boolean] */
    @Override // tg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        byte b;
        x20 x20Var;
        float f;
        float f2;
        boolean z;
        int topScrollOffset;
        ig9 adapter;
        kf9 fastScroll;
        boolean z2;
        int childCount;
        int i;
        int topScrollOffset2;
        int top;
        int i2;
        fc5 fc5Var = this.b;
        akd akdVar = fc5Var.b;
        hc5 hc5Var = fc5Var.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                byte b2 = this.e;
                if (b2 == 1 || b2 == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f);
                    int findPointerIndex2 = motionEvent.findPointerIndex(this.g);
                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                        e();
                        return;
                    }
                    float hypot = (float) Math.hypot(motionEvent.getX(findPointerIndex) - motionEvent.getX(findPointerIndex2), motionEvent.getY(findPointerIndex) - motionEvent.getY(findPointerIndex2));
                    float x = (motionEvent.getX(findPointerIndex2) + motionEvent.getX(findPointerIndex)) / 2.0f;
                    float y = (motionEvent.getY(findPointerIndex2) + motionEvent.getY(findPointerIndex)) / 2.0f;
                    byte b3 = this.e;
                    float f3 = this.d;
                    if (b3 != 1) {
                        float max = Math.max(hypot, f3) / this.i;
                        d((float) Math.log(max));
                        if (fc5Var.e == 1) {
                            hc5Var.n = x;
                            hc5Var.o = y;
                            fc5Var.k(true, fc5Var.i * max);
                            return;
                        }
                        return;
                    }
                    if (Math.abs(hypot - this.h) > Math.max(this.c, this.h * 0.04f)) {
                        x20 x20Var2 = fc5Var.a;
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) akdVar.a;
                        if (fc5Var.e == 0 && akdVar.G2()) {
                            x20Var2.H0();
                            akdVar.H2(hc5Var);
                            if (hc5Var.h <= 0) {
                                b = 3;
                                this.e = b;
                                return;
                            }
                            int i3 = chatAttachAlertPhotoLayout.X0;
                            x20 x20Var3 = chatAttachAlertPhotoLayout.Q;
                            fc5Var.g = i3;
                            fc5Var.f = i3;
                            if (i3 >= 2 && i3 <= 6) {
                                int childCount2 = x20Var2.getChildCount();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= childCount2) {
                                        x20Var = x20Var2;
                                        f = 0.0f;
                                        f2 = Float.NaN;
                                        break;
                                    }
                                    f = 0.0f;
                                    View childAt = x20Var2.getChildAt(i4);
                                    boolean z3 = ChatAttachAlertPhotoLayout.W1;
                                    int c1 = chatAttachAlertPhotoLayout.c1(childAt);
                                    if (c1 == Integer.MIN_VALUE) {
                                        x20Var = x20Var2;
                                    } else {
                                        if (c1 == -1) {
                                            top = childAt.getTop();
                                            break;
                                        }
                                        if (c1 == -2) {
                                            top = childAt.getTop() + hc5Var.i;
                                            break;
                                        }
                                        if (c1 >= 0) {
                                            if (c1 < hc5Var.h) {
                                                i2 = (hc5Var.g ? 1 : 0) + c1;
                                                x20Var = x20Var2;
                                                if (i2 >= 0) {
                                                    float top2 = childAt.getTop();
                                                    int i5 = fc5Var.f;
                                                    f2 = top2 - (hc5Var.l(i5, c1) < 0 ? 0.0f : hc5Var.j(i5) * (r7 / i5));
                                                }
                                            }
                                            x20Var = x20Var2;
                                            i2 = -1;
                                            if (i2 >= 0) {
                                            }
                                        } else {
                                            if (c1 <= -3) {
                                                i2 = (-3) - c1;
                                                x20Var = x20Var2;
                                            }
                                            x20Var = x20Var2;
                                            i2 = -1;
                                            if (i2 >= 0) {
                                            }
                                        }
                                    }
                                    i4++;
                                    x20Var2 = x20Var;
                                }
                                if (!Float.isNaN(f2)) {
                                    eh9 M = x20Var3.M(0);
                                    if (M != null) {
                                        int top3 = M.a.getTop();
                                        topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                                        if (top3 > topScrollOffset2) {
                                            z = true;
                                            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                                            float max2 = Math.max(topScrollOffset + chatAttachAlertPhotoLayout.a1.c.i, f2);
                                            float height = x20Var.getHeight();
                                            hc5Var.k = z;
                                            hc5Var.l = max2;
                                            hc5Var.m = height;
                                            hc5Var.n = x;
                                            hc5Var.o = y;
                                            hc5Var.p = fc5Var.f;
                                            hc5Var.q = f2;
                                            hc5Var.r = -1;
                                            hc5Var.m(hc5Var.a[r1]);
                                            fc5Var.i = hc5Var.w;
                                            fc5Var.h = false;
                                            fc5Var.e = (byte) 1;
                                            fc5Var.i();
                                            adapter = x20Var.getAdapter();
                                            fc5Var.n = adapter;
                                            if (adapter != null) {
                                                adapter.B(fc5Var.v);
                                            }
                                            fc5Var.h();
                                            chatAttachAlertPhotoLayout.Q.O0(true);
                                            b32 b32Var = chatAttachAlertPhotoLayout.d;
                                            chatAttachAlertPhotoLayout.Z0 = (!b32Var.m() || b32Var.o()) ? 4 : 3;
                                            fastScroll = x20Var3.getFastScroll();
                                            if (fastScroll.getAlpha() <= f) {
                                                chatAttachAlertPhotoLayout.g0(f);
                                                chatAttachAlertPhotoLayout.M1.addListener(new v5(akdVar, fastScroll, (byte) 16));
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                                fastScroll.setIsVisible(false);
                                            }
                                            chatAttachAlertPhotoLayout.h0();
                                            childCount = x20Var3.getChildCount();
                                            i = z2;
                                            while (i < childCount) {
                                                View childAt2 = x20Var3.getChildAt(i);
                                                if (childAt2 instanceof tg8) {
                                                    childAt2.setClipToOutline(z2);
                                                }
                                                i++;
                                                z2 = false;
                                            }
                                            x20Var3.invalidate();
                                            chatAttachAlertPhotoLayout.o();
                                            x20Var.invalidate();
                                            this.e = (byte) 2;
                                            this.i = Math.max(hypot, f3);
                                            this.l = 0;
                                            this.m = 0;
                                            d(0.0f);
                                            return;
                                        }
                                    }
                                    z = false;
                                    topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                                    float max22 = Math.max(topScrollOffset + chatAttachAlertPhotoLayout.a1.c.i, f2);
                                    float height2 = x20Var.getHeight();
                                    hc5Var.k = z;
                                    hc5Var.l = max22;
                                    hc5Var.m = height2;
                                    hc5Var.n = x;
                                    hc5Var.o = y;
                                    hc5Var.p = fc5Var.f;
                                    hc5Var.q = f2;
                                    hc5Var.r = -1;
                                    hc5Var.m(hc5Var.a[r1]);
                                    fc5Var.i = hc5Var.w;
                                    fc5Var.h = false;
                                    fc5Var.e = (byte) 1;
                                    fc5Var.i();
                                    adapter = x20Var.getAdapter();
                                    fc5Var.n = adapter;
                                    if (adapter != null) {
                                    }
                                    fc5Var.h();
                                    chatAttachAlertPhotoLayout.Q.O0(true);
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    chatAttachAlertPhotoLayout.Z0 = (!b32Var2.m() || b32Var2.o()) ? 4 : 3;
                                    fastScroll = x20Var3.getFastScroll();
                                    if (fastScroll.getAlpha() <= f) {
                                    }
                                    chatAttachAlertPhotoLayout.h0();
                                    childCount = x20Var3.getChildCount();
                                    i = z2;
                                    while (i < childCount) {
                                    }
                                    x20Var3.invalidate();
                                    chatAttachAlertPhotoLayout.o();
                                    x20Var.invalidate();
                                    this.e = (byte) 2;
                                    this.i = Math.max(hypot, f3);
                                    this.l = 0;
                                    this.m = 0;
                                    d(0.0f);
                                    return;
                                }
                            }
                        }
                        b = 3;
                        this.e = b;
                        return;
                    }
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    if (pointerId == this.f || pointerId == this.g) {
                        e();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        e();
        if (fc5Var.e == 0) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) akdVar.a;
            boolean z4 = ChatAttachAlertPhotoLayout.W1;
            chatAttachAlertPhotoLayout2.U0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (r8 != 3) goto L27;
     */
    @Override // tg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        fc5 fc5Var = this.b;
        akd akdVar = fc5Var.b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.e = (byte) 0;
            byte b = fc5Var.e;
            if (b == 2 || b == 1) {
                fc5Var.e();
            }
            this.e = (byte) 3;
            return true;
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.e = (byte) 0;
            return false;
        }
        if (actionMasked == 5 && this.e == 0 && motionEvent.getPointerCount() == 2) {
            motionEvent.getX(0);
            motionEvent.getX(1);
            motionEvent.getY(0);
            motionEvent.getY(1);
            if (fc5Var.e == 0 && akdVar.G2()) {
                this.f = motionEvent.getPointerId(0);
                this.g = motionEvent.getPointerId(1);
                this.h = (float) Math.hypot(motionEvent.getX(0) - motionEvent.getX(1), motionEvent.getY(0) - motionEvent.getY(1));
                this.e = (byte) 1;
                ViewParent parent = this.a.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                ((ChatAttachAlertPhotoLayout) akdVar.a).Q.O0(true);
                return true;
            }
        }
        return false;
    }

    public final void d(float f) {
        this.j[this.m] = System.nanoTime();
        int i = this.m;
        this.k[i] = f;
        this.m = (i + 1) % 6;
        this.l = Math.min(6, this.l + 1);
    }

    public final void e() {
        byte b = this.e;
        if (b == 1) {
            this.e = (byte) 3;
            return;
        }
        if (b == 2) {
            this.e = (byte) 3;
            this.g = -1;
            this.f = -1;
            float f = 0.0f;
            if (this.l >= 2) {
                int i = (this.m + 5) % 6;
                long[] jArr = this.j;
                long j = jArr[i];
                int i2 = i;
                int i3 = 1;
                while (i3 < this.l) {
                    int i4 = ((i - i3) + 6) % 6;
                    if (j - jArr[i4] > 100000000) {
                        break;
                    }
                    i3++;
                    i2 = i4;
                }
                long j2 = j - jArr[i2];
                if (j2 >= 8000000 && System.nanoTime() - j <= 100000000) {
                    float[] fArr = this.k;
                    f = (fArr[i] - fArr[i2]) / (j2 / 1.0E9f);
                }
            }
            fc5 fc5Var = this.b;
            hc5 hc5Var = fc5Var.c;
            if (fc5Var.e != 1) {
                return;
            }
            int h = hc5Var.h((float) (Math.exp(Math.max(-0.4f, Math.min(0.4f, f * 0.12f))) * hc5Var.w));
            fc5Var.e = (byte) 2;
            fc5Var.j = h;
            float f2 = hc5Var.w;
            float f3 = hc5Var.a[h];
            float log = (float) Math.log(f2);
            float log2 = (float) Math.log(f3);
            float abs = Math.abs(log2 - log);
            if (abs < 0.002f) {
                fc5Var.d();
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            fc5Var.k = ofFloat;
            ofFloat.setDuration((long) Math.min(280.0f, (abs * 300.0f) + 160.0f));
            fc5Var.k.setInterpolator(new DecelerateInterpolator(1.5f));
            fc5Var.k.addUpdateListener(new nz1(fc5Var, log, log2, (byte) 5));
            fc5Var.k.addListener(new px4(fc5Var, (byte) 4));
            fc5Var.k.start();
        }
    }

    @Override // tg9
    public final void c(boolean z) {
    }
}
