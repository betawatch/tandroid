// default package

import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qq8 implements r46 {
    public static final qq8 r = new qq8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final t46 f = new t46(this);
    public final rb8 h = new rb8(this, 25);
    public final i88 n = new i88(this, 7);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(h46.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // r46
    public final t46 m() {
        return this.f;
    }
}
