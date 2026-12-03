// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class osd extends c4 {
    public static final Parcelable.Creator<osd> CREATOR = new rrd(24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final vmd e;
    public final String f;
    public final Bundle h;

    public osd(String str, String str2, String str3, String str4, vmd vmdVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = vmdVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = osd.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        } else {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new pr2(sb.toString());
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionImpl { { actionType: '");
        sb.append(this.a);
        sb.append("' } { objectName: '");
        sb.append(this.b);
        sb.append("' } { objectUrl: '");
        sb.append(this.c);
        sb.append("' } ");
        String str = this.d;
        if (str != null) {
            np8.z("{ objectSameAs: '", str, "' } ", sb);
        }
        vmd vmdVar = this.e;
        if (vmdVar != null) {
            sb.append("{ metadata: '");
            sb.append(vmdVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            np8.z("{ actionStatus: '", str2, "' } ", sb);
        }
        Bundle bundle = this.h;
        if (!bundle.isEmpty()) {
            sb.append("{ ");
            sb.append(bundle);
            sb.append(" } ");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.l(parcel, 2, this.b);
        v4f.l(parcel, 3, this.c);
        v4f.l(parcel, 4, this.d);
        v4f.k(parcel, 5, this.e, i);
        v4f.l(parcel, 6, this.f);
        v4f.b(parcel, 7, this.h);
        v4f.s(parcel, r);
    }
}
