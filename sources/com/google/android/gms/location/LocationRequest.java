package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class LocationRequest extends e4 implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new cti((byte) 8);
    public final WorkSource H;
    public final o0h I;
    public int a;
    public long b;
    public long c;
    public final long d;
    public final long e;
    public final int f;
    public final float h;
    public final boolean n;
    public long r;
    public final int s;
    public final int w;
    public final String x;
    public final boolean y;

    public LocationRequest(int i, long j, long j2, long j3, long j4, long j5, int i2, float f, boolean z, long j6, int i3, int i4, String str, boolean z2, WorkSource workSource, o0h o0hVar) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4 == Long.MAX_VALUE ? j5 : Math.min(Math.max(1L, j4 - SystemClock.elapsedRealtime()), j5);
        this.f = i2;
        this.h = f;
        this.n = z;
        this.r = j6 != -1 ? j6 : j;
        this.s = i3;
        this.w = i4;
        this.x = str;
        this.y = z2;
        this.H = workSource;
        this.I = o0hVar;
    }

    public static String d(long j) {
        String sb;
        if (j == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb2 = e3h.a;
        synchronized (sb2) {
            sb2.setLength(0);
            e3h.a(j, sb2);
            sb = sb2.toString();
        }
        return sb;
    }

    public final boolean b() {
        long j = this.d;
        return j > 0 && (j >> 1) >= this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        int i = this.a;
        if (i != locationRequest.a) {
            return false;
        }
        if ((i == 105 || this.b == locationRequest.b) && this.c == locationRequest.c && b() == locationRequest.b()) {
            return (!b() || this.d == locationRequest.d) && this.e == locationRequest.e && this.f == locationRequest.f && this.h == locationRequest.h && this.n == locationRequest.n && this.s == locationRequest.s && this.w == locationRequest.w && this.y == locationRequest.y && this.H.equals(locationRequest.H) && t5i.a(this.x, locationRequest.x) && t5i.a(this.I, locationRequest.I);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), this.H});
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        o0h o0hVar;
        int intValue;
        String str;
        String str2;
        StringBuilder t = of4.t("Request[");
        int i = this.a;
        if (i == 105) {
            t.append(mfi.a(i));
        } else {
            t.append("@");
            boolean b = b();
            long j = this.b;
            if (b) {
                e3h.a(j, t);
                t.append("/");
                e3h.a(this.d, t);
            } else {
                e3h.a(j, t);
            }
            t.append(" ");
            t.append(mfi.a(this.a));
        }
        if (this.a == 105 || this.c != this.b) {
            t.append(", minUpdateInterval=");
            t.append(d(this.c));
        }
        float f = this.h;
        if (f > 0.0d) {
            t.append(", minUpdateDistance=");
            t.append(f);
        }
        boolean z = false;
        boolean z2 = this.a == 105;
        long j2 = this.r;
        if (!z2 ? j2 != this.b : j2 != Long.MAX_VALUE) {
            t.append(", maxUpdateAge=");
            t.append(d(this.r));
        }
        long j3 = this.e;
        if (j3 != Long.MAX_VALUE) {
            t.append(", duration=");
            e3h.a(j3, t);
        }
        int i2 = this.f;
        if (i2 != Integer.MAX_VALUE) {
            t.append(", maxUpdates=");
            t.append(i2);
        }
        int i3 = this.w;
        if (i3 != 0) {
            t.append(", ");
            if (i3 == 0) {
                str2 = "THROTTLE_BACKGROUND";
            } else if (i3 == 1) {
                str2 = "THROTTLE_ALWAYS";
            } else {
                if (i3 != 2) {
                    h58.d();
                    return null;
                }
                str2 = "THROTTLE_NEVER";
            }
            t.append(str2);
        }
        int i4 = this.s;
        if (i4 != 0) {
            t.append(", ");
            if (i4 == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i4 == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i4 != 2) {
                    h58.d();
                    return null;
                }
                str = "GRANULARITY_FINE";
            }
            t.append(str);
        }
        if (this.n) {
            t.append(", waitForAccurateLocation");
        }
        if (this.y) {
            t.append(", bypass");
        }
        String str3 = this.x;
        if (str3 != null) {
            t.append(", moduleId=");
            t.append(str3);
        }
        Method method = jcg.d;
        WorkSource workSource = this.H;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, null);
                z6i.h(invoke);
                z = ((Boolean) invoke).booleanValue();
            } catch (Exception e) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e);
            }
            if (!z) {
                t.append(", ");
                t.append(workSource);
            }
            o0hVar = this.I;
            if (o0hVar != null) {
                t.append(", impersonation=");
                t.append(o0hVar);
            }
            t.append(']');
            return t.toString();
        }
        Method method2 = jcg.c;
        if (method2 != null) {
            try {
                Object invoke2 = method2.invoke(workSource, null);
                z6i.h(invoke2);
                intValue = ((Integer) invoke2).intValue();
            } catch (Exception e2) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            }
            if (intValue == 0) {
                z = true;
            }
            if (!z) {
            }
            o0hVar = this.I;
            if (o0hVar != null) {
            }
            t.append(']');
            return t.toString();
        }
        intValue = 0;
        if (intValue == 0) {
        }
        if (!z) {
        }
        o0hVar = this.I;
        if (o0hVar != null) {
        }
        t.append(']');
        return t.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        long j = this.b;
        o8i.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.c;
        o8i.q(parcel, 3, 8);
        parcel.writeLong(j2);
        o8i.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        o8i.q(parcel, 7, 4);
        parcel.writeFloat(this.h);
        o8i.q(parcel, 8, 8);
        parcel.writeLong(this.d);
        o8i.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        o8i.q(parcel, 10, 8);
        parcel.writeLong(this.e);
        long j3 = this.r;
        o8i.q(parcel, 11, 8);
        parcel.writeLong(j3);
        o8i.q(parcel, 12, 4);
        parcel.writeInt(this.s);
        o8i.q(parcel, 13, 4);
        parcel.writeInt(this.w);
        o8i.l(parcel, 14, this.x);
        o8i.q(parcel, 15, 4);
        parcel.writeInt(this.y ? 1 : 0);
        o8i.k(parcel, 16, this.H, i);
        o8i.k(parcel, 17, this.I, i);
        o8i.s(parcel, r);
    }
}
