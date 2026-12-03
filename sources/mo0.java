// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class mo0 extends fg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public mo0(Context context, stb stbVar) {
        super(context, stbVar);
        this.d.setTypeface(ol.o());
    }

    @Override // fg0
    public final boolean b() {
        return !(this instanceof no0);
    }

    @Override // fg0
    public void d() {
        this.c.setLayoutParams(tye.d(40, 40.0f, (pf6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = pf6.a0;
        this.d.setLayoutParams(tye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = pf6.a0;
        this.e.setLayoutParams(tye.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(tye.d(22, 22.0f, (pf6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
