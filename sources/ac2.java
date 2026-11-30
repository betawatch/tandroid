// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ac2 {
    public final boolean a;
    public final ImageReceiver b;
    public final rb0 c;
    public final RectF d;
    public final w41 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public hf0 k;
    public int l;
    public dd6 m;
    public boolean n;
    public final float[] o;

    public ac2(fc2 fc2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(fc2Var);
        this.b = imageReceiver;
        this.c = new rb0((trb) null);
        this.d = new RectF();
        this.e = new w41(fc2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(hl.M(16.0f) / 2);
        if (fc2Var.O0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - hl.M(22.0f);
        this.j = hl.M(16.0f);
        StaticLayout X2 = fc2.X2(M, fc2.Kd, str);
        this.f = X2;
        if (X2 != null) {
            int M2 = hl.M(4.0f) + fc2.N1(X2);
            M -= M2;
            this.j = jl9.v(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            rb0 rb0Var = this.c;
            rb0Var.o(tLObject);
            imageReceiver.U(tLObject, rb0Var, null);
            M -= hl.M(21.0f);
            this.j = jl9.v(21.0f, this.f == null ? hl.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder O3 = fc2.O3(charSequence2);
        int i3 = i / 2;
        StaticLayout X22 = fc2.X2(M - (O3 == null ? 0 : hl.M(4.0f) + Math.min(i3, (int) Math.ceil(fc2.Ld.measureText(O3, 0, O3.length())))), textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int M3 = hl.M(4.0f) + fc2.N1(X22);
            M -= M3;
            this.j = ((this.f != null || this.i) ? 0 : hl.M(6.0f)) + M3 + this.j;
        }
        StaticLayout X23 = M > hl.M(24.0f) ? fc2.X2(Math.min(i3, M), fc2.Ld, O3) : null;
        this.h = X23;
        if (X23 == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= hl.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = hl.M(6.0f);
        }
        this.j = fc2.N1(this.h) + i2 + i4;
    }
}
