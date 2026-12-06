// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class so0 extends lg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public so0(Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.d.setTypeface(ul.o());
    }

    @Override // lg0
    public final boolean b() {
        return !(this instanceof to0);
    }

    @Override // lg0
    public void d() {
        this.c.setLayoutParams(n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = fg6.a0;
        this.d.setLayoutParams(n0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = fg6.a0;
        this.e.setLayoutParams(n0f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(n0f.d(22, 22.0f, (fg6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
