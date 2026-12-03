package org.telegram.utils.twidget;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class p {
    public long a;

    public final void a() {
        long j = this.a;
        if (j != 0) {
            WidgetClientNative.arbiterCancel(j);
        }
    }

    public final int b(double d, double d2, double d3, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        long j = this.a;
        if (j == 0) {
            j = WidgetClientNative.arbiterCreate();
            this.a = j;
        }
        return WidgetClientNative.arbiterDown(j, d, d2, d3, z, z2, z3, z4, i);
    }

    public final double c() {
        long j = this.a;
        if (j == 0) {
            return -1.0d;
        }
        return WidgetClientNative.arbiterHoldDeadline(j);
    }

    public final int d(double d, double d2, double d3) {
        long j = this.a;
        if (j == 0) {
            return -1;
        }
        return WidgetClientNative.arbiterMove(j, d, d2, d3);
    }

    public final void e() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        WidgetClientNative.arbiterDestroy(j);
        this.a = 0L;
    }

    public final int f(double d) {
        long j = this.a;
        if (j == 0) {
            return -1;
        }
        return WidgetClientNative.arbiterTick(j, d);
    }

    public final int g(double d, double d2, double d3) {
        long j = this.a;
        if (j == 0) {
            return -1;
        }
        return WidgetClientNative.arbiterUp(j, d, d2, d3);
    }
}
