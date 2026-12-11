// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class od2 {
    public final boolean a;
    public final ImageReceiver b;
    public final zc0 c;
    public final RectF d;
    public final e61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public pg0 k;
    public int l;
    public pg6 m;
    public boolean n;
    public final float[] o;

    public od2(td2 td2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(td2Var);
        this.b = imageReceiver;
        this.c = new zc0((ewb) null);
        this.d = new RectF();
        this.e = new e61(td2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(am.M(16.0f) / 2);
        if (td2Var.N0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - am.M(22.0f);
        this.j = am.M(16.0f);
        StaticLayout Z2 = td2.Z2(M, td2.Wd, str);
        this.f = Z2;
        if (Z2 != null) {
            int M2 = am.M(4.0f) + td2.P1(Z2);
            M -= M2;
            this.j = gp9.w(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            zc0 zc0Var = this.c;
            zc0Var.o(tLObject);
            imageReceiver.U(tLObject, zc0Var, null);
            M -= am.M(21.0f);
            this.j = gp9.w(21.0f, this.f == null ? am.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder Q3 = td2.Q3(charSequence2);
        int i3 = i / 2;
        StaticLayout Z22 = td2.Z2(M - (Q3 == null ? 0 : am.M(4.0f) + Math.min(i3, (int) Math.ceil(td2.Xd.measureText(Q3, 0, Q3.length())))), textPaint, charSequence);
        this.g = Z22;
        if (Z22 != null) {
            int M3 = am.M(4.0f) + td2.P1(Z22);
            M -= M3;
            this.j = ((this.f != null || this.i) ? 0 : am.M(6.0f)) + M3 + this.j;
        }
        StaticLayout Z23 = M > am.M(24.0f) ? td2.Z2(Math.min(i3, M), td2.Xd, Q3) : null;
        this.h = Z23;
        if (Z23 == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= am.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = am.M(6.0f);
        }
        this.j = td2.P1(this.h) + i2 + i4;
    }
}
