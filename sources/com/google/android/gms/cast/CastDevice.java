package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import j$.util.DesugarCollections;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class CastDevice extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new cqf((byte) 21);
    public final String H;
    public final byte[] I;
    public final String J;
    public final boolean K;
    public final b8g L;
    public final Integer M;
    public final String a;
    public final String b;
    public final InetAddress c;
    public final String d;
    public final String e;
    public final String f;
    public final int h;
    public final ArrayList n;
    public final int r;
    public final int s;
    public final String w;
    public final String x;
    public final int y;

    public CastDevice(String str, String str2, String str3, String str4, String str5, int i, ArrayList arrayList, int i2, int i3, String str6, String str7, int i4, String str8, byte[] bArr, String str9, boolean z, b8g b8gVar, Integer num) {
        this.a = str == null ? "" : str;
        str2 = str2 == null ? "" : str2;
        this.b = str2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.c = InetAddress.getByName(str2);
            } catch (UnknownHostException e) {
                Log.i("CastDevice", "Unable to convert host address (" + this.b + ") to ipaddress: " + e.getMessage());
            }
        }
        this.d = str3 == null ? "" : str3;
        this.e = str4 == null ? "" : str4;
        this.f = str5 == null ? "" : str5;
        this.h = i;
        this.n = arrayList == null ? new ArrayList() : arrayList;
        this.r = i2;
        this.s = i3;
        this.w = str6 == null ? "" : str6;
        this.x = str7;
        this.y = i4;
        this.H = str8;
        this.I = bArr;
        this.J = str9;
        this.K = z;
        this.L = b8gVar;
        this.M = num;
    }

    public static CastDevice b(Bundle bundle) {
        ClassLoader classLoader;
        if (bundle == null || (classLoader = CastDevice.class.getClassLoader()) == null) {
            return null;
        }
        bundle.setClassLoader(classLoader);
        return (CastDevice) bundle.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    public final boolean c(int i) {
        return (this.r & i) == i;
    }

    public final b8g d() {
        b8g b8gVar = this.L;
        if (b8gVar == null) {
            boolean c = c(32);
            boolean c2 = c(64);
            if (c || c2) {
                return new b8g(1, false, false);
            }
        }
        return b8gVar;
    }

    public final boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CastDevice)) {
            return false;
        }
        CastDevice castDevice = (CastDevice) obj;
        byte[] bArr = castDevice.I;
        int i2 = castDevice.h;
        String str = castDevice.f;
        String str2 = castDevice.a;
        String str3 = this.a;
        if (str3 == null) {
            return str2 == null;
        }
        if (!vf1.d(str3, str2) || !vf1.d(this.c, castDevice.c) || !vf1.d(this.e, castDevice.e) || !vf1.d(this.d, castDevice.d)) {
            return false;
        }
        String str4 = this.f;
        if (!vf1.d(str4, str) || (i = this.h) != i2 || !vf1.d(this.n, castDevice.n) || this.r != castDevice.r || this.s != castDevice.s || !vf1.d(this.w, castDevice.w) || !vf1.d(Integer.valueOf(this.y), Integer.valueOf(castDevice.y)) || !vf1.d(this.H, castDevice.H) || !vf1.d(this.x, castDevice.x) || !vf1.d(str4, str) || i != i2) {
            return false;
        }
        byte[] bArr2 = this.I;
        return ((bArr2 == null && bArr == null) || Arrays.equals(bArr2, bArr)) && vf1.d(this.J, castDevice.J) && this.K == castDevice.K && vf1.d(d(), castDevice.d());
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String str = this.d;
        if (!TextUtils.isEmpty(str)) {
            int length = str.length();
            str = length <= 2 ? length == 2 ? "xx" : "x" : String.format(locale, "%c%d%c", Character.valueOf(str.charAt(0)), Integer.valueOf(length - 2), Character.valueOf(str.charAt(length - 1)));
        }
        return y40.j("\"", str, "\" (", this.a, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.d);
        hkf.l(parcel, 5, this.e);
        hkf.l(parcel, 6, this.f);
        hkf.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        hkf.p(parcel, 8, DesugarCollections.unmodifiableList(this.n));
        hkf.q(parcel, 9, 4);
        parcel.writeInt(this.r);
        hkf.q(parcel, 10, 4);
        parcel.writeInt(this.s);
        hkf.l(parcel, 11, this.w);
        hkf.l(parcel, 12, this.x);
        hkf.q(parcel, 13, 4);
        parcel.writeInt(this.y);
        hkf.l(parcel, 14, this.H);
        hkf.c(parcel, 15, this.I);
        hkf.l(parcel, 16, this.J);
        hkf.q(parcel, 17, 4);
        parcel.writeInt(this.K ? 1 : 0);
        hkf.k(parcel, 18, d(), i);
        hkf.i(parcel, 19, this.M);
        hkf.s(parcel, r);
    }
}
