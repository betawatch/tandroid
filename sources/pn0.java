// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class pn0 extends if0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public pn0(Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.d.setTypeface(gl.o());
    }

    @Override // if0
    public final boolean b() {
        return !(this instanceof qn0);
    }

    @Override // if0
    public void d() {
        this.c.setLayoutParams(que.d(40, 40.0f, (sc6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = sc6.a0;
        this.d.setLayoutParams(que.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = sc6.a0;
        this.e.setLayoutParams(que.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(que.d(22, 22.0f, (sc6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
