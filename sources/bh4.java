// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bh4 extends mi5 {
    public final ri r;

    public bh4(Context context, ysb ysbVar) {
        super(context);
        ri riVar = new ri(context, true, true, true, (byte) 1);
        this.r = riVar;
        riVar.setGravity(ve6.a0 ? 3 : 5);
        aub.U(riVar, ctb.L6, ysbVar);
        riVar.setTextSize(gl.O(15.0f));
        addView(riVar, uxe.d(-1, 18.0f, (ve6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        f4f.b(riVar, 0.04f, 1.2f);
    }
}
