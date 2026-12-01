// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ah4 extends li5 {
    public final ri r;

    public ah4(Context context, atb atbVar) {
        super(context);
        ri riVar = new ri(context, true, true, true, (byte) 1);
        this.r = riVar;
        riVar.setGravity(ue6.a0 ? 3 : 5);
        cub.U(riVar, etb.L6, atbVar);
        riVar.setTextSize(gl.O(15.0f));
        addView(riVar, vxe.d(-1, 18.0f, (ue6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        g4f.b(riVar, 0.04f, 1.2f);
    }
}
