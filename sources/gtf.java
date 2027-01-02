// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gtf extends fq8 {
    public final /* synthetic */ ktf c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gtf(ktf ktfVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.c0 = ktfVar;
    }

    @Override // fq8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        ktf ktfVar = this.c0;
        ktfVar.c0.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], ktfVar.c0.getMeasuredWidth()};
    }
}
