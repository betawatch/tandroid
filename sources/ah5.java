// default package

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ah5 implements rn9 {
    public final bn9 a;
    public final zg5 b;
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
    public final float d = cm.M(48.0f);

    public ah5(bn9 bn9Var, zg5 zg5Var) {
        this.a = bn9Var;
        this.b = zg5Var;
        this.c = ViewConfiguration.get(bn9Var.getContext()).getScaledTouchSlop();
    }

    @Override // rn9
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        ViewParent parent;
        zg5 zg5Var = this.b;
        yg5 yg5Var = zg5Var.b;
        byte b = this.e;
        if ((b == 1 || b == 2) && (parent = this.a.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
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
                    float f = this.d;
                    if (b3 != 1) {
                        float max = Math.max(hypot, f) / this.i;
                        d((float) Math.log(max));
                        if (zg5Var.e == 1) {
                            bh5 bh5Var = zg5Var.c;
                            bh5Var.r = x;
                            bh5Var.s = y;
                            zg5Var.o(true, zg5Var.i * max);
                            return;
                        }
                        return;
                    }
                    if (Math.abs(hypot - this.h) > Math.max(this.c, this.h * 0.04f)) {
                        if (zg5Var.e != 0 || !yg5Var.x(y) || !zg5Var.b(x, y)) {
                            this.e = (byte) 3;
                            return;
                        }
                        this.e = (byte) 2;
                        this.i = Math.max(hypot, f);
                        this.l = 0;
                        this.m = 0;
                        d(0.0f);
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
        if (zg5Var.e == 0) {
            yg5Var.s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (r8 != 3) goto L27;
     */
    @Override // rn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        zg5 zg5Var = this.b;
        yg5 yg5Var = zg5Var.b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.e = (byte) 0;
            byte b = zg5Var.e;
            if (b == 2 || b == 1) {
                zg5Var.f();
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
            float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            if (zg5Var.e == 0 && yg5Var.x(y)) {
                this.f = motionEvent.getPointerId(0);
                this.g = motionEvent.getPointerId(1);
                this.h = (float) Math.hypot(motionEvent.getX(0) - motionEvent.getX(1), motionEvent.getY(0) - motionEvent.getY(1));
                this.e = (byte) 1;
                ViewParent parent = this.a.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                yg5Var.F();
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
            zg5 zg5Var = this.b;
            if (zg5Var.e != 1) {
                return;
            }
            float max = Math.max(-0.4f, Math.min(0.4f, f * 0.12f));
            zg5Var.l(zg5Var.c.j((float) (Math.exp(max) * r1.B)));
        }
    }

    @Override // rn9
    public final void c(boolean z) {
    }
}
