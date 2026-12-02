// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qga extends LinearLayout implements xsb {
    public final atb a;
    public final t96 b;
    public final t96 c;
    public final o51 d;
    public final o51 e;

    public qga(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        setOrientation(1);
        int i = etb.G6;
        t96 a = v5f.a(context, 15.0f, i, true, atbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, vxe.t(-1, -2, 55, 32, 20, 32, 0));
        t96 a2 = v5f.a(context, 13.0f, i, false, atbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, vxe.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o51 i2 = psb.i(24, atbVar, context, true);
        this.d = i2;
        o51 i3 = psb.i(24, atbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, vxe.q(0, 42, 1.0f, or7.w1, 0, 0, 12, 0));
        linearLayout.addView(i3, vxe.q(0, 42, 1.0f, or7.w1, 0, 0, 0, 0));
        addView(linearLayout, vxe.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
    }

    @Override // xsb
    public final void updateColors() {
        int i = etb.G6;
        atb atbVar = this.a;
        this.b.setTextColor(etb.v0(i, atbVar));
        this.c.setTextColor(etb.v0(i, atbVar));
    }
}
