// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qd2 {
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
    public qg6 m;
    public boolean n;
    public final float[] o;

    public qd2(vd2 vd2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(vd2Var);
        this.b = imageReceiver;
        this.c = new zc0((iwb) null);
        this.d = new RectF();
        this.e = new e61(vd2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(bm.M(16.0f) / 2);
        if (vd2Var.N0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - bm.M(22.0f);
        this.j = bm.M(16.0f);
        StaticLayout V2 = vd2.V2(M, vd2.Ld, str);
        this.f = V2;
        if (V2 != null) {
            int M2 = bm.M(4.0f) + vd2.M1(V2);
            M -= M2;
            this.j = op9.w(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            zc0 zc0Var = this.c;
            zc0Var.o(tLObject);
            imageReceiver.U(tLObject, zc0Var, null);
            M -= bm.M(21.0f);
            this.j = op9.w(21.0f, this.f == null ? bm.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder M3 = vd2.M3(charSequence2);
        int i3 = i / 2;
        StaticLayout V22 = vd2.V2(M - (M3 == null ? 0 : bm.M(4.0f) + Math.min(i3, (int) Math.ceil(vd2.Md.measureText(M3, 0, M3.length())))), textPaint, charSequence);
        this.g = V22;
        if (V22 != null) {
            int M4 = bm.M(4.0f) + vd2.M1(V22);
            M -= M4;
            this.j = ((this.f != null || this.i) ? 0 : bm.M(6.0f)) + M4 + this.j;
        }
        StaticLayout V23 = M > bm.M(24.0f) ? vd2.V2(Math.min(i3, M), vd2.Md, M3) : null;
        this.h = V23;
        if (V23 == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= bm.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = bm.M(6.0f);
        }
        this.j = vd2.M1(this.h) + i2 + i4;
    }
}
