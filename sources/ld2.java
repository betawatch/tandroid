// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ld2 {
    public final boolean a;
    public final ImageReceiver b;
    public final uc0 c;
    public final RectF d;
    public final z51 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public kg0 k;
    public int l;
    public lf6 m;
    public boolean n;
    public final float[] o;

    public ld2(qd2 qd2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(qd2Var);
        this.b = imageReceiver;
        this.c = new uc0((nvb) null);
        this.d = new RectF();
        this.e = new z51(qd2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(ul.M(16.0f) / 2);
        if (qd2Var.N0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - ul.M(22.0f);
        this.j = ul.M(16.0f);
        StaticLayout V2 = qd2.V2(M, qd2.Ld, str);
        this.f = V2;
        if (V2 != null) {
            int M2 = ul.M(4.0f) + qd2.M1(V2);
            M -= M2;
            this.j = to9.w(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            uc0 uc0Var = this.c;
            uc0Var.o(tLObject);
            imageReceiver.U(tLObject, uc0Var, null);
            M -= ul.M(21.0f);
            this.j = to9.w(21.0f, this.f == null ? ul.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder M3 = qd2.M3(charSequence2);
        int i3 = i / 2;
        StaticLayout V22 = qd2.V2(M - (M3 == null ? 0 : ul.M(4.0f) + Math.min(i3, (int) Math.ceil(qd2.Md.measureText(M3, 0, M3.length())))), textPaint, charSequence);
        this.g = V22;
        if (V22 != null) {
            int M4 = ul.M(4.0f) + qd2.M1(V22);
            M -= M4;
            this.j = ((this.f != null || this.i) ? 0 : ul.M(6.0f)) + M4 + this.j;
        }
        StaticLayout V23 = M > ul.M(24.0f) ? qd2.V2(Math.min(i3, M), qd2.Md, M3) : null;
        this.h = V23;
        if (V23 == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= ul.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = ul.M(6.0f);
        }
        this.j = qd2.M1(this.h) + i2 + i4;
    }
}
