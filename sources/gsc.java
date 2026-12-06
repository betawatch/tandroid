// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gsc extends cv8 {
    public final /* synthetic */ msc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gsc(msc mscVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = mscVar;
    }

    @Override // cv8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        msc mscVar = this.W;
        mscVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], mscVar.Z.getMeasuredWidth()};
    }
}
