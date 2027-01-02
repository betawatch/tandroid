// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class he1 extends e4 {
    public static final Parcelable.Creator<he1> CREATOR;
    public static final d0i K = new d0i(false);
    public static final r9i L = new r9i(0);
    public static final fe1 M;
    public final boolean H;
    public final d0i I;
    public r9i J;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final o36 d;
    public final boolean e;
    public final fe1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new pr7(pr7.c0, pr7.d0, 10000L, null, o5i.a("smallIconDrawableResId"), o5i.a("stopLiveStreamDrawableResId"), o5i.a("pauseDrawableResId"), o5i.a("playDrawableResId"), o5i.a("skipNextDrawableResId"), o5i.a("skipPrevDrawableResId"), o5i.a("forwardDrawableResId"), o5i.a("forward10DrawableResId"), o5i.a("forward30DrawableResId"), o5i.a("rewindDrawableResId"), o5i.a("rewind10DrawableResId"), o5i.a("rewind30DrawableResId"), o5i.a("disconnectDrawableResId"), o5i.a("notificationImageSizeDimenResId"), o5i.a("castingToDeviceStringResId"), o5i.a("stopLiveStreamStringResId"), o5i.a("pauseStringResId"), o5i.a("playStringResId"), o5i.a("skipNextStringResId"), o5i.a("skipPrevStringResId"), o5i.a("forwardStringResId"), o5i.a("forward10StringResId"), o5i.a("forward30StringResId"), o5i.a("rewindStringResId"), o5i.a("rewind10StringResId"), o5i.a("rewind30StringResId"), o5i.a("disconnectStringResId"), null, false, false);
        M = new fe1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new edi((byte) 7);
    }

    public he1(String str, ArrayList arrayList, boolean z, o36 o36Var, boolean z2, fe1 fe1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, d0i d0iVar, r9i r9iVar) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = o36Var == null ? new o36() : o36Var;
        this.e = z2;
        this.f = fe1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.H = z8;
        this.I = d0iVar;
        this.J = r9iVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.k(parcel, 5, this.d, i);
        c9i.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9i.k(parcel, 7, this.f, i);
        c9i.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        c9i.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        c9i.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        c9i.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        c9i.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        c9i.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        c9i.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        c9i.q(parcel, 15, 4);
        parcel.writeInt(0);
        c9i.q(parcel, 16, 4);
        parcel.writeInt(this.H ? 1 : 0);
        c9i.k(parcel, 17, this.I, i);
        c9i.k(parcel, 18, this.J, i);
        c9i.s(parcel, r);
    }
}
