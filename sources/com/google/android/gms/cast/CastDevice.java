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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class CastDevice extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new gah((byte) 21);
    public final String H;
    public final byte[] I;
    public final String J;
    public final boolean K;
    public final fsh L;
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

    public CastDevice(String str, String str2, String str3, String str4, String str5, int i, ArrayList arrayList, int i2, int i3, String str6, String str7, int i4, String str8, byte[] bArr, String str9, boolean z, fsh fshVar, Integer num) {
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
        this.L = fshVar;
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

    public final boolean d(int i) {
        return (this.r & i) == i;
    }

    public final fsh e() {
        fsh fshVar = this.L;
        if (fshVar == null) {
            boolean d = d(32);
            boolean d2 = d(64);
            if (d || d2) {
                return new fsh(1, false, false);
            }
        }
        return fshVar;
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
        if (!og1.d(str3, str2) || !og1.d(this.c, castDevice.c) || !og1.d(this.e, castDevice.e) || !og1.d(this.d, castDevice.d)) {
            return false;
        }
        String str4 = this.f;
        if (!og1.d(str4, str) || (i = this.h) != i2 || !og1.d(this.n, castDevice.n) || this.r != castDevice.r || this.s != castDevice.s || !og1.d(this.w, castDevice.w) || !og1.d(Integer.valueOf(this.y), Integer.valueOf(castDevice.y)) || !og1.d(this.H, castDevice.H) || !og1.d(this.x, castDevice.x) || !og1.d(str4, str) || i != i2) {
            return false;
        }
        byte[] bArr2 = this.I;
        return ((bArr2 == null && bArr == null) || Arrays.equals(bArr2, bArr)) && og1.d(this.J, castDevice.J) && this.K == castDevice.K && og1.d(e(), castDevice.e());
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
        return w50.j("\"", str, "\" (", this.a, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.d);
        s4h.l(parcel, 5, this.e);
        s4h.l(parcel, 6, this.f);
        s4h.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        s4h.p(parcel, 8, DesugarCollections.unmodifiableList(this.n));
        s4h.q(parcel, 9, 4);
        parcel.writeInt(this.r);
        s4h.q(parcel, 10, 4);
        parcel.writeInt(this.s);
        s4h.l(parcel, 11, this.w);
        s4h.l(parcel, 12, this.x);
        s4h.q(parcel, 13, 4);
        parcel.writeInt(this.y);
        s4h.l(parcel, 14, this.H);
        s4h.c(parcel, 15, this.I);
        s4h.l(parcel, 16, this.J);
        s4h.q(parcel, 17, 4);
        parcel.writeInt(this.K ? 1 : 0);
        s4h.k(parcel, 18, e(), i);
        s4h.i(parcel, 19, this.M);
        s4h.s(parcel, r);
    }
}
