// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jg1 extends c4 {
    public static final Parcelable.Creator<jg1> CREATOR;
    public static final gxg K = new gxg(false);
    public static final t6h L = new t6h(0);
    public static final hg1 M;
    public final boolean H;
    public final gxg I;
    public t6h J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final af6 d;
    public final boolean e;
    public final hg1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new w38(w38.c0, w38.d0, 10000L, null, c1h.a("smallIconDrawableResId"), c1h.a("stopLiveStreamDrawableResId"), c1h.a("pauseDrawableResId"), c1h.a("playDrawableResId"), c1h.a("skipNextDrawableResId"), c1h.a("skipPrevDrawableResId"), c1h.a("forwardDrawableResId"), c1h.a("forward10DrawableResId"), c1h.a("forward30DrawableResId"), c1h.a("rewindDrawableResId"), c1h.a("rewind10DrawableResId"), c1h.a("rewind30DrawableResId"), c1h.a("disconnectDrawableResId"), c1h.a("notificationImageSizeDimenResId"), c1h.a("castingToDeviceStringResId"), c1h.a("stopLiveStreamStringResId"), c1h.a("pauseStringResId"), c1h.a("playStringResId"), c1h.a("skipNextStringResId"), c1h.a("skipPrevStringResId"), c1h.a("forwardStringResId"), c1h.a("forward10StringResId"), c1h.a("forward30StringResId"), c1h.a("rewindStringResId"), c1h.a("rewind10StringResId"), c1h.a("rewind30StringResId"), c1h.a("disconnectStringResId"), null, false, false);
        M = new hg1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new gah((byte) 7);
    }

    public jg1(String str, ArrayList arrayList, boolean z, af6 af6Var, boolean z2, hg1 hg1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, gxg gxgVar, t6h t6hVar) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = af6Var == null ? new af6() : af6Var;
        this.e = z2;
        this.f = hg1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = gxgVar;
        this.J = t6hVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.k(parcel, 5, this.d, i);
        s4h.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        s4h.k(parcel, 7, this.f, i);
        s4h.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        s4h.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        s4h.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        s4h.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        s4h.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        s4h.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        s4h.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        s4h.q(parcel, 15, 4);
        parcel.writeInt(0);
        s4h.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        s4h.k(parcel, 17, this.I, i);
        s4h.k(parcel, 18, this.J, i);
        s4h.s(parcel, r);
    }
}
