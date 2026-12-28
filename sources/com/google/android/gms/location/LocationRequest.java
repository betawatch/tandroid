package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class LocationRequest extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new xhi((byte) 8);
    public final WorkSource H;
    public final gpg I;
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

    public LocationRequest(int i, long j, long j2, long j3, long j4, long j5, int i2, float f, boolean z, long j6, int i3, int i4, String str, boolean z2, WorkSource workSource, gpg gpgVar) {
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
        this.I = gpgVar;
    }

    public static String d(long j) {
        String sb;
        if (j == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb2 = vrg.a;
        synchronized (sb2) {
            sb2.setLength(0);
            vrg.a(j, sb2);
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
            return (!b() || this.d == locationRequest.d) && this.e == locationRequest.e && this.f == locationRequest.f && this.h == locationRequest.h && this.n == locationRequest.n && this.s == locationRequest.s && this.w == locationRequest.w && this.y == locationRequest.y && this.H.equals(locationRequest.H) && tth.a(this.x, locationRequest.x) && tth.a(this.I, locationRequest.I);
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
        gpg gpgVar;
        int intValue;
        String str;
        String str2;
        StringBuilder s = rh4.s("Request[");
        int i = this.a;
        if (i == 105) {
            s.append(i3i.a(i));
        } else {
            s.append("@");
            boolean b = b();
            long j = this.b;
            if (b) {
                vrg.a(j, s);
                s.append("/");
                vrg.a(this.d, s);
            } else {
                vrg.a(j, s);
            }
            s.append(" ");
            s.append(i3i.a(this.a));
        }
        if (this.a == 105 || this.c != this.b) {
            s.append(", minUpdateInterval=");
            s.append(d(this.c));
        }
        float f = this.h;
        if (f > 0.0d) {
            s.append(", minUpdateDistance=");
            s.append(f);
        }
        boolean z = false;
        boolean z2 = this.a == 105;
        long j2 = this.r;
        if (!z2 ? j2 != this.b : j2 != Long.MAX_VALUE) {
            s.append(", maxUpdateAge=");
            s.append(d(this.r));
        }
        long j3 = this.e;
        if (j3 != Long.MAX_VALUE) {
            s.append(", duration=");
            vrg.a(j3, s);
        }
        int i2 = this.f;
        if (i2 != Integer.MAX_VALUE) {
            s.append(", maxUpdates=");
            s.append(i2);
        }
        int i3 = this.w;
        if (i3 != 0) {
            s.append(", ");
            if (i3 == 0) {
                str2 = "THROTTLE_BACKGROUND";
            } else if (i3 == 1) {
                str2 = "THROTTLE_ALWAYS";
            } else {
                if (i3 != 2) {
                    q78.d();
                    return null;
                }
                str2 = "THROTTLE_NEVER";
            }
            s.append(str2);
        }
        int i4 = this.s;
        if (i4 != 0) {
            s.append(", ");
            if (i4 == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i4 == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i4 != 2) {
                    q78.d();
                    return null;
                }
                str = "GRANULARITY_FINE";
            }
            s.append(str);
        }
        if (this.n) {
            s.append(", waitForAccurateLocation");
        }
        if (this.y) {
            s.append(", bypass");
        }
        String str3 = this.x;
        if (str3 != null) {
            s.append(", moduleId=");
            s.append(str3);
        }
        Method method = z0g.d;
        WorkSource workSource = this.H;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, null);
                dvh.h(invoke);
                z = ((Boolean) invoke).booleanValue();
            } catch (Exception e) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e);
            }
            if (!z) {
                s.append(", ");
                s.append(workSource);
            }
            gpgVar = this.I;
            if (gpgVar != null) {
                s.append(", impersonation=");
                s.append(gpgVar);
            }
            s.append(']');
            return s.toString();
        }
        Method method2 = z0g.c;
        if (method2 != null) {
            try {
                Object invoke2 = method2.invoke(workSource, null);
                dvh.h(invoke2);
                intValue = ((Integer) invoke2).intValue();
            } catch (Exception e2) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            }
            if (intValue == 0) {
                z = true;
            }
            if (!z) {
            }
            gpgVar = this.I;
            if (gpgVar != null) {
            }
            s.append(']');
            return s.toString();
        }
        intValue = 0;
        if (intValue == 0) {
        }
        if (!z) {
        }
        gpgVar = this.I;
        if (gpgVar != null) {
        }
        s.append(']');
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = this.a;
        wwh.q(parcel, 1, 4);
        parcel.writeInt(i2);
        long j = this.b;
        wwh.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.c;
        wwh.q(parcel, 3, 8);
        parcel.writeLong(j2);
        wwh.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        wwh.q(parcel, 7, 4);
        parcel.writeFloat(this.h);
        wwh.q(parcel, 8, 8);
        parcel.writeLong(this.d);
        wwh.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        wwh.q(parcel, 10, 8);
        parcel.writeLong(this.e);
        long j3 = this.r;
        wwh.q(parcel, 11, 8);
        parcel.writeLong(j3);
        wwh.q(parcel, 12, 4);
        parcel.writeInt(this.s);
        wwh.q(parcel, 13, 4);
        parcel.writeInt(this.w);
        wwh.l(parcel, 14, this.x);
        wwh.q(parcel, 15, 4);
        parcel.writeInt(this.y ? 1 : 0);
        wwh.k(parcel, 16, this.H, i);
        wwh.k(parcel, 17, this.I, i);
        wwh.s(parcel, r);
    }
}
