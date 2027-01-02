// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nug extends e4 {
    public static final Parcelable.Creator<nug> CREATOR = new qtg(24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final xog e;
    public final String f;
    public final Bundle h;

    public nug(String str, String str2, String str3, String str4, xog xogVar, String str5, Bundle bundle) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = xogVar;
        this.f = str5;
        if (bundle != null) {
            this.h = bundle;
        } else {
            bundle = Bundle.EMPTY;
            this.h = bundle;
        }
        ClassLoader classLoader = nug.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        } else {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new kp2(sb.toString());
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
            qm8.A("{ objectSameAs: '", str, "' } ", sb);
        }
        xog xogVar = this.e;
        if (xogVar != null) {
            sb.append("{ metadata: '");
            sb.append(xogVar.toString());
            sb.append("' } ");
        }
        String str2 = this.f;
        if (str2 != null) {
            qm8.A("{ actionStatus: '", str2, "' } ", sb);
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
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.l(parcel, 2, this.b);
        c9i.l(parcel, 3, this.c);
        c9i.l(parcel, 4, this.d);
        c9i.k(parcel, 5, this.e, i);
        c9i.l(parcel, 6, this.f);
        c9i.b(parcel, 7, this.h);
        c9i.s(parcel, r);
    }
}
