// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class dp0 extends zg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public dp0(Context context, ave aveVar) {
        super(context, aveVar);
        this.d.setTypeface(pm.o());
    }

    @Override // zg0
    public final boolean b() {
        return !(this instanceof ep0);
    }

    @Override // zg0
    public void d() {
        this.c.setLayoutParams(f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = md6.a0;
        this.d.setLayoutParams(f2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = md6.a0;
        this.e.setLayoutParams(f2i.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(f2i.d(22, 22.0f, (md6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
