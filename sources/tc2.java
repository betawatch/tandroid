// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tc2 {
    public final boolean a;
    public final ImageReceiver b;
    public final bc0 c;
    public final RectF d;
    public final h51 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public rf0 k;
    public int l;
    public ae6 m;
    public boolean n;
    public final float[] o;

    public tc2(yc2 yc2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(yc2Var);
        this.b = imageReceiver;
        this.c = new bc0((atb) null);
        this.d = new RectF();
        this.e = new h51(yc2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(gl.M(16.0f) / 2);
        if (yc2Var.O0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - gl.M(22.0f);
        this.j = gl.M(16.0f);
        StaticLayout X2 = yc2.X2(M, yc2.Kd, str);
        this.f = X2;
        if (X2 != null) {
            int M2 = gl.M(4.0f) + yc2.N1(X2);
            M -= M2;
            this.j = nm9.v(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            bc0 bc0Var = this.c;
            bc0Var.o(tLObject);
            imageReceiver.U(tLObject, bc0Var, null);
            M -= gl.M(21.0f);
            this.j = nm9.v(21.0f, this.f == null ? gl.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder O3 = yc2.O3(charSequence2);
        int i3 = i / 2;
        StaticLayout X22 = yc2.X2(M - (O3 == null ? 0 : gl.M(4.0f) + Math.min(i3, (int) Math.ceil(yc2.Ld.measureText(O3, 0, O3.length())))), textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int M3 = gl.M(4.0f) + yc2.N1(X22);
            M -= M3;
            this.j = ((this.f != null || this.i) ? 0 : gl.M(6.0f)) + M3 + this.j;
        }
        StaticLayout X23 = M > gl.M(24.0f) ? yc2.X2(Math.min(i3, M), yc2.Ld, O3) : null;
        this.h = X23;
        if (X23 == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= gl.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = gl.M(6.0f);
        }
        this.j = yc2.N1(this.h) + i2 + i4;
    }
}
